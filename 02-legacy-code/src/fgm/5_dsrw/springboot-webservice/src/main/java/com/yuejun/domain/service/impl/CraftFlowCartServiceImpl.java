package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.CraftFlowCart;
import com.yuejun.domain.mapper.CraftFlowCartMapper;
import com.yuejun.domain.service.CraftFlowCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Transactional(rollbackFor = Exception.class)
@Service
public class CraftFlowCartServiceImpl extends ServiceImpl<CraftFlowCartMapper, CraftFlowCart> implements CraftFlowCartService {


    @Autowired
    private CraftFlowCartMapper craftFlowCartMapper;


    /**
     * 同步工艺流程卡
     * 不接收重复数据，但是升版数据接收；
     * @param allData
     */
    @Override
    public void syncCraftFlowCart(List<CraftFlowCart> allData) {
        List<CraftFlowCart> craftFlowCartList = new ArrayList<>();
        //判断零件的工艺流程卡是否存在
        for (CraftFlowCart craftflowcart : allData) {
            String ssbjguid = craftflowcart.getSSBJGUID();
            String ssljguid = craftflowcart.getSSLJGUID();
            String capprevision = craftflowcart.getCAPPREVISION();
            Map<String, Object> column_map = new HashMap<>();
            column_map.put("SSBJGUID", ssbjguid);
            column_map.put("SSLJGUID", ssljguid);
            column_map.put("CAPPREVISION", capprevision);
            column_map.put("IS_DELETE",0);
            List<CraftFlowCart> craftFlowCarts = craftFlowCartMapper.selectByMap(column_map);
            if (craftFlowCarts != null && craftFlowCarts.size() > 0) {
                System.out.println(ssbjguid + "/" + ssljguid + "部件下零件的工艺流程卡信息已同步!");
            } else {
                craftFlowCartList.add(craftflowcart);
            }
        }
        if(craftFlowCartList.size()>0){
            //工艺流程卡批量保存;
            saveBatch(craftFlowCartList);
        }
    }

    @Override
    public List<CraftFlowCart> findRouteFlowJKList(String toString) {
        return craftFlowCartMapper.findRouteFlowJKList(toString);
    }
}
