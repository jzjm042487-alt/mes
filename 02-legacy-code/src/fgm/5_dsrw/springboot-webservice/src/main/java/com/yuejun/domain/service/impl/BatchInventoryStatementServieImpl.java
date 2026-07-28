package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.BatchInventoryStatement;
import com.yuejun.domain.mapper.BatchInventoryStatementMapper;
import com.yuejun.domain.service.BatchInventoryStatementService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2022-12-22 19:27
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class BatchInventoryStatementServieImpl extends ServiceImpl<BatchInventoryStatementMapper, BatchInventoryStatement> implements BatchInventoryStatementService {
}
