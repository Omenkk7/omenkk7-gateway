package cn.bugstack.gateway.bind;


import java.util.Map;

/**
 * @author omenkk7
 * @description 统一泛化调用接口
 * @create 2025/8/7
 */
public interface IGenericReference {
  Object $invoke(Map<String,Object> map);
}
