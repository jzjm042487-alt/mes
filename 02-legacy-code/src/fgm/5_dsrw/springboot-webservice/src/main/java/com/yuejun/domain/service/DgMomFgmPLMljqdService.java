package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqdPlus;

import java.util.List;
import java.util.Map;


public interface DgMomFgmPLMljqdService extends IService<DgMomFgmPLMljqd> {


    void receiveLjqdData(DgMomFgmPLMljqdPlus dgMomFgmPLMljqdPlus);

    List<DgMomFgmPLMljqd> selectPLMljqdByMap(Map<String, Object> column_map);

    void updateClStatue(String conversionDataForIn);

    List<ComponentListJk> findPartDrawing(String cj, String drawing);

    DgMomFgmPLMljqd findByPartDrawing(String drawing111);

    DgMomFgmPLMljqd findLjqdByGy(String partlistid,String ssbjguid);

    void updateGsClStatue(String ssbjguid);

    int handleHistoryProcessRoute();
}
