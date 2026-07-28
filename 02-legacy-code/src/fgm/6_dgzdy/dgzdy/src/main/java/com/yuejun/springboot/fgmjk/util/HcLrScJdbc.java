package com.yuejun.springboot.fgmjk.util;

import oracle.jdbc.OracleConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 数据库连接工具
 * fgm
 */
public class HcLrScJdbc {

    private static final Logger syslog = LoggerFactory.getLogger(HcLrScJdbc.class);
    static SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    /**
     * @return
     * @throws Exception
     * @Description 获取数据库的连接
     * @author fgm
     * @date 上午9:11:23
     */
    public static Connection getConnection() throws Exception{

//        /**
//         * 连接池方式
//         */
//        // 获取连接数统计信息
//        int activeCount = DruidDataSourceYJ.dataSource.getActiveCount(); //   正在使用连接数
//        int idleCount = DruidDataSourceYJ.dataSource.getPoolingCount();  //   当前空闲连接数
//        System.out.println("正在使用连接数: " + activeCount);
//        System.out.println("当前空闲连接数: " + idleCount);
//        return DruidDataSourceYJ.dataSource.getConnection();

        /**
         * 即用即连
         */
//        String URL = "jdbc:postgresql://221.203.57.214:5432/mes?characterEncoding/=utf-8";
//        String USERNAME = "postgres";
//        String PASSWORD = "!$Yj2023Hclier";
//        String DRIVER_CLASSNAME = "org.postgresql.Driver";


        String URL = "jdbc:mysql://221.203.57.214:3306/iboot3?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Shanghai";
        String USERNAME = "root";
        String PASSWORD = "Hclier123456";
        String DRIVER_CLASSNAME = "com.mysql.cj.jdbc.Driver";

        // 2.加载驱动
        Class.forName(DRIVER_CLASSNAME);
        // 3.获取连接
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return conn;
    }

    public static <T> List<T> getForLists(Connection conn, Class<T> clazz, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = conn.unwrap(OracleConnection.class);
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; ++i) {
                ps.setObject(i + 1, args[i]);
            }
            rs = ps.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();
            ArrayList<T> list = new ArrayList();

            while (rs.next()) {
                T t = clazz.newInstance();

                for (int i = 0; i < columnCount; ++i) {
                    Object columValue = rs.getObject(i + 1);
                    String columnLabel = rsmd.getColumnLabel(i + 1);
                    Field field = clazz.getDeclaredField(columnLabel.toUpperCase());
                    field.setAccessible(true);
                    field.set(t, columValue);
                }

                list.add(t);
            }

            ArrayList var20 = list;
            return var20;
        } catch (Exception var17) {
            var17.printStackTrace();
            throw new RuntimeException(var17);
        } finally {
            closeResource((Connection) null, ps, rs);
        }
    }


    // 通用的增删改操作---version 2.0 （考虑上事务）
    public static int update(Connection conn, String sql, Object... args) { // sql中占位符的个数与可变形参的长度相同！
        PreparedStatement ps = null;
        try {
            conn = conn.unwrap(OracleConnection.class);
            // 1.预编译sql语句，返回PreparedStatement的实例
            ps = conn.prepareStatement(sql);
            // 2.填充占位符
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);// 小心参数声明错误！！
            }
            //System.out.println("======================"+formatter.format(new Date())+"==========================="+ SqlUtil.getSql(ps));
            syslog.info("======================" + formatter.format(new Date()) + "===========================" + SqlUtil.getSql(ps).trim());
            // 3.执行
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 4.资源的关闭
            HcLrScJdbc.closeResource(null, ps);
        }
        return 0;
    }


    // 通用的增删改操作---version 2.0 （考虑上事务）
    public static int updatePlus(Connection conn, String sql, String blobStr, Object... args) { // sql中占位符的个数与可变形参的长度相同！
        PreparedStatement ps = null;
        ByteArrayInputStream inputStream = null;
        try {
            conn = conn.unwrap(OracleConnection.class);
            // 1.预编译sql语句，返回PreparedStatement的实例
            ps = conn.prepareStatement(sql);
            // 2.填充占位符
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);// 小心参数声明错误！！
            }
            byte[] bytes = blobStr.getBytes();
            inputStream = new ByteArrayInputStream(bytes);
            ps.setBlob(args.length + 1, inputStream);
            //System.out.println("======================"+formatter.format(new Date())+"==========================="+ SqlUtil.getSql(ps));
            syslog.info("======================" + formatter.format(new Date()) + "===========================" + SqlUtil.getSql(ps).trim());
            // 3.执行
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 4.资源的关闭
            HcLrScJdbc.closeResource(null, ps);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return 0;
    }


    // 通用的查询操作，用于返回数据表中的一条记录（version 2.0：考虑上事务）
    public static <T> T getInstance(Connection conn, Class<T> clazz, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = conn.unwrap(OracleConnection.class);
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
//          System.out.println("======================"+formatter.format(new Date())+"==========================="+ SqlUtil.getSql(ps));
            syslog.info("======================" + formatter.format(new Date()) + "===========================" + SqlUtil.getSql(ps).trim());
            rs = ps.executeQuery();
            // 获取结果集的元数据 :ResultSetMetaData
            ResultSetMetaData rsmd = rs.getMetaData();
            // 通过ResultSetMetaData获取结果集中的列数
            int columnCount = rsmd.getColumnCount();

            if (rs.next()) {
                T t = clazz.newInstance();
                // 处理结果集一行数据中的每一个列
                for (int i = 0; i < columnCount; i++) {
                    // 获取列值
                    Object columValue = rs.getObject(i + 1);

                    // 获取每个列的列名
                    // String columnName = rsmd.getColumnName(i + 1);
                    String columnLabel = rsmd.getColumnLabel(i + 1);
                    Field[] declaredFields = clazz.getDeclaredFields();
                    for (Field f : declaredFields) {
                        f.setAccessible(true);
                        if (columnLabel.toUpperCase().equals(f.getName().toUpperCase())) {
                            f.set(t, columValue);
                            break;
                        }
                    }
                    // 给t对象指定的columnName属性，赋值为columValue：通过反射
//                    Field field = clazz.getDeclaredField(columnLabel.toUpperCase());
//                    field.setAccessible(true);
//                    field.set(t, columValue);
                }
                return t;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HcLrScJdbc.closeResource(null, ps, rs);
        }

        return null;
    }


    // 通用的查询操作，用于返回数据表中的一条记录（version 2.0：考虑上事务）
    public static <T> T getInstanceBlob(Connection conn, Class<T> clazz, String blobColumn, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        InputStream inputStream = null;
        try {
            conn = conn.unwrap(OracleConnection.class);
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            rs = ps.executeQuery();
            // 获取结果集的元数据 :ResultSetMetaData
            ResultSetMetaData rsmd = rs.getMetaData();
            // 通过ResultSetMetaData获取结果集中的列数
            int columnCount = rsmd.getColumnCount();
            if (rs.next()) {
                T t = clazz.newInstance();
                // 处理结果集一行数据中的每一个列
                for (int i = 0; i < columnCount; i++) {
                    // 获取列值
                    Object columValue = rs.getObject(i + 1);
                    // 获取每个列的列名
                    // String columnName = rsmd.getColumnName(i + 1);
                    String columnLabel = rsmd.getColumnLabel(i + 1);
                    Field[] declaredFields = clazz.getDeclaredFields();
                    for (Field f : declaredFields) {
                        f.setAccessible(true);
                        if (columnLabel.toUpperCase().equals(f.getName().toUpperCase())) {
                            //处理大字段类型；
                            if (columnLabel.toUpperCase().equals(blobColumn.toUpperCase())) {
                                Blob blobValues = rs.getBlob(i + 1);
                                if (blobValues != null) {
//                                    inputStream = blobValues.getBinaryStream();
//                                    byte[] bytes = StringUtils.streamToByte(inputStream);
//                                    f.set(t, new String(bytes));
                                    String content = new String(blobValues.getBytes(1, (int) blobValues.length()),"GBK");
                                    if(content != null && !content.equals("")){
                                        if(content.contains("�")){
                                            //乱码
                                            content = new String(blobValues.getBytes(1, (int) blobValues.length()));
                                        }
                                    }
                                    f.set(t, content);

                                }
                            } else {
                                f.set(t, columValue);
                            }
                            break;
                        }
                    }
                    // 给t对象指定的columnName属性，赋值为columValue：通过反射
//                    Field field = clazz.getDeclaredField(columnLabel.toUpperCase());
//                    field.setAccessible(true);
//                    field.set(t, columValue);
                }
                return t;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HcLrScJdbc.closeResource(null, ps, rs);
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        return null;
    }


    // 通用的查询操作，用于返回数据表中的多条记录构成的集合（version 2.0：考虑上事务）
    public static <T> List<T> getForList(Connection conn, Class<T> clazz, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            //conn = conn.unwrap(OracleConnection.class);
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            //System.out.println("======================"+formatter.format(new Date())+"==========================="+ SqlUtil.getSql(ps));
            syslog.info("======================" + formatter.format(new Date()) + "===========================" + SqlUtil.getSql(ps).trim());
            rs = ps.executeQuery();

            // 获取结果集的元数据 :ResultSetMetaData
            ResultSetMetaData rsmd = rs.getMetaData();
            // 通过ResultSetMetaData获取结果集中的列数
            int columnCount = rsmd.getColumnCount();
            // 创建集合对象
            ArrayList<T> list = new ArrayList<T>();
            while (rs.next()) {
                T t = clazz.newInstance();
                // 处理结果集一行数据中的每一个列:给t对象指定的属性赋值
                for (int i = 0; i < columnCount; i++) {
                    // 获取列值
                    Object columValue = rs.getObject(i + 1);
                    // 获取每个列的列名
                    //String columnName = rsmd.getColumnName(i + 1);
                    String columnLabel = rsmd.getColumnLabel(i + 1);
                    // 给t对象指定的columnName属性，赋值为columValue：通过反射
                    Field[] declaredFields = clazz.getDeclaredFields();
                    for (Field f : declaredFields) {
                        f.setAccessible(true);
                        if (columnLabel.toUpperCase().equals(f.getName().toUpperCase())) {
                            f.set(t, columValue);
                            break;
                        }
                    }
//                    Field field = clazz.getDeclaredField(columnLabel.toUpperCase());
//                    field.setAccessible(true);
//                    field.set(t, columValue);
                }
                list.add(t);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            HcLrScJdbc.closeResource(null, ps, rs);

        }

        return null;
    }

    //用于查询特殊值的通用的方法
    public static <E> E getValue(Connection conn, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            //conn = conn.unwrap(OracleConnection.class);
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
            //System.out.println("======================"+formatter.format(new Date())+"==========================="+ SqlUtil.getSql(ps));
            syslog.info("======================" + formatter.format(new Date()) + "===========================" + SqlUtil.getSql(ps).trim());
            rs = ps.executeQuery();
            if (rs.next()) {
                return (E) rs.getObject(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            HcLrScJdbc.closeResource(null, ps, rs);
        }
        return null;

    }


    /**
     * @param conn
     * @param ps
     * @Description 关闭连接和Statement的操作
     * @author fgm
     * @date 上午9:12:40
     */
    public static void closeResource(Connection conn, Statement ps) {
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
    }

    /**
     * @param conn
     * @param ps
     * @param rs
     * @Description 关闭资源操作
     * @author fgm
     * @date 上午10:21:15
     */
    public static void closeResource(Connection conn, Statement ps, ResultSet rs) {
        //System.out.println("资源关闭");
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


    public static void dataRollback(Connection conn) {
        try {
            if (conn != null) {
                //conn = conn.unwrap(OracleConnection.class);
                conn.rollback();
            }
        } catch (Exception e1) {
            e1.printStackTrace();
            throw new RuntimeException("操作失败！未知原因");
        }
    }

}