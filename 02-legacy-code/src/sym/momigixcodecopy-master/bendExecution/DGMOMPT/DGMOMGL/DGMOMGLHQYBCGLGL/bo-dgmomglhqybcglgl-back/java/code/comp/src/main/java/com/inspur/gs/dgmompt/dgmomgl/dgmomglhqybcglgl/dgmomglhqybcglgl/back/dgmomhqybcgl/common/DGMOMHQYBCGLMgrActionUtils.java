package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybcglgl.dgmomglhqybcglgl.back.dgmomhqybcgl.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMHQYBCGLMgrActionUtils{
    public static void IsDelete(java.lang.String[] id,java.lang.String flag){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqybcglgl.dgmomglhqybcglgl.back.DGMOMHQYBCGL");
        MgrActionUtils.executeCustomAction(lcp,"IsDelete",id,flag);
    }
}