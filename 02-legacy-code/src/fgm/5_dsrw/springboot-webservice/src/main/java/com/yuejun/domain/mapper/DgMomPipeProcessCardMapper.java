package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessCard;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;


@Mapper
public interface DgMomPipeProcessCardMapper extends BaseMapper<DgMomPipeProcessCard> {


    @Select("${sql}")
    List<DgMomPipeProcessCard> findPipeProcessDate(String sql1);


    @Update("update DGMOMPTDGMOMPIPEPROCESSDATA set uda1= #{uda1} where ssbjguid = #{ssbjguid}   ")
    void updatePipeProcessCard(String uda1, String ssbjguid);

    @Select("${sql}")
    List<DgMomPipeProcessCard> findProcessRouteCardGzList(String sql);
}
