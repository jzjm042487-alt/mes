package com.yuejun.plm.zhz.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.zhz.domain.dto.LJQDLsxgDto;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMljqdLsxg;

public interface ILjqdLsxgService extends IService<DgMomFgmPLMljqdLsxg> {

    void receiveLjqdLsxgData(LJQDLsxgDto ljqdLsxgdto);
}
