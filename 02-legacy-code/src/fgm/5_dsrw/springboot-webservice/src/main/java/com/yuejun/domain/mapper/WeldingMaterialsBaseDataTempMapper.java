package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface WeldingMaterialsBaseDataTempMapper extends BaseMapper<HancaiBaseTempInfo> {
    @Select("${sql}")
    Integer findHancaiBaseInfoTempList(@Param("sql")String sql);
    @Select("${sql}")
    List<HancaiBaseTempInfo> findHancaiBaseInfoTempLists(@Param("sql")String sql);
    @Update("update MOM_HANCAI_BASEINFOTEMP set ISCOPY = ${iszl} where HANCAIID in (${gid})   ")
    void batchUpdateZlStatue(@Param("iszl") String iszl, @Param("gid") String gid);

}
