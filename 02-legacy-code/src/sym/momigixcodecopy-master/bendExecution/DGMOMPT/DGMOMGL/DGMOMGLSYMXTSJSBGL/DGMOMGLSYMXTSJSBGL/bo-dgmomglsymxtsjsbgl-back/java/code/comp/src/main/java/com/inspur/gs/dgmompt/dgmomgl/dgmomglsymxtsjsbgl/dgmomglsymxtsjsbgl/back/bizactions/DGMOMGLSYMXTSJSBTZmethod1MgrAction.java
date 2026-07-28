package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.bizactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class DGMOMGLSYMXTSJSBTZmethod1MgrAction extends AbstractManagerAction<VoidActionResult> {
    private String mainID;
    private String[] sonID;

    public DGMOMGLSYMXTSJSBTZmethod1MgrAction(IBEManagerContext managerContext, String mainID, String[] sonID) {
        super(managerContext);
        this.mainID = mainID;
        this.sonID = sonID;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        List<String> list = Arrays.asList(sonID);
        //设备台账的beId
        IStandardLcp lcp = iLcpFactory.createLcpByBEId("174eeccf-fa93-448b-8e0a-27cacbbf1890");
        IEntityData data = lcp.retrieve(mainID).getData();
        //主表变更集
        ModifyChangeDetail changeParent = new ModifyChangeDetail(mainID);
        //附件表实体
        IEntityDataCollection sbcns = data.getChilds().get("sbcnxq");
        for (IEntityData sbcn : sbcns) {
            for (int i = 0; i < list.size(); i++) {
                if (sbcn.getID().equals(list.get(i))) {
                    //子表变更集
                    ModifyChangeDetail childChange = new ModifyChangeDetail(sbcn.getID());
                    childChange.getPropertyChanges().put("ParentID", "1");
                    changeParent.addChildChangeSet("sbcnxq", childChange);
                }
            }
            lcp.modify(changeParent);
            lcp.save();
        }
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}