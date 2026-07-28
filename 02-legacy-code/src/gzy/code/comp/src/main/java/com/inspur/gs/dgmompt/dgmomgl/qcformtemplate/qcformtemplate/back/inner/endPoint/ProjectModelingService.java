package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.DispatchOrderEdit;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.WeldQcTaskDto;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.noneNormalFlawDetect.FlawDetectModelVo;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年10月04日 10:31
 */
@Path("/projectModeling")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ProjectModelingService {

    @GET
    @Path("/{id}")
    QcProjectModel queryQcPointTemplate(@PathParam("id") String id);

    @GET
    @Path("/unconventional/{partsOrderId}")
    List<QcTask> unconventionalByPartsOrderId(@PathParam("partsOrderId") String partsOrderId);

    @GET
    @Path("/repair/{partsOrderId}")
    List<QcTaskRepair> repairByPartsOrderId(@PathParam("partsOrderId") String partsOrderId);

    @POST
    @Path("/repair/createWeldQcTask")
    void repairCreateWeldQcTask(@RequestBody List<QcTask> qcTasks);

    @GET
    @Path("/unconventional/{partsOrderId}/{unconventionalTemplateId}")
    List<QcTask> unconventionalByPartsOrderId(@PathParam("partsOrderId") String partsOrderId,@PathParam("unconventionalTemplateId") String unconventionalTemplateId);

    @GET
    @Path("/seqNumber/{weldId}")
    List<WeldSeqNumber> querySeqNumberByWeldId(@PathParam("weldId") String weldId);

    @POST
    @Path("/{partsOrderId}/unconventionalWeld/save")
    void unconventionalWeldSave(@PathParam("partsOrderId") String partsOrderId,@RequestBody List<QcTask> qcTasks);

    @POST
    @Path("/upsertProjectModeling")
    void upsertProjectModeling(@RequestBody QcProjectModel qcProjectModel);

    @PUT
    @Path("/revocation/{partsOrderId}/{qcTaskType}")
    void revocationByQcTaskType(@PathParam("partsOrderId") String partsOrderId,@PathParam("qcTaskType") String qcTaskType);

    @POST
    @Path("/createWeldQcTask")
    String createWeldQcTask(@RequestBody WeldQcTaskDto weldQcTaskDto);

    @POST
    @Path("/dispatchOrder/edit")
    void dispatchOrderEdit(@RequestBody List<DispatchOrderEdit> dispatchOrder);

    @GET
    @Path("/flawDetectModel/{partsOrderPlanId}")
    List<FlawDetectModelVo> queryFlawDetectModel(@PathParam("partsOrderPlanId") String partsOrderPlanId);

    @POST
    @Path("/synchronizedFlawDetectModel")
    void synchronizedFlawDetectModel(@RequestBody List<FlawDetectModelVo> flawDetectModelVos);

    @POST
    @Path("/queryComponentGroup")
    List<ComponentGroupVo> queryComponentGroup(@RequestBody ComponentGroupParam componentGroupParam);


    @POST
    @Path("/querySynchronizedWeldModel")
    List<QcTaskDto> querySynchronizedWeldModel(@RequestBody WeldModelParam weldModelParam);

    @POST
    @Path("/synchronizedWeldModel/104/{partsOrderPlanId}")
    void synchronizedWeldModel104(@PathParam("partsOrderPlanId") String partsOrderPlanId);

    @GET
    @Path("/synchronizedWeldModel/104/flawTypeStandard/{partsOrderPlanId}")
    List<PartsFlawTypeStandard> queryWeldModel104FlawTypeStandard(@PathParam("partsOrderPlanId") String partsOrderPlanId);

    @POST
    @Path("/synchronizedWeldModel/104/flawTypeStandard")
    void saveFlawTypeStandard(@RequestBody List<PartsFlawTypeStandard> partsFlawTypeStandards);

    @POST
    @Path("/queryWeld104DispatchQcVo")
    List<Weld104DispatchQcVo> queryWeld104DispatchQcVo(@RequestBody Weld104DispatchQcQo weld104DispatchQcQo);

    @POST
    @Path("/saveWeld104DispatchQc")
    void saveWeld104DispatchQc(@RequestBody List<Weld104DispatchQcDto> weld104DispatchQcDtos);

    @GET
    @Path("/alreadyModeled/{partsOrderId}/{qcTaskType}")
    Boolean alreadyModeled(@PathParam("partsOrderId") String partsOrderId,@PathParam("qcTaskType") String qcTaskType);

    @POST
    @Path("/queryUnsynchronizedWeldModel")
    List<QcTaskDto> queryUnsynchronizedWeldModel(@RequestBody WeldModelParam weldModelParam);

    @POST
    @Path("/query103OtherWeldModel")
    List<QcTask103Vo> query103OtherWeldModel(@RequestBody WeldModelParam weldModelParam);

    @POST
    @Path("/save103OtherWeldModel")
    void save103OtherWeldModel(@RequestBody List<QcTask103Dto> qcTask103Dtos);

    @POST
    @Path("/synchronizedSaveWeldModel")
    void synchronizedSaveWeldModel(@RequestBody SyncSaveQcTaskDto syncSaveQcTaskDto);

    @POST
    @Path("/generateWeldQcTask")
    void generateWeldTask(@RequestBody List<CreateWeldTask> createWeldTasks);

    @POST
    @Path("/plan/generateWeldQcTask")
    void planGenerateWeldTask(@RequestBody List<CreateWeldTaskPlan> createWeldTaskPlans);

    @POST
    @Path("/asynSaveWeldModel")
    void asyncSaveWeldModel(@RequestBody SyncSaveQcTaskDto syncSaveQcTaskDto);

    @GET
    @Path("/partType/{partDrawingName}")
    PartType queryPartTypeByDrawingName(@PathParam("partDrawingName") String partDrawingName);

}
