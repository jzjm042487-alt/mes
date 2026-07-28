package com.yuejun.springboot.lj.service;

import com.yuejun.springboot.lj.entity.DateStatus;
import com.yuejun.springboot.lj.vo.ProcessVo;
import com.yuejun.springboot.lj.vo.SaveProcessVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.websocket.server.PathParam;
@Api("标准工序模板")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ProcessTemplate")
public interface ProcessTemplateService {
    @ApiOperation("获取部件类型")
    @GetMapping("/getPartTypeData")//获取部件类型
    @ResponseBody
    JSONObject getPartTypeData();
    @ApiOperation("获取零件类型")
    @GetMapping("/getComponentTypeData")//获取零件类型
    @ResponseBody
    JSONObject getComponentTypeData();
    @ApiOperation("获取工序模板详情")
    @GetMapping("/getProcessDetailData/{factoryId}")//获取工序模板详情
    @ResponseBody
    JSONObject getProcessDetailData(@PathVariable("factoryId") String factoryId);
    @ApiOperation("新增保存")
    @PostMapping("/saveInsertProcessData")//新增保存
    @ResponseBody
    JSONObject saveInsertProcessData(@RequestBody SaveProcessVo saveProcessVo);
    @ApiOperation("编辑")
    @GetMapping("/modifyProcessData/{id}")//编辑
    @ResponseBody
    JSONObject modifyProcessData(@PathVariable String id);
    @ApiOperation("编辑保存")
    @PostMapping("/saveModifyProcessData")//编辑保存
    @ResponseBody
    JSONObject saveModifyProcessData(@RequestBody SaveProcessVo saveProcessVo);
    @ApiOperation("首页")
    @PostMapping("/getProcessListData")//首页
    @ResponseBody
    JSONObject getProcessListData(@RequestBody ProcessVo processVo);
    @ApiOperation("删除")
    @PostMapping("/deleteProcessData")//删除
    @ResponseBody
    JSONObject deleteProcessData(@RequestBody DateStatus dateStatus);
    @ApiOperation("启用、停用")
    @PostMapping("/ProcessDataStatus")//启用、停用
    @ResponseBody
    JSONObject ProcessDataStatus(@RequestBody DateStatus dateStatus);
    @ApiOperation("所属工厂")
    @GetMapping("/getFactoryData")//所属工厂
    @ResponseBody
    JSONObject getFactoryData();
}
