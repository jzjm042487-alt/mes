package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.InspectionDocument.sql;

public class InspectionDocumentSql {
    public static StringBuilder queryInspectionDocumentSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMINSPECTIONNUMBER,MOMFILEID,MOMFILENAME,MOMTYPE,MOMUPLOADER,to_char( MOMUPLOADTIME, 'yyyy-MM-dd hh24:mi:ss' ) MOMUPLOADTIME from DGMOMPTDGMOMGLLXCYSJYWJ " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryCountSql() {
        StringBuilder sql = new StringBuilder("select COUNT(1) from DGMOMPTDGMOMGLLXCYSJYWJ " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder addInspectionDocumentSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXCYSJYWJ" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMINSPECTIONNUMBER,MOMFILEID,MOMFILENAME,MOMTYPE,MOMUPLOADER,MOMUPLOADTIME) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateInspectionDocumentSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXCYSJYWJ set MOMINSPECTIONNUMBER=? ,MOMFILEID=? ,MOMFILENAME=? ,MOMTYPE=? where ID=? ");
        return sql;
    }

    public static StringBuilder deleteInspectionDocumentSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXCYSJYWJ set MOMDATASTATE = '1' ");
        return sql;
    }
}
