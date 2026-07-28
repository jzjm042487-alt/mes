package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.service;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo.InspectionReportVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.AutomaticWeldPaoDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.ReportingRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Api(tags = "自动焊-跑屏web")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/automaticWeldingPao")
public interface AutomaticWeldingPaoService {


    @POST
    @Path("/getHomePageData")
    JSONObject getHomePageData(@RequestBody AutomaticWeldPaoVo vo);//首页

    @POST
    @Path("/getDetailData")
    JSONObject getDetailData(@RequestBody AutomaticWeldPaoVo vo);//明细

    @POST
    @Path("/getSpellingData")
    JSONObject getSpellingData(@RequestBody AutomaticWeldPaoVo vo);//拼法
    @POST
    @Path("/getExtensionType")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getExtensionType(@RequestBody ExtensionFormVo vo);//接长形式
    @POST
    @Path("/saveData")
    JSONObject saveData(@RequestBody SmallScreenTypeVo vo);//保存

    @POST
    @Path("/getBGData")
    JSONObject getBGData(@RequestBody AutomaticWeldPaoDetail detail);//报工记录

    @POST
    @Path("/Quash")
    JSONObject Quash(@RequestBody ReportingRecords records);//撤销



    @POST
    @Path("/checkFeeding")
    JSONObject checkFeeding(@RequestBody QueryVo queryVo);//查看上料


    @POST
    @Path("/saveFeeding")
    JSONObject saveFeeding(@RequestBody WorkInProgressVo vo);//保存上料


    @GET
    @Path("/selectFeeding/{bid}")
    JSONObject selectFeeding(@PathParam(value = "bid") String bid);//查询上料


    @POST
    @Path("/emptyFeeding")
    JSONObject emptyFeeding(@RequestBody QueryVo vo);//清空上料

//    @PostMapping("/autoReportMPM")//MPM报工
//    @ResponseBody
    @POST
    @Path("/autoReportMPM")//MPM报工
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject autoReportMPM(@RequestBody ReportWorksMPMVo vo);

//    @ApiOperation("自动焊上料信息查询")
//    @GetMapping("/selectDataByCode")
//    @ResponseBody
    @GET
    @Path("/selectDataByCode")
    JSONObject selectDataByCode(@QueryParam(value = "code") String code);

//    @ApiOperation("MPM管屏任务统计")
//    @PostMapping("/getMPMReport")
//    @ResponseBody
    @POST
    @Path("/getMPMReport")//MPM报工
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getMPMReport(@RequestBody InspectionReportVo vo);
//    @ApiOperation("自动焊统计")
//    @PostMapping("/automaticWeldingStatistics")
//    @ResponseBody
    @POST
    @Path("/automaticWeldingStatistics")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject automaticWeldingStatistics();
}
