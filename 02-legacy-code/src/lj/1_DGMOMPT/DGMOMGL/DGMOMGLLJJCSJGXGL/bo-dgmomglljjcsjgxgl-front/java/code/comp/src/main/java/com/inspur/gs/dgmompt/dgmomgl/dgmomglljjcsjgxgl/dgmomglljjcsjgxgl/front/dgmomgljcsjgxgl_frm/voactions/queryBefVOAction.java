package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.front.dgmomgljcsjgxgl_frm.voactions;

import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.BeforeQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;

import java.util.ArrayList;

public class queryBefVOAction extends BeforeQueryAction {

    public queryBefVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        //可以获取vo自定义变量（表单变量）的值，当做参数值
        //String param = (String) this.getContext().getVariableData().getValue("param");
        //获取登录人信息
        String org = CAFContext.current.getCurrentSession().getSysOrgId();

        DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
        DataPermissionQueryFilter x = null;
        x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");

        String dataAuthResultFilter = x.getDataAuthResultFilter();
        //定义filter
        EntityFilter filter = getQueryContext().getFilter();
        //过滤条件
        ArrayList<FilterCondition> list = new ArrayList<>();
        //过滤条件1，可以是多个,多个的时候用ExpressRelationType.And连接符.IBracketCount是前后括号数，ExpressCompareType.Equal是条件类型， ExpressValueType.Value表示表达式类型是值，也可以是bql
        FilterCondition filterCondition = new FilterCondition(0, "MomEffectiveWorkshop", ExpressCompareType.In, dataAuthResultFilter, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);

        //排序条件
// 		ArrayList<SortCondition> sortlist = new ArrayList<>();
//排序条件1，可以是多个
//		SortCondition sortCondition=new SortCondition("TotalSum",SortType.Desc);
//		sortlist.add(sortCondition);
//将条件添加到filter中
        filter.addFilterConditions(list);
//		filter.setSortConditions(sortlist);
    }
}
