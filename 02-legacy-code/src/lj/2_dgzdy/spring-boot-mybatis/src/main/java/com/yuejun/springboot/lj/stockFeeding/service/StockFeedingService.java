package com.yuejun.springboot.lj.stockFeeding.service;

import com.yuejun.springboot.lj.stockFeeding.entity.Feeding;
import io.swagger.annotations.Api;
import net.minidev.json.JSONObject;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Api(tags = "备料上料")
@Controller
@RequestMapping("/api/dgmompt/dgmomgl/v1.0/StockFeeding")
public interface StockFeedingService {
    @PostMapping("/getStockFeedingMainData")
    @ResponseBody
    JSONObject getStockFeedingMainData(@RequestBody Feeding feeding);//备料上料App首页
    @GetMapping("/getStockFeedingDetailData/{momBundleNo}")
    @ResponseBody
    JSONObject getStockFeedingDetailData(@PathVariable(value = "momBundleNo") String momBundleNo);//备料上料扫捆件码上料
    @PostMapping("/getLengthData")
    @ResponseBody
    JSONObject getLengthData(@RequestBody Feeding feeding);//长度下拉
    @PostMapping("/getMaterialQualityData")
    @ResponseBody
    JSONObject getMaterialQualityData(@RequestBody Feeding feeding);//材质下拉
    @PostMapping("/getSpecificationsData")
    @ResponseBody
    JSONObject getSpecificationsData(@RequestBody Feeding feeding);//规格下拉
    @PostMapping("/saveFeeding")
    @ResponseBody
    JSONObject saveFeeding(@RequestBody Feeding feeding);// 保存上料接口
    @GetMapping("/getProductionLines")
    @ResponseBody
    JSONObject getProductionLines();//获取产线id
}
