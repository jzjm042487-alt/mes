package com.yuejun.springboot.lj.service;

import com.yuejun.springboot.lj.entity.GasCutting;
import com.yuejun.springboot.lj.entity.Shipping;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "发运报工")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/shipping")
public interface ShippingService {
    @ApiOperation("首页接口")
    @PostMapping("/selectShippingListData")//首页主表数据
    @ResponseBody
    JSONObject selectShippingListData(@RequestBody Shipping shipping);
    @ApiOperation("明细接口")
    @PostMapping("/selectShippingDetailListData")//明细数据
    @ResponseBody
    JSONObject selectShippingDetailListData(@RequestBody Shipping shipping);
    @ApiOperation("报工接口")
    @PostMapping("/reportingShippingData")//报工
    @ResponseBody
    JSONObject reportingShippingData(@RequestBody Shipping shipping);
}
