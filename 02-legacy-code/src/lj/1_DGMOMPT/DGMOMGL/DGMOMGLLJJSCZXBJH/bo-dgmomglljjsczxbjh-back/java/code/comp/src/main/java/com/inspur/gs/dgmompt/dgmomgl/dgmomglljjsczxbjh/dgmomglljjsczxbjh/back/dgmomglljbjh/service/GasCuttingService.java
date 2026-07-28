package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.GasCutting;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface GasCuttingService {

    @POST
    @Path("/selectGasCuttingListData")
    JSONObject selectGasCuttingListData(@RequestBody GasCutting gasCutting);

    @POST
    @Path("/selectGasCuttingDetailListData")
    JSONObject selectGasCuttingDetailListData(@RequestBody GasCutting gasCutting);

    @POST
    @Path("/reportingGasCuttingData")
    JSONObject reportingGasCuttingData(@RequestBody GasCutting gasCutting);

    @POST
    @Path("/completedGasCuttingData")
    JSONObject completedGasCuttingData(@RequestBody GasCutting gasCutting);

//    @GetMapping("/getBGJLData/{disId}")
//    @ResponseBody
    @GET
    @Path("/getBGJLData/{disId}")
    JSONObject getBGJLData(@PathParam(value = "disId") String disId);
}
