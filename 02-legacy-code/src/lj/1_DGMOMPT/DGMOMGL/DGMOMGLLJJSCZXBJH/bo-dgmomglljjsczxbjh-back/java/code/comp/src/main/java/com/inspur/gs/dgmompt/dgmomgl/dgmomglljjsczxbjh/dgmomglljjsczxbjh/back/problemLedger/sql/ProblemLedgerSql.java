package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.problemLedger.entity.dto.ProblemLedgerDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

/**
 * 问题台账 SQL
 */
public class ProblemLedgerSql {

    /** 待处理 */
    public static final String STATUS_PENDING = "0";
    /** 已处理 */
    public static final String STATUS_PROCESSED = "1";

    public static final String queryDataSql = "SELECT " +
            " ID id, " +
            " MOMCATEGORY momCategory, " +
            " MOMCLOSEPERSONID momClosePersonId, " +
            " MOMCLOSEPERSONNAME momClosePersonName, " +
            " MOMCLOSEREASON momCloseReason, " +
            " MOMCLOSETEAMID momCloseTeamId, " +
            " MOMCLOSETEAMNAME momCloseTeamName, " +
            " to_char(MOMCLOSETIME,'YYYY-MM-DD HH24:MI:SS.FF') momCloseTime, " +
            " MOMCREATEEDIT_CREATEDBY momCreateEditCreatedBy, " +
            " MOMCREATEEDIT_CREATEDBYID momCreateEditCreatedById, " +
            " to_char(MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') momCreateEditCreatedOn, " +
            " MOMCREATEEDIT_LASTCHANGEDBY momCreateEditLastChangedBy, " +
            " MOMCREATEEDIT_LASTCHANGEDBYID momCreateEditLastChangedById, " +
            " to_char(MOMCREATEEDIT_LASTCHANGEDON,'YYYY-MM-DD HH24:MI:SS.FF') momCreateEditLastChangedOn, " +
            " MOMDATASTATE momDataState, " +
            " MOMDESCRIPTION momDescription, " +
            " MOMLSABANDON momLsAbandon, " +
            " to_char(MOMQUESTIONTIME,'YYYY-MM-DD HH24:MI:SS.FF') momQuestionTime, " +
            " MOMSTATUS momStatus, " +
            " MOMTEAMID momTeamId, " +
            " MOMTEAMNAME momTeamName, " +
            " to_char(VERSION,'YYYY-MM-DD HH24:MI:SS.FF') version, " +
            " WORKSHOPLD workShopLd " +
            " FROM DGMOMPTDGMOMGLLJWTTZ " +
            " WHERE MOMDATASTATE = '0' ";

    public static final String queryDataByIdSql = queryDataSql + " AND ID = ? ";

    public static final String queryAttachmentSql = "SELECT " +
            " ID id, MOMATTACHMENTID momAttachmentId, MOMDATASTATE momDataState, PARENTID parentId " +
            " FROM DGMOMPTDGMOMGLLJWTTZMX WHERE MOMDATASTATE = '0' AND PARENTID = ? ";

    public static final String insertMainSql = "INSERT INTO DGMOMPTDGMOMGLLJWTTZ (" +
            " ID, MOMCATEGORY, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDBYID, MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDBYID, MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, MOMDESCRIPTION, MOMLSABANDON, MOMQUESTIONTIME, MOMSTATUS, " +
            " MOMTEAMID, MOMTEAMNAME, VERSION, WORKSHOPLD) " +
            " VALUES (?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " '0', ?, '0', TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?) ";

    public static final String insertDetailSql = "INSERT INTO DGMOMPTDGMOMGLLJWTTZMX (ID, MOMATTACHMENTID, MOMDATASTATE, PARENTID) " +
            " VALUES (?, ?, '0', ?) ";

    public static final String closeProblemSql = "UPDATE DGMOMPTDGMOMGLLJWTTZ SET " +
            " MOMSTATUS = ?, " +
            " MOMCLOSETIME = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " MOMCLOSEPERSONID = ?, " +
            " MOMCLOSEPERSONNAME = ?, " +
            " MOMCLOSETEAMID = ?, " +
            " MOMCLOSETEAMNAME = ?, " +
            " MOMCLOSEREASON = ?, " +
            " MOMCREATEEDIT_LASTCHANGEDBY = ?, " +
            " MOMCREATEEDIT_LASTCHANGEDBYID = ?, " +
            " MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " VERSION = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            " WHERE ID = ? AND MOMDATASTATE = '0' AND MOMSTATUS = '" + STATUS_PENDING + "' ";

    public static String getStatisticsSql(ProblemLedgerDto dto) {
        StringBuilder sql = new StringBuilder("SELECT " +
                " COUNT(*) totalCount, " +
                " SUM(CASE WHEN MOMSTATUS = '" + STATUS_PENDING + "' THEN 1 ELSE 0 END) pendingCount, " +
                " SUM(CASE WHEN MOMSTATUS = '" + STATUS_PROCESSED + "' THEN 1 ELSE 0 END) closedCount " +
                " FROM DGMOMPTDGMOMGLLJWTTZ WHERE MOMDATASTATE = '0' ");
        appendFilter(sql, dto);
        return sql.toString();
    }

    public static final String queryUserTeamSql = "SELECT DISTINCT " +
            " bz.ID id, " +
            " bz.MOMTEAMNAME momTeamName " +
            " FROM DGMOMPTABOUTUSERS ab " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.ID = ab.PARENTID " +
            " WHERE ab.MOMDATASTATE = '0' " +
            " AND bz.MOMDATASTATE = '0' " +
            " AND ab.MOMEMPLOYEEID = ? " +
            " AND bz.MOMASSOCIATEDFACTORY IN (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ") ";

    public static final String queryAllTeamSql = "SELECT DISTINCT " +
            " ID id, " +
            " MOMTEAMNAME momTeamName " +
            " FROM DGMOMPTDGMOMGLHQYBZGL " +
            " WHERE MOMDATASTATE = '0' " +
            " AND MOMASSOCIATEDFACTORY IN (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ") " +
            " ORDER BY MOMTEAMNAME ";

    public static String getQueryDataSql(ProblemLedgerDto dto) {
        StringBuilder sql = new StringBuilder(queryDataSql);
        appendFilter(sql, dto);
        sql.append(" ORDER BY MOMQUESTIONTIME DESC NULLS LAST, MOMCREATEEDIT_CREATEDON DESC ");
        return sql.toString();
    }

    private static void appendFilter(StringBuilder sql, ProblemLedgerDto dto) {
        if (ObjectUtil.isEmpty(dto)) {
            return;
        }
        if (StringUtils.isNotEmpty(dto.getId())) {
            sql.append(" AND ID = '").append(dto.getId()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomCategory())) {
            sql.append(" AND MOMCATEGORY = '").append(dto.getMomCategory()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomStatus())) {
            sql.append(" AND MOMSTATUS = '").append(dto.getMomStatus()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomTeamId())) {
            sql.append(" AND MOMTEAMID = '").append(dto.getMomTeamId()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomQuestionTimeStart())) {
            sql.append(" AND MOMQUESTIONTIME >= TO_TIMESTAMP('").append(dto.getMomQuestionTimeStart())
                    .append("','YYYY-MM-DD HH24:MI:SS.FF')");
        }
        if (StringUtils.isNotEmpty(dto.getMomQuestionTimeEnd())) {
            sql.append(" AND MOMQUESTIONTIME <= TO_TIMESTAMP('").append(dto.getMomQuestionTimeEnd())
                    .append("','YYYY-MM-DD HH24:MI:SS.FF')");
        }
    }

    public static String deleteDataSql(String ids) {
        return "UPDATE DGMOMPTDGMOMGLLJWTTZ SET MOMDATASTATE = '1' WHERE ID IN ("
                + StringUtils.conversionDataForIn(ids) + ")";
    }
}
