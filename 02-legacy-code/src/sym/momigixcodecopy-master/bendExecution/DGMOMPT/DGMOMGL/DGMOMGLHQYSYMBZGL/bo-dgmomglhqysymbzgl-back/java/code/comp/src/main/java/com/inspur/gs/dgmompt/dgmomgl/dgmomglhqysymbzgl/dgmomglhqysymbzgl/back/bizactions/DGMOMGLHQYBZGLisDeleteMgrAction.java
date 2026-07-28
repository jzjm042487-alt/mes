package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.bizactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.changeset.DeleteChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.SneakyThrows;

import java.util.*;

public class DGMOMGLHQYBZGLisDeleteMgrAction extends AbstractManagerAction<String> {
    IBqlExecuter bqlExecuter = getBqlExecuter();

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    private String[] mainIds;
    private String flag;
    //0表示主表删除，1表示子表删除
    private String logo;
    private String[] sonIds;

    public DGMOMGLHQYBZGLisDeleteMgrAction(IBEManagerContext managerContext, String[] mainIds, String flag, String logo, String[] sonIds) {
        super(managerContext);
        this.mainIds = mainIds;
        this.flag = flag;
        this.logo = logo;
        this.sonIds = sonIds;
    }

    @SneakyThrows
    @Override
    public void execute() {
        //班组管理
        IStandardLcp lcp = SpringBeanUtils.getBean(ILcpFactory.class).createLcp("d288c313-04e3-4c14-ad49-13784c1d011e");
        //批量删除主表数据
        if (logo.equals("0")) {
            if (mainIds.length == 0) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要删除的数据！!", null,
                        ExceptionLevel.Warning, true);
            }
            else {
                //取到需要删除的数据id
                List<String> ids = Arrays.asList(mainIds);
                for (int i = 0; i < ids.size(); i++) {
                    int size = lcp.retrieve(ids.get(i)).getData().getChilds().get("AboutUsers").size();
                    //没有下级数据使用到就直接删除
                    if (size == 0) {
                        IBusinessEntity entity = getEntity(ids.get(i));
                        entity.retrieve();
                        entity.executeBizAction("IsDelete", flag);
                        /*//参数为be的configid,在业务实体的配置tab页可查看
                        IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYBZGL");*/
                        lcp.save();
                    } else {
                        //抛异常提示有下级数据，不可直接删除
                        throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "有关联用户不可直接删除!", null,
                                ExceptionLevel.Warning, true);
                    }
                }
            }
        }
        //批量删除子表数据
        if (logo.equals("1")) {
            if (sonIds.length == 0) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要删除的子表数据！!", null,
                        ExceptionLevel.Warning, true);
            } else {
                //需要删除的子表数据id
                List<String> ids = Arrays.asList(sonIds);
                EntityFilter entityFilter = new EntityFilter();
                FilterCondition filterCondition = new FilterCondition(0, "ID", ExpressCompareType.In, ids, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                entityFilter.addFilterCondition(filterCondition);
                ModifyChangeDetail mainChange = new ModifyChangeDetail(Arrays.asList(mainIds).get(0));
                for (int i = 0; i < ids.size(); i++) {
//                    DeleteChangeDetail childChange2 = new DeleteChangeDetail(ids.get(i));
                    ModifyChangeDetail childChange = new ModifyChangeDetail(ids.get(i));
                    childChange.getPropertyChanges().put("MomDataState",true);
                    mainChange.addChildChangeSet("AboutUsers", childChange);
                    //使用变更集
                    lcp.modify(mainChange);
                }
                lcp.save();
            }
        }
    }


    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}