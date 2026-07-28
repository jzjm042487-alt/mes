package com.yuejun.springboot.lj.flawDetectionExtendPlan.sql;

public enum FlawDetectionExtendPlanSql {
    getGYD("SELECT " +
            " pf.id, " +
            " mx.MOMSERIALNUMBER NO, " +
            " CONCAT(CONCAT(CONCAT( CONCAT(mx.MOMMATERIAL, CONCAT(mx.MOMSPECIFICATION, CONCAT( mx.MomLeftChamfer, mx.MomLength ))), mx.MomRightChamfer ), mx.MOMLEFTWELD), mx.MOMRIGHTWELD) SPELLINGFORM ," +
            "CONCAT(CONCAT(CONCAT( CONCAT(mx.MOMMATERIAL, CONCAT(mx.MOMSPECIFICATION, CONCAT( mx.MomRightChamfer, mx.MomLength ))), mx.MomLeftChamfer ), mx.MOMRIGHTWELD), mx.MOMLEFTWELD) SPELLINGFORMR " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID   " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'" +
            " and pf.MOMPLJLBID=(SELECT MOMPLJLBID from DGMOMPTDGMOMGLLXWLGLLJPFB WHERE ID=?) " +
            " ORDER BY id,to_number(MOMSERIALNUMBER) " +
            " "),
    getNos("SELECT  " +
            "  LISTAGG ( to_char( mx.MomSerialNumber ), '+' ) WITHIN GROUP ( ORDER BY pf.id, to_number(mx.MomSerialNumber) ) NOS   " +
            "FROM  " +
            "  DGMOMPTDGMOMGLLXWLGLLJPFB pf  " +
            "  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX mx ON mx.MOMDATASTATE = '0'   " +
            "WHERE  " +
            "  pf.id = mx.parentid   " +
            "  AND pf.id = ?   " +
            "GROUP BY  " +
            "  pf.id "  ),
    getGYDData("SELECT " +
            " CONCAT(CONCAT(CONCAT( CONCAT(mx.MOMMATERIAL, CONCAT(mx.MOMSPECIFICATION, CONCAT( mx.MomLeftChamfer, mx.MomLength ))), mx.MomRightChamfer ), mx.MOMLEFTWELD), mx.MOMRIGHTWELD) SPELLINGFORM " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf ON pf.id = mx.PARENTID   " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'" +
            " and pf.id=? " +
            " and mx.MOMSERIALNUMBER=? " +
            " "),
    selectGYD("SELECT " +
            " id  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDB  " +
            "WHERE " +
            " id in (select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND MOMDATASTATE = '0'  " ),
    insertGYDMX("INSERT INTO DGMOMPTDGMOMGLLJJGYDBMX ( id,MomSpellingId,MomNos,ParentID,  MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON,momdatastate,momqty,MomBy1) values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'0',?,?) "),
    insertGYD("INSERT INTO DGMOMPTDGMOMGLLJJGYDB(id,MomSpllingId,MomPartNo,MOMDATASTATE,MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON) VALUES(?,?,?,'0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'))"),
    updateGYDMX("update DGMOMPTDGMOMGLLJJGYDBMX set momqty=nvl(momqty,0)+? where parentid=?  "),
    selectTotalNumber("SELECT " +
            " sum(momrootnumber) " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx" +
            " left join  DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id=mx.MomSpellingId " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND mx.MOMDATASTATE = '0'" +
            " and pf.momdatastate='0'  " ),
    selectUseNumber("SELECT " +
            " sum(MomPlanQuantity) " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx" +
            " left join  DGMOMPTDGMOMGLLJSCZXJCBJH jh on jh.MomSpellingId=mx.MomSpellingId and jh.MomNos=mx.MomNos " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND mx.MOMDATASTATE = '0'" +
            " and jh.momdatastate='0'  " ),
    selectNos("SELECT " +
            " MomSpellingId,MomNos " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJGYDBMX mx" +
            " left join  DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id=mx.MomSpellingId " +
            "WHERE " +
            " parentid =(select parentid from DGMOMPTDGMOMGLLJJGYDBMX where  MomSpellingId=? and MomNos=?)  " +
            " AND mx.MOMDATASTATE = '0'" +
            " and pf.momdatastate='0'  " ),
    /**
     * 获取派工数量以及momby9字段
     */
    getDisQtyAndMomby9("select MOMBY9 MOMNOS,MOMPLANQUANTITY qty,momby1 momtype from DGMOMPTDGMOMGLLJSCZXJCBJH where MOMSPELLINGID=?  and MomMachineWeldType=? and momdatastate='0' and momby9 is not null " +
            " AND ( " +
            "  SUBSTR( MOMNOS, INSTR( MOMNOS, '(' ) + 1, INSTR( MOMNOS, ')' ) - INSTR( MOMNOS, '(' ) - 1 ) NOT LIKE '%' || ? || '%'  " +
            " OR SUBSTR( MOMNOS, INSTR( MOMNOS, '(' ) + 1, INSTR( MOMNOS, ')' ) - INSTR( MOMNOS, '(' ) - 1 ) IS NULL  " +
            " )   ");

    private String sqlValue;

    FlawDetectionExtendPlanSql(String sqlValue) {
        this.sqlValue = sqlValue;
    }

    public String getSqlValue() {
        return sqlValue;
    }

    public void setSqlValue(String sqlValue) {
        this.sqlValue = sqlValue;
    }
}
