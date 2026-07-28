package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldDetail;
import com.yuejun.domain.mapper.DgMomFgmWeldDetailMapper;
import com.yuejun.domain.service.DgMomFgmWeldDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 焊缝明细表
 * 记录的是谁和谁焊，用什么焊接方法，用什么焊材信息；
 */

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmWeldDetailServiceImpl extends ServiceImpl<DgMomFgmWeldDetailMapper, DgMomFgmWeldDetail> implements DgMomFgmWeldDetailService {



}
