package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRouteMx;
import com.yuejun.dgwebservice.bean.DgMomFgmWeldMain;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 焊缝主表
 * 记录的是谁和谁焊
 */
@Mapper
public interface DgMomFgmWeldMainMapper extends BaseMapper<DgMomFgmWeldMain> {

    @Select("${sql}")
    List<DgMomFgmWeldMain> findWeldInfoList(String sql);
}
