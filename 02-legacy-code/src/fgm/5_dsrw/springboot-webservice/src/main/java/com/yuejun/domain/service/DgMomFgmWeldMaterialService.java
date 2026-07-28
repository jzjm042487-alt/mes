package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMaterial;

import java.util.List;

/**
 *
 * 焊缝焊材消耗信息表
 * 原始表
 *
 */

public interface DgMomFgmWeldMaterialService extends IService<DgMomFgmWeldMaterial> {


    void toGeneratePartWeldAndWeldInfo();

    List<DgMomFgmWeldMaterial> findWeldMaterialList(String sql);



}
