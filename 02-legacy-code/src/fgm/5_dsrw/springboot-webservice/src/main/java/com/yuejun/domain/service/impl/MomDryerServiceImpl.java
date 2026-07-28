package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomptEjkglLjhjwh;
import com.yuejun.dgwebservice.bean.DgMomtejkglljhpgzwh;
import com.yuejun.domain.mapper.DgMomLjhjwhMapper;
import com.yuejun.domain.mapper.DgMomLjhpgzwhMapper;
import com.yuejun.domain.service.MomDryerService;
import com.yuejun.domain.service.MomHongbeiRuleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author 李江
 * @date 2023-6-16
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomDryerServiceImpl extends ServiceImpl<DgMomLjhjwhMapper, DgMomptEjkglLjhjwh> implements MomDryerService {

}
