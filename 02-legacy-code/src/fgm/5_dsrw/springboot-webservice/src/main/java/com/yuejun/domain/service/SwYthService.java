package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.SwYthBean;
import com.yuejun.dgwebservice.bean.SwYthPlus;

public interface SwYthService extends IService<SwYthBean> {


    void saveSwYth(SwYthPlus swYthPlus);

    void swDataJX();


}
