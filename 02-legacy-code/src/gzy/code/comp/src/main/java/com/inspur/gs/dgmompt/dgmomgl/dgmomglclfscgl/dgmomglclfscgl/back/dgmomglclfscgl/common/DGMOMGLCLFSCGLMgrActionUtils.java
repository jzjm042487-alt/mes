package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.dgmomglclfscgl.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLCLFSCGLMgrActionUtils{
    public static void xiafa(java.lang.String id){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        MgrActionUtils.executeCustomAction(lcp,"xiafa",id);
    }
    public static void zanhuan(java.lang.String id){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        MgrActionUtils.executeCustomAction(lcp,"zanhuan",id);
    }
    public static void dispatchfun(java.lang.String ids){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        MgrActionUtils.executeCustomAction(lcp,"dispatchfun",ids);
    }
    public static void revocation(java.lang.String id){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        MgrActionUtils.executeCustomAction(lcp,"revocation",id);
    }
    public static void WorkshopSectionPlan(java.lang.String ids){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        MgrActionUtils.executeCustomAction(lcp,"WorkshopSectionPlan",ids);
    }
    public static void syncMaterial(java.lang.String ids){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        MgrActionUtils.executeCustomAction(lcp,"syncMaterial",ids);
    }
}