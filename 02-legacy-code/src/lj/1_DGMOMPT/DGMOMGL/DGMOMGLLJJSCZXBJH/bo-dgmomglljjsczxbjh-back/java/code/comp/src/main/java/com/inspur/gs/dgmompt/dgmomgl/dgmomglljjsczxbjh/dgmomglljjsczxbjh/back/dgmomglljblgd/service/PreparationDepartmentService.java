package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.momToScada.entity.ReportWorksVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.vo.CuttingTaskVo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

public interface PreparationDepartmentService {
    @POST
    @Path("/getCuttingTaskHomePageFirstData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getCuttingTaskHomePageFirstData(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/getCuttingTaskHomePageData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getCuttingTaskHomePageData(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/getCuttingTaskList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getCuttingTaskList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/getCuttingTaskDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getCuttingTaskDetailList(@RequestBody CuttingTaskVo cuttingTaskVo);

    @POST
    @Path("/reportingForWork")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject reportingForWork(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/getChamferHomePageData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getChamferHomePageData(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/getChamferList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getChamferList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/getChamferDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getChamferDetailList(@RequestBody CuttingTaskVo cuttingTaskVo);
    @POST
    @Path("/reportingForWorkD")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject reportingForWorkD(@RequestBody CuttingTaskVo cuttingTaskVo);
    //自动备料线
    @POST
    @Path("/autoMaterialReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject autoMaterialReport(@RequestBody ReportWorksVo vo);

//    @PostMapping("/materialStatistics")//备料统计
//    @ResponseBody
    @POST
    @Path("/materialStatistics")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject materialStatistics();
}
