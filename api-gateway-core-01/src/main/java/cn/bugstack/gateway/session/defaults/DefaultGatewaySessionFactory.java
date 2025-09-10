package cn.bugstack.gateway.session.defaults;


import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.GatewaySession;
import cn.bugstack.gateway.session.GatewaySessionFactory;
import jdk.nashorn.internal.runtime.regexp.joni.Config;

/**
 * @author omenkk7
 * @description 网关会话生成工厂
 * @create 2025/9/9
 */
public class DefaultGatewaySessionFactory implements GatewaySessionFactory {

  private final Configuration configuration;
    public DefaultGatewaySessionFactory( Configuration configuration) {
        this.configuration=configuration;
    }

    @Override
    public GatewaySession openSession() {
       return new DefaultGatewaySession(configuration);
    }


}
