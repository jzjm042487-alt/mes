package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.sql;

import cn.hutool.core.util.ObjectUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity.dto.ReportFormsDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
public class ReportFormsManageSql {

    public static String queryData(String sql, ReportFormsDto dto){
        if(ObjectUtil.isNotEmpty(dto)){
            if(ObjectUtil.isNotEmpty(dto.getMomBidNumber()))
                sql += " and MOMBIDNUMBER like '%" + dto.getMomBidNumber() + "%'";
            if(ObjectUtil.isNotEmpty(dto.getMomManufacturer()))
                sql += " and MOMMANUFACTURER like '%" + dto.getMomManufacturer() + "%'";
        }
        if(StringUtils.isEmpty(dto.getId()))
        sql  += " GROUP BY " +
                " pz.id," +
                " pz.MOMBIDNUMBER, " +
                " pz.MOMTOTALAMOUNT, " +
                " pz.momFixedAmount, " +
                " pz.momBudgetAmount";
        else{
            StringBuilder sqlB = new StringBuilder();
            sqlB.append("SELECT " +
                    "    t.*, " +
                    "    ROUND(t.window_sum / t.group_sum/group_number*100,2) AS momRealProportion " +
                    "FROM " +
                    "    (").append(sql).append(" ) t");
            sql = sqlB.toString();
        }

        return sql;
    }

   public static final String queryReportDataSql = "SELECT " +
           " pz.id," +
           " pz.MOMBIDNUMBER, " +
           " pz.MOMTOTALAMOUNT, " +
           " pz.momFixedAmount, " +
           " pz.momBudgetAmount, " +
           " SUM( mx.MOMSETTLEMENTAMOUNT ) MOMSETTLEMENTAMOUNT  " +
           "FROM " +
           " DGMOMPTDGMOMGLLJJSCZXBSPZ pz " +
           " LEFT JOIN DGMOMPTDGMOMGLLXWXWWJSMX mx ON mx.MOMBIDDOCUMENTID = pz.id  " +
           " AND mx.MOMDATASTATE = '0'  " +
           "WHERE " +
           " pz.MOMDATASTATE = '0'  " ;
    public static final String queryReportDetailDataSql = " SELECT " +
            " bsmx.momManufacturer, " +
            " jsmx.JOBNUMBER, " +
            " jsmx.COMPONENTDRAWING, " +
            " bsmx.MOMWINNINGBIDAMOUNT, " +
            " bsmx.MOMPROPORTION, " +
            " jsmx.MOMSETTLEMENTAMOUNT, " +
            " SUM(jsmx.MOMSETTLEMENTAMOUNT) OVER (PARTITION BY bsmx.momManufacturer) AS window_sum, " +
            " SUM(jsmx.MOMSETTLEMENTAMOUNT) OVER (PARTITION BY jsmx.id) AS group_sum, " +
            " COUNT(1) OVER (PARTITION BY bsmx.momManufacturer) group_number"+
            " FROM " +
            " DGMOMPTDGMOMGLLJJSCZXBSPZ pz " +
            " LEFT JOIN DGMOMPTDGMOMGLLJJSCZXBSMX bsmx ON pz.id = bsmx.PARENTID  " +
            " AND bsmx.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWXWWJSMX jsmx ON jsmx.MOMBIDDOCUMENTID = pz.id  " +
            " AND jsmx.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTDGMOMGLLXWXWWJS js ON js.id = jsmx.PARENTID  " +
            " AND js.MOMDATASTATE = '0' " +
            " LEFT JOIN DGMOMPTGCJMSYMGCGL gc ON js.FACTORYID = gc.id  " +
            " AND gc.MOMDATASTATE = '0'  " +
            "WHERE " +
            " pz.id = ?  " +
            " AND bsmx.momManufacturer = gc.MOMFACTORYNAME_CHS ";
}
