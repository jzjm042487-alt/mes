package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomYjyLineManagement;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomYjyLineManagementMapper  extends BaseMapper<DgMomYjyLineManagement> {


    @Select(" SELECT " +
            " GCGL.ID AS GCID, " +
            " GCGL.MOMFACTORYNAME_CHS AS FACTORYNAME, " +
            " LIN.ID, " +
            " LIN.MOMLINECODE, " +
            " LIN.MOMLINENAME,LIN.MOMLINEMETHOD  " +
            "FROM " +
            " DGMOMPTDGYJYLINEMANAGEMENT LIN " +
            " LEFT JOIN DGMOMPTGCJMHQYGZZXGL GZZX ON LIN.MOMWORKCENTERNAME = GZZX.ID " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL GCGL ON GCGL.ID = GZZX.MOMASSOCIATEDFACTORY  " +
            "WHERE " +
            " LIN.MOMDATASTATE = 0  " +
            " AND GZZX.MOMDATASTATE = 0  " +
            " AND GCGL.MOMDATASTATE = 0  " +
            " AND lin.MOMBY2 = #{lineStyle}  " +
            " AND ROWNUM <= ${count} ")
    List<DgMomYjyLineManagement> findLineManagementList(@Param("count") Integer count,@Param("lineStyle") int lineStyle);


    @Update(" update DGMOMPTDGYJYLINEMANAGEMENT set MOMBY2 = null where ID = #{id} ")
    void updateLineManagement(String id);
}
