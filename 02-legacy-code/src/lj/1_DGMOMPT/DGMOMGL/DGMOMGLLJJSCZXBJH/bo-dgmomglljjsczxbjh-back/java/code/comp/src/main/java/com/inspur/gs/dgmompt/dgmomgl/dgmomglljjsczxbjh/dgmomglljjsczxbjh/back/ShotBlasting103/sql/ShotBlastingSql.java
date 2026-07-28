package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.entity.Number;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


import java.lang.reflect.Field;


/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */
public class ShotBlastingSql {
    public static String shotBlastingAppMainSql(){
        String str=mainSql;
        return str;
    }
    public static <T> String conditionalQuerySqlNew(String sql, T t) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field:fields) {
                field.setAccessible(true);
                if (isAcronym(field.getName()) && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and lb." + field.getName() + " like '%" + field.get(t) + "%' ");
                if(field.getName().equals("status")&&field.get(t)!=null&&field.get(t).equals(Number.ZERO.getNumber())){
                    sqlBuilder.append(" and al.MomNumber>nvl(MomCompNumber,0) ");
                }
                if(field.getName().equals("status")&&field.get(t)!=null&&field.get(t).equals(Number.FIRST.getNumber())){
                    sqlBuilder.append(" and al.MomNumber=nvl(MomCompNumber,0) ");
                }
            }
//            sqlBuilder.append(" order by MOMJOBNUMBER,MOMPARTNO ");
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
    public static final String mainSql="SELECT DISTINCT" +
            " LB.ID," +
            "regexp_replace(LB.MOMJOBNUMBER, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMJOBNUMBER, " +
            "regexp_replace(LB.MOMCOMPONENTDRAWINGNO, '([^,]+)(,\\1)*(,|$)', '\\1\\3') MOMPARTNO," +
            " LB.MOMBY2 MOMSPECIFICATIONS," +
            " LB.MOMBY1 MOMMATERIALQUALITY " +
            "FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB LB, " +
            " DGMOMPTDGMOMGLLJJWLGLPWB AL    " +
            "WHERE " +
            " AL.MOMDATASTATE = '0'" +
            " AND LB.MOMDATASTATE = '0'  " +
            " AND LB.MOMAPPROVESTATUS = '2'  " +
            " AND AL.MOMPLJLBID = LB.ID";
    public static final String detailSql="SELECT " +
            " AL.ID YID," +
            " AL.MOMLENGTH MOMLENGTH, " +
            " AL.MOMSPECIFICATION MOMSPECIFICATIONS," +
            " AL.MOMMATERIAL MOMMATERIALQUALITY," +
            " AL.MOMNUMBER  MOMNUMBER," +
            " (AL.MOMNUMBER-NVL(AL.MOMCOMPNUMBER,0)) MOMUNCOMPNUMBER," +
            " AL.MOMCOMPNUMBER MOMCOMPNUMBER" +
            " FROM " +
            " DGMOMPTMOMGLLJWLGLPLJLB LB " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJWLGLPWB AL ON AL.MOMDATASTATE = '0'  " +
            "WHERE " +
            " AL.MOMPLJLBID = LB.ID ";
    public static final String updateYCLDRSql=" update DGMOMPTDGMOMGLLJJWLGLPWB set MomCompNumber=nvl(MomCompNumber,0)+? where id=? and MomNumber-nvl(MomCompNumber,0)>=? ";
    public static final String selectXBKDataSql="select id from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER=? and MOMCOMPONENTDRAWINGNO=? and MomMaterialQuality=? and MomSpecifications=? and MomLength=? and MOMMATERIALTYPE='0'";
    public static final String updateNumberXBKSql="update DGMOMPTDGMOMGLLJEJKGLXBK set MOMNUMBER=MOMNUMBER+?,momby20=to_number(nvl(momby20,0))+? where id=? ";
    public static final String insertXBKSql="INSERT INTO DGMOMPTDGMOMGLLJEJKGLXBK(" +
            " ID," +
            " MOMCOMPONENTDRAWINGNO, " +
            " MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY," +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE," +
            " MOMJOBNUMBER," +
            " MOMNUMBER," +
            " MomBundleNo," +
            "MomMaterialQuality," +
            "MomSpecifications," +
            "MOMMATERIALTYPE," +
            "MomLength," +
            "momby20)" +
            " values(?,?,?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'),?,?,?,?,?,?,'0',?,?)";
    public static final String insertBGJLSql="INSERT INTO DGMOMPTDGMOMGLLJJEJKGLBGJL (" +
            " ID, " +
            " MOMBUNDLENO,  " +
            " MOMCOMPNUMBER, " +
            " MOMCREATEEDIT_CREATEDBY," +
            " MOMCREATEEDIT_CREATEDON," +
            " MOMCREATEEDIT_LASTCHANGEDBY, " +
            " MOMCREATEEDIT_LASTCHANGEDON," +
            " MOMDATASTATE, " +
            "MOMJOBNUMBER, " +
            " MOMLENGTH, " +
            " MOMLSABANDON," +
            " MOMMATERIALQUALITY," +
            " MOMNUMBER, " +
            " MOMPARTNO," +
            " MOMREPORTER," +
            " MOMREPORTTIME," +
            " MOMSPECIFICATIONS," +
            " VERSION, " +
            "WORKSHOPLD) VALUES (?, ?,  ?, ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?,?,  ?, ?, ?, ?, ?, ?,  TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?, TO_TIMESTAMP(?,'YYYY-MM-DD HH24:MI:SS.FF'), ?)";
}
