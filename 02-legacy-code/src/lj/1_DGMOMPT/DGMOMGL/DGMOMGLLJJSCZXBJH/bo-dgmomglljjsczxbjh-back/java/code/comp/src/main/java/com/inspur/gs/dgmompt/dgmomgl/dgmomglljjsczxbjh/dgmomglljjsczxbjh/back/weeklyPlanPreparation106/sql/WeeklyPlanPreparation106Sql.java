package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.weeklyPlanPreparation106.entity.dto.WeeklyPlanDto;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class WeeklyPlanPreparation106Sql {
    public static String getWeeklyPlanData(WeeklyPlanDto dto, String reSql, Integer status) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(dto)) {
            if (StringUtils.isNotEmpty(dto.getMomJobNumber())) {
                if (status == 0)
                    sql.append(" AND gl.MOMJOBNUMBER LIKE '%" + dto.getMomJobNumber() + "%'");
                else
                    sql.append(" AND bz.MOMJOBNUMBER LIKE '%" + dto.getMomJobNumber() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomPartDrawNo())) {
                if (status == 0)
                    sql.append(" AND gl.MOMPARTSDRAWINGNUMBER LIKE '%" + dto.getMomPartDrawNo() + "%'");
                else
                    sql.append(" AND momPartDrawNo LIKE '%" + dto.getMomPartDrawNo() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomPartName())) {
                if (status == 0)
                    sql.append(" and gl.MOMPARTSDRAWINGNAME LIKE '%" + dto.getMomPartName() + "%'");
                else
                    sql.append(" and momPartName LIKE '%" + dto.getMomPartName() + "%'");
            }
            if(StringUtils.isNotEmpty(dto.getMomPlanYear())){
                sql.append(" and gl.momPlanYear='"+dto.getMomPlanYear()+"'");
            }
            if (StringUtils.isNotEmpty(dto.getMomPlanMonthly()))
                sql.append(" and gl.momPlanMonthly in ("+StringUtils.conversionDataForIn(dto.getMomPlanMonthly())+")");

            if (StringUtils.isNotEmpty(dto.getMomCompDrawNo())) {
                if (status == 0)
                    sql.append(" and er.COMPONENTDRAWINGNUMBER LIKE '%" + dto.getMomCompDrawNo() + "%'");
                else
                    sql.append(" and momCompDrawNo LIKE '%" + dto.getMomCompDrawNo() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getMomCompName())) {
                if (status == 0)
                    sql.append(" and er.COMPONENTDRAWINGNAME LIKE '%" + dto.getMomCompName() + "%'");
                else
                    sql.append(" and momCompName LIKE '%" + dto.getMomCompName() + "%'");
            }
            if (StringUtils.isNotEmpty(dto.getStartTime()) && status == 1)
                sql.append(" and to_char(bz.momPlanEndTime,'YYYY-MM-DD HH24:MI:SS')>='" + dto.getStartTime() + "'");
            if (StringUtils.isNotEmpty(dto.getEndTime()) && status == 1)
                sql.append(" and  to_char(bz.momPlanEndTime,'YYYY-MM-DD HH24:MI:SS')<='" + dto.getEndTime() + "'");
        }
        if(status==0) {
            sql.insert(0,"SELECT " +
                    " * " +
                    "FROM ( ");
            sql.append("  order by drawing  )  " +
                    " WHERE " +
                    " rn = 1");
        }
        if(status==1)
            sql.append(" order by bz.MOMJOBNUMBER, " +
                    " bz.MOMPARTDRAWNO ");
        return sql.toString();
    }

    public static String queryWeeklyPlanDetail(WeeklyPlanDto dto, String reSql) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(dto)) {
            if (StringUtils.isNotEmpty(dto.getProcessName()))
                sql.append(" and PROCESSNAME LIKE '%" + dto.getProcessName() + "%'");
        }
        sql.append(" order by PROCESSSERIALNUMBER");
        return sql.toString();
    }

    public static final String queryWeeklyPlanDetailSql = "SELECT " +
            " dis.ID," +
            " il.REPORTSTATUS, " +
            " dis.PROCESSSERIALNUMBER, " +
            " dis.PROCESSNO, " +
            " dis.PROCESSNAME, " +
            " dis.PROCESSCONTENT, " +
            " dis.SINGLEMANHOUR  " +
            "FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ bz " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il on il.MomWeeklyPlanId=bz.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis on il.DISPATCHORDERID=dis.id " +
            " WHERE " +
            " dis.HASDELETED=0 " +
            " AND il.HASDELETED=0" +
            " AND nvl(dis.SINGLEMANHOUR,0)>0" +
            " AND bz.id=? ";
    public static final String queryWeeklyPlanSql = "select  bz.ID, " +
            " bz.MOMBATCHORDERID, " +
            " bz.MOMCOMPDRAWNO, " +
            " nvl(bz.MOMCOMPLETEQTY,0) MOMCOMPLETEQTY, " +
            " bz.MOMCOMPNAME, " +
            " bz.MOMCOMPORDERID, " +
            " bz.MOMCOMPSERIALNUMBER, " +
            " bz.MOMCREATEEDIT_CREATEDBY, " +
            " bz.MOMCREATEEDIT_CREATEDON, " +
            " bz.MOMCREATEEDIT_LASTCHANGEDBY, " +
            " bz.MOMCREATEEDIT_LASTCHANGEDON, " +
            " bz.MOMDATASTATE, " +
            " bz.MOMJOBNUMBER, " +
            " bz.MOMLSABANDON, " +
            " bz.MOMPARTDRAWNO, " +
            " bz.MOMPARTNAME, " +
            " bz.MOMPLANQTY, " +
            " to_char(bz.MOMPLANTIME,'yyyy-mm-dd') MOMPLANTIME, " +
            " bz.MOMWEEK, " +
            " bz.VERSION, " +
            " bz.WORKSHOPLD, " +
            " bz.MOMTEAM," +
            " bzgl.MOMTEAMNAME,gl.momProjectName,gl.momPlanYear,gl.momPlanMonthly,bz.momSerialNumber,to_char(bz.momPlanEndTime,'yyyy-mm-dd') momPlanEndTime," +
            "bz.momPlanContent,bz.momSumWeight,bz.momRemark,jh.MomPlanQty momAssemblyQty,jh.MomCompleteQty momAssemblyCompleteQty,bz.momPartOrderId " +
            " from DGMOMPTDGMOMGLLJJSCZXZJHBZ bz" +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on gl.id=bz.mompartorderid " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bz.MOMTEAM = bzgl.ID and bzgl.momdatastate=0 " +
            " LEFT JOIN ( SELECT MomPartOrderId, sum(MomPlanQty) MomPlanQty, sum(MomCompleteQty) MomCompleteQty FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ WHERE MomAssemblyPlanStatus = '1' AND momdatastate = '0' GROUP BY MomPartOrderId ) jh ON jh.MomPartOrderId = gl.id " +
            " where bz.MOMDATASTATE=0 and bz.momAssemblyPlanStatus is null " ;

    public static final String getWeeklyPlanSql = "SELECT  " +
            " gl.id momPartOrderId, " +
            " gl.momworkShopld momworkShopId, " +
            " gl.MOMJOBNUMBER momJobNumber, " +
            " gl.MOMPARTSDRAWINGNAME momPartName, " +
            " gl.MOMPARTSDRAWINGNUMBER momPartDrawNo, " +
            " nt.DRAWING, " +
            " gl.MOMPROJECTNAME, " +
            " gl.MOMPLANMONTHLY, " +
            " gl.MOMPLANYEAR, " +
            " nt.SUMWEIGHT momSumWeight, " +
//            "--  to_number( nvl( nt.qty, 0 ) ) momPlanQty, " +
            " SUM(nt.qty ) OVER ( PARTITION BY gl.id,nt.SUMWEIGHT ) AS momPlanQty, " +
            " ROW_NUMBER() OVER (PARTITION BY gl.id, nt.SUMWEIGHT ORDER BY gl.id) AS rn " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL gl " +
            " LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON gl.ssbjid = nt.SSBJGUID  " +
            "WHERE " +
            " gl.HASDELETED = 0  " +
            " AND gl.HASSCROLLPLAN = 1  " +
            " AND gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND nt.SEQNO NOT LIKE '%/%'  " +
            " AND nt.mrl = '装配件'  " +
            " AND DRAWING LIKE '%-0'  " +
            " ";
    public static final String updateBZSql = "UPDATE DGMOMPTDGMOMGLLJJSCZXZJHBZ " +
            " SET " +
            " MOMPLANCONTENT=?,"+
            " MOMSERIALNUMBER=? "+
            " where id=?";
    public static final String insertBZSql = "INSERT INTO DGMOMPTDGMOMGLLJJSCZXZJHBZ ( " +
            " ID, " +
            " MOMPARTORDERID," +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " MOMJOBNUMBER, " +
            " MOMLSABANDON, " +
            " MOMPARTDRAWNO, " +
            " MOMPARTNAME, " +
            " MOMPLANQTY, " +
            " MOMPLANENDTIME," +
            " MOMWEEK, " +
            " VERSION, " +
            " WORKSHOPLD, " +
            " MOMTEAM," +
            " MOMPLANCONTENT," +
            " MOMSERIALNUMBER," +
            " MOMSUMWEIGHT," +
            " MOMREMARK," +
            " MomCompleteQty  " +
            ") " +
            "VALUES " +
            " ( ?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,? )";
    public static final String updateCompOrderSql = "update  DGMOMPTCOMPONENTORDER set momby8=to_number(nvl(momby8,0))+? where id=? and qty>to_number(nvl(momby8,0))";
    public static final String insertDispDetailSql="INSERT INTO DGMOMPTDISPATCHORDERDETAIL " +
            "( id, " +
            "DISPATCHNUMBER, " +
            "DISPATCHORDERID," +
            "HASDELETED, " +
            "TEAMID, " +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "VERSION," +
            "REPORTQTY," +
            "MomWeeklyPlanId ) " +
            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?) ";
    public static final String deleteDispDetailSql="update DGMOMPTDISPATCHORDERDETAIL set HASDELETED='1' where DISPATCHORDERID=?";
    public static final String queryCompQtyAndCompQty="SELECT " +
            " sum(er.QTY) momPartQty, " +
            " SUM(bat.FINISHQTY) momPartCompleteQty " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID=er.id " +
            " WHERE " +
            " er.PARTORDERPLANID=? " +
            " AND er.HASDELETED='0' ";
    public static final String deleteBZSql = "update DGMOMPTDGMOMGLLJJSCZXZJHBZ set momdatastate=1 where id=?";

}
