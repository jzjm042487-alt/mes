package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRoute;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRouteMx;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-19 10:49
 */
@Mapper
public interface DgMomFgmProcessRouteMapper extends BaseMapper<DgMomFgmProcessRoute> {

    @Select("${sql}")
    List<DgMomFgmProcessRoute> findProcessRouteNotFileNumbers(String sql);


    @Update(" update DGMOMPTDGFGMPROCESSROUTE set MOMFILENUMBERS = #{filenames} where id = #{id}   ")
    void addFileNumberToProcessRoute(@Param("id") String id, @Param("filenames") String filenames);


    @Update(" update DGMOMPTDGFGMPROCESSROUTE set MOMFILENUMBERS = #{filenames} where momcomponentgid = #{id}   ")
    void addFileNumberToProcessRoute111(@Param("id") String id, @Param("filenames") String filenames);

    @Select("${sql}")
    List<DgMomFgmProcessRoute> findProcessRouteNotProcessRouteMX(String sql);


    @Update("${sql}")
    void updateFileNumbers(String sql);


    @Select("${sql}")
    List<DgMomFgmProcessRouteMx> findGyLxMxList(String sql);


}
