package com.yuejun.domain.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomFgmPLMgykmx;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomFgmPLMgykmxMapper extends BaseMapper<DgMomFgmPLMgykmx> {


    @Select(" SELECT  " +
            "   GY.SSBJGUID,GY.SSBJBB,GY.BJTH SSBJDH,  " +
            "   GY.PARTLISTID LJQDID,  " +
            "   GYK.ID WJH,  " +
            "   GYKMX.*   " +
            " FROM  " +
            "   DGMOMPTMOMDGFGMPLMGYKMX GYKMX  " +
            "   LEFT JOIN DGMOMPTMOMDGFGMPLMGYK GYK ON GYKMX.PARENTID = GYK.ID  " +
            "   LEFT JOIN DGMOMPTMOMDGFGMPLMGY GY ON GYK.PARENTID = GY.ID   " +
            " WHERE  " +
            "   GYKMX.MOMDATASTATE = '0'   " +
            "   AND GYKMX.MOMBY1 = '未整理' " +
            "   AND SERIALNUMBER IS NOT NULL  " +
            "   AND GY.BJTH = #{drawing}   " +
            " ORDER BY  " +
            "   GYKMX.PARENTID,  " +
            "   TO_NUMBER( SERIALNUMBER, 99999999.9999 ) ")
    List<DgMomFgmPLMgykmx> findGylckMx(String drawing);


    @Update(" update DGMOMPTMOMDGFGMPLMGYKMX set MOMBY1 = '已整理' where id in (${id}) ")
    void updateYclStaue(String id);


    @Select(" SELECT  " +
            "   GY.SSBJGUID,GY.SSBJBB,GY.BJTH SSBJDH,  " +
            "   GY.PARTLISTID LJQDID,  " +
            "   GYK.ID WJH,  " +
            "   GYKMX.*   " +
            " FROM  " +
            "   DGMOMPTMOMDGFGMPLMGYKMX GYKMX  " +
            "   LEFT JOIN DGMOMPTMOMDGFGMPLMGYK GYK ON GYKMX.PARENTID = GYK.ID  " +
            "   LEFT JOIN DGMOMPTMOMDGFGMPLMGY GY ON GYK.PARENTID = GY.ID   " +
            " WHERE  " +
            "   GYKMX.MOMDATASTATE = '0'   " +
            "   AND GYKMX.MOMBY1 = '未整理'" +
            "   AND SERIALNUMBER IS NOT NULL  " +
            " ORDER BY  " +
            "   GYKMX.PARENTID,  " +
            "   TO_NUMBER( SERIALNUMBER, 99999999.9999 ) ")
    List<DgMomFgmPLMgykmx> findGylckMx111();
}
