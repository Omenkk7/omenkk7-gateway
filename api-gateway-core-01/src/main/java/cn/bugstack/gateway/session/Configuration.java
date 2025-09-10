package cn.bugstack.gateway.session;

import cn.bugstack.gateway.bind.MapperRegistry;
import cn.bugstack.gateway.bind.IGenericReference;
import cn.bugstack.gateway.mapping.HttpStatement;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.rpc.service.GenericService;
import java.util.HashMap;
import java.util.Map;

/**
 * @author omenkk7
 * @description  贯穿会话周期，存放代理对象，服务配置信息
 * @create 2025/8/7
 */
public class Configuration {

    private final MapperRegistry mapperRegistry =new MapperRegistry(this);

    final String gatewayName="api-gateway-test";
    //接口信息存储集合
    private final Map<String,HttpStatement> httpStatements=new HashMap();
    //rpc应用服务配置项
    private final Map<String,ApplicationConfig> applicationConfigMap =new HashMap<>();
    //rpc注册中心配置项
    private final Map<String,RegistryConfig> registryConfigMap=new HashMap<>();
    //rpc泛化服务配置
    private final Map<String,ReferenceConfig<GenericService>> referenceConfigMap=new HashMap<>();

    /**
     * GenericService 是Dubbo提供的泛化接口
     */
    public Configuration(){

        ApplicationConfig application = new ApplicationConfig();
        application.setName("api-gateway-test");
        application.setQosEnable(false);

        RegistryConfig registry = new RegistryConfig();
        registry.setAddress("zookeeper://127.0.0.1:2181");
        registry.setRegister(false);

        ReferenceConfig<GenericService> reference = new ReferenceConfig<>();
        reference.setInterface("cn.bugstack.gateway.rpc.IActivityBooth");
        reference.setVersion("1.0.0");
        reference.setGeneric("true");

        applicationConfigMap.put("api-gateway-test", application);
        registryConfigMap.put("api-gateway-test", registry);
        referenceConfigMap.put("cn.bugstack.gateway.rpc.IActivityBooth", reference);



    }



    public ApplicationConfig getApplicationConfig(String applicationName) {
        return applicationConfigMap.get(applicationName);
    }

    public RegistryConfig getRegistryConfig(String applicationName) {
        return registryConfigMap.get(applicationName);
    }

    public ReferenceConfig<GenericService> getReferenceConfig(String interfaceName) {
        return referenceConfigMap.get(interfaceName);
    }


//---
    /**
     * RPC服务注册
     */
    public void addMapper(HttpStatement httpStatement){
        mapperRegistry.addMapper(httpStatement);
    }

    /**
     * 获取gc代理对象
     * @param uri
     * @param gatewaySession
     * @return
     */

    public IGenericReference getMapper(String uri,GatewaySession gatewaySession){
      return mapperRegistry.getMapper(uri,gatewaySession);
    }

    public void addHttpStatement(HttpStatement httpStatement){
        httpStatements.put(httpStatement.getUri(),httpStatement);
    }

    public HttpStatement getHttpStatement(String uri){
        return httpStatements.get(uri);
    }

}
