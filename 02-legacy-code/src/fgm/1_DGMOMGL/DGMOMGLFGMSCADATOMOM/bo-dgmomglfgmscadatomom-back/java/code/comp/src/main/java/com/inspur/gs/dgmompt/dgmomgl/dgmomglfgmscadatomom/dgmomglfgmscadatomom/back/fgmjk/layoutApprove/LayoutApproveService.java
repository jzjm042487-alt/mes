package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.layoutApprove;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.AjaxResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

/**
 *
 * 拼法与切法的审批；
 *
 */

@Path("/LayoutApprove")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface LayoutApproveService {



    /**
     * 查询排料记录主表
     */
    @POST
    @Path("/findLayoutRecords")
    AjaxResult findLayoutRecords(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);


    /**
     * 查询切法(表头)
     */
    @POST
    @Path("/findQfTableHeard")
    AjaxResult findQfTableHeard(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);



    /**
     * 查询切法(数据)
     */
    @POST
    @Path("/findQfTableData")
    AjaxResult findQfTableData(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);



    /**
     * 查询原材料信息
     */
    @POST
    @Path("/findRawMaterialData")
    AjaxResult findRawMaterialData(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);


    /**
     * 切法保存；
     * 新增
     */
    @POST
    @Path("/saveQfData")
    AjaxResult saveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request);
    /**
     * 修改
     * 查询切法明细
     */
    @POST
    @Path("/findQfDetailData")
    AjaxResult findQfDetailData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request);


    /**
     * 切法；
     * 修改校验
     */
    @POST
    @Path("/editQfCheckData")
    AjaxResult editQfCheckData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request);


    /**
     * 切法；
     * 修改保存
     */
    @POST
    @Path("/editSaveQfData")
    AjaxResult editSaveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request);


    /**
     * 切法；
     * 删除
     */
    @POST
    @Path("/deleteQfData")
    AjaxResult deleteQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb, HttpServletRequest request);

    /**
     * 拼法；
     * 查询工号;
     */
    @POST
    @Path("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);


    /**
     * 拼法；
     * 查询部件号;
     */
    @POST
    @Path("/queryPartNumber")
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);

    /**
     * 拼法；
     * 查询零件号;
     */
    @POST
    @Path("/queryComponentNumber")
    AjaxResult queryComponentNumber(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);

    /**
     * 拼法；
     * 查询下料长度;
     */
    @POST
    @Path("/queryComponentXlLength")
    AjaxResult queryComponentXlLength(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);


    /**
     * 拼法
     * 查询原材料信息
     */
    @POST
    @Path("/findPfRawMaterialData")
    AjaxResult findPfRawMaterialData(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);


    /**
     * 拼法
     * 新增
     */
    @POST
    @Path("/insertSavePfData")
    AjaxResult insertSavePfData(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb, HttpServletRequest request);


    /*
     * 下发生产订单
     */
    @POST
    @Path("/generateProductionOrder")
    AjaxResult generateProductionOrder(@RequestBody LayoutApprove layoutApprove, HttpServletRequest request);







}
