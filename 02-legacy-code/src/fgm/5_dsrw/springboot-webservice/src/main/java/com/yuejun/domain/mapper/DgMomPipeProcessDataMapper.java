package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessData;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomPipeProcessDataMapper  extends BaseMapper<DgMomPipeProcessData> {

    @Select("${sql}")
    List<DgMomPipeProcessData> findPipeProcessData(String sql);


    @Select("${sql}")
    List<DgMomPipeProcessData> findPipeProcessDate(String sql);

    @Update("update DGMOMPTDGMOMPIPEPROCESSDATA set uda1= #{uda1} where ssbjguid = #{ssbjguid}   ")
    void updatePipeProcessData(String uda1, String ssbjguid);


}
