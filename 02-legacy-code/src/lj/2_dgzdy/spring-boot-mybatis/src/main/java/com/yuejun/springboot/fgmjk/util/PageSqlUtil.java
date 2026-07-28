package com.yuejun.springboot.fgmjk.util;

public class PageSqlUtil {

    public static StringBuilder getPageSqlByOracle(PageUtil argPu,String sql) {

        StringBuilder sqlRes = new StringBuilder("SELECT * FROM (SELECT YJ.*, ROWNUM RN FROM (");
        int tempVal = 0;
        int start = 0;
        if (argPu!=null&&argPu.getCurrentPage() != 0) {
            start = (argPu.getCurrentPage() - 1) * argPu.getPageSize();
            tempVal = argPu.getCurrentPage() * argPu.getPageSize();
            sqlRes.append(sql);
            sqlRes.append(") YJ WHERE ROWNUM <= ").append(tempVal).append(") WHERE RN > ").append(start);
        }
        return sqlRes;
    }

}
