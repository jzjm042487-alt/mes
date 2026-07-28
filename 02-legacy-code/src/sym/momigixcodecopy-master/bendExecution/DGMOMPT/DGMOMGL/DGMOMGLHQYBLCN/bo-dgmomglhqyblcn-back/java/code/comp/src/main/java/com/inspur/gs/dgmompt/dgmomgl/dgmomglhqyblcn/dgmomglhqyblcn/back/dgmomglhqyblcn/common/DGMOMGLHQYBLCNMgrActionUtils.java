package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyblcn.dgmomglhqyblcn.back.dgmomglhqyblcn.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLHQYBLCNMgrActionUtils{
    public static void PushingData(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyblcn.dgmomglhqyblcn.back.DGMOMGLHQYBLCN");
        MgrActionUtils.executeCustomAction(lcp,"PushingData");
    }
}