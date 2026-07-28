package com.yuejun.springboot.lj.dgmomglljckglslcrk.service;

import cn.hutool.http.body.MultipartBody;
import com.alibaba.fastjson.JSONObject;

import com.yuejun.springboot.lj.dgmomglljckglslcrk.entity.BFData;
import com.yuejun.springboot.lj.dgmomglljckglslcrk.entity.InOrOutBound;
import com.yuejun.springboot.lj.dgmomglljckglslcrk.entity.dto.MaterialDataDto;
import com.yuejun.springboot.lj.dgmomglljckglslcrk.entity.query.MaterialQuery;
import com.yuejun.springboot.lj.dgmomglljckglslcrk.vo.MaterialQueryVo;
import com.yuejun.springboot.lj.dgmomglljckglslcrk.vo.QueryVo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

//@Consumes(MediaType.APPLICATION_JSON)
//@Produces(MediaType.APPLICATION_JSON)
//@Controller
@Api(tags = "焊材二级库")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/inOrOutBound")
public interface InOrOutBoundService {

//    @POST
//    @Path("/getInOrOutBoundList")
        //获取入库出库列表分页数据
    @ApiOperation("获取入库出库列表分页数据")
    @PostMapping("/getInOrOutBoundList")
    @ResponseBody
    JSONObject getInOrOutBoundList(@RequestBody QueryVo queryVo);
//    @GET
//    @Path("/getMaxCode")//获取最大当日编码及当前用户
    @ApiOperation("获取最大当日编码及当前用户")
    @GetMapping("/getMaxCode")
    @ResponseBody
    JSONObject getCodeMessage(@QueryParam("nowDate")String nowdate, @QueryParam("status") String status);
//    @POST
//    @Path("/insertInOrOutBound")//新增
    @ApiOperation("新增")
    @PostMapping("/insertInOrOutBound")
    @ResponseBody
    JSONObject insertInOrOutBound(@RequestBody InOrOutBound inOrOutBound);
//    @GET
//    @Path("/copyInOrOutBound")//复制
    @ApiOperation("复制")
    @GetMapping("/copyInOrOutBound")
    @ResponseBody
    JSONObject copyInOrOutBound(@QueryParam("id") String id);
//    @POST
//    @Path("/updateInOrOutBound")//更新
    @ApiOperation("更新")
    @PostMapping("/updateInOrOutBound")
    @ResponseBody
    JSONObject updateInOrOutBound(@RequestBody InOrOutBound inOrOutBound);
    //红冲
//    @POST
//    @Path("/redFlush")
    @ApiOperation("红冲")
    @PostMapping("/redFlush")
    @ResponseBody
    JSONObject redFlush(@RequestBody InOrOutBound inOrOutBound);
//    @POST
//    @Path("/selectMaterialMangement")//查询物料信息
    @ApiOperation("查询物料信息")
    @PostMapping("/selectMaterialMangement")
    @ResponseBody
    JSONObject selectMaterialMangement(@RequestBody MaterialQueryVo queryVo);
//    @GET
//    @Path("/getInOrOutBoundWarehouse")//查询仓库信息
    @ApiOperation("查询仓库信息")
    @GetMapping("/getInOrOutBoundWarehouse")
    @ResponseBody
    JSONObject getInOrOutBoundWarehouse();
//    @GET
//    @Path("/modifyInOrOutBoundData")//通过id获取入库出库信息
    @ApiOperation("通过id获取入库出库信息")
    @GetMapping("/modifyInOrOutBoundData")
    @ResponseBody
    JSONObject modifyInOrOutBoundData(@QueryParam("id") String id,@QueryParam("type") String type);
//    @GET
//    @Path("/getReservoirAreaData")//获取库区信息
    @ApiOperation("获取库区信息")
    @GetMapping("/getReservoirAreaData")
    @ResponseBody
    JSONObject getReservoirAreaData(@QueryParam("id") String id);
//    @GET
//    @Path("/getGoodsAllocationData")//获取货位信息
    @ApiOperation("获取货位信息")
    @GetMapping("/getGoodsAllocationData")
    @ResponseBody
    JSONObject getGoodsAllocationData(@RequestParam("houseid") String houseid,@RequestParam("type") String type,@RequestParam("materialid") String materialid,@RequestParam("code") String code,@RequestParam("momisspecialuse") String momisspecialuse);
//    @GET
//    @Path("/returnStock")
    @ApiOperation("退库")
    @GetMapping("/returnStock")
    @ResponseBody
    JSONObject returnStock(@QueryParam("id") String id);//退库
//    @GET
//    @Path("/deleteInOrOutBound")
    @ApiOperation("删除单据")
    @GetMapping("/deleteInOrOutBound")
    @ResponseBody
    JSONObject deleteInOrOutBound(@QueryParam("id") String id);//删除单据
//    @GET
//    @Path("/getOutBoundData")//获取出库物料信息
    @ApiOperation("获取出库物料信息")
    @GetMapping("/getOutBoundData")
    @ResponseBody
    JSONObject getOutBoundData(@QueryParam("id") String id);
//    @GET
//    @Path("/getOutBoundDataApp")//获取出库物料信息
    @ApiOperation("获取出库物料信息")
    @GetMapping("/getOutBoundDataApp")
    @ResponseBody
    JSONObject getOutBoundDataApp(@QueryParam("id") String id,@QueryParam("query") String query);
//    @GET
//    @Path("/getStorageFreight")//获取检验编码信息
//    JSONObject getStorageFreight(@QueryParam("momMaterialId") String mommaterialId,@QueryParam("houseId") String houseId);
//    @GET
//    @Path("/getInCodeData")//获取检验编码信息
    @ApiOperation("获取检验编码信息")
    @GetMapping("/getInCodeData")
    @ResponseBody
    JSONObject getInCodeData(@QueryParam("mommaterialcode") String mommaterialcode,@QueryParam("houseId") String houseId);
//    @GET
//    @Path("/getOutCodeData")//获取检验编码信息
    @ApiOperation("获取检验编码信息")
    @GetMapping("/getOutCodeData")
    @ResponseBody
    JSONObject getOutCodeData(@RequestParam("mommaterialid") String mommaterialid,@RequestParam("houseId") String houseId,@RequestParam("momjobnumber") String momjobnumber,@RequestParam("mompartno") String mompartno);
//    @POST
//    @Path("/deleteBatData")
    @ApiOperation("批量删除")
    @PostMapping("/deleteBatData")
    @ResponseBody
    JSONObject deleteBatData(@RequestBody QueryVo queryVo );//删除
//    @GET
//    @Path("/getJobNumbers")
    @ApiOperation("获取工号下拉")
    @GetMapping("/getJobNumbers")
    @ResponseBody
    JSONObject getJobNumbers();//工号下拉
//    @GET
//    @Path("/getPartDrawNo")
    @ApiOperation("获取部件图号下拉")
    @GetMapping("/getPartDrawNo")
    @ResponseBody
    JSONObject getPartDrawNo(@QueryParam("jobnumber") String jobnumber);//部件图号下拉
//    @GET
//    @Path("/getProcessNumber")
    @ApiOperation("获取流程号下拉")
    @GetMapping("/getProcessNumber")
    @ResponseBody
    JSONObject getProcessNumber(@QueryParam("jobnumber") String jobnumber);//流程号下拉

//    @GET
//    @Path("/getCompDrawNo")
    @ApiOperation("获取零件图号下拉")
    @GetMapping("/getCompDrawNo")
    @ResponseBody
    JSONObject getCompDrawNo(@QueryParam("jobnumber") String jobnumber,@QueryParam("processnumber") String processnumber);//零件图号下拉
    //获取入库出库app列表分页数据
//    @POST
//    @Path("/getInOrOutBoundListApp")
    @ApiOperation("获取入库出库app列表分页数据")
    @PostMapping("/getInOrOutBoundListApp")
    @ResponseBody
    JSONObject getInOrOutBoundListApp(@RequestBody QueryVo queryVo);
    //获取焊材退库app列表分页数据
//    @POST
//    @Path("/returnStockDataApp")
    @ApiOperation("获取焊材退库app列表分页数据")
    @PostMapping("/returnStockDataApp")
    @ResponseBody
    JSONObject returnStockDataApp(@RequestBody QueryVo queryVo);
//    @POST
//    @Path("/materialSelect")
    @ApiOperation("物料选择")
    @PostMapping("/materialSelect")
    @ResponseBody
    JSONObject materialSelect(@RequestBody QueryVo vo);//物料选择
    //焊材退库app退库功能
//    @POST
//    @Path("/returnStockApp")
    @ApiOperation("退库app功能")
    @GetMapping("/returnStockApp")
    @ResponseBody
    JSONObject returnStockApp(@RequestBody InOrOutBound inOrOutBound);
//    @GET
//    @Path("/getDetail/{id}")
//    JSONObject getDetail(@PathParam("id") String id);//app查看焊材申领详情
//    @POST
//    @Path("/getBasicData")
    @ApiOperation("获取基础数据")
    @GetMapping("/getDetail/{id}")
    @ResponseBody
    JSONObject getBasicData(@RequestBody QueryVo queryVo);
//    @GET
//    @Path("/getBasicDataGroup/{querydata}")
    @ApiOperation("获取基础数据")
    @GetMapping("/getBasicDataGroup/{querydata}")
    @ResponseBody
    JSONObject getBasicDataGroup(@PathVariable("querydata") String queryData);
    //检验单据编号
//    @GET
//    @Path("/inspectDocumentNo")
    @ApiOperation("检验单据编号")
    @GetMapping("/inspectDocumentNo")
    @ResponseBody
    JSONObject inspectDocumentNo(@QueryParam("DocumentNo") String documentNo,@QueryParam("nowDate")String nowDate, @QueryParam("status") String status);
    //检验单据编号
//    @GET
//    @Path("/deletedData/{type}/{status}/{nowTime}")
    @ApiOperation("删除数据")
    @GetMapping("/deletedData/{type}/{status}/{nowTime}")
    @ResponseBody
    JSONObject deletedData(@PathVariable("type") String type,@PathVariable("status") String status,@PathVariable("nowTime") String nowTime);
    //报废保存
//    @POST
//    @Path("/saveBFData")
    @ApiOperation("报废保存")
    @PostMapping("/saveBFData")
    @ResponseBody
    JSONObject saveBFData(@RequestBody InOrOutBound inOrOutBound);
    //报废查询
//    @POST
//    @Path("/queryBFData")
    @ApiOperation("报废查询")
    @PostMapping("/queryBFData")
    @ResponseBody
    JSONObject queryBFData(@RequestBody BFData bfData);
    //报废审批
//    @POST
//    @Path("/approvalBFData/{ids}")
    @ApiOperation("报废审批")
    @PostMapping("/approvalBFData")
    @ResponseBody
    JSONObject approvalBFData(@PathVariable("ids") String ids);
    //数据统计新增或修改
//    @GET
//    @Path("/insertMenuQty/{menuId}/{qty}")
    @ApiOperation("数据统计新增或修改")
    @GetMapping("/insertMenuQty")
    @ResponseBody
    JSONObject insertMenuQty(@PathVariable("menuId") String menuId,@PathVariable("qty") String qty);
    //数据统计删除
//    @GET
//    @Path("/updateMenuQty/{menuId}")
    @ApiOperation("数据统计删除")
    @GetMapping("/updateMenuQty")
    @ResponseBody
    JSONObject updateMenuQty(@PathVariable("menuId") String menuId);
//    @GET
//    @Path("/selectMenuQty")
    @ApiOperation("数据统计")
    @GetMapping("/selectMenuQty")
    @ResponseBody
    JSONObject selectMenuQty();
    @POST
    @Path("/importMaterialData")
    public JSONObject importMaterialData(MultipartBody file);

    //退库已用完接口
//    @GET
//    @Path("/updateStatus/{id}")
    @ApiOperation("退库已用完接口")
    @GetMapping("/updateStatus")
    @ResponseBody
    JSONObject updateStatus(@PathVariable("id") String id);

    /**
     * 查询WPS号
     * @param partDrawNo
     * @param weldSeamType
     * @return
     */
    @ApiOperation("查询WPS号")
    @GetMapping("/queryWpsNumber")
    @ResponseBody
    JSONObject queryWpsNumber(@RequestParam("partDrawNo") String partDrawNo,@RequestParam("weldSeamType") String weldSeamType);

    /**
     * 查询生产商数据
     * @param momInspectionCode
     * @return
     */
    @ApiOperation("查询生产商数据")
    @GetMapping("/queryProducerData")
    @ResponseBody
    JSONObject queryProducerData(@RequestParam("momInspectionCode") String momInspectionCode);

    /**
     * 根据明细id更新打印人以及打印时间
     */
    @ApiOperation("根据明细id更新打印人以及打印时间")
    @GetMapping("/updatePrintPersonAndTime")
    @ResponseBody
    JSONObject updatePrintPersonAndTime(@RequestParam("id") String id);


    @ApiOperation("获取焊材审批app列表数据")
    @PostMapping("/materialApprovalDataApp")
    @ResponseBody
    JSONObject materialApprovalDataApp(@RequestBody QueryVo queryVo);

    @ApiOperation("更新焊材审批状态以及审批人")
    @GetMapping("/updateMaterialApprovalStatus")
    @ResponseBody
    JSONObject updateMaterialApprovalStatus(@RequestParam("id") String id);

    @ApiOperation("发送焊材申领消息")
    @GetMapping("/sendMaterialApplyMessage")
    @ResponseBody
    JSONObject sendMaterialApplyMessage();


    /**
     * 查询流转卡号以及焊接部位
     */
    @ApiOperation("查询流转卡号以及焊接部位")
    @GetMapping("/queryTransferCardAndWeldingPart")
    @ResponseBody
    JSONObject queryTransferCardAndWeldingPart(
            @RequestParam("taskId") String taskId,
            @RequestParam(value = "processNo",required = false) String processNo,
            @RequestParam(value = "weldingNo",required = false) String weldingNo);

    /**
     * 查询检验编号(根据牌号/规格)
     */
    @ApiOperation("查询检验编号")
    @GetMapping("/queryInspectionCode")
    @ResponseBody
    JSONObject queryInspectionCode(
            @RequestParam("grade") String grade,
            @RequestParam("specification") String specification);

    /**
     * 通过WPS号查询关联焊材
     */
    @ApiOperation("通过WPS号查询关联焊材")
    @GetMapping("/queryWeldingMaterialByWps")
    @ResponseBody
    JSONObject queryWeldingMaterialByWps(@RequestParam("wpsNumber") String wpsNumber);

    @ApiOperation("104班组人员接口")
    @GetMapping("/getTeam104Members")
    @ResponseBody
    JSONObject getTeam104Members();

    @ApiOperation("通过申领id查询派工单信息104")
    @GetMapping("/queryDispatchOrderInfoByApplyId")
    @ResponseBody
    JSONObject queryDispatchOrderInfoByApplyId(@RequestParam("applyId") String applyId);

    @ApiOperation("根据工号、部件图号查询零件图号数据201")
    @GetMapping("/getCompDrawNoByPartDrawNo")
    @ResponseBody
    JSONObject getCompDrawNoByPartDrawNo(@RequestParam("jobnumber") String jobnumber,@RequestParam("partdrawno") String partdrawno);

    @ApiOperation("查询当前登录人所属仓库")
    @GetMapping("/getCurrentUserWarehouse")
    @ResponseBody
    JSONObject getCurrentUserWarehouse();

    @ApiOperation("根据ssbjguid、gxbm查询Wps号")
    @PostMapping("/queryWpsNumberBySsbjguidAndGxbm")
    @ResponseBody
    JSONObject queryWpsNumberBySsbjguidAndGxbm(@RequestBody MaterialQuery query);

    @ApiOperation("根据ssbjguid、gxbm、compDrawNo、wpsNumber查询物料信息")
    @PostMapping("/queryMaterialInfo")
    @ResponseBody
    JSONObject queryMaterialInfo(@RequestBody MaterialQuery query);

    @ApiOperation("查询组合代用数据")
    @PostMapping("/queryCombinedData")
    @ResponseBody
    JSONObject queryCombinedData(@RequestBody MaterialQuery query);

    @ApiOperation("保存数据至组合焊材记录表")
    @PostMapping("/saveCombinedWeldingData")
    @ResponseBody
    JSONObject saveCombinedWeldingData(@RequestBody MaterialDataDto dto);
}
