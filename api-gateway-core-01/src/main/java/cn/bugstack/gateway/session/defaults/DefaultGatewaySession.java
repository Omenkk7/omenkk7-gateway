package cn.bugstack.gateway.session.defaults;


import cn.bugstack.gateway.bind.IGenericReference;
import cn.bugstack.gateway.datasource.Connection;
import cn.bugstack.gateway.datasource.DataSource;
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
    private String uri;
    private DataSource dataSource;

    public DefaultGatewaySession(Configuration configuration,String uri,DataSource dataSource) {
        this.configuration = configuration;
        this.uri=uri;
        this.dataSource=dataSource;

    }


    /**
     * 执行rpc远程调用,并且返回结果
     *
     * @param methodName
     * @param parameter
     * @return 远程方法调用返回结果
     */
    @Override
    public Object get(String methodName, Object parameter) {

        Connection connection = dataSource.getConnection();
        return connection.execute(methodName, new String[]{"java.lang.String"}, new String[]{"name"}, new Object[]{parameter});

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
