package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.dgmomglljjcsjgxgl.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJJCSJGXGLMgrActionUtils{
    public static void enableAndDeactivate(java.lang.Object[] ids,java.lang.String flag){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGXGL");
        MgrActionUtils.executeCustomAction(lcp,"enableAndDeactivate",ids,flag);
    }
}