package com.yuejun.domain.service;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.WarehouseAcquisition;
import org.dom4j.DocumentException;

import java.text.ParseException;

/**
 * 领料出库
 */
public interface WarehouseAcquisitionService extends IService<WarehouseAcquisition> {


    void syncAcquisitionOfWarehouseInfo(String requestParam) throws DocumentException;

    void syncAcquisitionOfWarehouseInfo111(JSONObject jsonObject) throws ParseException;
}
