package com.yuejun.plm.lj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXWLTEMP;
import com.yuejun.plm.lj.vo.MaterialConsumptionVo;
import com.yuejun.util.Result;

public interface GxWlTempService extends IService<DGMOMPTDGMOMGLLJPLMGXWLTEMP> {
    void syncGxWlTempToGxWl();
    Result receiveData(MaterialConsumptionVo consumptionVo);
}
