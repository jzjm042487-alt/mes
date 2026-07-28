package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomLgPartPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomLgPartPlanMapper extends BaseMapper<DgMomLgPartPlan> {

    @Select("${sql}")
    List<DgMomLgPartPlan> findPartPlanList(String sql);


    @Update("${sql}")
    void updatePartPlanInfo(String toString);



    @Select("${sql}")
    DgMomLgPartPlan getMaxNewData(String sql);




}
