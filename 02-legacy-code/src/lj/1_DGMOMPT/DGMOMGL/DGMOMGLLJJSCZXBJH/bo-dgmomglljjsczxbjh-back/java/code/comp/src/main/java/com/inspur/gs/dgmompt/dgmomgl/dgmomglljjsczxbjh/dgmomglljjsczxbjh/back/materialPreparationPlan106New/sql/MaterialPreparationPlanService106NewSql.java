package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialPreparationPlan106New.vo.PartOrderVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class MaterialPreparationPlanService106NewSql {



    public static String getPartOrderDataSql(PartOrderVo vo, String reSql) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(vo)) {
            if (StringUtils.isNotEmpty(vo.getMomJobNumber())) {
                sql.append(" AND MOMJOBNUMBER LIKE '%" + vo.getMomJobNumber() + "%'");
            }

            if (StringUtils.isNotEmpty(vo.getStartYear())) {
                sql.append(" AND  MOMPLANYEAR = '" + vo.getStartYear() + "'");
            }
            if (StringUtils.isNotEmpty(vo.getStartMonth())) {
                sql.append(" AND  MOMPLANMONTHLY in (" + StringUtils.conversionDataForIn(vo.getStartMonth()) + ")");
            }
            if (vo.getStatus().equals("0"))
                sql.append(" ORDER BY TO_NUMBER(SUBSTR(PartDate, INSTR(PartDate, '-')-1, 1)),TO_NUMBER(SUBSTR(PartDate, INSTR(PartDate, '-')+1, 2)) "
                );
            else if (vo.getStatus().equals("1"))
                sql.append("group by MOMJOBNUMBER  ORDER BY MOMJOBNUMBER "
                );
        }

        return sql.toString();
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
        if (ObjectUtil.isNotEmpty(partOrder.getMomCompCode())){
            sql.append(" AND nt.COMPCODE='"+partOrder.getMomCompCode()+"' ");
        }
        sql.append(" order by momPartsDrawingNumber ");
        return sql.toString();
    }
    public static String getJHData(String sql, PartOrder partOrder){
        if(ObjectUtil.isNotEmpty(partOrder))
            if (ObjectUtil.isNotEmpty(partOrder.getMomComponentDrawNo())) {
                sql += " AND momComponentDrawNo LIKE '%" + partOrder.getMomComponentDrawNo() + "%'";
            }
        if(ObjectUtil.isNotEmpty(partOrder.getMomComponentName()))
            sql += " AND momComponentName LIKE '%" + partOrder.getMomComponentName() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomMaterial()))
            sql += " AND momMaterial LIKE '%" + partOrder.getMomMaterial() + "%'";
        if (ObjectUtil.isNotEmpty(partOrder.getMomWallThickness()))
            sql += " AND momWallThickness LIKE '%" + partOrder.getMomWallThickness() + "%'";
        if (ObjectUtil.isNotEmpty(partOrder.getMomOutsideDiameter()))
            sql += " AND momOutsideDiameter LIKE '%" + partOrder.getMomOutsideDiameter() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomMatter()))
            sql += " AND momMatter LIKE '%" + partOrder.getMomMatter() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomCuttingSize()))
            sql += " AND momCuttingSize LIKE '%" + partOrder.getMomCuttingSize() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomXFStatus()))
            if(partOrder.getMomXFStatus().equals(Number.ZERO.getNumber()))
                sql += " AND  (  MomXFStatus is null or  MomXFStatus='0') ";
            else
                sql += " AND MomXFStatus = '" + partOrder.getMomXFStatus() + "'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomJobNumber()))
            sql += " AND momJobNumber LIKE '%" + partOrder.getMomJobNumber() + "%'";
//            if(ObjectUtil.isNotEmpty(partOrder.getMomProcedureName()))
//                sql += " AND MomProcedureName LIKE '%" + partOrder.getMomProcedureName() + "%'";
//            sql += " order by MOMCOMPONENTNO ";
        return sql;

    }
    public static final String partOrderSql = "SELECT " +
            " LISTAGG ( to_char( id ), ',' ) WITHIN GROUP ( ORDER BY MOMJOBNUMBER ) id" +
            " ,LISTAGG ( to_char( ssbjid ), ',' ) WITHIN GROUP ( ORDER BY MOMJOBNUMBER ) ssbjid" +
            " ,MOMJOBNUMBER " +
            " FROM " +
            " DGMOMPTDGMOMGLCLFSCGL " +
            " WHERE " +
            " HASDELETED = 0 " +
            " AND momworkshopld = '3192aa47-9441-44ad-b494-87a3d17d3c9a' " +
            " AND momorderstatus != '1' ";
    public static final String partOrderDateSql = "SELECT DISTINCT  CONCAT(MOMPLANYEAR,CONCAT('-',MOMPLANMONTHLY)) PartDate FROM DGMOMPTDGMOMGLCLFSCGL WHERE HASDELETED=0 and momworkshopld='3192aa47-9441-44ad-b494-87a3d17d3c9a' and momorderstatus!='1'  ";
    public static final String queryComponentDetailData=
            " SELECT DISTINCT " +
                    " nt.id AS MOMCOMPONENTID," +
                    " er.JOBNUMBER momJobNumber, " +
                    " er.PARTSDRAWINGNUMBER momPartsDrawingNumber," +
                    " nt.SEQNO MomComponentNo," +
                    " nt.SEQNO AS MomComponentNo, " +
                    " nt.DRAWING AS MomComponentDrawNo, " +
                    " nt.COMPNAME AS MomComponentName, " +
                    " nt.MRL AS MomMaterial, " +
                    " nt.DIAMETER AS MomOutsideDiameter, " +
                    " nt.WALLTHICK AS MomWallThickness, " +
                    " nt.PLMGUIGE AS MomMatter, " +
                    " nt.BLANKSIZE AS MomCuttingSize, " +
                    " nt.ROUTELINE AS MomProcessRoute," +
                    " nt.SINGLEWEIGHT AS MomWeight, " +
                    " to_number(nvl(nt.qty,0))  MomDesignQuantity, " +
                    " bat.id momBatchOrderId " +
                    " FROM " +
                    " DGMOMPTDGFGMCOMPONENT nt " +
                    " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.COMPONENTGID = nt.id  " +
                    " AND er.hasdeleted = 0 " +
                    " LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel " +
                    "    ON rel.COMPONENTORDERID = er.id  " +
                    " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id=rel.BATCHORDERID AND bat.HASDELETED='0' " +
                    " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJBJHBGZMX106 mx on  mx.MOMDATASTATE='0' and instr(er.PARTSDRAWINGNUMBER,mx.mompartdrawno)>0 " +
                    " WHERE " +
//                    " nt.MRL != '装配件'  " +
                    "  nt.ROUTELINE NOT LIKE '%外购%'  " +
                    " AND nt.ROUTELINE NOT LIKE '%外委%'  " +
                    " AND nt.ROUTELINE NOT LIKE '%外协%'  " +
//            " AND nt.wl LIKE '%钢板%'  " +
                    " AND nt.mrl IS NOT NULL  " +
                    " AND er.JOBNUMBER = ?  " +
                    " and nt.DRAWING=? " +
                    " AND dis.processno IN ( " +
                    " SELECT DISTINCT pr.MOMPROCESSCODE  " +
                    "  FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
                    "  JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
                    "  JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
                    " WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
                    "  AND (gxgl.MOMPROCESSNAME = '备料' OR gxgl.MOMPROCESSNAME = '卷焊')) " ;
    public static final String getMomShortNameSql = "SELECT " +
            " LISTAGG ( pr.MOMSHORTNAME, '' ) WITHIN GROUP ( ORDER BY  TO_NUMBER(dis.PROCESSSERIALNUMBER) ) AS MOMSHORTNAME  " +
            "FROM " +
            "  DGMOMPTDISPATCHORDER dis  " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL gxgl ON gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            " AND ( gxgl.MOMPROCESSNAME = '备料' OR gxgl.MOMPROCESSNAME = '卷焊' ) " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
            " AND gxmx.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.MOMPROCESSCODE = dis.processno  " +
            " AND pr.id = gxmx.MOMPROCESSID  " +
            " AND pr.MOMDATASTATE = '0'  " +
            "WHERE " +
            " dis.BATCHCOMPONENTORDERID = ? ";
    public static final String queryComponentData = "WITH ComponentData AS ( " +
            "    SELECT DISTINCT " +
            "        nt.id AS MOMCOMPONENTID, " +
            "        er.id, " +
            "        er.JOBNUMBER AS momJobNumber, " +
            "        er.PARTSDRAWINGNUMBER, " +
            "        er.PARTORDERPLANID momPartOrderId," +
            "        er.materialid AS mommaterialid, " +
            "        nt.DRAWING AS MomComponentDrawNo, " +
            "        nt.COMPNAME ,nt.COMPCODE, " +
            " concat(concat(nt.COMPNAME,' '),nt.PLMGUIGE) AS MomComponentName, "+
            "        nt.MRL AS MomMaterial, " +
            "        nt.DIAMETER AS MomOutsideDiameter, " +
            "        nt.WALLTHICK AS MomWallThickness, " +
            "        nt.PLMGUIGE AS MomMatter, " +
            "        nt.BLANKSIZE AS MomCuttingSize, " +
            "        nt.ROUTELINE AS MomProcessRoute, " +
            "        nt.qty, " +
            "        bat.id AS momBatchOrderId," +
            "        nt.len momlength,nt.WIDTH momwidth," +
            " nt.SINGLEWEIGHT AS MomWeight, " +
            "        nt.SEQNO momComponentNo,nt.LJLB  momComponentType," +
            "        CASE " +
            "       WHEN cz.MOMMATERIALTYPE = '0' THEN" +
            "       '合金钢' ELSE '非合金钢'  " +
            "       END " +
            "       MOMMATERIALTYPE  " +
            "    FROM " +
            "        DGMOMPTDGFGMCOMPONENT nt " +
            "        LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.COMPONENTGID = nt.id AND er.hasdeleted = 0 " +
            " LEFT JOIN DGMOMPTCOMP_BATCH_ORDER_REL rel " +
            "    ON rel.COMPONENTORDERID = er.id  " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.id=rel.BATCHORDERID AND bat.HASDELETED='0' " +
            "        LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
            "        LEFT JOIN DGMOMPTDGMOMGLHQYCZGL cz ON cz.MOMMATERIALQUALITY = nt.mrl  " +
            "    WHERE " +
            "        nt.MRL != '装配件'  " +
            "        AND nt.ROUTELINE NOT LIKE '%外购%'  " +
            "        AND nt.ROUTELINE NOT LIKE '%外委%'  " +
            "        AND nt.ROUTELINE NOT LIKE '%外协%'  " +
//            "        AND nt.wl LIKE '%钢板%'  " +
            "        AND nt.mrl IS NOT NULL  " +
            "        AND dis.processno IN ( " +
            "            SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "            FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "            JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "            JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "            WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "            AND (gxgl.MOMPROCESSNAME = '备料' OR gxgl.MOMPROCESSNAME = '卷焊')) " +
            "        AND er.JOBNUMBER = ?  " +
            "    " +
            ") " ;
    public static final String SQL_GET_PROCESS_LIST =
//            "SELECT * FROM( " +
//            "SELECT " +
//            "    MOMCOMPONENTID, " +
//            "    momJobNumber, " +
//            "    mommaterialid, " +
//            "    MomComponentDrawNo, " +
//            "    MomComponentName, " +
//            "    MomMaterial, " +
//            "    MomOutsideDiameter, " +
//            "    MomWallThickness, " +
//            "    MomMatter, " +
//            "    MomCuttingSize, " +
//            "    MomProcessRoute," +
//            " momlength,momwidth,MOMMATERIALTYPE, " +
//            "    ( " +
//            "        SELECT SUM(bl.MomBLQty)  " +
//            "        FROM DGMOMPTDGMOMGLLJJSCZXBLB106 bl  " +
//            "        WHERE t.MomComponentDrawNo = bl.MomCompDrawNo  " +
//            "        AND t.momJobNumber = bl.MOMJOBNUMBER  " +
//            "        AND bl.MOMTYPE = '0' and  bl.momdatastate='0' " +
//            "    ) AS momPlannedQuantity, " +
//            "    momBatchOrderId, " +
//            "    SUM(qty) OVER (PARTITION BY MomComponentDrawNo) AS MomDesignQuantity, " +
//            "    ROW_NUMBER() OVER (PARTITION BY MomComponentDrawNo ORDER BY MOMCOMPONENTID DESC) AS rn " +
//            " FROM ComponentData t )  WHERE rn=1 " ;
            "  SELECT " +
                    " *  " +
                    "FROM " +
                    " ( " +
                    " SELECT " +
                    " MOMCOMPONENTID, " +
                    " momJobNumber, " +
                    " PARTSDRAWINGNUMBER, " +
                    " mommaterialid, " +
                    " MomComponentDrawNo, " +
                    " MomComponentName, " +
                    " MomMaterial, " +
                    " MomOutsideDiameter, " +
                    " MomWallThickness, " +
                    " MomMatter, " +
                    " MomCuttingSize, " +
                    " MomProcessRoute, " +
                    " momlength, " +
                    " momwidth, MomWeight," +
                    " MOMMATERIALTYPE,momComponentType, " +
                    "LISTAGG(mompartOrderId, ',') WITHIN GROUP (ORDER BY mompartOrderId) OVER (PARTITION BY MomComponentDrawNo, COMPCODE, mx.parentid) AS momPartOrderIds,"+
                    " ( " +
                    " SELECT " +
                    "  SUM( bl.MomBLQty )  " +
                    " FROM " +
                    "  DGMOMPTDGMOMGLLJJSCZXBLB106 bl  " +
                    " WHERE " +
                    "  t.MomComponentDrawNo = bl.MomCompDrawNo  " +
                    "  AND t.momJobNumber = bl.MOMJOBNUMBER " +
                    "    AND (  t.MomComponentName = bl.MOMCOMPDRAWNAME  OR bl.MOMCOMPDRAWNAME =t.COMPNAME or bl.momCompCode=t.COMPCODE )  " +
                    "  and instr(bl.momPartOrderIds,t.mompartOrderId)>0   " +
                    "  AND bl.MOMTYPE = '0'  " +
                    "  AND bl.momdatastate = '0'  " +
                    " ) AS momPlannedQuantity, " +
                    " momBatchOrderId,momComponentNo,COMPCODE momCompCode, " +
                    " SUM( qty ) OVER ( PARTITION BY MomComponentDrawNo,COMPCODE,mx.parentid) AS MomDesignQuantity, " +
                    " ROW_NUMBER ( ) OVER ( PARTITION BY MomComponentDrawNo,COMPCODE,mx.parentid ORDER BY MOMCOMPONENTID DESC ) AS rn  " +
                    " FROM " +
                    " ComponentData t  " +
                    " LEFT JOIN DGMOMPTDGMOMGLLJBJHBGZMX106 mx on  mx.MOMDATASTATE='0' and instr(t.PARTSDRAWINGNUMBER,mx.mompartdrawno)>0 " +
                    " ORDER BY " +
                    " MomComponentDrawNo " +
                    " )  " +
                    "WHERE " +
                    " rn = 1";
    //    public static final String queryComponentData = "SELECT  " +
//            " MOMCOMPONENTID," +
//            " momJobNumber," +
//            " mommaterialid, " +
//            " MomComponentNo, " +
//            " MomComponentDrawNo, " +
//            " MomComponentName, " +
//            " MomMaterial, " +
//            " MomOutsideDiameter, " +
//            " MomWallThickness, " +
//            " MomMatter, " +
//            " MomCuttingSize, " +
//            " MomProcessRoute," +
//            "  (SELECT SUM( bl.MomBLQty) " +
//            "     FROM DGMOMPTDGMOMGLLJJSCZXBLB106 bl " +
//            "     WHERE t.MomComponentDrawNo = bl.MomCompDrawNo and t.momJobNumber=bl.MOMJOBNUMBER and bl.MOMTYPE='0') AS momPlannedQuantity," +
////            " SUM( qty ) OVER ( PARTITION BY MomComponentDrawNo ) AS MomDesignQuantity, " +
//            " MomDesignQuantity,momBatchOrderId  " +
//            "FROM " +
//            " ( " +
//            " SELECT DISTINCT " +
//            " nt.id AS MOMCOMPONENTID," +
//            " er.JOBNUMBER momJobNumber," +
//            " er.materialid mommaterialid, " +
//            " nt.SEQNO AS MomComponentNo, " +
//            " nt.DRAWING AS MomComponentDrawNo, " +
//            " nt.COMPNAME AS MomComponentName, " +
//            " nt.MRL AS MomMaterial, " +
//            " nt.DIAMETER AS MomOutsideDiameter, " +
//            " nt.WALLTHICK AS MomWallThickness, " +
//            " nt.PLMGUIGE AS MomMatter, " +
//            " nt.BLANKSIZE AS MomCuttingSize, " +
//            " nt.ROUTELINE AS MomProcessRoute," +
//            " nt.qty, " +
//            " bat.id momBatchOrderId," +
//            " SUM( nt.qty ) OVER ( PARTITION BY nt.DRAWING ) AS MomDesignQuantity," +
//            " ROW_NUMBER ( ) OVER ( PARTITION BY nt.DRAWING ORDER BY nt.id DESC ) AS rn  " +
//            " FROM " +
//            " DGMOMPTDGFGMCOMPONENT nt " +
//            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.COMPONENTGID = nt.id  " +
//            " AND er.hasdeleted = 0 " +
//            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id " +
//            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
////            " AND ( dis.PROCESSNAME LIKE '%数控%' OR dis.PROCESSNAME LIKE '%剪切%' OR dis.PROCESSNAME LIKE '%锯切%' or dis.PROCESSNAME LIKE '%卷%')  " +
//            " WHERE " +
//            " nt.MRL != '装配件'  " +
//            " AND nt.ROUTELINE NOT LIKE '%外购%'  " +
//            " AND nt.ROUTELINE NOT LIKE '%外委%'  " +
//            " AND nt.ROUTELINE NOT LIKE '%外协%'  " +
//            " AND nt.wl LIKE '%钢板%'  " +
//            " AND nt.mrl IS NOT NULL  " +
//            " and dis.processno in  " +
//            "( SELECT DISTINCT " +
//            " pr.MOMPROCESSCODE " +
//            " FROM " +
//            " DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
//            " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id  " +
//            " AND gxmx.MOMDATASTATE = '0' " +
//            " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID  " +
//            " AND pr.MOMDATASTATE = '0'  " +
//            " WHERE " +
//            " gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
//            " AND  ( gxgl.MOMPROCESSNAME = '备料' OR gxgl.MOMPROCESSNAME = '卷焊' ) )  " +
//            " AND er.JOBNUMBER = ?  " +
//            " ) t " +
//            "WHERE " +
//            " rn =1";
    public static final String getMomPlannedQuantitySql="select to_number(nvl(MomBLQty,0)) from DGMOMPTDGMOMGLLJJSCZXBLB106 where MomJobNumber=? ";
    public static final String getProcessListSql="SELECT " +
            " ID," +
            " PROCESSNO PROCESSCODE, " +
            " PROCESSCONTENT PROCESSCONTENT, " +
            " PROCESSNAME PROCESSNAME," +
            " SINGLEMANHOUR PROCESSHOUR," +
            " SDDJHOUR,SDHJHOUR,SDZJHOUR," +
            " PROCESSSERIALNUMBER PROCESSSERIALNUMBER," +
            " TEAMPLANFINISHQTY  " +
            "FROM " +
            " DGMOMPTDISPATCHORDER  " +
            "WHERE " +
            " BATCHCOMPONENTORDERID =? " +
            " and HASDELETED=0" +
//            " and SINGLEMANHOUR>0 " +
            "  AND processno IN ( " +
            "     SELECT DISTINCT pr.MOMPROCESSCODE  " +
            "            FROM DGMOMPTDGMOMGLLJJCSJGXGL gxgl " +
            "            JOIN DGMOMPTDGMOMGLLJJCSJGXMX gxmx ON gxmx.PARENTID = gxgl.id AND gxmx.MOMDATASTATE = '0' " +
            "            JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.id = gxmx.MOMPROCESSID AND pr.MOMDATASTATE = '0'  " +
            "            WHERE gxgl.MOMEFFECTIVEWORKSHOP = '3192aa47-9441-44ad-b494-87a3d17d3c9a'  " +
            "            AND (gxgl.MOMPROCESSNAME = '备料' OR gxgl.MOMPROCESSNAME = '卷焊')) " +
            " order by to_number(PROCESSSERIALNUMBER) ";
    public static final String getStandardProcessSql="SELECT " +
            " MOMPROCESSCODE PROCESSCODE, " +
            " MOMPROCESSCONTENT PROCESSCONTENT, " +
            " MOMPROCESSNAME PROCESSNAME " +
            "FROM " +
            " DGMOMPTDGYJYSTANDARDPROCESS es " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON gc.id = es.MOMAFFILIATEDFACTORY  " +
            "WHERE " +
            " gc.MOMFACTORYSHORTNAME LIKE '%106%' " +
            " AND gc.MOMDATASTATE=0 " +
            " AND es.MOMDATASTATE=0 ";
    public static final String selectDisOrderSql="select id,to_char(qty) momDesignQuantity,to_char(nvl(TEAMPLANFINISHQTY,0)) momPlanQuantity from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? and hasdeleted=0 and qty > NVL(TEAMPLANFINISHQTY, 0) ";
    public static final String updateDisOrderSql="update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=TEAMPLANFINISHQTY+?,PLANSTATUS=?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=?";
    public static final String deleteDisOrderSql="update DGMOMPTDISPATCHORDER set HASDELETED =1 where id =? ";
    public static final String deleteDisOrderDetailSql="update DGMOMPTDISPATCHORDERDETAIL set HASDELETED =1 where DISPATCHORDERID =?";
    public static final String insertDisOrderSql="INSERT INTO DGMOMPTDGMOMGLLJJSCZXPGD106 ( " +
            " ID, " +
            " MomBLId, " +
            " MomCompDrawNo, " +
            " MomCompDrawName, " +
            " MomMaterialId, " +
            " MomCompletedQty, " +
            " MomJobNumber, " +
            " MomProcessContent, " +
            " MomProcessName, " +
            " MomProcessCode, " +
            " MomProcessSerialnumber, " +
            " MomPlanQty, " +
            " MomProductionStatus, " +
            " MomDataState, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " Workshopld,SINGLEMANHOUR,SDDJHOUR,SDHJHOUR,SDZJHOUR) " +
            " values (?,?,?,?,?,0,?,?,?,?,?,?,'0','0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'3192aa47-9441-44ad-b494-87a3d17d3c9a',?,?,?,?)";
    public static final String updateXFStatus="update  DGMOMPTDGMOMGLLJJSCZXMOMB106 set MomXFStatus='1' where id=? " ;
    public static final String selectBLIdsSql="select id from DGMOMPTDGMOMGLLJJSCZXBLB106 where momtype='2' and (MOMXFSTATUS is null or MOMXFSTATUS = '0') " +
            " and MOMJOBNUMBER=? and MOMCOMPDRAWNO=? and momdatastate='0'";
    public static final String insertBLSql="INSERT INTO DGMOMPTDGMOMGLLJJSCZXBLB106(" +
            "ID,MOMTYPE,MOMBLTYPE," +
            "MOMJOBNUMBER," +
            "MOMMATERIALID,MOMCOMPDRAWNO," +
            "MOMCOMPDRAWNAME,MOMMATERIAL," +
            "MOMSPECIFICATION,MOMBLQTY,MOMCOMPLETEDQTY,MOMISCOMPLETED," +
            " MOMDATASTATE, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " WORKSHOPLD,MOMLENGTH,MOMWIDTH,MOMTHICKNESS,MOMMATERIALTYPE,MOMXFSTATUS,MOMSHORTNAME,MOMCOMPONENTNO,MOMCOMPCODE,MOMPARTORDERIDS,MomWeight) " +
            "values (?,?,?,?,?,?,?,?,?,?,0,'0','0',?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'3192aa47-9441-44ad-b494-87a3d17d3c9a',?,?,?,?,'0',?,?,?,?,?)";
    public static final String getLastHistoryProcessSql="SELECT " +
            " MomProcessContent ProcessContent, " +
            " MomProcessName ProcessName, " +
            " MomProcessCode processCode, " +
            " MomProcessSerialnumber ProcessSerialnumber," +
            " SINGLEMANHOUR processHour,  " +
            " SDDJHOUR,SDHJHOUR,SDZJHOUR " +
            "FROM " +
            " DGMOMPTDGMOMGLLJJSCZXPGD106 pgd  " +
            "WHERE " +
            " pgd.MOMDATASTATE = '0'  " +
            " AND pgd.MOMBLID = ( SELECT id FROM DGMOMPTDGMOMGLLJJSCZXBLB106 WHERE MOMJOBNUMBER = ? AND MOMCOMPDRAWNO = ? AND MOMTYPE = ? ORDER BY MOMCREATEEDIT_CREATEDON DESC FETCH FIRST 1 ROW ONLY )  " +
            "ORDER BY " +
            " ProcessSerialnumber";
    public static final String queryBlDataSql = "select * from ( SELECT " +
            "id,MomJobNumber,MomProjectName,MomCompDrawNo momComponentDrawNo,MomCompDrawName momComponentName," +
            "MomMaterial,MomSpecification,MomWeight,MomBLQty momPlanQuantity,nvl(MomCompletedQty,0) MomCompletedQty,MomLength,MomWidth,MomThickness,MomMaterialType,nvl(MOMXFSTATUS,'0') MOMXFSTATUS " +
            " FROM DGMOMPTDGMOMGLLJJSCZXBLB106 where MOMTYPE='2' and momdatastate='0') where 1=1 ";

    public static final String queryOldDispatchOrderSql = "SELECT " +
            " id, " +
            " QTY, " +
            " TEAMPLANFINISHQTY  " +
            "FROM " +
            " DGMOMPTDISPATCHORDER  " +
            "WHERE " +
            " instr( ?, PARTORDERPLANID ) > 0  " +
            " AND PROCESSNO = ?  " +
            " AND COMPONENTDRAWINGNUMBER = ?  " +
            " AND QTY > TEAMPLANFINISHQTY";
    public static final String querySubOldDispatchOrderSql = "SELECT " +
            " id, " +
            " QTY, " +
            " TEAMPLANFINISHQTY  " +
            "FROM " +
            " DGMOMPTDISPATCHORDER  " +
            "WHERE " +
            " instr( ?, PARTORDERPLANID ) > 0  " +
            " AND PROCESSNO = ?  " +
            " AND COMPONENTDRAWINGNUMBER = ?  " +
            " AND TEAMPLANFINISHQTY>0";
    public static final String updateOldDispatchOrderSql = "update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=TEAMPLANFINISHQTY+? where id=?";
    public static final String updateSubOldDispatchOrderSql = "update DGMOMPTDISPATCHORDER set TEAMPLANFINISHQTY=TEAMPLANFINISHQTY-?,FINISHEDNUM=0 where id=?";
    public static final String deletePlanSql = "update DGMOMPTDGMOMGLLJJSCZXBLB106 set momdatastate='1' " +
            "where id= ?  ";
    public static final String getPlanSql="select id,MOMPARTORDERIDS,MOMBLQTY momPlanQuantity,MOMCOMPLETEDQTY momCompletedQty ,momtype from DGMOMPTDGMOMGLLJJSCZXBLB106 "+
            "where momjobnumber=? AND MOMCOMPDRAWNO = ? and MOMCOMPONENTNO=?    ";
    public static final String deleteDispatchOrderSql="update DGMOMPTDGMOMGLLJJSCZXPGD106 set momdatastate='1' where momblid=?";
    public static final String deleteBGBSql="update DGMOMPTDGMOMGLLJJSCZXBGB106 set momdatastate='1' where MOMDISPATCHORDER in(select id from DGMOMPTDGMOMGLLJJSCZXPGD106  where momblid=?)";
    public static final String deleteZZPSql="update DGMOMPTDGMOMGLLJJSCZXXBK106 set momdatastate='1' where MOMBLID=? and MOMQTY>=?";

}
