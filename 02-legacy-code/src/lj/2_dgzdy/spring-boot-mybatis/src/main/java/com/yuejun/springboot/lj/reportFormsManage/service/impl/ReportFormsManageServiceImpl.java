package com.yuejun.springboot.lj.reportFormsManage.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtil;
import com.yuejun.springboot.lj.bidConfigure.entity.BidConfigureDetail;
import com.yuejun.springboot.lj.entity.WorkShop;
import com.yuejun.springboot.lj.reportFormsManage.entity.ReportForms;
import com.yuejun.springboot.lj.reportFormsManage.entity.ReportFormsDetail;
import com.yuejun.springboot.lj.reportFormsManage.entity.dto.ReportFormsDto;
import com.yuejun.springboot.lj.reportFormsManage.service.ReportFormsManageService;
import com.yuejun.springboot.lj.reportFormsManage.sql.ReportFormsManageSql;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.yuejun.springboot.lj.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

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
