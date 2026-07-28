package com.yuejun.springboot.lj.assemblyReport106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.yuejun.springboot.lj.assemblyReport106.entity.AssemblyReportData;
import com.yuejun.springboot.lj.assemblyReport106.entity.dto.AssemblyReportDto;
import com.yuejun.springboot.lj.assemblyReport106.entity.dto.CompDataDto;

import com.yuejun.springboot.lj.materialpreparationplan106.entity.Process;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "装配执行106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/assemblyReportService106")
public interface AssemblyReportService106 {

    @ApiOperation("查询装配执行首页数据")
    @PostMapping("/getMainData")
    @ResponseBody
    public JSONObject getMainData(@RequestBody AssemblyReportDto dto);

    @ApiOperation("工序列表")
    @PostMapping("/getProcessData")
    @ResponseBody
    public JSONObject getProcessData(@RequestBody Process process);
    @ApiOperation("报工")
    @PostMapping("/saveReportData")
    @ResponseBody
    public JSONObject saveReportData(@RequestBody CompDataDto dto);
    @ApiOperation("报工记录")
    @PostMapping("/getReportData")
    @ResponseBody
    public JSONObject getReportData(@RequestBody AssemblyPlanDto dto);

    @ApiOperation("撤回装配报工")
    @PostMapping("/withdrawReportData")
    @ResponseBody
    public JSONObject withdrawReportData(@RequestBody AssemblyReportData data);
}
