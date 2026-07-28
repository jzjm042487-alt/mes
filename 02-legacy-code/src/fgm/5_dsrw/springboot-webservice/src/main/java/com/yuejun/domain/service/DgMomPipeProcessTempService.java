package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessTemp;

import java.util.List;

public interface DgMomPipeProcessTempService extends IService<DgMomPipeProcessTemp> {


    void toPipeProcessTempToPipeProcess(String drawing);


    void syncPipeCraftCard(List<DgMomPipeProcessTemp> allData);
}
