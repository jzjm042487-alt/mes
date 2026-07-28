package com.yuejun.userinfo.service;


import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.userinfo.bean.TEmp;
import com.yuejun.userinfo.bean.TEmpVo;

import java.util.List;
import java.util.Map;

/**
 * 人员信息 Service
 */
public interface TEmpService {

    String syncUserInfo(Map<String, Object> params);

    TEmpVo getTEmpInfo(String name, String cOrgId, Integer pageNum, Integer pageSize);

//    boolean saveOrUpdateEmp(TEmp emp);
//
//    boolean batchSaveOrUpdateEmp(List<TEmp> list);
//
//    TEmp getByEmpId(String cEmpId);
//
//    List<TEmp> getByEmpName(String cEmpName);
}
