package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "SplitOrderService")
public interface SplitOrderService {
    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.SplitOrderService.splitOrder")
    void splitOrder(@RpcParam(paramName = "dataid") String dataId);
}
