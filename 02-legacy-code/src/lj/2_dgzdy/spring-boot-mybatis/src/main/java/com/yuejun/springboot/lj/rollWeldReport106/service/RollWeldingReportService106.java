package com.yuejun.springboot.lj.rollWeldReport106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialPreparationPlan106New.entity.Process;
import com.yuejun.springboot.lj.materialPreparationReportService106.entity.dto.CompDataDto;
import com.yuejun.springboot.lj.rollWeldReport106.entity.dto.ComponentDataReportDto;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "卷焊报工106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/rollWeldingReportService106")
public interface RollWeldingReportService106 {

    @ApiOperation("首页列表查询")
    @PostMapping("/getRollWeldingData")
    @ResponseBody
    public JSONObject getRollWeldingData(@RequestBody ComponentDataReportDto dto);
    @ApiOperation("明细列表查询")
    @PostMapping("/getRollWeldingDetailData")
    @ResponseBody
    public JSONObject getRollWeldingDetailData(@RequestBody ComponentDataReportDto dto);


    @ApiOperation("报工")
    @PostMapping("/rollWeldingDataReport106")
    @ResponseBody
    public JSONObject rollWeldingDataReport106(@RequestBody CompDataDto dto);

}
