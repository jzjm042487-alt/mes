package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "ParallelSqeService")
public interface ParallelSqeService {
    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.ParallelSqeService.parallelSqe")
    void parallelSqe(@RpcParam(paramName = "dataid") String dataId);
}
