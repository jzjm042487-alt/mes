package com.yuejun.plm.lj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXGZTEMP;
import com.yuejun.plm.lj.vo.ProcessToolingVo;
import com.yuejun.util.Result;


public interface GxGzTempService extends IService<DGMOMPTDGMOMGLLJPLMGXGZTEMP> {
    void syncGxGzTempToGxGz();
    Result receiveData(ProcessToolingVo processToolingVo);
}
