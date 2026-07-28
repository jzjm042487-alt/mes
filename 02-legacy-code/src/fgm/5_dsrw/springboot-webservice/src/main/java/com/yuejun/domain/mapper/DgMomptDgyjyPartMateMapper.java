package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomPtdgyjyPartMate;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;


import java.util.List;

/**
 * 部件明细mapper
 *
 */
@Mapper
public interface DgMomptDgyjyPartMateMapper extends BaseMapper<DgMomPtdgyjyPartMate> {

    @Select("SELECT PARENTID FROM DGMOMPTDGYJYPARTMATE " +
            " WHERE " +
            " MOMPARTNAME = #{name}")
    List<DgMomPtdgyjyPartMate> selectByName(@Param("name") String name);
}
