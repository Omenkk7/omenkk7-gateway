package cn.bugstack.gateway.session;


/**
 * @author omenkk7
 * @description 网关会话生成工厂接口
 * @create 2025/9/9
 */
public interface GatewaySessionFactory {

   GatewaySession openSession(String uri);
}
