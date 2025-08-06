package cn.bugstack.gateway.session;


import com.sun.xml.internal.ws.client.SenderException;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;

/**
 * @author omenkk7
 * @description  pipeline 处理器基类
 * 处理器基类以及接口定义
 * @create 2025/8/6
 */
public abstract class BaseHandler<T> extends SimpleChannelInboundHandler<T> {

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, T msg) throws Exception {

        session(ctx,ctx.channel(),msg);
    }

    protected abstract void session(ChannelHandlerContext ctx,final Channel channel,T msg);
}
