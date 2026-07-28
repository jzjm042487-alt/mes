package com.yuejun.springboot.lj.piggingData.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.piggingData.entity.MaterialAndSpe;
import com.yuejun.springboot.lj.piggingData.entity.PiggingData;
import com.yuejun.springboot.lj.piggingData.entity.dto.PiggingDto;
import com.yuejun.springboot.lj.rollweldingplan106.entity.PartOrder;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "通球基础数据")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/piggingDataService")
public interface PiggingDataService {
    @ApiOperation("工号部件号")
    @PostMapping("/getPartOrderData")
    @ResponseBody
    public JSONObject getPartOrderData(@RequestBody  PiggingDto dto);
    @ApiOperation("查询数据")
    @PostMapping("/queryData")
    @ResponseBody
    public JSONObject queryData(@RequestBody  PiggingDto dto);
    @ApiOperation("查询材质规格数据")
    @PostMapping("/getMaterialSpeData")
    @ResponseBody
    public JSONObject getMaterialSpeData(@RequestBody PiggingDto dto);
    @ApiOperation("查询工作压力以及试验压力数据")
    @PostMapping("/getWorkPressureData")
    @ResponseBody
    public JSONObject getWorkPressureData(@RequestBody PiggingDto dto);
    @ApiOperation("保存数据")
    @PostMapping("/saveData")
    @ResponseBody
    public JSONObject saveData(@RequestBody PiggingData piggingData);
    @ApiOperation("修改数据")
    @PostMapping("/updateData")
    @ResponseBody
    public JSONObject updateData(@RequestBody PiggingData piggingData);
    @ApiOperation("删除数据")
    @PostMapping("/deletedData/{ids}")
    @ResponseBody
    public JSONObject deletedData(@PathVariable("ids") String ids);

    @ApiOperation("查询管子规格")
    @PostMapping("/getTubeSpecData")
    @ResponseBody
    JSONObject getTubeSpecData(@RequestBody MaterialAndSpe materialAndSpe);
    @ApiOperation("查询弯管半径")
    @PostMapping("/getBendRadiusData")
    @ResponseBody
    JSONObject getBendRadiusData(@RequestBody MaterialAndSpe materialAndSpe);
}
