package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.config;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice.SyncDataService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.EmpConvert;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.OrgConvert;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo.SyncOrgBasicInfoInvocationHelper;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.webservice.SyncDataServiceImpl;
import io.iec.edp.caf.rest.RESTEndpoint;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * @author: liuzhengjian
 * @date: 2020/9/22 2:38 下午
 * @description: Rest服务注入配置
 */
@Configuration
@EnableJpaRepositories("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.repository")
@EntityScan({"com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.pojo"})
public class RestServiceConfig {

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.OrgConvert
     * @author: liuzhengjian
     * @date: 2020/9/22 5:36 下午
     * @description: 注入组织-参数对象转换 通过空构造对象 为数据同步服务提供依赖注入
     */
    @Bean
    public OrgConvert dfdqMdmOrgConvertBean() {
        // 返回无参空构造的对象
        return new OrgConvert();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.convert.EmpConvert
     * @author: liuzhengjian
     * @date: 2020/10/2 10:35 上午
     * @description: 注入行政人员-参数对象转换 通过空构造对象 为数据同步服务提供依赖注入
     */
    @Bean
    public EmpConvert dfdqMdmEmpConvertBean() {
        // 返回无参空构造的对象
        return new EmpConvert();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.ValidateUtils
     * @author: liuzhengjian
     * @date: 2020/9/23 3:28 下午
     * @description: 注入校验工具对象
     */
    @Bean
    public ValidateUtils dfdqMdmValidateUtilsBean() {
        // 返回无参空构造的对象
        return new ValidateUtils();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.MapUtils
     * @author: liuzhengjian
     * @date: 2020/9/24 7:49 下午
     * @description: 注入MAP工具类
     */
    @Bean
    public MapUtils dfdqMdmMapUtilsBean() {
        // 返回无参空构造的对象
        return new MapUtils();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.ContextUtil
     * @author: liuzhengjian
     * @date: 2020/9/27 5:15 下午
     * @description: 注入请求上下文工具类
     */
    @Bean
    public ContextUtil dfdqMdmContextUtilBean() {
        // 返回无参空构造的对象
        return new ContextUtil();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.ReflectUtils
     * @author: liuzhengjian
     * @date: 2020/9/29 4:25 下午
     * @description: 反射工具类 主要用于根据属性名获取值
     */
    @Bean
    public ReflectUtils dfdqMdmReflectUtilBean() {
        // 返回无参空构造的对象
        return new ReflectUtils();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util.CommonUtils
     * @author: liuzhengjian
     * @date: 2020/10/10 9:23 下午
     * @description: 公用工具类 这里面方实现类里不方便方的小工具类
     */
    @Bean
    public CommonUtils dfdqMdmCommonUtilsBean() {
        // 返回无参空构造的对象
        return new CommonUtils();
    }

    /**
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.manager.RpcClientManager
     * @author: liuzhengjian
     * @date: 2020/9/24 7:50 下午
     * @description: 注入RPC调用管理
     */
    @Bean
    public RpcClientManager dfdqMdmRpcClientManagerBean() {
        // 返回无参空构造的对象
        return new RpcClientManager();
    }

    /**
     * @param orgConvert: 组织-参数对象转换对象
     * @return: com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.api.webservice.SyncDataService
     * @author: liuzhengjian
     * @date: 2020/9/22 5:39 下午
     * @description: 注入数据同步服务 通过参数构造对象 为接口发布提供依赖注入
     */
    @Bean
    public SyncDataService dfdqMdmSyncDataServiceBean(OrgConvert orgConvert
            , EmpConvert empConvert
            , ValidateUtils validateUtils, MapUtils mapUtil
            , RpcClientManager rpcClientManager
            , ContextUtil contextUtil
            , ReflectUtils reflectUtil
            , CommonUtils commonUtils
            , ErrorInfoRepository errorInfoRepository
            , DecUserTypeToPostRepository decUserTypeToPostRepository
            , DecBfEmployeeSysUserRepository dbsRepository
            , DecWorkConnectionRepository decWorkConnectionRepository) {
        // 返回数据同步服务接口实现类
        return new SyncDataServiceImpl(orgConvert, empConvert, validateUtils, mapUtil, rpcClientManager, contextUtil, reflectUtil, commonUtils, errorInfoRepository, decUserTypeToPostRepository, dbsRepository, decWorkConnectionRepository);
    }

    /**
     * 供 UserInfo 逐条同步等场景使用：在无外层事务下调用 syncOrgBasicInfo，减轻 rollback-only。
     */
    @Bean
    public SyncOrgBasicInfoInvocationHelper syncOrgBasicInfoInvocationHelper(SyncDataService syncDataService) {
        return new SyncOrgBasicInfoInvocationHelper(syncDataService);
    }

    /**
     * @param service: 数据同步服务接口
     * @return: io.iec.edp.caf.rest.RESTEndpoint
     * @author: liuzhengjian
     * @date: 2020/9/22 5:39 下午
     * @description: 将数据同步服务接口发布为REST接口 路径为/jtgk/SyncData
     */
    @Bean
    public RESTEndpoint dfdqMdmRestServiceEndpoint(SyncDataService service) {
        // 返回REST重点对象 发布地址前缀为jtgk
        return new RESTEndpoint("/jtgk/pum/SyncData", service);
    }
}
