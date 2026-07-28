package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxjczx.dgmomglljjsczxjczx.back.dgmomglljsczxjcbjh.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJSCZXJCBJHMgrActionUtils{
    public static void method1(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxjczx.dgmomglljjsczxjczx.back.DGMOMGLLJSCZXJCBJH");
        MgrActionUtils.executeCustomAction(lcp,"method1");
    }
}