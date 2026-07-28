package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.PartChangeInfo.sql;

public class PartChangeInfoSql {

    public static StringBuilder addPartChangeInfoSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXBJLGXXB" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMJOBNUMBER,MOMPARTDRAWINGNO,TEMPMODNO,AFFECTEDPROCESS,MOMPLANMONTH) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder deletePartChangeInfoSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXBJLGXXB set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder queryPartChangeInfoSql() {
        StringBuilder sql = new StringBuilder("select ID from DGMOMPTDGMOMGLLXBJLGXXB " +
                " where MOMDATASTATE = '0' and MOMJOBNUMBER = ? and MOMPARTDRAWINGNO = ? ");
        return sql;
    }

    public static StringBuilder queryDataSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMJOBNUMBER,MOMPARTDRAWINGNO,TEMPMODNO,AFFECTEDPROCESS,MOMCREATEEDIT_CREATEDBY" +
                ",to_char( MOMCREATEEDIT_CREATEDON, 'yyyy-MM-dd hh24:mi:ss' ) MOMCREATEEDIT_CREATEDON,MOMPLANMONTH from DGMOMPTDGMOMGLLXBJLGXXB " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryCountSql() {
        StringBuilder sql = new StringBuilder("select count(1) from DGMOMPTDGMOMGLLXBJLGXXB " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }
}
