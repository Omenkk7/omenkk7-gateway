package cn.bugstack.gateway.socket;


import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.defaults.DefaultGatewaySessionFactory;
import cn.bugstack.gateway.socket.handler.GatewayServerHandler;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.*;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetSocketAddress;
import java.util.concurrent.Callable;

/**
 * @author omenkk7
 * @description 网关会话网络服务
 * @create 2025/9/10
 */
public class GatewaySocketServer implements Callable<Channel> {


    private final Logger logger= LoggerFactory.getLogger(GatewaySocketServer.class);


    private Channel channel;

    //网关会话工厂
    private DefaultGatewaySessionFactory gatewaySessionFactory;
    //配置
    private Configuration configuration;

    public GatewaySocketServer( DefaultGatewaySessionFactory gatewaySessionFactory) {
        this.gatewaySessionFactory = gatewaySessionFactory;
    }

    //主线程
    private final EventLoopGroup boss=new NioEventLoopGroup(1);
    //工作线程
    private final EventLoopGroup worker=new NioEventLoopGroup();


    @Override
    public Channel call() throws Exception {
        ChannelFuture channelFuture = null;
        try{
            ServerBootstrap bootstrap=new ServerBootstrap();
            bootstrap.group(boss,worker)
                    .channel(NioServerSocketChannel.class)
                    .option(ChannelOption.SO_BACKLOG, 128)
                    .childHandler(new GatewayChannelInitializer(configuration,gatewaySessionFactory));//将网关会话工厂注入，后续进入网关服务生成
            channelFuture = bootstrap.bind(new InetSocketAddress(7397)).syncUninterruptibly();
            this.channel = channelFuture.channel();
        }catch (Exception e) {
            logger.error("socket server start error.", e);
        } finally {
            if (null != channelFuture && channelFuture.isSuccess()) {
                logger.info("socket server start done.");
            } else {
                logger.error("socket server start error.");
            }
        }
        return channel;
    }
}
