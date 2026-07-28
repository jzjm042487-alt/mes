package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomPartType;
import com.yuejun.domain.mapper.DgMomptPartTypeMapper;
import com.yuejun.domain.service.DgMomptPartTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 部件计划实现层
 *
 * @author 王杰
 * @date 2023-10-13 12:00
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomptPartTypeServiceImpl extends ServiceImpl<DgMomptPartTypeMapper, DgMomPartType> implements DgMomptPartTypeService {
    @Autowired
    private DgMomptPartTypeMapper dgMomptPartTypeMapper;

    @Override
    public DgMomPartType selectByIds(String id) {
        return dgMomptPartTypeMapper.selectById(id);
    }
}
