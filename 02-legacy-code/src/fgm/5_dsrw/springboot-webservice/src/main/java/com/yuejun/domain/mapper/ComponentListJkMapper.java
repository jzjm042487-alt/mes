package com.yuejun.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface ComponentListJkMapper extends BaseMapper<ComponentListJk> {


    @Select("${sql}")
    List<ComponentListJk> findComponentList(@Param("sql")String sql);
}
