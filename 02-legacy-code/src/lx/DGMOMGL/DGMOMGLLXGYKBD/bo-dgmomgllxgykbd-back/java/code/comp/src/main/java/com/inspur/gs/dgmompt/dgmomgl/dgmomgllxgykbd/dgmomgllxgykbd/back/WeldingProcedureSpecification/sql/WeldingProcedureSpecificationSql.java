package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.WeldingProcedureSpecification.sql;

public class WeldingProcedureSpecificationSql {

    public static StringBuilder addWpsSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXWPS" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "WPSNUMBER,VERSIONNUMBER) " +
                "values (?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder addWpsDetailSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXWPSMX" +
                "(ID,PARENTID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MINYLTEMPERATUREREQUIREMENT,MINYLTEMPERATURE,MAXCJTEMPERATURE,BASEMETALTHICKNESS,MINHRTEMPERATURE,MAXHRTEMPERATURE,MINHRTIME,MAXHRTIME,PROTECTIVEGAS,MINGASFLOWRATE,MAXGASFLOWRATE," +
                "WELDLAYER,WELDINGMETHOD,WELDINGFILLERMETALTYPE,FLUXESFILLERMETALTYPE,FILLERMETALDIAMETER,CURRENTPOLARITY,MINCURRENT,MAXCURRENT,MINVOLTAGE,MAXVOLTAGE,MINWELDINGSPEED,MAXWELDINGSPEED," +
                "MINLINEENERGY,MAXLINEENERGY,MAXYLTEMPERATURE) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder queryWpsSql() {
        StringBuilder sql = new StringBuilder("select ID,WPSNUMBER,VERSIONNUMBER,MOMCREATEEDIT_CREATEDBY," +
                "to_char( MOMCREATEEDIT_CREATEDON, 'yyyy-MM-dd hh24:mi:ss' ) MOMCREATEEDIT_CREATEDON,momcreateedit_lastchangedby," +
                "to_char( momcreateedit_lastchangedon, 'yyyy-MM-dd hh24:mi:ss' ) momcreateedit_lastchangedon,FILEID from DGMOMPTDGMOMGLLXWPS " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryCountSql() {
        StringBuilder sql = new StringBuilder("select COUNT(1) from DGMOMPTDGMOMGLLXWPS " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }


    public static StringBuilder queryWpsDetailSql() {
        StringBuilder sql = new StringBuilder("select ID,MINYLTEMPERATUREREQUIREMENT,MINYLTEMPERATURE,MAXCJTEMPERATURE,BASEMETALTHICKNESS,MINHRTEMPERATURE,MAXHRTEMPERATURE,MINHRTIME,MAXHRTIME,PROTECTIVEGAS,MINGASFLOWRATE,MAXGASFLOWRATE," +
                "WELDLAYER,WELDINGMETHOD,WELDINGFILLERMETALTYPE,FLUXESFILLERMETALTYPE,FILLERMETALDIAMETER,CURRENTPOLARITY,MINCURRENT,MAXCURRENT,MINVOLTAGE,MAXVOLTAGE,MINWELDINGSPEED,MAXWELDINGSPEED," +
                "MINLINEENERGY,MAXLINEENERGY,MAXYLTEMPERATURE from DGMOMPTDGMOMGLLXWPSMX " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryDataSql() {
        StringBuilder sql = new StringBuilder("select w.WPSNUMBER,w.VERSIONNUMBER,MINYLTEMPERATUREREQUIREMENT,MINYLTEMPERATURE,MAXCJTEMPERATURE,BASEMETALTHICKNESS,MINHRTEMPERATURE,MAXHRTEMPERATURE,MINHRTIME,MAXHRTIME,PROTECTIVEGAS,MINGASFLOWRATE,MAXGASFLOWRATE," +
                "WELDLAYER,WELDINGMETHOD,WELDINGFILLERMETALTYPE,FLUXESFILLERMETALTYPE,FILLERMETALDIAMETER,CURRENTPOLARITY,MINCURRENT,MAXCURRENT,MINVOLTAGE,MAXVOLTAGE,MINWELDINGSPEED,MAXWELDINGSPEED," +
                "MINLINEENERGY,MAXLINEENERGY,MAXYLTEMPERATURE from DGMOMPTDGMOMGLLXWPSMX wm LEFT JOIN DGMOMPTDGMOMGLLXWPS w ON w.ID = wm.PARENTID" +
                " where wm.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder addFileSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXWPS set FILEID = ? where ID = ? ");
        return sql;
    }

    public static StringBuilder deleteFileSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXWPS set FILEID = null where ID = ? ");
        return sql;
    }

    public static StringBuilder deleteWpsSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXWPS set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder deleteWpsDetailSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXWPSMX set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder updateWpsSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXWPS set momcreateedit_lastchangedon = ?,momcreateedit_lastchangedby = ? where ID = ? ");
        return sql;
    }

    public static StringBuilder queryWeldingInfoSql() {
        StringBuilder sql = new StringBuilder("select m.MAXYLTEMPERATURE,m.MAXCJTEMPERATURE,m.WELDINGMETHOD,m.WELDINGFILLERMETALTYPE,m.FLUXESFILLERMETALTYPE,m.FILLERMETALDIAMETER,m.MAXCURRENT,m.MAXVOLTAGE from DGMOMPTDGMOMGLLXWPSMX m " +
                " LEFT JOIN DGMOMPTDGMOMGLLXWPS w on w.ID = m.PARENTID " +
                " where m.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryWeldingParamsSql() {
        StringBuilder sql = new StringBuilder("SELECT DISTINCT " +
                "D.WPSNUMBER || '/' || D.VERSIONNUMBER AS WPSNUMBER, " +
                "Z.BASEMETALTHICKNESS, " +
                "Z.CURRENTPOLARITY, " +
                "Z.FILLERMETALDIAMETER, " +
                "Z.FLUXESFILLERMETALTYPE, " +
                "Z.MAXYLTEMPERATURE, " +
                "Z.MAXCJTEMPERATURE, " +
                "Z.MAXCURRENT, " +
                "Z.MAXGASFLOWRATE, " +
                "Z.MAXHRTEMPERATURE, " +
                "Z.MAXHRTIME, " +
                "Z.MAXLINEENERGY, " +
                "Z.MAXVOLTAGE, " +
                "Z.MAXWELDINGSPEED, " +
                "Z.MINCURRENT, " +
                "Z.MINGASFLOWRATE, " +
                "Z.MINHRTEMPERATURE, " +
                "Z.MINHRTIME, " +
                "Z.MINLINEENERGY, " +
                "Z.MINVOLTAGE, " +
                "Z.MINWELDINGSPEED, " +
                "Z.MINYLTEMPERATURE, " +
                "Z.MINYLTEMPERATUREREQUIREMENT, " +
                "Z.PROTECTIVEGAS, " +
                "Z.WELDINGFILLERMETALTYPE, " +
                "Z.WELDINGMETHOD " +
                "FROM DGMOMPTDGMOMGLLXWPS D " +
                "LEFT JOIN DGMOMPTDGMOMGLLXWPSMX Z ON D.ID = Z.PARENTID " +
                "WHERE D.MOMDATASTATE = 0 ");
        return sql;
    }
}
