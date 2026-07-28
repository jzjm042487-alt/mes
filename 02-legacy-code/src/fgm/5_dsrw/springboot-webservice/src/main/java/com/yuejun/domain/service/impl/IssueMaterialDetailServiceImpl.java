package com.yuejun.domain.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.IssueMaterialDetail;
import com.yuejun.domain.mapper.IssueMaterialDetailMapper;
import com.yuejun.domain.service.IssueMaterialDetailService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2022-12-22 19:39
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class IssueMaterialDetailServiceImpl extends ServiceImpl<IssueMaterialDetailMapper, IssueMaterialDetail> implements IssueMaterialDetailService {
}

