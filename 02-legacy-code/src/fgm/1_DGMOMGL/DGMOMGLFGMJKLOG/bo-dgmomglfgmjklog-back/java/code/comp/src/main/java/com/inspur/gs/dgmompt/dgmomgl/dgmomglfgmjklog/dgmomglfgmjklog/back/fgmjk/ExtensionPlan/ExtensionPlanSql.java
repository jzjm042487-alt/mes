package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.DgMomBgRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan.DgMomPartPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

public class ExtensionPlanSql {


    public static StringBuilder findExtensionPlanSql(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   JH.ID,  " +
                "   JH.MOMSTATUS,  " +
                "   JH.MOMISFULLTURN,  " +
                "   TO_CHAR( JH.MOMPLANSTARTTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANSTARTTIMESTR,  " +
                "   BZ.MOMTEAMNAME,  " +
                "   NT.MOMLINENAME,  " +
                "   FB.MOMBLANKINGID,  " +
                "   JH.MOMPLANQUANTITY,  " +
                "   JH.MOMCOMPLETEQUANTITY,  " +
                "   GL.MOMJOBNUMBER,  " +
                "   GL.MOMPROJECTNAME,  " +
                "   GL.MOMPARTSDRAWINGNAME,  " +
                "   GL.MOMPARTSDRAWINGNUMBER,  " +
                "   FB.MOMCOMPONENTDRAWINGNO,  " +
                "   JH.MOMSPELLINGDETAIL,  " +
                "   fb.MOMPARTORDERPLANID AS MOMPARTID,  " +
                "   JH.MOMSPELLINGID,  " +
                "   JH.MOMDISPATCHINGDETAILORDERID,  " +
                "   FB.MOMPLJLBID,  " +
                "   JH.MOMFLAWDETECTIONVERIFICATION,  " +
                //"   fpdd.COMPONENTORDERID AS MOMPRODUCTIONORDERID,  " +
                "   JH.MOMBATCHPRODUCTIONORDERID,JH.MOMNOS," +
                "   detail.JHNO,NVL(JH.MOMWELDTYPE,'0') as MOMWELDTYPE,JH.MOMONEWELDJUNCTION,JH.MOMPRODUCTIONLINESID,jh.MOMREPAIRWELD   " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH  " +
                //"   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER fpdd ON fpdd.ID = JH.MOMBATCHPRODUCTIONORDERID  " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL detail ON detail.ID = JH.MOMDISPATCHLISTDETAILID   " +
                "WHERE  " +
                "   JH.MOMDATASTATE = '0'   " +
                //"   AND fpdd.HASDELETED = '0'   " +
                "");
        //搜索条件;
        //sql.append(" and jh.WORKSHOPLD in ("+extensionPlanInfo.getPRIVILEGE()+") ");

        sql.append(" and (detail.apsgenerate is null or detail.apsgenerate = '0')  ");


        if(!StringUtils.isNull(extensionPlanInfo.getID())){
            sql.append(" and JH.ID = '"+extensionPlanInfo.getID()+"' ");
        }
        //工号；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMJOBNUMBER())){
            sql.append(" and GL.MOMJOBNUMBER like '%"+extensionPlanInfo.getMOMJOBNUMBER()+"%' ");
        }
        //项目名称；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPROJECTNAME())){
            sql.append(" and GL.MOMPROJECTNAME like '%"+extensionPlanInfo.getMOMPROJECTNAME()+"%' ");
        }
        //部件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNUMBER())){
            sql.append(" and GL.MOMPARTSDRAWINGNUMBER like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"%' ");
        }
        //部件名称
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNAME())){
            sql.append(" and GL.MOMPARTSDRAWINGNAME like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNAME()+"%' ");
        }
        //零件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMCOMPONENTDRAWINGNO())){
            sql.append(" and FB.MOMCOMPONENTDRAWINGNO like '%"+extensionPlanInfo.getMOMCOMPONENTDRAWINGNO()+"%' ");
        }
        //产线
        if(!StringUtils.isNull(extensionPlanInfo.getMOMLINENAME())){
            sql.append(" and NT.MOMLINENAME = '"+extensionPlanInfo.getMOMLINENAME()+"' ");
        }
        //数据状态，0: 未开始,1: 生产中,2: 已完工,
        if(!StringUtils.isNull(extensionPlanInfo.getMOMSTATUS())){
            sql.append(" and JH.MOMSTATUS IN ("+extensionPlanInfo.getMOMSTATUS()+") ");
        }
        //任务类型
        if(!StringUtils.isNull(extensionPlanInfo.getMOMMACHINEWELDTYPE())){
            sql.append(" and JH.MOMMACHINEWELDTYPE = '"+extensionPlanInfo.getMOMMACHINEWELDTYPE()+"' ");
        }
        sql.append(" order by JH.MOMPLANSTARTTIME desc");
        return sql;
    }



    public static StringBuilder findExtensionPlanSqlCount(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                " count(1)  " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH  " +
                //"   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER fpdd ON fpdd.ID = JH.MOMBATCHPRODUCTIONORDERID  " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL detail ON detail.ID = JH.MOMDISPATCHLISTDETAILID   " +
                "WHERE  " +
                "   JH.MOMDATASTATE = '0'   " +
                //"   AND fpdd.HASDELETED = '0'   " +
                "");
        //搜索条件;
        //sql.append(" and jh.WORKSHOPLD in ("+extensionPlanInfo.getPRIVILEGE()+") ");

        sql.append(" and (detail.apsgenerate is null or detail.apsgenerate = '0')  ");

        if(!StringUtils.isNull(extensionPlanInfo.getID())){
            sql.append(" and JH.ID = '"+extensionPlanInfo.getID()+"' ");
        }
        //工号；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMJOBNUMBER())){
            sql.append(" and GL.MOMJOBNUMBER like '%"+extensionPlanInfo.getMOMJOBNUMBER()+"%' ");
        }
        //项目名称；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPROJECTNAME())){
            sql.append(" and GL.MOMPROJECTNAME like '%"+extensionPlanInfo.getMOMPROJECTNAME()+"%' ");
        }
        //部件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNUMBER())){
            sql.append(" and GL.MOMPARTSDRAWINGNUMBER like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"%' ");
        }
        //部件名称
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNAME())){
            sql.append(" and GL.MOMPARTSDRAWINGNAME like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNAME()+"%' ");
        }
        //零件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMCOMPONENTDRAWINGNO())){
            sql.append(" and FB.MOMCOMPONENTDRAWINGNO like '%"+extensionPlanInfo.getMOMCOMPONENTDRAWINGNO()+"%' ");
        }
        //产线
        if(!StringUtils.isNull(extensionPlanInfo.getMOMLINENAME())){
            sql.append(" and NT.MOMLINENAME = '"+extensionPlanInfo.getMOMLINENAME()+"' ");
        }
        //数据状态，0: 未开始,1: 生产中,2: 已完工,
        if(!StringUtils.isNull(extensionPlanInfo.getMOMSTATUS())){
            sql.append(" and JH.MOMSTATUS IN ("+extensionPlanInfo.getMOMSTATUS()+") ");
        }
        //任务类型
        if(!StringUtils.isNull(extensionPlanInfo.getMOMMACHINEWELDTYPE())){
            sql.append(" and JH.MOMMACHINEWELDTYPE = '"+extensionPlanInfo.getMOMMACHINEWELDTYPE()+"' ");
        }
        sql.append(" order by JH.MOMPLANSTARTTIME desc");
        return sql;
    }

    public static StringBuilder findExtensionPlanSql111(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   JH.ID,   " +
                "   JH.MOMSTATUS,   " +
                "   JH.MOMISFULLTURN,   " +
                "   TO_CHAR( JH.MOMPLANSTARTTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANSTARTTIMESTR,   " +
                "   BZ.MOMTEAMNAME,   " +
                "   NT.MOMLINENAME,   " +
                "   FB.MOMBLANKINGID,   " +
                "   JH.MOMPLANQUANTITY,   " +
                "   JH.MOMCOMPLETEQUANTITY,   " +
                "   GL.MOMJOBNUMBER,   " +
                "   GL.MOMPROJECTNAME,   " +
                "   GL.MOMPARTSDRAWINGNAME,   " +
                "   GL.MOMPARTSDRAWINGNUMBER,   " +
                "   FB.MOMCOMPONENTDRAWINGNO,   " +
                "   JH.MOMSPELLINGDETAIL,   " +
//                "   ljdd.ID AS MOMPRODUCTIONORDERID,   " +
                "   fpdd.COMPONENTORDERID AS MOMPRODUCTIONORDERID,"+
                "   fb.MOMPARTORDERPLANID AS MOMPARTID,   " +
                "   JH.MOMSPELLINGID,JH.MOMDISPATCHINGDETAILORDERID,FB.MOMPLJLBID,JH.MOMFLAWDETECTIONVERIFICATION    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH   " +
                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER fpdd ON fpdd.ID = JH.MOMBATCHPRODUCTIONORDERID "+
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                //"   LEFT JOIN DGMOMPTCOMPONENTORDER ljdd ON FB.MOMPRODUCTIONORDERID = ljdd.ID   " +
                " WHERE   " +
                "   JH.MOMDATASTATE = 0    " +
                "   AND fpdd.HASDELETED = 0  " +
                "");
        //搜索条件;

        if(!StringUtils.isNull(extensionPlanInfo.getID())){
            sql.append(" and JH.ID = '"+extensionPlanInfo.getID()+"' ");
        }
        sql.append(" order by JH.MOMPLANSTARTTIME desc");
        return sql;
    }

    public static StringBuilder findExtensionPlanSqlWXF(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   JH.ID,   " +
                "   JH.MOMSTATUS,   " +
                "   JH.MOMISFULLTURN,   " +
                "   TO_CHAR( JH.MOMPLANSTARTTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANSTARTTIMESTR,   " +
                "   TO_CHAR( JH.MOMPLANENDTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANENDTIMESTR, "+
                "   BZ.MOMTEAMNAME,   " +
                "   NT.MOMLINENAME,   " +
                "   FB.MOMBLANKINGID,   " +
                "   JH.MOMPLANQUANTITY,   " +
                "   JH.MOMCOMPLETEQUANTITY,   " +
                "   GL.MOMJOBNUMBER,   " +
                "   GL.MOMPROJECTNAME,   " +
                "   GL.MOMPARTSDRAWINGNAME,   " +
                "   GL.MOMPARTSDRAWINGNUMBER,   " +
                "   FB.MOMCOMPONENTDRAWINGNO,   " +
                "   JH.MOMSPELLINGDETAIL,   " +
                //"   ljdd.ID AS MOMPRODUCTIONORDERID,   " +
                "   fb.MOMPARTORDERPLANID AS MOMPARTID,   " +
                "   JH.MOMSPELLINGID," +
                "   JH.MOMDISPATCHINGDETAILORDERID," +
                "   FB.MOMPLJLBID," +
                "   JH.MOMFLAWDETECTIONVERIFICATION," +
                "   detail.GROUPNO,JH.MOMBY5,JH.MOMLENGTH,jh.MOMDISCHARGELENGTH,detail.jhno    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH   " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                //"   LEFT JOIN DGMOMPTCOMPONENTORDER ljdd ON FB.MOMPRODUCTIONORDERID = ljdd.ID   " +
                "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL detail ON detail.ID = jh.MOMDISPATCHLISTDETAILID "+
                " WHERE   " +
                "   JH.MOMDATASTATE = 0  " +
                "   AND DETAIL.HASDELETED = 0   " +
                //"   AND LJDD.HASDELETED = 0 " +
                "   AND detail.APSGENERATE = 1  " +
                "");
        //搜索条件;

        if(!StringUtils.isNull(extensionPlanInfo.getID())){
            sql.append(" and JH.ID IN ("+StringUtils.conversionDataForIn(extensionPlanInfo.getID())+") ");
        }

        //元件图号
        if(!StringUtils.isNull(extensionPlanInfo.getJHNO())){
            sql.append(" and detail.jhno like '%"+extensionPlanInfo.getJHNO()+"%' ");
        }
        //工号；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMJOBNUMBER())){
            sql.append(" and GL.MOMJOBNUMBER like '%"+extensionPlanInfo.getMOMJOBNUMBER()+"%' ");
        }
        //项目名称；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPROJECTNAME())){
            sql.append(" and GL.MOMPROJECTNAME like '%"+extensionPlanInfo.getMOMPROJECTNAME()+"%' ");
        }
        //部件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNUMBER())){
            sql.append(" and GL.MOMPARTSDRAWINGNUMBER like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"%' ");
        }
        //部件名称
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNAME())){
            sql.append(" and GL.MOMPARTSDRAWINGNAME like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNAME()+"%' ");
        }
        //momcomponentdrawingno:零件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMCOMPONENTDRAWINGNO())){
            sql.append(" and FB.MOMCOMPONENTDRAWINGNO like '%"+extensionPlanInfo.getMOMCOMPONENTDRAWINGNO()+"%' ");
        }
        //产线
        if(!StringUtils.isNull(extensionPlanInfo.getMOMLINEID())){
            sql.append(" and JH.MOMPRODUCTIONLINESID = '"+extensionPlanInfo.getMOMLINEID()+"' ");
        }
        //========================================================================================================
        //momby5:下发状态
        if(!StringUtils.isNull(extensionPlanInfo.getMOMBY5()) && extensionPlanInfo.getMOMBY5().equals("1") ){
            sql.append(" and JH.MOMBY5 = '"+extensionPlanInfo.getMOMBY5()+"'  ");
        }else if(!StringUtils.isNull(extensionPlanInfo.getMOMBY5()) && extensionPlanInfo.getMOMBY5().equals("0")){
            sql.append(" and (JH.MOMBY5 = '"+extensionPlanInfo.getMOMBY5()+"' or JH.MOMBY5 is null)  ");
        }
        //=======================时间范围搜索=============================
        //日期搜索（开始时间搜索范围） momplanstarttime1
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANSTARTTIMESTR1())){
            sql.append(" and JH.MOMPLANSTARTTIME >= TO_DATE('"+extensionPlanInfo.getMOMPLANSTARTTIMESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
        }
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANSTARTTIMESTR2())){
            sql.append(" and JH.MOMPLANSTARTTIME <= TO_DATE('"+extensionPlanInfo.getMOMPLANSTARTTIMESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
        }
        //日期搜索（结束时间搜索范围）momplanendtimestr1
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANENDTIMESTR1())){
            sql.append(" and JH.MOMPLANENDTIME >= TO_DATE('"+extensionPlanInfo.getMOMPLANENDTIMESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
        }
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANENDTIMESTR2())){
            sql.append(" and JH.MOMPLANENDTIME <= TO_DATE('"+extensionPlanInfo.getMOMPLANENDTIMESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
        }
        //========================================================================================================
        sql.append(" order by NT.MOMLINENAME,JH.MOMPLANSTARTTIME desc");
        return sql;
    }

    public static StringBuilder findExtensionPlanSqlWXF103(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   JH.ID,   " +
                "   JH.MOMSTATUS,   " +
                "   JH.MOMISFULLTURN,   " +
                "   TO_CHAR( JH.MOMPLANSTARTTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANSTARTTIMESTR,   " +
                "   TO_CHAR( JH.MOMPLANENDTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANENDTIMESTR, "+
                "   BZ.MOMTEAMNAME,   " +
                "   NT.MOMLINENAME,   " +
                "   FB.MOMBLANKINGID,   " +
                "   JH.MOMPLANQUANTITY,   " +
                "   JH.MOMCOMPLETEQUANTITY,   " +
                "   GL.MOMJOBNUMBER,   " +
                "   GL.MOMPROJECTNAME,   " +
                "   GL.MOMPARTSDRAWINGNAME,   " +
                "   GL.MOMPARTSDRAWINGNUMBER,   " +
                "   FB.MOMCOMPONENTDRAWINGNO,   " +
                "   JH.MOMSPELLINGDETAIL,   " +
                //"   ljdd.ID AS MOMPRODUCTIONORDERID,   " +
                "   fb.MOMPARTORDERPLANID AS MOMPARTID,   " +
                "   JH.MOMSPELLINGID," +
                "   JH.MOMDISPATCHINGDETAILORDERID," +
                "   FB.MOMPLJLBID," +
                "   JH.MOMFLAWDETECTIONVERIFICATION," +
                "   detail.GROUPNO,JH.MOMBY5,JH.MOMLENGTH,jh.MOMDISCHARGELENGTH,detail.jhno    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH   " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                //"   LEFT JOIN DGMOMPTCOMPONENTORDER ljdd ON FB.MOMPRODUCTIONORDERID = ljdd.ID   " +
                "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL detail ON detail.ID = jh.MOMDISPATCHLISTDETAILID "+
                " WHERE   " +
                "   JH.MOMDATASTATE = 0  " +
                //"   AND DETAIL.HASDELETED = 0   " +
                //"   AND LJDD.HASDELETED = 0 " +
                //"   AND detail.APSGENERATE = 1  " +
                "");
        //搜索条件;

        if(!StringUtils.isNull(extensionPlanInfo.getID())){
            sql.append(" and JH.ID IN ("+StringUtils.conversionDataForIn(extensionPlanInfo.getID())+") ");
        }

        //元件图号
        if(!StringUtils.isNull(extensionPlanInfo.getJHNO())){
            sql.append(" and detail.jhno like '%"+extensionPlanInfo.getJHNO()+"%' ");
        }
        //工号；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMJOBNUMBER())){
            sql.append(" and GL.MOMJOBNUMBER like '%"+extensionPlanInfo.getMOMJOBNUMBER()+"%' ");
        }
        //项目名称；
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPROJECTNAME())){
            sql.append(" and GL.MOMPROJECTNAME like '%"+extensionPlanInfo.getMOMPROJECTNAME()+"%' ");
        }
        //部件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNUMBER())){
            sql.append(" and GL.MOMPARTSDRAWINGNUMBER like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"%' ");
        }
        //部件名称
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPARTSDRAWINGNAME())){
            sql.append(" and GL.MOMPARTSDRAWINGNAME like '%"+extensionPlanInfo.getMOMPARTSDRAWINGNAME()+"%' ");
        }
        //momcomponentdrawingno:零件图号
        if(!StringUtils.isNull(extensionPlanInfo.getMOMCOMPONENTDRAWINGNO())){
            sql.append(" and FB.MOMCOMPONENTDRAWINGNO like '%"+extensionPlanInfo.getMOMCOMPONENTDRAWINGNO()+"%' ");
        }
        //产线
        if(!StringUtils.isNull(extensionPlanInfo.getMOMLINEID())){
            sql.append(" and JH.MOMPRODUCTIONLINESID = '"+extensionPlanInfo.getMOMLINEID()+"' ");
        }
        //========================================================================================================
        //momby5:下发状态
        if(!StringUtils.isNull(extensionPlanInfo.getMOMBY5()) && extensionPlanInfo.getMOMBY5().equals("1") ){
            sql.append(" and JH.MOMBY5 = '"+extensionPlanInfo.getMOMBY5()+"'  ");
        }else if(!StringUtils.isNull(extensionPlanInfo.getMOMBY5()) && extensionPlanInfo.getMOMBY5().equals("0")){
            sql.append(" and (JH.MOMBY5 = '"+extensionPlanInfo.getMOMBY5()+"' or JH.MOMBY5 is null)  ");
        }
        //=======================时间范围搜索=============================
        //日期搜索（开始时间搜索范围） momplanstarttime1
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANSTARTTIMESTR1())){
            sql.append(" and JH.MOMPLANSTARTTIME >= TO_DATE('"+extensionPlanInfo.getMOMPLANSTARTTIMESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
        }
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANSTARTTIMESTR2())){
            sql.append(" and JH.MOMPLANSTARTTIME <= TO_DATE('"+extensionPlanInfo.getMOMPLANSTARTTIMESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
        }
        //日期搜索（结束时间搜索范围）momplanendtimestr1
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANENDTIMESTR1())){
            sql.append(" and JH.MOMPLANENDTIME >= TO_DATE('"+extensionPlanInfo.getMOMPLANENDTIMESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
        }
        if(!StringUtils.isNull(extensionPlanInfo.getMOMPLANENDTIMESTR2())){
            sql.append(" and JH.MOMPLANENDTIME <= TO_DATE('"+extensionPlanInfo.getMOMPLANENDTIMESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
        }
        //========================================================================================================
        sql.append(" order by NT.MOMLINENAME,JH.MOMPLANSTARTTIME desc");
        return sql;
    }



    public static StringBuilder findWxfExtensionPlanSql(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "    JH.ID,  " +
                "    JH.MOMSTATUS,  " +
                "    JH.MOMISFULLTURN,  " +
                "    TO_CHAR( JH.MOMPLANSTARTTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANSTARTTIMESTR,   " +
                "    TO_CHAR( JH.MOMPLANENDTIME, 'YYYY-MM-DD HH24:MI:SS' ) AS MOMPLANENDTIMESTR, "+
                "    BZ.MOMTEAMNAME,  " +
                "    NT.MOMLINENAME,  " +
                "    FB.MOMBLANKINGID,  " +
                "    JH.MOMPLANQUANTITY,  " +
                "    JH.MOMCOMPLETEQUANTITY,  " +
                "    GL.MOMJOBNUMBER,  " +
                "    GL.MOMPROJECTNAME,  " +
                "    GL.MOMPARTSDRAWINGNAME,  " +
                "    GL.MOMPARTSDRAWINGNUMBER,  " +
                "    FB.MOMCOMPONENTDRAWINGNO,  " +
                "    JH.MOMSPELLINGDETAIL,  " +
                //"    ljdd.ID AS MOMPRODUCTIONORDERID,  " +
                "    batch.PARTORDERPLANID AS MOMPARTID,  " +
                "    JH.MOMSPELLINGID,  " +
                "    JH.MOMPRODUCTIONLINESID,  " +
                "    JH.MOMBATCHPRODUCTIONORDERID,  " +
                "    batch.BEGINDATE AS BEGINDATESTR,  " +
                "    batch.ENDDATE AS ENDDATESTR,  " +
                "    bc.MOMCLASSESNAME,  " +
                "    JH.MOMDISPATCHINGDETAILORDERID,DISDETAIL.SEQUENCENO,FB.MOMBLANKINGLENGTH,FB.MOMWELDINGDIRECTION,FB.MOMNONUMBER,JH.MOMWAVENUMBER   " +
                " FROM  " +
                "    DGMOMPTDGMOMGLLJSCZXJCBJH JH  " +
                "    LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON JH.MOMBATCHPRODUCTIONORDERID = batch.ID  " +
                "    LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID  " +
                "    LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID  " +
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID  " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID  " +
                //"    LEFT JOIN DGMOMPTCOMPONENTORDER ljdd ON INSTR(batch.COMPONENTORDERIDS,ljdd.ID) > 0  " +
                "    LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE bc ON bc.ID = JH.MOMCLASSESID  " +
                "    LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disdetail ON disdetail.ID = JH.MOMDISPATCHLISTDETAILID "+
                " WHERE  " +
                "    JH.MOMDATASTATE = 0  " +
                //"    AND ljdd.HASDELETED = 0   " +
                "    AND batch.HASDELETED = 0 " +
                "    AND disdetail.APSGENERATE = 1   " +
                "    ");

        if(!StringUtils.isNull(extensionPlanInfo.getID())){
            sql.append(" and JH.ID IN ("+StringUtils.conversionDataForIn(extensionPlanInfo.getID())+") ");
        }

        sql.append(" order by JH.MOMPLANSTARTTIME desc");
        return sql;
    }



    public static StringBuilder findPfMxListByID(String momspellingid,String hjfs,String gyd_numbers) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   mx.MOMSERIALNUMBER,   " +
                "   mx.MOMLENGTH,   " +
                "   mx.MOMMATERIAL,   " +
                "   mx.MOMSPECIFICATION,   " +
                "   mx.MOMLENGTH,   " +
                "   mx.MOMLEFTPOLISH,   " +
                "   mx.MOMLEFTCHAMFER,   " +
                "   mx.MOMLEFTINSIDEBORING,   " +
                "   mx.MOMLEFTWELD,   " +
                "   mx.MOMRIGHTPOLISH,   " +
                "   mx.MOMRIGHTCHAMFER,   " +
                "   mx.MOMRIGHTINSIDEBORING,   " +
                "   mx.MOMRIGHTWELD,   " +
                "   mx.MOMLEFTNECKING,   " +
                "   mx.MOMRIGHTNECKING,mx.MOMISSTANDARDEND  " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX mx    " +
                " WHERE   " +
                "   mx.MOMDATASTATE = 0    " +
                "   AND mx.PARENTID = '"+momspellingid+"'   " +
                //"   mx.MOMSERIALNUMBER IN ("+StringUtils.conversionDataForIn(gyd_numbers)+") "+
                "    ");
        if(!StringUtils.isEmpty(gyd_numbers)){
            sql.append(" AND mx.MOMSERIALNUMBER IN ("+StringUtils.conversionDataForIn(gyd_numbers)+") ");
        }
        sql.append(" ORDER BY TO_NUMBER(mx.MOMSERIALNUMBER, '999999')  "+hjfs+" ");

        return sql;
    }

    public static StringBuilder findPfInfoByID(String momspellingid) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                " pfb.ID, " +
                " pfb.MOMPARTORDERPLANID, " +
                " pfb.MOMJOBNUMBER, " +
                " pfb.MOMPARTDRAWINGNO, " +
                " pfb.MOMNONUMBER, " +
                " pfb.MOMROOTNUMBER, " +
                " pfmx.MOMSERIALNUMBER,pfb.MOMCOMPONENTDRAWINGNO " +
                " FROM DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx " +
                " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID " +
                " WHERE pfb.ID = '" + momspellingid + "' " +
                " AND pfb.MOMDATASTATE = 0 " +
                " AND pfmx.MOMDATASTATE = 0 " +
                " ORDER BY TO_NUMBER(pfmx.MOMSERIALNUMBER, '999999') ");
        return sql;
    }

    /**
     * 根据工号和部件图号查询拼法主表列表（单根逻辑外层循环使用）
     */
    public static StringBuilder findPfMainByJobAndPart(String jobNumber, String partDrawingNo) {
        StringBuilder sql = new StringBuilder(" SELECT * FROM ( " +
                " SELECT " +
                " ID, " +
                " MOMJOBNUMBER, " +
                " MOMPARTDRAWINGNO MOMPARTSDRAWINGNUMBER, " +
                " MOMROOTNUMBER, " +
                " MOMROOTNUMBERZY,MOMPLJLBID " +
                " FROM DGMOMPTDGMOMGLLXWLGLLJPFB " +
                " WHERE MOMDATASTATE = 0 " +
                "   AND NVL(MOMROOTNUMBERZY,0) < MOMROOTNUMBER ");
        if (!StringUtils.isNull(jobNumber)) {
            sql.append(" AND MOMJOBNUMBER = '").append(jobNumber).append("' ");
        }
        if (!StringUtils.isNull(partDrawingNo)) {
            sql.append(" AND MOMPARTDRAWINGNO = '").append(partDrawingNo).append("' ");
        }
        sql.append(" ORDER BY ID ");
        sql.append(" ) WHERE ROWNUM <= 1000 ");
        return sql;
    }

    /**
     * 更新拼法主表已占用根数
     */
    public static StringBuilder updatePfRootNumberZy(String pfId) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLXWLGLLJPFB " +
                " SET MOMROOTNUMBERZY = NVL(MOMROOTNUMBERZY,0) + 1 " +
                " WHERE ID = '" + pfId + "' " +
                " AND NVL(MOMROOTNUMBERZY,0) < MOMROOTNUMBER ");
        return sql;
    }

    public static StringBuilder insertDgMomBgRecordsSql(DgMomBgRecords dgMomBgRecords1) {
        //MOMPEPORTINGWORKER:报工人
        //MOMENDTIME:报工时间
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglsczxbzbg (" +
                "ID," +
                "MOMPEPORTINGWORKER," +
                "MOMENDTIME," +
                "MOMPARTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMCOMPONENTORDERID," +
                "MOMHEADERCODE," +   //头码
                "MOMTAILCODE," +     //未码
                "MOMWELDINGDIRECTION," +
                "MOMEXTENSIONPLANID," +
                "MOMPARTORDER," +
                "MOMDISPATCHORDER," +
                "MOMDISPATCHORDERDETAIL,MOMPEPORTINGWORKERCODE,MOMBY11"+
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;

    }

    public static StringBuilder updateExtensionPlanScheduleYWG() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLJSCZXJCBJH SET MOMSTATUS = ?,MOMCOMPLETEQUANTITY =? WHERE ID = ?  ");
        return sql;
    }


    public static StringBuilder findMomProductionOrderInfo(String momproductionorderid) {
        StringBuilder sql = new StringBuilder(" SELECT ID,FINISHQTY as MOMCOMPLETEQUANTITY,QTY as MOMPLANQUANTITY " +
                " FROM DGMOMPTCOMPONENTORDER WHERE ID = '"+momproductionorderid+"'  ");
        return sql;
    }

    public static StringBuilder findProductionLineInfoList() {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    LIN.ID,    " +
                "    LIN.MOMLINENAME     " +
                " FROM    " +
                "    DGMOMPTDGYJYLINEMANAGEMENT LIN     " +
                " WHERE    " +
                "    LIN.MOMDATASTATE = 0 ");
        return sql;
    }

    public static StringBuilder findDgMomllxhfb(DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx,String mompljlbid) {


        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLLXHFB WHERE MOMDATASTATE = 0 ");
        //母材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL1())){
            sql.append(" and  ((MOMPARENTMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL1()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMPARENTOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMPARENTWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"' ");
            }
        }
        //子材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL2())){
            sql.append(" and  MOMSUBMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL2()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMSUBOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMSUBWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"') ");
            }
        }

        //条件替换=========================================================================================================================

        //母材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL1())){
            sql.append(" or  (MOMSUBMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL1()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMSUBOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMSUBWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"' ");
            }
        }
        //子材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL2())){
            sql.append(" and  MOMPARENTMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL2()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMPARENTOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMPARENTWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"')) ");
            }
        }

        //坡口形式
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER1())){
            sql.append(" and MOMGROOVETYPE = '"+dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER1()+"' ");
        }
        //焊接方法
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMLEFTWELD1())){
            sql.append(" and MOMWELDINGMETHOD = '"+dgMomgllxwlglljpfbmx.getMOMLEFTWELD1()+"' ");
        }
        sql.append(" and MOMPLJLBID = '"+mompljlbid+"' ");

        return sql;
    }


    public static StringBuilder findDgMomllxhfb103(DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx,String mompljlbid,String mompartid) {


        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLLXHFB WHERE MOMDATASTATE = 0 ");
        //母材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL1())){
            sql.append(" and  ((MOMPARENTMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL1()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMPARENTOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMPARENTWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"' ");
            }
        }
        //子材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL2())){
            sql.append(" and  MOMSUBMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL2()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMSUBOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMSUBWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"') ");
            }
        }

        //条件替换=========================================================================================================================

        //母材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL1())){
            sql.append(" or  (MOMSUBMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL1()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION1();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMSUBOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMSUBWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"' ");
            }
        }
        //子材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL2())){
            sql.append(" and  MOMPARENTMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL2()+"'   ");
        }
        //规格：
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2())){
            String momspecifications = dgMomgllxwlglljpfbmx.getMOMSPECIFICATION2();
            if(momspecifications.contains("×")){
                momspecifications = momspecifications.replace("φ","");
                //材料直径(mm)
                //材料壁厚(mm)
                sql.append(" and MOMPARENTOUTSIDEDIAMETER = '"+new BigDecimal(momspecifications.split("×")[0]+"").toString()+"' ");
                sql.append(" and MOMPARENTWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"')) ");
            }
        }

//        //坡口形式
//        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER1())){
//            sql.append(" and MOMGROOVETYPE = '"+dgMomgllxwlglljpfbmx.getMOMLEFTCHAMFER1()+"' ");
//        }
//        //焊接方法
//        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMLEFTWELD1())){
//            sql.append(" and MOMWELDINGMETHOD = '"+dgMomgllxwlglljpfbmx.getMOMLEFTWELD1()+"' ");
//        }


        sql.append(" and MOMPLJLBID = '"+mompljlbid+"' ");

        sql.append(" and MOMPARTORDERPLANID = '"+mompartid+"' ");

        return sql;
    }

    public static StringBuilder findHfMXInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   *    " +
                " FROM   " +
                "   (   " +
                "   SELECT   " +
                "      ID,   " +
                "      MOMWELDCODE    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXHFMXB MXB    " +
                "   WHERE   " +
                "      MXB.PARENTID = '"+id+"'    " +
                "      AND MXB.MOMDATASTATE = '0'    " +
                "      AND mxb.MOMISOCCUPY = '0'    " +
                "   ORDER BY   " +
                "      TO_NUMBER( MOMWELDCODE, '999999' )    " +
                "   ) aa    " +
                " WHERE   " +
                "   ROWNUM = 1   ");
        return sql;
    }



    public static StringBuilder findHfMXInfoXN(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   *    " +
                " FROM   " +
                "   (   " +
                "   SELECT   " +
                "      ID,   " +
                "      MOMWELDCODE    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXHFMXB MXB    " +
                "   WHERE   " +
                "      MXB.PARENTID = '"+id+"'    " +
                "      AND MXB.MOMDATASTATE = '0'    " +
                "      AND mxb.MOMISOCCUPYXN = '0'    " +
                "   ORDER BY   " +
                "      TO_NUMBER( MOMWELDCODE, '999999' )    " +
                "   ) aa    " +
                " WHERE   " +
                "   ROWNUM = 1   ");
        return sql;
    }


    public static StringBuilder findHfMXInfo103(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   *    " +
                " FROM   " +
                "   (   " +
                "   SELECT   " +
                "      ID,   " +
                "      MOMWELDCODE    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXHFMXB MXB    " +
                "   WHERE   " +
                "      MXB.PARENTID IN ("+StringUtils.conversionDataForIn(id)+")    " +
                "      AND MXB.MOMDATASTATE = '0'    " +
                "      AND mxb.MOMISOCCUPY = '0'    " +
                "   ORDER BY MXB.PARENTID,   " +
                "      TO_NUMBER( MOMWELDCODE, '999999' )    " +
                "   ) aa    " +
                " WHERE   " +
                "   ROWNUM = 1   ");
        return sql;
    }

    public static StringBuilder updatHfMxByIds(String id,String zzpId,String hkwzxh) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxhfmxb " +
                "   set  " +
                " momisoccupy = '1'," +
                " GZZPID = '"+zzpId+"'," +
                " ZZPID = '"+zzpId+"'," +
                " HKWZXH='"+hkwzxh+"' " +
                " where id = '"+id+"'   ");
        return sql;
    }



    public static StringBuilder updatHfMxByIdsXN(String id,String zzpId,String hkwzxh) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxhfmxb " +
                "   set  " +
                " MOMISOCCUPYXN = '1'," +
                " GZZPIDXN = '"+zzpId+"'," +
                " ZZPIDXN = '"+zzpId+"'," +
                " HKWZXHXN ='"+hkwzxh+"' " +
                " where id = '"+id+"'   ");
        return sql;
    }




    public static StringBuilder updatHfMxByIds222(String id,String zzpId, String hkwzxh,
                                                  String welding_order, String welding_type, String gather_time, String remarks,
                                                  String welding_starttime, String welding_endtime, String upper_v, String lower_v,
                                                  String upper_i,String lower_i,String weldingtorch_no
    ) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxhfmxb " +
                "   set  " +
                " MOMISOCCUPY = '1'," +
                " GZZPID = '"+zzpId+"'," +
                " ZZPID = '"+zzpId+"'," +
                " HKWZXH='"+hkwzxh+"', " +
                " welding_order='"+welding_order+"', " +
                " welding_type='"+welding_type+"', " +
                " gather_time='"+gather_time+"', " +
                " remarks='"+remarks+"', " +
                " welding_starttime='"+welding_starttime+"', " +
                " welding_endtime='"+welding_endtime+"', " +
                " upper_v='"+upper_v+"', " +
                " lower_v='"+lower_v+"', " +
                " upper_i='"+upper_i+"', " +
                " lower_i='"+lower_i+"', " +
                " weldingtorch_no='"+weldingtorch_no+"' " +
                " where id = '"+id+"'   ");
        return sql;
    }


    public static StringBuilder updatHfMxByIds222XN(String id,String zzpId, String hkwzxh,
                                                    String welding_order, String welding_type, String gather_time, String remarks,
                                                    String welding_starttime, String welding_endtime, String upper_v, String lower_v,
                                                    String upper_i,String lower_i,String weldingtorch_no
    ) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxhfmxb " +
                "   set  " +
                " MOMISOCCUPYXN = '1'," +
                " GZZPIDXN = '"+zzpId+"'," +
                " ZZPIDXN = '"+zzpId+"'," +
                " HKWZXHXN ='"+hkwzxh+"', " +
                " WELDING_ORDERXN ='"+welding_order+"', " +
                " WELDING_TYPEXN ='"+welding_type+"', " +
                " GATHER_TIMEXN ='"+gather_time+"', " +
                " REMARKSXN='"+remarks+"', " +
                " WELDING_STARTTIMEXN='"+welding_starttime+"', " +
                " WELDING_ENDTIMEXN='"+welding_endtime+"', " +
                " UPPER_VXN ='"+upper_v+"', " +
                " LOWER_VXN ='"+lower_v+"', " +
                " UPPER_IXN ='"+upper_i+"', " +
                " LOWER_IXN = '"+lower_i+"', " +
                " WELDINGTORCH_NOXN='"+weldingtorch_no+"' " +
                " where id = '"+id+"'   ");
        return sql;
    }



    public static StringBuilder insertZzpKcsql(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (" +
                "ID," +
                "MOMCOMPONENTDRAWINGNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "VERSION," +
                "MOMDATASTATE,"+
                "MOMEXTENSIONFORM," +
                "MOMJOBNUMBER," +
                "MOMLENGTH," +
                "MOMPARTDRAWINGNUMBER," +
                "MOMRELATEDPROCESSES," +
                "MOMTUBECOILTAILCODE," +
                "MOMTUBECOILTOPCODE," +
                "MOMMATERIALTYPE," +
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME,MOMMATERIALFORM,MOMMATERIALSTATE,MOMBATCHPRODUCTIONORDERID," +
                "MOMMATERIALID,MOMLINEID,MOMBY3,MOMBY4,MOMBY5,MOMBY6,MOMBY2,MOMBY11) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }


    public static StringBuilder insertZzpKcsql555(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (" +
                "ID," +
                "MOMCOMPONENTDRAWINGNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "VERSION," +
                "MOMDATASTATE,"+
                "MOMEXTENSIONFORM," +
                "MOMJOBNUMBER," +
                "MOMLENGTH," +
                "MOMPARTDRAWINGNUMBER," +
                "MOMRELATEDPROCESSES," +
                "MOMTUBECOILTAILCODE," +
                "MOMTUBECOILTOPCODE," +
                "MOMMATERIALTYPE," +
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME,MOMMATERIALFORM,MOMMATERIALSTATE,MOMBATCHPRODUCTIONORDERID," +
                "MOMMATERIALID,MOMLINEID,MOMBY3,MOMBY4,MOMBY5,MOMBY6,MOMBY2,MOMBY11,MOMBY16) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }

    public static StringBuilder insertZzpKcsql333(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (" +
                "ID," +
                "MOMCOMPONENTDRAWINGNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "VERSION," +
                "MOMDATASTATE,"+
                "MOMEXTENSIONFORM," +
                "MOMJOBNUMBER," +
                "MOMLENGTH," +
                "MOMPARTDRAWINGNUMBER," +
                "MOMRELATEDPROCESSES," +
                "MOMTUBECOILTAILCODE," +
                "MOMTUBECOILTOPCODE," +
                "MOMMATERIALTYPE," +
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME," +
                "MOMMATERIALFORM,MOMMATERIALSTATE,MOMBATCHNO,MOMBATCHPRODUCTIONORDERID,WORKSHOPLD) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }

    public static StringBuilder insertZzpKcsql444(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (" +
                "ID," +
                "MOMCOMPONENTDRAWINGNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "VERSION," +
                "MOMDATASTATE,"+
                "MOMEXTENSIONFORM," +
                "MOMJOBNUMBER," +
                "MOMLENGTH," +
                "MOMPARTDRAWINGNUMBER," +
                "MOMRELATEDPROCESSES," +
                "MOMTUBECOILTAILCODE," +
                "MOMTUBECOILTOPCODE," +
                "MOMMATERIALTYPE," +
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME," +
                "MOMMATERIALFORM,MOMMATERIALSTATE,MOMBATCHNO,MOMBATCHPRODUCTIONORDERID,WORKSHOPLD,MOMMATERIALQUALITY,MOMSPECIFICATIONS) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }

    public static StringBuilder insertZzpKcsql111(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK (" +
                "ID," +
                "MOMCOMPONENTDRAWINGNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "VERSION," +
                "MOMDATASTATE,"+
                "MOMEXTENSIONFORM," +
                "MOMJOBNUMBER," +
                "MOMLENGTH," +
                "MOMPARTDRAWINGNUMBER," +
                "MOMRELATEDPROCESSES," +
                "MOMTUBECOILTAILCODE," +
                "MOMTUBECOILTOPCODE," +
                "MOMMATERIALTYPE," +
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME,MOMMATERIALFORM,MOMMATERIALSTATE,MOMBATCHPRODUCTIONORDERID,MOMMATERIALID," +
                "MOMSPELLINGID,MOMNOS,MOMBY3,MOMBY2,MOMBY11) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");

        return sql;
    }


    public static StringBuilder insertZzpKcsql111XH(DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMXNXBK (" +
                "ID," +
                "MOMCOMPONENTDRAWINGNO," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "VERSION," +
                "MOMDATASTATE,"+
                "MOMEXTENSIONFORM," +
                "MOMJOBNUMBER," +
                "MOMLENGTH," +
                "MOMPARTDRAWINGNUMBER," +
                "MOMRELATEDPROCESSES," +
                "MOMTUBECOILTAILCODE," +
                "MOMTUBECOILTOPCODE," +
                "MOMMATERIALTYPE," +
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME,MOMMATERIALFORM,MOMMATERIALSTATE,MOMBATCHPRODUCTIONORDERID,MOMMATERIALID," +
                "MOMSPELLINGID,MOMNOS,MOMBY3,MOMBY2,MOMBY11,SXH) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");

        return sql;
    }


    public static StringBuilder findMomProductionBatchOrderInfo(String momproductionorderid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   batch.ID,   " +
                "   batch.FINISHQTY AS MOMCOMPLETEQUANTITY,   " +
                "   batch.QTY AS MOMPLANQUANTITY    " +
                " FROM   " +
                "   DGMOMPTCOMPONENTBATCHORDER batch    " +
                " WHERE   " +
                "   batch.HASDELETED = 0    " +
                "   AND batch.COMPONENTORDERID = '"+momproductionorderid+"' ");
        return sql;
    }

    public static StringBuilder toTsTaskSql(List<String> hfIdList,String zzpId) {
        //String collect = hfIdList.stream().collect(Collectors.joining(","));
        StringBuilder sql = new StringBuilder(" update " +
                " DGMOMPTWELDQCTASK set " +
                " TASKSTATUS = '0', " +
                " ZZPID = '"+zzpId+"'   " +
                " where WELDDETAILID = '"+hfIdList.get(0)+"'  ");
        return sql;
    }

    public static StringBuilder toTsTaskSqlXN(List<String> hfIdList,String zzpId) {
        //String collect = hfIdList.stream().collect(Collectors.joining(","));
        StringBuilder sql = new StringBuilder(" update " +
                " DGMOMPTWELDQCTASK set " +
                " TASKSTATUSXN = '0', " +
                " XNZZPID = '"+zzpId+"'   " +
                " where WELDDETAILID = '"+hfIdList.get(0)+"'  ");
        return sql;
    }


    public static StringBuilder findZzpTzKc(String momjobnumber, String mompartsdrawingnumber, String articlesinprocesstrait) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  SUM( zzptz.MOMNUMBER ) AS MOMNUMBER  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK zzptz  " +
                " WHERE " +
                "  zzptz.MOMDATASTATE = 0  " +
                "  AND zzptz.MOMJOBNUMBER LIKE '%"+momjobnumber+"%'  " +
                "  AND zzptz.MOMPARTDRAWINGNUMBER LIKE '%"+mompartsdrawingnumber+"%'  " +
                "  AND zzptz.MOMEXTENSIONFORM = '"+articlesinprocesstrait+"' ");
        return sql;
    }

    public static StringBuilder findZzpTzKc111(String momjobnumber, String mompartsdrawingnumber, String articlesinprocesstrait) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  zzptz.ID," +
                "  zzptz.MOMNUMBER  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK zzptz  " +
                " WHERE " +
                "  zzptz.MOMDATASTATE = 0 " +
                "  AND zzptz.MOMNUMBER > 0   " +
                "  AND zzptz.MOMJOBNUMBER LIKE '%"+momjobnumber+"%'  " +
                "  AND zzptz.MOMCOMPONENTDRAWINGNO LIKE '%"+mompartsdrawingnumber+"%'  " +
                "  AND zzptz.MOMBY10 = '"+articlesinprocesstrait+"' ");
        sql.append(" AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder kcUpdateSql() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLJEJKGLXBK " +
                " SET MOMNUMBER = ?,MOMMATERIALSTATE = ? " +
                " WHERE ID = ? ");
        return sql;
    }

    public static StringBuilder updateJCjhSql(Integer wcs11, String momstatus, String plan_id) {

        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLJSCZXJCBJH " +
                " SET MOMCOMPLETEQUANTITY = ?," +
                "     momstatus = ? " +
                "     WHERE ID = ? ");
        return sql;
    }

    public static StringBuilder findWlInfo(ScadaReportWorkToMom scadareportworktomom) {

        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   mco.MATERIALID AS ID,mco.id MOMPRODUCTIONORDERID    " +
                "FROM   " +
                "   DGMOMPTCOMPONENTORDER mco    " +
                "WHERE   " +
                "   ( mco.LJLB = '管圈' OR mco.LJLB = '管件' )    " +
                "   AND mco.HASDELETED = '0'    " +
                "   AND mco.JOBNUMBER = '"+scadareportworktomom.getPart_no()+"'    " +
                "   AND mco.PARTSDRAWINGNUMBER = '"+scadareportworktomom.getPart_drawing_no()+"'    " +
                "   AND mco.COMPONENTDRAWINGNUMBER = '"+scadareportworktomom.getDrawingnum().split("/")[0]+"'    " +
                "   AND mco.MATERIALID IS NOT NULL    " +
                "   AND ROWNUM = 1 ");

//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "   mco.MATERIALID AS ID,mco.id MOMPRODUCTIONORDERID   " +
//                " FROM  " +
//                "   DGMOMPTDGMOMGLLJSCZXJCBJH jcjh  " +
//                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON jcjh.MOMBATCHPRODUCTIONORDERID = mcob.ID  " +
//                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON jcjh.MOMSPELLINGID = pf.ID  " +
//                "   LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON mcob.MOMDISCHARGEID = pl.ID  " +
//                "   LEFT JOIN DGMOMPTCOMPONENTORDER mco ON ( pl.MOMPRODUCTIONORDERID = mco.PARTORDERPLANID AND pf.MOMCOMPONENTDRAWINGNO = mco.COMPONENTDRAWINGNUMBER )   " +
//                " WHERE  " +
//                "   jcjh.MOMBATCHPRODUCTIONORDERID = '"+id+"'   " +
//                "   AND (mco.LJLB = '管圈' or mco.LJLB = '管件')   " +
//                "   AND jcjh.MOMDATASTATE = '0'   " +
//                "   AND mcob.HASDELETED = '0'   " +
//                "   AND pf.MOMDATASTATE = '0'   " +
//                "   AND pl.MOMDATASTATE = '0'   " +
//                "   AND mco.HASDELETED = '0'   " +
//                "   AND mco.MATERIALID IS NOT NULL   " +
//                "  AND ROWNUM = 1 ");
        return sql;
    }


    public static StringBuilder findWlInfo111(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   mco.MATERIALID AS ID,mco.id MOMPRODUCTIONORDERID    " +
                "FROM   " +
                "   DGMOMPTCOMPONENTORDER mco    " +
                "WHERE   " +
                "   mco.LJLB in ('管圈', '管件')    " +
                "   AND mco.HASDELETED = '0'    " +
                "   AND mco.JOBNUMBER = '"+extensionPlanInfo.getMOMJOBNUMBER()+"'    " +
                "   AND mco.PARTSDRAWINGNUMBER = '"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"'    " +
                "   AND mco.COMPONENTDRAWINGNUMBER = '"+extensionPlanInfo.getMOMCOMPONENTDRAWINGNO()+"'    " +
                "   AND mco.MATERIALID IS NOT NULL    " +
                "   AND ROWNUM = 1 ");
//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "   mco.MATERIALID AS ID,mco.id MOMPRODUCTIONORDERID   " +
//                " FROM  " +
//                "   DGMOMPTDGMOMGLLJSCZXJCBJH jcjh  " +
//                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON jcjh.MOMBATCHPRODUCTIONORDERID = mcob.ID  " +
//                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON jcjh.MOMSPELLINGID = pf.ID  " +
//                "   LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON mcob.MOMDISCHARGEID = pl.ID  " +
//                "   LEFT JOIN DGMOMPTCOMPONENTORDER mco ON ( pl.MOMPRODUCTIONORDERID = mco.PARTORDERPLANID AND pf.MOMCOMPONENTDRAWINGNO = mco.COMPONENTDRAWINGNUMBER )   " +
//                " WHERE  " +
//                "   jcjh.MOMBATCHPRODUCTIONORDERID = '"+id+"'   " +
//                "   AND (mco.LJLB = '管圈' or mco.LJLB = '管件')   " +
//                "   AND jcjh.MOMDATASTATE = '0'   " +
//                "   AND mcob.HASDELETED = '0'   " +
//                "   AND pf.MOMDATASTATE = '0'   " +
//                "   AND pl.MOMDATASTATE = '0'   " +
//                "   AND mco.HASDELETED = '0'   " +
//                "   AND mco.MATERIALID IS NOT NULL   " +
//                "  AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findXbkByCode(String new_code) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   xbk.ID,  " +
                "   xbk.MOMBATCHPRODUCTIONORDERID,  " +
                "   xbk.MOMCOMPONENTDRAWINGNO,  " +
                "   xbk.MOMEXTENSIONFORM,  " +
                "   xbk.MOMJOBNUMBER,  " +
                "   xbk.MOMPARTDRAWINGNUMBER,  " +
                "   xbk.MOMNUMBER,  " +
                "   xbk.MOMTUBECOILTOPCODE,  " +
                "   xbk.MOMTUBECOILTAILCODE,  " +
                "   xbk.MOMNOS,  " +
                "   xbk.MOMSPELLINGID   " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
                "WHERE  " +
                "   xbk.MOMDATASTATE = 0   " +
                "   AND xbk.MOMMATERIALFORM IN ( '7', '8' )   " +
                "   AND xbk.MOMNOS IS NOT NULL and xbk.MOMNUMBER > 0  " +
                "   AND xbk.MOMBY3 like '%"+new_code+"%'  ");
        return sql;
    }


    public static StringBuilder findXbkByCode666(String new_code) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   xbk.id,  " +
                "   xbk.mombatchproductionorderid,  " +
                "   xbk.momcomponentdrawingno,  " +
                "   xbk.momextensionform,  " +
                "   xbk.momjobnumber,  " +
                "   xbk.mompartdrawingnumber,  " +
                "   xbk.momnumber,  " +
                "   xbk.momtubecoiltopcode,  " +
                "   xbk.momtubecoiltailcode,  " +
                "   xbk.momnos,  " +
                "   xbk.momspellingid   " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
                "WHERE  " +
                "   xbk.MOMDATASTATE = 0   " +
                "   AND xbk.MOMMATERIALFORM IN ( '7', '8' )   " +
                "   AND xbk.MOMNOS IS NOT NULL and xbk.MOMNUMBER > 0  " +
                "   AND xbk.MOMBY3 like '%"+new_code+"%'  ");
        return sql;
    }


    public static StringBuilder findXbkByCode111(String new_code, String momspellingid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    xbk.ID,    " +
                "    xbk.MOMBATCHPRODUCTIONORDERID,    " +
                "    xbk.MOMCOMPONENTDRAWINGNO,    " +
                "    xbk.MOMEXTENSIONFORM,    " +
                "    xbk.MOMJOBNUMBER,    " +
                "    xbk.MOMPARTDRAWINGNUMBER,    " +
                "    xbk.MOMNUMBER,    " +
                "    xbk.MOMTUBECOILTOPCODE,    " +
                "    xbk.MOMTUBECOILTAILCODE,    " +
                "    xbk.MOMNOS,    " +
                "    xbk.MOMSPELLINGID," +
                "    xbk.MOMMATERIALFORM,xbk.momby3     " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLJEJKGLXBK xbk     " +
                " WHERE    " +
                "    xbk.MOMDATASTATE = 0     " +
                "    AND xbk.MOMMATERIALFORM IN ( '7', '8' )     " +
                "    AND xbk.MOMNOS IS NOT NULL and xbk.MOMNUMBER > 0     " +
                "    AND xbk.MOMBY3 like '%"+new_code+"%'  " +
                "    AND xbk.MOMSPELLINGID = '"+momspellingid+"' ");
        return sql;
    }

    public static StringBuilder findExtensionPlan2Sql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     jcbjh.ID,     " +
                "     batch.MOMDISCHARGEID      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLJSCZXJCBJH jcbjh     " +
                "     LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON jcbjh.MOMBATCHPRODUCTIONORDERID = batch.ID      " +
                " WHERE     " +
                "     jcbjh.ID = '"+id+"'      " +
                "     AND jcbjh.MOMDATASTATE = 0      " +
                "     AND batch.HASDELETED = 0      " +
                "     AND batch.MOMDISCHARGEID IS NOT NULL ");
        return sql;
    }

    public static StringBuilder findXbkByCode222(String new_code, String momdischargeid) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     xbk.ID,     " +
                "     xbk.MOMBATCHPRODUCTIONORDERID,     " +
                "     xbk.MOMCOMPONENTDRAWINGNO,     " +
                "     xbk.MOMEXTENSIONFORM,     " +
                "     xbk.MOMJOBNUMBER,     " +
                "     xbk.MOMPARTDRAWINGNUMBER,     " +
                "     xbk.MOMNUMBER,     " +
                "     xbk.MOMTUBECOILTOPCODE,     " +
                "     xbk.MOMTUBECOILTAILCODE,     " +
                "     xbk.MOMNOS,     " +
                "     xbk.MOMSPELLINGID," +
                "     xbk.MOMMATERIALFORM,xbk.momby3      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLJEJKGLXBK xbk     " +
                "     LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON xbk.MOMBATCHPRODUCTIONORDERID = batch.ID      " +
                " WHERE     " +
                "     xbk.MOMDATASTATE = 0      " +
                "     AND batch.HASDELETED = 0      " +
                "     AND batch.MOMDISCHARGEID = '"+momdischargeid+"'      " +
                "     AND xbk.MOMMATERIALFORM IN ( '7', '8' )   " +
                "     AND xbk.MOMNOS IS NOT NULL   " +
                "     AND xbk.MOMNUMBER > 0      " +
                "     AND xbk.MOMBY3 like '%"+new_code+"%' ");
        return sql;
    }

    public static StringBuilder findPfMxList(String momspellingid1, String duan_number,String pxfs) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     pfmx.MOMSERIALNUMBER,     " +
                "     pfmx.MOMMATERIAL,     " +
                "     pfmx.MOMSPECIFICATION,     " +
                "     TO_CHAR(pfmx.MOMLENGTH) as MOMLENGTH,     " +
                "     pfmx.MOMLEFTCHAMFER,     " +
                "     pfmx.MOMLEFTINSIDEBORING,     " +
                "     pfmx.MOMLEFTPOLISH,     " +
                "     pfmx.MOMLEFTWELD,     " +
                "     pfmx.MOMLEFTNECKING,     " +
                "     pfmx.MOMRIGHTCHAMFER,     " +
                "     pfmx.MOMRIGHTINSIDEBORING,     " +
                "     pfmx.MOMRIGHTPOLISH,     " +
                "     pfmx.MOMRIGHTWELD,     " +
                "     pfmx.MOMRIGHTNECKING      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx      " +
                " WHERE     " +
                "     pfmx.PARENTID = '"+momspellingid1+"'      " +
                "     AND pfmx.MOMSERIALNUMBER IN ("+StringUtils.conversionDataForIn(duan_number)+")      " +
                "     AND pfmx.MOMDATASTATE = 0     " +
                "     ORDER BY TO_NUMBER(pfmx.MOMSERIALNUMBER, '999999') "+pxfs+" ");
        return sql;
    }

    public static StringBuilder finXbkkc(String id) {

        StringBuilder sql = new StringBuilder(" SELECT " +
                "  zzptz.ID," +
                "  zzptz.MOMNUMBER  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK zzptz  " +
                " WHERE " +
                "  zzptz.MOMDATASTATE = 0 " +
                "  AND zzptz.MOMNUMBER > 0   " +
                "  and zzptz.ID = '"+id+"' ");
        return sql;

    }

    public static StringBuilder updateHfTaskList(String oldId,String newId) {
        StringBuilder sql = new StringBuilder("UPDATE DGMOMPTWELDQCTASK set " +
                " ZZPID='"+newId+"' " +
                " where ZZPID='"+oldId+"'");
        return sql;
    }

    public static StringBuilder updateHfmxbsql(String oldId,String newId) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLXHFMXB  " +
                "SET ZZPID = '"+newId+"'  " +
                " WHERE " +
                "  id IN ( SELECT WELDDETAILID FROM DGMOMPTWELDQCTASK task WHERE ZZPID = '"+oldId+"' ) ");
        return sql;
    }
    public static StringBuilder findTanShangSql(String zzpId) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  id  " +
                " FROM " +
                "  DGMOMPTWELDQCTASK task  " +
                " WHERE " +
                "  task.ZZPID = '"+zzpId+"' ");
        return sql;
    }

    public static StringBuilder updateMomproductionlines(String id, String momproductionlinesid) {
        StringBuilder sql = new StringBuilder("update dgmomptdgmomglljsczxjcbjh " +
                " set momproductionlinesid = '"+momproductionlinesid+"' " +
                " where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder findExtensionPlanWglSql(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" select jcbjh.id,jcbjh.momcompletequantity " +
                "  from dgmomptdgmomglljsczxjcbjh jcbjh " +
                "  where jcbjh.id = '"+extensionPlanInfo.getID()+"'  ");
        return sql;
    }


    public static StringBuilder findUserInfo(String peportingworkerid) {
        StringBuilder sql = new StringBuilder(" select  " +
                "   yhb.id userid,  " +
                "   yhb.code usercode,  " +
                "   yhb.name_chs  username " +
                " from  " +
                "   gspuser yhb   " +
                "where  " +
                "   yhb.id = '"+peportingworkerid+"' ");
        return sql;
    }

    public static StringBuilder findJyBz(String id1) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  TS.ID,  " +
                "  JYBZ.MOMLLEVELCODE   " +
                " FROM  " +
                "  DGMOMPTWELDQCTASK TS  " +
                "  LEFT JOIN DGMOMPTDGMOMGLYJYZZJY JYBZ ON TS.QCSTANDARDID = JYBZ.ID   " +
                " WHERE  " +
                "  TS.WELDDETAILID = '"+id1+"' ");
        return sql;
    }

    public static StringBuilder findTbjXbkSql(ExtensionPlanInfo extensionPlanInfo, String new_code) {

        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   xbk.ID,  " +
                "   xbk.MOMBATCHPRODUCTIONORDERID,  " +
                "   xbk.MOMCOMPONENTDRAWINGNO,  " +
                "   xbk.MOMEXTENSIONFORM,  " +
                "   xbk.MOMJOBNUMBER,  " +
                "   xbk.MOMPARTDRAWINGNUMBER,  " +
                "   xbk.MOMNUMBER,  " +
                "   xbk.MOMTUBECOILTOPCODE,  " +
                "   xbk.MOMTUBECOILTAILCODE,  " +
                "   xbk.MOMNOS,  " +
                "   xbk.MOMSPELLINGID,xbk.MOMMATERIALFORM   " +
                "FROM  " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
                "WHERE  " +
                "   xbk.MOMDATASTATE = 0   " +
                "   AND xbk.MOMMATERIALFORM IN ( '7', '8' )   " +
                "   AND xbk.MOMNOS IS NOT NULL and xbk.MOMNUMBER > 0  " +
                "   AND xbk.MOMBY3 like '%"+new_code+"%'  ");
        sql.append(" AND xbk.MOMJOBNUMBER = '"+extensionPlanInfo.getMOMJOBNUMBER()+"' ");
        sql.append(" AND xbk.MOMCOMPONENTDRAWINGNO = '"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"' ");
        return sql;
    }

    public static StringBuilder findLdsjInfo(ExtensionPlanInfo extensionPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   id,   " +
                "   momweldingwiregrade,   " +
                "   momweldingwirespecs,momno    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJWLGLLDSJB ldsj    " +
                " WHERE   " +
                "   ldsj.MOMJOBNUMBER = '"+extensionPlanInfo.getMOMJOBNUMBER()+"'    " +
                "   AND ldsj.MOMPARTDRAWNO = '"+extensionPlanInfo.getMOMPARTSDRAWINGNUMBER()+"'    " +
                "   AND ldsj.MOMCOMPDRAWNO = '"+extensionPlanInfo.getMOMCOMPONENTDRAWINGNO()+"' ");
        sql.append(" AND ldsj.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder findBjLgInfo(DgMomPartPlan dgmompartplan) {
        StringBuilder sql = new StringBuilder("  SELECT   " +
                "     lgxx.MOMJOBNUMBER,   " +
                "     lgxx.MOMPARTDRAWINGNO as MOMPARTSDRAWINGNUMBER,   " +
                "     lgxx.TEMPMODNO,   " +
                "     lgxx.AFFECTEDPROCESS    " +
                " FROM   " +
                "     DGMOMPTDGMOMGLLXBJLGXXB lgxx    " +
                " WHERE   " +
                "     lgxx.MOMDATASTATE = '0'    " +
                "     AND lgxx.momjobnumber = '"+dgmompartplan.getMOMJOBNUMBER()+"'    " +
                "     AND lgxx.mompartdrawingno = '"+dgmompartplan.getMOMPARTSDRAWINGNUMBER()+"' ");
        return sql;
    }

    public static StringBuilder findZzpInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  t.*,  " +
                "  CASE  " +
                "    WHEN xbk.MOMFILMREVIEWRETURNMESSAGE IS NOT NULL THEN  " +
                "      '已探伤'  " +
                "    ELSE  " +
                "      '未探伤'  " +
                "  END AS isdetective  " +
                " FROM  " +
                "  (  " +
                "    SELECT xbk.ID, " +
                "      xbk.MOMBY1,  " +
                "      xbk.MOMJOBNUMBER,  " +
                "      xbk.MOMCOMPONENTDRAWINGNO,  " +
                "      xbk.MOMPARTDRAWINGNUMBER,  " +
                "      pfb.MOMNONUMBER,  " +
                "      xbk.MOMTUBECOILTAILCODE,  " +
                "      xbk.MOMTUBECOILTOPCODE,  " +
                "      to_char(xbk.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd HH24:MI:SS') AS MOMCREATEEDITCREATEDON,  " +
                "      count(qc.ID) as hks,  " +
                "      to_char(max(qc.MOMCREATEEDIT_LASTCHANGEDON), 'yyyy-mm-dd HH24:MI:SS') AS MOMCREATEEDITLASTCHANGEDON,  " +
                "      line.MOMLINENAME  " +
                "    FROM  " +
                "      DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
                "      LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT line ON xbk.MOMLINEID = line.ID  " +
                "      LEFT JOIN DGMOMPTWELDQCTASK qc ON xbk.ID = qc.ZZPID  " +
                "      LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jcbjh ON xbk.MOMBY1 = jcbjh.ID  " +
                "      LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON jcbjh.MOMSPELLINGID = pfb.ID  " +
                "    WHERE  " +
                "      xbk.MOMBY1 = '"+id+"'  " +
                "    GROUP BY xbk.ID, " +
                "      xbk.MOMBY1,  " +
                "      xbk.MOMJOBNUMBER,  " +
                "      xbk.MOMCOMPONENTDRAWINGNO,  " +
                "      xbk.MOMPARTDRAWINGNUMBER,  " +
                "      xbk.MOMTUBECOILTAILCODE,  " +
                "      xbk.MOMTUBECOILTOPCODE,  " +
                "      xbk.MOMCREATEEDIT_CREATEDON,  " +
                "      line.MOMLINENAME,  " +
                "      pfb.MOMNONUMBER  " +
                "    ORDER BY  " +
                "      xbk.MOMBY1,  " +
                "      to_char(xbk.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd HH24:MI:SS')  " +
                "  ) t,  " +
                "  DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
                " WHERE  " +
                "  t.MOMTUBECOILTAILCODE = xbk.MOMTUBECOILTAILCODE  " +
                "  AND t.MOMTUBECOILTOPCODE = xbk.MOMTUBECOILTOPCODE ");
        return sql;


    }




    public static StringBuilder findExtensionPlanSqlById(String zzpid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  zzp.ID,  " +
                "  zzp.MOMBY1 JCJHID,  " +
                "  jcjh.MOMDISPATCHINGDETAILORDERID,zzp.MOMTUBECOILTOPCODE,zzp.MOMTUBECOILTAILCODE  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJEJKGLXBK zzp  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jcjh ON jcjh.ID = zzp.MOMBY1  " +
                " WHERE  " +
                "  zzp.ID = '"+zzpid+"'  " +
                "  AND zzp.MOMDATASTATE = '0'  " +
                "  AND jcjh.MOMDATASTATE = '0' ");
        return sql;
    }


    public static StringBuilder updateDispatchorderdetailSql(String momdispatchingdetailorderid) {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDISPATCHORDERDETAIL  " +
                " SET REPORTSTATUS = '1'," +
                "     REPORTQTY = REPORTQTY - 1 " +
                " WHERE ID = '"+momdispatchingdetailorderid+"'   ");
        return sql;
    }

    public static StringBuilder updateDispatchorderSql(String momdispatchingdetailorderid) {

        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDISPATCHORDER " +
                " SET PRODUCTIONSTATUS = '1'," +
                "     FINISHEDNUM = FINISHEDNUM - 1 " +
                " WHERE ID = (SELECT   " +
                "  DISPATCHORDERID   " +
                "FROM   " +
                "  DGMOMPTDISPATCHORDERDETAIL   " +
                "WHERE   " +
                "  ID = '"+momdispatchingdetailorderid+"'   " +
                "  AND HASDELETED = '0')   ");
        return sql;

    }

    public static StringBuilder updateExtensionplanInfoSql(String jcjhid) {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDGMOMGLLJSCZXJCBJH  " +
                " SET MOMSTATUS  = '1'," +
                "     MOMCOMPLETEQUANTITY  = MOMCOMPLETEQUANTITY  - 1 " +
                " WHERE ID = '"+jcjhid+"'   ");
        return sql;
    }


    public static StringBuilder deleteBzBgSql(String zzpid) {

        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDGMOMGLSCZXBZBG  " +
                " SET MOMDATASTATE  = '1'  "+
                " WHERE MOMBY11 = '"+zzpid+"'   ");
        return sql;

    }


    public static StringBuilder deleteZzpSql(String zzpid) {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDGMOMGLLJEJKGLXBK  " +
                " SET MOMDATASTATE  = '1'  "+
                " WHERE ID = '"+zzpid+"'   ");
        return sql;
    }

    public static StringBuilder updateWeldqcTaskSql(String zzpid) {

        StringBuilder sql = new StringBuilder(" update " +
                " DGMOMPTWELDQCTASK set " +
                " TASKSTATUS = NULL, " +
                " ZZPID = NULL " +
                " where ZZPID = '"+zzpid+"'  ");
        return sql;
    }


    public static StringBuilder updateHfmxbSql(String zzpid) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLXHFMXB " +
                "   SET  " +
                " MOMISOCCUPY = '0'," +
                " GZZPID = NULL," +
                " ZZPID  = NULL," +
                " HKWZXH = NULL, " +
                " WELDING_ORDER = NULL, " +
                " WELDING_TYPE = NULL, " +
                " GATHER_TIME = NULL, " +
                " REMARKS = NULL, " +
                " WELDING_STARTTIME = NULL, " +
                " WELDING_ENDTIME = NULL, " +
                " UPPER_V = NULL, " +
                " LOWER_V = NULL, " +
                " UPPER_I = NULL, " +
                " LOWER_I = NULL, " +
                " WELDINGTORCH_NO = NULL " +
                " WHERE ZZPID = '"+zzpid+"'   ");
        return sql;
    }

}

