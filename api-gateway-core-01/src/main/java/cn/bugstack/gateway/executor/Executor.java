package cn.bugstack.gateway.executor;


import cn.bugstack.gateway.executor.result.SessionResult;
import cn.bugstack.gateway.mapping.HttpStatement;

import java.util.Map;

/**
 * @author omenkk7
 * @description 执行器接口
 * @create 2025/9/12
 */
public interface Executor {

    SessionResult exec(HttpStatement httpStatement, Map<String,Object> requestObj);

}
