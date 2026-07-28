package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.MomDryer;
import com.yuejun.dgwebservice.bean.MomHongbeiRule;

public interface MomDryerDataService extends IService<MomDryer> {
    void extractMomDryer();
}
