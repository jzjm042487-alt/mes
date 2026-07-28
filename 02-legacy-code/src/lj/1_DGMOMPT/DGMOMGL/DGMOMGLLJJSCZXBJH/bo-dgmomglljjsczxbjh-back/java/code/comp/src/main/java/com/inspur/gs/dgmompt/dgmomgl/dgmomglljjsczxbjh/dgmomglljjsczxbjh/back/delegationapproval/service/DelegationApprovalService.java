package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationapproval.service;

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "DelegationApprovalService")
public interface DelegationApprovalService {
    @RpcServiceMethod(serviceId = "dgmomglljjsczxbjh.DelegationApprovalService.ApprovalCallback")
    void ApprovalCallback(@RpcParam(paramName = "dataid") String dataId);
}
