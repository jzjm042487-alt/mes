package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.FinishedEdge;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface FinishedEdgeService {

    @POST
    @Path("/selectFinishedEdgeListData")
    JSONObject selectFinishedEdgeListData(@RequestBody FinishedEdge finishedEdge);

    @POST
    @Path("/selectFinishedEdgeDetailListData")
    JSONObject selectFinishedEdgeDetailListData(@RequestBody FinishedEdge finishedEdge);

    @POST
    @Path("/reportingFinishedEdgeData")
    JSONObject reportingFinishedEdgeData(@RequestBody FinishedEdge finishedEdge);
    @POST
    @Path("/completedFinishedEdgeData")
    JSONObject completedFinishedEdgeData(@RequestBody FinishedEdge finishedEdge);
}
