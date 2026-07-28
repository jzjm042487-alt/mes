package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMaterial;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessCard;

import java.util.List;

public interface DgMomPipeProcessCardService extends IService<DgMomPipeProcessCard> {


    void getPipeProcessWjh();

    List<DgMomPipeProcessCard> findProcessRouteCardGzList(String processIDs);

    List<DgMomPipeProcessCard> findProcessRouteCardGzList222(String processIDs);

    List<DgMomPipeProcessCard> findProcessRouteCardSbList(String processIDs);

    void ythGzGs();



}
