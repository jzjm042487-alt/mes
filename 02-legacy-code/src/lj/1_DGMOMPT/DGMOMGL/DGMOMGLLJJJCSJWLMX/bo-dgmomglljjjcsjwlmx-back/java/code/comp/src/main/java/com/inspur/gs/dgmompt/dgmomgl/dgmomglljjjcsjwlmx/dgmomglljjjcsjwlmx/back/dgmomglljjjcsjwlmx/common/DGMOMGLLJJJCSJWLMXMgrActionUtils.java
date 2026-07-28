package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjcsjwlmx.dgmomglljjjcsjwlmx.back.dgmomglljjjcsjwlmx.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJJJCSJWLMXMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjcsjwlmx.dgmomglljjjcsjwlmx.back.DGMOMGLLJJJCSJWLMX");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}