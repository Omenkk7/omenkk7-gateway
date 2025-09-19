package cn.bugstack.gateway.authorization;


/**
 * @author omenkk7
 * @description
 * @create 2025/9/18
 */
public interface IAuth {

    boolean validate(String id, String token);
}
