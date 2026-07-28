package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomYjyFileNameMate;
import com.yuejun.domain.mapper.DgMomYjyFileNameMateMapper;
import com.yuejun.domain.service.DgMomYjyFileNameMateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-21 13:59
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomYjyFileNameMateServiceImpl extends ServiceImpl<DgMomYjyFileNameMateMapper, DgMomYjyFileNameMate> implements DgMomYjyFileNameMateService {

    @Autowired
    private DgMomYjyFileNameMateMapper dgMomYjyFileNameMateMapper;

    @Override
    public List<DgMomYjyFileNameMate> findAllFileNameMate() {
        return dgMomYjyFileNameMateMapper.selectList(null);
    }
}
