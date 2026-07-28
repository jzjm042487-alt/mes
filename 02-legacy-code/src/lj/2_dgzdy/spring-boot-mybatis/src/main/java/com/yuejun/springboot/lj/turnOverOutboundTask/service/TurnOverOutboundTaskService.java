package com.yuejun.springboot.lj.turnOverOutboundTask.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbow;
import com.yuejun.springboot.lj.turnOverOutboundTask.vo.CompOrderIds;
import com.yuejun.springboot.lj.turnOverOutboundTask.vo.MaterialsVo;
import com.yuejun.springboot.lj.turnOverOutboundTask.vo.TurnOverTaskQueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "转跨出库")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/turnOverTask")
public interface TurnOverOutboundTaskService {
    @ApiOperation("查询转跨出库数据")
    @PostMapping("/selectData")
    @ResponseBody
    JSONObject selectData(@RequestBody TurnOverTaskQueryVo vo);//查询转跨出库数据

    @ApiOperation("查询料单数据")
    @PostMapping("/selectMaterialsData")
    @ResponseBody
    JSONObject selectMaterialsData(@RequestBody MaterialsVo vo);//查询料单数据

    @ApiOperation("查询料单计划数以及完成数")
    @PostMapping("/queryMaterialsData")
    @ResponseBody
    JSONObject queryMaterialsData(@RequestBody MaterialsVo vo);//查询料单计划数以及完成数

    @ApiOperation("保存数据")
    @PostMapping("/saveZKData")
    @ResponseBody
    JSONObject saveData(@RequestBody MaterialsVo vo);//保存数据

    @ApiOperation("查询工号或部件图号")
    @PostMapping("/queryJobNumberOrPartDrawNo")
    @ResponseBody
    JSONObject queryJobNumberOrPartDrawNo(@RequestBody TurnOverTaskQueryVo vo);//查询工号或部件图号

    @ApiOperation("请求集控接口")
    @PostMapping("/queryJk")
    @ResponseBody
    JSONObject queryJk(@RequestBody MaterialsVo vo);

    @ApiOperation("转跨任务查询")
    @PostMapping("/queryZKData")
    @ResponseBody
    JSONObject queryZKData(@RequestParam(value = "status",required = false) String stauts,@RequestParam(value = "taskId",required = false) String taskId);//转跨任务查询

    @ApiOperation("updateStatus")
    @GetMapping("/updateStatus/{id}/{status}")
    @ResponseBody
    JSONObject updateStatus(@PathVariable(value = "id") String id,@PathVariable(value = "status") String stauts);//0:更改到达状态 1更改任务状态

    @ApiOperation("updateTime")
    @GetMapping("/updateTime/{id}")
    @ResponseBody
    JSONObject updateTime(@PathVariable(value = "id") String id);//更新打印时间

    @ApiOperation("转跨任务打印查询")
    @GetMapping("/printLog")
    @ResponseBody
    JSONObject printLog();//转跨任务打印查询

    @ApiOperation("查询光电信号")
    @GetMapping("/queryMomPhotoelectricSignal/{status}")
    @ResponseBody
    JSONObject queryMomPhotoelectricSignal(@PathVariable(value = "status") String stauts);//查询光电信号


}
