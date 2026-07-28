package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back.dgmomglhqyjhcn.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLHQYJHCNMgrActionUtils{
    public static void PushingData(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyjhcn.dgmomglhqyjhcn.back.DGMOMGLHQYJHCN");
        MgrActionUtils.executeCustomAction(lcp,"PushingData");
    }
}