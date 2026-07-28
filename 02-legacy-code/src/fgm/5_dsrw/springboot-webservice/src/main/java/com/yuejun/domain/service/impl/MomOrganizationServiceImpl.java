package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MomOrganization;
import com.yuejun.domain.mapper.MomOrganizationMapper;
import com.yuejun.domain.service.MomOrganizationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2023-01-11 11:21
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomOrganizationServiceImpl extends ServiceImpl<MomOrganizationMapper, MomOrganization> implements MomOrganizationService {


}
