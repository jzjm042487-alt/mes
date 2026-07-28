package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.BFData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.InOrOutBound;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.dto.MaterialDataDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.query.MaterialQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo.MaterialQueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo.QueryVo;
import io.swagger.annotations.ApiOperation;
import org.apache.cxf.jaxrs.ext.multipart.MultipartBody;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
//@Controller
public interface InOrOutBoundService {

    @POST
    @Path("/getInOrOutBoundList")
        //获取入库出库列表分页数据
    JSONObject getInOrOutBoundList(@RequestBody QueryVo queryVo);
    @GET
    @Path("/getMaxCode")//获取最大当日编码及当前用户
    JSONObject getCodeMessage(@QueryParam("nowDate")String nowdate, @QueryParam("status") String status);
    @POST
    @Path("/insertInOrOutBound")//新增
    JSONObject insertInOrOutBound(@RequestBody InOrOutBound inOrOutBound);
    @GET
    @Path("/copyInOrOutBound")//复制
    JSONObject copyInOrOutBound(@QueryParam("id") String id);
    @POST
    @Path("/updateInOrOutBound")//更新
    JSONObject updateInOrOutBound(@RequestBody InOrOutBound inOrOutBound);
    //红冲
    @POST
    @Path("/redFlush")
    JSONObject redFlush(@RequestBody InOrOutBound inOrOutBound);
    @POST
    @Path("/selectMaterialMangement")//查询物料信息
    JSONObject selectMaterialMangement(@RequestBody MaterialQueryVo queryVo);
    @GET
    @Path("/getInOrOutBoundWarehouse")//查询仓库信息
    JSONObject getInOrOutBoundWarehouse();
    @GET
    @Path("/modifyInOrOutBoundData")//通过id获取入库出库信息
    JSONObject modifyInOrOutBoundData(@QueryParam("id") String id,@QueryParam("type") String type);
    @GET
    @Path("/getReservoirAreaData")//获取库区信息
    JSONObject getReservoirAreaData(@QueryParam("id") String id);
    @GET
    @Path("/getGoodsAllocationData")//获取货位信息
    JSONObject getGoodsAllocationData(@QueryParam("houseid") String houseid,@QueryParam("type") String type,@QueryParam("materialid") String materialid,@QueryParam("code") String code,@QueryParam("momisspecialuse") String momisspecialuse);
    @GET
    @Path("/returnStock")
    JSONObject returnStock(@QueryParam("id") String id);//退库
    @GET
    @Path("/deleteInOrOutBound")
    JSONObject deleteInOrOutBound(@QueryParam("id") String id);//删除单据
    @GET
    @Path("/getOutBoundData")//获取出库物料信息
    JSONObject getOutBoundData(@QueryParam("id") String id);
    @GET
    @Path("/getOutBoundDataApp")//获取出库物料信息
    JSONObject getOutBoundDataApp(@QueryParam("id") String id,@QueryParam("query") String query);
//    @GET
//    @Path("/getStorageFreight")//获取检验编码信息
//    JSONObject getStorageFreight(@QueryParam("momMaterialId") String mommaterialId,@QueryParam("houseId") String houseId);
    @GET
    @Path("/getInCodeData")//获取检验编码信息
    JSONObject getInCodeData(@QueryParam("mommaterialcode") String mommaterialcode,@QueryParam("houseId") String houseId);
    @GET
    @Path("/getOutCodeData")//获取检验编码信息
    JSONObject getOutCodeData(@QueryParam("mommaterialid") String mommaterialid,@QueryParam("houseId") String houseId,@QueryParam("momjobnumber") String momjobnumber,@QueryParam("mompartno") String mompartno);
    @POST
    @Path("/deleteBatData")
    JSONObject deleteBatData(@RequestBody QueryVo queryVo );//删除
    @GET
    @Path("/getJobNumbers")
    JSONObject getJobNumbers();//工号下拉
    @GET
    @Path("/getPartDrawNo")
    JSONObject getPartDrawNo(@QueryParam("jobnumber") String jobnumber);//部件图号下拉
    @GET
    @Path("/getProcessNumber")
    JSONObject getProcessNumber(@QueryParam("jobnumber") String jobnumber);//流程号下拉

    @GET
    @Path("/getCompDrawNo")
    JSONObject getCompDrawNo(@QueryParam("jobnumber") String jobnumber,@QueryParam("processnumber") String processnumber);//零件图号下拉
    //获取入库出库app列表分页数据
    @POST
    @Path("/getInOrOutBoundListApp")
    JSONObject getInOrOutBoundListApp(@RequestBody QueryVo queryVo);
    //获取焊材退库app列表分页数据
    @POST
    @Path("/returnStockDataApp")
    JSONObject returnStockDataApp(@RequestBody QueryVo queryVo);
    @POST
    @Path("/materialSelect")
    JSONObject materialSelect(@RequestBody QueryVo vo);//物料选择
    //焊材退库app退库功能
    @POST
    @Path("/returnStockApp")
    JSONObject returnStockApp(@RequestBody InOrOutBound inOrOutBound);
//    @GET
//    @Path("/getDetail/{id}")
//    JSONObject getDetail(@PathParam("id") String id);//app查看焊材申领详情
    @POST
    @Path("/getBasicData")
    JSONObject getBasicData(@RequestBody QueryVo queryVo);
    @GET
    @Path("/getBasicDataGroup/{querydata}")
    JSONObject getBasicDataGroup(@PathParam("querydata") String queryData);
    //检验单据编号
    @GET
    @Path("/inspectDocumentNo")
    JSONObject inspectDocumentNo(@QueryParam("DocumentNo") String documentNo,@QueryParam("nowDate")String nowDate, @QueryParam("status") String status);
    //检验单据编号
    @GET
    @Path("/deletedData/{type}/{status}/{nowTime}")
    JSONObject deletedData(@PathParam("type") String type,@PathParam("status") String status,@PathParam("nowTime") String nowTime);
    //报废保存
    @POST
    @Path("/saveBFData")
    JSONObject saveBFData(@RequestBody InOrOutBound inOrOutBound);
    //报废查询
    @POST
    @Path("/queryBFData")
    JSONObject queryBFData(@RequestBody BFData bfData);
    //报废审批
    @POST
    @Path("/approvalBFData/{ids}")
    JSONObject approvalBFData(@PathParam("ids") String ids);
    //数据统计新增或修改
    @GET
    @Path("/insertMenuQty/{menuId}/{qty}")
    JSONObject insertMenuQty(@PathParam("menuId") String menuId,@PathParam("qty") String qty);
    //数据统计删除
    @GET
    @Path("/updateMenuQty/{menuId}")
    JSONObject updateMenuQty(@PathParam("menuId") String menuId);
    @GET
    @Path("/selectMenuQty")
    JSONObject selectMenuQty();
    @POST
    @Path("/importMaterialData")
    public JSONObject importMaterialData(MultipartBody file);

    //退库已用完接口
    @GET
    @Path("/updateStatus/{id}")
    JSONObject updateStatus(@PathParam("id") String id);

    /**
     * 查询WPS号
     * @param partDrawNo
     * @param weldSeamType
     * @return
     */
//    @ApiOperation("查询WPS号")
    @GET
    @Path("/queryWpsNumber")
    JSONObject queryWpsNumber(@QueryParam("partDrawNo") String partDrawNo, @QueryParam("weldSeamType") String weldSeamType);

    /**
     * 查询生产商数据
     * @param momInspectionCode
     * @return
     */
//    @ApiOperation("查询生产商数据")
//    @GetMapping("/queryProducerData")
//    @ResponseBody
    @GET
    @Path("/queryProducerData")
    JSONObject queryProducerData(@QueryParam("momInspectionCode") String momInspectionCode);

    /**
     * 根据明细id更新打印人以及打印时间
     */
//    @ApiOperation("根据明细id更新打印人以及打印时间")
//    @GetMapping("/updatePrintPersonAndTime")
//    @ResponseBody
    @GET
    @Path("/updatePrintPersonAndTime")
    JSONObject updatePrintPersonAndTime(@QueryParam("id") String id);

//    @ApiOperation("获取焊材审批app列表数据")
//    @PostMapping("/materialApprovalDataApp")
//    @ResponseBody
    @POST
    @Path("/materialApprovalDataApp")
    JSONObject materialApprovalDataApp(@RequestBody QueryVo queryVo);

//    @ApiOperation("更新焊材审批状态以及审批人")
//    @GetMapping("/updateMaterialApprovalStatus")
//    @ResponseBody
    @GET
    @Path("/updateMaterialApprovalStatus")
    JSONObject updateMaterialApprovalStatus(@QueryParam("id") String id);

//    @ApiOperation("发送焊材申领消息")
//    @GetMapping("/sendMaterialApplyMessage")
//    @ResponseBody
    @GET
    @Path("/sendMaterialApplyMessage")
    JSONObject sendMaterialApplyMessage();


    /**
     * 查询流转卡号以及焊接部位
     */
//    @ApiOperation("查询流转卡号以及焊接部位")
//    @GetMapping("/queryTransferCardAndWeldingPart")
//    @ResponseBody
    @GET
    @Path("/queryTransferCardAndWeldingPart")
    JSONObject queryTransferCardAndWeldingPart(
            @QueryParam(value = "taskId") String taskId,
            @QueryParam(value = "processNo") String processNo,
            @QueryParam(value = "weldingNo") String weldingNo);

    /**
     * 查询检验编号(根据牌号/规格)
     */
//    @ApiOperation("查询检验编号")
//    @GetMapping("/queryInspectionCode")
//    @ResponseBody
    @GET
    @Path("/queryInspectionCode")
    JSONObject queryInspectionCode(
            @QueryParam("grade") String grade,
            @QueryParam("specification") String specification);
    /**
     * 通过WPS号查询关联焊材
     */
//    @ApiOperation("通过WPS号查询关联焊材")
//    @GetMapping("/queryWeldingMaterialByWps")
//    @ResponseBody
    @GET
    @Path("/queryWeldingMaterialByWps")
    JSONObject queryWeldingMaterialByWps(@QueryParam("wpsNumber") String wpsNumber);

//    @ApiOperation("104班组人员接口")
//    @GetMapping("/getTeam104Members")
//    @ResponseBody
    @GET
    @Path("/getTeam104Members")
    JSONObject getTeam104Members();

//    @ApiOperation("通过申领id查询派工单信息104")
//    @GetMapping("/queryDispatchOrderInfoByApplyId")
//    @ResponseBody
    @GET
    @Path("/queryDispatchOrderInfoByApplyId")
    JSONObject queryDispatchOrderInfoByApplyId(@QueryParam("applyId") String applyId);

//    @ApiOperation("根据工号、部件图号查询零件图号数据")
//    @GetMapping("/getCompDrawNoByPartDrawNo")
//    @ResponseBody
    @GET
    @Path("/getCompDrawNoByPartDrawNo")
    JSONObject getCompDrawNoByPartDrawNo(@QueryParam("jobnumber") String jobnumber,@QueryParam("partdrawno") String partdrawno);

//    @ApiOperation("查询当前登录人所属仓库")
//    @GetMapping("/getCurrentUserWarehouse")
//    @ResponseBody
    @GET
    @Path("/getCurrentUserWarehouse")
    JSONObject getCurrentUserWarehouse();

//    @ApiOperation("根据ssbjguid、gxbm查询Wps号")
//    @PostMapping("queryWpsNumberBySsbjguidAndGxbm")
//    @ResponseBody
    @POST
    @Path("/queryWpsNumberBySsbjguidAndGxbm")
    JSONObject queryWpsNumberBySsbjguidAndGxbm(@RequestBody MaterialQuery query);


//    @ApiOperation("根据ssbjguid、gxbm、compDrawNo、wpsNumber查询物料信息")
//    @PostMapping("queryMaterialInfo")
//    @ResponseBody
    @POST
    @Path("/queryMaterialInfo")
    JSONObject queryMaterialInfo(@RequestBody MaterialQuery query);

//    @ApiOperation("查询组合代用数据")
//    @PostMapping("/queryCombinedData")
//    @ResponseBody
    @POST
    @Path("/queryCombinedData")
    JSONObject queryCombinedData(@RequestBody MaterialQuery query);

//    @ApiOperation("保存数据至组合焊材记录表")
//    @PostMapping("/saveCombinedWeldingData")
//    @ResponseBody
    @POST
    @Path("/saveCombinedWeldingData")
    JSONObject saveCombinedWeldingData(@RequestBody MaterialDataDto dto);
}
