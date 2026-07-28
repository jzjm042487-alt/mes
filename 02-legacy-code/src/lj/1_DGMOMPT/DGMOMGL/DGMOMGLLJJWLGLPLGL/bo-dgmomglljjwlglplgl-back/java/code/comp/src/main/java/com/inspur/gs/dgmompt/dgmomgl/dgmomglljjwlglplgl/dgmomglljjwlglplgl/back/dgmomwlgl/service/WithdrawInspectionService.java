package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

/**
 * 报检撤回
 */
@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "WithdrawInspectionService")
public interface WithdrawInspectionService {

    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.WithdrawInspectionService.withdrawInspection")
    void withdrawInspection(@RpcParam(paramName = "dataid") String dataId,@RpcParam(paramName = "orderid") String orderId);
}
