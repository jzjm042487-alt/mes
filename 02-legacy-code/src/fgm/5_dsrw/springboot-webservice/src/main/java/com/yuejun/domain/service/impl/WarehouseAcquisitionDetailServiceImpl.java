package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.WarehouseAcquisitionDetail;
import com.yuejun.domain.mapper.WarehouseAcquisitionDetailMapper;
import com.yuejun.domain.service.WarehouseAcquisitionDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


/**
 * @author fgm
 * @create 2022-09-19 11:27
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class WarehouseAcquisitionDetailServiceImpl extends ServiceImpl<WarehouseAcquisitionDetailMapper, WarehouseAcquisitionDetail> implements WarehouseAcquisitionDetailService {








}
