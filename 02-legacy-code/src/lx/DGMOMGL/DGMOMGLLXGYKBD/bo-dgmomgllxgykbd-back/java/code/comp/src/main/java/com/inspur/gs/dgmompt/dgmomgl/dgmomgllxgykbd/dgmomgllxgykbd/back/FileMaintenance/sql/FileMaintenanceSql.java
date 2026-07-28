package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.FileMaintenance.sql;

public class FileMaintenanceSql {

    public static StringBuilder queryFileMaintenanceSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMPARTORDERPLANID,MOMSERIALNUMBER,MOMFILEID,MOMFILENAME,MOMFILETYPE,MOMUPLOADER,to_char( MOMUPLOADTIME, 'yyyy-MM-dd hh24:mi:ss' ) MOMUPLOADTIME from DGMOMPTDGMOMGLLXZLWJWH " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryCountSql() {
        StringBuilder sql = new StringBuilder("select COUNT(1) from DGMOMPTDGMOMGLLXZLWJWH " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryPartPlanSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER,TO_NUMBER(NVL( DocumentCount, 0 )) DocumentCount from DGMOMPTDGMOMGLCLFSCGL " +
                " where hasdeleted='0' ");
        return sql;
    }

    public static StringBuilder queryPartPlanCountSql() {
        StringBuilder sql = new StringBuilder("select count(1) from DGMOMPTDGMOMGLCLFSCGL " +
                " where hasdeleted='0' ");
        return sql;
    }

    public static StringBuilder addFileMaintenanceSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXZLWJWH" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMSERIALNUMBER,MOMPARTORDERPLANID,MOMFILEID,MOMFILENAME,MOMFILETYPE,MOMUPLOADER,MOMUPLOADTIME) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateFileMaintenanceSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXZLWJWH set MOMSERIALNUMBER=?,MOMPARTORDERPLANID=?," +
                "MOMFILEID=?,MOMFILENAME=?,MOMFILETYPE=? where ID=?");
        return sql;
    }

    public static StringBuilder updateDocumentCountSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set DocumentCount=? where ID=?");
        return sql;
    }

    public static StringBuilder deleteDocumentCountSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXZLWJWH set MOMDATASTATE = '1' ");
        return sql;
    }
}
