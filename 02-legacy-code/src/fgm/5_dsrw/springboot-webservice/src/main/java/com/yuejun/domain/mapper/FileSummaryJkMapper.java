package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.ComponentListJk;
import com.yuejun.dgwebservice.bean.FileSummaryJk;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-09 15:46
 */
@Mapper
public interface FileSummaryJkMapper extends BaseMapper<FileSummaryJk> {



    @Select("${sql}")
    List<FileSummaryJk> findFileSummaryList(@Param("sql")String sql);


}
