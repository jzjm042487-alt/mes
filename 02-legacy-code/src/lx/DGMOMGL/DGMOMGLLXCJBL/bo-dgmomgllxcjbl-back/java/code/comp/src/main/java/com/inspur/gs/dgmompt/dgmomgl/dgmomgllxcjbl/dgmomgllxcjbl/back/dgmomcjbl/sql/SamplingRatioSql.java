package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxcjbl.dgmomgllxcjbl.back.dgmomcjbl.utils.StringUtils;

public class SamplingRatioSql {

    public static StringBuilder queryStandarProcessSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMPROCESSCODE,MOMPROCESSNAME,MOMPROCESSCONTENT from DGMOMPTDGYJYSTANDARDPROCESS where MOMDATASTATE = '0'");
        return sql;
    }

    public static StringBuilder queryFactorySql() {
        StringBuilder sql = new StringBuilder(" select ID,MOMFACTORYCODE,MOMFACTORYSHORTNAME from DGMOMPTGCJMSYMGCGL where MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder saveSamplingRatioSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXCJBL" +
                "(ID,VERSION,MOMPROCESSID,MOMPROCESSCODE,MOMPROCESSNAME,MOMFACTORYID,MOMSAMPLINGRATIO,WORKSHOPID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateSamplingRatioSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXCJBL set MOMPROCESSID=?,MOMPROCESSCODE=?,MOMPROCESSNAME=?,MOMFACTORYID=?,MOMSAMPLINGRATIO=?" +
                ",MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=? where ID=? ");
        return sql;
    }

    public static StringBuilder querySamplingRatioSql() {
        StringBuilder sql = new StringBuilder("SELECT cj.ID,cj.MOMPROCESSID,cj.MOMPROCESSCODE,cj.MOMPROCESSNAME,sp.MOMPROCESSCONTENT" +
                ",cj.MOMFACTORYID,gc.MOMFACTORYSHORTNAME,cj.MOMSAMPLINGRATIO FROM DGMOMPTDGMOMGLLXCJBL cj ");
        sql.append(" LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS sp on sp.ID = cj.MOMPROCESSID ");
        sql.append(" LEFT JOIN DGMOMPTGCJMSYMGCGL gc on gc.ID = cj.MOMFACTORYID ");
        sql.append(" WHERE cj.MOMDATASTATE = '0' ");

        return sql;
    }

    public static StringBuilder querySamplingRatioCount(String searchValue) {
        StringBuilder sql = new StringBuilder("SELECT count(1) FROM DGMOMPTDGMOMGLLXCJBL cj ");
        sql.append(" WHERE cj.MOMDATASTATE = '0' ");
        if(StringUtils.isNotEmpty(searchValue)){
            sql.append(" and (cj.MOMPROCESSCODE like '%" + searchValue + "%'");
            sql.append(" or cj.MOMPROCESSNAME like '%" + searchValue + "%' )");
        }
        return sql;
    }

    public static StringBuilder deleteSamplingRatioSql(String ids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXCJBL set MOMDATASTATE = '1' ");
        sql.append(" where ID in (" + StringUtils.conversionDataForIn(ids)+ ")");
        return sql;
    }
}
