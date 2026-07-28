package com.yuejun.domain.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.yuejun.dgwebservice.bean.ComponentList;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMwl;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMwlPlus;
import com.yuejun.framework.exception.BaseException;

import java.util.List;
import java.util.Map;


public interface DgMomFgmPLMwlService extends IService<DgMomFgmPLMwl> {


    void receiveWlData(DgMomFgmPLMwlPlus dgMomFgmPLMwlPlus);


    List<DgMomFgmPLMwl> selectPLMwlByMap(Map<String, Object> column_map);

    void updateJxStatue(String ids);

    void pgdBg(ComponentList component) throws BaseException;
}
