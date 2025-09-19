package cn.bugstack.gateway.socket.handler;


import cn.bugstack.gateway.bind.IGenericReference;
import cn.bugstack.gateway.executor.result.SessionResult;
import cn.bugstack.gateway.session.GatewaySession;
import cn.bugstack.gateway.session.defaults.DefaultGatewaySessionFactory;
import cn.bugstack.gateway.socket.BaseHandler;
import cn.bugstack.gateway.socket.agreement.AgreementConstants;
import cn.bugstack.gateway.socket.agreement.GatewayResultMessage;
import cn.bugstack.gateway.socket.agreement.RequestParser;
import cn.bugstack.gateway.socket.agreement.ResponseParser;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.DefaultFullHttpResponse;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpMethod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * @author omenkk7
 * @description  会话服务处理器
 * @create 2025/9/19
 */
public class ProtocolDataHandler extends BaseHandler<FullHttpRequest> {

    private final Logger logger = LoggerFactory.getLogger(ProtocolDataHandler.class);

    private final DefaultGatewaySessionFactory gatewaySessionFactory;

    public ProtocolDataHandler(DefaultGatewaySessionFactory gatewaySessionFactory) {
        this.gatewaySessionFactory = gatewaySessionFactory;
    }

    @Override
    protected void session(ChannelHandlerContext ctx, Channel channel, FullHttpRequest request) {
        try {
            logger.info("网关接收请求【消息】 uri：{} method：{}", request.uri(), request.method());
            String uri = request.uri();
            HttpMethod method = request.method();

            RequestParser requestParser = new RequestParser(request);
            //获取参数map结合
            Map<String, Object> parse = requestParser.parse();
            //创建会话，调用会话服务
            GatewaySession gatewaySession = gatewaySessionFactory.openSession(uri);
            IGenericReference iGenericReference = gatewaySession.getMapper(uri);
            SessionResult sessionResult = iGenericReference.$invoke(parse);
            //构建为GatewayResultMessage

            GatewayResultMessage gatewayResultMessage = "0000".equals(sessionResult.getCode())
                    ? GatewayResultMessage.buildSuccess(sessionResult.getData())
                    : GatewayResultMessage.buildError(AgreementConstants.ResponseCode._404.getCode(), "网关协议调用失败");
            DefaultFullHttpResponse defaultFullHttpResponse = new ResponseParser().parse(gatewayResultMessage);
            channel.writeAndFlush(defaultFullHttpResponse);
        }catch (Exception e){
            DefaultFullHttpResponse defaultFullHttpResponse = new ResponseParser().parse(GatewayResultMessage.buildError(AgreementConstants.ResponseCode._502.getCode(), "网关协议调用失败" + e.getMessage()));

            channel.writeAndFlush(defaultFullHttpResponse);
       }


    }
}
