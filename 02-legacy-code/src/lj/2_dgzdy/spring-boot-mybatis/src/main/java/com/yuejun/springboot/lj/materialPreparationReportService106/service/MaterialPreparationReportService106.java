package com.yuejun.springboot.lj.materialPreparationReportService106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.Process;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.CompData;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto.CompDataDto;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "备料执行106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialPreparationReportService106")
public interface MaterialPreparationReportService106 {

    @ApiOperation("查询备料执行首页数据")
    @PostMapping("/getMainData")
    @ResponseBody
    public JSONObject getMainData(@RequestBody MaterialPreparationReportDto dto);

    @ApiOperation("零件列表")
    @PostMapping("/getCompOrderData")
    @ResponseBody
    public JSONObject getCompOrderData(@RequestBody MaterialPreparationReportDto dto);

    @ApiOperation("工序列表")
    @PostMapping("/getProcessData")
    @ResponseBody
    public JSONObject getProcessData(@RequestBody Process process);

    @ApiOperation("报工")
    @PostMapping("/saveReportData")
    @ResponseBody
    public JSONObject saveReportData(@RequestBody CompDataDto dto);

    @ApiOperation("修改备料计划表状态")
    @PostMapping("/updatePlanStatus")
    @ResponseBody
    public JSONObject updatePlanStatus(@RequestBody MaterialPreparationReportDto dto);

    @ApiOperation("撤回报工数据")
    @PostMapping("/withdrawReportData/{momType}")
    @ResponseBody
    public JSONObject withdrawReportData(@RequestBody CompData compData, @PathVariable("momType") String momType);
}
