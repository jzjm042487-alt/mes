package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.Bom;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.AssemblyPlan.DgMomScgl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

public class BomSql {


    public static StringBuilder bomListSql(Bom bom) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   dgfgmbom.id,  " +
                "   TO_CHAR(dgfgmbom.version,'YYYY-MM-DD HH24:MI:SS') as version,  " +
                "   dgfgmbom.mombatchquantity,"+
                "   dgfgmbom.momlotquantity,"+
                "   dgfgmbom.mombomid,  " +
                "   dgfgmbom.mompbomid,  " +
                "   dgfgmbom.momcomponentid,  " +
                "   dgfgmbom.momcomponentgid,  " +
                "   dgfgmbom.momcomponentpid,  " +
                "   dgfgmbom.momconversionquantity,  " +
                "   dgfgmbom.momssbjguid,  " +
                "   dgfgmbom.momversionnumber,  " +
                "   dgfgmbom.momcreateedit_createdby AS momcreateeditcreatedby,  " +
                "   TO_CHAR(dgfgmbom.momcreateedit_createdon,'YYYY-MM-DD HH24:MI:SS') AS momcreateeditcreatedon,  " +
                "   dgfgmbom.momby9,  " +
                "   dgfgmbom.momby10,  " +
                "   dgfgmbom.momworkshopid,  " +
                "   dgfgmbom.momlevelcode,  " +
                "   dgfgmbzcomponent.momcomponentdrawing,  " +
                "   dgfgmbzcomponent.momcomponentname,  " +
                "   dgfgmbzcomponent.mommaterial,  " +
                "   dgfgmcomponent.PLMGUIGE as momspecification,  " +
                "   dgfgmcomponent.blanksize,  " +
                "   dgfgmcomponent.sjbz,  " +
                "   dgfgmcomponent.seqno,  " +
                "   dgfgmcomponent.singleweight,  " +
                "   dgfgmcomponent.de,  " +
                "   dgfgmcomponent.zjlxh,  " +
                "   dgfgmcomponent.qty,  " +
                "   dgfgmcomponent.compcode,  " +
                "   dgfgmcomponent.ssbjdh,  " +
                "   dgfgmcomponent.gybz,  " +
                "   dgfgmcomponent.sumweight," +
                "   dgfgmbzcomponent.momthick,    " +
                "    dgfgmbzcomponent.momwallthickness,    " +
                "    dgfgmbzcomponent.momdiameter,    " +
                "    dgfgmbzcomponent.momcomponentheight,    " +
                "    dgfgmbzcomponent.momcomponentlength,    " +
                "    dgfgmbzcomponent.momcomponentwidth,dgfgmcomponent.ljlb,dgfgmcomponent.routeline   " +
                "FROM  " +
                "   dgmomptdgfgmbom dgfgmbom  " +
                "   LEFT JOIN dgmomptdgfgmbzcomponent dgfgmbzcomponent ON dgfgmbom.momcomponentid = dgfgmbzcomponent.id  " +
                "   LEFT JOIN dgmomptdgfgmcomponent dgfgmcomponent ON dgfgmbom.momcomponentgid = dgfgmcomponent.id   " +
                "WHERE  ");
        sql.append("   dgfgmbom.momdatastate = '0'    " +
                "     and dgfgmbzcomponent.momdatastate = '0'    " +
                "     and dgfgmcomponent.isdelete = '0'  ");
        if(bom!=null){
            if(!StringUtils.isEmpty(bom.getMOMSSBJGUID())){
                sql.append(" and dgfgmbom.momssbjguid = '"+bom.getMOMSSBJGUID()+"'");
            }
            if(!StringUtils.isEmpty(bom.getMOMCOMPONENTDRAWING())){
                sql.append(" and dgfgmcomponent.ssbjdh = '"+bom.getMOMCOMPONENTDRAWING()+"/厂内生产'");
            }
            if(!StringUtils.isEmpty(bom.getMOMVERSIONNUMBER())){
                sql.append(" and dgfgmbom.momversionnumber = '"+bom.getMOMVERSIONNUMBER()+"'");
            }
            if(!StringUtils.isEmpty(bom.getCOMPCODE())){
                sql.append(" and dgfgmcomponent.compcode like '%"+bom.getCOMPCODE()+"%'");
            }
            if(!StringUtils.isEmpty(bom.getMOMCOMPONENTNAME())){
                sql.append(" and dgfgmbzcomponent.momcomponentname like '%"+bom.getMOMCOMPONENTNAME()+"%'");
            }

            if(StringUtils.isNotEmpty(bom.getSEARCHTIME1())){
                sql.append(" and dgfgmbom.version >= TO_DATE( '"+bom.getSEARCHTIME1()+"', 'YYYY-MM-DD HH24:MI:SS' )  ");
            }

            if(StringUtils.isNotEmpty(bom.getSEARCHTIME2())){
                sql.append(" and dgfgmbom.version <= TO_DATE( '"+bom.getSEARCHTIME2()+"', 'YYYY-MM-DD HH24:MI:SS' )  ");
            }
        }
        sql.append(" ORDER BY  " +
                "    dgfgmbom.momversionnumber ASC,dgfgmbom.momssbjguid,dgfgmcomponent.zjlxh ASC  " +
                "     ");
        return sql;
    }

    public static StringBuilder bomCountSql(Bom bom) {
        StringBuilder sql = new StringBuilder(" SELECT  count(1) " +
                "FROM  " +
                "   dgmomptdgfgmbom dgfgmbom  " +
                "   LEFT JOIN dgmomptdgfgmbzcomponent dgfgmbzcomponent ON dgfgmbom.momcomponentid = dgfgmbzcomponent.id  " +
                "   LEFT JOIN dgmomptdgfgmcomponent dgfgmcomponent ON dgfgmbom.momcomponentgid = dgfgmcomponent.id   " +
                "WHERE  ");
        sql.append("   dgfgmbom.momdatastate = '0'    " +
                "     and dgfgmbzcomponent.momdatastate = '0'    " +
                "     and dgfgmcomponent.isdelete = '0'  ");
        if(bom!=null){
            if(!StringUtils.isEmpty(bom.getMOMSSBJGUID())){
                sql.append(" and dgfgmbom.momssbjguid = '"+bom.getMOMSSBJGUID()+"'");
            }
            if(!StringUtils.isEmpty(bom.getMOMCOMPONENTDRAWING())){
                sql.append(" and dgfgmcomponent.ssbjdh = '"+bom.getMOMCOMPONENTDRAWING()+"/厂内生产'");
            }
            if(!StringUtils.isEmpty(bom.getMOMVERSIONNUMBER())){
                sql.append(" and dgfgmbom.momversionnumber = '"+bom.getMOMVERSIONNUMBER()+"'");
            }
            if(!StringUtils.isEmpty(bom.getCOMPCODE())){
                sql.append(" and dgfgmcomponent.compcode = '"+bom.getCOMPCODE()+"'");
            }
            if(!StringUtils.isEmpty(bom.getMOMCOMPONENTNAME())){
                sql.append(" and dgfgmbzcomponent.momcomponentname = '"+bom.getMOMCOMPONENTNAME()+"'");
            }

            if(StringUtils.isNotEmpty(bom.getSEARCHTIME1())){
                sql.append(" and dgfgmbom.version >= TO_DATE( '"+bom.getSEARCHTIME1()+"', 'YYYY-MM-DD HH24:MI:SS' )  ");
            }

            if(StringUtils.isNotEmpty(bom.getSEARCHTIME2())){
                sql.append(" and dgfgmbom.version <= TO_DATE( '"+bom.getSEARCHTIME2()+"', 'YYYY-MM-DD HH24:MI:SS' )  ");
            }
        }
        return sql;
    }




    public static StringBuilder findPartDraw(Bom bom) {
        StringBuilder sql = new StringBuilder(" select  " +
                "  distinct  " +
                "  drawing as momcomponentdrawing   " +
                " from  " +
                "  dgmomptdgfgmcomponent   " +
                " where  " +
                "  isdelete = 0   " +
                "  and seqno = '0'   " +
                "  and substr( farm, 1, 3 ) in ( '101', '102', '103','104','106','201' )   ");
        if(bom!=null){
            if(!StringUtils.isEmpty(bom.getMOMCOMPONENTDRAWING())){
                sql.append(" and drawing like '"+bom.getMOMCOMPONENTDRAWING()+"%'");
            }
        }
        sql.append(" order by drawing ");
        return sql;
    }

    public static StringBuilder findGYLXCount(ProcessRoute processroute) {
        StringBuilder sql = new StringBuilder(" select count(1) from ( ");
        sql.append(findGYLX(processroute));
        sql.append(" ) ");
        return sql;
    }

    public static StringBuilder findGYLX(ProcessRoute processroute) {
        StringBuilder sql = new StringBuilder("  select    " +
                "    dgfgmprocessroute.id,    " +
                "    to_char( dgfgmprocessroute.version, 'yyyy-mm-dd hh24:mi:ss' ) as version,    " +
                "    dgfgmprocessroute.momversionnumber,    " +
                "    dgfgmprocessroute.momfilenumbers,    " +
                "    dgfgmcomponent.seqno,    " +
                "    dgfgmcomponent.drawing,    " +
                "    dgfgmcomponent.ssbjguid,    " +
                "    dgfgmcomponent.zjlxh,    " +
                "    dgfgmcomponent.ssbjdh,    " +
                "    dgfgmcomponent.compname," +
                "    dgfgmcomponent.ljlb,dgfgmcomponent.routeline,bom.momby9,  bom.id as bomid   " +
                " from    " +
                "    dgmomptdgfgmprocessroute dgfgmprocessroute    " +
                "    left join dgmomptdgfgmcomponent dgfgmcomponent on dgfgmprocessroute.momcomponentgid = dgfgmcomponent.id     " +
                "    LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.momcomponentgid = dgfgmcomponent.ID "+
                " where    " +
                "    dgfgmprocessroute.momdatastate = '0'     " +
                "    and dgfgmcomponent.isdelete = '0'     ");
        if(processroute!=null){
            if(StringUtils.isNotEmpty(processroute.getSSBJDH())){
                sql.append(" and dgfgmcomponent.ssbjdh = '"+processroute.getSSBJDH()+"/厂内生产' ");
            }
            if(StringUtils.isNotEmpty(processroute.getDRAWING())){
                sql.append(" and dgfgmcomponent.drawing like '%"+processroute.getDRAWING()+"%' ");
            }
            if(StringUtils.isNotEmpty(processroute.getMOMCOMPONENTNAME())){
                sql.append(" and dgfgmcomponent.compname like '%"+processroute.getMOMCOMPONENTNAME()+"%' ");
            }
            if(StringUtils.isNotEmpty(processroute.getMOMFILENUMBERS())){
                sql.append(" and dgfgmprocessroute.momfilenumbers like '%"+processroute.getMOMFILENUMBERS()+"%' ");
            }
            if(StringUtils.isNotEmpty(processroute.getMOMVERSIONNUMBER())){
                sql.append(" and dgfgmprocessroute.momversionnumber like '%"+processroute.getMOMVERSIONNUMBER()+"%' ");
            }
        }
        sql.append(
                " order by    " +
                        "    dgfgmcomponent.ssbjguid asc,    " +
                        "    dgfgmcomponent.zjlxh asc ");
        return sql;
    }

//    /**
//     * 一体化数据：根据原文件号查询一体化文件号（CARDNAMEHZ）
//     */
//    public static StringBuilder findCardNameHzByCardNames(String momfilenumbers) {
//        StringBuilder sql = new StringBuilder(" SELECT DISTINCT (t.CARDNAMEHZ || '@' || NVL(mx.WORKSPACE, '未知')) AS MOMFILENUMBERS " +
//                " FROM DGMOMPTMOMDGFGMPLMGYK t " +
//                " LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX mx ON t.ID = mx.PARENTID " +
//                " WHERE " + StringUtils.buildInCondition("t.ID", momfilenumbers) + " " +
//                " ");
//        return sql;
//    }

    /**
     * 一体化数据：根据多个主表ID批量查询文件号映射（ID -> CARDNAMEHZ@WORKSPACE）
     */
    public static StringBuilder findCardNameHzByCardIdsBatch(String ids) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT " +
                " t.ID AS ID, " +
                " (NVL(t.CARDNAMEHZ, '工艺文件号未维护') || '@' || NVL(mx.WORKSPACE, '工序生成车间未维护')) AS MOMFILENUMBERS " +
                " FROM DGMOMPTMOMDGFGMPLMGYK t " +
                " LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX mx ON t.ID = mx.PARENTID " +
                " WHERE " + StringUtils.buildInCondition("t.ID", ids) + " ");
        return sql;
    }




    /**
     * 一体化：按文件号（CARDNAMEHZ）或图号（LJTH）模糊搜索 DGMOMPTMOMDGFGMPLMGYK
     * keyword 需已转义单引号（在 Service 中处理）
     */
    public static StringBuilder findYthFileNumberFuzzy(String keywordSafe) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                " max(t.id) id, " +
                " t.CARDNAMEHZ AS MOMFILENUMBERS, " +
                " t.SSBJGUID BJINFO, " +
                " t.LJTH DRAWING " +
                " FROM DGMOMPTMOMDGFGMPLMGYK t " +
                " LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX mx ON t.ID = mx.PARENTID " +
                " WHERE (t.CARDNAMEHZ LIKE '%" + keywordSafe + "%' OR t.LJTH LIKE '%" + keywordSafe + "%') " +
                " GROUP BY t.CARDNAMEHZ, t.SSBJGUID, t.LJTH " +
                " ORDER BY t.CARDNAMEHZ ");
        return sql;
    }

    /**
     * 文件汇总：按文件号（FILENAME）或图号（SPAREDRAWINGNUMBER）模糊搜索
     * keyword 需已转义单引号（在 Service 中处理）
     */
    public static StringBuilder findFileSummaryByFileNameFuzzy(String keywordSafe) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT " +
                " REPLACE(wj.SSBJDH, '/厂内生产', '-'||wj.SSBJBB) AS BJINFO, " +
                " wj.FILENAME MOMFILENUMBERS, wj.FILENAME id, " +
                " wj.SPAREDRAWINGNUMBER DRAWING " +
                " FROM DGMOMPTDGFGMFILESUMMARY wj " +
                " WHERE (wj.FILENAME LIKE '%" + keywordSafe + "%' OR wj.SPAREDRAWINGNUMBER LIKE '%" + keywordSafe + "%') " +
                " ORDER BY wj.FILENAME ");
        return sql;
    }




    public static StringBuilder findGYLXMX(ProcessRoute processroute) {
        StringBuilder sql = new StringBuilder(" select  " +
                "   mx.id,  " +
                "   mx.momaptitude,  " +
                "   mx.momequipmenttype,  " +
                "   mx.momfilenumbers,  " +
                "   card.HJGS as momhjmanhour,  " +
                "   mx.momprocedurecode,  " +
                "   mx.momprocedurecontent,  " +
                "   mx.momprocedureld,  " +
                "   mx.momprocedurename,  " +
                "   mx.momprocedurenumber,  " +
                "   mx.momprocedworkshop,  " +
                "   mx.momqualitypoint,  " +
                "   mx.momsupportingfileheat,  " +
                "   mx.momsupportingfilewl,  " +
                "   mx.momzjmanhour,card.djgs   " +
                " from  " +
                "    dgmomptdgfgmprocessroutemx mx  " +
                " left join dgmomptdgfgmprocesscard card  on card.id = mx.momprocedureld  " +
                " where  " +
                "   mx.momdatastate = '0'   " +
                "   and mx.parentid = '"+processroute.getID()+"' ");
        sql.append(" order by mx.momfilenumbers,mx.momprocedurenumber ");
        return sql;
    }

    public static StringBuilder findPartBBDraw(Bom bom) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   SSBJBB as momversionnumber  " +
                " FROM  " +
                "   dgmomptdgfgmcomponent   " +
                " WHERE  " +
                "   isdelete = 0   " +
                "   AND seqno = '0'   " +
                "   AND substr( farm, 1, 3 ) IN ( '101', '102', '103','104','106','201' )   " +
                "   AND drawing = '"+bom.getMOMCOMPONENTDRAWING()+"'   ");
        sql.append(" ORDER BY  " +
                "   SSBJBB ");
        return sql;
    }

    public static StringBuilder findLjLbList(Bom bom) {

        StringBuilder sql = new StringBuilder(" SELECT DISTINCT    " +
                "    ljlb.MOMCOMPONENTTYPENAME     " +
                " FROM    " +
                "    DGMOMPTDGYJYPARTCATEGORY ljlb    " +
                "    LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON ljlb.MOMFACTORY = gc.ID     " +
                " WHERE    " +
                "    ljlb.MOMDATASTATE = '0'     " +
                "    AND ljlb.MOMFACTORY IS NOT NULL     " +
                "    AND gc.MOMFACTORYNAME_CHS LIKE (    " +
                "    SELECT    " +
                "        '%' || substr( com.FARM, 1, 3 ) || '%' FARM     " +
                "    FROM    " +
                "        dgmomptdgfgmcomponent com     " +
                "    WHERE    " +
                "        com.SEQNO = '0'     " +
                "        AND com.ISDELETE = '0'     " +
                "    AND com.SSBJGUID = '"+bom.getMOMSSBJGUID()+"'     " +
                "    ) ");
        return sql;
    }


    public static StringBuilder updateWl(String momcomponentid,String newljlb) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMBZCOMPONENT     " +
                " SET MOMBY5 = '"+newljlb+"'     " +
                " WHERE    " +
                "    ID = '"+momcomponentid+"' ");
        return sql;
    }

    public static StringBuilder updateLjqd(String momcomponentid, String newljlb) {
        StringBuilder sql = new StringBuilder(" UPDATE dgmomptdgfgmcomponent     " +
                " SET LJLB = '"+newljlb+"'     " +
                " WHERE    " +
                "    ID IN ( SELECT bom.MOMCOMPONENTGID FROM DGMOMPTDGFGMBOM bom WHERE " +
                " bom.MOMDATASTATE = '0' AND bom.MOMCOMPONENTID = '"+momcomponentid+"' )  ");

        return sql;
    }

    public static StringBuilder updateLjdd(String momcomponentid, String newljlb) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTORDER     " +
                " SET LJLB = '"+newljlb+"'     " +
                " WHERE    " +
                "     MATERIALID = '"+momcomponentid+"'  ");
        return sql;
    }


    public static StringBuilder updateLjddfp(String momcomponentid, String newljlb) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTCOMPONENTBATCHORDER     " +
                " SET LJLB = '"+newljlb+"'     " +
                " WHERE    " +
                "     MATERIALID = '"+momcomponentid+"'  ");
        return sql;
    }


    public static StringBuilder updateProcessRoutSql(ProcessRoute processRoute) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGFGMPROCESSROUTE " +
                " set MOMFILENUMBERS = '"+processRoute.getMOMNEWFILENUMBERS()+"'  " +
                " where id = '"+processRoute.getID()+"' ");
        return sql;
    }

    public static StringBuilder findProcessRouteMxSql(ProcessRoute processRoute) {
        StringBuilder sql = new StringBuilder(" select id from " +
                " DGMOMPTDGFGMPROCESSROUTEMX " +
                " where PARENTID = '"+processRoute.getID()+"'    ");
        return sql;
    }

    public static StringBuilder updateZJD(String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGFGMPROCESSROUTEMX " +
                " set momqualitypoint = null " +
                " where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder updateZJD(String id, String momqualitypoint) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGFGMPROCESSROUTEMX " +
                " set momqualitypoint = '"+momqualitypoint+"' " +
                " where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder updateBjBBSql(DgMomScgl scgl) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLCLFSCGL    " +
                " SET momby6 = '"+scgl.getSSBJBB()+"'    " +
                " WHERE   " +
                "    MOMJOBNUMBER = '"+scgl.getMOMJOBNUMBER()+"'    " +
                "    AND MOMPARTSDRAWINGNUMBER = '"+scgl.getMOMPARTSDRAWINGNUMBER()+"' ");
        return sql;
    }

    public static StringBuilder findBjBbSql(DgMomScgl scgl) {

        StringBuilder sql = new StringBuilder(" SELECT     " +
                "  DISTINCT     " +
                "     com.SSBJGUID as SSBJID,     " +
                "     com.SSBJBB      " +
                " FROM     " +
                "     DGMOMPTDGFGMCOMPONENT com      " +
                " WHERE     " +
                "     com.ISDELETE = '0'      " +
                "     AND com.DRAWING = '"+scgl.getDRAWING()+"'      " +
                "     AND SEQNO = '0'      " +
                " ORDER BY     " +
                "     com.SSBJBB ");

        return sql;
    }

    public static StringBuilder findPartInfo(DgMomScgl scgl) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  scgl.ID,  " +
                "  scgl.SSBJID  " +
                " FROM  " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl  " +
                " WHERE  " +
                "  scgl.MOMJOBNUMBER = '"+scgl.getMOMJOBNUMBER()+"'  " +
                "  AND scgl.MOMPARTSDRAWINGNUMBER = '"+scgl.getMOMPARTSDRAWINGNUMBER()+"'  " +
                "  AND scgl.HASDELETED = '0' ");
        return sql;
    }


    public static StringBuilder findGylxSql(String ssbjid) {
        StringBuilder sql = new StringBuilder(" SELECT    " +
                "  dgfgmprocessroute.id,    " +
                "  to_char(dgfgmprocessroute.version, 'yyyy-mm-dd hh24:mi:ss') AS version,    " +
                "  dgfgmprocessroute.momversionnumber,    " +
                "  dgfgmprocessroute.momfilenumbers,    " +
                "  dgfgmcomponent.seqno,    " +
                "  dgfgmcomponent.drawing,    " +
                "  dgfgmcomponent.ssbjguid,    " +
                "  dgfgmcomponent.zjlxh,    " +
                "  dgfgmcomponent.ssbjdh,    " +
                "  dgfgmcomponent.compname,    " +
                "  dgfgmcomponent.ljlb,    " +
                "  dgfgmcomponent.routeline,bom.momby9,bom.id as bomid    " +
                " FROM    " +
                "   dgmomptdgfgmprocessroute dgfgmprocessroute    " +
                "   LEFT JOIN dgmomptdgfgmcomponent dgfgmcomponent ON dgfgmprocessroute.momcomponentgid = dgfgmcomponent.id    " +
                "   LEFT JOIN DGMOMPTDGFGMBOM bom ON bom.momcomponentgid = dgfgmcomponent.ID "+
                " WHERE    " +
                "   dgfgmprocessroute.momdatastate = '0'    " +
                "   AND dgfgmcomponent.isdelete = '0'    " +
                "   AND dgfgmcomponent.SSBJGUID in ("+StringUtils.conversionDataForIn(ssbjid)+")    " +
                "   AND bom.momdatastate = '0' "+
                " ORDER BY    " +
                "   dgfgmcomponent.ssbjguid ASC,    " +
                "   dgfgmcomponent.zjlxh ASC  ");
        return sql;
    }

    public static StringBuilder findBjddList(DgMomScgl scgl) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  scgl.MOMJOBNUMBER || '--' || scgl.MOMPARTSDRAWINGNUMBER AS BJINFO,  " +
                "  scgl.SSBJID  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL scgl " +
                "  LEFT JOIN DGMOMPTGCJMSYMGCGL gcgl ON gcgl.ID = scgl.MOMWORKSHOPLD  " +
                " WHERE  " +
                "  scgl.MOMPROJECTPLAN >= '"+scgl.getMOMPROJECTPLANSTART()+"'  " +
                "  AND scgl.MOMPROJECTPLAN <= '"+scgl.getMOMPROJECTPLANEND()+"'  " +
                "  AND scgl.HASDELETED = '0'  " +
                "  AND scgl.SSBJID IS NOT NULL " +
                "  AND gcgl.MOMFACTORYNAME_CHS LIKE '%106%'  " +
                " ORDER BY  " +
                "  scgl.MOMPROJECTPLAN DESC ");
        return sql;
    }



    public static StringBuilder findGylxSql111(String ssbjid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  dgfgmprocessroute.id  " +
                "FROM  " +
                "  dgmomptdgfgmprocessroute dgfgmprocessroute  " +
                "  LEFT JOIN dgmomptdgfgmcomponent dgfgmcomponent ON dgfgmprocessroute.momcomponentgid = dgfgmcomponent.id  " +
                "WHERE  " +
                "  dgfgmprocessroute.momdatastate = '0'  " +
                "  AND dgfgmcomponent.isdelete = '0'  " +
                "  AND dgfgmcomponent.SSBJGUID = '"+ssbjid+"'  " +
                "  AND dgfgmcomponent.routeline NOT LIKE '%外购%'  " +
                "  AND dgfgmprocessroute.MOMFILENUMBERS IS NULL ");
        return sql;
    }


    public static StringBuilder findPartOrderID(String jobNumber, String partsDrawingNumbers) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  ID  " +
                " FROM  " +
                "  DGMOMPTDGMOMGLCLFSCGL  " +
                " WHERE  " +
                "  MOMJOBNUMBER = '"+jobNumber+"'  " +
                "  AND MOMPARTSDRAWINGNUMBER = '"+partsDrawingNumbers+"'  " +
                "  AND HASDELETED = '0' ");
        return sql;
    }

    public static StringBuilder findLjQDFPID(List<String> bjOrderIDs) {
        String inClause = StringUtils.conversionDataForIn(bjOrderIDs.stream().collect(Collectors.joining(",")));
        StringBuilder sql = new StringBuilder("SELECT b.ID " +
                "FROM DGMOMPTCOMPONENTBATCHORDER b " +
                "WHERE b.PARTORDERPLANID IN (" + inClause + ") " +
                "  AND b.HASISSUED = '0' " +
                "  AND b.HASDELETED = '0' " +
                "  AND EXISTS ( " +
                "        SELECT 1 " +
                "        FROM DGMOMPTDGFGMPROCESSROUTEMX mx " +
                "        WHERE mx.MOMCOMPONENTGID = b.COMPONENTGID " +
                "          AND mx.momdatastate = '0' " +
                "      )");
        return sql;
    }

    public static StringBuilder updateLjLbSql(ProcessRoute processRoute) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGFGMBOM    " +
                " SET momby9 = '"+processRoute.getMOMBY9()+"'    " +
                " WHERE   " +
                "  id = '"+processRoute.getBOMID()+"' ");
        return sql;
    }

}



