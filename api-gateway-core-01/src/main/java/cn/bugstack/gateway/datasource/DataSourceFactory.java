package cn.bugstack.gateway.datasource;


import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;

/**
 * @author omenkk7
 * @description 生成数据源，注入数据源配置的数据源工厂
 * @create 2025/9/11
 */
public interface DataSourceFactory {

    /**
     * 根据uri和configuration注入数据源信息
     * @param configuration
     * @param uri
     */
    public void setDataSourceConfiguration(Configuration configuration, String uri);

    DataSource getDataSource();
}
