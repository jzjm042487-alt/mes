package com.yuejun.springboot.lj.service;

import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.lj.entity.MaterialPlan;
import com.yuejun.springboot.lj.vo.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Api(tags = "接长计划")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/ExtensionPlan")
public interface ExtensionPlanService {
    @GetMapping("/getProductionLineData103")
    @ResponseBody
    JSONObject getProductionLineData103();
    @GetMapping("/getProductionLineData102")
    @ResponseBody
    JSONObject getProductionLineData102();
    @GetMapping("/getPartSelectionData103/{date}")
    @ResponseBody
    JSONObject getPartSelectionData103(@PathVariable(value = "date") String date);
    @GetMapping("/getPartSelectionData102")
    @ResponseBody
    JSONObject getPartSelectionData102();
    @GetMapping("/getYearMonthData103")
    @ResponseBody
    JSONObject getYearMonthData103();
    @GetMapping("/getYearMonthData102")
    @ResponseBody
    JSONObject getYearMonthData102();
    @GetMapping("/getComponentSelectionData103/{id}/{type}")
    @ResponseBody
    JSONObject getComponentSelectionData103(@PathVariable(value ="type") String type,@PathVariable(value = "id") String id);
    @GetMapping("/getComponentSelectionData102/{id}/{type}")
    @ResponseBody
    JSONObject getComponentSelectionData102(@PathVariable(value ="type") String type,@PathVariable(value = "id") String id);
//    @PostMapping("/saveSelectionData")
//    @ResponseBody
//    JSONObject saveSelectionData102(@RequestBody SaveVo saveVo);
    @PostMapping("/saveSelectionData103")
    @ResponseBody
    JSONObject saveSelectionData103(@RequestBody SaveVo saveVo);
    @PostMapping("/selectExtensionData103")
    @ResponseBody
    JSONObject selectExtensionData103(@RequestBody ExtensionDataVo extensionDataVo);
    @PostMapping("/selectExtensionData102")
    @ResponseBody
    JSONObject selectExtensionData102(@RequestBody ExtensionDataVo extensionDataVo);
    @GetMapping("/modifyExtensionData103/{id}")
    @ResponseBody
    JSONObject modifyExtensionData103(@PathVariable(value = "id") String id);
    @GetMapping("/teamData")
    @ResponseBody
    JSONObject teamData();
    @GetMapping("/userData/{name}")
    @ResponseBody
    JSONObject userData(@PathVariable(value = "username") String username);
    @GetMapping("/teamData102")
    @ResponseBody
    JSONObject teamData102();
    @GetMapping("/line102")
    @ResponseBody
    JSONObject line102();
    @GetMapping("/withdraw/{id}")
    @ResponseBody
    JSONObject withdraw102(@PathVariable(value = "id") String id);
    @GetMapping("/withdrawProducing102/{id}")
    @ResponseBody
    JSONObject withdrawProducing102(@PathVariable(value = "id") String id);
    @GetMapping("/check/{id}/{status}")
    @ResponseBody
    JSONObject check102(@PathVariable(value = "id") String id,@PathVariable("status") String status);
    @GetMapping("/classData")
    @ResponseBody
    JSONObject classData();
    @PostMapping("/issued")
    @ResponseBody
    JSONObject issued(@RequestBody String[] ids);
    @ApiOperation("公用排产")
    @GetMapping("/commonSectionData/{pid}")
    @ResponseBody
    JSONObject commonSectionData(@PathVariable("pid") String pid);
    @ApiOperation("物料需求")
    @PostMapping ("/sectionMaterialPreparationData103")
    @ResponseBody
    JSONObject sectionMaterialPreparationData103(@RequestBody MaterialPlan plan);
    @PostMapping("/getXBKQtyData")
    @ResponseBody
    JSONObject getXBKQtyData(@RequestBody SaveVo saveVo);

    /**
     * 查询立库库存
     * @param vo
     * @return
     */
//    @PostMapping("/queryQty")
//    @ResponseBody
//    JSONObject queryQty(@RequestBody SpellingDataVo vo);
    /**
     * 查询拼法明细数据
     * @param spellingId
     * @return
     */
    @GetMapping("/selectTubeQty/{spellingId}")
    @ResponseBody
    JSONObject selectTubeQty(@PathVariable(value = "spellingId") String spellingId);

    @ApiOperation("集控撤回")
    @PostMapping("/withdrawJK/{status}")//集控撤回
    @ResponseBody
    JSONObject withdrawJK(@RequestBody JSONObject jsonObject,@PathVariable("status")String status);

    @PostMapping("/saveSelectionData103ByCh")
    @ResponseBody
    JSONObject saveSelectionData103ByCh(@RequestBody ChangeLineDataVo changeLineDataVo);
//    /**
//     * 换线
//     * @param planId
//     * @return
//     */
//    @GetMapping("/changeover/{planId}")
//    @ResponseBody
//    JSONObject changeover(@PathVariable(value = "planId") String planId);

    //接长齐套接口
    @PostMapping("/kitting")
    @ResponseBody
    JSONObject kitting(@RequestBody ExtensionKittingVo vo);
    //查询工号或部件号
    @PostMapping("/getProductionOrderData")
    @ResponseBody
    JSONObject getProductionOrderData(@RequestBody ExtensionKittingVo vo);
    //巡检报表
    @PostMapping("/inspectionReport")
    @ResponseBody
    JSONObject inspectionReport(@RequestBody InspectionReportVo vo);
    //工序搜索
    @PostMapping("/getProcessData")
    @ResponseBody
    JSONObject getProcessData(@RequestBody InspectionReportVo vo);

//    @ApiOperation("物料需求临改")
//    @PostMapping("/sectionMaterialPreparationData103ByCh")
//    @ResponseBody
//    JSONObject sectionMaterialPreparationData103ByCh(@RequestBody MaterialPlan plan);

}
