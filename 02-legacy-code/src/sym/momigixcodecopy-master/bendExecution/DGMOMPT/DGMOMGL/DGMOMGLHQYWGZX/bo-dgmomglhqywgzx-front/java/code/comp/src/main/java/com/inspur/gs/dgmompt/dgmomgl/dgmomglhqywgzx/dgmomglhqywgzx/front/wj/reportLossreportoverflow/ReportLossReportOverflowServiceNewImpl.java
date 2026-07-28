package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow;

import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.PageUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.reportLossreportoverflow.dao.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util.AjaxResult;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.wj.util.WJUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.core.session.CafSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportLossReportOverflowServiceNewImpl implements ReportLossReportOverflowNewService{
    private static final Logger log = LoggerFactory.getLogger(ReportLossReportOverflowServiceNewImpl.class);

    public AjaxResult getCurrentDate() {
        JSONObject js = new JSONObject();
        js.put("date", this.generateId());
        return AjaxResult.success(js);
    }

    public AjaxResult getUser() {
        JSONObject js = new JSONObject();
        QueryUserDao queryUserDao = new QueryUserDao();
        CafSession curSession = CAFContext.current.getCurrentSession();
        queryUserDao.setID(curSession.getUserId());
        queryUserDao.setUSERNAME(curSession.getUserName());
//        String userName = "admin";
//        String userId = "admin";
        js.put("user", queryUserDao);
        return AjaxResult.success(js);
    }

    public AjaxResult queryUsers(QueryUserInputDao queryUserInputDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String sql = "SELECT ID,NAME_CHS as USERNAME FROM GSPUSER  WHERE NAME_CHS LIKE '%" + queryUserInputDao.getName() + "%' ";
            log.info("查询用户信息:{}", sql);
            List<QueryUserDao> userList = JDBCUtils.getForList(conn, QueryUserDao.class, StringUtils.getPageSqlByOracle(sql, queryUserInputDao.getTotal(), queryUserInputDao.getPageNumber()).toString(), new Object[0]);
            js.put("user", userList);
            conn.commit();
            AjaxResult var6 = AjaxResult.success("查询用户信息成功", js);
            return var6;
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            var5 = AjaxResult.error("查询用户信息失败", var10.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryIntoStorageReservoirArea(QueryReservoirAreaDao queryReservoirAreaDao) {
        String sql = "";
        Connection conn = null;
        JSONObject js = new JSONObject();

        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            AjaxResult var13;
            if ("0".equals(queryReservoirAreaDao.getState())) {
                if (queryReservoirAreaDao.getHouseId().isEmpty()) {
                    var13 = AjaxResult.error("仓库id不能为空");
                    return var13;
                }

                sql = sql + ReportLossReportOverflowSqlEnum.QUERY_IntoStorage_ReservoirArea_SQL.getValue() + queryReservoirAreaDao.getHouseId() + "'  GROUP BY hw.ID ,hw.MOMGOODSALLOCATION,hw.MOMGOODSALLOCATION,ck.ID ,  ck.MOMWAREHOUSENAME ,kq.ID ,kq.MOMRESERVOIRAREANAME";
                log.info("查询报溢入库货位信息:{}", sql);
                List<QueryIntoStorageReservoirAreaDao> queryIntoStorageReservoirAreaList = JDBCUtils.getForList(conn, QueryIntoStorageReservoirAreaDao.class, sql, new Object[0]);
                js.put("queryIntoStorageReservoirAreaList", queryIntoStorageReservoirAreaList);
            } else if ("1".equals(queryReservoirAreaDao.getState())) {
                if (!StrUtil.isNotEmpty(queryReservoirAreaDao.getHouseId())) {
                    var13 = AjaxResult.error("仓库id不能为空");
                    return var13;
                }

                String houseIdSql = "SELECT bb.MOMGOODSALLOCATION AS FREIGHTID  FROM   DGMOMPTDGMOMGLSYMLJCRKBB bb  WHERE bb.MOMWAREHOUSEID ='" + queryReservoirAreaDao.getHouseId() + "' ";
                List<QueryIntoStorageReservoirAreaDao> reservoirAreaList = JDBCUtils.getForList(conn, QueryIntoStorageReservoirAreaDao.class, houseIdSql, new Object[0]);
                sql = sql + ReportLossReportOverflowSqlEnum.QUERY_ReservoirArea_SQL.getValue();
                int i = 0;

                while(true) {
                    if (i >= reservoirAreaList.size()) {
                        sql = sql + " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck  ON ck.ID =hw.MOMWAREHOUSENAME  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq  ON kq.ID  = hw.MOMRESERVOIRAREAMESSAGE  WHERE bb.MOMWAREHOUSEID ='" + queryReservoirAreaDao.getHouseId() + "'  GROUP BY bb.MOMGOODSALLOCATION,hw.MOMGOODSALLOCATION, ck.ID ,ck.MOMWAREHOUSENAME,kq.id,kq.MOMRESERVOIRAREANAME ";
                        log.info("查询报损出库货位信息:{}", sql);
                        List<QueryIntoStorageReservoirAreaDao> queryIntoStorageReservoirAreaList = JDBCUtils.getForList(conn, QueryIntoStorageReservoirAreaDao.class, sql, new Object[0]);
                        js.put("queryIntoStorageReservoirAreaList", queryIntoStorageReservoirAreaList);
                        break;
                    }

                    if (i == reservoirAreaList.size() - 1) {
                        sql = sql + "'" + ((QueryIntoStorageReservoirAreaDao)reservoirAreaList.get(i)).getFREIGHTID() + "')";
                    } else {
                        sql = sql + "'" + ((QueryIntoStorageReservoirAreaDao)reservoirAreaList.get(i)).getFREIGHTID() + "',";
                    }

                    ++i;
                }
            }

            conn.commit();
            var13 = AjaxResult.success("查询货位信息成功", js);
            return var13;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            AjaxResult var6 = AjaxResult.error("查询货位信息失败", var11.getMessage());
            return var6;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }
    }

    public AjaxResult queryReportOverflowIntoStorage(QueryReportOverflowStorageInputDao queryReportOverflowStorageInputDao) {
        String mOMCODE = queryReportOverflowStorageInputDao.getMOMCODE();
        String momdocumenttime = queryReportOverflowStorageInputDao.getMOMONDOCUMENTTIME();
        String momoffdocumenttime = queryReportOverflowStorageInputDao.getMOMOFFDOCUMENTTIME();
        String mOMWAREHOUSENAME = queryReportOverflowStorageInputDao.getMOMWAREHOUSENAME();
        String mOMDOCUMENTSTATE = queryReportOverflowStorageInputDao.getMOMDOCUMENTSTATE();
        String mOMJOBNUMBER = queryReportOverflowStorageInputDao.getMOMJOBNUMBER();
        String mOMPARTSDRAWINGNUMBER = queryReportOverflowStorageInputDao.getMOMPARTSDRAWINGNUMBER();
        String dRAWING = queryReportOverflowStorageInputDao.getDRAWING();
        String mOMHANDLEDBY = queryReportOverflowStorageInputDao.getMOMHANDLEDBY();
        String sql = ReportLossReportOverflowSqlEnum.QUERY_BSCK_OR_BYRK_SQL.getValue();
        Connection conn = null;
        JSONObject js = new JSONObject();
        Integer total = 0;

        AjaxResult var16;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            sql = "0".equals(queryReportOverflowStorageInputDao.getState()) ? sql + "5'" : sql + "4'";
            if (!ObjectUtils.isEmpty(queryReportOverflowStorageInputDao)) {
                StringBuilder query = this.queryLjk(queryReportOverflowStorageInputDao, sql, mOMJOBNUMBER, mOMPARTSDRAWINGNUMBER, dRAWING, mOMHANDLEDBY, mOMWAREHOUSENAME, mOMCODE, momdocumenttime, momoffdocumenttime, mOMDOCUMENTSTATE);
                List<QueryReportOverflowIntoStorageDao> queryReportOverflowIntoStorageList = JDBCUtils.getForList(conn, QueryReportOverflowIntoStorageDao.class, query.toString(), new Object[0]);
                PageUtil.setFirstPageNo(1);
                log.info("查询报溢入库/报损出库:{}", query);
                List<QueryReportOverflowIntoStorageDao> pageList = ListUtil.page(queryReportOverflowStorageInputDao.getPageNumber(), queryReportOverflowStorageInputDao.getTotal(), queryReportOverflowIntoStorageList);
                if (!CollectionUtils.isEmpty(pageList)) {
                    Iterator var18 = pageList.iterator();

                    while(var18.hasNext()) {
                        QueryReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao = (QueryReportOverflowIntoStorageDao)var18.next();
                        if ("0".equals(queryReportOverflowIntoStorageDao.getMOMDOCUMENTSTATE())) {
                            queryReportOverflowIntoStorageDao.setMOMDOCUMENTSTATENAME("已完成");
                        } else if ("1".equals(queryReportOverflowIntoStorageDao.getMOMDOCUMENTSTATE())) {
                            queryReportOverflowIntoStorageDao.setMOMDOCUMENTSTATENAME("存草稿");
                        } else if ("2".equals(queryReportOverflowIntoStorageDao.getMOMDOCUMENTSTATE())) {
                            queryReportOverflowIntoStorageDao.setMOMDOCUMENTSTATENAME("已红冲");
                        }

                        if ("4".equals(queryReportOverflowIntoStorageDao.getMOMDOCUMENTTYPE())) {
                            queryReportOverflowIntoStorageDao.setMOMDOCUMENTTYPENAME("报损入库");
                        } else if ("5".equals(queryReportOverflowIntoStorageDao.getMOMDOCUMENTTYPE())) {
                            queryReportOverflowIntoStorageDao.setMOMDOCUMENTTYPENAME("报溢入库");
                        }
                    }

                    pageList = (List)pageList.stream().sorted(Comparator.comparing(QueryReportOverflowIntoStorageDao::getMOMDOCUMENTTIME).reversed()).collect(Collectors.toList());
                    total = ObjectUtil.isEmpty(queryReportOverflowIntoStorageList) ? 0 : queryReportOverflowIntoStorageList.size();
                }

                js.put("queryReportOverflowIntoStorageList", pageList);
                js.put("total", total);
            }

            conn.commit();
            AjaxResult var25 = AjaxResult.success("查询报溢入库/报损出库成功", js);
            return var25;
        } catch (Exception var23) {
            JDBCUtils.dataRollback(conn);
            var23.printStackTrace();
            var16 = AjaxResult.error("查询报溢入库/报损出库失败", var23.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var16;
    }

    public AjaxResult queryReportOverflowIntoStorageDetails(QueryReportOverflowDetailsDao queryReportOverflowDetailsDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String byrkSql = ReportLossReportOverflowSqlEnum.QUERY_REPORT_OVERFLOW_INTO_STORAGE.getValue();
            if (!ObjectUtils.isEmpty(queryReportOverflowDetailsDao)) {
                if (StringUtils.isNotEmpty(queryReportOverflowDetailsDao.getId())) {
                    Integer size = 0;
                    if ("0".equals(queryReportOverflowDetailsDao.getState())) {
                        byrkSql = byrkSql + "AND ljcrk.id ='" + queryReportOverflowDetailsDao.getId() + "'";
                        log.info("查询报溢入库明细:{}", byrkSql);
                        List<QueryReportOverflowIntoStorageDao> queryReportOverflowList = this.getQueryReportOverflowIntoStorageList(byrkSql, conn);
                        js.put("queryReportOverflowIntoStorageList", queryReportOverflowList);
                    } else if ("1".equals(queryReportOverflowDetailsDao.getState())) {
                        String bsckSql = ReportLossReportOverflowSqlEnum.QUERY_BSCK_SQL.getValue();
                        bsckSql = bsckSql + "AND ljcrk.id ='" + queryReportOverflowDetailsDao.getId() + "'";
                        log.info("查询报损出库明细:{}", bsckSql);
                        List<QueryReportOverflowIntoStorageDao> queryReportOverflowIntoStorageList = this.getQueryReportOverflowIntoStorageList(bsckSql, conn);
                        js.put("queryReportOverflowIntoStorageList", queryReportOverflowIntoStorageList);
                    } else {
                        AjaxResult.error("查询报溢入库/报损出库 状态错误!");
                    }
                }
            } else {
                AjaxResult.error("查询报溢入库/报损出库 明细参数为空!");
            }

            conn.commit();
            var5 = AjaxResult.success("查询报溢入库/报损出库 明细成功", js);
            return var5;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询报溢入库/报损出库 明细失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult updateReportOverflowIntoStorageDetails(@RequestBody UpdateReportOverflowDetailsDao updateReportOverflowDetailsDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String updateLjcrkSql = " update DGMOMPTDGMOMLJCRKSYM set MOMDOCUMENTSTATE ='0'";
            StringBuilder sql = new StringBuilder(updateLjcrkSql);
            if (Optional.ofNullable(updateReportOverflowDetailsDao.getLjcrkId()).filter((v) -> {
                return !v.trim().isEmpty();
            }).isPresent()) {
                sql.append("where id = '").append(updateReportOverflowDetailsDao.getLjcrkId()).append("' ");
                log.info("修改零件出入库状态:{}", updateLjcrkSql);
                WJUtils.handleExceptions(JDBCUtils.update(conn, sql.toString(), new Object[0]), "修改零件出入库状态");
            }

            if (StringUtils.isNotEmpty(updateReportOverflowDetailsDao.getMOMCURRENTINVENTORY()) && StringUtils.isNotEmpty(updateReportOverflowDetailsDao.getMOMNUMBER()) && StringUtils.isNotEmpty(updateReportOverflowDetailsDao.getLjcrkmxId())) {
                String updateLjcrkmxSql = " update DGMOMPTDGMOMLJCRKMXSYM set MOMCURRENTINVENTORY ='" + updateReportOverflowDetailsDao.getMOMCURRENTINVENTORY() + "', MOMNUMBER ='" + updateReportOverflowDetailsDao.getMOMNUMBER() + "' where id ='" + updateReportOverflowDetailsDao.getLjcrkmxId() + "'";
                log.info("修改报损出库明细:{}", updateLjcrkmxSql);
                WJUtils.handleExceptions(JDBCUtils.update(conn, updateLjcrkmxSql, new Object[0]), "修改报损出库明细");
            }

            conn.commit();
            AjaxResult var13 = AjaxResult.success("修改报溢入库/报损出库成功", js);
            return var13;
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            var5 = AjaxResult.error("修改报溢入库/报损出库失败", var10.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    private List<QueryReportOverflowIntoStorageDao> getQueryReportOverflowIntoStorageList(String sql, Connection conn) {
        return JDBCUtils.getForList(conn, QueryReportOverflowIntoStorageDao.class, sql, new Object[0]);
    }

    public AjaxResult addReportLossOutWarehouse(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao) {
        this.addReportOverflowIntoStorageSql(queryReportOverflowIntoStorageDao);
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if ("0".equals(queryReportOverflowIntoStorageDao.getIsRed())) {
                String crkSql = ReportLossReportOverflowSqlEnum.ADD_REPORT_LOSSOUT_WAREHOUSE_SQL.getValue();
                if (!ObjectUtils.isEmpty(queryReportOverflowIntoStorageDao)) {
                    Timestamp timestamp = new Timestamp(queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDON().getTime());
                    String uuid = UUID.randomUUID().toString();
                    this.queryLjCode(queryReportOverflowIntoStorageDao, conn);
                    this.addLjcrkBsck(queryReportOverflowIntoStorageDao, crkSql, uuid, timestamp, conn);
                    Iterator var18 = queryReportOverflowIntoStorageDao.getReportOverflowIntoStorageDao().iterator();

                    while(var18.hasNext()) {
                        ReportOverflowIntoStorageDao reportOverflowIntoStorageDao = (ReportOverflowIntoStorageDao)var18.next();
                        this.addLjcrkmxBsck(queryReportOverflowIntoStorageDao, reportOverflowIntoStorageDao, timestamp, uuid, conn);
                        this.updateBsckBb(queryReportOverflowIntoStorageDao, reportOverflowIntoStorageDao, conn);
                    }
                }
            } else if ("1".equals(queryReportOverflowIntoStorageDao.getIsRed()) && !ObjectUtils.isEmpty(queryReportOverflowIntoStorageDao)) {
                Timestamp timestamp = new Timestamp(queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDON().getTime());
                Iterator var15 = queryReportOverflowIntoStorageDao.getReportOverflowIntoStorageDao().iterator();

                while(var15.hasNext()) {
                    ReportOverflowIntoStorageDao reportOverflowIntoStorage = (ReportOverflowIntoStorageDao)var15.next();
                    String mxSql = ReportLossReportOverflowSqlEnum.ADD_RED_PART_DETAILS_SQL.getValue();
                    this.addRedLjcrkBsck(queryReportOverflowIntoStorageDao, reportOverflowIntoStorage, mxSql, timestamp, conn);
                    this.updateRedBsckBb(queryReportOverflowIntoStorageDao, reportOverflowIntoStorage, conn);
                }
            }

            conn.commit();
            AjaxResult var14 = AjaxResult.success("新增报损出库成功");
            return var14;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("新增报损出库失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult addReportOverflowIntoStorage(AddReportOverflowIntoStorageDao addReportOverflowIntoStorageDao) {
        this.addReportOverflowIntoStorageSql(addReportOverflowIntoStorageDao);
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if ("0".equals(addReportOverflowIntoStorageDao.getIsRed())) {
                String crkSql = ReportLossReportOverflowSqlEnum.ADD_REPORT_OVERFLOW_INTO_STORAGE_SQL.getValue();
                if (ObjectUtil.isNotEmpty(addReportOverflowIntoStorageDao)) {
                    Timestamp timestamp = new Timestamp(addReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDON().getTime());
                    String uuid = UUID.randomUUID().toString();
                    this.queryLjCode(addReportOverflowIntoStorageDao, conn);
                    this.addLjcrkByrk(addReportOverflowIntoStorageDao, crkSql, uuid, timestamp, conn);
                    Iterator var20 = addReportOverflowIntoStorageDao.getReportOverflowIntoStorageDao().iterator();

                    while(var20.hasNext()) {
                        ReportOverflowIntoStorageDao reportOverflowIntoStorage = (ReportOverflowIntoStorageDao)var20.next();
                        this.addLjcrkmxByrk(addReportOverflowIntoStorageDao, reportOverflowIntoStorage, timestamp, uuid, conn);
                        QueryBbDataDao queryBbDataDao = this.queryBbData(addReportOverflowIntoStorageDao, reportOverflowIntoStorage);
                        QueryUserDao queryUserDao = this.queryBbData(queryBbDataDao, conn);
                        this.saveBbData(queryBbDataDao, queryUserDao, addReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY(), timestamp, conn);
                    }
                }
            } else if ("1".equals(addReportOverflowIntoStorageDao.getIsRed()) && !ObjectUtils.isEmpty(addReportOverflowIntoStorageDao)) {
                Timestamp timestamp = new Timestamp(addReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDON().getTime());
                Iterator var17 = addReportOverflowIntoStorageDao.getReportOverflowIntoStorageDao().iterator();

                while(var17.hasNext()) {
                    ReportOverflowIntoStorageDao reportOverflowIntoStorage = (ReportOverflowIntoStorageDao)var17.next();
                    this.addRedLjcrkmx(addReportOverflowIntoStorageDao, reportOverflowIntoStorage, timestamp, conn);
                    QueryBbDataDao queryBbDataDao = this.queryBbData(addReportOverflowIntoStorageDao, reportOverflowIntoStorage);
                    QueryUserDao queryUserDao = this.queryBbData(queryBbDataDao, conn);
                    this.updateByrkBb(queryBbDataDao, queryUserDao, conn);
                }
            }

            conn.commit();
            AjaxResult var16 = AjaxResult.success("新增报溢入库成功");
            return var16;
        } catch (Exception var13) {
            JDBCUtils.dataRollback(conn);
            var13.printStackTrace();
            var4 = AjaxResult.error("新增报溢入库失败", var13.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    private void queryLjCode(AddReportOverflowIntoStorageDao addReportOverflowIntoStorageDao, Connection conn) {
        String date = this.generateId();
        String str = "SELECT MOMCODE FROM DGMOMPTDGMOMLJCRKSYM WHERE MOMCODE LIKE'%" + date + "%'ORDER BY MOMCODE DESC";
        List<QueryReportOverflowIntoStorageDao> codeList = JDBCUtils.getForList(conn, QueryReportOverflowIntoStorageDao.class, str, new Object[0]);
        if (ObjectUtil.isNotEmpty(codeList)) {
            addReportOverflowIntoStorageDao.setMOMCODE(date + WJUtils.generateCode(((QueryReportOverflowIntoStorageDao)codeList.get(0)).getMOMCODE()));
        } else {
            addReportOverflowIntoStorageDao.setMOMCODE(date + "0001");
        }

    }

    private void updateByrkBb(QueryBbDataDao queryBbDataDao, QueryUserDao queryUserDao, Connection conn) {
        String updateBb = " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB  SET  CURRENTINVENTORY=CURRENTINVENTORY -'" + queryBbDataDao.getYKSL() + "' WHERE ID='" + queryUserDao.getID() + "'";
        log.info("修改报溢入库报表当前库存:{}", updateBb);
        JDBCUtils.update(conn, updateBb, new Object[0]);
    }

    private void addLjcrkmxByrk(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorage, Timestamp timestamp, String uuid, Connection conn) {
        String mxSql = ReportLossReportOverflowSqlEnum.ADD_PART_DETAILS_SQL.getValue();
        mxSql = mxSql + " '" + UUID.randomUUID() + "','" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_LASTCHANGEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMDATASTATE() + "',";
        mxSql = mxSql + (StrUtil.isNotEmpty(reportOverflowIntoStorage.getMOMBOXNO()) ? "'" + reportOverflowIntoStorage.getMOMBOXNO() + "'," : "'',");
        mxSql = mxSql + "'0','" + reportOverflowIntoStorage.getMOMGOODSALLOCATION() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + reportOverflowIntoStorage.getMOMNUMBER() + "','" + reportOverflowIntoStorage.getMOMPARTLIST() + "','0','" + reportOverflowIntoStorage.getMOMRESERVOIRAREA() + "','" + uuid + "','" + reportOverflowIntoStorage.getMOMNOTES() + "')";
        log.info("新增零件出入库明细 报溢入库:{}", mxSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, mxSql, new Object[0]), "新增零件出入库明细 报溢入库");
    }

    private void addLjcrkByrk(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, String crkSql, String uuid, Timestamp timestamp, Connection conn) {
        crkSql = crkSql + "'" + uuid + "','" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_LASTCHANGEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMDATASTATE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'BYD" + queryReportOverflowIntoStorageDao.getMOMCODE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMDOCUMENTTYPE() + "','" + queryReportOverflowIntoStorageDao.getMOMHANDLEDBYID() + "','" + queryReportOverflowIntoStorageDao.getMOMPRODUCTIONPLAN() + "','" + queryReportOverflowIntoStorageDao.getMOMWAREHOUSEID() + "','" + queryReportOverflowIntoStorageDao.getMOMDOCUMENTSTATE() + "','LJRK" + queryReportOverflowIntoStorageDao.getMOMCODE() + "','" + queryReportOverflowIntoStorageDao.getMOMREMARK() + "')";
        log.info("新增零件出入库 报溢入库:{}", crkSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, crkSql, new Object[0]), "新增零件出入库 报溢入库");
    }

    private void addRedLjcrkmx(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorage, Timestamp timestamp, Connection conn) {
        String mxSql = ReportLossReportOverflowSqlEnum.ADD_RED_PART_DETAILS_SQL.getValue();
        mxSql = mxSql + " '" + UUID.randomUUID() + "','" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_LASTCHANGEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMDATASTATE() + "',";
        mxSql = mxSql + (StrUtil.isNotEmpty(reportOverflowIntoStorage.getMOMBOXNO()) ? "'" + reportOverflowIntoStorage.getMOMBOXNO() + "'," : "'',");
        mxSql = mxSql + "'0','" + reportOverflowIntoStorage.getMOMGOODSALLOCATION() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'-" + reportOverflowIntoStorage.getMOMNUMBER() + "','" + reportOverflowIntoStorage.getMOMPARTLIST() + "','" + reportOverflowIntoStorage.getMOMRESERVOIRAREA() + "','1','" + queryReportOverflowIntoStorageDao.getLJCRKID() + "','" + queryReportOverflowIntoStorageDao.getLjccrkmxId() + "','" + reportOverflowIntoStorage.getMOMNOTES() + "')";
        log.info("新增红冲零件出入库明细:{}", mxSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, mxSql, new Object[0]), "新增红冲零件出入库明细");
    }

    private QueryBbDataDao queryBbData(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorage) {
        QueryBbDataDao queryBbDataDao = new QueryBbDataDao();
        queryBbDataDao.setCKID(queryReportOverflowIntoStorageDao.getMOMWAREHOUSEID());
        queryBbDataDao.setHWID(reportOverflowIntoStorage.getMOMGOODSALLOCATION());
        queryBbDataDao.setKQID(reportOverflowIntoStorage.getMOMRESERVOIRAREA());
        queryBbDataDao.setLJID(reportOverflowIntoStorage.getMOMPARTLIST());
        queryBbDataDao.setSCJHID(queryReportOverflowIntoStorageDao.getMOMPRODUCTIONPLAN());
        if (StrUtil.isNotEmpty(reportOverflowIntoStorage.getMOMBOXNO())) {
            queryBbDataDao.setXH(reportOverflowIntoStorage.getMOMBOXNO());
        } else {
            queryBbDataDao.setXH("");
        }

        queryBbDataDao.setYKSL(new BigDecimal(reportOverflowIntoStorage.getMOMNUMBER()));
        queryBbDataDao.setDQKC(new BigDecimal(reportOverflowIntoStorage.getMOMNUMBER()));
        return queryBbDataDao;
    }

    public String generateId() {
        LocalDate today = LocalDate.now();
        return today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    }

    public void addReportOverflowIntoStorageSql(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao) {
        String userName = "tess";
        queryReportOverflowIntoStorageDao.setMOMCREATEEDIT_CREATEDBY(userName);
        queryReportOverflowIntoStorageDao.setMOMCREATEEDIT_CREATEDON(new Date());
        queryReportOverflowIntoStorageDao.setMOMCREATEEDIT_LASTCHANGEDBY(userName);
        queryReportOverflowIntoStorageDao.setMOMCREATEEDIT_LASTCHANGEDON(new Date());
        queryReportOverflowIntoStorageDao.setMOMDOCUMENTTIME("" + new Date());
        queryReportOverflowIntoStorageDao.setMOMDATASTATE("0");
        queryReportOverflowIntoStorageDao.setVERSION(new Date());
    }

    public AjaxResult queryWarehouse(String state) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            AjaxResult var11;
            if (!StringUtils.isNotEmpty(state)) {
                var11 = AjaxResult.error("查询仓库信息状态不能为空!");
                return var11;
            }

            List queryReportWarehouseList;
            if ("0".equals(state)) {
                log.info("查询报溢入库仓库信息:{}", ReportLossReportOverflowSqlEnum.QUERY_WAREHOUSE_SQL.getValue());
                queryReportWarehouseList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, ReportLossReportOverflowSqlEnum.QUERY_WAREHOUSE_SQL.getValue(), new Object[0]);
                js.put("queryWarehouseList", queryReportWarehouseList);
            } else {
                if (!"1".equals(state)) {
                    var11 = AjaxResult.error("查询仓库信息状态有误!");
                    return var11;
                }

                log.info("查询报损出库仓库信息:{}", ReportLossReportOverflowSqlEnum.QUERY_BB_WAREHOUSE_SQL.getValue());
                queryReportWarehouseList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, ReportLossReportOverflowSqlEnum.QUERY_BB_WAREHOUSE_SQL.getValue(), new Object[0]);
                js.put("queryReportWarehouse", queryReportWarehouseList);
            }

            conn.commit();
            var11 = AjaxResult.success("查询仓库信息成功", js);
            return var11;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询仓库信息失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryJobNumber(QueryJobDao queryJobDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (StringUtils.isNotEmpty(queryJobDao.getState())) {
                String sql;
                List queryJobNumberList;
                if ("0".equals(queryJobDao.getState())) {
                    sql = " SELECT  scgl.MOMJOBNUMBER  FROM  DGMOMPTDGMOMGLCLFSCGL scgl  GROUP by scgl.MOMJOBNUMBER";
                    log.info("报溢入库工号查询:{}", sql);
                    queryJobNumberList = JDBCUtils.getForList(conn, QueryJobNumberDao.class, sql, new Object[0]);
                    js.put("queryJobNumberList", queryJobNumberList);
                } else {
                    if (!"1".equals(queryJobDao.getState()) || !StrUtil.isNotEmpty(queryJobDao.getHouseId())) {
                        var4 = AjaxResult.error("状态有误!");
                        return var4;
                    }

                    sql = " SELECT scgl.MOMJOBNUMBER  FROM  DGMOMPTDGMOMGLSYMLJCRKBB bb LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON scgl.ID  = bb.MOMPRODUCTIONPLAN  where bb.MOMWAREHOUSEID ='" + queryJobDao.getHouseId() + "' GROUP BY  scgl.MOMJOBNUMBER";
                    log.info("报损出库工号查询:{}", sql);
                    queryJobNumberList = JDBCUtils.getForList(conn, QueryJobNumberDao.class, sql, new Object[0]);
                    js.put("queryJobNumberList", queryJobNumberList);
                }

                conn.commit();
                var4 = AjaxResult.success("查询工号成功", js);
                return var4;
            }

            var4 = AjaxResult.error("状态不能为空!");
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询工号失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryNumber(QueryJobDao queryJobDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var11;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!StringUtils.isNotEmpty(queryJobDao.getState())) {
                var11 = AjaxResult.error("状态不能为空!");
                return var11;
            }

            String sql;
            List queryJobNumberList;
            if ("0".equals(queryJobDao.getState()) && StringUtils.isNotEmpty(queryJobDao.getNumber())) {
                sql = " SELECT  scgl.ID ,scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME  FROM  DGMOMPTDGMOMGLCLFSCGL scgl  WHERE MOMJOBNUMBER ='" + queryJobDao.getNumber() + "' GROUP by scgl.ID ,scgl.MOMJOBNUMBER,scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME";
                log.info("报溢入库部件号查询:{}", sql);
                queryJobNumberList = JDBCUtils.getForList(conn, QueryJobNumberDao.class, sql, new Object[0]);
                js.put("queryJobNumberList", queryJobNumberList);
            } else {
                if (!"1".equals(queryJobDao.getState()) || !StringUtils.isNotEmpty(queryJobDao.getHouseId()) || !StringUtils.isNotEmpty(queryJobDao.getNumber())) {
                    var11 = AjaxResult.error("状态有误!");
                    return var11;
                }

                sql = " SELECT scgl.ID ,scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME  FROM   DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl  ON scgl.ID  = bb.MOMPRODUCTIONPLAN   WHERE scgl.MOMJOBNUMBER ='" + queryJobDao.getNumber() + "' AND  bb.MOMWAREHOUSEID ='" + queryJobDao.getHouseId() + "' GROUP BY scgl.ID ,scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME";
                log.info("报损出库部件号查询:{}", sql);
                queryJobNumberList = JDBCUtils.getForList(conn, QueryJobNumberDao.class, sql, new Object[0]);
                js.put("queryJobNumberList", queryJobNumberList);
            }

            conn.commit();
            var11 = AjaxResult.success("查询部件号成功", js);
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询部件号失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var11;
    }

    public AjaxResult queryPartInformation(QueryReservoirAreaDao queryReservoirAreaDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            AjaxResult var11;
            if (!ObjectUtils.isEmpty(queryReservoirAreaDao)) {
                if (!StrUtil.isNotEmpty(queryReservoirAreaDao.getState())) {
                    var11 = AjaxResult.error("查询零件信息状态不能为空!");
                    return var11;
                }

                String sql;
                List queryPartInformationDaoList;
                if ("0".equals(queryReservoirAreaDao.getState())) {
                    sql = this.getByrkLjxxSql(queryReservoirAreaDao);
                    log.info("报溢入库零件查询:{}", sql);
                    queryPartInformationDaoList = JDBCUtils.getForList(conn, QueryPartInformationDao.class, sql, new Object[0]);
                    js.put("queryPartInformationDaoList", queryPartInformationDaoList);
                } else {
                    if (!"1".equals(queryReservoirAreaDao.getState())) {
                        var11 = AjaxResult.error("查询零件信息状态有误!");
                        return var11;
                    }

                    sql = this.getBsckLjxxsql(queryReservoirAreaDao);
                    log.info("报损出库零件查询:{}", sql);
                    queryPartInformationDaoList = JDBCUtils.getForList(conn, QueryPartInformationDao.class, sql, new Object[0]);
                    js.put("queryPartInformationDaoList", queryPartInformationDaoList);
                }
            }

            conn.commit();
            var11 = AjaxResult.success("查询零件信息成功", js);
            return var11;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询零件信息失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryContainerNumber(QueryNumberDao queryNumberDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            AjaxResult var4;
            if (ObjectUtil.isNotEmpty(queryNumberDao)) {
                String sql = getQueryContainerNumber(queryNumberDao);
                log.info("查询报损出库箱号:{}", sql);
                List<ContainerNumberDao> containerNumberList = JDBCUtils.getForList(conn, ContainerNumberDao.class, sql, new Object[0]);
                js.put("containerNumberList", containerNumberList);
                conn.commit();
                var4 = AjaxResult.success("查询报损出库箱号成功", js);
                return var4;
            }

            var4 = AjaxResult.error("查询报损出库箱号参数为空!");
            return var4;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询报损出库箱号失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryInventory(QueryInventoryDao queryInventoryDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var11;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!ObjectUtil.isNotEmpty(queryInventoryDao)) {
                var11 = AjaxResult.error("查询报表当前库存参数为空!");
                return var11;
            }

            if (StrUtil.isNotEmpty(queryInventoryDao.getStatus())) {
                String select;
                ContainerNumberDao inventory;
                if (StrUtil.equals("0", queryInventoryDao.getStatus()) && StrUtil.isNotEmpty(queryInventoryDao.getCKID()) && StrUtil.isNotEmpty(queryInventoryDao.getSCJHID())) {
                    select = this.getByrkInventorySql(queryInventoryDao);
                    log.info("查询报表-报溢入库当前库存:{}", select);
                    inventory = (ContainerNumberDao)JDBCUtils.getInstance(conn, ContainerNumberDao.class, select, new Object[0]);
                    js.put("inventory", inventory);
                } else if (StrUtil.equals("1", queryInventoryDao.getStatus()) && StrUtil.isNotEmpty(queryInventoryDao.getBBID())) {
                    select = this.getBsckInventorySql(queryInventoryDao);
                    log.info("查询报表-报损出库当前库存:{}", select);
                    inventory = (ContainerNumberDao)JDBCUtils.getInstance(conn, ContainerNumberDao.class, select, new Object[0]);
                    js.put("inventory", inventory);
                }
            }

            conn.commit();
            var11 = AjaxResult.success("查询报表当前库存成功", js);
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询报表当前库存失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var11;
    }

    public AjaxResult queryBbInventory(List<QueryInventoryDao> queryInventoryDaoList) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var11;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!ObjectUtil.isNotEmpty(queryInventoryDaoList)) {
                var11 = AjaxResult.error("查询报表当前库存参数为空!");
                return var11;
            }

            StringBuilder sql = this.getQueryBbInventory(queryInventoryDaoList);
            log.info("查询报表-报损出库当前库存:{}", sql);
            List<ContainerNumberDao> inventory = JDBCUtils.getForLists(conn, ContainerNumberDao.class, sql.toString(), new Object[0]);
            js.put("inventory", inventory);
            conn.commit();
            var11 = AjaxResult.success("查询报表当前库存成功", js);
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询报表当前库存失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var11;
    }

    private static String getQueryContainerNumber(QueryNumberDao queryNumberDao) {
        String sql = " SELECT ID, MOMBOXNO  FROM BFDEV0.DGMOMPTDGMOMGLSYMLJCRKBB  WHERE MOMGOODSALLOCATION='" + queryNumberDao.getGoodsAllocationId() + "' AND MOMPARTLIST='" + queryNumberDao.getMOMPARTLIST() + "' AND MOMPRODUCTIONPLAN='" + queryNumberDao.getMOMPRODUCTIONPLAN() + "' AND MOMRESERVOIRAREA='" + queryNumberDao.getMOMRESERVOIRAREA() + "' AND MOMWAREHOUSEID='" + queryNumberDao.getHouseId() + "'";
        if (StrUtil.isNotEmpty(queryNumberDao.getMOMBOXNO())) {
            sql = sql + " AND MOMBOXNO='" + queryNumberDao.getMOMBOXNO() + "'";
        }

        return sql;
    }

    private String getBsckInventorySql(QueryInventoryDao queryInventoryDao) {
        String select = "SELECT ID, CURRENTINVENTORY FROM BFDEV0.DGMOMPTDGMOMGLSYMLJCRKBB WHERE ID='" + queryInventoryDao.getBBID() + "'";
        return select;
    }

    private String getByrkLjxxSql(QueryReservoirAreaDao queryReservoirAreaDao) {
        return " SELECT lj.id,lj.COMPCODE,lj.COMPNAME,LJ.DRAWING , lj.MRL , lj.SUMWEIGHT  FROM   DGMOMPTDGFGMCOMPONENT lj  WHERE LJ.DRAWING ='" + queryReservoirAreaDao.getDrawing() + "'  AND SEQNO ='0' GROUP BY  lj.id,lj.COMPCODE,lj.COMPNAME,LJ.DRAWING , lj.MRL , lj.SUMWEIGHT ";
    }

    private String getBsckLjxxsql(QueryReservoirAreaDao queryReservoirAreaDao) {
        return " SELECT lj.id,lj.COMPCODE,lj.COMPNAME, LJ.DRAWING , lj.MRL , lj.SUMWEIGHT FROM  DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGFGMCOMPONENT lj  ON LJ.id = BB.MOMPARTLIST  WHERE   bb.MOMWAREHOUSEID ='" + queryReservoirAreaDao.getHouseId() + "'  AND bb.MOMPRODUCTIONPLAN ='" + queryReservoirAreaDao.getMOMPRODUCTIONPLAN() + "' GROUP BY lj.id,lj.COMPCODE,lj.COMPNAME,LJ.DRAWING , lj.MRL , lj.SUMWEIGHT";
    }

    private StringBuilder getQueryBbInventory(List<QueryInventoryDao> queryInventoryDaoList) {
        String select = "SELECT ID, CURRENTINVENTORY FROM BFDEV0.DGMOMPTDGMOMGLSYMLJCRKBB WHERE ID IN(";
        StringBuilder sql = new StringBuilder(select);

        for(int i = 0; i < queryInventoryDaoList.size(); ++i) {
            if (i == queryInventoryDaoList.size() - 1) {
                sql.append("'").append(((QueryInventoryDao)queryInventoryDaoList.get(i)).getBBID()).append("')");
            } else {
                sql.append("'").append(((QueryInventoryDao)queryInventoryDaoList.get(i)).getBBID()).append("',");
            }
        }

        return sql;
    }

    private String getByrkInventorySql(QueryInventoryDao queryInventoryDao) {
        return "SELECT  SUM(CURRENTINVENTORY) AS CURRENTINVENTORY  from DGMOMPTDGMOMGLSYMLJCRKBB bb  WHERE   MOMWAREHOUSEID  = '" + queryInventoryDao.getCKID() + "'  AND MOMPRODUCTIONPLAN  = '" + queryInventoryDao.getSCJHID() + "'";
    }

    private QueryUserDao queryBbData(QueryBbDataDao queryBbDataDao, Connection conn) {
        String bbSql = " SELECT ID   FROM  DGMOMPTDGMOMGLSYMLJCRKBB  WHERE MOMWAREHOUSEID ='" + queryBbDataDao.getCKID() + "' AND MOMRESERVOIRAREA='" + queryBbDataDao.getKQID() + "' AND MOMPRODUCTIONPLAN='" + queryBbDataDao.getSCJHID() + "'  AND MOMPARTLIST='" + queryBbDataDao.getLJID() + "' AND MOMGOODSALLOCATION='" + queryBbDataDao.getHWID() + "'";
        bbSql = bbSql + (StrUtil.isNotEmpty(queryBbDataDao.getXH()) ? " AND MOMBOXNO='" + queryBbDataDao.getXH() + "'" : " AND MOMBOXNO is null");
        log.info("查询报溢入库报表数据:{}", bbSql);
        return (QueryUserDao)JDBCUtils.getInstance(conn, QueryUserDao.class, bbSql, new Object[0]);
    }

    private void saveBbData(QueryBbDataDao checkTaskDetails, QueryUserDao userDao, String userName, Timestamp timestamp, Connection conn) {
        String insertBbSql;
        if (ObjectUtil.isEmpty(userDao)) {
            insertBbSql = "INSERT INTO  DGMOMPTDGMOMGLSYMLJCRKBB (ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMGOODSALLOCATION, MOMPARTLIST, MOMPRODUCTIONPLAN, MOMRESERVOIRAREA, MOMWAREHOUSEID, VERSION, MOMBOXNO, CURRENTINVENTORY) VALUES('" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + checkTaskDetails.getHWID() + "','" + checkTaskDetails.getLJID() + "','" + checkTaskDetails.getSCJHID() + "','" + checkTaskDetails.getKQID() + "','" + checkTaskDetails.getCKID() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),";
            insertBbSql = insertBbSql + (StrUtil.isNotEmpty(checkTaskDetails.getXH()) ? "'" + checkTaskDetails.getXH() + "'," : "'',");
            insertBbSql = insertBbSql + "'" + checkTaskDetails.getYKSL() + "')";
            log.info("新增零件出入库报表:{}", insertBbSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, insertBbSql, new Object[0]), "新增零件出入库报表");
        } else {
            insertBbSql = " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB  SET  CURRENTINVENTORY=CURRENTINVENTORY +'" + checkTaskDetails.getYKSL() + "' WHERE ID='" + userDao.getID() + "'";
            log.info("修改零件出入库报表:{}", insertBbSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, insertBbSql, new Object[0]), "修改零件出入库报表");
        }

    }

    private void updateRedBsckBb(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorage, Connection conn) {
        String update = " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB SET CURRENTINVENTORY= CURRENTINVENTORY +" + reportOverflowIntoStorage.getMOMNUMBER() + " WHERE  ID ='" + reportOverflowIntoStorage.getBbId() + "'";
        log.info("修改红冲报损出库报表当前库存:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "修改红冲报损出库报表当前库存");
    }

    private StringBuilder queryLjk(QueryReportOverflowStorageInputDao queryReportOverflowStorageInputDao, String sql, String mOMJOBNUMBER, String mOMPARTSDRAWINGNUMBER, String dRAWING, String mOMHANDLEDBY, String mOMWAREHOUSENAME, String mOMCODE, String momdocumenttime, String momoffdocumenttime, String mOMDOCUMENTSTATE) {
        StringBuilder query = new StringBuilder(sql);
        WJUtils.appendCondition(query, "scgl.MOMJOBNUMBER", mOMJOBNUMBER);
        WJUtils.appendCondition(query, "scgl.MOMPARTSDRAWINGNUMBER", mOMPARTSDRAWINGNUMBER);
        WJUtils.appendCondition(query, "ljst.DRAWING", dRAWING);
        WJUtils.appendCondition(query, " users.NAME_CHS", mOMHANDLEDBY);
        WJUtils.appendCondition(query, "ck.MOMWAREHOUSENAME", mOMWAREHOUSENAME);
        if (StringUtils.isNotEmpty(mOMCODE)) {
            query = "0".equals(queryReportOverflowStorageInputDao.getState()) ? WJUtils.appendConditionStringBuilder(query, "ljcrk.MOMREPORTOVERFLOWCODE", mOMCODE) : WJUtils.appendConditionStringBuilder(query, "ljcrk.MOMREPORTLOSSESCODE", mOMCODE);
        }

        if (StringUtils.isNotEmpty(momdocumenttime) && StringUtils.isNotEmpty(momoffdocumenttime)) {
            query.append(" AND to_char(ljcrk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(momdocumenttime).append(" 00:00:00'").append(" AND to_char(ljcrk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(momoffdocumenttime).append(" 23:59:59'");
        }

        if (StringUtils.isNotEmpty(mOMDOCUMENTSTATE)) {
            WJUtils.appendCondition(query, "ljcrk.MOMDOCUMENTSTATE", mOMDOCUMENTSTATE);
            if ("2".equals(mOMDOCUMENTSTATE)) {
                WJUtils.appendConditions(query, "ljcrkmx.MOMREDRUSH", "1");
            }
        }

        query.append("GROUP BY  ljcrk.ID , ljcrk.MOMCODE, ljcrk.MOMREPORTLOSSESCODE, ljcrk.MOMREPORTOVERFLOWCODE,  ljcrk.MOMWAREHOUSEID, ck.MOMWAREHOUSENAME, hwxx.id , ljcrk.MOMDOCUMENTSTATE,  scgl.MOMJOBNUMBER, scgl.MOMPARTSDRAWINGNUMBER,  scgl.MOMPARTSDRAWINGNAME, ljst.COMPCODE,  ljst.COMPNAME,  ljst.DRAWING,  ljst.MRL , ljst.SUMWEIGHT ,ljcrmx.MOMNUMBER ,  hwxx.MOMGOODSALLOCATION ,  kqxx.MOMRESERVOIRAREANAME ,  ljst.ROUTELINE,  ljcrk.MOMHANDLEDBY ,  users.NAME_CHS , to_char(ljcrk.MOMDOCUMENTTIME, 'YYYY-MM-DD HH24:MI:SS.FF')  ,  ljcrmx.MOMBOXNO , to_char(ljcrk.MOMNOTES), ljcrk.MOMDOCUMENTTYPE");
        return query;
    }

    private String addRedLjcrkBsck(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorage, String mxSql, Timestamp timestamp, Connection conn) {
        mxSql = mxSql + " '" + UUID.randomUUID() + "','" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_LASTCHANGEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',";
        mxSql = mxSql + (StrUtil.isNotEmpty(reportOverflowIntoStorage.getMOMBOXNO()) ? "'" + reportOverflowIntoStorage.getMOMBOXNO() + "'," : "'',");
        mxSql = mxSql + "'0','" + reportOverflowIntoStorage.getMOMGOODSALLOCATION() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'-" + reportOverflowIntoStorage.getMOMNUMBER() + "','" + reportOverflowIntoStorage.getMOMPARTLIST() + "','" + reportOverflowIntoStorage.getMOMRESERVOIRAREA() + "','1','" + queryReportOverflowIntoStorageDao.getLJCRKID() + "','" + queryReportOverflowIntoStorageDao.getLjccrkmxId() + "','" + reportOverflowIntoStorage.getMOMNOTES() + "')";
        log.info("新增报损出库-红冲零件出入库明细数据 :{}", mxSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, mxSql, new Object[0]), "新增报损出库-红冲零件出入库明细数据");
        return mxSql;
    }

    private void updateBsckBb(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorageDao, Connection conn) {
        String update = " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB SET CURRENTINVENTORY= CURRENTINVENTORY -'" + reportOverflowIntoStorageDao.getMOMNUMBER() + "' WHERE  ID ='" + reportOverflowIntoStorageDao.getBbId() + "'";
        log.info("修改报损出库报表当前库存:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "修改报损出库报表当前库存");
    }

    private void addLjcrkmxBsck(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, ReportOverflowIntoStorageDao reportOverflowIntoStorageDao, Timestamp timestamp, String uuid, Connection conn) {
        String mxSql = ReportLossReportOverflowSqlEnum.ADD_PART_DETAILS_SQL.getValue();
        mxSql = mxSql + " '" + UUID.randomUUID() + "','" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_LASTCHANGEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMDATASTATE() + "',";
        mxSql = mxSql + (StrUtil.isNotEmpty(reportOverflowIntoStorageDao.getMOMBOXNO()) ? "'" + reportOverflowIntoStorageDao.getMOMBOXNO() + "'," : "'',");
        mxSql = mxSql + "'0','" + reportOverflowIntoStorageDao.getFREIGHTID() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + reportOverflowIntoStorageDao.getMOMNUMBER() + "','" + reportOverflowIntoStorageDao.getMOMPARTLIST() + "','0','" + reportOverflowIntoStorageDao.getMOMRESERVOIRAREA() + "','" + uuid + "','" + reportOverflowIntoStorageDao.getMOMNOTES() + "')";
        log.info("新增报损出库-零件出入库明细数据:{}", mxSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, mxSql, new Object[0]), "新增报损出库-零件出入库明细数据失败!");
    }

    private void addLjcrkBsck(AddReportOverflowIntoStorageDao queryReportOverflowIntoStorageDao, String crkSql, String uuid, Timestamp timestamp, Connection conn) {
        crkSql = crkSql + "'" + uuid + "','" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMCREATEEDIT_LASTCHANGEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + queryReportOverflowIntoStorageDao.getMOMDATASTATE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'BSD" + queryReportOverflowIntoStorageDao.getMOMCODE() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + 4 + "','" + queryReportOverflowIntoStorageDao.getMOMHANDLEDBYID() + "','" + queryReportOverflowIntoStorageDao.getMOMPRODUCTIONPLAN() + "','" + queryReportOverflowIntoStorageDao.getMOMWAREHOUSEID() + "','" + queryReportOverflowIntoStorageDao.getMOMDOCUMENTSTATE() + "','LJRK" + queryReportOverflowIntoStorageDao.getMOMCODE() + "','" + queryReportOverflowIntoStorageDao.getMOMREMARK() + "')";
        log.info("新增报损出库-零件出入库数据:{}", crkSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, crkSql, new Object[0]), "新增报损出库-零件出入库数据");
    }

    public AjaxResult getCode(String code) {
        JSONObject js = new JSONObject();
        Integer num = code.substring(0, 12).lastIndexOf("0");
        code = increment(Integer.parseInt(code.substring(num + 1, 15)));
        code = code.substring(code.length() - 4);
        js.put("code", code);
        return AjaxResult.success("data", js);
    }

    public static String increment(int num) {
        return String.format("%04d", num + 1);
    }
}

