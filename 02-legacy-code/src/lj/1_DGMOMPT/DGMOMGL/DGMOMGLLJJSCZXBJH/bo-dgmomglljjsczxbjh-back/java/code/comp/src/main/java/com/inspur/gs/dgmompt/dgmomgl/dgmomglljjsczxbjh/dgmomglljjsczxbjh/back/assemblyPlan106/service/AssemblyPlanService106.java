package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.AssemblyPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.vo.AssemblyPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import java.util.List;

//@Api(tags = "装配计划编制106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/assemblyPlanService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AssemblyPlanService106 {
    //    @ApiOperation("获取装配计划编制部件数据")
//    @PostMapping("/getAssemblyPlanPartData")
//    @ResponseBody
    @POST
    @Path("/getAssemblyPlanPartData")
    JSONObject getAssemblyPlanPartData(@RequestBody AssemblyPlanDto dto);

    //    @ApiOperation("获取装配计划编制数据")
//    @PostMapping("/getAssemblyPlanData")
//    @ResponseBody
    @POST
    @Path("/getAssemblyPlanData")
    JSONObject getAssemblyPlanData(@RequestBody AssemblyPlanDto dto);

    //    @ApiOperation("获取装配计划编制明细数据")
//    @PostMapping("/getAssemblyDetailData")
//    @ResponseBody
    @POST
    @Path("/getAssemblyDetailData")
    JSONObject getAssemblyDetailData(@RequestBody AssemblyPlanDto dto);

    //    @ApiOperation("获取装配计划编制首页数据")
//    @PostMapping("/getAssemblyPlanIndexData")
//    @ResponseBody
    @POST
    @Path("/getAssemblyPlanIndexData")
    JSONObject getAssemblyPlanIndexData(@RequestBody AssemblyPlanDto dto);

    //    @ApiOperation("获取装配计划编制明细数据")
//    @PostMapping("/getAssemblyPlanDetailData")
//    @ResponseBody
    @POST
    @Path("/getAssemblyPlanDetailData")
    JSONObject getAssemblyPlanDetailData(@RequestBody AssemblyPlanDto dto);

    //    @ApiOperation("保存装配计划编制数据")
//    @PostMapping("/saveAssemblyPlanData")
//    @ResponseBody
    @POST
    @Path("/saveAssemblyPlanData")
    JSONObject saveAssemblyPlanData(@RequestBody AssemblyPlanVo weeklyPlanVo);

    //    @ApiOperation("撤回装配计划编制明细数据")
//    @PostMapping("/revokeAssemblyPlanDetailData")
//    @ResponseBody
    @POST
    @Path("/revokeAssemblyPlanDetailData")
    JSONObject revokeAssemblyPlanDetailData(@RequestBody List<AssemblyPlan> data);
}
