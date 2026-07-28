package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjljlb.dgmomglyjyjcsjljlb.back.dgyjypartcategory.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DgYjyPartCategoryMgrActionUtils{
    public static void CustomdelBill(java.lang.String[] ids,java.lang.String flag){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjljlb.dgmomglyjyjcsjljlb.back.DgYjyPartCategory");
        MgrActionUtils.executeCustomAction(lcp,"CustomdelBill",ids,flag);
    }
}