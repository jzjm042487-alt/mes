package com.yuejun.userinfo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yuejun.orginfo.bean.TOrg;
import com.yuejun.userinfo.bean.TEmp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 人员信息 Mapper
 */
@Mapper
public interface TEmpMapper extends BaseMapper<TEmp> {

    TEmp selectByEmpId(@Param("cEmpId") String cEmpId);

    List<TEmp> selectByEmpName(@Param("cEmpName") String cEmpName);

    IPage<TEmp> getTEmpInfo(Page<TEmp> page, @Param("name") String name, @Param("cOrgId")String cOrgId);
}
