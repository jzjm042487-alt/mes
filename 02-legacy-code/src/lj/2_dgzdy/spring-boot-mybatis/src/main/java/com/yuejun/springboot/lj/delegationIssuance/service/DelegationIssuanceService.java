package com.yuejun.springboot.lj.delegationIssuance.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.delegationIssuance.entity.dto.DelegationIssuanceDto;
import com.yuejun.springboot.lj.delegationIssuance.vo.DelegationIssuanceVo;
import com.yuejun.springboot.lj.grooveFeeding103.entity.GrooveFeeding;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;

@Api(tags = "委托下发")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/delegationIssuance")
public interface DelegationIssuanceService {
    @ApiOperation("委托下发首页")
    @RequestMapping("/delegationIssuanceIndex")
    @ResponseBody
    JSONObject delegationIssuanceIndex(@RequestBody DelegationIssuanceDto dto);
    @ApiOperation("委托下发明细")
    @RequestMapping("/delegationIssuanceDetail")
    @ResponseBody
    JSONObject delegationIssuanceDetail(@RequestBody DelegationIssuanceDto dto);

    @ApiOperation("委托下发")
    @RequestMapping("/delegationIssuance")
    @ResponseBody
    JSONObject delegationIssuance(@RequestBody DelegationIssuanceVo vo);

    @ApiOperation("委托下发104")
    @RequestMapping("/delegationIssuance104")
    @ResponseBody
    JSONObject delegationIssuance104(@RequestBody DelegationIssuanceDto dto);

    @ApiOperation("生成委托下发明细PDF")
    @RequestMapping("/generateDelegationIssuanceDetailPdf")
    void generateDelegationIssuanceDetailPdf(@RequestBody DelegationIssuanceVo vo, HttpServletResponse response);
    @ApiOperation("生成委托下发明细excel")
    @RequestMapping("/generateDelegationIssuanceDetailExcel")
    void generateDelegationIssuanceDetailExcel(@RequestBody DelegationIssuanceDto dto, HttpServletResponse response);
    @ApiOperation("委托下发102")
    @PostMapping("/issueDelegation102")
    @ResponseBody
    JSONObject issueDelegation102(@RequestBody DelegationIssuanceVo vo);

    @ApiOperation("调郭老板委托下发接口")
    @RequestMapping("/updateDelegationIssuance")
    @ResponseBody
    JSONObject updateDelegationIssuance(@RequestBody DelegationIssuanceVo vo);

    @ApiOperation("调郭老板委托下发接口104")
    @RequestMapping("/updateDelegationIssuance104")
    @ResponseBody
    JSONObject updateDelegationIssuance(@RequestBody DelegationIssuanceDto dto);

    @ApiOperation("查询pdf下发记录")
    @RequestMapping("/queryPdfIssueRecord")
    @ResponseBody
    JSONObject queryPdfIssueRecord(@RequestBody DelegationIssuanceDto dto);

    @ApiOperation("pdf下发101")
    @PostMapping("/issuePdf101")
    @ResponseBody
    JSONObject issuePdf101(@RequestBody DelegationIssuanceDto dto);


    @ApiOperation("发起计划")
    @PostMapping("/initiatePlan")
    @ResponseBody
    JSONObject initiatePlan(@RequestBody DelegationIssuanceVo vo);


    @ApiOperation("查询流程号下拉")
    @RequestMapping("/queryProcessNo")
    @ResponseBody
    JSONObject queryProcessNo(@RequestBody DelegationIssuanceDto dto);
}
