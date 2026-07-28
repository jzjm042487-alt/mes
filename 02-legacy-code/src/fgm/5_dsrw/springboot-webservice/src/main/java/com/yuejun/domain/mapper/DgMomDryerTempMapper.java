package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.DgMomptEjkglLjhjwh;
import com.yuejun.dgwebservice.bean.MomDryerTemp;
import com.yuejun.dgwebservice.bean.MomHongbeiRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-13 9:57
 */
@Mapper
public interface DgMomDryerTempMapper extends BaseMapper<MomDryerTemp> {
    @Select("${sql}")
    int findMomdryerTempNum(@Param("sql")String sql);
}
