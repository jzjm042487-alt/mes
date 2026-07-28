package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.MomDryer;
import com.yuejun.dgwebservice.bean.MomDryerDetail;
import com.yuejun.dgwebservice.bean.MomDryerTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-13 9:57
 */
@Mapper
public interface DgMomDryerDetailMapper extends BaseMapper<MomDryerDetail> {
    @Select("${sql}")
    List<MomDryerDetail> findMomDryerDetailList(@Param("sql")String sql);
}
