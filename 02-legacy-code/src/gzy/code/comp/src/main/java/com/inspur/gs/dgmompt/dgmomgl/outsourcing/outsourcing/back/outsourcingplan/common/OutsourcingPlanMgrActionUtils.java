package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outsourcingplan.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class OutsourcingPlanMgrActionUtils{
    public static void OutSourcingPlanApprovalPassed(java.lang.String planId,java.lang.String spjl){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.OutsourcingPlan");
        MgrActionUtils.executeCustomAction(lcp,"OutSourcingPlanApprovalPassed",planId,spjl);
    }
    public static void BalanceApprovalPassed(java.lang.String planId,java.lang.String spjl){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.OutsourcingPlan");
        MgrActionUtils.executeCustomAction(lcp,"BalanceApprovalPassed",planId,spjl);
    }
    public static com.inspur.edp.cef.entity.entity.IEntityData UpdateAttachment(com.inspur.edp.common.component.attachment.AttachInfo updateAttachInfo){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.OutsourcingPlan");
        return (com.inspur.edp.cef.entity.entity.IEntityData)MgrActionUtils.executeCustomAction(lcp,"UpdateAttachment",updateAttachInfo);
    }
    public static com.inspur.edp.cef.entity.entity.IEntityData BatchUploadAttachment(com.inspur.edp.common.component.attachment.AttachInfo batchUploadInfo){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.OutsourcingPlan");
        return (com.inspur.edp.cef.entity.entity.IEntityData)MgrActionUtils.executeCustomAction(lcp,"BatchUploadAttachment",batchUploadInfo);
    }
}