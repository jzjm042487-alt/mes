package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollWeldReport106.entity.dto.ComponentDataReportDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;


/**
 * @author LJ
 * @date 2025/5/13$
 * @see
 */
public class RollWeldingReportSql {


    public static String getRollWeldingDataSql(String sql, ComponentDataReportDto data, String status) {
        if (ObjectUtil.isNotEmpty(data)) {
            if (ObjectUtil.isNotEmpty(data.getMomJobNumber())) {
                sql += " AND MOMJOBNUMBER LIKE '%" + data.getMomJobNumber() + "%'";
            }
//            if (ObjectUtil.isNotEmpty(data.getMomPartsDrawingNumber())) {
//                sql += " AND dis.PARTSDRAWINGNUMBER LIKE '%" + data.getMomPartsDrawingNumber() + "%'";
//            }
            if(ObjectUtil.isNotEmpty(data.getComponentDrawingNumber())){
                sql += " AND MomCompDrawNo LIKE '%" + data.getComponentDrawingNumber() + "%'";
            }
            if(ObjectUtil.isNotEmpty(data.getComponentDrawingName())){
                sql += " AND MomCompDrawName LIKE '%" + data.getComponentDrawingName() + "%'";
            }
//            if(ObjectUtil.isNotEmpty(data.getMrl())){
//                sql += " AND nt.MRL LIKE '%" + data.getMrl() + "%'";
//            }
//            if (ObjectUtil.isNotEmpty(data.getStatus())){
//                if(data.getStatus().equals("0"))
//                    sql  +=" AND (il.REPORTSTATUS = '0' or il.REPORTSTATUS is null or il.REPORTSTATUS='1')";
//                else
//                    sql += " AND il.REPORTSTATUS = '2'";
//            }
//            if(ObjectUtil.isNotEmpty(data.getPid())){
//                sql += " AND dis.PARTORDERPLANID = '" + data.getPid() + "'";
//            }
        }
        if(Number.FIRST.getNumber().equals(status))
            sql += " group by "+
                    " MOMJOBNUMBER,MomCompDrawNo,MomCompDrawName " ;
        return sql;
    }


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
            " id, " +
            " MOMJOBNUMBER, " +
            " MomCompDrawNo componentDrawingNumber, " +
            " MomCompDrawName componentDrawingName, " +
            " MOMBLQTY qty, " +
            " nvl(MOMCOMPLETEDQTY,0)  reportQty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLB106  " +
            "WHERE " +
            " MOMTYPE = '2'  " +
            " AND MOMDATASTATE = '0' ";
    public static final String queryRollWeldingPartDataSql =
            "SELECT " +
                    " MOMJOBNUMBER," +
                    " MomCompDrawNo componentDrawingNumber,MomCompDrawName componentDrawingName," +
                    " sum(MOMBLQTY) qty,  " +
                    " SUM(MOMCOMPLETEDQTY) reportQty " +
                    " FROM " +
                    " DGMOMPTDGMOMGLLJJSCZXBLB106  " +
                    "WHERE " +
                    " MOMTYPE = '2'  " +
                    " AND MOMDATASTATE = '0'";
    public static final String queryDispatchQtySql = "select" +
            " er.id,er.qty,FINISHEDNUM ReportQty " +
            " from DGMOMPTDISPATCHORDER er " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il on er.id=il.DISPATCHORDERID " +
            " where " +
            " il.id=? ";
    public static final String queryDispatchDetailQtySql = "select" +
            " id,DISPATCHNUMBER qty,ReportQty " +
            " from  DGMOMPTDISPATCHORDERDETAIL  " +
            " where " +
            " id=? ";
    public static final String updateDispatchQtySql = "update DGMOMPTDISPATCHORDER set" +
            " FINISHEDNUM=NVL(FINISHEDNUM, 0)+? ,PRODUCTIONSTATUS=?, " +
            " MOMCREATEEDIT_LASTCHANGEDBY=?," +
            " MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            " where " +
            " id=? ";
    public static final String updateDispatchDetailOrderSql = "UPDATE DGMOMPTDISPATCHORDERDETAIL SET " +
            "REPORTQTY=NVL(REPORTQTY, 0)+?, " +
            "REPORTSTATUS=?,"+
            "MOMCREATEEDIT_LASTCHANGEDBY=?," +
            "MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')" +
            " WHERE ID=? " +
            "and DISPATCHNUMBER>REPORTQTY ";


}
