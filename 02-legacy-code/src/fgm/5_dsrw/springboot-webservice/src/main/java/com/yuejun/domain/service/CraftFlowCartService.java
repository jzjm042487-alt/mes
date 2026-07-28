package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.CraftFlowCart;

import java.util.List;

public interface CraftFlowCartService extends IService<CraftFlowCart> {

    //同步工艺流程卡
    void syncCraftFlowCart(List<CraftFlowCart> allData);

    List<CraftFlowCart> findRouteFlowJKList(String toString);


}
