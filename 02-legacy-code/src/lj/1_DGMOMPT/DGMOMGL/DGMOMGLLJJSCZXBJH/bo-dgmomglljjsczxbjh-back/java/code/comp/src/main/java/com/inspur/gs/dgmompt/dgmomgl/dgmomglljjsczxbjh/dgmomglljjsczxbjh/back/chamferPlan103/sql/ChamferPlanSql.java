package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.ReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.dto.ChamferPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Slf4j
public class ChamferPlanSql {
    public static String queryDJDataSql(ChamferPlanDto dto) {
        StringBuilder dataSql = new StringBuilder(DJListDataSql);
        if (dto.getStatus() != null && !dto.getStatus().equals("")) {
            if (dto.getStatus().equals("0"))
                dataSql.append("and  (lb.momby10=0 or lb.momby10 is null) ");
            else
                dataSql.append("and  lb.momby10='" + dto.getStatus() + "' ");
        }
        if (dto.getJobNumber() != null && !dto.getJobNumber().equals("")) {
            dataSql.append("and  lb.MOMJOBNUMBER like'%" + dto.getJobNumber() + "%' ");
        }
        if (dto.getPartNumber() != null && !dto.getPartNumber().equals("")) {
            dataSql.append("and  lb.MOMCOMPONENTDRAWINGNO like'%" + dto.getPartNumber() + "%' ");
        }
//        //项目日期筛选
//        if (dto.getStartTime() != null && !dto.getStartTime().equals("")) {
//            dataSql.append(" and gl.MOMPROJECTPLAN >= '" + dto.getStartTime() + "'");
//        }
//        if (dto.getEndTime() != null && !dto.getEndTime().equals("")) {
//            dataSql.append(" and gl.MOMPROJECTPLAN <= '" + dto.getEndTime() + "'");
//        }
        dataSql.append(" GROUP BY " +
                " lb.id, " +
                " lb.MOMJOBNUMBER, " +
                " lb.MOMCOMPONENTDRAWINGNO, " +
                " lb.MOMDISCHARGER, " +
                " TO_CHAR( lb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS.FF' ), " +
                " lb.MOMPRODUCTIONORDERID, " +
                " lb.momby10 " +
                " ORDER BY MOMDISCHARGINGTIME DESC ");
        return dataSql.toString();
    }

    public static String queryDJDetailDataSql(ChamferPlanDto dto) {
        StringBuilder dataSql = new StringBuilder();
        if (StringUtils.isNotEmpty(dto.getIds()))
            dataSql.append(queryDJQtyDataSql + DJDetailSql.replace("#{ids}", StringUtils.conversionDataForIn(dto.getIds())));

        if (dto.getStatus() != null && !dto.getStatus().equals("")) {
            if (dto.getStatus().equals("0"))
                dataSql.append("and  (lb.momby10=0 or lb.momby10 is null) ");
            else
                dataSql.append("and  lb.momby10='" + dto.getStatus() + "' ");
        }
        return dataSql.toString();
    }

    public static String queryDispatchDataSql(ReportData data) {
        StringBuilder dataSql = new StringBuilder(queryDisPartSql);
        if ("0".equals(data.getStatus()))
            dataSql.append(" AND ( dis.processname LIKE '%左倒角' OR dis.processname LIKE '%右倒角') ");
        if ("1".equals(data.getStatus()))
            dataSql.append(" AND ( dis.processname LIKE '%左倒角') ");
        if ("2".equals(data.getStatus()))
            dataSql.append(" AND ( dis.processname LIKE '%右倒角') ");

        return dataSql.toString();
    }

    public static String updateDJXXData(ReportData data, BigDecimal reportQty) {
        String updateSql=updateDJXXSql;
        if ("0".equals(data.getStatus())) {
            updateSql = updateSql.replace("#{update}", String.format(" momby1 = to_number(nvl(momby1,0))+ %s,momby2 = to_number(nvl(momby2,0))+ %s",
                    reportQty, reportQty));
            updateSql+=" AND ( to_number(nvl(momby1,0)) < MOMNUMBER  AND to_number(nvl(momby2,0)) < MOMNUMBER  ) ";
        }
        if ("1".equals(data.getStatus())) {
            updateSql = updateSql.replace("#{update}", String.format(" momby1 = to_number(nvl(momby1,0))+ %s", reportQty));
            updateSql+=" AND ( to_number(nvl(momby1,0)) < MOMNUMBER    ) ";
        }
        if ("2".equals(data.getStatus())) {
            updateSql = updateSql.replace("#{update}", String.format(" momby2 = to_number(nvl(momby2,0))+ %s", reportQty));
            updateSql+=" AND (  to_number(nvl(momby2,0)) < MOMNUMBER  ) ";
        }
        return updateSql;
    }

    public static String updateDispatchData(String sql, ReportData data, BigDecimal reportQty, String id) {
        sql=sql.replace("#{reportQty}", reportQty.toString()).replace("#{id}", id);
        if (data.getFinishedNum().add(reportQty).compareTo(data.getQty()) == 0) {
            sql=sql.replace("#{status}", "2");
        } else
            sql=sql.replace("#{status}", "1");
        log.info("updateDispatchData:"+sql);
        return sql;
    }
    public static String  selectDJQtyData(ReportData data){
        StringBuilder sql = new StringBuilder(selectDJQtySql);
        if ("0".equals(data.getStatus()))
            sql.append(" and MOMLEFTCHAMFER is not null  and MOMRIGHTCHAMFER is not null ");
        if ("1".equals(data.getStatus()))
            sql.append(" and MOMLEFTCHAMFER is not null  ");
        if ("2".equals(data.getStatus()))
            sql.append(" and MOMRIGHTCHAMFER is not null ");
        return sql.toString();
    }

    /**
     * 查询未下发倒角public static String 数据
     */
    public static String  queryDJQtyDataSql(String sql, String ids){
        sql=sql.replace("#{ids}",StringUtil.conversionDataForIn(ids))
                .replace("order by gl.MOMPARTSDRAWINGNUMBER"," and (xx.momby9 is null or xx.momby9='0') order by gl.MOMPARTSDRAWINGNUMBER");
        return sql;
    }
    public static final String DJListDataSql = "SELECT DISTINCT " +
            " lb.id, " +
            " regexp_replace(lb.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') jobNumber, " +
            " regexp_replace(lb.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') partNumber, " +
            " lb.MOMDISCHARGER, " +
            " TO_CHAR( lb.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS.FF' ) MOMDISCHARGINGTIME, " +
            " lb.MOMPRODUCTIONORDERID jIds, " +
            " nvl(lb.momby10,'0') status, " +
            " regexp_replace(LISTAGG ( gl.MOMPROJECTNAME , ',' ) WITHIN GROUP ( ORDER BY lb.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  projectName, " +
            " regexp_replace(LISTAGG ( gl.MOMPROJECTPLAN , ',' ) WITHIN GROUP ( ORDER BY lb.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  planTime," +
            " regexp_replace(LISTAGG ( gl.MOMPARTSDRAWINGNAME , ',' ) WITHIN GROUP ( ORDER BY lb.id ), '([^,]+)(,\\1)*(,|$)', '\\1\\3')  PARTNAME " +
            "FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB lb " +
            " LEFT JOIN DGMOMPTDGMOMGLFGMGSK sk ON sk.id = lb.WORKSHOPLD  " +
            " AND sk.momplantdesc LIKE '%103%'  " +
            " AND sk.momdatastate = '0'  " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl on lb.MOMPRODUCTIONORDERID LIKE '%'||gl.id||'%' " +
            "WHERE " +
            " lb.MOMDATASTATE = '0'  " +
            " AND lb.MOMDISCHARGER IS NOT NULL  " +
            " AND lb.MOMXFSTATUS = '1' ";
    public static final String getDJDataSql = "SELECT " +
            " sum( LEFTNUMBER ) leftChamferQty, " +
            " sum( RIGHTNUMBER ) rightChamferQty, " +
            " sum( LEFTANDRIGHTNUMBER ) leftAndRightChamferQty " +
            "FROM " +
            " ( " +
            " SELECT " +
            " CASE " +
            " WHEN " +
            " MOMLEFTCHAMFER IS NOT NULL  " +
            " AND MOMRIGHTCHAMFER IS NULL THEN " +
            " MOMNUMBER ELSE 0  " +
            " END AS LEFTNUMBER, " +
            " CASE " +
            "  " +
            " WHEN MOMLEFTCHAMFER IS NULL  " +
            " AND MOMRIGHTCHAMFER IS NOT NULL THEN " +
            " MOMNUMBER ELSE 0  " +
            " END AS RIGHTNUMBER, " +
            " CASE " +
            "  " +
            " WHEN MOMLEFTCHAMFER IS NOT NULL  " +
            " AND MOMRIGHTCHAMFER IS NOT NULL THEN " +
            "  MOMNUMBER ELSE 0  " +
            "  END AS LEFTANDRIGHTNUMBER  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB  " +
            " WHERE " +
            " MOMPLJLBID = ?  " +
            " AND MOMDATASTATE = 0  " +
            " ) ";
    public static final String updateXFStatusSql = "UPDATE DGMOMPTDGMOMGLLJJJHGLBLJH SET MOMBY10 = '1' WHERE instr((select MOMPRODUCTIONORDERID from DGMOMPTMOMGLLJWLGLPLJLB where id=?),MOMPRODUCTIONORDERID)>0 and momdatastate='0'";
    public static final String DJDetailSql = "SELECT DISTINCT" +
            " gl.id," +
            " lb.id pid," +
            " jh.id jid," +
            " gl.MOMJOBNUMBER jobNumber," +
            " gl.MOMPARTSDRAWINGNAME partName," +
            " gl.MOMPARTSDRAWINGNUMBER partNumber," +
            " gl.MOMPROJECTPLAN projectPlan," +
            " lb.MOMBY2|| ' '||lb.MOMBY1 specifications," +
            " case when instr(lb.momby9,gl.id)>0 then '1' else '0' end as status," +
            "  TO_CHAR(jh.MomCompeteTime, 'YYYY-MM-DD HH24:MI:SS') endtime," +
            " TO_CHAR( jh.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') starttime," +
            "(SELECT sum(dj*momnumber)  FROM djb  where MOMPARTORDERPLANID=gl.id ) as chamferQty," +
            "(SELECT sum(chamferCompleteQty)  FROM djb  where MOMPARTORDERPLANID=gl.id ) as chamferCompleteQty," +
            " nvl(jh.MOMBY10,'0') issued " +
            " FROM" +
            " DGMOMPTMOMGLLJWLGLPLJLB lb" +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id IN ( #{ids} ) AND lb.MOMPRODUCTIONORDERID LIKE '%'||gl.id||'%' " +
            " left join DGMOMPTDGMOMGLFGMGSK sk on sk.id=lb.WORKSHOPLD and sk.momplantdesc like '%103%' and sk.momdatastate='0'" +
            " left join DGMOMPTDGMOMGLLJJJHGLBLJH jh on jh.MOMPRODUCTIONORDERID=gl.id and jh.momdatastate='0'" +
            " WHERE " +
            " gl.id is not null " +
            " and lb.MOMXFSTATUS='1'" +
            " and lb.momdatastate='0'";
    public static final String DJXXDataSql = "select " +
            "xx.id," +
            "gl.MOMJOBNUMBER jobnumber," +
            "gl.MOMPARTSDRAWINGNUMBER partNumber," +
            "concat(concat(xx.MOMSPECIFICATION,'/'),xx.MOMMATERIAL) SPECIFICATIONS," +
            "xx.MOMNUMBER,xx.MOMLEFTCHAMFER LEFTCHAMFER,xx.MOMRIGHTCHAMFER RIGHTCHAMFER,xx.MOMBLANKINGLENGTH blankinglength,xx.momby3 " +
            "  from DGMOMPTDGMOMGLLXPLDJXXB xx left join DGMOMPTDGMOMGLCLFSCGL gl on gl.id=xx.MOMPARTORDERPLANID and gl.hasdeleted='0' where xx.momdatastate='0' and xx.MOMPARTORDERPLANID in(#{ids})" +
            " order by gl.MOMPARTSDRAWINGNUMBER ";

    public static final String DJXXDataXFSql = "select DISTINCT " +
            "xx.momby5 id," +
            " regexp_replace(pl.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') jobNumber, " +
            " regexp_replace(pl.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') partNumber, " +
            "concat(concat(xx.MOMSPECIFICATION,'/'),xx.MOMMATERIAL) SPECIFICATIONS," +
            "SUM( xx.MOMNUMBER ) OVER ( PARTITION BY xx.momby5 ) AS MOMNUMBER ,xx.MOMLEFTCHAMFER LEFTCHAMFER,xx.MOMRIGHTCHAMFER RIGHTCHAMFER,xx.MOMBLANKINGLENGTH blankinglength,xx.momby3 " +
            "  from DGMOMPTDGMOMGLLXPLDJXXB xx left join DGMOMPTMOMGLLJWLGLPLJLB pl on pl.id=xx.mompljlbid and pl.momdatastate='0' where xx.momdatastate='0' and xx.mompljlbid =? " +
            " order by to_number(nvl(xx.momby3,0))  ";
    public static final String queryDJQtyDataSql = "WITH djb AS (SELECT " +
            " ( DECODE( xx.MOMLEFTCHAMFER, NULL, 0, 1 ) + DECODE( xx.MOMRIGHTCHAMFER, NULL, 0, 1 ) ) AS dj, " +
            " xx.MOMNUMBER, " +
            " CASE " +
            " WHEN MOMBY3 in('1','2') THEN " +
            " TO_NUMBER(nvl(NVL(xx.MOMBY1, xx.MOMBY2),0)) " +
            " ELSE " +
            " TO_NUMBER(NVL(MOMBY1, 0))+TO_NUMBER(NVL(MOMBY2, 0)) " +
            " END  AS CHAMFERCOMPLETEQTY," +
            " MOMPARTORDERPLANID " +
            "FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx  " +
            "WHERE " +
            " xx.MOMDATASTATE = '0')";
    public static final String queryDJxxSql = "SELECT " +
            " xx.id," +
            " regexp_replace(lb.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
            " regexp_replace(lb.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') momPartDrawNo, " +
            " lb.MOMPRODUCTIONORDERID MOMPARTORDERPLANID, " +
            " xx.MOMBLANKINGLENGTH, " +
            " xx.MOMMATERIAL, " +
            " xx.MOMSPECIFICATION," +
            " xx.MOMLEFTCHAMFER,xx.MOMRIGHTCHAMFER, " +
            "CASE " +
            " WHEN xx.MOMLEFTCHAMFER IS NOT NULL  " +
            " AND xx.MOMRIGHTCHAMFER IS NOT NULL THEN " +
            " '0'  " +
            " WHEN xx.MOMLEFTCHAMFER IS NOT NULL THEN " +
            " '1' ELSE '2'  " +
            " END AS status," +
            " WORKSHOPID,MOMPLJLBID,momnumber qty," +
            "case when xx.momby1 is not null then  to_number(nvl(xx.momby1,0)) " +
            " else to_number(nvl(xx.momby2,0)) end as compQty " +
            " FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx" +
            " left join DGMOMPTMOMGLLJWLGLPLJLB lb on lb.id = xx.mompljlbid " +
            " WHERE " +
            " xx.MOMDATASTATE = '0'  " +
            " AND xx.id =? ";
    public static final String queryDJxxByPidSql = "SELECT " +
            " xx.id," +
            " regexp_replace(lb.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
            " regexp_replace(lb.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') momPartDrawNo, " +
            " lb.MOMPRODUCTIONORDERID MOMPARTORDERPLANID, " +
            " xx.MOMBLANKINGLENGTH, " +
            " xx.MOMMATERIAL, " +
            " xx.MOMSPECIFICATION," +
            " xx.MOMLEFTCHAMFER,xx.MOMRIGHTCHAMFER, " +
            "CASE " +
            " WHEN xx.MOMLEFTCHAMFER IS NOT NULL  " +
            " AND xx.MOMRIGHTCHAMFER IS NOT NULL THEN " +
            " '0'  " +
            " WHEN xx.MOMLEFTCHAMFER IS NOT NULL THEN " +
            " '1' ELSE '2'  " +
            " END AS status," +
            " WORKSHOPID,MOMPLJLBID,momnumber qty," +
            "case when xx.momby1 is not null then  to_number(nvl(xx.momby1,0)) " +
            " else to_number(nvl(xx.momby2,0)) end as compQty " +
            " FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx" +
            " left join DGMOMPTMOMGLLJWLGLPLJLB lb on lb.id = xx.mompljlbid " +
            " WHERE " +
            " xx.MOMDATASTATE = '0'  " +
            " AND xx.momby5 =? ";
    public static final String queryDisPartSql = "SELECT " +
            "dis.id, " +
            "il.id lid," +
            "dis.qty," +
            "dis.FINISHEDNUM  " +
            "FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID=er.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON dis.BATCHCOMPONENTORDERID = bat.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il ON dis.id = il.DISPATCHORDERID  " +
            "WHERE " +
            " er.HASDELETED='0' " +
            " AND bat.HASDELETED = '0' " +
            " AND dis.HASDELETED = '0'  " +
            " AND il.HASDELETED = '0'  " +
            " AND instr(?,er.PARTORDERPLANID)>0  " +
            " AND nvl( bat.MERGELENGTH, bat.LENGTHNUM ) = ?  " +
            " AND dis.qty>dis.FINISHEDNUM ";
    public static final String updateDJXXSql = "update DGMOMPTDGMOMGLLXPLDJXXB set #{update} where id = ? ";
    public static final String updateDispatchSql = "update DGMOMPTDISPATCHORDER set FINISHEDNUM=FINISHEDNUM+#{reportQty},PRODUCTIONSTATUS='#{status}' where id = '#{id}' AND qty>FINISHEDNUM ";
    public static final String updateDisDetailSql = "update DGMOMPTDISPATCHORDERDETAIL set REPORTQTY=REPORTQTY+#{reportQty},REPORTSTATUS='#{status}' where id='#{id}'";
    public static final String reportingForWorkMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME" +
            ")  values (?,?,?,?,?,SYSDATE,'0',SYSDATE) ";
    public static final String reportingForWorkDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID) " +
            "values (?,?,?,?,SYSDATE,'0',?)";
    public static final String insertZZPQtySql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            "ID, " +
            "MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            "MOMJOBNUMBER," +
            "MOMLENGTH," +
            "MOMNUMBER," +
            "MOMRELATEDPROCESSES," +
            "MOMMATERIALTYPE," +
            "MOMMATERIALQUALITY," +
            "MOMSPECIFICATIONS," +
            "MOMLEFTCHAMFER," +
            "MOMRIGHTCHAMFER," +
            "MOMCOMPONENTDRAWINGNO," +
            "momby10)" +
            "values(?,?,SYSDATE,?,SYSDATE,'0',?,?,?,?,?,?,?,?,?,?,?)";
    public static final String addZZPQtySql = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
            " MOMCREATEEDIT_LASTCHANGEDBY=?," +
            " MOMCREATEEDIT_LASTCHANGEDON=SYSDATE," +
            "MOMNUMBER=MOMNUMBER+?" +
            "where id=?";
    public static final String reduceZZPQtySql = "update DGMOMPTDGMOMGLLJEJKGLXBK set " +
            " MOMCREATEEDIT_LASTCHANGEDBY=?," +
            " MOMCREATEEDIT_LASTCHANGEDON=SYSDATE," +
            "MOMNUMBER=MOMNUMBER-?" +
            "where id=?";
    public static final String selectQGQtySql = "select id from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
            "MOMDATASTATE='0' and " +
            "MOMJOBNUMBER=? and " +
            "MOMMATERIALQUALITY=? and " +
            "MOMSPECIFICATIONS=? and " +
            "MOMLENGTH=? and " +
            "MOMRELATEDPROCESSES='切管'" +
            "and MOMNUMBER>0";
    public static final String selectDJQtySql = "select id from DGMOMPTDGMOMGLLJEJKGLXBK where  " +
            "MOMDATASTATE='0' and " +
            "MOMJOBNUMBER=? and " +
            "MOMMATERIALQUALITY=? and " +
            "MOMSPECIFICATIONS=? and " +
            "MOMLENGTH=? and " +
            "MOMCOMPONENTDRAWINGNO=? and " +
            "MOMRELATEDPROCESSES='倒角' ";
    public static final String updateDJStatusSql = " update DGMOMPTDGMOMGLLXPLDJXXB set momby9='1' where momby5 in(#{ids})";

    public static final String selectDJXXDataSql = " SELECT " +
            " xx.id, " +
            " to_char(xx.MOMBLANKINGLENGTH) materiallength, " +
            " regexp_replace(lb.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
            " regexp_replace(lb.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMPARTNO, " +
            " xx.MOMCOMPDRAWINGNO MOMCOMPNO, " +
            " case when " +
            " xx.momby1 is null then to_number(nvl(xx.momby2,0)) " +
            " when xx.momby2 is null then to_number(nvl(xx.momby2,0)) " +
            " else 0  end as comqty, " +
            " xx.MOMSPECIFICATION || '/' || xx.MOMMATERIAL AS MOMSPECIFICATIONS, " +
            " to_number( xx.MOMNUMBER ) MOMNUMBER,xx.MOMLEFTCHAMFER,xx.MOMRIGHTCHAMFER  " +
            "FROM " +
            " DGMOMPTDGMOMGLLXPLDJXXB xx " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB lb ON lb.MOMDATASTATE = '0'  " +
            " AND lb.id = xx.MOMPLJLBID  " +
            "WHERE " +
            " xx.MOMPLJLBID = ?  " +
            " AND xx.MOMDATASTATE = '0' " +
            " AND xx.MOMBY3 is null " +
            "ORDER BY";
    public static final String getDJSXHSql = "select id,momby3 from DGMOMPTDGMOMGLLXPLDJXXB where instr(?,id)>0";
    public static final String updateDJSXHSql = "update DGMOMPTDGMOMGLLXPLDJXXB set momby3=?，momby5=? where instr(?,id)>0 ";
    public static final String insertBGJLBSql = "INSERT INTO DGMOMPTDGMOMGLLJBLGDQFBGJLB ( " +
            " ID, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " MOMJOBBOOKINGNUMBER, " +
            " MOMLSABANDON, " +
            " VERSION, " +
            " WORKSHOPLD, " +
            " MOMWORKERS, " +
            " MOMWORKTIME," +
            " MomqfpgjlId,mompljlbid" +
            ") " +
            "VALUES " +
            " ( ?, " +
            "  ?, " +
            "  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "  ?, " +
            "  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "  '0', " +
            "  ?, " +
            "  '0', " +
            "  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            "  ?, " +
            " ?, " +
            " TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?)";
}
