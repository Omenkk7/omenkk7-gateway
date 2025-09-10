package cn.bugstack.gateway.datasource;


import java.util.zip.Inflater;

/**
 * @author omenkk7
 * @description  连接接口
 * @create 2025/9/10
 */
public interface Connection {
    /**
     * 发起rpc远程调用接口
     * @param method
     * @param paramterTypes
     * @param paramterNames
     * @param args
     * @return
     */
    Object execute(String method,String[] paramterTypes,String[] paramterNames,Object[] args);
}
