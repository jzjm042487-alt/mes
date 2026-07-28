package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service;

import com.alibaba.fastjson.JSONObject;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.AjaxResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo.*;
import org.apache.cxf.jaxrs.ext.multipart.Attachment;
import org.apache.cxf.jaxrs.ext.multipart.Multipart;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.glassfish.jersey.media.multipart.FormDataParam;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.Date;
import java.util.List;
import java.util.Map;


public interface MaterialMangementService {
    @POST
    @Path("/")
    String createNewTest();

    //排料管理首页列表数据
    @POST
    @Path("/listAll")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject findDischargeList(@RequestBody QueryVo queryVo);

    //排料管理首页列表数据102
    @POST
    @Path("/queryDischargeList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryDischargeList(@RequestBody QueryVo queryVo);

    //103排料导入首页列表数据
    @POST
    @Path("/dischargeImportHomePage")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject dischargeImportHomePage(@RequestBody QueryVo queryVo);

    //103切法调整
    @GET
    @Path("/cuttingAdjustment/{partPlanIds}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject cuttingAdjustment(@PathParam("partPlanIds") String partPlanId);

    //103数据校验
    @GET
    @Path("/dataVerification/{partPlanId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject dataVerification(@PathParam("partPlanId") String partPlanId);

    //103导入删除
    @GET
    @Path("/dischargeDelete/{partPlanIds}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject dischargeDelete(@PathParam("partPlanIds") String partPlanIds);

    //103排料统计查询列表数据
    @POST
    @Path("/dischargeStatistics/{partPlanId}/{momRawBatch}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject dischargeStatistics(@PathParam("partPlanId") String partPlanId, @PathParam("momRawBatch") String momRawBatch);

    //103排料确认导入
    @POST
    @Path("/dischargeImport/{partPlanId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject dischargeImport(@PathParam("partPlanId") String partPlanId);

    //103排料导入查询列表数据
    @POST
    @Path("/queryImportData/{type}/{partPlanIds}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryImportData(@PathParam("type") String type, @PathParam("partPlanIds") String partPlanIds);

    //排料管理选择弹窗列表数据
    @POST
    @Path("/orderList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject findOrderList(@RequestBody OrderVo orderVo);

    @POST
    @Path("/sendDischargeData/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject sendDischargeData(@RequestBody JSONObject jsonObject, @PathParam("id") String id);

    @POST
    @Path("/sendDischargeData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject sendDischargeData(@RequestBody JSONObject jsonObject);

    //保存排料数据
    @POST
    @Path("/saveMaterialRecord")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveMaterialRecord(@RequestBody MaterialVo materialVo);

    @POST
    @Path("/getDischargeResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getDischargeResult(@RequestBody ResultVo resultVo);

    @GET
    @Path("/revoke/{pid}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject revoke(@PathParam("pid") String pid);

    //获取排料结果以及落料单
    @GET
    @Path("/fetchDischargeResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject fetchDischargeResult(@QueryParam("orderId") String orderId);

    //获取原材料导入弹窗材质规格
    @GET
    @Path("/getMaterialspecifications")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getMaterialspecifications();

    @POST
    @Path("/saveDischarge")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveDischarge(@RequestBody DischargeVo dischargeVo);

    @POST
    @Path("/rawMmaterialsImport")
    //@Consumes({MediaType.MULTIPART_FORM_DATA})
    @Produces("application/stream+json")
    @ResponseBody
    JSONObject rawMmaterialsImport(@FormDataParam("file") MultipartFile file, @QueryParam(value = "ftype") Integer ftype);

    @GET
    @Path("/")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    List<MaterialManagement> findTestByCreationDate(
            @QueryParam("begin") Date begin,
            @QueryParam("end") Date end,
            @QueryParam("page") Integer page,
            @QueryParam("limit") Integer limit);

    @GET
    @Path("/getResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
        //获取排料结果
    JSONObject getResult(@QueryParam("planId") String planId);

    /**
     * 保存弯管导入数据
     *
     * @param bendPipeRecordVo
     * @return
     */
    @POST
    @Path("/saveBendRecords")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveBendRecords(@RequestBody BendPipeRecordVo bendPipeRecordVo);


    @GET
    @Path("/getBendRecords")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getBendRecords(@QueryParam("id") String id);

    //保存排料原材料
    @POST
    @Path("/saveRawMaterials")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveRawMaterials(@RequestBody MaterialVo materialVo);

    /**
     * 102原材料覆盖导入
     *
     * @param materialVo
     * @return
     */
    @POST
    @Path("/reImportRawMaterials")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject reImportRawMaterials(@RequestBody MaterialVo materialVo);

    //排料查看
    @POST
    @Path("/layoutView")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject layoutView(@RequestBody LayoutViewVo layoutViewVo);

    //原材料删除(管子排料里的原材料删除)
    @GET
    @Path("/deleteDetails")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject deleteDetails(@QueryParam("ids") String idsStr);

    //原材料删除(导入里的原材料删除)
    @GET
    @Path("/deleteRawMaterials")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject deleteRawMaterials(@QueryParam("ids") String idsStr);

    @GET
    @Path("/viewDetails")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject viewDetails(@QueryParam("id") String id);

    @DELETE
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    void removeById(@PathParam("id") String id);

    //101管子排料导入（支持人工结果导入）
    @POST
    @Path("/layoutImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject layoutImport(MultipartBody file, @QueryParam(value = "problemId") String problemId);

    @GET
    @Path("/digitalTwinsNesting")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    List<Object> digitalTwinsNesting(@QueryParam("id") String id, @QueryParam("type") String type, @QueryParam("pcsj") Integer pcsj);

    /**
     * 103落料单导入
     *
     * @param file
     * @param file
     * @param partplanid
     * @return
     */
    @POST
    @Path("/blankingSheetImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject blankingSheetImport(MultipartBody file, @QueryParam(value = "partplanid") String partplanid);

    /**
     * 103排料导入
     *
     * @param file
     * @param partPlanIds
     * @return
     */
    @POST
    @Path("/dischargeImport103")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject dischargeImport103(MultipartBody file, @QueryParam(value = "partplanids") String partPlanIds);

    /**
     * 根据选中的部件计划查询排料材质规格
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryMaterialByConditions")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryMaterialByConditions(@RequestBody MaterialQueryVo materialQueryVo);

    /**
     * 103原材料导入
     *
     * @param file
     * @param param
     * @param partplianid
     * @param momrawbatch
     * @return
     */
    @POST
    @Path("/rawMaterialImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject rawMaterialImport(MultipartBody file, @QueryParam(value = "param") String param,
                                 @QueryParam(value = "partplianid") String partplianid, @QueryParam(value = "momrawbatch") String momrawbatch);

    /**
     * 103根据选中的部件计划和材质查询备料数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryBlankSheetBl")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryBlankSheetBl(@RequestBody QueryStockVo queryStockVo);

    /**
     * 103根据选中的部件计划和材质查询原料数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryRawMaterial")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryRawMaterial(@RequestBody QueryRawMaterialVo queryRawMaterialVo);

    /**
     * 根据选中的部件计划和材质查询备料和原料数据（未使用）
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryDischargedata")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryDischargedata(@RequestBody QueryStockVo queryStockVo);

    /**
     * 更新合并长度
     *
     * @param
     * @return
     */
    @POST
    @Path("/updateMommergelength")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject updateMommergelength(@RequestBody List<DgMomLxBlankingSheetBl> blList);

    /**
     * 执行切法
     *
     * @param
     * @return
     */
    @POST
    @Path("/executeBlankingCut")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject executeBlankingCut(@RequestBody MaterialBlankingCutVo materialBlankingCutVo);

    /**
     * 根据选中的部件计划和材质查询切法数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryDischargeResultList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryDischargeResultList(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 执行拼法
     *
     * @param
     * @return
     */
    @POST
    @Path("/executeBlankingSpell")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject executeBlankingSpell(@RequestBody MaterialBlankingSpellVo materialBlankingSpellVo);

    /**
     * 根据选中的部件计划和材质查询拼法数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryComponentSpellingList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryComponentSpellingList(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的部件计划和材质查询消耗记录
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryConsumptionRecords")
    @ResponseBody
    JSONObject queryConsumptionRecords(@RequestBody QueryRawMaterialVo queryRawMaterialVo);

    /**
     * 根据选中的部件计划，删除排料记录
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteDischargeRecodes")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject deleteDischargeRecodes(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的部件计划、材质规格删除原料数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteRawMaterial")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject deleteRawMaterial(@RequestBody QueryRawMaterialVo queryRawMaterialVo);

    /**
     * 提交审核：根据部件计划id更新排料主表审批状态
     *
     * @param
     * @return
     */
    @POST
    @Path("/updateApproveStatus")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject updateApproveStatus(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据导入的原材料和部件计划信息查询定额数据
     *
     * @param materialVo
     * @return
     */
    @POST
    @Path("/queryQuotaList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryQuotaList(@RequestBody MaterialVo materialVo);

    /**
     * 查询排料记录列表
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryDischargeRecordList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryDischargeRecordList(@RequestBody DischargeRecordVo dischargeRecordVo);

    /**
     * 根据排料记录查询原材料数据(汇总)
     *
     * @param param
     * @return
     */
    @POST
    @Path("/queryRawMaterialList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryRawMaterialList(@RequestBody MaterialsDischargeResult param);

    /**
     * 根据部件计划和材质规格查询零件订单
     *
     * @param componentOrder
     * @return
     */
    @POST
    @Path("/queryComponentOrderList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryComponentOrderList(@RequestBody ComponentOrder componentOrder);

    /**
     * 根据选中的排料主表id和材质查询查询原料数据(101,102)
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryMaterialList")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject queryMaterialList(@RequestBody RawMaterialVo rawMaterialVo);

    /**
     * 传输数据给排料软件（102）
     *
     * @param jsonObject
     * @return
     */
    @POST
    @Path("/sendDataToDischarge")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject sendDataToDischarge(@RequestBody JSONObject jsonObject);

    @POST
    @Path("/analyseDischargeResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject analyseDischargeResult(@RequestBody String result);

    /**
     * 根据排料主表id查询切法和落料单临时表数据
     *
     * @param param
     * @return
     */
    @POST
    @Path("/queryTempDischargeResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryTempDischargeResult(@RequestBody CuttingPipeTemp param);

    /**
     * 导入落料单（102）
     *
     * @param blankSheetVo
     * @return
     */
    @POST
    @Path("/saveBlankSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveBlankSheet(@RequestBody BlankSheetVo blankSheetVo);

    /**
     * 导入料单数据（102）
     *
     * @param billOfMaterialsVo
     * @return
     */
    @POST
    @Path("/saveBillOfMaterials")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveBillOfMaterials(@RequestBody BillOfMaterialsVo billOfMaterialsVo);

    /**
     * 重新导入落料单（102）
     *
     * @param dischargeResultVo
     * @return
     */
    @POST
    @Path("/reImportDischargeResut")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject reImportDischargeResut(@RequestBody DischargeResultVo dischargeResultVo);

    /**
     * 根据选中的部件计划、删除切法排料记录
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteCuttingDischargeRecodes")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject deleteCuttingDischargeRecodes(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的部件计划、删除切法排料记录
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteSpellingDischargeRecodes")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject deleteSpellingDischargeRecodes(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的部件计划和材质查询备料数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/querySumBlankSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject querySumBlankSheet(@RequestBody QueryStockVo queryStockVo);

    /**
     * 根据选中的排料主表id查询拼法数据生成订单
     *
     * @param
     * @return
     */
    @POST
    @Path("/generatOrderByPjljbid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generatOrderByPjljbid(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的部件计划id生成落料单生产订单
     *
     * @param
     * @return
     */
    @POST
    @Path("/generateLldComponentOrder")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generateLldComponentOrder(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的排料主表id查询拼法数据生成焊缝任务101
     *
     * @param
     * @return
     */
    @POST
    @Path("/generatHfDataByPjljbid101")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generatHfDataByPjljbid101(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的排料主表id查询拼法数据生成焊缝任务（102）
     *
     * @param
     * @return
     */
    @POST
    @Path("/generatHfDataByPjljbid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generatHfDataByPjljbid(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的排料主表id查询拼法数据生成焊缝任务(103)
     *
     * @param
     * @return
     */
    @POST
    @Path("/generatHfDataByPjljbidNew")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generatHfDataByPjljbidNew(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 传输数据给排料软件获取分解结果（102）
     *
     * @param jsonObject
     * @return
     */
    @POST
    @Path("/getDisasmResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getDisasmResult(@RequestBody JSONObject jsonObject);

    /**
     * 选择问题进行提交排料（102）
     *
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/getNestSubResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getNestSubResult(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 根据问题id获取排料结果（102）
     *
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/getNestIdResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getNestIdResult(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 获取问题列表（102）
     *
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/queryProblemDisasmList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryProblemDisasmList(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 合并排料（102）
     *
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/getMergeResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getMergeResult(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 导入切法数据（102）
     *
     * @param
     * @return
     */
    @POST
    @Path("/dischargeResultImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject dischargeResultImport(MultipartBody file, @QueryParam(value = "pljlbid") String pljlbid);

    /**
     * 保存排料数据（102）
     *
     * @param materialVo
     * @return
     */
    @POST
    @Path("/saveDischargeRecord")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveDischargeRecord(@RequestBody MaterialVo materialVo);

    /**
     * 需要重新进行排料时，删除问题列表，排料明细数据
     * 恢复零件订单数量（102）
     *
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/deleteMaterialRecordDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject deleteMaterialRecordDetail(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 下发生产订单（103排料审批页面）
     */
    @POST
    @Path("/generateProductionOrder")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    AjaxResult generateProductionOrder(@RequestBody LayoutApprove layoutApprove);

    /**
     * 获取排料接口（参数化设计软件接口）
     *
     * @param queryDischargeResultVo
     * @return
     */
    @GET
    @Path("/queryDischargeResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryDischargeResult(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 导入单个问题排料结果（102）
     *
     * @param
     * @return
     */
    @POST
    @Path("/problemResultImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject problemResultImport(MultipartBody file, @QueryParam(value = "problemid") String problemid);

    /**
     * 查询焊缝数据（大数据评片系统）
     *
     * @param headCode
     * @param line
     * @return
     */
    @POST
    @Path("/queryWeldData")
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldData(@FormParam(value = "headCode") String headCode, @FormParam(value = "line") String line);


    /**
     * 获取焊缝评片结果（大数据评片系统）
     *
     * @param weldResult
     * @return
     */
    @POST
    @Path("/updateWeldPpResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateWeldPpResult(@RequestBody Map weldResult);

    /**
     * 根据选中的部件计划id删除落料单生产订单
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteLldComponentOrder")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteLldComponentOrder(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 撤回一步排料操作
     *
     * @param
     * @return
     */
    @POST
    @Path("/updateWithdrawalStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateWithdrawalStatus(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据管圈条码查询 探伤后通球 派工单明细
     *
     * @param
     * @return
     */
    @POST
    @Path("/queryOrderDetailByCode")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOrderDetailByCode(@QueryParam(value = "barcode") String barcode);

    /**
     * 通球报工
     *
     * @param
     * @return
     */
    @POST
    @Path("/getPiggingReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject getPiggingReport(@RequestBody PiggingRecord piggingRecord);

    /**
     * 通球报工103
     *
     * @param
     * @return
     */
    @POST
    @Path("/passBallReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject passBallReport(@RequestBody PassBallReportVo reports);

    /**
     * 103落料单导入前校验零件图号
     *
     * @param
     * @return
     */
    @POST
    @Path("/verifyBlankingSheet")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject verifyBlankingSheet(MultipartBody file, @QueryParam(value = "partplanid") String partplanid);

    /**
     * 保存筒身排料原材料(101)
     *
     * @param materialVo
     * @return
     */
    @POST
    @Path("/saveBarrelRawMaterials")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject saveBarrelRawMaterials(@RequestBody MaterialVo materialVo);

    /**
     * 排料图excel导入
     *
     * @param file
     * @param pljlbid
     * @return
     */
    @POST
    @Path("/dischargeChartImport")
    @Produces({MediaType.APPLICATION_JSON})
    @ResponseBody
    JSONObject dischargeChartImport(MultipartBody file, @QueryParam(value = "pljlbid") String pljlbid);

    /**
     * 附件上传测试
     *
     * @param fileDrawing
     * @return
     */
    @POST
    @Path("/upload")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject upload(@Multipart("files") Attachment fileDrawing);

    /**
     * 101筒身排料根据排料主表id查询已导入原材料表材质规格
     */
    @POST
    @Path("/queryMaterialSpecifications")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryMaterialSpecifications(@QueryParam(value = "pljlbid") String pljlbid);

    /**
     * 101筒身排料查询材质规格
     */
    @GET
    @Path("/getSpeAndMaterial/{orderPlanId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getSpeAndMaterial(@PathParam("orderPlanId") String orderPlanId);

    /**
     * 101筒身排料拼法数据查询
     */
    @GET
    @Path("/getSpellingData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getSpellingData(@QueryParam("mompljlbid") String mompljlbid,
                               @QueryParam("momissynchf") String momissynchf,
                               @QueryParam("layoutstatus") String layoutstatus,
                               @QueryParam("momisgeneratedispatchorder") String momisgeneratedispatchorder,
                               @QueryParam("momjobnumber") String momjobnumber,
                               @QueryParam("mompartdrawno") String mompartdrawno );

    /**
     * 101筒身排料拼法数据撤销
     */
    @GET
    @Path("/revokeSpellingData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject revokeSpellingData(@QueryParam("pfids") String pfids);

    /**
     * 101筒身排料查询零件分批订单
     */
    @POST
    @Path("/queryComponentBatchorder/{type}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryComponentBatchorder(@RequestBody ComponentBatchOrder componentBatchOrder, @PathParam("type") String type);

    /**
     * 筒身审批
     */

    @POST
    @Path("/queryTSData/{batCompId}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryTSData(@PathParam("batCompId") String batCompId);

    /**
     * 筒身审批保存
     */

    @POST
    @Path("/saveTSData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveTSData(@RequestBody ApprovalData approvalData);

    /**
     * 筒身排料编制：保存筒身排料数据(101)
     *
     * @param barrelDischargeVo
     * @return
     */
    @POST
    @Path("/saveBarrelDischarge")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject saveBarrelDischarge(@RequestBody BarrelDischargeVo barrelDischargeVo);

    /**
     * 查询标准工序模板列表
     *
     * @return
     */
    @POST
    @Path("/queryProcessTemplateList/{type}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryProcessTemplateList(@PathParam("type") String type);

    /**
     * 查询标准工序明细列表
     *
     * @return
     */
    @POST
    @Path("/queryProcessDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryProcessDetailList(@RequestBody ProcessDetail param);

    /**
     * 查询标准工序列表
     *
     * @return
     */
    @POST
    @Path("/queryStandardProcessList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryStandardProcessList();

    /**
     * 上传筒身排料图
     *
     * @param barrelchart
     * @return
     */
    @POST
    @Path("/uploadBarrelchart")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject uploadBarrelchart(@Multipart("files") Attachment barrelchart, @QueryParam(value = "pljlbid") String pljlbid);


    @POST
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    @Path("/uploadBarrelchartToOther")
    void uploadBarrelchartToOther(@Multipart("files") Attachment barrelchart, @QueryParam(value = "realFileName") String realFileName);


    /**
     * 元件图号pdf上传
     *
     * @param elementDraw
     * @param pljlbid
     * @return
     */
    @POST
    @Path("/uploadElementDraw")
    @Consumes(MediaType.MULTIPART_FORM_DATA)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject uploadElementDraw(@Multipart("files") Attachment elementDraw, @QueryParam(value = "pljlbid") String pljlbid);

    /**
     * 根据选中的排料主表id查询拼法数据生成订单
     *
     * @param
     * @return
     */
    @POST
    @Path("/generatPfOrderByPjljbid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generatPfOrderByPjljbid(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 根据选中的排料主表id查询拼法数据生成订单(new)
     *
     * @param
     * @return
     */
    @POST
    @Path("/generatPfOrderByPjljbidnew")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject generatPfOrderByPjljbidnew(@RequestBody QueryDischargeResultVo queryDischargeResultVo);
    /**
     * 根据选中的排料主表id生成派工单工时
     *
     * @param
     * @return
     */
    @POST
    @Path("/dispatchOrderHours")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject dispatchOrderHours(@RequestBody QueryDischargeResultVo queryDischargeResultVo);
//    /**
//    /**
//     * 101根据部件id查询流程号列表
//     */
//    @POST
//    @Path("/queryCodeNumberList")
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    JSONObject queryCodeNumberList(@QueryParam(value = "partplanid") String partplanid);

    /**
     * 101根据部件id,零件图号查询流程号列表
     */
    @GET
    @Path("/queryCodeNumberList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryCodeNumberList(@QueryParam(value = "partplanid") String partplanid, @QueryParam(value = "compDrawNo") String compDrawNo);

    /**
     * 根据选中的部件计划id删除落料单生产订单
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteLldOrderData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteLldOrderData(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 落料单操作列表数据
     *
     * @param params
     * @return
     */
    @POST
    @Path("/queryLldData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryLldData(@RequestBody JSONObject params);

    /**
     * 落料单新增操作
     *
     * @param data
     * @return
     */
    @POST
    @Path("/addLldData/{type}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addLldData(@RequestBody LldTopData data, @PathParam("type") String type);

    /**
     * 落料单修改操作
     *
     * @param data
     * @return
     */
    @POST
    @Path("/updateLldData/{type}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateLldData(@RequestBody LldTopData data, @PathParam("type") String type);

    /**
     * 落料单删除操作
     *
     * @param params
     * @return
     */
    @POST
    @Path("/deletedLldData/{type}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deletedLldData(@RequestBody JSONObject params, @PathParam("type") String type);

    /**
     * 查询班组列表
     *
     * @return
     */
    @POST
    @Path("/queryTeamList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryTeamList();

    /**
     * 新增任务配置
     *
     * @param taskConfiguration
     * @return
     */
    @POST
    @Path("/addTaskConfiguration")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject addTaskConfiguration(@RequestBody DgMomLxTaskConfiguration taskConfiguration);

    /**
     * 查询任务配置列表
     *
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryTaskConfigurationList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryTaskConfigurationList(@RequestBody QueryTaskConfigurationVo queryVo);

    /**
     * 查询任务配置详情
     *
     * @param param
     * @return
     */
    @POST
    @Path("/queryTaskConfiguration")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryTaskConfiguration(@RequestBody DgMomLxTaskConfiguration param);

    /**
     * 更新任务配置
     *
     * @param taskConfiguration
     * @return
     */
    @POST
    @Path("/updateTaskConfiguration")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject updateTaskConfiguration(@RequestBody DgMomLxTaskConfiguration taskConfiguration);

    /**
     * 删除任务配置
     *
     * @param queryVo
     * @return
     */
    @POST
    @Path("/deleteTaskConfiguration")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject deleteTaskConfiguration(@RequestBody QueryTaskConfigurationVo queryVo);

    /**
     * 根据查询条件查询派工单
     *ad
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDispatchOrderListByConditions")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryDispatchOrderListByConditions(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 根据排料ids查询打印参数
     *
     * @param jsonObject
     * @return
     */
    @POST
    @Path("/queryPrintDataByPljlbIds")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryPrintDataByPljlbIds(@RequestBody JSONObject jsonObject);

    /**
     * 派工单派工
     *
     * @param
     * @return
     */
    @POST
    @Path("/sendWork")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject sendWork(@RequestBody List<Order> orderList);

    /**
     * 根据查询条件查询派工单
     *
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryBgmxByOrderid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryBgmxByOrderid(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 根据查询条件查询派工单
     *
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryFormListByOrderid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryFormListByOrderid(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 更新报工记录
     *
     * @param param
     * @return
     */
    @POST
    @Path("/updateBgmx")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject updateBgmx(@RequestBody OrderReportDetail param);

    /**
     * 撤回报工记录
     *
     * @param param
     * @return
     */
    @POST
    @Path("/withdrawBgmx")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject withdrawBgmx(@RequestBody OrderReportDetail param);

    /**
     * 查询单个派工单详情
     *
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDispatchOrderByOrderid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryDispatchOrderByOrderid(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 查询当前用户所在班组用户
     *
     * @return
     */
    @POST
    @Path("/queryTeamUserList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryTeamUserList();

    /**
     * 查询其他班组用户
     *
     * @return
     */
    @POST
    @Path("/queryOtherTeamUserList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject queryOtherTeamUserList();

    /**
     * 派工单报工
     *
     * @param order
     * @return
     */
    @POST
    @Path("/addOrderReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject addOrderReport(@RequestBody Order order);

    /**
     * 派工单批量报工
     *
     * @param orderList
     * @return
     */
    @POST
    @Path("/addBatchOrderReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject addBatchOrderReport(@RequestBody List<Order> orderList);

    /**
     * 查询最大编码(101筒身)
     *
     * @param id
     * @return
     */
    @GET
    @Path("/getMaxCode/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject getMaxCode(@PathParam("id") String id);

    /**
     * 查询管屏零件列表
     * @param component
     * @return
     */
    @POST
    @Path("/queryGpComponentList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryGpComponentList(@RequestBody Component component);


    /**
     * 新增分屏数据
     * @param splitScreenData
     * @return
     */
    @POST
    @Path("/addSplitScreenData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addSplitScreenData(@RequestBody SplitScreenData splitScreenData);

    /**
     * 修改分屏数据
     * @param splitScreenData
     * @return
     */
    @POST
    @Path("/updateSplitScreenData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateSplitScreenData(@RequestBody SplitScreenData splitScreenData);

    /**
     * 删除分屏数据
     * @param splitScreenVo
     * @return
     */
    @POST
    @Path("/deleteSplitScreenData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteSplitScreenData(@RequestBody SplitScreenVo splitScreenVo);

    /**
     * 查询分屏数据列表
     * @param splitScreenVo
     * @return
     */
    @POST
    @Path("/querySplitScreenDataList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySplitScreenDataList(@RequestBody SplitScreenVo splitScreenVo);

    /**
     * 查询分屏数据列表
     * @param splitScreenVo
     * @return
     */
    @POST
    @Path("/querySplitScreenByCondition")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySplitScreenByCondition(@RequestBody SplitScreenVo splitScreenVo);

    /**
     * 新增在线料单
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/addOnlineBlankingSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addOnlineBlankingSheet(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 新增在在线料单弯管数据
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/addOnlineWgData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addOnlineWgData(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 管屏编制完成
     * @param blankingSheetZdh
     * @return
     */
    @POST
    @Path("/finishGpCompilation")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject finishGpCompilation(@RequestBody DgMomLxBlankingSheetZdh blankingSheetZdh);

    /**
     * 查询落料单数据
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/queryBlankingSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryBlankingSheet(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 新增在线料单修改
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/updateOnlineBlankingSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateOnlineBlankingSheet(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 弯管数据修改
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/updateOnlineWgData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateOnlineWgData(@RequestBody DgMomLxBlankingSheet blankingSheet);


    /**
     * 查询自动焊数据
     * @param blankingSheetZdh
     * @return
     */
    @POST
    @Path("/queryZdhList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryZdhList(@RequestBody DgMomLxBlankingSheetZdh blankingSheetZdh);

    /**
     * 根据部件图号查询自动焊数据
     * @param blankingSheetZdh
     * @return
     */
    @POST
    @Path("/queryZdhListByConditions")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryZdhListByConditions(@RequestBody DgMomLxBlankingSheetZdh blankingSheetZdh);

    /**
     * 查询长度汇总
     * @param
     * @return
     */
    @POST
    @Path("/queryLengthSummary")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryLengthSummary(@RequestBody QueryStockVo queryStockVo);

    /**
     * 查询可调序派工单
     * @param
     * @return
     */
    @POST
    @Path("/queryAdjustOrderList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAdjustOrderList(@RequestBody QueryDispatchOrderVo param);

    /**
     * 提交审批
     * @param
     * @return
     */
    @POST
    @Path("/submitForApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject submitForApproval(@RequestBody OrderAdjustSqeApproval param, HttpServletRequest request);

    /**
     * 更新下序
     * @param
     * @return
     */
    @POST
    @Path("/updateNextOrderStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateNextOrderStatus(@QueryParam(value = "orderid")String orderid);

    /**
     * 更新派工单状态
     * @param
     * @return
     */
    @POST
    @Path("/updateOrderStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateOrderStatus(@QueryParam(value = "orderids")String orderids,@QueryParam(value = "inspectionRemark")String inspectionRemark);

    /**
     * 查询弯管简图
     * @param
     * @return
     */
    @POST
    @Path("/queryWgDiagramList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWgDiagramList(@RequestBody WgDiagram param);


    /**
     * 上传弯管简图
     * @param
     * @return
     */
    @POST
    @Path("/addWgDiagram")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addWgDiagram(@RequestBody WgDiagram param);

    /**
     * 根据部件图号查询落料单数据
     * @param
     * @return
     */
    @POST
    @Path("/queryLldDataByPartDrawingno")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryLldDataByPartDrawingno(@RequestBody DgMomLxBlankingSheet param);

    /**
     * 删除自动焊数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteZdh")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteZdh(@RequestBody DeleteVo deleteVo);

    /**
     * 删除弯管数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteWg")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteWg(@RequestBody DeleteVo deleteVo);

    /**
     * 删除备料数据
     *
     * @param
     * @return
     */
    @POST
    @Path("/deleteBl")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteBl(@RequestBody DeleteVo deleteVo);

    /**
     * 查询当前用户所在班组信息
     * @param
     * @return
     */
    @POST
    @Path("/queryUserTeamInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryUserTeamInfo();

    /**
     * 新增在线料单备料数据
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/addOnlineBlData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addOnlineBlData(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 备料数据修改
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/updateOnlineBlData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateOnlineBlData(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 根据物料齐套信息
     *
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryMaterialKittingInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryMaterialKittingInfo(@RequestBody QueryDispatchOrderVo queryVo);


    /**
     * 查询工厂列表
     * @return
     */
    @POST
    @Path("/queryFactoryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryFactoryList();

    /**
     * 根据查询条件查询焊缝派工单
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryWeldOrderList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldOrderList(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 实物检查
     * @param
     * @return
     */
    @POST
    @Path("/physicalInspection")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject physicalInspection(@RequestBody QueryDispatchOrderVo vo);

    /**
     * 实物检查撤回
     * @param
     * @return
     */
    @POST
    @Path("/withdrawPhysicalInspection")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject withdrawPhysicalInspection(@RequestBody QueryDispatchOrderVo vo);


    /**
     * 报检驳回
     * @param
     * @return
     */
    @POST
    @Path("/rejectInspectionApplication")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject rejectInspectionApplication(@RequestBody List<InspectionApplicationRejection> rejecttionList);

    /**
     * 查询数控切板计划
     * @param
     * @return
     */
    @POST
    @Path("/queryNcPlanList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryNcPlanList(@RequestBody NcPlanVo vo);

    /**
     * 查询零件明细
     * @param
     * @return
     */
    @POST
    @Path("/queryComponentDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryComponentDetail(@RequestBody NcPlanVo vo);

    /**
     * 数控计划下发
     * @param
     * @return
     */
    @POST
    @Path("/issueNcPlan")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject issueNcPlan(@RequestBody List<ComponentDetail> detailList);

    /**
     * 查询已下发备料计划的部件计划
     * @param
     * @return
     */
    @POST
    @Path("/queryPartPlanList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryPartPlanList();

    /**
     * 查询报检驳回
     * @param
     * @return
     */
    @POST
    @Path("/queryRejectInspectionList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryRejectInspectionList(@RequestBody InspectionApplicationRejection param);

    /**
     * 报检驳回撤回
     * @param
     * @return
     */
    @POST
    @Path("/withdrawRejectInspection")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject withdrawRejectInspection(@RequestBody InspectionApplicationRejection param);

    /**
     * 根据选中的部件计划和材质查询落料单数据
     * @param
     * @return
     */
    @POST
    @Path("/querySumBlankSheetBl")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySumBlankSheetBl(@RequestBody QueryStockVo queryStockVo);

    /**
     * 更新落料单零件id
     * @param
     * @return
     */
    @POST
    @Path("/updateBlankingComponentid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateBlankingComponentid(@RequestBody QueryDischargeResultVo queryDischargeResultVo);

    /**
     * 提交补加工时审批审批
     * @param
     * @return
     */
    @POST
    @Path("/addWorkingHoursApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addWorkingHoursApproval(@RequestBody AddWorkingHoursApproval param, HttpServletRequest request);

    /**
     * 查询自动焊标准库数据
     * @param
     * @return
     */
    @POST
    @Path("/queryZdhStandardLibraryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryZdhStandardLibraryList(@RequestBody ZdhStandardLibrary param);

    /**
     * 查询弯管标准库数据
     * @param
     * @return
     */
    @POST
    @Path("/queryWgStandardLibraryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWgStandardLibraryList(@RequestBody WgStandardLibrary param);

    /**
     * 批量更新自动焊标准库数据
     * @param list 待更新记录集合（按 ID 匹配，覆盖式更新）
     * @return
     */
    @POST
    @Path("/updateZdhStandardLibraryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateZdhStandardLibraryList(@RequestBody List<ZdhStandardLibrary> list);

    /**
     * 批量更新弯管标准库数据
     * @param list 待更新记录集合（按 ID 匹配，覆盖式更新）
     * @return
     */
    @POST
    @Path("/updateWgStandardLibraryList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateWgStandardLibraryList(@RequestBody List<WgStandardLibrary> list);

    /**
     * 查询补加工时列表
     * @param
     * @return
     */
    @POST
    @Path("/queryAddWorkingHoursList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAddWorkingHoursList(@RequestBody AddWorkingHoursApproval param);
    /**
     * 查询补加工时明细
     * @param
     * @return
     */
    @POST
    @Path("/queryAddWorkingHoursDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAddWorkingHoursDetail(@RequestBody AddWorkingHoursApproval param);

    /**
     * 查询当前用户所在班组列表
     * @param
     * @return
     */
    @POST
    @Path("/queryUserTeamList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryUserTeamList();

    /**
     * 查询补加工时单号
     * @param
     * @return
     */
    @POST
    @Path("/queryOrderNumber")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOrderNumber();

    /**
     * 根据查询条件查询派工单
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryDispatchOrderList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDispatchOrderList(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 查询外协外委计划
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryOutSourcingPlan")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOutSourcingPlan(@RequestBody OutSourcingPlanVo queryVo,HttpServletRequest request);

    /**
     * 查询外协外委计划明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryOutSourcingDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOutSourcingDetail(@RequestBody OutSourcingPlanVo queryVo,HttpServletRequest request);

    /**
     * 外协外委计划开工
     * @param queryVo
     * @return
     */
    @POST
    @Path("/startOutSourcing")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject startOutSourcing(@RequestBody OutSourcingPlanVo queryVo,HttpServletRequest request);


    /**
     * 查询工时分配列表ff
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryAllocatedList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAllocatedList(@RequestBody ManHourAllocateVo queryVo);


    /**
     * 新增分配
     * @param allocateRecode
     * @return
     */
    @POST
    @Path("/addAllocateRecode")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addAllocateRecode(@RequestBody AllocateRecode allocateRecode);

    /**
     * 查询分配记录列表
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryAllocateRecodeList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAllocateRecodeList(@RequestBody ManHourAllocateVo queryVo);

    /**
     * 查询分配详情
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryRecodeDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryRecodeDetailList(@RequestBody ManHourAllocateVo queryVo);

    /**
     * 新增月度工时
     * @param allocateList
     * @return
     */
    @POST
    @Path("/addMonthlyManHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addMonthlyManHour(@RequestBody List<ManHourAllocate> allocateList);

    /**
     * 工时刷新
     * @param queryVo
     * @return
     */
    @POST
    @Path("/updateMonthlyManHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateMonthlyManHour(@RequestBody ManHourAllocateVo queryVo);

    /**
     * 根据日期及班组查询月度工时
     * @param manHourAllocate
     * @return
     */
    @POST
    @Path("/queryMonthlyManHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryMonthlyManHour(@RequestBody ManHourAllocate manHourAllocate);

    /**
     * 根据根据派工单id查询焊材信息
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryWeldInfoByOrderid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldInfoByOrderid(@RequestBody QueryDispatchOrderVo queryVo);

//    /**
//     * 生成探伤任务
//     * @param queryVo
//     * @return
//     */
//    @POST
//    @Path("/generateWeldQcTask")
//    @Consumes(MediaType.APPLICATION_JSON)
//    @Produces(MediaType.APPLICATION_JSON)
//    @ResponseBody
//    JSONObject generateWeldQcTask(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 新增结算
     * @param param
     * @return
     */
    @POST
    @Path("/addOutSourcingSettlement")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addOutSourcingSettlement(@RequestBody OutSourcingSettlement param,HttpServletRequest request);

    /**
     * 新增补报结算lin
     * @param param
     * @param request
     * @return
     */
    @POST
    @Path("/addOutSourcingSettlementSupplyment")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addOutSourcingSettlementSupplyment(@RequestBody OutSourcingSettlement param,HttpServletRequest request);

    /**
     * 查询暂存结算明细详情
     * @param param
     * @return
     */
    @POST
    @Path("/queryOutSourcingSettlementData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOutSourcingSettlementData(@RequestBody OutSourcingSettlement param);

    /**
     * 修改结算明细
     * @param param
     * @return
     */
    @POST
    @Path("/updateOutSourcingSettlementDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateOutSourcingSettlementDetail(@RequestBody OutSourcingSettlementDetail param);

    /**
     * 批量修改结算明细
     * @param paramList
     * @return
     */
    @POST
    @Path("/updateBatchSettlementDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateBatchSettlementDetail(@RequestBody List<OutSourcingSettlementDetail> paramList);

    /**
     * 批量修改结算明细和工序
     * @param paramList 结算明细列表（包含系数和工序信息）
     * @return
     */
    @POST
    @Path("/updateBatchSettlementDetailAndGx")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateBatchSettlementDetailAndGx(@RequestBody List<OutSourcingSettlementDetail> paramList);

    /**
     * 审批
     * @param param
     * @return
     */
    @POST
    @Path("/updateSettlementStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateSettlementStatus(@RequestBody OutSourcingSettlementDetail param);

    /**
     * 删除结算明细
     * @param param
     * @return
     */
    @POST
    @Path("/deleteOutSourcingSettlementDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteOutSourcingSettlementDetail(@RequestBody OutSourcingSettlementDetail param);

    /**
     * 删除结算明细下工时结算工序
     * @param param
     * @return
     */
    @POST
    @Path("/deleteSettlementDetailGxgs")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteSettlementDetailGxgs(@RequestBody OutSourcingSettlementDetail param);

    /**
     * 查询结算明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryOutSourcingSettlementDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOutSourcingSettlementDetail(@RequestBody QuerySettlementVo queryVo);

    /**
     * 查询结算明细详情
     * @param queryVo
     * @return
     */
    @POST
    @Path("/querySettlementDetailData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementDetailData(@RequestBody QuerySettlementVo queryVo);

    /**
     * 审批驳回
     * @param queryVo
     * @return
     */
    @POST
    @Path("/rejectApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject rejectApproval(@RequestBody QuerySettlementVo queryVo);

    /**
     * 根据选中的部件计划查询孔组件编号
     * @param
     * @return
     */
    @POST
    @Path("/queryHoleassemblyno")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryHoleassemblyno(@RequestBody QueryStockVo queryStockVo);

    /**
     * 查询标书
     * @param
     * @return
     */
    @POST
    @Path("/queryBidDocument")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryBidDocument(@RequestBody BidDocument queryVo);

    /**
     * 派工撤回
     * @param param
     * @return
     */
    @POST
    @Path("/withdrawDispatching")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject withdrawDispatching(@RequestBody QueryDispatchOrderVo param);

    /**
     * 报检撤回审批
     * @param param
     * @return
     */
    @POST
    @Path("/addWithdrawInspectionApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addWithdrawInspectionApproval(@RequestBody WithdrawInspectionApproval param,HttpServletRequest request);

    /**
     *  物流管理实物检查
     * @param
     * @return
     */
    @POST
    @Path("/batchPhysicalInspection")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject batchPhysicalInspection(@RequestBody QueryDispatchOrderVo vo);

    @POST
    @Path("/addNcPlanReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addNcPlanReport(@RequestBody Map paramMap);

    /**
     * 报检驳回
     * @param
     * @return
     */
    @POST
    @Path("/batchRejectInspectionApplication")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject batchRejectInspectionApplication(@RequestBody QueryDispatchOrderVo vo);

    /**
     * 查询当前用户所在班组信息
     * @param
     * @return
     */
    @POST
    @Path("/queryWeldUserInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldUserInfo();

    /**
     * 查询工号列表
     * @param
     * @return
     */
    @POST
    @Path("/queryJobnumberList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryJobnumberList(@RequestBody PartPlanData queryVo);

    /**
     * 根据工号查询部件列表
     * @param
     * @return
     */
    @POST
    @Path("/queryDrawingnumberByJobnumber")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDrawingnumberByJobnumber(@RequestBody PartPlanData queryVo);

    /**
     * 根据部件id查询零件图号列表
     * @param
     * @return
     */
    @POST
    @Path("/queryComponentList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryComponentList(@RequestBody PartPlanData queryVo);

    /**
     * 任务完成
     * @param
     * @return
     */
    @POST
    @Path("/taskFinish")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject taskFinish(@RequestBody QueryDispatchOrderVo vo);

    /**
     * 物流收货时更新结算明细
     * @param param
     * @return
     */
    @POST
    @Path("/updateSettlementDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateSettlementDetail(@RequestBody OutSourcingSettlementDetail param);

    /**
     * 根据派工单工序 查询班组
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryTeamByOrder")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTeamByOrder(@RequestBody QueryDispatchOrderVo queryVo);


    /**
     * 104派工树状查询数据
     * @param queryVo
     * @return
     */
    @POST
    @Path("/querySearchData")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySearchData(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 根据零件分批订单id查询派工单（104派工）
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryOrderListByBatchId")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOrderListByBatchId(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 根据零件分批订单id查询派工单（104派工）
     * @param queryVo
     * @return
     */
    @POST
    @Path("/syncOrderByMiddle")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject syncOrderByMiddle(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 接收中台工序信息
     * @param detailList
     * @return
     */
    @POST
    @Path("/addSettlementGx")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addSettlementGx(@RequestBody List<SettlementGxgs> detailList);

    /**
     * 厂商计划通知
     * @param param
     * @return
     */
    @POST
    @Path("/addNotice")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addNotice(@RequestBody OutSourcingSettlement param,HttpServletRequest request);

    /**
     *  查询班次信息
     * @return
     */
    @POST
    @Path("/queryTeamClass")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryTeamClass();

    /**
     *  根据日期和班次查询派工单信息
     * @return
     */
    @POST
    @Path("/queryOrderByCondition")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryOrderByCondition(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 新增质检审批
     * @param queryVo
     * @return
     */
    @POST
    @Path("/addQcTaskApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addQcTaskApproval(@RequestBody QueryVo queryVo);

    /**
     * 根据派工单明细id查询焊工信息
     * @param
     * @return
     */
    @POST
    @Path("/queryWeldUserInfoByDetailid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldUserInfoByDetailid(@RequestBody QueryDispatchOrderVo queryVo);

    //103切法调整
    @GET
    @Path("/messageTest")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    JSONObject messageTest();

    /**
     * 数控计划下发
     * @param
     * @return
     */
    @POST
    @Path("/issueNcPlan106")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject issueNcPlan106(@RequestBody NcPlanVo vo);

    /**
     * 查询通知列表
     * @paramadd
     * @return
     */
    @POST
    @Path("/queryNoticeList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryNoticeList(@RequestBody OutSourcingNotice param);

    /**
     * 更新通知zhuangtai
     * @param
     * @return
     */
    @POST
    @Path("/updateReadStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateReadStatus(@RequestBody OutSourcingNotice param);

    /**
     * 更新通知中台
     * @param
     * @return
     */
    @POST
    @Path("/updateProcessStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateProcessStatus(@RequestBody OutSourcingNotice param);

    /**
     * 修改派工单
     * @param
     * @return
     */
    @POST
    @Path("/updateDispatchOrder")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateDispatchOrder(@RequestBody UpdateOrderVo param);

    /**
     * 根据零件分批订单id查询工序（104工序拆分）
     * @param queryVo
     * @returns
     */
    @POST
    @Path("/queryProcedureListByBatchId")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryProcedureListByBatchId(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 根据零件分批订单id查询派工单（104工序拆分）
     * @param queryVo
     * @returns
     */
    @POST
    @Path("/queryAllOrderListByBatchId")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryAllOrderListByBatchId(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 根据零工艺卡查询零件分批订单（104工序拆分）
     * @param queryVo
     * @returns
     */
    @POST
    @Path("/queryBatchOrderByCraftfileNumber")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryBatchOrderByCraftfileNumber(@RequestBody QueryDispatchOrderVo queryVo);

    /**
     * 工序拆分（104工序拆分）
     * @param param
     * @returns
     */
    @POST
    @Path("/addSplitOrderList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addSplitOrderList(@RequestBody SplitOrderVo param,HttpServletRequest request);

    /**
     * 查询焊缝配置列表
     * @param queryVo
     * @returns
     */
    @POST
    @Path("/queryWeldConfigList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldConfigList(@RequestBody SplitOrderVo queryVo);

    /**
     * 根据平衡单同步未审批的结算单
     * @param param
     * @return
     */
    @POST
    @Path("/reSyncOrderByMiddle")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject reSyncOrderByMiddle(@RequestBody OutSourcingSettlement param);

    /**
     * 计算落料单焊口等数据（102）
     *
     * @param blankSheetVo
     * @return
     */
    @POST
    @Path("/calculateBlankSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject calculateBlankSheet(@RequestBody BlankSheetVo blankSheetVo);

    /**
     * 补交报检
     * @param order
     * @return
     */
    @POST
    @Path("/updateQcpointtype")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateQcpointtype(@RequestBody Order order);

    /**
     * 查询探伤节点和比例
     * @param paramList
     * @returns
     */
    @POST
    @Path("/queryDetectionNode")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDetectionNode(@RequestBody List<WeldModelingConfig> paramList);

    /**
     * 生成探伤任务
     * @param paramList
     * @returns
     */
    @POST
    @Path("/generateWeldQcTask")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject generateWeldQcTask(@RequestBody List<WeldModelingConfig> paramList);

    /**
     * 更新派工单状态
     * @param
     * @return
     */
    @POST
    @Path("/updateOrderStatus106")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateOrderStatus106(@QueryParam(value = "orderids")String orderids,@QueryParam(value = "inspectionRemark")String inspectionRemark);

    /**
     * 更新问题结果（102）
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/updateProblemResult")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    public JSONObject updateProblemResult(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 问题重排 - 生成新ID并重新提交（102）
     * @param problemDisasmVo
     * @return
     */
    @POST
    @Path("/resubmitProblem")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject resubmitProblem(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 创建新问题并提交求解（用于待导入材质规格）
     * @param problemDisasmVo 包含材质、外径、壁厚、排料主表ID、原材料数据
     * @return
     */
    @POST
    @Path("/createAndSubmitProblem")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject createAndSubmitProblem(@RequestBody ProblemDisasmVo problemDisasmVo);

    /**
     * 并序提交审批
     * @param
     * @return
     */
    @POST
    @Path("/submitForParallelApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject submitForParallelApproval(@RequestBody ParallelSqeApproval param, HttpServletRequest request);


    /**
     * 通过标书查询价格
     * @param
     * @return
     */
    @POST
    @Path("/queryPriceByBid")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryPriceByBid(@RequestBody BidDocument queryVo);

    /**
     * 生成排料单Excel（102）
     * @param params 包含projectNo, jobNumbers, algorithmResults, partGeoDataMap, manualArgonOptions, pljlbId
     * @return 包含Excel文件下载URL或文件内容
     */
    @POST
    @Path("/generateMaterialSchedule")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject generateMaterialSchedule(@RequestBody JSONObject params);

    /**
     * 获取BOM数据（代理接口，解决跨域问题）
     * @return BOM数据列表
     */
    @GET
    @Path("/getBomDataProxy")
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject getBomDataProxy();

    /**
     * 获取零件几何数据（代理接口，解决跨域问题）
     * @param partNo 零件号
     * @return 零件几何数据
     */
    @GET
    @Path("/getPartGeoDataProxy")
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject getPartGeoDataProxy(@QueryParam("partNo") String partNo);

    /**
     * 计算工时（102）
     * @param mompljlbid
     * @return
     */
    @POST
    @Path("/calcHour")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    public JSONObject calcHour(@QueryParam(value = "mompljlbid")String mompljlbid);

    /**
     * 打印平衡单
     * @param queryVo
     * @return
     */
    @POST
    @Path("/printBalanceSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject printBalanceSheet(@RequestBody OutSourcingPlanVo queryVo);

    /**
     * 编制完成
     * @param blankingSheet
     * @return
     */
    @POST
    @Path("/completeCompilation")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject completeCompilation(@RequestBody DgMomLxBlankingSheet blankingSheet);

    /**
     * 更新算明细是否提交审批状态
     * @param queryVo
     * @return
     */
    @POST
    @Path("/updateDetailApprovalStatus")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateDetailApprovalStatus(@RequestBody QuerySettlementVo queryVo);

    /**
     * 查询结算明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/querySettlementDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementDetail(@RequestBody QuerySettlementVo queryVo);

    /**
     * 新增结算审批数据
     * @param settlementApproval 结算审批数据（包含主表和明细表数据）
     * @return
     */
    @POST
    @Path("/insertSettlementApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject insertSettlementApproval(@RequestBody DgMomptDgmomglLxJsspb settlementApproval);

    /**
     * 删除结算审批数据
     * @param ids 主表ID，多个ID用逗号分隔
     * @return
     */
    @POST
    @Path("/deleteSettlementApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteSettlementApproval(@QueryParam("ids") String ids);

    /**
     * 保存派工单临改信息
     * @param dispatchOrderChange 派工单临改信息
     * @return
     */
    @POST
    @Path("/saveDispatchOrderChange")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject saveDispatchOrderChange(@RequestBody DgMomptDgmomglLxPgdlg dispatchOrderChange);

    /**
     * 根据派工单ID查询临改信息列表
     * @param queryVo 查询参数（包含派工单ID）
     * @return
     */
    @POST
    @Path("/queryDispatchOrderChangeList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryDispatchOrderChangeList(@RequestBody DispatchOrderChangeQueryVo queryVo);

    /**
     * 查询共用段数据：iscommonsection=1 且 borrowweldid 不为空
     * @return 共用段自动焊数据列表
     */
    @POST
    @Path("/queryCommonSectionZdh")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryCommonSectionZdh();

    /**
     * 查询工艺装备计划
     * @param queryVo
     * @returnc
     */
    @POST
    @Path("/queryProcessOutSourcingPlan")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    public JSONObject queryProcessOutSourcingPlan(@RequestBody OutSourcingPlanVo queryVo,HttpServletRequest request);

    /**
     * 查询工艺装备计划明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/queryProcessOutSourcingDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryProcessOutSourcingDetail(@RequestBody OutSourcingPlanVo queryVo,HttpServletRequest request);

    /**
     * 工艺装备外协外委计划开工
     * @param queryVo
     * @return
     */
    @POST
    @Path("/startProcessOutSourcing")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject startProcessOutSourcing(@RequestBody OutSourcingPlanVo queryVo,HttpServletRequest request);

    /**
     * 打印工装平衡单
     * @param queryVo
     * @return
     */
    @POST
    @Path("/printProcessBalanceSheet")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject printProcessBalanceSheet(@RequestBody OutSourcingPlanVo queryVo);

    /**
     * 同步零件结算单
     * @param paramList
     * @return
     */
    @POST
    @Path("/syncOutSourcingSettlement")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject syncOutSourcingSettlement(@RequestBody List<OutSourcingSettlement> paramList);

    /**
     * 查询工时系统同步自建单
     * @param queryVo
     * @return
     */
    @POST
    @Path("/querySettlementList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementList(@RequestBody QuerySettlementVo queryVo);

    /**
     * 查询结算明细
     * @param queryVo
     * @return
     */
    @POST
    @Path("/querySettlementDetailList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementDetailList(@RequestBody QuerySettlementVo queryVo);

    /**
     * 查询结算工序
     * @param queryVo
     * @return
     */
    @POST
    @Path("/querySettlementGxList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementGxList(@RequestBody QuerySettlementVo queryVo);

    /**
     * 查询结算主表数据（不包含工时系统同步数据）
     * 不查询settlementType=1的数据，查询条件包括平衡单号、工号、部件图号、零件图号
     * @param queryVo 查询条件
     * @return 结算主表数据列表
     */
    @POST
    @Path("/querySettlementListForWxwx")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementListForWxwx(@RequestBody QuerySettlementVo queryVo);

    /**
     * 上传pdf
     * @param queryVo
     * @return
     */
    @POST
    @Path("/uploadPdf")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject uploadPdf(@RequestBody OutSourcingPlanVo queryVo);

    /**
     * 拆分焊缝派工单
     * @param dispatchOrderList 派工单列表 [{"id":"派工单id","weldNo":"A1-A2,A3-A5"}]
     * @return
     */
    @POST
    @Path("/weldSeamSplitting")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject weldSeamSplitting(@RequestBody List<DispatchOrder> dispatchOrderList);

    /**
     * 撤回焊缝拆分
     * POST请求，参数通过body传递
     * 根据传入的orderIds（派工单id，逗号分隔）到DGMOMPTDISPATCHORDER匹配ID查询出momby10（即源派工单id），
     * 删除所有momby10为该源派工单id的派工单（拆分后生成的），
     * 并恢复id为momby10的源派工单（将HASDELETED置为'0'）。
     *
     * @param vo 包含 orderIds
     * @return JSONObject
     */
    @POST
    @Path("/revokeWeldSeamSplitting")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject revokeWeldSeamSplitting(@RequestBody WeldSeamRevokeVo vo);

    /**
     * 零件拆分
     * @param componentSplitVo 零件拆分参数（batchComponentorderId、momfilenumbers、seqNumbers）
     * @return
     */
    @POST
    @Path("/splitComponent")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject splitComponent(@RequestBody ComponentSplitVo componentSplitVo);

    /**
     * 零件拆分撤回
     * POST请求，参数通过body传递
     * 根据componentOrderId -> DGMOMPTCOMPONENTORDER匹配ID取出ROOTORDERID ->
     * 再以ROOTORDERID查出全部零件订单 -> 找出对应分批订单 -> 找出派工单 -> 删除
     * 并将ID为ROOTORDERID的DGMOMPTCOMPONENTORDER的ISSPLIT更新为0
     *
     * @param componentSplitVo 包含 componentOrderId
     * @return
     */
    @POST
    @Path("/revokeComponentSplit")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject revokeComponentSplit(@RequestBody ComponentSplitVo componentSplitVo);

    /**
     * 根据ROOTORDERID查询所有MATERIALCODE列表
     * @param componentSplitVo 根订单ID
     * @return 材质编码列表
     */
    @POST
    @Path("/queryMaterialCodeListByRootOrderId")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryMaterialCodeListByRootOrderId(@RequestBody ComponentSplitVo componentSplitVo);

    /**
     * 根据结算审批ID查询审批信息（编制、审核、审定、批准）
     * @param settlementApproval 结算审批ID
     * @return 审批节点信息
     */
    @POST
    @Path("/querySettlementApprovalInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject querySettlementApprovalInfo(@RequestBody DgMomptDgmomglLxJsspb settlementApproval);

    /**
     * 结算单撤回
     * @param queryVo 包含结算单ID
     * @return 撤回结果
     */
    @POST
    @Path("/withdrawSettlement")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject withdrawSettlement(@RequestBody QuerySettlementVo queryVo);

    /**
     * 更新派工单状态
     * @param
     * @return
     */
    @POST
    @Path("/updateDispatchRemark106")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateDispatchRemark106(@QueryParam(value = "detailid")String orderids,@QueryParam(value = "dispatchRemark")String dispatchRemark);

    /**
     * 新增自动焊/手工焊报工
     * 向3个表添加数据：报工焊接主表、焊接基础参数、实际焊接参数记录
     * @param weldReportVo 焊接报工数据
     * @return 操作结果
     */
    @POST
    @Path("/addWeldReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject addWeldReport(@RequestBody WeldReportMain weldReportVo);

    /**
     * 根据派工单ID查询焊材信息
     * @param queryVo 查询参数
     * @return 焊材信息列表
     */
    @POST
    @Path("/getWeldInfoByOrderId")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject getWeldInfoByOrderId(@RequestBody QueryWeldMaterialVo queryVo);

    /**
     * 提交焊材报工审批
     * @param vo 报工主表ID
     * @return 提交结果
     */
    @POST
    @Path("/submitWeldReportApproval")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject submitWeldReportApproval(@RequestBody WeldReportMain vo, HttpServletRequest request);

    /**
     * 根据查询条件查询报工焊接主表及其关联数据
     * @param main 查询条件（包含dispatchingOrderId、momzcwjandhc、momMaterialName、momSpecifications）
     * @return 报工焊接主表及其下级数据
     */
    @POST
    @Path("/queryWeldReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldReport(@RequestBody WeldReportMain main);


    /**
     * 分页查询报工焊接主表数据
     * @param main 查询条件（包含dispatchingOrderId、momzcwjandhc、momMaterialName、momSpecifications、pageSize、currentPage）
     * @return 报工焊接主表数据列表及总数
     */
    @POST
    @Path("/queryWeldReportList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldReportList(@RequestBody WeldReportMain main);

    /**
     * 分页查询物料管理报工焊接主表数据（支持工号、零件图号和制造分部）
     * @param main 查询条件（包含jobNumber、partsDrawingNumber、manufactureBranch、pageSize、currentPage）
     * @return 报工焊接主表数据列表及总数
     */
    @POST
    @Path("/queryWeldReportMainList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldReportMainList(@RequestBody WeldReportMain main);

    /**
     * 根据ID逻辑删除报工焊接主表及其关联数据
     * @param main 包含ID的对象
     * @return 操作结果
     */
    @POST
    @Path("/deleteWeldReport")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject deleteWeldReport(@RequestBody WeldReportMain main);

    /**
     * 固定焊头数调整
     * 查询DGMOMPTDGMOMGLLXGPZPHFJL表
     * 首先根据MOMPARTORDERPLANID、MOMCOMPONENTDRAWINGNO、MOMHOLECOUNT、LOCATION进行去重
     * 然后按照MOMPARTORDERPLANID、MOMCOMPONENTDRAWINGNO汇总MOMHOLECOUNT的数量
     * 取其中一条的TOTALBUTTWELDS的值
     * @param vo 查询参数（包含momPartOrderPlanIds、momComponentDrawingNos）
     * @return 汇总后的焊头数调整数据列表
     */
    @POST
    @Path("/queryButtwelds")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryButtwelds(@RequestBody FixedWeldHeadAdjustVo vo);

    /**
     * 更新焊缝数量
     * 根据MOMPARTORDERPLANID和MOMCOMPONENTDRAWINGNO更新TOTALBUTTWELDS
     *
     * @param vo 更新参数（包含momPartOrderPlanId、momComponentDrawingNo、totalButtWelds）
     * @return 更新结果
     */
    @POST
    @Path("/updateButtwelds")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateButtwelds(@RequestBody WeldHeadAdjustUpdateVo vo);

    /**
     * 生成固定焊焊缝编号
     * POST请求，参数用body接收
     *
     * @param vo 生成参数（包含momPartOrderPlanId、momComponentDrawingNo、totalButtWelds）
     * @return 生成结果
     */
    @POST
    @Path("/generateButtwelds")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject generateButtwelds(@RequestBody WeldHeadAdjustUpdateVo vo);

    @POST
    @Path("/updateAndGenerateButtwelds")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateAndGenerateButtwelds(@RequestBody List<WeldHeadAdjustUpdateVo> voList);

    /**
     * 查询焊接基础信息
     * POST请求，参数通过body传递
     * 通过派工单id到DGMOMPTWELDQCTASK表查询焊缝部位和坡口形式，
     * 再通过momWps、momMark、momSpecifications查询焊材信息
     * @param queryVo 查询参数（包含dispatchOrderId、momWps、momMark、momSpecifications）
     * @return 焊接基础信息列表
     */
    @POST
    @Path("/queryWeldBaseInfo")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    List<WeldBaseParam> queryWeldBaseInfo(@RequestBody QueryWeldBaseParamVo queryVo);

    /**
     * 查询焊接基础参数
     * @param param 查询条件（包含parentId、weldType）
     * @return 焊接基础参数列表
     */
    @POST
    @Path("/queryWeldBaseParamList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryWeldBaseParamList(@RequestBody WeldBaseParam param);

    /**
     * 查询结算公式配置列表
     * 字段：ID、ComponentType(零件类型)、Formula(结算公式)、Cofficient(系数)
     * 过滤条件：MOMDATASTATE = '0'
     * @return
     */
    @POST
    @Path("/queryJsgspzList")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject queryJsgspzList();

    /**
     * 更新结算公式配置系数
     * 根据 ID 更新 Cofficient(系数)、MOMCREATEEDIT_LASTCHANGEDBY（修改人）、MOMCREATEEDIT_LASTCHANGEDON（修改时间）
     * @param param 包含 id、cofficient
     * @return
     */
    @POST
    @Path("/updateJsgspzCofficient")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject updateJsgspzCofficient(@RequestBody UpdateJsgspzVo param);

    /**
     * 保存材质代用信息
     * POST请求，参数通过body传递，根据id更新DGMOMPTDGMOMGLFGMPLJLB表的momby8、momby9
     * @param param 包含 id、momby8、momby9
     * @return
     */
    @POST
    @Path("/saveMaterialSubstitution")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @ResponseBody
    JSONObject saveMaterialSubstitution(@RequestBody MaterialSubstitutionVo param);

}
