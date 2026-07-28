package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.sql;



import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.dgmomglljwgjh.util.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.vo.LoginPersonInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjjhglwgjh.dgmomglljjjhglwgjh.back.manualElbow.vo.QueryVo;

import java.lang.reflect.Field;

public enum ManualElbowSql {
    getComData("SELECT " +
            " pf.id, " +
            " pf.MOMJOBNUMBER, " +
            " pf.MOMPARTDRAWINGNO mompartno, " +
            " pf.MOMCOMPONENTDRAWINGNO momcompno, " +
            " nvl(mx.MOMBENDNUMBER,0) MOMBENDNUMBER, " +
            " nvl(pf.MOMROOTNUMBER,0) QTY, " +
            " mx.MOMSERIALNUMBER  nos, " +
            " pf.MOMBENDRADIUS, " +
            " mx.MOMLEFTWELD," +
            " mx.MOMRIGHTWELD," +
            " mx.momlength " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
            " LEFT JOIN  DGMOMPTDGMOMGLLXWLGLLJPFBMX  mx ON pf.id = mx.PARENTID " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB lb ON lb.id = pf.MOMPLJLBID  " +
            " AND lb.MOMDATASTATE = '0' " +
//            " LEFT JOIN DGMOMPTELBOWCLASSPLAN jh ON jh.JOBNUMBER = pf.MOMJOBNUMBER  " +
//            " AND jh.COMPONENTDRAWINGNUMBER = pf.MOMCOMPONENTDRAWINGNO  " +
//            " AND jh.PARTSDRAWINGNUMBER = pf.MOMPARTDRAWINGNO  " +
            "WHERE " +
            " lb.MOMPRODUCTIONORDERID = ( SELECT id FROM DGMOMPTDGMOMGLCLFSCGL WHERE MOMJOBNUMBER = ? AND MOMPARTSDRAWINGNUMBER = ? and HASDELETED='0' )  " +
            " and mx.MomIsHandBend='手弯' " +
            " AND pf.MOMDATASTATE = '0'  " +
//            "GROUP BY " +
//            " pf.id, " +
//            " pf.MOMJOBNUMBER, " +
//            " pf.MOMPARTDRAWINGNO, " +
//            " pf.MOMCOMPONENTDRAWINGNO, " +
//            " ( pf.MOMBENDNUMBER / pf.MOMROOTNUMBER ), " +
//            " pf.MOMROOTNUMBER, " +
//            " pf.MOMBENDRADIUS," +
//            " mx.MOMSERIALNUMBER " +
            " ORDER BY pf.id asc,mx.MOMSERIALNUMBER asc"),
    getCompQty("select sum(FINISHQTY) from DGMOMPTELBOWCLASSPLAN where momSpellingId=? and momNos=?  "),
    getNos("select REGEXP_REPLACE(LISTAGG ( TO_CHAR( MOMSERIALNUMBER ), '+' ) WITHIN GROUP ( ORDER BY to_number(MOMSERIALNUMBER) ),'([^,]+)(,\\1)*(,|$)', '\\1\\3')  nos from DGMOMPTDGMOMGLLXWLGLLJPFB pf,DGMOMPTDGMOMGLLXWLGLLJPFBMX mx where pf.id=? and mx.momdatastate='0' and mx.parentid=pf.id ")
,
    /**
     * 查询开始时间sql
     */
    getStartTime("SELECT DISTINCT " +
            " SUBSTR( GL.MOMPROJECTPLAN, 0, 7 )  PLANTIME " +
            "FROM " +
            " DGMOMPTDGMOMGLCLFSCGL GL " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB PL ON INSTR(PL.MOMPRODUCTIONORDERID,GL.ID)>0 " +
            " WHERE  " +
            " GL.HASDELETED='0' " +
            " AND GL.MOMWORKSHOPLD IN(" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")" +
            " AND PL.MOMDATASTATE='0'" +
            "GROUP BY " +
            " GL.MOMPROJECTPLAN  " +
            "ORDER BY " +
            " PLANTIME ASC "),
    /**
     * 查询首页信息sql
     */
    getHomePage("SELECT ID , " +
            "       MOMJOBNUMBER          JOBNUMBER, " +
            "       MOMPARTSDRAWINGNUMBER PARTDRAWINGNO, " +
            "       MOMPARTSDRAWINGNAME   PARTDRAWINGNAME, " +
            "       MOMPROJECTPLAN        PLANTIME, " +
//            "       MOMROOTNUMBER    PLANQTY, " +
            "       MOMWORKSHOPLD " +
            "FROM ( " +
            "         SELECT DISTINCT GL.ID, " +
            "                GL.MOMJOBNUMBER, " +
            "                GL.MOMPARTSDRAWINGNUMBER, " +
            "                MOMPARTSDRAWINGNAME, " +
            "                MOMPROJECTPLAN, " +
//            "                PF.MOMROOTNUMBER MOMROOTNUMBER, " +
            "                GL.MOMWORKSHOPLD " +
            "         FROM DGMOMPTDGMOMGLCLFSCGL GL " +
            "                  LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB PL ON INSTR(PL.MOMPRODUCTIONORDERID, GL.ID) > 0 " +
            "                  LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB PF ON PL.ID = PF.MOMPLJLBID " +
            "         WHERE PF.MOMDATASTATE = '0' " +
            "           AND GL.HASDELETED = '0' " +
            "           AND GL.MOMJOBNUMBER = PF.MOMJOBNUMBER " +
            "           AND GL.MOMPARTSDRAWINGNUMBER = PF.MOMPARTDRAWINGNO " +
            "     ) GL " +
            "WHERE 1 = 1"),
    /**
     * 查询明细信息sql
     */
    getDetail(" SELECT DISTINCT" +
            " gl.MOMJOBNUMBER JOBNUMBER, " +
            " gl.MOMPARTSDRAWINGNUMBER PARTDRAWINGNO, " +
            " pfzb.id PFID, " +
            " pfzb.MomComponentDrawingNo COMPDRAWINGNO, " +
            " pfzb.MomNONumber TUBECOILNO, " +
            " pfzb.MomRootNumber REQUIREMENT," +
            " pfzb.MOMMACHINEWELDINGOUTPUT," +
            " mco.id  lid " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFB pfzb " +
            " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pljl ON pfzb.MOMPLJLBID = pljl.id " +
            " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL gl ON pljl.MOMPRODUCTIONORDERID = gl.id " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER mco ON gl.MOMJOBNUMBER = mco.JOBNUMBER  " +
            " AND mco.PARTSDRAWINGNUMBER = gl.MOMPARTSDRAWINGNUMBER  " +
            " AND pfzb.MOMCOMPONENTDRAWINGNO = mco.COMPONENTDRAWINGNUMBER " +
            " AND  mco.pfid like '%'||pfzb.ID||'%' " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON mco.id = mcob.COMPONENTORDERID  " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx ON pfzb.id = pfmx.PARENTID " +
            "WHERE " +
            "  mco.LJLB = '管圈'  " +
            " AND mco.BOMID IS NULL  " +
            " AND pfzb.momdatastate='0' "
    ),
    /**
     * 拼法sql
     */
    getSpelling("SELECT " +
            " mx.id," +
            " pfzb.MOMJOBNUMBER JOBNUMBER," +
            " pfzb.MOMPARTDRAWINGNO PARTDRAWINGNO," +
            " pfzb.MOMCOMPONENTDRAWINGNO COMPDRAWINGNO," +
            " to_char(mx.MOMLENGTH) LENGTH, " +
            " mx.MOMSERIALNUMBER NO, " +
            " mx.MOMSERIALNUMBER MOMBY10, " +
            " mx.MOMMATERIAL MATERIAL, " +
            " mx.MOMSPECIFICATION SPECIFICATIONS, " +
            " mx.MOMLEFTWELD, " +
            " mx.MOMRIGHTWELD, " +
            " mx.MOMBENDNUMBER," +
            " mx.MomLeftChamfer," +
            " mx.MomRightChamfer," +
            " CONCAT(CONCAT(mx.MomLeftChamfer,mx.MomLength),mx.MomRightChamfer) SPELLINGFORM," +
            " pfzb.MOMROOTNUMBER PLANQTY," +
            " mx.MomIsHandBend " +
            "FROM " +
            " DGMOMPTDGMOMGLLXWLGLLJPFBMX mx " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfzb ON pfzb.id = mx.PARENTID  " +
            "WHERE " +
            " mx.MOMDATASTATE = '0'  "),
    updatePFMXData("update DGMOMPTDGMOMGLLXWLGLLJPFBMX set MomIsHandBend=? where id=? ")
    ;
    private String manualElbowSql;

    public String getManualElbowSql() {
        return manualElbowSql;
    }

    public void setManualElbowSql(String manualElbowSql) {
        this.manualElbowSql = manualElbowSql;
    }

    ManualElbowSql(String manualElbowSql) {
        this.manualElbowSql = manualElbowSql;
    }

    /**
     * 条件筛选
     *
     * @param sql
     * @param t
     * @param
     * @param <T>
     * @return
     */
    public static <T> String conditionalQuerySqlNew(String sql, T t) {
        StringBuilder sqlBuilder = new StringBuilder(sql);
        try {

            Field[] fields = t.getClass().getDeclaredFields();
            for (Field field : fields) {
                field.setAccessible(true);
                //工号
                if ((field.getName().equals("MOMJOBNUMBER")|| field.getName().equals("JOBNUMBER")) && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and MOMJOBNUMBER" + " like '%" + field.get(t) + "%' ");
                //部件图号
                if ((field.getName().equals("MOMPARTNO") || field.getName().equals("PARTDRAWINGNO")) && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and MOMPARTSDRAWINGNUMBER " + " like '%" + field.get(t) + "%' ");
                //开始时间
                if (field.getName().equals("PLANTIME") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and MOMPROJECTPLAN" + " like '%" + field.get(t) + "%' ");
                //拼法id
                if (field.getName().equals("PFID") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and  pfzb.id " + " = '" + field.get(t) + "' ");
                //部件id
                if (field.getName().equals("ID") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and  gl.id " + " = '" + field.get(t) + "' ");
                //零件图号
                if (field.getName().equals("COMPDRAWINGNO") && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                    sqlBuilder.append(" and pfzb.MOMCOMPONENTDRAWINGNO" + " like '%" + field.get(t) + "%' ");
            }
            if (t instanceof QueryVo && !sql.contains(getSpelling.getManualElbowSql()))
                sqlBuilder.append("AND GL.MOMWORKSHOPLD in(" + LoginPersonInfo.getLoginPersonOrganizationIDAndFactoryId() + ")");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            return sqlBuilder.toString();
        }
    }
    public static<T>  String queryJobNumberAndPartNo(T t) throws IllegalAccessException {

        StringBuilder sql=new StringBuilder("SELECT " +
                " pf.id, " +
                " pf.MOMJOBNUMBER, " +
                " pf.MOMPARTDRAWINGNO mompartno, " +
                " pf.MOMCOMPONENTDRAWINGNO momcompno, " +
                " nvl(mx.MOMBENDNUMBER,0) MOMBENDNUMBER, " +
                " nvl(pf.MOMROOTNUMBER,0) QTY, " +
                " mx.MOMSERIALNUMBER  nos, " +
                " pf.MOMBENDRADIUS," +
                " mx.MOMLEFTWELD," +
                " mx.MOMRIGHTWELD," +
                " mx.momlength " +
                "FROM " +
                " DGMOMPTDGMOMGLLXWLGLLJPFB pf " +
                " LEFT JOIN  DGMOMPTDGMOMGLLXWLGLLJPFBMX  mx ON pf.id = mx.PARENTID " +
                " LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB lb ON lb.id = pf.MOMPLJLBID  " +
                " AND lb.MOMDATASTATE = '0' " +
                "WHERE " +
                " lb.MOMPRODUCTIONORDERID in ( SELECT id FROM DGMOMPTDGMOMGLCLFSCGL WHERE   HASDELETED='0'" );
        Field[] fields = t.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            //工号
            if ((field.getName().equals("MOMJOBNUMBER") || field.getName().equals("JOBNUMBER")) && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                sql.append(" and MOMJOBNUMBER" + " like '%" + field.get(t) + "%' ");
            //部件图号
            if ((field.getName().equals("MOMPARTNO") || field.getName().equals("PARTDRAWINGNO")) && field.get(t) != null && StringUtils.isNotEmpty(field.get(t).toString()))
                sql.append(" and MOMPARTSDRAWINGNUMBER " + " like '%" + field.get(t) + "%' ");
        }
        sql.append(")  " +
                " and mx.MomIsHandBend='手弯' " +
                " AND pf.MOMDATASTATE = '0'  "+
                " ORDER BY pf.id asc,mx.MOMSERIALNUMBER asc")   ;
        return sql.toString();
    }
}
