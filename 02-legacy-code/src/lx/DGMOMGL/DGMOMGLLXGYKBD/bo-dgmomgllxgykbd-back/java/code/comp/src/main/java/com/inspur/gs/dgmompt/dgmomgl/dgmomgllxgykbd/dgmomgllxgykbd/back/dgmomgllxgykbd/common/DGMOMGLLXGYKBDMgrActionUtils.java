package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgllxgykbd.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLXGYKBDMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.DGMOMGLLXGYKBD");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}