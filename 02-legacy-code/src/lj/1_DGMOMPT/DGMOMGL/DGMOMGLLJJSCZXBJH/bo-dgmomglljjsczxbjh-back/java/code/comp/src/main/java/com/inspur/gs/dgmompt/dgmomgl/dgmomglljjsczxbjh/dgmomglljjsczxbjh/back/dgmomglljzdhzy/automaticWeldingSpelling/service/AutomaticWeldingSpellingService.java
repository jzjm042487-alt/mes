package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.AutomaticWeldSpellingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.ReportingRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.vo.AutomaticWeldSpellingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.vo.SmallScreenTypeVo;
import io.swagger.annotations.Api;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;

@Api(tags = "自动焊-拼屏web")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingSpelling")
public interface AutomaticWeldingSpellingService {

    @POST
    @Path("/getHomePageData")
    JSONObject getHomePageData(@RequestBody AutomaticWeldSpellingVo vo);//首页


    @GET
    @Path("/getDetailData/{id}/{status}")
    JSONObject getDetailData(@PathParam(value = "id") String id,@PathParam(value = "status") String status);//明细


    @POST
    @Path("/getSpellingData")
    JSONObject getSpellingData(@RequestBody AutomaticWeldSpellingDetail detail);//拼法


    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody SmallScreenTypeVo vo);//保存


    @GET
    @Path("/getBGData/{id}")
    JSONObject getBGData(@PathParam(value = "id") String id);//报工记录

    @POST
    @Path("/Quash")
    JSONObject Quash(@RequestBody ReportingRecords records);//撤销


    @GET
    @Path("/Completion/{jid}")
    JSONObject Completion(@PathVariable(value = "jid") String jid);//完工
}
