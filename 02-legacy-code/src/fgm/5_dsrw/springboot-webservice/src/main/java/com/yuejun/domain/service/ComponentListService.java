package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.ComponentList;

import java.util.List;

public interface ComponentListService extends IService<ComponentList> {

    //零件清单同步
    void syncComponentList(List<ComponentList> allData);

    void PLMtoGenerateLjqd(String cj, String drawing);

    int handleHistoryRouteLine();
}
