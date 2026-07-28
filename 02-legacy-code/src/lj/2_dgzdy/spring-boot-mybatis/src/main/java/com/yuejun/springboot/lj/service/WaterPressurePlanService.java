package com.yuejun.springboot.lj.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.entity.TeamPlanData;
import com.yuejun.springboot.lj.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.websocket.server.PathParam;
import java.util.List;

@Api(tags = "水压油包")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/teamPlan")
public interface WaterPressurePlanService {
    @GetMapping("/getPartData/{jobNumber}")
    @ResponseBody
    JSONObject getPartData(@PathVariable(value = "jobNumber") String jobNumber);//水压、油包班计划部件图号下拉
    @GetMapping("/getJobData")
    @ResponseBody
    JSONObject getJobData();
    @GetMapping("/getQuantityData/{id}/{status}")
    @ResponseBody
    JSONObject getQuantityData(@PathVariable(value = "id") String id,@PathVariable(value = "status") String status);
    @PostMapping("/savePlanData")
    @ResponseBody
    JSONObject savePlanData(@RequestBody SavePlanVo savePlanVo);
    @PostMapping("/savePlanData103")
    @ResponseBody
    JSONObject savePlanData103(@RequestBody SavePlanVo savePlanVo);
    @PostMapping("/getPlanListData")
    @ResponseBody
    JSONObject getPlanListData(@RequestBody TeamPlanData teamPlanData);//获取水压、油包班计划列表
    @PostMapping("/getPlanListData103")
    @ResponseBody
    JSONObject getPlanListData103(@RequestBody TeamPlanData teamPlanData);//获取103水压、油包班计划列表
    @GetMapping("/getJobNumberData")
    @ResponseBody
    JSONObject getJobNumberData();//水压、油包执行工号下拉
    @GetMapping("/getPartNoData/{jobNumber}")
    @ResponseBody
    JSONObject getPartNoData(@PathVariable(value = "jobNumber") String jobNumber);//水压、油包执行部件图号下拉
    @GetMapping("/getLoginTeamData")
    @ResponseBody
    JSONObject getLoginTeamData();//水压、油包执行部件图号下拉
    @GetMapping("/getTubePanelsDetailData/{id}")
    @ResponseBody
    JSONObject getTubePanelsDetailData(@PathVariable(value = "id") String id);//管屏图号明细
    @GetMapping("/getTubePanelsProcessData/{id}/{nos}")
    @ResponseBody
    JSONObject getTubePanelsProcessData(@PathVariable(value = "id") String id,@PathVariable(value = "nos") String nos);//该管屏图号下工序明细
    @PostMapping("/getTeamPlanListData")
    @ResponseBody
    JSONObject getTeamPlanListData(@RequestBody TeamPlanData teamPlanData);//获取水压、油包执行列表
    @ApiOperation("获取102水压、油包执行列表")
    @PostMapping("/getTeamPlanListData102")
    @ResponseBody
    JSONObject getTeamPlanListData102(@RequestBody TeamPlanData teamPlanData);//获取102水压、油包执行列表

    @ApiOperation("获取101水压、油包执行列表")
    @PostMapping("/getTeamPlanListData101")
    @ResponseBody
    JSONObject getTeamPlanListData101(@RequestBody TeamPlanData teamPlanData);//获取101水压、油包执行列表

//    @GetMapping("/getTeamPlanListDetailData102")
//    @ResponseBody
//    JSONObject getTeamPlanListDetailData102(@PathParam(value = "jobNumber") String jobNumber,@PathParam(value = "partDrawNo") String partDrawNo,@PathParam(value = "type") String type,@PathParam(value = "status") String status);//获取水压、油包报工明细列表

    @PostMapping("/selectDataById")
    @ResponseBody
    JSONObject selectDataById(@RequestBody TeamPlanData teamPlanData);//获取在制品信息
    @PostMapping("/reportingWork")
    @ResponseBody
    JSONObject reportingWork(@RequestBody TeamPlanData teamPlanData);//103报工
    @GetMapping("/getCompNoData/{jobNumber}/{patNo}/{status}")
    @ResponseBody
    JSONObject getCompNoData(@PathVariable(value = "jobNumber") String jobNumber,@PathVariable(value = "patNo") String patNo,@PathVariable(value = "status")String status);
    @ApiOperation("102报工")
    @PostMapping("/reportingWork102")
    @ResponseBody
    JSONObject reportingWork102(@RequestBody TeamPlanDataVo vo);//102报工

    @ApiOperation("101报工")
    @PostMapping("/reportingWork101")
    @ResponseBody
    JSONObject reportingWork101(@RequestBody TeamPlanDataVo vo);//101报工

    /**
     * 报工记录103
     * @param momjobnumber
     * @param mompartdrawno
     * @return
     */
    @GetMapping("/getBGJLData/{momjobnumber}/{mompartdrawno}")
    @ResponseBody
    JSONObject getBGJLData(@PathVariable("momjobnumber") String momjobnumber,@PathVariable("mompartdrawno") String mompartdrawno);

    /**
     * 撤回103
     */
    @PostMapping("/revoke/{bgId}")
    @ResponseBody
    JSONObject revoke(@PathVariable("bgId") String bgId);

    /**
     * 计划撤回
     * @param momPartOrderIds
     * @return
     */
    @ApiOperation("计划撤回")
    @PostMapping("/revokePlan")
    @ResponseBody
    JSONObject  revokePlan(@RequestBody List<String> momPartOrderIds);
}
