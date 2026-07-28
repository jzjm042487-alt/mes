package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmProceFlowCardTemp;

/**
 * @author fgm
 * @create 2023-06-10 12:45
 */
public interface DgMomFgmProceFlowCardTempService extends IService<DgMomFgmProceFlowCardTemp> {


    void tempRouteFlowToRouteFlow(String drawing);

}
