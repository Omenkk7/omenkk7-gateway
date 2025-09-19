package cn.bugstack.gateway.mapping;


/**
 * @author omenkk7
 * @description 网关接口映射信息
 * @create 2025/9/9
 */
public class HttpStatement {
    //应用名称
    private String application;
    //要转化的接口类型
    private String interfaceName;
    //方法名
    private String methodName;
    // 参数类型
    private String parameterType;
    //接口
    private String uri;
    //接口类型
    private HttpCommandType httpCommandType;
    //是否需要鉴权 true=是 false=否
    private boolean auth;

    public HttpStatement(String application, String interfaceName, String methodName, String parameterType, String uri, HttpCommandType httpCommandType,boolean auth) {
        this.application = application;
        this.interfaceName = interfaceName;
        this.methodName = methodName;
        this.parameterType = parameterType;
        this.uri = uri;
        this.httpCommandType = httpCommandType;
        this.auth=auth;
    }

    public String getApplication() {
        return application;
    }

    public String getInterfaceName() {
        return interfaceName;
    }

    public String getMethodName() {
        return methodName;
    }

    public String getUri() {
        return uri;
    }

    public HttpCommandType getHttpCommandType() {
        return httpCommandType;
    }

    public String getParameterType() {
        return parameterType;
    }

    public boolean getAuth(){return auth;}



}
