package com.yuejun.domain.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.MaterialInfo;
import com.yuejun.dgwebservice.bean.PartPlan;

import java.util.List;

/**
 * @author fgm
 * @create 2022-08-25 10:45
 */
public interface MaterialInfoService extends IService<MaterialInfo> {
    //查询所有部件计划;
    List<PartPlan> findAllPartplan();

}
