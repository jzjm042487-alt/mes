package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.dgmomglljjjhglbljh.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJJJHGLBLJHMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglbljh.dgmomglljjjhglbljh.back.DGMOMGLLJJJHGLBLJH");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}