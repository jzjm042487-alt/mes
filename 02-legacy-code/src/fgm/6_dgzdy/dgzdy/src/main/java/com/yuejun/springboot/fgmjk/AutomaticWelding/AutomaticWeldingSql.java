package com.yuejun.springboot.fgmjk.AutomaticWelding;

import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomComponentBatchOrder;
import com.yuejun.springboot.fgmjk.AssemblyPlan.DgMomScgl;
import com.yuejun.springboot.fgmjk.ExtensionPlan103.DgMomgllxwlglljpfbmx;
import com.yuejun.springboot.fgmjk.PartScheduling.DgMombjpcglcz;
import com.yuejun.springboot.fgmjk.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

public class AutomaticWeldingSql {





    public static StringBuilder findPartPlanListSql111(DgMomScgl dgmomscgl,String momby17) {
        StringBuilder sql = new StringBuilder(" SELECT  scgl.id," +
                "  scgl.MOMJOBNUMBER, " +
                "  scgl.MOMPARTSDRAWINGNUMBER, " +
                "  scgl.MOMPARTSDRAWINGNAME, " +
                "  scgl.MOMPROJECTPLAN AS SCROLLPLANDATESTR,NVL(scgl.MOMBY8,'0') as MOMBY1,scgl.momprojectname,nvl(momby10,'0') momby10   " +
                " FROM " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl " +
                //"  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER fpdd ON fpdd.PARTORDERPLANID = scgl.id  " +
                " WHERE " +
                "  scgl.HASDELETED = 0  " +
                //"  AND fpdd.HASDELETED = 0   " +
                "  AND scgl.HASCREATEBLANKING = 1  " +     //是否生成落料单订单-0: 未生成,1: 已生成,
                //"  AND fpdd.CDPANDXPSTAUE = 1 " +
//                " AND scgl.id = 'd5eee269-93d5-43a4-9753-a87bff73d1f6'" +
                "  ");

        if(StringUtils.isNotEmpty(momby17)){
            sql.append(" and momby17 = '"+momby17+"' ");
        }

        //查询条件封装
        if(dgmomscgl!=null){
            //工号
            if(!StringUtils.isNull(dgmomscgl.getMOMJOBNUMBER())){
                sql.append(" and scgl.MOMJOBNUMBER like '%"+dgmomscgl.getMOMJOBNUMBER()+"%' ");
            }
            //部件号
            if(!StringUtils.isNull(dgmomscgl.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+dgmomscgl.getMOMPARTSDRAWINGNUMBER()+"%' ");
            }
            //部件的生产状态
            if(!StringUtils.isNull(dgmomscgl.getMOMBY1())){
                sql.append(" and scgl.MOMBY8 = '"+dgmomscgl.getMOMBY1()+"' ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgmomscgl.getSCROLLPLANDATESTR1())){
                sql.append(" and TO_DATE(scgl.MOMPROJECTPLAN,'yyyy-MM-dd') >= TO_DATE('"+dgmomscgl.getSCROLLPLANDATESTR1()+""+"','yyyy-MM-dd')");
            }
            if(!StringUtils.isNull(dgmomscgl.getSCROLLPLANDATESTR2())){
                sql.append(" and TO_DATE(scgl.MOMPROJECTPLAN,'yyyy-MM-dd') <= TO_DATE('"+dgmomscgl.getSCROLLPLANDATESTR2()+""+"','yyyy-MM-dd')  ");
            }
            //年度
            if(!StringUtils.isNull(dgmomscgl.getSEARCHYEAR())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '"+dgmomscgl.getSEARCHYEAR()+"' ");
            }
            //月度
            if(!StringUtils.isNull(dgmomscgl.getSEARCHMONTH())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') = '"+dgmomscgl.getSEARCHMONTH()+"' ");
            }
        }

        sql.append(" order by scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER ");

        return sql;
    }

    public static StringBuilder findPartPlanListSql222(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT  scgl.id," +
                "  scgl.MOMJOBNUMBER, " +
                "  scgl.MOMPARTSDRAWINGNUMBER, " +
                "  scgl.MOMPARTSDRAWINGNAME, " +
                "  scgl.MOMPROJECTPLAN AS SCROLLPLANDATESTR,NVL(scgl.ASSEMBLYPLANSTATUS,'0') as ASSEMBLYPLANSTATUS,scgl.momprojectname  " +
                " FROM " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl " +
                " WHERE " +
                "  scgl.HASDELETED = 0  " +
                "  AND scgl.HASCREATEBLANKING = 1 " +
                "  and scgl.MOMBY7 = '1' " +  //已做计划编制
                "");
        //查询条件封装
        if(dgmomscgl!=null){
            //工号
            if(!StringUtils.isNull(dgmomscgl.getMOMJOBNUMBER())){
                sql.append(" and scgl.MOMJOBNUMBER like '%"+dgmomscgl.getMOMJOBNUMBER()+"%' ");
            }
            //部件号
            if(!StringUtils.isNull(dgmomscgl.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+dgmomscgl.getMOMPARTSDRAWINGNUMBER()+"%' ");
            }
            //部件的生产状态
            if(!StringUtils.isNull(dgmomscgl.getMOMBY1())){
                sql.append(" and scgl.MOMBY1 = '"+dgmomscgl.getMOMBY1()+"' ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgmomscgl.getSCROLLPLANDATESTR1())){
                sql.append(" and TO_DATE(scgl.MOMPROJECTPLAN,'yyyy-MM-dd') >= TO_DATE('"+dgmomscgl.getSCROLLPLANDATESTR1()+""+"','yyyy-MM-dd')");
            }
            if(!StringUtils.isNull(dgmomscgl.getSCROLLPLANDATESTR2())){
                sql.append(" and TO_DATE(scgl.MOMPROJECTPLAN,'yyyy-MM-dd') <= TO_DATE('"+dgmomscgl.getSCROLLPLANDATESTR2()+""+"','yyyy-MM-dd')  ");
            }
            //年度
            if(!StringUtils.isNull(dgmomscgl.getSEARCHYEAR())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '"+dgmomscgl.getSEARCHYEAR()+"' ");
            }
            //月度
            if(!StringUtils.isNull(dgmomscgl.getSEARCHMONTH())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') = '"+dgmomscgl.getSEARCHMONTH()+"' ");
            }
        }
        sql.append(" order by scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER ");
        return sql;
    }

    public static StringBuilder findPartPlanListSql(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT scgl.id," +
                "  scgl.MOMJOBNUMBER, " +
                "  scgl.MOMPARTSDRAWINGNUMBER, " +
                "  scgl.MOMPARTSDRAWINGNAME, " +
                "  TO_CHAR(scgl.SCROLLPLANDATE, 'YYYY-MM-DD HH24:MI:SS' ) AS SCROLLPLANDATESTR,NVL(scgl.ASSEMBLYPLANSTATUS,'0') as ASSEMBLYPLANSTATUS  " +
                " FROM " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER fpdd ON fpdd.PARTORDERPLANID = scgl.id  " +
                " WHERE " +
                "  scgl.HASDELETED = 0  AND fpdd.HASDELETED = 0   " +
                "  AND scgl.HASCREATEBLANKING = 1  AND fpdd.CDPANDXPSTAUE = 1 ");
        //查询条件封装
        if(dgmomscgl!=null){
            //工号
            if(!StringUtils.isNull(dgmomscgl.getMOMJOBNUMBER())){
                sql.append(" and scgl.MOMJOBNUMBER like '%"+dgmomscgl.getMOMJOBNUMBER()+"%' ");
            }
            //部件号
            if(!StringUtils.isNull(dgmomscgl.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+dgmomscgl.getMOMPARTSDRAWINGNUMBER()+"%' ");
            }
            //部件的生产状态
            if(!StringUtils.isNull(dgmomscgl.getMOMBY1())){
                sql.append(" and scgl.MOMBY1 = '"+dgmomscgl.getMOMBY1()+"' ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgmomscgl.getSCROLLPLANDATESTR1())){
                sql.append(" and scgl.SCROLLPLANDATE >= TO_DATE('"+dgmomscgl.getSCROLLPLANDATESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
            }
            if(!StringUtils.isNull(dgmomscgl.getSCROLLPLANDATESTR2())){
                sql.append(" and scgl.SCROLLPLANDATE <= TO_DATE('"+dgmomscgl.getSCROLLPLANDATESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
            }
        }

        return sql;
    }



    public static StringBuilder findGpOrderListSql(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ljdd.ID,   " +
                "   ljdd.BATCHNO,   " +
                "   ljdd.QTY,   " +
                "   ljdd.FINISHQTY,   " +
                "   ljdd.BEGINDATE,   " +
                "   ljdd.ENDDATE,   " +
                "   ord.JOBNUMBER MOMJOBNUMBER,   " +
                "   ord.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER,   " +
                "   ord.COMPONENTDRAWINGNAME COMPNAME ,   " +
                "   ord.COMPONENTDRAWINGNUMBER DRAWING,   " +
                "   ljdd.PARTTYPEID,   " +
                "   ljdd.TUBEPANEL,   " +
                "   ljdd.WORKGROUPID,   " +
                "   ljdd.TUBEPANELLV,   " +
                "   ljdd.COMPONENTGID,   " +
                "   ljdd.PARTORDERPLANID,   " +
                "   ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,   " +
                "   ljdd.COMPONENTORDERID,   " +
                "   ord.PARTORDERPLANID,   " +
                "   ljdd.CDPANDXPSTAUE,   " +
                "   ljdd.MOMLEVELCODECJ,ljdd.MOMBY10    " +
                " FROM   " +
                "   DGMOMPTCOMPONENTBATCHORDER ljdd   " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID    " +
                " WHERE   " +
                "   ljdd.HASDELETED = '0'    " +
                "    AND ord.HASDELETED = 0  "+
                "   AND ord.COMPONENTTYPE = '0'    " +
                "   AND ord.HASSCREENORDER = '1'    " +
                "   ");

        //部件ID
        if(StringUtils.isNotEmpty(dgmomscgl.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        }


        if(StringUtils.isNotEmpty(dgmomscgl.getCDPANDXPSTAUE())){
            sql.append(" and ljdd.CDPANDXPSTAUE = '"+dgmomscgl.getCDPANDXPSTAUE()+"'  ");
        }



        sql.append("  ORDER BY TRIM( REGEXP_SUBSTR(  ord.COMPONENTDRAWINGNUMBER, '[^-]+', 1, 1 ) ),    " +
                "    TO_NUMBER( TRIM( REGEXP_SUBSTR(  ord.COMPONENTDRAWINGNUMBER, '[^-]+', 1, 2 ) ), '9999' ),    " +
                "    ljdd.BATCHNO  ");

        return sql;
    }


    public static StringBuilder findGpOrderListSqlJHBZ(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ljdd.ID,   " +
                "   ljdd.BATCHNO,   " +
                "   ljdd.QTY,   " +
                "   ljdd.FINISHQTY,   " +
                "   ljdd.BEGINDATE,   " +
                "   ljdd.ENDDATE,   " +
                "   ord.JOBNUMBER MOMJOBNUMBER,   " +
                "   ord.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER,   " +
                "   ord.COMPONENTDRAWINGNAME COMPNAME ,   " +
                "   ord.COMPONENTDRAWINGNUMBER DRAWING,   " +
                "   ljdd.PARTTYPEID,   " +
                "   ljdd.TUBEPANEL,   " +
                "   ljdd.WORKGROUPID,   " +
                "   ljdd.TUBEPANELLV,   " +
                "   ljdd.COMPONENTGID,   " +
                "   ljdd.PARTORDERPLANID,   " +
                "   ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,   " +
                "   ljdd.COMPONENTORDERID,   " +
                "   ord.PARTORDERPLANID,   " +
                "   ljdd.CDPANDXPSTAUE,   " +
                "   ljdd.MOMLEVELCODECJ    " +
                " FROM   " +
                "   DGMOMPTCOMPONENTBATCHORDER ljdd   " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID    " +
                " WHERE   " +
                "   ljdd.HASDELETED = '0'    " +
                "    AND ord.HASDELETED = 0  "+
                "   AND ord.COMPONENTTYPE = '0'    " +
                "   AND ord.HASSCREENORDER = '1' " +
                "   and CDPANDXPSTAUE = '1'    " +
                "   ");

        //部件ID
        if(StringUtils.isNotEmpty(dgmomscgl.getID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getID()+"'  ");
        }
        sql.append("  ORDER BY TRIM( REGEXP_SUBSTR(  ord.COMPONENTDRAWINGNUMBER, '[^-]+', 1, 1 ) ),    " +
                "    TO_NUMBER( TRIM( REGEXP_SUBSTR(  ord.COMPONENTDRAWINGNUMBER, '[^-]+', 1, 2 ) ), '9999' ),    " +
                "    ljdd.BATCHNO  ");
        return sql;
    }


    public static StringBuilder findGpOrderListSql555(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
//                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY    " +
//                "    ljdd.BEGINDATE,    " +
//                "    ljdd.ENDDATE,    " +
//                "    bjjh.MOMJOBNUMBER,    " +
//                "    bjjh.MOMPROJECTNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
//                "    com.DRAWING,    " +
//                "    com.COMPNAME,    " +
//                "    ljdd.PARTTYPEID,    " +
//                "    ljdd.TUBEPANEL,    " +
//                "    ljdd.WORKGROUPID,    " +
//                "    ljdd.TUBEPANELLV,    " +
//                "    ljdd.COMPONENTGID,    " +
//                "    ljdd.PARTORDERPLANID,    " +
//                "    bzgl.MOMTEAMNAME,    " +
//                "    bjlx.MOMGRADE,    " +
//                "    gplx.MOMGRADE AS gplx,    " +
//                "    gpdj.MOMTEMPLATENAME,    " +
//                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS," +
//                "    ljdd.COMPONENTORDERID,ord.PARTORDERPLANID," +
//                "    ljdd.CDPANDXPSTAUE,ljdd.momlevelcodecj     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0 AND ord.COMPONENTTYPE = 0     " +
                "    AND com.ISDELETE = 0     " +
                "    AND ord.HASSCREENORDER = 1  "+
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' "+
                "     ");

        //部件ID
        if(StringUtils.isNotEmpty(dgmomscgl.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        }


        if(StringUtils.isNotEmpty(dgmomscgl.getCDPANDXPSTAUE())){
            sql.append(" and ljdd.CDPANDXPSTAUE = '"+dgmomscgl.getCDPANDXPSTAUE()+"'  ");
        }


        return sql;
    }


    public static StringBuilder findGpOrderListSqlYH(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
//              "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
//                "    ljdd.BEGINDATE,    " +
//                "    ljdd.ENDDATE,    " +
//                "    bjjh.MOMJOBNUMBER,    " +
//                "    bjjh.MOMPROJECTNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
//                "    com.DRAWING,    " +
//                "    com.COMPNAME,    " +
//                "    ljdd.PARTTYPEID,    " +
//                "    ljdd.TUBEPANEL,    " +
//                "    ljdd.WORKGROUPID,    " +
//                "    ljdd.TUBEPANELLV,    " +
//                "    ljdd.COMPONENTGID,    " +
//                "    ljdd.PARTORDERPLANID,    " +
//                "    bzgl.MOMTEAMNAME,    " +
//                "    bjlx.MOMGRADE,    " +
//                "    gplx.MOMGRADE AS gplx,    " +
//                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,"+
                "    ljdd.COMPONENTORDERID,"+
//                     ord.PARTORDERPLANID,
                "    ljdd.CDPANDXPSTAUE "+
//                     ljdd.momlevelcodecj     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
//                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ord.HASDELETED = 0  "+
//                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
//                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
//                "    AND bjjh.HASDELETED = 0 " +
                "    AND ord.COMPONENTTYPE = 0     " +
                "    AND com.ISDELETE = 0     " +
                "    AND ord.HASSCREENORDER = 1  "+
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' "+

                "     ");
        //部件ID
        if(StringUtils.isNotEmpty(dgmomscgl.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        }

        return sql;
    }

    public static StringBuilder findGpOrderListSqlYHAll(String batchorderids) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ljdd.ID,   " +
                "   ljdd.QTY,   " +
                "   ljdd.FINISHQTY,   " +
                "   ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,   " +
                "   ljdd.COMPONENTORDERID,   " +
                "   ljdd.CDPANDXPSTAUE,   " +
                "   ljdd.PARTORDERPLANID,ljdd.momby10    " +
                "FROM   " +
                "   DGMOMPTCOMPONENTBATCHORDER ljdd   " +
                "      " +
                "WHERE   " +
                "   ljdd.HASDELETED = '0'    " +
                "   AND ljdd.COMPONENTORDERID in ("+StringUtils.conversionDataForIn(batchorderids)+")  ");
        return sql;
    }

    public static StringBuilder findGpOrderListSqlYHAll_111(String partorderplanid) {

        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  ord.ID   " +
                "FROM  " +
                "  DGMOMPTCOMPONENTORDER ord   " +
                "WHERE  " +
                "  ord.HASDELETED = '0'   " +
                "  AND ord.PARTORDERPLANID IN " +
                " ( "+StringUtils.conversionDataForIn(partorderplanid)+" )   " +
                "  AND ord.COMPONENTTYPE = '0'   " +
                "  AND ord.HASSCREENORDER = '1'   " +
//              "  AND REGEXP_LIKE(ord.COMPONENTDRAWINGNAME,'管屏') "+
                "     ");
        return sql;
    }

    public static StringBuilder findGpOrderListSqlYHAll_222(String sql) {
        sql = " SELECT * FROM (" + sql;
        sql += ") aaa WHERE ord.JOBNUMBER = aaa.MOMJOBNUMBER AND ord.PARTSDRAWINGNUMBER = aaa.MOMPARTSDRAWINGNUMBER ";
        StringBuilder sql1 = new StringBuilder(" SELECT  " +
                "  ord.ID   " +
                "FROM  " +
                "  DGMOMPTCOMPONENTORDER ord   " +
                "WHERE  " +
                "  EXISTS ("+sql+")"+
                "  and ord.HASDELETED = 0   " +
                "  AND ord.COMPONENTTYPE = 0   " +
                "  AND ord.HASSCREENORDER = 1   " +
                "  AND REGEXP_LIKE(ord.COMPONENTDRAWINGNAME,'管屏') "+
                "     ");
        return sql1;
    }

    public static StringBuilder findGpOrderListSqlYHAll_333(String sql) {
        sql = " SELECT * FROM (" + sql;
        sql += ") aaa WHERE ord.JOBNUMBER = aaa.MOMJOBNUMBER AND ord.PARTSDRAWINGNUMBER = aaa.MOMPARTSDRAWINGNUMBER ";
        StringBuilder sql1 = new StringBuilder(" SELECT  " +
                "  ord.ID   " +
                "FROM  " +
                "  DGMOMPTCOMPONENTORDER ord   " +
                "WHERE  " +
                "  EXISTS ("+sql+")"+
                "  and ord.HASDELETED = 0   " +
                "  AND ord.COMPONENTTYPE = 0   " +
                "  AND ord.HASSCREENORDER = 1   " +
                "  AND REGEXP_LIKE(ord.COMPONENTDRAWINGNAME,'管屏') "+
                "     ");
        return sql1;
    }
    public static StringBuilder findGpOrderListSql111(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ljdd.id,   " +
                "   ljdd.momlevelcodecj    " +
                "FROM   " +
                "   DGMOMPTCOMPONENTBATCHORDER ljdd   " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID    " +
                "WHERE   " +
                "   ljdd.HASDELETED = '0'    " +
                "    AND ord.HASDELETED = 0  "+
                "   AND ord.COMPONENTTYPE = '0'    " +
                "   AND ord.HASSCREENORDER = '1'  ");
        //部件ID
        if(StringUtils.isNotEmpty(dgmomscgl.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        }
        return sql;
    }

    public static StringBuilder findCdpOrderListSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                //"    and ord.MOMHANDWELDING IS NULL     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0     " +
                "    AND ord.LJLB  = '次大屏'  "+
                "     ");
        //管屏ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+dgMomComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }
        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ");
        return sql;
    }

    public static StringBuilder findCdpAndXPOrderListSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                //"    and ord.MOMHANDWELDING IS NULL     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0     " +
                "    AND ord.LJLB  in ('次大屏','小屏')   "+
                "     ");
        //管屏ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+dgMomComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }
        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ");
        return sql;
    }

    public static StringBuilder findCdpOrderLisByPartIDtSql(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION," +
                "    NVL(ljdd.momby7,'0') momby7," +
                "    ljdd.momby9     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) = 8 " +
                "    and ljdd.momby10 = 'AB'  " +
                "    AND ord.LJLB  = '次大屏'    " +
                "     ");

        if(StringUtils.isNotEmpty(dgmomscgl.getPARTORDERPLANID())){
            sql.append(" and ord.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        }
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ  ");
        return sql;
    }




    public static StringBuilder findCdpOrderLisByPartIDtSql_ZDH(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
                "    TO_NUMBER(zdh.MOMDEMANDQTY, 9999) AS QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION," +
                "    NVL(ZDH.momby7,'0') momby7," +
                "    ZDH.momby8 as momby9,ZDH.ID AS  ZDHID    " +
                " FROM    " +
                "    DGMOMPTDGMOMGLFGMZDHEWB ZDH " +
                "    LEFT JOIN DGMOMPTCOMPONENTBATCHORDER ljdd ON ljdd.ID = ZDH.MOMCOMPONENTORDERID    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0 " +
                "    AND ZDH.MOMDATASTATE = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) = 8 " +
                "    and ljdd.momby10 = 'AB'  " +
                "    AND ord.LJLB  = '次大屏'    " +
                "     ");

        if(StringUtils.isNotEmpty(dgmomscgl.getPARTORDERPLANID())){
            sql.append(" and ord.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        }
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ,ljdd.ID  ");
        return sql;
    }




    public static StringBuilder findXpOrderLisByCdpIDSql(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION,ord.TUBENUM       " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) > 8 " +
                "    and ljdd.momby10 = 'AB'    " +
                "    AND ord.LJLB  = '小屏'  "+
                "     ");
        if(StringUtils.isNotEmpty(dgmomscgl.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+dgmomscgl.getCOMPONENTORDERID()+"'  ");
        }
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ  ");
        return sql;
    }



    public static StringBuilder findXpOrderLisByCdpIDSqlIDs(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM,ord.MERGELENGTH," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION,ord.TUBENUM       " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) > 8 " +
                "    and ljdd.momby10 = 'AB'    " +
                "    AND ord.LJLB  = '小屏'  "+
                "     ");
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getID())){
            sql.append(" and ord.COMPONENTORDERPID in  ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+")  ");
        }
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ  ");
        return sql;
    }

    public static StringBuilder findXpOrderLisByXpIDSql(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION,ord.TUBENUM,ljdd.MOMLEVELCODECJ,       " +
                "    NVL(ljdd.momby7,'0') momby7," +
                "    ljdd.momby9     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) = 8 " +
                "    and ljdd.momby10 = 'AB'    " +
                "    AND ord.LJLB  = '小屏'  "+
                "     ");
//        if(StringUtils.isNotEmpty(dgmomscgl.getCOMPONENTORDERID())){
//            sql.append(" and ord.COMPONENTORDERPID = '"+dgmomscgl.getCOMPONENTORDERID()+"'  ");
//        }
        sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ  ");
        return sql;
    }



    public static StringBuilder findXpOrderLisByXpIDSql_ZDH(DgMomScgl dgmomscgl) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
                "    TO_NUMBER(zdh.MOMDEMANDQTY, 9999) AS QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION,ord.TUBENUM,ljdd.MOMLEVELCODECJ,       " +
                "    NVL(ZDH.momby7,'0') momby7," +
                "    ZDH.momby8 as momby9 ,ZDH.ID zdhid     " +
                " FROM    " +
                "    DGMOMPTDGMOMGLFGMZDHEWB ZDH  " +
                "    LEFT JOIN DGMOMPTCOMPONENTBATCHORDER ljdd ON ljdd.ID = ZDH.MOMCOMPONENTORDERID     " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0 " +
                "    AND ZDH.MOMDATASTATE = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) = 8 " +
                "    and ljdd.momby10 = 'AB'    " +
                "    AND ord.LJLB  = '小屏'  "+
                "     ");
//        if(StringUtils.isNotEmpty(dgmomscgl.getCOMPONENTORDERID())){
//            sql.append(" and ord.COMPONENTORDERPID = '"+dgmomscgl.getCOMPONENTORDERID()+"'  ");
//        }
        sql.append(" and ljdd.PARTORDERPLANID = '"+dgmomscgl.getPARTORDERPLANID()+"'  ");
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ,ljdd.ID  ");
        return sql;
    }


    public static StringBuilder findCdpOrderListSql222(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID   " +
//                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
//                "    ljdd.FINISHQTY,    " +
//                "    ljdd.BEGINDATE,    " +
//                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
//                "    bjjh.MOMJOBNUMBER,    " +
//                "    bjjh.MOMPROJECTNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
//                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
//                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
//                "    ljdd.PARTTYPEID,    " +
//                "    ljdd.TUBEPANEL,    " +
//                "    ljdd.WORKGROUPID,    " +
//                "    ljdd.TUBEPANELLV,    " +
//                "    ljdd.COMPONENTGID,    " +
//                "    ljdd.PARTORDERPLANID,    " +
//                "    bzgl.MOMTEAMNAME,    " +
//                "    bjlx.MOMGRADE,    " +
//                "    gplx.MOMGRADE AS gplx,    " +
//                "    gpdj.MOMTEMPLATENAME,    " +
//                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
//                "    ord.TUBELENGTH as LENGTHNUM," +
//                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
//                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
//                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                //"    and ord.MOMHANDWELDING IS NULL     " +
//                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
//                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
//                "    AND bjjh.HASDELETED = 0    " +
//                "    AND com.ISDELETE = 0     " +
                "    AND ord.LJLB = '次大屏'  "+
                "     ");
        //管屏ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+dgMomComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }
        sql.append(" and rownum = 1 ");
        //sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ");
        return sql;
    }

    public static StringBuilder findCdpOrderListSqlYH(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    count(1)    " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
//                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                " WHERE    " +
                "      ljdd.HASDELETED = 0 " +
//                "      AND com.ISDELETE = 0     " +
                "      AND ord.LJLB = '次大屏'  "+
                "     ");
        //管屏ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+dgMomComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }
        return sql;
    }

    public static StringBuilder findXpOrderListSql(DgMomComponentBatchOrder momComponentBatchOrder) {

        StringBuilder sql = new StringBuilder("SELECT distinct *  FROM ( SELECT   " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR,   " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,TO_CHAR(ord.TUBENUM) as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                //"    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON  instr(ljdd.COMPONENTORDERIDS,ord.ID) > 0 "+
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID   "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0     " +
                "    AND ord.LJLB = '小屏' "+
                "     ");
        //管屏ID
        if(StringUtils.isNotEmpty(momComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+momComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }
        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ) ");
        return sql;
    }

    public static StringBuilder findXpOrderListSqlYH(DgMomComponentBatchOrder momComponentBatchOrder) {
        StringBuilder sql = new StringBuilder("SELECT distinct *  FROM ( SELECT   " +
                "    ljdd.ID   " +
//                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
//                "    ljdd.FINISHQTY,    " +
//                "    ljdd.BEGINDATE,    " +
//                "    ljdd.ENDDATE AS ENDDATESTR,   " +
//                "    bjjh.MOMJOBNUMBER,    " +
//                "    bjjh.MOMPROJECTNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
//                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
//                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
//                "    ljdd.PARTTYPEID,    " +
//                "    ljdd.TUBEPANEL,    " +
//                "    ljdd.WORKGROUPID,    " +
//                "    ljdd.TUBEPANELLV,    " +
//                "    ljdd.COMPONENTGID,    " +
//                "    ljdd.PARTORDERPLANID,    " +
//                "    bzgl.MOMTEAMNAME,    " +
//                "    bjlx.MOMGRADE,    " +
//                "    gplx.MOMGRADE AS gplx,    " +
//                "    gpdj.MOMTEMPLATENAME,    " +
//                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,TO_CHAR(ord.TUBENUM) as PPXS," +
//                "    ord.TUBELENGTH as LENGTHNUM," +
//                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                //"    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON  instr(ljdd.COMPONENTORDERIDS,ord.ID) > 0 "+
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON  ljdd.COMPONENTORDERID = ord.ID "+
//                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ord.HASDELETED = 0  "+
//                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
//                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
//                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0     " +
                "    AND ord.LJLB = '小屏' "+
                "     ");

        sql.append(" and ljdd.momlevelcodecj is null  ");

        //管屏ID
        if(StringUtils.isNotEmpty(momComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+momComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }

        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ) ");
        return sql;
    }

    public static StringBuilder findXpOrderListSqlYH555(DgMomComponentBatchOrder momComponentBatchOrder) {
        StringBuilder sql = new StringBuilder("SELECT " +
                "  DISTINCT " +
                "  ljdd.ID  " +
                "FROM " +
                "  DGMOMPTCOMPONENTBATCHORDER ljdd " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "WHERE " +
                "  ljdd.HASDELETED = 0  " +
                "    AND ord.HASDELETED = 0  "+
                "  AND ljdd.momlevelcodecj IS NULL  " +
                "  AND ord.LJLB = '小屏'");
        //管屏ID
        if(StringUtils.isNotEmpty(momComponentBatchOrder.getCOMPONENTORDERID())){
            sql.append(" and ord.COMPONENTORDERPID = '"+momComponentBatchOrder.getCOMPONENTORDERID()+"'  ");
        }

        return sql;
    }

    public static StringBuilder findFpScddOrderListSql(String s) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR,   " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,TO_CHAR(ord.TUBENUM) as PPXS     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                //"    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON  instr(ljdd.COMPONENTORDERIDS,ord.ID) > 0 "+
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON  ljdd.COMPONENTORDERID = ord.ID "+


                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 and ljdd.ID = '"+s+"'     " +
                "     ");

        return sql;
    }

    public static StringBuilder findPgdInfo(String s) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  dis.ID, " +
                "  dis.QTY, " +
                "  batch.WORKGROUPID," +
                "  batch.COMPONENTGID as MATERIALID,batch.ENDDATE as ENDDATESTR  " +
                "FROM " +
                "  DGMOMPTDISPATCHORDER dis " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON dis.BATCHCOMPONENTORDERID = batch.ID  " +
                "WHERE " +
                "  dis.HASDELETED = 0  " +
                "  AND batch.HASDELETED = 0  " +
                "  AND dis.ID = '"+s+"' ");
        return sql;
    }

    public static StringBuilder updateScFpbSql(String fpbIds, DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        StringBuilder sql = new StringBuilder(" UPDATE " +
                " DGMOMPTCOMPONENTBATCHORDER " +
                " SET " +
                " WORKGROUPID = '"+dgMomComponentBatchOrder.getWORKGROUPID()+"'," +
                " ENDDATE = '"+dgMomComponentBatchOrder.getENDDATESTR()+"'," +
                " BEGINDATE = '"+timeFormat.format(new Date())+"', " +
                " CDPANDXPSTAUE = '1' "+
                " WHERE ID IN ("+StringUtils.conversionDataForIn(fpbIds)+")  ");
        return sql;
    }



    public static StringBuilder updateScFpbSql111(DgMomComponentBatchOrder dgMomComponentBatchOrder,String kua) {
        SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        StringBuilder sql = new StringBuilder(" UPDATE " +
                " DGMOMPTCOMPONENTBATCHORDER " +
                " SET " +
                //" WORKGROUPID = '"+dgMomComponentBatchOrder.getWORKGROUPID()+"'," +
                " ENDDATE = '"+dgMomComponentBatchOrder.getENDDATESTR()+"'," +
                " BEGINDATE = '"+timeFormat.format(new Date())+"', " +
                " CDPANDXPSTAUE = '1',MOMBY10 = '"+kua+"' "+
                " WHERE ID = '"+dgMomComponentBatchOrder.getID()+"'  ");
        return sql;
    }


    public static StringBuilder toSaveZdhSql(DgMomFgmzdhewb dgMomFgmzdhewb) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMZDHEWB " +
                "  (ID,MOMCOMPONENTORDERID,MOMDATASTATE," +
                "   MOMDEMANDQTY,MOMDISPATCHINGGROUP,MOMLEADTIME," +
                "   MOMPARTORDERID,MOMPLANSTARTTIME,MOMCREATEEDIT_CREATEDBY," +
                "   MOMCREATEEDIT_CREATEDON,MOMBY10,MOMBY9,WORKCENTER,MOMCOMPONENTORDERIDP,MOMBY6) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateGpSql(String gpIdss) {

        StringBuilder sql = new StringBuilder(" UPDATE " +
                " DGMOMPTCOMPONENTBATCHORDER " +
                " SET " +
                " CDPANDXPSTAUE = '1' "+
                " WHERE ID IN ("+StringUtils.conversionDataForIn(gpIdss)+")  ");
        return sql;
    }

    public static StringBuilder updateBatchOrderSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" update dgmomptcomponentbatchorder " +
                " set momlevelcodecj = '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"' " +
                " where id = '"+dgMomComponentBatchOrder.getID()+"'   ");
        return sql;
    }

    public static StringBuilder findGpAndCdpAndXpOrderSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  ljdd.ID,  " +
                "  ljdd.BATCHNO,  " +
                "  ljdd.QTY,  " +
                "  ljdd.FINISHQTY,  " +
                "  ljdd.BEGINDATE,  " +
                "  ljdd.ENDDATE AS ENDDATESTR,  " +
                "  bjjh.MOMJOBNUMBER,  " +
                "  bjjh.MOMPROJECTNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "  ord.COMPONENTDRAWINGNUMBER AS DRAWING,  " +
                "  ord.COMPONENTDRAWINGNAME AS COMPNAME,  " +
                "  ljdd.PARTTYPEID,  " +
                "  ljdd.TUBEPANEL,  " +
                "  ljdd.WORKGROUPID,  " +
                "  ljdd.TUBEPANELLV,  " +
                "  ljdd.COMPONENTGID,  " +
                "  ljdd.PARTORDERPLANID,  " +
                "  bzgl.MOMTEAMNAME,  " +
                "  bjlx.MOMGRADE,  " +
                "  gplx.MOMGRADE AS gplx,  " +
                "  gpdj.MOMTEMPLATENAME,  " +
                "  ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,  " +
                "  ljdd.COMPONENTORDERID,  " +
                "  ord.MOMBY10 AS PPXS,  " +
                "  ljdd.LENGTHNUM,  " +
                "  NVL( ljdd.CDPANDXPSTAUE, '0' ) AS CDPANDXPSTAUE,  " +
                "  ljdd.momlevelcodecj,ljdd.LJLB,bzgl.MOMTEAMNAME,ljdd.momby8    " +
                "FROM  " +
                "  DGMOMPTCOMPONENTBATCHORDER ljdd  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV   " +
                "WHERE  " +
                "  ljdd.HASDELETED = 0   " +
                "    AND ord.HASDELETED = 0  "+
                "  AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )   " +
                "  AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )   " +
                "  AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )   " +
                "  AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )   " +
                "  AND bjjh.HASDELETED = 0   " +
                "  AND com.ISDELETE = 0   " +
                "  AND ljdd.ID IN ( SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch " +
                " WHERE batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"' " +
                "  AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%' " +
                "  AND batch.MOMLEVELCODECJ != '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"' )   " +
                "  and ljdd.ID NOT IN (SELECT  " +
                "    batch.ID   " +
                " FROM  " +
                " DGMOMPTCOMPONENTBATCHORDER batch   " +
                " WHERE  " +
                " batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'   " +
                " AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%'   " +
                " AND LENGTH(batch.MOMLEVELCODECJ) = 12  " +
                " AND batch.LJLB = '次大屏') "+
                " and ljdd.CDPANDXPSTAUE = '1'  "+
                " ORDER BY  " +
                "  ljdd.MOMLEVELCODECJ  ");
        return sql;
    }


    public static StringBuilder findGpAndCdpAndXpOrderSql222(String partorderplanid,String sql_zd) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "   ljdd.ID,  " +
                "   ljdd.BATCHNO,  " +
                "   ljdd.QTY,  " +
                "   ljdd.FINISHQTY,  " +
                "   ljdd.BEGINDATE,  " +
                "   ljdd.ENDDATE AS ENDDATESTR,  " +
                "   bjjh.MOMJOBNUMBER,  " +
                "   bjjh.MOMPROJECTNAME,  " +
                "   bjjh.MOMPARTSDRAWINGNAME,  " +
                "   bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "   ord.COMPONENTDRAWINGNUMBER AS DRAWING,  " +
                "   ord.COMPONENTDRAWINGNAME AS COMPNAME,  " +
                "   ljdd.PARTTYPEID,  " +
                "   ljdd.TUBEPANEL,  " +
                "   ljdd.WORKGROUPID,  " +
                "   ljdd.TUBEPANELLV,  " +
                "   ljdd.COMPONENTGID,  " +
                "   ljdd.PARTORDERPLANID,  " +
                "   bzgl.MOMTEAMNAME,  " +
                "   bjlx.MOMGRADE,  " +
                "   gplx.MOMGRADE AS gplx,  " +
                "   gpdj.MOMTEMPLATENAME,  " +
                "   ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,  " +
                "   ljdd.COMPONENTORDERID,  " +
                "   ord.MOMBY10 AS PPXS,  " +
                "   ljdd.LENGTHNUM,  " +
                "   NVL( ljdd.CDPANDXPSTAUE, '0' ) AS CDPANDXPSTAUE,  " +
                "   ljdd.momlevelcodecj,  " +
                "   ljdd.LJLB,  " +
                "   bzgl.MOMTEAMNAME,  " +
                "   ljdd.momby8   " +
                "FROM  " +
                "   DGMOMPTCOMPONENTBATCHORDER ljdd  " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID  " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id  " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV   " +
                "WHERE  " +
                "   ljdd.HASDELETED = 0   " +
                "   AND ord.HASDELETED = 0  "+
                "   AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )   " +
                "   AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )   " +
                "   AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )   " +
                "   AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )   " +
                "   AND bjjh.HASDELETED = 0   " +
                "   AND com.ISDELETE = 0   " +
                "   AND ljdd.ID IN ( SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch WHERE " +
                " batch.PARTORDERPLANID = '"+partorderplanid+"' AND ("+sql_zd+") )   " +
                "   AND ljdd.MOMLEVELCODECJ IS NOT NULL   " +
                "   AND LENGTH( ljdd.MOMLEVELCODECJ ) != 4   " +
                "   AND ljdd.ID NOT IN (  " +
                "   SELECT  " +
                "      batch.ID   " +
                "   FROM  " +
                "      DGMOMPTCOMPONENTBATCHORDER batch   " +
                "   WHERE  " +
                "      batch.PARTORDERPLANID = '"+partorderplanid+"'   " +
                "      AND LENGTH( batch.MOMLEVELCODECJ ) = 12   " +
                "      AND batch.LJLB = '次大屏'   " +
                "   )   " +
                "   AND ljdd.CDPANDXPSTAUE = '1'   " +
                "ORDER BY  " +
                "   ljdd.MOMLEVELCODECJ ");


        return sql;
    }

    public static StringBuilder findGpAndCdpAndXpOrderSqlfff(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  ljdd.ID,  " +
                "  ljdd.BATCHNO,  " +
                "  ljdd.QTY,  " +
                "  ljdd.FINISHQTY,  " +
                "  ljdd.BEGINDATE,  " +
                "  ljdd.ENDDATE AS ENDDATESTR,  " +
                "  bjjh.MOMJOBNUMBER,  " +
                "  bjjh.MOMPROJECTNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "  ord.COMPONENTDRAWINGNUMBER AS DRAWING,  " +
                "  ord.COMPONENTDRAWINGNAME AS COMPNAME,  " +
                "  ljdd.PARTTYPEID,  " +
                "  ljdd.TUBEPANEL,  " +
                "  ljdd.WORKGROUPID,  " +
                "  ljdd.TUBEPANELLV,  " +
                "  ljdd.COMPONENTGID,  " +
                "  ljdd.PARTORDERPLANID,  " +
                "  bzgl.MOMTEAMNAME,  " +
                "  bjlx.MOMGRADE,  " +
                "  gplx.MOMGRADE AS gplx,  " +
                "  gpdj.MOMTEMPLATENAME,  " +
                "  ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,  " +
                "  ljdd.COMPONENTORDERID,  " +
                "  ord.MOMBY10 AS PPXS,  " +
                "  ljdd.LENGTHNUM,  " +
                "  NVL( ljdd.CDPANDXPSTAUE, '0' ) AS CDPANDXPSTAUE,  " +
                "  ljdd.momlevelcodecj,ljdd.LJLB,bzgl.MOMTEAMNAME,ljdd.momby8    " +
                "FROM  " +
                "  DGMOMPTCOMPONENTBATCHORDER ljdd  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV   " +
                "WHERE  " +
                "  ljdd.HASDELETED = 0   " +
                "   AND ord.HASDELETED = 0  "+
                "  AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )   " +
                "  AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )   " +
                "  AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )   " +
                "  AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )   " +
                "  AND bjjh.HASDELETED = 0   " +
                "  AND com.ISDELETE = 0   " +
                "  AND ljdd.ID IN ( SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch " +
                " WHERE batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"' " +
                "  AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%' " +
                "  AND batch.MOMLEVELCODECJ != '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"' )   " +
                "  and ljdd.ID NOT IN (SELECT  " +
                "    batch.ID   " +
                " FROM  " +
                " DGMOMPTCOMPONENTBATCHORDER batch   " +
                " WHERE  " +
                " batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'   " +
                " AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%'   " +
                " AND LENGTH(batch.MOMLEVELCODECJ) = 12  " +
                " AND batch.LJLB = '次大屏') "+
                //" and ljdd.CDPANDXPSTAUE = '1'  "+
                " ORDER BY  " +
                "  ljdd.MOMLEVELCODECJ  ");
        return sql;
    }


    public static StringBuilder findGpAndCdpAndXpOrderSqlAll(DgMomComponentBatchOrder dgMomComponentBatchOrder) {

        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  ljdd.ID,  " +
                "  ljdd.BATCHNO,  " +
                "  ljdd.QTY,  " +
                "  ljdd.FINISHQTY,  " +
                "  ljdd.BEGINDATE,  " +
                "  ljdd.ENDDATE AS ENDDATESTR,  " +
                "  bjjh.MOMJOBNUMBER,  " +
                "  bjjh.MOMPROJECTNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "  ord.COMPONENTDRAWINGNUMBER AS DRAWING,  " +
                "  ord.COMPONENTDRAWINGNAME AS COMPNAME,  " +
                "  ljdd.PARTTYPEID,  " +
                "  ljdd.TUBEPANEL,  " +
                "  ljdd.WORKGROUPID,  " +
                "  ljdd.TUBEPANELLV,  " +
                "  ljdd.COMPONENTGID,  " +
                "  ljdd.PARTORDERPLANID,  " +
                "  bzgl.MOMTEAMNAME,  " +
                "  bjlx.MOMGRADE,  " +
                "  gplx.MOMGRADE AS gplx,  " +
                "  gpdj.MOMTEMPLATENAME,  " +
                "  ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,  " +
                "  ljdd.COMPONENTORDERID,  " +
                "  ord.MOMBY10 AS PPXS,  " +
                "  ljdd.LENGTHNUM,  " +
                "  NVL( ljdd.CDPANDXPSTAUE, '0' ) AS CDPANDXPSTAUE,  " +
                "  ljdd.momlevelcodecj,ljdd.LJLB,bzgl.MOMTEAMNAME,ljdd.momby8    " +
                "FROM  " +
                "  DGMOMPTCOMPONENTBATCHORDER ljdd  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV   " +
                "WHERE  " +
                "  ljdd.HASDELETED = 0   " +
                "  AND ord.HASDELETED = 0  "+
                "  AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )   " +
                "  AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )   " +
                "  AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )   " +
                "  AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )   " +
                "  AND bjjh.HASDELETED = 0   " +
                "  AND com.ISDELETE = 0   " +
                "  AND ljdd.ID IN ( SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch " +
                " WHERE batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"' " +
                "  AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%' " +
                "  AND batch.MOMLEVELCODECJ != '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"' )   " +
//                "  and ljdd.ID NOT IN (SELECT  " +
//                "    batch.ID   " +
//                " FROM  " +
//                " DGMOMPTCOMPONENTBATCHORDER batch   " +
//                " WHERE  " +
//                " batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'   " +
//                " AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%'   " +
//                " AND LENGTH(batch.MOMLEVELCODECJ) = 12  " +
//                " AND batch.LJLB = '次大屏') "+
                " and ljdd.CDPANDXPSTAUE = '1'  "+
                " ORDER BY  " +
                "  ljdd.MOMLEVELCODECJ  ");
        System.out.println("========"+sql);
        return sql;
    }

    public static StringBuilder findGpAndCdpAndXpOrderSql111(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  ljdd.ID,  " +
                "  ljdd.BATCHNO,  " +
                "  ljdd.QTY,  " +
                "  ljdd.FINISHQTY,  " +
                "  ljdd.BEGINDATE,  " +
                "  ljdd.ENDDATE AS ENDDATESTR,  " +
                "  bjjh.MOMJOBNUMBER,  " +
                "  bjjh.MOMPROJECTNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "  ord.COMPONENTDRAWINGNUMBER AS DRAWING,  " +
                "  ord.COMPONENTDRAWINGNAME AS COMPNAME,  " +
                "  ljdd.PARTTYPEID,  " +
                "  ljdd.TUBEPANEL,  " +
                "  ljdd.WORKGROUPID,  " +
                "  ljdd.TUBEPANELLV,  " +
                "  ljdd.COMPONENTGID,  " +
                "  ljdd.PARTORDERPLANID,  " +
                "  bzgl.MOMTEAMNAME,  " +
                "  bjlx.MOMGRADE,  " +
                "  gplx.MOMGRADE AS gplx,  " +
                "  gpdj.MOMTEMPLATENAME,  " +
                "  ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,  " +
                "  ljdd.COMPONENTORDERID,  " +
                "  ord.MOMBY10 AS PPXS,  " +
                "  ljdd.LENGTHNUM,  " +
                "  NVL( ljdd.CDPANDXPSTAUE, '0' ) AS CDPANDXPSTAUE,  " +
                "  ljdd.momlevelcodecj,ljdd.LJLB,bzgl.MOMTEAMNAME,ljdd.momby8    " +
                "FROM  " +
                "  DGMOMPTCOMPONENTBATCHORDER ljdd  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV   " +
                "WHERE  " +
                "  ljdd.HASDELETED = 0   " +
                "  AND ord.HASDELETED = 0  "+
                "  AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )   " +
                "  AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )   " +
                "  AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )   " +
                "  AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )   " +
                "  AND bjjh.HASDELETED = 0   " +
                "  AND com.ISDELETE = 0   " +
                "  AND ljdd.ID IN ( SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch " +
                " WHERE batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"' " +
                "  AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"____') " +
                //"  AND batch.MOMLEVELCODECJ != '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"' )   " +
                //"  and ljdd.CDPANDXPSTAUE = '1'  "+
                "ORDER BY  " +
                "  ljdd.MOMLEVELCODECJ  ");
        return sql;
    }

    public static StringBuilder findGpAndCdpAndXpOrderSqlAll111(DgMomComponentBatchOrder dgMomComponentBatchOrder) {

        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  ljdd.ID,  " +
                "  ljdd.BATCHNO,  " +
                "  ljdd.QTY,  " +
                "  ljdd.FINISHQTY,  " +
                "  ljdd.BEGINDATE,  " +
                "  ljdd.ENDDATE AS ENDDATESTR,  " +
                "  bjjh.MOMJOBNUMBER,  " +
                "  bjjh.MOMPROJECTNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNAME,  " +
                "  bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "  ord.COMPONENTDRAWINGNUMBER AS DRAWING,  " +
                "  ord.COMPONENTDRAWINGNAME AS COMPNAME,  " +
                "  ljdd.PARTTYPEID,  " +
                "  ljdd.TUBEPANEL,  " +
                "  ljdd.WORKGROUPID,  " +
                "  ljdd.TUBEPANELLV,  " +
                "  ljdd.COMPONENTGID,  " +
                "  ljdd.PARTORDERPLANID,  " +
                "  bzgl.MOMTEAMNAME,  " +
                "  bjlx.MOMGRADE,  " +
                "  gplx.MOMGRADE AS gplx,  " +
                "  gpdj.MOMTEMPLATENAME,  " +
                "  ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,  " +
                "  ljdd.COMPONENTORDERID,  " +
                "  ord.MOMBY10 AS PPXS,  " +
                "  ljdd.LENGTHNUM,  " +
                "  NVL( ljdd.CDPANDXPSTAUE, '0' ) AS CDPANDXPSTAUE,  " +
                "  ljdd.momlevelcodecj,ljdd.LJLB,bzgl.MOMTEAMNAME,ljdd.momby8    " +
                "FROM  " +
                "  DGMOMPTCOMPONENTBATCHORDER ljdd  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV   " +
                "WHERE  " +
                "  ljdd.HASDELETED = 0   " +
                "  AND ord.HASDELETED = 0  "+
                "  AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )   " +
                "  AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )   " +
                "  AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )   " +
                "  AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )   " +
                "  AND bjjh.HASDELETED = 0   " +
                "  AND com.ISDELETE = 0   " +
                "  AND ljdd.ID IN ( SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch " +
                " WHERE batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"' " +
                "  AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%' " +
                "  AND batch.MOMLEVELCODECJ != '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"' )   " +
//                "  and ljdd.ID NOT IN (SELECT  " +
//                "    batch.ID   " +
//                " FROM  " +
//                " DGMOMPTCOMPONENTBATCHORDER batch   " +
//                " WHERE  " +
//                " batch.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'   " +
//                " AND batch.MOMLEVELCODECJ LIKE '"+dgMomComponentBatchOrder.getMOMLEVELCODECJ()+"%'   " +
//                " AND LENGTH(batch.MOMLEVELCODECJ) = 12  " +
//                " AND batch.LJLB = '次大屏') "+
//                " and ljdd.CDPANDXPSTAUE = '1'  "+
                " ORDER BY  " +
                "  ljdd.MOMLEVELCODECJ  ");
        System.out.println("========"+sql);
        return sql;
    }

    public static StringBuilder findSBTZSql() {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   SBTZ.ID,   " +
                "   SBTZ.MOMEQUIPMENTNAME,   " +
                "   SBTZ.MOMEQUIPMENTNUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLSYMXTSJSBTZ SBTZ    " +
                " WHERE   " +
                "   SBTZ.MOMDATASTATE = 0 ");
        return sql;
    }

    public static StringBuilder updateCdpAndXpSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder("");
        return sql;
    }


    public static StringBuilder findCdpAndXpSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT batch.id,   " +
                "   batch.QTY,   " +
                "   NVL(batch.momby8, 0)  momby8   " +
                "FROM   " +
                "   DGMOMPTCOMPONENTBATCHORDER batch    " +
                "WHERE   " +
                "   batch.ID = '"+dgMomComponentBatchOrder.getID()+"' ");
        return sql;
    }


    public static StringBuilder updateCdpSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set momby8 = ? where id = ?  ");
        return sql;
    }

    public static StringBuilder updateSCGLSql(String partorderplanid, String assemblyplanstatus) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL " +
                " set ASSEMBLYPLANSTATUS = '"+assemblyplanstatus+"',momby7 = '1'  " +
                " where id = '"+partorderplanid+"'  ");
        return sql;
    }

    public static StringBuilder updateSCGLSqlK(String partorderplanid, String assemblyplanstatus,String kua) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL " +
                " set ASSEMBLYPLANSTATUS = '"+assemblyplanstatus+"',momby7 = '1'," +
                " momby17 = '"+kua+"'  " +
                " where id = '"+partorderplanid+"'  ");
        return sql;
    }

    public static StringBuilder updateSCGLSql111(String partorderplanid, String momby8) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL " +
                " set momby8 = '"+momby8+"'  " +
                " where id = '"+partorderplanid+"'  ");
        return sql;
    }
    public static StringBuilder findXPSql() {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT fb.id, mx.MOMLENGTH, mx.MOMISSTANDARDEND, mx.MOMORIENTATION " +
                "  FROM DGMOMPTDGMOMGLLXWLGLLJPFB fb " +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
                "    ON mx.PARENTID = fb.id " +
                " WHERE MOMJOBNUMBER = ? " +
                "   AND MOMPARTDRAWINGNO = ? " +
                "   AND MOMCOMPONENTDRAWINGNO = ? " +
                "   AND fb.MOMDATASTATE = '0' " +
                "   and fb.MOMBLANKINGLENGTH = ? " +
                " order by instr('上,左,右,下', mx.MOMORIENTATION)  ");
        return sql;
    }

    public static StringBuilder findYBZGP(String batchorderid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  batch.ID   " +
                "FROM  " +
                "  DGMOMPTCOMPONENTBATCHORDER batch   " +
                "WHERE  " +
                "  batch.ID IN ("+StringUtils.conversionDataForIn(batchorderid)+")   " +
                "  AND batch.HASDELETED = 0   " +
                "  AND ( batch.MOMBY5 IS NULL OR batch.MOMBY5 = 0 ) ");
        return sql;
    }

    public static StringBuilder updatePartMomBy10Sql(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL " +
                " set momby10 = '1'  " +
                " where id = '"+partorderplanid+"'  ");
        return sql;
    }

    public static StringBuilder findGpAutomaticWeldTask(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  ZDH.ID,  " +
                "  ZDH.MOMBY9,  " +
                "  ZDH.MOMCOMPONENTORDERID BATCHCOMPONENTORDERID,  " +
                "  ZDH.MOMLEADTIME,  " +
                "  ZDH.MOMDEMANDQTY,  " +
                "  SUBSTR( ZDH.MOMPLANSTARTTIME, 1, 10 ) MOMPLANSTARTTIME,  " +
                "  ORD.COMPONENTDRAWINGNUMBER,  " +
                "  ORD.JOBNUMBER,  " +
                "  ORD.PARTSDRAWINGNUMBER,  " +
                "  ORD.TUBELENGTH,  " +
                "  ORD.TUBENUM,  " +
                "  ORD.QTY,  " +
                "  ORD.MOMBY10,BATCH.COMPONENTORDERID,ord.COMPONENTGID,batch.MOMLEVELCODECJ,batch.PARTORDERPLANID,ORD.MERGELENGTH    " +
                " FROM  " +
                "  DGMOMPTDGMOMGLFGMZDHEWB ZDH  " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BATCH ON BATCH.ID = ZDH.MOMCOMPONENTORDERID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ORD ON ORD.ID = BATCH.COMPONENTORDERID   " +
                " WHERE  " +
                "  ZDH.MOMDATASTATE = '0'   " +
                "  AND ZDH.WORKCENTER = 'AB'   " +
                "  AND ZDH.MOMBY9 = '次大屏' " +
                "  AND LENGTH(batch.MOMLEVELCODECJ) = 8   " +
//                "  and ORD.ID = 'a1088068-73ec-4dfd-87fe-92c4c56ab79a' "+
//                "  AND ORD.PARTSDRAWINGNUMBER = '199N1133MX' "+
//                "  and ORD.COMPONENTDRAWINGNUMBER = '199N1133-9-0' "+
//                "  and ZDH.ID = 'ca990e3a-8335-4e26-89da-793f0ebeb13f' "+
                "  AND (BATCH.ID IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+")  "+
                "  OR ZDH.ID IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+") ) "+
                "   ");
        return sql;
    }


    public static StringBuilder findXPAutomaticWeldTask(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  ZDH.ID,  " +
                "  ZDH.MOMBY9,  " +
                "  ZDH.MOMCOMPONENTORDERID BATCHCOMPONENTORDERID,  " +
                "  ZDH.MOMLEADTIME,  " +
                "  ZDH.MOMDEMANDQTY,  " +
                "  SUBSTR( ZDH.MOMPLANSTARTTIME, 1, 10 ) MOMPLANSTARTTIME,  " +
                "  ORD.COMPONENTDRAWINGNUMBER,  " +
                "  ORD.JOBNUMBER,  " +
                "  ORD.PARTSDRAWINGNUMBER,  " +
                "  ORD.TUBELENGTH,  " +
                "  ORD.TUBENUM,  " +
                "  ORD.MOMBY10,BATCH.COMPONENTORDERID,ord.COMPONENTGID,batch.MOMLEVELCODECJ,batch.PARTORDERPLANID,ORD.MERGELENGTH,BATCH.QTY    " +
                " FROM  " +
                "  DGMOMPTDGMOMGLFGMZDHEWB ZDH  " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BATCH ON BATCH.ID = ZDH.MOMCOMPONENTORDERID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ORD ON ORD.ID = BATCH.COMPONENTORDERID   " +
                " WHERE  " +
                "  ZDH.MOMDATASTATE = '0'   " +
                "  AND ZDH.WORKCENTER = 'AB'   " +
                "  AND ZDH.MOMBY9 = '小屏' " +
                "  AND LENGTH(batch.MOMLEVELCODECJ) = 8   " +

                "  AND (BATCH.ID in ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+")  "+
                "  OR ZDH.ID in ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+"))  "+

                "   ");
        return sql;
    }

    public static StringBuilder findZdhLldSql(DgMomFgmzdhewb dgMomFgmzdhewb) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   lld.id,lld.MOMFLATSTEELWIDTH,   " +
                "   lld.MOMCOMPONENTDRAWINGNO,   " +
                "   lld.MOMFLATSTEELLENGTH,   " +
                "   lld.MOMGASCUTTINGFORM,   " +
                "   lld.MOMISBENDING,   " +
                "   lld.MOMJOBNUMBER,   " +
                "   lld.MOMLSABANDON,   " +
                "   lld.MOMMERGELENGTH,   " +
                "   lld.MOMPARTDRAWINGNAME,   " +
                "   lld.MOMPARTDRAWINGNO,   " +
                "   lld.MOMPARTORDERPLANID,   " +
                "   lld.MOMREQUIREDLENGTH,   " +
                "   lld.MOMREQUIREDNUMBER,   " +
                "   lld.MOMSECTIONDISTANCE,   " +
                "   lld.MOMSKETCHID,   " +
                "   lld.MOMSKETCHNO,   " +
                "   lld.MOMSMALLSCREENFORM,   " +
                "   lld.MOMSPLICINGSCREENFORM,   " +
                "   lld.MOMWELDLENGTH,   " +
                "   lld.MOMBENDINGDIRECTION,   " +
                "   lld.MOMEDGEFLATSTEEL,   " +
                "   lld.MOMREORDER,   " +
                "   lld.MOMREORDERNUMBER,   " +
                "   lld.MOMCOMPONENTID,   " +
                "   lld.MOMPARTNAME,   " +
                "   lld.MOMHEADFLATSTEEL,   " +
                "   lld.MOMSPLICINGSCREENGROUP,   " +
                "   lld.MOMSPLICINGSCREENORDER,   " +
                "   lld.MOMTAILFLATSTEEL,   " +
                "   lld.MOMSCREENNUMBER,   " +
                "   lld.MOMMATERIAL,   " +
                "   lld.MOMSPECIFICATION,   " +
                "   lld.MOMHANDWELDING,   " +
                "   lld.MOMRIGHTSECTIONDISTANCE,   " +
                "   lld.MOMFLATSTEELBEARING,   " +
                "   lld.MOMFLATSTEELPOSITION1,   " +
                "   lld.MOMFLATSTEELPOSITION2,   " +
                "   NVL(lld.MOMSLOPE,0) MOMSLOPE,   " +
                "   lld.MOMWELDINGPOSITION1,   " +
                "   lld.MOMWELDINGPOSITION2,   " +
                "   lld.MOMASSEMBLYSKETCH,   " +
                "   lld.MOMDATUMTERMINAL,   " +
                "   lld.MOMUPGRADEVERSION,   " +
                "   lld.MOMBENDINGEND,   " +
                "   lld.MOMMERGEMATERIALS,   " +
                "   lld.MOMMERGENUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXLLDZDH lld    " +
                " WHERE   " +
                "   lld.MOMDATASTATE = '0'    " +
                "   AND lld.MOMPARTDRAWINGNO = '"+dgMomFgmzdhewb.getPARTSDRAWINGNUMBER()+"'    " +
                "   AND lld.MOMJOBNUMBER = '"+dgMomFgmzdhewb.getJOBNUMBER()+"'    " +
                "   AND lld.MOMCOMPONENTDRAWINGNO = '"+dgMomFgmzdhewb.getCOMPONENTDRAWINGNUMBER()+"'    " +
                "   AND lld.MOMREQUIREDLENGTH = '"+dgMomFgmzdhewb.getTUBELENGTH()+"'    ");
        if(dgMomFgmzdhewb.getMOMBY9() != null && !dgMomFgmzdhewb.getMOMBY9().equals("")){
            if(dgMomFgmzdhewb.getMOMBY9().equals("次大屏")){
                if(dgMomFgmzdhewb.getMOMBY10() != null && !dgMomFgmzdhewb.getMOMBY10().equals("")){
                    sql.append(" and lld.MOMSPLICINGSCREENFORM = '"+dgMomFgmzdhewb.getMOMBY10()+"'  ");
                }
            }
        }


        sql.append(" AND ROWNUM = 1 ");

        return sql;
    }


    public static StringBuilder findZdhLldSql222(DgMomComponentBatchOrder dgMomFgmzdhewb) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   lld.id,lld.MOMFLATSTEELWIDTH,   " +
                "   lld.MOMCOMPONENTDRAWINGNO,   " +
                "   lld.MOMFLATSTEELLENGTH,   " +
                "   lld.MOMGASCUTTINGFORM,   " +
                "   lld.MOMISBENDING,   " +
                "   lld.MOMJOBNUMBER,   " +
                "   lld.MOMLSABANDON,   " +
                "   lld.MOMMERGELENGTH,   " +
                "   lld.MOMPARTDRAWINGNAME,   " +
                "   lld.MOMPARTDRAWINGNO,   " +
                "   lld.MOMPARTORDERPLANID,   " +
                "   lld.MOMREQUIREDLENGTH,   " +
                "   lld.MOMREQUIREDNUMBER,   " +
                "   lld.MOMSECTIONDISTANCE,   " +
                "   lld.MOMSKETCHID,   " +
                "   lld.MOMSKETCHNO,   " +
                "   lld.MOMSMALLSCREENFORM,   " +
                "   lld.MOMSPLICINGSCREENFORM,   " +
                "   lld.MOMWELDLENGTH,   " +
                "   lld.MOMBENDINGDIRECTION,   " +
                "   lld.MOMEDGEFLATSTEEL,   " +
                "   lld.MOMREORDER,   " +
                "   lld.MOMREORDERNUMBER,   " +
                "   lld.MOMCOMPONENTID,   " +
                "   lld.MOMPARTNAME,   " +
                "   lld.MOMHEADFLATSTEEL,   " +
                "   lld.MOMSPLICINGSCREENGROUP,   " +
                "   lld.MOMSPLICINGSCREENORDER,   " +
                "   lld.MOMTAILFLATSTEEL,   " +
                "   lld.MOMSCREENNUMBER,   " +
                "   lld.MOMMATERIAL,   " +
                "   lld.MOMSPECIFICATION,   " +
                "   lld.MOMHANDWELDING,   " +
                "   lld.MOMRIGHTSECTIONDISTANCE,   " +
                "   lld.MOMFLATSTEELBEARING,   " +
                "   lld.MOMFLATSTEELPOSITION1,   " +
                "   lld.MOMFLATSTEELPOSITION2,   " +
                "   NVL(lld.MOMSLOPE,0) MOMSLOPE,   " +
                "   lld.MOMWELDINGPOSITION1,   " +
                "   lld.MOMWELDINGPOSITION2,   " +
                "   lld.MOMASSEMBLYSKETCH,   " +
                "   lld.MOMDATUMTERMINAL,   " +
                "   lld.MOMUPGRADEVERSION,   " +
                "   lld.MOMBENDINGEND,   " +
                "   lld.MOMMERGEMATERIALS,   " +
                "   lld.MOMMERGENUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXLLDZDH lld    " +
                " WHERE   " +
                "   lld.MOMDATASTATE = '0'    " +
                "   AND lld.MOMPARTDRAWINGNO = '"+dgMomFgmzdhewb.getMOMPARTSDRAWINGNUMBER()+"'    " +
                "   AND lld.MOMJOBNUMBER = '"+dgMomFgmzdhewb.getMOMJOBNUMBER()+"'    " +
                "   AND lld.MOMCOMPONENTDRAWINGNO = '"+dgMomFgmzdhewb.getDRAWING()+"'    " +
                "   AND lld.MOMREQUIREDLENGTH = '"+dgMomFgmzdhewb.getLENGTHNUM()+"'    ");
        if(dgMomFgmzdhewb.getLJLB() != null && !dgMomFgmzdhewb.getLJLB().equals("")){
            if(dgMomFgmzdhewb.getLJLB().equals("次大屏")){
                if(dgMomFgmzdhewb.getPPXS() != null && !dgMomFgmzdhewb.getPPXS().equals("")){
                    sql.append(" and lld.MOMSPLICINGSCREENFORM = '"+dgMomFgmzdhewb.getPPXS()+"'  ");
                }
            }
        }
        //查询落料单自动焊表（工号，部件号，零件号，长度，拼屏形式）
        sql.append(" AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findPfbInfoList(DgMomFgmzdhewb dgMomFgmzdhewb) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  pfb.ID, " +
                "  pfb.MOMROOTNUMBER  " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFB pfb  " +
                " WHERE " +
                "  pfb.MOMDATASTATE = '0'  " +
                "  AND pfb.MOMJOBNUMBER = '"+dgMomFgmzdhewb.getJOBNUMBER()+"'  " +
                "  AND pfb.MOMPARTDRAWINGNO = '"+dgMomFgmzdhewb.getPARTSDRAWINGNUMBER()+"'  " +
                "  AND pfb.MOMCOMPONENTDRAWINGNO = '"+dgMomFgmzdhewb.getCOMPONENTDRAWINGNUMBER()+"'  " +
                "  AND pfb.MOMBLANKINGLENGTH = '"+dgMomFgmzdhewb.getTUBELENGTH()+"'  " +
                "   ");
        return sql;
    }


    public static StringBuilder findPfbInfo(DgMomFgmzdhewb dgMomFgmzdhewb) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  pfb.ID, " +
                "  pfb.MOMROOTNUMBER  " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFB pfb  " +
                " WHERE " +
                "  pfb.MOMDATASTATE = '0'  " +
                "  AND pfb.MOMJOBNUMBER = '"+dgMomFgmzdhewb.getJOBNUMBER()+"'  " +
                "  AND pfb.MOMPARTDRAWINGNO = '"+dgMomFgmzdhewb.getPARTSDRAWINGNUMBER()+"'  " +
                "  AND pfb.MOMCOMPONENTDRAWINGNO = '"+dgMomFgmzdhewb.getCOMPONENTDRAWINGNUMBER()+"'  " +
                "  AND pfb.MOMBLANKINGLENGTH = '"+dgMomFgmzdhewb.getTUBELENGTH()+"'  " +
                "  AND ROWNUM = 1 ");
        return sql;
    }




    public static StringBuilder findPfMxbInfo(DgMomgllxwlglljpfbmx fbb) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    pfbmx.ID,    " +
                "    pfbmx.MOMLENGTH,pfbmx.MOMORIENTATION,pfbmx.MOMISSTANDARDEND     " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLXWLGLLJPFBMX pfbmx     " +
                " WHERE    " +
                "    pfbmx.MOMDATASTATE = '0'     " +
                "    AND pfbmx.PARENTID = '"+fbb.getID()+"'     " +
                " ORDER BY    " +
                "    pfbmx.MOMSERIALNUMBER ");
        return sql;
    }

    public static StringBuilder findPfMxbJzdInfo(DgMomgllxwlglljpfbmx fbb) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    pfbmx.ID,    " +
                "    pfbmx.MOMLENGTH,pfbmx.MOMORIENTATION,pfbmx.MOMISSTANDARDEND     " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLXWLGLLJPFBMX pfbmx     " +
                " WHERE    " +
                "    pfbmx.MOMDATASTATE = '0'     " +
                "    AND pfbmx.PARENTID = '"+fbb.getID()+"' and pfbmx.MOMISSTANDARDEND =  '1'    " +
                " ORDER BY    " +
                "    pfbmx.MOMSERIALNUMBER ");
        return sql;
    }

    public static StringBuilder findNextBGSql(String componentgid) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     com.ID,     " +
                "     com.COMPCODE,     " +
                "     com.COMPNAME," +
                "     com.SSBJGUID," +
                "     com.PLMGUIGE as MOMSPECIFICATION       " +
                " FROM     " +
                "     DGMOMPTDGFGMCOMPONENT com      " +
                " WHERE     " +
                "     com.ISDELETE = 0      " +
                "     AND instr( com.COMPNAME, '扁钢' ) > 0      " +
                "     AND com.ID IN (     " +
                "     SELECT     " +
                "          bom.MOMCOMPONENTGID      " +
                "     FROM     " +
                "          DGMOMPTDGFGMBOM bom      " +
                "     WHERE     " +
                "          bom.MOMDATASTATE = 0      " +
                "          AND bom.MOMLEVELCODE LIKE concat(     " +
                "               concat( '', ( SELECT bom.MOMLEVELCODE FROM DGMOMPTDGFGMBOM bom WHERE bom.MOMDATASTATE = 0 AND bom.MOMCOMPONENTGID = '"+componentgid+"' ) ),     " +
                "               '____'      " +
                "          )      " +
                "     ) ");
        return sql;
    }

    public static StringBuilder findXpZdhListSql(DgMomFgmzdhewb dgMomFgmzdhewb) {



        StringBuilder sql = new StringBuilder(" SELECT     " +
                "      ZDH.ID,     " +
                "      ZDH.MOMBY9,     " +
                "      ZDH.MOMCOMPONENTORDERID BATCHCOMPONENTORDERID,     " +
                "      ZDH.MOMLEADTIME,     " +
                "      ZDH.MOMDEMANDQTY,     " +
                "      SUBSTR( ZDH.MOMPLANSTARTTIME, 1, 10 ) MOMPLANSTARTTIME,     " +
                "      ORD.COMPONENTDRAWINGNUMBER,     " +
                "      ORD.JOBNUMBER,     " +
                "      ORD.PARTSDRAWINGNUMBER,     " +
                "      ORD.TUBELENGTH,     " +
                "      ORD.TUBENUM,     " +
                "      ORD.MOMBY10,     " +
                "      BATCH.COMPONENTORDERID,     " +
                "      ord.COMPONENTGID,     " +
                "      batch.MOMLEVELCODECJ,     " +
                "      batch.PARTORDERPLANID,ORD.MERGELENGTH      " +
                " FROM     " +
                "      DGMOMPTDGMOMGLFGMZDHEWB zdh     " +
                "      LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON BATCH.ID = ZDH.MOMCOMPONENTORDERID     " +
                "      LEFT JOIN DGMOMPTCOMPONENTORDER ORD ON ORD.ID = BATCH.COMPONENTORDERID      " +
                " WHERE     " +
                "      batch.MOMLEVELCODECJ LIKE '"+dgMomFgmzdhewb.getMOMLEVELCODECJ()+"____%'      " +
                "      AND batch.PARTORDERPLANID = '"+dgMomFgmzdhewb.getPARTORDERPLANID()+"'      " +
                "      AND batch.LJLB = '小屏'      " +
                "      AND ZDH.MOMDATASTATE = '0'      " +
                "      AND ZDH.WORKCENTER = 'AB' ");
        sql.append(" order by to_number(NVL(batch.momby4,'0'))  ");
        return sql;
    }

    public static StringBuilder findXpBsZdhListSql(DgMomFgmzdhewb dgMomFgmzdhewb) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "      ZDH.ID,     " +
                "      ZDH.MOMBY9,     " +
                "      ZDH.MOMCOMPONENTORDERID BATCHCOMPONENTORDERID,     " +
                "      ZDH.MOMLEADTIME,     " +
                "      ZDH.MOMDEMANDQTY,     " +
                "      SUBSTR( ZDH.MOMPLANSTARTTIME, 1, 10 ) MOMPLANSTARTTIME,     " +
                "      ORD.COMPONENTDRAWINGNUMBER,     " +
                "      ORD.JOBNUMBER,     " +
                "      ORD.PARTSDRAWINGNUMBER,     " +
                "      ORD.TUBELENGTH,     " +
                "      ORD.TUBENUM,     " +
                "      ORD.MOMBY10,     " +
                "      BATCH.COMPONENTORDERID,     " +
                "      ord.COMPONENTGID,     " +
                "      batch.MOMLEVELCODECJ,     " +
                "      batch.PARTORDERPLANID,ORD.MERGELENGTH,batch.qty      " +
                " FROM     " +
                "      DGMOMPTDGMOMGLFGMZDHEWB zdh     " +
                "      LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON BATCH.ID = ZDH.MOMCOMPONENTORDERID     " +
                "      LEFT JOIN DGMOMPTCOMPONENTORDER ORD ON ORD.ID = BATCH.COMPONENTORDERID      " +
                " WHERE     " +
//                "      batch.MOMLEVELCODECJ = '"+dgMomFgmzdhewb.getMOMLEVELCODECJ()+"'      " +
//                "      AND batch.PARTORDERPLANID = '"+dgMomFgmzdhewb.getPARTORDERPLANID()+"'      " +
                "      zdh.id = '"+dgMomFgmzdhewb.getID()+"' "+
                "      AND batch.LJLB = '小屏'      " +
                "      AND ZDH.MOMDATASTATE = '0'      " +
                "      AND ZDH.WORKCENTER = 'AB' ");
        sql.append(" order by to_number(NVL(batch.momby4,'0'))  ");
        return sql;
    }

    public static StringBuilder updateZDHStatueJjKong(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMZDHEWB " +
                " set momby7=?," +
                "     momby8=? " +
                " where id in ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+") ");
        return sql;
    }

    public static StringBuilder updateZDHStatueJjKong111(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" update dgmomptcomponentbatchorder " +
                " set momby7=?," +
                "     momby9=? " +
                " where id in ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+") ");
        return sql;
    }

    public static StringBuilder findZdhIdExists(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" select id from DGMOMPTDGMOMGLFGMZDHEWB " +
                " where id in ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+") " +
                " and rownum = 1 ");
        return sql;
    }

    public static StringBuilder findBatchOrderIdExists(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" select id from DGMOMPTCOMPONENTBATCHORDER " +
                " where id in ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+") " +
                " and rownum = 1 ");
        return sql;
    }


    public static StringBuilder findGpOrderListSql_CDP(String partorderplanids) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   BATCH.PARTORDERPLANID,  " +
                "   COUNT( 1 ) CDPSL   " +
                "FROM  " +
                "   DGMOMPTCOMPONENTBATCHORDER BATCH   " +
                "WHERE  " +
                "   BATCH.PARTORDERPLANID IN ("+StringUtils.conversionDataForIn(partorderplanids)+")   " +
                "   AND BATCH.HASDELETED = 0   " +
                "   AND LENGTH( BATCH.MOMLEVELCODECJ ) = 8   " +
                "GROUP BY  " +
                "   BATCH.PARTORDERPLANID ");
        return sql;
    }



    public static StringBuilder findXpOrderLisByXpIDSqlIDs(DgMomComponentBatchOrder dgMomComponentBatchOrder) {


        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM,ord.MERGELENGTH," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION,ord.TUBENUM,ljdd.MOMLEVELCODECJ,       " +
                "    NVL(ljdd.momby7,'0') momby7," +
                "    ljdd.momby9     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                "    AND LENGTH(ljdd.MOMLEVELCODECJ) = 8 " +
                "    and ljdd.momby10 = 'AB'    " +
                "    AND ord.LJLB  = '小屏'  "+
                "     ");
//        if(StringUtils.isNotEmpty(dgmomscgl.getCOMPONENTORDERID())){
//            sql.append(" and ord.COMPONENTORDERPID = '"+dgmomscgl.getCOMPONENTORDERID()+"'  ");
//        }
        sql.append(" and ljdd.id IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+")  ");
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ  ");
        return sql;
    }



    public static StringBuilder findAllXpOrderLisByXpIDSqlIDs(DgMomComponentBatchOrder dgMomComponentBatchOrder) {


        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE AS ENDDATESTR ,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    ord.COMPONENTDRAWINGNUMBER  AS DRAWING,    " +
                "    ord.COMPONENTDRAWINGNAME  AS COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.COMPONENTORDERID,ord.MOMBY10 as PPXS," +
                "    ord.TUBELENGTH as LENGTHNUM,ord.MERGELENGTH," +
                "    NVL(ljdd.CDPANDXPSTAUE,'0') AS CDPANDXPSTAUE,ljdd.momlevelcodecj,ord.LJLB,ljdd.MATERIAL,ljdd.SPECIFICATION,ord.TUBENUM,ljdd.MOMLEVELCODECJ,       " +
                "    NVL(ljdd.momby7,'0') momby7," +
                "    ljdd.momby9     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0 " +
                "    AND ord.HASDELETED = 0  "+
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0    " +
                "    AND com.ISDELETE = 0 " +
                //"    AND LENGTH(ljdd.MOMLEVELCODECJ) = 8 " +
//                "    and ljdd.momby10 = 'AB'    " +
                "    AND ord.LJLB  = '小屏'  "+
                "     ");
//        if(StringUtils.isNotEmpty(dgmomscgl.getCOMPONENTORDERID())){
//            sql.append(" and ord.COMPONENTORDERPID = '"+dgmomscgl.getCOMPONENTORDERID()+"'  ");
//        }
        sql.append(" and ljdd.id IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getID())+")  ");
        sql.append("  ORDER BY ljdd.MOMLEVELCODECJ  ");
        return sql;
    }

    public static StringBuilder findZDHJHinfo(String id,String momby6) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   id   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLFGMZDHEWB zdh   " +
                " WHERE  " +
                "   zdh.MOMCOMPONENTORDERID = '"+id+"'   " +
                "   and zdh.momby6 = '"+momby6+"'   " +
                "   AND zdh.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder findPfzyList(String id) {

        StringBuilder sql = new StringBuilder(" SELECT " +
                "  pfb.ID, " +
                "  pfb.MOMROOTNUMBER," +
                "  pfb.momby2," +
                "  nvl(pfb.momby3,'0') as momby3   " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFB pfb  " +
                " WHERE " +
                "  pfb.MOMDATASTATE = '0'  " +
                "   ");
        sql.append(" and pfb.ID = '"+id+"'  ");

        return sql;
    }


    public static StringBuilder updatePfbSql(List zyList, String momby3, String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXWLGLLJPFB set " +
                " momby2 = '"+zyList.stream().collect(Collectors.joining(","))+"' ," +
                " momby3 = '"+momby3+"' " +
                " where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder updatePfbSql2(String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXWLGLLJPFB set " +
                " momby2 = null ," +
                " momby3 = null " +
                " where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder findZdhBdPf(String zdhId) {
        StringBuilder sql = new StringBuilder(" select id,momby2,momby3 from DGMOMPTDGMOMGLLXWLGLLJPFB where MOMDATASTATE = '0'  ");
        sql.append(" and momby2 is not null ");
        sql.append(" and momby2 like '%"+zdhId+"%' ");
        return sql;
    }


    public static StringBuilder findJkInfo(String zdhId) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "    jkinfo.ID   " +
                " FROM  " +
                "    DGMOMPTDGMOMGLBJPCGLCZ jkinfo   " +
                " WHERE  " +
                "    jkinfo.MOMBY1 LIKE '%"+zdhId+"%' " +
                "  AND jkinfo.MOMBY3 = '103转库'   " +
                "    AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder zdhFindByBatchOrderId(List<String> gpAndXplist) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  zdh.ID   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLFGMZDHEWB zdh   " +
                " WHERE  " +
                "  zdh.MOMDATASTATE = '0'   " +
                "  AND zdh.MOMCOMPONENTORDERIDP in ("+StringUtils.conversionDataForIn(gpAndXplist.stream().collect(Collectors.joining(",")))+") ");
        return sql;
    }


    public static StringBuilder updateZDHList(List<DgMomComponentBatchOrder> zdhList_temp) {

        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMZDHEWB  " +
                " set WORKCENTER = 'AB'    " +
                " WHERE  " +
                "  MOMDATASTATE = '0'   " +
                "  AND MOMCOMPONENTORDERIDP in " +
                "  ("+StringUtils.conversionDataForIn(zdhList_temp.stream()
                  .map(DgMomComponentBatchOrder::getID).collect(Collectors.joining(",")))+") ");
        return sql;
    }


    public static StringBuilder findNeedRepairDispatchOrderDetailZdhTaskIdSql() {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  dismx.ID, " +
                "  ZDH.ID ZDHTASKID " +
                " FROM " +
                "  DGMOMPTDISPATCHORDERDETAIL dismx " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.ID = dismx.DISPATCHORDERID " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batcho ON batcho.ID = dis.BATCHCOMPONENTORDERID " +
                "  LEFT JOIN DGMOMPTDGMOMGLFGMZDHEWB ZDH ON batcho.ID = ZDH.MOMCOMPONENTORDERID " +
                " WHERE " +
                "  dismx.HASDELETED = 0 " +
                "  AND batcho.HASDELETED = 0 " +
                "  AND dis.HASDELETED = 0 " +
                "  AND batcho.MOMLEVELCODECJ IS NOT NULL " +
                "  AND ZDH.ID IS NOT NULL " +
                "  AND dismx.PROCESSREMARK = '装配计划下发自动生成班计划' " +
                "  AND (dismx.ZDHTASKID IS NULL OR dismx.ZDHTASKID = '') ");
        return sql;
    }

    public static StringBuilder updateDispatchOrderDetailZdhTaskIdSql() {
        StringBuilder sql = new StringBuilder(" UPDATE " +
                "  DGMOMPTDISPATCHORDERDETAIL " +
                " SET " +
                "  ZDHTASKID = ?, " +
                "  MOMCREATEEDIT_LASTCHANGEDON = SYSDATE " +
                " WHERE " +
                "  ID = ? ");
        return sql;
    }
}
