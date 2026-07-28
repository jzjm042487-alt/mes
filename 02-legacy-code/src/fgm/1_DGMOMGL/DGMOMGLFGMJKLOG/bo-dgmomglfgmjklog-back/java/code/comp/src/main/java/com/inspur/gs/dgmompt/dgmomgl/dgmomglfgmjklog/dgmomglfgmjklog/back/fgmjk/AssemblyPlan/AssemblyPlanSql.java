package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan.DgMomZzmKc;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.FixedWelding.DgMomBgRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;


public class AssemblyPlanSql {


    public static StringBuilder queryComponentBatchOrderSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    com.DRAWING,    " +
                "    com.COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.momby5,ljdd.momby6," +
                "    ljdd.MATERIAL as MOMMATERIALQUALITY ,ljdd.SPECIFICATION as SPECIFICATION,bjjh.MOMWORKSHOPLD as WORKSHOPLD, " +
                "    ord.id as COMPONENTORDERIDS," +
                "    ord.ASSEMBLYTRANSFER    " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0 AND ord.COMPONENTTYPE = 0     " +
                "    AND com.ISDELETE = 0     " +
//              "    AND (ljdd.MOMWORKSHOPLD = '4475f84f-4555-45c7-b063-d36e6aedfc47' OR  bjjh.MOMPARTSDRAWINGNUMBER = '192N2421MX')     " +
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' "+
                "    AND ljdd.SECTIONSTATUS = 1 "+
                "     ");
        //搜索条件;
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getID())){
            sql.append(" and ljdd.ID = '"+dgMomComponentBatchOrder.getID()+"'  ");
        }
        //下发状态;
        if(!StringUtils.isNull(dgMomComponentBatchOrder.getGPXFSTAUE())){
            if(dgMomComponentBatchOrder.getGPXFSTAUE().intValue() == 0){
                sql.append(" and ljdd.MOMBY5 IS NULL ");
            }else{
                sql.append(" and ljdd.MOMBY5 IS NOT NULL ");
            }
        }
//        //工号；
//        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMJOBNUMBER())){
//            sql.append(" and bjjh.MOMJOBNUMBER like '%"+dgMomComponentBatchOrder.getMOMJOBNUMBER()+"%'  ");
//        }
//        //部件号；
//        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER())){
//            sql.append(" and bjjh.MOMPARTSDRAWINGNUMBER like '%"+dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER()+"%'  ");
//        }

        //部件ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'  ");
        }

        //零件图号；
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getDRAWING())){
            sql.append(" and com.DRAWING like '%"+dgMomComponentBatchOrder.getDRAWING()+"%'  ");
        }
        //生产状态
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())){
            sql.append(" and ljdd.ORDERSTATUS = '"+dgMomComponentBatchOrder.getPRODUCTIONSTATUS()+"'  ");
        }
        //班组信息
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMTEAMNAME())){
            sql.append(" and ljdd.WORKGROUPID = '"+dgMomComponentBatchOrder.getMOMTEAMNAME()+"'  ");
        }
        //时间搜索
        //计划开始
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHBEGINDATE1())){
            sql.append(" and ljdd.BEGINDATE >= '"+dgMomComponentBatchOrder.getSEARCHBEGINDATE1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHBEGINDATE2())){
            sql.append(" and ljdd.BEGINDATE <= '"+dgMomComponentBatchOrder.getSEARCHBEGINDATE2()+"'  ");
        }
        //计划结束
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHENDDATE1())){
            sql.append(" and ljdd.ENDDATE >= '"+dgMomComponentBatchOrder.getSEARCHENDDATE1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHENDDATE2())){
            sql.append(" and ljdd.ENDDATE <= '"+dgMomComponentBatchOrder.getSEARCHENDDATE2()+"'  ");
        }
        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ");

        return sql;
    }



    public static StringBuilder queryComponentBatchOrderSqlWGDJH(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    com.DRAWING,    " +
                "    com.COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS,ljdd.momby5,ljdd.momby6     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0 AND ord.COMPONENTTYPE = 0     " +
                "    AND com.ISDELETE = 0     " +
//              "    AND (ljdd.MOMWORKSHOPLD = '4475f84f-4555-45c7-b063-d36e6aedfc47' OR  bjjh.MOMPARTSDRAWINGNUMBER = '192N2421MX')     " +
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' "+
//                "  AND ljdd.SECTIONSTATUS = 1 "+
                "     ");
        //搜索条件;
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getID())){
            sql.append(" and ljdd.ID = '"+dgMomComponentBatchOrder.getID()+"'  ");
        }
//        //下发状态;
//        if(!StringUtils.isNull(dgMomComponentBatchOrder.getGPXFSTAUE())){
//            if(dgMomComponentBatchOrder.getGPXFSTAUE().intValue() == 0){
//                sql.append(" and ljdd.MOMBY5 IS NULL ");
//            }else{
//                sql.append(" and ljdd.MOMBY5 IS NOT NULL ");
//            }
//        }
//        //工号；
//        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMJOBNUMBER())){
//            sql.append(" and bjjh.MOMJOBNUMBER like '%"+dgMomComponentBatchOrder.getMOMJOBNUMBER()+"%'  ");
//        }
//        //部件号；
//        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER())){
//            sql.append(" and bjjh.MOMPARTSDRAWINGNUMBER like '%"+dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER()+"%'  ");
//        }

        //部件ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'  ");
        }

        //零件图号；
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getDRAWING())){
            sql.append(" and com.DRAWING like '%"+dgMomComponentBatchOrder.getDRAWING()+"%'  ");
        }
        //生产状态
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())){
            sql.append(" and ljdd.ORDERSTATUS = '"+dgMomComponentBatchOrder.getPRODUCTIONSTATUS()+"'  ");
        }
        //班组信息
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMTEAMNAME())){
            sql.append(" and ljdd.WORKGROUPID = '"+dgMomComponentBatchOrder.getMOMTEAMNAME()+"'  ");
        }
        //时间搜索
        //计划开始
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHBEGINDATE1())){
            sql.append(" and ljdd.BEGINDATE >= '"+dgMomComponentBatchOrder.getSEARCHBEGINDATE1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHBEGINDATE2())){
            sql.append(" and ljdd.BEGINDATE <= '"+dgMomComponentBatchOrder.getSEARCHBEGINDATE2()+"'  ");
        }
        //计划结束
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHENDDATE1())){
            sql.append(" and ljdd.ENDDATE >= '"+dgMomComponentBatchOrder.getSEARCHENDDATE1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHENDDATE2())){
            sql.append(" and ljdd.ENDDATE <= '"+dgMomComponentBatchOrder.getSEARCHENDDATE2()+"'  ");
        }
        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ");

        return sql;
    }



    public static StringBuilder queryComponentBatchOrderSql1(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    com.DRAWING,    " +
                "    com.COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0     " +
                "    AND com.ISDELETE = 0  AND ord.COMPONENTTYPE = 0   " +
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' "+
                "     ");
        //搜索条件;
        //下发状态;
        if(!StringUtils.isNull(dgMomComponentBatchOrder.getGPXFSTAUE())){
            if(dgMomComponentBatchOrder.getGPXFSTAUE().intValue() == 0){
                sql.append(" and ljdd.MOMBY5 IS NULL ");
            }else{
                sql.append(" and ljdd.MOMBY5 IS NOT NULL ");
            }
        }
        //部件ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'  ");
        }
        //生产状态
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())){
            sql.append(" and ljdd.ORDERSTATUS IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())+")");
        }
        return sql;
    }

    public static StringBuilder queryComponentBatchOrderSqlF1(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
//                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
//                "    ljdd.FINISHQTY,    " +
//                "    ljdd.BEGINDATE,    " +
//                "    ljdd.ENDDATE,    " +
//                "    bjjh.MOMJOBNUMBER,    " +
//                "    bjjh.MOMPROJECTNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
//                "    com.DRAWING,    " +
//                "    com.COMPNAME,    " +
//                "    ljdd.PARTTYPEID,    " +
//                "    ljdd.TUBEPANEL,    " +
//                "    ljdd.WORKGROUPID,    " +
//                "    ljdd.TUBEPANELLV,    " +
//                "    ljdd.COMPONENTGID,    " +
//                "    ljdd.PARTORDERPLANID,    " +
//                "    bzgl.MOMTEAMNAME,    " +
//                "    bjlx.MOMGRADE,    " +
//                "    gplx.MOMGRADE AS gplx,    " +
//                "    gpdj.MOMTEMPLATENAME,    " +
                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
//                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
//                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
//                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = '0'     " +
//                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
//                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
//                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
//                "    AND bjjh.HASDELETED = 0     " +
//                "    AND com.ISDELETE = '0'  " +
                " AND ord.COMPONENTTYPE = '0'   " +
//                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND ord.COMPONENTDRAWINGNAME LIKE '%管屏%' "+
                "     ");
        //搜索条件;
        //下发状态;
        if(!StringUtils.isNull(dgMomComponentBatchOrder.getGPXFSTAUE())){
            if(dgMomComponentBatchOrder.getGPXFSTAUE().intValue() == 0){
                sql.append(" and ljdd.MOMBY5 IS NULL ");
            }else{
                sql.append(" and ljdd.MOMBY5 IS NOT NULL ");
            }
        }
        //部件ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'  ");
        }
        //生产状态
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())){
            sql.append(" and ljdd.ORDERSTATUS IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())+")");
        }
        return sql;
    }

    public static StringBuilder queryComponentBatchOrderSql2(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    count(ljdd.ID) as js " +
//                ",    " +
//                "    ljdd.BATCHNO,    " +
//                "    ljdd.QTY,    " +
//                "    ljdd.FINISHQTY,    " +
//                "    ljdd.BEGINDATE,    " +
//                "    ljdd.ENDDATE,    " +
//                "    bjjh.MOMJOBNUMBER,    " +
//                "    bjjh.MOMPROJECTNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNAME,    " +
//                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
//                "    com.DRAWING,    " +
//                "    com.COMPNAME,    " +
//                "    ljdd.PARTTYPEID,    " +
//                "    ljdd.TUBEPANEL,    " +
//                "    ljdd.WORKGROUPID,    " +
//                "    ljdd.TUBEPANELLV,    " +
//                "    ljdd.COMPONENTGID,    " +
//                "    ljdd.PARTORDERPLANID,    " +
//                "    bzgl.MOMTEAMNAME,    " +
//                "    bjlx.MOMGRADE,    " +
//                "    gplx.MOMGRADE AS gplx,    " +
//                "    gpdj.MOMTEMPLATENAME,    " +
//                "    ljdd.ORDERSTATUS AS PRODUCTIONSTATUS     " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0     " +
                "    AND com.ISDELETE = 0  AND ord.COMPONENTTYPE = 0   " +
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' "+
                "     ");
        //搜索条件;
        //下发状态;
        if(!StringUtils.isNull(dgMomComponentBatchOrder.getGPXFSTAUE())){
            if(dgMomComponentBatchOrder.getGPXFSTAUE().intValue() == 0){
                sql.append(" and ljdd.MOMBY5 IS NULL ");
            }else{
                sql.append(" and ljdd.MOMBY5 IS NOT NULL ");
            }
        }
        //部件ID
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPARTORDERPLANID())){
            sql.append(" and ljdd.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'  ");
        }
        //生产状态
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())){
            sql.append(" and ljdd.ORDERSTATUS IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())+")");
        }
        return sql;
    }

    public static StringBuilder queryXfComponentBatchOrderSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    com.DRAWING,    " +
                "    com.COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.WORKGROUPID,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,    " +
                "    bzgl.MOMTEAMNAME,    " +
                "    bjlx.MOMGRADE,    " +
                "    gplx.MOMGRADE AS gplx,    " +
                "    gpdj.MOMTEMPLATENAME,    " +
                "    com.mrl,com.plmguige,ljdd.ZPPRODUCTIONSTATUS as PRODUCTIONSTATUS   " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id    " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = ljdd.WORKGROUPID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = ljdd.PARTTYPEID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJCSJGPLX gplx ON gplx.id = ljdd.TUBEPANEL    " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj ON gpdj.id = ljdd.TUBEPANELLV     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND ( bzgl.MOMDATASTATE = 0 OR bzgl.MOMDATASTATE IS NULL )     " +
                "    AND ( bjlx.MOMDATASTATE = 0 OR bjlx.MOMDATASTATE IS NULL )     " +
                "    AND ( gplx.MOMDATASTATE = 0 OR gplx.MOMDATASTATE IS NULL )     " +
                "    AND ( gpdj.MOMDATASTATE = 0 OR gpdj.MOMDATASTATE IS NULL )     " +
                "    AND bjjh.HASDELETED = 0  AND ord.COMPONENTTYPE = 0   " +
                "    AND com.ISDELETE = 0   and ljdd.PARTTYPEID is not null  " +
//              "    AND (ljdd.MOMWORKSHOPLD = '4475f84f-4555-45c7-b063-d36e6aedfc47' OR  bjjh.MOMPARTSDRAWINGNUMBER = '192N2421MX')     " +
                "    AND ( com.MRL LIKE '%装配件%' OR com.LJLB LIKE '%装配件%' )    " +
                "    AND com.COMPNAME LIKE '%管屏%' and ljdd.momby5 = 1 "+
                "     ");
        //搜索条件;
        //工号；
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMJOBNUMBER())){
            sql.append(" and bjjh.MOMJOBNUMBER like '%"+dgMomComponentBatchOrder.getMOMJOBNUMBER()+"%'  ");
        }
        //部件号；
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER())){
            sql.append(" and bjjh.MOMPARTSDRAWINGNUMBER like '%"+dgMomComponentBatchOrder.getMOMPARTSDRAWINGNUMBER()+"%'  ");
        }
        //零件图号；
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getCOMDRAWING())){
            sql.append(" and com.DRAWING like '%"+dgMomComponentBatchOrder.getCOMDRAWING()+"%'  ");
        }
        //生产状态
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())){
            sql.append(" and ljdd.ZPPRODUCTIONSTATUS IN ("+StringUtils.conversionDataForIn(dgMomComponentBatchOrder.getPRODUCTIONSTATUS())+")  ");
        }
        //班组信息
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getMOMWORKSHOPLD())){
            sql.append(" and ljdd.WORKGROUPID = '"+dgMomComponentBatchOrder.getWORKGROUPID()+"'  ");
        }
        //计划开始
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHBEGINDATE1())){
            sql.append(" and ljdd.BEGINDATE >= '"+dgMomComponentBatchOrder.getSEARCHBEGINDATE1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHBEGINDATE2())){
            sql.append(" and ljdd.BEGINDATE <= '"+dgMomComponentBatchOrder.getSEARCHBEGINDATE2()+"'  ");
        }
        //计划结束
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHENDDATE1())){
            sql.append(" and ljdd.ENDDATE >= '"+dgMomComponentBatchOrder.getSEARCHENDDATE1()+"'  ");
        }
        if(StringUtils.isNotEmpty(dgMomComponentBatchOrder.getSEARCHENDDATE2())){
            sql.append(" and ljdd.ENDDATE <= '"+dgMomComponentBatchOrder.getSEARCHENDDATE2()+"'  ");
        }
        sql.append("  ORDER BY ljdd.PARTORDERPLANID,com.ZJLXH ");

        return sql;
    }



    public static StringBuilder queryNextComponentBatchOrderSql(DgMomComponentBatchOrder dgMomComponentBatchOrder) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    ljdd.BATCHNO,    " +
                "    ljdd.QTY,    " +
                "    ljdd.FINISHQTY,    " +
                "    ljdd.BEGINDATE,    " +
                "    ljdd.ENDDATE,    " +
                "    ljdd.WORKGROUPID,    " +
                "    bjjh.MOMJOBNUMBER,    " +
                "    bjjh.MOMPROJECTNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNAME,    " +
                "    bjjh.MOMPARTSDRAWINGNUMBER,    " +
                "    com.DRAWING,    " +
                "    com.COMPNAME,    " +
                "    ljdd.PARTTYPEID,    " +
                "    ljdd.TUBEPANEL,    " +
                "    ljdd.TUBEPANELLV,    " +
                "    ljdd.COMPONENTGID,    " +
                "    ljdd.PARTORDERPLANID,ljdd.ORDERSTATUS as PRODUCTIONSTATUS      " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON ljdd.COMPONENTGID = com.ID    " +
                "    LEFT JOIN DGMOMPTDGMOMGLCLFSCGL bjjh ON ljdd.PARTORDERPLANID = bjjh.id     " +
                " WHERE    " +
                "    ljdd.HASDELETED = 0     " +
                "    AND bjjh.HASDELETED = 0     " +
                "    AND com.ISDELETE = 0     " +
                "    AND ljdd.PARTORDERPLANID = '"+dgMomComponentBatchOrder.getPARTORDERPLANID()+"'    " +
                "    and instr(com.COMPNAME,'管子') = 0  "+
                "    AND instr( com.COMPNAME, '扁钢' ) = 0  "+
                "    AND ljdd.COMPONENTGID IN (SELECT    " +
                "    bom.MOMCOMPONENTGID    " +
                " FROM    " +
                "    DGMOMPTDGFGMBOM bom     " +
                " WHERE    " +
                "    bom.MOMDATASTATE = 0     " +
                "    AND bom.MOMLEVELCODE LIKE     " +
                "    concat(concat('',    (SELECT    " +
                "    bom.MOMLEVELCODE     " +
                "    FROM    " +
                "    DGMOMPTDGFGMBOM bom     " +
                "    WHERE    " +
                "    bom.MOMDATASTATE = 0     " +
                "    AND bom.MOMCOMPONENTGID = '"+dgMomComponentBatchOrder.getCOMPONENTGID()+"')),'____')    " +
                " ) ");
        return sql;
    }



    public static StringBuilder queryBzListSql() {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   bzgl.ID,   " +
                "   bzgl.MOMTEAMNAME," +
                "   bzgl.MOMBY7   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLHQYBZGL bzgl    " +
                " WHERE   " +
                "   bzgl.MOMDATASTATE = 0    " +
                "   AND bzgl.MOMASSOCIATEDFACTORY = ( SELECT gcgl.id FROM DGMOMPTGCJMSYMGCGL gcgl WHERE " +
                "   gcgl.MOMFACTORYNAME_CHS = '103水冷壁分厂' " +
                "   AND gcgl.MOMDATASTATE = 0 ) ");
        //sql.append(" AND ROWNUM <= 10 ");
        return sql;
    }

    public static StringBuilder queryPanelGradeList() {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   gpdj.ID,   " +
                "   gpdj.MOMTEMPLATENAME    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJCSJGPJGDJ gpdj    " +
                " WHERE   " +
                "   gpdj.MOMDATASTATE = 0    " +
                "   AND gpdj.MOMEFFECTIVEWORKSHOP = ( SELECT gcgl.id FROM DGMOMPTGCJMSYMGCGL gcgl WHERE gcgl.MOMFACTORYNAME_CHS = '103水冷壁分厂' AND gcgl.MOMDATASTATE = 0 ) ");
        return sql;
    }

    public static StringBuilder queryPartTypeListSql() {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    bjlx.ID,    " +
                "    bjlx.MOMGRADE    " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLJCSJJZDJDY bjlx     " +
                " WHERE    " +
                "    bjlx.MOMDATASTATE = 0  AND bjlx.MOMTYPE = 0   " +
                "    AND bjlx.MOMEFFECTIVEWORKSHOP = ( SELECT gcgl.id FROM DGMOMPTGCJMSYMGCGL gcgl WHERE gcgl.MOMFACTORYNAME_CHS = '103水冷壁分厂' AND gcgl.MOMDATASTATE = 0 ) ");
        return sql;
    }

    public static StringBuilder queryTubePanelListByPartTypeID(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    mx.ID,    " +
                "    mx.MOMGRADE as MOMNOTES    " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLJCSJGPLX mx     " +
                " WHERE    " +
                "    mx.MOMDATASTATE = 0     " +
                "    AND mx.PARENTID = '"+id+"' ");
        return sql;
    }


    public static StringBuilder updateComponentBatchOrder() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set momby5 = 1," +
                "  PARTTYPEID = ?," +
                "  TUBEPANEL = ?, " +
                "  WORKGROUPID = ? ," +
                "  TUBEPANELLV = ?," +
                "  ENDDATE = ? " +
                "  where id = ?  ");
        return sql;
    }

    public static StringBuilder findPanelGradeGxInfo(String tubepanellv) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    dgx.ID,    " +
                "    dgx.MOMPROCESSCODE,    " +
                "    dgx.MOMPROCESSNAME,    " +
                "    gpdjmx.MOMJOBPROPORTION    " +
                " FROM    " +
                "    DGMOMPTDGMOMGLLJJCSJJGDJMX gpdjmx     " +
                "    LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL dgx ON dgx.ID = gpdjmx.MOMPROCESSID    " +
                " WHERE    " +
                "    gpdjmx.MOMDATASTATE = 0     " +
                "    AND gpdjmx.PARENTID = '"+tubepanellv+"'");
        return sql;
    }

    public static StringBuilder queryDispatchOrderList() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  dis.id,  " +
                "  dis.partorderplanid,  " +
                "  dis.processserialnumber,  " +
                "  dis.processno,  " +
                "  dis.processname,  " +
                "  dis.processcontent,  " +
                "  dis.productionstatus,  " +
                "  dis.qty,  " +
                "  dis.finishednum   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDER dis   " +
                " WHERE  " +
                "  dis.HASDELETED = 0   " +
                "  AND dis.BATCHCOMPONENTORDERID = ?   " +
                " ORDER BY  " +
                "  TO_NUMBER( dis.PROCESSSERIALNUMBER, '9999' ) ");
        return sql;
    }

    public static StringBuilder queryDispatchOrderListMX1(String processnos) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  detail.id,  " +
                "  detail.DISPATCHORDERID,  " +
                "  dis.partorderplanid,  " +
                "  dis.processserialnumber,  " +
                "  dis.processno,  " +
                "  dis.processname,  " +
                "  dis.processcontent,  " +
                "  dis.productionstatus,  " +
                "  dis.qty,  " +
                "  dis.finishednum,dis.batchcomponentorderid,batch.componentorderid," +
                "  dis.COMPONENTDRAWINGNUMBER,dis.JOBNUMBER,dis.PARTSDRAWINGNUMBER,dis.COMPONENTDRAWINGNAME,batch.batchno,batch.MOMWORKSHOPLD as WORKSHOPLD   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDERDETAIL detail  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.id   " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON dis.batchcomponentorderid = batch.id   " +
                " WHERE  " +
                "  dis.HASDELETED = 0   " +
                "  AND detail.HASDELETED = 0   " +
                "  AND batch.HASDELETED = 0   " +
                "  AND dis.BATCHCOMPONENTORDERID = ?   " +
                "  AND dis.processno in ("+StringUtils.conversionDataForIn(processnos)+")   " +
                " ORDER BY  " +
                "  TO_NUMBER( dis.PROCESSSERIALNUMBER, '9999' ) ");







//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "  detail.id,  " +
//                "  detail.DISPATCHORDERID,  " +
//                "  dis.partorderplanid,  " +
//                "  dis.processserialnumber,  " +
//                "  dis.processno,  " +
//                "  dis.processname,  " +
//                "  dis.processcontent,  " +
//                "  dis.productionstatus,  " +
//                "  dis.qty,  " +
//                "  dis.finishednum,dis.batchcomponentorderid,batch.componentorderid   " +
//                " FROM  " +
//                "  DGMOMPTDISPATCHORDERDETAIL detail  " +
//                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.id   " +
//                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON dis.batchcomponentorderid = batch.id   " +
//                " WHERE  " +
//                "  dis.HASDELETED = 0   " +
//                "  AND batch.HASDELETED = 0   " +
//                "  AND detail.HASDELETED = 0 " +
//                "  AND detail.REPORTSTATUS = '"+orderstatus+"'  " +
//                "  AND dis.BATCHCOMPONENTORDERID = ?   " +
//                "  AND dis.processno not in ("+StringUtils.conversionDataForIn(processnos)+")   " +
//                " ORDER BY  " +
//                "  TO_NUMBER( dis.PROCESSSERIALNUMBER, '9999' ) ");
//
//        return sql;



        return sql;
    }

    public static StringBuilder queryDispatchOrderListMX2(String processnos,String orderstatus) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  detail.id,  " +
                "  detail.DISPATCHORDERID,  " +
                "  dis.partorderplanid,  " +
                "  dis.processserialnumber,  " +
                "  dis.processno,  " +
                "  dis.processname,  " +
                "  dis.processcontent,  " +
                "  dis.productionstatus,  " +
                "  dis.qty,  " +
                "  dis.finishednum,dis.batchcomponentorderid,batch.componentorderid," +
                "  dis.COMPONENTDRAWINGNUMBER,dis.JOBNUMBER,dis.PARTSDRAWINGNUMBER,dis.COMPONENTDRAWINGNAME  " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDERDETAIL detail  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.id   " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON dis.batchcomponentorderid = batch.id   " +
                " WHERE  " +
                "  dis.HASDELETED = 0   " +
                "  AND batch.HASDELETED = 0   " +
                "  AND detail.HASDELETED = 0 " +
                "  AND detail.REPORTSTATUS = '"+orderstatus+"'  " +
                "  AND dis.BATCHCOMPONENTORDERID = ?   " +
                "  AND dis.processno not in ("+StringUtils.conversionDataForIn(processnos)+")   " +
                " ORDER BY  " +
                "  TO_NUMBER( dis.PROCESSSERIALNUMBER, '9999' ) ");

        return sql;
    }

    public static StringBuilder queryDispatchOrderListMX() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  detail.id,  " +
                "  detail.DISPATCHORDERID,  " +
                "  dis.partorderplanid,  " +
                "  dis.processserialnumber,  " +
                "  dis.processno,  " +
                "  dis.processname,  " +
                "  dis.processcontent,  " +
                "  dis.productionstatus,  " +
                "  dis.qty,  " +
                "  dis.finishednum   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDERDETAIL detail  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON detail.DISPATCHORDERID = dis.id   " +
                " WHERE  " +
                "  dis.HASDELETED = 0   " +
                "  AND detail.HASDELETED = 0   " +
                "  AND dis.BATCHCOMPONENTORDERID = ?   " +
                " ORDER BY  " +
                "  TO_NUMBER( dis.PROCESSSERIALNUMBER, '9999' ) ");
        return sql;
    }

    public static StringBuilder queryTeamGroupPersonnelSql() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bzgl.ID AS WORKGROUPID,  " +
                "  gsp.id AS MOMUSERID,  " +
                "  bzgl.MOMTEAMNAME,  " +
                "  gsp.NAME_CHS AS MOMUSERNAME  " +
                "    " +
                " FROM  " +
                "  DGMOMPTDGMOMGLHQYBZGL bzgl  " +
                "  LEFT JOIN DGMOMPTABOUTUSERS bu ON bzgl.id = bu.parentid  " +
                "  LEFT JOIN GSPUSER gsp ON gsp.id = bu.MOMEMPLOYEEID   " +
                " WHERE  " +
                "  bzgl.MOMDATASTATE = 0   " +
                "  AND bzgl.id = ? ");
        return sql;
    }

    public static StringBuilder insertDgMomBgRecordsSql(DgMomBgRecords dgMomBgRecords1) {
        //MOMPEPORTINGWORKER:报工人
        //MOMENDTIME:报工时间
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglsczxbzbg (" +
                "ID," +
                "MOMPEPORTINGWORKER," +
                "MOMENDTIME," +
                "MOMDISPATCHORDER," +
                "MOMPARTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMDISPATCHORDERDETAIL," +
                "MOMBY2,MOMCLASSESID,MOMPARTORDER,MOMHEADERCODE,MOMTAILCODE,MOMBY11" +
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder insertDgMomBgRecordsSql103(DgMomBgRecords dgMomBgRecords1) {
        //MOMPEPORTINGWORKER:报工人
        //MOMENDTIME:报工时间
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomglsczxbzbg (" +
                "ID," +
                "MOMPEPORTINGWORKER," +
                "MOMENDTIME," +
                "MOMDISPATCHORDER," +
                "MOMPARTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMDISPATCHORDERDETAIL," +
                "MOMBY2,MOMCLASSESID,MOMPARTORDER,MOMHEADERCODE,MOMTAILCODE,MOMBY11,MOMPRODUCTIONLINE,MOMEXTENSIONPLANID,MOMPEPORTINGWORKERCODE" +
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder insertDgMomBgRecordsMx() {

        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomhqybzbgdmx (" +
                "ID," +
                "MOMEMPLOYEEID," +
                "PARENTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMBY2," +
                "MOMCREATEEDIT_CREATEDON,MOMTEAMGROUP) values (?,?,?,?,?,?,?)  ");
        return sql;

    }

    public static StringBuilder insertDgMomBgRecordsMx103() {

        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomhqybzbgdmx (" +
                "ID," +
                "MOMEMPLOYEEID," +
                "PARENTID," +
                "MOMCOMPLETEDQUANTNO," +
                "MOMBY2," +
                "MOMCREATEEDIT_CREATEDON,MOMTEAMGROUP,MOMBY9,MOMBY8) values (?,?,?,?,?,?,?,?,?)  ");
        return sql;

    }

//    public static StringBuilder findDispatchOrderReportWorkDetail() {
//        StringBuilder sql = new StringBuilder(" select    " +
//                "    bzgl.momteamname,    " +
//                "    gsp.name_chs as momusername,    " +
//                "    bgmx.momby2,    " +
//                "    bzbg.momdispatchorder,    " +
//                "    dis.processserialnumber,    " +
//                "    dis.processno,    " +
//                "    dis.processname,    " +
//                "    dis.processcontent,    " +
//                "    to_char(bgmx.momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss')   as momcreateeditcreatedontime     " +
//                " from    " +
//                "    dgmomptdgmomhqybzbgdmx bgmx    " +
//                "    left join dgmomptdgmomglsczxbzbg bzbg on bgmx.parentid = bzbg.id    " +
//                "    left join gspuser gsp on gsp.id = bgmx.momemployeeid    " +
//                "    left join dgmomptdgmomglhqybzgl bzgl on bzgl.id = bgmx.momteamgroup    " +
//                "    left join dgmomptdispatchorder dis on bzbg.momdispatchorder = dis.id     " +
//                " where    " +
//                "    bgmx.momdatastate = 0     " +
//                "    and bzbg.momdatastate = 0     " +
//                "    and dis.hasdeleted = 0     " +
//                "    and bzbg.momdispatchorderdetail in (    " +
//                "    select    " +
//                "        disd.id     " +
//                "    from    " +
//                "        dgmomptdispatchorderdetail disd     " +
//                "    where    " +
//                "        disd.hasdeleted = 0     " +
//                "    and disd.dispatchorderid in ( select dis.id from dgmomptdispatchorder dis where dis.hasdeleted = 0 and dis.batchcomponentorderid = ? )     " +
//                "    )    " +
//                "    order by bgmx.momcreateedit_createdon ,to_number( dis.processserialnumber, '9999' )  ");
//        return sql;
//    }


    public static StringBuilder findDispatchOrderReportWorkDetail(String processnos) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    bzgl.momteamname,    " +
                "    gsp.name_chs AS momusername,max(dis.PROCESSSERIALNUMBER) as PROCESSSERIALNUMBER,    " +
                "    max( bgmx.momby2 ) momby2,    " +
                "    to_char( bgmx.momcreateedit_createdon, 'yyyy-mm-dd hh24:mi:ss' ) AS momcreateeditcreatedontime," +
                "    max(bgmx.momby9) momby9,max(bgmx.momby8) momby8     " +
                " FROM    " +
                "    dgmomptdgmomhqybzbgdmx bgmx    " +
                "    LEFT JOIN dgmomptdgmomglsczxbzbg bzbg ON bgmx.parentid = bzbg.id    " +
                "    LEFT JOIN gspuser gsp ON gsp.id = bgmx.momemployeeid    " +
                "    LEFT JOIN dgmomptdgmomglhqybzgl bzgl ON bzgl.id = bgmx.momteamgroup    " +
                "    LEFT JOIN dgmomptdispatchorder dis ON bzbg.momdispatchorder = dis.id     " +
                " WHERE    " +
                "    bgmx.momdatastate = 0     " +
                "    AND bzbg.momdatastate = 0     " +
                "    AND dis.hasdeleted = 0     " +
                "    AND dis.PROCESSNO in ("+StringUtils.conversionDataForIn(processnos)+")     " +
                "    AND bzbg.momdispatchorderdetail IN (    " +
                "    SELECT    " +
                "        disd.id     " +
                "    FROM    " +
                "        dgmomptdispatchorderdetail disd     " +
                "    WHERE    " +
                "        disd.hasdeleted = 0     " +
                "        AND disd.dispatchorderid IN ( SELECT dis.id FROM dgmomptdispatchorder dis WHERE dis.hasdeleted = 0 AND dis.batchcomponentorderid = ? )     " +
                "    )     " +
                " GROUP BY    " +
                "    bzgl.momteamname,    " +
                "    gsp.name_chs,    " +
                "    bgmx.momcreateedit_createdon     " +
                " ORDER BY    " +
                "    bgmx.momcreateedit_createdon ");
        return sql;
    }


    public static StringBuilder findDispatchOrderReportWorkDetail111(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    bzgl.momteamname,    " +
                "    gsp.name_chs AS momusername,    " +
                "    max( bgmx.momby2 ) momby2,    " +
                "    to_char( bgmx.momcreateedit_createdon, 'yyyy-mm-dd hh24:mi:ss' ) AS momcreateeditcreatedontime     " +
                " FROM    " +
                "    dgmomptdgmomhqybzbgdmx bgmx    " +
                "    LEFT JOIN dgmomptdgmomglsczxbzbg bzbg ON bgmx.parentid = bzbg.id    " +
                "    LEFT JOIN gspuser gsp ON gsp.id = bgmx.momemployeeid    " +
                "    LEFT JOIN dgmomptdgmomglhqybzgl bzgl ON bzgl.id = bgmx.momteamgroup    " +
                "    LEFT JOIN dgmomptdispatchorder dis ON bzbg.momdispatchorder = dis.id     " +
                " WHERE    " +
                "    bgmx.momdatastate = 0     " +
                "    AND bzbg.momdatastate = 0     " +
                "    AND dis.hasdeleted = 0     " +
                //"    AND dis.PROCESSNO in ("+StringUtils.conversionDataForIn(processnos)+")     " +
                "    AND bzbg.momdispatchorderdetail = '"+id+"'  " +
//                "  IN (    " +
//                "    SELECT    " +
//                "        disd.id     " +
//                "    FROM    " +
//                "        dgmomptdispatchorderdetail disd     " +
//                "    WHERE    " +
//                "        disd.hasdeleted = 0     " +
//                "        AND disd.dispatchorderid IN ( SELECT dis.id FROM dgmomptdispatchorder dis WHERE dis.hasdeleted = 0 AND dis.batchcomponentorderid = ? )     " +
//                "    )     " +
                " GROUP BY    " +
                "    bzgl.momteamname,    " +
                "    gsp.name_chs,    " +
                "    bgmx.momcreateedit_createdon     " +
                " ORDER BY    " +
                "    bgmx.momcreateedit_createdon ");
        return sql;
    }


    public static StringBuilder queryDispatchOrderBgSchedule(String id) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    sum( bzbg.MOMBY2 ) AS SCHEDULEI     " +
                " FROM    " +
                "    dgmomptdgmomglsczxbzbg bzbg     " +
                " WHERE    " +
                "    bzbg.MOMDATASTATE = 0     " +
                "    AND bzbg.MOMDISPATCHORDERDETAIL = '"+id+"' ");
        return sql;
    }

    public static StringBuilder queryComponentBatchOrderSchedule() {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    sum( bzbg.MOMBY2 ) AS SCHEDULE     " +
                " FROM    " +
                "    dgmomptdgmomglsczxbzbg bzbg     " +
                " WHERE    " +
                "    bzbg.MOMDATASTATE = 0     " +
                "    AND bzbg.MOMPARTORDER = ?    " +
                "    GROUP BY bzbg.MOMDISPATCHORDER ");
        return sql;
    }

    public static StringBuilder queryDispatchOrderMX(String id) {
        StringBuilder sql = new StringBuilder(" SELECT mx.ID,   " +
                "    mx.DISPATCHNUMBER,    " +
                "    mx.REPORTQTY," +
                "    mx.DISPATCHORDERID    " +
                " FROM    " +
                "    DGMOMPTDISPATCHORDERDETAIL mx     " +
                " WHERE    " +
                "    mx.HASDELETED = 0     " +
                "    AND mx.ID = '"+id+"' ");
        return sql;
    }

    public static StringBuilder queryDispatchOrder111(String id) {
        StringBuilder sql = new StringBuilder(" SELECT dis.ID,dis.qty   " +
                " FROM    " +
                "    DGMOMPTDISPATCHORDER dis     " +
                " WHERE    " +
                "    dis.HASDELETED = 0 " +
                "    and dis.PRODUCTIONSTATUS in ('0','1')   " +
                "    AND dis.BATCHCOMPONENTORDERID = '"+id+"' ");
        return sql;
    }



    public static StringBuilder queryDispatchOrderInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "    dis.ID,   " +
                "    dis.QTY,    " +
                "    dis.FINISHEDNUM " +
                " FROM    " +
                "    DGMOMPTDISPATCHORDER dis     " +
                " WHERE    " +
                "    dis.HASDELETED = 0     " +
                "    AND dis.ID = '"+id+"' ");
        return sql;
    }



    public static StringBuilder updateDispatchOrderBgSchedule() {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDISPATCHORDERDETAIL " +
                " SET REPORTSTATUS = ?,REPORTQTY = ? WHERE ID = ?   ");
        return sql;
    }

    public static StringBuilder updateDispatchOrderBgSchedule1() {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDISPATCHORDER " +
                " SET PRODUCTIONSTATUS = ?,FINISHEDNUM = ? WHERE ID = ?   ");
        return sql;
    }


    public static StringBuilder updateMomComponentOrderBgScheduleWWG() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTBATCHORDER SET ZPPRODUCTIONSTATUS = 1,ORDERSTATUS = ? WHERE ID = ?  ");
        return sql;
    }

    public static StringBuilder updateMomComponentOrderBgScheduleWWG222() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTBATCHORDER SET ZPPRODUCTIONSTATUS = 2 WHERE ID = ?  ");
        return sql;
    }

    public static StringBuilder updateMomComponentOrderBgScheduleWWG2() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTBATCHORDER SET ORDERSTATUS = ?,FINISHQTY = ? WHERE ID = ?  ");
        return sql;
    }


    public static StringBuilder updateMomComponentOrderBgScheduleYWG() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTBATCHORDER SET ORDERSTATUS = ?,FINISHQTY =? WHERE ID = ?  ");
        return sql;
    }

    public static StringBuilder updateMomComponentOrderScheduleWWG() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTORDER SET ORDERSTATUS = ?,FINISHQTY = ?  WHERE ID = ?  ");
        return sql;
    }

    public static StringBuilder updateMomComponentOrderScheduleWWG111() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTORDER SET ORDERSTATUS = ?  WHERE ID = ?  ");
        return sql;
    }

    public static StringBuilder updateMomComponentOrderScheduleWWG222() {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTORDER SET ORDERSTATUS = ?,FINISHQTY=?  WHERE ID = ?  ");
        return sql;
    }

    public static StringBuilder findDispatchOrderByID() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  ID,QTY   " +
                " FROM  " +
                "  DGMOMPTDISPATCHORDER   " +
                " WHERE  " +
                "  HASDELETED = 0   " +
                "  AND BATCHCOMPONENTORDERID = ? ");
        return sql;
    }

    public static StringBuilder findDispatchOrderMXByID() {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ID     " +
                " FROM    " +
                "    DGMOMPTDISPATCHORDERDETAIL     " +
                " WHERE    " +
                "    HASDELETED = 0     " +
                "    AND DISPATCHORDERID IN ( SELECT ID FROM DGMOMPTDISPATCHORDER WHERE HASDELETED = 0 AND BATCHCOMPONENTORDERID = ? ) ");
        return sql;
    }

    public static StringBuilder findDispatchOrderDetailByID(String order_id) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "   detail.ID,  " +
                "   detail.TEAMCLASSES,  " +
                "   batch.PARTORDERPLANID,  " +
                "   detail.DISPATCHNUMBER,  " +
                "   detail.REPORTQTY,  " +
                "   detail.DISPATCHORDERID,  " +
                "   dis.BATCHCOMPONENTORDERID   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDERDETAIL detail  " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.ID = detail.DISPATCHORDERID  " +
                "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER batch ON batch.id = dis.BATCHCOMPONENTORDERID   " +
                " WHERE  " +
                "   detail.HASDELETED = 0   " +
                "   AND detail.id = '"+order_id+"' ");
        sql.append("  FOR UPDATE ");
        return sql;
    }



    public static StringBuilder findDispatchOrderDetailByID_JD(String order_id) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  detail.ID,  " +
                "  detail.TEAMCLASSES,  " +
                "  dis.PARTORDERPLANID,  " +
                "  detail.DISPATCHNUMBER,  " +
                "  detail.REPORTQTY,  " +
                "  detail.DISPATCHORDERID,  " +
                "  dis.BATCHCOMPONENTORDERID  " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDERDETAIL detail  " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.ID = detail.DISPATCHORDERID  " +
                " WHERE  " +
                "  detail.HASDELETED = 0  " +
                "  AND detail.id = '"+order_id+"' ");
        sql.append("  FOR UPDATE ");
        return sql;
    }

    public static StringBuilder queryPartPlanListSql(DgMomScgl dgMomScgl) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  scgl.ID AS PARTORDERPLANID,  " +
                "  scgl.MOMJOBNUMBER,  " +
                "  scgl.MOMPROJECTNAME,  " +
//              "  scgl.MOMBY1 AS PRODUCTIONSTATUS,  " +
                "  scgl.MOMPARTSDRAWINGNAME,  " +
                "  scgl.MOMPARTSDRAWINGNUMBER,  " +
                "  scgl.MOMPLANQTY,  " +
                "  scgl.MOMORDERSTATUS,  " +
                "  TO_CHAR( scgl.MOMTOWERDATE, 'yyyy-MM-dd hh24:mi:ss' ) AS MOMTOWERDATESTR,  " +
                "  scgl.MOMPROJECTPLAN AS SCROLLPLANDATESTR, "+
                "  scgl.WORKSHOPSECTION, " +
                "  gdjh.ISSUEDNUM ZPSNUMBER, " +
                "  NVL(scgl.momby9,'1') PRODUCTIONSTATUS," +
                "  TO_NUMBER(NVL(scgl.momby11,0),'9999') YSCNUMBER ," +
                "  TO_NUMBER(NVL(scgl.momby12,'0'),'9999') YXFNUMBER,bjlx.MOMGRADE,gdjh.TUBEPANELTOTALNUM,TO_NUMBER(NVL(scgl.momby14,0),'9999') YWCNUMBER   " +
                " FROM  " +
                "  DGMOMPTWORKSHOPSECTION gdjh  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON gdjh.PARTORDERPLANID = scgl.ID   " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = scgl.momby13 "+
                " WHERE  " +
                "  scgl.HASDELETED = '0'   " +
                "  AND gdjh.HASDELETED = '0'   " +
                "  AND gdjh.ISSUEDSTATUS in ('1','2') and gdjh.ISSUEDNUM > 0 ");
        if(dgMomScgl!=null){
            if(!StringUtils.isNull(dgMomScgl.getMOMJOBNUMBER())){
                sql.append(" and scgl.MOMJOBNUMBER like '%"+dgMomScgl.getMOMJOBNUMBER()+"%'");
            }
            if(!StringUtils.isNull(dgMomScgl.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+dgMomScgl.getMOMPARTSDRAWINGNUMBER()+"%'");
            }
            if(!StringUtils.isNull(dgMomScgl.getPRODUCTIONSTATUS())){
                sql.append(" and NVL(scgl.momby9,'1') in ("+StringUtils.conversionDataForIn(dgMomScgl.getPRODUCTIONSTATUS())+") ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgMomScgl.getMOMTOWERDATESTR1())){
                sql.append(" and scgl.MOMTOWERDATE >= TO_DATE('"+dgMomScgl.getMOMTOWERDATESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
            }
            if(!StringUtils.isNull(dgMomScgl.getMOMTOWERDATESTR2())){
                sql.append(" and scgl.MOMTOWERDATE <= TO_DATE('"+dgMomScgl.getMOMTOWERDATESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
            }

            //年度
            if(!StringUtils.isNull(dgMomScgl.getSEARCHYEAR())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '"+dgMomScgl.getSEARCHYEAR()+"' ");
            }
            //月度
            if(!StringUtils.isNull(dgMomScgl.getSEARCHMONTH())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') = '"+dgMomScgl.getSEARCHMONTH()+"' ");
            }

        }

        sql.append(" order by scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER ");


        return sql;
    }


    public static StringBuilder queryPartPlanListSqlScd(DgMomScgl dgMomScgl) {
        StringBuilder sql = new StringBuilder("  SELECT  " +
                "  scgl.ID AS PARTORDERPLANID,  " +
                "  scgl.MOMJOBNUMBER,  " +
                "  scgl.MOMPROJECTNAME,  " +
//              "  scgl.MOMBY1 AS PRODUCTIONSTATUS,  " +
                "  scgl.MOMPARTSDRAWINGNAME,  " +
                "  scgl.MOMPARTSDRAWINGNUMBER,  " +
                "  scgl.MOMPLANQTY,  " +
                "  scgl.MOMORDERSTATUS,  " +
                "  TO_CHAR( scgl.MOMTOWERDATE, 'yyyy-MM-dd hh24:mi:ss' ) AS MOMTOWERDATESTR,  " +
                "  scgl.MOMPROJECTPLAN AS SCROLLPLANDATESTR, "+
                "  scgl.WORKSHOPSECTION, " +
                "  gdjh.ISSUEDNUM ZPSNUMBER, " +
                "  NVL(scgl.momby9,'1') PRODUCTIONSTATUS," +
                "  TO_NUMBER(NVL(scgl.momby11,0),'9999') YSCNUMBER ," +
                "  TO_NUMBER(NVL(scgl.momby12,'0'),'9999') YXFNUMBER,bjlx.MOMGRADE,gdjh.TUBEPANELTOTALNUM,TO_NUMBER(NVL(scgl.momby14,0),'9999') YWCNUMBER   " +
                " FROM  " +
                "  DGMOMPTWORKSHOPSECTION gdjh  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON gdjh.PARTORDERPLANID = scgl.ID   " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJCSJJZDJDY bjlx ON bjlx.id = scgl.momby13 "+
                " WHERE  " +
                "  scgl.HASDELETED = '0'   " +
                "  AND gdjh.HASDELETED = '0'   " +
                "  AND gdjh.ISSUEDSTATUS in ('1','2') and TO_NUMBER(NVL(scgl.momby12,'0'),'9999') > 0 and gdjh.ISSUEDNUM > 0  ");
        if(dgMomScgl!=null){
            if(!StringUtils.isNull(dgMomScgl.getMOMJOBNUMBER())){
                sql.append(" and scgl.MOMJOBNUMBER like '%"+dgMomScgl.getMOMJOBNUMBER()+"%'");
            }
            if(!StringUtils.isNull(dgMomScgl.getMOMPARTSDRAWINGNUMBER())){
                sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+dgMomScgl.getMOMPARTSDRAWINGNUMBER()+"%'");
            }
            if(!StringUtils.isNull(dgMomScgl.getPRODUCTIONSTATUS())){
                sql.append(" and NVL(scgl.momby9,'1') in ("+StringUtils.conversionDataForIn(dgMomScgl.getPRODUCTIONSTATUS())+") ");
            }
            //日期搜索
            if(!StringUtils.isNull(dgMomScgl.getMOMTOWERDATESTR1())){
                sql.append(" and scgl.MOMTOWERDATE >= TO_DATE('"+dgMomScgl.getMOMTOWERDATESTR1()+" 00:00:00"+"','yyyy-MM-dd hh24:mi:ss')");
            }
            if(!StringUtils.isNull(dgMomScgl.getMOMTOWERDATESTR2())){
                sql.append(" and scgl.MOMTOWERDATE <= TO_DATE('"+dgMomScgl.getMOMTOWERDATESTR2()+" 23:59:59"+"','yyyy-MM-dd hh24:mi:ss')  ");
            }

            //年度
            if(!StringUtils.isNull(dgMomScgl.getSEARCHYEAR())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '"+dgMomScgl.getSEARCHYEAR()+"' ");
            }
            //月度
            if(!StringUtils.isNull(dgMomScgl.getSEARCHMONTH())){
                sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') = '"+dgMomScgl.getSEARCHMONTH()+"' ");
            }

        }

        sql.append(" order by scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER ");


        return sql;
    }

    public static StringBuilder findGpDjAndGxZbListBt() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  DISTINCT  " +
                "   dgx.ID,  " +
                "   dgx.MOMPROCESSCODE,  " +
                "   dgx.MOMPROCESSNAME  " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLJJCSJJGDJMX gpdjmx  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL dgx ON dgx.ID = gpdjmx.MOMPROCESSID   " +
                " WHERE  " +
                "   gpdjmx.MOMDATASTATE = 0 ORDER BY dgx.MOMPROCESSCODE   ");
        return sql;
    }

    public static StringBuilder queryGpGxZbList(String djId, String gxId) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   dgx.ID,   " +
                "   dgx.MOMPROCESSCODE,   " +
                "   dgx.MOMPROCESSNAME,   " +
                "   gpdjmx.PARENTID,   " +
                "   gpdjmx.MOMJOBPROPORTION    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLJJCSJJGDJMX gpdjmx   " +
                "   LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL dgx ON dgx.ID = gpdjmx.MOMPROCESSID    " +
                " WHERE   " +
                "   gpdjmx.MOMDATASTATE = 0    " +
                "   AND dgx.ID = '"+gxId+"'    " +
                "   AND gpdjmx.PARENTID = '"+djId+"' ");
        return sql;
    }

    public static StringBuilder findGpOrderProcessList(String tubepanellv) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  dgx.ID,  " +
                "  dgx.MOMPROCESSCODE,  " +
                "  dgx.MOMPROCESSNAME,  " +
                "  gpdjmx.PARENTID,  " +
                "  gpdjmx.MOMJOBPROPORTION   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJJCSJJGDJMX gpdjmx  " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL dgx ON dgx.ID = gpdjmx.MOMPROCESSID   " +
                " WHERE  " +
                "  gpdjmx.MOMDATASTATE = 0   " +
                "  AND gpdjmx.PARENTID = '"+tubepanellv+"'  " +
                "  ORDER BY dgx.MOMPROCESSCODE ");
        return sql;
    }

    public static StringBuilder findGpXProcessList(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  prc.ID,  " +
                "  prc.MOMPROCESSCODE,  " +
                "  prc.MOMPROCESSNAME   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJJCSJGXMX gxmx  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS prc ON prc.ID = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  gxmx.MOMDATASTATE = 0   " +
                "  AND prc.MOMDATASTATE = 0   " +
                "  AND gxmx.PARENTID = '"+id+"' ");
        return sql;
    }

    public static StringBuilder findAllGpXProcessList() {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  prc.ID,  " +
                "  prc.MOMPROCESSCODE,  " +
                "  prc.MOMPROCESSNAME," +
                "  gxmx.PARENTID    " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJJCSJGXMX gxmx  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS prc ON prc.ID = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  gxmx.MOMDATASTATE = 0   " +
                "  AND prc.MOMDATASTATE = 0   " +
                "");
        return sql;
    }

    public static StringBuilder findGpXDProcessList(String d_process_ids) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  prc.ID,  " +
                "  prc.MOMPROCESSCODE,  " +
                "  prc.MOMPROCESSNAME   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJJCSJGXMX gxmx  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS prc ON prc.ID = gxmx.MOMPROCESSID   " +
                " WHERE  " +
                "  gxmx.MOMDATASTATE = 0   " +
                "  AND prc.MOMDATASTATE = 0   " +
                "  AND gxmx.PARENTID IN ("+StringUtils.conversionDataForIn(d_process_ids)+") ");
        return sql;
    }

    public static StringBuilder findGxJd(String id, String momprocesscodes) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    (    " +
                "    SELECT    " +
                "        dis.id,    " +
                "        SUM( bgjl.MOMBY2 ) AS DGXJD     " +
                "    FROM    " +
                "        DGMOMPTDGMOMGLSCZXBZBG bgjl    " +
                "        LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disd ON bgjl.MOMDISPATCHORDERDETAIL = disd.ID    " +
                "        LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = disd.DISPATCHORDERID     " +
                "    WHERE    " +
                "        bgjl.MOMBY2 IS NOT NULL     " +
                "        AND bgjl.MOMDATASTATE = 0     " +
                "        AND disd.HASDELETED = 0     " +
                "        AND dis.HASDELETED = 0     " +
                "        AND dis.BATCHCOMPONENTORDERID = '"+id+"'     " +
                "        AND dis.PROCESSNO = '"+momprocesscodes+"'     " +
                "    GROUP BY    " +
                "        dis.id     " +
                "    )     " +
                " WHERE    " +
                "    ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder findGxJdAll(String id, String momprocesscodes) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    (    " +
                "    SELECT    " +
                "        dis.id,    " +
                "        SUM( bgjl.MOMBY2 ) AS DGXJD     " +
                "    FROM    " +
                "        DGMOMPTDGMOMGLSCZXBZBG bgjl    " +
                "        LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disd ON bgjl.MOMDISPATCHORDERDETAIL = disd.ID    " +
                "        LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = disd.DISPATCHORDERID     " +
                "    WHERE    " +
                "        bgjl.MOMBY2 IS NOT NULL     " +
                "        AND bgjl.MOMDATASTATE = 0     " +
                "        AND disd.HASDELETED = 0     " +
                "        AND dis.HASDELETED = 0     " +
                "        AND dis.BATCHCOMPONENTORDERID = '"+id+"'     " +
                "        AND dis.PROCESSNO IN ("+StringUtils.conversionDataForIn(momprocesscodes)+")     " +
                "    GROUP BY    " +
                "        dis.id     " +
                "    )     " +
//                " WHERE    " +
//                "    ROWNUM = 1 " +
                "");
        return sql;
    }

    public static StringBuilder findBzInfo(String userid) {
        StringBuilder sql = new StringBuilder("SELECT " +
                " bzgl.id, " +
                " bzgl.MOMTEAMNAME, " +
                " gsp.NAME_CHS AS MOMUSERNAME  " +
                " FROM " +
                "  DGMOMPTABOUTUSERS bu " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON bzgl.id = bu.parentid " +
                "  LEFT JOIN GSPUSER gsp ON gsp.id = bu.MOMEMPLOYEEID  " +
                " WHERE " +
                "  bzgl.MOMDATASTATE = 0  " +
                "  AND bu.MOMEMPLOYEEID = '"+userid+"'");
        return sql;
    }

    public static StringBuilder updateComponentBatchOrderXf(String batchIds) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set" +
                "  momby5 = 1 " +
                "  where id in ("+StringUtils.conversionDataForIn(batchIds)+")  ");
        return sql;
    }

    public static StringBuilder saveDgMomzdhbg() {
        StringBuilder sql = new StringBuilder(" insert into " +
                " DGMOMPTDGMOMGLFGMZDHBG " +
                " (ID," +
                "  MOMBGJLID," +
                "  MOMCREATEEDIT_CREATEDBY," +
                "  MOMCREATEEDIT_CREATEDON," +
                "  MOMWELDINGORDER," +
                "  MOMGATHERTIME," +
                "  MOMPARAMETER," +
                "  MOMPARAMETERVALUES,MOMDATASTATE) " +
                " VALUES " +
                " (?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }


    public static StringBuilder findxGxSql(String momProcessCodes, String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  dis.id   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDERDETAIL disd  " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = disd.DISPATCHORDERID   " +
                " WHERE  " +
                "  disd.HASDELETED = '0'   " +
                "  AND dis.HASDELETED = '0'   " +
                "  AND dis.BATCHCOMPONENTORDERID = '"+id+"'   " +
                "  AND dis.PROCESSNO IN ("+StringUtils.conversionDataForIn(momProcessCodes)+") ");
        return sql;
    }



    public static StringBuilder findxGxAllSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  dis.id," +
                "  nvl(dis.PROCESSNO,'0') PROCESSNO   " +
                " FROM  " +
                "   DGMOMPTDISPATCHORDERDETAIL disd  " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = disd.DISPATCHORDERID   " +
                " WHERE  " +
                "  disd.HASDELETED = 0   " +
                "  AND dis.HASDELETED = 0   " +
                "  AND dis.BATCHCOMPONENTORDERID = '"+id+"'   " +
                " ");
        return sql;
    }



    public static StringBuilder findGxJdSql(String momprocesscode, String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  bgjl.id   " +
                " FROM  " +
                "  DGMOMPTDGMOMGLSCZXBZBG bgjl  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDERDETAIL disd ON bgjl.MOMDISPATCHORDERDETAIL = disd.ID  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.id = disd.DISPATCHORDERID   " +
                " WHERE  " +
                "  bgjl.MOMBY2 IS NOT NULL   " +
                "  AND bgjl.MOMDATASTATE = '0'   " +
                "  AND disd.HASDELETED = '0'   " +
                "  AND dis.HASDELETED = '0'   " +
                "  AND dis.BATCHCOMPONENTORDERID = '"+id+"'   " +
                "  AND dis.PROCESSNO in ("+StringUtils.conversionDataForIn(momprocesscode)+") ");
        return sql;
    }

    public static StringBuilder findBarcodeCF(String Tbarcode,String Wbarcode,DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "   id   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
                " WHERE  " +
                "   xbk.MOMDATASTATE = '0'   " +
                "   AND (xbk.MOMBY3 like  '%"+Tbarcode+"%' or xbk.MOMBY3 like  '%"+Wbarcode+"%') " +
                "   and xbk.MOMJOBNUMBER  = '"+dgMomZzmKc.getMOMJOBNUMBER()+"' " +
                "   and xbk.MOMCOMPONENTDRAWINGNO = '"+dgMomZzmKc.getMOMCOMPONENTDRAWINGNO()+"' " +
                "   and xbk.MOMPARTDRAWINGNUMBER  = '"+dgMomZzmKc.getMOMPARTDRAWINGNUMBER()+"' " +
                //"   and xbk.MOMNOS  = '"+dgMomZzmKc.getMOMNOS()+"'  " +
                //"   and xbk.MOMSPELLINGID =  '"+dgMomZzmKc.getMOMSPELLINGID()+"' " +
                " ");
        return sql;
    }


    public static StringBuilder findBarcodeCF103(String Tbarcode,String Wbarcode,DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "   id   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
                " WHERE  " +
                "   xbk.MOMDATASTATE = '0'   " +
                "   AND (xbk.MOMBY3 like  '%"+Tbarcode+"%' or xbk.MOMBY3 like  '%"+Wbarcode+"%') " +
//                "   and xbk.MOMJOBNUMBER  = '"+dgMomZzmKc.getMOMJOBNUMBER()+"' " +
//                "   and xbk.MOMCOMPONENTDRAWINGNO = '"+dgMomZzmKc.getMOMCOMPONENTDRAWINGNO()+"' " +
//                "   and xbk.MOMPARTDRAWINGNUMBER  = '"+dgMomZzmKc.getMOMPARTDRAWINGNUMBER()+"' " +
                //"   and xbk.MOMNOS  = '"+dgMomZzmKc.getMOMNOS()+"'  " +
                //"   and xbk.MOMSPELLINGID =  '"+dgMomZzmKc.getMOMSPELLINGID()+"' " +
                " ");
        return sql;
    }

    //工号 、部件图号、零件图号、连续段号、拼法ID
    public static StringBuilder findBarcodeCF2(String Tbarcode, String Wbarcode, DgMomZzmKc dgMomZzmKc) {
        StringBuilder sql = new StringBuilder("SELECT  " +
                "   id   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLJEJKGLXBK xbk   " +
                " WHERE  " +
                "   xbk.MOMDATASTATE = '0'   " +
                "   AND (xbk.MOMBY3 like  '%"+Tbarcode+"%' or xbk.MOMBY3 like  '%"+Wbarcode+"%') " +
                "   and xbk.MOMJOBNUMBER  = '"+dgMomZzmKc.getMOMJOBNUMBER()+"' " +
                "   and xbk.MOMCOMPONENTDRAWINGNO = '"+dgMomZzmKc.getMOMCOMPONENTDRAWINGNO()+"' " +
                "   and xbk.MOMPARTDRAWINGNUMBER  = '"+dgMomZzmKc.getMOMPARTDRAWINGNUMBER()+"' " +
                "   and xbk.MOMNOS  = '"+dgMomZzmKc.getMOMNOS()+"'  " +
                "   and xbk.MOMSPELLINGID =  '"+dgMomZzmKc.getMOMSPELLINGID()+"'  ");
        return sql;
    }

    public static StringBuilder plUpdatesql(String ids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLHQYBZGL set momby7 = '2' " +
                " where id in ("+StringUtils.conversionDataForIn(ids)+") ");
        return sql;
    }

    public static StringBuilder findxGxAllByPartIDSql(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    NVL(ljdd.ZPPRODUCTIONSTATUS,'0') as PRODUCTIONSTATUS   " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                " WHERE    " +
                "    ljdd.HASDELETED = '0'     " +
                "    AND ord.COMPONENTTYPE = '0'   " +
                "    and ljdd.momby5 = 1 "+            //momby5管屏下发状态
                "     ");
        sql.append(" and ljdd.PARTORDERPLANID = '"+partorderplanid+"' ");
        return sql;
    }


    public static StringBuilder findxGxAllByPartIDSqlZT(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    NVL(ljdd.ZPPRODUCTIONSTATUS,'0') as PRODUCTIONSTATUS   " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                " WHERE    " +
                "    ljdd.HASDELETED = '0'     " +
                "    AND ord.COMPONENTTYPE = '0'   " +
                //"    and ljdd.momby5 = 1 "+            //momby5管屏下发状态
                "     ");
        sql.append(" and ljdd.PARTORDERPLANID = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder findxGxAllByPartIDSqlZT111(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    ljdd.ID,    " +
                "    NVL(ljdd.ZPPRODUCTIONSTATUS,'0') as PRODUCTIONSTATUS   " +
                " FROM    " +
                "    DGMOMPTCOMPONENTBATCHORDER ljdd    " +
                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON ljdd.COMPONENTORDERID = ord.ID "+
                " WHERE    " +
                "    ljdd.HASDELETED = '0'     " +
                "    AND ord.COMPONENTTYPE = '0'   " +
                "    and ljdd.momby5 = 1 "+            //momby5管屏下发状态
                "     ");
        sql.append(" and ljdd.PARTORDERPLANID = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder updateScGlStatue(String partorderplanid, String s) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglclfscgl " +
                " set MOMBY9='"+s+"' " +
                " where id = '"+partorderplanid+"' ");
        return sql;
    }

    //TO_NUMBER(NVL(scgl.momby12,'0'),'9999')
    public static StringBuilder updatePartInfo(String parttypeid, int size, String partorderplanid) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglclfscgl " +
                " set MOMBY13='"+parttypeid+"'," +
                " MOMBY12 = (TO_NUMBER(NVL(MOMBY12,'0'),'9999') + "+size+") " +
                " where id = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder updateScGlStatue2222(String partorderplanid, int ykssc) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglclfscgl " +
                " set " +
                " MOMBY11 = '"+ykssc+"' " +
                " where id = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder updateScGlStatue2222WC(String partorderplanid, int ykssc) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglclfscgl " +
                " set " +
                " MOMBY14 = '"+ykssc+"' " +
                " where id = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder findZzpInfoByBatchComponentOrderid(String batchcomponentorderid) {
        StringBuilder sql = new StringBuilder(" select id from dgmomptdgmomglljejkglxbk " +
                " where (momby1 = '"+batchcomponentorderid+"' " +
                " or MOMBATCHPRODUCTIONORDERID = '"+batchcomponentorderid+"') and MOMDATASTATE = '0'   ");
        return sql;
    }

    public static StringBuilder updateGPsql(String id) {
        StringBuilder sql = new StringBuilder(" update dgmomptcomponentbatchorder set momby5 = null "+
                "  where id in ("+StringUtils.conversionDataForIn(id)+")  ");
        return sql;
    }

    public static StringBuilder updatePartOrderSql(String partorderplanid,int size) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomglclfscgl " +
                " set " +
                " MOMBY12 = (TO_NUMBER(NVL(MOMBY12,'0'),'9999') - "+size+") " +
                " where id = '"+partorderplanid+"' ");
        return sql;
    }

    public static StringBuilder findDispatchOrderInfoByID(String dispatchorderid) {
        StringBuilder sql = new StringBuilder(" select  " +
                "  dis.id,  " +
                "  dis.qty,  " +
                "  dis.productionstatus,  " +
                "  dis.finishednum   " +
                "from  " +
                "  dgmomptdispatchorder dis   " +
                "where  " +
                "  dis.hasdeleted = '0'   " +
                "  and dis.id = '"+dispatchorderid+"' ");
        return sql;
    }

    public static StringBuilder findExtensionPlanInfoById(String plan_id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  jc.MOMDISPATCHINGDETAILORDERID,  " +
                "  jc.MOMBATCHPRODUCTIONORDERID,  " +
                "  jc.MOMPRODUCTIONLINESID," +
                "  jc.MOMPARTID,jc.id  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLLJSCZXJCBJH jc   " +
                " WHERE  " +
                "  jc.MOMDATASTATE = 0  " +
                "  AND jc.MOMBATNO = '"+plan_id+"' ");
        sql.append(" and jc.momstatus != 2 AND ROWNUM = 1  ");
        sql.append("  FOR UPDATE ");
        return sql;
    }


    public static StringBuilder updateComponentBatchOrderZZP(String batchcomponentorderid) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTBATCHORDER set " +
                " momby6 = 1 " +
                " where " +
                " id = '"+batchcomponentorderid+"'  ");
        return sql;
    }


    public static String queryCompentListSql(String drawing) {

        StringBuilder sql = new StringBuilder(" SELECT    " +
                "    *     " +
                " FROM    " +
                "    (    " +
                "    SELECT DISTINCT    " +
                "        com.DRAWING     " +
                "    FROM    " +
                "        DGMOMPTDGFGMCOMPONENT com     " +
                "    WHERE    " +
                "        com.ISDELETE = '0'     " +
                "        AND com.COMPNAME LIKE '%管屏%'     " +
                "        AND com.SSBJGUID = (    " +
                "        SELECT    " +
                "            aaa.SSBJGUID     " +
                "        FROM    " +
                "            (    " +
                "            SELECT    " +
                "                com.SSBJGUID,    " +
                "                com.SSBJBB     " +
                "            FROM    " +
                "                DGMOMPTDGFGMCOMPONENT com     " +
                "            WHERE    " +
                "                com.DRAWING = '"+drawing+"'     " +
                "                AND com.SEQNO = '0'     " +
                "                AND com.ISDELETE = '0'     " +
                "            ORDER BY    " +
                "                com.SSBJBB DESC     " +
                "            ) aaa     " +
                "        WHERE    " +
                "            ROWNUM = 1     " +
                "        )    " +
                "    )    " +
                " ORDER BY    " +
                "    DRAWING ");

        return sql.toString();
    }

    public static StringBuilder findNextLjInfo(String mompartsdrawingnumber, String drawing) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   MRL AS MOMMATERIALQUALITY,  " +
                "   PLMGUIGE AS SPECIFICATION   " +
                "FROM  " +
                "   DGMOMPTDGFGMCOMPONENT   " +
                "WHERE  " +
                "   SEQNO = (  " +
                "   SELECT  " +
                "      SEQNO || '/1'   " +
                "   FROM  " +
                "      DGMOMPTDGFGMCOMPONENT   " +
                "   WHERE  " +
                "      DRAWING = '"+drawing+"'   " +
                "      AND SSBJDH LIKE '"+mompartsdrawingnumber+"%'   " +
                "      AND COMPNAME LIKE '%管屏%'   " +
                "      AND SSBJBB = ( SELECT SSBJBB FROM ( SELECT SSBJBB FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '"+mompartsdrawingnumber+"' AND SEQNO = '0' ORDER BY SSBJBB DESC ) WHERE ROWNUM = 1 )   " +
                "   )   " +
                "   AND SSBJDH LIKE '"+mompartsdrawingnumber+"%'   " +
//              "   AND COMPNAME LIKE '%管子%'   " +
                "   AND SSBJBB = ( SELECT SSBJBB FROM ( SELECT SSBJBB FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '"+mompartsdrawingnumber+"' AND SEQNO = '0' ORDER BY SSBJBB DESC ) WHERE ROWNUM = 1 ) ");
        return sql;
    }

    public static StringBuilder updateTsInfoSql(String dispatchorderid) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTWELDQCTASK " +
                " set TASKSTATUS = '2' " +
                " where DISPATCHORDERID = '"+dispatchorderid+"'   ");
        return sql;
    }


    public static StringBuilder deleteDgMomBgRecordsMXSql(String dispatchorderids) {

        StringBuilder sql = new StringBuilder(" UPDATE dgmomptdgmomhqybzbgdmx  " +
                " SET MOMDATASTATE = 1  " +
                " WHERE    " +
                "    PARENTID IN ( SELECT ID FROM DGMOMPTDGMOMGLSCZXBZBG WHERE " +
                "    MOMDISPATCHORDER in ("+StringUtils.conversionDataForIn(dispatchorderids)+") AND MOMDATASTATE = 0 )  " +
                "    AND MOMDATASTATE = 0 ");
        return sql;

    }

    public static StringBuilder deleteDgMomBgRecordsSql(String dispatchorderids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLSCZXBZBG set MOMDATASTATE =  1  " +
                " WHERE MOMDISPATCHORDER in ("+StringUtils.conversionDataForIn(dispatchorderids)+")   ");
        return sql;
    }

    public static StringBuilder updatePgd(String dispatchorderids) {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDISPATCHORDER " +
                " SET PRODUCTIONSTATUS = 0,FINISHEDNUM = 0 WHERE ID IN ("+StringUtils.conversionDataForIn(dispatchorderids)+")    ");
        return sql;
    }

    public static StringBuilder updatePgdMx(String dispatchorderids) {
        StringBuilder sql = new StringBuilder("  UPDATE  DGMOMPTDISPATCHORDERDETAIL " +
                " SET REPORTSTATUS = 0,REPORTQTY = 0 WHERE DISPATCHORDERID IN ("+StringUtils.conversionDataForIn(dispatchorderids)+")   ");
        return sql;
    }
}




