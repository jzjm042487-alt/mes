package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ProcessingPeriod.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;

public class ProcessingPeriodSql {

    public static StringBuilder queryProcessingPeriodSql(QueryVo queryVo) {
        StringBuilder sql = new StringBuilder("select j.ID,j.MOMPARTID,j.MOMPARTNAME,j.MOMPROCESSNAME,j.MOMPRODUCTIONTIME,j.MOMSTARTPROCESSCODE,j.MOMENDPROCESSCODE,j.MOMSTARTPROCESSID,j.MOMENDPROCESSID,j.MOMSERIALNUMBER,j.MomKittingReminder" +
                " from DGMOMPTDGMOMGLLXJGQLB j" +
                " where j.MOMDATASTATE = '0' ");
        return sql;
    }


    public static StringBuilder queryCountSql(QueryVo queryVo) {
        StringBuilder sql = new StringBuilder("select COUNT(1) from DGMOMPTDGMOMGLLXJGQLB j" +
                " where j.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryPartTypeSql() {
        StringBuilder sql = new StringBuilder("select pm.ID,pm.MOMPARTNAME from DGMOMPTDGYJYPARTMATE pm ");
        sql.append(" LEFT JOIN DGMOMPTDGFGMPARTTYPE pt on pt.ID = pm.PARENTID ");
        sql.append(" where (pm.MOMDATASTATE = '0' or pm.MOMDATASTATE is null) and pt.MOMDATASTATE = '0' and pt.MOMDATATYPE ='质量' ");
        return sql;
    }

    public static StringBuilder queryProcessSql(QueryVo queryVo) {
        StringBuilder sql = new StringBuilder("select max(ID) ID ,GXBM,GXMC from DGMOMPTDGFGMPROCESSCARD where GXBM like 'D%' and INSTR(GXMC, GXBM) > 0 ");
        if(StringUtils.isNotEmpty(queryVo.getSearchvalue())){
            sql.append(" and (GXBM like '%" + queryVo.getSearchvalue() + "%'");
            sql.append(" or GXMC like '%" + queryVo.getSearchvalue() + "%')");
        }
        sql.append(" GROUP BY GXBM,GXMC ");
        return sql;
    }
    public static StringBuilder queryProcessCountSql(QueryVo queryVo) {
        StringBuilder sql = new StringBuilder("select count(max(ID)) from DGMOMPTDGFGMPROCESSCARD where GXBM like 'D%' and INSTR(GXMC, GXBM) > 0 ");
        if(StringUtils.isNotEmpty(queryVo.getSearchvalue())){
            sql.append(" and GXBM like '%" + queryVo.getSearchvalue() + "%'");
        }
        sql.append(" GROUP BY GXBM,GXMC ");
        return sql;
    }

    public static StringBuilder addProcessingPeriodSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXJGQLB" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMSERIALNUMBER,MOMPARTID,MOMPARTNAME,MOMPROCESSNAME,MOMPRODUCTIONTIME,MOMSTARTPROCESSID,MOMSTARTPROCESSCODE,MOMENDPROCESSID,MOMENDPROCESSCODE,MomKittingReminder) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateProcessingPeriodSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXJGQLB set MOMSERIALNUMBER=?,MOMPARTID=?,MOMPARTNAME=?,MOMPROCESSNAME=?,MOMPRODUCTIONTIME=?," +
                "MOMSTARTPROCESSID=?,MOMSTARTPROCESSCODE=?,MOMENDPROCESSID=?,MOMENDPROCESSCODE=?,MomKittingReminder=? where ID=? ");
        return sql;
    }

    public static StringBuilder deleteProcessingPeriodSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXJGQLB set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder deleteProcessingPeriodKittingSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXJGQLWLQTBD set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder addProcessingPeriodKittingSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXJGQLWLQTBD" +
                "(ID,MOMDATASTATE,MOMLSABANDON,PARENTID,MomMaterialTypeId)  values (?,?,?,?,?)");
        return sql;
    }


    public static StringBuilder queryProcessingPeriodKittingSql() {
        StringBuilder sql = new StringBuilder(" select ID,PARENTID,MomMaterialTypeId from  DGMOMPTDGMOMGLLXJGQLWLQTBD where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryKittingCountSql() {
        StringBuilder sql = new StringBuilder(" select count(1) from  DGMOMPTDGMOMGLLXJGQLWLQTBD where MOMDATASTATE = '0' ");
        return sql;
    }

}
