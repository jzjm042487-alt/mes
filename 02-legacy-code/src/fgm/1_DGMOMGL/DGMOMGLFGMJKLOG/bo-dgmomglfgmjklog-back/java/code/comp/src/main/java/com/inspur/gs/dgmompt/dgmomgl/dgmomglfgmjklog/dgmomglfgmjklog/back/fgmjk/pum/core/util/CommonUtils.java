package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.pum.core.util;

import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import javax.persistence.Query;
import java.util.List;
import java.util.Map;

/**
 * @author: liuzhengjian
 * @date: 2020/10/10 9:12 下午
 * @description: 这里面方实现类里不方便方的小工具类
 */
public class CommonUtils {

    /**
     * 常量-行政人员-员工组的启用状态的值域
     */
    private static final String EMP_GROUP_ENABLE_VALUE = getParamInfo("员工组的启用状态的值域") != "" ? getParamInfo("组织机构性质值域字符串") : "1,3,4,7,";

    /**
     * 常量-行政人员-员工子组的启用状态的以2开头的值域
     */
    private static final String EMP_SUB_GROUP_ENABLE_VALUE_START_WITH_TWO = getParamInfo("员工子组的启用状态的以2开头的值域") != "" ? getParamInfo("组织机构性质值域字符串") : "26,27,28,2A,2B,2E,2F,";
    /**
     * 常量-行政人员-员工子组的启用状态的以8开头的值域
     */
    private static final String EMP_SUB_GROUP_ENABLE_VALUE_START_WITH_EIGHT = getParamInfo("员工子组的启用状态的以8开头的值域") != "" ? getParamInfo("组织机构性质值域字符串") : "83,85,86,";

    /**
     * @param empGroup:    员工组数据
     * @param empSubGroup: 员工子组数据
     * @return: java.lang.String
     * @author: liuzhengjian
     * @date: 2020/10/10 9:18 下午
     * @description: 校验行政人员是否应该启用逻辑 返回值为1为启用 返回值为0为停用
     */
    public String checkEmpEnableOrDisable(String empGroup, String empSubGroup) {
        // 如果员工组数据在员工组启用值域中 返回1
        if (EMP_GROUP_ENABLE_VALUE.indexOf(empGroup + ",") != -1) {
            return "1";
        }
        // 如果员工组是2 员工子组是启用状态值域中的 返回1
        if ("2".equals(empGroup) && EMP_SUB_GROUP_ENABLE_VALUE_START_WITH_TWO.indexOf(empSubGroup + ",") != -1) {
            return "1";
        }
        // 如果员工组是8 员工子组是启用状态值域中的 返回1
        if ("8".equals(empGroup) && EMP_SUB_GROUP_ENABLE_VALUE_START_WITH_EIGHT.indexOf(empSubGroup + ",") != -1) {
            return "1";
        }
        // 否则返回0
        return "0";
    }

    private static String getParamInfo(String data) {
        String str = "";
        String sql = String.format("SELECT TXT1 FROM DECPARAMEXTEND WHERE TYPE = ?1");
        EntityManager entityManager = SpringBeanUtils.getBean(EntityManager.class);
        Query nativeQuery = entityManager.createNativeQuery(sql);
        nativeQuery.unwrap(SQLQuery.class).setResultTransformer(Transformers.ALIAS_TO_ENTITY_MAP);
        nativeQuery.setParameter(1, data);
        List<Map<String, Object>> resultList = nativeQuery.getResultList();
        if (CollectionUtils.isEmpty(resultList)) {
            return str;
        } else {
            str = resultList.get(0).get("TXT1").toString();
        }
        return str;
    }
}
