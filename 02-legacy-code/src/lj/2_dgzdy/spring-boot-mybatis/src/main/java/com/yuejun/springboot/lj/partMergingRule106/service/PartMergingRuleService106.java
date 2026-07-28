package com.yuejun.springboot.lj.partMergingRule106.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.partMergingRule106.entity.PartMergingRule;
import com.yuejun.springboot.lj.partMergingRule106.entity.dto.PartMergingRuleDto;
import com.yuejun.springboot.lj.standardSystem.entity.dto.StandardSystemDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = "部件合并规则106")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/partMergingRule106")
public interface PartMergingRuleService106 {
    @ApiOperation("查询数据")
    @PostMapping("/queryData")
    @ResponseBody
    JSONObject queryData(@RequestBody PartMergingRuleDto dto);

    @ApiOperation("保存数据")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody List<PartMergingRule> partMergingRuleList);

    @ApiOperation("删除主表数据")
    @PostMapping("/deleteMainData")
    @ResponseBody
    JSONObject deleteMainData(@RequestBody PartMergingRuleDto dto);

    @ApiOperation("删除明细数据")
    @PostMapping("/deleteDetailData")
    @ResponseBody
    JSONObject deleteDetailData(@RequestBody PartMergingRuleDto dto);

    @ApiOperation("删除订单数据")
    @GetMapping("/deleteOrderData")
    @ResponseBody
    JSONObject deleteOrderData(@RequestParam(value = "orderId") String orderId);
}
