package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.AjaxResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.PfPageReq;
import org.springframework.web.bind.annotation.RequestBody;
import javax.ws.rs.*;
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
    @Path("/findLayoutRecords/{limitlength}/{startpage}")
    AjaxResult findLayoutRecords(@RequestBody LayoutApprove layoutApprove,
                                 @PathParam("limitlength") Integer limitlength,
                                 @PathParam("startpage") Integer startpage);


    /**
     * 查询切法(表头)
     */
    @POST
    @Path("/findQfTableHeard")
    AjaxResult findQfTableHeard(@RequestBody LayoutApprove layoutApprove);



    /**
     * 查询切法(数据)
     */
    @POST
    @Path("/findQfTableData/{limitlength}/{startpage}")
    AjaxResult findQfTableData(@RequestBody LayoutApprove layoutApprove,
                               @PathParam("limitlength") Integer limitlength,
                               @PathParam("startpage") Integer startpage);



    /**
     * 查询原材料信息
     */
    @POST
    @Path("/findRawMaterialData")
    AjaxResult findRawMaterialData(@RequestBody LayoutApprove layoutApprove);


    /**
     * 切法保存；
     * 新增
     */
    @POST
    @Path("/saveQfData")
    AjaxResult saveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb);

    /**
     * 修改
     * 查询切法明细
     */
    @POST
    @Path("/findQfDetailData")
    AjaxResult findQfDetailData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb);


    /**
     * 切法；
     * 修改校验
     */
    @POST
    @Path("/editQfCheckData")
    AjaxResult editQfCheckData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb);


    /**
     * 切法；
     * 修改保存
     */
    @POST
    @Path("/editSaveQfData")
    AjaxResult editSaveQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb);


    /**
     * 切法；
     * 删除
     */
    @POST
    @Path("/deleteQfData")
    AjaxResult deleteQfData(@RequestBody DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb);

    /**
     * 拼法；
     * 查询工号;
     */
    @POST
    @Path("/queryJobNumber")
    AjaxResult queryJobNumber(@RequestBody LayoutApprove layoutApprove);


    /**
     * 拼法；
     * 查询部件号;
     */
    @POST
    @Path("/queryPartNumber")
    AjaxResult queryPartNumber(@RequestBody LayoutApprove layoutApprove);

    /**
     * 拼法；
     * 查询零件号;
     */
    @POST
    @Path("/queryComponentNumber")
    AjaxResult queryComponentNumber(@RequestBody LayoutApprove layoutApprove);

    /**
     * 拼法；
     * 查询下料长度;
     */
    @POST
    @Path("/queryComponentXlLength")
    AjaxResult queryComponentXlLength(@RequestBody LayoutApprove layoutApprove);


    /**
     * 拼法
     * 查询原材料信息
     */
    @POST
    @Path("/findPfRawMaterialData")
    AjaxResult findPfRawMaterialData(@RequestBody LayoutApprove layoutApprove);


    /**
     * 拼法
     * 查询原材料信息(材质/规格)
     */
    @POST
    @Path("/findPfRawMaterialCzGg")
    AjaxResult findPfRawMaterialCzGg(@RequestBody LayoutApprove layoutApprove);


    /**
     * 拼法
     * 新增保存
     */
    @POST
    @Path("/insertSavePfData")
    AjaxResult insertSavePfData(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb);


//    /**
//     * 下发生产订单----吕霞调用老郭的代码处理
//     */
//    @POST
//    @Path("/generateProductionOrder")
//    AjaxResult generateProductionOrder(@RequestBody LayoutApprove layoutApprove);


    /**
     * 查询拼法表头
     * @return
     */
    @POST
    @Path("/getHeadFiled")
    AjaxResult getHeadFiled(@RequestBody PfPageReq pageReq);


    /**
     * 分页查询拼法数据
     */
    @POST
    @Path("/pageSearchPFDetail")
    AjaxResult pageSearchPFDetail(@RequestBody PfPageReq pageReq);


    /**
     * 拼法修改操作；
     * 查询拼法主表和明细表；
     */
    @POST
    @Path("/findPfZbAndMxb")
    AjaxResult findPfZbAndMxb(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb);



    /**
     * 拼法
     * 修改保存
     */
    @POST
    @Path("/editSavePfData")
    AjaxResult editSavePfData(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb);

    /**
     * 排料审批通过
     */
    @POST
    @Path("/layoutApprovePass")
    AjaxResult layoutApprovePass(@RequestBody LayoutApprove layoutApprove);



    /**
     * 拼法批量删除;
     * 注意;
     * 拼法删除后，落料单零件还原
     * 所用零件做库存释放；
     */
    @POST
    @Path("/pfDelete")
    AjaxResult pfDelete(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb);



    /**
     * 根据部件id,查询部件计划信息
     */
    @POST
    @Path("/findPartPlanList")
    AjaxResult findPartPlanList(@RequestBody DgMomPtLxwlglljpfb dgMomPtLxwlglljpfb);


}
