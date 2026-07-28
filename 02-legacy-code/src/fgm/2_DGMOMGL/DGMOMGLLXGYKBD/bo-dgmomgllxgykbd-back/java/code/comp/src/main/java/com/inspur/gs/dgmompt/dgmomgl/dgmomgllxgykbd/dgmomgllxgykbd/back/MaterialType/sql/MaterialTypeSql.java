package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.MaterialType.sql;

public class MaterialTypeSql {

    public static StringBuilder addMaterialTypeSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLMATERIALTYPE" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MomMaterialTypeName) " +
                "values (?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateMaterialTypeSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLMATERIALTYPE set MomMaterialTypeName = ?,MOMCREATEEDIT_LASTCHANGEDBY = ?,MOMCREATEEDIT_LASTCHANGEDON = ? where id = ? ");
        return sql;
    }

    public static StringBuilder queryMaterialTypeSql() {
        StringBuilder sql = new StringBuilder(" select ID,MomMaterialTypeName,MOMCREATEEDIT_CREATEDBY,TO_CHAR(MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') as CREATEDON" +
                ",MOMCREATEEDIT_LASTCHANGEDBY,TO_CHAR(MOMCREATEEDIT_LASTCHANGEDON, 'YYYY-MM-DD HH24:MI:SS') as LASTCHANGEDON from DGMOMPTDGMOMGLMATERIALTYPE where MOMDATASTATE = '0' ");
        return sql;
    }


    public static StringBuilder deleteMaterialTypeSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLMATERIALTYPE set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder queryKittingCountSql() {
        StringBuilder sql = new StringBuilder(" select count(1) from DGMOMPTDGMOMGLLXJGQLWLQTBD qm ");
        sql.append(" INNER JOIN DGMOMPTDGMOMGLLXJGQLB q on qm.parentid = q.id ");
        sql.append("  where q.MOMDATASTATE = '0' and qm.MOMDATASTATE = '0' ");
        return sql;
    }

}
