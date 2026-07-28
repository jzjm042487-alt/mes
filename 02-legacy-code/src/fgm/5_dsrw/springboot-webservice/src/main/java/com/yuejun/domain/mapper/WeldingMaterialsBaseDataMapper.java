package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.RouteFlowJK;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
@Mapper
public interface WeldingMaterialsBaseDataMapper extends BaseMapper<HancaiBaseInfo> {
    @Select("${sql}")
    List<HancaiBaseInfo> findHancaiBaseInfoList(@Param("sql")String sql);
}
