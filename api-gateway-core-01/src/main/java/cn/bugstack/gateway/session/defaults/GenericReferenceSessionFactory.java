package cn.bugstack.gateway.session.defaults;



import cn.bugstack.gateway.session.IGenericReferenceSessionFactory;
import cn.bugstack.gateway.session.SessionServer;
import cn.bugstack.gateway.session.configuration.Configuration;
import io.netty.channel.Channel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * @author omenkk7
 * @description  会话生成工厂
 * @create 2025/8/8
 */
public class GenericReferenceSessionFactory implements IGenericReferenceSessionFactory {

    private final Configuration configuration;

    public GenericReferenceSessionFactory(Configuration configuration) {
        this.configuration = configuration;
    }

    private final Logger logger = LoggerFactory.getLogger(GenericReferenceSessionFactory.class);
    @Override
    public Future<Channel> openSession() throws ExecutionException, InterruptedException {
        SessionServer sessionServer=new SessionServer(configuration);
        Future<Channel> future = Executors.newFixedThreadPool(2).submit(sessionServer);
        Channel channel = future.get();

        if (null == channel) throw new RuntimeException("netty server start error channel is null");

        while (!channel.isActive()) {
            logger.info("netty server gateway start Ing ...");
            Thread.sleep(500);
        }
        logger.info("netty server gateway start Done! {}", channel.localAddress());

        return future;
    }
}
