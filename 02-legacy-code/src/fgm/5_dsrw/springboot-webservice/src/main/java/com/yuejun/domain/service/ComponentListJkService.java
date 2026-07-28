package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.ComponentListJk;

import java.util.List;

public interface ComponentListJkService extends IService<ComponentListJk> {

    void extractComponentList();

    void extractComponentListDCJ(String cj,String drawing);

    List<ComponentListJk> findPartDrawing(String cj, String drawing);
}
