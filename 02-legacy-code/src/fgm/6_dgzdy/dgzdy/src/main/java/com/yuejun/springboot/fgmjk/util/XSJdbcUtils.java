package com.yuejun.springboot.fgmjk.util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * SQL Server数据库连接工具类
 * 用于连接XS中间表数据库
 */
public class XSJdbcUtils {

    private static final Logger syslog = LoggerFactory.getLogger(XSJdbcUtils.class);
    static SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /**
     * 获取SQL Server数据库连接
     * 注意：需要根据实际配置修改连接信息
     */
    public static Connection getConnection() throws Exception {
        // TODO: 需要根据实际SQL Server数据库配置修改以下连接信息
        String URL = "jdbc:sqlserver://localhost:1433;DatabaseName=your_database;encrypt=false;trustServerCertificate=true";
        String USERNAME = "sa";
        String PASSWORD = "your_password";
        String DRIVER_CLASSNAME = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
        
        // 加载驱动
        Class.forName(DRIVER_CLASSNAME);
        // 获取连接
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return conn;
    }

    /**
     * 通用的增删改操作
     */
    public static int update(Connection conn, String sql, Object... args) {
        PreparedStatement ps = null;
        try {
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            syslog.info("======================" + formatter.format(new Date()) + "===========================" + sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            syslog.error("执行SQL异常：" + sql, e);
        } finally {
            closeResource(null, ps);
        }
        return 0;
    }

    /**
     * 查询返回单个值
     */
    public static Object getValue(Connection conn, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getObject(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            syslog.error("查询单个值异常：" + sql, e);
        } finally {
            closeResource(null, ps, rs);
        }
        return null;
    }

    /**
     * 通用的查询操作，返回多个对象的查询
     */
    public static <T> List<T> getForList(Connection conn, Class<T> clazz, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            rs = ps.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            List<T> list = new ArrayList<T>();
            while (rs.next()) {
                T obj = clazz.newInstance();
                for (int i = 0; i < columnCount; i++) {
                    Object columnValue = rs.getObject(i + 1);
                    String columnLabel = rsmd.getColumnLabel(i + 1);
                    setFieldValue(obj, columnLabel, columnValue);
                }
                list.add(obj);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            syslog.error("查询列表异常：" + sql, e);
        } finally {
            closeResource(null, ps, rs);
        }
        return null;
    }

    /**
     * 给指定对象的指定属性赋值
     */
    private static void setFieldValue(Object obj, String fieldName, Object columnValue) throws Exception {
        if (columnValue == null) {
            return;
        }
        Class clazz = obj.getClass();
        java.lang.reflect.Field field = getDeclaredField(clazz, fieldName);
        if (field == null) {
            return;
        }
        field.setAccessible(true);
        Class<?> fieldType = field.getType();
        if (columnValue instanceof java.sql.Timestamp) {
            if (fieldType == Date.class || fieldType == java.sql.Date.class) {
                field.set(obj, new Date(((java.sql.Timestamp) columnValue).getTime()));
            } else {
                field.set(obj, columnValue);
            }
        } else if (columnValue instanceof java.sql.Date) {
            if (fieldType == Date.class) {
                field.set(obj, new Date(((java.sql.Date) columnValue).getTime()));
            } else {
                field.set(obj, columnValue);
            }
        } else {
            field.set(obj, columnValue);
        }
    }

    /**
     * 获取当前类及其父类中名为fieldName的属性
     */
    private static java.lang.reflect.Field getDeclaredField(Class clazz, String fieldName) {
        for (; clazz != Object.class; clazz = clazz.getSuperclass()) {
            try {
                return clazz.getDeclaredField(fieldName);
            } catch (Exception e) {
            }
        }
        return null;
    }

    /**
     * 数据回滚
     */
    public static void dataRollback(Connection conn) {
        try {
            if (conn != null) {
                conn.rollback();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            syslog.error("数据回滚异常", e);
        }
    }

    /**
     * 关闭资源
     */
    public static void closeResource(Connection conn, Statement ps, ResultSet rs) {
        try {
            if (ps != null)
                ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (conn != null)
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if (rs != null)
                rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * 关闭资源（两个参数）
     */
    public static void closeResource(Connection conn, Statement ps) {
        closeResource(conn, ps, null);
    }
}

