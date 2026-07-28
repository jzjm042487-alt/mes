package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.service;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.logisticsManagement.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.RequestBody;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * 物流管理
 *
 * @Author sym
 * @name IlogisticsManagementService
 * @title null.java
 * @Date 2025:05:07 16:41:04
 **/
@Path("/logisticsManagementService")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface IlogisticsManagementService {

    /**
     * 查询主列表数据
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询主列表数据", notes = "查询主列表数据")
    @POST
    @Path("/queryMainList")
    Result<?> queryMainList(@RequestBody QueryMainListDto queryMainListDto, @Context HttpServletRequest request);

    /**
     * 查询收货单位（厂商）
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询收货单位（厂商）", notes = "查询收货单位（厂商）")
    @GET
    @Path("/getMomConsignee")
    Result<?> getMomConsignee();

    /**
     * 查询默认厂商 -------  CSM用
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询默认厂商-------  CSM用", notes = "查询默认厂商-------  CSM用")
    @GET
    @Path("/getDefaultManufacturerCSM")
    Result<?> getDefaultManufacturerCSM(@Context HttpServletRequest request);

    /**
     * 查询收货单位（厂商） ----CSM用
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询收货单位（厂商）----CSM用", notes = "查询收货单位（厂商）----CSM用")
    @GET
    @Path("/getMomConsigneeCSM/{xbkId}")
    Result<?> getMomConsigneeCSM(@PathParam(value = "xbkId") String xbkId, @Context HttpServletRequest request);

    /**
     * 查询外协线边库数据
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询外协线边库数据", notes = "查询外协线边库数据")
    @POST
    @Path("/queryWXXBKList")
    Result<?> queryWXXBKList(@RequestBody QueryMainListDto queryMainListDto, @Context HttpServletRequest request);

    /**
     * 根据主表id查询明细
     *
     * @param
     * @return
     */
    @ApiOperation(value = "根据主表id查询明细", notes = "根据主表id查询明细")
    @POST
    @Path("/queryChildList")
    Result<?> queryChildList(@RequestBody QueryMainListDto queryMainListDto);

    /**
     * 保存物流信息
     *
     * @param
     * @return
     */
    @ApiOperation(value = "保存物流信息", notes = "保存物流信息")
    @POST
    @Path("/saveWLInfo")
    Result<?> saveWLInfo(@RequestBody SaveWlDto saveWlDtoList, @Context HttpServletRequest request);

    /**
     * 查询工号
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询工号", notes = "查询工号")
    @POST
    @Path("/getJobNumber")
    Result<?> getJobNumber(@RequestBody GhBjhLjhDto ghBjhLjhDto, @Context HttpServletRequest request);

    /**
     * 查询部件号
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询部件号", notes = "查询部件号")
    @POST
    @Path("/getPartNumber")
    Result<?> getPartNumber(@RequestBody GhBjhLjhDto ghBjhLjhDto);

    /**
     * 查询零件图号
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询零件图号", notes = "查询零件图号")
    @POST
    @Path("/getCompNumber")
    Result<?> getCompNumber(@RequestBody GhBjhLjhDto ghBjhLjhDto);

    /**
     * 批量删除子表
     *
     * @param
     * @return
     */
    @ApiOperation(value = "批量删除子表", notes = "批量删除子表")
    @POST
    @Path("/deleteChildData")
    Result<?> deleteChildData(@RequestBody DeleteDto deleteDto, @Context HttpServletRequest request);

    /**
     * 批量收货
     *
     * @param
     * @return
     */
    @ApiOperation(value = "批量收货", notes = "批量收货")
    @POST
    @Path("/batchReceiving")
    Result<?> batchReceiving(@RequestBody ReceivingDto receivingDto, @Context HttpServletRequest request);

    /**
     * 批量收货201
     *
     * @param
     * @return
     */
    @ApiOperation(value = "批量收货201", notes = "批量收货201")
    @POST
    @Path("/batchReceiving201")
    Result<?> batchReceiving201(@RequestBody List<BatchReceiving201> list);

    /**
     * 扫码收货
     * 接口弃用，推送数据到wms部分代码移至发货接口
     *
     * @param
     * @return
     */
    @ApiOperation(value = "扫码收货", notes = "扫码收货")
    @POST
    @Path("/scanToReceiveGoods")
    Result<?> scanToReceiveGoods(@RequestBody List<String> wlmxIds, @Context HttpServletRequest request);

    /**
     * 发货撤回
     *
     * @param
     * @return
     */
    @ApiOperation(value = "发货撤回", notes = "发货撤回")
    @POST
    @Path("/withdrawalShipment")
    Result<?> withdrawalShipment(@RequestBody ReceivingDto receivingDto, @Context HttpServletRequest request);


    //====================================================工具库物流管理=========================================================

    /**
     * 查询主列表数据
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询工具库主列表数据", notes = "查询工具库主列表数据")
    @POST
    @Path("/queryGJKMainList")
    Result<?> queryGJKMainList(@RequestBody QueryMainListDto queryMainListDto, @Context HttpServletRequest request);

    /**
     * 查询工具库物流计划数据
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询工具库物流计划数据", notes = "查询工具库物流计划数据")
    @POST
    @Path("/queryGJKPlanList")
    Result<?> queryGJKPlanList(@RequestBody QueryMainListDto queryMainListDto, @Context HttpServletRequest request);

    /**
     * @param
     * @return
     */
    @ApiOperation(value = "查询工具库物流明细数据", notes = "查询工具库物流明细数据")
    @POST
    @Path("/queryGJKChildList")
    Result<?> queryGJKChildList(@RequestBody QueryMainListDto queryMainListDto);

    /**
     * @param
     * @return
     */
    @ApiOperation(value = "保存工具库物流信息", notes = "保存工具库物流信息")
    @POST
    @Path("/saveGJKWLInfo")
    Result<?> saveGJKWLInfo(@RequestBody SaveWlDto saveWlDtoList, @Context HttpServletRequest request);

    /**
     * 工具库-----批量收货
     *
     * @param
     * @return
     */
    @ApiOperation(value = "工具库-----批量收货", notes = "工具库-----批量收货")
    @POST
    @Path("/batchGJKReceiving")
    Result<?> batchGJKReceiving(@RequestBody ReceivingDto receivingDto, @Context HttpServletRequest request);

    /**
     * 工具库-----批量删除-----未发货的
     *
     * @param
     * @return
     */
    @ApiOperation(value = "工具库-----批量删除-----未发货的", notes = "工具库-----批量删除-----未发货的")
    @POST
    @Path("/batchDelete")
    Result<?> batchDelete(List<String> mainIds);


    //===========================================================零件转送单====================================================================

    /**
     * 根据工号部件号转运单号获取物流明细数据以及收发货车间  -------新增数据来源接口
     *
     * @param
     * @return
     */
    @ApiOperation(value = "根据工号部件号转运单号获取物流明细数据以及收发货车间  -------新增数据来源接口", notes = "根据工号部件号转运单号获取物流明细数据以及收发货车间  -------新增数据来源接口")
    @POST
    @Path("/getWLDetail")
    Result<?> getWLDetail(@RequestBody GhAndPartNumDto dto);

    /**
     * 根据部件图号查询零件数据  -------新增数据来源接口
     *
     * @param
     * @return
     */
    @ApiOperation(value = "根据部件图号查询零件数据  -------新增数据来源接口", notes = "根据部件图号查询零件数据  -------新增数据来源接口")
    @POST
    @Path("/queryComponent")
    Result<?> queryComponent(@RequestBody GhAndPartNumDto dto);

    /**
     * 保存零件转送单
     *
     * @param
     * @return
     */
    @ApiOperation(value = "保存零件转送单", notes = "保存零件转送单")
    @POST
    @Path("/saveLjZsd")
    Result<?> saveLjZsd(@RequestBody SaveLjZsdDto dto, @Context HttpServletRequest request);

    /**
     * 查询零件转送单列表
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询零件转送单列表", notes = "查询零件转送单列表")
    @POST
    @Path("/queryLJZSDList")
    Result<?> queryLJZSDList(@RequestBody GhAndPartNumDto dto, @Context HttpServletRequest request);

    /**
     * 已保存数据详情接口
     *
     * @param
     * @return
     */
    @ApiOperation(value = "已保存数据详情接口", notes = "已保存数据详情接口")
    @POST
    @Path("/queryWLDetail")
    Result<?> queryWLDetail(@RequestBody GhAndPartNumDto dto);


    /**
     * 删除主表
     *
     * @param
     * @return
     */
    @ApiOperation(value = "删除主表", notes = "删除主表")
    @POST
    @Path("/deleteByIds")
    Result<?> deleteByIds(@RequestBody List<String> ids, @Context HttpServletRequest request);


    /**
     * 删除明细
     *
     * @param
     * @return
     */
    @ApiOperation(value = "删除明细", notes = "删除明细")
    @POST
    @Path("/deleteDetailByIds")
    Result<?> deleteDetailByIds(@RequestBody List<String> ids, @Context HttpServletRequest request);

    //=============================================================================================工具转送单======================================================================================================

    /**
     * 根据工号部件号转运单号获取工具库物流明细数据以及收发货车间  -------新增数据来源接口
     *
     * @param
     * @return
     */
    @ApiOperation(value = "根据工号部件号转运单号获取工具库物流明细数据以及收发货车间  -------新增数据来源接口", notes = "根据工号部件号转运单号获取工具库物流明细数据以及收发货车间  -------新增数据来源接口")
    @POST
    @Path("/getGJKWLData")
    Result<?> getGJKWLData(@RequestBody GhAndPartNumDto dto);

    /**
     * 保存工具转送单
     *
     * @param
     * @return
     */
    @ApiOperation(value = "保存工具转送单", notes = "保存工具转送单")
    @POST
    @Path("/saveGjZsd")
    Result<?> saveGjZsd(@RequestBody SaveLjZsdDto dto, @Context HttpServletRequest request);

    /**
     * 查询工具转送单列表
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询工具转送单列表", notes = "查询工具转送单列表")
    @POST
    @Path("/queryGJZSDList")
    Result<?> queryGJZSDList(@RequestBody GhAndPartNumDto dto, @Context HttpServletRequest request);

    /**
     * 查询工具转送单明细
     *
     * @param
     * @return
     */
    @ApiOperation(value = "查询工具转送单明细", notes = "查询工具转送单明细")
    @POST
    @Path("/queryGJZSDDetail")
    Result<?> queryGJZSDDetail(@RequestBody GhAndPartNumDto dto);


}
