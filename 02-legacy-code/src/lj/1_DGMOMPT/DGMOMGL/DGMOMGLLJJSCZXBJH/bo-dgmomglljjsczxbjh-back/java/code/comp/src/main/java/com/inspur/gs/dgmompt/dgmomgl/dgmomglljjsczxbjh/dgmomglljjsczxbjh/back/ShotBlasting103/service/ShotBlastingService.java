package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.entity.ShotBlasting;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.entity.ShotBlastingDetail;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ShotBlastingService {
    @POST
    @Path("/getShotBlastingAppMainData")
    JSONObject getShotBlastingAppMainData(@RequestBody ShotBlasting shotBlasting);//抛丸执行App首页
    @POST
    @Path("/getShotBlastingAppDetailData")
    JSONObject getShotBlastingAppDetailData(@RequestBody ShotBlasting shotBlasting);//抛丸执行App明细
    @POST
    @Path("/reportingForWork")
    JSONObject reportingForWork(@RequestBody ShotBlastingDetail shotBlastingDetail);//抛丸执行App报工
}
