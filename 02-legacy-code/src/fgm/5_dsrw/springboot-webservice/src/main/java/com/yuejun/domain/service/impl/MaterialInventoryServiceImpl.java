package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.MaterialInventory;
import com.yuejun.domain.mapper.MaterialInventoryMapper;
import com.yuejun.domain.service.MaterialInventoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2022-08-25 18:34
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class MaterialInventoryServiceImpl extends ServiceImpl<MaterialInventoryMapper, MaterialInventory> implements MaterialInventoryService {


}
