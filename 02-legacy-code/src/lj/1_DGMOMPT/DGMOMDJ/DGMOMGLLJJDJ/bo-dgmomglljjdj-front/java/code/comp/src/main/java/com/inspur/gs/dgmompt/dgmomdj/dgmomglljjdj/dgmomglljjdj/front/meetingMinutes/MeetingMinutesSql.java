package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.meetingMinutes.dto.MeetingMinutesDto;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/28$
 * @see
 */
public class MeetingMinutesSql {
    public static String queryMeetingMinutesData(MeetingMinutesDto dto) {
        StringBuilder sql = new StringBuilder(queryMeetingMinutesSql);
        if (StringUtils.isNotEmpty(dto.getMomMeetingTheme()))
            sql.append(" AND jy.momMeetingTheme like '%'||'" + dto.getMomMeetingTheme() + "'||'%'");
        if (StringUtils.isNotEmpty(dto.getMomMeetingDate()))
            sql.append(" AND jy.momMeetingDate like '%'||'" + dto.getMomMeetingDate() + "'||'%'");
        if (dto.getCurrentPage() != null && dto.getPageSize() != null) {
            sql.append(" ORDER BY jy.momMeetingDate DESC ");
            sql.insert(0, "SELECT " +
                    " id, " +
                    " PARENTID, " +
                    " momMeetingTheme, " +
                    " momMeetingDate, " +
                    " momMeetingTime, " +
                    " momStatus, " +
                    " MomReportTopic, " +
                    " MomContentSummary, " +
                    " MomResolutionConclusion, " +
                    " createPerson, " +
                    " createTime,total  from ( ").append(" ) WHERE " +
                    " rn BETWEEN " + ((dto.getCurrentPage() - 1) * dto.getPageSize()+1) +
                    " AND   " + dto.getCurrentPage() * dto.getPageSize() +
                    "ORDER BY " +
                    " rn");
        }
        return sql.toString();

    }

    public static final String queryMeetingMinutesSql = "SELECT " +
            " mx.id, " +
            " mx.PARENTID, " +
            " jy.momMeetingTheme, " +
            " jy.momMeetingDate, " +
            " jy.momMeetingTime, " +
            " jy.momStatus, " +
            " mx.MomReportTopic, " +
            " mx.MomContentSummary, " +
            " mx.MomResolutionConclusion, " +
            " mx.MOMCREATEEDIT_LASTCHANGEDBY createPerson, " +
            " to_char(mx.MOMCREATEEDIT_LASTCHANGEDON,'yyyy-mm-dd HH24:MI:SS') createTime," +
            " COUNT(*) OVER() as total," +
            " ROW_NUMBER ( ) OVER ( ORDER BY mx.id DESC ) AS rn   " +
            "FROM " +
            " DGMOMPTDGMOMGLLJDJHYJY jy " +
            " LEFT JOIN DGMOMPTDGMOMGLDJHYJYMXB mx ON jy.ID = mx.PARENTID " +
            " WHERE " +
            " jy.MOMDATASTATE='0' " +
            " AND mx.MOMDATASTATE='0' " +
            " AND INSTR(mx.MomResponsiblePersonnel , ?)>0 ";
    public static final String queryAttachmentSql = "SELECT " +
            "ID, " +
            "MOMDETAILID, " +
            "MOMATTACHMENTID,MOMATTACHMENT " +
            " FROM DGMOMPTDGMOMGLLJDJHYJYFJ WHERE MOMDATASTATE = '0' AND MOMDETAILID=? ";
}
