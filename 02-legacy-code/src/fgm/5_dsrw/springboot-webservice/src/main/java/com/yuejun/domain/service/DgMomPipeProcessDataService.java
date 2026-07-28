package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessCard;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessData;

import java.util.List;

public interface DgMomPipeProcessDataService extends IService<DgMomPipeProcessData> {


    List<DgMomPipeProcessData> findPipeProcessData(String compcode, String drawing, String compname, String jf,String ssbjguid);


    List<DgMomPipeProcessData> findPipeProcessDate(String sql);

    void updatePipeProcessData(String uda1, String ssbjguid);


}
