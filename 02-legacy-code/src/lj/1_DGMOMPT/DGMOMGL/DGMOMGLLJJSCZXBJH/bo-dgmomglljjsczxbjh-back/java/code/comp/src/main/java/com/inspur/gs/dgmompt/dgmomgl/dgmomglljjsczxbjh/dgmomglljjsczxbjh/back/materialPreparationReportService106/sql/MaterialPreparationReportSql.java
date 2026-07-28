package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.sql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationReportService106.entity.dto.MaterialPreparationReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
public class MaterialPreparationReportSql {
    public static String query(String reSql, MaterialPreparationReportDto dto, String status) {
        StringBuilder sql = new StringBuilder(reSql);
        if (StringUtils.isNotEmpty(dto.getMomJobNumber()))
            sql.append(" AND jh.MOMJOBNUMBER LIKE '%" + dto.getMomJobNumber() + "%'");
        if (StringUtils.isNotEmpty(dto.getMomComponentDrawNo()))
            sql.append(" AND jh.MomCompDrawNo LIKE '%" + dto.getMomComponentDrawNo() + "%'");
        if (StringUtils.isNotEmpty(dto.getMomComponentName()))
            sql.append(" AND jh.MomCompDrawName LIKE '%" + dto.getMomComponentName() + "%'");
        if (StringUtils.isNotEmpty(dto.getStatus()))
            sql.append("  AND jh.MOMISCOMPLETED = '" + dto.getStatus() + "'");
        if(StringUtils.isNotEmpty(dto.getMomShortName()))
            sql.append("  AND jh.MomShortName like '%" + dto.getMomShortName() + "%'");
        if (status.equals(Number.ZERO.getNumber()))
            sql.append(" GROUP BY jh.MOMJOBNUMBER,jh.MomCompDrawNo,jh.MomCompDrawName ");
        if(status.equals(Number.TWO.getNumber()))
            sql.append(" order by  jh.MOMCREATEEDIT_CREATEDON  ");
        return sql.toString();
    }

    public static String queryProcess(Process process) {
        StringBuilder sql = new StringBuilder(MaterialPreparationReportSql.getProcessListSql);
        if (StringUtils.isNotEmpty(process.getProcessName()))
            sql.append(" AND PROCESSNAME LIKE '%" + process.getProcessName() + "%'");
        if (StringUtils.isNotEmpty(process.getProcessCode()))
            sql.append(" AND PROCESSNO LIKE '%" + process.getProcessCode() + "%'");
        if (StringUtils.isNotEmpty(process.getId()))
            sql.append(" AND MOMBLID  = '" + process.getId() + "'");

        sql.append(" order by to_number(MomProcessSerialnumber) ");

        return sql.toString();
    }

    public static final String getMainDataSql = "SELECT DISTINCT " +
            " jh.MOMJOBNUMBER ," +
            " jh.MomCompDrawNo MomComponentDrawNo," +
            " jh.MomCompDrawName momComponentName, " +
            " SUM( to_number( nvl( jh.MomBLQty, 0 ) ) ) MomPlannedQuantity, " +
            " SUM( to_number( nvl( jh.MomCompletedQty, 0 ) ) ) MomCompleteQuantity  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLB106 jh " +
            "WHERE " +
            " jh.MOMDATASTATE = '0'  " +
            " AND jh.momtype = ? ";
    public static final String getCompDataSql = "SELECT DISTINCT  " +
            "  jh.id,  " +
            "  jh.MomCompDrawNo MomComponentDrawNo,  " +
            "  jh.MomCompDrawName MomComponentName,  " +
            "  jh.MOMJOBNUMBER,  " +
            "  jh.momMaterial,  " +
            "  jh.mommaterialId," +
            "  jh.MOMCOMPONENTNO," +
            "  jh.momSpecification,  " +
//            "  to_char( MOMPlanTime, 'YYYY-MM-DD' ) MOMPlanTime,  " +
            "  jh.MomBLQty MomPlannedQuantity,  " +
            "  jh.MomCompletedQty MomCompleteQuantity," +
            "  nvl(jh.MOMISCOMPLETED,'0') MOMISCOMPLETED," +
            "  jh.momShortName," +
            "  jh.MOMCREATEEDIT_CREATEDON  AS momPlanDate," +
            "  jh.momPartOrderIds  " +
//            "  mx.momnotes   " +
            "FROM  " +
            "  DGMOMPTDGMOMGLLJJSCZXBLB106 jh " +
            "WHERE  " +
            "  jh.momtype = ? AND jh.MOMDATASTATE='0' ";
    public static final String getProcessListSql = "SELECT " +
            " ID," +
            " MomProcessCode PROCESSCODE, " +
            " MomProcessContent PROCESSCONTENT, " +
            " MomProcessName PROCESSNAME," +
            " nvl(MomCompletedQty,0) finishedNum, " +
            " momplanqty qty, " +
            " SINGLEMANHOUR PROCESSHOUR " +
//            " PROCESSSERIALNUMBER PROCESSSERIALNUMBER " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXPGD106  " +
            "WHERE " +
            "  MOMDATASTATE='0'"
//            " and SINGLEMANHOUR>0 "
            ;
    public static final String getStatusSql = "select count(1) from DGMOMPTDGMOMGLLJJSCZXPGD106 WHERE  MOMJOBNUMBER=? and MOMCOMPDRAWNO=? and momdatastate='0' and momtype=? ";
    public static final String selectDispatchOrderSql = "SELECT id,nvl(MomCompletedQty,0) FINISHEDNUM,MomPlanQty TEAMPLANFINISHQTY,CASE " +
            " WHEN instr(MOMPROCESSNAME,'卷')>0 THEN " +
            " 1 " +
            " ELSE " +
            "  2 " +
            "END AS MOMTYPE,MOMPROCESSCODE processCode FROM DGMOMPTDGMOMGLLJJSCZXPGD106 WHERE MOMDATASTATE='0' ";
    public static final String updateDispatchOrderSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXPGD106 SET MomCompletedQty=NVL(MomCompletedQty, 0)+? ,MOMPRODUCTIONSTATUS=? WHERE ID=?  ";
    public static final String updateJHSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXBLB106 SET MomCompletedQty=NVL(MomCompletedQty, 0)+? WHERE id=? ";
    public static final String updateBGMainSql = "INSERT INTO  DGMOMPTDGMOMGLLJJSCZXBGB106(" +
            "ID," +
            "MomDispatchOrder," +
            "MomCompletedQuantno," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE " +
            ")  VALUES (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0') ";
    public static final String updateBGDetailSql = "INSERT INTO DGMOMPTDGMOMGLLJBGMXB106(ID," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID" +
            ") " +
            "VALUES (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
    public static final String insertZZP = "INSERT INTO DGMOMPTDGMOMGLLJJSCZXXBK106(" +
            " ID, " +
            " MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMDATASTATE," +
            " MOMBLID," +
            " MOMMATERIALID," +
            " MOMPROTOJOBNUMBER," +
            " MOMCOMPDRAWNO," +
            " MOMCOMPDRAWNAME," +
            " MOMMATERIAL," +
            " MOMSPECIFICATION,  " +
            " VERSION,WORKSHOPLD,MOMQTY,MOMMATERIALFORM,MomUseJobNumber )" +
            " values(?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'3192aa47-9441-44ad-b494-87a3d17d3c9a',?,?,?)";
    public static final String updateZZPData = "update DGMOMPTDGMOMGLLJJSCZXXBK106 set MOMQTY=MOMQTY+?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? ";
    public static final String selectZZPIdSql = "select id from DGMOMPTDGMOMGLLJJSCZXXBK106 where momblid=? and momdatastate='0'";
    public static final String selectProcessQtySql = "select nvl(min(MomCompletedQty),0) from DGMOMPTDGMOMGLLJJSCZXPGD106 where momblid=? and momdatastate='0'  ";
    public static final String updatePlanStatusSql = "update DGMOMPTDGMOMGLLJJSCZXBLB106 set MOMISCOMPLETED=? where ID=?";
    public static final String deleteZZP = "update DGMOMPTDGMOMGLLJJSCZXXBK106 set MOMQTY=MOMQTY-?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=? ";
    public static final String selectMaterialInventorySql = " select id,momqty from DGMOMPTDGMOMGLLJJSCZXXBK106 where MomUseJobNumber=? and mommaterialid=? and mommaterialform=? and momdatastate='0' and momqty>0";

    public static final String queryDispatchOrderSql="SELECT\n" +
            "\tdis.id,\n" +
            "\tdis.FINISHEDNUM,\n" +
            "\tdis.TEAMPLANFINISHQTY," +
            "  dis.QTY \n" +
            "FROM\n" +
            "\tDGMOMPTDISPATCHORDER dis\n" +
            "\tLEFT JOIN DGMOMPTDGMOMGLLJJSCZXBLB106 bl ON instr( bl.MOMPARTORDERIDS, dis.PARTORDERPLANID ) > 0 \n" +
            "\tAND dis.COMPONENTDRAWINGNUMBER = bl.MOMCOMPDRAWNO \n" +
            "WHERE\n" +
            "\tdis.TEAMPLANFINISHQTY > dis.FINISHEDNUM \n" +
            "\tAND dis.PROCESSNO = ?\n" +
            "\tAND bl.id=?" +
            " AND dis.TEAMPLANFINISHQTY>0";

    public static final String querySubDispatchOrderSql="SELECT\n" +
            "\tdis.id,\n" +
            "\tdis.FINISHEDNUM,\n" +
            "\tdis.TEAMPLANFINISHQTY," +
            "  dis.QTY \n" +
            "FROM\n" +
            "\tDGMOMPTDISPATCHORDER dis\n" +
            "\tLEFT JOIN DGMOMPTDGMOMGLLJJSCZXBLB106 bl ON instr( bl.MOMPARTORDERIDS, dis.PARTORDERPLANID ) > 0 \n" +
            "\tAND dis.COMPONENTDRAWINGNUMBER = bl.MOMCOMPDRAWNO \n" +
            "WHERE\n" +
            "\t dis.PROCESSNO = ?\n" +
            "\tAND bl.id=?" +
            " AND dis.FINISHEDNUM>0";
    public static final String queryDispatchOrderSql1="SELECT\n" +
            "\tdis.id,\n" +
            "\tdis.FINISHEDNUM,\n" +
            "\tdis.TEAMPLANFINISHQTY," +
            "  dis.QTY \n" +
            "FROM\n" +
            "\tDGMOMPTDISPATCHORDER dis\n" +
            "\tLEFT JOIN DGMOMPTDGMOMGLLJJSCZXBLB106 bl ON instr( bl.MOMPARTORDERIDS, dis.PARTORDERPLANID ) > 0 \n" +
            "\tAND dis.COMPONENTDRAWINGNUMBER = bl.MOMCOMPDRAWNO \n" +
            "WHERE\n" +
            "\t  dis.FINISHEDNUM >= dis.TEAMPLANFINISHQTY \n" +
            "\tAND dis.PROCESSNO = ?\n" +
            "\tAND bl.id=?" +
            "  AND dis.TEAMPLANFINISHQTY>0 ";
    public static final String updateOldDispatchOrderSql="update DGMOMPTDISPATCHORDER set FINISHEDNUM=FINISHEDNUM+? where id=?";
    public static final String updateSubOldDispatchOrderSql="update DGMOMPTDISPATCHORDER set FINISHEDNUM=FINISHEDNUM-? where id=?";
    public static final String queryDispatchOrderSqlSum="SELECT\n" +
            "\tSUM(dis.TEAMPLANFINISHQTY) TEAMPLANFINISHQTY,\n" +
            "\tSUM(dis.QTY)  QTY\n" +
            "FROM\n" +
            "\tDGMOMPTDISPATCHORDER dis\n" +
            "\tLEFT JOIN DGMOMPTDGMOMGLLJJSCZXBLB106 bl ON instr( bl.MOMPARTORDERIDS, dis.PARTORDERPLANID ) > 0 \n" +
            "\tAND dis.COMPONENTDRAWINGNUMBER = bl.MOMCOMPDRAWNO \n" +
            "WHERE\n" +
            "\tdis.PROCESSNO = ? \n" +
            "\tAND bl.id = ?";
    public static final String updateBLDataSql="update DGMOMPTDGMOMGLLJJSCZXBLB106 set MomCompletedQty=0 where id=?";
    public static final String updateBLDispatchOrderDataSql="update DGMOMPTDGMOMGLLJJSCZXPGD106 set MomCompletedQty=0 where momblid=?";

}
