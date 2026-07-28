package com.yuejun.orginfo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.orginfo.bean.TOrg;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

import java.util.List;
import java.util.Map;

/**
 * 组织机构 Mapper
 */
@Mapper
public interface TOrgMapper extends BaseMapper<TOrg> {
	
	IPage<TOrg> getOrgInfo(Page<TOrg> page, @Param("name") String name, @Param("cOrgId") String cOrgId);

    TOrg selectByOrgId(@Param("cOrgId") String cOrgId);

    List<Map<String, Object>> selectOrgIdAndCateCode();

    int updateBfAdminOrganizationOrgType(@Param("orgId") String orgId, @Param("orgType") String orgType);

    int updateBfMasterOrganizationOrgType(@Param("orgId") String orgId, @Param("orgType") String orgType);

    List<Map<String, Object>> selectBfAdminOrganizationIdAndTreePath();

    List<Map<String, Object>> selectBfMasterOrganizationIdAndTreePath();

    int updateBfAdminOrganizationIsDetail(@Param("orgId") String orgId, @Param("isDetail") String isDetail);

    int updateBfMasterOrganizationIsDetail(@Param("orgId") String orgId, @Param("isDetail") String isDetail);
}
