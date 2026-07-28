package com.yuejun.plm.sym.service;

import com.alibaba.fastjson2.JSONObject;
import com.yuejun.util.Result;

/**
 * @Author sym
 * @name INPLMService
 * @title INPLMService.java
 * @Date 2024:08:12 16:01:51
 **/
public interface INPLMService{

    Result synchronizationMaterialSummary(JSONObject jsonObject);

    Result synchronizationWeldingMaterialSummary(JSONObject jsonObject);

    Result synchronizationPipeTechnologyInfo(JSONObject jsonObject);
}
