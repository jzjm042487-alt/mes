package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.entity.query.MaterialQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljckglslcrk.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/15$
 * @see
 */
@Slf4j
public class MaterialManagementSql {
    public final static String queryTransferCardSql = "SELECT " +
            "  CRAFTFILENUMBER " +
            "FROM " +
            "  DGMOMPTCOMPONENTBATCHORDER " +
            "WHERE " +
            "  id = (SELECT BATCHCOMPONENTORDERID FROM DGMOMPTDISPATCHORDER WHERE id = ?) ";
    public final static String queryInspectionCodeSql = "SELECT DISTINCT " +
            "  kc.MOMINSPECTIONCODE mom_Inspection_Code " +
            "FROM " +
            "  DGMOMPTDGMOMGLLJJCKGLKCMX kc " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH wh ON kc.MOMMATERIALID = wh.ID " +
            "WHERE " +
            "  kc.MOMDATASTATE = '0' " +
            "  AND wh.MOMDATASTATE = '0' " +
            "  AND wh.MOMMARK = ? " +
            "  AND wh.MOMSPECIFICATIONS = ?";
    public final static String queryWeldingMaterialByWpsSql = "SELECT DISTINCT " +
            "  FLUXESFILLERMETALTYPE fluxes_filler_metal_type, " +
            "  WELDINGFILLERMETALTYPE welding_filler_metal_type " +
            "FROM " +
            "  DGMOMPTDGMOMGLLXWPS wp " +
            "  LEFT JOIN DGMOMPTDGMOMGLLXWPSMX mx ON wp.id = mx.PARENTID " +
            "  WHERE " +
            "  wp.MOMDATASTATE='0' " +
            "  AND mx.MOMDATASTATE='0' " +
            "  AND FLUXESFILLERMETALTYPE IS NOT NULL " +
            "  AND WELDINGFILLERMETALTYPE IS NOT NULL " +
            "  AND FLUXESFILLERMETALTYPE !='/' " +
            "  AND WELDINGFILLERMETALTYPE !='/' " +
            "  AND wp.WPSNUMBER= ?";


    public static String queryMaterialApprovalDataApp(QueryVo queryVo) {
        StringBuilder sql = new StringBuilder(queryMaterialApprovalData);
        if (StringUtil.isNotEmpty(queryVo.getMomJobNumber())) {
            sql.append(" and rk.MOMJOBNUMBER like '%" + queryVo.getMomJobNumber() + "%'");
        }
        if (StringUtil.isNotEmpty(queryVo.getMomComponentDrawing())) {
            sql.append(" and rk.MOMCOMPONENTDRAWING like '%" + queryVo.getMomComponentDrawing() + "%'");
        }
        if (StringUtil.isNotEmpty(queryVo.getMomDocumentStatus()) && !queryVo.getMomDocumentStatus().equals("9") && !queryVo.getMomDocumentStatus().equals("8")) {
            sql.append(" and rk.MOMDOCUMENTSTATUS ='" + queryVo.getMomDocumentStatus() + "'");
        }
        if (StringUtil.isNotEmpty(queryVo.getMomnumber())) {
            sql.append(" and rk.MOMNUMBER like '%" + queryVo.getMomnumber() + "%'");
        }
        if (queryVo.getMomDocumentTime() != null) {
            if (queryVo.getMomDocumentTime().length == 2)
                sql.append(" and rk.MomDocumentTime >=to_TIMESTAMP('" + queryVo.getMomDocumentTime()[0] + " 00:00:00" + "','yyyy-mm-dd HH24:MI:SS.FF') and MomDocumentTime <to_TIMESTAMP('" + queryVo.getMomDocumentTime()[1] + " 23:59:59" + "','yyyy-mm-dd HH24:MI:SS.FF')");
//                else if (queryVo.getMomDocumentTime().length == 1 || (queryVo.getMomDocumentTime().length == 2 && queryVo.getMomDocumentTime()[0].equals(queryVo.getMomDocumentTime()[1]))) {
//                    sql.append(" and instr(to_char( rk.MOMDOCUMENTTIME, 'yyyy-mm-dd' ),'"+queryVo.getMomDocumentTime()[0]+"') >0");
//                }
        }
        if (StringUtil.isNotEmpty(queryVo.getMomDocumentType())) {
            sql.append(" and rk.MomDocumentType = '" + queryVo.getMomDocumentType() + "'");
        }

        if (StringUtil.isNotEmpty(queryVo.getMomAssignmentGroup())) {
            if (StringUtil.isEmpty(queryVo.getIsTeamLeader()))
                sql.append(" and rk.MomAssignmentGroup = '" + queryVo.getMomAssignmentGroup() + "'");


        } else {
            if (StringUtil.isEmpty(queryVo.getIsTeamLeader()))
                sql.append(" AND rk.MomAssignmentGroup in  (SELECT MOMTEAMNAME  FROM DGMOMPTDGMOMGLHQYBZGL bz " +
                        "LEFT JOIN DGMOMPTABOUTUSERS ab on bz.id = ab.PARENTID WHERE MOMEMPLOYEEID='" + new UserData().getUserIDData() + "')");
        }

        if (StringUtil.isNotEmpty(queryVo.getIsTeamLeader())) {
            sql.append("AND rk.momapplicantid in ( SELECT" +
                    "  ab.MOMEMPLOYEEID" +
                    " FROM" +
                    "  DGMOMPTDGMOMGLHQYBZGL bz" +
                    "  LEFT JOIN DGMOMPTABOUTUSERS ab ON bz.id = ab.PARENTID" +
                    " WHERE" +
                    "  bz.MOMASSOCIATEDFACTORY IN (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")" +
                    "  AND bz.MOMDATASTATE = '0'" +
                    "  AND ab.MOMDATASTATE = '0' ");
            if (queryVo.getIsTeamLeader().equals("0")) {
                sql.append("  AND (ab.MOMISTEAMLEADER = '0'" +
                        "  OR ab.MOMISTEAMLEADER IS NULL) )");
            } else if (queryVo.getIsTeamLeader().equals("1")) {
                sql.append("  AND ab.MOMISTEAMLEADER = '1' ) ");
            }
        }
//        if (StringUtil.isNotEmpty(queryVo.getMomApplicant())) {
//            sql.append(" and rk.momapplicant = '" + queryVo.getMomApplicant() + "'");
//        }
        log.info("==========>sql:{}", sql.toString());
        return sql.toString();
    }

    public static final String queryMaterialApprovalData = "SELECT DISTINCT " +
            "   rk.id, " +
            "   rk.MOMNUMBER, " +
            "   to_char(rk.MOMDOCUMENTTIME, 'yyyy-mm-dd' ) MOMDOCUMENTTIME, " +
            "   rk.MOMJOBNUMBER, " +
            "   rk.MOMCOMPONENTDRAWING, " +
            "   rk.MOMDOCUMENTSTATUS, " +
            "   rk.MOMHANDLEDBY, " +
            "   rk.MOMAPPLICANT, " +
            "   rk.MOMASSIGNMENTGROUP," +
            "   rk.MOMWAREHOUSENAME," +
            "   rk.momprocessnumber," +
            "   rk.momweldedparts," +
            "   rk.momsteelsealnumber," +
            "   mx.momspecifications," +
            "   mx.momweldingmaterialgrade," +
            "   rk.momWps,rk.momProcessNo,rk.momProcessContent,rk.momweldedparts,rk.momTransferCardNumber  " +
            "  FROM " +
            "   DGMOMPTDGMOMGLLJJCKGLSLCRK rk " +
            "   LEFT JOIN (" +
            " SELECT " +
            " sum( kmx.momquantity ) momquantity, " +
            " sum( to_number( nvl( kmx.momby10, 0 ) ) ) momby10, " +
            " kmx.ParentID, " +
            " REGEXP_REPLACE( LISTAGG ( TO_CHAR( wh.MOMSPECIFICATIONS ), ',' ) WITHIN GROUP ( ORDER BY PARENTID ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) momspecifications, " +
            " REGEXP_REPLACE( LISTAGG ( TO_CHAR( wh.MomMark ), ',' ) WITHIN GROUP ( ORDER BY PARENTID ), '([^,]+)(,\\1)*(,|$)', '\\1\\3' ) momweldingmaterialgrade  " +
            "FROM " +
            " DGMOMPTLJSLCRKMX kmx " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH wh ON wh.id = kmx.MOMMATERIALID  " +
            " AND wh.MOMDATASTATE = 0  " +
            "WHERE " +
            " kmx.MOMDATASTATE = '0'  " +
            "GROUP BY " +
            " kmx.PARENTID" +
            ") mx ON mx.PARENTID=rk.id  " +
            " LEFT JOIN DGMOMPTDGMOMGLLXRYFZXX xx on instr(xx.MOMWAREHOUSEID,rk.MOMWAREHOUSE)>0 " +
            "where rk.momdatastate='0' " +
            "  AND mx.momquantity > mx.momby10" +
            " AND rk.momapplicant !=? ";

    public static final String updateMaterialApprovalStatus = "update DGMOMPTDGMOMGLLJJCKGLSLCRK set MomDocumentStatus='3',MomReviewer=? where id in (#{id}) ";

    public static final String queryPersonSql = "SELECT " +
            "  gspuser.CODE, " +
            "  ex.MOBILEPHONE  " +
            "FROM " +
            " DGMOMPTABOUTUSERS ab " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.id = ab.PARENTID " +
            " LEFT JOIN GSPUSER gspuser ON gspuser.id = ab.MOMEMPLOYEEID " +
            " LEFT JOIN GSPUSEREXTEND ex ON ex.userid = gspuser.id " +
            " LEFT JOIN ( " +
            "   SELECT PARENTID, NVL(MOMISTEAMLEADER, '0') AS MOMISTEAMLEADER, MOMISFORMAN  " +
            "   FROM DGMOMPTABOUTUSERS  " +
            "   WHERE MOMEMPLOYEEID = ? AND MOMDATASTATE = '0' " +
            " ) ab1 ON ab1.PARENTID = ab.PARENTID " +
            "WHERE " +
            "  ab.MOMDATASTATE = '0' " +
            "  AND ( " +
            "    (ab1.MOMISTEAMLEADER = '1' AND ab.MOMISFORMAN = '1') " +
            "    OR  " +
            "    (ab1.MOMISTEAMLEADER = '0' AND ab.MOMISTEAMLEADER = '1' AND ab.MOMISFORMAN = '0') " +
            "  )";

    public static final String getTeam104MembersSql = "SELECT DISTINCT " +
            "  bz.MOMTEAMNAME AS team_name, " +
            "  auser.MOMEMPLOYEEID AS user_id, " +
            "  us.NAME_CHS AS user_name  " +
            "FROM " +
            "  DGMOMPTDGMOMGLHQYBZGL bz " +
            "  LEFT JOIN DGMOMPTABOUTUSERS auser ON auser.PARENTID = bz.id  " +
            "    AND auser.MOMDATASTATE = '0' " +
            "  LEFT JOIN GSPUSER us ON auser.MOMEMPLOYEEID = us.id " +
            "WHERE " +
            "  bz.MOMDATASTATE = '0'  " +
            "  AND (bz.MOMTEAMNAME LIKE '%自动焊%'  " +
            "       OR bz.MOMTEAMNAME LIKE '%手工焊%'  " +
            "       OR bz.MOMTEAMNAME LIKE '%外包%') " +
            "ORDER BY " +
            "  bz.MOMTEAMNAME";
    public static final String queryDataByApplyIdSql = "SELECT " +
//            "  dis.id, " +
            "  dis.JOBNUMBER job_number, " +
            "  dis.PARTSDRAWINGNUMBER part_draw_no, " +
            "  dis.COMPONENTDRAWINGNUMBER comp_draw_no, " +
            "  dis.PROCESSNO process_no," +
            "  dis.PROCESSSERIALNUMBER process_serial_number, " +
            "  dis.PROCESSNAME process_name, " +
            "  dis.PROCESSCONTENT process_content," +
            "  dis.QCPOINTTYPE qc_point_type, " +
            "  dis.MOMZCWJANDHC mom_zcwj_and_hc " +
            "FROM " +
            "  DGMOMPTDGMOMGLLJJCKGLSLCRK sl " +
            "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = sl.MOMBY1 " +
            "WHERE " +
            "  sl.MOMBY1 IS NOT NULL " +
            "  AND sl.id =?";
    public static final String queryCompDrawNoSql = "SELECT " +
            "  COMPONENTDRAWINGNUMBER comp_draw_no " +
            "FROM " +
            "  DGMOMPTCOMPONENTORDER " +
            "WHERE " +
            "  JOBNUMBER =? " +
            "  AND PARTSDRAWINGNUMBER =? " +
            "  AND HASDELETED = '0' ";

    public static String getQueryCompDrawNoData() {
        StringBuilder sql = new StringBuilder(queryCompDrawNoSql);
        sql.append(" AND MOMWORKSHOPLD IN (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        log.info("根据工号、部件图号查询零件图号数据sql:{}", sql);
        return sql.toString();
    }


    public static final String queryWpsNumberSql = "SELECT DISTINCT " +
            "  dhf.WPSNUMBER wps_number " +
            "FROM " +
            "  DGMOMPTDGFGMPROCESSCARD card " +
            "  LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON (gykmx.PARENTID = card.WJMC AND card.gxbm = gykmx.PROCESSNUMBER) " +
            "  LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX GXLXMX ON GXLXMX.MOMPROCEDURELD = CARD.ID " +
            "  LEFT JOIN DGMOMPTDGFGMCOMPONENT LJQD ON GXLXMX.MOMCOMPONENTGID = LJQD.ID " +
            "  LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.PROCESSID = gykmx.PROCESSID " +
            "  LEFT JOIN DGMOMPTSYNCWELDINGDETAIL dhfmx ON dhfmx.weldSeamID = DHF.HFID " +
            "  LEFT JOIN DGMOMPTSYNCWELDINGMRLRATE hfhc ON hfhc.theidofthesubtable = dhfmx.id " +
            "WHERE " +
            "  card.SSBJGUID = ?" +
            "  AND card.gxbm = ?" +
            "  AND hfhc.HJFF IS NOT NULL";


    // ... existing code ...
    public static String queryMaterialInfoByMomDispatchOrderIdSql(List< String> combinedMaterialIds){
        StringBuilder sqlBuilder = new StringBuilder(
                "WITH combinedMaterials AS (");
        for (int i = 0; i < combinedMaterialIds.size(); i++) {
            if (i > 0) sqlBuilder.append(", ");
            sqlBuilder.append("?");
        }
        sqlBuilder.append(") ");
        sqlBuilder.append("SELECT DISTINCT");
        sqlBuilder.append("  jc.id,");
        sqlBuilder.append("  jc.MOMMARK momweldingmaterialgrade,jc.MOMMATERIALNAME,");
        sqlBuilder.append("  jc.MOMSPECIFICATIONS,");
        sqlBuilder.append("  jc.MOMUNIT momunit,");
        sqlBuilder.append("  SUM(kc.MomPhysicallnventory) momavailablestock,");
        sqlBuilder.append("  jc.MomDistributionQtyMax,");
        sqlBuilder.append("  kc.momisspecialuse momIsSpecialUse,");
        sqlBuilder.append("  CASE");
        sqlBuilder.append("    WHEN EXISTS (");
        sqlBuilder.append("      SELECT 1");
        sqlBuilder.append("      FROM DGMOMPTDGMOMGLHCDYMX mx");
        sqlBuilder.append("      INNER JOIN DGMOMPTDGMOMGLHCDY dy ON dy.id = mx.PARENTID");
        sqlBuilder.append("      WHERE mx.MOMSUBSTITUTEMATERIALLD = jc.id");
        sqlBuilder.append("        AND dy.MOMSUBSTITUTETYPE = '2'");
        sqlBuilder.append("    ) THEN '1'");
        sqlBuilder.append("    ELSE '0'");
        sqlBuilder.append("  END AS SUBSTITUTEStatus");
        sqlBuilder.append(" FROM");
        sqlBuilder.append("  DGMOMPTDGMOMGLLJJCKGLJCSJWH jc");
        sqlBuilder.append("  INNER JOIN DGMOMPTDGMOMGLLJJCKGLKCMX kc ON kc.MOMMATERIALID = jc.id");
        sqlBuilder.append("  AND kc.MOMDATASTATE = '0'");
        sqlBuilder.append("  AND kc.MomIsGrant = '1'");
        sqlBuilder.append("  AND kc.MomWarehouseId = ?");
        sqlBuilder.append("  AND jc.MOMDATASTATE = '0'");
        sqlBuilder.append("  AND jc.id IN (SELECT * FROM combinedMaterials)");
        sqlBuilder.append(" GROUP BY");
        sqlBuilder.append("  jc.id, jc.MOMMARK, jc.MOMMATERIALNAME, jc.MOMSPECIFICATIONS,");
        sqlBuilder.append("  jc.MOMUNIT, jc.MomDistributionQtyMax, kc.momisspecialuse");
        log.info(">>>>>>>>>>>>>>>>>>>>>>执行组合焊材查询SQL: {}, 参数数量: {}", sqlBuilder, combinedMaterialIds.size() + 1);
        return sqlBuilder.toString();

    }
    public static String queryMaterialInfo(MaterialQuery query) {
        StringBuilder sql = new StringBuilder();

        sql.append("WITH basedata AS (");
        sql.append("  SELECT DISTINCT");
        sql.append("    card.gxbm,");
        sql.append("    dhf.WPSNUMBER,");
        sql.append("    hfhc.weldname,");
        sql.append("    hfhc.weldspecifications");
        sql.append("  FROM");
        sql.append("    DGMOMPTDGFGMPROCESSCARD card");
        sql.append("    LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON (gykmx.PARENTID = card.WJMC AND card.gxbm = gykmx.PROCESSNUMBER)");
        sql.append("    LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX GXLXMX ON GXLXMX.MOMPROCEDURELD = CARD.ID");
        sql.append("    LEFT JOIN DGMOMPTDGFGMCOMPONENT LJQD ON GXLXMX.MOMCOMPONENTGID = LJQD.ID");
        sql.append("    LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.PROCESSID = gykmx.PROCESSID");
        sql.append("    LEFT JOIN DGMOMPTSYNCWELDINGDETAIL dhfmx ON dhfmx.weldSeamID = DHF.HFID");
        sql.append("    LEFT JOIN DGMOMPTSYNCWELDINGMRLRATE hfhc ON hfhc.theidofthesubtable = dhfmx.id");
        sql.append("  WHERE 1=1");

        if (StringUtil.isNotEmpty(query.getSsbjguid())) {
            sql.append("    AND card.SSBJGUID = '").append(query.getSsbjguid()).append("'");
        }
        if (StringUtil.isNotEmpty(query.getGxbm())) {
            sql.append("    AND card.gxbm = '").append(query.getGxbm()).append("'");
        }
        if (StringUtil.isNotEmpty(query.getWpsNumber())) {
            sql.append("    AND dhf.WPSNUMBER = '").append(query.getWpsNumber()).append("'");
        }
        if (StringUtil.isNotEmpty(query.getCompDrawNo())) {
            sql.append("    AND LJQD.DRAWING = '").append(query.getCompDrawNo()).append("'");
        }

        sql.append("    AND hfhc.HJFF IS NOT NULL");
        sql.append("),");
        sql.append(" materialData AS ( SELECT");
        sql.append("  jc.id,");
        sql.append("  jc.MOMMARK momweldingmaterialgrade,jc.MOMMATERIALNAME,");
        sql.append("  jc.MOMSPECIFICATIONS,");
//        sql.append("  ck.MOMWAREHOUSENAME momWareHouseName,");
//        sql.append("  kc.MomWarehouseId momWarehouseId,");
        sql.append("  jc.MOMUNIT momunit,");
        sql.append("  sum(kc.MomPhysicallnventory) momavailablestock,");
        sql.append("  jc.MomDistributionQtyMax,");
        sql.append("  kc.momisspecialuse momIsSpecialUse");
        sql.append(" FROM");
        sql.append("  basedata bs ");
        sql.append("  INNER JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH jc ON jc.MOMMARK = bs.weldname");
        sql.append("  INNER JOIN DGMOMPTDGMOMGLLJJCKGLKCMX kc on kc.MOMMATERIALID=jc.id");
//        sql.append("  INNER JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck on ck.id=kc.MomWarehouseId");
        sql.append("  AND REGEXP_REPLACE(jc.MOMSPECIFICATIONS, '[Φφ]', '') = REGEXP_REPLACE(bs.weldspecifications, '[Φφ]', '')");
        sql.append("  AND jc.momdatastate='0'");
        sql.append("  AND kc.MOMDATASTATE='0'");
        if(StringUtil.isNotEmpty(query.getMomWarehouseId()))
            sql.append("  AND kc.MomWarehouseId='").append(query.getMomWarehouseId()).append("'");
//        sql.append("  AND ck.MOMAFFILIATEDFACTORY IN (").append(LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId()).append(")");
//        if ("49d8b6d4-21e8-4110-988a-d5e4a694296d".equals(query.getMomWarehouseId()) || (StringUtils.isNotEmpty(query.getMomWarehouseId()) && query.getMomWareHouseName().startsWith("201"))) {
//            if (StringUtil.isNotEmpty(query.getMomJobNumber())) {
//                materialDataSql.append(" and ( (mx.momjobnumber like '%" + query.getMomJobNumber() + "%'  and mx.momisspecialuse='1') or (mx.momisspecialuse ='0' or mx.momisspecialuse is null)) ");
//                alternativeSql.append(" and ( (momjobnumber like '%" + query.getMomJobNumber() + "%'  and momisspecialuse='1') or (momisspecialuse ='0' or momisspecialuse is null)) ");
//            }
//        } else if (StringUtil.isNotEmpty(query.getMomJobNumber()) && StringUtil.isNotEmpty(vo.getMomComponentDrawing())) {
//            materialDataSql.append(" and ( (mx.momjobnumber='" + vo.getMomJobNumber() + "' and mx.mompartno='" + vo.getMomComponentDrawing() + "' and mx.momisspecialuse='1') or (mx.momisspecialuse ='0' or mx.momisspecialuse is null)) ");
//            alternativeSql.append(" and ( (momjobnumber='" + vo.getMomJobNumber() + "' and mompartno='" + vo.getMomComponentDrawing() + "' and momisspecialuse='1') or (momisspecialuse ='0' or momisspecialuse is null)) ");
//        }
        sql.append("  AND kc.MomIsGrant='1'");
        sql.append(" GROUP BY");
        sql.append("  jc.id,jc.MOMMARK,jc.MOMMATERIALNAME,jc.MOMSPECIFICATIONS,jc.MOMUNIT,jc.MomDistributionQtyMax,kc.momisspecialuse )");
        sql.append(" SELECT");
        sql.append("  ma.*,");
        sql.append("  CASE  " +
                "    WHEN EXISTS ( " +
                "      SELECT 1  " +
                "      FROM DGMOMPTDGMOMGLHCDYMX mx  " +
                "      INNER JOIN DGMOMPTDGMOMGLHCDY dy ON dy.id = mx.PARENTID  " +
                "      WHERE mx.MOMSUBSTITUTEMATERIALLD = ma.id  " +
                "        AND dy.MOMSUBSTITUTETYPE = '2' " +
                "    ) THEN '1'  " +
                "    ELSE '0'  " +
                "  END AS SUBSTITUTEStatus ");
        sql.append(" FROM " +
                "  materialData ma");
        log.info("==========>queryMaterialInfo sql:{}", sql.toString());
        return sql.toString();
    }

    public static final String queryAlternativeMaterialSql = "SELECT " +
            " jc.id, " +
            " gl.MOMJOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER mompartdrawingno, " +
            " jc.MOMMATERIALNAME mommaterialname,  " +
            " jc.MOMMARK momweldingmaterialgrade, " +
            " jc.MOMSPECIFICATIONS momspecifications, " +
            " dy.MOMSUBSTITUTETYPE, " +
            " qty momavailablestock," +
            " jc.MomDistributionQtyMax," +
            " z.momisspecialuse " +
            "FROM " +
            " DGMOMPTDGMOMGLHCDYMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH jc ON jc.id = MX.MOMSUBSTITUTEMATERIALLD  " +
            " AND jc.MOMDATASTATE = '0'  " +
            " LEFT JOIN ( " +
            " SELECT " +
            " sum( MomPhysicallnventory ) qty, " +
            " MOMMATERIALID, " +
            " MOMDATASTATE," +
            " MomIsGrant," +
            " momisspecialuse   " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJCKGLKCMX  " +
            " WHERE " +
            " MOMDATASTATE = '0'  " +
            " AND MOMWAREHOUSEID = ?  " +
            " AND MOMDATASTATE = '0'  " +
            " GROUP BY " +
            " MOMMATERIALID, " +
            " MOMDATASTATE," +
            " MomIsGrant," +
            " momisspecialuse  " +
            " ) z ON z.MOMDATASTATE = '0'  " +
            " AND mx.MOMSUBSTITUTEMATERIALLD = z.MOMMATERIALID  " +
            " LEFT JOIN DGMOMPTDGMOMGLHCDY DY ON dy.id=mx.PARENTID " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON dy.MOMPARTPLANLD = gl.id  " +
            "WHERE " +
            " parentid in ( SELECT PARENTID FROM DGMOMPTDGMOMGLHCDYMX WHERE MOMSUBSTITUTEMATERIALLD = ? )  " +
            " AND mx.MOMSUBSTITUTEMATERIALLD != ?" +
            " AND MomIsGrant='1' " +
            " AND qty>0";

    public static final String queryOutQtySql = "SELECT " +
            " sum(mx.MOMQUANTITY)  " +
            "FROM " +
            " DGMOMPTLJSLCRKMX mx, " +
            " DGMOMPTDGMOMGLLJJCKGLSLCRK rk  " +
            "WHERE " +
            " rk.MOMDATASTATE = '0'  " +
            " AND mx.MOMDATASTATE = '0'  " +
            " AND mx.ParentID = rk.id  " +
            " AND rk.MomDocumentStatus = '3'  " +
            " AND rk.MomDocumentType = '1'  " +
            " AND mx.MomRedRush = '0'  " +
            " AND mx.MomMaterialId =?  " +
            " AND rk.MomWarehouse =? " +
            " AND mx.momisspecialuse=?";

    public static final String queryCurrentUserWarehouseSql="select MOMWAREHOUSEID mom_ware_house,MOMWAREHOUSENAME mom_ware_house_name from DGMOMPTDGMOMGLLXRYFZXX where id=?";
    public static final String saveCombinedWeldingDataSql="INSERT INTO DGMOMPTDGMOMGLLJZHHCJL (" +
            " ID, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDBYID," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMDATASTATE," +
            " MOMDISPATCHORDERID," +
            " MOMMATERIALID, " +
            " MOMWPSNUMBER," +
            " VERSION" +
            ") VALUES (?, ?, ?, ?, '0', ?, ?, ?, ?)";

    public static final String queryCombinedWeldingMaterialIdsSql = "SELECT DISTINCT " +
            "  MOMMATERIALID " +
            "FROM " +
            "  DGMOMPTDGMOMGLLJZHHCJL " +
            "WHERE " +
            "  MOMDATASTATE = '0' " +
            "  AND MOMDISPATCHORDERID = ? and MOMWPSNUMBER= ?";

    public static final String queryCombinedDataSql = "    SELECT DISTINCT  " +
            "                      jc.id, " +
            "                      dy.id DID," +
            "                      jc.MOMMARK momweldingmaterialgrade,  " +
            "                      jc.MOMSPECIFICATIONS,  " +
            "                      jc.MOMUNIT momunit,  " +
            "                      SUM(kc.MomPhysicallnventory) momavailablestock,  " +
            "                      jc.MomDistributionQtyMax,  " +
            "                      kc.momisspecialuse momIsSpecialUse,  " +
            "                      '1' AS substituteStatus  " +
            "                    FROM  " +
            "                      DGMOMPTDGMOMGLLJJCKGLJCSJWH jc  " +
            "                      INNER JOIN DGMOMPTDGMOMGLLJJCKGLKCMX kc ON kc.MOMMATERIALID = jc.id  " +
            "                      AND kc.MOMDATASTATE = '0'  " +
            "                      AND kc.MomIsGrant = '1'  " +
            "                      AND kc.MomWarehouseId = ?  " +
            "                      INNER JOIN DGMOMPTDGMOMGLHCDYMX dy_mx ON dy_mx.MOMSUBSTITUTEMATERIALLD = jc.id  " +
            "                      INNER JOIN DGMOMPTDGMOMGLHCDY dy ON dy.id = dy_mx.PARENTID  " +
            "                      AND dy.MOMSUBSTITUTETYPE = '2'  " +
            "                      AND jc.MOMDATASTATE = '0'  " +
            "                    GROUP BY  " +
            "                      jc.id, jc.MOMMARK, jc.MOMMATERIALNAME, jc.MOMSPECIFICATIONS,  " +
            "                      jc.MOMUNIT, jc.MomDistributionQtyMax, kc.momisspecialuse,dy.id" +
            "                    ORDER BY DID";
}
