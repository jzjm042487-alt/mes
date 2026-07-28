package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.entity.AutomaticWelding;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.vo.AutoVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AutomaticWeldingService {
    @POST
    @Path("/getAutomaticWeldingHomePageData")

    JSONObject getAutomaticWeldingHomePageData(@RequestBody AutomaticWelding welding);
    @POST
    @Path("/getAutomaticWeldingWeldingTasks")

    JSONObject getAutomaticWeldingWeldingTasks(@RequestBody AutomaticWelding welding);
    @POST
    @Path("/getAutomaticWeldingFeedingList")

    JSONObject getAutomaticWeldingFeedingList(@RequestBody AutomaticWelding welding);
    @POST
    @Path("/reportingAutomaticWeldingForWork")

    JSONObject reportingAutomaticWeldingForWork(@RequestBody AutomaticWelding welding);
    @POST
    @Path("/getSubLargeScreenPageData")

    JSONObject getSubLargeScreenPageData(@RequestBody AutomaticWelding welding);
    @POST
    @Path("/getSubLargeScreenTaskDetailsData")

    JSONObject getSubLargeScreenTaskDetailsData(@RequestBody AutomaticWelding welding);
    @POST
    @Path("/reportingSubLargeScreenForWork")

    JSONObject reportingSubLargeScreenForWork(@RequestBody AutoVo weldingList);
    @POST
    @Path("/ViewWorkInProgress")
    JSONObject ViewWorkInProgress(@RequestBody AutomaticWelding welding);
    @GET
    @Path("/getUsers/{currentPage}/{pageSize}")
    JSONObject getUsers(@PathParam(value = "currentPage") Integer currentPage, @PathParam(value = "pageSize") Integer pageSize);
    @GET
    @Path("/getBGJLData/{id}")
    JSONObject getBGJLData(@PathParam(value = "id") String id);

    @POST
    @Path("/getFeeding")
    JSONObject getFeeding(@RequestBody AutoVo autoVo);
    @POST
    @Path("/deleteSLJL")
    JSONObject deleteSLJL(@RequestBody String[] ids);
}
