package com.yuejun.springboot.lj.standardSystem.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialPreparationPlan106New.vo.PartOrderVo;
import com.yuejun.springboot.lj.standardSystem.entity.StandardSystem;
import com.yuejun.springboot.lj.standardSystem.entity.dto.StandardSystemDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "车间标准体系")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/standardSystem")
public interface StandardSystemService {
    @ApiOperation("查询数据")
    @PostMapping("/queryData")
    @ResponseBody
    JSONObject queryData(@RequestBody StandardSystemDto dto);

    @ApiOperation("新增主表数据")
    @PostMapping("/addMainData")
    @ResponseBody
    JSONObject addMainData(@RequestBody StandardSystem standardSystem);

    @ApiOperation("删除主表数据")
    @PostMapping("/deleteMainData")
    @ResponseBody
    JSONObject deleteMainData(@RequestBody StandardSystemDto dto);

    @ApiOperation("修改主表数据")
    @PostMapping("/updateMainData")
    @ResponseBody
    JSONObject updateMainData(@RequestBody StandardSystem standardSystem);

    @ApiOperation("获取明细数据")
    @PostMapping("/getDetailData")
    @ResponseBody
    JSONObject getDetailData(@RequestBody StandardSystem standardSystem);
    @ApiOperation("获取证书列表")
    @PostMapping("/getCertificateList")
    @ResponseBody
    JSONObject getCertificateList(@RequestBody StandardSystemDto dto);

    @ApiOperation("焊工施焊业绩")
    @PostMapping("/getHgShYj")
    @ResponseBody
    JSONObject getHgShYj(@RequestBody StandardSystemDto dto);

    @ApiOperation("通过标准体系、分厂名称、项目代号获取明细数据")
    @PostMapping("/getDetailDataByBztxAndFcmcAndXmdh")
    @ResponseBody
    JSONObject getDetailDataByBztxAndFcmcAndXmdh(@RequestBody StandardSystemDto dto);

}
