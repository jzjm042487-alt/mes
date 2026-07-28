package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.dgmomglljwtsb.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMGLLJWTSBMgrActionUtils{
    public static com.inspur.edp.cef.entity.entity.IEntityData BatchUploadAttachment(com.inspur.edp.common.component.attachment.AttachInfo batchUploadInfo){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJWTSB");
        return (com.inspur.edp.cef.entity.entity.IEntityData)MgrActionUtils.executeCustomAction(lcp,"BatchUploadAttachment",batchUploadInfo);
    }
    public static com.inspur.edp.cef.entity.entity.IEntityData UpdateAttachment(com.inspur.edp.common.component.attachment.AttachInfo updateAttachInfo){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.back.DGMOMGLLJWTSB");
        return (com.inspur.edp.cef.entity.entity.IEntityData)MgrActionUtils.executeCustomAction(lcp,"UpdateAttachment",updateAttachInfo);
    }
}