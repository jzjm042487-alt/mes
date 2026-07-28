package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMain;
/**
 * 焊缝主表
 * 记录的是谁和谁焊
 */
public interface DgMomFgmWeldMainService extends IService<DgMomFgmWeldMain> {


    void toGenerateWeldDetailInfo();
}
