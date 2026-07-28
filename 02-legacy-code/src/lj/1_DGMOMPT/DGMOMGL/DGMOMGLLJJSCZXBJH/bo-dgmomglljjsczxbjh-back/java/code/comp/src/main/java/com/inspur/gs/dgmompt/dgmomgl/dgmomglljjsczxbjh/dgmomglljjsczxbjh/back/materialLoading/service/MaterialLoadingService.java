package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.entity.MaterialLoading;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialLoading.entity.dto.MaterialLoadingDto;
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

//@Api(tags = "焊材上料")
//@Controller
//@RequestMapping("/api/dgmompt/dgmomgl/v1.0/materialLoading102")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface MaterialLoadingService {
//    @ApiOperation("物料上料列表")
//    @PostMapping("/getMaterialLoadingList")
//    @ResponseBody
    @POST
    @Path("/getMaterialLoadingList")
    public JSONObject getMaterialLoadingList(@RequestBody MaterialLoadingDto dto);
//    @ApiOperation("保存物料上料数据")
//    @PostMapping("/saveMaterialLoadingData")
//    @ResponseBody
    @POST
    @Path("/saveMaterialLoadingData")
    public JSONObject saveMaterialLoadingData(@RequestBody MaterialLoading materialLoading);
//    @ApiOperation("物料上料记录")
//    @PostMapping("/getMaterialLoadingRecord")
//    @ResponseBody
    @POST
    @Path("/getMaterialLoadingRecord")
    public JSONObject getMaterialLoadingRecord(@RequestBody MaterialLoadingDto dto);
}
