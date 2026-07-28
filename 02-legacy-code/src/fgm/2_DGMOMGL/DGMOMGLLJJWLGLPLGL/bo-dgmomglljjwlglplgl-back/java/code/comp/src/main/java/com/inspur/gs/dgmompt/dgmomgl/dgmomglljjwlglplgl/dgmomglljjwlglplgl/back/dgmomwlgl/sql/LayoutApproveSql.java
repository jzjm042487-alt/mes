package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.sql;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomptMomLljwlglpljgqfb;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomptMomglLxRawMaterial;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.LayoutApprove;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtils;

public class LayoutApproveSql {


    public static StringBuilder findLayoutRecordsSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT pljlb.ID, " +
                "  pljlb.MOMCREATEEDIT_CREATEDBY,  " +
                "  TO_CHAR( pljlb.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) AS MOMCREATEEDIT_CREATETIME,  " +
                "  pljlb.MOMPRODUCTIONORDERID,  " +
                "  pljlb.MOMBY1,  " +
                "  pljlb.MOMBY2,pljlb.MOMAPPROVESTATUS,pljlb.MOMXFSTATUS  " +
                " FROM  " +
                "  DGMOMPTMOMGLLJWLGLPLJLB pljlb   " +
                " WHERE  " +
                "  pljlb.MOMDATASTATE = 0 and pljlb.WORKSHOPLD = 'G50081832' ");
        //条件过滤；
        //工号
        String momjobnumber = layoutApprove.getMOMJOBNUMBER();
        if(StringUtils.isNotNull(momjobnumber) && StringUtils.isNotEmpty(momjobnumber)){
            sql.append(" and pljlb.MOMJOBNUMBER like '%"+momjobnumber+"%'  ");
        }
        //部件图号
        String mompartsdrawingnumber = layoutApprove.getMOMPARTSDRAWINGNUMBER();
        if(StringUtils.isNotNull(mompartsdrawingnumber) && StringUtils.isNotEmpty(mompartsdrawingnumber)){
            sql.append(" and pljlb.MOMCOMPONENTDRAWINGNO like '%"+mompartsdrawingnumber+"%'  ");
        }
        //审批状态
        String momapprovestatus = layoutApprove.getMOMAPPROVESTATUS();
        if(StringUtils.isNotNull(momapprovestatus) && StringUtils.isNotEmpty(momapprovestatus) ){
            sql.append(" and pljlb.MOMAPPROVESTATUS like '%"+momapprovestatus+"%'  ");
        }else{
            sql.append(" and pljlb.MOMAPPROVESTATUS in ('1','2') ");
        }
        //下发状态
        String momxfstatus = layoutApprove.getMOMXFSTATUS();
        if(StringUtils.isNotNull(momxfstatus) && StringUtils.isNotEmpty(momxfstatus)){
            sql.append(" and pljlb.MOMXFSTATUS like '%"+momxfstatus+"%'  ");
        }
        return sql;
    }


    public static StringBuilder findPardPlanSql(String momproductionorderid) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   scgl.MOMJOBNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.ID in ("+ StringUtils.conversionDataForIn(momproductionorderid) +")    " +
                "   AND scgl.HASDELETED = 0 ");
        return sql;
    }


    public static StringBuilder findPardPlanInfoSql(String momproductionorderid,String momjobnumber) {
        StringBuilder sql = new StringBuilder(" SELECT scgl.ID,  " +
                "   scgl.MOMJOBNUMBER,   " +
                "   scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl    " +
                " WHERE   " +
                "   scgl.ID in ("+ StringUtils.conversionDataForIn(momproductionorderid) +")    " +
                "   AND scgl.MOMJOBNUMBER = '"+momjobnumber+"' "+
                "   AND scgl.HASDELETED = 0 ");
        return sql;
    }

    public static StringBuilder findQfTableHeardSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder("  SELECT     " +
                "     QFB.MOMMATERIALQUALITY,     " +
                "     QFB.MOMSPECIFICATIONS,     " +
                "     QFB.MOMLENGTH,     " +
                "     QFB.MOMNUMBER,     " +
                "     QFB.MOMPIPESECTION,     " +
                "     QFB.MOMCREATEEDIT_CREATEDBY,     " +
                "     QFB.MOMSTOCKDEMAND,     " +
                "     QFB.MOMSTOCKLENGTH,QFB.MOMAPPROVESTATUS,QFB.MOMCREATEEDIT_CREATEDBY as  CREATEDBY,qfb.ID,qfb.MOMBLADEMARGIN    " +
                " FROM     " +
                "     DGMOMPTMOMGLLJWLGLPLJGQFB qfb      " +
                " WHERE     " +
                "     qfb.MOMDATASTATE = 0      " +
                "     AND qfb.momlength IS NOT NULL      " +
                "     AND qfb.MOMPLJLBID = '"+layoutApprove.getID()+"'     " +
                "");
        //参数过滤
        //原材料长度;
        String momlength = layoutApprove.getMOMLENGTH();
        if(StringUtils.isNotNull(momlength) && StringUtils.isNotEmpty(momlength)){
            sql.append(" and qfb.MOMLENGTH = '"+momlength+"'  ");
        }
        sql.append("  ORDER BY TO_NUMBER( qfb.MOMLENGTH, '999999.99999' ) ");


        return sql;
    }

    public static StringBuilder findRawMaterialDataSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT ycl.ID as KCID,    " +
                "     ycl.MOMLENGTH * 1000 AS MOMLENGTH,     " +
                "     ycl.MOMNUMBER      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL ycl      " +
                " WHERE     " +
                "     ycl.MOMDATASTATE = 0      " +
                "     AND ycl.MOMISSURPLUS = 0      " +
                "     AND ycl.MOMMATERIAL = '"+layoutApprove.getMOMBY1()+"'      " +
                "     AND ycl.MOMSPECIFICATION = '"+layoutApprove.getMOMBY2().replace("φ","").replace("×","*")+"' " +
                "     and ycl.momby1 = '"+layoutApprove.getID()+"' "+
                " ORDER BY     " +
                "     ycl.MOMLENGTH desc ");
        return sql;
    }




    public static StringBuilder findPfRawMaterialDataCzGgSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT DISTINCT  " +
//              "     ycl.ID as KCID,    " +
//              "     ycl.MOMLENGTH * 1000 AS MOMLENGTH,     " +
//                "     ycl.MOMNUMBER," +
//                "  ycl.MOMISSURPLUS," +
                "  MOMMATERIAL," +
                "  MOMSPECIFICATION    " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL ycl      " +
                " WHERE     " +
                "     ycl.MOMDATASTATE = 0      " +
//              "     and ycl.MOMMATERIAL = '"+layoutApprove.getMOMBY1()+"'      " +
//              "     and ycl.MOMSPECIFICATION = '"+layoutApprove.getMOMBY2().replace("φ","").replace("×","*")+"' " +
                "   and ycl.momby1 = '"+layoutApprove.getID()+"' "+
                "   and ycl.MOMNUMBER >= "+layoutApprove.getCURRENTNUMBER().intValue()+" "+
//                " ORDER BY     " +
//                "     ycl.MOMLENGTH desc " +
                " ");
        return sql;
    }



    public static StringBuilder findPfRawMaterialDataSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT ycl.ID as KCID,    " +
                "     ycl.MOMLENGTH * 1000 AS MOMLENGTH,     " +
                "     ycl.MOMNUMBER,ycl.MOMISSURPLUS,MOMMATERIAL,MOMSPECIFICATION    " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL ycl      " +
                " WHERE     " +
                "     ycl.MOMDATASTATE = 0      " +
//              "     AND ycl.MOMISSURPLUS = 0      " +
                "     and ycl.MOMMATERIAL = '"+layoutApprove.getMOMBY1()+"'      " +
                "     and ycl.MOMSPECIFICATION = '"+layoutApprove.getMOMBY2().replace("φ","").replace("×","*")+"' " +
                "   and ycl.momby1 = '"+layoutApprove.getID()+"' "+
                "   and ycl.MOMNUMBER >= "+layoutApprove.getCURRENTNUMBER().intValue()+" "+
                " ORDER BY     " +
                "     ycl.MOMLENGTH desc ");
        return sql;
    }



    public static StringBuilder saveRawMaterialSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLXRAWMATERIAL ( " +
                "ID,     " +
                "MOMCREATEEDIT_CREATEDBY,     " +
                "MOMCREATEEDIT_CREATEDON,     " +
                "MOMDATASTATE,     " +
                "MOMLENGTH,     " +
                "MOMMATERIAL,     " +
                "MOMNUMBER,     " +
                "MOMSPECIFICATION,     " +
                "VERSION,     " +
                "MOMISSURPLUS,     " +
                "MOMBY1,MOMLSABANDON,MOMMETER ) values (?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder saveDgQfbSql() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTMOMGLLJWLGLPLJGQFB ( " +
                "ID,     " +
                "MOMCREATEEDIT_CREATEDBY,     " +
                "MOMCREATEEDIT_CREATEDON,     " +
                "MOMDATASTATE,     " +
                "MOMLENGTH,     " +
                "MOMMATERIALQUALITY,     " +
                "MOMNUMBER,     " +
                "MOMPIPESECTION,     " +
                "MOMPLJLBID,     " +
                "MOMSPECIFICATIONS,     " +
                "VERSION,     " +
                "MOMSTOCKDEMAND,     " +
                "MOMSTOCKLENGTH,     " +
                "MOMAPPROVESTATUS,MOMMATERIALID,MOMRAWMATERIALID,MOMBLADEMARGIN) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder findKcSql() {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     kc.ID,     " +
                "     kc.MOMLENGTH,     " +
                "     kc.MOMNUMBER,kc.MOMISSURPLUS,kc.MOMBY1      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL kc      " +
                " WHERE     " +
                "     kc.ID = ?     " +
                "     AND kc.MOMDATASTATE = 0 ");
        return sql;
    }

    public static StringBuilder updateKcSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXRAWMATERIAL set MOMMETER = ? , MOMNUMBER = ? where ID = ? ");
        return sql;
    }

    public static StringBuilder findQfDetailDataSql(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     ID,     " +
                "     MOMLENGTH,     " +
                "     MOMMATERIALQUALITY,     " +
                "     MOMNUMBER,     " +
                "     MOMPIPESECTION,     " +
                "     MOMPLJLBID,     " +
                "     MOMSPECIFICATIONS,     " +
                "     MOMSTOCKDEMAND,     " +
                "     MOMSTOCKLENGTH,MOMRAWMATERIALID AS KCID,MOMMATERIALID,qfb.MOMBLADEMARGIN      " +
                " FROM     " +
                "     DGMOMPTMOMGLLJWLGLPLJGQFB qfb      " +
                " WHERE     " +
                "    qfb.ID = '"+dgMomptMomLljwlglpljgqfb.getID()+"' ");
        return sql;
    }

    public static StringBuilder saveKcYlSql(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        StringBuilder sql = new StringBuilder("  SELECT     " +
                "     kcb.id      " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL kcb      " +
                " WHERE     " +
                "     kcb.momby1 = '"+dgMomptMomLljwlglpljgqfb.getMOMBY1()+"'      " +
                "     AND kcb.MOMMATERIAL = '"+dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY()+"'      " +
                "     AND kcb.MOMSPECIFICATION = '"+dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ","").replace("×","*")+"'      " +
                "     AND kcb.MOMISSURPLUS = '1'      " +
                "     AND kcb.MOMLENGTH * 1000 = '"+dgMomptMomLljwlglpljgqfb.getMOMLENGTH()+"'      " +
                "     AND kcb.MOMNUMBER = '"+dgMomptMomLljwlglpljgqfb.getMOMNUMBER()+"' ");
        return sql;
    }

    public static StringBuilder saveKcYlZySql(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        StringBuilder sql = new StringBuilder("  SELECT     " +
                "     kcb.id     " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL kcb      " +
                " WHERE     " +
                "     kcb.momby1 = '"+dgMomptMomLljwlglpljgqfb.getMOMPLJLBID()+"'      " +
                "     AND kcb.MOMMATERIAL = '"+dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY()+"'      " +
                "     AND kcb.MOMSPECIFICATION = '"+dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ","").replace("×","*")+"'      " +
                "     AND kcb.MOMISSURPLUS = '1'      " +
                "     AND kcb.MOMLENGTH * 1000 = '"+dgMomptMomLljwlglpljgqfb.getMOMSTOCKLENGTH()+"'      " +
                "     AND kcb.MOMNUMBER = '"+dgMomptMomLljwlglpljgqfb.getMOMNUMBER()+"' ");
        sql.append("  and kcb.id = '"+dgMomptMomLljwlglpljgqfb.getMOMMATERIALID()+"' ");
        return sql;
    }


    public static StringBuilder findYclKcSql(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {
        StringBuilder sql = new StringBuilder("  SELECT     " +
                "     kcb.id     " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL kcb      " +
                " WHERE     " +
                "     kcb.momby1 = '"+dgMomptMomLljwlglpljgqfb.getMOMPLJLBID()+"'      " +
                "     AND kcb.MOMMATERIAL = '"+dgMomptMomLljwlglpljgqfb.getMOMMATERIALQUALITY()+"'      " +
                "     AND kcb.MOMSPECIFICATION = '"+dgMomptMomLljwlglpljgqfb.getMOMSPECIFICATIONS().replace("φ","").replace("×","*")+"'      " +
                "     AND kcb.MOMISSURPLUS = '0'      " +
                "     AND kcb.MOMLENGTH * 1000 = '"+dgMomptMomLljwlglpljgqfb.getMOMLENGTH()+"'      " +
                //"     AND kcb.MOMNUMBER = '"+dgMomptMomLljwlglpljgqfb.getMOMNUMBER()+"'" +
                " ");
        sql.append("  and kcb.id = '"+dgMomptMomLljwlglpljgqfb.getKCID()+"' ");
        return sql;
    }



    public static StringBuilder delYlKcSql(DgMomptMomglLxRawMaterial dgMomptMomglLxRawMaterial) {
        StringBuilder sql = new StringBuilder("  update DGMOMPTDGMOMGLLXRAWMATERIAL " +
                " set MOMDATASTATE = '1' " +
                " where id = '"+dgMomptMomglLxRawMaterial.getID()+"'   ");
        return sql;
    }

    public static StringBuilder delQfJlSql(DgMomptMomLljwlglpljgqfb dgMomptMomLljwlglpljgqfb) {

        StringBuilder sql = new StringBuilder("  update DGMOMPTMOMGLLJWLGLPLJGQFB " +
                " set MOMDATASTATE = '1' " +
                " where id = '"+dgMomptMomLljwlglpljgqfb.getID()+"'   ");
        return sql;
    }


    public static StringBuilder findComponentInfoSql(String momproductionorderid, String id) {

        StringBuilder sql = new StringBuilder(" SELECT DISTINCT " +
                "  MOMCOMPONENTID AS ID, " +
                "  MOMCOMPONENTDRAWINGNO " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXLLDBL  " +
                " WHERE " +
                " MOMDATASTATE = 0  " +
                " AND MOMBY1 = '"+id+"'  " +
                " AND MOMPARTORDERPLANID = '"+momproductionorderid+"' " +
                " ORDER BY MOMCOMPONENTDRAWINGNO ");
        return sql;
    }

    public static StringBuilder findComponentXlInfoSql(String momproductionorderid,
                                                       String id,
                                                       String momcomponentdrawingno,
                                                       String momcomponentid) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "  ID,  " +
                "  MOMCOMPONENTDRAWINGNO,  " +
                "  MOMMATERIAL,  " +
                "  MOMSPECIFICATION,  " +
                "  MOMBLANKINGLENGTH,  " +
                "  NVL(MOMLAYOUTEDNUMBER,0) MOMLAYOUTEDNUMBER,  " +
                "  MOMDESIGNNUMBER   " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXLLDBL  " +
                " WHERE " +
                " MOMDATASTATE = 0  " +
                " AND MOMBY1 = '"+id+"'  " +
                " AND MOMPARTORDERPLANID = '"+momproductionorderid+"' " +
                " AND MOMDESIGNNUMBER != NVL( MOMLAYOUTEDNUMBER, 0 )  "+
                " AND MOMCOMPONENTDRAWINGNO = '"+momcomponentdrawingno+"'  ");
        sql.append(" and MOMCOMPONENTID = '"+momcomponentid+"' ");
        sql.append(" ORDER BY MOMBLANKINGLENGTH ");
        return sql;
    }

    public static StringBuilder insertSaveQfZbSql() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomgllxwlglljpfb ( " +
                " ID,   " +
                " MOMCREATEEDIT_CREATEDBY,   " +
                " MOMCREATEEDIT_CREATEDON,   " +
                " MOMDATASTATE,   " +
                " VERSION,   " +
                " MOMCOMPONENTDRAWINGNO,   " +
                " MOMJOBNUMBER,   " +
                " MOMPARTDRAWINGNAME,   " +
                " MOMPARTDRAWINGNO,   " +
                " MOMPARTORDERPLANID,   " +
                " MOMROOTNUMBER,   " +
                " MOMMATERIAL,   " +
                " MOMSPECIFICATION,   " +
                " MOMPLJLBID,MOMBLANKINGLENGTH,MOMCOMPONENTID,MOMBLANKINGID) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
        return sql;
    }

    public static StringBuilder insertSaveQfMxbSql() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgmomgllxwlglljpfbmx (" +
                "ID," +
                "MOMCREATEEDIT_CREATEDBY,   " +
                "MOMCREATEEDIT_CREATEDON,   " +
                "MOMDATASTATE,   " +
                "MOMMATERIAL,   " +
                "MOMORIENTATION,   " +
                "MOMSERIALNUMBER,   " +
                "MOMSPECIFICATION,   " +
                "PARENTID,   " +
                "MOMISSURPLUS,MOMLENGTH,MOMRAWMATERIALID) values (?,?,?,?,?,?,?,?,?,?,?,?)");
        return sql;
    }

    public static StringBuilder findLldSql(String lldid) {
        StringBuilder sql = new StringBuilder("  SELECT   " +
                "   ID,   " +
                "   NVL( MOMLAYOUTEDNUMBER, 0 ) AS MOMLAYOUTEDNUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXLLDBL    " +
                " WHERE   " +
                "   id = '"+lldid+"'  ");
        return sql;
    }

    public static StringBuilder updateLldSql() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLXLLDBL set MOMLAYOUTEDNUMBER = ? where id = ?  ");
        return sql;
    }

    public static StringBuilder findPlZB() {
        StringBuilder sql = new StringBuilder(" SELECT " +
                "   pfb.MOMPARTORDERPLANID, " +
                "   pfb.MOMCOMPONENTID, " +
                "   pfb.MOMCOMPONENTDRAWINGNO, " +
                "   pfb.MOMBLANKINGLENGTH, " +
                "   pfb.MOMROOTNUMBER, " +
                "   pfb.ID  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFB pfb  " +
                " WHERE " +
                "   pfb.MOMDATASTATE = '0'  "+
                "   AND pfb.MOMPLJLBID = ?  ");
        return sql;
    }

    public static StringBuilder findPlPfmx() {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   pfmx.MOMLENGTH,   " +
                "   pfmx.MOMMATERIAL,   " +
                "   pfmx.MOMSPECIFICATION,   " +
                "   NVL(pfmx.MOMORIENTATION,'无') as MOMORIENTATION,   " +
                "   pfmx.MOMSERIALNUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx    " +
                " WHERE   " +
                "   pfmx.MOMDATASTATE = '0'    " +
                "   AND pfmx.PARENTID = ?    " +
                " ORDER BY   " +
                "   pfmx.MOMSERIALNUMBER ");
        return sql;
    }

    /**
     * 查询拼法表明细的最大数量
     *
     * @return
     */
    public static StringBuilder searchMaxLength(String plid) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "   MAX(NVL(pfmx.MOMSERIALNUMBER,0)) AS MOMSERIALNUMBER   " +
                " FROM  " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx  " +
                "   LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON pfmx.PARENTID = pfb.ID   " +
                " WHERE  " +
                "   pfmx.MOMDATASTATE = 0   " +
                "   AND pfb.MOMDATASTATE = 0   " +
                "   AND pfb.MOMPLJLBID = '"+plid+"'  ");
        return sql;
    }

//    /**
//     * 分页查询拼法数据
//     */
//    public static StringBuilder pageSearchByParam(PfPageReq pageReq) {
//        StringBuilder sql = new StringBuilder("select " +
//                "t.ID id," +
//                "t.MOMJOBNUMBER MomJobNumber," +
//                "t.MOMPARTDRAWINGNO MomPartDrawingNo," +
//                "t.MOMCOMPONENTDRAWINGNO MomComponentDrawingNo," +
//                "t.MOMBLANKINGLENGTH  MomBlankingLength," +
//                "t.MOMROOTNUMBER MomRootNumber," +
//                "NVL(t.MOMAPPROVESTATUS, 0) MomApproveStatus," +
//                "t.MOMCREATEEDIT_CREATEDBY  createdby " +
//                "from DGMOMPTDGMOMGLLXWLGLLJPFB t " +
//                "where t.MOMPLJLBID = '" + pageReq.getId()+
//                "' and t.MOMDATASTATE = 0");
//        if (pageReq.getNextLength() != null && pageReq.getNextLength() != 0) {
//            sql.append(" and t.MOMBLANKINGLENGTH =" + pageReq.getNextLength());
//        }
//        return sql;
//    }

    /**
     * 分页查询拼法明细数据
     */
    public static StringBuilder pageSearchMxByParam(String id) {
        StringBuilder sql = new StringBuilder("SELECT " +
                "TO_CHAR(MOMLENGTH) title," +
                "t.MOMORIENTATION local," +
                "CONCAT(CONCAT(t.MOMMATERIAL,'/'), t.MOMSPECIFICATION) CzAndGg" +
                " from DGMOMPTDGMOMGLLXWLGLLJPFBMX t " +
                "where t.PARENTID= '" + id + "' and t.MOMDATASTATE = 0" +
                "ORDER BY MOMSERIALNUMBER");
        return sql;
    }

//    /**
//     * 查找所有数据
//     */
//    public static StringBuilder listAll(PfPageReq pageReq){
//        StringBuilder sql = new StringBuilder("SELECT COUNT(*) from DGMOMPTDGMOMGLLXWLGLLJPFB t where t.MOMDATASTATE = 0");
//        sql.append(" AND t.MOMPLJLBID = '"+pageReq.getId()+"' ");
//        if (pageReq.getNextLength() != null && pageReq.getNextLength() != 0) {
//            sql.append(" and t.MOMBLANKINGLENGTH =" + pageReq.getNextLength());
//        }
//        return sql;
//    }


    public static StringBuilder updatePlZSql(String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTMOMGLLJWLGLPLJLB set " +
                " MOMXFSTATUS = '1' where id in ("+StringUtils.conversionDataForIn(id)+")  ");
        return sql;
    }

    public static StringBuilder findPlZbStatueSql(String id) {
        StringBuilder sql = new StringBuilder(" select id from DGMOMPTMOMGLLJWLGLPLJLB where " +
                " MOMXFSTATUS = '1' and id in ("+StringUtils.conversionDataForIn(id)+")  ");
        return sql;
    }

    public static StringBuilder findPlZbShStatueSql(String id) {
        StringBuilder sql = new StringBuilder(" select id from DGMOMPTMOMGLLJWLGLPLJLB where " +
                " MOMAPPROVESTATUS IN ('0','1') and id in ("+StringUtils.conversionDataForIn(id)+")  ");
        return sql;
    }

    public static StringBuilder findPfZbInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT ID, " +
                "  MOMCOMPONENTDRAWINGNO, " +
                "  MOMJOBNUMBER, " +
                "  MOMNONUMBER, " +
                "  MOMPARTDRAWINGNAME, " +
                "  MOMPARTDRAWINGNO, " +
                "  MOMPARTORDERPLANID, " +
                "  MOMPRODUCTIONORDERID, " +
                "  MOMROOTNUMBER, " +
                "  WORKSHOPID, " +
                "  MOMMATERIAL, " +
                "  MOMSPECIFICATION, " +
                "  MOMBLANKINGLENGTH, " +
                "  MOMBLANKINGID, " +
                "  MOMCOMPONENTID,MOMPLJLBID,MOMBLANKINGID as MOMBY1 " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXWLGLLJPFB PFB  " +
                " WHERE " +
                "  PFB.ID = '"+id+"' ");
        return sql;
    }

    public static StringBuilder findPfMxInfo(String id) {
        StringBuilder sql = new StringBuilder(" SELECT   " +
                "   ID,   " +
                "   MOMLEFTCHAMFER,   " +
                "   MOMLEFTINSIDEBORING,   " +
                "   MOMLEFTPOLISH,   " +
                "   MOMLEFTWELD,   " +
                "   MOMLENGTH,   " +
                "   MOMMATERIAL,   " +
                "   MOMORIENTATION,   " +
                "   MOMRIGHTCHAMFER,   " +
                "   MOMRIGHTINSIDEBORING,   " +
                "   MOMRIGHTPOLISH,   " +
                "   MOMRIGHTWELD,   " +
                "   MOMSERIALNUMBER,   " +
                "   MOMSPECIFICATION,   " +
                "   MOMISSURPLUS,MOMRAWMATERIALID   " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXWLGLLJPFBMX mx    " +
                " WHERE   " +
                "   mx.PARENTID = '"+id+"'  " +
                "   AND mx.MOMDATASTATE = '0'  ");
        return sql;
    }

    public static StringBuilder editSaveQfZbSql() {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxwlglljpfb set momrootnumber = ? where id = ?  ");
        return sql;
    }

    public static StringBuilder findQfZbSql(String id) {
        StringBuilder sql = new StringBuilder(" select momrootnumber from dgmomptdgmomgllxwlglljpfb where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder yPfMxSql(String id) {
        StringBuilder sql = new StringBuilder(" select " +
                "   id,   " +
                "   momleftchamfer,   " +
                "   momleftinsideboring,   " +
                "   momleftpolish,   " +
                "   momleftweld,   " +
                "   momlength,   " +
                "   mommaterial,   " +
                "   momorientation,   " +
                "   momrightchamfer,   " +
                "   momrightinsideboring,   " +
                "   momrightpolish,   " +
                "   momrightweld,   " +
                "   momserialnumber,   " +
                "   momspecification,   " +
                "   momissurplus,momrawmaterialid   " +
                " from dgmomptdgmomgllxwlglljpfbmx where parentid = '"+id+"' and MOMDATASTATE = 0  ");
        return sql;
    }


    public static StringBuilder delYMxSql(String id) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxwlglljpfbmx set momdatastate = 1 where parentid = '"+id+"'   ");
        return sql;
    }

    public static StringBuilder updatePlStatueSql(String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTMOMGLLJWLGLPLJLB set MOMAPPROVESTATUS = 2 where id = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder pfDete(String s) {
        StringBuilder sql = new StringBuilder(" update dgmomptdgmomgllxwlglljpfb set momdatastate = 1 where id = '"+s+"'  ");
        return sql;
    }


    public static StringBuilder findQfZbInfoSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT " +
                " ID, " +
//                " MOMCREATEEDIT_CREATEDBY, " +
//                " MOMCREATEEDIT_CREATEDON, " +
//                " MOMDATASTATE, " +
                " MOMLENGTH, " +
                " MOMMATERIALQUALITY, " +
                " MOMNUMBER, " +
                " MOMPIPESECTION, " +
                " MOMPLJLBID, " +
                " MOMSPECIFICATIONS, " +
//                " VERSION, " +
                " MOMSTOCKDEMAND, " +
                " MOMSTOCKLENGTH, " +
                " MOMAPPROVESTATUS, " +
                " MOMMATERIALID, " +
                " MOMRAWMATERIALID  " +
                "FROM " +
                " DGMOMPTMOMGLLJWLGLPLJGQFB qfb  " +
                "WHERE  " +
                " qfb.MOMDATASTATE = 0  " +
                " and " +
                " qfb.MOMMATERIALID = '"+id+"'  ");
        return sql;
    }

    public static StringBuilder updateQfbNumber() {
        StringBuilder sql = new StringBuilder(" update DGMOMPTMOMGLLJWLGLPLJGQFB set MOMNUMBER = ? where ID = ?  ");
        return sql;
    }

    public static StringBuilder findScglSql(String id) {
        StringBuilder sql = new StringBuilder(" SELECT  " +
                "  scgl.ID,  " +
                "  scgl.MOMPARTSDRAWINGNUMBER,  " +
                "  scgl.MOMJOBNUMBER,  " +
                "  scgl.MOMPARTSDRAWINGNAME,  " +
                "  scgl.MOMPROJECTNAME," +
                "  NVL( SCGL.HASCREATEBLANKING, '0' ) MOMBY19    " +
                " FROM  " +
                "   DGMOMPTDGMOMGLCLFSCGL scgl   " +
                " WHERE  scgl.HASDELETED = '0' " +
                "  and scgl.ID IN ("+StringUtils.conversionDataForIn(id)+")");
        return sql;
    }

}
