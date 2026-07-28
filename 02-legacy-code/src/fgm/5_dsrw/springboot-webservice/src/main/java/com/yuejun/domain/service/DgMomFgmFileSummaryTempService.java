package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummaryTemp;

/**
 * @author fgm
 * @create 2023-06-09 16:30
 */
public interface DgMomFgmFileSummaryTempService extends IService<DgMomFgmFileSummaryTemp> {

    void tempFileSummaryToFileSummary();
}
