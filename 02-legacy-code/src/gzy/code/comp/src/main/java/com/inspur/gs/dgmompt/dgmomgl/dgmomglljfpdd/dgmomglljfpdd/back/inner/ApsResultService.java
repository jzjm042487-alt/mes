package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.PartOrderAps;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

@Path("/componentOrder")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ApsResultService {

    @POST
    @Path("/result")
    Result createNewOrder(@RequestBody List<ApsResult> apsResults);

    @POST
    @Path("/102/result")
    Result createNewOrder102(@RequestBody ApsResult102Plan apsResult102Plan);

    @POST
    @Path("/generateComponentOrder")
    void generateComponentOrder(String json);

    @POST
    @Path("/rollback/101")
    Result rollback();


    /**
     * 101手动撤回
     * @param doIds
     * @return
     */
    @POST
    @Path("/aps/rollBack/101")
    void apsRollBack101(@RequestBody List<String> doIds);

    /**
     * 101手动撤回查询
     * @return
     */
    @GET
    @Path("/aps/log/{jobNumber}/{partsDrawingNumber}")
    List<PartOrderAps> queryApsLog(@PathParam("jobNumber") String jobNumber,@PathParam("partsDrawingNumber") String partsDrawingNumber);

}
