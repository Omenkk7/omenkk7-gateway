package cn.bugstack.gateway.session;


import cn.bugstack.gateway.bind.IGenericReference;
import jdk.nashorn.internal.runtime.regexp.joni.Config;

import java.util.Map;

/**
 * @author omenkk7
 * @description 网关会话服务
 * @create 2025/9/9
 */
public interface GatewaySession {
    /**
     * rpc调用
     * @param methodName
     * @param parameters
     * @return 远程方法调用返回结果
     */
    Object get(  String methodName, Map<String,Object> parameters);

    /**
     * 获取代理对象
     * @param uri
     * @return GC代理对象
     */
    IGenericReference getMapper(String uri);

    /**
     * 获取配置信息
     * @return 配置信息体
     */
    Configuration getConfiguration();
}
