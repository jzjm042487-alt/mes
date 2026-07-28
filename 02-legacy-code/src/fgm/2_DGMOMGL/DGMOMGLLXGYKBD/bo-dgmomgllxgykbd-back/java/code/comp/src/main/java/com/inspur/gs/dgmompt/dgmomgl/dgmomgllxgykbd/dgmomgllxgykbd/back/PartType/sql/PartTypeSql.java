package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartType.sql;

public class PartTypeSql {

    public static StringBuilder addPartTypeSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXPARTTYPE" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MomPartTypeName,MomLevelCode,MomPPartTypeId) " +
                "values (?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder queryMaxLevel() {
        StringBuilder sql = new StringBuilder(" select max(MomLevelCode) as MomLevelCode from DGMOMPTDGMOMGLLXPARTTYPE " +
                " where MomLevelCode like '1____' ");
        return sql;
    }

    public static StringBuilder getLevesCodeByParentLevelsCode(String momLevelCode) {
        StringBuilder sql = new StringBuilder(" select max(MomLevelCode) as MomLevelCode from DGMOMPTDGMOMGLLXPARTTYPE " +
                " where MomLevelCode like '" +  momLevelCode + "____' ");
        return sql;
    }

    public static StringBuilder updatePartTypeSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXPARTTYPE set MomPartTypeName = ? where id = ? ");
        return sql;
    }

    public static StringBuilder queryPartTypeSql() {
        StringBuilder sql = new StringBuilder(" select ID,MomPartTypeName as label,MomLevelCode,MomPPartTypeId from DGMOMPTDGMOMGLLXPARTTYPE where MOMDATASTATE = '0' ");
        return sql;
    }


    public static StringBuilder deletePartTypeSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXPARTTYPE set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder queryProcessingCountSql() {
        StringBuilder sql = new StringBuilder("select count(q.ID) from DGMOMPTDGMOMGLLXJGQLB q ");
        sql.append(" INNER JOIN DGMOMPTDGMOMGLLXPARTTYPE p ON p.id = q.MOMPARTID ");
        sql.append(" where q.MOMDATASTATE = '0' and p.MOMDATASTATE = '0' ");
        return sql;
    }
}