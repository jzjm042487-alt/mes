package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.dgmomgllxwmsjk.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLXWMSJKMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomgllxwmsjk.dgmomgllxwmsjk.back.DGMOMGLLXWMSJK");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}