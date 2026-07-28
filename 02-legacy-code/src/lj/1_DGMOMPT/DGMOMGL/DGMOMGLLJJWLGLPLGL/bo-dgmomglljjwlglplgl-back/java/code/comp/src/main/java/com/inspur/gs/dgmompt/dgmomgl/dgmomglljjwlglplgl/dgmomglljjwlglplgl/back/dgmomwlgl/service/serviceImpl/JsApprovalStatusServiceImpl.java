package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.serviceImpl;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.AddWorkingHoursApprovalDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomLxBlankingSheetBl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.DgMomptDgmomglLxJsspmx;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.Order;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.service.JsApprovalStatusService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class JsApprovalStatusServiceImpl implements JsApprovalStatusService {
    private Logger logger = LoggerFactory.getLogger(JsApprovalStatusServiceImpl.class);


    public void submitJsApprovalStatus(String dataId){
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String selectSpMxSql = "select SETTLEMENTDETAILID FROM DGMOMPTDGMOMGLLXJSSPMXB where MOMDATASTATE = '0' ";
            //查询结算审批明细表的ID
            StringBuilder querySql = new StringBuilder(selectSpMxSql);
            querySql.append(" and PARENTID = '" + dataId + "'");

            List<String> idList = new ArrayList<>();
            List<DgMomptDgmomglLxJsspmx> dataList = JDBCUtils.getForList(conn,DgMomptDgmomglLxJsspmx.class,querySql.toString());
            if(StringUtil.isNotEmpty(dataList) && dataList.size() >= 0){
                idList = dataList.stream().map(DgMomptDgmomglLxJsspmx::getSettlementDetailId).distinct().collect(Collectors.toList());
            }
            // 如果有ID列表，更新IsApprove=1
            if (idList != null && !idList.isEmpty()) {
                String inClause = StringUtils.conversionDataForIn(String.join(",", idList));
                String updateSql = "UPDATE DGMOMPTDGMOMGLLXWXWWJSMX SET IsApprove = 1 WHERE ID IN (" + inClause + ")";
                int updateCount = JDBCUtils.update(conn, updateSql);
                logger.info("更新结算审批明细表IsApprove字段，更新条数: " + updateCount);
            }
            
            conn.commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(null, ps, rs);
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    @Override
    public void rejectJsApprovalStatus(String dataId) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);

            String selectSpMxSql = "select SETTLEMENTDETAILID FROM DGMOMPTDGMOMGLLXJSSPMXB where MOMDATASTATE = '0' ";
            //查询结算审批明细表的ID
            StringBuilder querySql = new StringBuilder(selectSpMxSql);
            querySql.append(" and PARENTID = '" + dataId + "'");

            List<String> idList = new ArrayList<>();
            List<DgMomptDgmomglLxJsspmx> dataList = JDBCUtils.getForList(conn,DgMomptDgmomglLxJsspmx.class,querySql.toString());
            if(StringUtil.isNotEmpty(dataList) && dataList.size() >= 0){
                idList = dataList.stream().map(DgMomptDgmomglLxJsspmx::getSettlementDetailId).distinct().collect(Collectors.toList());
            }
            // 如果有ID列表，更新IsApprove=1
            if (idList != null && !idList.isEmpty()) {
                String inClause = StringUtils.conversionDataForIn(String.join(",", idList));
                String updateSql = "UPDATE DGMOMPTDGMOMGLLXWXWWJSMX SET IsApprove = 0 WHERE ID IN (" + inClause + ")";
                int updateCount = JDBCUtils.update(conn, updateSql);
                logger.info("更新结算审批明细表IsApprove字段，更新条数: " + updateCount);
            }

            conn.commit();
        } catch (RuntimeException e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            JDBCUtils.closeResource(null, ps, rs);
            JDBCUtils.closeResource(conn, null, null);
        }
    }
}
