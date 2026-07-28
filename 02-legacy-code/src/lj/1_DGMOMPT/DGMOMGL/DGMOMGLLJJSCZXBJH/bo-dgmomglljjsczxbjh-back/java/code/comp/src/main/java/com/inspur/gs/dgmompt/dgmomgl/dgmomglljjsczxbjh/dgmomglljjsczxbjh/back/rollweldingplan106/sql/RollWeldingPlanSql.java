package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity.dto.ComponentDataDto;


/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
public class RollWeldingPlanSql {
    public static String getPartOrderDataSql(String sql, PartOrder order) {
        if (ObjectUtil.isNotEmpty(order)) {
            if (ObjectUtil.isNotEmpty(order.getQuery())) {
                sql += " AND (gl.MOMJOBNUMBER LIKE '%" + order.getQuery() + "%' or gl.MOMPARTSDRAWINGNUMBER LIKE '%" + order.getQuery() + " %'  )";
            }

        }
        return sql;
    }

    public static String getRollWeldingDataSql(String sql, ComponentDataDto data) {
        if (ObjectUtil.isNotEmpty(data)) {
            if (ObjectUtil.isNotEmpty(data.getMomJobNumber())) {
                sql += " AND dis.JOBNUMBER LIKE '%" + data.getMomJobNumber() + "%'";
            }
            if (ObjectUtil.isNotEmpty(data.getMomPartsDrawingNumber())) {
                sql += " AND dis.PARTSDRAWINGNUMBER LIKE '%" + data.getMomPartsDrawingNumber() + "%'";
            }
            if(ObjectUtil.isNotEmpty(data.getComponentDrawingNumber())){
                sql += " AND dis.COMPONENTDRAWINGNUMBER LIKE '%" + data.getComponentDrawingNumber() + "%'";
            }
            if(ObjectUtil.isNotEmpty(data.getComponentDrawingName())){
                sql += " AND dis.COMPONENTDRAWINGNAME LIKE '%" + data.getComponentDrawingName() + "%'";
            }
            if(ObjectUtil.isNotEmpty(data.getMrl())){
                sql += " AND nt.MRL LIKE '%" + data.getMrl() + "%'";
            }
            if (ObjectUtil.isNotEmpty(data.getReportStatus())){
                if(data.getReportStatus().equals("0"))
                    sql  +=" AND (il.REPORTSTATUS = '0' or il.REPORTSTATUS is null)";
                    else
                sql += " AND il.REPORTSTATUS = '" + data.getReportStatus() + "'";
            }
        }
        return sql;
    }

    public static final String partOrderDataSql = "SELECT DISTINCT " +
            " gl.id," +
            " gl.MOMJOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER," +
            " gl.MOMPROJECTNAME  PROJECTNAME ," +
            " gl.MOMPARTSDRAWINGNAME," +
            " gl.MOMPROJECTPLAN," +
            " CONCAT(gl.MOMPLANYEAR,CONCAT('-', gl.MOMPLANMONTHLY)) projectDate " +
            "FROM " +
            " DGMOMPTDISPATCHORDER dis " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id = PARTORDERPLANID " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.id = dis.MOMWORKSHOPLD  " +
            "WHERE " +
            " dis.PROCESSNAME LIKE '%卷%'  " +
            " AND gc.MOMFACTORYSHORTNAME LIKE '%106%'";
    public static final String componentDataSql = "SELECT " +
            " dis.id," +
            " dis.JOBNUMBER, " +
            " dis.PARTSDRAWINGNUMBER," +
            " dis.COMPONENTDRAWINGNUMBER, " +
            " nt.SEQNO, " +
            " dis.COMPONENTDRAWINGNAME, " +
            " nt.MRL, " +
            " nt.PLMGUIGE," +
            "CASE " +
            " WHEN cz.MOMMATERIALTYPE = '0' THEN" +
            " '合金钢' ELSE '非合金钢'  " +
            " END " +
            " MOMMATERIALTYPE , " +
            " nt.len, " +
            " nt.WIDTH, " +
            " nt.WALLTHICK, " +
            " dis.qty, " +
            " NVL(dis.TEAMPLANFINISHQTY, 0) TEAMPLANFINISHQTY " +
            "FROM " +
            " DGMOMPTDISPATCHORDER dis " +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON dis.COMPONENTGID = nt.id " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYCZGL cz ON cz.MOMMATERIALQUALITY = nt.mrl  " +
            " OR cz.MOMYTHMATERIAL = nt.mrl " +
            "WHERE " +
            " dis.PROCESSNAME LIKE '%卷圆筒%'  " +
            " AND PARTORDERPLANID = ?";
    public static final String classDataSql = "SELECT " +
            " ge.id, " +
            " ge.MOMCLASSESNAME  " +
            "FROM " +
            " DGMOMPTDGYJYCLASSESMANAGE ge " +
            " LEFT JOIN DGMOMPTGCJMHQYGSGL gs ON gs.id = ge.MOMCOMPANY " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.MOMAFFILIATEDCOMPANY = gs.id " +
            " WHERE " +
            " gc.MOMFACTORYSHORTNAME LIKE '%106%'";

    public static final String classDataSql1 = "SELECT " +
            " ge.id, " +
            " ge.MOMCLASSESNAME  " +
            "FROM " +
            " DGMOMPTDGYJYCLASSESMANAGE ge " +
            " LEFT JOIN DGMOMPTGCJMHQYGSGL gs ON gs.id = ge.MOMCOMPANY " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.MOMAFFILIATEDCOMPANY = gs.id AND gc.MOMFACTORYSHORTNAME LIKE '%106%' " +
            "WHERE " +
            " MOMCLASSESNAME NOT LIKE '%102%'";
    public static final String selectDisOrderSql = "select id,qty,TEAMPLANFINISHQTY  from DGMOMPTDISPATCHORDER where id=? and hasdeleted=0";

    public static final String insertDispDetailSql = "INSERT INTO DGMOMPTDISPATCHORDERDETAIL " +
            "( id, " +
            "DISPATCHNUMBER, " +
            "DISPATCHORDERID," +
            "HASDELETED, " +
            "TEAMID, " +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "VERSION," +
            "REPORTQTY," +
            "TEAMCLASSES," +
            "PLANDATE ) " +
            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')) ";

    public static final String queryRollWeldingDataSql = "SELECT " +
            " il.id, " +
            " dis.COMPONENTDRAWINGNUMBER, " +
            " dis.JOBNUMBER momJobNumber, " +
            " dis.PARTSDRAWINGNUMBER momPartsDrawingNumber," +
            " gl.MOMPROJECTNAME  momProjectName ," +
            " gl.MOMPARTSDRAWINGNAME momPartsDrawingName," +
            " gl.MOMPROJECTPLAN," +
            " nt.SEQNO, " +
            " dis.COMPONENTDRAWINGNAME, " +
            " nt.MRL, " +
            " nt.PLMGUIGE, " +
            " cz.MOMMATERIALQUALITY, " +
            " nt.len, " +
            " nt.WIDTH, " +
            " nt.WALLTHICK, " +
            " dis.qty,  " +
            " NVL( il.DISPATCHNUMBER, 0 ) teamPlanFinishQty," +
            " NVL( il.DISPATCHNUMBER, 0 ) currentDispatchNumber," +
            " NVL(il.REPORTQTY, 0) reportQty," +
            " to_char(il.planDate,'YYYY-MM-DD') planDate," +
            " NVL(il.reportStatus, 0) reportStatus " +
            "FROM DGMOMPTDISPATCHORDERDETAIL il " +
            "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id=il.DISPATCHORDERID " +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON dis.COMPONENTGID = nt.id " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYCZGL cz ON cz.MOMMATERIALQUALITY = nt.mrl  " +
            " OR cz.MOMYTHMATERIAL = nt.mrl  " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id = dis.PARTORDERPLANID " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.id = dis.MOMWORKSHOPLD  " +
            "WHERE " +
            " dis.PROCESSNAME LIKE '%卷圆筒%' " +
            " AND gc.MOMFACTORYSHORTNAME LIKE '%106%'";
    //插入班组报工
    public static final String insertOrderReportSql = "INSERT INTO DGMOMPTDGMOMGLSCZXBZBG(ID,MOMCOMPLETEDQUANTNO,MOMDISPATCHORDER,MOMDISPATCHORDERDETAIL,MOMENDTIME,MOMPARTID" +
            ",MOMPARTORDER,MOMEXTENSIONPLANID,MOMHEADERCODE,MOMTAILCODE,MOMWELDINGDIRECTION,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY" +
            ",REMARK,ATTACHMENTID,inspectionNumber)" +
            " VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
    //插入班组报工明细
    public static final String insertOrderReportDetailSql = "INSERT INTO DGMOMPTDGMOMHQYBZBGDMX(ID,MOMCOMPLETEDQUANTNO,PARENTID,MOMEMPLOYEEID" +
            ",MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_CREATEDBY,MOMTEAMGROUP,MOMBY10)" +
            " VALUES (?,?,?,?,?,?,?,?,?,?)";

    public static final String queryBzbgSql = "select d.REPORTINGWORKER,d.basetotalmanhour,bm.id,to_char( b.MOMENDTIME, 'yyyy-MM-dd hh24:mi:ss' ) MOMENDTIME,u.NAME_CHS as momusername,bm.MOMBY10,b.MOMDISPATCHORDER,bg.MOMTEAMNAME from DGMOMPTDGMOMHQYBZBGDMX  bm " +
            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG b on b.id = bm.PARENTID LEFT JOIN GSPUSER u on u.id = bm.MOMEMPLOYEEID LEFT JOIN DGMOMPTDISPATCHORDER d on d.id = b.MOMDISPATCHORDER " +
            "LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bg on bg.id = bm.MOMTEAMGROUP where bm.MOMDATASTATE = '0' and b.MOMDISPATCHORDER = ? ";

    public static final String queryBlDataSql = " SELECT " +
            "id,MomJobNumber,MomCompDrawNo momComponentDrawNo,MomCompDrawName momComponentName," +
            "MomMaterial,MomSpecification,MomBLQty momPlannedQuantity,nvl(MomCompletedQty,0) MomCompleteQuantity " +
            " FROM DGMOMPTDGMOMGLLJJSCZXBLB106 where MOMTYPE='2' and momdatastate='0' and id=? ";

}
