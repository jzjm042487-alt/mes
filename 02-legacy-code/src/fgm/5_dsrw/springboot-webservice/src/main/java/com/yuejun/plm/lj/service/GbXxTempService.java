package com.yuejun.plm.lj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGBXXTEMP;
import com.yuejun.plm.lj.vo.WorkingStepsVo;
import com.yuejun.util.Result;


public interface GbXxTempService extends IService<DGMOMPTDGMOMGLLJPLMGBXXTEMP> {
    void syncGbXxTempToGbXx();
    Result receiveWorkingStepsData(WorkingStepsVo workingStepsVo);
}
