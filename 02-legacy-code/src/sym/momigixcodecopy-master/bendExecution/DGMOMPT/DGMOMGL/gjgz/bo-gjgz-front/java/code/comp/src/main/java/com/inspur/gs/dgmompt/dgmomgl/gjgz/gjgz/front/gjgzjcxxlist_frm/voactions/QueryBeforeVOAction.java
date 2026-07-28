package com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.front.gjgzjcxxlist_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class QueryBeforeVOAction extends BeforeQueryAction {

    public QueryBeforeVOAction(QueryContext context) {
        super(context);
    }


    @Override
    public void execute() {
        DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
        DataPermissionQueryFilter x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
        String sql = x.getDataAuthResultFilter();
  /*      // 正则表达式匹配 IN 子句中的内容
        String regex = "IN\\s*\\(\\s*'([^']*)'(?:\\s*,\\s*'([^']*)')*\\)";

        // 创建 Pattern 和 Matcher
        Pattern pattern = Pattern.compile("'([^']+)'");
        Matcher matcher = pattern.matcher(sql);
        // 提取匹配的内容并存储到 List 中
        List<String> result = new ArrayList<>();
        while (matcher.find()) {
            result.add(matcher.group(1));
        }*/
        EntityFilter filter = getQueryContext().getFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition filterCondition = new FilterCondition(0, "MomWorkShopId", ExpressCompareType.In, sql, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        filter.addFilterConditions(list);
    }
}
