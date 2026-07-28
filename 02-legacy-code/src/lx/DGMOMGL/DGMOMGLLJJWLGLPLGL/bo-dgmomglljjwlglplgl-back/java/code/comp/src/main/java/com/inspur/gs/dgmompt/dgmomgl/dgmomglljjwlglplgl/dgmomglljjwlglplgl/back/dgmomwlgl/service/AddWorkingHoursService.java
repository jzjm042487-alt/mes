package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "AddWorkingHoursService")
public interface AddWorkingHoursService {

    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.AddWorkingHoursService.addWorkingHours")
    void addWorkingHours(@RpcParam(paramName = "dataid") String dataId,
                         @RpcParam(paramName = "approvalComment") String approvalComment);

    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.AddWorkingHoursService.rejectAddWorkingHours")
    void rejectAddWorkingHours(@RpcParam(paramName = "dataid") String dataId,
                         @RpcParam(paramName = "approvalComment") String approvalComment);
}

