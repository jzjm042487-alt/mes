package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.weldqctask.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class WeldQcTaskMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.WeldQcTask");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}