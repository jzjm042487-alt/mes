package com.yuejun.springboot.lj.machiningReport106.service;

import com.alibaba.fastjson.JSONObject;


import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.Process;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto.CompDataDto;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "机加执行106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/machiningReportService106")
public interface MachiningReportService106 {

    @ApiOperation("查询机加执行首页数据")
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
}
