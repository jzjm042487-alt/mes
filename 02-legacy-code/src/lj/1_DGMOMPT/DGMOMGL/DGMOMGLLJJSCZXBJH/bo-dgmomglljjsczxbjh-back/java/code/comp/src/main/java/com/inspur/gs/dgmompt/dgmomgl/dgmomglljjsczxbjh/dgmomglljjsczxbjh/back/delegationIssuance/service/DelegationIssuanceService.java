package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.dto.DelegationIssuanceDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.vo.DelegationIssuanceVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;

//@Api(tags = "委托下发")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/delegationIssuance")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface DelegationIssuanceService {
//    @ApiOperation("委托下发首页")
//    @RequestMapping("/delegationIssuanceIndex")
//    @ResponseBody

    @POST
    @Path("/delegationIssuanceIndex")
    JSONObject delegationIssuanceIndex(@RequestBody DelegationIssuanceDto dto);
//    @ApiOperation("委托下发明细")
//    @RequestMapping("/delegationIssuanceDetail")
//    @ResponseBody
    @POST
    @Path("/delegationIssuanceDetail")
    JSONObject delegationIssuanceDetail(@RequestBody DelegationIssuanceDto dto);
//    @ApiOperation("委托下发")
//    @RequestMapping("/delegationIssuance")
//    @ResponseBody
    @POST
    @Path("/delegationIssuance")
    JSONObject delegationIssuance(@RequestBody DelegationIssuanceVo vo);

//    @ApiOperation("委托下发104")
//    @RequestMapping("/delegationIssuance104")
//    @ResponseBody
    @POST
    @Path("/delegationIssuance104")
    JSONObject delegationIssuance104(@RequestBody DelegationIssuanceDto dto);

//    @ApiOperation("生成委托下发明细PDF")
//    @RequestMapping("/generateDelegationIssuanceDetailPdf")
    @POST
    @Path("/generateDelegationIssuanceDetailPdf")
    void generateDelegationIssuanceDetailPdf(@RequestBody DelegationIssuanceVo vo, @Context HttpServletResponse response);

//    @ApiOperation("生成委托下发明细excel")
//    @RequestMapping("/generateDelegationIssuanceDetailExcel")
    @POST
    @Path("/generateDelegationIssuanceDetailExcel")
    void generateDelegationIssuanceDetailExcel(@RequestBody DelegationIssuanceDto dto,@Context HttpServletResponse response);
//    @ApiOperation("委托下发102")
//    @PostMapping("/issueDelegation102")
//    @ResponseBody
    @POST
    @Path("/issueDelegation102")
    JSONObject issueDelegation102(@RequestBody DelegationIssuanceVo vo);

//    @ApiOperation("调郭老板委托下发接口")
//    @RequestMapping("/updateDelegationIssuance")
//    @ResponseBody
    @POST
    @Path("/updateDelegationIssuance")
    JSONObject updateDelegationIssuance(@RequestBody DelegationIssuanceVo vo);

//    @ApiOperation("调郭老板委托下发接口104")
//    @RequestMapping("/updateDelegationIssuance104")
//    @ResponseBody
    @POST
    @Path("/updateDelegationIssuance104")
    JSONObject updateDelegationIssuance(@RequestBody DelegationIssuanceDto dto);

//    @ApiOperation("查询pdf下发记录")
//    @RequestMapping("/queryPdfIssueRecord")
//    @ResponseBody
    @POST
    @Path("/queryPdfIssueRecord")
    JSONObject queryPdfIssueRecord(@RequestBody DelegationIssuanceDto dto);

//    @ApiOperation("pdf下发101")
//    @PostMapping("/issuePdf101")
//    @ResponseBody
    @POST
    @Path("/issuePdf101")
    JSONObject issuePdf101(@RequestBody DelegationIssuanceDto dto);


//    @ApiOperation("发起计划")
//    @PostMapping("/initiatePlan")
//    @ResponseBody
    @POST
    @Path("/initiatePlan")
    JSONObject initiatePlan(@RequestBody DelegationIssuanceVo vo);

//    @ApiOperation("查询流程号下拉")
//    @RequestMapping("/queryProcessNo")
//    @ResponseBody
    @POST
    @Path("/queryProcessNo")
    JSONObject queryProcessNo(@RequestBody DelegationIssuanceDto dto);
}
