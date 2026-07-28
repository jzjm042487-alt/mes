package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmBom;
import com.yuejun.dgwebservice.bean.DgMomFgmBzComponent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-14 17:00
 */
@Mapper
public interface DgMomFgmBomMapper  extends BaseMapper<DgMomFgmBom> {

    @Select("${sql}")
    DgMomFgmBom selectMaxLevels(String sql);

    @Select("${sql}")
    List<DgMomFgmBom> findDgMomFgmBomIsExit(String sql);

    @Update("${sql}")
    void updateBomInfo(String toString);

    @Select("${sql}")
    List<DgMomFgmBom> findDgMomFgmBomList(String sql);

    @Select("${sql}")
    DgMomFgmBom findDgMomFgmBomObject(String sql);

    @Select("${sql}")
    List<DgMomFgmBom> findBomList(String sql);

    @Update("update dgmomptdgfgmbom set MOMBY10 = #{momby10} where MOMBOMID  = #{bomids}  ")
    void updateBomState(String momby10, String bomids);


    @Update("${sql}")
    void deleteBom(String sql);

    @Select("${sql}")
    List<DgMomFgmBom> findBomInfoList(String sql);
}
