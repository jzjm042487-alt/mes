package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmComponent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * @author fgm
 * @create 2023-06-10 17:33
 */
@Mapper
public interface DgMomFgmComponentMapper extends BaseMapper<DgMomFgmComponent> {



    @Select("${sql}")
    List<DgMomFgmComponent> findComponentList(String sql);

    @Update("update dgmomptdgfgmcomponent set UDA10 = #{uda10} where id in (${ids})  ")
    void batchUpdateComponentList(@Param("uda10") String uda10, @Param("ids") String ids);

    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListWZH(String sql);

    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListBySsbjguid(String sql);

    @Update("update dgmomptdgfgmcomponent set UDA9 = #{uda9} where SSBJGUID in (${ssbjguids})")
    void batchUpdateComponentList1(String uda9, String ssbjguids);

    @Select("${sql}")
    DgMomFgmComponent findComponentByLevelcode(String sql);

    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListByLevelcode(String sql);

    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListByDrawing(String toString);


    @Select("SELECT  " +
            "  max( SSBJBB ) AS SSBJBB   " +
            "FROM  " +
            "  DGMOMPTDGFGMCOMPONENT   " +
            "WHERE  " +
            "  DRAWING = #{drawing}   " +
            "  AND ISDELETE = 0  ")
    DgMomFgmComponent findComponentByDrawing(String drawing);

    @Update("${sql}")
    void batchUpdateComponentListGP(String toString);

    @Select("SELECT  " +
            "  ID,  " +
            "  COMPNAME,  " +
            "  DRAWING,  " +
            "  SEQNO,  " +
            "  ROUTELINE   " +
            "FROM  " +
            "  DGMOMPTDGFGMCOMPONENT   " +
            "WHERE  " +
            "  SSBJGUID = #{ssbjguid} AND ISDELETE = 0   " +
            "ORDER BY  " +
            "  ZJLXH")
    List<DgMomFgmComponent> findComponentListBySsbjId(String ssbjguid);
    @Select("${sql}")
    DgMomFgmComponent findComponentSumBySsbjguid(String sql);
    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListA(String sql);
    @Update("${sql}")
    void batchUpdateComponentListUda9(String sql);
    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListSql(String sql);
    @Select("${sql}")
    List<DgMomFgmComponent> findNextComponentByLevelcode(String sql);

    @Select("${sql}")
    List<DgMomFgmComponent> findComponentListByDrawing222(String sql);

    @Select("${sql}")
    DgMomFgmComponent finfMaxNewComponentList(String sql);

    @Select("SELECT * FROM DGMOMPTDGFGMCOMPONENT WHERE SSBJGUID = #{ssbjguid} AND DRAWING = #{drawing} AND SEQNO = #{seqno} AND ISDELETE = 0")
    DgMomFgmComponent findComponentBySsbjguidAndDrawingAndSeqno(@Param("ssbjguid") String ssbjguid, @Param("drawing") String drawing, @Param("seqno") String seqno);

    @Update("UPDATE DGMOMPTDGFGMCOMPONENT SET BENDREGION = #{bendRegionJson} WHERE ID = #{id}")
    int updateBendregion(@Param("id") String id, @Param("bendRegionJson") String bendRegionJson);
}
