package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.assemblyplan.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class AssemblyPlanMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.AssemblyPlan");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}