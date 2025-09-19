package cn.bugstack.gateway.authorization.auth;


import cn.bugstack.gateway.authorization.GatewayAuthorizingToken;
import cn.bugstack.gateway.authorization.IAuth;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.config.IniSecurityManagerFactory;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.util.Factory;

/**
 * @author omenkk7
 * @description
 * @create 2025/9/18
 */
public class AuthService implements IAuth {


    private Subject subject;

public AuthService(){
    //构建认证会话
    Factory<SecurityManager> factory = new IniSecurityManagerFactory("classpath:shiro.ini");

    SecurityManager securityManager = factory.getInstance();
    SecurityUtils.setSecurityManager(securityManager);

    this.subject=SecurityUtils.getSubject();



}

    //身份验证
    @Override
    public boolean validate(String id, String token) {
        try {
            subject.login(new GatewayAuthorizingToken(id, token));
            return subject.isAuthenticated();
        } finally {
            subject.logout();
        }

    }
}
