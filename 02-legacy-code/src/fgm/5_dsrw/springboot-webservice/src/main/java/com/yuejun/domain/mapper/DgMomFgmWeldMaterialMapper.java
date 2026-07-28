package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMaterial;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 *
 * 焊缝焊材消耗信息表
 * 原始表
 *
 */
@Mapper
public interface DgMomFgmWeldMaterialMapper extends BaseMapper<DgMomFgmWeldMaterial> {


    @Select("${sql}")
    List<DgMomFgmWeldMaterial> selectWeldMaterialList(String sql);

    @Select("${sql}")
    List<DgMomFgmWeldMaterial> findWeldMaterialList(String sql);


    @Update("update DGMOMPTDGMOMFGMHFHCXH set MOMBY1 = '已转化部件焊缝信息' where SSBJGUID = #{ssbjguids}  ")
    void updateWeldMaterialList(String ssbjguid);
}
