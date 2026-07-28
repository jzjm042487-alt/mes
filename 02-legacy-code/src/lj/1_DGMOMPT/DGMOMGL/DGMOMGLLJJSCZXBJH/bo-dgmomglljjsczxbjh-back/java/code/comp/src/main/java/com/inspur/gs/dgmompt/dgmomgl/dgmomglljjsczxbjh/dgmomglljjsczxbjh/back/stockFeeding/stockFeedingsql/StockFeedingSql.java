package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.stockFeedingsql;




import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.stockFeeding.entity.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;

import java.lang.reflect.Field;

/**
 * @author LJ
 * @date 2024/1/29$
 * @see
 */
public class StockFeedingSql {
    public static <T> String conditionalQuerySqlNew(String sql, T t,Integer status) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field:fields) {
                field.setAccessible(true);
                if(isAcronym(field.getName())&&field.get(t)!=null&& StringUtils.isNotEmpty(field.get(t).toString())) {
                    if(status==0) {
                        if(StringUtils.isNotEmpty((String) field.get(t))&&field.getName().equals("MOMJOBNUMBER"))
                            sqlBuilder.append(" and lb.MOMJOBNUMBER  like '%" + field.get(t) + "%' ");
                        if(StringUtils.isNotEmpty((String) field.get(t))&&field.getName().equals("MOMPARTDRAWNO"))
                            sqlBuilder.append(" and lb.MOMCOMPONENTDRAWINGNO  like '%" + field.get(t) + "%' ");
                    }
                    if(status==1){
                        if(field.getName().equals("MOMLENGTH")||field.getName().equals("MOMSPECIFICATIONS")||field.getName().equals("MOMBUNDLENO")){
                            sqlBuilder.append(" and " + field.getName() + " like '%" + field.get(t) + "%' ");
                        }else if(field.getName().equals("MOMJOBNUMBER")){
                            sqlBuilder.append(" and MOMJOBNUMBER like '%" + ((String)field.get(t)).split(",")[0] + "%' ");
                        }else if(field.getName().equals("MOMMATERIALQUALITY")){
                            sqlBuilder.append(" and MOMMATERIALQUALITY like '%" + field.get(t) + "%' ");
                        }else if(field.getName().equals("MOMPARTDRAWNO")){
                            sqlBuilder.append(" and MomComponentDrawingNo ='" +field.get(t)  + "' ");
                        }
                    }
                }
                if((("status").equals(field.getName()))&&Number.ZERO.getNumber().equals(field.get(t)))
                    sqlBuilder.append(" and (jh.MomFeedingStatus='0' or jh.MomFeedingStatus is null) ");
                else if((("status").equals(field.getName()))&& Number.FIRST.getNumber().equals(field.get(t)))
                    sqlBuilder.append(" and (jh.MomFeedingStatus='1') ");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }
    public static String orderQuerySql(String sql,String... parm){
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {
            sqlBuilder.append(" order by ");
            for (int i=0;i<parm.length;i++) {
                if(i< parm.length-1 &&parm.length>1)
                    sqlBuilder.append(" " +parm[i]+",");
                else
                    sqlBuilder.append(" " +parm[i]+" asc ");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }
    /**
     * 判断字符串大小写
     * @param word
     * @return
     */
    public static boolean isAcronym(String word) {
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }
    private static String getComps(String[] t) {
        String compStr = "";
        for (int i = 0; i < t.length; i++) {
            if (t[i] != null && !"".equals(t[i])) {
                if (i < t.length - 1) {
                    compStr += "'" + t[i] + "',";
                } else if (i == t.length - 1) {
                    compStr += "'" + t[i] + "'";
                }
            }
        }
        return compStr;
    }
    public static final String mainSql=" SELECT DISTINCT " +
            " regexp_replace(LB.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
            " regexp_replace(LB.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMPARTDRAWNO  " +
            " FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB LB " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJJHGLBLJH JH ON JH.MOMDATASTATE = '0' " +
            " LEFT JOIN ( " +
            " SELECT " +
            " count( * ) ct, " +
            " xbk.MOMJOBNUMBER, " +
            " xbk.MOMCOMPONENTDRAWINGNO  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJEJKGLXBK xbk  " +
            " WHERE " +
            " xbk.MOMMATERIALTYPE = '0'  " +
            " GROUP BY " +
            " xbk.MOMJOBNUMBER, " +
            " xbk.MOMCOMPONENTDRAWINGNO  " +
            " ) xbk ON LB.MOMJOBNUMBER LIKE '%' || xbk.MOMJOBNUMBER || '%'  " +
            " AND LB.MOMCOMPONENTDRAWINGNO LIKE '%' || xbk.MOMCOMPONENTDRAWINGNO || '%'  " +
            " WHERE " +
            " LB.MOMDATASTATE = '0'  " +
            " AND LB.ID = JH.MOMDISCHARGEID  " +
            " AND xbk.ct > 0  ";
    public static final String SKJMSql="SELECT " +
            "  MOMLENGTH, " +
            "  MOMMATERIALQUALITY, " +
            "  MOMSPECIFICATIONS, " +
            "  (to_number(nvl(momby20,MOMNUMBER))-nvl(MOMFEEDINGQTY,0)) momqty, " +
            "  MOMBUNDLENO  " +
            "FROM " +
            "  DGMOMPTDGMOMGLLJEJKGLXBK  " +
            "WHERE " +
            "  MOMDATASTATE = '0'  " +
            "  AND MOMBUNDLENO =?";
    public static final String getLengthSql="select DISTINCT" +
            " MOMLength " +
            " from DGMOMPTDGMOMGLLJEJKGLXBK" +
            " where " +
            " MOMDATASTATE = '0' " +
            " and mombundleno is not null " ;
    public static final String getMaterialQualitySql="select DISTINCT" +
            " MOMMATERIALQUALITY " +
            " from DGMOMPTDGMOMGLLJEJKGLXBK" +
            " where " +
            " MOMDATASTATE = '0' " +
            " and mombundleno is not null " ;
    public static final String getSpecificationsSql="select DISTINCT" +
            " to_number(nvl(momby20,MOMNUMBER)) MOMQTY," +
            " MOMSPECIFICATIONS " +
            " from DGMOMPTDGMOMGLLJEJKGLXBK" +
            " where " +
            " MOMDATASTATE = '0' " +
            " and mombundleno is not null " ;
    public static final String getQtySql="select DISTINCT" +
            " id," +
            " to_number(nvl(momby20,momnumber)) MOMQTY," +
            " nvl(MomFeedingQty,0) MOMFEEDINGQTY," +
            " MomBundleNo " +
            " from DGMOMPTDGMOMGLLJEJKGLXBK" +
            " where " +
            " MOMDATASTATE = '0' " +
            " and mombundleno is not null  " +
            " and to_number(nvl(momby20,momnumber))>0 ";
    public static final String updateXBKQtySql="update DGMOMPTDGMOMGLLJEJKGLXBK set momfeedingqty=nvl(momfeedingqty,0)+?,momby20=? where id=?";
    public static final String updateSLJLSql="update DGMOMPTDGMOMGLLJJJHGLSLJL set momby3=?,MOMBY4=? where id=?";
    public static final String insertSLJLSql="INSERT INTO DGMOMPTDGMOMGLLJJJHGLSLJL ( " +
            " ID, " +
            " MOMBUNDLENO, " +
            " MOMCREATEEDIT_CREATEDBY, " +
            " MOMCREATEEDIT_CREATEDON, " +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON, " +
            " MOMDATASTATE, " +
            " MOMJOBNUMBER, " +
            " MOMLENGTH, " +
            " MOMLSABANDON, " +
            " MOMMATERIALQUALIFY, " +
            " MOMPARTNO, " +
            " MOMPRODUCTIONLINE, " +
            " MOMQTY, " +
            " MOMSPECIFICATIONS, " +
            " VERSION, " +
            " WORKSHOPLD, " +
            " MOMLOADERID," +
            " MOMBY10,MOMBY1,MOMBY2 " +
            ") " +
            "VALUES " +
            " ( ?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,? )";
    public static final String getProductionLinesSql="select " +
            "nt.id MOMPRODUCTIONLINE," +
            "nt.MOMLINENAME MOMPRODUCTIONLINENAME" +
            " from DGMOMPTDGYJYLINEMANAGEMENT nt" +
            " left join DGMOMPTGCJMHQYGZZXGL gl on gl.id=nt.MOMWORKCENTERNAME" +
            " where gl.MOMWORKCENTERNAME='备料工作中心' " +
            " and gl.momdatastate='0'" +
            " and nt.momdatastate='0'";
    public static final String getWorkCenterSql="select MOMWORKCENTERNAME WORKCENTER from DGMOMPTDGYJYLINEMANAGEMENT where id=?";
}
