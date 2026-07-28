package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.sendMessage;

/**
 * 发送审批消息
 *
 * @Author sym
 * @name ISendMessageService
 * @title null.java
 * @Date 2025:04:02 11:06:36
 **/

import io.iec.edp.caf.rpc.api.annotation.GspServiceBundle;
import io.iec.edp.caf.rpc.api.annotation.RpcParam;
import io.iec.edp.caf.rpc.api.annotation.RpcServiceMethod;

import java.util.HashMap;

@GspServiceBundle(applicationName = "DGMOMPT", serviceUnitName = "DGMOMGL", serviceName = "SendMessageService")
public interface ISendMessageService {
    @RpcServiceMethod(serviceId = "sendMessage.SendMessageService.sendMessage")
    void sendMessage(@RpcParam(paramName = "dataId") String dataId, @RpcParam(paramName = "procInstId") String procInstId,@RpcParam(paramName = "beId") String beId);

    @RpcServiceMethod(serviceId = "sendMessage.SendMessageService.getProcessContext")
    void getProcessContext(@RpcParam(paramName = "wfContext") HashMap<String, Object> wfContext);

    @RpcServiceMethod(serviceId = "sendMessage.SendMessageService.getSPProcessContext")
    void getSPProcessContext(@RpcParam(paramName = "wfContext") HashMap<String, Object> wfContext);
}
