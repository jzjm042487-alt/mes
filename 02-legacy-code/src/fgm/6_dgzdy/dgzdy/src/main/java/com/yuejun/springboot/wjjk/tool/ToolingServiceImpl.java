package com.yuejun.springboot.wjjk.tool;

import com.yuejun.springboot.fgmjk.util.AjaxResult;

import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.wjjk.model.DGMOMPTDGMOMWJTOOLING;
import com.yuejun.springboot.wjjk.model.DGMOMWJTOOLINGBB;
import com.yuejun.springboot.wjjk.tool.dao.*;
import com.yuejun.springboot.wjjk.util.StringUtils;
import com.yuejun.springboot.wjjk.util.WJUtils;
import net.minidev.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.*;
import org.jetbrains.annotations.NotNull;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.PageUtil;
import cn.hutool.core.util.StrUtil;



@Service
public class ToolingServiceImpl {

    private static final Logger log = LoggerFactory.getLogger(ToolingServiceImpl.class);

    public AjaxResult queryTooling(QueryTooling queryTooling) {
        Connection conn = null;
        JSONObject js = new JSONObject();
        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DGMOMPTDGMOMWJTOOLING> toolingList = this.queryToolingSql(queryTooling, conn);
            PageUtil.setFirstPageNo(1);
            List<DGMOMPTDGMOMWJTOOLING> toolingPageList = ListUtil.page(queryTooling.getPageNumber(), queryTooling.getPageSize(), toolingList);
            Integer total = ObjectUtil.isEmpty(toolingList) ? 0 : toolingList.size();
            js.put("toolingList", toolingPageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询工具工装失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult saveTooling(DGMOMPTDGMOMWJTOOLING tooling) {
        Connection conn = null;

        AjaxResult var3;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isEmpty(tooling)) {
                throw new RuntimeException("保存工具工装数据为空!");
            }

            this.insertToolingSql(tooling, conn);
            conn.commit();
            var3 = AjaxResult.success("保存工具工装成功");
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            AjaxResult var4 = AjaxResult.error("保存工具工装失败", var8.getMessage());
            return var4;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var3;
    }

    public AjaxResult queryEnterWarehouse(QueryEnterWarehouseDao queryEnterWarehouseDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<EnterWarehouseDao> enterWarehouseList = this.queryEnterWarehouseSql(queryEnterWarehouseDao, conn);
            PageUtil.setFirstPageNo(1);
            List<EnterWarehouseDao> warehouseDaoList = ListUtil.page(queryEnterWarehouseDao.getPageNumber(), queryEnterWarehouseDao.getPageSize(), enterWarehouseList);
            Integer total = ObjectUtil.isEmpty(enterWarehouseList) ? 0 : enterWarehouseList.size();
            js.put("enterWarehouseList", warehouseDaoList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装入库成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询工具工装入库失败", var11.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryReturnWarehouse(QueryEnterWarehouseDao queryEnterWarehouseDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<EnterWarehouseDao> enterWarehouseList = this.queryReturnWarehouseSql(queryEnterWarehouseDao, conn);
            PageUtil.setFirstPageNo(1);
            List<EnterWarehouseDao> warehouseDaoList = ListUtil.page(queryEnterWarehouseDao.getPageNumber(), queryEnterWarehouseDao.getPageSize(), enterWarehouseList);
            Integer total = ObjectUtil.isEmpty(enterWarehouseList) ? 0 : enterWarehouseList.size();
            js.put("enterWarehouseList", warehouseDaoList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装入库成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询工具工装入库失败", var11.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryEnterWarehousemx(String id) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<EnterWarehouseDao> enterWarehouseList = queryEnterWarehouseSql(id, conn);
            js.put("enterWarehouseList", enterWarehouseList);
            conn.commit();
            var5 = AjaxResult.success("查询工具工装入库明细成功", js);
            return var5;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询工具工装入库明细失败", var9.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryLendWarehousemx(String id) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<EnterWarehouseDao> enterWarehouseList = queryLendWarehousemxSql(id, conn);
            if (ObjectUtil.isNotEmpty(enterWarehouseList)) {
                Iterator var13 = enterWarehouseList.iterator();

                while(var13.hasNext()) {
                    EnterWarehouseDao lendWarehouse = (EnterWarehouseDao)var13.next();
                    DGMOMWJTOOLINGBB bbData = this.getBbData(lendWarehouse.getMOMENTERWAREHOUSE(), lendWarehouse.getMOMFREIGHTSPACE(), lendWarehouse.getMOMRESERVOIRAREA(), lendWarehouse.getMOMMATERIALID(), conn);
                    lendWarehouse.setMOMACTUALINVENTORY(ObjectUtil.isNotEmpty(bbData.getMOMACTUALINVENTORY()) ? bbData.getMOMACTUALINVENTORY() : new BigDecimal("0"));
                }
            }

            js.put("enterWarehouseList", enterWarehouseList);
            conn.commit();
            var5 = AjaxResult.success("查询工具工装借出明细成功", js);
            return var5;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var5 = AjaxResult.error("查询工具工装借出明细失败", var11.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult insertEnterWarehouse(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.updateEnterWarehouseSql(insertEnterWarehouseDao, conn);
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装入库成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装入库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult deleteEnterWarehouse(DeleteEnterWarehouseDao deleteEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(deleteEnterWarehouseDao.getIdList())) {
                this.deleteEnterWarehouseSql(deleteEnterWarehouseDao, conn);
            }

            conn.commit();
            AjaxResult var3 = AjaxResult.success("删除工具工装入库成功");
            return var3;
        } catch (Exception var8) {
            JDBCUtils.dataRollback(conn);
            var8.printStackTrace();
            var4 = AjaxResult.error("删除工具工装入库失败", var8.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult redRushEnterWarehouse(String state, List<RedRushEnterWarehousMxDao> rushEnterWarehousMxList) {
        Connection conn = null;

        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(rushEnterWarehousMxList)) {
//                CafSession curSession = CAFContext.current.getCurrentSession();
//                String userName = curSession.getUserName();
//                String userId = curSession.getUserId();
                String userName = "admin";
                String userId = "admin";
                Timestamp timestamp = new Timestamp((new Date()).getTime());
                Iterator var8 = rushEnterWarehousMxList.iterator();

                while(var8.hasNext()) {
                    RedRushEnterWarehousMxDao enterWarehousMx = (RedRushEnterWarehousMxDao)var8.next();
                    DGMOMWJTOOLINGBB instance = this.getBbData(enterWarehousMx.getWarehouse(), enterWarehousMx.getMOMFREIGHTSPACE(), enterWarehousMx.getMOMRESERVOIRAREA(), enterWarehousMx.getMOMMATERIALID(), conn);
                    if (!ObjectUtil.isNotEmpty(instance) || !ObjectUtil.isNotEmpty(instance.getMOMACTUALINVENTORY())) {
                        AjaxResult var20 = AjaxResult.warn("未查询到报表数据，红冲失败");
                        return var20;
                    }

                    int i = instance.getMOMACTUALINVENTORY().compareTo(enterWarehousMx.getMOMNUMBER());
                    AjaxResult var12;
                    if (i < 0) {
                        var12 = AjaxResult.warn("入库库存不足，红冲失败");
                        return var12;
                    }

                    if ("0".equals(state)) {
                        this.redRushEnterWarehouseSql(enterWarehousMx, userId, userName, timestamp, conn);
                        this.saveBbData(conn, enterWarehousMx.getMOMNUMBER(), instance.getID());
                    } else if ("1".equals(state)) {
                        enterWarehousMx.setMOMNUMBER(new BigDecimal("" + enterWarehousMx.getMOMNUMBER().negate()));
                        this.redRushEnterWarehouseSql(enterWarehousMx, userId, userName, timestamp, conn);
                        this.saveBbData(conn, enterWarehousMx.getMOMNUMBER().negate(), instance.getID());
                    } else {
                        if (!"2".equals(state)) {
                            var12 = AjaxResult.warn("红冲状态异常");
                            return var12;
                        }

                        this.redRushReturnWarehouseSql(enterWarehousMx, userId, userName, timestamp, conn);
                        this.saveBbData(conn, enterWarehousMx.getMOMRETUTNQUANTITY(), instance.getID());
                    }
                }
            }

            conn.commit();
            AjaxResult var18 = AjaxResult.success("红冲工具工装入库明细成功");
            return var18;
        } catch (Exception var16) {
            JDBCUtils.dataRollback(conn);
            var16.printStackTrace();
            AjaxResult var5 = AjaxResult.error("红冲工具工装入库明细失败", var16.toString());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }
    }

    public AjaxResult queryOutWarehouse(QueryOutWarehouseDao queryOutWarehouse) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            List<OutWarehouseDao> outWarehouseDaoList = this.queryOutWarehouseSql(queryOutWarehouse, conn);
            Integer total = ObjectUtil.isEmpty(outWarehouseDaoList) ? 0 : outWarehouseDaoList.size();
            PageUtil.setFirstPageNo(1);
            List<OutWarehouseDao> warehousePageList = ListUtil.page(queryOutWarehouse.getPageNumber(), queryOutWarehouse.getPageSize(), outWarehouseDaoList);
            js.put("warehousePageList", warehousePageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装出库成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("查询工具工装出库失败", var11);
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult insertOutWarehouse(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();

            String userName = "admin";
            String userId = "admin";

            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.updateOutWarehouseSql(insertEnterWarehouseDao, conn);
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装出库成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装出库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryUsers(String name) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<UserInfo> userList = this.queryUserSql(name, conn);
            js.put("user", userList);
            conn.commit();
            var5 = AjaxResult.success("查询用户信息成功", js);
            return var5;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询用户信息失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryWarehouse(String state) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var11;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (!StringUtils.isNotEmpty(state)) {
                var11 = AjaxResult.error("查询仓库信息状态不能为空!");
                return var11;
            }

            List queryReportWarehouseList;
            if ("0".equals(state)) {
                queryReportWarehouseList = this.queryRkWarehouse(conn);
                js.put("queryWarehouseList", queryReportWarehouseList);
            } else {
                if (!"1".equals(state)) {
                    var11 = AjaxResult.error("查询仓库信息状态有误!");
                    return var11;
                }

                queryReportWarehouseList = this.queryCkWarehouse(conn);
                js.put("queryReportWarehouse", queryReportWarehouseList);
            }

            conn.commit();
            var11 = AjaxResult.success("查询仓库信息成功", js);
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询仓库信息失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var11;
    }

    public AjaxResult queryIntoStorageReservoirArea(QueryFreightSpace queryFreightSpace) {
        Connection conn = null;
        JSONObject js = new JSONObject();
        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List reservoirAreaList = new ArrayList();
            if (ObjectUtil.isNotEmpty(queryFreightSpace) && ObjectUtil.isNotEmpty(queryFreightSpace.getCkId()) && "1".equals(queryFreightSpace.getState())) {
                reservoirAreaList = this.queryRkFreightSql(queryFreightSpace, conn);
            } else if (ObjectUtil.isNotEmpty(queryFreightSpace) && ObjectUtil.isNotEmpty(queryFreightSpace.getCkId()) && "0".equals(queryFreightSpace.getState())) {
                reservoirAreaList = this.queryCkFreightSql(queryFreightSpace, conn);
            } else {
                if (!ObjectUtil.isNotEmpty(queryFreightSpace) || !ObjectUtil.isNotEmpty(queryFreightSpace.getCkId()) || !"2".equals(queryFreightSpace.getState()) || !ObjectUtil.isNotEmpty(queryFreightSpace.getWlId())) {
                    var5 = AjaxResult.error("仓库id不能为空");
                    return var5;
                }
                reservoirAreaList = this.queryTkjcFreightSql(queryFreightSpace, conn);
            }
            js.put("queryIntoStorageReservoirAreaList", reservoirAreaList);
            conn.commit();
            var5 = AjaxResult.success("查询库区信息成功", js);
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询库区信息失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryNumber(QueryCkNumber queryCkNumber) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (StrUtil.isNotEmpty(queryCkNumber.getCKID()) && StrUtil.isNotEmpty(queryCkNumber.getKQID()) && StrUtil.isNotEmpty(queryCkNumber.getHWID()) && StrUtil.isNotEmpty(queryCkNumber.getWLID())) {
                DGMOMWJTOOLINGBB bbData = this.getBbData(queryCkNumber.getCKID(), queryCkNumber.getHWID(), queryCkNumber.getKQID(), queryCkNumber.getWLID(), conn);
                js.put("bbData", bbData);
                conn.commit();
                var4 = AjaxResult.success("查询出库数量成功", js);
                return var4;
            }

            var4 = AjaxResult.warn("查询出库数量失败,参数错误");
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            AjaxResult var5 = AjaxResult.error("查询出库数量失败", var9.getMessage());
            return var5;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult returnNumber(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.updateOutWarehouseSql(insertEnterWarehouseDao, conn);
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装退库成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装退库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult redRushReturnWarehouse(List<RedRushEnterWarehousMxDao> insertEnterWarehouses) {
        Connection conn = null;

        AjaxResult var18;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(insertEnterWarehouses)) {
//                CafSession curSession = CAFContext.current.getCurrentSession();
//                String userName = curSession.getUserName();
//                String userId = curSession.getUserId();

                String userName = "admin";
                String userId = "admin";

                Timestamp timestamp = new Timestamp((new Date()).getTime());
                Iterator var7 = insertEnterWarehouses.iterator();

                while(var7.hasNext()) {
                    RedRushEnterWarehousMxDao enterWarehousMx = (RedRushEnterWarehousMxDao)var7.next();
                    DGMOMWJTOOLINGBB instance = this.getBbData(enterWarehousMx.getWarehouse(), enterWarehousMx.getMOMFREIGHTSPACE(), enterWarehousMx.getMOMRESERVOIRAREA(), enterWarehousMx.getMOMMATERIALID(), conn);
                    if (!ObjectUtil.isNotEmpty(instance) || !ObjectUtil.isNotEmpty(instance.getMOMACTUALINVENTORY())) {
                        AjaxResult var17 = AjaxResult.warn("未查询到报表数据，红冲失败");
                        return var17;
                    }

                    int i = instance.getMOMACTUALINVENTORY().compareTo(enterWarehousMx.getMOMNUMBER());
                    if (i < 0) {
                        AjaxResult var11 = AjaxResult.warn("入库库存不足，红冲失败");
                        return var11;
                    }

                    enterWarehousMx.setMOMRETUTNQUANTITY(enterWarehousMx.getMOMRETUTNQUANTITY().negate());
                    this.redRushReturnWarehouseSql(enterWarehousMx, userId, userName, timestamp, conn);
                    this.saveBbData(conn, enterWarehousMx.getMOMRETUTNQUANTITY(), instance.getID());
                }
            }

            conn.commit();
            var18 = AjaxResult.success("红冲工具工装入库明细成功");
        } catch (Exception var15) {
            JDBCUtils.dataRollback(conn);
            var15.printStackTrace();
            AjaxResult var4 = AjaxResult.error("红冲工具工装入库明细失败", var15.toString());
            return var4;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var18;
    }

    public AjaxResult giveBack(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();

            String userName = "admin";
            String userId = "admin";

            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装还回成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装退库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryBbMaterial(String state) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DGMOMPTDGMOMWJTOOLING> toolingList = new ArrayList();
            if ("0".equals(state)) {
                QueryTooling queryTooling = new QueryTooling();
                toolingList = this.queryToolingSql(queryTooling, conn);
            } else if ("1".equals(state)) {
                toolingList = this.queryToolingSql(conn);
            }

            js.put("toolingList", toolingList);
            conn.commit();
            var5 = AjaxResult.success("查询报表物料成功", js);
            return var5;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询报表物料失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryTkMaterial(QueryTkMaterialDao queryTkMaterialDao) {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var5;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            List<DGMOMPTDGMOMWJTOOLING> toolingList = this.queryToolingSql(conn, queryTkMaterialDao);
            js.put("toolingList", toolingList);
            conn.commit();
            var5 = AjaxResult.success("查询报表物料成功", js);
            return var5;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var5 = AjaxResult.error("查询报表物料失败", var9.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var5;
    }

    public AjaxResult queryLendWarehouse(QueryLendWarehouseDao queryLendWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            List<EnterWarehouseDao> outWarehouseDaoList = this.queryLendWarehouseSql(queryLendWarehouseDao, conn);
            Integer total = ObjectUtil.isEmpty(outWarehouseDaoList) ? 0 : outWarehouseDaoList.size();
            PageUtil.setFirstPageNo(1);
            List<EnterWarehouseDao> warehousePageList = ListUtil.page(queryLendWarehouseDao.getPageNumber(), queryLendWarehouseDao.getPageSize(), outWarehouseDaoList);
            js.put("warehousePageList", warehousePageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装借出成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("查询工具工装借出失败", var11);
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryGiveBack(QueryLendWarehouseDao queryLendWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            List<EnterWarehouseDao> outWarehouseDaoList = this.queryGiveBackSql(queryLendWarehouseDao, conn);
            Integer total = ObjectUtil.isEmpty(outWarehouseDaoList) ? 0 : outWarehouseDaoList.size();
            PageUtil.setFirstPageNo(1);
            List<EnterWarehouseDao> warehousePageList = ListUtil.page(queryLendWarehouseDao.getPageNumber(), queryLendWarehouseDao.getPageSize(), outWarehouseDaoList);
            js.put("warehousePageList", warehousePageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装还回成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("查询工具工装还回失败", var11);
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult querySpaceInventory(QuerySpaceInventory querySpaceInventory) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            String query = "";
            if (ObjectUtil.isNotEmpty(querySpaceInventory) && StrUtil.isNotEmpty(querySpaceInventory.getState()) && StrUtil.equals("0", querySpaceInventory.getState())) {
                query = "SELECT wl.ID as MATERIALID ,wl.MOMMATERIALNAME as MATERIALNAME,  wl.MOMMATERIALCODE as MATERIALCODE,wl.MOMMODELNUMBER as MODELNUMBER,  wl.MOMSPECIFICATION as SPECIFICATION,wl.MOMUNIT as UNIT,wl.MOMMATERIALTYPE as MATERIALTYPE, ck.ID as WAREHOUSE,ck.MOMWAREHOUSENAME as WAREHOUSENAME,  hw.id as FREIGHTSPACE,hw.MOMGOODSALLOCATION as FREIGHTSPACENAME,  kq.id as RESERVOIRAREA,kq.MOMRESERVOIRAREANAME as RESERVOIRAREANAME,  bb.ID AS REPORTID ,bb.MOMACTUALINVENTORY as ACTUALINVENTORY FROM   DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON  hw.id = bb.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON  bb.MOMWAREHOUSE = ck.id  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON  bb.MOMRESERVOIRAREA = kq.id  LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON  wl.id = bb.MOMTOOLINALD  WHERE bb.MOMDATASTATE ='0' AND hw.MOMGOODSALLOCATION !='默认货位'";
            } else {
                if (!ObjectUtil.isNotEmpty(querySpaceInventory) || !StrUtil.isNotEmpty(querySpaceInventory.getState()) || !StrUtil.equals("1", querySpaceInventory.getState())) {
                    AjaxResult var5 = AjaxResult.warn("查询状态有误!");
                    return var5;
                }

                query = "SELECT wl.ID as MATERIALID ,wl.MOMMATERIALNAME as MATERIALNAME,  wl.MOMMATERIALCODE as MATERIALCODE,wl.MOMMODELNUMBER as MODELNUMBER,  wl.MOMSPECIFICATION as SPECIFICATION,wl.MOMUNIT as UNIT,wl.MOMMATERIALTYPE as MATERIALTYPE, ck.ID as WAREHOUSE,ck.MOMWAREHOUSENAME as WAREHOUSENAME,  hw.id as FREIGHTSPACE,hw.MOMGOODSALLOCATION as FREIGHTSPACENAME,  kq.id as RESERVOIRAREA,kq.MOMRESERVOIRAREANAME as RESERVOIRAREANAME,  bb.ID AS REPORTID ,bb.MOMACTUALINVENTORY as ACTUALINVENTORY, to_char(bb.MOMCREATEEDIT_LASTCHANGEDON,'YYYY-MM-DD HH24:MI:SS') AS TIMES FROM   DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON  hw.id = bb.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON  bb.MOMWAREHOUSE = ck.id  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON  bb.MOMRESERVOIRAREA = kq.id  LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON  wl.id = bb.MOMTOOLINALD  WHERE bb.MOMDATASTATE ='0' AND hw.MOMGOODSALLOCATION ='默认货位'";
            }

            StringBuilder str = new StringBuilder(query);
            WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", querySpaceInventory.getMaterialname());
            WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", querySpaceInventory.getMaterialcode());
            WJUtils.appendCondition(str, "wl.MOMSPECIFICATION", querySpaceInventory.getSpecification());
            WJUtils.appendCondition(str, "wl.MOMMODELNUMBER", querySpaceInventory.getModelnumber());
            WJUtils.appendCondition(str, "kq.MOMRESERVOIRAREANAME", querySpaceInventory.getReservoirarea());
            WJUtils.appendCondition(str, "hw.MOMGOODSALLOCATION", querySpaceInventory.getFreightspace());
            WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", querySpaceInventory.getWarehouse());
            log.info("货物查询:{}", str);
            List<SpaceInventory> spaceInventoryList = JDBCUtils.getForLists(conn, SpaceInventory.class, str.toString(), new Object[0]);
            Integer total = ObjectUtil.isEmpty(spaceInventoryList) ? 0 : spaceInventoryList.size();
            PageUtil.setFirstPageNo(1);
            List<SpaceInventory> spaceInventoryPageList = ListUtil.page(querySpaceInventory.getPageNumber(), querySpaceInventory.getPageSize(), spaceInventoryList);
            js.put("spaceInventoryPageList", spaceInventoryPageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var9 = AjaxResult.success("货物查询成功", js);
            return var9;
        } catch (Exception var13) {
            JDBCUtils.dataRollback(conn);
            var13.printStackTrace();
            var4 = AjaxResult.error("货物查询失败", var13);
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
            List<MoveWarehouseDao> moveWarehouseList = this.queryMoveLibrarySql(conn, queryMoveLibrary);
            PageUtil.setFirstPageNo(1);
            List<MoveWarehouseDao> pageMoveLibraryList = ListUtil.page(queryMoveLibrary.getPageNumber(), queryMoveLibrary.getPageSize(), moveWarehouseList);
            total = ObjectUtil.isEmpty(moveWarehouseList) ? 0 : moveWarehouseList.size();
            js.put("pageMoveLibraryList", pageMoveLibraryList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询移库明细成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var6 = AjaxResult.error("查询移库明细失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var6;
    }

    private List<MoveWarehouseDao> queryMoveLibrarySql(Connection conn, QueryMoveLibrary queryMoveLibrary) {
        String sql = "SELECT  wl.ID AS MATERIALID ,  wl.MOMMATERIALNAME AS MATERIALNAME,  wl.MOMMATERIALCODE AS MATERIALCODE,  wl.MOMMODELNUMBER AS MODELNUMBER,  wl.MOMSPECIFICATION AS SPECIFICATION,  wl.MOMUNIT AS UNIT, wl.MOMMATERIALTYPE as MATERIALTYPE, ck.ID AS WAREHOUSE,ck.MOMWAREHOUSENAME AS WAREHOUSENAME,  hw.id AS FREIGHTSPACEIN,hw.MOMGOODSALLOCATION AS FREIGHTSPACENAME,  hw1.id AS FREIGHTSPACEOUT,hw1.MOMGOODSALLOCATION AS FREIGHTSPACEOUTNAME,  kq.id AS RESERVOIRAREA,kq.MOMRESERVOIRAREANAME AS RESERVOIRAREANAME,  kq1.id AS RESERVOIRAREAOUT,kq1.MOMRESERVOIRAREANAME AS RESERVOIRAREANAMEOUT,  yk.ID AS YKMXID , yk.MOMTASKID as TASKID,yk.MOVENUMBER, to_char(yk.MOMDATATIME,'YYYY-MM-DD HH24:MI:SS') AS DATATIME ,   users.id as users,users.NAME_CHS as USERNAME  FROM  DGMOMPTDGMOMGLWJGJGZYKMX yk  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON  hw.id = yk.MOMGOODSALLOCATIONIN  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON  yk.MOMRESERVOIRAREAIN = kq.id  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw1 ON  hw1.id = yk.MOMGOODSALLOCATIONOUT  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq1 ON  yk.MOMRESERVOIRAREAOUT = kq1.id  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON  yk.MOMWAREHOUSEID = ck.id  LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON  wl.id = yk.MOMTOOLINGID  LEFT JOIN GSPUSER users  ON yk.MOMHANDLEDBY = users.ID WHERE  yk.MOMDATASTATE = '0'";
        StringBuilder str = new StringBuilder(sql);
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryMoveLibrary.getMATERIALNAME());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryMoveLibrary.getMATERIALCODE());
        WJUtils.appendCondition(str, "users.MOMRESERVOIRAREANAME", queryMoveLibrary.getUsername());
        WJUtils.appendCondition(str, "yk.MOMTASKID", queryMoveLibrary.getTASKID());
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryMoveLibrary.getWAREHOUSENAME());
        log.info("移库明细查询:{}", str);
        return JDBCUtils.getForLists(conn, MoveWarehouseDao.class, str.toString(), new Object[0]);
    }

    public AjaxResult moveLibrary(MoveWarehouse moveWarehouse) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            if (ObjectUtil.isNotEmpty(moveWarehouse)) {
                this.insertYkrw(moveWarehouse, userName, timestamp, userId, conn);
                this.updateNumber(moveWarehouse, conn);
                this.updateBbData(moveWarehouse, conn, userName, timestamp);
            }

            conn.commit();
            AjaxResult var7 = AjaxResult.success("移库成功");
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("移库操作失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryWarehouseSpace(String warehouseId) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            if (!StrUtil.isEmpty(warehouseId)) {
                List<QueryWarehouseSpace> warehouseSpaceList = this.queryQueryWarehouseSpaces(warehouseId, conn);
                js.put("warehouseSpaceList", warehouseSpaceList);
                conn.commit();
                AjaxResult var5 = AjaxResult.success("查询仓库货位成功", js);
                return var5;
            }

            var4 = AjaxResult.warn("未获取到仓库信息");
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var4 = AjaxResult.error("查询仓库货位失败", var9.getMessage());
            return var4;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult overhaul(MoveWarehouse moveWarehouse) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            if (ObjectUtil.isEmpty(moveWarehouse) || StrUtil.isEmpty(moveWarehouse.getWAREHOUSEID())) {
                AjaxResult var16 = AjaxResult.warn("仓库信息有误!");
                return var16;
            }

            String query = " SELECT   ck.ID AS WAREHOUSE,  ck.MOMWAREHOUSENAME AS WAREHOUSENAME,  hw.id AS FREIGHTSPACE,  hw.MOMGOODSALLOCATION AS FREIGHTSPACENAME,  kq.id AS RESERVOIRAREA,  kq.MOMRESERVOIRAREANAME AS RESERVOIRAREANAME  FROM   DGMOMPTDGMOMGLLJJCKGLCKXX ck   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON   hw.MOMWAREHOUSENAME = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON  hw.MOMRESERVOIRAREAMESSAGE = kq.id  WHERE   ck.MOMDATASTATE = '0'   AND ck.ID='" + moveWarehouse.getWAREHOUSEID() + "' AND hw.MOMGOODSALLOCATION='默认货位'";
            QueryWarehouseSpace warehouseSpace = (QueryWarehouseSpace)JDBCUtils.getInstance(conn, QueryWarehouseSpace.class, query, new Object[0]);
            AjaxResult var9;
            if (ObjectUtil.isEmpty(warehouseSpace) || StrUtil.isEmpty(warehouseSpace.getFREIGHTSPACE()) || StrUtil.isEmpty(warehouseSpace.getRESERVOIRAREA())) {
                var9 = AjaxResult.warn("未查询到检修货位！");
                return var9;
            }

            moveWarehouse.setFREIGHTSPACEIN(warehouseSpace.getFREIGHTSPACE());
            moveWarehouse.setRESERVOIRAREAIN(warehouseSpace.getRESERVOIRAREA());
            if (ObjectUtil.isNotEmpty(moveWarehouse)) {
                this.insertYkrw(moveWarehouse, userName, timestamp, userId, conn);
                this.updateNumber(moveWarehouse, conn);
                this.updateBbData(moveWarehouse, conn, userName, timestamp);
            }

            conn.commit();
            var9 = AjaxResult.success("检修成功");
            return var9;
        } catch (Exception var13) {
            JDBCUtils.dataRollback(conn);
            var13.printStackTrace();
            var4 = AjaxResult.error("检修失败", var13.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryInventory(QuerySpaceInventory querySpaceInventory) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            List<SpaceInventory> spaceInventoryList = this.getSpaceInventorieSql(querySpaceInventory, conn);
            List<SpaceInventory> actualInventoryList = this.getRepairInventorySql(conn);
            Integer total = ObjectUtil.isEmpty(spaceInventoryList) ? 0 : spaceInventoryList.size();
            PageUtil.setFirstPageNo(1);
            List<SpaceInventory> spaceInventoryPageList = ListUtil.page(querySpaceInventory.getPageNumber(), querySpaceInventory.getPageSize(), spaceInventoryList);
            this.setRepairInventory(spaceInventoryPageList, actualInventoryList);
            js.put("spaceInventoryPageList", spaceInventoryPageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("查询库存成功", js);
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("查询库存失败", var12.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult inventoryEarlyWarning(QuerySpaceInventory querySpaceInventory) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            List<SpaceInventory> spaceInventoryList = this.getInventoryEarlyWarningSql(querySpaceInventory, conn);
            Integer total = ObjectUtil.isEmpty(spaceInventoryList) ? 0 : spaceInventoryList.size();
            PageUtil.setFirstPageNo(1);
            List<SpaceInventory> spaceInventoryPageList = ListUtil.page(querySpaceInventory.getPageNumber(), querySpaceInventory.getPageSize(), spaceInventoryList);
            if (ObjectUtil.isNotEmpty(spaceInventoryPageList)) {
                Iterator var7 = spaceInventoryPageList.iterator();

                while(var7.hasNext()) {
                    SpaceInventory inventory = (SpaceInventory)var7.next();
                    if (ObjectUtil.isNotEmpty(inventory.getINVENTORYFLOOR())) {
                        BigDecimal bh = inventory.getACTUALINVENTORY().compareTo(inventory.getINVENTORYFLOOR()) <= 0 ? inventory.getINVENTORYFLOOR().subtract(inventory.getACTUALINVENTORY()) : new BigDecimal("0");
                        inventory.setREPLENISHMENTQUANTITY(bh);
                    } else {
                        inventory.setREPLENISHMENTQUANTITY(new BigDecimal("0"));
                    }
                }
            }

            js.put("spaceInventoryPageList", spaceInventoryPageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var16 = AjaxResult.success("查询库存预警成功", js);
            return var16;
        } catch (Exception var13) {
            JDBCUtils.dataRollback(conn);
            var13.printStackTrace();
            var4 = AjaxResult.error("查询库存预警失败", var13.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult queryReportOverflowIntoStorage(QueryLendWarehouseDao queryLendWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            JSONObject js = new JSONObject();
            List<OutWarehouseDao> outWarehouseDaoList = this.queryReportOverflowIntoStorageSql(queryLendWarehouseDao, conn);
            Integer total = ObjectUtil.isEmpty(outWarehouseDaoList) ? 0 : outWarehouseDaoList.size();
            PageUtil.setFirstPageNo(1);
            List<OutWarehouseDao> warehousePageList = ListUtil.page(queryLendWarehouseDao.getPageNumber(), queryLendWarehouseDao.getPageSize(), outWarehouseDaoList);
            js.put("warehousePageList", warehousePageList);
            js.put("total", total);
            conn.commit();
            AjaxResult var7 = AjaxResult.success("查询工具工装报损出库成功", js);
            return var7;
        } catch (Exception var11) {
            JDBCUtils.dataRollback(conn);
            var11.printStackTrace();
            var4 = AjaxResult.error("查询工具工装报损出库失败", var11.getMessage());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult addReportOverflowIntoStorage(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.updateOutWarehouseSql(insertEnterWarehouseDao, conn);
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装出库成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装出库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult addReportLossOutWarehouse(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.updateOutWarehouseSql(insertEnterWarehouseDao, conn);
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装出库成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装出库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult getCode() {
        Connection conn = null;
        JSONObject js = new JSONObject();

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            String code = "";
            EnterWarehouseDao instance = this.getCode(conn);
            code = code + (ObjectUtil.isNotEmpty(instance) ? WJUtils.generateDocumentNumbers(instance.getMOMDOCUMENTCODE()) : WJUtils.generateDocumentNumbers("0000"));
            js.put("code", code);
            conn.commit();
            AjaxResult var5 = AjaxResult.success("查询单据编号成功", js);
            return var5;
        } catch (Exception var9) {
            JDBCUtils.dataRollback(conn);
            var9.printStackTrace();
            var4 = AjaxResult.error("查询单据编号失败", var9.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult insertLendWarehouse(InsertEnterWarehouseDao insertEnterWarehouseDao) {
        Connection conn = null;

        AjaxResult var4;
        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
//            CafSession curSession = CAFContext.current.getCurrentSession();
//            String userName = curSession.getUserName();
//            String userId = curSession.getUserId();
            String userName = "admin";
            String userId = "admin";
            Timestamp timestamp = new Timestamp((new Date()).getTime());
            UUID uuid = UUID.randomUUID();
            this.updateEnterWarehouseSql(insertEnterWarehouseDao, conn);
            this.insertCrkSql(insertEnterWarehouseDao, uuid, userName, timestamp, userId, conn);
            this.insertCrkmxSql(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            conn.commit();
            AjaxResult var8 = AjaxResult.success("新增工具工装入库成功");
            return var8;
        } catch (Exception var12) {
            JDBCUtils.dataRollback(conn);
            var12.printStackTrace();
            var4 = AjaxResult.error("新增工具工装入库失败", var12.toString());
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }

        return var4;
    }

    public AjaxResult redRushLendWarehouse(List<RedRushLendWarehousMxDao> redRushLendWarehousMxList) {
        Connection conn = null;

        try {
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if (ObjectUtil.isNotEmpty(redRushLendWarehousMxList)) {
//                CafSession curSession = CAFContext.current.getCurrentSession();
//                String userName = curSession.getUserName();
//                String userId = curSession.getUserId();
                String userName = "admin";
                String userId = "admin";
                Timestamp timestamp = new Timestamp((new Date()).getTime());
                Iterator var7 = redRushLendWarehousMxList.iterator();

                while(var7.hasNext()) {
                    RedRushLendWarehousMxDao enterWarehousMx = (RedRushLendWarehousMxDao)var7.next();
                    DGMOMWJTOOLINGBB instance = this.getBbData(enterWarehousMx.getWarehouse(), enterWarehousMx.getMOMFREIGHTSPACE(), enterWarehousMx.getMOMRESERVOIRAREA(), enterWarehousMx.getMOMMATERIALID(), conn);
                    if (!ObjectUtil.isNotEmpty(instance) || !ObjectUtil.isNotEmpty(instance.getMOMACTUALINVENTORY())) {
                        AjaxResult var10 = AjaxResult.warn("未查询到报表数据，红冲失败");
                        return var10;
                    }

                    this.redRushLendWarehouseSql(enterWarehousMx, userId, userName, timestamp, conn);
                    this.saveBbData(conn, instance.getID(), enterWarehousMx.getMOMNUMBER());
                }
            }

            conn.commit();
            AjaxResult var16 = AjaxResult.success("红冲工具工装入库明细成功");
            return var16;
        } catch (Exception var14) {
            JDBCUtils.dataRollback(conn);
            var14.printStackTrace();
            AjaxResult var4 = AjaxResult.error("红冲工具工装入库明细失败", var14.toString());
            return var4;
        } finally {
            JDBCUtils.closeResource(conn, (Statement)null, (ResultSet)null);
        }
    }

    private @NotNull List<SpaceInventory> getSpaceInventorieSql(QuerySpaceInventory querySpaceInventory, Connection conn) {
        String str = "SELECT  SUM(bb.MOMACTUALINVENTORY) AS ACTUALINVENTORY,  SUM(bb.MOMCURRENTINVENTORY) AS CURRENTINVENTORY,  wl.ID AS MATERIALID ,  wl.MOMMATERIALNAME AS MATERIALNAME,  wl.MOMMATERIALCODE AS MATERIALCODE,  wl.MOMMODELNUMBER AS MODELNUMBER,  wl.MOMSPECIFICATION AS SPECIFICATION,  wl.MOMUNIT AS UNIT,  wl.MOMMATERIALTYPE AS MATERIALTYPE,  ck.ID AS WAREHOUSE,  ck.MOMWAREHOUSENAME AS WAREHOUSENAME  FROM  DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON  bb.MOMWAREHOUSE = ck.id  LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON  wl.id = bb.MOMTOOLINALD  WHERE  bb.MOMDATASTATE = '0' ";
        StringBuilder sql = new StringBuilder(str);
        WJUtils.appendCondition(sql, "wl.MOMMATERIALNAME", querySpaceInventory.getMaterialname());
        WJUtils.appendCondition(sql, "wl.MOMMATERIALCODE", querySpaceInventory.getMaterialcode());
        WJUtils.appendCondition(sql, "wl.MOMSPECIFICATION", querySpaceInventory.getSpecification());
        WJUtils.appendCondition(sql, "wl.MOMMODELNUMBER", querySpaceInventory.getModelnumber());
        WJUtils.appendCondition(sql, "ck.MOMWAREHOUSENAME", querySpaceInventory.getWarehouse());
        String s = " GROUP BY  wl.ID,  wl.MOMMATERIALNAME,  wl.MOMMATERIALCODE,  wl.MOMMODELNUMBER,  wl.MOMSPECIFICATION,  wl.MOMUNIT,  wl.MOMMATERIALTYPE,  ck.ID,  ck.MOMWAREHOUSENAME";
        sql.append(s);
        log.info("库存查询:{}", sql);
        return JDBCUtils.getForLists(conn, SpaceInventory.class, sql.toString(), new Object[0]);
    }

    private @NotNull List<SpaceInventory> getInventoryEarlyWarningSql(QuerySpaceInventory querySpaceInventory, Connection conn) {
        String str = "SELECT  SUM(bb.MOMACTUALINVENTORY) AS ACTUALINVENTORY,  SUM(bb.MOMCURRENTINVENTORY) AS CURRENTINVENTORY,  wl.MOMINVENTORYFLOOR AS INVENTORYFLOOR,  wl.ID AS MATERIALID ,  wl.MOMMATERIALNAME AS MATERIALNAME,  wl.MOMMATERIALCODE AS MATERIALCODE,  wl.MOMMODELNUMBER AS MODELNUMBER,  wl.MOMSPECIFICATION AS SPECIFICATION,  wl.MOMUNIT AS UNIT,  wl.MOMMATERIALTYPE AS MATERIALTYPE,  ck.ID AS WAREHOUSE,  ck.MOMWAREHOUSENAME AS WAREHOUSENAME  FROM  DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON  bb.MOMWAREHOUSE = ck.id  LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON  wl.id = bb.MOMTOOLINALD  WHERE  bb.MOMDATASTATE = '0' ";
        StringBuilder sql = new StringBuilder(str);
        WJUtils.appendCondition(sql, "wl.MOMMATERIALNAME", querySpaceInventory.getMaterialname());
        WJUtils.appendCondition(sql, "wl.MOMMATERIALCODE", querySpaceInventory.getMaterialcode());
        WJUtils.appendCondition(sql, "wl.MOMSPECIFICATION", querySpaceInventory.getSpecification());
        WJUtils.appendCondition(sql, "wl.MOMMODELNUMBER", querySpaceInventory.getModelnumber());
        WJUtils.appendCondition(sql, "ck.MOMWAREHOUSENAME", querySpaceInventory.getWarehouse());
        String group = " GROUP BY  wl.ID,  wl.MOMINVENTORYFLOOR,  wl.MOMMATERIALNAME,  wl.MOMMATERIALCODE,  wl.MOMMODELNUMBER,  wl.MOMSPECIFICATION,  wl.MOMUNIT,  wl.MOMMATERIALTYPE,  ck.ID,  ck.MOMWAREHOUSENAME";
        sql.append(group);
        log.info("库存预警查询:{}", sql);
        return JDBCUtils.getForLists(conn, SpaceInventory.class, sql.toString(), new Object[0]);
    }

    private @NotNull List<SpaceInventory> getRepairInventorySql(Connection conn) {
        String repairInventory = "SELECT  bb.MOMWAREHOUSE AS WAREHOUSE,  bb.MOMTOOLINALD AS MATERIALID ,  bb.MOMACTUALINVENTORY AS ACTUALINVENTORY FROM  DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON  hw.id = bb.MOMFREIGHTSPACE  WHERE  bb.MOMDATASTATE = '0'  AND hw.MOMGOODSALLOCATION = '默认货位'";
        log.info("检修库存:{}", repairInventory);
        return JDBCUtils.getForLists(conn, SpaceInventory.class, repairInventory, new Object[0]);
    }

    private List<WarehouseInfo> queryCkFreightSql(QueryFreightSpace queryFreightSpace, Connection conn) {
        String queryCkhw = "SELECT   hw.ID AS HWID,   hw.MOMGOODSALLOCATION AS HWMC ,   hw.MOMRESERVOIRAREAMESSAGE AS KQID,   kq.MOMRESERVOIRAREANAME AS KQMC   FROM   DGMOMPTDGMOMGLLJJCKGLHWXX hw   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   hw.MOMWAREHOUSENAME = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   hw.MOMRESERVOIRAREAMESSAGE = kq.id   WHERE   ck.id = '" + queryFreightSpace.getCkId() + "' AND hw.MOMGOODSALLOCATION !='默认货位' GROUP BY   hw.ID ,   hw.MOMGOODSALLOCATION,   hw.MOMRESERVOIRAREAMESSAGE ,   kq.MOMRESERVOIRAREANAME";
        log.info("查询入库货位信息:{}", queryCkhw);
        return JDBCUtils.getForList(conn, WarehouseInfo.class, queryCkhw, new Object[0]);
    }

    private List<WarehouseInfo> queryTkjcFreightSql(QueryFreightSpace queryFreightSpace, Connection conn) {
        String queryCkhw = "SELECT   hw.ID AS HWID,   hw.MOMGOODSALLOCATION AS HWMC ,   hw.MOMRESERVOIRAREAMESSAGE AS KQID,   kq.MOMRESERVOIRAREANAME AS KQMC , bb.MOMACTUALINVENTORY ,bb.id as BBID  FROM  DGMOMPTDGMOMWJTOOLINGBB bb   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON bb.MOMFREIGHTSPACE = hw.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   hw.MOMWAREHOUSENAME = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   hw.MOMRESERVOIRAREAMESSAGE = kq.id   WHERE   ck.id = '" + queryFreightSpace.getCkId() + "' AND bb.MOMTOOLINALD = '" + queryFreightSpace.getWlId() + "' AND hw.MOMGOODSALLOCATION !='默认货位' GROUP BY   hw.ID ,   hw.MOMGOODSALLOCATION,   hw.MOMRESERVOIRAREAMESSAGE ,   kq.MOMRESERVOIRAREANAME, bb.MOMACTUALINVENTORY, bb.id ";
        log.info("查询入库货位信息:{}", queryCkhw);
        return JDBCUtils.getForLists(conn, WarehouseInfo.class, queryCkhw, new Object[0]);
    }

    private @NotNull List<QueryWarehouseSpace> queryQueryWarehouseSpaces(String warehouseId, Connection conn) {
        String query = " SELECT   ck.ID AS WAREHOUSE,  ck.MOMWAREHOUSENAME AS WAREHOUSENAME,  hw.id AS FREIGHTSPACE,  hw.MOMGOODSALLOCATION AS FREIGHTSPACENAME,  kq.id AS RESERVOIRAREA,  kq.MOMRESERVOIRAREANAME AS RESERVOIRAREANAME  FROM   DGMOMPTDGMOMGLLJJCKGLCKXX ck   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON   hw.MOMWAREHOUSENAME = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON  hw.MOMRESERVOIRAREAMESSAGE = kq.id  WHERE   ck.MOMDATASTATE = '0'   AND ck.ID='" + warehouseId + "' GROUP BY ck.ID ,  ck.MOMWAREHOUSENAME ,  hw.id,  hw.MOMGOODSALLOCATION ,  kq.id ,  kq.MOMRESERVOIRAREANAME ";
        log.info("查询仓库货位:{}", query);
        return JDBCUtils.getForLists(conn, QueryWarehouseSpace.class, query, new Object[0]);
    }

    private void setRepairInventory(List<SpaceInventory> spaceInventoryPageList, List<SpaceInventory> actualInventoryList) {
        if (ObjectUtil.isNotEmpty(spaceInventoryPageList)) {
            Iterator var3 = spaceInventoryPageList.iterator();

            while(true) {
                SpaceInventory spaceInventory;
                do {
                    if (!var3.hasNext()) {
                        return;
                    }

                    spaceInventory = (SpaceInventory)var3.next();
                } while(!ObjectUtil.isNotEmpty(spaceInventoryPageList));

                Iterator var5 = actualInventoryList.iterator();

                while(var5.hasNext()) {
                    SpaceInventory inventory = (SpaceInventory)var5.next();
                    if (StrUtil.equals(spaceInventory.getWAREHOUSE(), inventory.getWAREHOUSE()) && StrUtil.equals(spaceInventory.getWAREHOUSE(), inventory.getWAREHOUSE())) {
                        spaceInventory.setREPAIRINVENTORY(new BigDecimal("" + inventory.getACTUALINVENTORY()));
                    }
                }
            }
        }
    }

    private void insertYkrw(MoveWarehouse moveWarehouseParam, String userName, Timestamp timestamp, String userId, Connection conn) {
        String queryCode = " SELECT MOMTASKID FROM DGMOMPTDGMOMGLWJGJGZYKMX  WHERE MOMTASKID LIKE '%" + WJUtils.generateId() + "%'  ORDER BY MOMTASKID DESC ";
        List<MoveWarehouseParam> codeList = JDBCUtils.getForList(conn, MoveWarehouseParam.class, queryCode, new Object[0]);
        String taskId = "";
        if (ObjectUtil.isNotEmpty(codeList) && StrUtil.isNotEmpty(((MoveWarehouseParam)codeList.get(0)).getMOMTASKID())) {
            taskId = WJUtils.generateDocumentNumbers(((MoveWarehouseParam)codeList.get(0)).getMOMTASKID());
        } else {
            taskId = WJUtils.generateDocumentNumbers(WJUtils.increment(Integer.parseInt("0000")));
        }

        String insertYkmx = "INSERT INTO DGMOMPTDGMOMGLWJGJGZYKMX(ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMDATATIME,MOMGOODSALLOCATIONIN, MOMGOODSALLOCATIONOUT, MOMHANDLEDBY, MOMTOOLINGID, MOMRESERVOIRAREAIN, MOMRESERVOIRAREAOUT, MOMTASKID, MOMWAREHOUSEID, VERSION, MOMDATASTATE,MOVENUMBER) VALUES('" + UUID.randomUUID() + "', '" + userName + "', TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), '" + userName + "', TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), '" + moveWarehouseParam.getFREIGHTSPACEIN() + "',  '" + moveWarehouseParam.getFREIGHTSPACEOUT() + "',  '" + userId + "',  '" + moveWarehouseParam.getMATERIALID() + "',  '" + moveWarehouseParam.getRESERVOIRAREAIN() + "',  '" + moveWarehouseParam.getRESERVOIRAREAOUT() + "',  'YK" + taskId + "', '" + moveWarehouseParam.getWAREHOUSEID() + "',  TO_TIMESTAMP('" + timestamp + "','YYYY-MM-DD HH24:MI:SS.FF'), '0', '" + moveWarehouseParam.getMOVENUMBER() + "')";
        log.info("新增移库任务明细:{}", insertYkmx);
        WJUtils.handleExceptions(JDBCUtils.update(conn, insertYkmx, new Object[0]), "新增移库任务明细");
    }

    private void updateNumber(MoveWarehouse moveWarehouse, Connection conn) {
        String updateBbSql = "UPDATE DGMOMPTDGMOMWJTOOLINGBB  SET  MOMCURRENTINVENTORY = MOMCURRENTINVENTORY -" + moveWarehouse.getMOVENUMBER() + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY -" + moveWarehouse.getMOVENUMBER() + " WHERE id ='" + moveWarehouse.getREPORTID() + "'";
        log.info("修改报表数量:{}", updateBbSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, updateBbSql, new Object[0]), "修改报表数量");
    }

    private void updateBbData(MoveWarehouse moveWarehouse, Connection conn, String userName, Timestamp timestamp) {
        String queryBbSql = " SELECT ID   FROM  DGMOMPTDGMOMWJTOOLINGBB  WHERE MOMWAREHOUSE ='" + moveWarehouse.getWAREHOUSEID() + "' AND MOMRESERVOIRAREA='" + moveWarehouse.getRESERVOIRAREAIN() + "' AND MOMTOOLINALD='" + moveWarehouse.getMATERIALID() + "' AND MOMFREIGHTSPACE='" + moveWarehouse.getFREIGHTSPACEIN() + "'";
        log.info("移库-查询报表数据是否存在:{}", queryBbSql);
        QueryBbDao queryBbDao = (QueryBbDao)JDBCUtils.getInstance(conn, QueryBbDao.class, queryBbSql, new Object[0]);
        String updateSql;
        if (ObjectUtil.isNotEmpty(queryBbDao)) {
            updateSql = "UPDATE DGMOMPTDGMOMWJTOOLINGBB  SET  MOMCURRENTINVENTORY = MOMCURRENTINVENTORY +" + moveWarehouse.getMOVENUMBER() + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY +" + moveWarehouse.getMOVENUMBER() + ", MOMCREATEEDIT_LASTCHANGEDON = TO_TIMESTAMP('" + timestamp + "', 'YYYY-MM-DD HH24:MI:SS.FF'), MOMCREATEEDIT_LASTCHANGEDBY ='" + userName + "' WHERE id ='" + queryBbDao.getID() + "'";
            log.info("移库-修改报表数量:{}", updateSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateSql, new Object[0]), "移库-修改报表数量");
        } else {
            updateSql = "INSERT INTO DGMOMPTDGMOMWJTOOLINGBB (ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMCURRENTINVENTORY, MOMDATASTATE, MOMFREIGHTSPACE, MOMRESERVOIRAREA, MOMTOOLINALD, MOMWAREHOUSE, MOMACTUALINVENTORY, VERSION)  VALUES( '" + UUID.randomUUID() + "','" + userName + "', TIMESTAMP '" + timestamp + "','" + userName + "', TIMESTAMP '" + timestamp + "', " + moveWarehouse.getMOVENUMBER() + ", '0', '" + moveWarehouse.getFREIGHTSPACEIN() + "', '" + moveWarehouse.getRESERVOIRAREAIN() + "', '" + moveWarehouse.getMATERIALID() + "', '" + moveWarehouse.getWAREHOUSEID() + "', '" + moveWarehouse.getMOVENUMBER() + "', TIMESTAMP '" + timestamp + "')";
            log.info("新增工具工装报表:{}", updateSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateSql, new Object[0]), "新增工具工装报表");
        }

    }

    private List<WarehouseInfo> queryRkFreightSql(QueryFreightSpace queryFreightSpace, Connection conn) {
        String queryRkhw = "SELECT  hw.ID AS HWID,hw.MOMGOODSALLOCATION AS HWMC , hw.MOMRESERVOIRAREAMESSAGE  AS KQID,kq.MOMRESERVOIRAREANAME AS KQMC  FROM   DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw  ON  hw.id = bb.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq  ON  hw.MOMRESERVOIRAREAMESSAGE = kq.id  WHERE bb.MOMWAREHOUSE ='" + queryFreightSpace.getCkId() + "' AND hw.MOMGOODSALLOCATION !='默认货位' GROUP BY  hw.ID , hw.MOMGOODSALLOCATION,  hw.MOMRESERVOIRAREAMESSAGE , kq.MOMRESERVOIRAREANAME";
        List<WarehouseInfo> reservoirAreaList = JDBCUtils.getForList(conn, WarehouseInfo.class, queryRkhw, new Object[0]);
        log.info("查询出库货位信息:{}", queryRkhw);
        return reservoirAreaList;
    }

    private List<QueryWarehouseDao> queryCkWarehouse(Connection conn) {
        String query = " SELECT ck.ID ,ck.MOMWAREHOUSENAME  FROM   DGMOMPTDGMOMWJTOOLINGBB bb  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck  ON ck.ID  = bb.MOMWAREHOUSE    WHERE ck.ID IS NOT null  GROUP BY  ck.ID ,ck.MOMWAREHOUSENAME";
        log.info("查询出库仓库信息:{}", query);
        return JDBCUtils.getForLists(conn, QueryWarehouseDao.class, query, new Object[0]);
    }

    private List<QueryWarehouseDao> queryRkWarehouse(Connection conn) {
        String query = " SELECT    ck.ID ,    ck.MOMWAREHOUSENAME    FROM    DGMOMPTDGMOMGLLJJCKGLCKXX ck    LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON    hw.MOMWAREHOUSENAME = ck.id    WHERE    ck.MOMDATASTATE = '0'    GROUP BY ck.ID ,    ck.MOMWAREHOUSENAME";
        log.info("查询入库仓库SQL信息:{}", query);
        return JDBCUtils.getForList(conn, QueryWarehouseDao.class, query, new Object[0]);
    }

    private List<UserInfo> queryUserSql(String name, Connection conn) {
        String queryUserSql = "";
//        CafSession curSession = CAFContext.current.getCurrentSession();
//        String userId = curSession.getUserId();
        String userName = "admin";
        String userId = "admin";
        if (!StrUtil.equals(name, "1")) {
            queryUserSql = "SELECT u.ID as USERID,u.NAME_CHS as USERNAME, bzgl.id as BZGLID,bzgl.MOMTEAMNAME as TEAMNAME FROM GSPUSER u LEFT JOIN DGMOMPTABOUTUSERS au ON u.ID = au.MOMEMPLOYEEID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON au.PARENTID = bzgl.ID WHERE u.NAME_CHS LIKE '%" + name + "%' ";
        } else {
            queryUserSql = "SELECT u.ID as USERID,u.NAME_CHS as USERNAME, bzgl.id as BZGLID,bzgl.MOMTEAMNAME as TEAMNAME FROM GSPUSER u LEFT JOIN DGMOMPTABOUTUSERS au ON u.ID = au.MOMEMPLOYEEID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON au.PARENTID = bzgl.ID WHERE u.id ='" + userId + "'";
        }

        log.info("查询用户信息:{}", queryUserSql);
        return JDBCUtils.getForLists(conn, UserInfo.class, queryUserSql, new Object[0]);
    }

    private List<OutWarehouseDao> queryOutWarehouseSql(QueryOutWarehouseDao queryOutWarehouse, Connection conn) {
        String select = "SELECT crk.ID, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE as MOMWAREHOUSEID,ck.MOMWAREHOUSENAME,  users1.NAME_CHS as MOMAPPLICANT,crk.MOMENTERWAREHOUSETYPE,  users.NAME_CHS AS MOMOPERATINGPERSON, crk.MOMREMARK, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME,  crkmx.MOMRESERVOIRAREA,kq.MOMRESERVOIRAREANAME, to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON, to_char(crkmx.MOMREDPUNCHTIME,'YYYY-MM-DD HH24:MI:SS.FF') as MOMREDPUNCHTIME, crkmx.MOMNUMBER,scgl.id as SCGLID ,scgl.MOMJOBNUMBER, scgl.MOMPARTSDRAWINGNUMBER as MOMPARTDRAWINGNUMBER, bzgl.MOMTEAMNAME,bzgl.ID as MOMTEAM FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN GSPUSER users1  ON crk.MOMAPPLICANT = users1.ID LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON crk.MOMPRODUCTIONPLAN = scgl.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON crk.MOMENTERWAREHOUSE = ck.ID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON crk.MOMTEAM = bzgl.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   WHERE crk.MOMDATASTATE='0' AND crk.MOMENTERWAREHOUSETYPE ='1' AND crkmx.MOMFLAG is null ";
        StringBuilder str = new StringBuilder(select);
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryOutWarehouse.getOutWarehouse());
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryOutWarehouse.getMaterialName());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryOutWarehouse.getMaterialCode());
        WJUtils.appendCondition(str, "crk.MOMDOCUMENTCODE", queryOutWarehouse.getDocumentCode());
        WJUtils.appendCondition(str, "scgl.MOMJOBNUMBER", queryOutWarehouse.getJobNumber());
        WJUtils.appendCondition(str, "scgl.MOMPARTSDRAWINGNUMBER", queryOutWarehouse.getPartDrawingNumber());
        WJUtils.appendCondition(str, "users1.NAME_CHS", queryOutWarehouse.getApplicant());
        WJUtils.appendCondition(str, "bzgl.MOMTEAMNAME", queryOutWarehouse.getTeam());
        WJUtils.appendConditions(str, "crk.MOMDOCUMENTSTATUS", queryOutWarehouse.getDocumentStatus());
        if (StrUtil.isNotEmpty(queryOutWarehouse.getDocumentOnTime()) && StrUtil.isNotEmpty(queryOutWarehouse.getDocumentOffTime())) {
            str.append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryOutWarehouse.getDocumentOnTime()).append("'").append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryOutWarehouse.getDocumentOffTime()).append("'");
        }

        log.info("查询工具工装出库:{}", str);
        return JDBCUtils.getForLists(conn, OutWarehouseDao.class, str.toString(), new Object[0]);
    }

    private List<OutWarehouseDao> queryReportOverflowIntoStorageSql(QueryLendWarehouseDao queryOutWarehouse, Connection conn) {
        String select = "SELECT crk.ID, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE as MOMWAREHOUSEID,ck.MOMWAREHOUSENAME,  crk.MOMENTERWAREHOUSETYPE,  users.NAME_CHS AS MOMOPERATINGPERSON, crk.MOMREMARK, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME,  crkmx.MOMRESERVOIRAREA,kq.MOMRESERVOIRAREANAME, to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON, to_char(crkmx.MOMREDPUNCHTIME,'YYYY-MM-DD HH24:MI:SS.FF') as MOMREDPUNCHTIME, crkmx.MOMNUMBER,scgl.id as SCGLID ,scgl.MOMJOBNUMBER, scgl.MOMPARTSDRAWINGNUMBER as MOMPARTDRAWINGNUMBER, bzgl.MOMTEAMNAME,bzgl.ID as MOMTEAM FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON crk.MOMPRODUCTIONPLAN = scgl.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON crk.MOMENTERWAREHOUSE = ck.ID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON crk.MOMTEAM = bzgl.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   WHERE crk.MOMDATASTATE='0' AND crk.MOMENTERWAREHOUSETYPE ='" + queryOutWarehouse.getWarehouseType() + "' AND crkmx.MOMFLAG is null ";
        StringBuilder str = new StringBuilder(select);
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryOutWarehouse.getWarehouse());
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryOutWarehouse.getMaterialName());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryOutWarehouse.getMaterialCode());
        WJUtils.appendCondition(str, "wl.MOMSPECIFICATION", queryOutWarehouse.getSpecification());
        WJUtils.appendCondition(str, "crk.MOMDOCUMENTCODE", queryOutWarehouse.getDocumentCode());
        WJUtils.appendCondition(str, "users.NAME_CHS", queryOutWarehouse.getOperatingPerson());
        WJUtils.appendCondition(str, "bzgl.MOMTEAMNAME", queryOutWarehouse.getTeam());
        WJUtils.appendConditions(str, "crk.MOMDOCUMENTSTATUS", queryOutWarehouse.getDocumentStatus());
        if (StrUtil.isNotEmpty(queryOutWarehouse.getDocumentOnTime()) && StrUtil.isNotEmpty(queryOutWarehouse.getDocumentOffTime())) {
            str.append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryOutWarehouse.getDocumentOnTime()).append("'").append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryOutWarehouse.getDocumentOffTime()).append("'");
        }

        log.info("查询工具工装报损出库:{}", str);
        return JDBCUtils.getForLists(conn, OutWarehouseDao.class, str.toString(), new Object[0]);
    }

    private void redRushEnterWarehouseSql(RedRushEnterWarehousMxDao enterWarehousMx, String userId, String userName, Timestamp timestamp, Connection conn) {
        String insertCrkmx = "INSERT INTO DGMOMPTDGMOMWJGJGZCRKMX  (ID, MOMAPPLICANT,  MOMCREATEEDIT,  MOMDATASTATE, MOMFREIGHTSPACE,  MOMNUMBER,MOMRESERVOIRAREA, MOMTOOLINALD, PARENT, VERSION, MOMTIME,MOMREDPUNCHPERSON, MOMREDPUNCHTIME,MOMREDRUSH, MOMMAINTENANCETIME,MOMREMARK,MOMFLAG)  VALUES( '" + UUID.randomUUID() + "', '" + userId + "', '" + userName + "', '0', '" + enterWarehousMx.getMOMFREIGHTSPACE() + "', '-" + enterWarehousMx.getMOMNUMBER() + "', '" + enterWarehousMx.getMOMRESERVOIRAREA() + "', '" + enterWarehousMx.getMOMMATERIALID() + "', '" + enterWarehousMx.getCrkId() + "', TIMESTAMP '" + timestamp + "', TIMESTAMP '" + timestamp + "', '" + userName + "', TIMESTAMP '" + timestamp + "', '1',";
        StringBuilder str = new StringBuilder(insertCrkmx);
        WJUtils.appendConditions(str, enterWarehousMx.getMOMMAINTENANCETIME());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMREMARK());
        str.append(" '").append(enterWarehousMx.getCrkmxId()).append("')");
        log.info("新增工具工装出入库明细:{}", str);
        WJUtils.handleExceptions(JDBCUtils.update(conn, str.toString(), new Object[0]), "新增工具工装出入库明细");
        String update = "UPDATE DGMOMPTDGMOMWJGJGZCRKMX  SET MOMREDPUNCHTIME=TIMESTAMP '" + timestamp + "', MOMREDRUSH ='1',  MOMREDPUNCHPERSON ='" + userName + "' WHERE ID='" + enterWarehousMx.getCrkmxId() + "'";
        log.info("修改工具工装出入库明细红冲状态:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "修改工具工装出入库明细红冲状态");
    }

    private void redRushReturnWarehouseSql(RedRushEnterWarehousMxDao enterWarehousMx, String userId, String userName, Timestamp timestamp, Connection conn) {
        String insertCrkmx = "INSERT INTO DGMOMPTDGMOMWJGJGZCRKMX  (ID, MOMAPPLICANT,  MOMCREATEEDIT,  MOMDATASTATE,MOMRETUTNQUANTITY, MOMFREIGHTSPACE,  MOMNUMBER,MOMRESERVOIRAREA, MOMTOOLINALD, PARENT, VERSION, MOMTIME,MOMREDPUNCHPERSON, MOMREDPUNCHTIME,MOMREDRUSH, MOMMAINTENANCETIME,MOMREMARK,MOMFLAG)  VALUES( '" + UUID.randomUUID() + "', '" + userId + "', '" + userName + "', '0', '" + enterWarehousMx.getMOMRETUTNQUANTITY() + "', '" + enterWarehousMx.getMOMFREIGHTSPACE() + "', '-" + enterWarehousMx.getMOMNUMBER() + "', '" + enterWarehousMx.getMOMRESERVOIRAREA() + "', '" + enterWarehousMx.getMOMMATERIALID() + "', '" + enterWarehousMx.getCrkId() + "', TIMESTAMP '" + timestamp + "', TIMESTAMP '" + timestamp + "', '" + userName + "', TIMESTAMP '" + timestamp + "', '1',";
        StringBuilder str = new StringBuilder(insertCrkmx);
        WJUtils.appendConditions(str, enterWarehousMx.getMOMMAINTENANCETIME());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMREMARK());
        str.append(" '").append(enterWarehousMx.getCrkmxId()).append("')");
        log.info("新增工具工装出入库明细:{}", str);
        WJUtils.handleExceptions(JDBCUtils.update(conn, str.toString(), new Object[0]), "新增工具工装出入库明细");
        String update = "UPDATE DGMOMPTDGMOMWJGJGZCRKMX  SET MOMREDPUNCHTIME=TIMESTAMP '" + timestamp + "', MOMREDRUSH ='1',  MOMREDPUNCHPERSON ='" + userName + "' WHERE ID='" + enterWarehousMx.getCrkmxId() + "'";
        log.info("修改工具工装出入库明细红冲状态:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "修改工具工装出入库明细红冲状态");
    }

    private void redRushLendWarehouseSql(RedRushLendWarehousMxDao enterWarehousMx, String userId, String userName, Timestamp timestamp, Connection conn) {
        String insertCrkmx = "INSERT INTO DGMOMPTDGMOMWJGJGZCRKMX  (ID, MOMAPPLICANT,  MOMCREATEEDIT,  MOMDATASTATE, MOMFREIGHTSPACE,  MOMNUMBER,MOMRESERVOIRAREA, MOMTOOLINALD, PARENT, VERSION, MOMTIME,MOMREDPUNCHPERSON, MOMREDPUNCHTIME, MOMREDRUSH,MOMRETURNTIME, MOMFLAG)  VALUES( '" + UUID.randomUUID() + "', '" + userId + "', '" + userName + "', '0', '" + enterWarehousMx.getMOMFREIGHTSPACE() + "', '-" + enterWarehousMx.getMOMNUMBER() + "', '" + enterWarehousMx.getMOMRESERVOIRAREA() + "', '" + enterWarehousMx.getMOMMATERIALID() + "', '" + enterWarehousMx.getCrkid() + "', TIMESTAMP '" + timestamp + "', TIMESTAMP '" + timestamp + "', '" + userName + "', TIMESTAMP '" + timestamp + "', '1', TIMESTAMP '" + enterWarehousMx.getMOMRETURNTIME() + "',";
        StringBuilder str = new StringBuilder(insertCrkmx);
        str.append(" '").append(enterWarehousMx.getCrkmxid()).append("')");
        log.info("新增工具工装出入库明细:{}", str);
        WJUtils.handleExceptions(JDBCUtils.update(conn, str.toString(), new Object[0]), "新增工具工装出入库明细");
        String update = "UPDATE DGMOMPTDGMOMWJGJGZCRKMX  SET MOMREDPUNCHTIME=TIMESTAMP '" + timestamp + "', MOMREDRUSH ='1',  MOMREDPUNCHPERSON ='" + userName + "' WHERE ID='" + enterWarehousMx.getCrkmxid() + "'";
        log.info("修改工具工装出入库明细红冲状态:{}", update);
        WJUtils.handleExceptions(JDBCUtils.update(conn, update, new Object[0]), "修改工具工装出入库明细红冲状态");
    }

    private DGMOMWJTOOLINGBB getBbData(String warehouse, String FREIGHTSPACE, String RESERVOIRAREA, String MATERIALID, Connection conn) {
        String query = "select ID,MOMACTUALINVENTORY,MOMCURRENTINVENTORY from DGMOMPTDGMOMWJTOOLINGBB where MOMWAREHOUSE ='" + warehouse + "' AND MOMFREIGHTSPACE ='" + FREIGHTSPACE + "' AND MOMRESERVOIRAREA ='" + RESERVOIRAREA + "' AND MOMTOOLINALD ='" + MATERIALID + "'";
        log.info("查询工具工装报表数据:{}", query);
        return (DGMOMWJTOOLINGBB)JDBCUtils.getInstance(conn, DGMOMWJTOOLINGBB.class, query, new Object[0]);
    }

    private List<DGMOMPTDGMOMWJTOOLING> queryToolingSql(QueryTooling queryTooling, Connection conn) {
        String query = "SELECT ID, MOMINVENTORYCEILING, MOMINVENTORYFLOOR, MOMMAINTENANCEDAYS, MOMMATERIALCODE, MOMMATERIALNAME, MOMMATERIALTYPE, MOMMODELNUMBER, MOMPASSBALLINSPECTIONDAYS, MOMREMARK, MOMSPECIFICATION, MOMTYPE, MOMUNIT  FROM DGMOMPTDGMOMWJTOOLING WHERE 1=1";
        StringBuilder str = new StringBuilder(query);
        if (ObjectUtil.isNotEmpty(queryTooling)) {
            WJUtils.appendCondition(str, "MOMMATERIALCODE", queryTooling.getMaterialCode());
            WJUtils.appendCondition(str, "MOMMATERIALNAME", queryTooling.getMaterialName());
            WJUtils.appendCondition(str, "MOMSPECIFICATION", queryTooling.getSpecification());
            WJUtils.appendCondition(str, "MOMMATERIALTYPE", queryTooling.getMOMMATERIALTYPE());
            WJUtils.appendCondition(str, "MOMMODELNUMBER", queryTooling.getMOMMODELNUMBER());
            WJUtils.appendCondition(str, "MOMTYPE", queryTooling.getMOMTYPE());
        }

        log.info("查询工具工装:{}", str);
        return JDBCUtils.getForLists(conn, DGMOMPTDGMOMWJTOOLING.class, str.toString(), new Object[0]);
    }

    private List<DGMOMPTDGMOMWJTOOLING> queryToolingSql(Connection conn) {
        String query = "SELECT DISTINCT wl.ID, MOMINVENTORYCEILING, MOMINVENTORYFLOOR, MOMMAINTENANCEDAYS, MOMMATERIALCODE, MOMMATERIALNAME, MOMMATERIALTYPE, MOMMODELNUMBER, MOMPASSBALLINSPECTIONDAYS, MOMREMARK, MOMSPECIFICATION, MOMTYPE, MOMUNIT  FROM DGMOMPTDGMOMWJTOOLING wl INNER JOIN DGMOMPTDGMOMWJTOOLINGBB bb  ON wl.id =bb.MOMTOOLINALD WHERE 1=1";
        log.info("查询工具工装:{}", query);
        return JDBCUtils.getForLists(conn, DGMOMPTDGMOMWJTOOLING.class, query, new Object[0]);
    }

    private List<DGMOMPTDGMOMWJTOOLING> queryToolingSql(Connection conn, QueryTkMaterialDao queryTkMaterialDao) {
        String query = "SELECT DISTINCT wl.ID, MOMINVENTORYCEILING, MOMINVENTORYFLOOR, MOMMAINTENANCEDAYS, MOMMATERIALCODE, MOMMATERIALNAME, MOMMATERIALTYPE, MOMMODELNUMBER, MOMPASSBALLINSPECTIONDAYS, MOMSPECIFICATION, MOMTYPE, MOMUNIT  FROM DGMOMPTDGMOMWJTOOLING wl INNER JOIN DGMOMPTDGMOMWJTOOLINGBB bb  ON wl.id =bb.MOMTOOLINALD WHERE 1=1 AND MOMWAREHOUSE ='" + queryTkMaterialDao.getMOMWAREHOUSE() + "'";
        log.info("查询退库物料SQL:{}", query);
        return JDBCUtils.getForLists(conn, DGMOMPTDGMOMWJTOOLING.class, query, new Object[0]);
    }

    private void insertToolingSql(DGMOMPTDGMOMWJTOOLING tooling, Connection conn) {
        String id = UUID.randomUUID().toString();
        if (StrUtil.isNotEmpty(tooling.getID())) {
            String delete = "DELETE FROM DGMOMPTDGMOMWJTOOLING  WHERE ID ='" + tooling.getID() + "'";
            log.info("修改工具工装:{}", delete);
            WJUtils.handleExceptions(JDBCUtils.update(conn, delete, new Object[0]), "修改工具工装");
            id = tooling.getID();
        }

        Timestamp timestamp = new Timestamp((new Date()).getTime());
        String insert = "INSERT INTO DGMOMPTDGMOMWJTOOLING (ID, MOMINVENTORYCEILING, MOMINVENTORYFLOOR, MOMMAINTENANCEDAYS, MOMMATERIALCODE, MOMMATERIALNAME, MOMMATERIALTYPE, MOMMODELNUMBER, MOMPASSBALLINSPECTIONDAYS, MOMREMARK, MOMSPECIFICATION, MOMTYPE, MOMUNIT, VERSION) VALUES( '" + id + "',";
        StringBuilder str = new StringBuilder(insert);
        WJUtils.appendConditions(str, tooling.getMOMINVENTORYCEILING().toString());
        WJUtils.appendConditions(str, tooling.getMOMINVENTORYFLOOR().toString());
        WJUtils.appendConditions(str, tooling.getMOMMAINTENANCEDAYS().toString());
        WJUtils.appendConditions(str, tooling.getMOMMATERIALCODE());
        WJUtils.appendConditions(str, tooling.getMOMMATERIALNAME());
        WJUtils.appendConditions(str, tooling.getMOMMATERIALTYPE());
        WJUtils.appendConditions(str, tooling.getMOMMODELNUMBER());
        WJUtils.appendConditions(str, tooling.getMOMPASSBALLINSPECTIONDAYS().toString());
        WJUtils.appendConditions(str, tooling.getMOMREMARK());
        WJUtils.appendConditions(str, tooling.getMOMSPECIFICATION());
        WJUtils.appendConditions(str, tooling.getMOMTYPE());
        WJUtils.appendConditions(str, tooling.getMOMUNIT());
        str.append("TO_TIMESTAMP('").append(timestamp).append("','YYYY-MM-DD HH24:MI:SS.FF')").append(")");
        log.info("保存工具工装:{}", str);
        WJUtils.handleExceptions(JDBCUtils.update(conn, str.toString(), new Object[0]), "保存工具工装");
    }

    private void updateEnterWarehouseSql(InsertEnterWarehouseDao insertEnterWarehouseDao, Connection conn) {
        if (StrUtil.isNotEmpty(insertEnterWarehouseDao.getID())) {
            String updateCrkSql = " DELETE FROM DGMOMPTDGMOMWJGJGZCRK  WHERE ID='" + insertEnterWarehouseDao.getID() + "'";
            log.info("修改工具工装出入库数据:{}", updateCrkSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateCrkSql, new Object[0]), "修改工具工装出入库数据状态");
            String updateCrkmxSql = " DELETE FROM DGMOMPTDGMOMWJGJGZCRKMX  WHERE PARENT ='" + insertEnterWarehouseDao.getID() + "'";
            log.info("修改工具工装出入库明细数据:{}", updateCrkmxSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateCrkmxSql, new Object[0]), "修改工具工装出入库明细数据状态");
        }

    }

    private void updateOutWarehouseSql(InsertEnterWarehouseDao insertEnterWarehouseDao, Connection conn) {
        if (StrUtil.isNotEmpty(insertEnterWarehouseDao.getID())) {
            String updateCrkSql = " DELETE FROM DGMOMPTDGMOMWJGJGZCRK  WHERE ID='" + insertEnterWarehouseDao.getID() + "'";
            log.info("修改工具工装出库数据:{}", updateCrkSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateCrkSql, new Object[0]), "修改工具工装出库数据状态");
            String updateCrkmxSql = " DELETE FROM DGMOMPTDGMOMWJGJGZCRKMX  WHERE PARENT ='" + insertEnterWarehouseDao.getID() + "'";
            log.info("修改工具工装出库明细数据:{}", updateCrkmxSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, updateCrkmxSql, new Object[0]), "修改工具工装出库明细数据状态");
        }

    }

    private void deleteEnterWarehouseSql(DeleteEnterWarehouseDao deleteEnterWarehouseDao, Connection conn) {
        String id;
        if (StrUtil.isNotEmpty(deleteEnterWarehouseDao.getCrkId())) {
            String deleteCrkSql = " UPDATE DGMOMPTDGMOMWJGJGZCRK  SET MOMDATASTATE = '1' WHERE ID='" + deleteEnterWarehouseDao.getCrkId() + "'";
            log.info("删除工具工装出入库:{}", deleteCrkSql);
            WJUtils.handleExceptions(JDBCUtils.update(conn, deleteCrkSql, new Object[0]), "删除工具工装出入库");
            id = " UPDATE DGMOMPTDGMOMWJGJGZCRKMX  SET MOMDATASTATE = '1' WHERE PARENT='" + deleteEnterWarehouseDao.getCrkId() + "'";
            WJUtils.handleExceptions(JDBCUtils.update(conn, id, new Object[0]), "删除工具工装出入库明细");
            log.info("删除工具工装出入库明细:{}", id);
        } else {
            Iterator var6 = deleteEnterWarehouseDao.getIdList().iterator();

            while(var6.hasNext()) {
                id = (String)var6.next();
                String deleteCrkmxSql = " UPDATE DGMOMPTDGMOMWJGJGZCRKMX  SET MOMDATASTATE = '1' WHERE ID='" + id + "'";
                log.info("删除工具工装出入库明细:{}", deleteCrkmxSql);
                WJUtils.handleExceptions(JDBCUtils.update(conn, deleteCrkmxSql, new Object[0]), "删除工具工装出入库明细");
            }
        }

    }

    private EnterWarehouseDao getCode(Connection conn) {
        String getCode = "SELECT MOMDOCUMENTCODE FROM (     SELECT MOMDOCUMENTCODE, RANK() OVER (ORDER BY MOMDOCUMENTCODE DESC) AS rn     FROM DGMOMPTDGMOMWJGJGZCRK    WHERE MOMDOCUMENTCODE LIKE '%" + WJUtils.generateId() + "%'     AND  MOMDATASTATE = '0') WHERE rn = 1";
        log.info("getCode:{}", getCode);
        return (EnterWarehouseDao)JDBCUtils.getInstance(conn, EnterWarehouseDao.class, getCode, new Object[0]);
    }

    private void insertCrkSql(InsertEnterWarehouseDao insertEnterWarehouseDao, UUID uuid, String userName, Timestamp timestamp, String userId, Connection conn) {
        String insertCrk = "INSERT INTO DGMOMPTDGMOMWJGJGZCRK (ID, MOMCREATEEDIT, MOMDATASTATE, MOMDOCUMENTCODE, MOMDOCUMENTSTATUS, MOMDOCUMENTTIME, MOMENTERWAREHOUSE, MOMENTERWAREHOUSETYPE, MOMAPPLICANT,MOMOPERATINGPERSON,  MOMPRODUCTIONPLAN,MOMTEAM,MOMREMARK,VERSION) VALUES( '" + uuid + "', '" + userName + "', '0', '" + insertEnterWarehouseDao.getMOMDOCUMENTCODE() + "', '" + insertEnterWarehouseDao.getMOMDOCUMENTSTATUS() + "', TIMESTAMP '" + timestamp + "', '" + insertEnterWarehouseDao.getMOMENTERWAREHOUSE() + "', '" + insertEnterWarehouseDao.getMOMENTERWAREHOUSETYPE() + "', '" + insertEnterWarehouseDao.getApplicant() + "', '" + userId + "', '" + insertEnterWarehouseDao.getScjhId() + "',";
        StringBuilder ckrSql = new StringBuilder(insertCrk);
        WJUtils.appendConditions(ckrSql, insertEnterWarehouseDao.getTeam());
        WJUtils.appendConditions(ckrSql, insertEnterWarehouseDao.getMOMDOCUMENREMARK());
        ckrSql.append(" TIMESTAMP '").append(timestamp).append("')");
        log.info("新增工具工装出入库:{}", ckrSql);
        WJUtils.handleExceptions(JDBCUtils.update(conn, ckrSql.toString(), new Object[0]), "新增工具工装出入库");
    }

    private void insertCrkmxSql(InsertEnterWarehouseDao insertEnterWarehouseDao, String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn) {
        if (ObjectUtil.isNotEmpty(insertEnterWarehouseDao.getInsertEnterWarehousMxList())) {
            String status = insertEnterWarehouseDao.getMOMENTERWAREHOUSETYPE();
            if (StrUtil.isNotEmpty(status) && "0".equals(status)) {
                this.insertRkmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            } else if (StrUtil.isNotEmpty(status) && "1".equals(status)) {
                this.insertCkmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            } else if (StrUtil.isNotEmpty(status) && "2".equals(status)) {
                this.insertTkmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            } else if (StrUtil.isNotEmpty(status) && "3".equals(status)) {
                this.insertJcmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            } else if (StrUtil.isNotEmpty(status) && "4".equals(status)) {
                this.insertHhmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            } else if (StrUtil.isNotEmpty(status) && "5".equals(status)) {
                this.insertCkmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            } else if (StrUtil.isNotEmpty(status) && "6".equals(status)) {
                this.insertRkmx(insertEnterWarehouseDao, userId, userName, uuid, timestamp, conn);
            }
        }

    }

    private void insertHhmx(InsertEnterWarehouseDao insertEnterWarehouseDao, String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn) {
        Iterator var7 = insertEnterWarehouseDao.getInsertEnterWarehousMxList().iterator();

        while(var7.hasNext()) {
            InsertEnterWarehousMxDao enterWarehousMx = (InsertEnterWarehousMxDao)var7.next();
            this.insertHhCrkmxData(userId, userName, uuid, timestamp, conn, enterWarehousMx);
            DGMOMWJTOOLINGBB toolingBb = this.getToolingBb(insertEnterWarehouseDao, conn, enterWarehousMx);
            if (!"1".equals(insertEnterWarehouseDao.getMOMDOCUMENTSTATUS())) {
                String updateBb = "update DGMOMPTDGMOMWJTOOLINGBB set MOMCURRENTINVENTORY =  MOMCURRENTINVENTORY +" + enterWarehousMx.getMOMRETUTNQUANTITY() + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY +" + enterWarehousMx.getMOMRETUTNQUANTITY() + " where id ='" + toolingBb.getID() + "'";
                log.info("修改工具工装报表退库库存:{}", updateBb);
                WJUtils.handleExceptions(JDBCUtils.update(conn, updateBb, new Object[0]), "修改工具工装报表退库库存");
            }
        }

    }

    private void insertJcmx(InsertEnterWarehouseDao insertEnterWarehouseDao, String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn) {
        Iterator var7 = insertEnterWarehouseDao.getInsertEnterWarehousMxList().iterator();

        while(var7.hasNext()) {
            InsertEnterWarehousMxDao enterWarehousMx = (InsertEnterWarehousMxDao)var7.next();
            this.insertCrkmxData(userId, userName, uuid, timestamp, conn, enterWarehousMx);
            DGMOMWJTOOLINGBB toolingBb = this.getToolingBb(insertEnterWarehouseDao, conn, enterWarehousMx);
            if (!"1".equals(insertEnterWarehouseDao.getMOMDOCUMENTSTATUS())) {
                this.saveBbData(conn, enterWarehousMx.getMOMNUMBER(), toolingBb.getID());
            }
        }

    }

    private void insertTkmx(InsertEnterWarehouseDao insertEnterWarehouseDao, String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn) {
        Iterator var7 = insertEnterWarehouseDao.getInsertEnterWarehousMxList().iterator();

        while(var7.hasNext()) {
            InsertEnterWarehousMxDao enterWarehousMx = (InsertEnterWarehousMxDao)var7.next();
            this.insertCrkmxData(userId, userName, uuid, timestamp, conn, enterWarehousMx);
            DGMOMWJTOOLINGBB toolingBb = this.getToolingBb(insertEnterWarehouseDao, conn, enterWarehousMx);
            if (!"1".equals(insertEnterWarehouseDao.getMOMDOCUMENTSTATUS())) {
                this.saveTkBbData(insertEnterWarehouseDao, userName, timestamp, conn, enterWarehousMx, toolingBb);
            }
        }

    }

    private void insertCkmx(InsertEnterWarehouseDao insertEnterWarehouseDao, String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn) {
        Iterator var7 = insertEnterWarehouseDao.getInsertEnterWarehousMxList().iterator();

        while(var7.hasNext()) {
            InsertEnterWarehousMxDao enterWarehousMx = (InsertEnterWarehousMxDao)var7.next();
            this.insertCrkmxData(userId, userName, uuid, timestamp, conn, enterWarehousMx);
            DGMOMWJTOOLINGBB toolingBb = this.getToolingBb(insertEnterWarehouseDao, conn, enterWarehousMx);
            if (!"1".equals(insertEnterWarehouseDao.getMOMDOCUMENTSTATUS())) {
                this.saveBbData(conn, enterWarehousMx.getMOMNUMBER(), toolingBb.getID());
            }
        }

    }

    private void insertRkmx(InsertEnterWarehouseDao insertEnterWarehouseDao, String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn) {
        Iterator var7 = insertEnterWarehouseDao.getInsertEnterWarehousMxList().iterator();

        while(var7.hasNext()) {
            InsertEnterWarehousMxDao enterWarehousMx = (InsertEnterWarehousMxDao)var7.next();
            this.insertCrkmxData(userId, userName, uuid, timestamp, conn, enterWarehousMx);
            DGMOMWJTOOLINGBB toolingBb = this.getToolingBb(insertEnterWarehouseDao, conn, enterWarehousMx);
            if (!"1".equals(insertEnterWarehouseDao.getMOMDOCUMENTSTATUS())) {
                this.saveBbData(insertEnterWarehouseDao, userName, timestamp, conn, enterWarehousMx, toolingBb);
            }
        }

    }

    private void insertCrkmxData(String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn, InsertEnterWarehousMxDao enterWarehousMx) {
        enterWarehousMx.setMOMRETUTNQUANTITY(ObjectUtil.isEmpty(enterWarehousMx.getMOMRETUTNQUANTITY()) ? new BigDecimal("0") : enterWarehousMx.getMOMRETUTNQUANTITY());
        String lendReturn = ObjectUtil.isEmpty(enterWarehousMx.getMOMLENDRETURNNUMBER()) ? "" : enterWarehousMx.getMOMLENDRETURNNUMBER() + "";
        String lendNoReturn = ObjectUtil.isEmpty(enterWarehousMx.getMOMLENDNORETURNNUMBER()) ? "" : enterWarehousMx.getMOMLENDNORETURNNUMBER() + "";
        String returnTime = ObjectUtil.isEmpty(enterWarehousMx.getMOMRETURNTIME()) ? "" : enterWarehousMx.getMOMRETURNTIME();
        String insertCrkmx = "INSERT INTO DGMOMPTDGMOMWJGJGZCRKMX  ( ID, MOMAPPLICANT,MOMCREATEEDIT,  MOMDATASTATE, MOMFREIGHTSPACE,  MOMNUMBER,MOMREDRUSH, MOMRESERVOIRAREA, MOMTOOLINALD, PARENT, VERSION,MOMREMARK,MOMMAINTENANCETIME,MOMRETUTNQUANTITY,MOMLENDRETURNNUMBER, MOMLENDNORETURNNUMBER,MOMRETURNTIME,MOMTIME)  VALUES( '" + UUID.randomUUID() + "', '" + userId + "', '" + userName + "', '0', '" + enterWarehousMx.getMOMFREIGHTSPACE() + "', '" + enterWarehousMx.getMOMNUMBER() + "', '0', '" + enterWarehousMx.getMOMRESERVOIRAREA() + "', '" + enterWarehousMx.getMOMMATERIALID() + "', '" + uuid + "', TIMESTAMP '" + timestamp + "',";
        StringBuilder str = new StringBuilder(insertCrkmx);
        WJUtils.appendConditions(str, enterWarehousMx.getMOMREMARK());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMMAINTENANCETIME());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMRETUTNQUANTITY().toString());
        WJUtils.appendConditions(str, lendReturn);
        WJUtils.appendConditions(str, lendNoReturn);
        if (ObjectUtil.isEmpty(enterWarehousMx.getMOMRETURNTIME())) {
            str.append("'',");
        } else {
            str.append(" TIMESTAMP ");
            WJUtils.appendConditions(str, returnTime);
        }

        str.append(" TIMESTAMP '").append(timestamp).append("')");
        log.info("新增工具工装出入库明细:{}", str);
        WJUtils.handleExceptions(JDBCUtils.update(conn, str.toString(), new Object[0]), "新增工具工装出入库明细");
    }

    private void insertHhCrkmxData(String userId, String userName, UUID uuid, Timestamp timestamp, Connection conn, InsertEnterWarehousMxDao enterWarehousMx) {
        String lendReturn = ObjectUtil.isEmpty(enterWarehousMx.getMOMLENDRETURNNUMBER()) ? "" : enterWarehousMx.getMOMLENDRETURNNUMBER() + "";
        String lendNoReturn = ObjectUtil.isEmpty(enterWarehousMx.getMOMLENDNORETURNNUMBER()) ? "" : enterWarehousMx.getMOMLENDNORETURNNUMBER() + "";
        String returnTime = ObjectUtil.isEmpty(enterWarehousMx.getMOMRETURNTIME()) ? "" : enterWarehousMx.getMOMRETURNTIME();
        String insertCrkmx = "INSERT INTO DGMOMPTDGMOMWJGJGZCRKMX  (ID, MOMAPPLICANT,  MOMCREATEEDIT,  MOMDATASTATE, MOMFREIGHTSPACE,  MOMNUMBER,MOMREDRUSH,MOMREMARK, MOMRESERVOIRAREA, MOMTOOLINALD, PARENT, VERSION,MOMRELEVANCYDOCUMENT,MOMMAINTENANCETIME, MOMRETUTNQUANTITY,MOMLENDRETURNNUMBER, MOMLENDNORETURNNUMBER,MOMRETURNTIME,MOMTIME)  VALUES( '" + UUID.randomUUID() + "', '" + userId + "', '" + userName + "', '0', '" + enterWarehousMx.getMOMFREIGHTSPACE() + "', '" + enterWarehousMx.getMOMNUMBER() + "', '0', '" + enterWarehousMx.getMOMREMARK() + "', '" + enterWarehousMx.getMOMRESERVOIRAREA() + "', '" + enterWarehousMx.getMOMMATERIALID() + "', '" + uuid + "', TIMESTAMP '" + timestamp + "',";
        StringBuilder str = new StringBuilder(insertCrkmx);
        enterWarehousMx.setMOMRETUTNQUANTITY(ObjectUtil.isEmpty(enterWarehousMx.getMOMRETUTNQUANTITY()) ? new BigDecimal("0") : enterWarehousMx.getMOMRETUTNQUANTITY());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMRELEVANCYDOCUMENT());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMMAINTENANCETIME());
        WJUtils.appendConditions(str, enterWarehousMx.getMOMRETUTNQUANTITY().toString());
        WJUtils.appendConditions(str, lendReturn);
        WJUtils.appendConditions(str, lendNoReturn);
        if (ObjectUtil.isEmpty(enterWarehousMx.getMOMRETURNTIME())) {
            str.append("'',");
        } else {
            str.append(" TIMESTAMP ");
            WJUtils.appendConditions(str, returnTime);
        }

        str.append(" TIMESTAMP '").append(timestamp).append("')");
        log.info("新增工具工装出入库明细:{}", str);
        WJUtils.handleExceptions(JDBCUtils.update(conn, str.toString(), new Object[0]), "新增工具工装出入库明细");
    }

    private void saveTkBbData(InsertEnterWarehouseDao insertEnterWarehouseDao, String userName, Timestamp timestamp, Connection conn, InsertEnterWarehousMxDao enterWarehousMx, DGMOMWJTOOLINGBB toolingBb) {
        String updateBb = "update DGMOMPTDGMOMWJTOOLINGBB set MOMCURRENTINVENTORY =  MOMCURRENTINVENTORY +" + enterWarehousMx.getMOMRETUTNQUANTITY() + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY +" + enterWarehousMx.getMOMRETUTNQUANTITY() + " where id ='" + toolingBb.getID() + "'";
        log.info("修改工具工装报表退库库存:{}", updateBb);
        WJUtils.handleExceptions(JDBCUtils.update(conn, updateBb, new Object[0]), "修改工具工装报表退库库存");
    }

    private void saveBbData(InsertEnterWarehouseDao insertEnterWarehouseDao, String userName, Timestamp timestamp, Connection conn, InsertEnterWarehousMxDao enterWarehousMx, DGMOMWJTOOLINGBB toolingBb) {
        String insertBb;
        if (ObjectUtil.isEmpty(toolingBb)) {
            insertBb = "INSERT INTO DGMOMPTDGMOMWJTOOLINGBB (ID, MOMCREATEEDIT_CREATEDBY, MOMCREATEEDIT_CREATEDON, MOMCREATEEDIT_LASTCHANGEDBY, MOMCREATEEDIT_LASTCHANGEDON, MOMCURRENTINVENTORY, MOMDATASTATE, MOMFREIGHTSPACE, MOMRESERVOIRAREA, MOMTOOLINALD, MOMWAREHOUSE,MOMACTUALINVENTORY, VERSION)  VALUES( '" + UUID.randomUUID() + "','" + userName + "', TIMESTAMP '" + timestamp + "','" + userName + "', TIMESTAMP '" + timestamp + "', " + enterWarehousMx.getMOMNUMBER() + ", '0', '" + enterWarehousMx.getMOMFREIGHTSPACE() + "', '" + enterWarehousMx.getMOMRESERVOIRAREA() + "', '" + enterWarehousMx.getMOMMATERIALID() + "', '" + insertEnterWarehouseDao.getMOMENTERWAREHOUSE() + "', '" + enterWarehousMx.getMOMNUMBER() + "', TIMESTAMP '" + timestamp + "')";
            log.info("新增工具工装报表:{}", insertBb);
            WJUtils.handleExceptions(JDBCUtils.update(conn, insertBb, new Object[0]), "新增工具工装报表");
        } else {
            insertBb = "update DGMOMPTDGMOMWJTOOLINGBB set MOMCURRENTINVENTORY =  MOMCURRENTINVENTORY +" + enterWarehousMx.getMOMNUMBER() + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY +" + enterWarehousMx.getMOMNUMBER() + " where id ='" + toolingBb.getID() + "'";
            log.info("修改工具工装报表入库库存:{}", insertBb);
            WJUtils.handleExceptions(JDBCUtils.update(conn, insertBb, new Object[0]), "修改工具工装报表入库库存");
        }

    }

    private static @NotNull List<EnterWarehouseDao> queryEnterWarehouseSql(String id, Connection conn) {
        String query = "SELECT crk.ID, crkmx.id as CRKMXID, crk.MOMCREATEEDIT as MOMCREATEEDIT, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE,ck.MOMWAREHOUSENAME, crk.MOMENTERWAREHOUSETYPE,  users.NAME_CHS AS MOMOPERATINGPERSON, crk.MOMREMARK as MOMDOCUMENREMARK, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT,wl.id as MOMMATERIALID, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME, crkmx.MOMRESERVOIRAREA,kq.MOMRESERVOIRAREANAME, crkmx.MOMNUMBER,crkmx.MOMMAINTENANCETIME,crkmx.MOMREMARK, crkmx.MOMREDRUSH , crkmx.MOMFLAG , to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON,crkmx.MOMRETUTNQUANTITY, to_char(crkmx.MOMREDPUNCHTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMREDPUNCHTIME, MOMLENDRETURNNUMBER,MOMLENDNORETURNNUMBER, to_char(crkmx.MOMRETURNTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMRETURNTIME FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   WHERE crk.MOMDATASTATE='0' AND crkmx.PARENT ='" + id + "' AND crkmx.MOMDATASTATE='0'";
        log.info("查询工具工装入库明细:{}", query);
        return JDBCUtils.getForLists(conn, EnterWarehouseDao.class, query, new Object[0]);
    }

    private void saveTkBbData(Connection conn, InsertEnterWarehousMxDao enterWarehousMx, DGMOMWJTOOLINGBB toolingBb) {
        String updateBb = "update DGMOMPTDGMOMWJTOOLINGBB set MOMCURRENTINVENTORY =  MOMCURRENTINVENTORY +" + enterWarehousMx.getMOMRETUTNQUANTITY() + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY +" + enterWarehousMx.getMOMRETUTNQUANTITY() + " where id ='" + toolingBb.getID() + "'";
        log.info("修改工具工装报表退库库存:{}", updateBb);
        WJUtils.handleExceptions(JDBCUtils.update(conn, updateBb, new Object[0]), "修改工具工装报表退库库存");
    }

    private void saveBbData(Connection conn, BigDecimal MOMNUMBER, String id) {
        String updateBb = "update DGMOMPTDGMOMWJTOOLINGBB set MOMCURRENTINVENTORY =  MOMCURRENTINVENTORY -" + MOMNUMBER + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY -" + MOMNUMBER + " where id ='" + id + "'";
        log.info("修改工具工装报表库存:{}", updateBb);
        WJUtils.handleExceptions(JDBCUtils.update(conn, updateBb, new Object[0]), "修改工具工装报表库存");
    }

    private void saveBbData(Connection conn, String id, BigDecimal MOMNUMBER) {
        String updateBb = "update DGMOMPTDGMOMWJTOOLINGBB set MOMCURRENTINVENTORY =  MOMCURRENTINVENTORY +" + MOMNUMBER + ", MOMACTUALINVENTORY = MOMACTUALINVENTORY +" + MOMNUMBER + " where id ='" + id + "'";
        log.info("修改工具工装报表库存:{}", updateBb);
        WJUtils.handleExceptions(JDBCUtils.update(conn, updateBb, new Object[0]), "修改工具工装报表库存");
    }

    private static @NotNull List<EnterWarehouseDao> queryLendWarehousemxSql(String id, Connection conn) {
        String query = "SELECT crk.ID, crkmx.id as CRKMXID, crk.MOMCREATEEDIT as MOMCREATEEDIT, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE,ck.MOMWAREHOUSENAME, crk.MOMENTERWAREHOUSETYPE,  users.NAME_CHS AS MOMOPERATINGPERSON, crk.MOMREMARK as MOMDOCUMENREMARK, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT,wl.id as MOMMATERIALID, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME, crkmx.MOMRESERVOIRAREA,kq.MOMRESERVOIRAREANAME, crkmx.MOMNUMBER,crkmx.MOMMAINTENANCETIME,crkmx.MOMREMARK, crkmx.MOMREDRUSH , crkmx.MOMFLAG , to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON,crkmx.MOMRETUTNQUANTITY, to_char(crkmx.MOMREDPUNCHTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMREDPUNCHTIME, MOMLENDRETURNNUMBER,MOMLENDNORETURNNUMBER, to_char(crkmx.MOMRETURNTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMRETURNTIME FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   WHERE crk.MOMDATASTATE='0' AND crkmx.PARENT ='" + id + "' AND crkmx.MOMDATASTATE='0'";
        log.info("查询工具工装借出明细:{}", query);
        return JDBCUtils.getForLists(conn, EnterWarehouseDao.class, query, new Object[0]);
    }

    private DGMOMWJTOOLINGBB getToolingBb(InsertEnterWarehouseDao insertEnterWarehouseDao, Connection conn, InsertEnterWarehousMxDao enterWarehousMx) {
        String query = "select ID from DGMOMPTDGMOMWJTOOLINGBB where MOMWAREHOUSE ='" + insertEnterWarehouseDao.getMOMENTERWAREHOUSE() + "' AND MOMFREIGHTSPACE ='" + enterWarehousMx.getMOMFREIGHTSPACE() + "' AND MOMRESERVOIRAREA ='" + enterWarehousMx.getMOMRESERVOIRAREA() + "' AND MOMTOOLINALD ='" + enterWarehousMx.getMOMMATERIALID() + "'";
        log.info("查询工具工装报表:{}", query);
        return (DGMOMWJTOOLINGBB)JDBCUtils.getInstance(conn, DGMOMWJTOOLINGBB.class, query, new Object[0]);
    }

    private List<EnterWarehouseDao> queryEnterWarehouseSql(QueryEnterWarehouseDao queryEnterWarehouseDao, Connection conn) {
        String select = "SELECT crk.ID, crk.MOMCREATEEDIT as MOMCREATEEDIT, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE, crk.MOMENTERWAREHOUSETYPE,ck.MOMWAREHOUSENAME,   users.NAME_CHS AS MOMOPERATINGPERSON, crk.MOMREMARK, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME,  crkmx.MOMRESERVOIRAREA, kq.MOMRESERVOIRAREANAME, crkmx.MOMNUMBER,crkmx.MOMMAINTENANCETIME, to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON, to_char(crkmx.MOMREDPUNCHTIME,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMREDPUNCHTIME FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   WHERE crk.MOMDATASTATE='0' AND crk.MOMENTERWAREHOUSETYPE ='0' AND crkmx.MOMFLAG is null";
        StringBuilder str = new StringBuilder(select);
        WJUtils.appendCondition(str, "crk.MOMENTERWAREHOUSE", queryEnterWarehouseDao.getEnterWarehouse());
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryEnterWarehouseDao.getMaterialName());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryEnterWarehouseDao.getMaterialCode());
        WJUtils.appendCondition(str, "crk.MOMDOCUMENTCODE", queryEnterWarehouseDao.getDocumentCode());
        WJUtils.appendCondition(str, "wl.MOMMODELNUMBER", queryEnterWarehouseDao.getModelNumber());
        WJUtils.appendCondition(str, "wl.MOMSPECIFICATION", queryEnterWarehouseDao.getSpecification());
        WJUtils.appendCondition(str, "wl.MOMMATERIALTYPE", queryEnterWarehouseDao.getMommaterialtype());
        WJUtils.appendCondition(str, "users.NAME_CHS", queryEnterWarehouseDao.getOperatingPerson());
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryEnterWarehouseDao.getMomwarehousename());
        WJUtils.appendConditions(str, "crk.MOMDOCUMENTSTATUS", queryEnterWarehouseDao.getDocumentStatus());
        if (StrUtil.isNotEmpty(queryEnterWarehouseDao.getDocumentOnTime()) && StrUtil.isNotEmpty(queryEnterWarehouseDao.getDocumentOffTime())) {
            str.append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryEnterWarehouseDao.getDocumentOnTime()).append("'").append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryEnterWarehouseDao.getDocumentOffTime()).append("'");
        }

        log.info("查询工具工装入库:{}", str);
        return JDBCUtils.getForLists(conn, EnterWarehouseDao.class, str.toString(), new Object[0]);
    }

    private List<EnterWarehouseDao> queryLendWarehouseSql(QueryLendWarehouseDao queryLendWarehouseDao, Connection conn) {
        String select = "SELECT crk.ID, crkmx.ID AS CRKMXID,crk.MOMCREATEEDIT as MOMCREATEEDIT, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE, crk.MOMENTERWAREHOUSETYPE,ck.MOMWAREHOUSENAME,   users.NAME_CHS AS MOMOPERATINGPERSON,users.ID AS MOMOPERATINGPERSONID, users1.NAME_CHS as MOMAPPLICANT,users1.ID AS MOMAPPLICANTID, crk.MOMREMARK,bzgl.MOMTEAMNAME,bzgl.ID as MOMTEAM, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME,  crkmx.MOMRESERVOIRAREA, kq.MOMRESERVOIRAREANAME, crkmx.MOMNUMBER,crkmx.MOMMAINTENANCETIME, scgl.id as SCGLID ,scgl.MOMJOBNUMBER, scgl.MOMPARTSDRAWINGNUMBER as MOMPARTDRAWINGNUMBER, to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON, to_char(crkmx.MOMREDPUNCHTIME,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMREDPUNCHTIME FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN GSPUSER users1  ON crk.MOMAPPLICANT = users1.ID  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON crk.MOMPRODUCTIONPLAN = scgl.ID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON crk.MOMTEAM = bzgl.ID WHERE crk.MOMDATASTATE='0' AND crk.MOMENTERWAREHOUSETYPE ='3' AND crkmx.MOMFLAG is null";
        StringBuilder str = new StringBuilder(select);
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryLendWarehouseDao.getMaterialName());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryLendWarehouseDao.getMaterialCode());
        WJUtils.appendCondition(str, "crk.MOMDOCUMENTCODE", queryLendWarehouseDao.getDocumentCode());
        WJUtils.appendCondition(str, "wl.MOMSPECIFICATION", queryLendWarehouseDao.getSpecification());
        WJUtils.appendCondition(str, "users.NAME_CHS", queryLendWarehouseDao.getOperatingPerson());
        WJUtils.appendCondition(str, "bzgl.MOMTEAMNAME", queryLendWarehouseDao.getTeam());
        WJUtils.appendCondition(str, "users1.NAME_CHS", queryLendWarehouseDao.getApplicant());
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryLendWarehouseDao.getWarehouse());
        WJUtils.appendConditions(str, "crk.MOMDOCUMENTSTATUS", queryLendWarehouseDao.getDocumentStatus());
        if (StrUtil.isNotEmpty(queryLendWarehouseDao.getDocumentOnTime()) && StrUtil.isNotEmpty(queryLendWarehouseDao.getDocumentOffTime())) {
            str.append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryLendWarehouseDao.getDocumentOnTime()).append("'").append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryLendWarehouseDao.getDocumentOffTime()).append("'");
        }

        log.info("查询工具工装借出:{}", str);
        return JDBCUtils.getForLists(conn, EnterWarehouseDao.class, str.toString(), new Object[0]);
    }

    private List<EnterWarehouseDao> queryGiveBackSql(QueryLendWarehouseDao queryLendWarehouseDao, Connection conn) {
        String select = "SELECT crk.ID, crk.MOMCREATEEDIT as MOMCREATEEDIT, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE, crk.MOMENTERWAREHOUSETYPE,ck.MOMWAREHOUSENAME,   users.NAME_CHS AS MOMOPERATINGPERSON,users.ID AS MOMOPERATINGPERSONID, users1.NAME_CHS as MOMAPPLICANT,users1.ID AS MOMAPPLICANTID, crk.MOMREMARK,bzgl.MOMTEAMNAME,bzgl.ID as MOMTEAM, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME,  crkmx.MOMRESERVOIRAREA, kq.MOMRESERVOIRAREANAME, crkmx.MOMNUMBER,crkmx.MOMMAINTENANCETIME,crkmx.MOMRELEVANCYDOCUMENT, scgl.id as SCGLID ,scgl.MOMJOBNUMBER, scgl.MOMPARTSDRAWINGNUMBER as MOMPARTDRAWINGNUMBER, to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON, to_char(crkmx.MOMREDPUNCHTIME,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMREDPUNCHTIME FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN GSPUSER users1  ON crk.MOMAPPLICANT = users1.ID  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON crk.MOMPRODUCTIONPLAN = scgl.ID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON crk.MOMTEAM = bzgl.ID WHERE crk.MOMDATASTATE='0' AND crk.MOMENTERWAREHOUSETYPE ='4' AND crkmx.MOMFLAG is null";
        StringBuilder str = new StringBuilder(select);
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryLendWarehouseDao.getMaterialName());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryLendWarehouseDao.getMaterialCode());
        WJUtils.appendCondition(str, "crk.MOMDOCUMENTCODE", queryLendWarehouseDao.getDocumentCode());
        WJUtils.appendCondition(str, "wl.MOMSPECIFICATION", queryLendWarehouseDao.getSpecification());
        WJUtils.appendCondition(str, "users.NAME_CHS", queryLendWarehouseDao.getOperatingPerson());
        WJUtils.appendCondition(str, "bzgl.MOMTEAMNAME", queryLendWarehouseDao.getTeam());
        WJUtils.appendCondition(str, "users1.NAME_CHS", queryLendWarehouseDao.getApplicant());
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryLendWarehouseDao.getWarehouse());
        WJUtils.appendConditions(str, "crk.MOMDOCUMENTSTATUS", queryLendWarehouseDao.getDocumentStatus());
        if (StrUtil.isNotEmpty(queryLendWarehouseDao.getDocumentOnTime()) && StrUtil.isNotEmpty(queryLendWarehouseDao.getDocumentOffTime())) {
            str.append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryLendWarehouseDao.getDocumentOnTime()).append("'").append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryLendWarehouseDao.getDocumentOffTime()).append("'");
        }

        log.info("查询工具工装还回:{}", str);
        return JDBCUtils.getForLists(conn, EnterWarehouseDao.class, str.toString(), new Object[0]);
    }

    private List<EnterWarehouseDao> queryReturnWarehouseSql(QueryEnterWarehouseDao queryEnterWarehouseDao, Connection conn) {
        String select = "SELECT crk.ID, crk.MOMCREATEEDIT as MOMCREATEEDIT, crk.MOMDOCUMENTCODE, crk.MOMDOCUMENTSTATUS, to_char(crk.MOMDOCUMENTTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMDOCUMENTTIME, crk.MOMENTERWAREHOUSE, crk.MOMENTERWAREHOUSETYPE,ck.MOMWAREHOUSENAME,   users.NAME_CHS AS MOMOPERATINGPERSON,users.ID AS MOMOPERATINGPERSONID, users1.NAME_CHS as MOMAPPLICANT,users1.ID AS MOMAPPLICANTID, crk.MOMREMARK,bzgl.MOMTEAMNAME,bzgl.ID as MOMTEAM, wl.MOMMATERIALCODE,wl.MOMMATERIALNAME,wl.MOMMATERIALTYPE, wl.MOMMODELNUMBER,wl.MOMSPECIFICATION,wl.MOMUNIT, crkmx.MOMFREIGHTSPACE,hw.MOMGOODSALLOCATION as MOMFREIGHTSPACENAME,  crkmx.MOMRESERVOIRAREA, kq.MOMRESERVOIRAREANAME, crkmx.MOMNUMBER,crkmx.MOMMAINTENANCETIME, scgl.id as SCGLID ,scgl.MOMJOBNUMBER, scgl.MOMPARTSDRAWINGNUMBER as MOMPARTDRAWINGNUMBER, to_char(crkmx.MOMTIME ,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMTIME , crkmx.MOMREDPUNCHPERSON, to_char(crkmx.MOMREDPUNCHTIME,'YYYY-MM-DD HH24:MI:SS.FF') AS MOMREDPUNCHTIME FROM DGMOMPTDGMOMWJGJGZCRK crk  LEFT JOIN DGMOMPTDGMOMWJGJGZCRKMX crkmx ON crk.id = crkmx.PARENT LEFT JOIN DGMOMPTDGMOMWJTOOLING wl ON wl.id =crkmx.MOMTOOLINALD LEFT JOIN GSPUSER users  ON crk.MOMOPERATINGPERSON = users.ID LEFT JOIN GSPUSER users1  ON crk.MOMAPPLICANT = users1.ID  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX hw ON hw.id = crkmx.MOMFREIGHTSPACE  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON   crk.MOMENTERWAREHOUSE = ck.id   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX kq ON   crkmx.MOMRESERVOIRAREA = kq.id   LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON crk.MOMPRODUCTIONPLAN = scgl.ID LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bzgl ON crk.MOMTEAM = bzgl.ID WHERE crk.MOMDATASTATE='0' AND crk.MOMENTERWAREHOUSETYPE ='2' AND crkmx.MOMFLAG is null";
        StringBuilder str = new StringBuilder(select);
        WJUtils.appendCondition(str, "crk.MOMENTERWAREHOUSE", queryEnterWarehouseDao.getEnterWarehouse());
        WJUtils.appendCondition(str, "wl.MOMMATERIALNAME", queryEnterWarehouseDao.getMaterialName());
        WJUtils.appendCondition(str, "wl.MOMMATERIALCODE", queryEnterWarehouseDao.getMaterialCode());
        WJUtils.appendCondition(str, "crk.MOMDOCUMENTCODE", queryEnterWarehouseDao.getDocumentCode());
        WJUtils.appendCondition(str, "wl.MOMMODELNUMBER", queryEnterWarehouseDao.getModelNumber());
        WJUtils.appendCondition(str, "wl.MOMSPECIFICATION", queryEnterWarehouseDao.getSpecification());
        WJUtils.appendCondition(str, "wl.MOMMATERIALTYPE", queryEnterWarehouseDao.getMommaterialtype());
        WJUtils.appendCondition(str, "users.NAME_CHS", queryEnterWarehouseDao.getOperatingPerson());
        WJUtils.appendCondition(str, "ck.MOMWAREHOUSENAME", queryEnterWarehouseDao.getMomwarehousename());
        WJUtils.appendConditions(str, "crk.MOMDOCUMENTSTATUS", queryEnterWarehouseDao.getDocumentStatus());
        if (StrUtil.isNotEmpty(queryEnterWarehouseDao.getDocumentOnTime()) && StrUtil.isNotEmpty(queryEnterWarehouseDao.getDocumentOffTime())) {
            str.append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') >='").append(queryEnterWarehouseDao.getDocumentOnTime()).append("'").append(" AND to_char(crk.MOMDOCUMENTTIME,'YYYY-MM-DD HH24:MI:SS') <='").append(queryEnterWarehouseDao.getDocumentOffTime()).append("'");
        }

        log.info("查询工具工装入库:{}", str);
        return JDBCUtils.getForLists(conn, EnterWarehouseDao.class, str.toString(), new Object[0]);
    }



}
