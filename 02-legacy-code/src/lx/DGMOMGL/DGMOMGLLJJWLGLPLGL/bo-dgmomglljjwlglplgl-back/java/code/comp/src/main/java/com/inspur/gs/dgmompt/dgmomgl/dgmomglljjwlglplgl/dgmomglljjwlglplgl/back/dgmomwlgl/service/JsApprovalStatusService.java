package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "JsApprovalStatusService")
public interface JsApprovalStatusService {

    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.JsApprovalStatusService.submitJsApprovalStatus")
    void submitJsApprovalStatus(@RpcParam(paramName = "dataid") String dataId);

    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.JsApprovalStatusService.rejectJsApprovalStatus")
    void rejectJsApprovalStatus(@RpcParam(paramName = "dataid") String dataId);
}
