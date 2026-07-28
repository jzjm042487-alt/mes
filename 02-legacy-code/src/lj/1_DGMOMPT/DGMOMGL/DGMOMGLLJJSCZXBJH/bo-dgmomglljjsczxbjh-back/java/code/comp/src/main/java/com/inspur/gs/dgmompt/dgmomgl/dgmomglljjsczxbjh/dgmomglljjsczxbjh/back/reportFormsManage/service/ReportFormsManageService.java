package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity.dto.ReportFormsDto;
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

//@Api(tags = "报表管理")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/reportFormsManageService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ReportFormsManageService {
//    @ApiOperation("获取报表管理首页数据")
//    @PostMapping("/queryReportData")
//    @ResponseBody
    @POST
    @Path("/queryReportData")
    JSONObject queryReportData(@RequestBody ReportFormsDto dto);

//    @ApiOperation("获取报表管理明细数据")
//    @PostMapping("/queryReportDetailData")
//    @ResponseBody
    @POST
    @Path("/queryReportDetailData")
    JSONObject queryReportDetailData(@RequestBody ReportFormsDto dto);


}
