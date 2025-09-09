package cn.bugstack.gateway.bind;

import com.sun.scenario.effect.impl.sw.sse.SSEBlend_SRC_OUTPeer;
import net.sf.cglib.proxy.MethodInterceptor;
import net.sf.cglib.proxy.MethodProxy;
import org.apache.dubbo.rpc.service.GenericService;

import java.lang.reflect.Method;

/**
 * @author omenkk7
 * @description 泛化调用静态代理  实现了MethodInterceptor，对方法调用进行拦截，从而实现泛化调用内部逻辑
 * 是代理逻辑的真正实现，但不是真正的代理
 * 封装拦截后的逻辑，调用genericService 进行真正逻辑实现
 * @create 2025/8/7s
 */

//实现了MethodInterceptor 成为拦截器
public class GenericReferenceProxy implements MethodInterceptor{

//泛化调用服务
    private final GenericService genericService;
//RPC泛化调用方法名
    private final String methodName;


    public GenericReferenceProxy(GenericService genericService, String methodName) {
        this.genericService = genericService;
        this.methodName = methodName;
    }


    @Override
    public Object intercept(Object obj, Method method, Object[] args, MethodProxy methodProxy) throws Throwable {
        System.out.println("=======================静态代理对象远程调用========================= GenericReferenceProxy ");
        //方法名  参数类型集合   参数值集合
        //方法参数类型值集合
        Class<?>[] parameterTypes = method.getParameterTypes();
        //获取方法参数值的全类名字符串集合
        String[] parameters = new String[parameterTypes.length];
        for (int i = 0; i < parameterTypes.length; i++) {
            parameters[i] = parameterTypes[i].getName();
        }
    return genericService.$invoke(methodName,parameters,args);
    }
}
