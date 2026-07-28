package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.MomDryerDetailTemp;
import com.yuejun.dgwebservice.bean.MomDryerTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * @author fgm
 * @create 2023-06-13 9:57
 */
@Mapper
public interface DgMomDryerDetailTempMapper extends BaseMapper<MomDryerDetailTemp> {
    @Select("${sql}")
    int findMomdryerDetailTempNum(@Param("sql")String sql);
}
