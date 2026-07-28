package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.CompDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.entity.dto.ComponentDataReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.vo.RollWeldingReportVo;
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

//@Api(tags = "卷焊报工106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/rollWeldingReportService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface RollWeldingReportService106 {

//    @ApiOperation("首页列表查询")
//    @PostMapping("/getRollWeldingData")
//    @ResponseBody
    @POST
    @Path("/getRollWeldingData")
    public JSONObject getRollWeldingData(@RequestBody ComponentDataReportDto dto);
//    @ApiOperation("明细列表查询")
//    @PostMapping("/getRollWeldingDetailData")
//    @ResponseBody
    @POST
    @Path("/getRollWeldingDetailData")
    public JSONObject getRollWeldingDetailData(@RequestBody ComponentDataReportDto dto);
//    @PostMapping("/rollWeldingDataReport106")
//    @ResponseBody
    @POST
    @Path("/rollWeldingDataReport106")
    public JSONObject rollWeldingDataReport106(@RequestBody CompDataDto dto);

}
