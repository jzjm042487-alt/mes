package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MomPersonalInformation;
import com.yuejun.domain.mapper.MomPersonalInformationMapper;
import com.yuejun.domain.service.MomPersonalInformationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2023-02-09 15:10
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomPersonalInformationServiceImpl extends ServiceImpl<MomPersonalInformationMapper, MomPersonalInformation> implements MomPersonalInformationService{

}
