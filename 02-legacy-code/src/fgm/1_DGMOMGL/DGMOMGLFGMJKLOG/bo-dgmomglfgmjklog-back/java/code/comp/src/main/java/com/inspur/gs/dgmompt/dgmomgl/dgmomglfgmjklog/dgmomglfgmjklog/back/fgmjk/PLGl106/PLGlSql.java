package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PLGl106;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.PartScheduling.DgMomComponentOrderPlus;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util.StringUtils;

import java.math.BigDecimal;


public class PLGlSql {


    public static StringBuilder queryPartListSql(PLGlBean pLGlBean) {
        StringBuilder sql = new StringBuilder(" SELECT scgl.id,    scgl.MOMJOBNUMBER,    scgl.MOMPARTSDRAWINGNAME,    scgl.MOMPARTSDRAWINGNUMBER,    scgl.MOMPROJECTNAME,    scgl.MOMPROJECTPLAN,    scgl.MOMWORKSHOPLD,gcgl.MOMFACTORYNAME_CHS as MOMFACTORYNAME,    NVL(scgl.PLSTATUE,'0') PLSTATUE,  NVL(scgl.YCLSTATUE,'0') YCLSTATUE   FROM    DGMOMPTDGMOMGLCLFSCGL scgl   left join DGMOMPTGCJMSYMGCGL gcgl on gcgl.id = scgl.MOMWORKSHOPLD       WHERE    SCGL.HASDELETED = '0'    AND SCGL.MATERIALPLAN = '1'     AND SCGL.CNCPLAN = '1'   ");
        if (StringUtils.isNotEmpty(pLGlBean.getMOMJOBNUMBER())) {
            sql.append(" and scgl.MOMJOBNUMBER like '%" + pLGlBean.getMOMJOBNUMBER() + "%' ");
        }

        if (StringUtils.isNotEmpty(pLGlBean.getMOMPARTSDRAWINGNUMBER())) {
            sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%" + pLGlBean.getMOMPARTSDRAWINGNUMBER() + "%' ");
        }

        if (!StringUtils.isNull(pLGlBean.getSEARCHYEAR())) {
            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '" + pLGlBean.getSEARCHYEAR() + "' ");
        }

        if (!StringUtils.isNull(pLGlBean.getSEARCHMONTH())) {
            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') IN (" + StringUtils.conversionDataForIn(pLGlBean.getSEARCHMONTH()) + ") ");
        }

        return sql;
    }

    public static StringBuilder queryScOrderList(DgMomComponentOrderPlus dgMomComponentOrderPlus) {
        StringBuilder sql = new StringBuilder(" SELECT batch.ID COMPONENTORDERBATCHID,ord.COMPONENTGID,        ORD.JOBNUMBER,        ORD.PARTSDRAWINGNUMBER,        ORD.PARTSDRAWINGNAME,        ORD.COMPONENTDRAWINGNUMBER,        ORD.COMPONENTDRAWINGNAME,        ORD.qty,        COM.MRL,        COM.THICK,        COM.SEQNO,batch.pbstyle,batch.pbbl,com.LJLB,batch.momby14,com.BLANKSIZE,ord.PARTORDERPLANID      FROM        DGMOMPTCOMPONENTBATCHORDER batch        LEFT JOIN DGMOMPTCOMPONENTORDER ord ON batch.COMPONENTORDERID = ord.ID        LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.id = ord.COMPONENTGID      WHERE        batch.HASDELETED = '0'         AND ord.HASDELETED = '0'         AND batch.PARTORDERPLANID IN (" + StringUtils.conversionDataForIn(dgMomComponentOrderPlus.getPARTORDERPLANID()) + ") ");
        sql.append(" and batch.CNCPLAN = '1' ");
        return sql;
    }

    public static StringBuilder insertPLGlJlInfoSql() {
        StringBuilder sql = new StringBuilder(" insert into dgmomptdgfgmljpljl (ID,    MOMCREATEEDIT_CREATEDBY,    MOMCREATEEDIT_CREATEDON,    MOMDATASTATE,    COMPONENTORDERBATCHID,    COMPONENTGID,    QTY,    YPQTY,    BCQTY,    PLNUMBER,    PBSTYLE,    PBBL,    BZ,YCLXX,YCLBH,WJMC1,WJID1,WJMC2,WJID2,PBTH,PLJL,PARTORDERPLANID,YCLCZ,YCLPLNUMBER) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder updateBatchNumber(PLGlJlInfo pLGlJlInfo) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set  pbstyle = '" + pLGlJlInfo.getPBSTYLE() + "' , pbbl= '" + pLGlJlInfo.getPBBL() + "'  where id = '" + pLGlJlInfo.getCOMPONENTORDERBATCHID() + "' ");
        return sql;
    }

    public static StringBuilder findPLGlJlInfoSql(String componentorderbatchid, String plnumber, String pbstyle) {
        StringBuilder sql = new StringBuilder(" SELECT    plgl.ID,    plgl.BCQTY    FROM     DGMOMPTDGFGMLJPLJL plgl    WHERE    plgl.MOMDATASTATE = '0'     AND plgl.COMPONENTORDERBATCHID = '" + componentorderbatchid + "'         ");
        if (StringUtils.isNotEmpty(plnumber)) {
            sql.append(" AND plgl.plnumber = '" + plnumber + "' ");
        }

        if (StringUtils.isNotEmpty(pbstyle)) {
            sql.append(" AND plgl.pbstyle  = '" + pbstyle + "' ");
        }

        return sql;
    }

    public static StringBuilder updateBatchNumber111(PLGlJlInfo plGlJlInfo) {
        String bcqty = plGlJlInfo.getBCQTY().toString();
        String componentorderbatchid = plGlJlInfo.getCOMPONENTORDERBATCHID();
        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set  momby14 = '" + bcqty + "' where id = '" + componentorderbatchid + "' ");
        return sql;
    }

    public static StringBuilder updateBatchNumber222(String componentorderbatchid, BigDecimal yplsl) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set  momby14 = '" + yplsl + "' where id = '" + componentorderbatchid + "' ");
        return sql;
    }

    public static StringBuilder updateBjOrderId(String partorderplanid) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set  PLSTATUE = '1'  where id = '" + partorderplanid + "' ");
        return sql;
    }

    public static StringBuilder findWjMcInfo(String wjmc) {
        StringBuilder sql = new StringBuilder(" SELECT    pljl.ID    FROM    DGMOMPTDGMOMGLFGMPLJLB pljl    WHERE    pljl.MOMDATASTATE = '0' (pljl.wjmc1 LIKE '%" + wjmc + "%'     OR pljl.wjmc2 LIKE '%" + wjmc + "%' )");
        return sql;
    }

    public static StringBuilder queryBlPlanList(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106, Integer typeBS) {
        StringBuilder sql = new StringBuilder(" SELECT bljh.ID,     bljh.MOMJOBNUMBER,     bljh.MOMPROJECTNAME,     bljh.MOMCOMPDRAWNAME,     bljh.MOMCOMPDRAWNO,     bljh.MOMMATERIAL,     bljh.MOMSPECIFICATION,     bljh.MOMWEIGHT,     bljh.MOMBLQTY,     bljh.MOMPLQTY    FROM     DGMOMPTDGMOMGLLJJSCZXBLB106 bljh    WHERE     bljh.MOMDATASTATE = '0'      AND bljh.MOMBLTYPE = '0'       ");
        if (dgmomptdgmomglljjsczxblb106 != null) {
            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getID())) {
                sql.append(" and bljh.ID = '" + dgmomptdgmomglljjsczxblb106.getID() + "' ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER())) {
                sql.append(" and bljh.MOMJOBNUMBER like '%" + dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER() + "%' ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME())) {
                sql.append(" and bljh.MOMCOMPDRAWNAME like '%" + dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME() + "%' ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO())) {
                sql.append(" and bljh.MOMCOMPDRAWNO like '%" + dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO() + "%' ");
            }

            //==========================================================================================================
            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMMATERIAL())) {
                sql.append(" and bljh.MOMMATERIAL like '%" + dgmomptdgmomglljjsczxblb106.getMOMMATERIAL() + "%' ");
            }
            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMSPECIFICATION())) {
                sql.append(" and bljh.MOMSPECIFICATION like '%" + dgmomptdgmomglljjsczxblb106.getMOMSPECIFICATION() + "%' ");
            }
            if (dgmomptdgmomglljjsczxblb106.getMOMWEIGHT() != null) {
                sql.append(" and bljh.MOMWEIGHT like '%" + dgmomptdgmomglljjsczxblb106.getMOMWEIGHT() + "%' ");
            }


        }

        if (typeBS != null) {
            if (typeBS == 1) {
                sql.append(" AND bljh.MOMBY8 IS NULL and  nvl( bljh.MomPLQty, 0 ) < bljh.MomBLQty ");
            } else if (typeBS == 2) {
                sql.append(" AND bljh.MOMBY8 IS NULL and  nvl( bljh.MomPLQty, 0 ) = 0 ");
            }
        }

        return sql;
    }

    public static StringBuilder saveZbSql() {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLZB (    ID,    BLJHID,    MOMJOBNUMBER,    MOMPROJECTNAME,    MOMCOMPDRAWNAME,    MOMCOMPDRAWNO,    MOMMATERIAL,    MOMSPECIFICATION,    MOMWEIGHT,    MOMBLQTY,    MOMPLQTY,    PLFS,    PLBL,    MOMCREATEEDIT_CREATEDBY,    MOMCREATEEDIT_CREATEDON,    MOMDATASTATE,    WJMC1,    WJID1,    WJMC2,    WJID2,    YCLXX,    YCLBH,    YCLSL,momby1,momby6   )  VALUES    ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
        return sql;
    }

    public static StringBuilder savemxbSql() {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLMXB (        ID,        BLJHID,        MOMJOBNUMBER,        MOMPROJECTNAME,        MOMCOMPDRAWNAME,        MOMCOMPDRAWNO,        MOMMATERIAL,        MOMSPECIFICATION,        MOMWEIGHT,        MOMBLQTY,        MOMPLQTY,        PLFS,        PLBL,        MOMCREATEEDIT_CREATEDBY,        MOMCREATEEDIT_CREATEDON,        MOMDATASTATE,        WJMC1,        WJID1,        WJMC2,        WJID2,        YCLXX,        YCLBH,        YCLSL,        PLJLZBID,        BCSJPLQTY,PLXH,MOMBY5,MOMBY6      )     VALUES        ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }

    public static StringBuilder findPlJlMxSql(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
        StringBuilder sql = new StringBuilder(" SELECT     ID,     BLJHID,     MOMJOBNUMBER,     MOMPROJECTNAME,     MOMCOMPDRAWNAME,     MOMCOMPDRAWNO,     MOMMATERIAL,     MOMSPECIFICATION,     MOMWEIGHT,     MOMBLQTY,     MOMPLQTY,     PLFS,     PLBL,     MOMCREATEEDIT_CREATEDBY,     MOMDATASTATE,     WJMC1,     WJID1,     WJMC2,     WJID2,     YCLXX,     YCLBH,     YCLSL,     PLJLZBID,     BCSJPLQTY,PLXH,MOMBY5    FROM     DGMOMPTDGMOMGLFGMPLJLMXB    WHERE     MOMDATASTATE = '0'      AND TO_NUMBER( NVL(BCSJPLQTY,'0'), 9999 ) < TO_NUMBER( NVL(MOMPLQTY,'0'), 9999 ) ");
        sql.append(" and momby6 = '人工手动排料' ");
        sql.append(" order by PLJLZBID,PLXH ");
        return sql;
    }

    public static StringBuilder updatePlJlMxSql(String bcsjplqty, String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLMXB  set BCSJPLQTY = TO_CHAR(TO_NUMBER( NVL(BCSJPLQTY,0), 9999 ) + " + Integer.parseInt(bcsjplqty) + ")  where id = '" + id + "'   ");
        return sql;
    }

    public static StringBuilder updateBljhSql(String yclsl, String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLJJSCZXBLB106  set MOMPLQTY = NVL(MOMPLQTY,0)+" + Integer.parseInt(yclsl) + "   where id = '" + id + "'   ");
        return sql;
    }

    public static StringBuilder updateBljhSql2(String yclsl, String id) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLJJSCZXBLB106  set MOMPLQTY = NVL(MOMPLQTY,0)-" + Integer.parseInt(yclsl) + "   where id = '" + id + "'   ");
        return sql;
    }

    public static StringBuilder queryPlPlanList(Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb) {
        StringBuilder sql = new StringBuilder(" SELECT          ID,          MOMMATERIAL,          MOMSPECIFICATION,          MOMCREATEEDIT_CREATEDBY,          to_char(momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss')  MOMCREATEEDIT_TIME,          MOMDATASTATE,          WJMC1,          WJID1,          WJMC2,          WJID2,          YCLXX,          YCLBH,          YCLSL,XFSJ,MOMBY1,MOMBY2,MOMBY3,MOMBY6      FROM          DGMOMPTDGMOMGLFGMPLJLB      WHERE          MOMDATASTATE = '0' ");
        if (dgmomptdgmomglfgmpljlb != null) {
            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMMATERIAL())) {
                sql.append(" and  MOMMATERIAL = '" + dgmomptdgmomglfgmpljlb.getMOMMATERIAL() + "'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMSPECIFICATION())) {
                sql.append(" and  MOMSPECIFICATION = '" + dgmomptdgmomglfgmpljlb.getMOMSPECIFICATION() + "'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDBY())) {
                sql.append(" and  MOMCREATEEDIT_CREATEDBY = '" + dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDBY() + "'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDON())) {
                sql.append(" and  to_char(momcreateedit_createdon,'yyyy-mm-dd') = '" + dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDON() + "'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMBY1())) {
                sql.append(" and  momby1 = '" + dgmomptdgmomglfgmpljlb.getMOMBY1() + "'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMBY2())) {
                // momby2空值视为未切割(0)
                if ("0".equals(dgmomptdgmomglfgmpljlb.getMOMBY2())) {
                    sql.append(" and (momby2 is null or momby2 = '' or momby2 = '0') ");
                } else {
                    sql.append(" and momby2 = '" + dgmomptdgmomglfgmpljlb.getMOMBY2() + "' ");
                }
            }

            // 切割时间范围筛选（momby31起始、momby32结束）
            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMBY31())) {
                String momby31 = dgmomptdgmomglfgmpljlb.getMOMBY31().trim();
                if (momby31.length() <= 10) {
                    momby31 = momby31 + " 00:00:00";
                }
                sql.append(" and momby3 >= '" + momby31 + "' ");
            }
            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMBY32())) {
                String momby32 = dgmomptdgmomglfgmpljlb.getMOMBY32().trim();
                if (momby32.length() <= 10) {
                    momby32 = momby32 + " 23:59:59";
                }
                sql.append(" and momby3 <= '" + momby32 + "' ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getXFSJ())) {
                sql.append(" and  XFSJ like '" + dgmomptdgmomglfgmpljlb.getXFSJ() + "%'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getYCLXX())) {
                sql.append(" and  YCLXX like '%" + dgmomptdgmomglfgmpljlb.getYCLXX() + "%'  ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getXFZT())) {
                if (dgmomptdgmomglfgmpljlb.getXFZT().equals("0")) {
                    sql.append(" and XFSJ is null ");
                }

                if (dgmomptdgmomglfgmpljlb.getXFZT().equals("1")) {
                    sql.append(" and XFSJ is not null ");
                }
            }
        }

        sql.append(" order by momcreateedit_createdon desc ");
        return sql;
    }

    public static StringBuilder saveplbSql() {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLB  ( ID, MOMMATERIAL, MOMSPECIFICATION, MOMCREATEEDIT_CREATEDBY,    MOMCREATEEDIT_CREATEDON, MOMDATASTATE, WJMC1, WJID1, WJMC2, WJID2, YCLXX, YCLBH, YCLSL,MOMBY6 )      VALUES  ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
        return sql;
    }

    public static StringBuilder queryPlCzMxList(String id) {
        StringBuilder sql = new StringBuilder(" SELECT          ID,          BLJHID,          MOMJOBNUMBER,          MOMPROJECTNAME,          MOMCOMPDRAWNAME,          MOMCOMPDRAWNO,          MOMMATERIAL,          MOMSPECIFICATION,          MOMWEIGHT,          MOMBLQTY,          MOMPLQTY,          PLFS,          PLBL,          MOMCREATEEDIT_CREATEDBY,          WJMC1,          WJID1,          WJMC2,          WJID2,          YCLXX,          YCLBH,          YCLSL,momby3      FROM          DGMOMPTDGMOMGLFGMPLJLZB      WHERE          MOMDATASTATE = '0'           AND momby1 = '" + id + "'  ");
        return sql;
    }

    public static StringBuilder updateMxSql(String ids) {
        StringBuilder sql = new StringBuilder(" update      DGMOMPTDGMOMGLFGMPLJLMXB set  momdatastate = '1'   where pljlzbid in         (select id            from DGMOMPTDGMOMGLFGMPLJLZB t           where t.momby1 in (" + ids + ") ) ");
        return sql;
    }

    public static StringBuilder updateZbSql(String ids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLZB      set momdatastate = '1'    where momby1 in (" + ids + ") ");
        return sql;
    }

    public static StringBuilder updateRZSql(String ids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLB      set momdatastate = '1'    where id in (" + ids + ") ");
        return sql;
    }

    public static StringBuilder findBlPlInfoSql(String ids) {
        StringBuilder sql = new StringBuilder(" select t.bljhid, TO_CHAR(sum(TO_NUMBER( NVL(MOMPLQTY,0),9999))) as yclsl      from DGMOMPTDGMOMGLFGMPLJLZB t     where t.momby1 in (" + ids + ")       and t.momdatastate = '0'     group by t.bljhid ");
        return sql;
    }

    public static StringBuilder updatePlJlMxSql2(String pljlzbids) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLMXB set momby3 = '1' where  pljlzbid in (" + pljlzbids + ") and momplqty = bcsjplqty  ");
        return sql;
    }

    public static StringBuilder findNotWCPlJlMxSql(String s) {
        StringBuilder sql = new StringBuilder(" select id from DGMOMPTDGMOMGLFGMPLJLMXB mx  where mx.momdatastate = '0' and momby3 is null and pljlzbid = '" + s + "'");
        return sql;
    }

    public static StringBuilder updatePlJlZbSql2(String s) {
        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLZB set momby3 = '1' where   id = '" + s + "' ");
        return sql;
    }

    public static StringBuilder savePlJlbSqlNew() {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLB  ( ID, MOMMATERIAL, MOMSPECIFICATION, MOMCREATEEDIT_CREATEDBY,    MOMCREATEEDIT_CREATEDON, MOMDATASTATE, WJMC1, WJID1, WJMC2, WJID2,    YCLXX, YCLBH, YCLSL, MOMBY6 )  VALUES  ( ?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
        return sql;
    }

    public static StringBuilder updatePlbMomby6Sql(String plbId) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLFGMPLJLB  SET MOMBY6 = '下料软件排料'  WHERE ID = '" + plbId + "' ");
        return sql;
    }

    public static StringBuilder checkPlModeExistSql(String bljhid, String plfs, String plbl) {
        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLFGMPLJLZB  WHERE MOMDATASTATE = '0'  AND BLJHID = '" + bljhid + "'  AND PLFS = '" + plfs + "' ");
        if (plbl != null && !plbl.trim().isEmpty()) {
            sql.append(" AND PLBL = '").append(plbl).append("' ");
        }

        return sql;
    }

    public static StringBuilder saveZbSqlNew() {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLZB (   ID, BLJHID, MOMJOBNUMBER, MOMPROJECTNAME, MOMCOMPDRAWNAME, MOMCOMPDRAWNO,   MOMMATERIAL, MOMSPECIFICATION, MOMWEIGHT, MOMBLQTY, MOMPLQTY,   PLFS, PLBL, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMDATASTATE,   WJMC1, WJID1, WJMC2, WJID2, YCLXX, YCLBH, YCLSL, MOMBY1, MOMBY6  ) VALUES  ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
        return sql;
    }

    public static StringBuilder saveMxbSqlNew() {
        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLMXB (   ID, BLJHID, MOMJOBNUMBER, MOMPROJECTNAME, MOMCOMPDRAWNAME, MOMCOMPDRAWNO,   MOMMATERIAL, MOMSPECIFICATION, MOMWEIGHT, MOMBLQTY, MOMPLQTY,   PLFS, PLBL, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMDATASTATE,   WJMC1, WJID1, WJMC2, WJID2, YCLXX, YCLBH, YCLSL,   PLJLZBID, BCSJPLQTY, PLXH, MOMBY5, MOMBY6  ) VALUES  ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
        return sql;
    }

    public static StringBuilder findZbIdsByPlbId(String plbId) {
        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLFGMPLJLZB  WHERE MOMDATASTATE = '0' AND MOMBY1 = '" + plbId + "' ");
        return sql;
    }

    public static StringBuilder findPlModeMomplqtySql(String bljhid, String plfs, String plbl, String plxh) {
        StringBuilder sql = new StringBuilder(" SELECT MOMPLQTY FROM DGMOMPTDGMOMGLFGMPLJLMXB  WHERE MOMDATASTATE = '0'  AND BLJHID = '" + bljhid + "'  AND PLFS = '" + plfs + "' ");
        if (plbl != null && !plbl.trim().isEmpty()) {
            sql.append(" AND PLBL = '").append(plbl).append("' ");
        }

        sql.append(" AND PLXH = '" + plxh + "' ");
        sql.append(" AND ROWNUM = 1 ");
        return sql;
    }

    public static StringBuilder sumBcsjplqtyByPlModeSql(String bljhid, String plfs, String plbl, String plxh) {
        StringBuilder sql;
        if (plfs.equals("0")) {
            sql = new StringBuilder(" SELECT    bljh.MOMPLQTY TOTAL   FROM    DGMOMPTDGMOMGLLJJSCZXBLB106 bljh   WHERE    bljh.MOMDATASTATE = '0'    AND bljh.ID = '" + bljhid + "' ");
            return sql;
        } else {
            sql = new StringBuilder(" SELECT NVL(SUM(TO_NUMBER(NVL(BCSJPLQTY, '0'))), 0) AS TOTAL  FROM DGMOMPTDGMOMGLFGMPLJLMXB  WHERE MOMDATASTATE = '0'  AND BLJHID = '" + bljhid + "'  AND PLFS = '" + plfs + "' ");
            if (plbl != null && !plbl.trim().isEmpty()) {
                sql.append(" AND PLBL = '").append(plbl).append("' ");
            }

            sql.append(" AND PLXH = '" + plxh + "' ");
            return sql;
        }
    }

    public static StringBuilder queryUnsyncedBlPlanList(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
        StringBuilder sql = new StringBuilder(" SELECT bljh.ID,     bljh.MOMJOBNUMBER,     bljh.MOMPROJECTNAME,     bljh.MOMCOMPDRAWNAME,     bljh.MOMCOMPDRAWNO,     bljh.MOMMATERIAL,     bljh.MOMSPECIFICATION,     bljh.MOMWEIGHT,     bljh.MOMBLQTY,     bljh.MOMPLQTY  FROM     DGMOMPTDGMOMGLLJJSCZXBLB106 bljh    WHERE     bljh.MOMDATASTATE = '0'      AND bljh.MOMBLTYPE = '0'      AND bljh.MOMBY8 IS NULL ");
        if (dgmomptdgmomglljjsczxblb106 != null) {
            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getID())) {
                sql.append(" and bljh.ID in (" + StringUtils.conversionDataForIn(dgmomptdgmomglljjsczxblb106.getID()) + ") ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER())) {
                sql.append(" and bljh.MOMJOBNUMBER like '%" + dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER() + "%' ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME())) {
                sql.append(" and bljh.MOMCOMPDRAWNAME like '%" + dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME() + "%' ");
            }

            if (StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO())) {
                sql.append(" and bljh.MOMCOMPDRAWNO like '%" + dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO() + "%' ");
            }
        }

        return sql;
    }

    public static StringBuilder updateBljhSyncFlagSql(String id) {
        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLJJSCZXBLB106  SET MOMBY8 = '1'  WHERE ID = '" + id + "' ");
        return sql;
    }

    public static StringBuilder insertWorkOrderSql() {
        StringBuilder sql = new StringBuilder(" INSERT INTO WorkOrder (   ID, WoNo, ProjectName, PartCode, PartName, Material,   Thickness, Netweight, QtyOrdered, QtyNeed, QtyNested,   PartData1, PartData2, PartData3, PartData4, PartData5,   PartData6, PartData7, PartData8, PartData9, PartData10,   CreatDate, Creator  ) VALUES (   ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
        return sql;
    }
}

//
//    public static StringBuilder queryPartListSql(PLGlBean pLGlBean) {
//
//        StringBuilder sql = new StringBuilder(" SELECT scgl.id,  " +
//                "  scgl.MOMJOBNUMBER,  " +
//                "  scgl.MOMPARTSDRAWINGNAME,  " +
//                "  scgl.MOMPARTSDRAWINGNUMBER,  " +
//                "  scgl.MOMPROJECTNAME,  " +
//                "  scgl.MOMPROJECTPLAN,  " +
//                "  scgl.MOMWORKSHOPLD,gcgl.MOMFACTORYNAME_CHS as MOMFACTORYNAME,  " +
//                "  NVL(scgl.PLSTATUE,'0') PLSTATUE," +
//                "  NVL(scgl.YCLSTATUE,'0') YCLSTATUE  " +
//                " FROM  " +
//                "  DGMOMPTDGMOMGLCLFSCGL scgl " +
//                "  left join DGMOMPTGCJMSYMGCGL gcgl on gcgl.id = scgl.MOMWORKSHOPLD " +
//                "     " +
//                " WHERE  " +
//                "  SCGL.HASDELETED = '0'  " +
//                "  AND SCGL.MATERIALPLAN = '1'   " +
//                "  AND SCGL.CNCPLAN = '1'   ");
//        //搜索条件：
//        if(StringUtils.isNotEmpty(pLGlBean.getMOMJOBNUMBER())){
//            sql.append(" and scgl.MOMJOBNUMBER like '%"+pLGlBean.getMOMJOBNUMBER()+"%' ");
//        }
//        if(StringUtils.isNotEmpty(pLGlBean.getMOMPARTSDRAWINGNUMBER())){
//            sql.append(" and scgl.MOMPARTSDRAWINGNUMBER like '%"+pLGlBean.getMOMPARTSDRAWINGNUMBER()+"%' ");
//        }
//        //年度
//        if(!StringUtils.isNull(pLGlBean.getSEARCHYEAR())){
//            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,1,4),'9999') = '"+pLGlBean.getSEARCHYEAR()+"' ");
//        }
//        //月度
//        if(!StringUtils.isNull(pLGlBean.getSEARCHMONTH())){
//            sql.append(" AND to_number(substr(scgl.MOMPROJECTPLAN,6,2),'9999') IN ("+StringUtils.conversionDataForIn(pLGlBean.getSEARCHMONTH())+") ");
//        }
//        return sql;
//    }
//
//    public static StringBuilder queryScOrderList(DgMomComponentOrderPlus dgMomComponentOrderPlus) {
//        StringBuilder sql = new StringBuilder(" SELECT batch.ID COMPONENTORDERBATCHID,ord.COMPONENTGID,    " +
//                "    ORD.JOBNUMBER,    " +
//                "    ORD.PARTSDRAWINGNUMBER,    " +
//                "    ORD.PARTSDRAWINGNAME,    " +
//                "    ORD.COMPONENTDRAWINGNUMBER,    " +
//                "    ORD.COMPONENTDRAWINGNAME,    " +
//                "    ORD.qty,    " +
//                "    COM.MRL,    " +
//                "    COM.THICK,    " +
//                "    COM.SEQNO,batch.pbstyle,batch.pbbl,com.LJLB,batch.momby14,com.BLANKSIZE,ord.PARTORDERPLANID     " +
//                " FROM    " +
//                "    DGMOMPTCOMPONENTBATCHORDER batch    " +
//                "    LEFT JOIN DGMOMPTCOMPONENTORDER ord ON batch.COMPONENTORDERID = ord.ID    " +
//                "    LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.id = ord.COMPONENTGID     " +
//                " WHERE    " +
//                "    batch.HASDELETED = '0'     " +
//                "    AND ord.HASDELETED = '0'     " +
//                "    AND batch.PARTORDERPLANID IN ("+StringUtils.conversionDataForIn(dgMomComponentOrderPlus.getPARTORDERPLANID())+") ");
//        //CNCPLAN 是否包含数控工序
//        sql.append(" and batch.CNCPLAN = '1' ");
//        return sql;
//    }
//
//
//    public static StringBuilder insertPLGlJlInfoSql() {
//        StringBuilder sql = new StringBuilder(" insert into dgmomptdgfgmljpljl (ID,    " +
//                "MOMCREATEEDIT_CREATEDBY,    " +
//                "MOMCREATEEDIT_CREATEDON,    " +
//                "MOMDATASTATE,    " +
//                "COMPONENTORDERBATCHID,    " +
//                "COMPONENTGID,    " +
//                "QTY,    " +
//                "YPQTY,    " +
//                "BCQTY,    " +
//                "PLNUMBER,    " +
//                "PBSTYLE,    " +
//                "PBBL,    " +
//                "BZ,YCLXX,YCLBH," +
//                "WJMC1,WJID1,WJMC2,WJID2,PBTH,PLJL,PARTORDERPLANID,YCLCZ,YCLPLNUMBER) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
//        return sql;
//    }
//
//
//    public static StringBuilder updateBatchNumber(PLGlJlInfo pLGlJlInfo) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set " +
//                " pbstyle = '"+pLGlJlInfo.getPBSTYLE()+"' , pbbl= '"+pLGlJlInfo.getPBBL()+"' " +
//                " where id = '"+pLGlJlInfo.getCOMPONENTORDERBATCHID()+"' ");
//        return sql;
//    }
//
//
//    public static StringBuilder findPLGlJlInfoSql(String componentorderbatchid, String plnumber,String pbstyle) {
//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "  plgl.ID,  " +
//                "  plgl.BCQTY   " +
//                " FROM  " +
//                "   DGMOMPTDGFGMLJPLJL plgl   " +
//                " WHERE  " +
//                "  plgl.MOMDATASTATE = '0'   " +
//                "  AND plgl.COMPONENTORDERBATCHID = '"+componentorderbatchid+"'   " +
//                "   " +
//                "   ");
//
//        if(StringUtils.isNotEmpty(plnumber)){
//            sql.append(" AND plgl.plnumber = '"+plnumber+"' ");
//        }
//
//        if(StringUtils.isNotEmpty(pbstyle)){
//            sql.append(" AND plgl.pbstyle  = '"+pbstyle+"' ");
//        }
//
//        return sql;
//    }
//
//
//    public static StringBuilder updateBatchNumber111(PLGlJlInfo plGlJlInfo) {
//        String bcqty = plGlJlInfo.getBCQTY().toString();
//        String componentorderbatchid = plGlJlInfo.getCOMPONENTORDERBATCHID();
//        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set " +
//                " momby14 = '"+bcqty+"' where id = '"+componentorderbatchid+"' ");
//        return sql;
//    }
//
//    public static StringBuilder updateBatchNumber222(String componentorderbatchid, BigDecimal yplsl) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTCOMPONENTBATCHORDER set " +
//                " momby14 = '"+yplsl+"' where id = '"+componentorderbatchid+"' ");
//        return sql;
//    }
//
//    public static StringBuilder updateBjOrderId(String partorderplanid) {
//
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLCLFSCGL set " +
//                " PLSTATUE = '1' " +
//                " where id = '"+partorderplanid+"' ");
//        return sql;
//    }
//
//    public static StringBuilder findWjMcInfo(String wjmc) {
//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "  pljl.ID   " +
//                " FROM  " +
//                "  DGMOMPTDGMOMGLFGMPLJLB pljl   " +
//                " WHERE  " +
//                "  pljl.MOMDATASTATE = '0' (pljl.wjmc1 LIKE '%"+wjmc+"%'   " +
//                "  OR pljl.wjmc2 LIKE '%"+wjmc+"%' )");
//        return sql;
//    }
//
//
//    public static StringBuilder queryBlPlanList(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106,Integer typeBS) {
//        StringBuilder sql = new StringBuilder(" SELECT bljh.ID,  " +
//                "   bljh.MOMJOBNUMBER,  " +
//                "   bljh.MOMPROJECTNAME,  " +
//                "   bljh.MOMCOMPDRAWNAME,  " +
//                "   bljh.MOMCOMPDRAWNO,  " +
//                "   bljh.MOMMATERIAL,  " +
//                "   bljh.MOMSPECIFICATION,  " +
//                "   bljh.MOMWEIGHT,  " +
//                "   bljh.MOMBLQTY,  " +
//                "   bljh.MOMPLQTY   " +
//                " FROM  " +
//                "   DGMOMPTDGMOMGLLJJSCZXBLB106 bljh   " +
//                " WHERE  " +
//                "   bljh.MOMDATASTATE = '0'   " +
//                "   AND bljh.MOMBLTYPE = '0'   " +
//                "    ");
//        if(dgmomptdgmomglljjsczxblb106 != null){
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getID())){
//                sql.append(" and bljh.ID = '"+dgmomptdgmomglljjsczxblb106.getID()+"' ");
//            }
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER())){
//                sql.append(" and bljh.MOMJOBNUMBER like '%"+dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER()+"%' ");
//            }
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME())){
//                sql.append(" and bljh.MOMCOMPDRAWNAME like '%"+dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME()+"%' ");
//            }
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO())){
//                sql.append(" and bljh.MOMCOMPDRAWNO like '%"+dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO()+"%' ");
//            }
//        }
//        if(typeBS == null){
//            //不处理
//        }else{
//            if(typeBS == 1){
//                //1：查询未分配给下料软件的任务和手动排料的未完成的任务
//                sql.append(" AND bljh.MOMBY8 IS NULL and  nvl( bljh.MomPLQty, 0 ) < bljh.MomBLQty ");
//            }else if(typeBS == 2){
//                //2：查询未分配给下料软件的任务和未手动排料的未任务
//                sql.append(" AND bljh.MOMBY8 IS NULL and  nvl( bljh.MomPLQty, 0 ) = 0 ");
//            }
//        }
//        return sql;
//    }
//
//    public static StringBuilder saveZbSql() {
//        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLZB (  " +
//                "  ID,  " +
//                "  BLJHID,  " +
//                "  MOMJOBNUMBER,  " +
//                "  MOMPROJECTNAME,  " +
//                "  MOMCOMPDRAWNAME,  " +
//                "  MOMCOMPDRAWNO,  " +
//                "  MOMMATERIAL,  " +
//                "  MOMSPECIFICATION,  " +
//                "  MOMWEIGHT,  " +
//                "  MOMBLQTY,  " +
//                "  MOMPLQTY,  " +
//                "  PLFS,  " +
//                "  PLBL,  " +
//                "  MOMCREATEEDIT_CREATEDBY,  " +
//                "  MOMCREATEEDIT_CREATEDON,  " +
//                "  MOMDATASTATE,  " +
//                "  WJMC1,  " +
//                "  WJID1,  " +
//                "  WJMC2,  " +
//                "  WJID2,  " +
//                "  YCLXX,  " +
//                "  YCLBH,  " +
//                "  YCLSL,momby1,momby6   " +
//                ")  " +
//                "VALUES  " +
//                "  ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) ");
//        return sql;
//    }
//
//    public static StringBuilder savemxbSql() {
//        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLMXB (    " +
//                "    ID,    " +
//                "    BLJHID,    " +
//                "    MOMJOBNUMBER,    " +
//                "    MOMPROJECTNAME,    " +
//                "    MOMCOMPDRAWNAME,    " +
//                "    MOMCOMPDRAWNO,    " +
//                "    MOMMATERIAL,    " +
//                "    MOMSPECIFICATION,    " +
//                "    MOMWEIGHT,    " +
//                "    MOMBLQTY,    " +
//                "    MOMPLQTY,    " +
//                "    PLFS,    " +
//                "    PLBL,    " +
//                "    MOMCREATEEDIT_CREATEDBY,    " +
//                "    MOMCREATEEDIT_CREATEDON,    " +
//                "    MOMDATASTATE,    " +
//                "    WJMC1,    " +
//                "    WJID1,    " +
//                "    WJMC2,    " +
//                "    WJID2,    " +
//                "    YCLXX,    " +
//                "    YCLBH,    " +
//                "    YCLSL,    " +
//                "    PLJLZBID,    " +
//                "    BCSJPLQTY,PLXH,MOMBY5,MOMBY6     " +
//                " )    " +
//                " VALUES    " +
//                "    ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
//        return sql;
//    }
//
//    public static StringBuilder findPlJlMxSql(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
//        StringBuilder sql = new StringBuilder(" SELECT  " +
//                "   ID,  " +
//                "   BLJHID,  " +
//                "   MOMJOBNUMBER,  " +
//                "   MOMPROJECTNAME,  " +
//                "   MOMCOMPDRAWNAME,  " +
//                "   MOMCOMPDRAWNO,  " +
//                "   MOMMATERIAL,  " +
//                "   MOMSPECIFICATION,  " +
//                "   MOMWEIGHT,  " +
//                "   MOMBLQTY,  " +
//                "   MOMPLQTY,  " +
//                "   PLFS,  " +
//                "   PLBL,  " +
//                "   MOMCREATEEDIT_CREATEDBY,  " +
////                "   MOMCREATEEDIT_CREATEDON,  " +
//                "   MOMDATASTATE,  " +
//                "   WJMC1,  " +
//                "   WJID1,  " +
//                "   WJMC2,  " +
//                "   WJID2,  " +
//                "   YCLXX,  " +
//                "   YCLBH,  " +
//                "   YCLSL,  " +
//                "   PLJLZBID,  " +
//                "   BCSJPLQTY,PLXH,MOMBY5   " +
//                " FROM  " +
//                "   DGMOMPTDGMOMGLFGMPLJLMXB   " +
//                " WHERE  " +
//                "   MOMDATASTATE = '0'   " +
//                "   AND TO_NUMBER( NVL(BCSJPLQTY,'0'), 9999 ) < TO_NUMBER( NVL(MOMPLQTY,'0'), 9999 ) ");
//        sql.append(" and momby6 = '人工手动排料' ");
//        sql.append(" order by PLJLZBID,PLXH ");
//        return sql;
//    }
//
//
//    public static StringBuilder updatePlJlMxSql(String bcsjplqty, String id) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLMXB " +
//                " set BCSJPLQTY = TO_CHAR(TO_NUMBER( NVL(BCSJPLQTY,0), 9999 ) + "+Integer.parseInt(bcsjplqty)+") " +
//                " where id = '"+id+"'   ");
//        return sql;
//    }
//
//    public static StringBuilder updateBljhSql(String yclsl, String id) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLJJSCZXBLB106 " +
//                " set MOMPLQTY = NVL(MOMPLQTY,0)+"+Integer.parseInt(yclsl)+"  " +
//                " where id = '"+id+"'   ");
//        return sql;
//    }
//
//    public static StringBuilder updateBljhSql2(String yclsl, String id) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLLJJSCZXBLB106 " +
//                " set MOMPLQTY = NVL(MOMPLQTY,0)-"+Integer.parseInt(yclsl)+"  " +
//                " where id = '"+id+"'   ");
//        return sql;
//    }
//
//    public static StringBuilder queryPlPlanList(Dgmomptdgmomglfgmpljlb dgmomptdgmomglfgmpljlb) {
//        StringBuilder sql = new StringBuilder(" SELECT     " +
//                "     ID,     " +
//                "     MOMMATERIAL,     " +
//                "     MOMSPECIFICATION,     " +
//                "     MOMCREATEEDIT_CREATEDBY,     " +
//                "     to_char(momcreateedit_createdon,'yyyy-mm-dd hh24:mi:ss')  MOMCREATEEDIT_TIME,     " +
//                "     MOMDATASTATE,     " +
//                "     WJMC1,     " +
//                "     WJID1,     " +
//                "     WJMC2,     " +
//                "     WJID2,     " +
//                "     YCLXX,     " +
//                "     YCLBH,     " +
//                "     YCLSL,XFSJ,MOMBY1,MOMBY6      " +
//                "FROM     " +
//                "     DGMOMPTDGMOMGLFGMPLJLB      " +
//                "WHERE     " +
//                "     MOMDATASTATE = '0' ");
//        if(dgmomptdgmomglfgmpljlb != null){
//            //材质
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMMATERIAL())){
//                sql.append(" and  MOMMATERIAL = '"+dgmomptdgmomglfgmpljlb.getMOMMATERIAL()+"'  ");
//            }
//            //规格
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMSPECIFICATION())){
//                sql.append(" and  MOMSPECIFICATION = '"+dgmomptdgmomglfgmpljlb.getMOMSPECIFICATION()+"'  ");
//            }
//            //创建人，排料人 momcreateeditcreatedby
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDBY())){
//                sql.append(" and  MOMCREATEEDIT_CREATEDBY = '"+dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDBY()+"'  ");
//            }
//            //创建时间，排料时间  momcreateeditcreatedon
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDON())){
//                sql.append(" and  to_char(momcreateedit_createdon,'yyyy-mm-dd') = '"+dgmomptdgmomglfgmpljlb.getMOMCREATEEDITCREATEDON()+"'  ");
//            }
//            //下发人
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getMOMBY1())){
//                sql.append(" and  momby1 = '"+dgmomptdgmomglfgmpljlb.getMOMBY1()+"'  ");
//            }
//            //下发时间
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getXFSJ())){
//                sql.append(" and  XFSJ like '"+dgmomptdgmomglfgmpljlb.getXFSJ()+"%'  ");
//            }
//            //原材料信息
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getYCLXX())){
//                sql.append(" and  YCLXX like '%"+dgmomptdgmomglfgmpljlb.getYCLXX()+"%'  ");
//            }
//            //下发状态；xfzt:'',  0未下发 1已下发
//            if(StringUtils.isNotEmpty(dgmomptdgmomglfgmpljlb.getXFZT())){
//                if(dgmomptdgmomglfgmpljlb.getXFZT().equals("0")){
//                    sql.append(" and XFSJ is null ");
//                }
//                if(dgmomptdgmomglfgmpljlb.getXFZT().equals("1")){
//                    sql.append(" and XFSJ is not null ");
//                }
//            }
//        }
//        sql.append(" order by momcreateedit_createdon desc ");
//        return sql;
//
//
//    }
//
//
//    public static StringBuilder saveplbSql() {
//         StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLB " +
//                 " ( ID, MOMMATERIAL, MOMSPECIFICATION, MOMCREATEEDIT_CREATEDBY, " +
//                 "   MOMCREATEEDIT_CREATEDON, MOMDATASTATE, WJMC1, WJID1, WJMC2, WJID2, YCLXX, YCLBH, YCLSL,MOMBY6 )     " +
//                 " VALUES " +
//                 " ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?)  ");
//         return sql;
//    }
//
//    public static StringBuilder queryPlCzMxList(String id) {
//         StringBuilder sql = new StringBuilder(" SELECT     " +
//                 "     ID,     " +
//                 "     BLJHID,     " +
//                 "     MOMJOBNUMBER,     " +
//                 "     MOMPROJECTNAME,     " +
//                 "     MOMCOMPDRAWNAME,     " +
//                 "     MOMCOMPDRAWNO,     " +
//                 "     MOMMATERIAL,     " +
//                 "     MOMSPECIFICATION,     " +
//                 "     MOMWEIGHT,     " +
//                 "     MOMBLQTY,     " +
//                 "     MOMPLQTY,     " +
//                 "     PLFS,     " +
//                 "     PLBL,     " +
//                 "     MOMCREATEEDIT_CREATEDBY,     " +
//                 "     WJMC1,     " +
//                 "     WJID1,     " +
//                 "     WJMC2,     " +
//                 "     WJID2,     " +
//                 "     YCLXX,     " +
//                 "     YCLBH,     " +
//                 "     YCLSL,momby3      " +
//                 "FROM     " +
//                 "     DGMOMPTDGMOMGLFGMPLJLZB      " +
//                 "WHERE     " +
//                 "     MOMDATASTATE = '0'      " +
//                 "     AND momby1 = '"+id+"'  ");
//         return sql;
//    }
//
//
//    public static StringBuilder updateMxSql(String ids) {
//        StringBuilder sql = new StringBuilder(" update   " +
//                "   DGMOMPTDGMOMGLFGMPLJLMXB set  momdatastate = '1'  " +
//                " where pljlzbid in  " +
//                "       (select id  " +
//                "          from DGMOMPTDGMOMGLFGMPLJLZB t  " +
//                "         where t.momby1 in ("+ids+") ) ");
//        return sql;
//    }
//
//
//    public static StringBuilder updateZbSql(String ids) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLZB   " +
//                "   set momdatastate = '1'   " +
//                " where momby1 in ("+ids+") ");
//        return sql;
//    }
//
//    public static StringBuilder updateRZSql(String ids) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLB   " +
//                "   set momdatastate = '1'   " +
//                " where id in ("+ids+") ");
//        return sql;
//    }
//
//    public static StringBuilder findBlPlInfoSql(String ids) {
//
//
//
//        StringBuilder sql = new StringBuilder(" select t.bljhid, TO_CHAR(sum(TO_NUMBER( NVL(MOMPLQTY,0),9999))) as yclsl    " +
//                "  from DGMOMPTDGMOMGLFGMPLJLZB t    " +
//                " where t.momby1 in ("+ids+")    " +
//                "   and t.momdatastate = '0'    " +
//                " group by t.bljhid ");
//        return sql;
//    }
//
//
//    public static StringBuilder updatePlJlMxSql2(String pljlzbids) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLMXB set momby3 = '1' where " +
//                " pljlzbid in ("+pljlzbids+") and momplqty = bcsjplqty  ");
//        return sql;
//    }
//
//    public static StringBuilder findNotWCPlJlMxSql(String s) {
//        StringBuilder sql = new StringBuilder(" select id from DGMOMPTDGMOMGLFGMPLJLMXB mx " +
//                " where mx.momdatastate = '0' and momby3 is null and pljlzbid = '"+s+"'");
//        return sql;
//    }
//
//
//    public static StringBuilder updatePlJlZbSql2(String s) {
//        StringBuilder sql = new StringBuilder(" update DGMOMPTDGMOMGLFGMPLJLZB set momby3 = '1' where " +
//                "  id = '"+s+"' ");
//        return sql;
//    }
//
//    /**
//     * 保存父表（排料记录表）- 新接口
//     */
//    public static StringBuilder savePlJlbSqlNew() {
//        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLB " +
//                " ( ID, MOMMATERIAL, MOMSPECIFICATION, MOMCREATEEDIT_CREATEDBY, " +
//                "   MOMCREATEEDIT_CREATEDON, MOMDATASTATE, WJMC1, WJID1, WJMC2, WJID2, " +
//                "   YCLXX, YCLBH, YCLSL, MOMBY6 ) " +
//                " VALUES " +
//                " ( ?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
//        return sql;
//    }
//
//    /**
//     * 更新父表的momby6字段
//     */
//    public static StringBuilder updatePlbMomby6Sql(String plbId) {
//        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLFGMPLJLB " +
//                " SET MOMBY6 = '下料软件排料' " +
//                " WHERE ID = '" + plbId + "' ");
//        return sql;
//    }
//
//    /**
//     * 检查排料模式是否存在（根据bljhid、plfs、plbl查询）
//     */
//    public static StringBuilder checkPlModeExistSql(String bljhid, String plfs, String plbl) {
//        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLFGMPLJLZB " +
//                " WHERE MOMDATASTATE = '0' " +
//                " AND BLJHID = '" + bljhid + "' " +
//                " AND PLFS = '" + plfs + "' ");
//
//        // 如果plbl不为空，添加plbl条件
//        if (plbl != null && !plbl.trim().isEmpty()) {
//            sql.append(" AND PLBL = '").append(plbl).append("' ");
//        }
//
//        return sql;
//    }
//
//    /**
//     * 保存子表（排料记录主表）- 新接口
//     */
//    public static StringBuilder saveZbSqlNew() {
//        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLZB ( " +
//                "  ID, BLJHID, MOMJOBNUMBER, MOMPROJECTNAME, MOMCOMPDRAWNAME, MOMCOMPDRAWNO, " +
//                "  MOMMATERIAL, MOMSPECIFICATION, MOMWEIGHT, MOMBLQTY, MOMPLQTY, " +
//                "  PLFS, PLBL, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMDATASTATE, " +
//                "  WJMC1, WJID1, WJMC2, WJID2, YCLXX, YCLBH, YCLSL, MOMBY1, MOMBY6 " +
//                " ) VALUES " +
//                " ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
//        return sql;
//    }
//
//    /**
//     * 保存孙表（排料记录明细表）- 新接口
//     */
//    public static StringBuilder saveMxbSqlNew() {
//        StringBuilder sql = new StringBuilder(" INSERT INTO DGMOMPTDGMOMGLFGMPLJLMXB ( " +
//                "  ID, BLJHID, MOMJOBNUMBER, MOMPROJECTNAME, MOMCOMPDRAWNAME, MOMCOMPDRAWNO, " +
//                "  MOMMATERIAL, MOMSPECIFICATION, MOMWEIGHT, MOMBLQTY, MOMPLQTY, " +
//                "  PLFS, PLBL, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMDATASTATE, " +
//                "  WJMC1, WJID1, WJMC2, WJID2, YCLXX, YCLBH, YCLSL, " +
//                "  PLJLZBID, BCSJPLQTY, PLXH, MOMBY5, MOMBY6 " +
//                " ) VALUES " +
//                " ( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
//        return sql;
//    }
//
//    /**
//     * 根据父表ID查询所有子表ID
//     */
//    public static StringBuilder findZbIdsByPlbId(String plbId) {
//        StringBuilder sql = new StringBuilder(" SELECT ID FROM DGMOMPTDGMOMGLFGMPLJLZB " +
//                " WHERE MOMDATASTATE = '0' AND MOMBY1 = '"+plbId+"' ");
//        return sql;
//    }
//
//    /**
//     * 根据BLJHID、PLFS、PLBL查询该模式的任务量（MOMPLQTY）
//     */
//    public static StringBuilder findPlModeMomplqtySql(String bljhid, String plfs, String plbl,String plxh) {
//        StringBuilder sql = new StringBuilder(" SELECT MOMPLQTY FROM DGMOMPTDGMOMGLFGMPLJLMXB " +
//                " WHERE MOMDATASTATE = '0' " +
//                " AND BLJHID = '" + bljhid + "' " +
//                " AND PLFS = '" + plfs + "' ");
//
//        // 如果plbl不为空，添加plbl条件
//        if (plbl != null && !plbl.trim().isEmpty()) {
//            sql.append(" AND PLBL = '").append(plbl).append("' ");
//        }
//        sql.append(" AND PLXH = '"+plxh+"' ");
//        sql.append(" AND ROWNUM = 1 "); // 取第一条记录
//        return sql;
//    }
//
//    /**
//     * 根据BLJHID、PLFS、PLBL查询该模式已保存的BCSJPLQTY总和
//     */
//    public static StringBuilder sumBcsjplqtyByPlModeSql(String bljhid, String plfs, String plbl,String plxh) {
//        StringBuilder sql = new StringBuilder(" SELECT NVL(SUM(TO_NUMBER(NVL(BCSJPLQTY, '0'))), 0) AS TOTAL " +
//                " FROM DGMOMPTDGMOMGLFGMPLJLMXB " +
//                " WHERE MOMDATASTATE = '0' " +
//                " AND BLJHID = '" + bljhid + "' " +
//                " AND PLFS = '" + plfs + "' ");
//
//        // 如果plbl不为空，添加plbl条件
//        if (plbl != null && !plbl.trim().isEmpty()) {
//            sql.append(" AND PLBL = '").append(plbl).append("' ");
//        }
//        sql.append(" AND PLXH = '"+plxh+"' ");
//        return sql;
//    }
//
//    /**
//     * 查询未同步到XS中间表的备料计划数据
//     * MOMBY8字段为空或不为'1'的数据视为未同步
//     */
//    public static StringBuilder queryUnsyncedBlPlanList(Dgmomptdgmomglljjsczxblb106 dgmomptdgmomglljjsczxblb106) {
//        StringBuilder sql = new StringBuilder(" SELECT bljh.ID,  " +
//                "   bljh.MOMJOBNUMBER,  " +
//                "   bljh.MOMPROJECTNAME,  " +
//                "   bljh.MOMCOMPDRAWNAME,  " +
//                "   bljh.MOMCOMPDRAWNO,  " +
//                "   bljh.MOMMATERIAL,  " +
//                "   bljh.MOMSPECIFICATION,  " +
//                "   bljh.MOMWEIGHT,  " +
//                "   bljh.MOMBLQTY,  " +
//                "   bljh.MOMPLQTY " +
////                "   bljh.MOMCREATEEDIT_CREATEDON,  " +
////                "   bljh.MOMCREATEEDIT_CREATEDBY  " +
//                " FROM  " +
//                "   DGMOMPTDGMOMGLLJJSCZXBLB106 bljh   " +
//                " WHERE  " +
//                "   bljh.MOMDATASTATE = '0'   " +
//                "   AND bljh.MOMBLTYPE = '0'   " +
//                "   AND bljh.MOMBY8 IS NULL "); // MOMBY8不为'1'表示未同步
//        if(dgmomptdgmomglljjsczxblb106 != null){
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getID())){
//                sql.append(" and bljh.ID in ("+StringUtils.conversionDataForIn(dgmomptdgmomglljjsczxblb106.getID())+") ");
//            }
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER())){
//                sql.append(" and bljh.MOMJOBNUMBER like '%"+dgmomptdgmomglljjsczxblb106.getMOMJOBNUMBER()+"%' ");
//            }
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME())){
//                sql.append(" and bljh.MOMCOMPDRAWNAME like '%"+dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNAME()+"%' ");
//            }
//            if(StringUtils.isNotEmpty(dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO())){
//                sql.append(" and bljh.MOMCOMPDRAWNO like '%"+dgmomptdgmomglljjsczxblb106.getMOMCOMPDRAWNO()+"%' ");
//            }
//        }
//        return sql;
//    }
//
//    /**
//     * 更新备料计划的MOMBY8字段为'1'，标识已同步
//     */
//    public static StringBuilder updateBljhSyncFlagSql(String id) {
//        StringBuilder sql = new StringBuilder(" UPDATE DGMOMPTDGMOMGLLJJSCZXBLB106 " +
//                " SET MOMBY8 = '1' " +
//                " WHERE ID = '" + id + "' ");
//        return sql;
//    }
//
//    /**
//     * 插入WorkOrder中间表的SQL
//     */
//    public static StringBuilder insertWorkOrderSql() {
//        StringBuilder sql = new StringBuilder(" INSERT INTO WorkOrder ( " +
//                "  ID, WoNo, ProjectName, PartCode, PartName, Material, " +
//                "  Thickness, Netweight, QtyOrdered, QtyNeed, QtyNested, " +
//                "  PartData1, PartData2, PartData3, PartData4, PartData5, " +
//                "  PartData6, PartData7, PartData8, PartData9, PartData10, " +
//                "  CreatDate, Creator " +
//                " ) VALUES ( " +
//                "  ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,? ) ");
//        return sql;
//    }
//}


