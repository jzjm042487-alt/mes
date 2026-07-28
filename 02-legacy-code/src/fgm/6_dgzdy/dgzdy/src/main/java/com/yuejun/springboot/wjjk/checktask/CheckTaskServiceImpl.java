package com.yuejun.springboot.wjjk.checktask;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.PageUtil;
import cn.hutool.core.util.StrUtil;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.wjjk.checktask.dao.*;
import com.yuejun.springboot.wjjk.util.StringUtils;
import com.yuejun.springboot.wjjk.util.WJUtils;
import net.minidev.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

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
public class CheckTaskServiceImpl {
    private static final Logger log = LoggerFactory.getLogger(CheckTaskServiceImpl.class);



    public AjaxResult getCode(String code) {
        JSONObject js = new JSONObject();
        code = this.generateCode(code);
        js.put("code", code);
        return AjaxResult.success("data", js);
    }

    public static String increment(int num) {
        return String.format("%04d", num + 1);
    }

    public AjaxResult queryWarehouse() {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);


            List<QueryWarehouseDao> queryReportWarehouseList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, CheckTaskSqlEnum.QUERY_BB_WAREHOUSE_SQL.getValue(), new Object[0]);
            js.put("queryReportWarehouse", queryReportWarehouseList);
            log.info("查询报表仓库:{}", CheckTaskSqlEnum.QUERY_BB_WAREHOUSE_SQL.getValue());


            conn.commit();
            var4 = AjaxResult.success("查询仓库信息成功", js);
            return var4;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("查询仓库信息失败", var8.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryIntoStorageReservoirArea(QueryReservoirAreaDao queryReservoirAreaDao) {
        StringBuilder sql = new StringBuilder();
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var13;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (queryReservoirAreaDao.getHouseId().isEmpty()) {
                var13 = AjaxResult.error("仓库id不能为空");
                return var13;
            }

            String houseIdSql = "SELECT  hw.ID AS HWID,hw.MOMGOODSALLOCATION AS HWMC , hw.MOMRESERVOIRAREAMESSAGE  AS KQID,kq.MOMRESERVOIRAREANAME AS KQMC  FROM   DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw  ON  hw.id = bb.MOMGOODSALLOCATION  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq  ON  hw.MOMRESERVOIRAREAMESSAGE = kq.id  WHERE bb.MOMWAREHOUSEID ='" + queryReservoirAreaDao.getHouseId() + "' GROUP BY  hw.ID , hw.MOMGOODSALLOCATION,  hw.MOMRESERVOIRAREAMESSAGE , kq.MOMRESERVOIRAREANAME";
            List<QueryWarehouseDao> reservoirAreaList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, houseIdSql, new Object[0]);
            log.info("根据仓库id查询库区信息:{}", houseIdSql);
            sql.append(CheckTaskSqlEnum.QUERY_ReservoirArea_SQL.getValue());

            for(int i = 0; i < reservoirAreaList.size(); ++i) {
                if (i == reservoirAreaList.size() - 1) {
                    sql.append("'").append(((QueryWarehouseDao)reservoirAreaList.get(i)).getHWID()).append("')");
                } else {
                    sql.append("'").append(((QueryWarehouseDao)reservoirAreaList.get(i)).getHWID()).append("',");
                }
            }

            sql.append(" LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck  ON ck.ID =hw.MOMWAREHOUSENAME  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq  ON kq.ID  = hw.MOMRESERVOIRAREAMESSAGE  WHERE bb.MOMWAREHOUSEID ='").append(queryReservoirAreaDao.getHouseId()).append("' ").append(" GROUP BY bb.MOMGOODSALLOCATION,hw.MOMGOODSALLOCATION,").append(" ck.ID ,ck.MOMWAREHOUSENAME,kq.id,kq.MOMRESERVOIRAREANAME ");
            List<QueryWarehouseDao> queryIntoStorageReservoirAreaList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, sql.toString(), new Object[0]);
            js.put("queryIntoStorageReservoirAreaList", queryIntoStorageReservoirAreaList);
            log.info("查询库区信息:{}", sql.toString());
            conn.commit();
            var13 = AjaxResult.success("查询库区信息成功", js);
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            AjaxResult var6 = AjaxResult.error("查询库区信息失败", var11.getMessage());
            return var6;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var13;
    }

    public AjaxResult queryPartInformation(QueryReservoirAreaDao queryReservoirAreaDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!ObjectUtils.isEmpty(queryReservoirAreaDao)) {
                String sql = " SELECT   lj.id as LJID,lj.COMPNAME as LJMC  FROM  DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGFGMCOMPONENT lj  ON LJ.id = BB.MOMPARTLIST  WHERE   bb.MOMWAREHOUSEID ='" + queryReservoirAreaDao.getHouseId() + "'  AND bb.MOMGOODSALLOCATION ='" + queryReservoirAreaDao.getGoodsAllocationId() + "' GROUP BY lj.id,lj.COMPNAME";
                List<QueryWarehouseDao> queryPartInformationDaoList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, sql, new Object[0]);
                js.put("queryPartInformationDaoList", queryPartInformationDaoList);
                log.info("查询零件信息:{}", sql);
            }

            conn.commit();
            AjaxResult var11 = AjaxResult.success("查询零件信息成功", js);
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

    public AjaxResult getCurrentDate() {
        JSONObject js = new JSONObject();
        js.put("date", this.generateId());
        return AjaxResult.success(js);
    }

    public AjaxResult getUser() {
        JSONObject js = new JSONObject();
        QueryUserDao queryUserDao = new QueryUserDao();
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        queryUserDao.setID(curSession.getUserId());
//        queryUserDao.setUSERNAME(curSession.getUserName());
        String userName = "admin";
        String userId = "admin";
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
            List<QueryUserDao> userList = JDBCUtils.getForList(conn, QueryUserDao.class, StringUtils.getPageSqlByOracle(sql, queryUserInputDao.getTotal(), queryUserInputDao.getPageNumber()).toString(), new Object[0]);
            js.put("user", userList);
            conn.commit();
            log.info("查询用户信息:{}", sql);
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

    public AjaxResult queryBbId(QueryCheckTaskDetailsDao checkTaskDetails) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String bbSql = " SELECT ID   FROM  DGMOMPTDGMOMGLSYMLJCRKBB  WHERE MOMWAREHOUSEID ='" + checkTaskDetails.getCKID() + "'";
            if (StrUtil.isNotEmpty(checkTaskDetails.getKQID())) {
                bbSql = bbSql + " AND MOMRESERVOIRAREA='" + checkTaskDetails.getKQID() + "'";
            }

            if (StrUtil.isNotEmpty(checkTaskDetails.getHWID())) {
                bbSql = bbSql + " AND MOMGOODSALLOCATION='" + checkTaskDetails.getHWID() + "'";
            }

            if (StrUtil.isNotEmpty(checkTaskDetails.getLJID())) {
                bbSql = bbSql + " AND MOMPARTLIST='" + checkTaskDetails.getLJID() + "'";
            }

            bbSql = bbSql + " GROUP BY ID";
            List<QueryUserDao> idList = JDBCUtils.getForList(conn, QueryUserDao.class, bbSql, new Object[0]);
            js.put("报表id", idList);
            log.info("查询报表id:{}", bbSql);
            conn.commit();
            AjaxResult var6 = AjaxResult.success("查询报表id成功", js);
            return var6;
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            var5 = AjaxResult.error("查询报表id失败", var10.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult saveCheckTask(AddCheckTaskInputDao addCheckTaskInputDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            this.checkTaskAssignment(addCheckTaskInputDao);
            UUID uuid = UUID.randomUUID();
            Timestamp timestamp = new Timestamp(addCheckTaskInputDao.getMOMCREATEEDIT_CREATEDON().getTime());
            String sql = " insert into DGMOMPTDGMOMGLHQYBSBYLJPDRW ( ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMDATASTATE, VERSION, MOMLSABANDON, MOMEMPLOYEELD, MOMTASKNUMBER, MOMWAREHOUSE, MOMINVENTORYSTATUS )VALUES ('" + uuid + "','" + addCheckTaskInputDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + addCheckTaskInputDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + addCheckTaskInputDao.getZDRYID() + "','" + addCheckTaskInputDao.getPDBH() + "','" + addCheckTaskInputDao.getPDCKID() + "','0') ";
            int insertPdrw = JDBCUtils.update(conn, sql, new Object[0]);
            log.info("新增盘点任务:{}", sql);
            WJUtils.handleExceptions(insertPdrw, "新增盘点任务异常");
            if (!CollectionUtils.isEmpty(addCheckTaskInputDao.getLJCRKBBID())) {
                Iterator var7 = addCheckTaskInputDao.getLJCRKBBID().iterator();

                while(var7.hasNext()) {
                    String ljcrkbb = (String)var7.next();
                    String pdrwmxSql = " insert into DGMOMPTLJPDRWMX ( ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMDATASTATE, MOMEMPLOYEE, MOMPARTSREPORT, MOMLSABANDON, PARENTID )VALUES ('" + UUID.randomUUID() + "','" + addCheckTaskInputDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + addCheckTaskInputDao.getMOMCREATEEDIT_CREATEDBY() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0','" + addCheckTaskInputDao.getZDRYID() + "','" + ljcrkbb + "','0','" + uuid + "') ";
                    int insertPdrwmx = JDBCUtils.update(conn, pdrwmxSql, new Object[0]);
                    log.info("新增盘点任务明细:{}", pdrwmxSql);
                    WJUtils.handleExceptions(insertPdrwmx, "新增盘点任务明细");
                }
            }

            conn.commit();
            AjaxResult var17 = AjaxResult.success("新增盘点任务成功");
            return var17;
        } catch (Exception var14) {
            JDBCUtils.dataRollback(conn);
            var14.printStackTrace();
            var4 = AjaxResult.error("新增盘点任务失败", var14.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    private void checkTaskAssignment(AddCheckTaskInputDao addCheckTaskInputDao) {
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userName = curSession.getUserName();
        String userName = "admin";
        String userId = "admin";
        addCheckTaskInputDao.setMOMCREATEEDIT_CREATEDBY(userName);
        addCheckTaskInputDao.setMOMCREATEEDIT_CREATEDON(new Date());
        addCheckTaskInputDao.setMOMCREATEEDIT_LASTCHANGEDBY(userName);
        addCheckTaskInputDao.setMOMCREATEEDIT_LASTCHANGEDON(new Date());
        addCheckTaskInputDao.setVERSION(new Date());
        addCheckTaskInputDao.setMOMDATASTATE("0");
    }

    public AjaxResult queryCheckTask(QueryCheckTaskInputDao queryCheckTaskInputDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(CheckTaskSqlEnum.QUERY_PDRW_SQL.getValue());
            WJUtils.appendCondition(sql, "ck.MOMWAREHOUSENAME", queryCheckTaskInputDao.getCKMZ());
            WJUtils.appendCondition(sql, "pd.MOMINVENTORYSTATUS", queryCheckTaskInputDao.getPDZT());
            WJUtils.appendCondition(sql, "pd.MOMTASKNUMBER", queryCheckTaskInputDao.getRWBH());
            List<QueryCheckTaskDao> queryCheckTaskDaoList = JDBCUtils.getForList(conn, QueryCheckTaskDao.class, sql.toString(), new Object[0]);
            PageUtil.setFirstPageNo(1);
            List<QueryCheckTaskDao> page = (List) ListUtil.page(queryCheckTaskInputDao.getPageSize(), queryCheckTaskInputDao.getPageNumber(), queryCheckTaskDaoList).stream().sorted(Comparator.comparing(QueryCheckTaskDao::getSJ).reversed()).collect(Collectors.toList());
            js.put("queryCheckTaskDaoList", page);
            js.put("total", queryCheckTaskDaoList.size());
            log.info("查询盘点任务:{}", sql);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询盘点任务成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询盘点任务失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult updateCheckTaskStatus(String pdId) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (StrUtil.isNotEmpty(pdId)) {
                String update = " update DGMOMPTDGMOMGLHQYBSBYLJPDRW set MOMINVENTORYSTATUS ='1'where ID ='" + pdId + "'";
                int updatePdzt = JDBCUtils.update(conn, update, new Object[0]);
                log.info("修改盘点任务状态:{}", update);
                WJUtils.handleExceptions(updatePdzt, "修改盘点任务状态");
            }

            conn.commit();
            AjaxResult var10 = AjaxResult.success("修改盘点任务状态成功");
            return var10;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("修改盘点任务状态失败", var8.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryCheckTaskDetails(QueryCheckTaskDetailsInputDao queryCheckTaskDetailsDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            AjaxResult var11;
            if (ObjectUtils.isEmpty(queryCheckTaskDetailsDao)) {
                var11 = AjaxResult.error("查询盘点任务明细参数有误!");
                return var11;
            }

            StringBuilder sql = new StringBuilder(CheckTaskSqlEnum.QUERY_CHECK_TASK_DETAILS_SQL.getValue());
            this.appendCondition(sql, "pd.ID", queryCheckTaskDetailsDao.getPDID());
            this.appendCondition(sql, "ljst.COMPNAME", queryCheckTaskDetailsDao.getLJMC());
            this.appendCondition(sql, "ljst.COMPCODE", queryCheckTaskDetailsDao.getLJBH());
            this.appendCondition(sql, "ljst.DRAWING", queryCheckTaskDetailsDao.getLJTH());
            this.appendCondition(sql, "scjh.MOMJOBNUMBER", queryCheckTaskDetailsDao.getGH());
            this.appendCondition(sql, "scjh.MOMPARTSDRAWINGNUMBER", queryCheckTaskDetailsDao.getBJTH());
            List<QueryCheckTaskDetailsDao> queryCheckTaskDetailsList = JDBCUtils.getForList(conn, QueryCheckTaskDetailsDao.class, sql.toString(), new Object[0]);
            js.put("queryCheckTaskDetailsList", queryCheckTaskDetailsList);
            log.info("查询盘点任务明细:{}", sql);
            conn.commit();
            var11 = AjaxResult.success("查询盘点任务明细结果成功", js);
            return var11;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询盘点任务明细结果失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult updateCheckTaskDetails(List<UpdateCheckTaskDetailsInputDao> updateCheckTaskDetailsInputDaoList) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            if (CollectionUtil.isNotEmpty(updateCheckTaskDetailsInputDaoList)) {
                Iterator var8 = updateCheckTaskDetailsInputDaoList.iterator();

                while(var8.hasNext()) {
                    UpdateCheckTaskDetailsInputDao updateCheckTaskDetailsInputDao = (UpdateCheckTaskDetailsInputDao)var8.next();
                    String update = " update DGMOMPTLJPDRWMX set MOMCONNMBER = '" + updateCheckTaskDetailsInputDao.getPDSL() + "', MOMLOSSNNMBER='" + updateCheckTaskDetailsInputDao.getYKSL() + "', MOMEMPLOYEE='" + userId + "', MOMLSABANDON='1', MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), MOMCREATEEDIT_LASTCHANGEDBY='" + userName + "' where ID ='" + updateCheckTaskDetailsInputDao.getPDMXID() + "'";
                    int updatePdsl = JDBCUtils.update(conn, update, new Object[0]);
                    log.info("修改盘点数量:{}", update);
                    WJUtils.handleExceptions(updatePdsl, "修改盘点数量");
                }
            }

            conn.commit();
            AjaxResult var18 = AjaxResult.success("修改盘点任务明细成功", js);
            return var18;
        } catch (Exception var15) {
            JDBCUtils.dataRollback(conn);
            var15.printStackTrace();
            var5 = AjaxResult.error("修改盘点任务明细失败", var15.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult updateCheckTaskProgress(UpdateCheckTaskDetailsInputDao updateCheckTaskDetailsInputDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
            String userName = "admin";
            String userId = "admin";
            String querySql = " SELECT MOMLSABANDON as SFPD, COUNT(*) as COUNT  FROM DGMOMPTLJPDRWMX mx  WHERE mx.PARENTID ='" + updateCheckTaskDetailsInputDao.getPDID() + "'  GROUP BY MOMLSABANDON";
            List<QueryProgressDao> queryProgressList = JDBCUtils.getForList(conn, QueryProgressDao.class, querySql, new Object[0]);
            log.info("查询已盘点数量:{}", querySql);
            Integer ypd = 0;
            Integer wpd = 0;
            if (!CollectionUtils.isEmpty(queryProgressList)) {
                Iterator var9 = queryProgressList.iterator();

                while(var9.hasNext()) {
                    QueryProgressDao queryProgress = (QueryProgressDao)var9.next();
                    if ("1".equals(queryProgress.getSfpd())) {
                        ypd = ypd + queryProgress.getCount().intValue();
                    } else if ("0".equals(queryProgress.getSfpd())) {
                        wpd = wpd + queryProgress.getCount().intValue();
                    }
                }
            }

            Integer total = wpd + ypd;
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            String updateSql = " update DGMOMPTDGMOMGLHQYBSBYLJPDRW set MOMINVENTORYPROGRESS ='" + ypd + "/" + total + "', MOMCREATEEDIT_LASTCHANGEDBY ='" + userName + "', MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') WHERE ID ='" + updateCheckTaskDetailsInputDao.getPDID() + "'";
            log.info("修改盘点任务进度:{}", querySql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateSql, new Object[0]), "修改盘点任务进度");
            conn.commit();
            AjaxResult var12 = AjaxResult.success("修改盘点任务进度成功");
            return var12;
        } catch (Exception var16) {
            JDBCUtils.dataRollback(conn);
            var16.printStackTrace();
            var4 = AjaxResult.error("修改盘点任务进度失败", var16.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult endCheckTask(EndCheckTaskInputDao endCheckTaskInputDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            if (StringUtils.isNotEmpty(endCheckTaskInputDao.getPDID()) && !CollectionUtils.isEmpty(endCheckTaskInputDao.getQueryCheckTaskDetailsDaoList())) {
                Iterator var8 = endCheckTaskInputDao.getQueryCheckTaskDetailsDaoList().iterator();

                while(var8.hasNext()) {
                    QueryCheckTaskDetailsDao checkTaskDetails = (QueryCheckTaskDetailsDao)var8.next();
                    String updateSql = " update DGMOMPTLJPDRWMX set MOMCONNMBER ='" + checkTaskDetails.getPDSL() + "', MOMLSABANDON='1', MOMEMPLOYEE='" + userId + "', MOMLOSSNNMBER='" + checkTaskDetails.getYKSL() + "', MOMCREATEEDIT_LASTCHANGEDBY ='" + userName + "', MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') WHERE ID ='" + checkTaskDetails.getPDMXID() + "'";
                    log.info("结束盘点任务-修改盘点明细数量sql:{}", updateSql);
                    WJUtils.handleExceptions(JDBCUtils.update(conn, updateSql, new Object[0]), "修改盘点任务明细数量");
                    BigDecimal yksl = checkTaskDetails.getYKSL();
                    if (BigDecimal.ZERO.compareTo(yksl) < 0) {
                        this.addByrk(checkTaskDetails, userName, timestamp, conn);
                        QueryUserDao userDao = this.queryBbData(checkTaskDetails, conn);
                        this.saveBbData(checkTaskDetails, userDao, userName, timestamp, conn);
                    } else if (BigDecimal.ZERO.compareTo(yksl) > 0) {
                        this.addBsck(checkTaskDetails, userName, timestamp, conn);
                    }
                }

                String updateSql = " update DGMOMPTDGMOMGLHQYBSBYLJPDRW set MOMINVENTORYSTATUS ='2', MOMCREATEEDIT_LASTCHANGEDBY ='" + userName + "', MOMCREATEEDIT_LASTCHANGEDON=TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF') WHERE ID ='" + endCheckTaskInputDao.getPDID() + "'";
                log.info("结束盘点任务sql:{}", updateSql);
                WJUtils.handleExceptions(JDBCUtils.update(conn, updateSql, new Object[0]), "结束盘点任务sql");
            } else {
                AjaxResult.error("结束盘点任务参数有误!");
            }

            conn.commit();
            AjaxResult var20 = AjaxResult.success("修改盘点任务进度成功", js);
            return var20;
        } catch (Exception var16) {
            JDBCUtils.dataRollback(conn);
            var16.printStackTrace();
            var5 = AjaxResult.error("修改盘点任务进度失败", var16.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    private void saveBbData(QueryCheckTaskDetailsDao checkTaskDetails, QueryUserDao userDao, String userName, Timestamp timestamp, Connection conn) {
        String insertBbSql;
        if (ObjectUtil.isEmpty(userDao)) {
            insertBbSql = "INSERT INTO  DGMOMPTDGMOMGLSYMLJCRKBB (ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMGOODSALLOCATION, MOMPARTLIST, MOMPRODUCTIONPLAN, MOMRESERVOIRAREA, MOMWAREHOUSEID, VERSION, MOMBOXNO, CURRENTINVENTORY) VALUES('" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + checkTaskDetails.getHWID() + "','" + checkTaskDetails.getLJID() + "','" + checkTaskDetails.getSCJHID() + "','" + checkTaskDetails.getKQID() + "','" + checkTaskDetails.getCKID() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),";
            insertBbSql = insertBbSql + (StrUtil.isNotEmpty(checkTaskDetails.getXH()) ? "'" + checkTaskDetails.getXH() + "'," : "'','" + checkTaskDetails.getYKSL() + "',)");
            log.info("新增零件出入库报表:{}", insertBbSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, insertBbSql, new Object[0]), "新增零件出入库报表");
        } else {
            insertBbSql = " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB  SET  CURRENTINVENTORY=CURRENTINVENTORY +'" + checkTaskDetails.getYKSL() + "' WHERE ID='" + userDao.getID() + "'";
            log.info("修改零件出入库报表:{}", insertBbSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, insertBbSql, new Object[0]), "修改零件出入库报表");
        }

    }

    private QueryUserDao queryBbData(QueryCheckTaskDetailsDao checkTaskDetails, Connection conn) {
        String bbSql = " SELECT ID   FROM  DGMOMPTDGMOMGLSYMLJCRKBB  WHERE MOMWAREHOUSEID ='" + checkTaskDetails.getCKID() + "' AND MOMRESERVOIRAREA='" + checkTaskDetails.getKQID() + "' AND MOMPRODUCTIONPLAN='" + checkTaskDetails.getSCJHID() + "'  AND MOMPARTLIST='" + checkTaskDetails.getLJID() + "' AND MOMGOODSALLOCATION='" + checkTaskDetails.getHWID() + "'";
        bbSql = bbSql + (StrUtil.isNotEmpty(checkTaskDetails.getXH()) ? " AND MOMBOXNO='" + checkTaskDetails.getXH() + "'" : " AND MOMBOXNO is NULL ");
        log.info("查询报表数据是否存在:{}", bbSql);
        return (QueryUserDao)JDBCUtils.getInstance(conn, QueryUserDao.class, bbSql, new Object[0]);
    }

    private String queryLjcrkData(Connection conn) {
        String bbSql = " SELECT  MOMCODE AS MOMREPORTOVERFLOWCODE  FROM  DGMOMPTDGMOMLJCRKSYM  WHERE MOMCODE like '%" + this.generateId() + "%'ORDER BY MOMCODE DESC";
        List<QueryLjcrkDataDao> ljcrkDataDao = JDBCUtils.getForList(conn, QueryLjcrkDataDao.class, bbSql, new Object[0]);
        return !CollectionUtils.isEmpty(ljcrkDataDao) ? this.generateCode(((QueryLjcrkDataDao)ljcrkDataDao.get(0)).getMOMREPORTOVERFLOWCODE()) : increment(Integer.parseInt("0000"));
    }

    private void addBsck(QueryCheckTaskDetailsDao checkTaskDetails, String userName, Timestamp timestamp, Connection conn) {
        String crkSql = CheckTaskSqlEnum.ADD_REPORT_LOSSOUT_WAREHOUSE_SQL.getValue();
        String uuid = UUID.randomUUID().toString();
        crkSql = crkSql + "'" + uuid + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'BSD" + this.generateId() + this.queryLjcrkData(conn) + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + 4 + "','" + checkTaskDetails.getCZRYID() + "','" + checkTaskDetails.getSCJHID() + "','" + checkTaskDetails.getCKID() + "','0','LJRK" + this.generateId() + this.queryLjcrkData(conn) + "','')";
        log.info("新增报损出库-零件出入库数据:{}", crkSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, crkSql, new Object[0]), "新增报损出库-零件出入库数据");
        String yksl = checkTaskDetails.getYKSL().toString().replace("-", "");
        String mxSql = CheckTaskSqlEnum.ADD_PART_DETAILS_SQL.getValue();
        mxSql = mxSql + " '" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',";
        mxSql = mxSql + (StrUtil.isNotEmpty(checkTaskDetails.getXH()) ? "'" + checkTaskDetails.getXH() + "'," : "'',");
        mxSql = mxSql + "'" + checkTaskDetails.getDQKC() + "','" + checkTaskDetails.getHWID() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + yksl + "','" + checkTaskDetails.getLJID() + "','0','" + checkTaskDetails.getYKSL() + "','" + uuid + "','')";
        log.info("新增报损出库-零件出入库明细:{}", mxSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, mxSql, new Object[0]), "新增报损出库-零件出入库数据");
        String update = " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB SET CURRENTINVENTORY= CURRENTINVENTORY-'" + yksl + "' WHERE   ID ='" + checkTaskDetails.getBBID() + "'";
        log.info("删除报损出库报表数量:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "新增报损出库-零件出入库数据");
    }

    private void addByrk(QueryCheckTaskDetailsDao checkTaskDetails, String userName, Timestamp timestamp, Connection conn) {
        String crkSql = CheckTaskSqlEnum.ADD_REPORT_OVERFLOW_INTO_STORAGE_SQL.getValue();
        String uuid = UUID.randomUUID().toString();
        crkSql = crkSql + "'" + uuid + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'BYD" + this.generateId() + this.queryLjcrkData(conn) + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'5','" + checkTaskDetails.getCZRYID() + "','" + checkTaskDetails.getSCJHID() + "','" + checkTaskDetails.getCKID() + "','0','LJRK" + this.generateId() + this.queryLjcrkData(conn) + "','')";
        log.info("新增报溢入库-零件出入库:{}", crkSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, crkSql, new Object[0]), "新增报溢入库-零件出入库");
        String mxSql = CheckTaskSqlEnum.ADD_PART_DETAILS_SQL.getValue();
        mxSql = mxSql + " '" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'0',";
        mxSql = mxSql + (StrUtil.isNotEmpty(checkTaskDetails.getXH()) ? "'" + checkTaskDetails.getXH() + "'," : "'',");
        mxSql = mxSql + "'" + checkTaskDetails.getDQKC() + "','" + checkTaskDetails.getHWID() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + checkTaskDetails.getYKSL() + "','" + checkTaskDetails.getLJID() + "','0','" + checkTaskDetails.getKQID() + "','" + uuid + "','')";
        log.info("新增报溢入库-零件出入库明细:{}", crkSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, mxSql, new Object[0]), "新增报溢入库-零件出入库明细");
    }

    private void appendCondition(StringBuilder sql, String field, String value) {
        if (Optional.ofNullable(value).filter((v) -> {
            return !v.trim().isEmpty();
        }).isPresent()) {
            sql.append(" AND ").append(field).append(" LIKE '%").append(value).append("%' ");
        }

    }

    public String generateId() {
        LocalDate today = LocalDate.now();
        return today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    }

    private String generateCode(String code) {
        Integer num = code.substring(0, code.length() - 3).lastIndexOf("0");
        code = increment(Integer.parseInt(code.substring(num + 1, code.length())));
        code = code.substring(code.length() - 4);
        return code;
    }
}




