package cn.bugstack.gateway.executor;


import cn.bugstack.gateway.datasource.Connection;
import cn.bugstack.gateway.session.Configuration;

/**
 * @author omenkk7
 * @description 简单执行器
 * @create 2025/9/18
 */
public class SimpleExecutor extends BaseExecutor{


    public SimpleExecutor(Configuration configuration, Connection connection) {
        super(configuration, connection);
    }

    @Override
    public Object doExec(String methodName, String[] parameterTypes, Object[] args) {
       return connection.execute(methodName, parameterTypes, new String[]{"ignores"}, args);

    }
}
