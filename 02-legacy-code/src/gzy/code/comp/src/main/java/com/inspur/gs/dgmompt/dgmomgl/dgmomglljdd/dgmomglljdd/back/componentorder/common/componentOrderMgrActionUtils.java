package com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentorder.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class componentOrderMgrActionUtils{
    public static void ComponnetTree(java.lang.String partDrawingNumber,java.lang.String jobNumber){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder");
        MgrActionUtils.executeCustomAction(lcp,"ComponnetTree",partDrawingNumber,jobNumber);
    }
}