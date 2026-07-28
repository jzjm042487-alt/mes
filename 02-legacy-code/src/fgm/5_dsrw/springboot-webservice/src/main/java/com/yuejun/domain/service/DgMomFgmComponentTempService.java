package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmComponentTemp;

import java.util.List;

public interface DgMomFgmComponentTempService extends IService<DgMomFgmComponentTemp> {


    void tempComponentListToComponentList();

    void tempComponentListToComponentList111(String drawing);

    void tempComponentListToComponentList222(String drawing);

    void tempComponentListToComponentList333(String ssbjguid);

    void tempComponentListToComponentList444(String ssbjguid);

    void tempComponentListToComponentList444444(String ssbjguid);

    void tempComponentListToComponentList555(String ssbjguid);

    void tempComponentListToComponentList666(String ssbjguid);

    void tempComponentListToComponentList103(String cj,String drawing);

    void updateComponentTempSQ();

    List<DgMomFgmComponentTemp> findComponentList(String toString);

    List<DgMomFgmComponentTemp> findTempComponentList(String ssbjguid);
    List<DgMomFgmComponentTemp> findNextTempComponentList(DgMomFgmComponentTemp dgMomFgmComponentTemp);

    List<DgMomFgmComponentTemp> findAllTempComponentList(String ssbjguid);

    void updateComponentTempSQL(String toString);
}
