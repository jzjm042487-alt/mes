package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * @author guozy
 * @date 2023年10月27日 23:39
 */
@Path("/inspect")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface InspectTaskService {

    @POST
    @Path("/config/add")
    void configAdd(@RequestBody InspectTaskConfig inspectTaskConfig);

    @POST
    @Path("/inspectTask/add")
    void inspectTaskAdd(@RequestBody InspectTaskConfig inspectTaskConfig);

    @POST
    @Path("config/update")
    void configUpdate(@RequestBody InspectTaskConfig inspectTaskConfig);

    @POST
    @Path("/typeIn/{upsert}")
    void typeIn(@RequestBody QcReportDto qcReportDto,@PathParam("upsert") String upsert);

    @POST
    @Path("/exception/typeIn")
    void exceptionTypeIn(@RequestBody List<QcExceptionReportDto> qcExceptionReportDtos);

    @GET
    @Path("/jobNumber")
    List<String> jobNumber();

    @GET
    @Path("/partDrawingNumber/{jobNumber}")
    List<String> partDrawingNumber(@PathParam("jobNumber") String jobNumber);

    @GET
    @Path("/componentDrawingNumber/{jobNumber}/{partDrawingNumber}")
   List<String> componentDrawingNumber(@PathParam("jobNumber") String jobNumber, @PathParam("partDrawingNumber") String partDrawingNumber);

    @GET
    @Path("/componentDrawingNumberNew/{jobNumber}/{partDrawingNumber}")
    BatchOrderVo componentDrawingNumberNew(@PathParam("jobNumber") String jobNumber, @PathParam("partDrawingNumber") String partDrawingNumber);

    @POST
    @Path("/queryBatchOrder")
    BatchOrder queryBatchOrder(@RequestBody BatchOrder batchOrder);

}
