package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query.CompQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query.PlanListQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.query.SelectCompQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.machiningTask.vo.MachiningTasksIssuingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.servlet.http.HttpServletResponse;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.List;
import java.util.Map;

/**
 * 机加任务接口
 */
@Path("/machiningTaskService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IMachiningTaskService {

    /**
     * 查询零件图号
     *
     * @return
     */
    @POST
    @Path("/queryCompDrawing")
    Result<?> queryCompDrawing(@RequestBody CompDrawingDto compDrawingDto);

    /**
     * 新增或编辑
     *
     * @return
     */
    @POST
    @Path("/insertOrUpdate")
    Result<?> insertOrUpdate(@RequestBody MachiningTaskDto machiningTaskDto);

    /**
     * 批量删除  -----机加基础程序
     *
     * @return
     */
    @POST
    @Path("/delete")
    Result<?> delete(List<String> mainIds);

    /**
     * 查询项目计划列表
     *
     * @return
     */
    @POST
    @Path("/queryPlanList")
    Result<?> queryPlanList(@RequestBody PlanListQuery qo);

    /**
     * 计划编制选择零件  -----工艺路线
     *
     * @return
     */
    @POST
    @Path("/selectComp")
    Result<?> selectComp(@RequestBody SelectCompQuery qo);

    /**
     * 根据零件id匹配需要编制的工序列表
     *
     * @return
     */
    @POST
    @Path("/matchProcessByCompIds/{partNumber}")
    Result<?> matchProcessByCompIds(List<String> compIds, @PathParam(value = "partNumber") String partNumber);

    /**
     * 根据文件号请求一体化获取文件流
     *
     * @return
     */
    @POST
    @Path("/getFileToYTHByFileId")
    void getFileToYTHByFileId(@RequestBody Map<String, Object> param, @Context HttpServletResponse response);

    /**
     * 计划编制
     *
     * @return
     */
    @POST
    @Path("/planPreparation")
    Result<?> planPreparation(@RequestBody List<MachiningPlanDto> list);

    /**
     * 机加计划批量删除
     *
     * @return
     */
    @POST
    @Path("/batchDelete")
    Result<?> batchDelete(List<String> mainIds);

    /**
     * 计划开工
     *
     * @return
     */
    @POST
    @Path("/startWork")
    Result<?> startWork(@RequestBody Map<String, String> map);

    /**
     * 拆解小号（集控）-》mom -》 核电处理
     *
     * @return
     */
    @POST
    @Path("/disassembleTrumpet")
    Result<?> disassembleTrumpet(@RequestBody List<Map<String, String>> list);

    /**
     * 任务完工
     *
     * @return
     */
    @POST
    @Path("/taskComplete")
    Result<?> taskComplete(@RequestBody Map<String, String> map);

    /**
     * 任务报工
     *
     * @return
     */
    @POST
    @Path("/taskReportForWork")
    Result<?> taskReportForWork(@RequestBody List<Map<String, Object>> list);

    /**
     * 机加任务下发 撤回共用
     *
     * @return
     */
    @POST
    @Path("/machiningTasksIssuing")
    Result<?> machiningTasksIssuing(@RequestBody List<MachiningTasksIssuingVo> jhIdList);

    /**
     * 同步人员信息
     *
     * @return
     */
    @POST
    @Path("/synPersonInfo")
    Result<?> synPersonInfo();

    /**
     * 基础数据回传
     *
     * @return
     */
    @POST
    @Path("/basicDataRetrieval")
    Result<?> basicDataRetrieval(@RequestBody List<MachiningBaseDataDTO> list);

    /**
     * MOM 机加零件查询接口   -----WMS调用
     *
     * @return
     */
    @POST
    @Path("/compQuery")
    Result<?> compQuery(@RequestBody CompQuery query);

    /**
     * WMS加工完成物料的推送-----接收---入库
     *
     * @param list
     * @return
     */
    @POST
    @Path("/materialRK")
    Result<?> materialRK(@RequestBody List<ReceiveMaterialsForStorage> list);

    /**
     * NCR结果接收
     *
     * @param list
     * @return
     */
    @POST
    @Path("/ncrReceive")
    Result<?> ncrReceive(@RequestBody List<NcrReceive> list);

    /**
     * 接收核电任务---推送到集控
     * 核电没传零件Id，新加momPartCode零件编码字段
     * @param list
     * @return
     */
    @POST
    @Path("/receiveHdTask")
    Result<?> receiveHdTask(@RequestBody List<ReceiveHdTask> list);

    /**
     * 核电计划撤回---mom撤回计划---集控撤回
     *
     * @param list
     * @return
     */
    @POST
    @Path("/hdPlanWithdrawal")
    Result<?> hdPlanWithdrawal(@RequestBody List<Map<String, String>> list);

    /**
     * 核电同步前置工序---mom接收存到DGMOMPTDGMOMGLSYMQZGXTB表
     *
     * @param list
     * @return
     */
    @POST
    @Path("/synchronizedUpstreamProcesses")
    Result<?> synchronizedUpstreamProcesses(@RequestBody List<SynchronizedUpstreamProcessesDto> list);



}
