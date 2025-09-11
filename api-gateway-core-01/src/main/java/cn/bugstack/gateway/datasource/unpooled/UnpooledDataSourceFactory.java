package cn.bugstack.gateway.datasource.unpooled;


import cn.bugstack.gateway.datasource.DataSource;
import cn.bugstack.gateway.datasource.DataSourceFactory;
import cn.bugstack.gateway.datasource.DataSourceType;
import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;

/**
 * @author omenkk7
 * @description
 * @create 2025/9/11
 */
public class UnpooledDataSourceFactory implements DataSourceFactory {

    protected UnpooledDataSource dataSource;


    public UnpooledDataSourceFactory() {
        this.dataSource=new UnpooledDataSource();
    }

    @Override
    public void setDataSourceConfiguration(Configuration configuration, String uri) {
        dataSource.setConfiguration(configuration);
        dataSource.setHttpStatement(configuration.getHttpStatement(uri));
        dataSource.setDatasourceType(DataSourceType.Dubbo);
    }

    @Override
    public DataSource getDataSource() {

        return dataSource;
    }
}
