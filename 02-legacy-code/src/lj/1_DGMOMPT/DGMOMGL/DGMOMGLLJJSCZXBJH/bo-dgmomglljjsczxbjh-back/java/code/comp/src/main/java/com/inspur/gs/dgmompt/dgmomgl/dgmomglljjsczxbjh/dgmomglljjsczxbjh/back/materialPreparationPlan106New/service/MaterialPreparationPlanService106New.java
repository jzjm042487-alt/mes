package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.dto.ProcessDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.vo.PartOrderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

//@Api(tags = "备料计划New106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MaterialPreparationPlanService106New {
//    @ApiOperation("查询工号数据")
//    @PostMapping("/getJobNumberData")
//    @ResponseBody
    @POST
    @Path("/getJobNumberData")
    JSONObject getJobNumberData(@RequestBody PartOrderVo vo);

//    @ApiOperation("查询备料首页数据")
//    @PostMapping("/getMainData")
//    @ResponseBody
    @POST
    @Path("/getMainData")
    JSONObject getMainData(@RequestBody PartOrder partOrder);

//    @ApiOperation("查询备料明细数据")
//    @PostMapping("/getMainData")
//    @ResponseBody
    @POST
    @Path("/getDetailData")
    JSONObject getDetailData(@RequestBody PartOrder partOrder);
//    @ApiOperation("保存计划数据")
//    @PostMapping("/savePlanData")
//    @ResponseBody
    @POST
    @Path("/savePlanData")
    JSONObject savePlanData(@RequestBody List<MaterialPreparationDetail> details);

//    @ApiOperation("工序列表")
//    @GetMapping("/getProcessList/{momBatchOrderId}")
//    @ResponseBody
    @GET
    @Path("/getProcessList/{momBatchOrderId}")
    JSONObject getProcessList(@PathParam("momBatchOrderId") String momBatchOrderId);

//    @ApiOperation("查询标准工序")
//    @PostMapping("/getStandardProcessData")
//    @ResponseBody
    @POST
    @Path("/getStandardProcessData")
    JSONObject getStandardProcessData(@RequestBody ProcessDto dto);

//    @ApiOperation("查询上次历史工序")
//    @PostMapping("/getLastHistoryProcessData")
//    @ResponseBody
    @POST
    @Path("/getLastHistoryProcessData")
    JSONObject getLastHistoryProcessData(@RequestBody PartOrder partOrder);


//    @ApiOperation("下发设备")
//    @PostMapping("/dispatchDevice")
//    @ResponseBody
    @POST
    @Path("/dispatchDevice")
    JSONObject dispatchDevice(@RequestBody List<MaterialPreparationDetail> details);

//    @ApiOperation("卷焊首页列表查询")
//    @PostMapping("/getRollWeldingData")
//    @ResponseBody
    @POST
    @Path("/getRollWeldingData")
    JSONObject getRollWeldingData(@RequestBody PartOrder partOrder);

//    @ApiOperation("查看参数")
//    @PostMapping("/checkParam")
//    @ResponseBody
    @POST
    @Path("/checkParam")
    JSONObject checkParam(@RequestBody MaterialPreparationDetail detail);


//    @ApiOperation("派工撤回")
//    @PostMapping("/withdraw/{momType}")
//    @ResponseBody
    @POST
    @Path("/withdraw/{momType}")
    JSONObject withdraw(@RequestBody List<MaterialPreparationDetail> details,@PathParam(value = "momType") String momType);
}
