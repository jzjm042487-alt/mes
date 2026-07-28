package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MaterialQuotaData;
import com.yuejun.dgwebservice.bean.PipeProcessData;
import com.yuejun.domain.mapper.MaterialQuotaMapper;
import com.yuejun.domain.mapper.PipeProcessDataMapper;
import com.yuejun.domain.service.MaterialQuotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * @Author sym
 * @name MaterialQuotaServiceImpl
 * @title null.java
 * @Date 2024:04:07 10:56:04
 **/
@Transactional(rollbackFor = Exception.class)
@Service
public class MaterialQuotaServiceImpl extends ServiceImpl<MaterialQuotaMapper, MaterialQuotaData> implements MaterialQuotaService {

    @Autowired
    private MaterialQuotaMapper materialQuotaMapper;

    @Override
    public void syncMaterialQuota(List<MaterialQuotaData> allData) {
        List<MaterialQuotaData> materialQuotaDataList = new ArrayList<>();
        for (MaterialQuotaData materialQuotaData : allData) {
            materialQuotaData.setID(UUID.randomUUID().toString());
            Map<String, Object> column_map = new HashMap<>();
            String ssbjguid = materialQuotaData.getSSBJGUID();
            column_map.put("SSBJGUID",ssbjguid);
            List<MaterialQuotaData> pipeProcessData = materialQuotaMapper.selectByMap(column_map);
            if (pipeProcessData != null && pipeProcessData.size() > 0) {
                System.out.println(ssbjguid + "：材料定额数据已同步!");
            } else {
                materialQuotaDataList.add(materialQuotaData);
            }
        }
        if(materialQuotaDataList.size()>0){
            saveBatch(materialQuotaDataList);


        }
    }
}
