package com.yuejun.springboot.fgmjk.util;

import com.alibaba.fastjson.JSONObject;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;

import java.io.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * @author LJ
 * @date 2025/6/20$
 * @see
 */
@Slf4j
public class PuMethod {

    public static JSONObject method(Function<Connection, JSONObject> handler) {
        Connection conn = null;
        JSONObject returnData=new JSONObject();
        returnData.put("status", 200);
       try {
           conn = JDBCUtils.getConnection();
           conn.setAutoCommit(false);
           returnData.putAll(handler.apply(conn));
           conn.commit();
       }catch (SQLException e) {
           handleException(conn, returnData, e, "数据库操作失败");
       } catch (IllegalArgumentException e) {
           handleException(conn, returnData, e, "参数校验失败");
       } catch (Exception e) {
           handleException(conn, returnData, e, "异常信息");
       }finally {
           log.info(">>>>>>>>>>>>>>>>>>>>>>请求接口结束, 返回结果: {}", returnData);
           JDBCUtils.closeResource(conn, null, null);
       }
        return returnData;
    }

    public static <T> void method(Runnable handler) {
        Connection conn = null;
        T returnHandler=null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            handler.run();
            conn.commit();
        }catch (Exception e){
            JDBCUtils.dataRollback(conn);
        }finally {
            JDBCUtils.closeResource(conn, null, null);
        }

    }
    public static void handleException(Connection conn, JSONObject JS, Exception e, String messagePrefix) {
        JS.put("info", messagePrefix + ": " + e.getLocalizedMessage());
        JS.put("status", 510);
        log.error("{}: {}", messagePrefix, e.getMessage(), e);
        JDBCUtils.dataRollback(conn); // 回滚事务
    }

    public static <T extends Serializable> T deepCopy(T object) {
        try {
            ByteArrayOutputStream bos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(bos);
            oos.writeObject(object);
            oos.flush();
            oos.close();

            ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
            ObjectInputStream ois = new ObjectInputStream(bis);
            return (T) ois.readObject();
        } catch (Exception e) {
            throw new RuntimeException("深拷贝失败", e);
        }
    }
}
