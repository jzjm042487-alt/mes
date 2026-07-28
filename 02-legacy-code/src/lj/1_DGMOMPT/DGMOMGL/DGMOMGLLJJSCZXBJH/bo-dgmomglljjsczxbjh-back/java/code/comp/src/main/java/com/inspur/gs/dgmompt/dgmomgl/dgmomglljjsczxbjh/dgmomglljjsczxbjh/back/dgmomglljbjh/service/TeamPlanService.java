package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.TeamPlanData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.vo.SavePlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.vo.TeamPlanDataVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface TeamPlanService {
    @GET
    @Path("/getPartData/{jobNumber}")
    JSONObject getPartData(@PathParam(value = "jobNumber") String jobNumber);
    @GET
    @Path("/getJobData")
    JSONObject getJobData();
    @GET
    @Path("/getQuantityData/{id}/{status}")
    JSONObject getQuantityData(@PathParam(value = "id") String id,@PathParam(value = "status") String status);
    @POST
    @Path("/savePlanData")
    JSONObject savePlanData(@RequestBody SavePlanVo savePlanVo);
    @POST
    @Path("/getPlanListData")
    JSONObject getPlanListData(@RequestBody TeamPlanData teamPlanData);
    @GET
    @Path("/getLoginTeamData")
    JSONObject getLoginTeamData();//获取当前用户班组信息
    @GET
    @Path("/getJobNumberData")
    JSONObject getJobNumberData();//水压、油包执行工号下拉
    @GET
    @Path("/getPartNoData/{jobNumber}")
    JSONObject getPartNoData(@PathParam(value = "jobNumber") String jobNumber);//水压、油包执行部件图号下拉
    @POST
    @Path("/getTeamPlanListData")
    JSONObject getTeamPlanListData(@RequestBody TeamPlanData teamPlanData);//获取水压、油包执行列表
    @POST
    @Path("/getPlanListData103")
    JSONObject getPlanListData103(@RequestBody TeamPlanData teamPlanData);//获取103水压、油包班计划列表
    @POST
    @Path("/selectDataById")
    JSONObject selectDataById(@RequestBody TeamPlanData teamPlanData);//获取在制品信息
    @POST
    @Path("/reportingWork")
    JSONObject reportingWork(@RequestBody TeamPlanData teamPlanData);//报工
    @GET
    @Path("/getCompNoData/{jobNumber}/{patNo}/{status}")
    JSONObject getCompNoData(@PathParam(value = "jobNumber") String jobNumber,@PathParam(value = "patNo") String patNo,@PathParam(value = "status")String status);
    @GET
    @Path("/getTubePanelsDetailData/{id}")
    JSONObject getTubePanelsDetailData(@PathParam(value = "id") String id);//管屏图号明细
    @GET
    @Path("/getTubePanelsProcessData/{id}/{nos}")
    JSONObject getTubePanelsProcessData(@PathParam(value = "id") String id,@PathParam(value = "nos") String nos);//该管屏图号下工序明细
    @POST
    @Path("/savePlanData103")
    JSONObject savePlanData103(@RequestBody SavePlanVo savePlanVo);
    @POST
    @Path("/getTeamPlanListData102")
    JSONObject getTeamPlanListData102(@RequestBody TeamPlanData teamPlanData);//获取102水压、油包执行列表

    @POST
    @Path("/getTeamPlanListData101")
    JSONObject getTeamPlanListData101(@RequestBody TeamPlanData teamPlanData);//获取101水压、油包执行列表

    @POST
    @Path("/reportingWork102")
    JSONObject reportingWork102(@RequestBody TeamPlanDataVo vo);//102报工


    @POST
    @Path("/reportingWork101")
    JSONObject reportingWork101(@RequestBody TeamPlanDataVo vo);//101报工

    /**
     * 报工记录103
     * @param momjobnumber
     * @param mompartdrawno
     * @return
     */
//    @GetMapping("/getBGJLData/{momjobnumber}/{mompartdrawno}")
//    @ResponseBody
    @GET
    @Path("/getBGJLData/{momjobnumber}/{mompartdrawno}")
    JSONObject getBGJLData(@PathParam("momjobnumber") String momjobnumber,@PathParam("mompartdrawno") String mompartdrawno);

    /**
     * 撤回103
     */
//    @PostMapping("/revoke/{bgId}")
//    @ResponseBody
    @POST
    @Path("/revoke/{bgId}")
    JSONObject revoke(@PathParam("bgId") String bgId);

    /**
     * 计划撤回
     * @param momPartOrderIds
     * @return
     */
//    @ApiOperation("计划撤回")
//    @PostMapping("/revokePlan")
//    @ResponseBody
    @POST
    @Path("/revokePlan")
    JSONObject revokePlan(@RequestBody List<String> momPartOrderIds);
}
