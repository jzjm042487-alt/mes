package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.MaterialAndSpe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.PiggingData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.piggingData.entity.dto.PiggingDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "通球基础数据")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/piggingDataService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PiggingDataService {
//    @ApiOperation("工号部件号")
//    @PostMapping("/getPartOrderData")
//    @ResponseBody
    @POST
    @Path("/getPartOrderData")
    public JSONObject getPartOrderData(@RequestBody PiggingDto dto);

//    @ApiOperation("查询数据")
//    @PostMapping("/queryData")
//    @ResponseBody
    @POST
    @Path("/queryData")
    public JSONObject queryData(@RequestBody PiggingDto dto);

//    @ApiOperation("查询材质规格数据")
//    @PostMapping("/getMaterialSpeData")
//    @ResponseBody
    @POST
    @Path("/getMaterialSpeData")
    public JSONObject getMaterialSpeData(@RequestBody PiggingDto dto);


//@ApiOperation("查询工作压力以及试验压力数据")
//@PostMapping("/getWorkPressureData")
//@ResponseBody
    @POST
    @Path("/getWorkPressureData")
    public JSONObject getWorkPressureData(@RequestBody PiggingDto dto);

//    @ApiOperation("保存数据")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    public JSONObject saveData(@RequestBody PiggingData piggingData);

//    @ApiOperation("修改数据")
//    @PostMapping("/updateData")
//    @ResponseBody
    @POST
    @Path("/updateData")
    public JSONObject updateData(@RequestBody PiggingData piggingData);

//    @ApiOperation("删除数据")
//    @PostMapping("/deletedData/{ids}")
//    @ResponseBody
    @POST
    @Path("/deletedData/{ids}")
    public JSONObject deletedData(@PathParam(value = "ids") String ids);

//    @ApiOperation("查询管子规格")
//    @PostMapping("/getTubeSpecData")
//    @ResponseBody
    @POST
    @Path("/getTubeSpecData")
    JSONObject getTubeSpecData(@RequestBody MaterialAndSpe materialAndSpe);

//    @ApiOperation("查询弯管半径")
//    @PostMapping("/getBendRadiusData")
//    @ResponseBody
    @POST
    @Path("/getBendRadiusData")
    JSONObject getBendRadiusData(@RequestBody MaterialAndSpe materialAndSpe);
}
