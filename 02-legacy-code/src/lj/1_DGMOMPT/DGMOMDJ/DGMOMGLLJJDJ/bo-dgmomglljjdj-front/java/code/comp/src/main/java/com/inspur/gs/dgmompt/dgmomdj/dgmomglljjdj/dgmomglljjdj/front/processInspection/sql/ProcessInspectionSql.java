package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.sql;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.QueryDto;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.manager.user.UserManager;
import org.apache.commons.lang3.ObjectUtils;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/3$
 * @see
 */
public class ProcessInspectionSql {
    public static final String deletedMain = "UPDATE DGMOMPTDGMOMGLLJGYJCRW  SET MOMDATASTATE = '1' WHERE ID IN (?) ";
    public static final String deletedDetailByParentId = "UPDATE DGMOMPTDGMOMGLLJGYJCMX SET MOMDATASTATE = '1' WHERE PARENTID IN (?) ";
    public static final String deletedAttachmentByParentId = "UPDATE DGMOMPTDGMOMGLLJGYJCFJ SET MOMDATASTATE = '1' WHERE PARENTID IN (?) ";
    public static final String deletedDetailById = "UPDATE DGMOMPTDGMOMGLLJGYJCMX SET MOMDATASTATE = '1' WHERE ID IN (?) ";
    public static final String deletedAttachmentByDetailId = "UPDATE DGMOMPTDGMOMGLLJGYJCFJ SET MOMDATASTATE = '1' WHERE MOMDETAILID IN (?) ";
    public static final String deletedAttachmentByIdSql = "UPDATE DGMOMPTDGMOMGLLJGYJCFJ SET MOMDATASTATE = '1' WHERE ID IN (?) ";

    public static String queryMain(QueryDto queryDto) {
        StringBuilder sql = new StringBuilder(queryMainSql);
        if (ObjectUtils.isNotEmpty(queryDto)) {
            if (StringUtils.isNotEmpty(queryDto.getMomType())) {
                if ("0".equals(queryDto.getMomType()))
                    sql.append(" and (rw.MOMTYPE ='0' or rw.MOMTYPE is null) ");
                else
                    sql.append(" and rw.MOMTYPE = '" + queryDto.getMomType() + "'");
            }
            if (StringUtils.isNotEmpty(queryDto.getMomStatus()))
                sql.append(" and rw.MOMSTATUS = '" + queryDto.getMomStatus() + "'");
            if (StringUtils.isNotEmpty(queryDto.getMomBranchFactory()))
                sql.append(" and rw.MOMBRANCHFACTORY = '" + queryDto.getMomBranchFactory() + "'");
            if (StringUtils.isNotEmpty(queryDto.getMomInspectionName()))
                sql.append(" and rw.MOMINSPECTIONNAME like '%'||'" + queryDto.getMomInspectionName() + "'||'%'");
            sql.append(" ORDER BY rw.MOMEXPECTEDCOMPLETIONTIME DESC ");
            if (queryDto.getCurrentPage() != null && queryDto.getPageSize() != null) {
                //分页
                sql.insert(0, "SELECT " +
                        "ID, " +
                        "MOMBRANCHFACTORY," +
                        "MOMBRANCHFACTORYNAME, " +
                        "MOMEXPECTEDCOMPLETIONTIME, " +
                        "MOMINSPECTIONNAME, " +
                        "MOMREMARK, " +
                        "MOMSTATUS ,total  from ( ").append(" ) WHERE " +
                        " rn BETWEEN " + ((queryDto.getCurrentPage() - 1) * queryDto.getPageSize() + 1) +
                        " AND " + queryDto.getCurrentPage() * queryDto.getPageSize() +
                        "ORDER BY " +
                        " rn");
            }
        }
        return sql.toString();
    }

    public static final String queryMainSql = "SELECT " +
            " rw.ID, " +
            " rw.MOMBRANCHFACTORY, " +
            " gc.MOMFACTORYSHORTNAME MOMBRANCHFACTORYNAME, " +
            " rw.MOMEXPECTEDCOMPLETIONTIME, " +
            " rw.MOMINSPECTIONNAME, " +
            " rw.MOMREMARK, " +
            " rw.MOMSTATUS, " +
            " COUNT( * ) OVER ( ) AS total, " +
            " ROW_NUMBER ( ) OVER ( ORDER BY rw.id DESC ) AS rn  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJGYJCRW rw " +
            "LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON rw.MOMBRANCHFACTORY=gc.id AND gc.MOMDATASTATE='0' " +
            "WHERE " +
            " rw.MOMDATASTATE = '0' ";
    public static final String queryDetailSql = "SELECT " +
            " mx.ID, " +
            " mx.MOMINSPECTIONCONTENT, " +
            " mx.MOMINSPECTIONCRITERIA, " +
            " mx.MOMINSPECTIONLEVEL, " +
            " mx.MOMINSPECTIONRECORD, " +
            " mx.MOMINSPECTIONSTANDARD," +
            " mx.MomExecutionStatus, " +
            " mx.MOMINSPECTOR," +
            " guser.NAME_CHS MOMINSPECTORNAME, " +
            " mx.MOMISQUALIFIED, " +
            " mx.MOMPROCESS, " +
            " mx.MOMRESPONSIBLETEAM, " +
            " bz.MOMTEAMNAME  MOMRESPONSIBLETEAMNAME " +
            "FROM " +
            " DGMOMPTDGMOMGLLJGYJCMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON mx.MOMRESPONSIBLETEAM = bz.ID AND bz.MOMDATASTATE='0' " +
            " LEFT JOIN GSPUSER guser on guser.id=mx.MOMINSPECTOR " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'  " +
            " AND mx.PARENTID =?";
    public static final String queryAttachmentSql = "SELECT " +
            "ID, " +
            "MOMDETAILID, " +
            "MOMATTACHMENTID,MOMATTACHMENT " +
            " FROM DGMOMPTDGMOMGLLJGYJCFJ WHERE MOMDATASTATE = '0' AND MOMDETAILID=?";
}
