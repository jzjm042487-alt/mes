package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis.Fpis;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis.FpisDetail;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis.FpisDetailVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.HashMap;
import java.util.List;

/**
 * @author guozy
 * @date 2023年10月04日 10:31
 */
@Path("/fpis")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface FpisService {

    @GET
    @Path("/{id}/{action}")
    Fpis queryQcPointTemplate(@PathParam("id") String id,@PathParam("action") String action);

    @GET
    @Path("/general/statistics")
    List<HashMap<String,Object>> generalStatistics();

    @GET
    @Path("/{id}")
    Fpis queryQcPointTemplate(@PathParam("id") String id);

    @GET
    @Path("/fpisDetail/{partTypeId}")
    List<FpisDetailVo> queryFpisDetailByPartTypeId(@PathParam("partTypeId") String partTypeId);

    @GET
    @Path("/fpisDetail/facStandard/{partPlanOrderId}/{facStandardId}")
    List<FpisDetail> queryFpisDetailByFacStandardId(@PathParam("partPlanOrderId") String partPlanOrderId,@PathParam("facStandardId") String facStandardId);

    @POST
    @Path("/upsertFpis")
    void upsertFpis(@RequestBody Fpis fpis);

}
