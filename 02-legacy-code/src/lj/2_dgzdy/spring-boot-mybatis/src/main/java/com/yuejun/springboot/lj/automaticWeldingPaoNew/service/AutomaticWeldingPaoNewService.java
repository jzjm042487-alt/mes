package com.yuejun.springboot.lj.automaticWeldingPaoNew.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.AutomaticWeldPaoDetail;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.ReportingRecords;
import com.yuejun.springboot.lj.automaticWeldingPao.vo.*;
import com.yuejun.springboot.lj.automaticWeldingPaoNew.entity.dto.AutomaticWeldPaoNewDto;
import com.yuejun.springboot.lj.vo.InspectionReportVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "自动焊-跑屏newWeb")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPaoNew")
public interface AutomaticWeldingPaoNewService {

    @ApiOperation("查询首页数据")
    @PostMapping("/getDataByDto")
    @ResponseBody
    JSONObject getDataByDto(@RequestBody AutomaticWeldPaoNewDto dto);
    @ApiOperation("查询明细数据")
    @PostMapping("/getDetailDataByDto")
    @ResponseBody
    JSONObject getDetailDataByDto(@RequestBody AutomaticWeldPaoNewDto dto);

    @ApiOperation("报工记录")
    @PostMapping("/reportingRecords")
    @ResponseBody
    JSONObject reportingRecords(@RequestBody ReportingRecords reportingRecords);

}
