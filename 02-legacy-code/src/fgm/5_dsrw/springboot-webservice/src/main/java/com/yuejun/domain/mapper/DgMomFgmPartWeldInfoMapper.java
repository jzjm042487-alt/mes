package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmPartWeldInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 部件下所有的焊缝信息
 * 部件焊缝信息表
 */
@Mapper
public interface DgMomFgmPartWeldInfoMapper extends BaseMapper<DgMomFgmPartWeldInfo> {


    @Select("${sql}")
    List<DgMomFgmPartWeldInfo> findPartWeldList(String sql);

    @Select("${sql}")
    DgMomFgmPartWeldInfo findPartWeldInfo(String sql);
}
