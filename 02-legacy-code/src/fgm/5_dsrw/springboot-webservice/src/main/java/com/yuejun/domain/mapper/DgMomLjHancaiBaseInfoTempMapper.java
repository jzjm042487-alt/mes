package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessFlowCard;
import com.yuejun.dgwebservice.bean.DgMombtEjkglLjhcjcsjwh;
import com.yuejun.dgwebservice.bean.HancaiBaseInfo;
import com.yuejun.dgwebservice.bean.HancaiBaseTempInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-13 9:57
 */
@Mapper
public interface DgMomLjHancaiBaseInfoTempMapper extends BaseMapper<DgMombtEjkglLjhcjcsjwh> {
    @Select("${sql}")
    List<DgMombtEjkglLjhcjcsjwh> findHancaiBaseInfoLists(@Param("sql")String sql);
}
