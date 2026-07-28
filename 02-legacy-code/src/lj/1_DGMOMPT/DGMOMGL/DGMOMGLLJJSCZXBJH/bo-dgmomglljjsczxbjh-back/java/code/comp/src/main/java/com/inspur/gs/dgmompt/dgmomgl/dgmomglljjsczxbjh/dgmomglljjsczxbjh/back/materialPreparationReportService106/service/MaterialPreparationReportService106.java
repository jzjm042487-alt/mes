package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.CompData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "备料执行106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialPreparationReportService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MaterialPreparationReportService106 {

    //    @ApiOperation("查询备料执行首页数据")
    //    @PostMapping("/getMainData")
    //    @ResponseBody
    @POST
    @Path("/getMainData")
    public JSONObject getMainData(@RequestBody MaterialPreparationReportDto dto);

    //    @ApiOperation("零件列表")
    //    @PostMapping("/getCompOrderData")
    //    @ResponseBody
    @POST
    @Path("/getCompOrderData")
    public JSONObject getCompOrderData(@RequestBody MaterialPreparationReportDto dto);

    //    @ApiOperation("工序列表")
    //    @PostMapping("/getProcessData")
    //    @ResponseBody
    @POST
    @Path("/getProcessData")
    public JSONObject getProcessData(@RequestBody Process process);

    //    @ApiOperation("报工")
    //    @PostMapping("/saveReportData")
    //    @ResponseBody
    @POST
    @Path("/saveReportData")
    public JSONObject saveReportData(@RequestBody CompDataDto dto);

    //    @ApiOperation("修改备料计划表状态")
    //    @PostMapping("/updatePlanStatus")
    //    @ResponseBody
    @POST
    @Path("/updatePlanStatus")
    public JSONObject updatePlanStatus(@RequestBody MaterialPreparationReportDto dto);

//    @ApiOperation("撤回报工数据")
//    @PostMapping("/withdrawReportData/{momType}")
//    @ResponseBody
    @POST
    @Path("/withdrawReportData/{momType}")
    public JSONObject withdrawReportData(@RequestBody CompData compData, @PathParam("momType") String momType);
}
