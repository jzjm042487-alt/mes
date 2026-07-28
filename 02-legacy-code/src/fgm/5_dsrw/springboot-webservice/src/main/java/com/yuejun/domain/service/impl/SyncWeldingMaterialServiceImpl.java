package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.WeldingMaterialList;
import com.yuejun.domain.mapper.SyncWeldingMaterialMapper;
import com.yuejun.domain.service.SyncWeldingMaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Transactional(rollbackFor = Exception.class)
@Service
public class SyncWeldingMaterialServiceImpl extends ServiceImpl<SyncWeldingMaterialMapper, WeldingMaterialList> implements SyncWeldingMaterialService {

    @Autowired
    private SyncWeldingMaterialMapper syncWeldingMaterialMapper;

    //同步焊缝焊材信息;
    @Override
    public void syncWeldingMaterial(List<WeldingMaterialList> allData) {
        //判断该焊缝焊材信息是否同步过，如果同步过，则不做处理；
        String ssbjguid = allData.get(0).getSSBJGUID();
        Map<String,Object> column_map = new HashMap<>();
        column_map.put("SSBJGUID",ssbjguid);
        column_map.put("STATUS",0);
        //根据ssbjguid查询数据是否存在;
        List<WeldingMaterialList> weldingMaterialLists =syncWeldingMaterialMapper.selectByMap(column_map);
        if(weldingMaterialLists != null && weldingMaterialLists.size() > 0){
            System.out.println(ssbjguid+":部件的焊缝焊材信息已同步!");
        }else{
            //批量保存
            saveBatch(allData);
        }
    }
}
