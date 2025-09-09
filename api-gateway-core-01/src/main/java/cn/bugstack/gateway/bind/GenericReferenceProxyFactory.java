package cn.bugstack.gateway.bind;


import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;

import jdk.management.resource.ResourceType;
import net.sf.cglib.core.Signature;
import net.sf.cglib.proxy.Enhancer;
import org.objectweb.asm.Type;
import net.sf.cglib.proxy.InterfaceMaker;
import org.apache.dubbo.rpc.service.GenericService;

/**
 * @author omenkk7
 * @description 泛化调用静态代理工厂
 * 根据 Dubbo服务实现动态代理对象的构建
 * @create 2025/8/7
 */
public class GenericReferenceProxyFactory {



    private final GenericService genericService;


    //代理对象集合
    private final Map<String, IGenericReference> genericReferenceCache = new ConcurrentHashMap<>();


    public GenericReferenceProxyFactory( GenericService genericService){
        this.genericService=genericService;
    }



    public IGenericReference newInstance(String method){
        System.out.println("======================================获取动态代理对象中===================方法:"+method);
        return genericReferenceCache.computeIfAbsent(method, new Function<String, IGenericReference>() {
            @Override
            public IGenericReference apply(String k) {
//                System.out.println("======");
//                //创建泛化调用静态代理
//                GenericReferenceProxy genericReferenceProxy=new GenericReferenceProxy(genericService,method);
//                //动态创建接口工具类
//                InterfaceMaker interfaceMaker = new InterfaceMaker();
//interfaceMaker.add(new Signature(method,Type.getType(String.class),new Type[]{Type.getType(String.class)}),null);
//                Class<?> interfaceClass= interfaceMaker.create();
//                //动态生成代理类
//                Enhancer enhancer=new Enhancer();
//                //设置代理类的父类为Object类
//                enhancer.setSuperclass(Object.class);
//                //令代理类实现统一泛化调用接口和动态生成的接口()
//                enhancer.setInterfaces(new Class[]{IGenericReference.class,interfaceClass});
//                //为动态代理类设置方法调用的拦截器
//                enhancer.setCallback(genericReferenceProxy);
//                return (IGenericReference) enhancer.create();
                    // 泛化调用
                    GenericReferenceProxy genericReferenceProxy = new GenericReferenceProxy(genericService, method);
                    // 创建接口
                    InterfaceMaker interfaceMaker = new InterfaceMaker();
                    interfaceMaker.add(new Signature(method, Type.getType(String.class), new Type[]{Type.getType(String.class)}), null);
                    Class<?> interfaceClass = interfaceMaker.create();
                    // 代理对象
                    Enhancer enhancer = new Enhancer();
                    enhancer.setSuperclass(Object.class);
                    // IGenericReference 统一泛化调用接口
                    // interfaceClass    根据泛化调用注册信息创建的接口，建立 http -> rpc 关联
                    enhancer.setInterfaces(new Class[]{IGenericReference.class, interfaceClass});
                    enhancer.setCallback(genericReferenceProxy);
                    return (IGenericReference) enhancer.create();
            }
        });
    }



}
