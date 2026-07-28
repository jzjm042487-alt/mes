package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.blankingGraded.ZdhBlanking;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Path("/zdh")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface BlankingUpgradedService {

    @GET
    @Path("/upgradeVerification/{componentOrderId}")
    Boolean upgradeVerification(@PathParam("componentOrderId") String componentOrderId);

    @GET
    @Path("/blankingDetail/{componentOrderId}")
    ZdhBlanking blankingDetail(@PathParam("componentOrderId") String componentOrderId);

    @POST
    @Path("/upgrade")
    void upgrade(@RequestBody ZdhBlanking zdhBlanking);

    @POST
    @Path("/upgrade103")
    void upgrade103(@RequestBody ZdhBlanking zdhBlanking);

}
