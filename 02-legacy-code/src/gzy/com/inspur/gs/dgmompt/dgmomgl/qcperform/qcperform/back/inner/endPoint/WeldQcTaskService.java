package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask.QcTask;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.Map;

/**
 * @author guozy
 * @date 2023年10月27日 23:39
 */
@Path("/weldQcTask")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface WeldQcTaskService {
    /**
     * 通球查询
     *
     * @param id
     * @return
     */
    @GET
    @Path("/ballDiameter/{id}")
    List<BallDiameter> ballDiameter(@PathParam("id") String id);

    /**
     * 炉次 包号 查询零件信息
     *
     * @param type
     * @param code
     * @return
     */
    @GET
    @Path("/components/{type}/{code}")
    List<ComponentsVo> getComponentsByCode(@PathParam("type") String type, @PathParam("code") String code);

    /**
     * 101完工特殊检查
     *
     * @param specialFinalQcDto
     * @return
     */
    @POST
    @Path("/specialFinalQc")
    void saveSpecialFinalQc(@RequestBody SpecialFinalQcDto specialFinalQcDto);

    /**
     * 复制
     *
     * @param qcCopy
     * @return
     */
    @POST
    @Path("/copyWeldQcTask")
    void copyWeldQcTask(@RequestBody QcCopy qcCopy);

    /**
     * 探伤反馈
     *
     * @param qcFeedbackDtos
     * @return
     */
    @POST
    @Path("/feedback")
    JSONObject feedback(@RequestBody List<QcFeedbackDto> qcFeedbackDtos);
    /**
     * 探伤反馈
     *
     * @param qcFeedbackDtos
     * @return
     */
    @POST
    @Path("/qc/feedback")
    JSONObject qcFeedback(@RequestBody List<QcFeedbackDto> qcFeedbackDtos);

    /**
     * 探伤返修
     *
     * @param weldQcRepairDto
     * @return
     */
    @POST
    @Path("/repair")
    JSONObject repair(@RequestBody WeldQcRepairDto weldQcRepairDto);

    /**
     * 101委托下发
     *
     * @param qcTaskIds
     * @return
     */
    @POST
    @Path("/delegateIssue101")
    void delegateIssue101(@RequestBody List<String> qcTaskIds);

    /**
     * 101委托下发
     *
     * @param qcTaskIds
     * @return
     */
    @POST
    @Path("/delegatePlan101")
    void delegatePlan101(@RequestBody List<String> qcTaskIds);

    /**
     * 部件齐套设置
     *
     * @return
     */
    @POST
    @Path("/qtAction/{type}/{partsOrderPlanId}")
    void orderQtAction(@PathParam("type") String type, @PathParam("partsOrderPlanId") String partsOrderPlanId);

    /**
     * 批量编辑
     *
     * @param qcTasks
     * @return
     */
    @POST
    @Path("/batchEdit/taskStatus")
    void batchEdit(@RequestBody List<QcTask> qcTasks);

    /**
     * 通球保存
     *
     * @param ballDiameters
     * @return
     */
    @POST
    @Path("/ballDiameter")
    void saveBallDiameter(@RequestBody List<BallDiameter> ballDiameters);

    /**
     * 通球直径录入
     *
     * @param ballDiameterTypeIn
     * @return
     */
    @POST
    @Path("/typeIn/ballDiameter")
    void typeInBallDiameter(@RequestBody BallDiameterTypeIn ballDiameterTypeIn);

    @POST
    @Path("/qcUsers")
    List<QcUser> getQcUsers(@RequestBody QcUserDto qcUserDto);

    @POST
    @Path("/qcPerformDocument")
    void addQcPerformDocument(@RequestBody QcPerformDocument qcPerformDocument);

    @GET
    @Path("/{weldQcTaskId}/assemblyBatchNo")
    List<AssemblyBatchNo> assemblyBatchNoById(@PathParam("weldQcTaskId") String weldQcTaskId);

    @GET
    @Path("/{weldQcTaskId}/assemblyBatchNo/{taskStatus}")
    List<AssemblyBatchNo> assemblyBatchNoById(@PathParam("weldQcTaskId") String weldQcTaskId, @PathParam("taskStatus") String taskStatus);

    @POST
    @Path("/postXDetection")
    JSONObject postXDetection(@RequestBody Detection detection);

    @GET
    @Path("/flawDetectModel/batchNo/{weldQcTaskId}")
    List<FlawDetectBatchNo> findFlawDetectModelBatchNo(@PathParam("weldQcTaskId") String weldQcTaskId);

    @POST
    @Path("/flawDetectModel/typeIn")
    void flawDetectModelTypeIn(@RequestBody FlawDetectQcReportDto flawDetectQcReportDto);

    @POST
    @Path("/reportForInspection")
    void reportForInspection(@RequestParam List<String> ids);

    @POST
    @Path("/qcDispatch")
    void qcDispatch(@RequestBody List<QcDispatchDto> qcDispatchDtos);

    @POST
    @Path("/normal/typeIn")
    void normalTypeIn(@RequestBody QcReportDto qcReportDto);

    @POST
    @Path("/typeIn/withdraw")
    void withdrawTypeIn(@RequestBody List<String> ids);

    @POST
    @Path("/weld/typeIn")
    void weldTypeIn(@RequestBody QcReportDto qcReportDto);

    @GET
    @Path("/weld/alreadyTypeIn/weldSliceBitId/{jobNumber}/{partsDrawingNumber}")
    String typeInWeldSliceBitId(@PathParam("jobNumber") String jobNumber, @PathParam("partsDrawingNumber") String partsDrawingNumber);

    @POST
    @Path("/submit")
    void submit(@RequestBody QcSubmitDto submitDto);
/*
    @POST
    @Path("/normal/checkIn")
    void normalCheckIn(@RequestBody List<QcCheckInDto> qcCheckInDtos);*/

    @POST
    @Path("/weld/checkIn")
    void weldCheckIn(@RequestBody List<QcCheckInDto> qcCheckInDtos);

    @POST
    @Path("/weld/checkIn/other")
    JSONObject weldCheckInOther(@RequestBody List<QcCheckInDtoOther> qcCheckInDtos);

    @POST
    @Path("/weldGq/checkIn")
    void weldGqCheckIn(@RequestBody List<QcCheckInDto> qcCheckInDtos);

    @POST
    @Path("/weld/queryQcWeldTask")
    QcWeldPipeTaskData queryQcWeldTask(@RequestBody QcWeldPipeTaskParam qcWeldPipeTaskParam);

    @POST
    @Path("/ht/queryQcWeldTask")
    QcTaskHtData queryHtQcWeldTask(@RequestBody QcWeldPipeTaskParam qcWeldPipeTaskParam);

    @POST
    @Path("/weld/preSlice")
    List<WeldSliceBit> weldPreSlice(@RequestBody WeldSliceDto weldSliceDto);

    @POST
    @Path("/weld/tube/preSlice")
    void weldDoTubeSlice(@RequestBody List<String> weldQcTaskIds);

    @POST
    @Path("/weld/doSlice")
    List<WeldSliceBit> weldDoSlice(@RequestBody WeldSliceDto weldSliceDto);

    @POST
    @Path("/weld/default/doSlice")
    void weldDefaultDoSlice(@RequestBody WeldSliceDefaultDto weldSliceDefaultDto);

    @POST
    @Path("/generateReport")
    void generateReport(@RequestParam List<String> ids);

    @POST
    @Path("/generateReport/{heatNumber}")
    void generateReportWithHeatNumber(@RequestParam List<String> ids, @PathParam("heatNumber") String heatNumber);

    @POST
    @Path("/revokeReport")
    void revokeReport(@RequestParam List<String> ids);

    @POST
    @Path("/external/report")
    Map<String, Object> externalReport(@RequestParam ExternalQcReportDto externalQcReportDto);

    @POST
    @Path("/external/update")
    Map<String, Object> externalModify(@RequestParam List<QcTaskUpdate> qcTasks);

    @POST
    @Path("/sopFile")
    void sopFile(@RequestParam SopFile sopFile);

    @POST
    @Path("/sopInfo")
    void sop(@RequestParam SopInfoDto sopInfoDto);

    @POST
    @Path("/sopViewRecords")
    void sopViewRecords(@RequestBody SopViewRecords sopViewRecord);

    @DELETE
    @Path("/sliceBit/{id}")
    void sliceBitDelete(@PathParam("id") String id);
}
