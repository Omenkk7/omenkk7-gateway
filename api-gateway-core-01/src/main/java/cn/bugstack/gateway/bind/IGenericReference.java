package cn.bugstack.gateway.bind;


import cn.bugstack.gateway.executor.result.SessionResult;

import java.util.Map;

/**
 * @author omenkk7
 * @description 统一泛化调用接口
 * @create 2025/8/7
 */
public interface IGenericReference {
  SessionResult $invoke(Map<String,Object> map);
}
