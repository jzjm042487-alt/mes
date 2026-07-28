package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import io.iec.edp.caf.sysmanager.api.data.user.User;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * @Author sym
 * @name CommonMethods
 * @title null.java
 * @Date 2024:05:14 10:21:11
 **/
public class CommonMethods {

    //定义一个Predicate函数
    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    /**
     * 获取默认仓库信息
     *
     * @return
     */
    public String getDefaultCJInfo() {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " MOMWAREHOUSEID " +
                " FROM DGMOMPTDGMOMGLLXRYFZXX " +
                " WHERE MOMDATASTATE = 0 " +
                " AND ID = '" + userId + "' ");
        List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(sb.toString());
        String resStr = "";
        if (dynamicResultRows.size() > 0) {
            ArrayList<Object> values = dynamicResultRows.get(0).getValues();
            for (Object value : values) {
                String s = (String) value;
                if (s == null) {
                    return "";
                }
                if (!s.contains(",")) {
                    resStr = resStr + "'" + s + "',";
                } else {
                    String[] split = s.split(",");
                    for (String a : split) {
                        resStr = resStr + "'" + a + "',";
                    }
                }
            }
        }
        return "".equals(resStr) ? resStr : resStr.substring(0, resStr.length() - 1);
    }


    public String getDefaultFactoryId() {
        DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
        DataPermissionQueryFilter x = null;
        String dataAuthResultFilter = "";
//        if (IpConfig.getIp().equals("10.81.132.33") || IpConfig.getIp().equals("10.81.132.30") || IpConfig.getIp().equals("192.168.31.160")) {
        x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
//        } else {
//            x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "通过当前登录用户所属工厂过滤");
//        }
        dataAuthResultFilter = x.getDataAuthResultFilter();
        return dataAuthResultFilter;
    }

    public String getUserNameById(String userId) {
        UserManager userManager = SpringBeanUtils.getBean(UserManager.class);
        User user = userManager.getUser(userId);
        return user == null ? "" : user.getName();
    }
}
