package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.domain.mapper.DgMomLjHancaiBaseInfoTempMapper;
import com.yuejun.domain.service.DgMomLjHancaiBaseInfoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2023-06-13 9:55
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomLjHancaiBaseInfoServiceImpl extends ServiceImpl<DgMomLjHancaiBaseInfoTempMapper, DgMombtEjkglLjhcjcsjwh> implements DgMomLjHancaiBaseInfoService {



}
