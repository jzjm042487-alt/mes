package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MomPersonnelOrganizational;
import com.yuejun.domain.mapper.MomPersonnelOrganizationalMapper;
import com.yuejun.domain.service.MomPersonnelOrganizationalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2023-02-10 14:07
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MomPersonnelOrganizationalServiceImpl extends ServiceImpl<MomPersonnelOrganizationalMapper, MomPersonnelOrganizational> implements MomPersonnelOrganizationalService {

}
