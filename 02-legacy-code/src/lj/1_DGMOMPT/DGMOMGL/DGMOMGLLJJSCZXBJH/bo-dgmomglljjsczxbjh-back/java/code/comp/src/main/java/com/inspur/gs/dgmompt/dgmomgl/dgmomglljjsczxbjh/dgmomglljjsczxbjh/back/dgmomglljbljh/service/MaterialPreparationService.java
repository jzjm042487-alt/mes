package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.entity.MaterialPreparation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.entity.SortMeterHeader;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.vo.SaveMaterialPreparationVo;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import java.util.HashMap;
import java.util.List;

public interface MaterialPreparationService {
    @POST
    @Path("/getMainListData")//
    JSONObject getMainListData(@RequestBody MaterialPreparation materialPreparation);//获取备料主表数据
    @POST
    @Path("/getDetailListData")
    JSONObject getDetailListData(@RequestBody MaterialPreparation materialPreparation);//获取备料明细数据
    @POST
    @Path("/saveMaterialPreparationPlanData")
    JSONObject saveMaterialPreparationPlanData(@RequestBody SaveMaterialPreparationVo saveVo);
    @POST//获取材质规格
    @Path("/getMaterialSpeData")
    JSONObject getMaterialSpeData(@RequestBody MaterialPreparation materialPreparation);

    @POST
    @Path("/getSortMeterHeader")
    JSONObject getSortMeterHeader(@RequestBody SortMeterHeader sortMeterHeader);

    @POST
    @Path("/getSortData")
    JSONObject getSortData(@RequestBody SortMeterHeader sortMeterHeader);

    @POST
    @Path("/saveSortData")
    JSONObject saveSortData(@RequestBody List<HashMap<String, Object>> list);
//    @PostMapping("/getIssued")//手动下发集控
//    @ResponseBody
    @POST
    @Path("/getIssued")
    JSONObject getIssued(@RequestBody JSONObject jsonObject);
    //    @PostMapping("/withdrawJK")//集控撤回
//    @ResponseBody
    @POST
    @Path("/withdrawJK")
    JSONObject withdrawJK(@RequestBody JSONObject jsonObject);
//    @ApiOperation("获取用途")
//    @GetMapping("/getPurpose/{id}")//获取材质规格
//    @ResponseBody
    @GET
    @Path("/getPurpose/{id}")
    JSONObject getPurpose(@PathParam("id") String id);//获取备料明细数据
}
