package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.stockFeeding.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjblgd.dgmomglljjblgd.back.stockFeeding.entity.Feeding;

import io.swagger.annotations.Api;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface StockFeedingService {

    @POST
    @Path("/getStockFeedingMainData")
    JSONObject getStockFeedingMainData(@RequestBody Feeding feeding);//备料上料App首页
    @GET
    @Path("/getStockFeedingDetailData/{momBundleNo}")
    JSONObject getStockFeedingDetailData(@PathParam(value = "momBundleNo") String momBundleNo);//备料上料扫捆件码上料
    @POST
    @Path("/getLengthData")
    JSONObject getLengthData(@RequestBody Feeding feeding);//长度下拉
    @POST
    @Path("/getMaterialQualityData")
    JSONObject getMaterialQualityData(@RequestBody Feeding feeding);//材质下拉
    @POST
    @Path("/getSpecificationsData")
    JSONObject getSpecificationsData(@RequestBody Feeding feeding);//规格下拉
    @POST
    @Path("/saveFeeding")
    JSONObject saveFeeding(@RequestBody Feeding feeding);// 保存上料接口
    @GET
    @Path("/getProductionLines")
    JSONObject getProductionLines();//获取产线id
}
