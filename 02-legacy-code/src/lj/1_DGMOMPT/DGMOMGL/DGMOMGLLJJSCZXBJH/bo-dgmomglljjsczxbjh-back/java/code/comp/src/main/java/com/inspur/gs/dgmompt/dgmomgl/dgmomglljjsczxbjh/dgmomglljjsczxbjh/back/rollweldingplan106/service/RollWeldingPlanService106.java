package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.ComponentData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.dto.ComponentDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.vo.RollWeldingPlanVo;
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
import java.util.Map;

//@Api(tags = "卷焊计划106")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/rollWeldingPlanService106")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface RollWeldingPlanService106 {
//    @PostMapping("/getPartOrderData")
//    @ResponseBody
    @POST
    @Path("/getPartOrderData")
    public JSONObject getPartOrderData(@RequestBody PartOrder partOrder);
//    @PostMapping("/getCompData")
//    @ResponseBody
    @POST
    @Path("/getCompData")
    public JSONObject getCompData(@RequestBody PartOrder partOrder);
//    @ApiOperation("首页列表查询")
//    @PostMapping("/getRollWeldingData")
//    @ResponseBody
    @POST
    @Path("/getRollWeldingData")
    public JSONObject getRollWeldingData(@RequestBody ComponentDataDto dto);
//    @PostMapping("/getClassData106")
//    @ResponseBody
    @POST
    @Path("/getClassData106")
    public JSONObject getClassData106();
//    @PostMapping("/saveRollWeldingPlanData106")
//    @ResponseBody
    @POST
    @Path("/saveRollWeldingPlanData106")
    public JSONObject saveRollWeldingPlanData106(@RequestBody RollWeldingPlanVo vo);
//    @ApiOperation("查看参数")
//    @PostMapping("/checkParam")
//    @ResponseBody
    @POST
    @Path("/checkParam")
    public JSONObject checkParam(@RequestBody ComponentData componentData);

    @POST
    @Path("/addRollWeldingReport")
    public JSONObject addRollWeldingReport(@RequestBody Map paramMap);
}
