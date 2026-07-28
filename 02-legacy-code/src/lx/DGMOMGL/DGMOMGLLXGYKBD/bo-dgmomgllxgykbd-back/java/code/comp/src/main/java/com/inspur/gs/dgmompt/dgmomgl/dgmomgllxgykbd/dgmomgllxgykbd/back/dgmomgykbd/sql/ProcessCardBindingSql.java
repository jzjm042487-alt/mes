package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.dgmomgykbd.sql;


import com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.utils.StringUtils;

public class ProcessCardBindingSql {

    public static StringBuilder queryComponentSql103() {
//        gy.ID,gy.momfilennmber,
        StringBuilder sql = new StringBuilder("select c.ID as momcomponentid,c.DRAWING as momcomponentdrawingno,c.SSBJGUID as ssbjid,c2.DRAWING as mompartdrawingno,c.COMPNAME from DGMOMPTDGFGMCOMPONENT c" +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT c2 on c.SSBJGUID = c2.SSBJGUID and c2.SEQNO = '0' " +
//                " LEFT JOIN DGMOMPTDGMOMGLLXGYKBD gy on gy.Momcomponentid = c.ID " +
                " where c.SSBJGUID = ? and c.ISDELETE = '0'  and c.MRL = '装配件' and (c.PLMNAME like '%管屏%' or c.PLMNAME like '%管件%')  " +      // or c.PLMNAME like '%管组%'
                " order by c.SEQNO ASC ");
        return sql;
    }

    public static StringBuilder queryBindingedSql() {
        StringBuilder sql = new StringBuilder("select c.ID as momcomponentid,c.DRAWING as momcomponentdrawingno,c.SSBJGUID as ssbjid,c2.DRAWING as mompartdrawingno,gy.ID,gy.momfilennmber,c.COMPNAME from DGMOMPTDGFGMCOMPONENT c" +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT c2 on c.SSBJGUID = c2.SSBJGUID and c2.SEQNO = '0' " +
                " LEFT JOIN DGMOMPTDGMOMGLLXGYKBD gy on gy.Momcomponentid = c.ID " +
                " where c.SSBJGUID = ? and c.ISDELETE = '0' and gy.MOMDATASTATE = '0' " +
                " order by c.SEQNO ASC ");
        return sql;
    }
    public static StringBuilder queryComponentSql102() {
        StringBuilder sql = new StringBuilder("select c.ID as momcomponentid,c.DRAWING as momcomponentdrawingno,c.SSBJGUID as ssbjid,c2.DRAWING as mompartdrawingno,c.COMPNAME from DGMOMPTDGFGMCOMPONENT c" +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT c2 on c.SSBJGUID = c2.SSBJGUID and c2.SEQNO = '0' " +
//                " LEFT JOIN DGMOMPTDGMOMGLLXGYKBD gy on gy.Momcomponentid = c.ID " +
                " where c.SSBJGUID = ? and c.ISDELETE = '0' and and c.LJLB = '管屏' " +
                " order by c.SEQNO ASC ");
        return sql;
    }

    public static StringBuilder querySsbjidSql(String mompartdrawingno,String ssbjid) {
        StringBuilder sql = new StringBuilder("SELECT SSBJGUID,FARM FROM" +
                " ( SELECT c.SSBJGUID,SUBSTR( FARM, 1, 3 ) as FARM, row_number () over ( PARTITION BY DRAWING ORDER BY SSBJBB DESC   ) rn FROM DGMOMPTDGFGMCOMPONENT c " );
        if(StringUtils.isEmpty(ssbjid)){
            sql.append("where DRAWING = '" + mompartdrawingno + "'");
        }else{
            sql.append("where c.SSBJGUID = '" + ssbjid + "'");
        }
        sql.append(" and SEQNO = '0' and ISDELETE = '0' ) t1 WHERE rn = 1 ");
        return sql;
    }

    public static StringBuilder saveProcessCardBindingSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXGYKBD" +
                "(ID,VERSION,SSBJID,MOMPARTDRAWINGNO,MOMCOMPONENTID,MOMCOMPONENTDRAWINGNO,MOMFILENNMBER,WORKSHOPID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateProcessCardBindingSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXGYKBD set MOMFILENNMBER=?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=?,SSBJID=?,MOMCOMPONENTID=? where ID=? ");
        return sql;
    }

    public static StringBuilder queryBindingSumList(String mompartdrawingno) {
        StringBuilder sql = new StringBuilder("select gy.SSBJID,gy.MOMPARTDRAWINGNO,c.SSBJBB from DGMOMPTDGMOMGLLXGYKBD gy ");
        sql.append(" LEFT JOIN DGMOMPTDGFGMCOMPONENT c on c.SSBJGUID = gy.SSBJID ");
        sql.append(" where gy.MOMDATASTATE = '0' ");
        if(StringUtils.isNotEmpty(mompartdrawingno)){
            sql.append(" and gy.MOMPARTDRAWINGNO like '%" + mompartdrawingno + "%'");
        }
        sql.append(" group by gy.SSBJID,gy.MOMPARTDRAWINGNO,c.SSBJBB  ");
        sql.append(" order by gy.MOMPARTDRAWINGNO ASC ");
        return sql;
    }

    public static StringBuilder queryBindingSumCount(String mompartdrawingno) {
        StringBuilder sql = new StringBuilder("select count(DISTINCT SSBJID) from DGMOMPTDGMOMGLLXGYKBD where MOMDATASTATE = '0' ");
        if(StringUtils.isNotEmpty(mompartdrawingno)){
            sql.append(" and MOMPARTDRAWINGNO like '%" + mompartdrawingno + "%'");
        }
//        sql.append(" group by SSBJID,MOMPARTDRAWINGNO  ");
        return sql;
    }

    public static StringBuilder queryGpCount() {
        StringBuilder sql = new StringBuilder("select count(1) from  DGMOMPTDGFGMCOMPONENT ");
        sql.append(" where SSBJGUID = ? and ISDELETE = '0' and MRL = '装配件' and (PLMNAME like '%管屏%' or PLMNAME like '%管件%' )" );  // or c.PLMNAME like '%管组%')
        return sql;
    }
    public static StringBuilder queryMaintainedCount() {
        StringBuilder sql = new StringBuilder("select count(1) from  DGMOMPTDGMOMGLLXGYKBD  ");
        sql.append(" where SSBJID = ? and MOMDATASTATE = '0' " );
        return sql;
    }

    public static StringBuilder queryBindingList() {
        StringBuilder sql = new StringBuilder("select gy.ID,gy.SSBJID,gy.MOMPARTDRAWINGNO,gy.MOMCOMPONENTID,gy.MOMCOMPONENTDRAWINGNO,gy.MOMFILENNMBER" +
                ",gy.WORKSHOPID,gy.MOMCREATEEDIT_CREATEDBY,TO_CHAR(gy.MOMCREATEEDIT_CREATEDON, 'YYYY-MM-DD HH24:MI:SS') as CREATEDON" +
                ",gy.MOMCREATEEDIT_LASTCHANGEDBY,TO_CHAR(gy.MOMCREATEEDIT_LASTCHANGEDON, 'YYYY-MM-DD HH24:MI:SS') as LASTCHANGEDON,c.COMPNAME from DGMOMPTDGMOMGLLXGYKBD gy " +
                " INNER JOIN DGMOMPTDGFGMCOMPONENT c on c.ID = gy.MOMCOMPONENTID " +
                " where gy.MOMDATASTATE = '0' ");
        sql.append(" and gy.SSBJID =? ");
//        sql.append(" order by MOMCOMPONENTDRAWINGNO ASC ");
//        sql.append(" order by TO_NUMBER(c.SEQNO) ASC ");
        sql.append(" order by c.SEQNO ASC ");
        return sql;
    }

    public static StringBuilder deleteProcessCardBindingSql(String ssbjids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXGYKBD set MOMDATASTATE = '1' ");
        sql.append(" where SSBJID in (" + StringUtils.conversionDataForIn(ssbjids)+ ")");
        return sql;
    }

    public static StringBuilder updateComponentidSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXGYKBD set MOMCOMPONENTID=?,SSBJID=?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=? where ID=? ");
        return sql;
    }

    public static StringBuilder updateSsbjidSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXGYKBD set SSBJID=?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=? ");
        sql.append("where SSBJID =? ");
        return sql;
    }
}
