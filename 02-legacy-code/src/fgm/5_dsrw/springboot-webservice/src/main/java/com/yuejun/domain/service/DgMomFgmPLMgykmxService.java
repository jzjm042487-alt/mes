package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;

import java.util.List;

public interface DgMomFgmPLMgykmxService extends IService<DgMomFgmPLMgykmx> {


    List<DgMomFgmPLMgykmx> findGylckMx(String cj, String drawing);

    void updateYclStaue(String ids);
}
