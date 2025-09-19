package cn.bugstack.gateway.socket.handler;


import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.socket.BaseHandler;
import cn.bugstack.gateway.socket.agreement.AgreementConstants;
import cn.bugstack.gateway.socket.agreement.GatewayResultMessage;
import cn.bugstack.gateway.socket.agreement.ResponseParser;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @author omenkk7
 * @description  请求鉴权处理器
 * @create 2025/9/19
 */
public class AuthorizationHandler extends BaseHandler<FullHttpRequest> {
    private final Logger logger = LoggerFactory.getLogger(AuthorizationHandler.class);

    private final Configuration configuration;

    public AuthorizationHandler(Configuration configuration) {
        this.configuration = configuration;
    }


    @Override
    protected void session(ChannelHandlerContext ctx, Channel channel, FullHttpRequest request) {
        try {
            //从管道获取数据，判断是否需要鉴权
            HttpStatement httpStatement = channel.attr(AgreementConstants.HTTP_STATEMENT).get();
            if (httpStatement.getAuth()) {
                try {
//如果需要鉴权
                    //TODO 返回体的msg后续改为软编码 统一配置在constants类中
                    String uId = request.headers().get("uId");
                    String token = request.headers().get("token");
                    if (token == null || "".equals(token)) {
                        DefaultFullHttpResponse response = new ResponseParser().parse(GatewayResultMessage.buildError(AgreementConstants.ResponseCode._400.getCode(), "对不起，你的token不合法"));
                        channel.writeAndFlush(response);
                    }
                    //鉴权
                    boolean status = configuration.authValidate(uId, token);
                    if (status) {
                        request.retain();
                        ctx.fireChannelRead(request);
                    } else {
                        DefaultFullHttpResponse response = new ResponseParser().parse(GatewayResultMessage.buildError(AgreementConstants.ResponseCode._403.getCode(), "对不起，你无权访问此接口！"));
                        channel.writeAndFlush(response);
                    }
                } catch (Exception e) {
                    DefaultFullHttpResponse response = new ResponseParser().parse(GatewayResultMessage.buildError(AgreementConstants.ResponseCode._403.getCode(), "对不起，你的鉴权不合法"));
                }

            } else {
                request.retain();
                ctx.fireChannelRead(request);
            }

        } catch (Exception e) {
            // 4. 封装返回结果
            DefaultFullHttpResponse response = new ResponseParser().parse(GatewayResultMessage.buildError(AgreementConstants.ResponseCode._500.getCode(), "网关协议调用失败！" + e.getMessage()));
            channel.writeAndFlush(response);
        }
    }


}
