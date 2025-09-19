package cn.bugstack.gateway.session.defaults;


import cn.bugstack.gateway.datasource.Connection;
import cn.bugstack.gateway.datasource.DataSource;
import cn.bugstack.gateway.datasource.DataSourceFactory;
import cn.bugstack.gateway.datasource.unpooled.UnpooledDataSourceFactory;
import cn.bugstack.gateway.executor.Executor;
import cn.bugstack.gateway.executor.SimpleExecutor;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.GatewaySession;
import cn.bugstack.gateway.session.GatewaySessionFactory;
import jdk.nashorn.internal.runtime.regexp.joni.Config;

/**
 * @author omenkk7
 * @description 网关会话生成工厂
 * @create 2025/9/9
 */
public class DefaultGatewaySessionFactory implements GatewaySessionFactory {

  private final Configuration configuration;
    public DefaultGatewaySessionFactory( Configuration configuration) {
        this.configuration=configuration;
    }

    @Override
    public GatewaySession openSession(String uri) {
        //注册数据源工厂，进行数据源构建和获取
        DataSourceFactory dataSourceFactory=new UnpooledDataSourceFactory();
        dataSourceFactory.setDataSourceConfiguration(configuration,uri);
        DataSource dataSource = dataSourceFactory.getDataSource();
        //创建执行器
        Executor executor = configuration.newExecutor(dataSource.getConnection());
        //生成会话(携带数据源服务)
       return new DefaultGatewaySession(configuration,uri,executor);
    }


}
