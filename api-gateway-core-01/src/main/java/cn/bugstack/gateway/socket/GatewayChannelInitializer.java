package cn.bugstack.gateway.socket;


import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.defaults.DefaultGatewaySessionFactory;
import cn.bugstack.gateway.socket.handler.AuthorizationHandler;
import cn.bugstack.gateway.socket.handler.GatewayServerHandler;
import cn.bugstack.gateway.socket.handler.ProtocolDataHandler;
import io.netty.channel.Channel;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpRequestDecoder;
import io.netty.handler.codec.http.HttpResponseEncoder;

/**
 * @author omenkk7
 * @description 网关网络通信模块pipeline处理链构建
 * @create 2025/9/10
 */
public class GatewayChannelInitializer extends ChannelInitializer<SocketChannel> {


    private final Configuration configuration;
    private final DefaultGatewaySessionFactory gatewaySessionFactory;

    public GatewayChannelInitializer(Configuration configuration, DefaultGatewaySessionFactory gatewaySessionFactory) {
        this.configuration = configuration;
        this.gatewaySessionFactory = gatewaySessionFactory;
    }


    @Override
    protected void initChannel(SocketChannel channel) throws Exception {
        ChannelPipeline line = channel.pipeline();
        line.addLast(new HttpRequestDecoder());
        line.addLast(new HttpResponseEncoder());
        line.addLast(new HttpObjectAggregator(1024 * 1024));
        //消息解析处理处理器
        line.addLast(new GatewayServerHandler(configuration));
        //鉴权服务处理器
        line.addLast(new AuthorizationHandler(configuration));
        //会话服务处理器
        line.addLast(new ProtocolDataHandler(gatewaySessionFactory));

    }
}
