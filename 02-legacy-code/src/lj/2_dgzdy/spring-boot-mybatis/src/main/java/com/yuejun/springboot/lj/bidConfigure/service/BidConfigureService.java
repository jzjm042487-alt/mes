package com.yuejun.springboot.lj.bidConfigure.service;

import cn.hutool.http.body.MultipartBody;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.assemblyPlan106.entity.dto.AssemblyPlanDto;
import com.yuejun.springboot.lj.bidConfigure.entity.BidConfigure;
import com.yuejun.springboot.lj.bidConfigure.entity.dto.BidConfigureDto;
import com.yuejun.springboot.lj.bidConfigure.vo.BidConfigureVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.POST;
import javax.ws.rs.Path;

@Api(tags = "标书配置")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/bidConfigureService")
public interface BidConfigureService {
    @ApiOperation("获取标书配置数据")
    @PostMapping("/queryBsData")
    @ResponseBody
    JSONObject queryBsData(@RequestBody BidConfigureDto dto);

    @ApiOperation("获取标书配置明细数据")
    @PostMapping("/queryBsMxData")
    @ResponseBody
    JSONObject queryBsMxData(@RequestBody BidConfigureDto dto);

    @ApiOperation("获取标书接收数据")
    @PostMapping("/queryBsJsData")
    @ResponseBody
    JSONObject queryBsJsData(@RequestBody BidConfigureDto dto);

    @ApiOperation("更新标书配置数据")
    @PostMapping("/updateBsData")
    @ResponseBody
    JSONObject updateBsData(@RequestBody BidConfigure bid);

    @ApiOperation("删除标书配置数据")
    @GetMapping("/deleteBsData/{ids}")
    @ResponseBody
    JSONObject deleteBsData(@PathVariable("ids") String ids);

    @ApiOperation("删除标书配置明细数据")
    @GetMapping("/deleteBsMxData/{ids}")
    @ResponseBody
    JSONObject deleteBsMxData(@PathVariable("ids") String ids);

    @ApiOperation("保存标书配置数据")
    @PostMapping("/saveBsData")
    @ResponseBody
    JSONObject saveBsData(@RequestBody BidConfigure bid);
//
//    @ApiOperation("导入标书配置数据")
//    @PostMapping("/importBsData")
//    @ResponseBody
//    JSONObject importBsData(@RequestBody MultipartBody file);

}
