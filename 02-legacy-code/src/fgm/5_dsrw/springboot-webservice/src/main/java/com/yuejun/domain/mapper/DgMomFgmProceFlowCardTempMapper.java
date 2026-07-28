package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmProceFlowCardTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-10 12:47
 */
@Mapper
public interface DgMomFgmProceFlowCardTempMapper extends BaseMapper<DgMomFgmProceFlowCardTemp> {


    @Select("${sql}")
    List<DgMomFgmProceFlowCardTemp> findProceFlowCardTempListWZL(String sql);

    @Update("update dgmomptdgfgmproceflowcardls set ISZL = ${iszl} where id in (${gid})  ")
    void batchUpdateZlStatue(@Param("iszl") int iszl, @Param("gid") String gid);

}
