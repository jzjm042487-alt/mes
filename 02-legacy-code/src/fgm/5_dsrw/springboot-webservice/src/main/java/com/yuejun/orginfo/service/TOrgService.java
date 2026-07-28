package com.yuejun.orginfo.service;

import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.orginfo.bean.TOrgVo;

import java.util.List;
import java.util.Map;

/**
 * 组织机构 Service（MDM 同步）
 */
public interface TOrgService {

    String syncOrgInfo(Map<String, Object> params);

    TOrgVo getOrgInfo(String name, String cOrgId, Integer pageNum, Integer pageSize);

    Map<String, Integer> syncOrgTypeToBfOrganization();

    Map<String, Integer> syncOrgIsDetailToBfOrganization();
}
