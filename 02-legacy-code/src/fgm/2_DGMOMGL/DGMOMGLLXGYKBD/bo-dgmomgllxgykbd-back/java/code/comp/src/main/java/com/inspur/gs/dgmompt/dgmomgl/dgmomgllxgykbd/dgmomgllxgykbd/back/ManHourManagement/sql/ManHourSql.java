package com.inspur.gs.dgmompt.dgmomgl.dgmomgllxgykbd.dgmomgllxgykbd.back.ManHourManagement.sql;

public class ManHourSql {

    public static StringBuilder queryManHourSql() {
        StringBuilder sql = new StringBuilder("select ID,PROCESSESNAME from DGMOMPTDGMOMGLYJYGSDGX " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryManhourSql() {
        StringBuilder sql = new StringBuilder("select ID,MOMALLOCATOR,MOMALLOCATORID,MOMTOTALALLOCATION,MOMTEAMNAME,MOMTEAMID," +
                "MOMTOTALALLOCATEDMANHOUR,MOMALLOCATEPROCESS,MOMALLOCATEPROCESSID,MOMALLOCATIONMONTH from DGMOMPTDGMOMGLLXGSB " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryCountSql() {
        StringBuilder sql = new StringBuilder("select COUNT(1) from DGMOMPTDGMOMGLLXGSB " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryManHourDetailSql() {
        StringBuilder sql = new StringBuilder("select ID,PARENTID,MOMPARTORDERPLANID,MOMJOBNUMBER,MOMPARTDRAWINGNO,MOMALLOCATIONNUMBER,MOMALLOCATEDNUMBER," +
                "MOMUNALLOCATEDNUMBER,MOMALLOCATIONMANHOUR from DGMOMPTDGMOMGLLXGSMXB " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }
    public static StringBuilder queryManHourStaffSql() {
        StringBuilder sql = new StringBuilder("select ID,PARENTID,MOMUSERID,MOMUSERNAME,MOMALLOCATEDMANHOUR,MOMPROPORTION,MOMTEAMID,MOMTEAMNAME from DGMOMPTDGMOMGLLXRYGSB " +
                " where MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryTeamByProcessIdSql() {
        StringBuilder sql = new StringBuilder("select b.ID,b.MOMTEAMCODE,b.MOMTEAMNAME from DGMOMPTPROGROUPPERMX g LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b on g.TEAMGROUP = b.ID " +
                "where g.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryPartPlanSql() {
        StringBuilder sql = new StringBuilder("select ID as mompartorderplanid,MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER as mompartdrawingno,SSBJID from DGMOMPTDGMOMGLCLFSCGL " +
                " where hasdeleted='0' ");
        return sql;
    }

    public static StringBuilder queryPartPlanCountSql() {
        StringBuilder sql = new StringBuilder("select count(1) from DGMOMPTDGMOMGLCLFSCGL " +
                " where hasdeleted='0' ");
        return sql;
    }

    public static StringBuilder queryAllocationNumberSql() {
        StringBuilder sql = new StringBuilder("select sum(qty) from (SELECT DISTINCT co.ID AS id, co.qty AS qty " +
                " FROM " +
                " DGMOMPTcomponentOrder co, DGMOMPTGCJMSYMGCGL gcgl, DGMOMPTcomponentBatchOrder cbo, DGMOMPTDGMOMGLCLFSCGL po " +
                " WHERE " +
                " co.partOrderPlanId = po.ID  AND po.hasDeleted = '0'  AND co.MomWorkshopld = gcgl.ID AND co.ID = cbo.componentOrderId " +
                " AND gcgl.MomFactoryShortName = '102' AND cbo.hasIssued = '1' AND ( co.hasDeleted IS NULL OR co.hasDeleted = 0 ) " +
                " AND ( co.ljlb IN ( '管屏' ) OR ( co.ljlb IN ( '管件' ) AND co.componentDrawingNumber LIKE '%-0' ) )  " +
                "AND co.PARTORDERPLANID = ? )");
        return sql;
    }

    public static StringBuilder queryAllocatedNumberSql() {
        StringBuilder sql = new StringBuilder("select sum(MOMALLOCATIONNUMBER) from DGMOMPTDGMOMGLLXGSMXB " +
                " where MOMDATASTATE='0' and MOMPARTORDERPLANID = ?");
        return sql;
    }

    public static StringBuilder addManhourSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXGSB" +
                "(ID,VERSION,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMALLOCATOR,MOMALLOCATORID,MOMTOTALALLOCATION,MOMTEAMNAME,MOMTEAMID,MOMTOTALALLOCATEDMANHOUR,MOMALLOCATEPROCESS,MOMALLOCATEPROCESSID,MOMALLOCATIONMONTH) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder addManhourDetailSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXGSMXB" +
                "(ID,PARENTID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMPARTORDERPLANID,MOMJOBNUMBER,MOMPARTDRAWINGNO,MOMALLOCATIONNUMBER,MOMALLOCATEDNUMBER,MOMUNALLOCATEDNUMBER,MOMALLOCATIONMANHOUR) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder addManhourStaffSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXRYGSB" +
                "(ID,PARENTID,MOMDATASTATE,MOMLSABANDON,MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,WORKSHOPID," +
                "MOMUSERID,MOMUSERNAME,MOMALLOCATEDMANHOUR,MOMPROPORTION,MOMTEAMID,MOMTEAMNAME) " +
                "values (?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }
    public static StringBuilder queryProcessSql() {
        StringBuilder sql = new StringBuilder("select p.GXBM,p.GXMC,p.DJGS,p.GZL,p.HJGS,NVL(m.DISTRIBUTIONRATIO,1) as DISTRIBUTIONRATIO from DGMOMPTDGMOMPIPEPROCESSCARD p " +
                "INNER JOIN  DGMOMPTPROSASSOCIATIONMX m on p.GXBM = m.STANDARDPROCESSCODE and m.PARENTID = ? and m.MOMDATASTATE = '0'  " +
                "where p.SSBJGUID = ? ");
        return sql;
    }

    public static StringBuilder querySpecialProcessSql() {
        StringBuilder sql = new StringBuilder("select p.GXBM,p.GXMC,p.DJGS,p.GZL,p.HJGS from DGMOMPTDGMOMPIPEPROCESSCARD p where p.SSBJGUID = ? and p.GXBM = 'S132301210' ");
        return sql;
    }

    public static StringBuilder deleteManhourSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXGSB set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder deleteManhourDetailSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXGSMXB set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder deleteManhourStaffSql() {
        StringBuilder sql = new StringBuilder("update DGMOMPTDGMOMGLLXRYGSB set MOMDATASTATE = '1' ");
        return sql;
    }

    public static StringBuilder queryStaffDataSql() {
        StringBuilder sql = new StringBuilder("select r.ID,r.PARENTID,r.MOMTEAMID,r.MOMTEAMNAME,r.MOMUSERID,r.MOMUSERNAME,r.MOMALLOCATEDMANHOUR,r.MOMPROPORTION," +
                " g.MOMALLOCATEPROCESSID,g.MOMALLOCATEPROCESS,g.MOMALLOCATIONMONTH from DGMOMPTDGMOMGLLXRYGSB r " +
                " LEFT JOIN DGMOMPTDGMOMGLLXGSB g on g.ID = r.PARENTID " +
                " where r.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryStaffDataCountSql() {
        StringBuilder sql = new StringBuilder("select count(1) from DGMOMPTDGMOMGLLXRYGSB r " +
                " LEFT JOIN DGMOMPTDGMOMGLLXGSB g on g.ID = r.PARENTID " +
                " where r.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryStaffDataGroupSql() {
        StringBuilder sql = new StringBuilder("select RAWTOHEX(SYS_GUID()) as id,r.MOMTEAMID,r.MOMTEAMNAME,r.MOMUSERID,r.MOMUSERNAME,sum(r.MOMALLOCATEDMANHOUR) as MOMALLOCATEDMANHOUR,r.MOMPROPORTION," +
                " g.MOMALLOCATEPROCESSID,g.MOMALLOCATEPROCESS,g.MOMALLOCATIONMONTH from DGMOMPTDGMOMGLLXRYGSB r " +
                " LEFT JOIN DGMOMPTDGMOMGLLXGSB g on g.ID = r.PARENTID " +
                " where r.MOMDATASTATE = '0' ");
        return sql;
    }

    public static StringBuilder queryDetailSql() {
        StringBuilder sql = new StringBuilder("SELECT m.ID,m.MOMPARTORDERPLANID,m.MOMJOBNUMBER,m.MOMPARTDRAWINGNO,m.MOMALLOCATIONNUMBER,m.MOMALLOCATEDNUMBER,m.MOMUNALLOCATEDNUMBER,m.MOMALLOCATIONMANHOUR,r.MOMPROPORTION " +
                "FROM DGMOMPTDGMOMGLLXGSMXB m " +
                " LEFT JOIN DGMOMPTDGMOMGLLXRYGSB r on r.PARENTID = m.PARENTID " +
                " LEFT JOIN DGMOMPTDGMOMGLLXGSB g ON g.ID = r.PARENTID " +
                " WHERE " +
                " m.MOMDATASTATE = '0' ");
        return sql;
    }
}
