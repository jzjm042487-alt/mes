package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRouteMx;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-24 11:20
 */
public interface DgMomFgmProcessRouteMxService extends IService<DgMomFgmProcessRouteMx> {


    List<DgMomFgmProcessRouteMx> findProcessRouteMxList(List cardID);

    List<DgMomFgmProcessRouteMx> findProcessRouteMxList222(List cardID);
    List<DgMomFgmProcessRouteMx> findProcessRouteCardPTList(String processIDs);
}
