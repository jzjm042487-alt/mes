package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.StandardSystem;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.standardSystem.entity.dto.StandardSystemDto;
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

//@Api(tags = "车间标准体系")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/standardSystem")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface StandardSystemService {
//    @ApiOperation("查询数据")
//    @PostMapping("/queryData")
//    @ResponseBody
    @POST
    @Path("/queryData")
    JSONObject queryData(@RequestBody StandardSystemDto dto);

//    @ApiOperation("新增主表数据")
//    @PostMapping("/addMainData")
//    @ResponseBody
    @POST
    @Path("/addMainData")
    JSONObject addMainData(@RequestBody StandardSystem standardSystem);

//    @ApiOperation("删除主表数据")
//    @PostMapping("/deleteMainData")
//    @ResponseBody
    @POST
    @Path("/deleteMainData")
    JSONObject deleteMainData(@RequestBody StandardSystemDto dto);

//    @ApiOperation("修改主表数据")
//    @PostMapping("/updateMainData")
//    @ResponseBody
    @POST
    @Path("/updateMainData")
    JSONObject updateMainData(@RequestBody StandardSystem standardSystem);

//    @ApiOperation("获取明细数据")
//    @PostMapping("/getDetailData")
//    @ResponseBody
    @POST
    @Path("/getDetailData")
    JSONObject getDetailData(@RequestBody StandardSystem standardSystem);
//    @ApiOperation("获取证书列表")
//    @PostMapping("/getCertificateList")
//    @ResponseBody
    @POST
    @Path("/getCertificateList")
    JSONObject getCertificateList(@RequestBody StandardSystemDto dto);

//    @ApiOperation("焊工施焊业绩")
//    @PostMapping("/getHgShYj")
//    @ResponseBody
    @POST
    @Path("/getHgShYj")
    JSONObject getHgShYj(@RequestBody StandardSystemDto dto);

//    @ApiOperation("通过标准体系、分厂名称、项目代号获取明细数据")
//    @PostMapping("/getDetailDataByBztxAndFcmcAndXmdh")
//    @ResponseBody
    @POST
    @Path("/getDetailDataByBztxAndFcmcAndXmdh")
    JSONObject getDetailDataByBztxAndFcmcAndXmdh(@RequestBody StandardSystemDto dto);
}
