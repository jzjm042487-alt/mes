package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomYjyLineManagement;

public interface DgMomYjyLineManagementService extends IService<DgMomYjyLineManagement> {


    void momToScadaLineManagement();

    /**
     * 同步102,103车间产线信息
     */
    void momToScadaLineInfo();
}
