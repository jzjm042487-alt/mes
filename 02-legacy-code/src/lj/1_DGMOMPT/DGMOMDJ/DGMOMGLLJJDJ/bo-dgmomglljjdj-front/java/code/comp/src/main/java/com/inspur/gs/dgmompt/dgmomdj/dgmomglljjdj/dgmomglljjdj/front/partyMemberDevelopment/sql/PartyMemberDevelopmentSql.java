package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.sql;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/26$
 * @see
 */
public class PartyMemberDevelopmentSql {
    public static final String deletePartyMemberDevelopmentSql = "UPDATE DGMOMPTDGMOMGLLJDYFZZB SET MOMDATASTATE='1' WHERE ID=? ";
    public static final String deletePartyMemberDevelopmentDetailByStageSql="UPDATE DGMOMPTDGMOMGLLJDYFZMXB SET MOMDATASTATE='1' WHERE PARENTID=? and MOMDEVELOPMENTSTAGE =? ";
    public static final String deletePartyMemberDevelopmentDetailSql="UPDATE DGMOMPTDGMOMGLLJDYFZMXB SET MOMDATASTATE='1' WHERE PARENTID=? ";
    public static final String existPartyMemberDevelopmentSqlByPersonnelId="SELECT count(1) FROM DGMOMPTDGMOMGLLJDYFZZB WHERE MomPersonnelId=? AND MOMDATASTATE='0' ";
    public static final String queryMainDataSql="SELECT " +
            " id, " +
            " momDevelopmentStage, " +
            " momPersonnelName," +
            " momPersonnelCode," +
            " MOMPERSONNELID, " +
            " momAddPerson, " +
            " momAddTime," +
            " total  " +
            "FROM " +
            " ( " +
            " SELECT " +
            " fz.id, " +
            " fz.MOMDEVELOPMENTSTAGE momDevelopmentStage, " +
            " fz.MOMPERSONNELID, " +
            " guser.NAME_CHS momPersonnelName, " +
            " guser.CODE momPersonnelCode, " +
            " fz.MOMCREATEEDIT_CREATEDBY momAddPerson, " +
            " to_char( fz.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd' ) momAddTime," +
            " COUNT(*) OVER() as total, " +
            " ROW_NUMBER ( ) OVER ( ORDER BY fz.id DESC ) AS rn  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJDYFZZB fz " +
            " LEFT JOIN GSPUSER guser ON guser.id = fz.MOMPERSONNELID  " +
            " WHERE " +
            " fz.MOMDATASTATE = '0'" +
            " and fz.MOMDEVELOPMENTSTAGE = ?  " +
            " )  " +
            "WHERE " +
            " rn BETWEEN ?  " +
            " AND ?  " +
            "ORDER BY " +
            " rn";
    public static final String queryDetailDataSql="SELECT " +
            " mx.ID," +
            " mx.parentid, " +
            " lc.MomCorrespondProcess momCorrespondProcessName, " +
            " mx.MOMCREATEEDIT_CREATEDBY momAddPerson, " +
            " mx.momAttachmentId, " +
            " to_char( mx.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd' ) momAddTime, " +
            " lc.MomSerialNumber  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJDYFZMXB mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLJDYFZLC lc ON lc.id = mx.MOMCORRESPONDPROCESSID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'  " +
            " AND mx.PARENTID =? " +
            " AND mx.MOMDEVELOPMENTSTAGE = ? " +
            "ORDER BY " +
            " lc.MomSerialNumber";
}
