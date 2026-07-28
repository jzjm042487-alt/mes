package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.edp.wf.runtime.api.payload.StartProcessPayload;
import com.inspur.edp.wf.runtime.entity.ExecutionResponse;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.WithdrawalData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.dto.FlawDetectionPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.vo.FlawDetectionPlanVo;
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

//@Api(tags = "探伤计划")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/flawDetectionPlanService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface FlawDetectionPlanService {
//    @ApiOperation("查询工号部件号")
//    @PostMapping("/queryJobNumberAndPartDrawNo")
//    @ResponseBody
    @POST
    @Path("/queryJobNumberAndPartDrawNo")
    JSONObject queryJobNumberAndPartDrawNo(@RequestBody FlawDetectionPlanDto dto);

//    @ApiOperation("查询主表数据")
//    @PostMapping("/queryMainData")
//    @ResponseBody
    @POST
    @Path("/queryMainData")
    JSONObject queryMainData(@RequestBody FlawDetectionPlanDto dto);

//    @ApiOperation("查询明细数据")
//    @PostMapping("/queryDetailData")
//    @ResponseBody
    @POST
    @Path("/queryDetailData")
    JSONObject queryDetailData(@RequestBody FlawDetectionPlanDto dto);

//    @ApiOperation("更新明细数据")
//    @PostMapping("/updateDetailData")
//    @ResponseBody
    @POST
    @Path("/updateDetailData")
    JSONObject updateDetailData(@RequestBody FlawDetectionPlanVo vo);

//    @ApiOperation("探伤报检")
//    @PostMapping("/inspection")
//    @ResponseBody
    @POST
    @Path("/inspection")
    JSONObject inspection(@RequestBody FlawDetectionPlanVo vo);



//    @ApiOperation("查询工号部件号")
//    @PostMapping("/queryJobNumberAndPartDrawNoSCGL")
//    @ResponseBody
    @POST
    @Path("/queryJobNumberAndPartDrawNoSCGL")
    JSONObject queryJobNumberAndPartDrawNoSCGL(@RequestBody FlawDetectionPlanDto dto);

//    @ApiOperation("新增或更新探伤数据")
//    @PostMapping("/addOrUpdateData")
//    @ResponseBody
    @POST
    @Path("/addOrUpdateData")
    JSONObject addOrUpdateData(@RequestBody FlawDetectionPlanVo vo);



    /**
     * 审批流-----开始提交审批   bizDefKey：必传  dataId：必传
     *
     * @param startProcessPayload
     * @return
     */
    @POST
    @Path("/startProcess")
    ExecutionResponse startProcess(@RequestBody StartProcessPayload startProcessPayload);



//    @ApiOperation("新增探伤审批数据")
//    @PostMapping("/addApprovalData")
//    @ResponseBody
    @POST
    @Path("/addApprovalData")
    JSONObject addApprovalData(@RequestBody WithdrawalData data);


//    @ApiOperation("102委托下发")
//    @PostMapping("/delegate102")
//    @ResponseBody
    @POST
    @Path("/delegate102")
    JSONObject delegate102(@RequestBody FlawDetectionPlanDto dto);



//    @ApiOperation("102委托下发PDF")
//    @PostMapping("/delegate102Pdf")
//    @ResponseBody
    @POST
    @Path("/delegate102Pdf")
    JSONObject delegate102Pdf(@RequestBody FlawDetectionPlanDto dto);
}
