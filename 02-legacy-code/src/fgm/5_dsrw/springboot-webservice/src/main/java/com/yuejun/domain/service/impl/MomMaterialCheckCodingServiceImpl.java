package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MomMaterialCheckCoding;
import com.yuejun.dgwebservice.bean.MomOrganization;
import com.yuejun.domain.mapper.MomMaterialCheckCodingMapper;
import com.yuejun.domain.mapper.MomOrganizationMapper;
import com.yuejun.domain.service.MomMaterialCheckCodingService;
import com.yuejun.domain.service.MomOrganizationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 检验编号物料凭证
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomMaterialCheckCodingServiceImpl extends ServiceImpl<MomMaterialCheckCodingMapper, MomMaterialCheckCoding> implements MomMaterialCheckCodingService {







}
