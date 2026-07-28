package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.UserInfo;

public class UserInfoSql {


    public static StringBuilder getEmpListSql() {
        StringBuilder sql = new StringBuilder(" SELECT  C_EMP_ID,  C_EMP_NAME,  C_ORG_ID,  C_EMP_CARDENO,  C_EMP_SEX,  C_EMP_MOBILENUMBER,  C_EMP_OFFICENUMBER,  C_EMAIL  FROM T_EMP");
        sql.append("   where");
        sql.append("   C_EMP_GROUP = '劳动合同制在岗员工'");
//        sql.append(" and C_EMP_ID = '03016112' ");
//      sql.append(" and status = 1 ");
        sql.append(" and C_WERKSTXT = '东方电气集团东方锅炉股份有限公司' ");
        return sql;
    }

    /**
     * 查询临时人员表 T_EMP（用于推送 pum 的 syncEmpBasicInfo）
     */
    public static StringBuilder getTEmpForPumSql() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT * FROM ( ");
        sql.append(" SELECT C_EMP_ID, C_EMP_NAME, C_ORG_ID, ");
        sql.append(" C_PERSG, C_EMP_GROUP, C_PERSK, C_EMP_SUBGROUP, ");
        sql.append(" C_EMP_JOBID, C_EMP_JOBFULLNAME, ");
        sql.append(" C_EMP_CARDTYPE, C_EMP_CARDENO, C_EMP_SEX, C_EMP_BIRTHDAY, C_EMP_WORKDATE, C_EMP_COMPANYDATE, C_EMP_NATION, ");
        sql.append(" C_EMP_MOBILENUMBER, C_EMP_OFFICENUMBER, C_EMAIL, ");
        sql.append(" C_EMP_DEGREE, C_EMP_EDUCATION, C_POSTSERIESNAME, C_WERKS, C_WERKSTXT, CREATEUSER, CREATETIME, MODIFYUSER, MODIFYDATE ");
        sql.append(" FROM T_EMP ");
        sql.append(" WHERE C_WERKSTXT like '%东方锅炉%' ");
//        sql.append(" and  C_EMP_GROUP = '劳动合同制在岗员工'");
//        sql.append(" and C_EMP_ID = '00200690' ");
//        sql.append(" ORDER BY C_EMP_ID ");
        sql.append(" ) WHERE ROWNUM <= 100000 ");
        return sql;
    }

    /** 默认查询的组织ID列表（组织同步时仅同步这些组织） */
    private static final String[] DEFAULT_T_ORG_QUERY_IDS = {
            "G10040032"
    };

    /**
     * 查询临时组织表 T_ORG（有效状态、未同步到浪潮库，且 C_ORG_ID 在默认列表中）
     */
    public static StringBuilder getTOrgListSql() {
        StringBuilder sql = new StringBuilder();
        sql.append(" SELECT C_ORG_ID, C_ORG_SEQUENCE, VERSION, STATUS, ");
        sql.append(" C_ORG_SIMPLECNAME, C_ORG_FULLCNAME, C_ORG_LEVEL, C_ORG_PARENTID, ");
        sql.append(" C_ORG_CATECODE, C_MAIN_FZR, C_OTHER_FZR, C_ORG_DC_GL, ");
        sql.append(" C_ORG_STARTDATE, C_ORG_ENDDATE, C_ORG_JGPZ, C_ORG_FICTITIOUS, C_ORG_JOINTORG, ");
        sql.append(" C_LANGCHAO_SYNCED, CREATEUSER, CREATETIME, MODIFYUSER, MODIFYDATE ");
        sql.append(" FROM T_ORG ");
        sql.append(" WHERE (STATUS IS NULL OR STATUS = 1) ");


//        sql.append(" AND (C_LANGCHAO_SYNCED IS NULL OR C_LANGCHAO_SYNCED != 1) ");
//        sql.append(" AND C_ORG_ID IN (");
//        for (int i = 0; i < DEFAULT_T_ORG_QUERY_IDS.length; i++) {
//            if (i > 0) {
//                sql.append(",");
//            }
//            sql.append("'").append(DEFAULT_T_ORG_QUERY_IDS[i]).append("'");
//        }
//        sql.append(") ");



        sql.append("  and C_ORG_DC_GL like '%东方锅炉%' ");
        sql.append(" ORDER BY C_ORG_SEQUENCE, C_ORG_ID ");
        return sql;
    }

    /**
     * 同步成功后更新 T_ORG：标记该条已同步到浪潮库，避免二次同步
     */
    public static String updateTOrgLangChaoSyncedSql() {
        return " UPDATE T_ORG SET C_LANGCHAO_SYNCED = 1 WHERE C_ORG_ID = ? ";
    }

}
