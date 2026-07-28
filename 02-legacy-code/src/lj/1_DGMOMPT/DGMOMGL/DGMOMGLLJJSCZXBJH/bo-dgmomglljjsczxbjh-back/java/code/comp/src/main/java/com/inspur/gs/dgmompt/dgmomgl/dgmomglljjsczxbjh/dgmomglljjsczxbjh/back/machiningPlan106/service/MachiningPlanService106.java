package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningPlan106.service;

import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.vo.PartOrderVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

//@Api(tags = "机加计划106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/machiningPlanService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MachiningPlanService106 {
//    @ApiOperation("查询工号数据")
//    @PostMapping("/getJobNumberData")
//    @ResponseBody
    @POST
    @Path("/getJobNumberData")
    JSONObject getJobNumberData(@RequestBody PartOrderVo vo);

//    @ApiOperation("查询机加部件订单数据")
//    @PostMapping("/getMainData")
//    @ResponseBody
    @POST
    @Path("/getMainData")
    JSONObject getMainData(@RequestBody PartOrder partOrder);

//    @ApiOperation("查询机加明细数据")
//    @PostMapping("/getDetailData")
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

}
