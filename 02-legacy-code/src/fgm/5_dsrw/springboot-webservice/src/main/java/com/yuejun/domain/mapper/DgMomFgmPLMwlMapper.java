package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.ComponentList;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMwl;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomFgmPLMwlMapper extends BaseMapper<DgMomFgmPLMwl> {



    @Update(" update DGMOMPTMOMDGFGMPLMWL set momby1 = '已处理' " +
           " where ID in #{ids} ")
    void updateJxStatue(String ids);

    @Select("${sql}")
    List<ComponentList> findPgd(String sql);

    @Update("${sql}")
    void updatePgd(String sql);


}
