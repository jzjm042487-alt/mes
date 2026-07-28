package com.yuejun.domain.service.impl;

import com.alibaba.druid.VERSION;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.CraftDocumentList;
import com.yuejun.domain.mapper.CraftDocumentListMapper;
import com.yuejun.domain.service.CraftDocumentListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Transactional(rollbackFor = Exception.class)
@Service
public class CraftDocumentListServiceImpl extends ServiceImpl<CraftDocumentListMapper, CraftDocumentList> implements CraftDocumentListService {

    @Autowired
    private CraftDocumentListMapper craftDocumentListMapper;


    /**
     * 工艺文件汇总同步
     * 不接收重复数据，但是升版数据接收；
     */
    @Override
    public void syncCraftDocumentList(List<CraftDocumentList> allData) {
        //判断数据是否重复;
        String ssbjguid = allData.get(0).getSSBJGUID();
        String bb = allData.get(0).getBB();
        Map<String, Object> column_map = new HashMap<>();
        column_map.put("SSBJGUID", ssbjguid);
        column_map.put("VERSION", bb);
        List<CraftDocumentList> craftDocumentLists = craftDocumentListMapper.selectByMap(column_map);
        if(craftDocumentLists!=null && craftDocumentLists.size()>0){
            System.out.println(ssbjguid+":工艺文件汇总已同步");
        }else{
            //批量保存
            saveBatch(allData);
        }
    }
}
