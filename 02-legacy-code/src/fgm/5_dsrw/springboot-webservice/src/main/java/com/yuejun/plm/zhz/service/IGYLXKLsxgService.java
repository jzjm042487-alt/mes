package com.yuejun.plm.zhz.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgykLG;

public interface IGYLXKLsxgService extends IService<DgMomFgmPLMgykLG> {
    //寻找到该卡对应的零件id，然后回填到临改的卡中
    void findljIDreCard();
}
