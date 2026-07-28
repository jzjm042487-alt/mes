package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.common;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Author sym 通用方法
 * @name CommonMethod
 * @title null.java
 * @Date 2024:06:19 10:39:06
 **/
public class CommonMethod {
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    /**
     * 返回in语法字符串
     * @return
     */
    public String getDefaultInfo() {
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
            List<Object> values = dynamicResultRows.get(0).getValues();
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

    /**
     * 返回字符串集合
     * @return
     */
    public List<String> getDefaultCKIdToList() {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " MOMWAREHOUSEID " +
                " FROM DGMOMPTDGMOMGLLXRYFZXX " +
                " WHERE MOMDATASTATE = 0 " +
                " AND ID = '" + userId + "' ");
        List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(sb.toString());
        List<String> res = new ArrayList<>();
        if (!CollectionUtils.isEmpty(dynamicResultRows)) {
            List<Object> values = dynamicResultRows.get(0).getValues();
            for (Object value : values) {
                String s = (String) value;
                if (s == null) {
                    return res;
                }
                if (!s.contains(",")) {
                    res.add(s);
                } else {
                    res = Arrays.asList(s.split(","));
                }
            }
        }
        return res;
    }
}
