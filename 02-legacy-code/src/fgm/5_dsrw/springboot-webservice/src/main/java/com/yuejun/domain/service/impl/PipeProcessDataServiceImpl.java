package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.CraftFlowCart;
import com.yuejun.dgwebservice.bean.PipeProcessData;
import com.yuejun.domain.mapper.PipeProcessDataMapper;
import com.yuejun.domain.service.PipeProcessDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class PipeProcessDataServiceImpl extends ServiceImpl<PipeProcessDataMapper, PipeProcessData> implements PipeProcessDataService {


    @Autowired
    private PipeProcessDataMapper pipeProcessDataMapper;



    @Override
    public void syncPipeCraftData(List<PipeProcessData> allData) {

        List<PipeProcessData> pipeProcessDataList = new ArrayList<>();
        //判断管子工艺数据是否存在
        for (PipeProcessData pipeprocessdata : allData) {

            pipeprocessdata.setID(UUID.randomUUID().toString());
            pipeprocessdata.setCREATEDATE(new Date());
            pipeprocessdata.setCREATEID("CAPP");


            String ssbjguid = pipeprocessdata.getSSBJGUID();
            String capprevision = pipeprocessdata.getCAPPREVISION();
            Map<String, Object> column_map = new HashMap<>();
            column_map.put("SSBJGUID", ssbjguid);
            column_map.put("CAPPREVISION", capprevision);
            column_map.put("ISDELETE",0);
            List<PipeProcessData> pipeProcessData = pipeProcessDataMapper.selectByMap(column_map);
            if (pipeProcessData != null && pipeProcessData.size() > 0) {
                System.out.println(ssbjguid + "：部件下管子工艺数据已同步!");
            } else {
                pipeProcessDataList.add(pipeprocessdata);
            }
        }
        if(pipeProcessDataList.size()>0){
            //管子工艺数据批量保存;
            saveBatch(pipeProcessDataList);
        }

    }
}
