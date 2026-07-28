package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

/**
 * @author guozy
 * @date 2025年04月25日 10:47
 */
@Path("/os")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface OutSourcingService {
    @POST
    @Path("/savePlan")
    void savePlan(OutSourcingDto outSourcingDto);

    @POST
    @Path("/downloadWarrantyFile/{partsOrderId}")
    Response downloadWarrantyFile(@PathParam("partsOrderId") String partsOrderId);
    @POST
    @Path("/addPartsOrder")
    void addPartsOrder(AddPlanOrder addPlanOrder);

    @POST
    @Path("/wholePartsOutsourcing")
    void wholePartsOutsourcing(WholePartsOutsourcingDto wholePartsOutsourcing);

    @POST
    @Path("/toolsFixtures")
    JSONObject toolsFixtures(ToolsFixtures toolsFixtures);

    @POST
    @Path("/three/toolsFixtures")
    void threeToolsFixtures(ThreeToolsFixturesDto threeToolsFixturesDto);

    @POST
    @Path("/query/parts/upGraded")
    JobNumberVo queryPartsUpGraded(@RequestBody UpgradedQo upgradedQo);

    @POST
    @Path("/query/weld/partsDispatchOrder")
    JobNumberWeldVo queryPartsWeldConfig(@RequestBody UpgradedQo upgradedQo);

    @GET
    @Path("/query/weld/dispatchOrder/{batchOrderId}")
    List<DispatchOrderWeldBe> queryDispatchOrderWeldConfig(@PathParam("batchOrderId") String batchOrderId);

    @GET
    @Path("/query/weld/mrlSpec/{partsOrderId}")
    List<WeldMrlSpec> queryWeldMrlSpec(@PathParam("partsOrderId") String partsOrderId);

    @POST
    @Path("/query/weldConfig104")
    List<WeldModelingConfig104> queryWeldConfig104(@RequestBody DispatchAndWeldQo dispatchAndWeldQo);

    @POST
    @Path("/query/WeldModelingConfig104WithParts")
    List<WeldModelingConfig104WithParts> queryWeldModelingConfig104WithParts(@RequestBody DispatchAndWeldWithPartsQo dispatchAndWeldWithPartsQo);

    @POST
    @Path("/save/weldConfig104")
    void saveWeldConfig104(@RequestBody DispatchAndWeldConfigDto dispatchAndWeldConfigDto);

    @POST
    @Path("/submit/parts/upGraded")
    void submitPartsUpGraded(@RequestBody JobNumberVo jobNumberVo);

    @POST
    @Path("/query/process/upGraded")
    List<ProcessCompare> queryProcessUpGraded(@RequestBody UpgradedProcessQo upgradedProcessQo);

    @POST
    @Path("/approvalPassed")
    void approvalPassed(List<String> outsourcingIds);

    @POST
    @Path("/external/outSourcingPlan")
    JSONObject queryOutSourcingPlanList(ExternalApprovalQuery externalApprovalQuery);

    @GET
    @Path("/external/task/list")
    List<TodoTaskList> queryOutSourcingPlanList();

    @GET
    @Path("/external/outSourcingData/{outSourcingPlanId}")
    JSONObject queryOutSourcingDataList(@PathParam("outSourcingPlanId") String outSourcingPlanId);

    @GET
    @Path("/external/preApproval/{processInstancesId}")
    JSONObject preApproval(@PathParam("processInstancesId") String processInstancesId);

    @POST
    @Path("/external/approval/complete")
    JSONObject approvalComplete(ExternalApprovalDto externalApprovalDto);

    @GET
    @Path("/external/approval/logs/{processInstancesId}")
    JSONObject processInstancesLogs(@PathParam("processInstancesId") String processInstancesId);


    @GET
    @Path("/balanced/{partsOrderId}")
    BalanceVo approvalPassed(@PathParam("partsOrderId") String partsOrderId);

    @POST
    @Path("/balanced/{partsOrderId}/102")
    BalanceVo balancedByProcessAndPoId(@PathParam("partsOrderId") String partsOrderId,List<String> processIds);

    @GET
    @Path("/queryDocSystemDataByFileName/{cdn}")
    String queryDocSystemDataByFileName(@PathParam("cdn") String cdn);

    @POST
    @Path("/queryComponent")
    List<ComponentData> queryComponent(@RequestBody ComponentParam componentParam);

    @POST
    @Path("/balanced/apply")
    void approvalPassed(@RequestBody BalanceApplyDtoMulti balanceApplyDtoMulti);

    @POST
    @Path("/deletedOutsourcingPlan")
    void deletedOutsourcingPlan(List<String> outsourcingIds);

    @POST
    @Path("/deletedOutsourcingPlanDetails")
    void deletedOutsourcingPlanDetails(List<String> outsourcingDetailsIds);

    @POST
    @Path("/revocation")
    void revocation(List<String> outsourcingIds);

    @POST
    @Path("/revocationStatus")
    void revocationStatus(List<String> outsourcingIds);

    @POST
    @Path("/qcGuaranteeHt")
    void qcGuaranteeHt(List<QcGuaranteeHt> qcGuaranteeHts);

    @POST
    @Path("/qcGuaranteePm")
    void qcGuaranteePm(List<QcGuaranteePm> qcGuaranteePms);

    @POST
    @Path("/qcGuaranteeWelding")
    void qcGuaranteeWelding(List<QcGuaranteeWelding> qcGuaranteeWeldings);

    @POST
    @Path("/qcGuaranteeWm")
    void qcGuaranteeWm(List<QcGuaranteeWm> qcGuaranteeWms);

    @POST
    @Path("/jobNumberWithPartsNumbersTree")
    List<JobNumberTree> jobNumberWithPartsNumbersTree(@RequestBody JnTreeDto jnTreeDto);

    @POST
    @Path("/wlqtjl")
    void wlqtjl(@RequestBody List<Wlqtjl> wlqtjls);

    @POST
    @Path("/bzjgnlGx")
    void bzjgnlGx(@RequestBody List<BzjgnlPx> bzjgnlPxes);

    @POST
    @Path("/bzJgNlPz")
    void bzJgNlPz(@RequestBody List<BzJgNlPzEntity> bzJgNlPzEntities);

    @GET
    @Path("/wlqt/{drawing}")
    List<WlqtVo> wlqtjl(@PathParam("drawing") String drawing);

    @POST
    @Path("/bzjgnlTree")
    List<BzJgNlGxPzVo> bzjgnlTree(@RequestBody BzJgNlPzDto bzJgNlPzDto);

    @GET
    @Path("/bzjgnlMatrix/{jgnlpzId}")
    SkillMatrixQueryVo bzjgnlMatrix(@PathParam("jgnlpzId") String jgnlpzId);

    @POST
    @Path("/saveMatrix")
    void saveMatrix(@RequestBody List<EmpSkillSaveDto> saveList);
}
