package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.GxGsPz;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

public class GxGsPzSql {

    public static StringBuilder queryGxGsPzList(GxGsPzBean gxGsPzBean) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   gxgspz.ID,   " +
                "   gxgspz.MOMBJSTYLE,   " +
                "   gxgspz.MOMLJSTYLE,   " +
                "   gxgspz.MOMPROCESSNO,   " +
                "   gxgspz.MOMPROCESSNAME    " +
                " FROM   " +
                "   DGMOMPTDGFGMGXGSYXPZ gxgspz    " +
                " WHERE   " +
                "   gxgspz.MOMDATASTATE = '0' ");
        //搜索条件;
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMBJSTYLE())) {
            sql.append(" and gxgspz.MOMBJSTYLE like '%" + gxGsPzBean.getMOMBJSTYLE() + "%'  ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMLJSTYLE())) {
            sql.append(" and gxgspz.MOMLJSTYLE like '%" + gxGsPzBean.getMOMLJSTYLE() + "%'   ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMPROCESSNO())) {
            sql.append(" and gxgspz.MOMPROCESSNO like '%" + gxGsPzBean.getMOMPROCESSNO() + "%'   ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMPROCESSNAME())) {
            sql.append(" and gxgspz.MOMPROCESSNAME like '%" + gxGsPzBean.getMOMPROCESSNAME() + "%'   ");
        }
        return sql;
    }

    public static StringBuilder jYqueryGxGsPzList(GxGsPzBean gxGsPzBean) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   gxgspz.ID,   " +
                "   gxgspz.MOMBJSTYLE,   " +
                "   gxgspz.MOMLJSTYLE,   " +
                "   gxgspz.MOMPROCESSNO,   " +
                "   gxgspz.MOMPROCESSNAME    " +
                " FROM   " +
                "   DGMOMPTDGFGMGXGSYXPZ gxgspz    " +
                " WHERE   " +
                "   gxgspz.MOMDATASTATE = '0' ");
        //搜索条件;
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMBJSTYLE())) {
            sql.append(" and gxgspz.MOMBJSTYLE = '" + gxGsPzBean.getMOMBJSTYLE() + "'  ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMLJSTYLE())) {
            sql.append(" and gxgspz.MOMLJSTYLE = '" + gxGsPzBean.getMOMLJSTYLE() + "'   ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMPROCESSNO())) {
            sql.append(" and gxgspz.MOMPROCESSNO = '" + gxGsPzBean.getMOMPROCESSNO() + "'   ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getMOMPROCESSNAME())) {
            sql.append(" and gxgspz.MOMPROCESSNAME = '" + gxGsPzBean.getMOMPROCESSNAME() + "'   ");
        }
        if (StringUtils.isNotEmpty(gxGsPzBean.getID())) {
            sql.append(" and gxgspz.id != '" + gxGsPzBean.getID() + "'   ");
        }

        return sql;
    }

    public static StringBuilder insertGxGsSql(GxGsPzBean gxGsPzBean) {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGFGMGXGSYXPZ " +
                " (ID,MOMBJSTYLE,MOMLJSTYLE,MOMPROCESSNO,MOMPROCESSNAME,MOMDATASTATE," +
                "  MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                "  values (?,?,?,?,?,?,?,?) ");
        return sql;
    }


    public static StringBuilder updateGxGsSql(GxGsPzBean gxGsPzBean) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMGXGSYXPZ set " +
                " MOMBJSTYLE = ?,MOMLJSTYLE = ?,MOMPROCESSNO = ?,MOMPROCESSNAME = ?," +
                " MOMCREATEEDIT_LASTCHANGEDBY = ?,MOMCREATEEDIT_LASTCHANGEDON = ? " +
                " where ID = ?  ");
        return sql;
    }


    public static StringBuilder deleteGxGsPz(String id) {
        StringBuilder sql = new StringBuilder(" update  DGMOMPTDGFGMGXGSYXPZ " +
                " set MOMDATASTATE = '1'" +
                "  where id in (" + StringUtils.conversionDataForIn(id) + ")   ");
        return sql;
    }


    public static StringBuilder deleteGxGsPzMx(String id) {
        StringBuilder sql = new StringBuilder(" update  DGMOMPTDGFGMGXGSYXPZMX " +
                " set MOMDATASTATE = '1'" +
                "  where pid in (" + StringUtils.conversionDataForIn(id) + ")   ");
        return sql;
    }


    public static StringBuilder queryGxGsPzMxListSQL(GxGsPzBean gxGsPzBean) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   pzmx.MOMCSBM,   " +
                "   pzmx.MOMCSMC,   " +
                "   pzmx.MOMCSSQL,   " +
                "   pzmx.ID,   " +
                "   pzmx.PID    " +
                " FROM   " +
                "   DGMOMPTDGFGMGXGSYXPZMX pzmx    " +
                " WHERE   " +
                "   pzmx.MOMDATASTATE = '0'    " +
                "   AND pzmx.PID = '" + gxGsPzBean.getID() + "' ");
        return sql;
    }

    public static StringBuilder jYqueryGxGsPzMxListSQL(GxGsPzMxBean gxGsPzMxBean) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   pzmx.MOMCSBM,   " +
                "   pzmx.MOMCSMC,   " +
                "   pzmx.MOMCSSQL,   " +
                "   pzmx.ID,   " +
                "   pzmx.PID    " +
                " FROM   " +
                "   DGMOMPTDGFGMGXGSYXPZMX pzmx    " +
                " WHERE   " +
                "   pzmx.MOMDATASTATE = '0'    " +
                "   AND pzmx.PID = '" + gxGsPzMxBean.getPID() + "' ");
        sql.append(" and pzmx.MOMCSBM = '" + gxGsPzMxBean.getMOMCSBM() + "' ");
        sql.append(" and pzmx.MOMCSMC = '" + gxGsPzMxBean.getMOMCSMC() + "'  ");
        if (StringUtils.isNotEmpty(gxGsPzMxBean.getID())) {
            sql.append(" and pzmx.id != '" + gxGsPzMxBean.getID() + "' ");
        }


        return sql;
    }


    public static StringBuilder insertGxGsMxSql(GxGsPzMxBean gxGsPzMxBean) {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGFGMGXGSYXPZMX " +
                " (ID,MOMCSBM,MOMCSMC,MOMCSSQL,MOMDATASTATE,PID,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
                " values " +
                " (?,?,?,?,?,?,?,?)");
        return sql;
    }


    public static StringBuilder updateGxGsMxSql(GxGsPzMxBean gxGsPzMxBean) {

        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMGXGSYXPZMX set " +
                " MOMCSBM = ?, MOMCSMC = ?,MOMCSSQL = ?," +
                " MOMCREATEEDIT_LASTCHANGEDBY = ?,MOMCREATEEDIT_LASTCHANGEDON = ? " +
                " where id = ? ");
        return sql;

    }


    public static StringBuilder deleteGxGsPzMx111(String id) {
        StringBuilder sql = new StringBuilder(" update  DGMOMPTDGFGMGXGSYXPZMX " +
                " set MOMDATASTATE = '1'" +
                "  where id in (" + StringUtils.conversionDataForIn(id) + ")   ");
        return sql;
    }

    public static StringBuilder findDispatchorderSql(GxGsPzMxBean gxGsPzMxBean) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  ORD.ID,  " +
                "  ORD.BATCHCOMPONENTORDERID,  " +
                "  ORD.JOBNUMBER,  " +
                "  ORD.PARTSDRAWINGNUMBER,  " +
                "  ORD.PROCESSNO,  " +
                "  ORD.PROCESSNAME,  " +
                "  SUBSTR( com.LJLB, 1, INSTR( com.LJLB, ';' ) - 1 ) AS MOMPARTSDRAWINGNAME,  " +
                "  BATCH.LJLB   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDER ORD  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL SCGL ON ORD.JOBNUMBER = SCGL.MOMJOBNUMBER   " +
                "  AND ORD.PARTSDRAWINGNUMBER = SCGL.MOMPARTSDRAWINGNUMBER  " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BATCH ON BATCH.ID = ORD.BATCHCOMPONENTORDERID  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.ssbjguid = SCGL.SSBJID   " +
                "  AND com.seqno = '0'   " +
                " WHERE  " +
                "  ORD.HASDELETED = '0'   " +
                "  AND SCGL.HASDELETED = '0'   " +
                "  AND BATCH.HASDELETED = '0'   " +
                "  AND ord.id = '" + gxGsPzMxBean.getID() + "' ");
        return sql;
    }

    public static StringBuilder queryGxGsPzMxListSQLByPgd(DispatchingOrder dispatchingOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    pzmx.MOMCSBM,    " +
                "    pzmx.MOMCSSQL     " +
                " FROM    " +
                "    DGMOMPTDGFGMGXGSYXPZMX pzmx    " +
                "    LEFT JOIN DGMOMPTDGFGMGXGSYXPZ pz ON pz.id = pzmx.PID     " +
                " WHERE    " +
                "    pzmx.MOMDATASTATE = '0'     " +
                "    AND pz.MOMDATASTATE = '0'     " +
//                "    AND pz.MOMBJSTYLE = '"+dispatchingOrder.getMOMPARTSDRAWINGNAME()+"'     " +
//                "    AND pz.MOMLJSTYLE = '"+dispatchingOrder.getLJLB()+"'     " +
                "    AND pz.MOMPROCESSNO = '" + dispatchingOrder.getPROCESSNO() + "' ");
        return sql;
    }


}
