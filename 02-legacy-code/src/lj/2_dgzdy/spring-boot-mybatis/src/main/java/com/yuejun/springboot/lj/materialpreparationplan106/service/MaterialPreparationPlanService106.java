package com.yuejun.springboot.lj.materialpreparationplan106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialpreparationplan106.entity.MaterialPreparationDetail;
import com.yuejun.springboot.lj.materialpreparationplan106.entity.PartOrder;
import com.yuejun.springboot.lj.materialpreparationplan106.entity.dto.ProcessDto;
import com.yuejun.springboot.lj.materialpreparationplan106.vo.PartOrderVo;
import com.yuejun.springboot.lj.materialpreparationplan106.vo.ProcessVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "备料计划106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialPreparationPlanService106")
public interface MaterialPreparationPlanService106 {
    @ApiOperation("查询部件订单数据")
    @PostMapping("/getPartOrderData")
    @ResponseBody
    JSONObject getPartOrderData(@RequestBody PartOrderVo vo);

//    @ApiOperation("查询部件订单数据")
//    @PostMapping("/getPartOrderData")
//    @ResponseBody
//    JSONObject getPartOrderData(@RequestBody PartOrderVo vo);

    @ApiOperation("查询备料部件订单数据")
    @PostMapping("/getMainData")
    @ResponseBody
    JSONObject getMainData(@RequestBody PartOrder partOrder);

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

    @ApiOperation("批量删除派工单")
    @PostMapping("/deleteDispatchOrder")
    @ResponseBody
    JSONObject deleteDispatchOrder(@RequestBody ProcessDto dto);

    @ApiOperation("新增派工单")
    @PostMapping("/insertDispatchOrder")
    @ResponseBody
    JSONObject insertDispatchOrder(@RequestBody ProcessVo vo);

}
