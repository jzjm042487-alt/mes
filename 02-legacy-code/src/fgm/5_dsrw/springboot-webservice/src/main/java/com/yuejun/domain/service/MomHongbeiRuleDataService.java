package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.MomHongbeiRule;

public interface MomHongbeiRuleDataService extends IService<MomHongbeiRule> {
    void extractHongbeiRule();
}
