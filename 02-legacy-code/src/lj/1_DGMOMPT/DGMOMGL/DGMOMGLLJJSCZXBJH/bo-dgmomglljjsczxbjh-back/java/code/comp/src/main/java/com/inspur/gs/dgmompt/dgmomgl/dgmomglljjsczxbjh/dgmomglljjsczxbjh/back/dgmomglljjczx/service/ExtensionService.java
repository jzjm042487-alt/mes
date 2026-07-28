package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.service;

import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.MaterialPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo.*;
import org.springframework.web.bind.annotation.RequestBody;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface ExtensionService {
    @GET
    @Path("/getProductionLineData103")
    JSONObject getProductionLineData103();

    @GET
    @Path("/getProductionLineData102")
    JSONObject getProductionLineData102();

    @GET
    @Path("/getPartSelectionData103/{date}")
    JSONObject getPartSelectionData103(@PathParam(value = "date") String date);

    @GET
    @Path("/getPartSelectionData102")
    JSONObject getPartSelectionData102();

    @GET
    @Path("/getYearMonthData103")
    JSONObject getYearMonthData103();

    @GET
    @Path("/getYearMonthData102")
    JSONObject getYearMonthData102();

    @GET
    @Path("/getComponentSelectionData103/{id}/{type}")
    JSONObject getComponentSelectionData103(@PathParam(value = "type") String type, @PathParam(value = "id") String id);

    @GET
    @Path("/getComponentSelectionData102/{id}/{type}")
    JSONObject getComponentSelectionData102(@PathParam(value = "type") String type, @PathParam(value = "id") String id);

    //    @POST
//    @Path("/saveSelectionData")
//    JSONObject saveSelectionData102(@RequestBody SaveVo saveVo);
    @POST
    @Path("/saveSelectionData103")
    JSONObject saveSelectionData103(@RequestBody SaveVo saveVo);

    @POST
    @Path("/selectExtensionData103")
    JSONObject selectExtensionData103(@RequestBody ExtensionDataVo extensionDataVo);

    @POST
    @Path("/selectExtensionData102")
    JSONObject selectExtensionData102(@RequestBody ExtensionDataVo extensionDataVo);

    @GET
    @Path("/modifyExtensionData103/{id}")
    JSONObject modifyExtensionData103(@PathParam(value = "id") String id);

    @GET
    @Path("/userData/{name}")
    JSONObject userData(@PathParam(value = "name") String username);

    @GET
    @Path("/teamData102")
    JSONObject teamData102();

    @GET
    @Path("/teamData")
    JSONObject teamData();

    @GET
    @Path("/line102")
    JSONObject line102();

    @GET
    @Path("/withdraw/{id}")
    JSONObject withdraw102(@PathParam(value = "id") String id);

    @GET
    @Path("/withdrawProducing102/{id}")
    JSONObject withdrawProducing102(@PathParam(value = "id") String id);

    @GET
    @Path("/check/{id}/{status}")
    JSONObject check102(@PathParam(value = "id") String id, @PathParam(value = "status") String status);

    @GET
    @Path("/classData")
    JSONObject classData();

    @POST
    @Path("/issued")
    JSONObject issued(@RequestBody String[] ids);

    @GET
    @Path("/commonSectionData/{pid}")
    JSONObject commonSectionData(@PathParam("pid") String pid);

    @POST
    @Path("/sectionMaterialPreparationData103")
    JSONObject sectionMaterialPreparationData103(@RequestBody MaterialPlan plan);

    @POST
    @Path("/getXBKQtyData")
    JSONObject getXBKQtyData(@RequestBody SaveVo saveVo);

    /**
     * 查询库存
     *
     * @param spellingId
     * @return
     */
//    @GetMapping("/selectTubeQty/{spellingId}")
//    @ResponseBody
    @GET
    @Path("/selectTubeQty/{spellingId}")
    JSONObject selectTubeQty(@PathParam(value = "spellingId") String spellingId);

    //    @ApiOperation("集控撤回")
//    @PostMapping("/withdrawJK")//集控撤回
//    @ResponseBody
    @POST
    @Path("/withdrawJK/{status}")
    JSONObject withdrawJK(@RequestBody JSONObject jsonObject,@PathParam("status") String status);


//    @PostMapping("/saveSelectionData103ByCh")
//    @ResponseBody
    @POST
    @Path("/saveSelectionData103ByCh")
    JSONObject saveSelectionData103ByCh(@RequestBody ChangeLineDataVo changeLineDataVo);

    //接长齐套接口
//    @PostMapping("/kitting")
//    @ResponseBody
    @POST
    @Path("/kitting")
    JSONObject kitting(@RequestBody ExtensionKittingVo vo);
    //查询工号或部件号
//    @PostMapping("/getProductionOrderData")
//    @ResponseBody
    @POST
    @Path("/getProductionOrderData")
    JSONObject getProductionOrderData(@RequestBody ExtensionKittingVo vo);

    //巡检报表
//    @PostMapping("/inspectionReport")
//    @ResponseBody
    @POST
    @Path("/inspectionReport")
    JSONObject inspectionReport(@RequestBody InspectionReportVo vo);
    //工序搜索
//    @PostMapping("/getProcessData")
//    @ResponseBody
    @POST
    @Path("/getProcessData")
    JSONObject getProcessData(@RequestBody InspectionReportVo vo);
}
