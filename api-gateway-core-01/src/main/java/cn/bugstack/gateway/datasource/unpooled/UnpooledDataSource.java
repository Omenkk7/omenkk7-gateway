package cn.bugstack.gateway.datasource.unpooled;


import cn.bugstack.gateway.datasource.Connection;
import cn.bugstack.gateway.datasource.DataSource;
import cn.bugstack.gateway.datasource.DataSourceType;
import cn.bugstack.gateway.datasource.connection.DubboConnection;
import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.rpc.service.GenericService;

import javax.xml.crypto.Data;

/**
 * @author omenkk7
 * @description 无池化连接池，连接池应该掌握一次连接所需的资源，并且对Connection的生成进行调度
 * 生成连接的逻辑实现
 * @create 2025/9/10
 */
public class UnpooledDataSource implements DataSource {


    //所掌握资源
    private Configuration configuration;

    private HttpStatement httpStatement;

    private DataSourceType dataSourceType;
    @Override
    public Connection getConnection() {
        switch(dataSourceType){
            case Dubbo:
                //获取配置信息
                String application = httpStatement.getApplication();
                String interfaceName = httpStatement.getInterfaceName();
                //获取泛化调用服务所需信息
                ApplicationConfig applicationConfig = configuration.getApplicationConfig(application);
                RegistryConfig registryConfig = configuration.getRegistryConfig(application);
                ReferenceConfig<GenericService> referenceConfig = configuration.getReferenceConfig(interfaceName);
                //创建连接对象
                return new DubboConnection(applicationConfig,registryConfig,referenceConfig);

            default:
                break;
        }
        throw new RuntimeException("DataSourceType：" + dataSourceType + "没有对应的数据源实现");
    }


    public void setConfiguration(Configuration configuration) {
        this.configuration = configuration;
    }

    public void setHttpStatement(HttpStatement httpStatement) {
        this.httpStatement = httpStatement;
    }

    public void setDatasourceType(DataSourceType datasourceType) {
        this.dataSourceType = datasourceType;
    }
}
