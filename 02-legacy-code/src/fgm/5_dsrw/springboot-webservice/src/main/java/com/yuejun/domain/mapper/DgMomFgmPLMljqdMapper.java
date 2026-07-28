package com.yuejun.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMljqd;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomFgmPLMljqdMapper extends BaseMapper<DgMomFgmPLMljqd> {

    @Update(" update DGMOMPTMOMDGFGMPLMLJQD set momby1 = '已整理' " +
            " where ID in (${ids}) ")
    void updateClStatue(String ids);



    @Select(" SELECT DISTINCT " +
            " BJTH DRAWING  " +
            "FROM " +
            " DGMOMPTMOMDGFGMPLMLJQD LJQD  " +
            "WHERE " +
            " LJQD.MOMDATASTATE = '0'  " +
            " AND LJQD.PROCESSNUMBER = '0'  " +
            " AND LJQD.BJTH LIKE '${drawing}%'  " +
            "ORDER BY " +
            " LJQD.BJTH OFFSET 0 ROWS FETCH NEXT 50 ROWS ONLY ")
    List<ComponentListJk> findPartDrawing(String drawing);


    @Update("${sql}")
    void updateDataBySql(String sql);


}
