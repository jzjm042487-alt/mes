package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils;

import com.alibaba.fastjson.JSONObject;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.function.Function;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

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
       } catch (SQLException e) {
           handleException(conn, returnData, e, "数据库操作失败");
       } catch (IllegalArgumentException e) {
           handleException(conn, returnData, e, "参数校验失败");
       } catch (Exception e) {
           handleException(conn, returnData, e, "异常信息");
       }finally {
           JDBCUtils.closeResource(conn, null, null);
       }
        return returnData;
    }
    public static JSONObject methodThrowsExceptionException(Function<Connection, JSONObject> handler) {
        Connection conn = null;
        JSONObject returnData=new JSONObject();
        returnData.put("status", 200);
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            returnData.putAll(handler.apply(conn));
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, returnData, e, "数据库操作失败");
            throw new RuntimeException("数据库操作失败: " + e.getLocalizedMessage());
        } catch (IllegalArgumentException e) {
            handleException(conn, returnData, e, "参数校验失败");
            throw new RuntimeException("参数校验失败: " + e.getLocalizedMessage());
        } catch (Exception e) {
            handleException(conn, returnData, e, "异常信息");
            throw new RuntimeException("系统异常: " + e.getLocalizedMessage());
        }finally {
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
}
