package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.HeatTreatment;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.HeatTreatmentAppChildDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.PlanDistributionDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity.GetXXKDataQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.HeatTreatmentApp;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.HeatTreatmentAppMainVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 热处理
 *
 * @Author sym
 * @name HeatTreatmentService
 * @title null.java
 * @Date 2024:03:26 19:23:58
 **/
@Path("/heatTreatmentService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface HeatTreatmentService {

    /**
     * 获取热处理主列表数据
     *
     * @return
     */
    @POST
    @Path("/getHeatTreatmentMainData")
    JSONObject getHeatTreatmentMainData(@RequestBody HeatTreatment heatTreatment);

    /**
     * 获取热处理主列表子表数据
     *
     * @return
     */
    @GET
    @Path("/getHeatTreatmentMainChildData/{partPlanOrderId}")
    JSONObject getHeatTreatmentMainChildData(@PathParam(value = "partPlanOrderId") String partPlanOrderId);

    /**
     * 获取热处理主列表子表数据
     *
     * @return
     */
    @POST
    @Path("/planDistribution")
    JSONObject planDistribution(@RequestBody PlanDistributionDto planDistributionDto);


    //============================================热处理App======================================================

    /**
     * 获取热处理app主列表数据
     *
     * @return
     */
    @POST
    @Path("/getHeatTreatmentAppMainData")
    JSONObject getHeatTreatmentAppMainData(@RequestBody HeatTreatmentApp heatTreatmentApp);

    /**
     * 获取炉设备
     *
     * @return
     */
    @GET
    @Path("/getFurnaceEquipment")
    JSONObject getFurnaceEquipment();

    /**
     * 获取热处理的线边库数据
     *
     * @return
     */
    @POST
    @Path("/getXBKData")
    JSONObject getXBKData(GetXXKDataQuery getXXKDataQuery);

    /**
     * 开始热处理
     *
     * @return
     */
    @POST
    @Path("/startHeatTreatment")
    JSONObject startHeatTreatment(HeatTreatmentAppMainVo heatTreatmentAppMainVo);

    /**
     * 开始热处理101
     *
     * @return
     */
    @POST
    @Path("/startHeatTreatment101")
    JSONObject startHeatTreatment101(HeatTreatmentAppMainVo heatTreatmentAppMainVo);

    /**
     * 开始热处理201
     *
     * @return
     */
    @POST
    @Path("/startHeatTreatment201")
    JSONObject startHeatTreatment201(HeatTreatmentAppMainVo heatTreatmentAppMainVo);


    /**
     * 获取热处理详情
     *
     * @return
     */
    @GET
    @Path("/getHeatTreatmentAppDetailData/{mainId}")
    JSONObject getHeatTreatmentAppDetailData(@PathParam(value = "mainId") String mainId);
    /**
     * 获取热处理暂存表信息
     *
     * @return
     */
    @GET
    @Path("/getHeatTreatmentAppDetailZCBData/{mainId}")
    Result<?> getHeatTreatmentAppDetailZCBData(@PathParam(value = "mainId") String mainId);

    /**
     * 热处理完成 103
     *
     * @return
     */
    @POST
    @Path("/completeHeatTreatment103")
    JSONObject completeHeatTreatment103(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto);

    /**
     * 热处理完成 102
     *
     * @return
     */
    @POST
    @Path("/completeHeatTreatment102")
    JSONObject completeHeatTreatment102(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto);

    /**
     * 热处理完成 101
     *
     * @return
     */
    @POST
    @Path("/completeHeatTreatment101")
    JSONObject completeHeatTreatment101(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto);


    /**
     * 完成后修改热处理，线边库在制品撤回，生成的硬度检测（未检测）任务删除 103
     *
     * @return
     */
    @POST
    @Path("/modifyHeatTreatmentAfterCompletion")
    Result<?> modifyHeatTreatmentAfterCompletion(@RequestBody HeatTreatmentAppMainVo heatTreatmentAppMainVo);


    /**
     * 完成后修改热处理，线边库在制品撤回，生成的硬度检测（未检测）任务删除 102
     *
     * @return
     */
    @POST
    @Path("/modifyHeatTreatmentAfterCompletion102")
    Result<?> modifyHeatTreatmentAfterCompletion102(@RequestBody HeatTreatmentAppMainVo heatTreatmentAppMainVo);

    /**
     * 完成后修改热处理，线边库在制品撤回，生成的硬度检测（未检测）任务删除 101
     *
     * @return
     */
    @POST
    @Path("/modifyHeatTreatmentAfterCompletion101")
    Result<?> modifyHeatTreatmentAfterCompletion101(@RequestBody HeatTreatmentAppMainVo heatTreatmentAppMainVo);

    /**
     * 完成后修改热处理主表数据 101
     *
     * @return
     */
    @POST
    @Path("/modifyMainData101")
    Result<?> modifyMainData101(@RequestBody HeatTreatmentAppMainVo heatTreatmentAppMainVo);

    /**
     * 暂存数据
     *
     * @return
     */
    @POST
    @Path("/temporaryStorage")
    Result<?> temporaryStorage(HeatTreatmentAppMainVo heatTreatmentAppMainVo);

}
