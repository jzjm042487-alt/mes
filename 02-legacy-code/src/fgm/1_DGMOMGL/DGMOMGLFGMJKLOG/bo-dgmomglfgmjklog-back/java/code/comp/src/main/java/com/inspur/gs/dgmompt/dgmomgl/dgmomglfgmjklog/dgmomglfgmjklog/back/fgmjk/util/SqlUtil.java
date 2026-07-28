package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.util;

import oracle.jdbc.internal.OraclePreparedStatement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SqlUtil {
    public static final Logger logger = LoggerFactory.getLogger(SqlUtil.class);

    public static String getSql(PreparedStatement ps) {
        try {
            if (ps == null || ps.getConnection() == null)
                return null;
            switch (ps.getConnection().getMetaData().getDatabaseProductName().toUpperCase()) {
                case "ORACLE":
                    OraclePreparedStatement ops = (OraclePreparedStatement) ps;
                    return ops.getOriginalSql();
                case "MYSQL":
                    String temp = ps.toString();
                    return temp.substring(temp.indexOf(':') + 1);
                case "POSTGRESQL":
                    return ps.toString();
            }
        } catch (SQLException e) {
            logger.error("sql异常", e);
            return null;
        }
        return ps.toString();
    }
}

