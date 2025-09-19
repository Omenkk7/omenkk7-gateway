package cn.bugstack.gateway.authorization;


import io.netty.channel.Channel;
import org.apache.shiro.authc.AuthenticationToken;

/**
 * @author omenkk7
 * @description 网关认证令牌
 * @create 2025/9/18
 */

public class GatewayAuthorizingToken implements AuthenticationToken {

    private static final long serialVersionUID = 1L;


    //通信管道id
    private String channelId;
    //jwt-token
    private String jwt;


    public GatewayAuthorizingToken() {
    }

    public GatewayAuthorizingToken(String channelId, String jwt) {
        this.channelId = channelId;
        this.jwt = jwt;
    }

    @Override
    public Object getPrincipal() {
        return channelId;
    }

    @Override
    public Object getCredentials() {
        return this.jwt;
    }


    public String getChannelId() {
        return channelId;
    }

    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

}
