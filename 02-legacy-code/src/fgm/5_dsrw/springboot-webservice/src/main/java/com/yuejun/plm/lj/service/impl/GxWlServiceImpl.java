package com.yuejun.plm.lj.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGXWLXHB;
import com.yuejun.plm.lj.mapper.GxWlMapper;
import com.yuejun.plm.lj.service.GxWlService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author LJ
 * @date 2024/8/8$
 * @see
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class GxWlServiceImpl extends ServiceImpl<GxWlMapper, DGMOMPTDGMOMGLLJNPLMGXWLXHB> implements GxWlService {
}
