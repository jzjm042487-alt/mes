package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity.dto.WeeklyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.vo.WeeklyPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "周计划编制106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/weeklyPlanPreparationService106")

@Produces(MediaType.APPLICATION_JSON)
public interface WeeklyPlanPreparationService106 {
//    @ApiOperation("获取计划编制数据")
//    @PostMapping("/getWeeklyPlanData")
//    @ResponseBody
    @POST
    @Path("/getWeeklyPlanData")
    JSONObject getWeeklyPlanData(@RequestBody WeeklyPlanDto dto);
//    @ApiOperation("获取计划编制首页数据")
//    @PostMapping("/getWeeklyPlanIndexData")
//    @ResponseBody
    @POST
    @Path("/getWeeklyPlanIndexData")
    JSONObject getWeeklyPlanIndexData(@RequestBody WeeklyPlanDto dto);
//    @ApiOperation("获取计划编制明细数据")
//    @PostMapping("/getWeeklyPlanDetailData")
//    @ResponseBody
    @POST
    @Path("/getWeeklyPlanDetailData")
    JSONObject getWeeklyPlanDetailData(@RequestBody WeeklyPlanDto dto);
//    @ApiOperation("保存计划编制数据")
//    @PostMapping("/saveWeeklyPlanData")
//    @ResponseBody
    @POST
    @Path("/saveWeeklyPlanData")
    JSONObject saveWeeklyPlanData(@RequestBody WeeklyPlanVo weeklyPlanVo);


//    @ApiOperation("删除周计划")
//    @PostMapping("/deleteWeeklyPlan/{ids}")
//    @ResponseBody
    @POST
    @Path("/deleteWeeklyPlan/{ids}")
    JSONObject deleteWeeklyPlan(@PathParam("ids") String ids);

//    @ApiOperation("修改周计划")
//    @PostMapping("/updateWeeklyPlan")
//    @ResponseBody
    @POST
    @Path("/updateWeeklyPlan")
    JSONObject updateWeeklyPlan(@RequestBody WeeklyPlanVo weeklyPlanVo);

// 计划导入
    @POST
    @Path("/importWeeklyPlan")
    JSONObject importWeeklyPlan(MultipartBody file);

}
