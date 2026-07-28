package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.qcformtemplate.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class QcFormTemplateMgrActionUtils{
    public static void Standby(){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.QcFormTemplate");
        MgrActionUtils.executeCustomAction(lcp,"Standby");
    }
}