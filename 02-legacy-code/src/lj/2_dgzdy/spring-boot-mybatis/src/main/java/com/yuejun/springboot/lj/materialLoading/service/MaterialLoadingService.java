package com.yuejun.springboot.lj.materialLoading.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialLoading.entity.MaterialLoading;
import com.yuejun.springboot.lj.materialLoading.entity.dto.MaterialLoadingDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "焊材上料")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialLoading102")
public interface MaterialLoadingService {
    @ApiOperation("物料上料列表")
    @PostMapping("/getMaterialLoadingList")
    @ResponseBody
    public JSONObject getMaterialLoadingList(@RequestBody MaterialLoadingDto dto);
    @ApiOperation("保存物料上料数据")
    @PostMapping("/saveMaterialLoadingData")
    @ResponseBody
    public JSONObject saveMaterialLoadingData(@RequestBody MaterialLoading materialLoading);
    @ApiOperation("物料上料记录")
    @PostMapping("/getMaterialLoadingRecord")
    @ResponseBody
    public JSONObject getMaterialLoadingRecord(@RequestBody MaterialLoadingDto dto);
}
