package com.inspur.gs.dgmompt.dgmomgl.gjgz.gjgz.front.gjgzjcxxlist_frm.voactions;

import com.inspur.edp.bff.spi.action.retrievedefault.AfterRetrieveDefaultAction;
import com.inspur.edp.bff.api.manager.context.RetrieveDefaultContext;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.AssoInfoBase;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

public class AddAfterVOAction extends AfterRetrieveDefaultAction {

    public AddAfterVOAction(RetrieveDefaultContext context) {
        super(context);
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public void execute() {
        DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
        DataPermissionQueryFilter x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
        String dataAuthResultFilter = x.getDataAuthResultFilter();
        Object o = getBqlExecuter().executeScalar(dataAuthResultFilter);
        //获取新增后vo上数据
        IEntityData data = getRetrieveDefaultContext().getRetrieveDefaultResult();
        ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
        detail.getPropertyChanges().put("MomWorkShopId",o);
        getLcp().modify(detail);
        //实例化关联对象并赋值
//        data.setValue("MomWorkShopId",o);
    }
}
