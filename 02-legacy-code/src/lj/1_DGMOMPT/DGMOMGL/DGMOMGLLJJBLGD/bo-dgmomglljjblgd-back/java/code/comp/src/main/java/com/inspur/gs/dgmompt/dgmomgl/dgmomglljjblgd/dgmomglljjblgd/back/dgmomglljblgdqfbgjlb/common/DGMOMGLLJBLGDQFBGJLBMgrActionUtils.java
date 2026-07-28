package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.dgmomglljblgdqfbgjlb.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJBLGDQFBGJLBMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.DGMOMGLLJBLGDQFBGJLB");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}