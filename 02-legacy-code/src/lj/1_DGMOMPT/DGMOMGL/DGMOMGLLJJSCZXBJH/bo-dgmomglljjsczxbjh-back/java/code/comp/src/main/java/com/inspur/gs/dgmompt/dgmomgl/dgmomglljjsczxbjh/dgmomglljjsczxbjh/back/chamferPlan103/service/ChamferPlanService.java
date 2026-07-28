package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.dto.ChamferPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.entity.SortMeterHeader;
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
import java.util.HashMap;
import java.util.List;

//@Api(tags = "倒角计划103")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/chamferPlanService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ChamferPlanService {
//    @ApiOperation("倒角计划首页")
//    @PostMapping("/queryDJList")
//    @ResponseBody
    @POST
    @Path("/queryDJList")
    JSONObject queryDJList(@RequestBody ChamferPlanDto dto);

//    @ApiOperation("倒角计划详情")
//    @PostMapping("/queryDJDetail")
//    @ResponseBody
    @POST
    @Path("/queryDJDetail")
    JSONObject queryDJDetail(@RequestBody ChamferPlanDto dto);

//    @ApiOperation("倒角信息列表")
//    @PostMapping("/queryDJInfoList")
//    @ResponseBody
    @POST
    @Path("/queryDJInfoList")
    JSONObject queryDJInfoList(@RequestBody ChamferPlanDto dto);

//    @ApiOperation("倒角报工")
//    @PostMapping("/reportDJ")
//    @ResponseBody
    @POST
    @Path("/reportDJ")
    JSONObject reportDJ(@RequestBody JSONObject dto);

//    @ApiOperation("下发集控")
//    @PostMapping("/issued")
//    @ResponseBody
    @POST
    @Path("/issued")
    JSONObject issued(@RequestBody ChamferPlanDto dto);

//    @ApiOperation("排序表头")
//    @PostMapping("/getSortMeterHeader")//排序表头
//    @ResponseBody
    @POST
    @Path("/getSortMeterHeader")
    JSONObject getSortMeterHeader(@RequestBody SortMeterHeader sortMeterHeader);
//    @ApiOperation("排序数据")
//    @PostMapping("/getSortData")//排序数据
//    @ResponseBody
    @POST
    @Path("/getSortData")
    JSONObject getSortData(@RequestBody SortMeterHeader sortMeterHeader);
//    @ApiOperation("排序保存")
//    @PostMapping("/saveSortData")//排序保存
//    @ResponseBody
    @POST
    @Path("/saveSortData")
    JSONObject saveSortData(@RequestBody List<HashMap<String, Object>> list);
}
