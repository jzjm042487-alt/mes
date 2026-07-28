package com.yuejun.springboot.lj.service;

import com.yuejun.springboot.lj.entity.FinishedEdge;
import com.yuejun.springboot.lj.entity.GasCutting;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import net.minidev.json.JSONObject;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Api(tags = "加工坡口报工")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/finishededge")
public interface FinishedEdgeService {
    @ApiOperation("首页接口")
    @PostMapping("/selectFinishedEdgeListData")//首页主表数据
    @ResponseBody
    JSONObject selectFinishedEdgeListData(@RequestBody FinishedEdge finishedEdge);
    @ApiOperation("明细接口")
    @PostMapping("/selectFinishedEdgeDetailListData")//明细数据
    @ResponseBody
    JSONObject selectFinishedEdgeDetailListData(@RequestBody FinishedEdge finishedEdge);
    @ApiOperation("报工接口")
    @PostMapping("/reportingFinishedEdgeData")//报工
    @ResponseBody
    JSONObject reportingFinishedEdgeData(@RequestBody FinishedEdge finishedEdge);

    @PostMapping("/completedFinishedEdgeData")//完工
    @ResponseBody
    JSONObject completedFinishedEdgeData(@RequestBody FinishedEdge finishedEdge);
}
