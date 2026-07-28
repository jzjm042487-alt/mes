package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import com.yuejun.dgwebservice.bean.RouteFlowJK;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-10 11:16
 */
public interface RouteFlowJKService  extends IService<RouteFlowJK> {


    void extractRouteFlow(String drawing);

    void batchSaveYTHGyData(List<DgMomFgmPLMgykmx> dgMomFgmPLMgykmxList);
}
