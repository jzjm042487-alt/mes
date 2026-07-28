package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.entity.Packing;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.vo.PackingVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "包装")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/packing")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PackingService {
//    @ApiOperation("查询包号")
//    @GetMapping("/getPackingNo/{nowTime}")
//    @ResponseBody
    @GET
    @Path("/getPackingNo/{nowTime}")
    JSONObject getPackingNo(@PathParam(value = "nowTime") String nowTime);//查询包号以及保存包号
//    @ApiOperation("查询在制品")
//    @PostMapping("/getXBKData")
//    @ResponseBody
    @POST
    @Path("/getXBKData")
    JSONObject getXBKData(@RequestBody Packing packing);//查询包号以及保存包号

//    @ApiOperation("查询包号列表")
//    @PostMapping("/getPackingData")
//    @ResponseBody
    @POST
    @Path("/getPackingData")
    JSONObject getPackingData(@RequestBody Packing packing);//查询包号以及保存包号
//    @ApiOperation("下拉列表")
//    @PostMapping("/pullDown/{status}")
//    @ResponseBody
    @POST
    @Path("/pullDown/{status}")
    JSONObject pullDown(@RequestBody Packing packing,@PathParam(value = "status") String status);//查询包号以及保存包号
//    @ApiOperation("保存")
//    @PostMapping("/savePackingData")
//    @ResponseBody
    @POST
    @Path("/savePackingData")
    JSONObject savePackingData(@RequestBody PackingVo vo);//查询包号以及保存包号
}
