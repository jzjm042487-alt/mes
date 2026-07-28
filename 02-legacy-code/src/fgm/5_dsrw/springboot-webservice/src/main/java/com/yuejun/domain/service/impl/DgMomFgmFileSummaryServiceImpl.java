package com.yuejun.domain.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummary;
import com.yuejun.domain.mapper.DgMomFgmFileSummaryMapper;
import com.yuejun.domain.service.DgMomFgmFileSummaryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author fgm
 * @create 2023-06-12 11:46
 * 文件汇总正式表数据
 */
@Transactional(rollbackFor = Exception.class)
@Service
public class DgMomFgmFileSummaryServiceImpl extends ServiceImpl<DgMomFgmFileSummaryMapper, DgMomFgmFileSummary> implements DgMomFgmFileSummaryService {



}
