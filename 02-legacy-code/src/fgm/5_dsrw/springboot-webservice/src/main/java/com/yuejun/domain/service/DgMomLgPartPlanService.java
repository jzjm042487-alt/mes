package com.yuejun.domain.service;

import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomLgPartPlan;

public interface DgMomLgPartPlanService extends IService<DgMomLgPartPlan> {


    void updateDgMomPartPlan();


    JSONObject getMaxNewData(DgMomLgPartPlan dgMomLgPartPlan,JSONObject jsonobject);
}
