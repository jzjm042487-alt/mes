package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.workshopsection.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class WorkshopSectionMgrActionUtils{
    public static void WorkshopSectionSave(java.lang.Object[] workshopSections){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.WorkshopSection");
        MgrActionUtils.executeCustomAction(lcp,"WorkshopSectionSave",workshopSections);
    }
}