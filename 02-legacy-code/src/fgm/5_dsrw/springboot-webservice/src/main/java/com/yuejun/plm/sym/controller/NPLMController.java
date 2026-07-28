package com.yuejun.plm.sym.controller;

import com.alibaba.fastjson2.JSONObject;
import com.yuejun.plm.sym.service.INPLMService;
import com.yuejun.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author sym
 * @name NPLMController
 * @title null.java
 * @Date 2024:08:12 16:00:41
 **/
@RestController
@RequestMapping("/esbService/esbDgHttpApi")
public class NPLMController {

    @Autowired
    private INPLMService inplmService;

    /**
     * 材料汇总同步
     */
    @PostMapping(value = "/synchronizationMaterialSummary")
    public Result synchronizationMaterialSummary(@RequestBody JSONObject jsonObject) {
        if (jsonObject == null) {
            return Result.error("请求参数不能为空");
        }
        try {
            return inplmService.synchronizationMaterialSummary(jsonObject);
        } catch (Exception e) {
            return Result.error(e.getLocalizedMessage());
        }
    }

    /**
     * 焊材汇总同步
     */
    @PostMapping(value = "/synchronizationWeldingMaterialSummary")
    public Result synchronizationWeldingMaterialSummary(@RequestBody JSONObject jsonObject) {
        if (jsonObject == null) {
            return Result.error("请求参数不能为空");
        }
        try {
            return inplmService.synchronizationWeldingMaterialSummary(jsonObject);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    /**
     * 管子工艺同步
     */
    @PostMapping(value = "/synchronizationPipeTechnologyInfo")
    public Result synchronizationPipeTechnologyInfo(@RequestBody JSONObject jsonObject) {
        if (jsonObject == null) {
            return Result.error("请求参数不能为空");
        }
        try {
            return inplmService.synchronizationPipeTechnologyInfo(jsonObject);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }


}
