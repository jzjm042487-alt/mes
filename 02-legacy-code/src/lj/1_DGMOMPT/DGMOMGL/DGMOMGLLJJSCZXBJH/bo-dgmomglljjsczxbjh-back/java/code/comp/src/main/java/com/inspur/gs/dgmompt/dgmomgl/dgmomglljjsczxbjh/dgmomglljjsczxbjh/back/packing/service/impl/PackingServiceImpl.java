package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbjh.entity.XBKData;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.entity.Packing;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.service.PackingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.sql.PackingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.packing.vo.PackingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

/**
 * @author LJ
 * @date 2024/1/25$
 * @see
 */
@Slf4j
@Service
public class PackingServiceImpl implements PackingService {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 查询包号
     *
     * @param nowTime
     * @return
     */
    @Override
    public synchronized JSONObject getPackingNo(String nowTime) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取包号成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取包号开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Map<String, String> paramMap = new HashMap<>();
            paramMap.put("nowTime", nowTime);
            paramMap.put("momType", "0");
            paramMap.put("type", "BZ");
            Packing reNo = jdbcutils.getInstance(conn, Packing.class, SqlUtils.getSaveSql(PackingSql.queryPackingNo(), paramMap));
            String nowNo = "BZ"+nowTime;
            if (reNo == null || StringUtils.isEmpty(reNo.getMOMPACKAGENO())) {
                nowNo += "0001";
            } else {
                nowNo += String.format("%04d", new BigDecimal(reNo.getMOMPACKAGENO()).intValue() + 1);
            }
            String id = UUID.randomUUID().toString();
            Integer res = jdbcutils.update(conn, PackingSql.insertPackingNo(),
                    id,
                    nowNo,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString());
            if (res == 0)
                throw new RuntimeException("新增包号失败!");
            Packing data = new Packing();
            data.setID(id);
            data.setMOMPACKAGENO(nowNo);
            JS.put("data", data);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 获取线边库信息
     *
     * @param packing
     * @return
     */
    @Override
    public JSONObject getXBKData(Packing packing) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取线边库数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取线边库数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Packing> data = jdbcutils.getForList(conn, Packing.class, PackingSql.getXBKDataSql(
                    packing
            ));
            JS.put("data", data);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取线边库数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }


    /**
     * 首页查询
     *
     * @param packing
     * @return
     */
    @Override
    public JSONObject getPackingData(Packing packing) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取包号数据开始!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取包号数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Packing> data = jdbcutils.getForList(conn, Packing.class, PackingSql.conditionalQuerySqlNew(packing));
            JS.put("data", data == null ? new ArrayList<>() : data);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取包号数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject pullDown(Packing packing, String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取线边库数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取下拉数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Packing> data = jdbcutils.getForList(conn, Packing.class, PackingSql.pullDown(packing, status,packing.getMOMTYPE()));
            JS.put("data", data == null ? new ArrayList<>() : data);
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>获取下拉数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject savePackingData(PackingVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存包号数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("包号报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存包号数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //校验包号是否重复
            BigDecimal count = jdbcutils.getValue(conn, PackingSql.selectPackingNo(), vo.getMomPackageNo(), vo.getId());
            if (count != null && count.compareTo(new BigDecimal("0")) == 1)
                throw new RuntimeException("包号重复!");
            if(StringUtils.isEmpty(vo.getMomPackers()))
                vo.setMomPackers(new UserData().getUserIDData());
            else
                vo.setMomPackers(vo.getMomPackers()+","+new UserData().getUserIDData());
            //新增包号记录表
            Integer res = jdbcutils.update(conn, PackingSql.updateBHJLBData(),
                    vo.getMomPackageNo(),
                    new UserData().getNowTime().toString(),
                    vo.getMomPackers(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    new UserData().getNowTime().toString(),
                    vo.getPackings().get(0).getMOMWORKSHOPLD(),
                    "",
                    "0",
                    vo.getId()

            );
            //新增包号记录明细数据
            PreparedStatement ps = null;
            ps = conn.prepareStatement(PackingSql.updateBHJLBMXData());
            for (Packing insert : vo.getPackings()) {
                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, insert.getDID());
                ps.setObject(3, insert.getMOMNUMBER());
                ps.setObject(4, insert.getXID());
                ps.setObject(5, vo.getId());
                ps.setObject(6, insert.getMOMWORKSHOPLD());
                ps.addBatch();
            }
            ps.executeBatch();

            //触发质检任务
            Map<String,String> paramMap=new HashMap<>();
            paramMap.put("userName",new UserData().getUserData());
            paramMap.put("userId",new UserData().getUserIDData());
            paramMap.put("dispathId",vo.getPackings().get(0).getDID());
            paramMap.put("batNo",vo.getPackings().get(0).getBATNO());
            paramMap.put("packageNoId",vo.getId());
            paramMap.put("packageNo", vo.getMomPackageNo());
            Integer res00=jdbcutils.update(conn, SqlUtils.getSaveSql(PackingSql.updateZJSql,paramMap));
            if (res00==0&&StringUtils.isEmpty(vo.getMomFactoryShortName()))
                throw new RuntimeException("所有零件未进行项目建模,请联系质检人员!");

            //修改派工单以及派工单明细数据
            for (Packing update : vo.getPackings()) {
                Packing packing = jdbcutils.getInstance(conn, Packing.class, PackingSql.queryDispatchData(), update.getDID());

                String status = "";
                if (packing.getQTY().subtract(packing.getCOMPQTY()).compareTo(update.getMOMNUMBER()) == -1)
                    throw new RuntimeException("派工单id:" + update.getDID() + "可报工数小于报工数!");
                else if (packing.getQTY().subtract(packing.getCOMPQTY()).compareTo(update.getMOMNUMBER()) == 0) {
                    status = "2";
                } else if (packing.getQTY().subtract(packing.getCOMPQTY()).compareTo(update.getMOMNUMBER()) == 1)
                    status = "1";
                Integer res1 = jdbcutils.update(conn, PackingSql.updateDispatchData(),
                        update.getMOMNUMBER(),
                        status,
                        update.getDID());
                jdbcutils.update(conn, PackingSql.updateDispatchDetailData(),
                        update.getMOMNUMBER(),
                        update.getDID());
                if (res1 == 0)
                    throw new RuntimeException("派工单id:" + update.getDID() + "修改数据失败!");

                //修改在制品数据
                XBKData xbkData = jdbcutils.getInstance(conn, XBKData.class, PackingSql.selectXBKDataSql, update.getXID(), update.getMOMNUMBER());
                if (xbkData == null || xbkData.getID() == null)
                    throw new RuntimeException("线边库id:" + update.getXID() + "已经被使用!");
                Integer res2 = jdbcutils.update(conn, PackingSql.updateXBKSql,
                        update.getMOMNUMBER(),
                        update.getXID());

                Integer res3 = jdbcutils.update(conn, PackingSql.insertXBKSql,
                        UUID.randomUUID().toString(),
                        xbkData.getMOMCOMPONENTDRAWINGNO(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        xbkData.getMOMJOBNUMBER(),
                        update.getMOMNUMBER(),
                        xbkData.getMOMPARTDRAWINGNUMBER(),
                        "包装",
                        update.getBATNO(),
                        "1",
                        xbkData.getMOMLENGTH(),
                        "9",
                        xbkData.getMOMBATCHPRODUCTIONORDERID(),
                        new UserData().getNowTime().toString(),
                        xbkData.getMOMMATERIALQUALITY(),
                        xbkData.getMOMSPECIFICATIONS(),
                        xbkData.getWORKSHOPLD());
                if (res2 == 0 || res3 == 0) {
                    throw new RuntimeException("通过线边库id:" + update.getXID() + "修改线边库数据失败!");
                }
                //更新报工记录
                String bgId = UUID.randomUUID().toString();
                Integer res6 = jdbcutils.update(conn, PackingSql.updateBGMainSql,
                        bgId,
                        update.getDID(),
                        "",
                        1,
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        new UserData().getNowTime().toString());
                if (res6 == 0) {
                    throw new RuntimeException("新增报工记录主表数据失败!");
                }
                for (String s : vo.getMomPackers().split(",")) {
                    Integer res7 = jdbcutils.update(conn, PackingSql.updateBGDetailSql,
                            UUID.randomUUID().toString(),
                            bgId,
                            1,
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            "0",
                            s,
                            "");
                    if (res7 == 0) {
                        throw new RuntimeException("新增报工记录明细数据失败!");
                    }
                }
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            LogUtil.error("包号报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            log.info(">>>>>>>>>>>>>>>>>>>>>>保存包号数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
