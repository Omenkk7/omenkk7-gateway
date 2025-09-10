package cn.bugstack.gateway.session.defaults;


import cn.bugstack.gateway.bind.IGenericReference;
import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.GatewaySession;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.config.bootstrap.DubboBootstrap;
import org.apache.dubbo.config.utils.ReferenceConfigCache;
import org.apache.dubbo.rpc.service.GenericService;

/**
 * @author omenkk7
 * @description 网关会话服务
 * @create 2025/9/9
 */
public class DefaultGatewaySession implements GatewaySession {

    private Configuration configuration;

    public DefaultGatewaySession(Configuration configuration) {
        this.configuration = configuration;

    }


    /**
     * 执行rpc远程调用,并且返回结果
     *
     * @param uri
     * @param parameter
     * @return 远程方法调用返回结果
     */
    @Override
    public Object get(String uri, Object parameter) {
        HttpStatement httpStatement = configuration.getHttpStatement(uri);
        String application = httpStatement.getApplication();
        String interfaceName = httpStatement.getInterfaceName();
        RegistryConfig registryConfig = configuration.getRegistryConfig(application);
        ApplicationConfig applicationConfig = configuration.getApplicationConfig(application);
        ReferenceConfig<GenericService> referenceConfig = configuration.getReferenceConfig(interfaceName);
        DubboBootstrap dubboBootstrap= DubboBootstrap.getInstance();

        dubboBootstrap.application(applicationConfig).registry(registryConfig).reference(referenceConfig).start();

        ReferenceConfigCache cache = ReferenceConfigCache.getCache();
        GenericService genericService = cache.get(referenceConfig);
       return  genericService.$invoke(httpStatement.getMethodName(), new String[]{"java.lang.String"}, new Object[]{"小傅哥"} );


    }

    /**
     * 获取代理对象
     *
     * @param uri
     * @return GC代理对象
     */
    @Override
    public IGenericReference getMapper(String uri) {
return configuration.getMapper(uri,this);

    }

    /**
     * 获取配置信息
     *
     * @return 配置信息体
     */
    @Override
    public Configuration getConfiguration() {
        return configuration;
    }
}
