package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wtqdfkwh104_frm;


import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

import java.util.HashMap;

@GspServiceBundle(applicationName = "DGMOMPT", serviceUnitName = "DGMOMGL", serviceName = "ApprovalConfirmationReplyService")
public interface IApprovalConfirmationReplyService {

    /**
     * 审批节点回写确认人和确认时间
     * @param dataId
     * @param spjl
     * @param beId
     */
    @RpcServiceMethod(serviceId = "wtqdfkwh104_frm.IApprovalConfirmationReplyService.writeBack")
    void writeBack(@RpcParam(paramName = "dataId") String dataId, @RpcParam(paramName = "spjl") String spjl, @RpcParam(paramName = "beId") String beId);

    /**
     * 审批确认生成编号
     * @param dataId
     * @param beId
     */
    @RpcServiceMethod(serviceId = "wtqdfkwh104_frm.IApprovalConfirmationReplyService.generateNumber")
    void generateNumber(@RpcParam(paramName = "dataId") String dataId, @RpcParam(paramName = "beId") String beId,@RpcParam(paramName = "wfContext") HashMap<String, Object> wfContext);
}
