package cn.bugstack.gateway.session;


import cn.bugstack.gateway.session.configuration.Configuration;
import cn.bugstack.gateway.session.handler.SessionServerHandler;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.InetSocketAddress;
import java.util.concurrent.Callable;

/**
 * @author omenkk7
 * @description
 * @create 2025/8/6
 */
public class SessionServer implements Callable<Channel> {

    private final Logger logger = LoggerFactory.getLogger(SessionServer.class);


    private Configuration configuration;


    //处理连接线程池(boss)
    private final EventLoopGroup boss=new NioEventLoopGroup(1);
    //工作线程池(work)
    private final EventLoopGroup work = new NioEventLoopGroup();

    private  Channel channel;



    public SessionServer(Configuration configuration) {
        this.configuration=configuration;
    }

    /**
     * Computes a result, or throws an exception if unable to do so.
     *
     * @return computed result
     * @throws Exception if unable to compute a result
     */
    @Override
    public Channel call() throws Exception {
        ChannelFuture channelFuture = null;
        try {
            ServerBootstrap bootstrap = new ServerBootstrap();
            bootstrap.group(boss, work)
            .channel(NioServerSocketChannel.class)
                    .option(ChannelOption.SO_BACKLOG, 128)
                    .childHandler(new SessionChannelInitializer(configuration));

        
           channelFuture = bootstrap.bind(new InetSocketAddress(7397)).syncUninterruptibly();
            //---绑定成功---得到channel
            this.channel = channelFuture.channel();
        }catch (Exception e){
            logger.error("socket server start error.", e);
        }finally {
            if (null != channelFuture && channelFuture.isSuccess()) {
                logger.info("socket server start done.");
            } else {
                logger.error("socket server start error.");
            }
        }

return channel;
    }



}
