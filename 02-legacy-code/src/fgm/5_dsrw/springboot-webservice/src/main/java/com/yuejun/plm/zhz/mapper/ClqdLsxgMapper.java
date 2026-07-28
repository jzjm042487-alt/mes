package com.yuejun.plm.zhz.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.plm.zhz.domain.po.DgMomFgmPLMljqdLsxg;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ClqdLsxgMapper extends BaseMapper<DgMomFgmPLMljqdLsxg> {


    @Select("SELECT * FROM DGMOMPTMOMDGFGMPLMLJQDLSXG " +
            "WHERE ISBUQUAN = '0' AND SSBJGUID = #{ssbjguid}")
    List<DgMomFgmPLMljqdLsxg> selByBjGUID( @Param("ssbjguid") String ssbjguid);

}
