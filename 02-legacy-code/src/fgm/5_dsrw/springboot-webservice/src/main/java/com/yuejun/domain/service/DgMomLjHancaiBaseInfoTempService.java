package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;

/**
 * @author fgm
 * @create 2023-06-12 18:50
 */
public interface DgMomLjHancaiBaseInfoTempService extends IService<HancaiBaseTempInfo> {


    void extractHancaiBaseTempInfo();


}
