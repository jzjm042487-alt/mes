package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.dgmomglsymxtsjsbtz.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLSYMXTSJSBTZMgrActionUtils{
    public static void IsDelete(java.lang.String mainID,java.lang.String[] sonID){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.DGMOMGLSYMXTSJSBTZ");
        MgrActionUtils.executeCustomAction(lcp,"IsDelete",mainID,sonID);
    }
}