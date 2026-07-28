package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGXGZB;
import com.yuejun.plm.lj.mapper.GxGzMapper;
import com.yuejun.plm.lj.service.GxGzService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class GxGzServiceImpl extends ServiceImpl<GxGzMapper, DGMOMPTDGMOMGLLJNPLMGXGZB> implements GxGzService {
}
