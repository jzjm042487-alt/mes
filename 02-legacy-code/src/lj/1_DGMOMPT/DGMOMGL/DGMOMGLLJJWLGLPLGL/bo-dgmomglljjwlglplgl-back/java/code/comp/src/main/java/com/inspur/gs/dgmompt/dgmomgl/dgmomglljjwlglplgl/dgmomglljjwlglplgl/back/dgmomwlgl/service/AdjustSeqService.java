package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import com.alibaba.fastjson.JSONObject;
import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

@GspServiceBundle( applicationName = "dgmompt",serviceUnitName = "dgmomgl",serviceName = "AdjustSeqService")
public interface AdjustSeqService {

    @RpcServiceMethod(serviceId = "dgmomglljjwlglplgl.AdjustSeqService.updateProcessSerialNumber")
    void updateProcessSerialNumber(@RpcParam(paramName = "dataid") String dataId);
}

