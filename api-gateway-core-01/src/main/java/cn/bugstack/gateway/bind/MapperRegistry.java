package cn.bugstack.gateway.bind;


import cn.bugstack.gateway.mapping.HttpStatement;
import cn.bugstack.gateway.session.Configuration;
import cn.bugstack.gateway.session.GatewaySession;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.ApplicationConfig;
import org.apache.dubbo.config.ReferenceConfig;
import org.apache.dubbo.config.RegistryConfig;
import org.apache.dubbo.config.bootstrap.DubboBootstrap;
import org.apache.dubbo.config.utils.ReferenceConfigCache;
import org.apache.dubbo.rpc.service.GenericService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

/**
 * @author omenkk7
 * @description RPC泛化代理注册器
 * 构建Dubbo服务  获取动态代理对象
 * @create 2025/8/7
 */
@Slf4j
public class MapperRegistry {


    private final Configuration configuration;

    public MapperRegistry(Configuration configuration){
        this.configuration=configuration;
    }

    private final Logger logger = LoggerFactory.getLogger(MapperRegistry.class);



    //
    public final Map<String, MapperProxyFactory> knownMapper =new HashMap<>();


//    //获取cglib动态代理对象(实现统一泛化调用接口和调用方法动态生成的接口)
//    public IGenericReference getGenericReference(String methodName){
//        System.out.println("=====================获取动态代理对象=========================");
//        MapperProxyFactory mapperProxyFactory = knownMapper.get(methodName);
//        if (mapperProxyFactory == null) {
//            throw new RuntimeException("Type " + methodName + " is not known to the MapperRegistry.");
//        }
//        IGenericReference iGenericReference = mapperProxyFactory.newInstance(methodName);
//        return iGenericReference;
//
//    }




//    /**
//     * addGenericReference方法通过configuration对象获取Dubbo配置信息，初始化并注册服务到knownGenericReferences映射中。
//     * 后续请求只需通过getGenericReference方法从工厂获取代理对象即可调用RPC服务。这种设计实现了配置与调用的分离，提高了系统的可维护性和扩展性。
//     */
//
//    /**
//     * 注册泛化调用服务
//     * 1. 获取Dubbo应用配置
//     * 2. 初始化Dubbo服务
//     * 3. 创建并缓存代理工厂
//     * @param application 应用名称
//     * @param interfaceName 接口全限定名
//     * @param methodName 方法名称
//     */
//    public void addGenericReference(String application, String interfaceName, String methodName) {
////        //通过应用名称获取 ApplicationConfig信息
////        ApplicationConfig applicationConfig = configuration.getApplicationConfig(application);
////        //通过应用名称获取注册中心配置信息
////        RegistryConfig registryConfig = configuration.getRegistryConfig(application);
////        //通过接口全限定名获取泛化调用接口配置
////        ReferenceConfig<GenericService> referenceConfig = configuration.getReferenceConfig(interfaceName);
////        //Dubbo服务构建器
////        DubboBootstrap bootstrap=DubboBootstrap.getInstance();
////        //构建Dubbo服务
////        bootstrap
////                .application(applicationConfig)
////                .registry(registryConfig)
////                .reference(referenceConfig)
////                .start();
////
////        ReferenceConfigCache cache = ReferenceConfigCache.getCache();
////        //获取泛化调用服务
////        GenericService genericService = cache.get(referenceConfig);
////        //创建并且保存泛化工厂
////        knownGenericReferences.put(methodName,new MapperProxyFactory(genericService));
//        // 获取基础服务（创建成本较高，内存存放获取）
//logger.debug("=======================注册泛化调用服务=======================");
//        ApplicationConfig applicationConfig = configuration.getApplicationConfig(application);
//        RegistryConfig registryConfig = configuration.getRegistryConfig(application);
//        ReferenceConfig<GenericService> reference = configuration.getReferenceConfig(interfaceName);
//        // 构建Dubbo服务
//        DubboBootstrap bootstrap = DubboBootstrap.getInstance();
//        bootstrap.application(applicationConfig).registry(registryConfig).reference(reference).start();
//        // 获取泛化调用服务
//        ReferenceConfigCache cache = ReferenceConfigCache.getCache();
//        GenericService genericService = cache.get(reference);
//        // 创建并保存泛化工厂
//        knownMapper.put(methodName, new MapperProxyFactory(genericService));
//    }


    //==============================================================
    //添加构建Mapper所需的信息
    public void addMapper(HttpStatement httpStatement) {
        String uri = httpStatement.getUri();
        if (hasMapper(uri)) {
            throw new RuntimeException("Uri " + uri + " is already known to the MapperRegistry.");
        }
        knownMapper.put(uri,new MapperProxyFactory(uri));
        //保存接口映射信息
        configuration.addHttpStatement(httpStatement);
    }

    public IGenericReference getMapper(String uri, GatewaySession gatewaySession) {
      final   MapperProxyFactory mapperProxyFactory = knownMapper.get(uri);
     if(mapperProxyFactory==null){
         throw new RuntimeException("Uri " + uri + " is not known to the MapperRegistry.");
     }
        IGenericReference iGenericReference = mapperProxyFactory.newInstance(gatewaySession);
 try{
     return iGenericReference;
 }catch (Exception e){
     throw new RuntimeException("Error getting mapper instance. Cause: " + e, e);
 }
    }

    public <T> boolean hasMapper(String uri){
        return knownMapper.containsKey(uri);
    }
}


