package com.yuejun.springboot.lj.materialreceiving103.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.materialreceiving103.entity.MaterialOrder;
import com.yuejun.springboot.lj.materialreceiving103.entity.dto.MaterialOrderDto;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "收料103")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialReceiving103")
public interface MaterialReceivingService {
    @ApiOperation("查询工号、部件图号数据")
    @PostMapping("/getPartOrderData")
    @ResponseBody
    JSONObject getPartOrderData(@RequestBody MaterialOrderDto dto);

    @ApiOperation("查询部件图号")
    @PostMapping("/getPartData")
    @ResponseBody
    JSONObject getPartData(@RequestBody MaterialOrderDto dto);

    @ApiOperation("查询零件图号数据")
    @PostMapping("/getCompData")
    @ResponseBody
    JSONObject getCompData(@RequestBody MaterialOrderDto dto);

    @ApiOperation("查询接长形式数据")
    @PostMapping("/getMomFormData")
    @ResponseBody
    JSONObject getMomFormData(@RequestBody MaterialOrderDto dto);

    @ApiOperation("查询材质规格数据")
    @PostMapping("/getMaterOrSpeData")
    @ResponseBody
    JSONObject getMaterOrSpeData(@RequestBody MaterialOrderDto dto);

    @ApiOperation("保存数据")
    @PostMapping("/saveData")
    @ResponseBody
    JSONObject saveData(@RequestBody MaterialOrder order);

    @ApiOperation("查询数据")
    @PostMapping("/getData")
    @ResponseBody
    JSONObject getData(@RequestBody MaterialOrderDto dto);
}
