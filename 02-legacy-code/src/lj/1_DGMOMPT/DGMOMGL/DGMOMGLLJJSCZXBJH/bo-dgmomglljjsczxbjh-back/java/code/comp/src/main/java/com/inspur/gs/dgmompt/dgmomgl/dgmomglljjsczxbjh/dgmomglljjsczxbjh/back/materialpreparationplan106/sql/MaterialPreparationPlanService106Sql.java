package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.PartOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.vo.PartOrderVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class MaterialPreparationPlanService106Sql {
    public static String getPartOrderDataSql(PartOrderVo vo, String reSql) {
        StringBuilder sql = new StringBuilder(reSql);
        if (ObjectUtil.isNotEmpty(vo)) {
            if (StringUtils.isNotEmpty(vo.getMomJobNumber())) {
                sql.append(" AND MOMJOBNUMBER LIKE '%" + vo.getMomJobNumber() + "%'");
            }
            if (StringUtils.isNotEmpty(vo.getMomPartsDrawingNumber())) {
                sql.append(" AND MOMPARTSDRAWINGNUMBER LIKE '%" + vo.getMomPartsDrawingNumber() + "%'");
            }
            if (StringUtils.isNotEmpty(vo.getStartYear())) {
                sql.append(" AND  MOMPLANYEAR = '" + vo.getStartYear() + "'");
            }
            if (StringUtils.isNotEmpty(vo.getStartMonth())) {
                sql.append(" AND  MOMPLANMONTHLY in (" + StringUtils.conversionDataForIn(vo.getStartMonth()) + ")");
            }
            if (vo.getStatus().equals("0"))
                sql.append(" ORDER BY TO_NUMBER(SUBSTR(PartDate, INSTR(PartDate, '-')-1, 1)),TO_NUMBER(SUBSTR(PartDate, INSTR(PartDate, '-')+1, 2)) "
//                ",MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER "
                );
            else if (vo.getStatus().equals("1"))
                sql.append(" ORDER BY MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER "
                );
        }

        return sql.toString();
    }
    public static String getJHData(String sql, PartOrder partOrder){
        if(ObjectUtil.isNotEmpty(partOrder))
            if (ObjectUtil.isNotEmpty(partOrder.getMomComponentDrawNo())) {
                sql += " AND mx.momComponentDrawNo LIKE '%" + partOrder.getMomComponentDrawNo() + "%'";
            }
        if(ObjectUtil.isNotEmpty(partOrder.getMomComponentName()))
            sql += " AND mx.momComponentName LIKE '%" + partOrder.getMomComponentName() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomComponentNo()))
            sql += " AND mx.momComponentNo LIKE '%" + partOrder.getMomComponentNo() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomMaterial()))
            sql += " AND mx.momMaterial LIKE '%" + partOrder.getMomMaterial() + "%'";
        if (ObjectUtil.isNotEmpty(partOrder.getMomWallThickness()))
            sql += " AND mx.momWallThickness LIKE '%" + partOrder.getMomWallThickness() + "%'";
        if (ObjectUtil.isNotEmpty(partOrder.getMomOutsideDiameter()))
            sql += " AND mx.momOutsideDiameter LIKE '%" + partOrder.getMomOutsideDiameter() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomMatter()))
            sql += " AND mx.momMatter LIKE '%" + partOrder.getMomMatter() + "%'";
        if(ObjectUtil.isNotEmpty(partOrder.getMomCuttingSize()))
            sql += " AND mx.momCuttingSize LIKE '%" + partOrder.getMomCuttingSize() + "%'";
        sql += " order by MOMCOMPONENTNO ";
        return sql;

    }
    public static final String partOrderSql = "SELECT id,MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER,SSBJID FROM DGMOMPTDGMOMGLCLFSCGL WHERE HASDELETED=0 and momworkshopld='3192aa47-9441-44ad-b494-87a3d17d3c9a' and momorderstatus!='1'";
    public static final String partOrderDateSql = "SELECT DISTINCT  CONCAT(MOMPLANYEAR,CONCAT('-',MOMPLANMONTHLY)) PartDate FROM DGMOMPTDGMOMGLCLFSCGL WHERE HASDELETED=0 and momworkshopld='3192aa47-9441-44ad-b494-87a3d17d3c9a' and momorderstatus!='1'  ";
    public static final String queryExistSql = "select count(*) from DGMOMPTDGMOMGLLJJSCZXBLJHB where MomPartOrderId=? and momdatastate=0 and momtype=?";
    public static final String queryComponentData = "SELECT " +
            " nt.id MOMCOMPONENTID, " +
            " nt.SEQNO MomComponentNo, " +
            " nt.DRAWING MomComponentDrawNo, " +
            " nt.COMPNAME MomComponentName, " +
            " nt.MRL MomMaterial, " +
            " nt.DIAMETER MomOutsideDiameter, " +
            " nt.WALLTHICK MomWallThickness, " +
            " nt.PLMGUIGE MomMatter, " +
            " nt.BLANKSIZE MomCuttingSize, " +
            " nt.ROUTELINE MomProcessRoute, " +
            " nt.SINGLEWEIGHT MomWeight, " +
            " nt.qty MomDesignQuantity," +
            " bat.id momBatchOrderId," +
            " er.id MOMCOMPONENTORDERID, " +
            "CASE " +
            " WHEN dis.PROCESSNAME LIKE '%数控%' THEN " +
            " '数控'  " +
            " WHEN dis.PROCESSNAME LIKE '%锯切%' THEN " +
            " '锯切'  " +
            " WHEN dis.PROCESSNAME LIKE '%剪切%' THEN " +
            " '剪切' ELSE dis.PROCESSNAME  " +
            " END AS MOMPROCEDURENAME  " +
            "FROM " +
            " DGMOMPTDGFGMCOMPONENT nt " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.COMPONENTGID = nt.id and er.hasdeleted=0 " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON bat.COMPONENTORDERID = er.id " +
            " LEFT JOIN DGMOMPTDISPATCHORDER dis ON dis.BATCHCOMPONENTORDERID = bat.id  " +
            " AND ( dis.PROCESSNAME LIKE '%数控%' OR dis.PROCESSNAME LIKE '%剪切%' OR dis.PROCESSNAME LIKE '%锯切%' )  " +
            "WHERE " +
            " nt.SSBJGUID = ?  " +
            " AND nt.MRL != '装配件'  " +
            " AND nt.ROUTELINE NOT LIKE '%外购%'  " +
            " AND nt.ROUTELINE NOT LIKE '%外委%'  " +
            " AND nt.ROUTELINE NOT LIKE '%外协%'  " +
            " AND er.COMPONENTDRAWINGNAME  LIKE '%钢板%'  " +
            " AND nt.mrl IS NOT NULL" +
            " AND er.PARTORDERPLANID=?";
    public static final String insertMainSql = "INSERT INTO DGMOMPTDGMOMGLLJJSCZXBLJHB ( ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON,  MOMDATASTATE, MOMPARTORDERID, VERSION , momtype) " +
            "VALUES ( ?, ?, ?, ?, ?, ? , ? )";
    public static final String insertMxSql = "INSERT INTO DGMOMPTDGMOMGLBLJHMXB (ID, MOMCOMPONENTDRAWNO, MOMCOMPONENTNAME, MOMCOMPONENTNO, MOMCUTTINGSIZE, MOMDESIGNQUANTITY, MOMINVENTORY, MOMMATERIAL, MOMMATTER, MOMNETDEMAND, MOMOUTSIDEDIAMETER, " +
            "MOMPLANNEDQUANTITY, MOMPROCESSROUTE, MOMWALLTHICKNESS, MOMWEIGHT, PARENTID, MOMCOMPONENTID,momBatchOrderId,momComponentOrderId,MOMDATASTATE) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    public static final String getMomPlannedQuantitySql="select to_number(nvl(MOMPLANNEDQUANTITY,0)) from DGMOMPTDGMOMGLBLJHMXB where id=? ";
    public static final String updateMxSql = "update DGMOMPTDGMOMGLBLJHMXB set MOMPLANNEDQUANTITY=to_number(nvl(MOMPLANNEDQUANTITY,0))+?,MOMPLANTIME=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),momnotes=? where id=?";
    public static final String queryJhDetailSql = "select mx.id, " +
            "mx.momComponentDrawNo, " +
            "mx.momComponentName, " +
            "mx.momComponentNo, " +
            "mx.momCuttingSize, " +
            "mx.momDesignQuantity, " +
            "mx.momInventory, " +
            "mx.momMaterial, " +
            "mx.momMatter, " +
            "mx.momNetDemand, " +
            "mx.momOutsideDiameter, " +
            "mx.momPlannedQuantity, " +
            "mx.momProcessRoute, " +
            "mx.momWallThickness, " +
            "mx.momWeight, " +
            "mx.parentId, " +
            "mx.momComponentId, " +
            "mx.momBatchOrderId, " +
            "mx.momComponentOrderId, " +
            "to_char( mx.momPlanTime, 'yyyy-mm-dd' ) momPlanTime," +
            "mx.momnotes " +
            " from DGMOMPTDGMOMGLBLJHMXB mx left join DGMOMPTDGMOMGLLJJSCZXBLJHB zb on zb.id=mx.parentid where zb.MOMPARTORDERID=? and zb.momtype=? and zb.momdatastate=0  ";
    public static final String getProcessListSql="SELECT " +
            " ID," +
            " PROCESSNO PROCESSCODE, " +
            " PROCESSCONTENT PROCESSCONTENT, " +
            " PROCESSNAME PROCESSNAME," +
            " SINGLEMANHOUR PROCESSHOUR," +
            " PROCESSSERIALNUMBER PROCESSSERIALNUMBER," +
            " TEAMPLANFINISHQTY  " +
            "FROM " +
            " DGMOMPTDISPATCHORDER  " +
            "WHERE " +
            " BATCHCOMPONENTORDERID =? " +
            " and HASDELETED=0" +
            " and SINGLEMANHOUR>0 " +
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
    public static final String updateSubDisOrderSql="update DGMOMPTDISPATCHORDER set FINISHEDNUM=0,TEAMPLANFINISHQTY=0,PLANSTATUS=?,MOMCREATEEDIT_LASTCHANGEDBY=?,MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF') where id=?";

    public static final String insertDispDetailSql="INSERT INTO DGMOMPTDISPATCHORDERDETAIL " +
            "( id, " +
            "DISPATCHNUMBER, " +
            "DISPATCHORDERID," +
            "HASDELETED, " +
            "TEAMID, " +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "VERSION," +
            "REPORTQTY ) " +
            "VALUES(?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?) ";
    public static final String deleteDisOrderSql="update DGMOMPTDISPATCHORDER set HASDELETED =1 where id =? ";
    public static final String deleteDisOrderDetailSql="update DGMOMPTDISPATCHORDERDETAIL set HASDELETED =1 where DISPATCHORDERID =?";
    public static final String updateMaterialPlanSql="update DGMOMPTDGMOMGLCLFSCGL set materialPlan=1 where id=?";
    public static final String updateBatchOrderSql="UPDATE DGMOMPTCOMPONENTBATCHORDER " +
            " SET cncPlan = 1 " +
            " WHERE " +
            " EXISTS (SELECT 1 FROM DGMOMPTDISPATCHORDER dis WHERE  dis.BATCHCOMPONENTORDERID=? AND dis.PROCESSNAME LIKE '%数控%' and dis.hasdeleted=0 and DGMOMPTCOMPONENTBATCHORDER.id=dis.BATCHCOMPONENTORDERID)";

    public static final String updateBJDDSql="UPDATE DGMOMPTDGMOMGLCLFSCGL  " +
            "SET cncPlan = 1  " +
            "WHERE " +
            " EXISTS ( " +
            " SELECT " +
            " 1  " +
            " FROM " +
            " DGMOMPTCOMPONENTORDER er " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER bat ON er.id = bat.COMPONENTORDERID  " +
            " WHERE " +
            " bat.CNCPLAN = 1  " +
            " AND bat.HASDELETED = 0  " +
            " AND er.HASDELETED = 0 " +
            " AND er.PARTORDERPLANID=DGMOMPTDGMOMGLCLFSCGL.id  " +
            " and er.PARTORDERPLANID=? " +
            " ) ";
    public static final String getNoSql="select max(TO_NUMBER(PROCESSSERIALNUMBER)) from  DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID=? ";
    public static final String insertDisOrderSql="INSERT INTO DGMOMPTDISPATCHORDER ( " +
            " ID, " +
            " BALANCESTATUS, " +
            " BASETOTALMANHOUR, " +
            " BATCHCOMPONENTORDERID, " +
            " BATCHNO, " +
            " BEGINDATE, " +
            " COMPONENTDRAWINGNAME, " +
            " COMPONENTDRAWINGNUMBER, " +
            " COMPONENTGID, " +
            " DISPATCHTYPE, " +
            " ENDDATE, " +
            " FINISHEDNUM, " +
            " HASDELETED, " +
            " JOBNUMBER, " +
            " MATERIALID, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMWORKSHOPLD, " +
            " PARTORDERPLANID, " +
            " PARTSDRAWINGNAME, " +
            " PARTSDRAWINGNUMBER, " +
            " PLANSTATUS, " +
            " PROCESSCONTENT, " +
            " PROCESSNAME, " +
            " PROCESSNO, " +
            " PROCESSSERIALNUMBER, " +
            " PRODUCTIONSTATUS, " +
            " PROJECTNAME, " +
            " QTY, " +
            " REMARK," +
            "SINGLEMANHOUR  " +
            ") SELECT " +
            "?, " +
            "'1', " +
            "'0', " +
            "bid, " +
            "BATCHNO, " +
            "CURRENT_TIMESTAMP, " +
            "COMPONENTDRAWINGNAME, " +
            "COMPONENTDRAWINGNUMBER, " +
            "COMPONENTGID, " +
            "'1', " +
            "CURRENT_TIMESTAMP, " +
            "'0', " +
            "'0', " +
            "JOBNUMBER, " +
            "MATERIALID,?, " +
            "CURRENT_TIMESTAMP,?, " +
            "CURRENT_TIMESTAMP, " +
            "MOMWORKSHOPLD, " +
            "PARTORDERPLANID, " +
            "PARTSDRAWINGNAME, " +
            "PARTSDRAWINGNUMBER, " +
            "'0', " +
            "?,?,?, " +
            "?, " +
            "'0', " +
            "PROJECTNAME, " +
            "qty, " +
            "'备料手动新增派工单',?  " +
            "FROM " +
            " ( " +
            " SELECT DISTINCT " +
            " bat.ID bid, " +
            " bat.BATCHNO, " +
            " er.COMPONENTDRAWINGNAME, " +
            " er.COMPONENTDRAWINGNUMBER, " +
            " er.COMPONENTGID, " +
            " er.JOBNUMBER, " +
            " er.PARTSDRAWINGNUMBER, " +
            " er.PARTORDERPLANID, " +
            " er.MOMWORKSHOPLD, " +
            " er.PROJECTNAME, " +
            " bat.qty, " +
            " er.PARTSDRAWINGNAME, " +
            " bat.MATERIALID  " +
            " FROM " +
            " DGMOMPTCOMPONENTBATCHORDER bat " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER er ON er.ID = bat.COMPONENTORDERID " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL sc ON sc.ID = er.PARTORDERPLANID  " +
            " WHERE " +
            " bat.HASDELETED = 0  " +
            " AND bat.id = ?  " +
            " )";
}
