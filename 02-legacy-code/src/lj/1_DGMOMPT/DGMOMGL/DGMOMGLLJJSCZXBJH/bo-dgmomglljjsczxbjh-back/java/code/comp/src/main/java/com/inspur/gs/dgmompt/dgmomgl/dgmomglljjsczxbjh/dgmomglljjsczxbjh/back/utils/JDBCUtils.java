package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils;

import lombok.extern.slf4j.Slf4j;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.*;
import java.util.Date;

/**
 * 数据库连接工具
 * fgm
 */
@Slf4j
public class JDBCUtils {


    /**
     *
     * @Description 获取数据库的连接
     * @author fgm
     * @date 上午9:11:23
     * @return
     * @throws Exception
     */
    public static Connection getConnection() throws Exception {
        String URL = "jdbc:oracle:thin:@"+ IpConfig.getIp()+":1521:ORCL";
        String USERNAME = "bfdev0";
        String PASSWORD = "aaaaaa";
        String DRIVER_CLASSNAME = "oracle.jdbc.driver.OracleDriver";
        // 2.加载驱动
        Class.forName(DRIVER_CLASSNAME);
        // 3.获取连接
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return conn;
//        return DruidDataSourceYJ.dataSource.getConnection();
    }




    // 通用的增删改操作---version 2.0 （考虑上事务）
    public static int update(Connection conn, String sql, Object... args) { // sql中占位符的个数与可变形参的长度相同！
        PreparedStatement ps = null;
        try {
            // 1.预编译sql语句，返回PreparedStatement的实例
            ps = conn.prepareStatement(sql);
            // 2.填充占位符
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);// 小心参数声明错误！！
            }
            // 3.执行
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 4.资源的关闭
            JDBCUtils.closeResource(null, ps);
        }
        return 0;
    }
    // 通用的查询操作，用于返回数据表中的一条记录（version 2.0：考虑上事务）
    public static <T> T getInstance(Connection conn, Class<T> clazz, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {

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

                    //获取每列类型
                    String columnTypeName = rsmd.getColumnTypeName(i + 1);
                    if(columnTypeName.equals("CLOB")){
                        columValue = rs.getString(i + 1);
                    }
                    if(columnTypeName.equals("TIMESTAMP")){
                        columValue=(Date)rs.getDate(i + 1);
                    }
                    // 给t对象指定的columnName属性，赋值为columValue：通过反射
                    Field[] declaredFields = clazz.getDeclaredFields();
                    for (Field f : declaredFields) {
                        f.setAccessible(true);
                        if(columnLabel.toUpperCase().equals(f.getName().toUpperCase())){
                            f.set(t, columValue);
                            break;
                        }
                    }
                }
                return t;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeResource(null, ps, rs);
        }

        return null;
    }
    // 通用的查询操作，用于返回数据表中的多条记录构成的集合（version 2.0：考虑上事务）
    public static <T> List<T> getForList(Connection conn, Class<T> clazz, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }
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

                    //获取每列类型
                    String columnTypeName = rsmd.getColumnTypeName(i + 1);
                    if(columnTypeName.equals("CLOB")){
                        columValue = rs.getString(i + 1);
                    }
                    if(columnTypeName.equals("TIMESTAMP")){
                        columValue=(Date)rs.getDate(i + 1);
                    }
                    // 给t对象指定的columnName属性，赋值为columValue：通过反射
                    Field[] declaredFields = clazz.getDeclaredFields();
                    for (Field f : declaredFields) {
                        f.setAccessible(true);
                        if(columnLabel.toUpperCase().equals(f.getName().toUpperCase())){
                            f.set(t, columValue);
                            break;
                        }
                    }
                }
                list.add(t);
            }

            return list;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeResource(null, ps, rs);

        }

        return null;
    }
    //用于查询特殊值的通用的方法
    public static <E> E getValue(Connection conn,String sql,Object...args){
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            for(int i = 0;i < args.length;i++){
                ps.setObject(i + 1, args[i]);

            }

            rs = ps.executeQuery();
            if(rs.next()){
                return (E) rs.getObject(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }finally{
            JDBCUtils.closeResource(null, ps, rs);
        }
        return null;

    }
    /**
     * 查询单条记录，返回Map<String, Object>
     * @param conn 数据库连接
     * @param sql  查询SQL,sql列名带_才能转
     * @param args 参数
     * @return Map<String, Object>，键为列名（小驼峰），值为列值
     */
    public static Map<String, Object> queryForMap(Connection conn, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }

            log.info("执行SQL: {}, 参数: {}", sql, Arrays.toString(args));

            rs = ps.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();

            if (rs.next()) {
                Map<String, Object> resultMap = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnLabel = rsmd.getColumnLabel(i);
                    Object columnValue = rs.getObject(i);

                    String columnTypeName = rsmd.getColumnTypeName(i);
                    if ("CLOB".equals(columnTypeName)) {
                        columnValue = rs.getString(i);
                    }
                    if ("TIMESTAMP".equals(columnTypeName)) {
                        columnValue = rs.getDate(i);
                    }

                    resultMap.put(StringUtils.toCamelCase(columnLabel), columnValue);
                }
                return resultMap;
            }
        } catch (SQLException e) {
            log.error("查询单条记录失败: {}, 参数: {}", sql, Arrays.toString(args), e);
            e.printStackTrace();
        } finally {
            JDBCUtils.closeResource(null, ps, rs);
        }
        return null;
    }

    /**
     * 查询多条记录，返回List<Map<String, Object>>
     * @param conn 数据库连接
     * @param sql 查询SQL,sql列名带_才能转
     * @param args 参数
     * @return List<Map<String, Object>>，每个Map代表一条记录，键为列名（小驼峰），值为列值
     */
    public static List<Map<String, Object>> queryForList(Connection conn, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                ps.setObject(i + 1, args[i]);
            }

            log.info("执行SQL: {}, 参数: {}", sql, Arrays.toString(args));

            rs = ps.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();

            List<Map<String, Object>> resultList = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> rowMap = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    String columnLabel = rsmd.getColumnLabel(i);
                    Object columnValue = rs.getObject(i);

                    String columnTypeName = rsmd.getColumnTypeName(i);
                    if ("CLOB".equals(columnTypeName)) {
                        columnValue = rs.getString(i);
                    }
                    if ("TIMESTAMP".equals(columnTypeName)) {
                        columnValue = rs.getDate(i);
                    }

                    rowMap.put(StringUtils.toCamelCase(columnLabel), columnValue);
                }
                resultList.add(rowMap);
            }

            log.info("查询结果数量: {}", resultList != null ? resultList.size() : 0);
            return resultList;
        } catch (SQLException e) {
            log.error("查询多条记录失败: {}, 参数: {}", sql, Arrays.toString(args), e);
            e.printStackTrace();
        } finally {
            JDBCUtils.closeResource(null, ps, rs);
        }
        return null;
    }

    /**
     *
     * @Description 关闭连接和Statement的操作
     * @author fgm
     * @date 上午9:12:40
     * @param conn
     * @param ps
     */
    public static void closeResource(Connection conn,Statement ps){
        try {
            if(ps != null)
                ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if(conn != null)
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    /**
     *
     * @Description 关闭资源操作
     * @author fgm
     * @date 上午10:21:15
     * @param conn
     * @param ps
     * @param rs
     */
    public static void closeResource(Connection conn,Statement ps,ResultSet rs){
        try {
            if(ps != null)
                ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if(conn != null)
                conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        try {
            if(rs != null)
                rs.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public static void dataRollback(Connection conn){
        try {
            if(conn!=null){
                conn.rollback();
            }
        } catch (Exception e1) {
            e1.printStackTrace();
            throw new RuntimeException("操作失败！未知原因");
        }
    }



}
