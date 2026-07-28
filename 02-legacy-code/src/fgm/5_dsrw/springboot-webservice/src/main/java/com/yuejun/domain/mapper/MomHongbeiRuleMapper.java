package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.MomHongbeiRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MomHongbeiRuleMapper extends BaseMapper<MomHongbeiRule> {
    @Select("${sql}")
    List<MomHongbeiRule> findHongbeiRuleList(@Param("sql")String sql);
}
