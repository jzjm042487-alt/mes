package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.sql;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


import java.lang.reflect.Field;

/**
 * @author LJ
 * @date 2024/1/18$
 * @see
 */
public class GasCuttingDataSql {
    public static String pageDataSql(String sql, Integer pageSize, Integer currentPage) {
        StringBuilder datasql = new StringBuilder(sql);
        if (pageSize != null && currentPage != null) {
            datasql.insert(0, "SELECT " +
                    " * " +
                    " FROM ( select d.*,ROWNUM r from (");
            datasql.append(
                    ") d " +
                            ") dk " +
                            " WHERE" +
                            " dk.R <=  " + pageSize * currentPage +
                            " and dk.R >=" + (pageSize * (currentPage - 1) + 1));
        }

        return datasql.toString();
    }

    public static String countDataSql(String sql) {

        StringBuilder datasql = new StringBuilder(sql);
        datasql.insert(0, "select count(*)  from (");
        datasql.append(" )");
        return datasql.toString();
    }

    public static <T> String conditionalQuerySql(String sql, T t, String... agrs) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {
            for (String str : agrs) {
                Field field = t.getClass().getDeclaredField(str);
                field.setAccessible(true);
                if(StringUtils.isNotEmpty((String) field.get(t)))
                    sqlBuilder.append(" and " + str + " like '%" + field.get(t) + "%' ");

            }
            if(sql.toLowerCase().contains("sum")){
                sqlBuilder.append(" group by "+String.join(",",agrs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }
    public static <T> String conditionalQuerySqlNew(String sql, T t,String... agrs) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field:fields) {
                field.setAccessible(true);
                if(isAcronym(field.getName())&&field.get(t)!=null&& StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and sc." + field.getName() + " like '%" + field.get(t) + "%' ");
                if(field.getName().equals("status")&&field.get(t)!=null&&field.get(t).equals(Number.ZERO.getNumber())){
                    sqlBuilder.append(" and jh.MOMPLANQUANTITY>jh.MOMCOMPLETEDQUANTITY ");
                }
                if(field.getName().equals("status")&&field.get(t)!=null&&field.get(t).equals(Number.FIRST.getNumber())){
                    sqlBuilder.append(" and jh.MOMPLANQUANTITY=jh.MOMCOMPLETEDQUANTITY ");
                }
                if(field.getName().equals("starttime")&&field.get(t)!=null&&StringUtils.isNotEmpty(field.get(t).toString())){
                    sqlBuilder.append(" and sc.MOMPLANYEAR = '" + field.get(t) + "'");
                }
                if(field.getName().equals("endtime")&&field.get(t)!=null&&StringUtils.isNotEmpty(field.get(t).toString())){
                    sqlBuilder.append(" and sc.MOMPLANMONTHLY in( " + StringUtils.conversionDataForIn((String) field.get(t)) + ")");
                }
//                if(field.getName().equals("canstatus")&&field.get(t)!=null&&field.get(t).equals(Number.ZERO.getNumber())){
//                    sqlBuilder.append(" and ( (nt.gybz='R' and xbk.MOMMATERIALFORM !='2') or  (nt.gybz !='R' and xbk.MOMMATERIALFORM ='2')) and xbk.MOMNUMBER>0 ");
//                } else if(field.getName().equals("canstatus")&&field.get(t)!=null&&field.get(t).equals(Number.FIRST.getNumber())){
//                    sqlBuilder.append(" and ( (nt.gybz='R' and xbk.MOMMATERIALFORM ='2') and xbk.MOMNUMBER>0) ");
//                }else
                if (field.getName().equals("canstatus") && field.get(t) != null && field.get(t).equals(Number.ZERO.getNumber())) {
                    sqlBuilder.append("  and xbk.MOMNUMBER>0 ");
                } else if (field.getName().equals("canstatus") && field.get(t) != null && field.get(t).equals(Number.FIRST.getNumber())) {
                    sqlBuilder.append("  and xbk.MOMNUMBER=0 ");
                } else if (field.getName().equals("canstatus") && field.get(t) != null) {
                    sqlBuilder.append(" and xbk.MOMNUMBER>0 ");
                }
            }
            if(sqlBuilder.toString().toLowerCase().contains("sum")){
                sqlBuilder.append(" group by "+String.join(",",agrs));
            }
            sqlBuilder.append(" order by MOMJOBNUMBER,MOMPARTSDRAWINGNUMBER asc ");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }
    public String getHeadCountZDHSql(){
        StringBuilder sql=new StringBuilder(  "select" +
                " SUM(HEADCOUNT) HEADCOUNT  " +
                "FROM " +
                " ( " +
                " SELECT " +
                "  MOMREQUIREDNUMBER*2/MOMSCREENNUMBER  HEADCOUNT" +
                " FROM " +
                " DGMOMPTCOMPONENTORDER er, " +
                " DGMOMPTDGMOMGLLXLLDZDH dh, " +
                " DGMOMPTCOMPONENTBATCHORDER bat  " +
                " WHERE " +
                " bat.id = ?  " +
                " AND bat.COMPONENTORDERID = er.id  " +
                " AND er.JOBNUMBER = dh.MOMJOBNUMBER  " +
                " AND er.PARTSDRAWINGNUMBER = dh.MOMPARTDRAWINGNO  " +
                " AND er.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO  " +
                " AND dh.MOMDATASTATE = '0'  " +
                " AND er.HASDELETED = '0'  " +
                " ) er");
        return sql.toString();
    }
    public String getHeadCountWGSql(){
        StringBuilder sql=new StringBuilder( "select" +
                " SUM(HEADCOUNT) HEADCOUNT  " +
                "FROM " +
                " ( " +
                " SELECT " +
                "  wg.MOMREQUIREDNUMBER*2/dh.MOMSCREENNUMBER  HEADCOUNT" +
                " FROM " +
                " DGMOMPTCOMPONENTORDER er, " +
                " DGMOMPTDGMOMGLLXLLDWG wg, " +
                " DGMOMPTDGMOMGLLXLLDZDH dh, " +
                " DGMOMPTCOMPONENTBATCHORDER bat  " +
                " WHERE " +
                " bat.id = ?  " +
                " AND bat.COMPONENTORDERID = er.id  " +
                " AND er.JOBNUMBER = wg.MOMJOBNUMBER  " +
                " AND er.PARTSDRAWINGNUMBER = wg.MOMPARTDRAWINGNO  " +
                " AND er.COMPONENTDRAWINGNUMBER = wg.MOMTUBEPANELDRAWINGNO  " +
                " AND wg.MOMDATASTATE = '0'  " +
                " AND er.JOBNUMBER = dh.MOMJOBNUMBER  " +
                " AND er.PARTSDRAWINGNUMBER = dh.MOMPARTDRAWINGNO  " +
                " AND er.COMPONENTDRAWINGNUMBER = dh.MOMCOMPONENTDRAWINGNO  " +
                " AND dh.MOMDATASTATE = '0'  " +
                " AND er.HASDELETED = '0'  " +
                " ) er");
        return sql.toString();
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
}
