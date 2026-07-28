package com.yuejun.springboot.lj.service;


import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.vo.CuttingTaskVo;
import com.yuejun.springboot.lj.vo.ReportWorksVo;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/Preparation")
public interface PreparationDepartmentService {
    @PostMapping("/getCuttingTaskHomePageFirstData")
    @ResponseBody
    JSONObject getCuttingTaskHomePageFirstData(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/getCuttingTaskHomePageData")
    @ResponseBody
    JSONObject getCuttingTaskHomePageData(@RequestBody CuttingTaskVo cuttingTaskVo);

    @PostMapping("/getCuttingTaskList")
    @ResponseBody
    JSONObject getCuttingTaskList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/getCuttingTaskDetailList")
    @ResponseBody
    JSONObject getCuttingTaskDetailList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/reportingForWork")
    @ResponseBody
    JSONObject  reportingForWork(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/getChamferHomePageData")
    @ResponseBody
    JSONObject getChamferHomePageData(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/getChamferList")
    @ResponseBody
    JSONObject getChamferList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/getChamferDetailList")
    @ResponseBody
    JSONObject getChamferDetailList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/reportingForWorkD")//倒角报工
    @ResponseBody
    JSONObject reportingForWorkD(@RequestBody CuttingTaskVo cuttingTaskVo);
    @PostMapping("/autoMaterialReport")//自动备料线
    @ResponseBody
    JSONObject autoMaterialReport(@RequestBody ReportWorksVo vo);
    @PostMapping("/materialStatistics")//备料统计
    @ResponseBody
    JSONObject materialStatistics();
}
