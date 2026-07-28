package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmComponentTemp;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomFgmComponentTempMapper extends BaseMapper<DgMomFgmComponentTemp> {



    @Select("${sql}")
    List<DgMomFgmComponentTemp> findTempComponentListWZL(String sql);
    @Update("update dgmomptdgfgmcomponenttemp set ISZL = ${iszl} where SSBJGUID in (${ssbjguids})  ")
    void batchUpdateZlStatue(@Param("iszl") int iszl,@Param("ssbjguids") String ssbjguids);


    //String UDA1C = "管段缺失已处理！！！";
    @Update("update dgmomptdgfgmcomponenttemp set UDA1C = #{UDA1C} where SSBJGUID in (${ssbjguids})  ")
    void batchUpdateGDStatue(@Param("UDA1C") String UDA1C,@Param("ssbjguids") String ssbjguids);

    //String UDA4C = "管屏数量与管屏下的管圈数量不一致情况已处理完毕！！！";
    @Update("update dgmomptdgfgmcomponenttemp set UDA4C = #{UDA4C} where SSBJGUID in (${ssbjguids})  ")
    void batchUpdateGPStatue(@Param("UDA4C") String UDA4C,@Param("ssbjguids") String ssbjguids);


    //String UDA2C = "管屏借用,借用同部件下的零件已处理完毕！！！";
    @Update("update dgmomptdgfgmcomponenttemp set UDA3C = #{UDA3C} where SSBJGUID in (${ssbjguids})  ")
    void batchUpdateGPJYStatue(@Param("UDA3C") String UDA3C,@Param("ssbjguids") String ssbjguids);


    @Select("${sql}")
    List<DgMomFgmComponentTemp> findComponentList(String sql);



    @Update("${sql333}")
    void batchUpdateLjlb(StringBuilder sql333);



    @Select(" SELECT  " +
            "   *   " +
            " FROM  " +
            "   DGMOMPTDGFGMCOMPONENTTEMP temp   " +
            " WHERE  " +
            "   temp.ISDELETE = '0'   " +
            "   AND temp.DRAWING LIKE '%.0%'   " +
            "   AND temp.DRAWING LIKE '%-0%'   " +
            "   AND temp.compcode LIKE '%MX%'   " +
            "   AND temp.SSBJGUID = #{ssbjguid} ")
    List<DgMomFgmComponentTemp> findTempComponentList(String ssbjguid);



    @Update("${sql}")
    void updateComponentTempSQL(String sql);
}
