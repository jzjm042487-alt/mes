package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.MaterialQuotaData;
import com.yuejun.dgwebservice.bean.PipeProcessData;

import java.util.List;

/**
 * @Author sym
 * @name MaterialQuotaService
 * @title null.java
 * @Date 2024:04:07 10:55:38
 **/
public interface MaterialQuotaService extends IService<MaterialQuotaData> {

    void syncMaterialQuota(List<MaterialQuotaData> allData);
}
