package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report.AssemblyPlanExternalReport;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report.AssemblyPlanReport;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.report.AssemblyXbk;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion.DispatchOrderBe;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion.UpGradedDispatchOrderDto;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion.UpGradedOrderDto;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion.UpGradedOrderVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年11月13日 19:24
 */
@Path("/ap")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AssemblyPlanService {
    @POST
    @Path("/getMonthlyPlanNum")
    List<AssemblyPlanNumVo> getMonthlyPlanNum(@RequestBody AssemblyPlanQo assemblyPlan);

    @POST
    @Path("/getComponentOrder")
    List<ComponentOrder> getComponentOrder(@RequestBody ComponentOrder componentOrder);

    @POST
    @Path("/generateAssemblyPlan")
    void generateAssemblyPlan(@RequestBody GenerateApDto generateApDto);

    @POST
    @Path("/laserLofting")
    Boolean laserLofting(@RequestBody LaserLofting laserLofting);

    @POST
    @Path("/partsProcessLoad")
    List<PartsProcessLoadVo> partsProcessLoad(@RequestBody PartsProcessLoadQo partsProcessLoadQo);

    @POST
    @Path("/query/upGradedPartsOrder101")
    UpGradedOrderVo upGradedOrder101(@RequestBody UpGradedOrderDto upGradedOrderDto);

    @POST
    @Path("/query/upGradedPartsOrder104")
    UpGradedOrderVo upGradedOrder104(@RequestBody UpGradedOrderDto upGradedOrderDto);

    @POST
    @Path("/query/upGradedDispatchOrder101")
    List<DispatchOrderBe> upGradedDispatchOrder101(@RequestBody UpGradedDispatchOrderDto upGradedDispatchOrderDto);

    @POST
    @Path("/query/upGradedDispatchOrder104")
    List<DispatchOrderBe> upGradedDispatchOrder104(@RequestBody UpGradedDispatchOrderDto upGradedDispatchOrderDto);

    @POST
    @Path("/submit/upGradedDispatchOrder101")
    void submitUpGradedDispatchOrder101(@RequestBody List<DispatchOrderBe> dispatchOrderBes);
    @POST
    @Path("/submit/upGradedDispatchOrder104")
    void submitUpGradedDispatchOrder104(@RequestBody List<DispatchOrderBe> dispatchOrderBes);

    @POST
    @Path("/partsProcessLoad/balance")
    void partsProcessLoadBalance();

    @POST
    @Path("/save")
    void save(@RequestBody AssemblyPlanOrderDto assemblyPlanOrderDto);

    @GET
    @Path("/lineEdgeLibrary/scanCode/{assemblyPlanId}/{qrCode}")
    LineEdgeLibrary scanCode(@PathParam("assemblyPlanId") String assemblyPlanId, @PathParam("qrCode") String qrCode);

    @POST
    @Path("/lineEdgeLibrary/scanCodes")
    List<LineEdgeLibrary> getScanCodes(@RequestBody LineEdgeLibrary lineEdgeLibrary);

    @POST
    @Path("/lineEdgeLibrary/confirmed")
    void confirmed(@RequestBody AssemblyXbk assemblyXbk);

    @POST
    @Path("/lineEdgeLibrary/withdraw")
    void withdraw(@RequestBody AssemblyXbk assemblyXbk);

    @POST
    @Path("/report")
    void report(@RequestBody AssemblyPlanReport assemblyPlanReport);

    @POST
    @Path("/external/report")
    JSONObject externalReport(@RequestBody List<AssemblyPlanExternalReport> assemblyPlanExternalReport);

    @GET
    @Path("/reportRecord/{assemblyPlanId}")
    List<ReportRecordVo2> reportRecord(@PathParam("assemblyPlanId") String assemblyPlanId);

    @POST
    @Path("/updateMaterialConsumption/{assemblyProcessId}")
    void updateMaterialConsumption(@PathParam("assemblyProcessId") String assemblyProcessId);

    @GET
    @Path("/partsReportStatus/{jobNumber}/{partsDrawingNumber}/{productionStatus}")
    List<PartsReportStatus> partsReportStatus(@PathParam("jobNumber") String jobNumber,@PathParam("partsDrawingNumber") String partsDrawingNumber,@PathParam("productionStatus") String productionStatus);
}
