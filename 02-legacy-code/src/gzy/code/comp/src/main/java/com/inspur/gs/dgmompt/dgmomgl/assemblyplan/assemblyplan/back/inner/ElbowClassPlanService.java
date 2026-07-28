package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年11月13日 19:24
 */
@Path("/ep")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ElbowClassPlanService {
    @POST
    @Path("/getMonthlyPlan")
    List<ElbowClassPlanTreeMonthlyVo> getMonthlyPlan(@RequestBody(required = false) ElbowClassPlanTree elbowClassPlanTree);

    @POST
    @Path("/getIp")
    String getIp();

    @POST
    @Path("/reportError")
    void saveReportError(@RequestBody ReportError reportError);

    @GET
    @Path("/user/team")
    List<TeamVo> getUserTeam();

    @POST
    @Path("/getElbowComponent")
    List<ElbowComponentVo> getElbowComponent(@RequestBody ElbowClassPlanTree elbowClassPlanTree);


    @POST
    @Path("/getReplenishElbowComponent")
    List<ElbowComponentReplenishVo> getReplenishElbowComponent(@RequestBody ElbowClassPlanTree elbowClassPlanTree);

    @POST
    @Path("/replenishElbowComponent")
    void replenishElbowComponent(@RequestBody ElbowComponentReplenishDto elbowComponentReplenishDto);

    @POST
    @Path("/saveElbowClassPlan")
    List<String> saveElbowClassPlan(@RequestBody List<ElbowClassPlanDto> elbowClassPlanDtos);

    @POST
    @Path("/elbowClassPlanAndReport")
    void elbowClassPlanAndReport(@RequestBody ElbowClassPlanDtoWg elbowClassPlanDtoWg);

    @POST
    @Path("/revoke/{elbowClassPlanId}")
    void revokeElbowClassPlan(@PathParam("elbowClassPlanId") String elbowClassPlanId);

    @POST
    @Path("/lineEdgeLibrary/outbound")
    void lineEdgeLibraryOutbound(@RequestBody LineEdgeLibrary lineEdgeLibrary);

    @DELETE
    @Path("/lineEdgeLibrary/outbound/revoke/{outBoundId}")
    void revokeOutbound(@PathParam("outBoundId") String outBoundId);

    @GET
    @Path("/ElbowComponent/stock/{elbowClassPlanId}")
    List<ElbowComponentStock> elbowComponentStock(@PathParam("elbowClassPlanId") String elbowClassPlanId);

    @GET
    @Path("/lineEdgeLibrary/scanCode/{elbowClassPlanId}/{qrCode}")
    LineEdgeLibrary scanCode(@PathParam("elbowClassPlanId") String elbowClassPlanId,@PathParam("qrCode") String qrCode);

    @GET
    @Path("/nonePlan/scanCode/{qrCode}")
    LineEdgeLibrary nonePlanScanCode(@PathParam("qrCode") String qrCode);

    @POST
    @Path("/lineEdgeLibrary/scanCodes")
    LineEdgeLibraryPage getScanCodes(@RequestBody LineEdgeLibrary lineEdgeLibrary);

    @POST
    @Path("/report")
    void report(@RequestBody ElbowReportDto elbowReportDto);

    @POST
    @Path("/scada/report")
    JSONObject scadaReport(@RequestBody ElbowReportScada elbowReportScada);

    @POST
    @Path("/nonePlan/report")
    void nonePlanReport(@RequestBody ElbowReportDto elbowReportDto);

    @GET
    @Path("/reportRecord/{elbowClassPlanId}")
    List<ReportRecordVo2> reportRecord(@PathParam("elbowClassPlanId") String elbowClassPlanId);

}
