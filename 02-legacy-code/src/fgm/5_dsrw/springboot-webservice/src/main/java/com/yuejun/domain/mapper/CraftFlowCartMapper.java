package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.CraftFlowCart;
import com.yuejun.dgwebservice.bean.RouteFlowJK;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CraftFlowCartMapper extends BaseMapper<CraftFlowCart> {




    @Select("${sql}")
    List<CraftFlowCart> findRouteFlowJKList(@Param("sql")String sql);


}
