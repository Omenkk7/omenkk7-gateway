package cn.bugstack.gateway.authorization;


import io.jsonwebtoken.Claims;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

/**
 * @author omenkk7
 * @description 网关认证令牌验证领域
 * @create 2025/9/18
 */
public class GatewayAuthorizingRealm extends AuthorizingRealm {


    @Override
    public Class<?> getAuthenticationTokenClass() {
        return GatewayAuthorizingToken.class;
    }


    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        return null;
    }


    //token验证
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        try{
            Claims claims= JwtUtil.decode(((GatewayAuthorizingToken) token).getJwt());
            boolean equals = token.getPrincipal().equals(claims.getSubject());
            if(!equals)throw new AuthenticationException("无效令牌");
        }catch (Exception e){
            throw new AuthenticationException("无效令牌");
        }

        return new SimpleAuthenticationInfo(token.getPrincipal(), token.getCredentials(), this.getName());
    }
}
