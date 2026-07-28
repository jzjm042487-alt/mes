package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.entity.MaterialOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialreceiving103.entity.dto.MaterialOrderDto;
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

//@Api(tags = "收料103")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialReceiving103")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MaterialReceivingService {
//    @ApiOperation("查询工号、部件图号数据")
//    @PostMapping("/getPartOrderData")
//    @ResponseBody
    @POST
    @Path("/getPartOrderData")
    JSONObject getPartOrderData(@RequestBody MaterialOrderDto dto);
//    @ApiOperation("查询部件图号")
//    @PostMapping("/getPartData")
//    @ResponseBody
    @POST
    @Path("/getPartData")
    JSONObject getPartData(@RequestBody MaterialOrderDto dto);
//    @ApiOperation("查询零件图号数据")
//    @PostMapping("/getCompData")
//    @ResponseBody
    @POST
    @Path("/getCompData")
    JSONObject getCompData(@RequestBody MaterialOrderDto dto);

//    @ApiOperation("查询接长形式数据")
//    @PostMapping("/getMomFormData")
//    @ResponseBody
    @POST
    @Path("/getMomFormData")
    JSONObject getMomFormData(@RequestBody MaterialOrderDto dto);

//    @ApiOperation("查询材质规格数据")
//    @PostMapping("/getMaterOrSpeData")
//    @ResponseBody
    @POST
    @Path("/getMaterOrSpeData")
    JSONObject getMaterOrSpeData(@RequestBody MaterialOrderDto dto);

//    @ApiOperation("保存数据")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody MaterialOrder order);

//    @ApiOperation("查询数据")
//    @PostMapping("/getData")
//    @ResponseBody
    @POST
    @Path("/getData")
    JSONObject getData(@RequestBody MaterialOrderDto dto);
}
