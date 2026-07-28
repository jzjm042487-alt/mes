package com.yuejun.domain.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgy;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgyPlus;

import java.util.List;

public interface DgMomFgmPLMgyService extends IService<DgMomFgmPLMgy> {


    void receiveGyData(DgMomFgmPLMgyPlus dgMomFgmPLMgyPlus);

    List<DgMomFgmPLMgy> findGyData(String gyljqdid, String momssbjguid);


}
