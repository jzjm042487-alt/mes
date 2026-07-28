package com.yuejun.plm.lj.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.plm.lj.entity.DGMOMPTDGMOMGLLJPLMGXWLTEMP;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface GxWlTempMapper extends BaseMapper<DGMOMPTDGMOMGLLJPLMGXWLTEMP> {
    @Select("select * from DGMOMPTDGMOMGLLJPLMGXWLTEMP where momsync='0' and rownum<=100")
    List<DGMOMPTDGMOMGLLJPLMGXWLTEMP> queryGxWlTempData();
    @Update("update DGMOMPTDGMOMGLLJPLMGXWLTEMP set momsync=${momsync} where id in(${ids})")
    boolean updateSync(@Param("momsync") String momsync, @Param("ids") String ids);
}
