package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.entity.BidConfigure;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.bidConfigure.entity.dto.BidConfigureDto;

import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "标书配置")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/bidConfigureService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface BidConfigureService {
//    @ApiOperation("获取标书配置数据")
//    @PostMapping("/queryBsData")
//    @ResponseBody
    @POST
    @Path("/queryBsData")
    JSONObject queryBsData(@RequestBody BidConfigureDto dto);

//    @ApiOperation("获取标书配置明细数据")
//    @PostMapping("/queryBsMxData")
//    @ResponseBody
    @POST
    @Path("/queryBsMxData")

    JSONObject queryBsMxData(@RequestBody BidConfigureDto dto);

//    @ApiOperation("获取标书接收数据")
//    @PostMapping("/queryBsJsData")
//    @ResponseBody
    @POST
    @Path("/queryBsJsData")
    JSONObject queryBsJsData(@RequestBody BidConfigureDto dto);

//    @ApiOperation("更新标书配置数据")
//    @PostMapping("/updateBsData")
//    @ResponseBody
    @POST
    @Path("/updateBsData")
    JSONObject updateBsData(@RequestBody BidConfigure bid);

//    @ApiOperation("删除标书配置数据")
//    @GetMapping("/deleteBsData/{ids}")
//    @ResponseBody
    @GET
    @Path("/deleteBsData/{ids}")
    JSONObject deleteBsData(@PathParam("ids") String ids);

//    @ApiOperation("删除标书配置明细数据")
//    @GetMapping("/deleteBsMxData/{ids}")
//    @ResponseBody
    @GET
    @Path("/deleteBsMxData/{ids}")
    JSONObject deleteBsMxData(@PathParam("ids") String ids);

//    @ApiOperation("保存标书配置数据")
//    @PostMapping("/saveBsData")
//    @ResponseBody
    @POST
    @Path("/saveBsData")
    JSONObject saveBsData(@RequestBody BidConfigure bid);
//
//    @ApiOperation("导入标书配置数据")
//    @PostMapping("/importBsData")
//    @ResponseBody
//    JSONObject importBsData(@RequestBody MultipartBody file);

}
