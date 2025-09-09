package cn.bugstack.gateway.session;


import cn.bugstack.gateway.session.configuration.Configuration;
import cn.bugstack.gateway.session.defaults.GenericReferenceSessionFactory;
import io.netty.channel.Channel;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;


/**
 * @author omenkk7
 * @description 工厂调用管理器
 * 调用工厂，令其创建服务器会话且返回
 * @create 2025/8/8
 */
public class GenericReferenceSessionFactoryBuilder {

    public Future<Channel> build(Configuration configuration) {

        //获取会话创建工厂
        IGenericReferenceSessionFactory genericReferenceSessionFactory = new GenericReferenceSessionFactory(configuration);
        try {
            return genericReferenceSessionFactory.openSession();
        } catch (ExecutionException | InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

}
