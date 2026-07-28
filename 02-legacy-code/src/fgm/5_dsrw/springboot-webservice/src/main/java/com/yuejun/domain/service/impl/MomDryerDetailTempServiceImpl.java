package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MomDryerDetailTemp;
import com.yuejun.dgwebservice.bean.MomDryerTemp;
import com.yuejun.domain.mapper.DgMomDryerDetailTempMapper;
import com.yuejun.domain.mapper.DgMomDryerTempMapper;
import com.yuejun.domain.service.MomDryerDetailTempService;
import com.yuejun.domain.service.MomDryerTempService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author 李江
 * @date 2023-6-19
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomDryerDetailTempServiceImpl extends ServiceImpl<DgMomDryerDetailTempMapper, MomDryerDetailTemp> implements MomDryerDetailTempService {

}
