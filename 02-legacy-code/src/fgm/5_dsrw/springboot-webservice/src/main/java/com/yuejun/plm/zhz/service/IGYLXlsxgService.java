package com.yuejun.plm.zhz.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.plm.zhz.domain.dto.GYLGDto;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMgyLG;

/**
 * 工艺路线临时修改Service实现类
 */
public interface IGYLXlsxgService extends IService<DgMomFgmPLMgyLG> {

    void receiveGyLGData(GYLGDto gylgdto);
}
