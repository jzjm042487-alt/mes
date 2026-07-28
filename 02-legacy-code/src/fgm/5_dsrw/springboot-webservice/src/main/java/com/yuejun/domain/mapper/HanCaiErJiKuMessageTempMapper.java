package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HanCaiErJiKuMessageTmp;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author lj
 * @create 2023-09-26 9:57
 */
@Mapper
public interface HanCaiErJiKuMessageTempMapper extends BaseMapper<HanCaiErJiKuMessageTmp> {
    @Select("${sql}")
    Integer findHancaiBaseInfoTempList(@Param("sql")String sql);
    @Select("${sql}")
    List<HanCaiErJiKuMessageTmp> findHancaiBaseInfoTempLists(@Param("sql")String sql);
    @Update("update DGMOMPTDGMOMGLLJJCKGLJCSJWHTMP set MOMISSYNC = '${iszl}' where id ='${id}'")
    void batchUpdateZlStatue(@Param("iszl") String iszl, @Param("id") String id);
}
