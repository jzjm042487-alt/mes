package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back.dgmomglhqyzpcn.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLHQYZPCNMgrActionUtils{
    public static void PushingData(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyzpcn.dgmomglhqyzpcn.back.DGMOMGLHQYZPCN");
        MgrActionUtils.executeCustomAction(lcp,"PushingData");
    }
}