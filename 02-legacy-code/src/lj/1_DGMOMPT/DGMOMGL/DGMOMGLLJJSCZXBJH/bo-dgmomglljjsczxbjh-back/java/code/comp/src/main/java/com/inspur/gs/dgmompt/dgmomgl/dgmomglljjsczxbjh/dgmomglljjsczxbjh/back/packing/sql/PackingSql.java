package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.sql;




import cn.hutool.core.collection.CollectionUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.entity.Packing;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.entity.PackingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */
@Slf4j
public class PackingSql {
    public static String selectPackingNo() {
        StringBuilder sql = new StringBuilder(
                " SELECT " +
                        " count(*)  " +
                        " FROM " +
                        " DGMOMPTDGMOMGLLJJSCZXBHJLB  " +
                        " WHERE " +
                        " MomPackageNo=? " +
                        " and id!=? " +
                        " and momdatastate='0' "
//                        " And Workshopld in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")"
        );
        return sql.toString();
    }
    public static final String updateReporterSql="update DGMOMPTDGMOMGLLJJSCZXBHJLB set MOMPACKER=? where id=?";
    public static String updateBHJLBData() {
        StringBuilder sql = new StringBuilder(
                "update DGMOMPTDGMOMGLLJJSCZXBHJLB set MomPackageNo=?," +
                        " MOMPACKAGETIME=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')," +
                        " MOMPACKER=?," +
                        " MOMCREATEEDIT_CREATEDBY=?," +
                        " MOMCREATEEDIT_CREATEDON=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')," +
                        " VERSION=TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')," +
                        " momdatastate='0'," +
                        " workshopld=?," +
                        " MOMISHYDRAULIC=?," +
                        " MOMTYPE=? " +
                        " where id=?"
        );
        return sql.toString();
    }

    public static String updateDispatchData() {
        StringBuilder sql = new StringBuilder(
                "update DGMOMPTDISPATCHORDER set " +
                        "FINISHEDNUM=nvl(FINISHEDNUM,0)+?,PRODUCTIONSTATUS=? " +
                        " where id=? and" +
                        " FINISHEDNUM<qty"
        );
        return sql.toString();
    }

    public static String updateDispatchDetailData() {
        StringBuilder sql = new StringBuilder(
                "update DGMOMPTDISPATCHORDERDETAIL set " +
                        "REPORTQTY=nvl(REPORTQTY,0)+? " +
                        " where DISPATCHORDERID=?"
        );
        return sql.toString();
    }

    public static String updateBHJLBMXData() {
        StringBuilder sql = new StringBuilder("insert into DGMOMPTDGMOMGLLJJBHMXB(id,MOMDISPATCHORDERID,MOMQTY,MOMXBKID,PARENTID,Workshopld) values(?,?,?,?,?,?)");
        return sql.toString();
    }

    public static String queryPackingNo() {
        StringBuilder sql = new StringBuilder("SELECT " +
                " *  " +
                "FROM " +
                " ( " +
                " SELECT " +
                " REPLACE(REPLACE(MomPackageNo,#{type}, ''), #{nowTime}, '') MomPackageNo  " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJSCZXBHJLB  " +
                " WHERE " +
                " instr( MomPackageNo,  #{nowTime} ) > 0  " +
                " AND momdatastate = '0'  " +
                " AND MOMTYPE=#{momType} " +
//                " And Workshopld in ("+LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId()+")" +
                " ORDER BY " +
                " REPLACE(REPLACE(MomPackageNo,#{type}, ''),  #{nowTime}, '') DESC  " +
                " )  " +
                "WHERE " +
                " ROWNUM =1");
        return sql.toString();
    }

    public static String queryDispatchData() {
        StringBuilder sql = new StringBuilder(
                " SELECT " +
                        " il.id," +
                        " nvl(er.FINISHEDNUM,0) compqty," +
                        " er.QTY," +
                        " er.BASETOTALMANHOUR " +
                        " FROM " +
                        " DGMOMPTDISPATCHORDER er  " +
                        "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL il  ON il.DISPATCHORDERID=er.id " +
                        " WHERE " +
                        " er.id=? "
        );
        return sql.toString();
    }

    public static String insertPackingNo() {
        StringBuilder sql = new StringBuilder(" insert into DGMOMPTDGMOMGLLJJSCZXBHJLB(id,MomPackageNo," +
                "MOMCREATEEDIT_CREATEDBY," +
                "MOMCREATEEDIT_CREATEDON," +
                "momdatastate)  " +
                " values(?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),'1')"
        );
        return sql.toString();
    }

    public static String getXBKDataSql(Packing packing) {
        StringBuilder sql = new StringBuilder(
                " FROM" +
                        " DGMOMPTDGMOMGLLJEJKGLXBK XBK " +
                        "   LEFT JOIN DGMOMPTCOMPONENTBATCHORDER BAT  ON XBK.MOMBATCHPRODUCTIONORDERID = BAT.ID" +
                        "   LEFT JOIN DGMOMPTDGMOMGLSYMZZPPZ PZ ON PZ.MOMFACTORYID = BAT.MOMWORKSHOPLD" +
                        "   LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS ES ON ES.ID=PZ.MOMSTANDARDPROCESSID" +
                        "   LEFT JOIN DGMOMPTDISPATCHORDER ER ON ER.BATCHCOMPONENTORDERID=BAT.ID " +
                        " WHERE" +
                        "  BAT.HASDELETED = '0'" +
                        "  AND PZ.MOMPROCESSTYPE = '" + packing.getMOMTYPE() + "'" +
                        "  AND XBK.MOMNUMBER > 0" +
                        "  and ER.PRODUCTIONSTATUS=0 " +
                        "  AND XBK.MOMMATERIALFORM IN ( SELECT DISTINCT ( MOMZZPFORM ) FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMDATASTATE = 0 AND MOMPROCESSTYPE = '" + packing.getMOMTYPE() + "' " +
                        "  AND MOMFACTORYID in ( " + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")" +
                        ")" +
                        "  AND PZ.MOMDATASTATE='0'" +
                        "  AND ER.PROCESSNO=ES.MOMPROCESSCODE");
        if (StringUtils.isNotEmpty(packing.getMOMJOBNUMBER())) {
            sql.append(" AND xbk.MOMJOBNUMBER LIKE '%" + packing.getMOMJOBNUMBER() + "%'");
        }
        if (StringUtils.isNotEmpty(packing.getMOMPARTNO())) {
            sql.append(" AND xbk.MOMCOMPONENTDRAWINGNO LIKE '%" + packing.getMOMPARTNO() + "%'");
        }
        if (StringUtils.isNotEmpty(packing.getBATNO())) {
            sql.append(" AND bat.BATCHNO LIKE'%" + packing.getBATNO() + "%'");
        }
        if (StringUtils.isNotEmpty(packing.getMOMCOMPNO())) {
            sql.append(" AND er.COMPONENTDRAWINGNUMBER LIKE'%" + packing.getMOMCOMPNO() + "%'");
        }
        if(CollectionUtil.isNotEmpty(packing.getPackingDetails())){
            sql.append(" AND xbk.id in (" + StringUtils.conversionDataForIn(packing.getPackingDetails().stream().filter(t -> StringUtils.isNotEmpty(t.getMomxbkid())).map(PackingDetail::getMomxbkid).distinct()
                    .collect(Collectors.joining(","))) + ")");
            sql.append(" AND er.id in("+ StringUtils.conversionDataForIn(packing.getPackingDetails().stream().filter(t -> StringUtils.isNotEmpty(t.getMomdispatchorderid())).map(PackingDetail::getMomdispatchorderid).distinct()
                    .collect(Collectors.joining(",")))+")");
        }

//            sql.append(" GROUP BY" +
//                    " XBK.MOMJOBNUMBER," +
//                    " XBK.MOMCOMPONENTDRAWINGNO," +
//                    " er.PROCESSNO");
        sql.insert(0, "SELECT DISTINCT " +
                " XBK.ID XID," +
                " ER.ID did," +
                " XBK.MOMJOBNUMBER MOMJOBNUMBER," +
                " XBK.MOMCOMPONENTDRAWINGNO MOMPARTNO," +
                " XBK.MOMPARTDRAWINGNUMBER MOMCOMPNO, " +
                " XBK.MOMBATCHNO BATNO," +
                " xbk.MOMMATERIALQUALITY MOMMATERIALQUALITY," +
                " xbk.MOMSPECIFICATIONS MOMSPECIFICATIONS," +
                " xbk.MOMNUMBER MOMNUMBER," +
                " BAT.MOMWORKSHOPLD," +
                " ER.PROCESSNO," +
                " ROW_NUMBER ( ) OVER ( PARTITION BY XBK.MOMBATCHNO ORDER BY XBK.MOMBATCHNO ) AS RNUM ");

        sql.insert(0, "SELECT DISTINCT " +
                " XID," +
                " DID," +
                " MOMJOBNUMBER," +
                " MOMPARTNO," +
                " MOMCOMPNO, " +
                " BATNO," +
                " MOMMATERIALQUALITY," +
                " MOMSPECIFICATIONS," +
                " MOMNUMBER," +
                " MOMWORKSHOPLD," +
                " PROCESSNO " +
                " FROM (");
        sql.append(" ) WHERE RNUM=1 order by to_number(regexp_replace(BATNO,'#','')) ");
//            sql.insert(0,"select * from ( ");

        log.info("======>sql:" + sql);
        return sql.toString();
    }

    /**
     * 条件筛选
     *
     * @param t
     * @param
     * @param <T>
     * @return
     */
    public static <T> String conditionalQuerySqlNew(T t) {
        StringBuilder sqlBuilder = new StringBuilder(" SELECT " +
                " lb.id," +
                " lb.MOMPACKAGENO, " +
                " to_char(lb.MOMPACKAGETIME,'YYYY-MM-DD') MOMPACKAGETIME, " +
                " LISTAGG (NAME_CHS , ',' ) WITHIN GROUP ( ORDER BY lb.MOMPACKAGENO, lb.MOMPACKAGETIME ) MOMPACKER " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJSCZXBHJLB lb " +
                " LEFT JOIN GSPUSER guser on instr(lb.MOMPACKER, guser.id)>0 " +
                "WHERE " +
                " MOMDATASTATE = '0'  "
        );
        try {
            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                //包号
                if (field.getName().equals("MOMPACKAGENO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and  lb.MOMPACKAGENO " + " like '%" + field.get(t) + "%' ");
                //报工时间
                if (field.getName().equals("MOMPACKAGETIME") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and to_char(lb.MOMPACKAGETIME,'YYYY-MM-DD') " + " = '" + field.get(t) + "' ");
                if (field.getName().equals("MOMTYPE") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                    sqlBuilder.append(" and lb.MOMTYPE='" + field.get(t) + "'");
                }
            }
            sqlBuilder.append(" and lb.Workshopld in (" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
            sqlBuilder.append(" GROUP BY " +
                    " lb.id," +
                    " lb.MOMPACKAGENO, " +
                    " lb.MOMPACKAGETIME");
            for (Field field : fields) {
                field.setAccessible(true);
                //报工人
                if (field.getName().equals("MOMPACKER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString())) {
                    sqlBuilder.insert(0, " select * from (");
                    sqlBuilder.append(") where instr(MOMPACKER,'" + field.get(t) + "')>0 ");
                }
            }
            sqlBuilder.append(" order by TO_TIMESTAMP(MOMPACKAGETIME,'YYYY-MM-DD') desc");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }

    /**
     * 下拉
     *
     * @param t
     * @param <T>
     * @return
     */
    public static <T> String pullDown(T t, String status, String type) {
        StringBuilder sqlBuilder = new StringBuilder(
                "from DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
                        "         left join DGMOMPTDGMOMGLSYMZZPPZ pz on pz.MOMDATASTATE = '0' and pz.MOMFACTORYID = xbk.WORKSHOPLD  " +
                        "where xbk.MOMMATERIALFORM IN  " +
                        "      (SELECT DISTINCT (MOMZZPFORM) FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMDATASTATE = 0 AND MOMPROCESSTYPE = " + type + ")  " +
                        "  AND xbk.WORKSHOPLD in  ( " + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        try {
            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                //工号
                if (field.getName().equals("MOMJOBNUMBER") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and  xbk.MOMJOBNUMBER " + " = '" + field.get(t) + "' ");
                //部件图号
                if (field.getName().equals("MOMPARTNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and xbk.MOMCOMPONENTDRAWINGNO " + " = '" + field.get(t) + "' ");
                //零件图号
                if (field.getName().equals("MOMCOMPNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and xbk.MOMPARTDRAWINGNUMBER " + " = '" + field.get(t) + "' ");
                //批次号
                if (field.getName().equals("BATNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and xbk.MomBatchNo " + " = '" + field.get(t) + "' ");
            }
            if ("0".equals(status)) {
                sqlBuilder.insert(0, "select distinct xbk.MOMJOBNUMBER MOMJOBNUMBER ");
            } else if ("1".equals(status)) {
                sqlBuilder.insert(0, "select distinct xbk.MOMCOMPONENTDRAWINGNO MOMPARTNO ");
            } else if ("2".equals(status)) {
                sqlBuilder.insert(0, "select distinct xbk.MOMPARTDRAWINGNUMBER MOMCOMPNO ");
            } else if ("3".equals(status)) {
                sqlBuilder.insert(0, "select distinct xbk.MomBatchNo BATNO ");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }

    public static boolean isAcronym(String word) {
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }

    public static final String selectXBKDataSql = "select id,MOMCOMPONENTDRAWINGNO,MOMBATCHPRODUCTIONORDERID,MOMJOBNUMBER,MOMPARTDRAWINGNUMBER,MOMLENGTH,MOMMATERIALQUALITY,MOMSPECIFICATIONS,workshopld from DGMOMPTDGMOMGLLJEJKGLXBK where id=? and MomNumber=?";
    public static final String insertXBKSql = "INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            " ID, " +
            " MOMCOMPONENTDRAWINGNO, " +
            " MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            " MOMJOBNUMBER," +
            " MOMNUMBER," +
            " MOMPARTDRAWINGNUMBER," +
            " MOMRELATEDPROCESSES," +
            " MOMBATCHNO," +
            " MOMMATERIALTYPE," +
            " MOMLENGTH," +
            "MOMMATERIALFORM," +
            "MOMBATCHPRODUCTIONORDERID," +
            " VERSION," +
            "MOMMATERIALQUALITY," +
            "MOMSPECIFICATIONS," +
            "workshopld)" +
            " values(?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";
    public static final String updateXBKSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set momnumber=momnumber-? where id=? ";
    public static final String updateBGMainSql = "insert into  DGMOMPTDGMOMGLSCZXBZBG(" +
            "id," +
            "MOMDISPATCHORDER," +
            "MOMDISPATCHORDERDETAIL," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMENDTIME" +
            ")  values (?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF')) ";
    public static final String updateBGDetailSql = "insert into DGMOMPTDGMOMHQYBZBGDMX(id," +
            "PARENTID," +
            "MOMCOMPLETEDQUANTNO," +
            "MOMCREATEEDIT_CREATEDBY," +
            "MOMCREATEEDIT_CREATEDON," +
            "MOMDATASTATE," +
            "MOMEMPLOYEEID," +
            "REPORTEDWORKHOURS) " +
            "values (?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?)";

    public static final String updateZJSql = "UPDATE DGMOMPTWELDQCTASK  " +
            "SET declaranter = #{userName}, " +
            "declaranterId = #{userId}, " +
            "declarantTime = SYSDATE, " +
            "dispatchWorker = #{userName}, " +
            "dispatchWorkerId = #{userId}, " +
            "dispatchTime = SYSDATE, " +
            "TASKSTATUS = '2'," +
            "assemblyBatchNo=#{batNo}," +
            "PACKAGENOID=#{packageNoId}," +
            "packageNo=#{packageNo}  " +
            "WHERE " +
            " DISPATCHORDERID = #{dispathId}  " +
            " AND QCTASKTYPE IN ( 2, 3, 4, 6 )" +
            " and TASKSTATUS IN ('2','11') ";

    public static final String queryZJIdSql = "select id from  DGMOMPTWELDQCTASK where packageNo=? ";
    public static final String queryDetailSql = "select id,MOMDISPATCHORDERID,MOMXBKID from DGMOMPTDGMOMGLLJJBHMXB where " +
            "  parentid in (select id from DGMOMPTDGMOMGLLJJSCZXBHJLB where MOMPACKAGENO=? and momdatastate='0')";
}
