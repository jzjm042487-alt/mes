package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMaterial;
import com.yuejun.dgwebservice.bean.DgMomPipeProcessTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomPipeProcessTempMapper extends BaseMapper<DgMomPipeProcessTemp> {


    @Select("${sql}")
    List<DgMomPipeProcessTemp> findPipeProcessTempList(String sql);


    @Update(" update DGMOMPTDGMOMPIPEPROCESSTEMP set uda10 = #{uda10}  where id in (${ids})   ")
    void batchUpdateZlStatue(String uda10, String ids);


}
