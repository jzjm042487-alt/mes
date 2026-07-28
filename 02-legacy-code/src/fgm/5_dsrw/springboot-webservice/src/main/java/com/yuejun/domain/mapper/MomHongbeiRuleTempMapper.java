package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.MomHongbeiRule;
import com.yuejun.dgwebservice.bean.MomHongbeiRuleTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface MomHongbeiRuleTempMapper extends BaseMapper<MomHongbeiRuleTemp> {
    @Select("${sql}")
    Integer findHongbeiRuleTempList(@Param("sql")String sql);
}
