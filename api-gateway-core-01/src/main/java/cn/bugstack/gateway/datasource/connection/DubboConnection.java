package cn.bugstack.gateway.datasource.connection;


import cn.bugstack.gateway.mapping.HttpStatement;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.config.bootstrap.DubboBootstrap;
import org.apache.dubbo.config.utils.ReferenceConfigCache;
import org.apache.dubbo.rpc.service.GenericService;

import cn.bugstack.gateway.datasource.Connection;
import java.sql.Ref;

/**
 * @author omenkk7
 * @description Dubbo连接
 * 根据配置信息生成且保存genericService及其调用逻辑
 * @create 2025/9/10
 */
public class DubboConnection implements Connection {


    private GenericService genericService;

    public DubboConnection (ApplicationConfig applicationConfig, RegistryConfig registryConfig, ReferenceConfig<GenericService> referenceConfig){

        DubboBootstrap dubboBootstrap=DubboBootstrap.getInstance();
        dubboBootstrap.application(applicationConfig).registry(registryConfig).reference(referenceConfig).start();
        ReferenceConfigCache cache = ReferenceConfigCache.getCache();
        this.genericService= cache.get(referenceConfig);

    }


    /**
     * 发起Dubbp泛化调用
     *
     * @param methodName 远程方法名
     * @param paramterTypes 字段类型全限定名
     * @param paramterNames 字段名
     * @param args 参数
     * @return
     */
    @Override
    public Object execute(String methodName, String[] paramterTypes, String[] paramterNames, Object[] args) {
        Object result = genericService.$invoke(methodName, paramterTypes, args);
        return result;
    }
}
