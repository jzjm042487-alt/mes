package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.RouteFlowJK;

public interface WeldingMaterialsBaseDataService extends IService<HancaiBaseInfo> {
    void extractHancaiBaseInfo();
}
