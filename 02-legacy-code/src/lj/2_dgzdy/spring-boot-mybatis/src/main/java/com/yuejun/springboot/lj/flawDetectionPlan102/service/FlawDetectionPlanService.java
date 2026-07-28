package com.yuejun.springboot.lj.flawDetectionPlan102.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.flawDetectionPlan102.entity.WithdrawalData;
import com.yuejun.springboot.lj.flawDetectionPlan102.entity.dto.FlawDetectionPlanDto;
import com.yuejun.springboot.lj.flawDetectionPlan102.vo.FlawDetectionPlanVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "探伤计划")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/flawDetectionPlanService")
public interface FlawDetectionPlanService {
    @ApiOperation("查询工号部件号")
    @PostMapping("/queryJobNumberAndPartDrawNo")
    @ResponseBody
    JSONObject queryJobNumberAndPartDrawNo(@RequestBody FlawDetectionPlanDto dto);

    @ApiOperation("查询主表数据")
    @PostMapping("/queryMainData")
    @ResponseBody
    JSONObject queryMainData(@RequestBody FlawDetectionPlanDto dto);

    @ApiOperation("查询明细数据")
    @PostMapping("/queryDetailData")
    @ResponseBody
    JSONObject queryDetailData(@RequestBody FlawDetectionPlanDto dto);

    @ApiOperation("更新明细数据")
    @PostMapping("/updateDetailData")
    @ResponseBody
    JSONObject updateDetailData(@RequestBody FlawDetectionPlanVo vo);

    @ApiOperation("探伤报检")
    @PostMapping("/inspection")
    @ResponseBody
    JSONObject inspection(@RequestBody FlawDetectionPlanVo vo);



    @ApiOperation("查询工号部件号")
    @PostMapping("/queryJobNumberAndPartDrawNoSCGL")
    @ResponseBody
    JSONObject queryJobNumberAndPartDrawNoSCGL(@RequestBody FlawDetectionPlanDto dto);

    @ApiOperation("新增或更新探伤数据")
    @PostMapping("/addOrUpdateData")
    @ResponseBody
    JSONObject addOrUpdateData(@RequestBody FlawDetectionPlanVo vo);


    @ApiOperation("新增探伤审批数据")
    @PostMapping("/addApprovalData")
    @ResponseBody
    JSONObject addApprovalData(@RequestBody WithdrawalData data);

    @ApiOperation("102委托下发")
    @PostMapping("/delegate102")
    @ResponseBody
    JSONObject delegate102(@RequestBody FlawDetectionPlanDto dto);

    @ApiOperation("102委托下发PDF")
    @PostMapping("/delegate102Pdf")
    @ResponseBody
    JSONObject delegate102Pdf(@RequestBody FlawDetectionPlanDto dto);
}
