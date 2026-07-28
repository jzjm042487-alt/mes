package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

/**
 * @author LJ
 * @date 2025/4/28$
 * @see
 */
@Slf4j
public class ApiSql {
    public static final String partProcessParametersSql = "SELECT DISTINCT " +
            " SUM( " +
            " ( " +
            " LENGTH( fb.MOMPIPESECTION ) - LENGTH( REPLACE ( fb.MOMPIPESECTION, ',', '' ) ) - " +
            " CASE " +
            "  " +
            " WHEN fb.MOMPIPESECTION LIKE '%,' THEN " +
            " 1 ELSE 0  " +
            " END  " +
            " ) * fb.MOMNUMBER  " +
            " )  " +
            " FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB lb " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON lb.id = fb.MOMPLJLBID  " +
            " AND fb.momdatastate = '0'  " +
            " WHERE " +
            " lb.momdatastate = '0'  " +
            " AND instr(lb.MOMJOBNUMBER,?)>0  " +
            " AND instr(lb.MOMCOMPONENTDRAWINGNO,?)>0  " +
            " AND MOMPIPESECTION IS NOT NULL";
    public static final String elbowProcessParametersSql = "SELECT " +
            " MOMBENDINGRADIUS bendingRadius, " +
            " SUM( MOMELBOWHEADNUMBER ) bentPipesNumber, " +
            " SUM( MOMREQUIREDNUMBER ) elbowsNumber  " +
            "FROM " +
            " DGMOMPTDGMOMGLLXLLDWG  " +
            "WHERE " +
            " MOMJOBNUMBER = ?  " +
            " AND MOMPARTDRAWINGNO = ?  " +
            " AND MOMDATASTATE = '0'  " +
            " AND MOMBENDINGRADIUS is not null " +
            "GROUP BY " +
            " MOMBENDINGRADIUS";
    public static final String spellingProcessParametersSql = "SELECT DISTINCT " +
            " spliceMethod, " +
            " pipeLength  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " PF.ID, " +
            " REGEXP_REPLACE( " +
            "  LISTAGG ( TO_CHAR( MX.MOMLENGTH ), '+' ) WITHIN GROUP ( ORDER BY PF.ID, TO_NUMBER( mx.MOMSERIALNUMBER ) ), " +
            "  '([^,]+)(,\\1)*(,|$)', " +
            "  '\\1\\3'  " +
            " ) spliceMethod, " +
            " MOMBLANKINGLENGTH pipeLength  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB PF " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX MX ON MX.PARENTID = PF.ID  " +
            " AND MX.MOMDATASTATE = '0'  " +
            " WHERE " +
            " PF.MOMJOBNUMBER = ?  " +
            " AND PF.MOMPARTDRAWINGNO = ?  " +
            " AND PF.MOMDATASTATE = '0'  " +
            " GROUP BY " +
            " PF.ID, " +
            " MOMBLANKINGLENGTH  " +
            " )";

    public static final String getWGDataSql = "select " +
            " wg.MOMCOMPONENTDRAWINGNO COMPONENTDRAWINGNUMBER," +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH1,0)) MOMSTRAIGHTLENGTH1,   " +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH2,0)) MOMSTRAIGHTLENGTH2,   " +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH3,0)) MOMSTRAIGHTLENGTH3,   " +
            " to_number(nvl(wg.MOMSTRAIGHTLENGTH4,0)) MOMSTRAIGHTLENGTH4  " +
            " from DGMOMPTDGMOMGLLXLLDWG wg " +
            " where wg.MOMJOBNUMBER = ?" +
            " and wg.MOMPARTDRAWINGNO = ?" +
            " and wg.MOMDATASTATE = '0'";
    public static final String getBLStatusSql = "SELECT " +
            "CASE " +
            " WHEN " +
            " sum( TO_NUMBER( fb.MOMNUMBER ) ) <= SUM( TO_NUMBER( nvl( fb.MOMBY2, 0 ) ) ) THEN " +
            " 1 ELSE 0  " +
            " END status  " +
            "FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB lb " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON lb.id = fb.MOMPLJLBID  " +
            " AND fb.momdatastate = '0'  " +
            "WHERE " +
            " lb.momdatastate = '0'  " +
            " AND instr( lb.MOMJOBNUMBER, ? ) > 0  " +
            " AND instr( lb.MOMCOMPONENTDRAWINGNO, ? ) > 0";
    public static final String getBLDateSql = "SELECT " +
            " TO_CHAR( MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' )  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " lb.MOMCREATEEDIT_CREATEDON, " +
            " ROW_NUMBER ( ) OVER ( ORDER BY lb.MOMCREATEEDIT_CREATEDON DESC ) AS rn  " +
            " FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB lb " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJGQFB fb ON lb.id = fb.MOMPLJLBID  " +
            " AND fb.momdatastate = '0' " +
            " LEFT JOIN DGMOMPTDGMOMGLLJBLGDQFBGJLB bg ON bg.momqfid = fb.id  " +
            " AND bg.momdatastate = '0'  " +
            " WHERE " +
            " lb.momdatastate = '0'  " +
            " AND instr( lb.MOMJOBNUMBER, ? ) > 0  " +
            " AND instr( lb.MOMCOMPONENTDRAWINGNO, ? ) > 0  " +
            " ) t  " +
            "WHERE " +
            " rn = 1";

    public static final String getJCStatusSql = "SELECT " +
            "CASE " +
            " WHEN " +
            " SUM( TO_NUMBER( MOMROOTNUMBER ) ) <= SUM( TO_NUMBER( MOMMACHINEWELDINGOUTPUT ) ) THEN " +
            " 1 ELSE 0  " +
            " END  status  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf  " +
            " WHERE " +
            " MOMJOBNUMBER = ?  " +
            " AND MOMPARTDRAWINGNO = ?  " +
            " AND MOMDATASTATE = '0'";
    public static final String getJCJHStatusSql = "SELECT " +
            "CASE " +
            " WHEN " +
            " SUM( TO_NUMBER( jh.MOMPLANQUANTITY ) ) = SUM( TO_NUMBER( jh.MOMCOMPLETEQUANTITY ) ) THEN " +
            " 1 ELSE 0  " +
            " END status  " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jh ON jh.MOMSPELLINGID = pf.id  " +
            " AND jh.MOMDATASTATE = '0'  " +
            "WHERE " +
            " pf.MOMJOBNUMBER = ?  " +
            " AND pf.MOMPARTDRAWINGNO = ?  " +
            " AND pf.MOMDATASTATE = '0'";
    public static final String getJCJHDateSql = "SELECT " +
            " TO_CHAR( MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' )  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " bg.MOMENDTIME, " +
            " ROW_NUMBER ( ) OVER ( ORDER BY bg.MOMENDTIME DESC ) AS rn  " +
            " FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jh ON jh.MOMSPELLINGID = pf.id  " +
            " AND pf.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.MOMEXTENSIONPLANID = jh.id  " +
            " AND bg.MOMDATASTATE = '0'  " +
            " WHERE " +
            " pf.MOMJOBNUMBER = ?  " +
            " AND pf.MOMPARTDRAWINGNO = ?  " +
            " AND pf.MOMDATASTATE = '0'  " +
            " ) t  " +
            "WHERE " +
            " rn = 1";
    public static final String updateMomResultFeedbackSql = "update DGMOMPTWELDQCTASK set qualified = ? where id = ? ";

    public static final String insertMomResultFeedbackDetailSql = "INSERT INTO DGMOMPTWELDFEEDBACK (" +
            "ID, " +
            "FEEDBACKDATE, " +
            "FEEDBACKTEXT, " +
            "MOMCREATEEDIT_CREATEDBY, " +
            "MOMCREATEEDIT_CREATEDBYID, " +
            "MOMCREATEEDIT_CREATEDON, " +
            "USERNAME, " +
            "VERSION, " +
            "WELDQCTASKID, " +
            "DEFECTNUM, " +
            "GPH, " +
            "QCNUM, " +
            "ZFM" +
            ") VALUES (" +
            "?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?" +
            ")";

    public static final String queryWeldQcTaskByIdSql = "SELECT " +
            "JOBNUMBER, " +
            "PARTDRAWINGNUMBER, " +
            "BASEMETAL, " +
            "BASEMETALDIAMETER, " +
            "BASEMETALTHICKNESS, " +
            "SONMETAL, " +
            "SONMETALDIAMETER, " +
            "SONMETALTHICKNESS " +
            "FROM DGMOMPTWELDQCTASK " +
            "WHERE ID = ?";
    public static final String updateDelegateIssueSql = "UPDATE DGMOMPTWELDQCTASK SET delegateIssue='0' where id =? ";
    public static String getWaterPressureData(String startTime, String endTime) {
        StringBuilder returnSql = new StringBuilder("SELECT " +
                " sc.MOMJOBNUMBER workNumber, " +
                " sc.MOMPARTSDRAWINGNUMBER componentDrawingNumber  " +
                "FROM " +
                " ( " +
                " SELECT " +
                " PARTORDERPLANID, " +
                " CASE " +
                "  " +
                " WHEN COUNT( 1 ) = SUM( CASE WHEN FINISHEDNUM = QTY THEN 1 ELSE 0 END ) THEN " +
                " 1 ELSE 0  " +
                " END AS status  " +
                " FROM " +
                " DGMOMPTDISPATCHORDER  " +
                " WHERE " +
                " PARTORDERPLANID IN (");
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT " +
                " PARTORDERPLANID  " +
                " FROM " +
                " DGMOMPTDGMOMGLSCZXBZBG bg " +
                " LEFT JOIN DGMOMPTDISPATCHORDER dis ON bg.MOMDISPATCHORDER = dis.id  " +
                " WHERE " +
                " bg.MOMDATASTATE = '0'  " +
                " AND dis.HASDELETED = '0'  " +
                " AND dis.PROCESSNO = 'M511011301'  ");
        if (StringUtils.isNotEmpty(startTime))
            sql.append(" AND nvl(bg.MOMENDTIME,bg.MOMCREATEEDIT_CREATEDON) >= TO_TIMESTAMP('" + startTime + "','yyyy-mm-dd hh24:mi:ss') ");
        if (StringUtils.isNotEmpty(endTime)) {
            sql.append(" AND nvl(bg.MOMENDTIME,bg.MOMCREATEEDIT_CREATEDON) <= TO_TIMESTAMP('" + endTime + "','yyyy-mm-dd hh24:mi:ss') ");
        }
        returnSql.append(sql.toString()).append(")  " +
                " AND PROCESSNO = 'M511011301'  " +
                " GROUP BY " +
                " PARTORDERPLANID  " +
                " ) t " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON t.PARTORDERPLANID = sc.ID  " +
                "WHERE " +
                " t.status = 1  " +
                " AND sc.MOMJOBNUMBER IS NOT NULL  " +
                " AND sc.MOMPARTSDRAWINGNUMBER IS NOT NULL " +
                " AND (sc.MOMJOBNUMBER not LIKE '%2024%' and sc.MOMJOBNUMBER not LIKE '%2025%') ");

        return returnSql.toString();
    }

    public static String returnSql(Map<String, String> param, int status) {
        String sql = getDataSql;
        if (StringUtils.isNotEmpty(param.get("workNumber"))) {
            sql = sql + " and sc.MOMJOBNUMBER =" + "'" + param.get("workNumber") + "'";
        }
        if (StringUtils.isNotEmpty(param.get("componentDrawingNumber"))) {
            sql = sql + " and sc.MOMPARTSDRAWINGNUMBER =" + "'" + param.get("componentDrawingNumber") + "'";
        }
        if (StringUtils.isNotEmpty(param.get("ljlb"))) {
            if (param.get("ljlb").contains(","))
                sql = sql + " and comp.ljlb in (" + StringUtils.conversionDataForIn(param.get("ljlb")) + ")";
            else
                sql = sql + " and comp.ljlb =" + "'" + param.get("ljlb") + "'";
        }
        if (StringUtils.isNotEmpty(param.get("processNo"))) {
            if (param.get("processNo").contains(","))
                sql = sql + " and dis.PROCESSNO in( " + StringUtils.conversionDataForIn(param.get("processNo")) + ")";
            else
                sql = sql + " and dis.PROCESSNO like " + "'%" + param.get("processNo") + "%'";
        }
        if (status == 0) {
            return getStatusSql + sql;
        } else {
            sql += " AND nvl( bg.MOMENDTIME, bg.MOMCREATEEDIT_CREATEDON ) IS NOT NULL ";
            return getDateSql.replace("?", sql);
        }

    }

    public static final String getDataSql =
            " DGMOMPTDGMOMGLCLFSCGL sc  " +
                    " LEFT JOIN DGMOMPTCOMPONENTORDER comp on comp.PARTORDERPLANID=sc.id  " +
                    " AND comp.HASDELETED = '0' " +
                    " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat on bat.COMPONENTORDERID=comp.id " +
                    " AND bat.HASDELETED = '0' " +
                    " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID=bat.id " +
                    " AND dis.HASDELETED = '0' " +
                    "LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.MOMDISPATCHORDER = dis.id  " +
                    " AND bg.MOMDATASTATE = '0' " +
                    " WHERE sc.HASDELETED='0' ";
    public static final String getStatusSql = "SELECT " +
            "CASE " +
            " WHEN " +
            " SUM( dis.QTY) <= SUM( TO_NUMBER( dis.FINISHEDNUM ) ) THEN " +
            " 1 ELSE 0  " +
            " END  status  " +
            "FROM ";
    public static final String getDateSql = "SELECT " +
            " TO_CHAR( MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' )  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " nvl(bg.MOMENDTIME,bg.MOMCREATEEDIT_CREATEDON) MOMENDTIME, " +
            " ROW_NUMBER ( ) OVER ( ORDER BY nvl(bg.MOMENDTIME,bg.MOMCREATEEDIT_CREATEDON) DESC ) AS rn  " +
            " FROM ? " +
            " ) t  " +
            "WHERE " +
            " rn = 1";
    public static final String getMaterialSql = "SELECT " +
            " JC.MOMMARK WELDINGCONSUMABLENUMBER, " +
            " JC.MOMSPECIFICATIONS SPECIFICATION, " +
            " SUM( MX.MOMQUANTITY ) WEIGHT  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJCKGLSLCRK CK " +
            " LEFT JOIN DGMOMPTLJSLCRKMX MX ON CK.ID = MX.PARENTID  " +
            " AND mx.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH JC ON MX.MOMMATERIALID = JC.ID  " +
            " AND jc.MOMDATASTATE = '0'  " +
            "WHERE " +
            " ck.MOMJOBNUMBER = ?  " +
            " AND ck.MOMCOMPONENTDRAWING = ?  " +
            " AND ck.MOMWAREHOUSE = 'aee392ef-d8d8-4ba9-8b4a-95d7894c3765'  " +
            " AND ck.MomDocumentType = '1'  " +
            " AND ck.MOMDATASTATE = '0'  " +
            "GROUP BY " +
            " jc.MOMMARK, " +
            " jc.MOMSPECIFICATIONS";

    public static final String getWeldDataSql = "SELECT " +
            " count( hfmx.ID ) weldCount, " +
            " count( CASE WHEN qc.QUALIFIED = 0 THEN 1 END ) + count( CASE WHEN qc.QUALIFIED = 1 THEN 1 END ) weldCountQualified, " +
            " count( CASE WHEN dr.momby2 != '1' THEN 1 END ) weldCountUnqualified, " +
            " count( CASE WHEN dr.momby2 != '1' AND qc.QUALIFIED = 0 THEN 1 END ) weldCountUnInspected  " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL scgl " +
            " LEFT JOIN DGMOMPTDGMOMGLLXHFB hfb ON scgl.ID = hfb.MOMPARTORDERPLANID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXHFMXB hfmx ON hfb.ID = hfmx.PARENTID " +
            " LEFT JOIN DGMOMPTWELDQCTASK qc ON hfmx.id = qc.WELDDETAILID " +
            " LEFT JOIN ( " +
            " SELECT " +
            " dr.WELDQCTASKID, " +
            " dr.DEFECTDESC, " +
            " dr.momby2  " +
            " FROM " +
            " DGMOMPTQCDEFECTRECORD dr, " +
            " ( " +
            " SELECT " +
            "  qc.ID, " +
            "  min( dr.MOMCREATEEDIT_CREATEDON ) ct  " +
            " FROM " +
            "  DGMOMPTWELDQCTASK qc " +
            "  LEFT JOIN DGMOMPTQCDEFECTRECORD dr ON qc.ID = dr.WELDQCTASKID  " +
            " WHERE " +
            "  qc.JOBNUMBER = ? " +
            "  AND qc.PARTDRAWINGNUMBER = ? " +
            "  AND qc.BASEMETAL IS NOT NULL  " +
            " GROUP BY " +
            "  qc.ID  " +
            " ) t  " +
            " WHERE " +
            " dr.WELDQCTASKID = t.ID  " +
            " AND dr.MOMCREATEEDIT_CREATEDON = t.ct  " +
            " ) dr ON qc.ID = dr.WELDQCTASKID  " +
            "WHERE " +
            " scgl.ID = hfb.MOMPARTORDERPLANID  " +
            " AND hfb.ID = hfmx.PARENTID  " +
            " AND qc.WELDDETAILID = hfmx.ID  " +
            " AND scgl.MOMJOBNUMBER = ? " +
            " AND scgl.MOMPARTSDRAWINGNUMBER = ? " +
            " AND scgl.HASDELETED = '0'";


    public static final String getShipmentInformationSql = "SELECT " +
            " part_info_id, " +
            " product_order_number, " +
            " comp_dispatch_date, " +
            " output_unit, " +
            " report_ship_status  " +
            "FROM " +
            " PRODUCT_TOTAL_LIST  " +
            "WHERE " +
            " report_ship_status = '4'  " +
            " AND output_unit = '106'";

    public static String getMomJobCompletion(String dataTime) {
        StringBuilder sql = new StringBuilder(getMomJobCompletionSql);
        sql.append("  AND gl.MOMPROJECTPLAN LIKE '" + dataTime + "'||'%' ");
        sql.append(" GROUP BY " +
                "  gl.MOMJOBNUMBER,gl.momProjectName,gl.momProjectPlan " +
                " order by momProjectPlan");
        log.info("MOM推送工号完成情况sql:{}", sql);
        return sql.toString();

    }

    public static final String getMomJobCompletionSql = "SELECT " +
            "  gl.MOMJOBNUMBER,gl.momProjectName,gl.momProjectPlan, " +
            "  ROUND(COUNT(CASE WHEN bat.FINISHQTY = bat.QTY THEN 1 END) / COUNT(*), 2)  AS FINISHEDRATIO " +
            "FROM " +
            "  DGMOMPTCOMPONENTORDER er " +
            "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID " +
            "   LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel ON rel.COMPONENTORDERID = er.id " +
            "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id = rel.BATCHORDERID AND bat.HASDELETED = '0' " +
            "WHERE " +
            "  er.hasdeleted = '0' " +
            "  AND er.momby3 is not null " +
            " AND (TRIM(bat.SEQNUMBER) = '1' OR TRIM(bat.SEQNUMBER) = '0') " +
//            "--   AND bat.ORDERSTATUS = '2' " +
            "  AND gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' ";


    public static final String getMomPartCompletionSql = "WITH \n" +
            "data AS (\n" +
            "  SELECT \n" +
            "    gl.id, \n" +
            "    nt.id AS nid, \n" +
            "    TO_CHAR(gl.MOMJOBNUMBER) AS jobNumber, \n" +
            "    nt.SEQNO AS seqNo, \n" +
            "    nt.drawing AS partDrawing, \n" +
            "    nt.COMPNAME AS partName, \n" +
            "    TO_CHAR(gl.MOMPARTSDRAWINGNUMBER) AS componentDrawing, \n" +
            "    NVL(nt.qty, 0) AS quantity, \n" +
            "    TO_CHAR(nt.mrl) AS material, \n" +
            "    nt.SJBZ AS designRemark, \n" +
            "    nt.WL AS materialType, \n" +
            "    nt.BLANKSIZE AS blankSize, \n" +
            "    nt.ROUTELINE AS routeLine, \n" +
            "    nt.GYBZ AS processRemark, \n" +
            "    nt.JLXH AS recordSeq \n" +
            "  FROM \n" +
            "    DGMOMPTDGMOMGLCLFSCGL gl \n" +
            "    INNER JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.SSBJGUID = gl.SSBJID \n" +
            "    AND nt.ROUTELINE NOT LIKE '%外委%' \n" +
            "    AND nt.ROUTELINE NOT LIKE '%外协%' \n" +
            "    AND nt.ROUTELINE NOT LIKE '%外购%' \n" +
            "  WHERE \n" +
            "    gl.HASDELETED = '0' \n" +
            "    AND gl.HASSCROLLPLAN = '1' \n" +
            "    AND gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' \n" +
            "    AND gl.MOMJOBNUMBER = ? \n" +
            "    AND gl.MOMPROJECTPLAN LIKE ?||'%'\n" +
            "),\n" +
            "-- 工序映射\n" +
            "allProcess AS (\n" +
            "  SELECT \n" +
            "    pr.MOMPROCESSCODE, \n" +
            "    gxgl.MOMPROCESSNAME \n" +
            "  FROM \n" +
            "    DGMOMPTDGMOMGLLJJCSJGXGL gxgl \n" +
            "    INNER JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' \n" +
            "    INNER JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0' \n" +
            "  WHERE \n" +
            "    gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a' \n" +
            "    AND gxgl.MOMPROCESSNAME IN ('备料', '机加', '装配')\n" +
            "),\n" +
            "-- 获取当前工单涉及的零件ID（用于过滤）\n" +
            "partIds AS (\n" +
            "  SELECT \n" +
            "    id, nid \n" +
            "  FROM data\n" +
            "),\n" +
            "-- 关键优化：只查询当前零件相关的派工单\n" +
            "dispatchFiltered AS (\n" +
            "  SELECT \n" +
            "    er.PARTORDERPLANID, \n" +
            "    er.COMPONENTGID, \n" +
            "    dis.processno,\n" +
            "    dis.FINISHEDNUM,\n" +
            "    dis.qty,\n" +
            "    dis.TEAMPLANFINISHQTY\n" +
            "  FROM \n" +
            "    DGMOMPTCOMPONENTORDER er \n" +
            "    INNER JOIN DGMOMPTCOMPONENTBATCHORDER bat ON er.id = bat.COMPONENTORDERID \n" +
            "    INNER JOIN DGMOMPTDISPATCHORDER dis ON bat.id = dis.BATCHCOMPONENTORDERID \n" +
            "  WHERE \n" +
            "    dis.HASDELETED = '0' \n" +
            "    AND dis.TEAMPLANFINISHQTY IS NOT NULL\n" +
            "    AND EXISTS (\n" +
            "      SELECT 1 FROM partIds p \n" +
            "      WHERE p.id = er.PARTORDERPLANID AND p.nid = er.COMPONENTGID\n" +
            "    )\n" +
            "),\n" +
            "-- 一次性完成所有统计\n" +
            "combinedStats AS (\n" +
            "  SELECT \n" +
            "    d.jobNumber,\n" +
            "    d.componentDrawing,\n" +
            "    ap.MOMPROCESSNAME,\n" +
            "    COUNT(DISTINCT d.partDrawing || d.seqNo) AS totalCount,\n" +
            "    SUM(CASE WHEN vd.FINISHEDNUM >= vd.qty THEN 1 ELSE 0 END) AS completedCount,\n" +
            "    SUM(NVL(vd.TEAMPLANFINISHQTY, 0)) AS totalTeamPlanFinishQty,\n" +
            "    SUM(NVL(vd.qty, 0)) AS totalQty\n" +
            "  FROM \n" +
            "    data d \n" +
            "    INNER JOIN dispatchFiltered vd ON d.id = vd.PARTORDERPLANID AND d.nid = vd.COMPONENTGID \n" +
            "    INNER JOIN allProcess ap ON vd.processno = ap.MOMPROCESSCODE \n" +
            "  WHERE \n" +
            "    (d.material != '装配件' OR ap.MOMPROCESSNAME != '备料')\n" +
            "  GROUP BY \n" +
            "    d.jobNumber, \n" +
            "    d.componentDrawing, \n" +
            "    ap.MOMPROCESSNAME\n" +
            "),\n" +
            "-- 装配件完成率\n" +
            "assemblyFinishRatio AS (\n" +
            "  SELECT \n" +
            "    TO_CHAR(gl.MOMJOBNUMBER) AS jobNumber,\n" +
            "    TO_CHAR(gl.MOMPARTSDRAWINGNUMBER) AS componentDrawing, \n" +
            "    ROUND(\n" +
            "      NVL(SUM(NVL(bat.FINISHQTY, 0)), 0) / \n" +
            "      NULLIF(SUM(NVL(bat.qty, 0)), 0), \n" +
            "      4\n" +
            "    ) AS FINISHEDRATIO\n" +
            "  FROM \n" +
            "    DGMOMPTCOMPONENTORDER er \n" +
            "    INNER JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID \n" +
            "      AND gl.HASDELETED = '0'\n" +
            "      AND gl.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' \n" +
            "      AND gl.MOMJOBNUMBER = ? \n" +
            "      AND gl.MOMPROJECTPLAN LIKE ?||'%'\n" +
            "    INNER JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel ON rel.COMPONENTORDERID = er.id \n" +
            "    INNER JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id = rel.BATCHORDERID \n" +
            "      AND bat.HASDELETED = '0'\n" +
            "      AND TRIM(bat.SEQNUMBER) IN ('0', '1')\n" +
            "    INNER JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id\n" +
            "    INNER JOIN allProcess ap ON dis.processno = ap.MOMPROCESSCODE AND ap.MOMPROCESSNAME = '装配'\n" +
            "  WHERE \n" +
            "    er.hasdeleted = '0'\n" +
            "  GROUP BY \n" +
            "    TO_CHAR(gl.MOMJOBNUMBER), \n" +
            "    TO_CHAR(gl.MOMPARTSDRAWINGNUMBER)\n" +
            "),\n" +
            "-- 所有部件列表\n" +
            "allComponents AS (\n" +
            "  SELECT DISTINCT jobNumber, componentDrawing FROM data\n" +
            ")\n" +
            "-- 最终查询\n" +
            "SELECT \n" +
            "  ac.jobNumber, \n" +
            "  ac.componentDrawing, \n" +
            "  -- 备料\n" +
            "  NVL(bl.totalCount, 0) AS blPlanTotal, \n" +
            "  NVL(bl.completedCount, 0) AS blReportTotal, \n" +
            "  LEAST(\n" +
            "    CASE \n" +
            "      WHEN NVL(arf.FINISHEDRATIO, 0) = 1 THEN 100 \n" +
            "      ELSE ROUND(NVL(bl.completedCount, 0) / NULLIF(bl.totalCount, 0) * 100, 2)\n" +
            "    END,\n" +
            "    100\n" +
            "  ) AS blCompletionRate,\n" +
            "  LEAST(ROUND(NVL(bl.totalTeamPlanFinishQty, 0) / NULLIF(bl.totalQty, 0) * 100, 2), 100) AS blDispatchRate,\n" +
            "  -- 机加\n" +
            "  NVL(jj.totalCount, 0) AS jjPlanTotal, \n" +
            "  NVL(jj.completedCount, 0) AS jjReportTotal, \n" +
            "  LEAST(\n" +
            "    CASE \n" +
            "      WHEN NVL(arf.FINISHEDRATIO, 0) = 1 THEN 100 \n" +
            "      ELSE ROUND(NVL(jj.completedCount, 0) / NULLIF(jj.totalCount, 0) * 100, 2)\n" +
            "    END,\n" +
            "    100\n" +
            "  ) AS jjCompletionRate,\n" +
            "  LEAST(ROUND(NVL(jj.totalTeamPlanFinishQty, 0) / NULLIF(jj.totalQty, 0) * 100, 2), 100) AS jjDispatchRate,\n" +
            "  -- 装配\n" +
            "  NVL(zp.totalCount, 0) AS zpPlanTotal, \n" +
            "  NVL(zp.completedCount, 0) AS zpReportTotal, \n" +
            "  LEAST(\n" +
            "    CASE \n" +
            "      WHEN NVL(arf.FINISHEDRATIO, 0) = 1 THEN 100 \n" +
            "      ELSE ROUND(NVL(zp.completedCount, 0) / NULLIF(zp.totalCount, 0) * 100, 2)\n" +
            "    END,\n" +
            "    100\n" +
            "  ) AS zpCompletionRate,\n" +
            "  LEAST(ROUND(NVL(zp.totalTeamPlanFinishQty, 0) / NULLIF(zp.totalQty, 0) * 100, 2), 100) AS zpDispatchRate,\n" +
            "  -- 装配件完成率原始值 \n" +
            "  NVL(arf.FINISHEDRATIO, 0) AS assemblyFinishRatio \n" +
            "FROM \n" +
            "  allComponents ac \n" +
            "  LEFT JOIN combinedStats bl ON ac.jobNumber = bl.jobNumber AND ac.componentDrawing = bl.componentDrawing AND bl.MOMPROCESSNAME = '备料' \n" +
            "  LEFT JOIN combinedStats jj ON ac.jobNumber = jj.jobNumber AND ac.componentDrawing = jj.componentDrawing AND jj.MOMPROCESSNAME = '机加' \n" +
            "  LEFT JOIN combinedStats zp ON ac.jobNumber = zp.jobNumber AND ac.componentDrawing = zp.componentDrawing AND zp.MOMPROCESSNAME = '装配' \n" +
            "  LEFT JOIN assemblyFinishRatio arf ON ac.componentDrawing = arf.componentDrawing\n" +
            "ORDER BY \n" +
            "  ac.jobNumber, \n" +
            "  ac.componentDrawing";

    public static final String getMomAssemblyProgressSql = "SELECT DISTINCT " +
            "  gl.MOMJOBNUMBER momJobNumber, " +
            "  gl.MOMPARTSDRAWINGNAME momPartName, " +
            "  gl.MOMPARTSDRAWINGNUMBER momPartDrawNo, " +
            "  bat.SEQNUMBER momCompSerialNumber," +
            "  er.COMPONENTDRAWINGNAME momCompName," +
            "  er.COMPONENTDRAWINGNUMBER momCompDrawNo," +
            "  bat.QTY momDesignQty," +
            "  NVL(bz.momCompPlanQty, 0) momCompPlanQty," +
            "  gl.MOMWORKSHOPLD momWorkShopId," +
            "  nt.zjlxh," +
            "  -- 备料统计\n" +
            "  blStat.momBlQty AS momBlQty,\n" +
            "  blStat.momBlStatus AS momBlStatus,\n" +
            "  -- 机加统计\n" +
            "  blStat.momJjQty AS momJjQty,\n" +
            "  blStat.momJjStatus AS momJjStatus\n" +
            "FROM\n" +
            "  DGMOMPTCOMPONENTORDER er\n" +
            "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON er.PARTORDERPLANID = gl.ID\n" +
            "  LEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.id = er.COMPONENTGID\n" +
            "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id\n" +
            "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id\n" +
            "  LEFT JOIN (\n" +
            "    SELECT \n" +
            "      MOMCOMPORDERID, \n" +
            "      SUM(MOMPLANQTY) momCompPlanQty \n" +
            "    FROM DGMOMPTDGMOMGLLJJSCZXZJHBZ \n" +
            "    WHERE momdatastate = '0' \n" +
            "    GROUP BY MOMCOMPORDERID\n" +
            "  ) bz ON bz.MOMCOMPORDERID = er.id\n" +
            "  -- 关联备料和机加统计子查询\n" +
            "  LEFT JOIN (\n" +
            "    SELECT \n" +
            "      COMPONENTORDERPID,\n" +
            "      SUM(CASE WHEN LJLB106 = '0' THEN QTY ELSE 0 END) AS momBlQty,\n" +
            "  CASE\n" +
            "    WHEN SUM(CASE WHEN LJLB106 = '0' THEN QTY END) IS NULL THEN NULL\n" +
            "    WHEN COUNT(CASE WHEN LJLB106 = '0' THEN 1 END) > 0\n" +
            "      AND COUNT(CASE WHEN LJLB106 = '0' AND sfqt = '1' AND MOMBY3 != '装配件' THEN 1 END) = COUNT(CASE WHEN LJLB106 = '0' AND MOMBY3 != '装配件' THEN 1 END) THEN\n" +
            "      '1'\n" +
            "    ELSE\n" +
            "      '0'\n" +
            "  END AS MomBlStatus,\n" +
            "  -- 机加统计\n" +
            "  SUM(CASE WHEN LJLB106 = '1' THEN QTY END) AS momjjqty,\n" +
            "  CASE\n" +
            "    WHEN SUM(CASE WHEN LJLB106 = '1' THEN QTY END) IS NULL THEN NULL\n" +
            "    WHEN COUNT(CASE WHEN LJLB106 = '1' THEN 1 END) > 0\n" +
            "      AND COUNT(CASE WHEN LJLB106 = '1' AND sfqt = '1' THEN 1 END) = COUNT(CASE WHEN LJLB106 = '1' THEN 1 END) THEN\n" +
            "      '1'\n" +
            "    ELSE\n" +
            "      '0'\n" +
            "  END AS momjjstatus\n" +
            "    FROM DGMOMPTCOMPONENTORDER  \n" +
            "    WHERE LJLB106 IS NOT NULL  \n" +
            "    GROUP BY COMPONENTORDERPID\n" +
            "  ) blStat ON blStat.COMPONENTORDERPID = er.id\n" +
            "WHERE\n" +
            "  er.hasdeleted = '0'\n" +
            "  AND nt.ROUTELINE NOT LIKE '%外购%'\n" +
            "  AND nt.ROUTELINE NOT LIKE '%外委%'\n" +
            "  AND nt.ROUTELINE NOT LIKE '%外协%'\n" +
            "  AND dis.processno IN (\n" +
            "    SELECT DISTINCT\n" +
            "      pr.MOMPROCESSCODE\n" +
            "    FROM\n" +
            "      DGMOMPTDGMOMGLLJJCSJGXGL gxgl\n" +
            "      JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id\n" +
            "        AND gxmx.MOMDATASTATE = '0'\n" +
            "      JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID\n" +
            "        AND pr.MOMDATASTATE = '0'\n" +
            "    WHERE\n" +
            "      gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'\n" +
            "      AND gxgl.MOMPROCESSNAME = '装配'\n" +
            "  ) " +
            "  AND gl.MOMJOBNUMBER = ? " +
            "  AND gl.MOMPARTSDRAWINGNUMBER = ?";
    public static String getMomOutSourcingCompletionSql = "SELECT\n" +
            "  REGEXP_SUBSTR(WLMS, '^[^\\\\]+') AS outSourcingName,\n" +
            "  CASE\n" +
            "   WHEN XYZT IS NOT NULL AND SJFHRQ IS NOT NULL AND DCSJ IS NOT NULL\n" +
            "   THEN\n" +
            "    '已入一级库'\n" +
            "   WHEN XYZT IS NOT NULL AND SJFHRQ IS NOT NULL AND DCSJ IS  NULL\n" +
            "    THEN\n" +
            "    '在途'\n" +
            "    WHEN XYZT IS NOT NULL AND SJFHRQ IS  NULL THEN\n" +
            "    XYZT\n" +
            "    ELSE\n" +
            "    '未询源'\n" +
            "    END AS outSourcingStatus\n" +
            "      FROM\n" +
            "        DGMOMPTDGMOMGLLJYCLQT\n" +
            "      WHERE\n" +
            "        GH = ?\n" +
            "        AND instr(?,BJTH)>0\n" +
            "        AND XYZT IS NOT NULL\n" +
            "        AND REGEXP_SUBSTR(WLMS, '^[^\\\\]+') IS NOT NULL ";

    public static String getMomCompCompletionData(String serialNo) {
        StringBuilder sql = new StringBuilder(getMomCompCompletionSql);
        if ("0".equals(serialNo)) {
            sql.append(" and nt.SEQNO != '" + serialNo + "' ");
        } else if(!serialNo.contains("/")){
            sql.append(" and nt.SEQNO like '" + serialNo + "/%' ");
        }else if(serialNo.contains("/")){
            sql.append(" and nt.SEQNO like '" + serialNo + "-%' ");
        }
        sql.append(getMomCompCompletionNextSql);
        log.info("查询数据sql:{}", sql);
        return sql.toString();
    }

    public static final String getMomCompCompletionSql = "WITH data AS (\n" +
            "\tSELECT\n" +
            "\t\tgl.id,\n" +
            "\t\tnt.id AS nid,\n" +
            "\t\tgl.MOMJOBNUMBER AS jobNumber,\n" +
            "\t\tnt.SEQNO AS serialNo,\n" +
            "\t\tnt.drawing AS compDrawNo,\n" +
            "\t\tnt.COMPNAME AS compName,\n" +
            "\t\tgl.MOMPARTSDRAWINGNUMBER AS partDrawingNo,\n" +
            "\t\tnt.qty AS quantity,\n" +
            "\t\tnt.mrl AS material,\n" +
            "\t\tnt.SINGLEWEIGHT AS singleWeight,\n" +
            "\t\tnt.SUMWEIGHT AS totalWeight,\n" +
            "\t\tnt.SJBZ AS designRemark,\n" +
            "\t\tnt.WL AS materialType,\n" +
            "\t\tnt.BLANKSIZE AS blankSize,\n" +
            "\t\tnt.ROUTELINE AS routeLine,\n" +
            "\t\tnt.GYBZ AS processRemark,\n" +
            "\t\tnt.JLXH AS recordSerialNo\n" +
            "\tFROM\n" +
            "\t\tDGMOMPTDGMOMGLCLFSCGL gl\n" +
            "\t\tLEFT JOIN DGMOMPTDGFGMCOMPONENT nt ON nt.SSBJGUID = gl.SSBJID \n" +
            "\t\tAND ( nt.ROUTELINE NOT LIKE '%外委%' \n" +
            "\t\t      AND nt.ROUTELINE NOT LIKE '%外协%' \n" +
            "\t\t      AND nt.ROUTELINE NOT LIKE '%外购%' ) \n" +
            "\tWHERE\n" +
            "\t\tgl.HASDELETED = '0' \n" +
            "\t\tAND MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a'\n" +
            "\t\tAND HASSCROLLPLAN = '1'\n" +
            "\t\tAND gl.MOMJOBNUMBER = ? \n" +
            "\t\tAND gl.MOMPARTSDRAWINGNUMBER = ?\n";
    public static String getMomCompCompletionNextSql =
            "),\n" +
                    "-- 合并工艺代码查询，减少重复扫描\n" +
                    "processCodes AS (\n" +
                    "\tSELECT \n" +
                    "\t\t'备料' AS processType,\n" +
                    "\t\tMOMPROCESSCODE \n" +
                    "\tFROM DGMOMPTDGYJYSTANDARDPROCESS \n" +
                    "\tWHERE MOMPROCESSCODE IN (\n" +
                    "\t\tSELECT DISTINCT pr.MOMPROCESSCODE\n" +
                    "\t\tFROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl\n" +
                    "\t\tINNER JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0'\n" +
                    "\t\tINNER JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'\n" +
                    "\t\tWHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a' AND gxgl.MOMPROCESSNAME = '备料'\n" +
                    "\t)\n" +
                    "\tUNION ALL\n" +
                    "\tSELECT '机加', MOMPROCESSCODE\n" +
                    "\tFROM DGMOMPTDGYJYSTANDARDPROCESS \n" +
                    "\tWHERE MOMPROCESSCODE IN (\n" +
                    "\t\tSELECT DISTINCT pr.MOMPROCESSCODE\n" +
                    "\t\tFROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl\n" +
                    "\t\tINNER JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0'\n" +
                    "\t\tINNER JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'\n" +
                    "\t\tWHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a' AND gxgl.MOMPROCESSNAME = '机加'\n" +
                    "\t)\n" +
                    "\tUNION ALL\n" +
                    "\tSELECT '装配', MOMPROCESSCODE\n" +
                    "\tFROM DGMOMPTDGYJYSTANDARDPROCESS \n" +
                    "\tWHERE MOMPROCESSCODE IN (\n" +
                    "\t\tSELECT DISTINCT pr.MOMPROCESSCODE\n" +
                    "\t\tFROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl\n" +
                    "\t\tINNER JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0'\n" +
                    "\t\tINNER JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'\n" +
                    "\t\tWHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a' AND gxgl.MOMPROCESSNAME = '装配'\n" +
                    "\t)\n" +
                    "),\n" +
                    "-- 使用聚合方式一次性获取所有工艺数据\n" +
                    "dispatchData AS (\n" +
                    "\tSELECT\n" +
                    "\t\td.id,\n" +
                    "\t\td.nid,\n" +
                    "\t\td.material,\n" +
                    "\t\td.recordSerialNo,\n" +
                    "\t\td.serialNo,\n" +
                    "\t\td.compDrawNo,\n" +
                    "\t\td.compName,\n" +
                    "\t\td.partDrawingNo,\n" +
                    "\t\td.quantity,\n" +
                    "\t\tMAX(CASE WHEN pc.processType = '备料' AND d.material != '装配件' THEN dis.TEAMPLANFINISHQTY END) AS blTeamPlanFinishQty,\n" +
                    "\t\tMAX(CASE WHEN pc.processType = '备料' AND d.material != '装配件' THEN dis.FINISHEDNUM END) AS blFinishedNum,\n" +
                    "\t\tMAX(CASE WHEN pc.processType = '机加' THEN dis.TEAMPLANFINISHQTY END) AS jjTeamPlanFinishQty,\n" +
                    "\t\tMAX(CASE WHEN pc.processType = '机加' THEN dis.FINISHEDNUM END) AS jjFinishedNum,\n" +
                    "\t\tMAX(CASE WHEN pc.processType = '装配' THEN dis.TEAMPLANFINISHQTY END) AS zpTeamPlanFinishQty,\n" +
                    "\t\tMAX(CASE WHEN pc.processType = '装配' THEN dis.FINISHEDNUM END) AS zpFinishedNum\n" +
                    "\tFROM\n" +
                    "\t\tdata d\n" +
                    "\t\tINNER JOIN DGMOMPTCOMPONENTORDER er ON d.id = er.PARTORDERPLANID AND d.nid = er.COMPONENTGID\n" +
                    "\t\tINNER JOIN DGMOMPTCOMPONENTBATCHORDER bat ON er.id = bat.COMPONENTORDERID\n" +
                    "\t\tINNER JOIN DGMOMPTDISPATCHORDER dis ON bat.id = dis.BATCHCOMPONENTORDERID\n" +
                    "\t\tINNER JOIN processCodes pc ON dis.processno = pc.MOMPROCESSCODE\n" +
                    "\tGROUP BY\n" +
                    "\t\td.id,\n" +
                    "\t\td.nid,\n" +
                    "\t\td.material,\n" +
                    "\t\td.recordSerialNo,\n" +
                    "\t\td.serialNo,\n" +
                    "\t\td.compDrawNo,\n" +
                    "\t\td.compName,\n" +
                    "\t\td.partDrawingNo,\n" +
                    "\t\td.quantity\n" +
                    ")\n" +
                    "SELECT\n" +
                    "\trecordSerialNo,\n" +
                    "\tserialNo,\n" +
                    "\tcompDrawNo,\n" +
                    "\tcompName,\n" +
                    "\tquantity,\n" +
                    "\tblTeamPlanFinishQty AS blPlanQty,\n" +
                    "\tblFinishedNum AS blReportQty,\n" +
                    "\tjjTeamPlanFinishQty AS machiningPlanQty,\n" +
                    "\tjjFinishedNum AS machiningReportQty,\n" +
                    "\tzpTeamPlanFinishQty AS assemblyPlanQty,\n" +
                    "\tzpFinishedNum AS assemblyReportQty\n" +
                    "FROM dispatchData\n" +
                    "WHERE recordSerialNo IS NOT NULL\n" +
                    "ORDER BY TO_NUMBER(recordSerialNo)";


    public static final String updateAssemblyTransferSql = "UPDATE DGMOMPTCOMPONENTORDER SET ASSEMBLYTRANSFER = ?, TRANSFERTIME = ?, MOMCREATEEDIT_LASTCHANGEDBY = ?, MOMCREATEEDIT_LASTCHANGEDON = CURRENT_TIMESTAMP WHERE ID = ? AND HASDELETED = '0'";

    public static final String updateIsShippedSql = "UPDATE DGMOMPTCOMPONENTORDER SET ISSHIPPED = ?, SHIPPEDTIME=?, MOMCREATEEDIT_LASTCHANGEDBY = ?, MOMCREATEEDIT_LASTCHANGEDON = CURRENT_TIMESTAMP WHERE ID = ? AND HASDELETED = '0'";

    public static final String queryCompRatioSql = "SELECT " +
            "  nvl(ROUND(NULLIF(sum(SINGLEMANHOUR * LEAST(FINISHEDNUM, QTY)), 0) / NULLIF(sum(SINGLEMANHOUR * QTY), 0), " +
            "    2 " +
            "  ),0) AS ratio " +
            "FROM " +
            "  DGMOMPTDISPATCHORDER dis " +
            "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON gl.id=dis.PARTORDERPLANID " +
            "WHERE " +
            "  dis.JOBNUMBER = ? " +
            "  AND dis.HASDELETED = '0' " +
            "  AND dis.TEAMPLANFINISHQTY > 0" +
            "  AND dis.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' " +
            "  AND gl.MOMPROJECTPLAN LIKE ? || '%' ";

    public static String getKeroseneInspectionRateSql(String date) {
        StringBuilder sql = new StringBuilder();
        sql.append("SELECT ");
        sql.append("  TO_CHAR(b.CREATEDTIME, 'yyyy-mm') AS aproval_date, ");
        sql.append("  ROUND(SUM(CASE WHEN b.MESSAGE = '同意' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS aproval_rate ");
        sql.append("FROM ");
        sql.append("  DGMOMPTWeldQcReport a ");
        sql.append("  INNER JOIN GSPWFCOMMENT b ON a.id = b.bizInstId ");
        sql.append("WHERE ");
        sql.append("  A.FORMTEMPLATENAME = '煤油渗漏检查记录' ");
        sql.append("  AND b.activityName = '审批' ");

        if (date.matches("\\d{4}-\\d{2}")) {
            sql.append("  AND b.CREATEDTIME >= TO_DATE(? || '-01', 'yyyy-mm-dd') ");
            sql.append("  AND b.CREATEDTIME < ADD_MONTHS(TO_DATE(? || '-01', 'yyyy-mm-dd'), 1) ");
        } else if (date.matches("\\d{4}")) {
            sql.append("  AND TO_CHAR(b.CREATEDTIME, 'yyyy') = ? ");
        }

        sql.append("GROUP BY ");
        sql.append("  TO_CHAR(b.CREATEDTIME, 'yyyy-mm') ");
        sql.append("ORDER BY ");
        sql.append("  aproval_date");

        log.info("煤油渗漏检查合格率查询SQL:{}", sql);
        return sql.toString();
    }
}
