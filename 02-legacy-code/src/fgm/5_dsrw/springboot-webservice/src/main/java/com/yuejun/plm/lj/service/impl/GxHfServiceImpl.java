package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGXHFB;
import com.yuejun.plm.lj.mapper.GxHfMapper;
import com.yuejun.plm.lj.service.GxHfService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class GxHfServiceImpl extends ServiceImpl<GxHfMapper, DGMOMPTDGMOMGLLJNPLMGXHFB> implements GxHfService {
}
