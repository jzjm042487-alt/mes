package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.dgmomglsymxtsjsblx.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLSYMXTSJSBLXMgrActionUtils{
    public static void customSave(java.lang.String id,java.lang.String momCategoryCode,java.lang.String momCategoryName,java.lang.String momFactory,java.lang.String momRemarks){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglsymxtsjsbgl.dgmomglsymxtsjsbgl.back.DGMOMGLSYMXTSJSBLX");
        MgrActionUtils.executeCustomAction(lcp,"customSave",id,momCategoryCode,momCategoryName,momFactory,momRemarks);
    }
}