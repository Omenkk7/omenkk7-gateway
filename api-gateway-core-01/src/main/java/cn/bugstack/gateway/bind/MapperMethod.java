package cn.bugstack.gateway.bind;


import cn.bugstack.gateway.mapping.HttpCommandType;
import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.GatewaySession;


import java.lang.reflect.Method;
import java.util.Map;

/**
 * @author omenkk7
 * @description
 * HTTP方法路由 ：根据HTTP请求类型（GET、POST、PUT、DELETE）进行分发
 * 调用委托 ：将具体的执行委托给 GatewaySession 的相应方法
 * 统一入口 ：作为所有HTTP请求的统一处理入口点
 * @create 2025/9/9
 */
public class MapperMethod {

    private String methodName;
    private final HttpCommandType command;


    public MapperMethod(String uri, Method method, Configuration configuration) {
        HttpStatement httpStatement = configuration.getHttpStatement(uri);
        this.methodName=httpStatement.getMethodName();
        this.command=httpStatement.getHttpCommandType();
    }


    //调度
    public Object execute(GatewaySession gatewaySession, Map<String,Object> params) {
        Object res=null;
        switch (command){
            case GET:
                res=gatewaySession.get(methodName,params);
                break;
            case POST:
                break;
            case PUT:
                break;
            case DELETE:
                break;
            default:
                throw new RuntimeException("Unknown execution method for: " + command);

        }
        return res;

    }
}
