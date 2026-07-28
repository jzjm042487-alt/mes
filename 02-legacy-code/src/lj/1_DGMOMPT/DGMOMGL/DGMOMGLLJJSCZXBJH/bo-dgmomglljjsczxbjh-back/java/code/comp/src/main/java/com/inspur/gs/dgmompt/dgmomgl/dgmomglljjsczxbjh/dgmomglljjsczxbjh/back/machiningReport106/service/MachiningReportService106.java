package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningReport106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;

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
//@Api(tags = "机加执行106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/machiningReportService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MachiningReportService106 {

//    @ApiOperation("查询机加执行首页数据")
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
}
