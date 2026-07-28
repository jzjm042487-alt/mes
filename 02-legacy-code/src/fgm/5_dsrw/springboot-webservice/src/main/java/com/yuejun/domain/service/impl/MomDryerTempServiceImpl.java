package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MomDryerTemp;
import com.yuejun.dgwebservice.bean.MomHongbeiRuleTemp;
import com.yuejun.domain.mapper.DgMomDryerTempMapper;
import com.yuejun.domain.mapper.MomHongbeiRuleTempMapper;
import com.yuejun.domain.service.MomDryerTempService;
import com.yuejun.domain.service.MomHongbeiRuleTempService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author 李江
 * @date 2023-6-19
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomDryerTempServiceImpl extends ServiceImpl<DgMomDryerTempMapper, MomDryerTemp> implements MomDryerTempService {

}
