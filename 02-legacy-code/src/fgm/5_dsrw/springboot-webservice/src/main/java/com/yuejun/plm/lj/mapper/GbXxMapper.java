package com.yuejun.plm.lj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJNPLMGBXX;
import com.yuejun.plm.lj.entity.ProcessRoute;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface GbXxMapper extends BaseMapper<DGMOMPTDGMOMGLLJNPLMGBXX> {
    @Select("${sql}")
    List<ProcessRoute> getProcessRoute(String sql);
}
