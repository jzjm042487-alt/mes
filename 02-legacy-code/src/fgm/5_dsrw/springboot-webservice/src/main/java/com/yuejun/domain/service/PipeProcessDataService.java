package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.PipeProcessData;

import java.util.List;

public interface PipeProcessDataService extends IService<PipeProcessData> {


    void syncPipeCraftData(List<PipeProcessData> allData);
}
