package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.LayoutApprove.LayoutApprove;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.RollingPlan.DgFgmComponent;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.StockPlan.DgMomLjwlglpljgqfb;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PartSchedulingSql {


    public static StringBuilder findPardPlanSql() {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT   " +
                "    scgl.MOMJOBNUMBER  " +
//              "    scgl.MOMPARTSDRAWINGNUMBER   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl  " +
                "   LEFT JOIN DGMOMPTGCJMSYMGCGL GCGL ON GCGL.ID = scgl.PRODUCTIONWORKSHOP    " +
                "   WHERE   " +
                "   scgl.HASDELETED = 0 ");
        //sql.append(" and scgl.PARTPRODUCTIONTYPE = '高等级蛇形管' ");
        sql.append("  AND GCGL.MOMDATASTATE = 0 AND GCGL.MOMFACTORYNAME_CHS LIKE '%102%' ");
        sql.append(" and (scgl.MOMXFAPS IS NULL OR scgl.MOMXFAPS = 0) ");
        sql.append(" order by scgl.MOMJOBNUMBER ");
        return sql;
    }



    public static StringBuilder findPardPlanInfoSql(String momjobnumber) {
        StringBuilder sql = new StringBuilder(" SELECT scgl.ID,  " +
                "   scgl.MOMJOBNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.MOMJOBNUMBER = '"+momjobnumber+"' "+
                "   AND scgl.HASDELETED = 0 ");
        //sql.append(" and scgl.PARTPRODUCTIONTYPE = '高等级蛇形管' ");
        sql.append(" and (scgl.MOMXFAPS IS NULL OR scgl.MOMXFAPS = 0) ");
        return sql;
    }

    public static StringBuilder findPartPlanListSql(DgMomPartPlanInfo dgMomPartPlanInfo) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "   scgl.ID," +
                "   TO_CHAR(scgl.SCROLLPLANDATE, 'yyyy-mm-dd' ) AS SCROLLPLANDATESTR,   " +
                "   scgl.MOMJOBNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.HASDELETED = 0 ");
        //sql.append(" and scgl.PARTPRODUCTIONTYPE = '高等级蛇形管' ");
        sql.append(" and (scgl.MOMXFAPS IS NULL or scgl.MOMXFAPS = 0)  ");
//      sql.append(" and scgl.ID = '0015b0b6-6b3b-4fc0-8688-6d290d2b38f8'  ");
        //搜索条件
        //滚动计划时间搜索
        if(!StringUtils.isNull(dgMomPartPlanInfo.getSCROLLPLANDATESTAR())){
            sql.append(" and scgl.SCROLLPLANDATE >= TO_DATE('"+dgMomPartPlanInfo.getSCROLLPLANDATESTAR()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
        }
        if(!StringUtils.isNull(dgMomPartPlanInfo.getSCROLLPLANDATESEND())){
            sql.append(" and scgl.SCROLLPLANDATE <= TO_DATE('"+dgMomPartPlanInfo.getSCROLLPLANDATESEND()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
        }
        //工号
        if(!StringUtils.isNull(dgMomPartPlanInfo.getMOMJOBNUMBER())){
            sql.append(" and scgl.MOMJOBNUMBER like '%"+dgMomPartPlanInfo.getMOMJOBNUMBER()+"%' ");
        }
        //部件号
        if(!StringUtils.isNull(dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER())){
            sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+dgMomPartPlanInfo.getMOMPARTSDRAWINGNUMBER()+"%' ");
        }
        sql.append(" order by MOMCREATEEDIT_CREATEDON desc ");
        return sql;
    }

    public static StringBuilder updatePartPlanSql() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLCLFSCGL SET SCROLLPLANDATE=? WHERE ID = ?  ");
        return sql;
    }



    public static StringBuilder saveDgMombjpcglcz() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglbjpcglcz (" +
                " id,momby1,momby2,momby3,momcreateedit_createdby,momcreateedit_createdon," +
                " momdatastate,momproschedulper,momproschedultime," +
                " momproschedulstatue,momrequestparameter) values (?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder saveDgMombjpcglczPlus() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglbjpcglcz (" +
                " id,momby1,momby2,momby3,momby4,momby5,momcreateedit_createdby,momcreateedit_createdon," +
                " momdatastate,momproschedulper,momproschedultime," +
                " momproschedulstatue,momrequestparameter) values (?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder findPartPlanProductionSchedulingJL(DgMombjpcglcz dgMombjpcglcz) {
        StringBuilder sql = new StringBuilder(" select  " +
                "  bjpcjl.id,  " +
                "  bjpcjl.momby1,  " +
                "  bjpcjl.momby2,  " +
                "  bjpcjl.momby4,  " +
                "  bjpcjl.momby5,  " +
                "  bjpcjl.momproschedulper,  " +
                "  bjpcjl.momproschedultime,  " +
                "  bjpcjl.momproschedulreturn,  " +
                "  bjpcjl.momproschedulstatue   " +
                " from  " +
                "  dgmomptdgmomglbjpcglcz bjpcjl   " +
                " where  " +
                "  bjpcjl.momdatastate = 0 and bjpcjl.momby3 = '"+dgMombjpcglcz.getMOMBY3()+"'  " +
                "  ");
        //条件：
        if(!StringUtils.isNull(dgMombjpcglcz.getMOMPROSCHEDULTIMESTAR())){
            sql.append(" and bjpcjl.momproschedultime >= TO_DATE('"+dgMombjpcglcz.getMOMPROSCHEDULTIMESTAR()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
        }
        if(!StringUtils.isNull(dgMombjpcglcz.getMOMPROSCHEDULTIMEEND())){
            sql.append(" and bjpcjl.momproschedultime <= TO_DATE('"+dgMombjpcglcz.getMOMPROSCHEDULTIMEEND()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
        }
        if(!StringUtils.isNull(dgMombjpcglcz.getMOMPROSCHEDULPER())){
            sql.append(" and bjpcjl.momproschedulper = '"+dgMombjpcglcz.getMOMPROSCHEDULPER()+"'  ");
        }
        if(!StringUtils.isNull(dgMombjpcglcz.getMOMPROSCHEDULSTATUE())){
            sql.append(" and bjpcjl.momproschedulstatue = '"+dgMombjpcglcz.getMOMPROSCHEDULSTATUE()+"'  ");
        }
        if(!StringUtils.isNull(dgMombjpcglcz.getMOMBY1())){
            sql.append(" and bjpcjl.MOMBY1 like '%"+dgMombjpcglcz.getMOMBY1()+"%'  ");
        }



        sql.append(" order by bjpcjl.momproschedultime desc  ");
        return sql;
    }

    public static StringBuilder findPardPlanInfoSqlByID(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bjjh.ID,  " +
                "  bjjh.MOMJOBNUMBER,  " +
                "  bjjh.MOMPARTSDRAWINGNUMBER,  " +
                "  bjjh.MOMCREATEEDIT_CREATEDBY,  " +
                "  TO_CHAR(bjjh.MOMCREATEEDIT_CREATEDON,'yyyy-MM-dd hh24:mi:ss') AS MOMCREATEEDIT_CREATEDONSTR,  " +
                "  bjjh.OPERATIONGROUP,  " +
                "  gzzx.MOMWORKCENTERNAME,  " +
                "  bjjh.MOMREMARK,  " +
                "  TO_CHAR(bjjh.SCROLLPLANDATE,'yyyy-MM-dd hh24:mi:ss') AS SCROLLPLANDATESTR  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL bjjh  " +
                "  LEFT JOIN DGMOMPTGCJMHQYGZZXGL gzzx ON bjjh.OPERATIONGROUP = gzzx.ID   " +
                " WHERE  " +
                "  bjjh.HASDELETED = 0   " +
//              "  AND bjjh.OPERATIONGROUP IS NOT NULL   " +
                "  AND bjjh.ID = '"+id+"' ");
        return sql;
    }


    public static StringBuilder findMomComponentBatchOrderListSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  SCDDFP.ID, " +
                "  SCDDFP.QTY, " +
                "  SCDDFP.WALLTHICKNESS AS WALLTHICK, " +
                "  SCDDFP.OUTDIAMETER AS DIAMETER, " +
                "  SCDDFP.LENGTHNUM AS LLLEN, " +
                "  SCDDFP.MATERIAL AS PLMGUIGE, " +
                "  SCDDFP.LJLB, " +
                "  SCDDFP.LEFTCHAMFER, " +
                "  SCDDFP.LEFTINSIDEBORING, " +
                "  SCDDFP.LEFTNECKING, " +
                "  SCDDFP.LEFTPOLISH, " +
                "  SCDDFP.LEFTWELD, " +
                "  SCDDFP.RIGHTCHAMFER, " +
                "  SCDDFP.RIGHTLNSIDEBORING, " +
                "  SCDDFP.RIGHTNECKING, " +
                "  SCDDFP.RIGHTPOLISH, " +
                "  SCDDFP.RIGHTWELD, " +
                "  SCDDFP.LEFTCHAMFERANGLE, " +
                "  SCDDFP.RIGHTCHAMFERANGLE, " +
                "  scddfp.MOMDISCHARGEID, " +
                "  con.COMPONENTDRAWINGNUMBER  " +
                " FROM " +
                "  DGMOMPTCOMPONENTBATCHORDER scddfp " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER con ON scddfp.COMPONENTORDERID = con.ID  " +
                " WHERE " +
                "  scddfp.HASDELETED = 0  " +
                "  AND scddfp.LJLB = '管段'  " +
                "  AND SCDDFP.MOMDISCHARGEID = ( SELECT pljl.ID FROM DGMOMPTMOMGLLJWLGLPLJLB pljl  " +
                "   WHERE pljl.MOMDATASTATE = 0 AND pljl.MOMPRODUCTIONORDERID = '"+id+"' ) ");
        return sql;



//        StringBuilder sql = new StringBuilder("  SELECT " +
//                " batch.ID  " +
//                " FROM " +
//                "  DGMOMPTCOMPONENTBATCHORDER batch " +
//                "  LEFT JOIN DGMOMPTCOMPONENTORDER con ON instr( batch.COMPONENTORDERIDS, con.ID ) > 0  " +
//                " WHERE " +
//                "  batch.LJLB = '"+ljlb+"'  " +
//                "  AND batch.MOMDISCHARGEID = '"+momdischargeid+"'  " +
//                "  AND con.COMPONENTDRAWINGNUMBER = '"+componentdrawingnumber+"' " +
//                "  AND batch.HASDELETED = 0 " +
//                "  AND con.HASDELETED = 0  ");




    }

    public static StringBuilder findMomComponentOrderPlusSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   ord.ID,  " +
                "   ord.COMPONENTDRAWINGNUMBER,  " +
                "   ord.QTY  " +
                " FROM  " +
                "   DGMOMPTCOMPONENTORDER ord   " +
                " WHERE  " +
                "   ord.HASDELETED = 0   " +
                "   AND ord.PARTORDERPLANID = '"+id+"'  " +
                "   AND ord.LJLB = '管屏' " +
                "");
        return sql;
    }


    public static StringBuilder findGqMomComponentOrderPlusSql(String id) {
//        StringBuilder sql = new StringBuilder("  SELECT  " +
//                "   ord.ID,  " +
//                "   ord.COMPONENTDRAWINGNUMBER,  " +
//                "   ord.QTY," +
//                "   ord.COMPONENTGID," +
//                "   ord.PARTORDERPLANID  " +
//                " FROM  " +
//                "   DGMOMPTCOMPONENTORDER ord   " +
//                " WHERE  " +
//                "   ord.HASDELETED = 0   " +
//                "   AND ord.COMPONENTORDERPID = '"+id+"' " +
//                "   AND ord.LJLB = '管圈'  ");


        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   ord.ID,  " +
                "   ord.COMPONENTDRAWINGNUMBER,  " +
                "   ord.QTY,  " +
                "   ord.COMPONENTGID,  " +
                "   ord.PARTORDERPLANID,  " +
                "   com.UDA5C   " +
                " FROM  " +
                "   DGMOMPTCOMPONENTORDER ord  " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ID = ord.COMPONENTGID   " +
                " WHERE  " +
                "   ord.HASDELETED = 0   " +
                "   AND com.ISDELETE = 0   " +
                "   AND ord.COMPONENTORDERPID = '"+id+"'   " +
                "   AND ord.LJLB = '管圈'");


        return sql;

    }


    public static StringBuilder findPlZbyPartID(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   pljlb.ID    " +
                " FROM   " +
                "   DGMOMPTMOMGLLJWLGLPLJLB pljlb    " +
                " WHERE   " +
                "   pljlb.MOMDATASTATE = 0    " +
                "   AND pljlb.MOMPRODUCTIONORDERID LIKE '%"+id+"%' ");
        return sql;
    }

    public static StringBuilder findQfbInfoSql(String[] split) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT    " +
                "    qfb.ID,    " +
                "    qfb.MOMMATERIALQUALITY,    " +
                "    qfb.MOMSPECIFICATIONS,    " +
                "    qfb.MOMLENGTH,    " +
                "    qfb.MOMNUMBER,    " +
                "    qfb.MOMPIPESECTION,    " +
                "    pljl.MOMPRODUCTIONORDERID     " +
                " FROM    " +
                "    DGMOMPTMOMGLLJWLGLPLJGQFB qfb    " +
                "    LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pljl ON qfb.MOMPLJLBID = pljl.ID     " +
                " WHERE    " +
                "    qfb.MOMDATASTATE = 0     " +
                "    AND pljl.MOMDATASTATE = 0     " +
                "    AND qfb.MOMPLJLBID IN " +
                "    ("+StringUtils.conversionDataForIn(Arrays.stream(split).collect(Collectors.joining(",")))+")");
        return sql;
    }

    public static StringBuilder findLineManagementSql() {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     LIN.ID,     " +
                "     LIN.MOMLINENAME      " +
                " FROM     " +
                "     DGMOMPTDGYJYLINEMANAGEMENT LIN     " +
                "     LEFT JOIN DGMOMPTGCJMHQYGZZXGL GZZX ON LIN.MOMWORKCENTERNAME = GZZX.ID     " +
                "     LEFT JOIN DGMOMPTGCJMSYMGCGL GCGL ON GCGL.ID = GZZX.MOMASSOCIATEDFACTORY      " +
                " WHERE     " +
                "     LIN.MOMDATASTATE = 0      " +
                "     AND GZZX.MOMDATASTATE = 0      " +
                "     AND GCGL.MOMDATASTATE = 0      " +
                "     AND GCGL.MOMFACTORYNAME_CHS LIKE '%102%'  ");

        return sql;
    }


    public static StringBuilder findLineManagementSql1(DgMomLineManagement dgmomlinemanagement) {
        StringBuilder xz = new StringBuilder("");

        if(dgmomlinemanagement.getMOMLINECODE().contains("2")){
            //2线
            xz.append(" AND LIN.workshopCode = '1' ");
        }else{
            //1线
            xz.append(" AND (LIN.workshopCode != '1' OR LIN.workshopCode IS NULL) ");
        }

        StringBuilder sql = new StringBuilder(" " +
                " SELECT  " +
                "    GCGL.MOMFACTORYNAME_CHS as MOMFACTORYNAME,  " +
                "    QY.MOMAREANAME,  " +
                "    LIN.MOMLINENAME,  " +
                "    LIN.ID   " +
                " FROM  " +
                "    DGMOMPTDGYJYLINEMANAGEMENT LIN  " +
                "    LEFT JOIN DGMOMPTGCJMHQYGZZXGL GZZX ON LIN.MOMWORKCENTERNAME = GZZX.ID  " +
                "    LEFT JOIN DGMOMPTGCJMSYMQYGL QY ON QY.ID = GZZX.MOMMOMASSOCIATEDAREA  " +
                "    LEFT JOIN DGMOMPTGCJMSYMGCGL GCGL ON GCGL.ID = GZZX.MOMASSOCIATEDFACTORY   " +
                " WHERE  " +
                "    LIN.MOMDATASTATE = 0   " +
                "    AND GZZX.MOMDATASTATE = 0   " +
                "    AND GCGL.MOMDATASTATE = 0   " +
                "    AND QY.MOMDATASTATE = 0   " +
                "    AND GCGL.MOMFACTORYNAME_CHS LIKE '%102%' " +
                "    AND QY.MOMAREANAME != '非智能备料中心'   " + xz +
                " ORDER BY  " +
                "    QY.MOMAREANAME,  " +
                "    LIN.MOMLINECODE ");
        return sql;
    }

    public static StringBuilder findDispatchOrderTime(String id) {

        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     *      " +
                " FROM     " +
                "      ( SELECT detail.ID, " +
                "       TO_CHAR(detail.PLANENDDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANENDDATESTR   " +
                "   FROM DGMOMPTDISPATCHORDERDETAIL " +
                "      detail WHERE " +
                "      detail.PRODUCTIONLINEID = '"+id+"' " +
                "      AND detail.PLANENDDATE IS NOT NULL " +
                "      ORDER BY detail.PLANENDDATE DESC )      " +
                " WHERE     " +
                "     ROWNUM = 1 ");
        return sql;

    }


    public static StringBuilder findPfZbList(String componentdrawingnumber, String partorderplanid) {
//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "   pfb.ID,  " +
//                "   pfb.MOMNONUMBER,  " +
//                "   pfb.MOMROOTNUMBER,pfb.MOMAPSDISCHARGEOCUPANCY,pfb.MOMISOUTERRING,pfb.MOMISINNERRING  " +
//                " FROM  " +
//                "   DGMOMPTDGMOMGLLXWLGLLJPFB pfb   " +
//                " WHERE  " +
//                "   pfb.MOMDATASTATE = 0   " +
//                "   AND pfb.MOMCOMPONENTID in ("+StringUtils.conversionDataForIn(componentgid)+")   " +
//                "   AND pfb.MOMPARTORDERPLANID = '"+partorderplanid+"'  ");
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   pfb.ID,  " +
                "   pfb.MOMNONUMBER,  " +
                "   pfb.MOMROOTNUMBER,  " +
                "   pfb.MOMAPSDISCHARGEOCUPANCY,  " +
                "   pfb.MOMISOUTERRING,  " +
                "   pfb.MOMISINNERRING   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFB pfb,  " +
                "   DGMOMPTMOMGLLJWLGLPLJLB pljlb   " +
                " WHERE  " +
                "   pfb.MOMPLJLBID = pljlb.ID   " +
                "   AND pljlb.MOMDATASTATE = 0   " +
                "   AND pfb.MOMDATASTATE = 0   " +
                "   AND pfb.MOMCOMPONENTDRAWINGNO = '"+componentdrawingnumber+"'   " +
                "   AND pljlb.MOMPRODUCTIONORDERID = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder findPfMx(String id) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     PFMX.ID,     " +
                "     PFMX.MOMSERIALNUMBER,     " +
                "     PFMX.MOMSPECIFICATION,     " +
                "     PFMX.MOMMATERIAL,     " +
                "     PFMX.MOMLENGTH,     " +
                "     PFB.MOMPLJLBID,PFB.MOMPARTORDERPLANID," +
                " PFMX.MOMLEFTCHAMFER,     " +
                " PFMX.MOMLEFTINSIDEBORING,     " +
                " PFMX.MOMLEFTPOLISH,     " +
                " PFMX.MOMLEFTWELD,     " +
                " PFMX.MOMLEFTNECKING,     " +
                " PFMX.MOMRIGHTCHAMFER,     " +
                " PFMX.MOMRIGHTINSIDEBORING,     " +
                " PFMX.MOMRIGHTPOLISH,     " +
                " PFMX.MOMRIGHTWELD,     " +
                " PFMX.MOMRIGHTNECKING           " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXWLGLLJPFBMX PFMX     " +
                "     LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PFB ON PFMX.PARENTID = PFB.ID      " +
                " WHERE     " +
                "     PFMX.MOMDATASTATE = 0      " +
                "     AND PFB.MOMDATASTATE = 0      " +
                "     AND pfmx.PARENTID = '"+id+"'      " +
                " ORDER BY     " +
                "     pfmx.MOMSERIALNUMBER ");
        return sql;
    }
    public static StringBuilder findWgPfMx(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  PFMX.ID,  " +
                "  PFMX.MOMSERIALNUMBER,  " +
                "  PFMX.MOMBENDNUMBER,  " +
                "  PFMX.MOMBENDRADIUS  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFBMX PFMX  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PFB ON PFMX.PARENTID = PFB.ID  " +
                " WHERE  " +
                "  PFMX.MOMDATASTATE = 0  " +
                "  AND PFB.MOMDATASTATE = 0  " +
                "  AND pfmx.PARENTID = '"+id+"'  " +
                "  AND (PFMX.MOMBENDNUMBER IS NOT NULL OR PFMX.MOMBENDRADIUS IS NOT NULL)  " +
                " ORDER BY  " +
                "  pfmx.MOMSERIALNUMBER ");
        return sql;
    }

    public static StringBuilder findPfMxP(String id,String momweldingdirection) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     PFMX.ID,     " +
                "     PFMX.MOMSERIALNUMBER,     " +
                "     PFMX.MOMSPECIFICATION,     " +
                "     PFMX.MOMMATERIAL,     " +
                "     PFMX.MOMLENGTH,     " +
                "     PFB.MOMPLJLBID,PFB.MOMPARTORDERPLANID," +
                " PFMX.MOMLEFTCHAMFER,     " +
                " PFMX.MOMLEFTINSIDEBORING,     " +
                " PFMX.MOMLEFTPOLISH,     " +
                " PFMX.MOMLEFTWELD,     " +
                " PFMX.MOMLEFTNECKING,     " +
                " PFMX.MOMRIGHTCHAMFER,     " +
                " PFMX.MOMRIGHTINSIDEBORING,     " +
                " PFMX.MOMRIGHTPOLISH,     " +
                " PFMX.MOMRIGHTWELD,     " +
                " PFMX.MOMRIGHTNECKING           " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXWLGLLJPFBMX PFMX     " +
                "     LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PFB ON PFMX.PARENTID = PFB.ID      " +
                " WHERE     " +
                "     PFMX.MOMDATASTATE = 0      " +
                "     AND PFB.MOMDATASTATE = 0      " +
                "     AND pfmx.PARENTID = '"+id+"'      " );
        if(momweldingdirection != null && momweldingdirection.equals("0")){
            sql.append(" ORDER BY to_number(pfmx.MOMSERIALNUMBER,'9999') asc ");
        }else{
            sql.append(" ORDER BY to_number(pfmx.MOMSERIALNUMBER,'9999') desc ");
        }
        return sql;
    }

//    public static StringBuilder findMomComponentBatchOrderListSqlBySx() {
//
//        StringBuilder sql = new StringBuilder("  SELECT      " +
//                "     BATCH.ID      " +
//                " FROM     " +
//                "     DGMOMPTCOMPONENTBATCHORDER BATCH      " +
//                " WHERE     " +
//                "     BATCH.HASDELETED = 0      " +
//                "     AND BATCH.MOMDISCHARGEID = ?      " +
//                "     AND BATCH.MATERIAL = ?      " +
//                "     AND BATCH.SPECIFICATION = ? "+
//                "     AND BATCH.LENGTHNUM = ?     " +
//                "     AND BATCH.LEFTCHAMFER = ?     " +
//                "     AND BATCH.LEFTPOLISH = ?      " +
//                "     AND BATCH.LEFTINSIDEBORING = ?      " +
//                "     AND BATCH.LEFTNECKING = ?     " +
//                "     AND BATCH.LEFTWELD = ?      " +
//                "     AND BATCH.RIGHTCHAMFER = ?      " +
//                "     AND BATCH.RIGHTPOLISH = ?      " +
//                "     AND BATCH.RIGHTLNSIDEBORING = ?      " +
//                "     AND BATCH.RIGHTNECKING = ?      " +
//                "     AND BATCH.RIGHTWELD = ? ");
//        return sql;
//    }

    public static StringBuilder findDispatchOrderSqlByScddID(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   dis.ID,  " +
                "   dis.PROCESSNO,  " +
                "   dis.PROCESSNAME,  " +
                "   dis.PROCESSCONTENT,  " +
                "   dis.PROCESSSERIALNUMBER   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDER dis   " +
                " WHERE  " +
                "   dis.HASDELETED = 0   " +
                "   AND dis.BATCHCOMPONENTORDERID = '"+id+"' and DIS.QCPOINTTYPE = '9'  " +
                " ORDER BY  " +
                "   TO_NUMBER(dis.PROCESSSERIALNUMBER,'9999') ");
        return sql;
    }

    public static StringBuilder findMomComponentBatchOrderListSqlBScddID(String s) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    dis.ID    " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER dis     " +
                " WHERE    " +
                "    dis.COMPONENTORDERIDS LIKE '%"+s+"%' ");
        return sql;
    }


    public static StringBuilder findDispatchOrderSqlByPgdID(String scddid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   dis.ID,  " +
                "   dis.PROCESSNO,  " +
                "   dis.PROCESSNAME,  " +
                "   dis.PROCESSCONTENT,  " +
                "   dis.PROCESSSERIALNUMBER   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDER dis   " +
                " WHERE  " +
                "   dis.HASDELETED = 0   " +
                "   AND dis.BATCHCOMPONENTORDERID = '"+scddid+"' and DIS.QCPOINTTYPE = '9'   " +
                " ORDER BY  " +
                "   TO_NUMBER(dis.PROCESSSERIALNUMBER,'9999') ");
        return sql;
    }

    public static StringBuilder findMomComponentBatchOrderListSqlBySx(String mompljlbid,
                                                                      String mommaterial,
                                                                      String momspecification,
                                                                      BigDecimal momlength,
                                                                      String momleftchamfer,
                                                                      String momleftpolish,
                                                                      String momleftinsideboring,
                                                                      String momleftnecking,
                                                                      String momleftweld,
                                                                      String momrightchamfer,
                                                                      String momrightpolish,
                                                                      String momrightinsideboring,
                                                                      String momrightnecking,
                                                                      String momrightweld) {
        StringBuilder sql = new StringBuilder("  SELECT      " +
                "     BATCH.ID      " +
                " FROM     " +
                "     DGMOMPTCOMPONENTBATCHORDER BATCH      " +
                " WHERE     " +
                "     BATCH.HASDELETED = 0      ");

        if (!StringUtils.isNull(mompljlbid)) {
            sql.append("  AND BATCH.MOMDISCHARGEID = '" + mompljlbid + "' ");
        }else{
            sql.append("  AND BATCH.MOMDISCHARGEID is null ");
        }
        if (!StringUtils.isNull(mommaterial)) {
            sql.append("   AND BATCH.MATERIAL   = '" + mommaterial + "' ");
        }else{
            sql.append("   AND BATCH.MATERIAL is null ");
        }
        if (!StringUtils.isNull(momspecification)) {
            sql.append("   AND BATCH.SPECIFICATION   = '" + momspecification + "' ");
        }else{
            sql.append("  AND BATCH.SPECIFICATION is null ");
        }
        if (!StringUtils.isNull(momlength)) {
            sql.append("   AND BATCH.LENGTHNUM  = '" + momlength + "' ");
        }else{
            sql.append("  AND BATCH.LENGTHNUM is null ");
        }
        if (!StringUtils.isNull(momleftchamfer)) {
            sql.append("   AND BATCH.LEFTCHAMFER    = '" + momleftchamfer + "' ");
        }else{
            sql.append("  AND BATCH.LEFTCHAMFER is null ");
        }
        if (!StringUtils.isNull(momleftpolish)) {
            sql.append("  AND BATCH.LEFTPOLISH     = '" + momleftpolish + "' ");
        }else{
            sql.append("  AND BATCH.LEFTPOLISH is null ");
        }
        if (!StringUtils.isNull(momleftinsideboring)) {
            sql.append(" AND BATCH.LEFTINSIDEBORING = '" + momleftinsideboring + "' ");
        }else{
            sql.append("  AND BATCH.LEFTINSIDEBORING is null ");
        }
        if (!StringUtils.isNull(momleftnecking)) {
            sql.append(" AND BATCH.LEFTNECKING = '" + momleftnecking + "' ");
        }else{
            sql.append("  AND BATCH.LEFTNECKING is null ");
        }
        if (!StringUtils.isNull(momleftweld)) {
            sql.append(" AND BATCH.LEFTWELD = '" + momleftweld + "' ");
        }else{
            sql.append("  AND BATCH.LEFTWELD is null ");
        }
        if (!StringUtils.isNull(momrightchamfer)) {
            sql.append(" AND BATCH.RIGHTCHAMFER = '" + momrightchamfer + "' ");
        }else{
            sql.append("  AND BATCH.RIGHTCHAMFER is null ");
        }
        if (!StringUtils.isNull(momrightpolish)) {
            sql.append(" AND BATCH.RIGHTPOLISH = '" + momrightpolish + "' ");
        }else{
            sql.append("  AND BATCH.RIGHTPOLISH is null ");
        }
        if (!StringUtils.isNull(momrightinsideboring)) {
            sql.append(" AND BATCH.RIGHTLNSIDEBORING = '" + momrightinsideboring + "' ");
        }else{
            sql.append("  AND BATCH.RIGHTLNSIDEBORING is null ");
        }
        if (!StringUtils.isNull(momrightnecking)) {
            sql.append(" AND BATCH.RIGHTNECKING = '" + momrightnecking + "' ");
        }else{
            sql.append("  AND BATCH.RIGHTNECKING is null ");
        }
        if (!StringUtils.isNull(momrightweld)) {
            sql.append("  AND BATCH.RIGHTWELD = '" + momrightweld + "' ");
        }else{
            sql.append("  AND BATCH.RIGHTWELD is null ");
        }




        return sql;
    }

    public static StringBuilder findPfMxByID(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    pfmx.ID    " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx     " +
                " WHERE    " +
                "    pfmx.PARENTID = '"+id+"'    " +
                "    AND pfmx.MOMDATASTATE = 0 ");
        return sql;
    }

    public static StringBuilder findGxXxByID(String processname) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ID   " +
                " FROM   " +
                "   DGMOMPTDGYJYSTANDARDPROCESS    " +
                " WHERE   " +
                "   MOMDATASTATE = 0    " +
                "   AND MOMPROCESSNAME = '"+processname+"'    " +
                "   AND MOMAFFILIATEDFACTORY = '14720016-072c-4752-8a16-d37d1ad866af'   " +
                "   AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findQfMx(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    qfb.ID,    " +
                "    qfb.MOMLENGTH     " +
                " FROM    " +
                "    DGMOMPTMOMGLLJWLGLPLJGQFMXB qfb     " +
                " WHERE    " +
                "    qfb.PARENTID = '"+id+"'    " +
                "    AND qfb.MOMDATASTATE = 0 ");
        return sql;
    }
    public static StringBuilder findDgMomptdispatchorderdetailListSql(String ids) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     detail.TEAMCLASSES,     " +
                "     TO_CHAR(detail.PLANDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANDATESTR   ,     " +
                "     TO_CHAR(detail.PLANENDDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANENDDATESTR,     " +
                "     detail.PRODUCTIONLINEID,     " +
                "     lin.MOMLINENAME,     " +
                "     detail.GROUPNO,     " +
                "     bcgl.MOMCLASSESNAME,     " +
                "     detail.DISPATCHORDERID,     " +
                "     dis.BATCHCOMPONENTORDERID,     " +
                "     batch.LENGTHNUM,dis.PROCESSNAME,detail.CUTTINGWAYID,detail.CUTTINGWAYDETAILID as MOMQFBMXIDS,detail.id," +
                "     dis.JOBNUMBER," +
                "     dis.PARTSDRAWINGNUMBER," +
                "     batch.LEFTCHAMFER," +
                "     batch.LEFTINSIDEBORING," +
                "     batch.LEFTNECKING," +
                "     batch.LEFTPOLISH," +
                "     batch.LEFTWELD," +
                "     batch.RIGHTCHAMFER," +
                "     batch.RIGHTLNSIDEBORING," +
                "     batch.RIGHTNECKING," +
                "     batch.RIGHTPOLISH," +
                "     batch.RIGHTWELD," +
                "     batch.LEFTCHAMFERANGLE," +
                "     batch.RIGHTCHAMFERANGLE,detail.PARTQUANTITY,detail.DISPATCHNUMBER,  " +
                "     qfb.MOMLENGTH as QFBMOMLENGTH,   " +
                "     qfb.MOMMATERIALQUALITY as QFBMOMMATERIALQUALITY,   " +
                "     qfb.MOMNUMBER as QFBMOMNUMBER,   " +
                "     qfb.MOMPIPESECTION as QFBMOMPIPESECTION,   " +
                "     qfb.MOMPLJLBID as QFBMOMPLJLBID,   " +
                "     qfb.MOMSPECIFICATIONS as QFBMOMSPECIFICATIONS,   " +
                "     qfb.MOMPARTORDERPLANIDS as QFBMOMPARTORDERPLANIDS,   " +
                "     qfb.MOMRAWMATERIALID as QFBMOMRAWMATERIALID,   " +
                "     qfb.MOMOUTSIDEDIAMETER as QFBMOMOUTSIDEDIAMETER,   " +
                "     qfb.MOMWALLTHICKNESS as QFBMOMWALLTHICKNESS," +
                "     qfb.id as QFBID,NVL(detail.JKSTATUS,'0') as JKSTATUS  " +
                "  FROM     " +
                "     DGMOMPTDISPATCHORDERDETAIL detail     " +
                "     LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT lin ON detail.PRODUCTIONLINEID = lin.ID     " +
                "     LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE bcgl ON bcgl.id = detail.TEAMCLASSES     " +
                "     LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = detail.DISPATCHORDERID     " +
                "     LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.id = dis.BATCHCOMPONENTORDERID      " +
                "     LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB qfb ON qfb.id = detail.CUTTINGWAYID "+
                " WHERE     " +
                "     detail.HASDELETED = 0      " +
                "     AND detail.CUTTINGWAYID IS NOT NULL      " +
                "     AND lin.MOMDATASTATE = 0      " +
                "     AND bcgl.MOMDATASTATE = 0      " +
                "     AND dis.HASDELETED = 0      " +
                "     AND batch.HASDELETED = 0      " +
                "     AND qfb.MOMDATASTATE = 0       " +
                " ");
        sql.append(" AND dis.XFJK = 1 ");
        //sql.append(" AND detail.JKSTATUS != 1 ");
        if(ids!=null){
            // 处理 Oracle IN 子句 1000 元素限制
            String[] idArray = ids.split(",");
            if (idArray.length > 1000) {
                sql.append(" and (");
                for (int i = 0; i < idArray.length; i += 1000) {
                    if (i > 0) {
                        sql.append(" OR ");
                    }
                    sql.append("detail.ID IN (");
                    for (int j = i; j < Math.min(i + 1000, idArray.length); j++) {
                        if (j > i) {
                            sql.append(",");
                        }
                        sql.append("'").append(idArray[j]).append("'");
                    }
                    sql.append(")");
                }
                sql.append(") ");
            } else {
                sql.append(" and detail.ID IN ("+StringUtils.conversionDataForIn(ids)+") ");
            }
        }
        return sql;
    }



    public static StringBuilder findDgMomptdispatchorderdetailListSql111(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     detail.TEAMCLASSES,     " +
                "     TO_CHAR(detail.PLANDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANDATESTR   ,     " +
                "     TO_CHAR(detail.PLANENDDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANENDDATESTR,     " +
                "     detail.PRODUCTIONLINEID,     " +
                "     lin.MOMLINENAME,     " +
                "     detail.GROUPNO,     " +
                "     bcgl.MOMCLASSESNAME,     " +
                "     detail.DISPATCHORDERID,     " +
                "     dis.BATCHCOMPONENTORDERID,     " +
                "     batch.LENGTHNUM,dis.PROCESSNAME,detail.CUTTINGWAYID,detail.CUTTINGWAYDETAILID as MOMQFBMXIDS,detail.id," +
                "     dis.JOBNUMBER," +
                "     dis.PARTSDRAWINGNUMBER," +
                "     batch.LEFTCHAMFER," +
                "     batch.LEFTINSIDEBORING," +
                "     batch.LEFTNECKING," +
                "     batch.LEFTPOLISH," +
                "     batch.LEFTWELD," +
                "     batch.RIGHTCHAMFER," +
                "     batch.RIGHTLNSIDEBORING," +
                "     batch.RIGHTNECKING," +
                "     batch.RIGHTPOLISH," +
                "     batch.RIGHTWELD," +
                "     batch.LEFTCHAMFERANGLE," +
                "     batch.RIGHTCHAMFERANGLE," +
                "     detail.PARTQUANTITY," +
                "     qfb.MOMLENGTH as QFBMOMLENGTH,   " +
                "     qfb.MOMMATERIALQUALITY as QFBMOMMATERIALQUALITY,   " +
                "     qfb.MOMNUMBER as QFBMOMNUMBER,   " +
                "     qfb.MOMPIPESECTION as QFBMOMPIPESECTION,   " +
                "     qfb.MOMPLJLBID as QFBMOMPLJLBID,   " +
                "     qfb.MOMSPECIFICATIONS as QFBMOMSPECIFICATIONS,   " +
                "     qfb.MOMPARTORDERPLANIDS as QFBMOMPARTORDERPLANIDS,   " +
                "     qfb.MOMRAWMATERIALID as QFBMOMRAWMATERIALID,   " +
                "     qfb.MOMOUTSIDEDIAMETER as QFBMOMOUTSIDEDIAMETER,   " +
                "     qfb.MOMWALLTHICKNESS as QFBMOMWALLTHICKNESS," +
                "     qfb.id as QFBID,NVL(detail.JKSTATUS,'0') as JKSTATUS  " +
                " FROM     " +
                "     DGMOMPTDISPATCHORDERDETAIL detail     " +
                "     LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT lin ON detail.PRODUCTIONLINEID = lin.ID     " +
                "     LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE bcgl ON bcgl.id = detail.TEAMCLASSES     " +
                "     LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = detail.DISPATCHORDERID     " +
                "     LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.id = dis.BATCHCOMPONENTORDERID      " +
                "     LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB qfb ON qfb.id = detail.CUTTINGWAYID "+
                " WHERE     " +
                "     detail.hasdeleted = 0      " +
                "     and detail.cuttingwayid is not null " +
                "     and detail.cuttingwaydetailid is not null      " +
                "     and lin.momdatastate = 0      " +
                "     and bcgl.momdatastate = 0      " +
                "     and dis.hasdeleted = 0      " +
                "     and batch.hasdeleted = 0 " +
                "     and qfb.momdatastate = 0       " +
                " ");


        sql.append(" AND dis.XFJK = 1 ");
//        sql.append(" AND detail.JKSTATUS != 1 ");

        //查询条件封装；
        if(layoutApprove != null){
            if(!StringUtils.isNull(layoutApprove.getPart_no())){
                //工号
                sql.append("  and dis.JOBNUMBER = '"+layoutApprove.getPart_no()+"' ");
            }
            if(!StringUtils.isNull(layoutApprove.getPart_drawing_no())){
                //部件号
                sql.append("  and dis.PARTSDRAWINGNUMBER = '"+layoutApprove.getPart_drawing_no()+"' ");
            }
            if(!StringUtils.isNull(layoutApprove.getMomlineid())){
                //产线
                sql.append("  and detail.PRODUCTIONLINEID = '"+layoutApprove.getMomlineid()+"' ");
            }
            //日期搜索
            if(!StringUtils.isNull(layoutApprove.getScrollplandatestar())){
                sql.append(" and detail.PLANENDDATE >= TO_DATE('"+layoutApprove.getScrollplandatestar()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
            }
            if(!StringUtils.isNull(layoutApprove.getScrollplandatesend())){
                sql.append(" and detail.PLANENDDATE <= TO_DATE('"+layoutApprove.getScrollplandatesend()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
            }
            //材质：qfbmommaterialquality
            if(!StringUtils.isNull(layoutApprove.getQFBMOMMATERIALQUALITY())){
                sql.append("  and qfb.MOMMATERIALQUALITY like  '%"+layoutApprove.getQFBMOMMATERIALQUALITY()+"%' ");
            }
            //外径：qfbmomoutsidediameter
            if(!StringUtils.isNull(layoutApprove.getQFBMOMOUTSIDEDIAMETER())){
                sql.append("  and qfb.MOMOUTSIDEDIAMETER like  '%"+layoutApprove.getQFBMOMOUTSIDEDIAMETER()+"%' ");
            }
            //壁厚：qfbmomwallthickness
            if(!StringUtils.isNull(layoutApprove.getQFBMOMWALLTHICKNESS())){
                sql.append("  and qfb.MOMWALLTHICKNESS like  '%"+layoutApprove.getQFBMOMWALLTHICKNESS()+"%' ");
            }
            //长度：qfbmomlength
            if(!StringUtils.isNull(layoutApprove.getQFBMOMLENGTH())){
                sql.append("  and qfb.MOMLENGTH like  '%"+layoutApprove.getQFBMOMLENGTH()+"%' ");
            }
            //切法预览：qfbmompipesection
            if(!StringUtils.isNull(layoutApprove.getQFBMOMPIPESECTION())){
                sql.append("  and qfb.MOMPIPESECTION like  '%"+layoutApprove.getQFBMOMPIPESECTION()+"%' ");
            }

            //JKSTATUS:下发状态
            if(!StringUtils.isNull(layoutApprove.getJKSTATUS()) && layoutApprove.getJKSTATUS().equals("1") ){
                sql.append(" and detail.JKSTATUS = '"+layoutApprove.getJKSTATUS()+"'  ");
            }else if(!StringUtils.isNull(layoutApprove.getJKSTATUS()) && layoutApprove.getJKSTATUS().equals("0")){
                sql.append(" and (detail.JKSTATUS = '"+layoutApprove.getJKSTATUS()+"' or detail.JKSTATUS is null)  ");
            }
        }
        //sql.append(" AND ROWNUM <= 1500 ");
        return sql;
    }




    public static StringBuilder findFindBomList(String componentgid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   aa.ID AS id1,   " +
                "   ccom.ID AS id2    " +
                " FROM   " +
                "   ( SELECT com.* FROM DGMOMPTDGFGMCOMPONENT com WHERE com.ID = '"+componentgid+"' ) aa   " +
                "   LEFT JOIN DGMOMPTDGFGMCOMPONENT ccom ON (   " +
                "      aa.DRAWING = ccom.DRAWING    " +
                "      AND NVL( aa.MRL, 0 ) = NVL( ccom.MRL, 0 )    " +
                "      AND NVL( aa.DIAMETER, 0 ) = NVL( ccom.DIAMETER, 0 )    " +
                "      AND NVL( aa.LEN, 0 ) = NVL( ccom.LEN, 0 )    " +
                "      AND aa.SSBJGUID = ccom.SSBJGUID    " +
                "   )    " +
                " WHERE   " +
                "   aa.ISDELETE = 0 ");
        return sql;
    }

    public static StringBuilder findQfInfoByIDSql(String cuttingwayid) {

        StringBuilder sql = new StringBuilder(" SELECT  " +
                "    qfb.ID,  " +
                "    qfb.MOMLENGTH,  " +
                "    qfb.MOMMATERIALQUALITY,  " +
                "    qfb.MOMNUMBER,  " +
                "    qfb.MOMPIPESECTION,  " +
                "    qfb.MOMPLJLBID,  " +
                "    qfb.MOMSPECIFICATIONS,  " +
                "    qfb.MOMPARTORDERPLANIDS,  " +
                "    qfb.MOMRAWMATERIALID,  " +
                "    qfb.MOMOUTSIDEDIAMETER,  " +
                "    qfb.MOMWALLTHICKNESS  " +
                " FROM  " +
                "    DGMOMPTMOMGLLJWLGLPLJGQFB qfb  " +
                " WHERE  " +
                "    qfb.MOMDATASTATE = 0  " +
                "    AND qfb.ID = '"+cuttingwayid+"' ");
        return sql;

    }

    public static StringBuilder findPlZbById(String mompljlbid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  pljl.MOMPRODUCTIONORDERID  " +
                " FROM  " +
                "  DGMOMPTMOMGLLJWLGLPLJLB pljl   " +
                " WHERE  " +
                "  pljl.MOMDATASTATE = 0   " +
                "  AND pljl.ID = '"+mompljlbid+"' ");
        return sql;
    }

    public static StringBuilder findPardPlanSqlByID(String momproductionorderid) {
        StringBuilder sql = new StringBuilder("  SELECT   " +
                "   scdd.MOMPARTSDRAWINGNUMBER," +
                "   scdd.MOMJOBNUMBER," +
                "   scdd.MOMPROJECTNAME    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scdd    " +
                " WHERE   " +
                "   scdd.HASDELETED = 0    " +
                "   AND scdd.ID IN ("+StringUtils.conversionDataForIn(momproductionorderid)+")  ");
        return sql;
    }

    public static StringBuilder findDisPatchOrderList(String batchcomponentorderid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   disdetail.ID,  " +
                "   disdetail.PRODUCTIONLINEID     " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDERDETAIL disdetail   " +
                " WHERE  " +
                "   disdetail.HASDELETED = 0   " +
                "   AND disdetail.DISPATCHORDERID IN ( " +
                "   SELECT dis.ID FROM DGMOMPTDISPATCHORDER dis WHERE dis.HASDELETED = 0 AND " +
                "   dis.BATCHCOMPONENTORDERID = '"+batchcomponentorderid+"' ) ");
        return sql;
    }

    public static StringBuilder findQfMxInfoByIDSql(String momqfbmxid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   qfb.MOMSEGMENTNUMBER    " +
                " FROM   " +
                "   DGMOMPTMOMGLLJWLGLPLJGQFMXB qfb    " +
                " WHERE   " +
                "   qfb.MOMDATASTATE = 0    " +
                "   AND qfb.ID = '"+momqfbmxid+"'  ");
        return sql;
    }

    public static StringBuilder findScDdFp(String componentdrawingnumber, String momdischargeid, String ljlb) {
        StringBuilder sql = new StringBuilder("  SELECT " +
                " batch.ID  " +
                " FROM " +
                "  DGMOMPTCOMPONENTBATCHORDER batch " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER con ON instr( batch.COMPONENTORDERIDS, con.ID ) > 0  " +
                " WHERE " +
                "  batch.LJLB = '"+ljlb+"'  " +
                "  AND batch.MOMDISCHARGEID = '"+momdischargeid+"'  " +
                "  AND con.COMPONENTDRAWINGNUMBER = '"+componentdrawingnumber+"' " +
                "  AND batch.HASDELETED = 0 " +
                "  AND con.HASDELETED = 0  ");
        return sql;
    }

    public static StringBuilder findBendingPlanList(DgMomLljjjhglwgjh dgmomlljjjhglwgjh) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "   WGJH.ID,  " +
                "   WGJH.QTY AS MOMDEMANDQTY,  " +
                "   WGJH.DISPATCHORDERDETAILID AS MOMDISPATCHINGDETAILORDERID,  " +
                "   WGJH.TEAMNAME AS MOMDISPATCHINGGROUP,  " +
                "   disdetail.PRODUCTIONLINEID,  " +
                "   disdetail.SEQUENCENO,  " +
                "   dis.COMPONENTDRAWINGNUMBER,  " +
                "   dis.BATCHCOMPONENTORDERID,  " +
                "   TO_CHAR( WGJH.PLANBEGINDATE, 'yyyy-MM-dd hh24:mi:ss' ) AS BEGINDATESTR,  " +
                "   TO_CHAR( WGJH.PLANENDDATE, 'yyyy-MM-dd hh24:mi:ss' ) AS ENDDATESTR,  " +
                "   dis.PARTSDRAWINGNUMBER,  " +
                "   dis.JOBNUMBER,  " +
                "   lin.MOMLINENAME," +
                "   WGJH.ELBOWCONTENT," +
                "   WGJH.LENGTH," +
                "   WGJH.XFZT as MOMBY5,batch.LENGTHNUM as momlengthnumber,WGJH.PROJECTNAME," +
                "   WGJH.PANEDRAWING," +
                "   WGJH.COILSORT," +
                "   WGJH.ISOUTRING   " +
                " FROM  " +
                "   DGMOMPTELBOWCLASSPLAN WGJH  " +
                "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disdetail ON disdetail.ID = WGJH.DISPATCHORDERDETAILID  " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.ID = disdetail.DISPATCHORDERID  " +
                "   LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT lin ON disdetail.PRODUCTIONLINEID = lin.ID   " +
                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch on batch.id = dis.BATCHCOMPONENTORDERID"+
                " WHERE  " +
                "   disdetail.HASDELETED = 0   " +
                "   AND dis.HASDELETED = 0 " +
                "   AND disdetail.APSGENERATE = 1 " +
                "   and batch.HASDELETED = 0   ");

        //sql.append(" and WGJH.ID = 'fdd7e0d1-29d5-4c51-8f1c-a48d6283d101' ");

        if(dgmomlljjjhglwgjh != null){
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getID())){
                sql.append(" and WGJH.ID in ("+StringUtils.conversionDataForIn(dgmomlljjjhglwgjh.getID())+") ");
            }
            //工号
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getJOBNUMBER())){
                sql.append(" and dis.JOBNUMBER = '"+dgmomlljjjhglwgjh.getJOBNUMBER()+"' ");
            }
            //部件号
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getPARTSDRAWINGNUMBER())){
                sql.append(" and dis.PARTSDRAWINGNUMBER = '"+dgmomlljjjhglwgjh.getPARTSDRAWINGNUMBER()+"' ");
            }
            //产线
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getMOMLINEID())){
                sql.append(" and disdetail.PRODUCTIONLINEID = '"+dgmomlljjjhglwgjh.getMOMLINEID()+"' ");
            }
            //零件图号；
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getCOMPONENTDRAWINGNUMBER())){
                sql.append(" and dis.COMPONENTDRAWINGNUMBER like '%"+dgmomlljjjhglwgjh.getCOMPONENTDRAWINGNUMBER()+"%' ");
            }

            //时间搜索
            //=============================================================
            //下发状态

            //XFZT:下发状态
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getXFZT()) && dgmomlljjjhglwgjh.getXFZT().equals("1") ){
                sql.append(" and WGJH.XFZT = '"+dgmomlljjjhglwgjh.getXFZT()+"'  ");
            }else if(!StringUtils.isNull(dgmomlljjjhglwgjh.getXFZT()) && dgmomlljjjhglwgjh.getXFZT().equals("0")){
                sql.append(" and (WGJH.XFZT = '"+dgmomlljjjhglwgjh.getXFZT()+"' or WGJH.XFZT is null)  ");
            }

            //=======================时间范围搜索=============================
            //日期搜索（开始时间搜索范围） momplanstarttime1
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getMOMPLANSTARTTIMESTR1())){
                sql.append(" and WGJH.PLANBEGINDATE >= TO_DATE('"+dgmomlljjjhglwgjh.getMOMPLANSTARTTIMESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
            }
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getMOMPLANSTARTTIMESTR2())){
                sql.append(" and WGJH.PLANENDDATE <= TO_DATE('"+dgmomlljjjhglwgjh.getMOMPLANSTARTTIMESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
            }
            //日期搜索（结束时间搜索范围）momplanendtimestr1
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getMOMPLANENDTIMESTR1())){
                sql.append(" and WGJH.PLANBEGINDATE >= TO_DATE('"+dgmomlljjjhglwgjh.getMOMPLANENDTIMESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
            }
            if(!StringUtils.isNull(dgmomlljjjhglwgjh.getMOMPLANENDTIMESTR2())){
                sql.append(" and WGJH.PLANENDDATE <= TO_DATE('"+dgmomlljjjhglwgjh.getMOMPLANENDTIMESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
            }
            //===============================================================
            sql.append(" order by WGJH.PLANBEGINDATE desc");

        }
        return sql;
    }

    public static StringBuilder updatePfbSql(int intValue, String id) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLXWLGLLJPFB " +
                " SET MOMAPSDISCHARGEOCUPANCY = '"+intValue+"' WHERE ID = '"+id+"' ");
        return sql;
    }


    public static StringBuilder findQfMxListSql(String qfbid) {

        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   qfb.MOMSEGMENTNUMBER    " +
                " FROM   " +
                "   DGMOMPTMOMGLLJWLGLPLJGQFMXB qfb    " +
                " WHERE   " +
                "   qfb.MOMDATASTATE = 0    " +
                "   AND qfb.PARENTID = '"+qfbid+"'  ");
        return sql;


    }

    public static StringBuilder findPartSchedulingParamter(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    pcgl.MOMREQUESTPARAMETER     " +
                " FROM    " +
                "    DGMOMPTDGMOMGLBJPCGLCZ pcgl     " +
                " WHERE    " +
                "    pcgl.MOMDATASTATE = 0     " +
                "    AND pcgl.ID = '"+id+"' ");
        return sql;
    }

    public static StringBuilder findPartSchedulingResult(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    pcgl.MOMRETURNRESULT     " +
                " FROM    " +
                "    DGMOMPTDGMOMGLBJPCGLCZ pcgl     " +
                " WHERE    " +
                "    pcgl.MOMDATASTATE = 0     " +
                "    AND pcgl.ID = '"+id+"' ");
        return sql;
    }

    public static StringBuilder findGpOrderListSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "  sum( batch.QTY ) as qty     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTORDER batch     " +
                " WHERE    " +
                "    batch.HASDELETED = 0     " +
                "    AND batch.PARTORDERPLANID = '"+id+"'    " +
                "    AND batch.LJLB = '管屏'    " +
                "");
        return sql;
    }

    public static StringBuilder findPlJlSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  pljl.ID   " +
                " FROM  " +
                "  DGMOMPTMOMGLLJWLGLPLJLB pljl   " +
                " WHERE  " +
                "  pljl.MOMDATASTATE = 0   " +
                "  AND pljl.MOMPRODUCTIONORDERID = '"+id+"'   " +
                "  AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findWgOrderListSql(String mompljlid) {
//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "  SUM( QTY ) AS QTY   " +
//                "FROM  " +
//                "  (  " +
//                "  SELECT  " +
//                "    ( MAX( PFB.MOMROOTNUMBER ) * ( COUNT( PFMX.ID ) - 1 ) ) AS QTY   " +
//                "  FROM  " +
//                "    DGMOMPTDGMOMGLLXWLGLLJPFBMX PFMX  " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PFB ON PFB.ID = PFMX.PARENTID   " +
//                "  WHERE  " +
//                "    PFMX.MOMDATASTATE = 0   " +
//                "    AND PFB.MOMDATASTATE = 0   " +
//                "    AND PFB.MOMPLJLBID = '"+mompljlid+"'   " +
//                "  GROUP BY  " +
//                "  PFB.ID   " +
//                "  ) ");
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  sum( aa.QTY ) AS QTY  " +
                " FROM " +
                " ( " +
                " SELECT " +
                "  ( MAX( qfb.MOMNUMBER ) * ( COUNT( qfmxb.ID ) - 1 ) ) AS QTY  " +
                " FROM " +
                "  DGMOMPTMOMGLLJWLGLPLJGQFMXB qfmxb " +
                "  LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB qfb ON qfb.ID = qfmxb.PARENTID  " +
                " WHERE " +
                "  qfmxb.MOMDATASTATE = 0  " +
                "  AND qfb.MOMDATASTATE = 0  " +
                "  AND qfb.MOMPLJLBID = '"+mompljlid+"'  " +
                " GROUP BY " +
                " qfb.ID  " +
                " ) aa ");
        return sql;
    }

    public static StringBuilder findZdjOrderListSql(String mompljlid,String zdstyle) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                "FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                "WHERE   " +
                "   pfmx.MOMDATASTATE = 0    " +
                "   AND pfb.MOMDATASTATE = 0    " +
                "   AND pfb.MOMPLJLBID = '"+mompljlid+"'    " +
                "   AND pfmx."+zdstyle+" IS NOT NULL ");
        return sql;
    }

    public static StringBuilder findZdjOrderListSqlT(String mompljlid,String zdstyle,String hjstyle) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                "FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                "WHERE   " +
                "   pfmx.MOMDATASTATE = 0    " +
                "   AND pfb.MOMDATASTATE = 0    " +
                "   AND pfb.MOMPLJLBID = '"+mompljlid+"'    " +
                "   AND pfmx."+zdstyle+" = '"+hjstyle+"'  ");
        return sql;
    }

    public static StringBuilder findWgtsOrderListSql(String mompljlid) {

        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  SUM( pfmx.MOMBENDNUMBER * pfb.MOMROOTNUMBER ) AS QTY   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID   " +
                " WHERE  " +
                "  pfmx.MOMDATASTATE = 0   " +
                "  AND pfb.MOMDATASTATE = 0   " +
                "  AND pfb.MOMPLJLBID = '"+mompljlid+"' ");
        return sql;
    }

    public static StringBuilder findDgMomptdispatchorderdetailListSqlTJ(String plandatestr, String planenddatestr, String qfbid1, String groupno) {
        //yyyy-MM-dd hh24:mi:ss

        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     detail.TEAMCLASSES,     " +
                "     TO_CHAR(detail.PLANDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANDATESTR   ,     " +
                "     TO_CHAR(detail.PLANENDDATE,'yyyy-MM-dd hh24:mi:ss') AS PLANENDDATESTR,     " +
                "     detail.PRODUCTIONLINEID,     " +
                "     lin.MOMLINENAME,     " +
                "     detail.GROUPNO,     " +
                "     bcgl.MOMCLASSESNAME,     " +
                "     detail.DISPATCHORDERID,     " +
                "     dis.BATCHCOMPONENTORDERID,     " +
                "     batch.LENGTHNUM,dis.PROCESSNAME,detail.CUTTINGWAYID,detail.MOMQFBMXIDS,detail.id      " +
                " FROM     " +
                "     DGMOMPTDISPATCHORDERDETAIL detail     " +
                "     LEFT JOIN DGMOMPTDGYJYLINEMANAGEMENT lin ON detail.PRODUCTIONLINEID = lin.ID     " +
                "     LEFT JOIN DGMOMPTDGYJYCLASSESMANAGE bcgl ON bcgl.id = detail.TEAMCLASSES     " +
                "     LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = detail.DISPATCHORDERID     " +
                "     LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.id = dis.BATCHCOMPONENTORDERID      " +
                " WHERE     " +
                "     detail.HASDELETED = 0      " +
                "     AND detail.CUTTINGWAYID IS NOT NULL      " +
                "     AND lin.MOMDATASTATE = 0      " +
                "     AND bcgl.MOMDATASTATE = 0      " +
                "     AND dis.HASDELETED = 0      " +
                "     AND batch.HASDELETED = 0      " +
//                "     AND detail.ID IN (" +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6991',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6992',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6993',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6994',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6995',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6996',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6997',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6998',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d6999',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7000',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7001',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7002',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7003',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7004',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7005',  " +
//                " '3f0c104d-3d4f-4f77-8a38-1e644b3d7006'  )" +
                " ");
        sql.append(" AND dis.XFJK = 1 ");
        //条件；
        if(!StringUtils.isNull(plandatestr)){
            sql.append(" and TO_CHAR(detail.PLANDATE,'yyyy-MM-dd hh24:mi:ss') = '"+plandatestr+"'  ");
        }
        if(!StringUtils.isNull(planenddatestr)){
            sql.append(" and TO_CHAR(detail.PLANENDDATE,'yyyy-MM-dd hh24:mi:ss') = '"+planenddatestr+"'  ");
        }
        if(!StringUtils.isNull(qfbid1)){
            sql.append(" and detail.CUTTINGWAYID = '"+qfbid1+"' ");
        }
        if(!StringUtils.isNull(groupno)){
            sql.append(" and detail.GROUPNO = '"+groupno+"' ");
        }
        return sql;
    }

    public static StringBuilder findGxmbSql(String cj, String ljlb) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  GXMXB.MOMPROCESSCODE,  " +
                "  GXMXB.MOMPROCESSNAME  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJBZGXMB gxmb  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJBZGXMXB GXMXB ON gxmb.ID = GXMXB.parentid  " +
                "  WHERE gxmb.MOMDATASTATE = 0  " +
                "  and GXMXB.MOMDATASTATE = 0  " +
                "  and gxmb.MOMFACTORYID = (SELECT  " +
                "  gcgl.ID  " +
                " FROM  " +
                "  DGMOMPTGCJMSYMGCGL gcgl   " +
                " WHERE  " +
                "  gcgl.MOMDATASTATE = 0  " +
                "  AND gcgl.MOMFACTORYSHORTNAME like '%"+cj+"%')  " +
                "  AND gxmb.MOMCOMPONENTCATEGORY = '"+ljlb+"' " +
                "  AND GXMXB.MOMNEEDDISTRIBUTECONTROL = 1 " +
                "  ORDER BY GXMXB.MOMPROCESSCODE ");
        return sql;
    }

    public static StringBuilder updateDispatchorderdetailSql(String idss) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDISPATCHORDERDETAIL  " +
                " SET JKSTATUS = 1  " +
                " WHERE ID in ("+StringUtils.conversionDataForIn(idss)+")");
        return sql;
    }

    public static StringBuilder updateExtensionPlanSql(String idss) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLJSCZXJCBJH  " +
                " SET momby5 = 1  " +
                " WHERE ID in ("+StringUtils.conversionDataForIn(idss)+")");
        return sql;
    }



    public static StringBuilder updateApsPartPlanSql(String bjjhIDs) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLCLFSCGL " +
                "  SET MOMXFAPS = 1 " +
                "  WHERE ID in ("+StringUtils.conversionDataForIn(bjjhIDs)+")");
        return sql;
    }


    public static StringBuilder findPlJlZBSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  pljlb.ID,  " +
                "  pljlb.MOMPRODUCTIONORDERID," +
                "  pljlb.MOMCOMPONENTDRAWINGNO," +
                "  pljlb.MOMJOBNUMBER   " +
                " FROM  " +
                "  DGMOMPTMOMGLLJWLGLPLJLB pljlb   " +
                " WHERE  " +
                "  pljlb.MOMDATASTATE = 0   " +
                "  AND pljlb.ID = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder findDispatchOrderListSql(DgMomLjwlglpljgqfb instance) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   detail.ID,   " +
                "   detail.DISPATCHORDERID,   " +
                "   dis.PROCESSNO,   " +
                "   detail.DISPATCHNUMBER    " +
                " FROM   " +
                "   DGMOMPTDISPATCHORDERDETAIL detail   " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.ID    " +
                " WHERE   " +
                "   dis.HASDELETED = 0    " +
                "   AND detail.HASDELETED = 0    " +
                "   AND dis.BATCHCOMPONENTORDERID IN ( " +
                "  SELECT batch.ID FROM DGMOMPTCOMPONENTBATCHORDER batch WHERE batch.HASDELETED = 0 " +
                "  AND batch.PARTORDERPLANID in ("+StringUtils.conversionDataForIn(instance.getMOMPRODUCTIONORDERID())+") AND batch.LJLB = '管段' ) ");
        return sql;
    }

    public static StringBuilder findQfbListSql(DgMomLjwlglpljgqfb instance,String qfids) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   qfb.ID,qfb.MOMPURPOSE,   " +
                "   qfb.MOMLENGTH,   " +
                "   qfb.MOMNUMBER,   " +
                "   qfb.MOMPIPESECTION,   " +
                "   qfb.MOMPLJLBID,   " +
                "   qfb.MOMSPECIFICATIONS,   " +
                "   qfb.MOMMATERIALQUALITY,qfb.MOMCOMPONENTDRAWINGNO,qfb.MOMSTOCKDEMAND,qfb.MOMOUTSIDEDIAMETER,qfb.MOMWALLTHICKNESS,qfb.MOMPRACTICALPIPESECTION,NVL(qfb.momby3,'0') as momby3   " +
                " FROM   " +
                "   DGMOMPTMOMGLLJWLGLPLJGQFB qfb    " +
                " WHERE   " +
                "   qfb.MOMDATASTATE = 0    " +
                "   AND qfb.MOMPLJLBID = '"+instance.getID()+"' ");
        sql.append("  and qfb.ID in ("+StringUtils.conversionDataForIn(qfids)+") ");
        return sql;
    }

    public static StringBuilder findPpDispatchOrderListSql111(DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb, DgMomLjwlglpljgqfb instance) {


        String momspecifications = dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS();
        //System.out.println("================"+momspecifications);
        momspecifications = momspecifications.replace("φ", "");
        momspecifications = momspecifications.replace("Φ", "");



        StringBuilder sql = new StringBuilder(" SELECT " +
                "  detail.ID, " +
                "  detail.DISPATCHORDERID, " +
                "  dis.PROCESSNO,dis.PROCESSNAME, " +
                "  detail.DISPATCHNUMBER, " +
                "  batch.SPECIFICATION, " +
                "  batch.MATERIAL, " +
                "  batch.LENGTHNUM,detail.MOMBLXFS,dis.BATCHCOMPONENTORDERID,  " +
                "     batch.LEFTCHAMFER," +
                "     batch.LEFTINSIDEBORING," +
                "     batch.LEFTNECKING," +
                "     batch.LEFTPOLISH," +
                "     batch.LEFTWELD," +
                "     batch.RIGHTCHAMFER," +
                "     batch.RIGHTLNSIDEBORING," +
                "     batch.RIGHTNECKING," +
                "     batch.RIGHTPOLISH," +
                "     batch.RIGHTWELD," +
                "     batch.LEFTCHAMFERANGLE," +
                "     batch.RIGHTCHAMFERANGLE,batch.MERGELENGTH "+

                " FROM " +
                "  DGMOMPTDISPATCHORDERDETAIL detail " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.ID " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.ID = dis.BATCHCOMPONENTORDERID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ord.id = batch.COMPONENTORDERID   "+
                " WHERE " +
                "  dis.HASDELETED = 0 AND batch.HASDELETED = 0  " +
                "  AND detail.HASDELETED = 0  " +
                "  AND batch.LJLB IN ('管段','弯管')  " +
                //"  AND (dis.PROCESSNAME like '%切管%'  or dis.PROCESSNAME like '%倒角%') "+
                "  AND (dis.PROCESSNAME like '%切管%') "+
                "  AND ord.PARTORDERPLANID IN ("+StringUtils.conversionDataForIn(instance.getMOMPRODUCTIONORDERID())+") " +
                "  AND  batch.SPECIFICATION like '%"+momspecifications+"%' " +
                "  AND batch.MATERIAL = '"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"' " +
                "  AND batch.MERGELENGTH IS NULL "+
                "  AND batch.LENGTHNUM = '"+dgMomLjwlglpljgqfb.getGDLENGTH()+"'  ");
        sql.append(" AND (detail.DISPATCHNUMBER != detail.MOMBLXFS or detail.MOMBLXFS IS NULL) ");
        //System.out.println("==========222222222222222222222222222222sql:"+sql.toString());
        return sql;
    }
    public static StringBuilder findPpDispatchOrderListSql222(DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb, DgMomLjwlglpljgqfb instance, List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList111) {


        String momspecifications = dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS();
        //System.out.println("================"+momspecifications);
        momspecifications = momspecifications.replace("φ", "");
        momspecifications = momspecifications.replace("Φ", "");



        StringBuilder sql = new StringBuilder(" SELECT " +
                "  detail.ID, " +
                "  detail.DISPATCHORDERID, " +
                "  dis.PROCESSNO,dis.PROCESSNAME, " +
                "  detail.DISPATCHNUMBER, " +
                "  batch.SPECIFICATION, " +
                "  batch.MATERIAL, " +
                "  batch.LENGTHNUM,detail.MOMBLXFS,dis.BATCHCOMPONENTORDERID,  " +
                "     batch.LEFTCHAMFER," +
                "     batch.LEFTINSIDEBORING," +
                "     batch.LEFTNECKING," +
                "     batch.LEFTPOLISH," +
                "     batch.LEFTWELD," +
                "     batch.RIGHTCHAMFER," +
                "     batch.RIGHTLNSIDEBORING," +
                "     batch.RIGHTNECKING," +
                "     batch.RIGHTPOLISH," +
                "     batch.RIGHTWELD," +
                "     batch.LEFTCHAMFERANGLE," +
                "     batch.RIGHTCHAMFERANGLE,batch.MERGELENGTH "+

                " FROM " +
                "  DGMOMPTDISPATCHORDERDETAIL detail " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.ID " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.ID = dis.BATCHCOMPONENTORDERID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ord.id = batch.COMPONENTORDERID   "+
                " WHERE " +
                "  dis.HASDELETED = 0 AND batch.HASDELETED = 0  " +
                "  AND detail.HASDELETED = 0  " +
                "  AND batch.LJLB IN ('管段','弯管')  " +
                //"  AND (dis.PROCESSNAME like '%切管%'  or dis.PROCESSNAME like '%倒角%') "+
                "  AND (dis.PROCESSNAME like '%切管%') "+
                "  AND ord.PARTORDERPLANID IN ("+StringUtils.conversionDataForIn(instance.getMOMPRODUCTIONORDERID())+") " +
                "  AND  batch.SPECIFICATION like '%"+momspecifications+"%' " +
                "  AND batch.MATERIAL = '"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"' " +
                "  AND batch.MERGELENGTH = batch.LENGTHNUM "+
                "  AND batch.MERGELENGTH = '"+dgMomLjwlglpljgqfb.getGDLENGTH()+"'" );
        sql.append(" AND (detail.DISPATCHNUMBER != detail.MOMBLXFS or detail.MOMBLXFS IS NULL) ");

        if(dgMomptdispatchorderdetailList111 != null && dgMomptdispatchorderdetailList111.size() > 0){
            String pgdmxId = dgMomptdispatchorderdetailList111.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
            sql.append(" and  detail.ID not in ("+StringUtils.conversionDataForIn(pgdmxId)+") ");
        }
        //System.out.println("==========222222222222222222222222222222sql:"+sql.toString());
        return sql;
    }

    public static StringBuilder findPpDispatchOrderListSql333(DgMomLjwlglpljgqfb dgMomLjwlglpljgqfb, DgMomLjwlglpljgqfb instance,
                                                              List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList111,
                                                              List<DgMomptdispatchorderdetail> dgMomptdispatchorderdetailList222) {


        String momspecifications = dgMomLjwlglpljgqfb.getMOMSPECIFICATIONS();
        //System.out.println("================"+momspecifications);
        momspecifications = momspecifications.replace("φ", "");
        momspecifications = momspecifications.replace("Φ", "");



        StringBuilder sql = new StringBuilder(" SELECT " +
                "  detail.ID, " +
                "  detail.DISPATCHORDERID, " +
                "  dis.PROCESSNO,dis.PROCESSNAME, " +
                "  detail.DISPATCHNUMBER, " +
                "  batch.SPECIFICATION, " +
                "  batch.MATERIAL, " +
                "  batch.LENGTHNUM,detail.MOMBLXFS,dis.BATCHCOMPONENTORDERID,  " +
                "     batch.LEFTCHAMFER," +
                "     batch.LEFTINSIDEBORING," +
                "     batch.LEFTNECKING," +
                "     batch.LEFTPOLISH," +
                "     batch.LEFTWELD," +
                "     batch.RIGHTCHAMFER," +
                "     batch.RIGHTLNSIDEBORING," +
                "     batch.RIGHTNECKING," +
                "     batch.RIGHTPOLISH," +
                "     batch.RIGHTWELD," +
                "     batch.LEFTCHAMFERANGLE," +
                "     batch.RIGHTCHAMFERANGLE,batch.MERGELENGTH "+

                " FROM " +
                "  DGMOMPTDISPATCHORDERDETAIL detail " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.ID " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.ID = dis.BATCHCOMPONENTORDERID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ord.id = batch.COMPONENTORDERID   "+
                " WHERE " +
                "  dis.HASDELETED = 0 AND batch.HASDELETED = 0  " +
                "  AND detail.HASDELETED = 0  " +
                "  AND batch.LJLB IN ('管段','弯管')  " +
                //"  AND (dis.PROCESSNAME like '%切管%'  or dis.PROCESSNAME like '%倒角%') "+
                "  AND (dis.PROCESSNAME like '%切管%') "+
                "  AND ord.PARTORDERPLANID IN ("+StringUtils.conversionDataForIn(instance.getMOMPRODUCTIONORDERID())+") " +
                "  AND  batch.SPECIFICATION like '%"+momspecifications+"%' " +
                "  AND batch.MATERIAL = '"+dgMomLjwlglpljgqfb.getMOMMATERIALQUALITY()+"' " +
                "  AND batch.MERGELENGTH != batch.LENGTHNUM " +
                "  and batch.LENGTHNUM is not null "+
                "  AND batch.MERGELENGTH = '"+dgMomLjwlglpljgqfb.getGDLENGTH()+"'" );
        sql.append(" AND (detail.DISPATCHNUMBER != detail.MOMBLXFS or detail.MOMBLXFS IS NULL) ");

        if(dgMomptdispatchorderdetailList111 != null && dgMomptdispatchorderdetailList111.size() > 0){
            String pgdmxId = dgMomptdispatchorderdetailList111.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
            sql.append(" and  detail.ID not in ("+StringUtils.conversionDataForIn(pgdmxId)+") ");
        }

        if(dgMomptdispatchorderdetailList222 != null && dgMomptdispatchorderdetailList222.size() > 0){
            String pgdmxId = dgMomptdispatchorderdetailList222.stream().map(DgMomptdispatchorderdetail::getID).collect(Collectors.joining(","));
            sql.append(" and  detail.ID not in ("+StringUtils.conversionDataForIn(pgdmxId)+") ");
        }

        //System.out.println("==========222222222222222222222222222222sql:"+sql.toString());
        return sql;
    }

    public static StringBuilder findBljhList(DgMomLjwlglpljgqfb instance) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bljh.ID,  " +
                "  TO_CHAR( bljh.MOMCOMPETETIME, 'yyyy-MM-dd' ) AS MOMCOMPETETIMESTR,  " +
                "  TO_CHAR( bljh.MOMCREATEEDIT_CREATEDON, 'yyyy-MM-dd' ) AS MOMCREATEEDITCREATEDONSTR   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJJJHGLBLJH bljh   " +
                " WHERE  " +
                "  bljh.MOMDATASTATE = 0   " +
                "  AND bljh.MOMDISCHARGEID = '"+instance.getID()+"'  " +
                "  AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder updatePgdFpsSql(String ispatchorderdetailIds) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDISPATCHORDERDETAIL " +
                " SET MOMBLXFS = ? " +
                " WHERE ID in ("+StringUtils.conversionDataForIn(ispatchorderdetailIds)+")   ");
        return sql;
    }

    public static StringBuilder updateWgXfStaueSql(String wgids) {
        StringBuilder sql = new StringBuilder(" update dgmomptelbowclassplan " +
                "  set xfzt = '1' " +
                "  where id in ("+StringUtils.conversionDataForIn(wgids)+") ");
        return sql;
    }

    public static StringBuilder findQfbSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  aa.MOMMATERIALQUALITY,  " +
                "  aa.MOMSPECIFICATIONS,  " +
                "  sum( aa.QTY ) QTY   " +
                " FROM  " +
                "  (  " +
                "  SELECT  " +
                "    qfb.ID,  " +
                "    ( MAX( qfb.MOMNUMBER ) * ( COUNT( qfmxb.ID ) - 1 ) ) AS QTY,  " +
                "    max( qfb.MOMMATERIALQUALITY ) AS MOMMATERIALQUALITY,  " +
                "    max( qfb.MOMSPECIFICATIONS ) AS MOMSPECIFICATIONS   " +
                "  FROM  " +
                "    DGMOMPTMOMGLLJWLGLPLJGQFMXB qfmxb  " +
                "    LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB qfb ON qfb.ID = qfmxb.PARENTID   " +
                "  WHERE  " +
                "    qfmxb.MOMDATASTATE = 0   " +
                "    AND qfb.MOMDATASTATE = 0   " +
                "    AND qfb.MOMPLJLBID = '"+id+"'   " +
                "  GROUP BY  " +
                "    qfb.ID   " +
                "  ) aa   " +
                " GROUP BY  " +
                "  aa.MOMMATERIALQUALITY,  " +
                "  aa.MOMSPECIFICATIONS  ");
        return sql;
    }

    public static StringBuilder findPfMxBSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   aa.MOMMATERIAL,   " +
                "   aa.MOMSPECIFICATION,   " +
                "   SUM( QTY ) AS QTY    " +
                " FROM   " +
                "   (   " +
                "   SELECT   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION,   " +
                "      SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "      LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                "   WHERE   " +
                "      pfmx.MOMDATASTATE = 0    " +
                "      AND pfb.MOMDATASTATE = 0    " +
                "      AND pfb.MOMPLJLBID = '"+id+"'    " +
                "      AND pfmx.MOMLEFTCHAMFER IS NOT NULL    " +
                "   GROUP BY   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION    " +
                "   UNION ALL   " +
                "   SELECT   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION,   " +
                "      SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "      LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                "   WHERE   " +
                "      pfmx.MOMDATASTATE = 0    " +
                "      AND pfb.MOMDATASTATE = 0    " +
                "      AND pfb.MOMPLJLBID = '"+id+"'    " +
                "      AND pfmx.MOMRIGHTCHAMFER IS NOT NULL    " +
                "   GROUP BY   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION    " +
                "   ) aa    " +
                " GROUP BY   " +
                "   aa.MOMMATERIAL,   " +
                "   aa.MOMSPECIFICATION ");
        return sql;
    }

    public static StringBuilder findPfMxMGSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   aa.MOMMATERIAL,   " +
                "   aa.MOMSPECIFICATION,   " +
                "   SUM( QTY ) AS QTY    " +
                " FROM   " +
                "   (   " +
                "   SELECT   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION,   " +
                "      SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "      LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                "   WHERE   " +
                "      pfmx.MOMDATASTATE = 0    " +
                "      AND pfb.MOMDATASTATE = 0    " +
                "      AND pfb.MOMPLJLBID = '"+id+"'    " +
                "      AND pfmx.MOMLEFTPOLISH IS NOT NULL    " +
                "   GROUP BY   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION    " +
                "   UNION ALL   " +
                "   SELECT   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION,   " +
                "      SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                "   FROM   " +
                "      DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "      LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                "   WHERE   " +
                "      pfmx.MOMDATASTATE = 0    " +
                "      AND pfb.MOMDATASTATE = 0    " +
                "      AND pfb.MOMPLJLBID = '"+id+"'    " +
                "      AND pfmx.MOMRIGHTPOLISH IS NOT NULL    " +
                "   GROUP BY   " +
                "      pfmx.MOMMATERIAL,   " +
                "      pfmx.MOMSPECIFICATION    " +
                "   ) aa    " +
                " GROUP BY   " +
                "   aa.MOMMATERIAL,   " +
                "   aa.MOMSPECIFICATION ");
        return sql;
    }

    public static StringBuilder findPfMxHJSql(String id, String hjtype) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "  REPLACE( REGEXP_SUBSTR( pfmx.MOMSPECIFICATION, '[^×]+', 1, 1 ), 'φ', '' ) AS MOMSPECIFICATION,  " +
                "  SUM( pfb.MOMROOTNUMBER ) AS QTY   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID   " +
                " WHERE  " +
                "  pfmx.MOMDATASTATE = 0   " +
                "  AND pfb.MOMDATASTATE = 0   " +
                "  AND pfb.MOMPLJLBID = '"+id+"'   " +
                "  AND pfmx.MOMRIGHTWELD = '"+hjtype+"'   " +
                " GROUP BY  " +
                "  REPLACE( REGEXP_SUBSTR( pfmx.MOMSPECIFICATION, '[^×]+', 1, 1 ), 'φ', '' ) ");
        //==============================================================按照指定字符串切割，从第一个字符取，1个字符
        return sql;
    }

    public static StringBuilder findPfMxHJWSql(String id, String hjtype) {
        StringBuilder sql = new StringBuilder(" SELECT * FROM (   " +
                " SELECT    " +
                "  REPLACE( REGEXP_SUBSTR( pfmx.MOMSPECIFICATION, '[^×]+', 1, 1 ), 'φ', '' ) AS MOMSPECIFICATION,   " +
                "   SUM( pfb.MOMROOTNUMBER ) AS QTY    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfb.ID = pfmx.PARENTID    " +
                " WHERE   " +
                "   pfmx.MOMDATASTATE = 0    " +
                "   AND pfb.MOMDATASTATE = 0    " +
                "   AND pfb.MOMPLJLBID = '"+id+"'    " +
                "   AND pfmx.MOMRIGHTWELD = '"+hjtype+"'    " +
                " GROUP BY   " +
                "   REPLACE( REGEXP_SUBSTR( pfmx.MOMSPECIFICATION, '[^×]+', 1, 1 ), 'φ', '' )) aa   " +
                "   ORDER BY TO_NUMBER(aa.MOMSPECIFICATION, '9999.9999') desc    ");
        return sql;
    }

    public static StringBuilder findLjqdGPList(String ssbjid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    com.ID,    " +
                "    com.SSBJGUID,    " +
                "    com.SEQNO,    " +
                "    com.LJLB,    " +
                "    com.QTY     " +
                " FROM    " +
                "    DGMOMPTDGFGMCOMPONENT com     " +
                " WHERE    " +
                "    com.SSBJGUID = '"+ssbjid+"'     " +
                "    AND com.LJLB = '管屏'    " +
                " ORDER BY    " +
                "    com.ZJLXH ");
        return sql;
    }

    public static StringBuilder findLjqdGQList(DgFgmComponent dgFgmComponent) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     com.ID,     " +
                "     com.SSBJGUID,     " +
                "     com.SEQNO,     " +
                "     com.LJLB,     " +
                "     com.QTY      " +
                " FROM     " +
                "     DGMOMPTDGFGMCOMPONENT com      " +
                " WHERE     " +
                "     com.SSBJGUID = '"+dgFgmComponent.getSSBJGUID()+"'      " +
                "     AND com.LJLB = '管圈'     " +
                "     AND com.SEQNO like '"+dgFgmComponent.getSEQNO()+"/%'     " +
                "     AND instr(com.SEQNO,'-') = 0  " +
                " ORDER BY     " +
                "     com.ZJLXH ");
        return sql;
    }

    public static StringBuilder findZpCn(String cxtype) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  zpcn.MOMLOWERLIMITTURNS, " +
                "  zpcn.MOMUPPERLIMITOPERATOR, " +
                "  zpcn.MOMUPPERLIMITTURNS, " +
                "  zpcn.MOMSINGLESCREENTIME,zpcn.MOMLOWERLIMITOPERATOR  " +
                " FROM " +
                "  DGMOMPTDGMOMGLHQYZPCN zpcn  " +
                " WHERE " +
                "  zpcn.MOMDATASTATE = 0  " +
                "  AND zpcn.MOMLINETYPE = "+cxtype+" ");
        return sql;
    }

    public static StringBuilder findBlcnList(String momspecifications,String momlinetype,String jglx) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   blcn.MOMMATERIAL,  " +
                "   blcn.MOMLOWERLIMITOPERATOR,  " +
                "   blcn.MOMLOWERLIMITWALLTHICKNESS,  " +
                "   blcn.MOMUPPERLIMITOPERATOR,  " +
                "   blcn.MOMUPPERLIMITWALLTHICKNESS,  " +
                "   blcn.MOMSINGLEPROCESSINGTIME   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLHQYBLCN blcn   " +
                " WHERE  " +
                "   blcn.MOMDATASTATE = 0   " +
                "   AND blcn.MOMLINETYPE = "+momlinetype+"  and blcn.MOMPROCESSINGTYPE = '"+jglx+"'  " +
                "   AND blcn.MOMMATERIAL = '"+momspecifications+"' ");
        return sql;
    }


    public static StringBuilder findHjCnList(String momlinetype) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  jhcn.MOMLOWERLIMITOPERATOR,  " +
                "  jhcn.MOMLOWERLIMITWALLTHICKNESS,  " +
                "  jhcn.MOMUPPERLIMITOPERATOR,  " +
                "  jhcn.MOMUPPERLIMITWALLTHICKNESS,  " +
                "  jhcn.MOMSINGLEHEADWELDTIME  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLHQYJHCN jhcn   " +
                " WHERE  " +
                "  jhcn.MOMDATASTATE = 0  " +
                "  AND jhcn.MOMLINETYPE = "+momlinetype+" ");
        return sql;
    }

    public static StringBuilder findWgCn(String cxtype, String wglx) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "    wgcn.MOMRNUMBER,   " +
                "    wgcn.MOMSINGLEPROCESSINGTIME    " +
                " FROM   " +
                "    DGMOMPTDGMOMGLHQYWGCN wgcn    " +
                " WHERE   " +
                "    wgcn.MOMDATASTATE = 0    " +
                "    AND wgcn.MOMLINETYPE = "+cxtype+" and wgcn.MOMRNUMBER = "+wglx+" and ROWNUM = 1 ");
        //R数量-0: 单R,1: 双R,
        //线别-0: 自动线,1: 手工线,
        return sql;
    }

    public static StringBuilder findDgMomCPMLList(String qfbmommaterialquality, String qfbmomoutsidediameter, String qfbmomwallthickness) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   ID,  " +
                "   ITEMNO   " +
                " FROM  " +
                "   RAWMATERIALCATALOG   " +
                " WHERE  " +
                "   EXTERNALDIAMETER = '"+qfbmomoutsidediameter+"'   " +
                "   AND THICKNESS = '"+qfbmomwallthickness+"'   " +
                "   AND MRL = '"+qfbmommaterialquality+"' ");
        sql.append(" and ITEMTYPE = 10  ");
        return sql;
    }

    public static StringBuilder findQfMxListSql111(String qfmxid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   qfbmx.MOMLENGTH as QFMXLENGTH    " +
                " FROM   " +
                "   DGMOMPTMOMGLLJWLGLPLJGQFMXB qfbmx    " +
                " WHERE   " +
                "   qfbmx.MOMDATASTATE = 0    " +
                "   AND qfbmx.ID = '"+qfmxid+"'  ");
        return sql;
    }

    public static StringBuilder updatePartPlanPC() {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglbjpcglcz set " +
                " momby4 = ?,momby5 = ? where id = ?  ");
        return sql;
    }

    public static StringBuilder findBjjhSql(String gh, String bjh) {
        StringBuilder sql = new StringBuilder(" select    " +
                "    scgl.id     " +
                "from    " +
                "    dgmomptdgmomglclfscgl scgl     " +
                "where    " +
                "    scgl.hasdeleted = '0'     " +
                "    and scgl.mompartsdrawingnumber = '"+bjh+"'     " +
                "    and scgl.momjobnumber = '"+gh+"'     " +
                "    and rownum = 1 ");
        return sql;
    }

    public static StringBuilder updatePartXF(String id) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglclfscgl " +
                " set momxfaps = null where id = '"+id+"'   ");
        return sql;
    }

    public static StringBuilder updateQFB(String id) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxwlglljpfb " +
                " set momapsdischargeocupancy = 0 where mompartorderplanid = '"+id+"'   ");
        return sql;
    }

    public static StringBuilder updateBJPC(String id) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglbjpcglcz " +
                " set MOMDATASTATE = 1 where id = '"+id+"'  ");
        return sql;
    }

//    PGDID	N	VARCHAR2(2500)	Y			N	N		派工单明细ID
//    XQS	N	VARCHAR2(100)	Y			N	N		切法消耗数
//    QFID	N	VARCHAR2(100)	Y			N	N		切法ID


    public static StringBuilder saveBljhSql(DgMomptdispatchorderdetail dgMomptdispatchorderdetail) {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTFGMBLJHCH (PGDID,XQS,QFID) " +
                " values ('"+dgMomptdispatchorderdetail.getID()+"'," +
                " '"+dgMomptdispatchorderdetail.getQFBMOMNUMBER()+"'," +
                " '"+dgMomptdispatchorderdetail.getQFBID()+"')  ");
        return sql;
    }

    public static StringBuilder findWgBjMx(String gq_pf_ids) {

        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  PFMX.ID,  " +
                "  PFMX.MOMSERIALNUMBER,  " +
                "  PFMX.MOMBENDNUMBER,  " +
                "  PFMX.MOMBENDRADIUS  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFBMX PFMX  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PFB ON PFMX.PARENTID = PFB.ID  " +
                " WHERE  " +
                "  PFMX.MOMDATASTATE = 0  " +
                "  AND PFB.MOMDATASTATE = 0  " +
                "  AND pfmx.PARENTID IN ("+ StringUtils.conversionDataForIn(gq_pf_ids)+")   " +
                "  AND PFMX.MOMBENDRADIUS IS NOT NULL  " +
                " ORDER BY  " +
                "  pfmx.MOMSERIALNUMBER ");

        return sql;

    }

}


