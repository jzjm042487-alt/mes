package com.yuejun.plm.lj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXHFTEMP;
import com.yuejun.plm.lj.vo.ProcessWeldSeamVo;
import com.yuejun.util.Result;


public interface GxHfTempService extends IService<DGMOMPTDGMOMGLLJPLMGXHFTEMP> {
    void syncGxHfTempToGxHf();
    Result receiveData(ProcessWeldSeamVo weldSeamVo);
}
