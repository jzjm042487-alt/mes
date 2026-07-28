package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.dgmomglclffbxq.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLCLFFBXQMgrActionUtils{
    public static java.lang.String PreImportOrder(java.util.ArrayList<java.lang.Object> orders){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFFBXQ");
        return (java.lang.String)MgrActionUtils.executeCustomAction(lcp,"PreImportOrder",orders);
    }
    public static void ImportOrderSave(java.util.ArrayList<java.lang.Object> orders){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFFBXQ");
        MgrActionUtils.executeCustomAction(lcp,"ImportOrderSave",orders);
    }
}