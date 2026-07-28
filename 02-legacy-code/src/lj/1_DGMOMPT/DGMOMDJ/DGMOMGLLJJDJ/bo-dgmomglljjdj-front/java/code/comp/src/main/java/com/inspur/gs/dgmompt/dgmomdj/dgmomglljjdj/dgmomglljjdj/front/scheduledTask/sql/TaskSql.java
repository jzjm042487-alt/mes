package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.sql;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/17$
 * @see
 */
public class TaskSql {
    //-------------------------------------------------------------------
    /**
     * 查询标书接收表数据
     */
    public static final String queryData = "SELECT DISTINCT " +
            " RFQCODE momBidNumber " +
            "FROM " +
            " DGMOMPTDGMOMGLXMBSJSB sb " +
            "WHERE " +
            " NOT EXISTS (SELECT 1 FROM DGMOMPTDGMOMGLLJJSCZXBSPZ pz WHERE pz.MOMBIDNUMBER=sb.RFQCODE) and ROWNUM<=1000 ";
    public static final String queryManufacturerSql = "select DISTINCT suppliername momManufacturer from DGMOMPTDGMOMGLXMBSJSB where RFQCODE='%s'";
//------------------------------------------------------------------------
    /**
     * 查询车间标准体系表数据
     */
    public static final String queryWorkShopData = "SELECT id,Bztx,Fcmc from DGMOMPTDGMOMGLLJCJBZTXB where momdatastate='0' ";
    public static final String updateDataStatusSql = "update DGMOMPTDGMOMGLLJCJBZTXB set momHasDetails='1' where id=? ";
    public static final String addDetailDataSql = "INSERT INTO DGMOMPTDGMOMGLRYHGZZB " +
            "(ID, BZTX, GYH, HGXM, HJFF, MOMDATASTATE, PARENTID, QZRQ, SQRQ, XMDH, YGBH, ZSBH, ZSYXQ,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON) " +
            "VALUES (?, ?, ?, ?, ?, '0', ?, ?, ?, ?, ?, ?, ?,?,SYSDATE)";
    public static final String addFJSql="insert into DGMOMPTDGMOMGLRYHGZZFJB (ID,fileName,fileBase64,MomDataState,ParentID) values(?,?,?,'0',?)";
    public static final String deleteDetailDataSql = "update DGMOMPTDGMOMGLRYHGZZB set momdatastate='1' where parentid=? ";
    public static final String deleteFJSql="update DGMOMPTDGMOMGLRYHGZZFJB set momdatastate='1' where parentid in ( select id from DGMOMPTDGMOMGLRYHGZZB where parentid=? and momdatastate='0') ";
//------------------------------------------------------------------------
    /**
     * 查询齐套数据
     */
    public static final String queryCompleteSetData = "SELECT DISTINCT " +
            " er.id, " +
            " er.jobnumber, " +
            " er.qty, " +
            " er.MATERIALID, " +
            " er.MOMCREATEEDIT_CREATEDON, " +
            "CASE " +
            " WHEN EXISTS ( " +
            " SELECT " +
            " 1  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            " JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
            " AND gxmx.MOMDATASTATE = '0' " +
            " JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID  " +
            " AND pr.MOMDATASTATE = '0'  " +
            " WHERE " +
            " gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND gxgl.MOMPROCESSNAME = '机加'  " +
            " AND pr.MOMPROCESSCODE = dis.processno  " +
            " ) THEN " +
            " '机加'  " +
            " WHEN EXISTS ( " +
            " SELECT " +
            " 1  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            " JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
            " AND gxmx.MOMDATASTATE = '0' " +
            " JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID  " +
            " AND pr.MOMDATASTATE = '0'  " +
            " WHERE " +
            " gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND gxgl.MOMPROCESSNAME = '备料'  " +
            " AND pr.MOMPROCESSCODE = dis.processno  " +
            " ) THEN " +
            " '备料' ELSE '无'  " +
            " END AS processType  " +
            " FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel ON rel.COMPONENTORDERID = er.id " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id = rel.BATCHORDERID  " +
            " AND bat.HASDELETED = '0' " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
            " AND dis.HASDELETED = '0'  " +
            " WHERE " +
            " er.hasdeleted = '0'  " +
            " AND er.ljlb106 IS NULL  " +
            " AND er.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND EXISTS ( " +
            " SELECT " +
            " 1  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            " JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
            " AND gxmx.MOMDATASTATE = '0' " +
            " JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID  " +
            " AND pr.MOMDATASTATE = '0'  " +
            " WHERE " +
            " gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND ( gxgl.MOMPROCESSNAME = '备料' OR gxgl.MOMPROCESSNAME = '机加' )  " +
            " AND pr.MOMPROCESSCODE = dis.processno  " +
            " )  ";
    /**
     * 查询零件类别有值，未齐套的数据
     */
    public static final String queryPartTypeData = "SELECT\n" +
            "\tid, jobnumber,COMPONENTDRAWINGNUMBER,qty,COMPONENTDRAWINGCODE,processType\n" +
            "FROM(\n" +
            "SELECT DISTINCT\n" +
            "\ter.id,\n" +
            "\ter.jobnumber,\n" +
            "\ter.COMPONENTDRAWINGNUMBER,\n" +
            "\ter.qty,\n" +
            "\ter.COMPONENTDRAWINGCODE,\n" +
            "\ter.MOMCREATEEDIT_CREATEDON,\n" +
            "\ter.ljlb106 AS processType \n" +
            "FROM\n" +
            "\tDGMOMPTCOMPONENTORDER er \n" +
            "WHERE\n" +
            "\ter.hasdeleted = '0' \n" +
            "\tAND er.ljlb106 IS NOT NULL \n" +
            "\tAND ( er.sfqt IS NULL OR er.sfqt = '0' ) \n" +
            "\tAND er.MOMWORKSHOPLD = '3192aa47-9441-44ad-b494-87a3d17d3c9a' \n" +
            "ORDER BY\n" +
            "\ter.MOMCREATEEDIT_CREATEDON DESC \n" +
            "\t) \n" ;
//            "WHERE\n" +
//            "\tROWNUM <= 1000";
    /**
     * 查询备料计划表数据
     */
    public static final String queryBLJHData = "SELECT " +
            " id,MOMBLQTY - nvl( momqtqty, 0 ) qty  " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBLB106  " +
            "WHERE " +
            " MOMDATASTATE = '0'  " +
            " AND nvl( momqtqty, 0 ) < MOMBLQTY  " +
            " AND MOMCOMPDRAWNO = ? " +
            " AND MOMCOMPCODE=? " +
            " AND MOMJOBNUMBER = ?" +
            " AND MOMTYPE = ? ";
    public static final String updateBlDataSql = "update DGMOMPTDGMOMGLLJJSCZXBLB106 set momqtqty=nvl(momqtqty,0)+? where id=? " ;
    public static final String updateCompLJLBSql = "update DGMOMPTCOMPONENTORDER set ljlb106=?,sfqt='0' where id=? " ;
    public static final String updateCompStatusSql = "update DGMOMPTCOMPONENTORDER set sfqt='1' where id=? " ;
//------------------------------------------------------------------------
}
