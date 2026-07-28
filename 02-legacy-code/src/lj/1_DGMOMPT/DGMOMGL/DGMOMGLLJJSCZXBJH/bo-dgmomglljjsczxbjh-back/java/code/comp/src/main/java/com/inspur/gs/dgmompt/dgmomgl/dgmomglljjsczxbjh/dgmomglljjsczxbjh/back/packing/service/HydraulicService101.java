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

//@Api(tags = "101水压")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/Hydraulic101")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface HydraulicService101 {
//    @ApiOperation("查询水压批次号")
//    @GetMapping("/getPackingNo/{nowTime}")
//    @ResponseBody
    @GET
    @Path("/getPackingNo/{nowTime}")
    JSONObject getPackingNo(@PathParam(value = "nowTime") String nowTime);//查询查询水压批次号以及保存查询水压批次号
//    @ApiOperation("查询在制品")
//    @PostMapping("/getXBKData")
//    @ResponseBody
    @POST
    @Path("/getXBKData")
    JSONObject getXBKData(@RequestBody Packing packing);//

//    @ApiOperation("查询包号列表")
//    @PostMapping("/getPackingData")
//    @ResponseBody
    @POST
    @Path("/getPackingData")
    JSONObject getPackingData(@RequestBody Packing packing);
//    @ApiOperation("下拉列表")
//    @PostMapping("/pullDown/{status}")
//    @ResponseBody
    @POST
    @Path("/pullDown/{status}")
    JSONObject pullDown(@RequestBody Packing packing,@PathParam(value = "status") String status);
 //    @ApiOperation("保存")
//    @PostMapping("/savePackingData")
//    @ResponseBody
    @POST
    @Path("/savePackingData")
    JSONObject savePackingData(@RequestBody PackingVo vo);

//    @ApiOperation("保存水压201")
//    @PostMapping("/saveHydraulicData201")
//    @ResponseBody
    @POST
    @Path("/saveHydraulicData201")
    JSONObject saveHydraulicData201(@RequestBody PackingVo vo);

//    @ApiOperation("提交水压201")
//    @PostMapping("/commitHydraulicData201")
//    @ResponseBody
    @POST
    @Path("/commitHydraulicData201")
    JSONObject commitHydraulicData201(@RequestBody PackingVo vo);
}
