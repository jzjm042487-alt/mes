package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.service;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.vo.ExtensionPlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.vo.QueryVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "机焊派工")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan103")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ExtensionPlan103Service {
//    @ApiOperation("计划时间")
//    @GetMapping("/getExtensionPlan103StartTimesData")
//    @ResponseBody
    @GET
    @Path("/getExtensionPlan103StartTimesData")
    JSONObject getMachineWeldingStartTimesData();//机焊计划开始时间
//    @ApiOperation("首页")
//    @PostMapping("/getExtensionPlan103HomePageData")
//    @ResponseBody
    @POST
    @Path("/getExtensionPlan103HomePageData")
    JSONObject getMachineWeldingHomePageData(@RequestBody QueryVo vo);//首页
//    @ApiOperation("明细")
//    @PostMapping("/getExtensionPlan103HomeDetailData")
//    @ResponseBody
    @POST
    @Path("/getExtensionPlan103HomeDetailData")
    JSONObject getMachineWeldingHomeDetailData(@RequestBody QueryVo vo);//明细
//    @ApiOperation("拼法")
//    @PostMapping("/getExtensionPlan103SpellingData")
//    @ResponseBody
    @POST
    @Path("/getExtensionPlan103SpellingData")
    JSONObject getMachineWeldingSpellingData(@RequestBody QueryVo vo);//拼法
//    @ApiOperation("设备查询")
//    @PostMapping("/getExtensionPlan103DeviceData/{type}")
//    @ResponseBody
    @POST
    @Path("/getExtensionPlan103DeviceData/{type}")
    JSONObject getMachineWeldingDeviceData(@PathParam(value = "type") String type);//设备查询
//    @ApiOperation("工作中心下拉")
//    @PostMapping("/getExtensionPlan103WorkCenterData")
//    @ResponseBody
    @POST
    @Path("/getExtensionPlan103WorkCenterData")
    JSONObject getMachineWeldingWorkCenterData();//工作中心下拉
//    @ApiOperation("保存")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody ExtensionPlanVo vo);//保存接口

}
