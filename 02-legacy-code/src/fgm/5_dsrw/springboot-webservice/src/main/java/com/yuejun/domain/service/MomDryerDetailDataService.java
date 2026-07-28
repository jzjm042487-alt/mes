package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.MomDryer;
import com.yuejun.dgwebservice.bean.MomDryerDetail;

public interface MomDryerDetailDataService extends IService<MomDryerDetail> {
    void extractMomDryerDetail();
}
