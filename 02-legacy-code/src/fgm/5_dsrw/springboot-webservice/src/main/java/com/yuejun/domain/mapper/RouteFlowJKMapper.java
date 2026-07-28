package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.RouteFlowJK;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-10 11:18
 */
@Mapper
public interface RouteFlowJKMapper extends BaseMapper<RouteFlowJK> {


    @Select("${sql}")
    List<RouteFlowJK> findRouteFlowJKList(@Param("sql")String sql);


}
