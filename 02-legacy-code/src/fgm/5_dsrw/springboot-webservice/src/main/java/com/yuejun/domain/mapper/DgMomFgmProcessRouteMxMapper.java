package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRoute;
import com.yuejun.dgwebservice.bean.DgMomFgmProcessRouteMx;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-24 11:23
 */
@Mapper
public interface DgMomFgmProcessRouteMxMapper extends BaseMapper<DgMomFgmProcessRouteMx> {


    @Select("${sql}")
    List<DgMomFgmProcessRouteMx> findProcessRouteMxList(String sql);

    @Update("${sql}")
    void updateProcessRouteMxGs(String sql);
}
