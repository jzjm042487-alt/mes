package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.sql;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.dto.QueryDto;
import org.apache.commons.lang3.ObjectUtils;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/12$
 * @see
 */
public class PartBuildArchivingSql {
    public  static String queryMainData(String sql, QueryDto queryDto){
        if(ObjectUtils.isNotEmpty(queryDto))
            if(StringUtils.isNotEmpty(queryDto.getMomYear()))
                sql += " and gl.MOMYEAR = '" + queryDto.getMomYear() + "'";
            sql += " ORDER BY TO_NUMBER(jcmx.MOMSERIALNUMBER) ";
            return sql;
    }
    public static final String queryMainDataSql = "SELECT " +
            " gl.id, " +
            " gl.MOMYEAR, " +
            " gl.MOMSTATUS, " +
            " jcmx.MOMFIRSTTARGET, " +
            " jcmx.MOMSECONDTARGET, " +
            " jcmx.MOMTHREETARGET," +
            " jcmx.momStandardContent," +
            " jcmx.momDeductionRules " +
            "FROM " +
            " DGMOMPTDGMOMGLLJDJGD gl " +
            " LEFT JOIN DGMOMPTDGMOMGLLDJZBJCSJMXB jcmx ON jcmx.id = gl.MOMPARTBUILDDETAILID " +
            " where " +
            " gl.momdatastate='0' ";
    public static final String queryDetailDataSql = "SELECT " +
            " id,parentID,momMatter,momPartyOrgan,momMonth,momMark," +
            "MOMCREATEEDIT_CREATEDBY,to_char(MOMCREATEEDIT_CREATEDON,'yyyy-mm-dd HH24:MI:SS') MOMCREATEEDIT_CREATEDON," +
            "MOMCREATEEDIT_LASTCHANGEDBY,to_char(MOMCREATEEDIT_LASTCHANGEDON,'yyyy-mm-dd HH24:MI:SS') MOMCREATEEDIT_LASTCHANGEDON " +
            "FROM " +
            " DGMOMPTDGMOMGLLJDJGDMX where parentid= '#{parentid}' and momdatastate='0' ";
    public static final String queryFJDataSql = "SELECT " +
            " id,parentID,momDetailId,momAgendaContent,momMark,momAttachment  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJDJGDFJB where MomDetailId= '#{momDetailId}' and momdatastate='0'";

    public static final String deleteDetailDataSql = "update DGMOMPTDGMOMGLLJDJGDMX set momdatastate='1' where id In(%s)";
    public static final String deleteFJDataSql = "update DGMOMPTDGMOMGLLJDJGDFJB set momdatastate='1' where id in (%s) ";
    public static final String deleteFJByParentIdSql = "update DGMOMPTDGMOMGLLJDJGDFJB set momdatastate='1' where parentid in(%s)";
}
