package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.AssemblyReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto.AssemblyReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.Process;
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

//@Api(tags = "装配执行106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/assemblyReportService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AssemblyReportService106 {

//    @ApiOperation("查询装配执行首页数据")
//    @PostMapping("/getMainData")
//    @ResponseBody
    @POST
    @Path("/getMainData")
    public JSONObject getMainData(@RequestBody AssemblyReportDto dto);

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
//    @ApiOperation("报工记录")
//    @PostMapping("/getReportData")
//    @ResponseBody
    @POST
    @Path("/getReportData")
    public JSONObject getReportData(@RequestBody AssemblyPlanDto dto);

//    @ApiOperation("撤回装配报工")
//    @PostMapping("/withdrawReportData")
//    @ResponseBody
    @POST
    @Path("/withdrawReportData")
    public JSONObject withdrawReportData(@RequestBody AssemblyReportData data);
}
