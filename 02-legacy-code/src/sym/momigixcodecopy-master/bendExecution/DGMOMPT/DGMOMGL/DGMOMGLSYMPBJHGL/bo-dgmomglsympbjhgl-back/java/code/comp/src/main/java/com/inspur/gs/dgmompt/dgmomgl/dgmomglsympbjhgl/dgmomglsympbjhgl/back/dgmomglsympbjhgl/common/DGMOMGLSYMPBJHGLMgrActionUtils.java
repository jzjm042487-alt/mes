package com.inspur.gs.dgmompt.dgmomgl.dgmomglsympbjhgl.dgmomglsympbjhgl.back.dgmomglsympbjhgl.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLSYMPBJHGLMgrActionUtils{
    public static void IsDelete(java.lang.String[] id,java.lang.String flag){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglsympbjhgl.dgmomglsympbjhgl.back.DGMOMGLSYMPBJHGL");
        MgrActionUtils.executeCustomAction(lcp,"IsDelete",id,flag);
    }
}