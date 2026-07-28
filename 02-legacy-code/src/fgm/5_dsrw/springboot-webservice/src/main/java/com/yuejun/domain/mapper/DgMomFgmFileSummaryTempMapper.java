package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmFileSummaryTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-09 16:33
 */
@Mapper
public interface DgMomFgmFileSummaryTempMapper extends BaseMapper<DgMomFgmFileSummaryTemp> {


    @Select("${sql}")
    List<DgMomFgmFileSummaryTemp> findFileSummaryTempListWZL(String sql);

    @Update("update dgmomptdgfgmfilesummarytemp set ISZL = ${iszl} where SSBJGUID in (${ssbjguids})  ")
    void batchUpdateZlStatue(@Param("iszl") int iszl, @Param("ssbjguids") String ssbjguids);


}
