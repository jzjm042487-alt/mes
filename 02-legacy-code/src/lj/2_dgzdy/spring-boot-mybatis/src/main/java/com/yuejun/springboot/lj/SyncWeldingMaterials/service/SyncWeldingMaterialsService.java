package com.yuejun.springboot.lj.SyncWeldingMaterials.service;

import com.alibaba.fastjson.JSONObject;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Api(tags = "同步焊材信息")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/SyncWeldingMaterials")
public interface SyncWeldingMaterialsService {
    @ApiOperation("同步焊材一级库数据")
    @GetMapping("/getData")
    @ResponseBody
    JSONObject getData();
}
