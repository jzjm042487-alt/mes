package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmScadaToMom;
import com.yuejun.domain.mapper.DgMomFgmScadaToMomMapper;
import com.yuejun.domain.service.DgMomFgmScadaToMomService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmScadaToMomServiceImpl extends ServiceImpl<DgMomFgmScadaToMomMapper, DgMomFgmScadaToMom>
        implements DgMomFgmScadaToMomService {







}
