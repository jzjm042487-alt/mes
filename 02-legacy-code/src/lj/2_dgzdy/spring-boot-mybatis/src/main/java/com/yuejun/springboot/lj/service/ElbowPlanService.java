package com.yuejun.springboot.lj.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.entity.ElbowPlan;
import com.yuejun.springboot.lj.vo.ExtensionDataVo;
import com.yuejun.springboot.lj.vo.SaveElbowPlanVo;

import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
@Api("弯管计划")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ElbowPlan")
public interface ElbowPlanService {
    //弯管计划首页
    @PostMapping("/selectElbowPlanData")
    @ResponseBody
    JSONObject selectElbowPlanData(@RequestBody ElbowPlan elbowPlan);
    //弯管计划明细
    @PostMapping("/selectElbowPlanDetailData")
    @ResponseBody
    JSONObject selectElbowPlanDetailData(@RequestBody ElbowPlan elbowPlan);
    //查询孔组件编号
    @PostMapping("/queryHoleNos")
    @ResponseBody
    JSONObject queryHoleNos(@RequestBody ElbowPlan elbowPlan);
    //查询库存
    @PostMapping("/queryQty")
    @ResponseBody
    JSONObject queryQty(@RequestBody SaveElbowPlanVo vo);
    //保存计划
    @PostMapping("/saveElbowPlanDetailData")
    @ResponseBody
    JSONObject saveElbowPlanDetailData(@RequestBody SaveElbowPlanVo saveVo);
}
