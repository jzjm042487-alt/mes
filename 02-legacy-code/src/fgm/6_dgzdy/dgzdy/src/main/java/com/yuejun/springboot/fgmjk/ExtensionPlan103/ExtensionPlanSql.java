package com.yuejun.springboot.fgmjk.ExtensionPlan103;

import com.yuejun.springboot.fgmjk.FixedWelding.DgMomBgRecords;
import com.yuejun.springboot.fgmjk.util.StringUtils;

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
                "   fpdd.COMPONENTORDERID AS MOMPRODUCTIONORDERID,  " +
                "   JH.MOMBATCHPRODUCTIONORDERID,fpdd.BATCHNO,NT.ID as MOMLINEID,fb.MOMBLANKINGLENGTH     " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH  " +
                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER fpdd ON fpdd.ID = JH.MOMBATCHPRODUCTIONORDERID  " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                " WHERE  " +
                "   JH.MOMDATASTATE = 0   " +
                "   AND fpdd.HASDELETED = 0   " +
                "");
        //搜索条件;
//      sql.append(" and jh.WORKSHOPLD in ("+extensionPlanInfo.getPRIVILEGE()+") ");
//      sql.append(" and jh.WORKSHOPLD is null ");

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
                "   ljdd.ID AS MOMPRODUCTIONORDERID,   " +
                "   fb.MOMPARTORDERPLANID AS MOMPARTID,   " +
                "   JH.MOMSPELLINGID,JH.MOMDISPATCHINGDETAILORDERID,FB.MOMPLJLBID,JH.MOMFLAWDETECTIONVERIFICATION    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH JH   " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT NT ON JH.MOMPRODUCTIONLINESID = NT.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB FB ON FB.ID = JH.MOMSPELLINGID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL GL ON FB.MOMPARTORDERPLANID = GL.ID   " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL BZ ON BZ.ID = JH.MOMUNITID   " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER ljdd ON FB.MOMPRODUCTIONORDERID = ljdd.ID   " +
                " WHERE   " +
                "   JH.MOMDATASTATE = 0    " +
                "   AND ljdd.HASDELETED = 0  " +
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
                "   detail.GROUPNO,JH.MOMBY5,JH.MOMLENGTH,jh.MOMDISCHARGELENGTH    " +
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
        if(!StringUtils.isNull(extensionPlanInfo.getMOMLINEID())){
            sql.append(" and JH.MOMPRODUCTIONLINESID = '"+extensionPlanInfo.getMOMLINEID()+"' ");
        }
        //========================================================================================================
        //下发状态
        if(!StringUtils.isNull(extensionPlanInfo.getMOMBY5())){
            sql.append(" and JH.MOMBY5 = '"+extensionPlanInfo.getMOMBY5()+"'  ");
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
        sql.append(" order by JH.MOMPLANSTARTTIME desc");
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



    public static StringBuilder findPfMxListByID(String momspellingid,String hjfs) {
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
                "   mx.MOMRIGHTNECKING   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX mx    " +
                " WHERE   " +
                "   mx.MOMDATASTATE = 0    " +
                "   AND mx.PARENTID = '"+momspellingid+"'   " +
                "   ORDER BY TO_NUMBER(mx.MOMSERIALNUMBER, '9999')  "+hjfs+" ");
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
                "MOMHEADERCODE," +
                "MOMTAILCODE," +
                "MOMWELDINGDIRECTION," +
                "MOMEXTENSIONPLANID," +
                "MOMPARTORDER," +
                "MOMDISPATCHORDER," +
                "MOMDISPATCHORDERDETAIL"+
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?) ");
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

    public static StringBuilder findDgMomllxhfb(DgMomgllxwlglljpfbmx dgMomgllxwlglljpfbmx, String mompljlbid,String mompartid) {
        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLLXHFB WHERE MOMDATASTATE = 0 ");
        //母材信息；
        //材质；
        if(!StringUtils.isNull(dgMomgllxwlglljpfbmx.getMOMMATERIAL1())){
            sql.append(" and MOMPARENTMATERIAL = '"+dgMomgllxwlglljpfbmx.getMOMMATERIAL1()+"'   ");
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
                sql.append(" and MOMSUBWALLTHICKNESS = '"+new BigDecimal(momspecifications.split("×")[1]+"").toString()+"' ");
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

        sql.append(" and MOMPARTORDERPLANID = '"+mompartid+"' ");

        System.out.println("查询焊缝主表SQL"+sql.toString());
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
                "      TO_NUMBER( MOMWELDCODE, '9999' )    " +
                "   ) aa    " +
                " WHERE   " +
                "   ROWNUM = 1  ");
        return sql;
    }

    public static StringBuilder updatHfMxByIds(String ids) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLXHFMXB " +
                "   SET  " +
                " MOMISOCCUPY = '1' " +
                " WHERE ID IN ("+StringUtils.conversionDataForIn(ids)+")   ");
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
                "MOMNUMBER,MOMBY1,MOMREPORTINGWORKERS,MOMPARTNAME,MOMMATERIALFORM,MOMMATERIALSTATE," +
                "MOMBATCHPRODUCTIONORDERID,MOMMATERIALID,MOMBATCHNO,MOMLINEID,MOMBY2) " +
                " values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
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
        String collect = hfIdList.stream().collect(Collectors.joining(","));
        StringBuilder sql = new StringBuilder(" update " +
                " DGMOMPTWELDQCTASK set " +
                " TASKSTATUS = '0', " +
                " ZZPID = '"+zzpId+"'   " +
                " where WELDDETAILID in ("+StringUtils.conversionDataForIn(collect)+")  ");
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
                "  AND zzptz.MOMBY10 = '"+articlesinprocesstrait+"' ");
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
                " SET MOMNUMBER = ? " +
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

    public static StringBuilder findWlInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   mco.MATERIALID AS ID,mco.ID as MOMPRODUCTIONORDERID   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLJSCZXJCBJH jcjh  " +
                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON jcjh.MOMBATCHPRODUCTIONORDERID = mcob.ID  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON jcjh.MOMSPELLINGID = pf.ID  " +
                "   LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pl ON mcob.MOMDISCHARGEID = pl.ID  " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER mco ON ( pl.MOMPRODUCTIONORDERID = mco.PARTORDERPLANID AND pf.MOMCOMPONENTDRAWINGNO = mco.COMPONENTDRAWINGNUMBER )   " +
                " WHERE  " +
                "   jcjh.MOMBATCHPRODUCTIONORDERID = '"+id+"'   " +
//              "   AND mco.LJLB = '管圈'   " +
                "   AND jcjh.MOMDATASTATE = '0'   " +
                "   AND mcob.HASDELETED = '0'   " +
                "   AND pf.MOMDATASTATE = '0'   " +
                "   AND pl.MOMDATASTATE = '0'   " +
                "   AND mco.HASDELETED = '0'   " +
                "   AND mco.MATERIALID IS NOT NULL   " +
                "  AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findCodeInfoSql(String momheadercode) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  xbk.ID, " +
                "  xbk.MOMBY6  " +
                "FROM " +
                "  DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
                "WHERE " +
                "  xbk.MOMDATASTATE = '0'  " +
                "  AND xbk.MOMTUBECOILTOPCODE = '"+momheadercode+"' ");
        return sql;
    }
}



