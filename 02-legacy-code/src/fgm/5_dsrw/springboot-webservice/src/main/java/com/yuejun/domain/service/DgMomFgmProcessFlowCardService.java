package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-12 18:50
 */
public interface DgMomFgmProcessFlowCardService extends IService<DgMomFgmProcessFlowCard> {


    List<DgMomFgmProcessFlowCard> findProcessFlowCardList(String wjh, String momssbjguid);


    List<DgMomFgmProcessFlowCard> findProcessFlowCardListByWjh(String wjh);

    void PLMtoGenerateGYLX(String cj, String drawing);

    List<DgMomFgmProcessFlowCard> findProcessRouteCardPTList(String processIDs);

    List<DgMomFgmProcessFlowCard> findProcessRouteCardPTList111(String processIDs);
}
