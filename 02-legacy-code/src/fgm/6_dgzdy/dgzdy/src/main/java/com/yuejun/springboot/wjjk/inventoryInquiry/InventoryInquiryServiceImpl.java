package com.yuejun.springboot.wjjk.inventoryInquiry;

import cn.hutool.core.util.ObjectUtil;
import com.yuejun.springboot.fgmjk.util.AjaxResult;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.wjjk.checktask.dao.QueryWarehouseDao;
import com.yuejun.springboot.wjjk.inventoryInquiry.dao.*;
import com.yuejun.springboot.wjjk.reportLossreportoverflow.ReportLossReportOverflowSqlEnum;
import com.yuejun.springboot.wjjk.reportLossreportoverflow.dao.QueryJobDao;
import com.yuejun.springboot.wjjk.reportLossreportoverflow.dao.QueryJobNumberDao;
import com.yuejun.springboot.wjjk.util.WJUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.PageUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.fastjson.JSONObject;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.*;

@Service
public class InventoryInquiryServiceImpl {
    private static final Logger log = LoggerFactory.getLogger(InventoryInquiryServiceImpl.class);



    public AjaxResult queryInventory(PartInputDao partInputDao) {
        JSONObject js = new JSONObject();
        Connection conn = null;

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            Integer total = 0;
            StringBuilder query = this.getInventory(partInputDao);
            List<PartOutputDao> partList = JDBCUtils.getForList(conn, PartOutputDao.class, query.toString(), new Object[0]);
            PageUtil.setFirstPageNo(1);
            List<PartOutputDao> partPageList = ListUtil.page(partInputDao.getPageNumber(), partInputDao.getPageSize(), partList);
            total = ObjectUtil.isEmpty(partList) ? 0 : partList.size();
            js.put("partList", partPageList);
            js.put("total", total);
            conn.commit();
            log.info("库存查询SQL：{}", query);
            AjaxResult var8 = AjaxResult.success("查询库存成功", js);
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var5 = AjaxResult.error("查询库存失败", var12.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult querySpaceInventory(SpaceInventoryInputDao spaceInventoryInputDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();
        Integer total = 0;

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(this.getSpaceInventorySql());
            if (ObjectUtil.isNotEmpty(spaceInventoryInputDao)) {
                this.conditionQueries(spaceInventoryInputDao, sql);
                List<SpaceInventoryOutputDao> spaceInventoryList = JDBCUtils.getForList(conn, SpaceInventoryOutputDao.class, sql.toString(), new Object[0]);
                PageUtil.setFirstPageNo(1);
                List<SpaceInventoryOutputDao> spaceInventoryPageList = ListUtil.page(spaceInventoryInputDao.getPageNumber(), spaceInventoryInputDao.getPageSize(), spaceInventoryList);
                total = ObjectUtil.isEmpty(spaceInventoryList) ? 0 : spaceInventoryList.size();
                js.put("data", spaceInventoryPageList);
                js.put("total", total);
                log.info("货位查询SQL：{}", sql);
            }

            conn.commit();
            var6 = AjaxResult.success("查询货位成功", js);
            return var6;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var6 = AjaxResult.success("查询货位失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    public AjaxResult getPartsListInventory(PartsListInventoryInputDao partsListInventoryInputDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();
        Integer total = 0;

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = this.partsListInventory(partsListInventoryInputDao);
            log.info("查询零件信息:{}", sql);
            List<SpaceInventoryOutputDao> spaceInventoryList = JDBCUtils.getForLists(conn, SpaceInventoryOutputDao.class, sql.toString(), new Object[0]);
            PageUtil.setFirstPageNo(1);
            List<SpaceInventoryOutputDao> spaceInventoryPageList = ListUtil.page(partsListInventoryInputDao.getPageNumber(), partsListInventoryInputDao.getPageSize(), spaceInventoryList);
            List<SpaceInventoryOutputDao> spaceInventoryLists = new ArrayList();
            if (ObjectUtil.isNotEmpty(spaceInventoryPageList)) {
                Iterator var9 = spaceInventoryPageList.iterator();

                while(var9.hasNext()) {
                    SpaceInventoryOutputDao spaceInventory = (SpaceInventoryOutputDao)var9.next();
                    if (StrUtil.isNotEmpty(spaceInventory.getLJID())) {
                        String query = " SELECT sum(CURRENTINVENTORY) as MOMTOTALNUMBER FROM DGMOMPTDGMOMGLSYMLJCRKBB WHERE MOMWAREHOUSEID ='" + partsListInventoryInputDao.getWarehouseId() + "' AND  MOMPRODUCTIONPLAN ='" + partsListInventoryInputDao.getScjhId() + "'  AND  MOMPARTLIST ='" + spaceInventory.getLJID() + "'";
                        log.info("查询零件库存:{}", query);
                        SpaceInventoryOutputDao MOMTOTALNUMBER = (SpaceInventoryOutputDao)JDBCUtils.getInstance(conn, SpaceInventoryOutputDao.class, query.toString(), new Object[0]);
                        if (ObjectUtil.isNotEmpty(MOMTOTALNUMBER.getMOMTOTALNUMBER())) {
                            spaceInventory.setMOMTOTALNUMBER(MOMTOTALNUMBER.getMOMTOTALNUMBER());
                        } else {
                            spaceInventory.setMOMTOTALNUMBER(new BigDecimal(0));
                        }

                        spaceInventoryLists.add(spaceInventory);
                    }
                }
            }

            total = ObjectUtil.isEmpty(spaceInventoryPageList) ? 0 : spaceInventoryList.size();
            js.put("spaceInventoryList", spaceInventoryPageList);
            js.put("total", total);
            conn.commit();
            log.info("零件清单库存查询SQL：{}", sql);
            AjaxResult var19 = AjaxResult.success("零件清单库存查询成功", js);
            return var19;
        } catch (Exception var16) {
            JDBCUtils.dataRollback(conn);
            var16.printStackTrace();
            var6 = AjaxResult.error("零件清单库存查询失败", var16.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    public AjaxResult moveLibrary(MoveWarehouseParam moveWarehouseParam) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            if (ObjectUtil.isNotEmpty(moveWarehouseParam)) {
                Integer ykrw = this.insertYkrw(moveWarehouseParam, userName, timestamp, userId, conn);
                Integer updateNumber = this.updateNumber(moveWarehouseParam, conn);
                Integer updateBb = this.updateBbData(moveWarehouseParam, conn, userName, timestamp);
                if (ykrw == 0 || updateNumber == 0 || updateBb == 0) {
                    throw new RuntimeException();
                }
            }

            AjaxResult var16 = AjaxResult.success("移库成功");
            return var16;
        } catch (Exception var13) {
            JDBCUtils.dataRollback(conn);
            var13.printStackTrace();
            var4 = AjaxResult.error("移库操作失败", var13.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryMoveLibrary(QueryMoveLibrary queryMoveLibrary) {
        Connection conn = null;
        JSONObject js = new JSONObject();
        Integer total = 0;

        AjaxResult var6;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String sql = this.getMoveLibrary();
            if (ObjectUtil.isNotEmpty(queryMoveLibrary)) {
                StringBuilder query = this.conditionalQuery(queryMoveLibrary, sql);
                List<MoveLibraryOutDao> moveLibraryList = JDBCUtils.getForList(conn, MoveLibraryOutDao.class, query.toString(), new Object[0]);
                PageUtil.setFirstPageNo(1);
                List<MoveLibraryOutDao> pageMoveLibraryList = ListUtil.page(queryMoveLibrary.getPageNumber(), queryMoveLibrary.getPageSize(), moveLibraryList);
                total = ObjectUtil.isEmpty(moveLibraryList) ? 0 : moveLibraryList.size();
                js.put("pageMoveLibraryList", pageMoveLibraryList);
                js.put("total", total);
                conn.commit();
                log.info("查询移库明细:{}", query);
                AjaxResult var9 = AjaxResult.success("查询移库明细成功", js);
                return var9;
            }

            var6 = AjaxResult.error("查询移库明细入参有误!");
        } catch (Exception var13) {
            JDBCUtils.dataRollback(conn);
            var13.printStackTrace();
            var6 = AjaxResult.error("查询移库明细失败", var13.getMessage());
            return var6;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    private StringBuilder partsListInventory(PartsListInventoryInputDao partsListInventoryInputDao) {
        StringBuilder sql = new StringBuilder(this.getPartsListInventory(partsListInventoryInputDao.getUnitNumber()));
        if (ObjectUtil.isNotEmpty(partsListInventoryInputDao)) {
            WJUtils.appendCondition(sql, "COMPNAME", partsListInventoryInputDao.getPartName());
            WJUtils.appendCondition(sql, "DRAWING", partsListInventoryInputDao.getPartDrawingNumber());
            WJUtils.appendCondition(sql, "MRL", partsListInventoryInputDao.getMaterial());
        }

        return sql;
    }

    private StringBuilder conditionalQuery(QueryMoveLibrary queryMoveLibrary, String sql) {
        StringBuilder query = new StringBuilder(sql);
        WJUtils.appendCondition(query, "ljxx.COMPCODE", queryMoveLibrary.getCOMPCODE());
        WJUtils.appendCondition(query, "ljxx.DRAWING", queryMoveLibrary.getDRAWING());
        WJUtils.appendCondition(query, "ck.MOMWAREHOUSENAME", queryMoveLibrary.getMOMWAREHOUSENAME());
        WJUtils.appendCondition(query, "user.NAME_CHS", queryMoveLibrary.getMOMHANDLEDBY());
        WJUtils.appendCondition(query, "SCGL.MOMJOBNUMBER", queryMoveLibrary.getMOMJOBNUMBER());
        WJUtils.appendCondition(query, "SCGL.MOMPARTSDRAWINGNUMBER", queryMoveLibrary.getMompartsdrawingnumber());
        WJUtils.appendCondition(query, "ykmx.MOMTASKID", queryMoveLibrary.getMOMTASKID());
        if (StrUtil.isNotEmpty(queryMoveLibrary.getKSSJ()) && StrUtil.isNotEmpty(queryMoveLibrary.getJSSJ())) {
            query.append(" AND to_char(ykmx.MOMDATATIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryMoveLibrary.getKSSJ()).append("'").append(" AND to_char(ykmx.MOMDATATIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryMoveLibrary.getJSSJ()).append("'");
        }

        query.append(" GROUP BY ykmx.id, ykmx.MOMTASKID,ykmx.MOVENUMBER,ykmx.MOMDATATIME , ykmx.MOMBOXNOIN,ykmx.MOMBOXNOOUT,  hw1.MOMGOODSALLOCATION  , hw2.MOMGOODSALLOCATION  ,  kq1.MOMRESERVOIRAREANAME  , kq2.MOMRESERVOIRAREANAME  ,  CK.ID  ,ck.MOMWAREHOUSENAME,  SCGL.MOMJOBNUMBER  , SCGL.MOMPARTSDRAWINGNAME ,SCGL.MOMPARTSDRAWINGNUMBER ,  LJ.COMPNAME ,lj.DRAWING ,lj.COMPCODE,  users.NAME_CHS");
        return query;
    }

    private Integer updateNumber(MoveWarehouseParam moveWarehouseParam, Connection conn) {
        String updateBbSql = "UPDATE DGMOMPTDGMOMGLSYMLJCRKBB  SET CURRENTINVENTORY = CURRENTINVENTORY - '" + moveWarehouseParam.getTotalNumber() + "' WHERE id ='" + moveWarehouseParam.getMOMREPORTID() + "'";
        int updateNumber = JDBCUtils.update(conn, updateBbSql, new Object[0]);
        log.info("修改报表数量:{}", updateBbSql);
        return updateNumber == 0 ? 0 : 1;
    }

    private Integer updateBbData(MoveWarehouseParam moveWarehouseParam, Connection conn, String userName, Timestamp timestamp) {
        String queryBbSql = " SELECT ID   FROM  DGMOMPTDGMOMGLSYMLJCRKBB  WHERE MOMWAREHOUSEID ='" + moveWarehouseParam.getMOMWAREHOUSEID() + "' AND MOMRESERVOIRAREA='" + moveWarehouseParam.getMOMRESERVOIRAREAIN() + "' AND MOMPRODUCTIONPLAN='" + moveWarehouseParam.getMOMPRODUCTIONPLAN() + "'  AND MOMPARTLIST='" + moveWarehouseParam.getMOMPARTLIST() + "' AND MOMGOODSALLOCATION='" + moveWarehouseParam.getMOMGOODSALLOCATIONIN() + "'";
        queryBbSql = queryBbSql + (StrUtil.isNotEmpty(moveWarehouseParam.getMOMBOXNOIN()) ? " AND MOMBOXNO='" + moveWarehouseParam.getMOMBOXNOIN() + "'" : " AND MOMBOXNO is NULL ");
        QueryBbDao queryBbDao = (QueryBbDao)JDBCUtils.getInstance(conn, QueryBbDao.class, queryBbSql, new Object[0]);
        log.info("移库-查询报表数据是否存在:{}", queryBbSql);
        String insertBbSql;
        int insertBb;
        if (ObjectUtil.isNotEmpty(queryBbDao)) {
            insertBbSql = "UPDATE DGMOMPTDGMOMGLSYMLJCRKBB  SET CURRENTINVENTORY = CURRENTINVENTORY + '" + moveWarehouseParam.getTotalNumber() + "' WHERE id ='" + queryBbDao.getID() + "'";
            insertBb = JDBCUtils.update(conn, insertBbSql, new Object[0]);
            log.info("移库-修改报表数量:{}", insertBbSql);
            return insertBb == 0 ? 0 : 1;
        } else {
            insertBbSql = "INSERT INTO  DGMOMPTDGMOMGLSYMLJCRKBB (ID,  MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMGOODSALLOCATION, MOMPARTLIST, MOMPRODUCTIONPLAN, MOMRESERVOIRAREA, MOMWAREHOUSEID,  VERSION, MOMBOXNO, CURRENTINVENTORY)  VALUES('" + UUID.randomUUID() + "','" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + userName + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),'" + moveWarehouseParam.getMOMGOODSALLOCATIONIN() + "','" + moveWarehouseParam.getMOMPARTLIST() + "','" + moveWarehouseParam.getMOMPRODUCTIONPLAN() + "','" + moveWarehouseParam.getMOMRESERVOIRAREAIN() + "','" + moveWarehouseParam.getMOMWAREHOUSEID() + "',TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'),";
            insertBbSql = insertBbSql + (StrUtil.isNotEmpty(moveWarehouseParam.getMOMBOXNOIN()) ? "'" + moveWarehouseParam.getMOMBOXNOIN() + "'," : "'',");
            insertBbSql = insertBbSql + "'" + moveWarehouseParam.getTotalNumber() + "')";
            insertBb = JDBCUtils.update(conn, insertBbSql, new Object[0]);
            log.info("新增零件出入库报表:{}", insertBbSql);
            return insertBb == 0 ? 0 : 1;
        }
    }

    private Integer insertYkrw(MoveWarehouseParam moveWarehouseParam, String userName, Timestamp timestamp, String userId, Connection conn) {
        String queryCode = " SELECT MOMTASKID FROM DGMOMPTDGMOMGLWJLJYKMX  WHERE MOMTASKID LIKE '%" + WJUtils.generateId() + "%'  ORDER BY MOMTASKID DESC ";
        List<MoveWarehouseParam> codeList = JDBCUtils.getForList(conn, MoveWarehouseParam.class, queryCode, new Object[0]);
        String taskId = "";
        if (ObjectUtil.isNotEmpty(codeList) && StrUtil.isNotEmpty(((MoveWarehouseParam)codeList.get(0)).getMOMTASKID())) {
            taskId = WJUtils.generateDocumentNumbers(((MoveWarehouseParam)codeList.get(0)).getMOMTASKID());
        } else {
            taskId = WJUtils.generateDocumentNumbers(WJUtils.increment(Integer.parseInt("0000")));
        }

        String insertYkmx = "INSERT INTO BFDEV0.DGMOMPTDGMOMGLWJLJYKMX(ID,  MOMBOXNOIN, MOMBOXNOOUT, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON,  MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON,  MOMDATATIME, MOMGOODSALLOCATIONIN, MOMGOODSALLOCATIONOUT,  MOMHANDLEDBY, MOMNUMBER, MOMPARTLIST, MOMPRODUCTIONPLAN,  MOMRESERVOIRAREAIN, MOMRESERVOIRAREAOUT, MOMTASKID,  MOMWAREHOUSEID, VERSION, MOVENUMBER) VALUES('" + UUID.randomUUID() + "',";
        insertYkmx = insertYkmx + (StrUtil.isNotEmpty(moveWarehouseParam.getMOMBOXNOIN()) ? " '" + moveWarehouseParam.getMOMBOXNOIN() + "', " : " '', ");
        insertYkmx = insertYkmx + (StrUtil.isNotEmpty(moveWarehouseParam.getMOMBOXNOOUT()) ? " '" + moveWarehouseParam.getMOMBOXNOOUT() + "', " : " '', ");
        insertYkmx = insertYkmx + " '" + userName + "', TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), '" + userName + "', TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), '" + moveWarehouseParam.getMOMGOODSALLOCATIONIN() + "',  '" + moveWarehouseParam.getMOMGOODSALLOCATIONOUT() + "',  '" + userId + "',  '0',  '" + moveWarehouseParam.getMOMPARTLIST() + "',  '" + moveWarehouseParam.getMOMPRODUCTIONPLAN() + "',  '" + moveWarehouseParam.getMOMRESERVOIRAREAIN() + "',  '" + moveWarehouseParam.getMOMRESERVOIRAREAOUT() + "',  'YK" + taskId + "', '" + moveWarehouseParam.getMOMWAREHOUSEID() + "',  TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), '" + moveWarehouseParam.getTotalNumber() + "')";
        int updateYkmx = JDBCUtils.update(conn, insertYkmx, new Object[0]);
        log.info("新增移库任务明细:{}", insertYkmx);
        return updateYkmx == 0 ? 0 : 1;
    }

    public AjaxResult queryFreight(QueryReservoirAreaDao queryReservoirAreaDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (StrUtil.isNotEmpty(queryReservoirAreaDao.getHouseId())) {
                String houseIdSql = "SELECT  ck.ID as CKID, ck.MOMWAREHOUSENAME as CKMC,hw.ID AS HWID,hw.MOMGOODSALLOCATION AS HWMC , hw.MOMRESERVOIRAREAMESSAGE AS KQID,kq.MOMRESERVOIRAREANAME AS KQMC  FROM  DGMOMPTDGMOMGLLJJCKGLHWXX hw  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON  ck.id = hw.MOMWAREHOUSENAME  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON  hw.MOMRESERVOIRAREAMESSAGE = kq.id  WHERE  hw.MOMWAREHOUSENAME ='" + queryReservoirAreaDao.getHouseId() + "' GROUP BY  ck.ID ,ck.MOMWAREHOUSENAME,hw.ID , hw.MOMGOODSALLOCATION,  hw.MOMRESERVOIRAREAMESSAGE , kq.MOMRESERVOIRAREANAME";
                List<QueryFreightDao> reservoirAreaList = JDBCUtils.getForList(conn, QueryFreightDao.class, houseIdSql, new Object[0]);
                log.info("根据仓库id查询货位信息:{}", houseIdSql);
                js.put("queryIntoStorageReservoirAreaList", reservoirAreaList);
                conn.commit();
                var4 = AjaxResult.success("查询货位信息成功", js);
                return var4;
            }

            var4 = AjaxResult.error("仓库id不能为空");
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询货位信息失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryWarehouse() {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            log.info("查询仓库信息:{}", ReportLossReportOverflowSqlEnum.QUERY_BB_WAREHOUSE_SQL.getValue());
            List<QueryWarehouseDao> queryReportWarehouseList = JDBCUtils.getForList(conn, QueryWarehouseDao.class, ReportLossReportOverflowSqlEnum.QUERY_BB_WAREHOUSE_SQL.getValue(), new Object[0]);
            js.put("queryWarehouse", queryReportWarehouseList);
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

    public AjaxResult queryJobNumber(QueryJobDao queryJobDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String sql = " SELECT scgl.MOMJOBNUMBER  FROM   DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl  ON scgl.ID  = bb.MOMPRODUCTIONPLAN  where bb.MOMWAREHOUSEID ='" + queryJobDao.getHouseId() + "'  GROUP BY  scgl.MOMJOBNUMBER";
            log.info("工号查询:{}", sql);
            List<QueryJobNumberDao> queryJobNumberList = JDBCUtils.getForList(conn, QueryJobNumberDao.class, sql, new Object[0]);
            js.put("queryJobNumberList", queryJobNumberList);
            conn.commit();
            AjaxResult var6 = AjaxResult.success("查询工号成功", js);
            return var6;
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            var5 = AjaxResult.error("查询工号失败", var10.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryNumber(QueryJobDao queryJobDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String sql = " SELECT scgl.ID ,scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME  FROM   DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl  ON scgl.ID  = bb.MOMPRODUCTIONPLAN   WHERE scgl.MOMJOBNUMBER ='" + queryJobDao.getNumber() + "' AND  bb.MOMWAREHOUSEID ='" + queryJobDao.getHouseId() + "' GROUP BY scgl.ID ,scgl.MOMPARTSDRAWINGNUMBER,scgl.MOMPARTSDRAWINGNAME";
            log.info("部件号查询:{}", sql);
            List<QueryJobNumberDao> queryJobNumberList = JDBCUtils.getForList(conn, QueryJobNumberDao.class, sql, new Object[0]);
            js.put("queryJobNumberList", queryJobNumberList);
            conn.commit();
            AjaxResult var6 = AjaxResult.success("查询部件号成功", js);
            return var6;
        } catch (Exception var10) {
            JDBCUtils.dataRollback(conn);
            var10.printStackTrace();
            var5 = AjaxResult.error("查询部件号失败", var10.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    private void conditionQueries(SpaceInventoryInputDao spaceInventoryInputDao, StringBuilder sql) {
        Map<String, String> params = new HashMap();
        params.put("ljxx.COMPNAME", spaceInventoryInputDao.getPartName());
        params.put("ljxx.DRAWING", spaceInventoryInputDao.getPartDrawingNumber());
        params.put("ljxx.MRL", spaceInventoryInputDao.getMaterial());
        params.put("scgl.MOMJOBNUMBER", spaceInventoryInputDao.getJobNumber());
        params.put("scgl.MOMPARTSDRAWINGNUMBER", spaceInventoryInputDao.getUnitNumber());
        params.put("ck.MOMWAREHOUSENAME", spaceInventoryInputDao.getOwningWarehouse());
        params.put("kq.MOMRESERVOIRAREANAME", spaceInventoryInputDao.getReservoirArea());
        params.put("hw.MOMGOODSALLOCATION", spaceInventoryInputDao.getFreightLocation());
        Iterator var4 = params.entrySet().iterator();

        while(var4.hasNext()) {
            Map.Entry<String, String> entry = (Map.Entry)var4.next();
            if (StrUtil.isNotEmpty((CharSequence)entry.getValue())) {
                sql.append(" AND ").append((String)entry.getKey()).append(" LIKE '%").append((String)entry.getValue()).append("%' ");
            }
        }

        sql.append(" GROUP BY   ck.ID ,ck.MOMWAREHOUSENAME,kq.ID, kq.MOMRESERVOIRAREANAME,hw.ID , hw.MOMGOODSALLOCATION , scgl.ID,scgl.MOMJOBNUMBER , scgl.MOMPARTSDRAWINGNUMBER , ljxx.COMPCODE,ljxx.COMPNAME,ljxx.DRAWING,ljxx.MRL, ljxx.SINGLEWEIGHT,ljxx.DIAMETER, ljxx.WALLTHICK,ljxx.LEN,ljxx.HEIGHT,ljxx.WIDTH,ljxx.THICK,bb.MOMBOXNO,ljxx.id,bb.id ");
    }

    private String getMoveLibrary() {
        String sql = "SELECT ykmx.id as YKMXID, ykmx.MOMTASKID, ykmx.MOVENUMBER as TOTALNUMBER,to_char(ykmx.MOMDATATIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDATATIME , ykmx.MOMBOXNOIN,ykmx.MOMBOXNOOUT,   hw1.MOMGOODSALLOCATION AS MOMGOODSALLOCATIONIN, hw2.MOMGOODSALLOCATION AS MOMGOODSALLOCATIONOUT,  kq1.MOMRESERVOIRAREANAME AS MOMRESERVOIRAREAIN, kq2.MOMRESERVOIRAREANAME AS MOMRESERVOIRAREAOUT,  CK.ID AS MOMWAREHOUSEID,ck.MOMWAREHOUSENAME AS MOMWAREHOUSENAME ,  SCGL.MOMJOBNUMBER AS MOMJOBNUMBER, SCGL.MOMPARTSDRAWINGNAME ,SCGL.MOMPARTSDRAWINGNUMBER ,  LJ.COMPNAME ,lj.DRAWING ,lj.COMPCODE, users.NAME_CHS AS MOMHANDLEDBY FROM DGMOMPTDGMOMGLWJLJYKMX ykmx   JOIN DGMOMPTDGMOMGLLJJCKGLHWXX  hw1 ON ykmx.MOMGOODSALLOCATIONIN = hw1.id  JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw2 ON ykmx.MOMGOODSALLOCATIONout = hw2.id  JOIN DGMOMPTDGMOMGLLJJCKGLKQXX  kq1 ON ykmx.MOMRESERVOIRAREAIN = kq1.id  JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq2 ON ykmx.MOMRESERVOIRAREAOUT = kq2.id  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl  ON scgl.id =YKMX.MOMPRODUCTIONPLAN   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck  ON ck.id =YKMX.MOMWAREHOUSEID   LEFT JOIN DGMOMPTDGFGMCOMPONENT lj  ON lj.id =YKMX.MOMPARTLIST  LEFT JOIN GSPUSER users ON  YKMX.MOMHANDLEDBY = users.ID WHERE 1=1";
        return sql;
    }

    private StringBuilder getInventory(PartInputDao partInputDao) {
        String sql = " SELECT ljxx.ID,ljxx.COMPCODE,ljxx.COMPNAME, ljxx.DRAWING,ljxx.MRL,ljxx.SINGLEWEIGHT, ljxx.DIAMETER,ljxx.WALLTHICK,ljxx.LEN, ljxx.HEIGHT,ljxx.WIDTH,ljxx.THICK, ljxx.FARM,ljxx.ROUTELINE , ck.id as ckid,ck.MOMWAREHOUSENAME as ckmc , SUM(bb.CURRENTINVENTORY) as  dqkc FROM DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGFGMCOMPONENT ljxx  ON  ljxx.id = bb.MOMPARTLIST   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck  ON  ck.id = bb.MOMWAREHOUSEID   WHERE bb.CURRENTINVENTORY >0 ";
        StringBuilder query = new StringBuilder(sql);
        if (ObjectUtil.isNotEmpty(partInputDao)) {
            WJUtils.appendCondition(query, "ljxx.COMPNAME", partInputDao.getLjmc());
            WJUtils.appendCondition(query, "ljxx.DRAWING", partInputDao.getLjth());
            WJUtils.appendCondition(query, "ck.MOMWAREHOUSENAME", partInputDao.getCkmc());
            WJUtils.appendCondition(query, "ljxx.MRL", partInputDao.getCz());
        }

        query.append(" GROUP BY ljxx.ID,ljxx.COMPCODE,ljxx.COMPNAME, ljxx.DRAWING,ljxx.MRL,ljxx.SINGLEWEIGHT, ljxx.DIAMETER,ljxx.WALLTHICK,ljxx.LEN, ljxx.HEIGHT,ljxx.WIDTH,ljxx.THICK, ljxx.FARM,ljxx.ROUTELINE,  ck.id ,ck.MOMWAREHOUSENAME");
        return query;
    }

    private String getSpaceInventorySql() {
        return "SELECT ck.ID AS CKID,ck.MOMWAREHOUSENAME,kq.ID AS KQID, kq.MOMRESERVOIRAREANAME, hw.ID AS HWID , hw.MOMGOODSALLOCATION ,scgl.MOMJOBNUMBER ,  scgl.ID as SCJHID,scgl.MOMPARTSDRAWINGNUMBER , ljxx.COMPCODE,ljxx.COMPNAME,ljxx.DRAWING, ljxx.MRL,ljxx.SINGLEWEIGHT,ljxx.DIAMETER,ljxx.id as LJID , ljxx.WALLTHICK,ljxx.LEN,ljxx.HEIGHT,ljxx.WIDTH,ljxx.THICK, bb.id as BBID,bb.MOMBOXNO ,SUM(bb.CURRENTINVENTORY) AS MOMTOTALNUMBER  FROM  DGMOMPTDGMOMGLSYMLJCRKBB bb  LEFT JOIN DGMOMPTDGFGMCOMPONENT ljxx  ON ljxx.id = bb.MOMPARTLIST   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck   ON  ck.id = bb.MOMWAREHOUSEID   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl    ON  scgl.id = bb.MOMPRODUCTIONPLAN   LEFT JOIN  DGMOMPTDGMOMGLLJJCKGLKQXX kq   ON  kq.id = bb.MOMRESERVOIRAREA   LEFT JOIN  DGMOMPTDGMOMGLLJJCKGLHWXX hw    ON  hw.id = bb.MOMGOODSALLOCATION  WHERE bb.CURRENTINVENTORY >0 ";
    }

    private String getPartsListInventory(String drawing) {
        return "SELECT  ID AS LJID, COMPCODE,  COMPNAME,  DRAWING,  MRL,  SINGLEWEIGHT,  DIAMETER,  ROUTELINE,  WALLTHICK,  LEN,  HEIGHT,  WIDTH,  THICK,  FARM,  BLANKSIZE,  SEQNO FROM  DGMOMPTDGFGMCOMPONENT WHERE  SSBJGUID IN ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + drawing + "' )  AND SSBJBB = ( SELECT SSBJBB FROM ( SELECT SSBJBB FROM DGMOMPTDGFGMCOMPONENT  WHERE DRAWING = '" + drawing + "' ORDER BY SSBJBB DESC ) WHERE ROWNUM = 1 )";
    }
}

