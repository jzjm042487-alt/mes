package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.entity.DateStatus;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.vo.ProcessVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.vo.SaveProcessVo;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ProcessTemplateService {
    @GET
    @Path("/getPartTypeData")//获取部件类型
    JSONObject getPartTypeData();
    @GET
    @Path("/getComponentTypeData")//获取零件类型
    JSONObject getComponentTypeData();
    @GET
    @Path("/getProcessDetailData/{factoryId}")//获取工序模板详情
    JSONObject getProcessDetailData(@PathParam("factoryId") String factoryId);
    @GET
    @Path("/getFactoryData")//获取车间详情
    JSONObject getFactoryData();
    @POST
    @Path("/saveInsertProcessData")//新增保存
    JSONObject saveInsertProcessData(@RequestBody SaveProcessVo saveProcessVo);
    @GET
    @Path("/modifyProcessData/{id}")//编辑
    JSONObject modifyProcessData(@PathParam("id") String id);
    @POST
    @Path("/saveModifyProcessData")//编辑保存
    JSONObject saveModifyProcessData(@RequestBody SaveProcessVo saveProcessVo);
    @POST
    @Path("/getProcessListData")//首页
    JSONObject getProcessListData(@RequestBody ProcessVo processVo);
    @POST
    @Path("/deleteProcessData")//删除
    JSONObject deleteProcessData(@RequestBody DateStatus dateStatus);
    @POST
    @Path("/ProcessDataStatus")//启用、停用
    JSONObject ProcessDataStatus(@RequestBody DateStatus dateStatus);
}
