package com.yuejun.springboot.lj.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.entity.MaterialPreparation;
import com.yuejun.springboot.lj.entity.SortMeterHeader;
import com.yuejun.springboot.lj.vo.SaveMaterialPreparationVo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
@Api("备料计划")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/MaterialPreparation")
public interface MaterialPreparationService {
    @ApiOperation("获取备料主表数据")
    @PostMapping("/getMainListData")
    @ResponseBody
    JSONObject getMainListData(@RequestBody MaterialPreparation materialPreparation);//获取备料主表数据
    @ApiOperation("获取备料明细数据")
    @PostMapping("/getDetailListData")
    @ResponseBody
    JSONObject getDetailListData(@RequestBody MaterialPreparation materialPreparation);//获取备料明细数据
    @ApiOperation("保存")
    @PostMapping("/saveMaterialPreparationPlanData")//保存
    @ResponseBody
    JSONObject saveMaterialPreparationPlanData(@RequestBody SaveMaterialPreparationVo saveVo);
    @ApiOperation("获取材质规格")
    @PostMapping("/getMaterialSpeData")//获取材质规格
    @ResponseBody
    JSONObject getMaterialSpeData(@RequestBody MaterialPreparation materialPreparation);
    @ApiOperation("获取用途")
    @GetMapping("/getPurpose/{id}")//获取材质规格
    @ResponseBody
    JSONObject getPurpose(@PathVariable("id") String id);//获取备料明细数据
    @ApiOperation("排序表头")
    @PostMapping("/getSortMeterHeader")//排序表头
    @ResponseBody
    JSONObject getSortMeterHeader(@RequestBody SortMeterHeader sortMeterHeader);
    @ApiOperation("排序数据")
    @PostMapping("/getSortData")//排序数据
    @ResponseBody
    JSONObject getSortData(@RequestBody SortMeterHeader sortMeterHeader);
    @ApiOperation("排序保存")
    @PostMapping("/saveSortData")//排序保存
    @ResponseBody
    JSONObject saveSortData(@RequestBody List<HashMap<String, Object>> list);
    @ApiOperation("手动下发集控")
    @PostMapping("/getIssued")//手动下发集控
    @ResponseBody
    JSONObject getIssued(@RequestBody JSONObject jsonObject);
    @ApiOperation("集控撤回")
    @PostMapping("/withdrawJK")//集控撤回
    @ResponseBody
    JSONObject withdrawJK(@RequestBody JSONObject jsonObject);
}
