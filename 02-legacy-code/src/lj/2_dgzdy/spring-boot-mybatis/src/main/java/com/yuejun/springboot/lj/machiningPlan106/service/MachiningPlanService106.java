package com.yuejun.springboot.lj.machiningPlan106.service;

import com.alibaba.fastjson.JSONObject;

import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.MaterialPreparationDetail;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.PartOrder;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.dto.ProcessDto;
import com.yuejun.springboot.lj.materialPreparationPlan106New.vo.PartOrderVo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "机加计划106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/machiningPlanService106")
public interface MachiningPlanService106 {
    @ApiOperation("查询工号数据")
    @PostMapping("/getJobNumberData")
    @ResponseBody
    JSONObject getJobNumberData(@RequestBody PartOrderVo vo);

    @ApiOperation("查询机加首页订单数据")
    @PostMapping("/getMainData")
    @ResponseBody
    JSONObject getMainData(@RequestBody PartOrder partOrder);

    @ApiOperation("查询机加明细数据")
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

}
