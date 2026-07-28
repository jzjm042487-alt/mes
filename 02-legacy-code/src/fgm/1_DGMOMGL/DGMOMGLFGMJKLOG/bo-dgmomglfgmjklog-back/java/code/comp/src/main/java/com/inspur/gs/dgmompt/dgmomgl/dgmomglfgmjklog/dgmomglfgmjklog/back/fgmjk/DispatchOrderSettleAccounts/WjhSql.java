package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.DispatchOrderSettleAccounts;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

public class WjhSql {

    public static StringBuilder findYpYk(String ssbjid) {
        StringBuilder sql = new StringBuilder(" select  " +
                "   gzgyk.momcomponentdrawingno,  " +
                "   gzgyk.momfilennmber as momfilenumbers   " +
                " from  " +
                "   dgmomptdgmomgllxgykbd gzgyk   " +
                " where  " +
                "   gzgyk.momdatastate = '0' " +
                "   and gzgyk.momfilennmber is not null   " +
                "   and gzgyk.ssbjid = '"+ssbjid+"' ");
        return sql;
    }

    public static StringBuilder findProcessRouteWjh(DgMomFgmJs dgmomfgmjs, DgMomFgmJs dgMomFgmJs111) {
        StringBuilder sql = new StringBuilder("SELECT    " +
                "    route.ID,    " +
                "    route.MOMFILENUMBERS,    " +
                "    com.DRAWING     " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENT com    " +
                "    LEFT JOIN DGMOMPTDGFGMPROCESSROUTE route ON com.ID = route.MOMCOMPONENTGID     " +
                " WHERE    " +
                "    com.ISDELETE = '0'     " +
                "    AND route.MOMDATASTATE = '0'     " +
                "    AND com.SSBJGUID = '"+dgmomfgmjs.getSSBJID()+"'     " +
                "    AND com.DRAWING = '"+dgMomFgmJs111.getMOMCOMPONENTDRAWINGNO()+"'     " +
                "    AND com.COMPNAME LIKE '%管屏%'");
        return sql;
    }


    //删除工艺路线明细
    public static StringBuilder deleteBjInfo1(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" delete   " +
                "from  " +
                "   dgmomptdgfgmprocessroutemx   " +
                "where  " +
                "   parentid in (  " +
                "   select  " +
                "      id   " +
                "   from  " +
                "      dgmomptdgfgmprocessroute   " +
                "   where  " +
                "      momcomponentgid in (  " +
                "      select  " +
                "         bom.momcomponentgid   " +
                "      from  " +
                "         dgmomptdgfgmbom bom   " +
                "      where  " +
                "         bom.momssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+ StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING()) +") )   " +
                "      )   " +
                "   ) ");
        return sql;
    }

    public static StringBuilder deleteBjInfo2(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" delete     " +
                "from    " +
                "    dgmomptdgfgmprocessroute     " +
                "where    " +
                "    momcomponentgid in (    " +
                "    select    " +
                "        bom.momcomponentgid     " +
                "    from    " +
                "        dgmomptdgfgmbom bom     " +
                "    where    " +
                "    bom.momssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") )     " +
                "    ) ");
        return sql;
    }
    public static StringBuilder deleteBjInfo3(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder("  delete      " +
                "from     " +
                "     dgmomptdgfgmbzcomponent      " +
                "where     " +
                "     id in (     " +
                "     select     " +
                "          cp.id      " +
                "     from     " +
                "          dgmomptdgfgmbzcomponent cp     " +
                "          left join dgmomptdgfgmbom bom on cp.id = bom.momcomponentid      " +
                "     where     " +
                "          cp.momdatastate = 0      " +
                "          and bom.momdatastate = 0      " +
                "          and bom.id is not null      " +
                "     and bom.momssbjguid in " +
                "  ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                "  ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") )      " +
                "     ) ");
        return sql;
    }
    public static StringBuilder deleteBjInfo4(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder("  delete       " +
                "from      " +
                "      dgmomptdgfgmbom       " +
                "where      " +
                "      momssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }
    public static StringBuilder deleteBjInfo5(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" delete      " +
                "from      " +
                "      dgmomptdgfgmcomponent      " +
                "where      " +
                "      ssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }
    public static StringBuilder deleteBjInfo6(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" delete      " +
                "from      " +
                "      dgmomptdgfgmcomponenttemp      " +
                "where      " +
                "      ssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponenttemp com where com.isdelete = 0 and com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }
    public static StringBuilder deleteBjInfo7(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" update capp_components_list_if_temp       " +
                " set is_active = 0       " +
                " where      " +
                "      ssbjguid in " +
                "  ( select com.ssbjguid from capp_components_list_if_temp com where com.drawing in " +
                "  ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }

    public static StringBuilder findBjInfoSql(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT      " +
                "      DRAWING       " +
                "FROM      " +
                "      CAPP_COMPONENTS_LIST_IF_TEMP       " +
                "WHERE      " +
                "      SEQ_NO = '0'       ");
        if(StringUtils.isNotEmpty(dgmomfgmjs.getDRAWING())){
            sql.append(" and DRAWING like '%"+dgmomfgmjs.getDRAWING()+"%' ");
        }
        sql.append("  AND ROWNUM <= 20       " +
                "ORDER BY      " +
                "      DRAWING ");
        return sql;
    }

    public static StringBuilder findBjInfoCount1(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT  count( 1 )   " +
                "from  " +
                "   dgmomptdgfgmprocessroutemx   " +
                "where  " +
                "   parentid in (  " +
                "   select  " +
                "      id   " +
                "   from  " +
                "      dgmomptdgfgmprocessroute   " +
                "   where  " +
                "      momcomponentgid in (  " +
                "      select  " +
                "         bom.momcomponentgid   " +
                "      from  " +
                "         dgmomptdgfgmbom bom   " +
                "      where  " +
                "         bom.momssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+ StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING()) +") )   " +
                "      )   " +
                "   ) ");
        return sql;
    }
    public static StringBuilder findBjInfoCount2(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT count( 1 )     " +
                "from    " +
                "    dgmomptdgfgmprocessroute     " +
                "where    " +
                "    momcomponentgid in (    " +
                "    select    " +
                "        bom.momcomponentgid     " +
                "    from    " +
                "        dgmomptdgfgmbom bom     " +
                "    where    " +
                "    bom.momssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") )     " +
                "    ) ");
        return sql;
    }
    public static StringBuilder findBjInfoCount3(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder("  SELECT count( 1 )      " +
                "from     " +
                "     dgmomptdgfgmbzcomponent      " +
                "where     " +
                "     id in (     " +
                "     select     " +
                "          cp.id      " +
                "     from     " +
                "          dgmomptdgfgmbzcomponent cp     " +
                "          left join dgmomptdgfgmbom bom on cp.id = bom.momcomponentid      " +
                "     where     " +
                "          cp.momdatastate = 0      " +
                "          and bom.momdatastate = 0      " +
                "          and bom.id is not null      " +
                "     and bom.momssbjguid in " +
                "  ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                "  ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") )      " +
                "     ) ");
        return sql;
    }
    public static StringBuilder findBjInfoCount4(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder("  SELECT count( 1 )        " +
                "from      " +
                "      dgmomptdgfgmbom       " +
                "where      " +
                "      momssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }
    public static StringBuilder findBjInfoCount5(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT count( 1 )       " +
                "from      " +
                "      dgmomptdgfgmcomponent      " +
                "where      " +
                "      ssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponent com where com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }
    public static StringBuilder findBjInfoCount6(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT count( 1 )       " +
                "from      " +
                "      dgmomptdgfgmcomponenttemp      " +
                "where      " +
                "      ssbjguid in " +
                " ( select com.ssbjguid from dgmomptdgfgmcomponenttemp com where com.isdelete = 0 and com.drawing in " +
                " ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }
    public static StringBuilder findBjInfoCount7(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT count( 1 ) from  capp_components_list_if_temp       " +
                " where      " +
                "      ssbjguid in " +
                "  ( select com.ssbjguid from capp_components_list_if_temp com where com.drawing in " +
                "  ("+StringUtils.conversionDataForIn(dgmomfgmjs.getDRAWING())+") ) ");
        return sql;
    }

    public static StringBuilder findBjInfoList1(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder("      " +
                "     " +
                " SELECT     " +
                "     SSBJGUID,     " +
                "     DRAWING,     " +
                "     SSBJBB,     " +
                "     COMP_NAME COMPNAME,     " +
                "     SUBSTR( FARM, 1, 3 ) FARM,     " +
                "     TO_CHAR( CREATE_DATE, 'YYYY-MM-DD HH24:MI:SS' ) CREATEDATE     " +
                " FROM     " +
                "     CAPP_COMPONENTS_LIST_IF_TEMP      " +
                " WHERE     " +
                "     SEQ_NO = '0'      " +
                "     AND CREATE_DATE IS NOT NULL      " +
                "     AND CREATE_DATE BETWEEN TO_DATE( '"+dgmomfgmjs.getSEARCHTIME1()+"', 'YYYY-MM-DD HH24:MI:SS' )      " +
                "     AND TO_DATE( '"+dgmomfgmjs.getSEARCHTIME2()+"', 'YYYY-MM-DD HH24:MI:SS' )      " +
                "     AND SUBSTR( FARM, 1, 3 ) IN ( '101', '102', '103' )      " +
                " ORDER BY     " +
                "     SUBSTR( FARM, 1, 3 ),     " +
                "     DRAWING,     " +
                "     SSBJBB DESC ");
        return sql;
    }
    public static StringBuilder findBjInfoList2(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder("        " +
                "       " +
                " SELECT       " +
                "       SSBJGUID,       " +
                "       DRAWING,       " +
                "       SSBJBB,       " +
                "       COMPNAME,       " +
                "       SUBSTR( FARM, 1, 3 ) FARM,       " +
                "       TO_CHAR( CREATEDATE, 'YYYY-MM-DD HH24:MI:SS' ) CREATEDATE        " +
                " FROM       " +
                "       DGMOMPTDGFGMCOMPONENTTEMP        " +
                " WHERE       " +
                "       ISDELETE = '0'        " +
                "       AND SEQNO = '0'        " +
                "       AND CREATEDATE IS NOT NULL        " +
                "       AND CREATEDATE BETWEEN TO_DATE( '"+dgmomfgmjs.getSEARCHTIME1()+"', 'YYYY-MM-DD HH24:MI:SS' )        " +
                "       AND TO_DATE( '"+dgmomfgmjs.getSEARCHTIME2()+"', 'YYYY-MM-DD HH24:MI:SS' )        " +
                "       AND SUBSTR( FARM, 1, 3 ) IN ( '101', '102', '103' )        " +
                " ORDER BY       " +
                "       SUBSTR( FARM, 1, 3 ),       " +
                "       DRAWING,       " +
                "       SSBJBB DESC ");
        return sql;
    }
    public static StringBuilder findBjInfoList3(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT       " +
                "       SSBJGUID,       " +
                "       DRAWING,       " +
                "       SSBJBB,       " +
                "       COMPNAME,       " +
                "       SUBSTR( FARM, 1, 3 ) FARM,       " +
                "       TO_CHAR( CREATEDATE, 'YYYY-MM-DD HH24:MI:SS' ) CREATEDATE       " +
                " FROM       " +
                "       DGMOMPTDGFGMCOMPONENT       " +
                " WHERE       " +
                "       ISDELETE = '0'        " +
                "       AND SEQNO = '0'        " +
                "       AND CREATEDATE IS NOT NULL        " +
                "       AND CREATEDATE BETWEEN TO_DATE( '"+dgmomfgmjs.getSEARCHTIME1()+"', 'YYYY-MM-DD HH24:MI:SS' )        " +
                "       AND TO_DATE( '"+dgmomfgmjs.getSEARCHTIME2()+"', 'YYYY-MM-DD HH24:MI:SS' )        " +
                "       AND SUBSTR( FARM, 1, 3 ) IN ( '101', '102', '103' )        " +
                " ORDER BY       " +
                "       SUBSTR( FARM, 1, 3 ),       " +
                "       DRAWING,       " +
                "       SSBJBB DESC ");
        return sql;
    }
    public static StringBuilder findBjInfoList4(DgMomFgmJs dgmomfgmjs) {
        StringBuilder sql = new StringBuilder(" SELECT       " +
                "       BOM.MOMSSBJGUID SSBJGUID,       " +
                "       COMP.DRAWING,       " +
                "       COMP.SSBJBB,       " +
                "       COMP.COMPNAME,       " +
                "       SUBSTR( COMP.FARM, 1, 3 ) FARM,       " +
                "       TO_CHAR(  BOM.VERSION, 'YYYY-MM-DD HH24:MI:SS' ) CREATEDATE        " +
                " FROM       " +
                "       DGMOMPTDGFGMBOM BOM       " +
                "       LEFT JOIN DGMOMPTDGFGMCOMPONENT COMP ON BOM.MOMCOMPONENTGID = COMP.ID        " +
                " WHERE       " +
                "       BOM.MOMDATASTATE = '0'        " +
                "       AND COMP.ISDELETE = '0'        " +
                "       AND COMP.SEQNO = '0'        " +
                "       AND BOM.VERSION IS NOT NULL        " +
                "       AND BOM.VERSION BETWEEN TO_DATE( '"+dgmomfgmjs.getSEARCHTIME1()+"', 'YYYY-MM-DD HH24:MI:SS' )        " +
                "       AND TO_DATE( '"+dgmomfgmjs.getSEARCHTIME2()+"', 'YYYY-MM-DD HH24:MI:SS' )        " +
                "       AND SUBSTR( COMP.FARM, 1, 3 ) IN ( '101', '102', '103' )        " +
                " ORDER BY       " +
                "       SUBSTR( COMP.FARM, 1, 3 ),       " +
                "       COMP.DRAWING,       " +
                "       COMP.SSBJBB DESC ");
        return sql;
    }
}
