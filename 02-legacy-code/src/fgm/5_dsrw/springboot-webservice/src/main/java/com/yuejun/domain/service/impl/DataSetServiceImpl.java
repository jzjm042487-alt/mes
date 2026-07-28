package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.CraftFlowCart;
import com.yuejun.dgwebservice.bean.DataSet;
import com.yuejun.domain.mapper.CraftFlowCartMapper;
import com.yuejun.domain.mapper.DataSetMapper;
import com.yuejun.domain.service.CraftFlowCartService;
import com.yuejun.domain.service.DataSetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

/**
 * @author fgm
 * @create 2023-01-11 9:44
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DataSetServiceImpl extends ServiceImpl<DataSetMapper, DataSet> implements DataSetService {

    @Autowired
    private DataSetMapper dataSetMapper;

    @Override
    public void saveDataSetInfo(DataSet dataSet) {
        Map<String,Object> selectMap = new HashMap<>();
        selectMap.put("PARTDRAWNUM",dataSet.getPARTDRAWNUM());
        selectMap.put("NODNAME",dataSet.getNODNAME());
        List<DataSet> dataSets = dataSetMapper.selectByMap(selectMap);
        if(dataSets!=null && dataSets.size() > 0){
            System.out.println("资料齐套状态已存在!!!,本次不做处理");
        }else{
            dataSet.setCOMPID("381397592183144448");
            dataSet.setSTATUS(0);
            dataSet.setCREATETIME(new Date());
            dataSet.setCREATEUSER("admin");
            dataSet.setDATA_SET_ID(UUID.randomUUID().toString());
            dataSetMapper.insert(dataSet);
        }
    }
}
