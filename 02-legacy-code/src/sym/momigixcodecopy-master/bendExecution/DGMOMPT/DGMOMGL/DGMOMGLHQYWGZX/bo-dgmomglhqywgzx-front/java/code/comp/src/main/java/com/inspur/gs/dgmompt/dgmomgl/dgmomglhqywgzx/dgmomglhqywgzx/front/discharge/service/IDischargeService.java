package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto.ConfirmDischargeDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto.ConfirmProcessMainDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto.SaveDischargeDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto.SavePLTDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.query.DischargeQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 104物料管理  104排料
 *
 * @Author sym
 * @name IDischargeService
 * @title null.java
 * @Date 2024:11:25 18:37:30
 **/
@Path("/dischargeService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IDischargeService {

    /**
     * 查询排料记录主列表数据
     *
     * @param dischargeQuery
     * @return
     */
    @POST
    @Path("/getPLJLMainList")
    Result<?> getPLJLMainList(@RequestBody DischargeQuery dischargeQuery);

    /**
     * 查询排料记录子列表数据
     *
     * @param mainId
     * @return
     */
    @GET
    @Path("/getPLJLMXList/{mainId}")
    Result<?> getPLJLMXList(@PathParam(value = "mainId") String mainId);

    /**
     * 上传排料图，排料绘图
     *
     * @param
     *@return
     */
    @POST
    @Path("/uploadPlt")
    Result<?> uploadPlt(@RequestBody SavePLTDto savePLTDto);

    /**
     * 部件选择
     *
     * @param dischargeQuery
     * @return
     */
    @POST
    @Path("/getGHAndBjh")
    Result<?> getGHAndBjh(@RequestBody DischargeQuery dischargeQuery);

    /**
     * 零件选择
     *
     * @param partIds
     * @return
     */
    @POST
    @Path("/getCompSelection")
    Result<?> getCompSelection(List<String> partIds);

    /**
     * 确认筒身信息 ----生成排料记录主表，拼法主表，拼法明细表数据
     *
     * @param confirmProcessMainDto
     * @return
     */
    @POST
    @Path("/confirmTSInfo")
    Result<?> confirmTSInfo(@RequestBody ConfirmProcessMainDto confirmProcessMainDto);

    /**
     * 保存排料
     *
     * @param saveDischargeDto
     * @return
     */
    @POST
    @Path("/saveDischarge")
    Result<?> saveDischarge(@RequestBody SaveDischargeDto saveDischargeDto);


    /**
     * 根据生产管理ID，分批ID查询排料信息记录
     *
     * @param scglId
     * @param batchId
     * @return
     */
    @GET
    @Path("/getPlInfo/{scglId}/{batchId}")
    Result<?> getPlInfo(@PathParam(value = "scglId") String scglId, @PathParam(value = "batchId") String batchId);

    /**
     * 根据拼法明细ID查询模板和模板明细数据  ---弃用
     *
     * @param pfMxId
     * @return
     */
    @GET
    @Path("/selectProcessInfoByPfMxId/{pfMxId}")
    Result<?> selectProcessInfoByPfMxId(@PathParam(value = "pfMxId") String pfMxId);

    /**
     * 排料撤回  ---批量撤回
     *
     * @param mainIds
     * @return
     */
    @POST
    @Path("/dischargeWithdrawal")
    Result<?> dischargeWithdrawal(List<String> mainIds);


    /**
     * 查询工序模板  ----弃用
     *
     * @param ljlb
     * @return
     */
    @GET
    @Path("/getProcessTemplate/{ljlb}")
    Result<?> getProcessTemplate(@PathParam(value = "ljlb") String ljlb);

    /**
     * 查询工序模板明细 ----弃用
     *
     * @param gxId
     * @return
     */
    @GET
    @Path("/getProcessTemplateMx/{gxId}")
    Result<?> getProcessTemplateMx(@PathParam(value = "gxId") String gxId);

    /**
     * 确认工序维护  ---弃用
     *
     * @param confirmProcessMainDto
     * @return
     */
    @POST
    @Path("/confirmProcess")
    Result<?> confirmProcess(@RequestBody ConfirmProcessMainDto confirmProcessMainDto);

    /**
     * 确认排料  弃用
     *
     * @param confirmDischargeDto
     * @return
     */
    @POST
    @Path("/ConfirmDischarge")
    Result<?> ConfirmDischarge(@RequestBody ConfirmDischargeDto confirmDischargeDto);


}
