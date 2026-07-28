package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxryfzhx.dgmomgllxryfzhx.back.dgmomryfzxx.sql;

public class UserAssistInfoSql {

    public static StringBuilder queryUserSql() {
        StringBuilder sql = new StringBuilder(" select ID,CODE,NAME_CHS as NAME from GSPUSER where 1=1 ");
        return sql;
    }

    public static StringBuilder queryUserCountSql() {
        StringBuilder sql = new StringBuilder(" select count(1) from GSPUSER where 1=1 ");
        return sql;
    }

    public static StringBuilder saveUserAssistInfoSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXRYFZXX" +
                "(ID,CODE,NAME,REMARK,VERSION,WORKSHOPID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MOMESIGNATURE) " +
                "values (?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder queryUserAssistInfoSql() {
        StringBuilder sql = new StringBuilder(" select ry.ID,ry.CODE,ry.NAME,ry.REMARK,ry.MOMFACTORYID,ry.MOMFACTORYSHORTNAME,ry.MOMTYPEWORKID,ry.MOMTYPEWORKNAME,ry.MOMWAREHOUSEID,ry.MOMWAREHOUSENAME,ry.MOMESIGNATURE,z.MOMTEAMNAME,org.NAME_CHS " +
                " from DGMOMPTDGMOMGLLXRYFZXX  ry " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYXZBZGLRY br on (br.MOMEMPLOYEEID = ry.ID and br.MOMDATASTATE = '0')" +
                " LEFT JOIN DGMOMPTDGMOMGLHQYXZBZGL bz on bz.id = br.parentid " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL z on z.id = bz.MOMTEAMGROUPID LEFT JOIN GYLDG_GS_BFADMINORGANIZATION org on org.code = ry.WORKSHOPID " +
                " where ry.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryUserAssistInfoCountSql() {
        StringBuilder sql = new StringBuilder(" select count(1) from DGMOMPTDGMOMGLLXRYFZXX ry LEFT JOIN DGMOMPTDGMOMGLHQYXZBZGLRY br on (br.MOMEMPLOYEEID = ry.ID and br.MOMDATASTATE = '0')" +
                " where ry.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryHgzzSql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMSTEELSEALNUMBER,MOMQUALIFICATIONTYPE,MOMQUALIFICATIONPROJECT,TO_CHAR(MOMEXPIRATIONTIME,'yyyy-MM-dd') MOMEXPIRATIONTIME from DGMOMPTDGMOMGLLXHGZZ where MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder queryZjzzSql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMINSPECTIONTYPE,MOMTYPERANK,TO_CHAR(MOMEXPIRATIONTIME,'yyyy-MM-dd') MOMEXPIRATIONTIME,MOMCERTIFICATENUMBER from  DGMOMPTDGMOMGLLXZJZZ where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder updateUserAssistInfoSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXRYFZXX set MOMFACTORYID=?,MOMFACTORYSHORTNAME=?" +
                ",MOMTYPEWORKID=?,MOMTYPEWORKNAME=?,MOMWAREHOUSEID=?,MOMWAREHOUSENAME=?,MOMESIGNATURE=? where ID=? ");
        return sql;
    }

    public static StringBuilder updateBathUserAssistInfoSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXRYFZXX set MOMFACTORYID=?,MOMFACTORYSHORTNAME=?" +
                ",MOMTYPEWORKID=?,MOMTYPEWORKNAME=?,MOMWAREHOUSEID=?,MOMWAREHOUSENAME=? where ID=? ");
        return sql;
    }

    public static StringBuilder deleteHgzzSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXHGZZ set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder deleteZjzzSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXZJZZ set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder addHgzzSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXHGZZ" +
                "(ID,MOMSTEELSEALNUMBER,MOMQUALIFICATIONTYPE,MOMQUALIFICATIONPROJECT,MOMEXPIRATIONTIME,MOMUSERID" +
                ",VERSION,WORKSHOPID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateHgzzSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXHGZZ set MOMSTEELSEALNUMBER=?,MOMQUALIFICATIONTYPE=?" +
                ",MOMQUALIFICATIONPROJECT=?,MOMEXPIRATIONTIME=? where ID=?");
        return sql;
    }


    public static StringBuilder addZjzzSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXZJZZ" +
                "(ID,MOMCERTIFICATENUMBER,MOMINSPECTIONTYPE,MOMTYPERANK,MOMEXPIRATIONTIME,MOMUSERID" +
                ",VERSION,WORKSHOPID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateZjzzSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXZJZZ set MOMCERTIFICATENUMBER=?,MOMINSPECTIONTYPE=?" +
                ",MOMTYPERANK=?，MOMEXPIRATIONTIME=? where ID=? ");
        return sql;
    }

    public static StringBuilder queryFactorySql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMFACTORYCODE,MOMFACTORYSHORTNAME from DGMOMPTGCJMSYMGCGL where MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder queryFactoryCountSql() {
        StringBuilder sql = new StringBuilder(" select count(1) from DGMOMPTGCJMSYMGCGL where MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder queryTypeWorkSql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMTYPEWORKCODE,MOMTYPEWORKNAME from DGMOMPTDGMOMGLYJYGZWH where MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder queryTypeWorkCountSql() {
        StringBuilder sql = new StringBuilder(" select count(1) from DGMOMPTDGMOMGLYJYGZWH where MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder deleteUserAssistInfoSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXRYFZXX set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder queryWareHouseSql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMWAREHOUSECODE,MOMWAREHOUSENAME from DGMOMPTDGMOMGLLJJCKGLCKXX where MOMDATASTATE = '0'  ");
        return sql;
    }

}
