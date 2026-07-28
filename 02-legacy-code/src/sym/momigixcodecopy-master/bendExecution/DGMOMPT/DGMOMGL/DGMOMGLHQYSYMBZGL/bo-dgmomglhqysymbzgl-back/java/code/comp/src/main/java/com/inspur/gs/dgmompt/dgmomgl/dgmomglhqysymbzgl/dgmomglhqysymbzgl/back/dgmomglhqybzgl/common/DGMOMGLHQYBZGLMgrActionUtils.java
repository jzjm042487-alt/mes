package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.dgmomglhqybzgl.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLHQYBZGLMgrActionUtils{
    public static void isDelete(java.lang.String[] mainIds,java.lang.String flag,java.lang.String logo,java.lang.String[] sonIds){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysymbzgl.dgmomglhqysymbzgl.back.DGMOMGLHQYBZGL");
        MgrActionUtils.executeCustomAction(lcp,"isDelete",mainIds,flag,logo,sonIds);
    }
}