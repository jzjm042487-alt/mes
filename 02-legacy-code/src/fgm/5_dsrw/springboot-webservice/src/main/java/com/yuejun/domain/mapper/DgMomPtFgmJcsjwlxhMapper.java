package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomPtFgmJcsjwlxh;
import com.yuejun.domain.dto.SsbjLevelPair;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomPtFgmJcsjwlxhMapper extends BaseMapper<DgMomPtFgmJcsjwlxh> {

    @Select("${sql}")
    List<DgMomPtFgmJcsjwlxh> findGyLxMx(String sql);

    @Select("${sql}")
    List<DgMomPtFgmJcsjwlxh> findComList(String sql);

    /** 批量查询管圈（按多组 ssbjguid+levelcode），一次 SQL 减少往返 */
    List<DgMomPtFgmJcsjwlxh> findComListByPairs(@Param("list") List<SsbjLevelPair> list);

    @Update("${sql}")
    void updateProcessRouteMxById(String sql);

    /** 批量更新工艺路线明细 MOMBY1，Oracle 建议每批不超过 1000 */
    void batchUpdateProcessRouteMxByIds(@Param("ids") List<String> ids);
}
