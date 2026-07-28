package com.yuejun.springboot.lj.materialPreparationPlan106New.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.PartOrder;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.dto.ProcessDto;
import com.yuejun.springboot.lj.materialPreparationPlan106New.vo.PartOrderVo;
import com.yuejun.springboot.lj.materialPreparationPlan106New.vo.ProcessVo;
import com.yuejun.springboot.lj.rollweldingplan106.entity.ComponentData;
import com.yuejun.springboot.lj.rollweldingplan106.entity.dto.ComponentDataDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "备料计划New106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106New")
public interface MaterialPreparationPlanService106New {
    @ApiOperation("查询工号数据")
    @PostMapping("/getJobNumberData")
    @ResponseBody
    JSONObject getJobNumberData(@RequestBody PartOrderVo vo);

    @ApiOperation("查询备料首页数据")
    @PostMapping("/getMainData")
    @ResponseBody
    JSONObject getMainData(@RequestBody PartOrder partOrder);

    @ApiOperation("查询备料明细数据")
    @PostMapping("/getDetailData")
    @ResponseBody
    JSONObject getDetailData(@RequestBody PartOrder partOrder);

    @ApiOperation("保存计划数据")
    @PostMapping("/savePlanData")
    @ResponseBody
    JSONObject savePlanData(@RequestBody List<MaterialPreparationDetail> details);

    @ApiOperation("工序列表")
    @GetMapping("/getProcessList/{momBatchOrderId}")
    @ResponseBody
    JSONObject getProcessList(@PathVariable("momBatchOrderId") String momBatchOrderId);

    @ApiOperation("查询标准工序")
    @PostMapping("/getStandardProcessData")
    @ResponseBody
    JSONObject getStandardProcessData(@RequestBody ProcessDto dto);

    @ApiOperation("查询上次历史工序")
    @PostMapping("/getLastHistoryProcessData")
    @ResponseBody
    JSONObject getLastHistoryProcessData(@RequestBody PartOrder partOrder);

    @ApiOperation("下发设备")
    @PostMapping("/dispatchDevice")
    @ResponseBody
    JSONObject dispatchDevice(@RequestBody List<MaterialPreparationDetail> details);

    @ApiOperation("卷焊首页列表查询")
    @PostMapping("/getRollWeldingData")
    @ResponseBody
    JSONObject getRollWeldingData(@RequestBody PartOrder partOrder);

    @ApiOperation("查看参数")
    @PostMapping("/checkParam")
    @ResponseBody
    JSONObject checkParam(@RequestBody MaterialPreparationDetail detail);

    @ApiOperation("派工撤回")
    @PostMapping("/withdraw/{momType}")
    @ResponseBody
    JSONObject withdraw(@RequestBody List<MaterialPreparationDetail> details,@PathVariable(value = "momType") String momType);
}
