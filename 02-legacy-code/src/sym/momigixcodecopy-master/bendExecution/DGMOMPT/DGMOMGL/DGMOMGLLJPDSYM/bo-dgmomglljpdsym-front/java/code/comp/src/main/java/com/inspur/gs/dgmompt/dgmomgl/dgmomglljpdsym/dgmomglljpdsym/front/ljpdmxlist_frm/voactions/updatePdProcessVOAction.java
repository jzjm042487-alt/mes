package com.inspur.gs.dgmompt.dgmomgl.dgmomglljpdsym.dgmomglljpdsym.front.ljpdmxlist_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

public class updatePdProcessVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String processNum;

    public updatePdProcessVOAction(String mainId, String processNum) {

        this.mainId = mainId;
        this.processNum = processNum;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //盘点明细
        IStandardLcp pdLcp = iLcpFactory.createLcpByBEId("e0957614-9649-4666-8736-1e292e3a4ee7");
        IEntityData data = pdLcp.retrieve(mainId).getData();
        String inventoryProgress = data.getValue("InventoryProgress").toString();
        if (mainId != null && !"".equals(mainId)) {
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            String s = inventoryProgress.split("/")[1];
            mainChange.getPropertyChanges().put("InventoryProgress", processNum + "/" + s);
            mainChange.getPropertyChanges().put("MomInventoryState", "1");
            pdLcp.modify(mainChange);
            pdLcp.save();
        }
    }
}
