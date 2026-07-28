package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmPartWeldInfo;

/**
 * 部件下所有的焊缝信息
 * 部件焊缝信息表
 */
public interface DgMomFgmPartWeldInfoService extends IService<DgMomFgmPartWeldInfo> {


    void toGenerateWeldAndWeldDetailInfo();

    DgMomFgmPartWeldInfo findPartWeldInfo(String toString);


}
