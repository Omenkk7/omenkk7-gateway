package cn.bugstack.gateway.session;


import io.netty.channel.Channel;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/**
 * @author omenkk7
 * @description 会话创建工厂接口
 * 负责:定义工厂创建的返回参数 channel
 * @create 2025/8/8
 */
public interface IGenericReferenceSessionFactory {


    Future<Channel> openSession() throws ExecutionException, InterruptedException;

}
