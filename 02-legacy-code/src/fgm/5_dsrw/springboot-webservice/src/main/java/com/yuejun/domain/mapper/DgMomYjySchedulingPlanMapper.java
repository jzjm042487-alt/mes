package com.yuejun.domain.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yuejun.dgwebservice.bean.DgMomYjySchedulingPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface DgMomYjySchedulingPlanMapper extends BaseMapper<DgMomYjySchedulingPlan> {




    @Select(" SELECT   " +
            "   pbjh.ID,   " +
            "   lin.MOMLINENAME,   " +
            "   pbjh.MOMCLASSES,   " +
            "   bzgl.MOMTEAMNAME,   " +
            "   max( gsp.NAME_CHS ) AS MOMUSERNAME,pbjh.MOMLINEMANAGEMEN    " +
            " FROM   " +
            "   DGMOMPTDGYJYSCHEDULINGPLAN pbjh   " +
            "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT lin ON pbjh.MOMLINEMANAGEMEN = lin.ID   " +
            "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = pbjh.momteam   " +
            "   LEFT JOIN DGMOMPTABOUTUSERS bu ON bzgl.id = bu.parentid   " +
            "   LEFT JOIN GSPUSER gsp ON gsp.id = bu.MOMEMPLOYEEID    " +
            " WHERE   " +
            "   pbjh.MOMDATASTATE = 0    " +
            "   AND lin.MOMDATASTATE = 0    " +
            "   AND bzgl.MOMDATASTATE = 0    " +
            //"   AND bu.MOMDATASTATE = 0    " +
            //"   AND pbjh.MOMBY2 = #{i}    " +
            "   AND ROWNUM <= ${count}    " +
            " GROUP BY   " +
            "   lin.MOMLINENAME,   " +
            "   pbjh.MOMCLASSES,   " +
            "   bzgl.MOMTEAMNAME,   " +
            "   pbjh.ID,pbjh.MOMLINEMANAGEMEN ")
    List<DgMomYjySchedulingPlan> findSchedulingPlanList(Integer count, int i);



    @Update(" update DGMOMPTDGYJYSCHEDULINGPLAN set MOMBY2 = null where id = #{id}")
    void updateSchedulingPlan(String id);



}
