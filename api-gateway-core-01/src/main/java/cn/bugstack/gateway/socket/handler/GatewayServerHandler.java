package cn.bugstack.gateway.socket.handler;


import cn.bugstack.gateway.bind.IGenericReference;
import cn.bugstack.gateway.session.GatewaySession;
import cn.bugstack.gateway.session.defaults.DefaultGatewaySession;
import cn.bugstack.gateway.session.defaults.DefaultGatewaySessionFactory;
import cn.bugstack.gateway.socket.BaseHandler;
import cn.bugstack.gateway.socket.agreement.RequestParser;
import cn.bugstack.gateway.socket.agreement.ResponseParser;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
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


private final DefaultGatewaySessionFactory gatewaySessionFactory;

    public GatewayServerHandler(DefaultGatewaySessionFactory gatewaySessionFactory) {
    this.gatewaySessionFactory=gatewaySessionFactory;
    }



    @Override
    protected void session(ChannelHandlerContext ctx, Channel channel, FullHttpRequest request) {
        RequestParser requestParser = new RequestParser(request);
        Map<String, Object> stringObjectMap = requestParser.requestObj();

        logger.info("网关接收请求 uri：{} method：{}", request.uri(), request.method());
        String uri = request.uri();
        //过滤浏览器无效请求
        if (uri.equals("/favicon.ico")) return;
        //创建会话
        GatewaySession gatewaySession = gatewaySessionFactory.openSession(uri);
        IGenericReference genericReference = gatewaySession.getMapper(uri);
        Object result = genericReference.$invoke(stringObjectMap);

        //TODO 消息封装处理
        DefaultFullHttpResponse response=new ResponseParser(result).parse();



        channel.writeAndFlush(response);
    }
}
