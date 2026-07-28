package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomSymxtsjsbtz;

public interface DgMomSymxtsjsbtzService extends IService<DgMomSymxtsjsbtz> {

    /**
     * 同步设备台账
     * MOM->SCADA
     */
    void momToScadaSbtz();
}
