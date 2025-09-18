package cn.bugstack.gateway.bind;


import cn.bugstack.gateway.mapping.HttpCommandType;
import cn.bugstack.gateway.session.GatewaySession;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author omenkk7
 * @description 映射代理调用 懒加载机制
 * @create 2025/9/9
 */
public class MapperProxy implements MethodInterceptor {
//网关会话服务引用
private GatewaySession gatewaySession;
//uri
private final String uri;

    public MapperProxy(GatewaySession gatewaySession,String uri) {
        this.gatewaySession = gatewaySession;
        this.uri=uri;
    }


    //拦截方法
    @Override
    public Object intercept(Object o, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
        //获取方法mapper配置
     MapperMethod mapperMethod=new MapperMethod(uri,method,gatewaySession.getConfiguration());

     return mapperMethod.execute(gatewaySession,(Map<String, Object>) args[0]);


    }

    public HttpCommandType getHttpCommandType(String uri,GatewaySession gatewaySession){
        return gatewaySession.getConfiguration().getHttpStatement(uri).getHttpCommandType();
    }
}
