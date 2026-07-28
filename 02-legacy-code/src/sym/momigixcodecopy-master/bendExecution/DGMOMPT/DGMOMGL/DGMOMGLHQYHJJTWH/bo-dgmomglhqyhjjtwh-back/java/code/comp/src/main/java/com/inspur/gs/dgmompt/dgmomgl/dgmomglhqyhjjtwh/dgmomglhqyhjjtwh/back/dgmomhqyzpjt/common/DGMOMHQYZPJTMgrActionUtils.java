package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjjtwh.dgmomglhqyhjjtwh.back.dgmomhqyzpjt.common;
import com.inspur.edp.bef.api.BefRtBeanUtil;;
import com.inspur.edp.bef.api.be.MgrActionUtils;
import com.inspur.edp.bef.api.lcp.IStandardLcp;;

public final class DGMOMHQYZPJTMgrActionUtils{
    public static com.inspur.edp.cef.entity.entity.IEntityData BatchUploadAttachment(com.inspur.edp.common.component.attachment.AttachInfo batchUploadInfo){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjjtwh.dgmomglhqyhjjtwh.back.DGMOMHQYZPJT");
        return (com.inspur.edp.cef.entity.entity.IEntityData)MgrActionUtils.executeCustomAction(lcp,"BatchUploadAttachment",batchUploadInfo);
    }
    public static com.inspur.edp.cef.entity.entity.IEntityData UpdateAttachment(com.inspur.edp.common.component.attachment.AttachInfo updateAttachInfo){
        IStandardLcp lcp = BefRtBeanUtil.getLcpFactory().createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjjtwh.dgmomglhqyhjjtwh.back.DGMOMHQYZPJT");
        return (com.inspur.edp.cef.entity.entity.IEntityData)MgrActionUtils.executeCustomAction(lcp,"UpdateAttachment",updateAttachInfo);
    }
}