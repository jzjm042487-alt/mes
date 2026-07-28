package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentbatchorder.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class componentBatchOrderMgrActionUtils{
    public static void batchGenerateDispatchList(java.lang.String ids){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder");
        MgrActionUtils.executeCustomAction(lcp,"batchGenerateDispatchList",ids);
    }
    public static void ApsScheduling(java.util.ArrayList<java.lang.Object> apsReq){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder");
        MgrActionUtils.executeCustomAction(lcp,"ApsScheduling",apsReq);
    }
    public static void TubePanelsEditSave(java.lang.Object[] workshopSections){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder");
        MgrActionUtils.executeCustomAction(lcp,"TubePanelsEditSave",workshopSections);
    }
    public static void RevocationDispatchOrder(java.lang.String ids){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder");
        MgrActionUtils.executeCustomAction(lcp,"RevocationDispatchOrder",ids);
    }
}