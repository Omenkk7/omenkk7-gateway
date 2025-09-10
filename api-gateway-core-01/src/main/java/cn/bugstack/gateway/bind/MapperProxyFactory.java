package cn.bugstack.gateway.bind;


import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.GatewaySession;
import lombok.extern.slf4j.Slf4j;
import net.sf.cglib.core.Signature;
import net.sf.cglib.proxy.Enhancer;
import org.objectweb.asm.Type;
import net.sf.cglib.proxy.InterfaceMaker;
import org.apache.dubbo.rpc.service.GenericService;

/**
 * @author omenkk7
 * @description 泛化调用静态代理工厂
 * 负责动态代理对象的构建，以及拥有 uri uri-动态代理对象的引用
 * 由GenericReference调度
 * @create 2025/8/7
 */
@Slf4j
public class MapperProxyFactory {


//方法uri
    private String uri;

    public MapperProxyFactory(String uri) {
        this.uri = uri;
    }

    public final Map<String,IGenericReference> genericReferenceCache=new ConcurrentHashMap<>();



//    public IGenericReference newInstance(String method){
//        System.out.println("======================================获取动态代理对象中===================方法:"+method);
//        return genericReferenceCache.computeIfAbsent(method, new Function<String, IGenericReference>() {
//            @Override
//            public IGenericReference apply(String k) {
////                System.out.println("======");
////                //创建泛化调用静态代理
////                GenericReferenceProxy genericReferenceProxy=new GenericReferenceProxy(genericService,method);
////                //动态创建接口工具类
////                InterfaceMaker interfaceMaker = new InterfaceMaker();
////interfaceMaker.add(new Signature(method,Type.getType(String.class),new Type[]{Type.getType(String.class)}),null);
////                Class<?> interfaceClass= interfaceMaker.create();
////                //动态生成代理类
////                Enhancer enhancer=new Enhancer();
////                //设置代理类的父类为Object类
////                enhancer.setSuperclass(Object.class);
////                //令代理类实现统一泛化调用接口和动态生成的接口()
////                enhancer.setInterfaces(new Class[]{IGenericReference.class,interfaceClass});
////                //为动态代理类设置方法调用的拦截器
////                enhancer.setCallback(genericReferenceProxy);
////                return (IGenericReference) enhancer.create();
//                    // 泛化调用
//                    GenericReferenceProxy genericReferenceProxy = new GenericReferenceProxy(genericService, method);
//                    // 创建接口
//                    InterfaceMaker interfaceMaker = new InterfaceMaker();
//                    interfaceMaker.add(new Signature(method, Type.getType(String.class), new Type[]{Type.getType(String.class)}), null);
//                    Class<?> interfaceClass = interfaceMaker.create();
//                    // 代理对象
//                    Enhancer enhancer = new Enhancer();
//                    enhancer.setSuperclass(Object.class);
//                    // IGenericReference 统一泛化调用接口
//                    // interfaceClass    根据泛化调用注册信息创建的接口，建立 http -> rpc 关联
//                    enhancer.setInterfaces(new Class[]{IGenericReference.class, interfaceClass});
//                    enhancer.setCallback(genericReferenceProxy);
//                    return (IGenericReference) enhancer.create();
//            }
//        });
//    }

    //构建代理对象
    public IGenericReference newInstance(GatewaySession gatewaySession){
        return genericReferenceCache.computeIfAbsent(uri, new Function<String, IGenericReference>() {
            @Override
            public IGenericReference apply(String s) {
               log.info("正在获取配置信息，准备构建代理对象......");
                HttpStatement httpStatement = gatewaySession.getConfiguration().getHttpStatement(uri);
                log.info("获取配置信息成功,配置信息:{},进行构建中......",httpStatement);
                MapperProxy mapperProxy=new MapperProxy(gatewaySession,uri);
               InterfaceMaker interfaceMaker=new InterfaceMaker();
               interfaceMaker.add(new Signature(httpStatement.getMethodName(),Type.getType(String.class), new Type[]{Type.getType(String.class)}), null);
                Class<?> interfaceClass = interfaceMaker.create();
                Enhancer enhancer=new Enhancer();
                enhancer.setSuperclass(Object.class);
                //实现方法接口和泛化调用接口
                enhancer.setInterfaces(new Class[]{IGenericReference.class,interfaceClass});
                enhancer.setCallback(mapperProxy);
                return (IGenericReference)enhancer.create();
            }
        });
    }



}
