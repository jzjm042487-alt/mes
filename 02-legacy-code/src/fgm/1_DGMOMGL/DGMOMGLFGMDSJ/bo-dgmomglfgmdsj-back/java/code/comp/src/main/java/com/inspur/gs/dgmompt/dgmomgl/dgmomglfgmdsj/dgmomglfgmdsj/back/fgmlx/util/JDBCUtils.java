package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.util;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.ConstantAllocation;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.lx.dsj.WeldData;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 数据库连接工具
 * fgm
 */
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
        String URL = ConstantAllocation.ORACLE_JDBC_INFO_NEW_31;
        String USERNAME = "bfdev0";
        String PASSWORD = "aaaaaa";
        String DRIVER_CLASSNAME = "oracle.jdbc.driver.OracleDriver";
        // 2.加载驱动
        Class.forName(DRIVER_CLASSNAME);
        // 3.获取连接
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        return conn;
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
            JDBCUtils.dataRollback(conn);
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
            JDBCUtils.dataRollback(conn);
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
            JDBCUtils.dataRollback(conn);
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
            JDBCUtils.dataRollback(conn);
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


    // 通用的查询操作，用于返回数据表中的一条记录（version 2.0：考虑上事务）
    public static <T> T getInstanceClob(Connection conn, Class<T> clazz, String blobColumn, String sql, Object... args) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        InputStream inputStream = null;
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
                    Field[] declaredFields = clazz.getDeclaredFields();
                    for (Field f : declaredFields) {
                        f.setAccessible(true);
                        if (columnLabel.toUpperCase().equals(f.getName().toUpperCase())) {
                            //处理大字段类型；
                            if (columnLabel.toUpperCase().equals(blobColumn.toUpperCase())) {
                                Clob clobValues = rs.getClob(i + 1);
                                if (clobValues != null) {
//                                    inputStream = clobValues.getAsciiStream();
//                                    byte[] bytes = StringUtils.streamToByte(inputStream);
                                    String content = clobValues.getSubString((long)1,(int)clobValues.length());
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
            JDBCUtils.closeResource(null, ps, rs);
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


}
