package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service;

import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.CheckResultDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity.BjYdJcQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity.YQQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.OriginalDataVo;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 硬度检查
 *
 * @Author sym
 * @name HardnessCheckService
 * @title null.java
 * @Date 2024:05:29 15:30:31
 **/
@Path("/hardnessCheckService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface HardnessCheckService {

    /**
     * 仪器查询
     *
     * @return
     */
    @POST
    @Path("/getYQData")
    JSONObject getYQData(@RequestBody YQQuery yqQuery);

    /**
     * 获取部件硬度检测列表数据 103
     *
     * @return
     */
    @POST
    @Path("/getBjYdJcDataList")
    JSONObject getBjYdJcDataList(@RequestBody BjYdJcQuery bjYdJcQuery);

    /**
     * 完成检验
     *
     * @return
     */
    @POST
    @Path("/completeCheck")
    JSONObject completeCheck(@RequestBody List<String> mainIds);


    /**
     * 获取硬度检测主表任务
     *
     * @return
     */
    @POST
    @Path("/getYDJCMainList")
    JSONObject getYDJCMainList(@RequestBody BjYdJcQuery bjYdJcQuery);

    /**
     * 根据主表ID和工号部件号查询详情
     *
     * @return
     */
    @POST
    @Path("/getDetailData")
    JSONObject getDetailData(@RequestBody JSONObject jsonObject);

    /**
     * 新增检测结果 102
     *
     * @return
     */
    @GET
    @Path("/getAddCheckResult102/{furnaceBatch}")
    JSONObject getAddCheckResult102(@PathParam(value = "furnaceBatch") String furnaceBatch);

    /**
     * 新增检测结果103
     *
     * @return
     */
    @GET
    @Path("/getAddCheckResult103/{furnaceBatch}")
    JSONObject getAddCheckResult103(@PathParam(value = "furnaceBatch") String furnaceBatch);

    /**
     * 根据工号部件号查询焊材信息
     *
     * @return
     */
    @POST
    @Path("/getWeldingMaterialInformation")
    JSONObject getWeldingMaterialInformation(@RequestBody JSONObject jsonObject);

    /**
     * 根据炉次查询焊材信息 102
     *
     * @return
     */
    @GET
    @Path("/getWeldingMaterialInformation102/{furnaceBatch}")
    JSONObject getWeldingMaterialInformation102(@PathParam(value = "furnaceBatch") String furnaceBatch);

    /**
     * 查询检验标准名称
     *
     * @return
     */
    @GET
    @Path("/getQCStandardName")
    Result<?> getQCStandardName();

    /**
     * 保存提交检测结果 103
     *
     * @return
     */
    @POST
    @Path("/saveCheckResult")
    JSONObject saveCheckResult(@RequestBody List<CheckResultDto> checkResultDtoList);

    /**
     * 保存提交检测结果
     *
     * @return
     */
    @POST
    @Path("/saveCheckResult102")
    JSONObject saveCheckResult102(@RequestBody List<CheckResultDto> checkResultDtoList);

    /**
     * 新增材料原始数据 修改删除
     *
     * @return
     */
    @POST
    @Path("/addYDOriginalData")
    Result<?> addYDOriginalData(@RequestBody OriginalDataVo originalDataVo);

    /**
     * 屏号查看102
     *
     * @return
     */
    @GET
    @Path("/queryScreenNumber102/{furnaceBatch}")
    Result<?> queryScreenNumber102(@PathParam(value = "furnaceBatch") String furnaceBatch);

    /**
     * 完成检验
     *
     * @return
     */
    @POST
    @Path("/completeCheck103")
    Result<?> completeCheck103(@RequestBody List<String> mainIds);

    /**
     * 查询检测结果
     *
     * @return
     */
    @GET
    @Path("/queryJCJLByMainId103/{mainId}")
    Result<?> queryJCJLByMainId103(@PathParam(value = "mainId") String mainId);


    //===========================101硬度检测======================================


}
