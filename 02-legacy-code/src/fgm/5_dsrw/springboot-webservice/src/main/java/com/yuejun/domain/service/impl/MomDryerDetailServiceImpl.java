package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomptEjkglLjhjwh;
import com.yuejun.dgwebservice.bean.DgMompthjmx;
import com.yuejun.domain.mapper.DgMomLjhjmxMapper;
import com.yuejun.domain.mapper.DgMomLjhjwhMapper;
import com.yuejun.domain.service.MomDryerDetailService;
import com.yuejun.domain.service.MomDryerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author 李江
 * @date 2023-6-16
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomDryerDetailServiceImpl extends ServiceImpl<DgMomLjhjmxMapper, DgMompthjmx> implements MomDryerDetailService {

}
