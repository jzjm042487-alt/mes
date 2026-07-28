package com.inspur.gs.dgmompt.dgmomgl.dgmomglsympbjhgl.dgmomglsympbjhgl.back.bizactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.api.action.validation.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;

import java.util.Arrays;
import java.util.List;

public class DGMOMGLSYMPBJHGLIsDeleteMgrAction extends AbstractManagerAction<String> {
    private String[] id;
    private String flag;

    public DGMOMGLSYMPBJHGLIsDeleteMgrAction(IBEManagerContext managerContext, String[] id, String flag) {
        super(managerContext);
        this.id = id;
        this.flag = flag;
    }

    @Override
    public void execute() {
        List<String> ids = Arrays.asList(id);
        if (ids.size() != 0) {
            for (int i = 0; i < ids.size(); i++) {
                IBusinessEntity entity = getEntity(ids.get(i));
                entity.retrieve();
                entity.executeBizAction("IsDelete", flag);
                //参数为be的configid,在业务实体的配置tab页可查看
                IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglsympbjhgl.dgmomglsympbjhgl.back.DGMOMGLSYMPBJHGL");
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