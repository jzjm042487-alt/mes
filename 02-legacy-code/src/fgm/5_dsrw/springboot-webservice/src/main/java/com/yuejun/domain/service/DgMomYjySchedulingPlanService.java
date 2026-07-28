package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomYjySchedulingPlan;

public interface DgMomYjySchedulingPlanService extends IService<DgMomYjySchedulingPlan> {


    void momToScadaSchedulingPlan();
}
