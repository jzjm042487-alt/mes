package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.layoutApprove;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmscadatomom.dgmomglfgmscadatomom.back.fgmjk.util.StringUtils;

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
                "     QFB.MOMSTOCKLENGTH,QFB.MOMAPPROVESTATUS,QFB.MOMCREATEEDIT_CREATEDBY as  CREATEDBY,qfb.ID    " +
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




    public static StringBuilder findPfRawMaterialDataSql(LayoutApprove layoutApprove) {
        StringBuilder sql = new StringBuilder(" SELECT ycl.ID as KCID,    " +
                "     ycl.MOMLENGTH * 1000 AS MOMLENGTH,     " +
                "     ycl.MOMNUMBER,ycl.MOMISSURPLUS     " +
                " FROM     " +
                "     DGMOMPTDGMOMGLLXRAWMATERIAL ycl      " +
                " WHERE     " +
                "     ycl.MOMDATASTATE = 0      " +
//              "     AND ycl.MOMISSURPLUS = 0      " +
                "     AND ycl.MOMMATERIAL = '"+layoutApprove.getMOMBY1()+"'      " +
                "     AND ycl.MOMSPECIFICATION = '"+layoutApprove.getMOMBY2().replace("φ","").replace("×","*")+"' " +
                "     and ycl.momby1 = '"+layoutApprove.getID()+"' "+
                "     and ycl.MOMNUMBER >= "+layoutApprove.getCURRENTNUMBER().intValue()+" "+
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
                "MOMAPPROVESTATUS ) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder findKcSql() {
        StringBuilder sql = new StringBuilder(" SELECT     " +
                "     kc.ID,     " +
                "     kc.MOMLENGTH,     " +
                "     kc.MOMNUMBER      " +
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
                "     MOMSTOCKLENGTH      " +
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

        StringBuilder sql = new StringBuilder(" SELECT " +
                "  ID, " +
                "  MOMCOMPONENTDRAWINGNO " +
                " FROM " +
                "  DGMOMPTDGMOMGLLXLLDBL  " +
                " WHERE " +
                " MOMDATASTATE = 0  " +
                " AND MOMBY1 = '"+id+"'  " +
                " AND MOMPARTORDERPLANID = '"+momproductionorderid+"' ");
        return sql;
    }

    public static StringBuilder findComponentXlInfoSql(String momproductionorderid, String id,String momcomponentdrawingno) {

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
                " AND MOMDESIGNNUMBER != MOMLAYOUTEDNUMBER "+
                " AND MOMCOMPONENTDRAWINGNO = '"+momcomponentdrawingno+"'  ");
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
                " MOMPLJLBID,MOMBLANKINGLENGTH ) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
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
                "MOMISSURPLUS,MOMLENGTH) values (?,?,?,?,?,?,?,?,?,?,?)");
        return sql;
    }

    public static StringBuilder findLldSql(String momcomponentid) {
        StringBuilder sql = new StringBuilder("  SELECT   " +
                "   ID,   " +
                "   NVL( MOMLAYOUTEDNUMBER, 0 ) AS MOMLAYOUTEDNUMBER    " +
                " FROM   " +
                "   DGMOMPTDGMOMGLLXLLDBL    " +
                " WHERE   " +
                "   id = '"+momcomponentid+"'  ");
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
}
