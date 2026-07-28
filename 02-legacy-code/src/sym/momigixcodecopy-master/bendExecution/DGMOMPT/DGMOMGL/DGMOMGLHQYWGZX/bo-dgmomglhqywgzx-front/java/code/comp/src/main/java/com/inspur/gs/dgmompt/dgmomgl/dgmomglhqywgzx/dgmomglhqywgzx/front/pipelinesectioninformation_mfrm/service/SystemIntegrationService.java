package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.dgmomglhqywtqdfklist_frm.vo.ResultFeedback;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.LKMainDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.UpdatePhotoelectricSignalVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.Map;

/**
 * 集控数据交互
 *
 * @Author sym
 * @Date 2023:10:23 17:19:26
 **/
@Path("/systemIntegrationService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface SystemIntegrationService {
    /**
     * 根据部件图号获取工号 102
     *
     * @return
     */
    @GET
    @Path("/queryJobNumberByPartDrawingNumber/{partPlanDrawing}")
    JSONObject queryJobNumberByPartDrawingNumber(@PathParam(value = "partPlanDrawing") String partPlanDrawing);

    /**
     * 根据部件图号查询部件的零件清单 bom 102
     *
     * @return
     */
    @GET
    @Path("/findComponentByPartDrawingNew/{drawing}")
    JSONObject findComponentByPartDrawingNew(@PathParam(value = "drawing") String drawing);

    /**
     * 不可拼接区域回传 102
     *
     * @return
     */
    @POST
    @Path("/returningNonSplicingAreas")
    JSONObject returningNonSplicingAreas(@RequestBody JSONObject jsonObject);

    /**
     * 查看下发集控任务json 103
     * extensionPlanId:接长计划id
     *
     * @return
     */
    @GET
    @Path("/getAutomaticAssemblyWeldingLineJson/{extensionPlanId}")
    JSONObject getAutomaticAssemblyWeldingLineJson(@PathParam(value = "extensionPlanId") String extensionPlanId);

    /**
     * 自动组焊线任务 103
     * extensionPlanId:接长计划id
     *
     * @return
     */
    @POST
    @Path("/automaticAssemblyWeldingLine")
    JSONObject automaticAssemblyWeldingLine(@RequestBody List<String> extensionPlanIds);

    /**
     * 排料时更新不可拼接区域  （龙飞调用）
     * plMainId  排料记录主表ID
     * drawing  部件图号
     *
     * @return
     */
    @GET
    @Path("/updateNonSplicedAreas/{plMainId}/{partDrawing}")
    JSONObject updateNonSplicedAreas(@PathParam(value = "plMainId") String plMainId, @PathParam(value = "partDrawing") String partDrawing);

    /**
     * 立库库存查询主页列表-----小东用
     *
     * @return
     */
    @POST
    @Path("/getLKMainDataList")
    JSONObject getLKMainDataList(@RequestBody LKMainDataVo lkMainDataVo);

    /**
     * 立库库存查询主页列表appId参数不同-----小东用
     *
     * @return
     */
    @POST
    @Path("/getLKMainDataListNew")
    JSONObject getLKMainDataListNew(@RequestBody LKMainDataVo lkMainDataVo);

    /**
     * 立库库存查询主页列表appId,仓库ID参数不同-----小东用
     *
     * @return
     */
    @POST
    @Path("/getLKMainDataListTwo")
    JSONObject getLKMainDataListTwo(@RequestBody LKMainDataVo lkMainDataVo);

    /**
     * 获取年度生产指标 103
     *
     * @return
     */
    @GET
    @Path("/getAnnualProductionTargets")
    Result getAnnualProductionTargets();

    /**
     * 月度已计划完成  103
     *
     * @return
     */
    @GET
    @Path("/getMonthlyPlannedCompletion")
    Result getMonthlyPlannedCompletion();

    /**
     * 根据检验编码更新焊材有效期  103
     *
     * @return
     */
    @POST
    @Path("/updateWeldingMaterialsDate")
    Result updateWeldingMaterialsDate(@RequestBody List<UpdateWeldingMaterialsDate> list);

    /**
     * 接收出库转跨任务数据  103
     *
     * @return
     */
    @POST
    @Path("/receiveOutboundTransferTasks")
    JSONObject receiveOutboundTransferTasks(@RequestBody List<ReceiveOutboundTransferTaskDto> list);

    /**
     * 更新任务状态  103
     *
     * @return
     */
    @POST
    @Path("/updateTaskStatus")
    JSONObject updateTaskStatus(@RequestBody UpdateTaskStatusDto updateTaskStatusDto);

    /**
     * 根据taskId更新光电信号 103
     *
     * @return
     */
    @POST
    @Path("/updatePhotoelectricSignal")
    JSONObject updatePhotoelectricSignal(@RequestBody UpdatePhotoelectricSignalVo updatePhotoelectricSignalVo);

    /**
     * 接收短管备料任务 103
     *
     * @return
     */
    @POST
    @Path("/receiveDgBlTask")
    Result<?> receiveDgBlTask(@RequestBody ReceiveDgBlTaskDto receiveDgBlTaskDto);

    /**
     * 根据任务ID更新任务状态 103
     *
     * @return
     */
    @GET
    @Path("/updateDgBlTaskStatus/{taskId}/{taskStatus}")
    JSONObject updateDgBlTaskStatus(@PathParam(value = "taskId") String taskId, @PathParam(value = "taskStatus") String taskStatus);

    /**
     * 根据工号、部件图号请求零件上料时间 103
     *
     * @return
     */
    @GET
    @Path("/requestLoadingTime/{workNumber}/{componentDrawingNumber}")
    JSONObject requestLoadingTime(@PathParam(value = "workNumber") String workNumber, @PathParam(value = "componentDrawingNumber") String componentDrawingNumber);

    /**
     * 根据工号和部件图号请求BOM表 103
     *
     * @return
     */
    @GET
    @Path("/getBomByGhAndPartNumber/{workNumber}/{componentDrawingNumber}")
    JSONObject getBomByGhAndPartNumber(@PathParam(value = "workNumber") String workNumber, @PathParam(value = "componentDrawingNumber") String componentDrawingNumber);

    /**
     * 查询对接线部件完工率 103
     *
     * @return
     */
    @GET
    @Path("/getCompletionRateWiring")
    JSONObject getCompletionRateWiring();

    /**
     * 根据工号、部件图号、零件图号请求固定焊的工艺参数  103
     *
     * @return
     */
    @GET
    @Path("/getGDHGYSJ/{workNumber}/{componentDrawingNumber}")
    JSONObject getGDHGYSJ(@PathParam(value = "workNumber") String workNumber, @PathParam(value = "componentDrawingNumber") String componentDrawingNumber);


    /**
     * 问题清单反馈结果回传接口
     *
     * @param
     * @return
     */
    @POST
    @Path("/resultFeedback")
    Result<?> resultFeedback(@RequestBody ResultFeedback resultFeedback);

    /**
     * 根据工号和部件图号请求产品信息及材料汇总表
     *
     * @param
     * @return
     */
    @POST
    @Path("/getMaterialSummary")
    Map<String, Object> getMaterialSummary(@RequestBody MaterialSummaryInfo summaryInfo) throws Exception;

    /**
     * 氩弧管板焊报工接收 ----104
     *
     * @param
     * @return
     */
    @POST
    @Path("/argonArcWeldingReport")
    Result<?> argonArcWeldingReport(@RequestBody List<ArgonArcWeldingReportDto> list);

    /**
     * 深孔钻报工接收 ----104
     *
     * @param
     * @return
     */
    @POST
    @Path("/deepHoleDrillReport")
    Result<?> deepHoleDrillReport(@RequestBody List<DeepHoleDrillReportDto> list);
}
