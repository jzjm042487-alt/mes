package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.service;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.CompletionConfirmationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.InspectionNumberDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.SaveWeldingRecordsDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.ViewRecallRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.ProcessNameAndCodeEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.QueryEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.TeamStatistics;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.WithdrawReportWorkEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.query.WeldingMaterialApplicationQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo.AssemblyProcessReportingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 大工序
 *
 * @Author sym
 * @Date 2023:12:06 10:57:50
 **/
@Path("/assemblyProcess")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface AssemblyProcessService {

    //========================================================101装配大工序派工页面==============================================================

    /**
     * 获取工作中心
     *
     * @param
     * @return
     */
    @GET
    @Path("/getWorkCenter")
    JSONObject getWorkCenter();

    /**
     * 获取大工序
     *
     * @param
     * @return
     */
    @GET
    @Path("/getAssemblyProcess")
    JSONObject getAssemblyProcess();

    /**
     * 根据查询条件获取主列表数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/getMainListData")
    JSONObject getMainListData(@RequestBody QueryEntity queryEntity);

    /**
     * 派工下达
     *
     * @param
     * @return
     */
    @POST
    @Path("/dispatchIssued")
    JSONObject dispatchIssued(@RequestBody List<String> dispatcherOrderIds);

    /**
     * 计划撤回
     *
     * @param
     * @return
     */
    @POST
    @Path("/planWithdrawal")
    JSONObject planWithdrawal(@RequestBody List<String> dispatcherOrderIds);

    //========================================================101大工序报工主页面==============================================================

    /**
     * 101大工序报工主页面
     *
     * @param
     * @return
     */
    @POST
    @Path("/getReportWorkListData")
    JSONObject getReportWorkListData(@RequestBody QueryEntity queryEntity);

    /**
     * 101大工序报工主页面-开工
     *
     * @param
     * @return
     */
    @POST
    @Path("/startWork")
    JSONObject startWork(@RequestBody List<String> dispatcherOrderDetailIds);

    /**
     * 101大工序报工主页面-指派人员
     *
     * @param
     * @return
     */
    @ApiOperation(value = "指派人员", notes = "指派人员")
    @POST
    @Path("/assignPersonnel")
    JSONObject assignPersonnel(@RequestBody TeamInfoVo teamId);

    /**
     * 101大工序报工主页面-协作人员
     *
     * @param
     * @return
     */
    @ApiOperation(value = "协作人员", notes = "协作人员")
    @POST
    @Path("/getCollaboratingPersonnel")
    JSONObject getCollaboratingPersonnel(@RequestBody TeamInfoVo teamInfoVo);

    /**
     * 101大工序报工主页面-报工
     *
     * @param
     * @return
     */
    @ApiOperation(value = "报工", notes = "报工")
    @POST
    @Path("/reportingWork")
    JSONObject reportingWork(@RequestBody AssemblyProcessReportingVo assemblyProcessReportingVo);

    /**
     * 101大工序报工主页面-获取报工记录
     *
     * @param
     * @return
     */
    @ApiOperation(value = "获取报工记录", notes = "获取报工记录")
    @POST
    @Path("/reportingWorkRecords")
    JSONObject reportingWorkRecords(@RequestBody AssemblyProcessReportingVo assemblyProcessReportingVo);

    /**
     * 101大工序报工主页面-获取权重系数
     *
     * @param
     * @return
     */
    @ApiOperation(value = "获取权重系数", notes = "获取权重系数")
    @POST
    @Path("/getWeightCoefficient")
    JSONObject getWeightCoefficient(@RequestBody ProcessNameAndCodeEntity processNameAndCodeEntity);

    /**
     * 获取所有人员
     *
     * @param
     * @return
     */
    @ApiOperation(value = "获取所有人员", notes = "获取所有人员")
    @GET
    @Path("/getAllPeople")
    JSONObject getAllPeople();

    /**
     * 报工撤回
     *
     * @param
     * @return
     */
    @ApiOperation(value = "报工撤回", notes = "报工撤回")
    @POST
    @Path("/withdrawReportWork")
    JSONObject withdrawReportWork(@RequestBody WithdrawReportWorkEntity withdrawReportWorkEntity);

    /**
     * 判断是否有撤回报工的权限
     *
     * @param
     * @return
     */
    @ApiOperation(value = "判断是否有撤回报工的权限", notes = "判断是否有撤回报工的权限")
    @GET
    @Path("/havePermission")
    boolean havePermission();

    /**
     * 查看撤回记录
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查看撤回记录", notes = "查看撤回记录")
    @POST
    @Path("/viewRecallRecords")
    JSONObject viewRecallRecords(ViewRecallRecords viewRecallRecords);


    /**
     * 班组统计
     *
     * @param teamStatistics
     * @return
     */
    @ApiOperation(value = "班组统计", notes = "班组统计")
    @POST
    @Path("/teamStatistics")
    JSONObject teamStatistics(@RequestBody TeamStatistics teamStatistics);

    /**
     * 查询检验编码
     *
     * @param inspectionNumberDto
     * @return
     */
    @ApiOperation(value = "查询检验编码", notes = "查询检验编码")
    @POST
    @Path("/getInspectionNumber")
    Result<?> getInspectionNumber(@RequestBody InspectionNumberDto inspectionNumberDto);


    /**
     * 查询WINUMBER,hjff
     *
     * @param query
     * @return
     */
    @ApiOperation(value = "查询WINUMBER,hjff", notes = "查询WINUMBER,hjff")
    @POST
    @Path("/queryWiNumber")
    Result<?> queryWiNumber(@RequestBody ProcessNameAndCodeEntity query);

    /**
     * 查询焊材申请单
     *
     * @param query
     * @return
     */
    @ApiOperation(value = "查询焊材申请单", notes = "查询焊材申请单")
    @POST
    @Path("/queryWeldingMaterialApplicationList")
    Result<?> queryWeldingMaterialApplicationList(@RequestBody WeldingMaterialApplicationQuery query);

    /**
     * 查询wps号
     *
     * @param query
     * @return
     */
    @ApiOperation(value = "查询wps号", notes = "查询wps号")
    @POST
    @Path("/queryWPSNumber")
    Result<?> queryWPSNumber(@RequestBody WeldingMaterialApplicationQuery query);

    /**
     * 根据申领单ids查询焊接详情
     *
     * @param ids
     * @return
     */
    @ApiOperation(value = "根据申领单ids查询焊接详情", notes = "根据申领单ids查询焊接详情")
    @POST
    @Path("/queryWeldingMaterialApplicationDetailList")
    Result<?> queryWeldingMaterialApplicationDetailList(@RequestBody List<String> ids);

    /**
     * 根据申领单ids查询申领明细数据
     *
     * @param ids
     * @return
     */
    @ApiOperation(value = "根据申领单ids查询申领明细数据", notes = "根据申领单ids查询申领明细数据")
    @POST
    @Path("/getWeldingMaterialApplicationDetailList")
    Result<?> getWeldingMaterialApplicationDetailList(@RequestBody List<String> ids);

    /**
     * 保存焊接记录
     *
     * @param list
     * @return
     */
    @ApiOperation(value = "保存焊接记录", notes = "保存焊接记录")
    @POST
    @Path("/saveWeldingRecords")
    Result<?> saveWeldingRecords(@RequestBody List<SaveWeldingRecordsDto> list);

    /**
     * 删除焊接记录
     *
     * @param hjmxIds
     * @return
     */
    @ApiOperation(value = "删除焊接记录", notes = "删除焊接记录")
    @POST
    @Path("/deleteWeldingRecords")
    Result<?> deleteWeldingRecords(@RequestBody List<String> hjmxIds);

    /**
     * 完工确认
     *
     * @param dto
     * @return
     */
    @ApiOperation(value = "完工确认")
    @POST
    @Path("/completionConfirmation")
    Result<?> completionConfirmation(@RequestBody CompletionConfirmationDto dto);


}
