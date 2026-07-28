package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MaterialInfo;
import com.yuejun.dgwebservice.bean.PartPlan;
import com.yuejun.domain.mapper.MaterialInfoMapper;
import com.yuejun.domain.service.MaterialInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * @author fgm
 * @create 2022-08-25 10:46
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MaterialInfoServiceImp extends ServiceImpl<MaterialInfoMapper, MaterialInfo> implements MaterialInfoService {

    @Autowired
    private MaterialInfoMapper materialInfoMapper;

    @Override
    public List<PartPlan> findAllPartplan() {
        return materialInfoMapper.findAllPartplan();
    }
}
