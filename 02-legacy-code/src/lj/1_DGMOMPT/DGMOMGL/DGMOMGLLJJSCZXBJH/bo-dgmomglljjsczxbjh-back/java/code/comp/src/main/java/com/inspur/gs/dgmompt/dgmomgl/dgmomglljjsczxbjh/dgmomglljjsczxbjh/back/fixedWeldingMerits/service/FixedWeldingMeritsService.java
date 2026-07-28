package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.fixedWeldingMerits.vo.Query;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Api(tags = "固定焊绩效")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/fixedWeldingMerits")

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface FixedWeldingMeritsService {
//    @ApiOperation("绩效查询")
//    @PostMapping("/selectMeritsData")
//    @ResponseBody
    @POST
    @Path("/selectMeritsData")
    JSONObject selectMeritsData(@RequestBody Query vo);//明细
//
//    @ApiOperation("工序或工步")
//    @PostMapping("/queryProcesses/{status}")
//    @ResponseBody
    @POST
    @Path("/queryProcesses/{status}")
    JSONObject queryProcesses(@PathParam(value = "status") String status);//工序或工步
}
