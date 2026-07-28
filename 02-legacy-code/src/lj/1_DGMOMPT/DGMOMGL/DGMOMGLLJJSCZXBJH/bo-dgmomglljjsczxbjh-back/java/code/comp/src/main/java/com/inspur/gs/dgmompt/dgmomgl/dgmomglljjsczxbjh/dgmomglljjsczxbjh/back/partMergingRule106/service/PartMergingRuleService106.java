package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.entity.PartMergingRule;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.entity.dto.PartMergingRuleDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

//@Api(tags = "部件合并规则106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/partMergingRule106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface PartMergingRuleService106 {
//    @ApiOperation("查询数据")
//    @PostMapping("/queryData")
//    @ResponseBody
    @POST
    @Path("/queryData")
    JSONObject queryData(@RequestBody PartMergingRuleDto dto);

//    @ApiOperation("保存数据")
//    @PostMapping("/saveData")
//    @ResponseBody
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody List<PartMergingRule> partMergingRuleList);

//    @ApiOperation("删除主表数据")
//    @PostMapping("/deleteMainData")
//    @ResponseBody
    @POST
    @Path("/deleteMainData")
    JSONObject deleteMainData(@RequestBody PartMergingRuleDto dto);

//    @ApiOperation("删除明细数据")
//    @PostMapping("/deleteDetailData")
//    @ResponseBody
    @POST
    @Path("/deleteDetailData")
    JSONObject deleteDetailData(@RequestBody PartMergingRuleDto dto);


//    @ApiOperation("删除订单数据")
//    @GetMapping("/deleteOrderData")
//    @ResponseBody
    @GET
    @Path("/deleteOrderData")
    JSONObject deleteOrderData(@QueryParam(value = "orderId") String orderId);

}
