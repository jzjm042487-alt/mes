package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machiningPlan106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class MachiningPlanService106Sql {
    public static String queryComponentData(StringBuilder reSql, String wordStr, String status) {
        StringBuilder sql = new StringBuilder();
        sql.append("  (");
        int i = 0;
        for (String s : wordStr.split("，")) {
            if (i == 0)
                sql.append("  dis.processname like '%" + s + "%'");
            else
                sql.append(" or dis.processname like '%" + s + "%'");
            i++;
        }
        sql.append(" )");

        if (status.equals(Number.ZERO.getNumber())) {
            reSql.insert(0, "SELECT  *  FROM  ( ");
            reSql.append(" )  WHERE  rn =1 ");
        } else if (status.equals(Number.FIRST.getNumber())) {
            reSql.append(" order by momPartsDrawingNumber ");
        } else if (status.equals(Number.TWO.getNumber())) {
            reSql.append(" order by to_number(dis.PROCESSSERIALNUMBER) ");
        }
        return reSql.toString().replace("#{param}", sql.toString());
    }
    public static String queryComponentDetailData(PartOrder partOrder){
        StringBuilder sql = new StringBuilder(queryComponentDetailData);
        if(ObjectUtil.isNotEmpty(partOrder))
            if(ObjectUtil.isNotEmpty(partOrder.getMomComponentName())){
                String[] arr =partOrder.getMomComponentName().split(" ");
                sql.append("  and nt.COMPNAME='"+arr[0]+"' ");
                if(arr.length==1||arr[1]==null)
                    sql.append(" AND nt.PLMGUIGE is null ");
                else
                    sql.append(" AND nt.PLMGUIGE='"+arr[1]+"' ");
            }
        sql.append(" order by momPartsDrawingNumber ");
        return sql.toString();
    }
    public static final String queryComponentData = "WITH ComponentData AS ( " +
            "    SELECT DISTINCT " +
            "        nt.id AS MOMCOMPONENTID, " +
            "        er.id, " +
            "        er.JOBNUMBER AS momJobNumber, " +
            "        er.PARTSDRAWINGNUMBER, " +
            "        er.PARTORDERPLANID momPartOrderId," +
            "        er.materialid AS mommaterialid, " +
            "        nt.DRAWING AS MomComponentDrawNo, nt.COMPNAME,nt.COMPCODE," +
            "        concat(concat(nt.COMPNAME,' '),nt.PLMGUIGE) AS MomComponentName, "+
            "        nt.MRL AS MomMaterial, " +
            "        nt.DIAMETER AS MomOutsideDiameter, " +
            "        nt.WALLTHICK AS MomWallThickness, " +
            " nt.SINGLEWEIGHT AS MomWeight, " +
            "        nt.PLMGUIGE AS MomMatter, " +
            "        nt.BLANKSIZE AS MomCuttingSize, " +
            "        nt.ROUTELINE AS MomProcessRoute, " +
            "        nt.qty, nt.SEQNO momComponentNo,nt.LJLB  momComponentType," +
            "        bat.id AS momBatchOrderId " +
            "    FROM " +
            "        DGMOMPTDGFGMCOMPONENT nt " +
            "        LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.COMPONENTGID = nt.id AND er.hasdeleted = 0 " +
            " LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel " +
            "    ON rel.COMPONENTORDERID = er.id  " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id=rel.BATCHORDERID AND bat.HASDELETED='0' " +
            "        LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
            "        LEFT JOIN DGMOMPTDGMOMGLLJBJHBGZMX106 mx on  mx.MOMDATASTATE='0' and instr(er.PARTSDRAWINGNUMBER,mx.mompartdrawno)>0 " +

            "    WHERE " +
//            "        nt.MRL != '装配件'  " +
            "         nt.ROUTELINE NOT LIKE '%外购%'  " +
            "        AND nt.ROUTELINE NOT LIKE '%外委%'  " +
            "        AND nt.ROUTELINE NOT LIKE '%外协%'  " +
            "        AND nt.mrl IS NOT NULL  " +
            "        AND dis.processno IN ( " +
            "            SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "            FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "            JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "            JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "            WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "            AND gxgl.MOMPROCESSNAME = '机加') " +
            "        AND er.JOBNUMBER = ?  " +
            "   " +
            ") " ;
    public static final String SQL_GET_PROCESS_LIST =
            "SELECT * FROM( " +
                    "SELECT " +
                    "    MOMCOMPONENTID, " +
                    "    momJobNumber, " +
                    "    mommaterialid, " +
                    "    MomComponentDrawNo, " +
                    "    MomComponentName, " +
                    "    MomMaterial, " +
                    "    MomOutsideDiameter, " +
                    "    MomWallThickness,MomWeight, " +
                    "    MomMatter, " +
                    "    MomCuttingSize, " +
                    "    MomProcessRoute,MOMCOMPONENTNO,momComponentType, " +
                    "LISTAGG(mompartOrderId, ',') WITHIN GROUP (ORDER BY mompartOrderId) OVER (PARTITION BY MomComponentDrawNo, COMPCODE, mx.parentid) AS momPartOrderIds,"+
                    "    ( " +
                    "        SELECT SUM(bl.MomBLQty)  " +
                    "        FROM DGMOMPTDGMOMGLLJJSCZXBLB106 bl  " +
                    "        WHERE t.MomComponentDrawNo = bl.MomCompDrawNo  " +
                    "        AND t.momJobNumber = bl.MOMJOBNUMBER  " +
                    "    AND (  t.MomComponentName = bl.MOMCOMPDRAWNAME  OR bl.MOMCOMPDRAWNAME =t.COMPNAME or bl.momCompCode=t.COMPCODE)  " +
                    "  and instr(bl.momPartOrderIds,t.mompartOrderId)>0   " +
                    "        AND bl.MOMTYPE = '1' and bl.momdatastate='0'  " +
                    "    ) AS momPlannedQuantity, " +
                    "    momBatchOrderId,COMPCODE momCompCode, " +
                    "    SUM(qty) OVER (PARTITION BY MomComponentDrawNo,COMPCODE,mx.parentid) AS MomDesignQuantity, " +
                    "    ROW_NUMBER() OVER (PARTITION BY MomComponentDrawNo,COMPCODE,mx.parentid ORDER BY MOMCOMPONENTID DESC) AS rn " +
                    " FROM ComponentData t" +
                    " LEFT JOIN DGMOMPTDGMOMGLLJBJHBGZMX106 mx on  mx.MOMDATASTATE='0' and instr(t.PARTSDRAWINGNUMBER,mx.mompartdrawno)>0 " +
                    " )  WHERE rn=1 " ;
    public static final String queryProcessSql = "SELECT MOMPROCEDUREKEYWORD FROM DGMOMPTDGMOMGLLXRWPZ WHERE  MOMDATASTATE ='0' AND MOMTEAMID='bbaafe6b-191c-4801-936c-c7392b16db2b' ";
    public static final String queryComponentDetailData = "SELECT  DISTINCT " +
            " nt.id MOMCOMPONENTID, " +
            " nt.SEQNO MomComponentNo, " +
            " er.JOBNUMBER momJobNumber, " +
            " er.PARTSDRAWINGNUMBER momPartsDrawingNumber," +
            " nt.DRAWING MomComponentDrawNo, " +
            " nt.COMPNAME MomComponentName, " +
            " nt.MRL MomMaterial, " +
            " nt.DIAMETER MomOutsideDiameter, " +
            " nt.WALLTHICK MomWallThickness, " +
            " nt.PLMGUIGE MomMatter, " +
            " nt.BLANKSIZE MomCuttingSize, " +
            " nt.ROUTELINE MomProcessRoute, " +
            " er.JOBNUMBER momJobNumber," +
            " er.materialid mommaterialid, " +
            " nt.SINGLEWEIGHT  AS MomWeight, " +
            " to_number(nvl(nt.qty,0))  AS MomDesignQuantity " +
            "FROM " +
            " DGMOMPTDGFGMCOMPONENT nt " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.COMPONENTGID = nt.id  " +
            " AND er.hasdeleted = '0' " +
            " LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel " +
            "    ON rel.COMPONENTORDERID = er.id  " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id=rel.BATCHORDERID AND bat.HASDELETED='0' " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
            "WHERE " +
            " nt.MRL != '装配件'  " +
            " AND nt.ROUTELINE NOT LIKE '%外购%' " +
            " AND nt.ROUTELINE NOT LIKE '%外委%' " +
            " AND nt.ROUTELINE NOT LIKE '%外协%' " +
            " AND nt.mrl IS NOT NULL " +
//            " and #{param} " +
            " AND er.JOBNUMBER = ?  " +
            " and nt.DRAWING=? " +
            "  AND dis.processno IN ( " +
            " SELECT DISTINCT " +
            " pr.MOMPROCESSCODE  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            " JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
            " AND gxmx.MOMDATASTATE = '0' " +
            " JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID  " +
            " AND pr.MOMDATASTATE = '0'  " +
            " WHERE " +
            " gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND gxgl.MOMPROCESSNAME = '机加'  " +
            " ) " ;
    public static final String getProcessListSql = "SELECT DISTINCT " +
            " dis.ID," +
            " dis.processno PROCESSCODE," +
            " dis.PROCESSCONTENT PROCESSCONTENT, " +
            " dis.PROCESSNAME PROCESSNAME," +
            " dis.SINGLEMANHOUR PROCESSHOUR," +
            " dis.SDDJHOUR,dis.SDHJHOUR,dis.SDZJHOUR," +
            " dis.PROCESSSERIALNUMBER PROCESSSERIALNUMBER," +
            " dis.TEAMPLANFINISHQTY  " +
            "FROM " +
            "  DGMOMPTDISPATCHORDER dis  " +
            "WHERE " +
            " dis.BATCHCOMPONENTORDERID = ? "+
            " and dis.HASDELETED=0" +
//            " and dis.SINGLEMANHOUR>0 " +
            "  AND dis.processno IN ( " +
            "     SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "            FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "            JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "            JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "            WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "            AND gxgl.MOMPROCESSNAME = '机加') " +
            " order by to_number(PROCESSSERIALNUMBER) ASC ";
    public static final String getMomShortNameSql = "SELECT " +
            " LISTAGG ( pr.MOMSHORTNAME, '' ) WITHIN GROUP ( ORDER BY  TO_NUMBER(dis.PROCESSSERIALNUMBER) ) AS MOMSHORTNAME  " +
            "FROM " +
            "  DGMOMPTDISPATCHORDER dis  " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL gxgl ON gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND gxgl.MOMPROCESSNAME = '机加' " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
            " AND gxmx.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.MOMPROCESSCODE = dis.processno  " +
            " AND pr.id = gxmx.MOMPROCESSID  " +
            " AND pr.MOMDATASTATE = '0'  " +
            "WHERE " +
            " dis.BATCHCOMPONENTORDERID = ?";
}
