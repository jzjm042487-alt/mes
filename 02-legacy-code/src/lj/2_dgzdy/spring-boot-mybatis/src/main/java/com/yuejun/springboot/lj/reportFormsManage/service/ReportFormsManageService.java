package com.yuejun.springboot.lj.reportFormsManage.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.reportFormsManage.entity.ReportForms;
import com.yuejun.springboot.lj.reportFormsManage.entity.dto.ReportFormsDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "报表管理")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/reportFormsManageService")
public interface ReportFormsManageService {
    @ApiOperation("获取报表管理首页数据")
    @PostMapping("/queryReportData")
    @ResponseBody
    JSONObject queryReportData(@RequestBody ReportFormsDto dto);

    @ApiOperation("获取报表管理明细数据")
    @PostMapping("/queryReportDetailData")
    @ResponseBody
    JSONObject queryReportDetailData(@RequestBody ReportFormsDto dto);


}
