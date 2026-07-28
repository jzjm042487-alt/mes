package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.service;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity.CodeMessage;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.vo.MachineWeldingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.vo.QueryVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MachineWeldingService {
    @GET
    @Path("/getMachineWeldingStartTimesData")
    JSONObject getMachineWeldingStartTimesData();//机焊计划开始时间
    @POST
    @Path("/getMachineWeldingHomePageData")
    JSONObject getMachineWeldingHomePageData(@RequestBody QueryVo vo);//首页

    @POST
    @Path("/getMachineWeldingHomeDetailData")
    JSONObject getMachineWeldingHomeDetailData(@RequestBody QueryVo vo);//明细

    @POST
    @Path("/getMachineWeldingSpellingData")
    JSONObject getMachineWeldingSpellingData(@RequestBody QueryVo vo);//拼法
    @POST
    @Path("/getMachineWeldingDeviceData/{type}")
    JSONObject getMachineWeldingDeviceData(@PathParam(value = "type") String type);//设备查询

    @POST
    @Path("/getMachineWeldingWorkCenterData")
    JSONObject getMachineWeldingWorkCenterData();//工作中心下拉

    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody MachineWeldingVo vo);//保存接口
    @GET
    @Path("/getMessageByCode/{code}")

    JSONObject getMessageByCode(@PathParam(value = "code") String code);//转码扫码

    @POST
    @Path("/saveByCode")
    JSONObject saveByCode(@RequestBody CodeMessage codeMessage);//转码保存

    @POST
    @Path("/saveByRepairCode")
    JSONObject saveByRepairCode(@RequestBody CodeMessage codeMessage);//返修贴码保存

    @GET
    @Path("/queryIdentifyByCode/{code}")
    JSONObject queryIdentifyByCode(@PathParam(value = "code") String code);//扫码识物

//    @ApiOperation("扫码识物103")
//    @GetMapping("/queryIdentifyByCode103/{code}")
//    @ResponseBody
    @GET
    @Path("/queryIdentifyByCode103/{code}")
    JSONObject queryIdentifyByCode103(@PathParam(value = "code") String code);//扫码识物103
}
