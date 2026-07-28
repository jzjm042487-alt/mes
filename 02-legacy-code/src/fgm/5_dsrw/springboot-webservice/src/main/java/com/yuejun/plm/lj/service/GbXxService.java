package com.yuejun.plm.lj.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGBXX;
import com.yuejun.util.Result;

import java.util.Map;

public interface GbXxService extends IService<DGMOMPTDGMOMGLLJNPLMGBXX> {
    Result getProcessRoute(Map<String, String> map);
}
