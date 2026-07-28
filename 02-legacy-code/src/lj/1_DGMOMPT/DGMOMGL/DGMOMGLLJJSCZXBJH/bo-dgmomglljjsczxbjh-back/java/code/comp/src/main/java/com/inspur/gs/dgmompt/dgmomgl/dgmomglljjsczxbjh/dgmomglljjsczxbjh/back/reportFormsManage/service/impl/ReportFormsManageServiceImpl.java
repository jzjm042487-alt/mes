package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity.ReportForms;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity.ReportFormsDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.entity.dto.ReportFormsDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.service.ReportFormsManageService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.reportFormsManage.sql.ReportFormsManageSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;


/**
 * @author LJ
 * @date 2025/2/6$
 * @see
 */
@Service
@Slf4j
public class ReportFormsManageServiceImpl implements ReportFormsManageService {
    JDBCUtils jdbcUtils = new JDBCUtils();

    @Override
    public JSONObject queryReportData(ReportFormsDto dto) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报表管理首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取报表管理首页数据开始, 输入参数: {}", dto);
            List<ReportForms> data = jdbcUtils.getForList(conn, ReportForms.class, PublicDataSql.pageDataSql(ReportFormsManageSql.queryData(ReportFormsManageSql.queryReportDataSql,  dto), dto.getPageSize(), dto.getCurrentPage()));
            BigDecimal total = jdbcUtils.getValue(conn, PublicDataSql.countDataSql(ReportFormsManageSql.queryData(ReportFormsManageSql.queryReportDataSql,  dto)));
            JS.put("total", total == null ? new BigDecimal("0") : total);
            JS.put("data", ObjectUtil.isEmpty(data)?  new ArrayList<>() : data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取报表管理首页数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject queryReportDetailData(ReportFormsDto dto) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报表管理明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcUtils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取报表管理明细数据开始, 输入参数: {}", dto);
            List<ReportFormsDetail> details = jdbcUtils.getForList(conn, ReportFormsDetail.class, ReportFormsManageSql.queryData(ReportFormsManageSql.queryReportDetailDataSql,dto), dto.getId());
            JS.put("data", details);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取报表管理明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

}
