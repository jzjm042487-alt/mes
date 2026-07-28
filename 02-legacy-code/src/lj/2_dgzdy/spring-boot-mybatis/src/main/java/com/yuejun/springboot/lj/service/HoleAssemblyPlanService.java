package com.yuejun.springboot.lj.service;

import com.yuejun.springboot.lj.entity.ElbowPlan;
import com.yuejun.springboot.lj.entity.HoleAssembly;
import com.yuejun.springboot.lj.entity.HoleAssemblyDetail;
import com.yuejun.springboot.lj.vo.SaveElbowPlanVo;
import com.yuejun.springboot.lj.vo.SaveHoleAssemblyVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
@Api(tags = "孔组件计划")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/HoleAssemblyPlan")
public interface HoleAssemblyPlanService {
    @ApiOperation("孔组件计划首页主表数据")
    @PostMapping("/selectHoleAssemblyPlanData")//首页主表数据
    @ResponseBody
    JSONObject selectHoleAssemblyPlanData(@RequestBody HoleAssembly holeAssembly);
    @ApiOperation("孔组件计划明细信息")
    @PostMapping("/selectHoleAssemblyDetailData")//明细信息
    @ResponseBody
    JSONObject selectHoleAssemblyDetailData(@RequestBody HoleAssembly holeAssembly);
    @ApiOperation("孔组件计划明细查看信息")
    @PostMapping("/QueryHoleAssemblyDetailData")//明细查看信息
    @ResponseBody
    JSONObject QueryHoleAssemblyDetailData(@RequestBody HoleAssemblyDetail detail);
    @ApiOperation("保存孔组件计划")
    @PostMapping("/saveHoleAssemblyPlanData")
    @ResponseBody
    JSONObject saveHoleAssemblyPlanData(@RequestBody SaveHoleAssemblyVo saveVo);
}
