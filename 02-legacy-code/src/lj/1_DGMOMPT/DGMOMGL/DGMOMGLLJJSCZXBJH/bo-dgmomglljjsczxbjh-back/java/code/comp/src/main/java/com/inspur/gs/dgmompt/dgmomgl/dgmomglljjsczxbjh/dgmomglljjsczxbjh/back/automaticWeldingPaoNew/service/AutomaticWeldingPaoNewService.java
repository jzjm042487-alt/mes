package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.automaticWeldingPaoNew.entity.dto.AutomaticWeldPaoNewDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.ReportingRecords;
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

//@Api(tags = "自动焊-跑屏newWeb")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AutomaticWeldingPaoNewService {

//    @ApiOperation("查询首页数据")
//    @PostMapping("/getDataByDto")
//    @ResponseBody
    @POST
    @Path("/getDataByDto")
    JSONObject getDataByDto(@RequestBody AutomaticWeldPaoNewDto dto);

//    @ApiOperation("查询明细数据")
//    @PostMapping("/getDetailDataByDto")
//    @ResponseBody
    @POST
    @Path("/getDetailDataByDto")
    JSONObject getDetailDataByDto(@RequestBody AutomaticWeldPaoNewDto dto);

//    @ApiOperation("报工记录")
//    @PostMapping("/reportingRecords")
//    @ResponseBody
    @POST
    @Path("/reportingRecords")
    JSONObject reportingRecords(@RequestBody ReportingRecords reportingRecords);

}
