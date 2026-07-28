package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.manualElbow.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.manualElbow.entity.ManualElbow;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.manualElbow.vo.ManualElbowVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.manualElbow.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.manualElbow.vo.SaveSpellingVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ManualElbowService {

    @POST
    @Path("/getCompData")
    JSONObject getCompData(@RequestBody ManualElbowVo vo);//零件图号下拉

    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody ManualElbow elbow);//保存


    @GET
    @Path("/getManualElbowStartTimesData")
    JSONObject getManualElbowStartTimesData();//手弯web计划开始时间


    @POST
    @Path("/getManualElbowHomePageData")
    JSONObject getManualElbowHomePageData(@RequestBody QueryVo vo);//web首页


    @POST
    @Path("/getManualElbowDetailData")
    JSONObject getManualElbowDetailData(@RequestBody QueryVo vo);//明细


    @POST
    @Path("/getManualElbowSpellingData")
    JSONObject getManualElbowSpellingData(@RequestBody QueryVo vo);//拼法


    @POST
    @Path("/saveManualElbowData")
    JSONObject saveManualElbowData(@RequestBody SaveSpellingVo vo);//手弯保存
}
