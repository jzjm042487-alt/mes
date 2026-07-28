package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmBzComponent;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;

import java.util.Map;

/**
 * @author fgm
 * @create 2023-06-13 16:46
 */
public interface DgMomFgmBzComponentService extends IService<DgMomFgmBzComponent> {


    void componentListToBzComponentList(String cj,String drawing);

    DgMomFgmBzComponent findDgMomFgmBzComponentObject(Map<String, Object> column_map);

    DgMomFgmBzComponent findLatestDgMomFgmBzComponentObject(Map<String, Object> column_map);

    void momToScadaComponentList();


    void wlToBzComponentList(String cj, String drawing);



}
