package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.MaterialPreparationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.dto.ProcessDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.vo.PartOrderVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.vo.ProcessVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

//@Api(tags = "备料计划106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MaterialPreparationPlanService106 {
//    @ApiOperation("查询部件订单数据")
//    @PostMapping("/getPartOrderData")
//    @ResponseBody
    @POST
    @Path("/getPartOrderData")
    JSONObject getPartOrderData(@RequestBody PartOrderVo vo);

//    @ApiOperation("查询部件订单数据")
//    @PostMapping("/getPartOrderData")
//    @ResponseBody
//    JSONObject getPartOrderData(@RequestBody PartOrderVo vo);

//    @ApiOperation("查询备料部件订单数据")
//    @PostMapping("/getMainData")
//    @ResponseBody
    @POST
    @Path("/getMainData")
    JSONObject getMainData(@RequestBody PartOrder partOrder);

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
    JSONObject getProcessList(@PathParam(value="momBatchOrderId") String momBatchOrderId);

//    @ApiOperation("查询标准工序")
//    @PostMapping("/getStandardProcessData")
//    @ResponseBody
    @POST
    @Path("/getStandardProcessData")
    JSONObject getStandardProcessData(@RequestBody ProcessDto dto);

//    @ApiOperation("批量删除派工单")
//    @PostMapping("/deleteDispatchOrder")
//    @ResponseBody
    @POST
    @Path("/deleteDispatchOrder")
    JSONObject deleteDispatchOrder(@RequestBody ProcessDto dto);


//    @ApiOperation("新增派工单")
//    @PostMapping("/insertDispatchOrder")
//    @ResponseBody
    @POST
    @Path("/insertDispatchOrder")
    JSONObject insertDispatchOrder(@RequestBody ProcessVo vo);

}
