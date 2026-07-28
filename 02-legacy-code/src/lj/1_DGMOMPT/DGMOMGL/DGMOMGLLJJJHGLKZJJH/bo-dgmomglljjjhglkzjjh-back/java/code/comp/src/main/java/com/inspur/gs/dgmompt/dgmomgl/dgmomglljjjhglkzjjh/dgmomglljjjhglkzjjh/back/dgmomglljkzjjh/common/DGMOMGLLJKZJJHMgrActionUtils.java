package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.dgmomglljkzjjh.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJKZJJHMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglkzjjh.dgmomglljjjhglkzjjh.back.DGMOMGLLJKZJJH");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}