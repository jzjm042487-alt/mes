package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.WeldingMaterialList;
import java.util.List;

public interface SyncWeldingMaterialService extends IService<WeldingMaterialList> {

    //同步焊缝焊材信息;
    void syncWeldingMaterial(List<WeldingMaterialList> allData);
}
