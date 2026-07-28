package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils;



import oracle.jdbc.driver.OracleConnection;

import java.lang.reflect.Field;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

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
        return DruidDataSourceYJ.dataSource.getConnection();
    }




    // 通用的增删改操作---version 2.0 （考虑上事务）
    public static int update(Connection conn, String sql, Object... args) throws Exception{ // sql中占位符的个数与可变形参的长度相同！
        PreparedStatement ps = null;

        conn = conn.unwrap(OracleConnection.class);
        // 1.预编译sql语句，返回PreparedStatement的实例
        ps = conn.prepareStatement(sql);
        // 2.填充占位符
        for (int i = 0; i < args.length; i++) {
            ps.setObject(i + 1, args[i]);// 小心参数声明错误！！
        }
        // 3.执行
        return ps.executeUpdate();
    }
    public void testJdbcBathHandleByPrepareStatement(Connection conn) throws Exception {
        long starttime = System.currentTimeMillis();
        PreparedStatement ps = null;
        conn = JDBCUtils.getConnection();
        String sql = "insert into testbatch(id,name) values(?,?)";
        ps = conn.prepareStatement(sql);
        for (int i = 1; i < 1000008; i++) { //i=1000 2000
            ps.setInt(1, i);
            ps.setString(2, "aa" + i);
            ps.addBatch();
            if (i % 1000 == 0) {
                ps.executeBatch();
                ps.clearBatch();
            }
        }
        ps.executeBatch();

        long endtime = System.currentTimeMillis();
        System.out.println("程序花费时间：" + (endtime - starttime) / 1000 + "秒！！");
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
            conn = conn.unwrap(OracleConnection.class);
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


//    public static void dataRollback(Connection conn){
//        try {
//            if(conn!=null){
//                conn.rollback();
//            }
//        } catch (Exception e1) {
//            e1.printStackTrace();
//            throw new RuntimeException("操作失败！未知原因");
//        }
//    }

    public static void dataRollback(Connection conn) {
        try {
            if (conn != null) {
                conn = conn.unwrap(OracleConnection.class);
                conn.rollback();
            }
        } catch (Exception e1) {
            e1.printStackTrace();
            throw new RuntimeException("操作失败！未知原因");
        }
    }



}
