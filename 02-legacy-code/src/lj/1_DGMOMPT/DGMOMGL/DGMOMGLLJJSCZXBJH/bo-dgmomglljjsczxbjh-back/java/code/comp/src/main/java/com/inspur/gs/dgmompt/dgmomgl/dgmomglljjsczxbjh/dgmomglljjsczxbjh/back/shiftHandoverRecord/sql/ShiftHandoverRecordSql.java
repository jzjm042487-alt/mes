package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.shiftHandoverRecord.entity.dto.ShiftHandoverRecordDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


/**
 * 交接班记录 SQL
 *
 * @author LJ
 * @date 2026/5/26
 */
public class ShiftHandoverRecordSql {

    public static final String queryDataSql = "SELECT " +
            " ID, " +
            " MOMACTUALSITUATION, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDBYID, " +
            " to_char(MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD HH24:MI:SS.FF') MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDBYID, " +
            " to_char(MOMCREATEEDIT_LASTCHANGEDON,'YYYY-MM-DD HH24:MI:SS.FF') MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " to_char(MOMHANDOVERDATE,'YYYY-MM-DD HH24:MI:SS.FF') MOMHANDOVERDATE, " +
            " MOMISSUE, " +
            " MOMISSUECONTENT, " +
            " MOMISSUERESPONSE, " +
            " MOMJOBGROUP, " +
            " MOMJOBNUMBER, " +
            " MOMLSABANDON, " +
            " MOMSHIFT, " +
            " to_char(MOMSUBMITDATE,'YYYY-MM-DD HH24:MI:SS.FF') MOMSUBMITDATE, " +
            " MOMUPLOADER, " +
            " to_char(MOMUPLOADTIME,'YYYY-MM-DD HH24:MI:SS.FF') MOMUPLOADTIME, " +
            " to_char(VERSION,'YYYY-MM-DD HH24:MI:SS.FF') VERSION, " +
            " WORKSHOPLD " +
            " FROM DGMOMPTDGMOMGLLJJJJBJL " +
            " WHERE MOMDATASTATE = '0' ";

    public static final String queryDataByIdSql = queryDataSql + " AND ID = ? ";

    public static final String insertSql = "INSERT INTO DGMOMPTDGMOMGLLJJJJBJL (" +
            " ID, MOMACTUALSITUATION, " +
            " MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDBYID, MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDBYID, MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, MOMHANDOVERDATE, MOMISSUE, MOMISSUECONTENT, MOMISSUERESPONSE, " +
            " MOMJOBGROUP, MOMJOBNUMBER, MOMLSABANDON, MOMSHIFT, MOMSUBMITDATE, " +
            " MOMUPLOADER, MOMUPLOADTIME, VERSION, WORKSHOPLD) " +
            " VALUES (?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, ?, ?, ?, ?, ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?) ";

    public static final String updateSql = "UPDATE DGMOMPTDGMOMGLLJJJJBJL SET " +
            " MOMACTUALSITUATION = ?, " +
            " MOMCREATEEDIT_LASTCHANGEDBY = ?, " +
            " MOMCREATEEDIT_LASTCHANGEDBYID = ?, " +
            " MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " MOMHANDOVERDATE = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " MOMISSUE = ?, " +
            " MOMISSUECONTENT = ?, " +
            " MOMISSUERESPONSE = ?, " +
            " MOMJOBGROUP = ?, " +
            " MOMJOBNUMBER = ?, " +
            " MOMSHIFT = ?, " +
            " MOMSUBMITDATE = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " MOMUPLOADER = ?, " +
            " MOMUPLOADTIME = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), " +
            " VERSION = TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') " +
            " WHERE ID = ? AND MOMDATASTATE = '0' ";

    public static final String deleteByIdSql = "UPDATE DGMOMPTDGMOMGLLJJJJBJL SET MOMDATASTATE = '1' WHERE ID = ? ";

    public static String getQueryDataSql(ShiftHandoverRecordDto dto) {
        StringBuilder sql = new StringBuilder(queryDataSql);
        if (ObjectUtil.isEmpty(dto)) {
            return sql.toString();
        }
        if (StringUtils.isNotEmpty(dto.getId())) {
            sql.append(" AND ID = '").append(dto.getId()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomJobNumber())) {
            sql.append(" AND MOMJOBNUMBER LIKE '%").append(dto.getMomJobNumber()).append("%'");
        }
        if (StringUtils.isNotEmpty(dto.getMomJobGroup())) {
            sql.append(" AND MOMJOBGROUP LIKE '%").append(dto.getMomJobGroup()).append("%'");
        }
        if (StringUtils.isNotEmpty(dto.getMomShift())) {
            sql.append(" AND MOMSHIFT = '").append(dto.getMomShift()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomIssue())) {
            sql.append(" AND MOMISSUE = '").append(dto.getMomIssue()).append("'");
        }
        if (StringUtils.isNotEmpty(dto.getMomHandoverDateStart())) {
            sql.append(" AND MOMHANDOVERDATE >= TO_TIMESTAMP('").append(dto.getMomHandoverDateStart())
                    .append("','YYYY-MM-DD HH24:MI:SS.FF')");
        }
        if (StringUtils.isNotEmpty(dto.getMomHandoverDateEnd())) {
            sql.append(" AND MOMHANDOVERDATE <= TO_TIMESTAMP('").append(dto.getMomHandoverDateEnd())
                    .append("','YYYY-MM-DD HH24:MI:SS.FF')");
        }
        sql.append(" ORDER BY MOMHANDOVERDATE DESC NULLS LAST, MOMCREATEEDIT_CREATEDON DESC ");
        return sql.toString();
    }

    public static String deleteDataSql(String ids) {
        return "UPDATE DGMOMPTDGMOMGLLJJJJBJL SET MOMDATASTATE = '1' WHERE ID IN ("
                + StringUtils.conversionDataForIn(ids) + ")";
    }
}