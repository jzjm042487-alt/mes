package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomPtdgyjyPartMate;
import com.yuejun.domain.mapper.DgMomptDgyjyPartMateMapper;
import com.yuejun.domain.service.DgMomptDgyjyPartMateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 部件计划实现层
 *
 * @author 王杰
 * @date 2023-10-13 12:00
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomptDgyjyPartMateServiceImpl extends ServiceImpl<DgMomptDgyjyPartMateMapper, DgMomPtdgyjyPartMate> implements DgMomptDgyjyPartMateService {

    @Autowired
    private DgMomptDgyjyPartMateMapper dgMomptDgyjyPartMateMapper;

    @Override
    public List<DgMomPtdgyjyPartMate> selectByName(String name) {
        return dgMomptDgyjyPartMateMapper.selectByName(name);
    }
}
