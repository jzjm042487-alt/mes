package com.yuejun.springboot.lj.flawDetectionExtendPlan.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.machineWelding102.vo.MachineWeldingVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "探伤接长班计划")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/flawDetectionExtendPlan")
public interface FlawDetectionExtendPlanService {
    @ApiOperation("保存探伤接长班计划数据")
    @PostMapping("/saveFlawDetectionExtendPlanData")
    @ResponseBody
    JSONObject saveFlawDetectionExtendPlanData(@RequestBody MachineWeldingVo vo);
}
