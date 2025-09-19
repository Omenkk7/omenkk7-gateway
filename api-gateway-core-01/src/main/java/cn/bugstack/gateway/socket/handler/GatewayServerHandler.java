package cn.bugstack.gateway.socket.handler;


import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.defaults.DefaultGatewaySessionFactory;
import cn.bugstack.gateway.socket.BaseHandler;
import cn.bugstack.gateway.socket.agreement.AgreementConstants;
import cn.bugstack.gateway.socket.agreement.GatewayResultMessage;
import cn.bugstack.gateway.socket.agreement.RequestParser;
import cn.bugstack.gateway.socket.agreement.ResponseParser;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * @author omenkk7
 * @description 会话服务处理器 调用会话服务，进行消息处理
 * @create 2025/9/10
 */
public class GatewayServerHandler extends BaseHandler<FullHttpRequest> {

    private final Logger logger = LoggerFactory.getLogger(GatewayServerHandler.class);


private final Configuration configuration;

    public GatewayServerHandler( Configuration configuration) {
this.configuration=configuration;
    }


    /**
     * 网络协议处理器
     * 负责将请求接口对应的元数据保存到channel 向下层处理器传递
     * @param ctx
     * @param channel
     * @param request
     */
    @Override
    protected void session(ChannelHandlerContext ctx, Channel channel, FullHttpRequest request) {
        try {
            RequestParser requestParser = new RequestParser(request);
            Map<String, Object> stringObjectMap = requestParser.parse();

            logger.info("网关接收请求 uri：{} method：{}", request.uri(), request.method());
            String uri = request.uri();

            HttpStatement httpStatement = configuration.getHttpStatement(uri);
            //TODO  需要理解一下 向管道存储数据
            channel.attr(AgreementConstants.HTTP_STATEMENT).set(httpStatement);


            //服务放行
            request.retain();
            //TODO 消息封装处理


           //这是什么TODO
            ctx.fireChannelRead(request);
        }catch (Exception e) {
            // 4. 封装返回结果
            DefaultFullHttpResponse response = new ResponseParser().parse(GatewayResultMessage.buildError(AgreementConstants.ResponseCode._500.getCode(), "网关协议调用失败！" + e.getMessage()));
            channel.writeAndFlush(response);
        }
    }
}
