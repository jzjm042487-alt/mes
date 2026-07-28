package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.sap;

public class SapSql {


    public static StringBuilder findBjDdInfoSql(String aufnr) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   BJDD.ID,   " +
                "   BJDD.AUFNR   " +
                "FROM   " +
                "   DGMOMPTDGMOMGLFGMBJDDZB bjdd    " +
                "WHERE   " +
                "   bjdd.MOMDATASTATE = 0    " +
                "   AND bjdd.AUFNR = '"+aufnr+"' ");
        return sql;
    }

    public static StringBuilder saveZBsql() {
        StringBuilder sql = new StringBuilder("insert into DGMOMPTDGMOMGLFGMBJDDZB (" +
                "ID,   " +
                "AUFNR,   " +
                "AUFART,   " +
                "WERKS,   " +
                "CY_SEQNR,   " +
                "MATNR,   " +
                "MAKTX,   " +
                "GAMNG,   " +
                "GMEIN,   " +
                "PROJN,   " +
                "GSTRP,   " +
                "GLTRP,   " +
                "MOMCREATEEDIT_CREATEDON,   " +
                "MOMDATASTATE" +
                "" +
                ") " +
                " VALUES " +
                "(?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder saveMXsql() {
        StringBuilder sql = new StringBuilder("insert into DGMOMPTDGMOMGLFGMBJDDMX (" +
                "ID,   " +
                "BJDDZBID,   " +
                "POSNR,   " +
                "MATNR,   " +
                "MAKTX,   " +
                "BDMNG,   " +
                "MEINS,   " +
                "MOMCREATEEDIT_CREATEDON,   " +
                "MOMDATASTATE,DUMPS   " +
                ") " +
                "VALUES " +
                "(?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateZbStat(DgMomptdgmomglfgmbjddzb instance) {
        StringBuilder sql = new StringBuilder(" update  DGMOMPTDGMOMGLFGMBJDDZB " +
                " set " +
                " STAT=?," +
                " MOMDATASTATE=? " +
                " where " +
                " AUFNR = ? and MOMDATASTATE = 0   ");
        return sql;
    }

    public static StringBuilder deleteMX(String id) {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLFGMBJDDMX " +
                " set MOMDATASTATE='1' " +
                " where BJDDZBID = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder findBjDDReportWorkDetails(BjDDReportWorkDetails bjDDReportWorkDetails) {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "  dis.MOMWORKSHOPLD AS WERKS,  " +
                "  SUM( dis.FINISHEDNUM ) AS LMNGA,  " +
                "  dis.MOMWORKSHOPLD AS ARBPL,  " +
                "  SUM( dis.BASETOTALMANHOUR ) AS VGW01,  " +
                "  'H' AS VGE01,  " +
                "  SUM( dis.BASETOTALMANHOUR ) AS VGW02,  " +
                "  'H' AS VGE02," +
                "  max(dis.JOBNUMBER) as JOBNUMBER," +
                "  max(dis.PARTSDRAWINGNUMBER) as  PARTSDRAWINGNUMBER   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDER dis   " +
                " WHERE  " +
                "  dis.PARTORDERPLANID = '"+bjDDReportWorkDetails.getPARTORDERPLANID()+"'   " +
                " GROUP BY  " +
                "  dis.MOMWORKSHOPLD");
        return sql;
    }

    public static StringBuilder findBjDDReportWorkDetailsWXWW(BjDDReportWorkDetails bjDDReportWorkDetails) {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "  dis.MOMWORKSHOPLD AS WERKS,  " +
                "  SUM( dis.FINISHEDNUM ) AS LMNGA,  " +
                "  dis.MOMWORKSHOPLD AS ARBPL,  " +
                "  TO_CHAR(SUM( dis.BASETOTALMANHOUR )) AS VGW01,  " +
                "  'H' AS VGE01,  " +
                "  TO_CHAR(SUM( dis.BASETOTALMANHOUR )) AS VGW02,  " +
                "  'H' AS VGE02," +
                "  max(dis.JOBNUMBER) as JOBNUMBER," +
                "  max(dis.PARTSDRAWINGNUMBER) as  PARTSDRAWINGNUMBER   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDER dis   " +
                " WHERE  " +
                "  dis.PARTORDERPLANID = '"+bjDDReportWorkDetails.getPARTORDERPLANID()+"'   " +
                " GROUP BY  " +
                "  dis.MOMWORKSHOPLD");
        return sql;
    }

    public static StringBuilder deleteBjddZbSql(String id) {
        StringBuilder sql = new StringBuilder(" UPDATE  DGMOMPTDGMOMGLFGMBJDDZB " +
                " set " +
                " MOMDATASTATE = '1'  " +
                " where " +
                " id = '"+id+"'   ");
        return sql;
    }

    public static StringBuilder deleteBjddMxSql(String id) {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLFGMBJDDMX " +
                " set MOMDATASTATE='1' " +
                " where BJDDZBID = '"+id+"'  ");
        return sql;
    }
}
