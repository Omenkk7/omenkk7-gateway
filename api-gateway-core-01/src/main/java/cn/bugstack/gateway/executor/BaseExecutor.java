package cn.bugstack.gateway.executor;


import cn.bugstack.gateway.datasource.Connection;
import cn.bugstack.gateway.executor.result.GatewayResult;
import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.type.SimpleTypeRegistry;
import com.alibaba.fastjson.JSON;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sun.management.jdp.JdpException;

import java.util.Map;

/**
 * @author omenkk7
 * @description 执行器基类，规范执行器基本行为
 * @create 2025/9/12
 */
public abstract  class BaseExecutor implements Executor {


    private Logger logger = LoggerFactory.getLogger(BaseExecutor.class);

    //配置
    protected Configuration configuration;
    //连接对象
    protected Connection connection;

    public BaseExecutor(Configuration configuration, Connection connection) {
        this.configuration = configuration;
        this.connection = connection;
    }

   public  GatewayResult exec(HttpStatement httpStatement, Map<String,Object> requestObj){
//获取方法名，参数类型，参数值，交给具体的执行器类去执行TODO
       String methodName = httpStatement.getMethodName();
       String parameterType = httpStatement.getParameterType();
       String[] parameterTypes = new String[]{parameterType};
       Object[] args = SimpleTypeRegistry.isSimpleType(parameterType) ? requestObj.values().toArray() : new Object[]{requestObj};

       //调用
       logger.info("执行调用 method：{}#{}.{}({}) args：{}", httpStatement.getApplication(), httpStatement.getInterfaceName(), httpStatement.getMethodName(), JSON.toJSONString(parameterTypes), JSON.toJSONString(args));
       try{
           Object data = doExec(methodName, parameterTypes, args);
         return  GatewayResult.buildSuccess(data);
       }catch (Exception e){
           return GatewayResult.buildError(e.getMessage());
       }

       //构建结果



   }

    public abstract Object doExec (String methodName,String[] parameterTypes,Object[] args);







}
