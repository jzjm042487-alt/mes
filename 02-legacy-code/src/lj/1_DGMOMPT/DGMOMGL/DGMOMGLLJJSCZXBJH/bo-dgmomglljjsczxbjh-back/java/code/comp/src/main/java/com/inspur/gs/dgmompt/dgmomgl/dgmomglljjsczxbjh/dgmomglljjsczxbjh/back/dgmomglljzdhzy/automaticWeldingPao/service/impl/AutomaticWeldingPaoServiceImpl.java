package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.service.impl;


import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.JsonProcessingException;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljblgd.entity.MaterialStatistics;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.WorkShop;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo.InspectionReportVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.service.AutomaticWeldingPaoService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.sql.AutomaticWeldingPaoSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.AutomaticWeldSpellingDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.service.impl.AutomaticWeldingSpellingServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.sql.AutomaticWeldingSpellingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
@Slf4j
@Service
public class AutomaticWeldingPaoServiceImpl implements AutomaticWeldingPaoService {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 首页
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getHomePageData(AutomaticWeldPaoVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<AutomaticWeldPao> data = jdbcutils.getForList(conn, AutomaticWeldPao.class, PublicDataSql.pageDataSql(AutomaticWeldingPaoSql.conditionalQuerySqlNew(AutomaticWeldingPaoSql.getHomePage.getAutomaticWeldingPaoSql(), vo, 0), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(AutomaticWeldingPaoSql.conditionalQuerySqlNew(AutomaticWeldingPaoSql.getHomePage.getAutomaticWeldingPaoSql(), vo, 0)));
            if (data != null) {
                data = data.stream().map(object -> {
                    AutomaticWeldPao detail = new AutomaticWeldPao();
                    BeanUtils.copyProperties(object, detail);
                    return detail;
                }).collect(Collectors.toList());
            }
            JS.put("data", data == null ? new ArrayList<>() : data);
            JS.put("total", total == null ? new BigDecimal("0") : total);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询跑屏首页数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 明细
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getDetailData(AutomaticWeldPaoVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取首页明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<AutomaticWeldPaoDetail> data = jdbcutils.getForList(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.conditionalQuerySqlNew(AutomaticWeldingPaoSql.getFDetail.getAutomaticWeldingPaoSql(), vo, 1));
            if (data != null) {
//                for (int i = 0; i < data.size(); i++) {
//                    AutomaticWeldPaoDetail material = jdbcutils.getInstance(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getMaterial.getAutomaticWeldingPaoSql(),
//                            data.get(i).getMOMJOBNUMBER(),
//                            data.get(i).getMOMCOMPONENTDRAWINGNO(),
//                            data.get(i).getMOMPARTSDRAWINGNUMBER(),
//                            data.get(i).getTUBELENGTH());
//                    data.get(i).setSPECIFICATIONS(material.getSPECIFICATIONS());
//                }
                data = data.stream().map(object -> {
                    AutomaticWeldPaoDetail detail = new AutomaticWeldPaoDetail();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getSTATUS() == null)
                        detail.setSTATUS("0");
                    if (StringUtils.isEmpty(detail.getCOMPQTY()) || "0".equals(detail.getCOMPQTY()))
                        detail.setSTATUS("0");
                    else if (detail.getQTY().compareTo(new BigDecimal(detail.getCOMPQTY())) == 1)
                        detail.setSTATUS("1");
                    else
                        detail.setSTATUS("2");
                    return detail;
                }).collect(Collectors.toList());
            }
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询跑屏明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 跑屏弹窗详情页
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getSpellingData(AutomaticWeldPaoVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取拼法数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //小屏形式
            SmallScreenType smallScreenTypes = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingPaoSql.getSpellingData.getAutomaticWeldingPaoSql(),
                    vo.getID(), vo.getTUBENUM(), vo.getTUBELENGTH(), vo.getMOMCOMPONENTDRAWINGNO());
            //简图
            Diagrams diagrams = jdbcutils.getInstance(conn, Diagrams.class, AutomaticWeldingPaoSql.getDiagramsData.getAutomaticWeldingPaoSql(),
                    vo.getMOMCOMPONENTDRAWINGNO(),
                    vo.getMOMPARTSDRAWINGNUMBER(),
                    vo.getMOMJOBNUMBER(),
                    vo.getTUBELENGTH());
            if (smallScreenTypes.getCOMPQTY() == null)
                smallScreenTypes.setCOMPQTY(new BigDecimal("0"));
            smallScreenTypes.setTUBENUM(vo.getTUBENUM());
            if (smallScreenTypes == null || diagrams == null) {
                JS.put("info", "获取小屏数据失败!");
                JS.put("status", 510);
            }
            JS.put("smallScreenTypes", smallScreenTypes == null ? null : smallScreenTypes);
            JS.put("diagrams", diagrams);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询跑屏拼法数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject getExtensionType(ExtensionFormVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取拼法数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo.getExtensionForms() != null && vo.getExtensionForms().size() > 0)
                for (int t = 0; t < vo.getExtensionForms().size(); t++) {
                    List<AutomaticWeldPaoDetail> data=null;
                    if(StringUtils.isEmpty(vo.getExtensionForms().get(t).getID())) {
                        //小屏形式
                        data = jdbcutils.getForList(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getExtensionForm.getAutomaticWeldingPaoSql(),
                                vo.getExtensionForms().get(t).getMOMJOBNUMBER(),
                                vo.getExtensionForms().get(t).getMOMPARTSDRAWINGNUMBER(),
                                vo.getExtensionForms().get(t).getMOMCOMPONENTDRAWINGNO(),
                                vo.getExtensionForms().get(t).getMOMLENGTH());
                    } else {
                        data = jdbcutils.getForList(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getExtensionFormByPid.getAutomaticWeldingPaoSql(),
                                vo.getExtensionForms().get(t).getID());
                    }
                    String extensionType = "";
                    String number = "";
                    String ids = "";
                    if (data != null && data.size() > 0) {
                        List<AutomaticWeldPaoDetail> detailList = data.stream().filter(distinctByKey(n -> n.getID())).collect(Collectors.toList());
                        data = data.stream().sorted(Comparator.comparing(AutomaticWeldPaoDetail::getID).thenComparing(AutomaticWeldPaoDetail::getMOMSERIALNUMBER)).collect(Collectors.toList());
                        for (int j = 0; j < detailList.size(); j++) {
                            String s = "";
                            for (int i = 0; i < data.size(); i++) {
                                if (detailList.get(j).getID().equals(data.get(i).getID())) {
                                    if (StringUtils.isNotEmpty(data.get(i).getMOMORIENTATION()) && StringUtils.isNotEmpty(data.get(i).getMOMISSTANDARDEND())) {
                                        if ("1".equals(data.get(i).getMOMISSTANDARDEND())) {
                                            if (data.get(i).getMOMORIENTATION().contains("上") || data.get(i).getMOMORIENTATION().contains("左")) {
                                                s = s + data.get(i).getMOMORIENTATION() + data.get(i).getMOMLENGTH() + "+";
                                            } else
                                                s = s + data.get(i).getMOMLENGTH() + data.get(i).getMOMORIENTATION() + "+";
                                        } else
                                            s = s + data.get(i).getMOMLENGTH() + "+";
                                    } else
                                        s = s + data.get(i).getMOMLENGTH() + "+";

                                }
                            }
                            s = s.substring(0, s.length() - 1);
                            extensionType += "," + s;
                            number += detailList.get(j).getMOMNUMBER() + ",";
                            ids += detailList.get(j).getID() + ",";
                        }
                        number = number.substring(0, number.length() - 1);
                        //接长形式
                        vo.getExtensionForms().get(t).setFORM(extensionType == "" ? "" : extensionType.substring(1));
                        //接长数量
                        vo.getExtensionForms().get(t).setMOMNUMBER(number);
                        vo.getExtensionForms().get(t).setID(ids.substring(0, ids.length() - 1));
                    }
                }
            JS.put("data", vo);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询跑屏接长形式数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    /**
     * 报工
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject saveData(SmallScreenTypeVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("自动焊跑屏报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo == null || vo.getSmallScreenTypes().size() == 0) {
                throw new RuntimeException("未选择数据,请重新报工!");
            }
            if (vo.getSmallScreenTypes().get(0).getQTY() == null) {
                throw new RuntimeException("未输入报工量!");
            }
            //将当前登录人放入人员数组中
            vo.getUserIds().add(new UserData().getUserIDData());
            for (SmallScreenType s : vo.getSmallScreenTypes()) {
                StringBuilder sql = new StringBuilder(AutomaticWeldingPaoSql.selectCompById.getAutomaticWeldingPaoSql());
                sql.append(" and er.id in(" + StringUtils.conversionDataForIn(s.getID()) + ") ");
                List<Order> orders = jdbcutils.getForList(conn, Order.class, sql.toString());
                if (orders == null || orders.size() == 0)
                    throw new RuntimeException("报工数不得大于计划数!");
                Integer reQty = s.getQTY().intValue();
                String uId = UUID.randomUUID().toString();
                String reportTime = new UserData().getNowTime().toString();
                for (int i = 0; i < orders.size(); i++) {
                    if (reQty > 0) {
                        Integer subQty = 0;
                        if (reQty < orders.get(i).getQTY().subtract(orders.get(i).getFINISHQTY()).intValue()) {
                            subQty = reQty;
                            reQty = 0;
                        } else {
                            subQty = orders.get(i).getQTY().subtract(orders.get(i).getFINISHQTY()).intValue();
                            reQty -= orders.get(i).getQTY().subtract(orders.get(i).getFINISHQTY()).intValue();
                        }
                        Integer res1 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderSql.getAutomaticWeldingPaoSql(),
                                subQty,
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                orders.get(i).getID());
                        jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderStatusSql.getAutomaticWeldingPaoSql(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                orders.get(i).getID());
                        if (res1 == 0)
                            throw new RuntimeException("零件订单ids:" + s.getID() + "修改零件订单失败!");
                        //修改分批、派工单、派工单明细
                        Order order = updateOrder(conn, orders.get(i).getID(), subQty);
                        if (order.getStatus() == 0)
                            throw new RuntimeException("修改派工单数据失败!");
                        addBG(conn, orders.get(i).getID(), vo.getUserIds(), order, subQty, uId, reportTime);
                        if (vo.getWorkInProgresses() != null)
                            for (WorkInProgress o : vo.getWorkInProgresses()) {
                                Integer res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGQtyBySLID.getAutomaticWeldingPaoSql(),
                                        new UserData().getUserIDData(),
                                        o.getID());
                                Integer res01 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateSLById.getAutomaticWeldingPaoSql(),
                                        uId,
                                        o.getID());
                                if (res01 == 0 || res00 == 0)
                                    throw new RuntimeException("修改上料记录失败!");
                            }
                        //修改计划表
                        Integer res001 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateJHById.getAutomaticWeldingPaoSql(),
                                subQty,
                                orders.get(i).getID(),
                                orders.get(i).getID());
//                jdbcutils.update(conn, AutomaticWeldingPaoSql.updateJHQtyById.getAutomaticWeldingPaoSql(),
//                        vo.getDetail().getID());
                        if (res001 == 0)
                            throw new RuntimeException("修改自动焊计划失败!");
                    } else {
                        break;
                    }
                }


                BigDecimal tubenum = s.getTUBENUM().multiply(s.getQTY()).subtract(vo.getWorkInProgresses() == null ? new BigDecimal("0") : new BigDecimal(vo.getWorkInProgresses().size()));

                //扣在制品
//                updateZGQty(conn, tubenum, vo);

                //查询在制品库存
                SmallScreenType qty = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingPaoSql.selectXPZZP.getAutomaticWeldingPaoSql(),
                        vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                        vo.getDetail().getMOMJOBNUMBER(),
                        vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
                        vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                        vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                        vo.getDetail().getTUBENUM(),
                        vo.getDetail().getTUBELENGTH());
                Integer res0 = 0;
                //新增小屏数量
                if (qty == null) {
                    res0 = jdbcutils.update(conn, AutomaticWeldingPaoSql.insertZZP.getAutomaticWeldingPaoSql(),
                            UUID.randomUUID().toString(),
                            vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                            "0",
                            vo.getDetail().getMOMJOBNUMBER(),
                            vo.getDetail().getTUBELENGTH(),
                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                            "1",
                            s.getQTY(),
                            vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
                            "自动焊",
                            "",
                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                            new UserData().getSysIDData(),
                            new UserData().getUserData(),
                            "",
                            "小屏",
                            s.getTUBENUM(),
                            ""
                    );
                } else {
                    res0 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateZZPById.getAutomaticWeldingPaoSql(),
                            vo.getSmallScreenTypes().get(0).getQTY(),
                            new UserData().getUserData(),
                            qty.getID());
                }
                if (res0 == 0)
                    throw new RuntimeException("修改在制品数据失败!");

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
            LogUtil.error("自动焊跑屏报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            log.info(">>>>>>>>>>>>>>>>>>>>>>跑屏报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 报工记录
     *
     * @param detail
     * @return
     */
    @Override
    public JSONObject getBGData(AutomaticWeldPaoDetail detail) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报工数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ReportingRecords> records = jdbcutils.getForList(conn, ReportingRecords.class, AutomaticWeldingPaoSql.selectBGJLData.getAutomaticWeldingPaoSql(),
                    detail.getID(),
                    detail.getTUBENUM(),
                    detail.getTUBELENGTH(),
                    detail.getMOMCOMPONENTDRAWINGNO());

            if (records != null && records.size() > 0)
                for (int i = 0; i < records.size(); i++) {
                    BigDecimal compQty = jdbcutils.getValue(conn, AutomaticWeldingPaoSql.getBZBGCOMPQTY.getAutomaticWeldingPaoSql(), records.get(i).getBID());
                    records.get(i).setCOMPQTY(compQty);
                }
            if (records == null) {
                JS.put("info", "无报工记录!");
                JS.put("status", 200);
            }
            JS.put("data", records == null ? new ArrayList<>() : records);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询报工记录数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 撤销
     *
     * @param records
     * @return
     */
    @Override
    public JSONObject Quash(ReportingRecords records) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报工数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("自动焊跑屏撤销开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            AutomaticWeldPaoDetail data = jdbcutils.getInstance(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getCompDataById.getAutomaticWeldingPaoSql(), records.getID().contains(",") ? records.getID().split(",")[0] : records.getID());
//
            Order order = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingPaoSql.selectXPZZPByCompId.getAutomaticWeldingPaoSql(),
                    records.getSPECIFICATIONS() == null ? null : records.getSPECIFICATIONS().split("/")[1],
                    records.getSPECIFICATIONS() == null ? null : records.getSPECIFICATIONS().split("/")[0],
                    records.getID().contains(",") ? records.getID().split(",")[0] : records.getID());
            if (order == null)
                throw new RuntimeException("在制品已经被使用,无法撤销!");
            StringBuilder sql = new StringBuilder(AutomaticWeldingPaoSql.selectCompReturnByIds.getAutomaticWeldingPaoSql());
            sql.append(" and id in(" + StringUtils.conversionDataForIn(records.getID()) + ")");
            List<Order> orders = jdbcutils.getForList(conn, Order.class, sql.toString());
            Integer returnQty = records.getCOMPQTY().intValue();
            //修改零件订单数据
            for (Order o : orders) {
                if (returnQty > 0) {

                    Integer subQty = 0;
                    if (returnQty < o.getFINISHQTY().intValue()) {
                        subQty = returnQty;
                        returnQty = 0;
                    } else {
                        subQty = o.getFINISHQTY().intValue();
                        returnQty -= o.getFINISHQTY().intValue();
                    }
                    Integer res = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderReturnSql.getAutomaticWeldingPaoSql(),
                            subQty,
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            o.getID());
                    jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderReturnStatusSql.getAutomaticWeldingPaoSql(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            o.getID());
                    if (res == 0) {
                        throw new RuntimeException("修改零件订单数据失败!");
                    }
                    //获取分批id
                    Order batId = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingPaoSql.selectCompBatSql.getAutomaticWeldingPaoSql(), o.getID());
                    //更新分批、派工单、派工单明细
                    Order returnOrder = returnOrder(conn, batId.getID(), subQty);
                    if (returnOrder == null || returnOrder.getStatus() == 0)
                        throw new RuntimeException("修改派工单失败!");
                    Integer res14 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateJHReturnByCOMPId.getAutomaticWeldingPaoSql(), subQty, o.getID());
                    jdbcutils.update(conn, AutomaticWeldingPaoSql.updateJHReturnStatusById.getAutomaticWeldingPaoSql(), o.getID());
                    if (res14 == 0) {
                        throw new RuntimeException("撤销失败!");
                    }
                }
            }
            //删除报工记录
            Integer res0 = jdbcutils.update(conn, AutomaticWeldingPaoSql.deleteBGJL.getAutomaticWeldingPaoSql(), records.getBID());
            //Integer res01 = jdbcutils.update(conn, AutomaticWeldingPaoSql.deleteBGJLMX.getAutomaticWeldingPaoSql(), getComps(records.getBID().split(",")), records.getREPORTTIME());
            if (res0 == 0)
                throw new RuntimeException("修改报工记录失败!");
            //在制品修改
            Integer res13 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateXPZZPById.getAutomaticWeldingPaoSql(),
                    records.getCOMPQTY(),
                    order.getID());
            if (res13 == 0) {
                throw new RuntimeException("小屏在制品修改数量失败!");
            }
            //获取本次上料数量
            BigDecimal count = jdbcutils.getValue(conn, AutomaticWeldingPaoSql.sljlbCount.getAutomaticWeldingPaoSql(), records.getBID());
            //直管数量
            BigDecimal qty = records.getCOMPQTY().multiply(data.getTUBENUM());
            if (count != null) {
                qty = qty.subtract(count);
            }
            //退直管数量
            returnUpdateZGQty(conn, data, records.getSPECIFICATIONS(), qty);
            //更新接长在制品
            jdbcutils.update(conn, AutomaticWeldingPaoSql.updateXBKJCSql.getAutomaticWeldingPaoSql(), records.getBID());
            //删除上料记录表数据
            jdbcutils.update(conn, AutomaticWeldingPaoSql.deleteSLJLBData.getAutomaticWeldingPaoSql(), records.getBID());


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
            LogUtil.error("自动焊跑屏撤销结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            log.info(">>>>>>>>>>>>>>>>>>>>>>撤销跑屏数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 查看上料
     *
     * @param queryVo
     * @return
     */
    @Override
    public JSONObject checkFeeding(QueryVo queryVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "上料数据查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (queryVo == null || queryVo.getIds().length == 0) {
                throw new RuntimeException("请求数据不符合要求,请检查!!!");
            }
//            if (queryVo.getQty() == null) {
//                throw new RuntimeException("请输入正确的上料数量!");
//            }
            List<WorkInProgress> workInProgresses = new ArrayList<>();
            Integer qty = null;
            if (queryVo.getQty() != null) {
                qty = queryVo.getQty();
            }
            //根据拼法id查询
            for (String id : queryVo.getIds()) {
                WorkInProgress workInProgress = jdbcutils.getInstance(conn, WorkInProgress.class, AutomaticWeldingPaoSql.getExtensionForm1.getAutomaticWeldingPaoSql(), id);
                StringBuilder xbkDataSql = new StringBuilder(AutomaticWeldingPaoSql.getXBKData.getAutomaticWeldingPaoSql());
                if (qty != null) {
                    xbkDataSql.append(" AND ROWNUM<=" + qty);
                }
                List<WorkInProgress> list = jdbcutils.getForList(conn, WorkInProgress.class, xbkDataSql.toString(),
                        workInProgress.getMOMJOBNUMBER(),
                        workInProgress.getMOMCOMPONENTDRAWINGNO(),
                        workInProgress.getMOMPARTSDRAWINGNUMBER(),
                        workInProgress.getEXTENSIONFORM());
                workInProgresses.addAll(list);
                if (qty != null)
                    qty -= list.size();
            }
            if (qty != null)
                JS.put("data", workInProgresses);
            else
                JS.put("total", workInProgresses == null ? 0 : workInProgresses.size());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询上料数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 保存上料
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject saveFeeding(WorkInProgressVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取报工数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("自动焊跑屏保存上料开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo == null) {
                throw new RuntimeException("上料数据有误!!!");
            }
            WorkShop workShop = jdbcutils.getInstance(conn, WorkShop.class, new UserData().getPartWokShopIdSql(),
                    vo.getWorkInProgresses().get(0).getMOMJOBNUMBER(),
                    vo.getWorkInProgresses().get(0).getMOMPARTSDRAWINGNUMBER());
            //执行新增上料sql
            PreparedStatement ps = null;
            ps = conn.prepareStatement(AutomaticWeldingPaoSql.insertSLJLB.getAutomaticWeldingPaoSql());
            for (WorkInProgress insert : vo.getWorkInProgresses()) {
                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, insert.getMOMCOMPONENTDRAWINGNO());
                ps.setObject(3, new UserData().getUserData());
                ps.setObject(4, new UserData().getNowTime());
                ps.setObject(5, new UserData().getUserData());
                ps.setObject(6, new UserData().getNowTime());
                ps.setObject(7, "0");
                ps.setObject(8, "0");
                ps.setObject(9, insert.getMOMJOBNUMBER());
                ps.setObject(10, insert.getMOMLENGTH());
                ps.setObject(11, "0");
                ps.setObject(12, insert.getMOMPARTSDRAWINGNUMBER());
                ps.setObject(13, insert.getID());
                ps.setObject(14, new UserData().getNowTime());
                ps.setObject(15, workShop.getMOMWORKSHOPLD());
                ps.setObject(16, vo.getBid());
                ps.addBatch();
            }
            ps.executeBatch();
            List<String> updateXBKIds = vo.getWorkInProgresses().stream().map(t -> t.getID()).collect(Collectors.toList());
            //更新线边库上料状态
            updateXBKStatus(conn, updateXBKIds);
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
            LogUtil.error("自动焊跑屏保存上料结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            log.info(">>>>>>>>>>>>>>>>>>>>>>保存上料数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 查询上料
     *
     * @param bid
     * @return
     */
    @Override
    public JSONObject selectFeeding(String bid) {
        JSONObject JS = new JSONObject();
        JS.put("info", "上料数据查询成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (bid == null) {
                throw new RuntimeException("查询分批id不能为空!!!");
            }
            List<WorkInProgress> workInProgresses = jdbcutils.getForList(conn, WorkInProgress.class, AutomaticWeldingPaoSql.selectSLJLBSql.getAutomaticWeldingPaoSql(), bid);
            JS.put("data", workInProgresses);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询上料数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 删除上料数据
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject emptyFeeding(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "清空上料数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            LogUtil.error("自动焊跑屏删除上料数据开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo.getIds() == null || vo.getIds().length == 0) {
                throw new RuntimeException("请选择删除的上料信息!");
            }
            //清除线边库上料状态
            PreparedStatement ps = null;
            ps = conn.prepareStatement(AutomaticWeldingPaoSql.updateXBKStatusZeroSql.getAutomaticWeldingPaoSql());
            //清除上料记录
            PreparedStatement ps1 = null;
            ps1 = conn.prepareStatement(AutomaticWeldingPaoSql.updateSLJLBStatusSql.getAutomaticWeldingPaoSql());
            for (String id : vo.getIds()) {
                ps.setObject(1, id);
                ps.addBatch();
                ps1.setObject(1, id);
                ps1.addBatch();
            }
            ps.executeBatch();
            ps1.executeBatch();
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
            LogUtil.error("自动焊跑屏删除上料数据结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            log.info(">>>>>>>>>>>>>>>>>>>>>>清空上料数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * MPM报工
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject autoReportMPM(ReportWorksMPMVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("mesg", "MPM报工成功!");
        JS.put("code", 100);
        Connection conn = null;
        try {
            LogUtil.error("自动焊MPM报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo == null || vo.getReportWorks() == null || vo.getReportWorks().size() == 0)
                throw new RuntimeException("请检查参数是否正确!!");
            for (ReportWorksMPM mpm : vo.getReportWorks()) {
                if (StringUtils.isEmpty(mpm.getWorkCenterID()))
                    throw new RuntimeException("ReportWorks数组中WorkCenterID参数不能为空!");
//                if (StringUtils.isEmpty(mpm.getMachineID()))
//                    throw new RuntimeException("ReportWorks数组中MachineID参数不能为空!");
                if (StringUtils.isEmpty(mpm.getTaskID()))
                    throw new RuntimeException("ReportWorks数组中TaskID参数不能为空!");
                if (mpm.getNUM() == null)
                    throw new RuntimeException("ReportWorks数组中NUM参数不能为空!");
                if (StringUtils.isEmpty(mpm.getTeamPlanID()))
                    throw new RuntimeException("ReportWorks数组中TeamPlanID参数不能为空!");
                if (StringUtils.isEmpty(mpm.getEndDT()))
                    throw new RuntimeException("ReportWorks数组中EndDT参数不能为空!");
                //跑屏报工
                if (!mpm.getTaskID().contains(",")) {
                    ReportPaoMPM(conn, mpm);
                } else {
                    ReportSpellingMPM(conn, mpm);
                }
            }
            conn.commit();
        } catch (RuntimeException e) {
            JS.put("mesg", e.getLocalizedMessage());
            JS.put("code", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } catch (Exception e) {
            JS.put("mesg", e.getLocalizedMessage());
            JS.put("code", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());
            //异常时数据回滚
            JDBCUtils.dataRollback(conn);
        } finally {
            LogUtil.error("自动焊MPM报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            log.info(">>>>>>>>>>>>>>>>>>>>>>MPM报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject selectDataByCode(String code) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isEmpty(code))
                throw new RuntimeException("请检查参数是否正确!!");
            DataByCode data = jdbcutils.getInstance(conn, DataByCode.class, AutomaticWeldingPaoSql.selectDataByCode.getAutomaticWeldingPaoSql(), code,code);
            if(data==null)
                throw new RuntimeException("查询不到数据,请检查参数是否正确!!");
            List<DataByCodeDetail> details = jdbcutils.getForList(conn, DataByCodeDetail.class, AutomaticWeldingPaoSql.selectDataByCodeDetail.getAutomaticWeldingPaoSql(), data.getId());
            Map<String,Object> map = new HashMap<>();
            map.put("dataByCode",data);
            map.put("dataByCodeDetail",details);
            JS.put("data",map);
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
     * MPM管屏任务统计
     * @param vo
     * @return
     */
    @Override
    public JSONObject getMPMReport(InspectionReportVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);

        try {
            Map<String,Object> map=new HashMap<>();
            map.put("api_id", HttpUtil.MPMApi_Id);
            Map<String,Object> parameter=new HashMap<>();
            parameter.put("dt_begin",vo.getStartTime());
            parameter.put("dt_end",vo.getEndTime());
            if(StringUtils.isNotEmpty(vo.getTypeName()))
                parameter.put("type_name",vo.getTypeName());
            map.put("parameter",parameter);
            log.info("MPM报表请求报文>>>>>>>>>>>>>>>>>>>>>>:"+map);
            String data=HttpUtil.getData(HttpUtil.bwPublicQueryAPIUrl,HttpUtil.bwPublicQueryAPIOperationCode,map);
            JSONArray array= JSON.parseArray(data);
            JS.put("data",array);
        } catch (RuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getLocalizedMessage());
//            e.printStackTrace();
            //异常时数据回滚

        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
//            e.printStackTrace();
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getMessage());

        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询MPM报表数据结束");
        }
        return JS;
    }
    @Override
    public JSONObject automaticWeldingStatistics() {
        JSONObject JS = new JSONObject();
        Connection conn = null;

        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询自动焊统计数据开始");
            List<MaterialStatistics> list = jdbcutils.getForList(conn, MaterialStatistics.class, AutomaticWeldingPaoSql.queryStatisticsSql);
            log.info("查询自动焊统计数据为:{}",list);
            JS.put("data", ObjectUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询自动焊统计数据成功!");
            JS.put("status", 200);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询自动焊统计数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    /**
     * mpm拼屏报工
     *
     * @param conn
     * @param report
     * @throws Exception
     */
    private void ReportSpellingMPM(Connection conn, ReportWorksMPM report) throws Exception {

        com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.vo.SmallScreenTypeVo vo = new com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.vo.SmallScreenTypeVo();
        StringBuilder sql = new StringBuilder(AutomaticWeldingSpellingSql.getCompDataById.getAutomaticWeldingSpellingSql());
        sql.append(" and id in(" + StringUtils.conversionDataForIn(report.getTaskID()) + ") ORDER BY  to_number( MOMBY6 )");
        List<com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.SmallScreenType> screenTypes = jdbcutils.getForList(conn, com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.SmallScreenType.class, sql.toString());
        screenTypes = screenTypes.stream().map(object -> {
            com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.SmallScreenType detail = new com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingSpelling.entity.SmallScreenType();
            BeanUtils.copyProperties(object, detail);
            detail.setJID(report.getPlan_id());
            return detail;
        }).collect(Collectors.toList());
        List<String> userIds = Arrays.stream(report.getWorkers().split(",")).collect(Collectors.toList());
        vo.setUserIds(userIds);
        vo.setSmallScreenTypes(screenTypes);
        AutomaticWeldSpellingDetail detail = jdbcutils.getInstance(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.selectJobAndPartSql.getAutomaticWeldingSpellingSql(), report.getTaskID().split(",")[0]);
        vo.setDetail(detail);
        AutomaticWeldingSpellingServiceImpl impl = new AutomaticWeldingSpellingServiceImpl();
        JSONObject JS = impl.saveData(vo);
        if ((Integer) JS.get("status") != 200) {
            throw new RuntimeException((String) JS.get("info"));
        }
    }

    /**
     * mpm跑屏报工
     *
     * @param conn
     * @param report
     * @return
     * @throws Exception
     */
    private void ReportPaoMPM(Connection conn, ReportWorksMPM report) throws Exception {

        String taskId=report.getTaskID();
        String uId = UUID.randomUUID().toString();
        String reportTime = new UserData().getNowTime().toString();

        //查询零件订单
        BigDecimal res=jdbcutils.getValue(conn,
                "select count(*) from DGMOMPTCOMPONENTORDER where id=? and hasdeleted=0",taskId);
        if (res==null||res.compareTo(new BigDecimal("0"))==0) {
            taskId=jdbcutils.getValue(conn,"select momcomponentorderidp from DGMOMPTDGMOMGLFGMZDHEWB where id=? and momdatastate=0",taskId);
        }
        //修改零件订单以及状态
        Integer res1 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderSql.getAutomaticWeldingPaoSql(),
                report.getNUM(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                taskId);
        jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderStatusSql.getAutomaticWeldingPaoSql(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                taskId);
        if (res1 == 0)
            throw new RuntimeException("零件订单id:" + taskId + "修改零件订单失败!");

        //修改分批、派工单、派工单明细
        Order order = updateOrder(conn, taskId, report.getNUM());
        if (order.getStatus() == 0)
            throw new RuntimeException("零件订单id:" + taskId + "修改派工单失败!");
        List<String> reportWorkers = Arrays.stream(report.getWorkers().split(",")).collect(Collectors.toList());
        //报工记录
        addBG(conn, taskId, reportWorkers, order, report.getNUM(), uId, reportTime);
        //修改计划表
        Integer res2 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateJHById.getAutomaticWeldingPaoSql(),
                report.getNUM(),
                taskId,taskId);
        if (res2 == 0)
            throw new RuntimeException("零件订单id:" + taskId + "修改自动焊编制表数据失败!");
        //修改线边库数据
        AutomaticWeldPaoDetail data = jdbcutils.getInstance(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getCompDataById.getAutomaticWeldingPaoSql(), taskId);

        AutomaticWeldPaoDetail spe = jdbcutils.getInstance(conn, AutomaticWeldPaoDetail.class, AutomaticWeldingPaoSql.getSpe.getAutomaticWeldingPaoSql(),
                data.getMOMJOBNUMBER(),
                data.getMOMCOMPONENTDRAWINGNO(),
                data.getMOMPARTSDRAWINGNUMBER(),
                data.getTUBELENGTH());
        SmallScreenTypeVo vo = new SmallScreenTypeVo();
        AutomaticWeldPaoDetail detail=new AutomaticWeldPaoDetail();
        detail.setMOMJOBNUMBER(data.getMOMJOBNUMBER());
        detail.setTUBELENGTH(data.getTUBELENGTH());
        detail.setTUBENUM(data.getTUBENUM());
        detail.setSPECIFICATIONS(spe.getSPECIFICATIONS());
        detail.setMOMPARTSDRAWINGNUMBER(data.getMOMPARTSDRAWINGNUMBER());
        detail.setMOMCOMPONENTDRAWINGNO(data.getMOMCOMPONENTDRAWINGNO());
        vo.setDetail(detail);
        Integer jcQty = StringUtils.isEmpty(report.getBarcodCode()) ? 0 : (!report.getBarcodCode().contains(",") ? 1 : report.getBarcodCode().split(",").length);
        Integer zgQty = data.getTUBENUM().intValue() - jcQty;
        //扣直管
        updateZGQty(conn, new BigDecimal(zgQty), vo);
        //扣弯管
        if (StringUtils.isNotEmpty(report.getBarcodCode())) {
            WorkShop workShop = jdbcutils.getInstance(conn, WorkShop.class, new UserData().getPartWokShopIdSql(),
                    data.getMOMJOBNUMBER(),
                    data.getMOMPARTSDRAWINGNUMBER());
            PreparedStatement ps = null;
            ps = conn.prepareStatement(AutomaticWeldingPaoSql.insertSLJLB.getAutomaticWeldingPaoSql());
            for (String s : report.getBarcodCode().contains(",") ? report.getBarcodCode().split(",") : new String[]{report.getBarcodCode()}) {

                WorkInProgress workInProgress = jdbcutils.getInstance(conn, WorkInProgress.class, AutomaticWeldingPaoSql.selectXBKSql.getAutomaticWeldingPaoSql(), s, s);
//                String compDrawNo=jdbcutils.getValue(conn,AutomaticWeldingPaoSql.selectCompDrawNo.getAutomaticWeldingPaoSql(),s,s);
                if (ObjectUtil.isEmpty(workInProgress))
                    throw new RuntimeException("线边库数据不存在!");
                if (workInProgress.getMOMLENGTH().compareTo(data.getTUBELENGTH()) != 0)
                    throw new RuntimeException("线边库数据长度与工单长度不一致!");
                List<WorkInProgress> jcProgresses = jdbcutils.getForList(conn, WorkInProgress.class, AutomaticWeldingPaoSql.selectJCFromSql.getAutomaticWeldingPaoSql(),
                        data.getMOMJOBNUMBER(),
                        data.getMOMPARTSDRAWINGNUMBER(),
                        data.getMOMCOMPONENTDRAWINGNO(),
                        data.getTUBELENGTH());
                if (ObjectUtil.isEmpty(jcProgresses))
                    throw new RuntimeException("接长形式不存在!");
                jcProgresses = jcProgresses.stream().filter(jc -> jc.getEXTENSIONFORM().equals(workInProgress.getEXTENSIONFORM())).collect(Collectors.toList());
                if (ObjectUtil.isEmpty(jcProgresses))
                    throw new RuntimeException("接长形式不存在!");
                Integer res3 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateXBKByCode.getAutomaticWeldingPaoSql(),
                        s, s);
//                if (res3 == 0)
//                    throw new RuntimeException("接长管在制品不足!");
//                if(StringUtils.isNotEmpty(compDrawNo)&&!compDrawNo.equals(data.getMOMCOMPONENTDRAWINGNO()))
//                    throw new RuntimeException("零件图号与在制品零件图号不符!");
                //执行新增上料sql
                ps.setObject(1, UUID.randomUUID().toString());
                ps.setObject(2, data.getMOMCOMPONENTDRAWINGNO());
                ps.setObject(3, new UserData().getUserData());
                ps.setObject(4, new UserData().getNowTime());
                ps.setObject(5, new UserData().getUserData());
                ps.setObject(6, new UserData().getNowTime());
                ps.setObject(7, "0");
                ps.setObject(8, "0");
                ps.setObject(9, data.getMOMJOBNUMBER());
                ps.setObject(10, data.getTUBELENGTH());
                ps.setObject(11, "0");
                ps.setObject(12, data.getMOMPARTSDRAWINGNUMBER());
                ps.setObject(13, workInProgress.getID());
                ps.setObject(14, new UserData().getNowTime());
                ps.setObject(15, workShop.getMOMWORKSHOPLD());
                ps.setObject(16, taskId);
                ps.addBatch();
            }
            ps.executeBatch();
        }

        //查询在制品库存
        SmallScreenType qty = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingPaoSql.selectXPZZP.getAutomaticWeldingPaoSql(),
                vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                vo.getDetail().getMOMJOBNUMBER(),
                vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
                vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                vo.getDetail().getTUBENUM(),
                vo.getDetail().getTUBELENGTH());
        Integer res0 = 0;
        //新增小屏数量
        if (qty == null) {
            res0 = jdbcutils.update(conn, AutomaticWeldingPaoSql.insertZZP.getAutomaticWeldingPaoSql(),
                    UUID.randomUUID().toString(),
                    vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                    "0",
                    vo.getDetail().getMOMJOBNUMBER(),
                    vo.getDetail().getTUBELENGTH(),
                    vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                    "1",
                    report.getNUM(),
                    vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
                    "自动焊",
                    "",
                    vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                    new UserData().getSysIDData(),
                    new UserData().getUserData(),
                    "",
                    "小屏",
                    vo.getDetail().getTUBENUM(),
                    ""
            );
        } else {
            res0 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateZZPById.getAutomaticWeldingPaoSql(),
                    report.getNUM(),
                    new UserData().getUserData(),
                    qty.getID());
        }
        if (res0 == 0)
            throw new RuntimeException("新增小屏在制品数据失败!");
    }

    /**
     * 更新线边库上料状态
     *
     * @param conn
     * @param ids
     * @throws SQLException
     * @throws JsonProcessingException
     */
    private void updateXBKStatus(Connection conn, List<String> ids) throws SQLException, JsonProcessingException {
        //更新线边库状态sql
        PreparedStatement ps = null;
        ps = conn.prepareStatement(AutomaticWeldingPaoSql.updateXBKSqlStatus.getAutomaticWeldingPaoSql());
        for (String id : ids) {
            ps.setObject(1, id);
            ps.addBatch();
        }
        ps.executeBatch();
    }

    private String getComps(String[] t) {
        String compStr = "";
        for (int i = 0; i < t.length; i++) {
            if (t[i] != null && !"".equals(t[i])) {
                if (i < t.length - 1) {
                    compStr += "'" + t[i] + "',";
                } else if (i == t.length - 1) {
                    compStr += "'" + t[i] + "'";
                }
            }
        }
        return compStr;
    }

    private void updateZGQty(Connection conn, BigDecimal qty, SmallScreenTypeVo vo) throws Exception {
        List<SmallScreenType> screenTypes = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingPaoSql.selectZGQty.getAutomaticWeldingPaoSql(),
                vo.getDetail().getMOMJOBNUMBER(),
//                vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                vo.getDetail().getTUBELENGTH()
        );
        if (screenTypes == null || screenTypes.size() == 0) {
//            throw new RuntimeException("在制品不足!");
        }else
        for (SmallScreenType screenType : screenTypes) {
            if (qty.compareTo(new BigDecimal("0")) == 0)
                break;
            if (qty.compareTo(screenType.getTUBENUM()) <= 0) {
                Integer res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGQty.getAutomaticWeldingPaoSql(),
                        qty,
                        new UserData().getUserIDData(),
                        screenType.getID());
//                if (res00 == 0)
//                    throw new RuntimeException("修改在制品库存不足!");
                qty = new BigDecimal("0");
            } else {
                Integer res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGQty.getAutomaticWeldingPaoSql(),
                        screenType.getTUBENUM(),
                        new UserData().getUserIDData(),
                        screenType.getID());
//                if (res00 == 0)
//                    throw new RuntimeException("修改在制品库存不足!");
                qty = qty.subtract(screenType.getTUBENUM());
            }
        }
    }

    private void updateJCQty(Connection conn, BigDecimal qty, SmallScreenTypeVo vo) {
        List<SmallScreenType> screenTypes = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingPaoSql.selectJCQty.getAutomaticWeldingPaoSql(),
                vo.getDetail().getMOMJOBNUMBER(),
                vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
                vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
//                "",
                vo.getDetail().getMOMBLANKINGLENGTH()
        );
        if (screenTypes == null || screenTypes.size() == 0)
            throw new RuntimeException("在制品不足!");
        for (SmallScreenType screenType : screenTypes) {
            if (qty.compareTo(new BigDecimal("0")) == 0)
                break;
            if (qty.compareTo(screenType.getTUBENUM()) <= 0) {
                Integer res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGQty.getAutomaticWeldingPaoSql(),
                        qty,
                        new UserData().getUserIDData(),
                        screenType.getID());
                if (res00 == 0)
                    throw new RuntimeException("修改在制品库存不足!");
                qty = new BigDecimal("0");
            } else {
                Integer res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGQty.getAutomaticWeldingPaoSql(),
                        screenType.getTUBENUM(),
                        new UserData().getUserIDData(),
                        screenType.getID());
                if (res00 == 0)
                    throw new RuntimeException("修改在制品库存不足!");
                qty = qty.subtract(screenType.getTUBENUM());
            }
        }
    }

    private void returnUpdateZGQty(Connection conn, AutomaticWeldPaoDetail detail, String specifications, BigDecimal qty) {

        SmallScreenType screenType = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingPaoSql.selectZGQty.getAutomaticWeldingPaoSql(),
                detail.getMOMJOBNUMBER(),
//                detail.getMOMPARTSDRAWINGNUMBER(),
                specifications == null ? null : specifications.split("/")[1],
                specifications == null ? null : specifications.split("/")[0],
                detail.getTUBELENGTH()
        );
        Integer res00 = 1;
        if (qty.compareTo(new BigDecimal("0")) > 0) {
            if (screenType == null) {
                res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.insertZZP.getAutomaticWeldingPaoSql(),
                        UUID.randomUUID().toString(),
                        detail.getMOMPARTSDRAWINGNUMBER(),
                        "0",
                        detail.getMOMJOBNUMBER(),
                        detail.getTUBELENGTH(),
                        specifications == null ? null : specifications.split("/")[1],
                        "1",
                        qty,
                        detail.getMOMCOMPONENTDRAWINGNO(),
                        "切管",
                        "",
                        specifications == null ? null : specifications.split("/")[0],
                        new UserData().getSysIDData(),
                        new UserData().getUserData(),
                        "",
                        "",
                        detail.getTUBENUM(),
                        "");
            } else {
                res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGAddQty.getAutomaticWeldingPaoSql(),
                        qty,
                        new UserData().getUserIDData(),
                        screenType.getID());
            }
            if (res00 == 0)
                throw new RuntimeException("修改在制品库存失败!");
        }

    }

    private void returnUpdateJCQty(Connection conn, List<Order> count, AutomaticWeldPaoDetail detail, String specifications) {
//        SmallScreenType screenType = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingPaoSql.selectJCQty.getAutomaticWeldingPaoSql(),
//                detail.getMOMJOBNUMBER(),
//                detail.getMOMCOMPONENTDRAWINGNO(),
//                detail.getMOMPARTSDRAWINGNUMBER(),
//                specifications == null ? null : specifications.split("/")[1],
//                specifications == null ? null : specifications.split("/")[0],
//                "",
//                detail.getTUBELENGTH()
//        );
//        Integer res00 = 1;
//        if(count!=null&&count.size()>0&&new BigDecimal(count.size()).compareTo(detail.getTUBENUM())<=0)
//            if (screenType == null) {
//                res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.insertZZP.getAutomaticWeldingPaoSql(),
//                        UUID.randomUUID().toString(),
//                        detail.getMOMPARTSDRAWINGNUMBER(),
//                        "0",
//                        detail.getMOMJOBNUMBER(),
//                        detail.getTUBELENGTH(),
//                        specifications == null ? null : specifications.split("/")[1],
//                        "1",
//                        count,
//                        detail.getMOMCOMPONENTDRAWINGNO(),
//                        "机焊后管圈",
//                        "",
//                        specifications == null ? null : specifications.split("/")[0],
//                        new UserData().getSysIDData(),
//                        new UserData().getUserData(),
//                        "",
//                        "",
//                        detail.getTUBENUM(),
//                        "");
//            } else {
        if (count != null)
            for (int i = 0; i < count.size(); i++) {
                Integer res00 = jdbcutils.update(conn, AutomaticWeldingPaoSql.subZGAddQty.getAutomaticWeldingPaoSql(),
                        new UserData().getUserIDData(),
                        count.get(i).getID());
                if (res00 == 0)
                    throw new RuntimeException("修改在制品库存失败!");
            }
    }

    //修改订单
    private Order updateOrder(Connection conn, String id, Integer qty) {
        Order returnOrder = new Order();
        //查询零件分批id
        Order batId = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingPaoSql.selectCompOrderBatSql.getAutomaticWeldingPaoSql(), id);
        //修改零件分批订单
        Integer res = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderBatSql.getAutomaticWeldingPaoSql(),
                qty,
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                batId.getID());
        jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderBatStatusSql.getAutomaticWeldingPaoSql(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                batId.getID());
        if (res == 0)
            throw new RuntimeException("修改分批数据失败!");
        //查询派工单
        List<Order> disOrderId = jdbcutils.getForList(conn, Order.class, AutomaticWeldingPaoSql.selectDisOrderSql.getAutomaticWeldingPaoSql(), batId.getID());
        if (disOrderId == null || disOrderId.size() == 0)
            throw new RuntimeException("零件订单id:" + id + "未找到派工单!");
        //修改派工单订单
        List<String> pIds = new ArrayList<>();
        List<String> mIds = new ArrayList<>();
        for (Order order : disOrderId) {
            pIds.add(order.getID());
            Integer res1 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderSql.getAutomaticWeldingPaoSql(),
                    qty,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    order.getID());
            //派工单订单状态
            jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderStatusSql.getAutomaticWeldingPaoSql(),
                    order.getID());
            //查询派工单明细订单
            Order disOrderDetailId = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingPaoSql.selectDisOrderDetailSql.getAutomaticWeldingPaoSql(), order.getID());
            if (disOrderDetailId == null)
                throw new RuntimeException("零件订单id:" + id + "未找到派工单明细!");
            mIds.add(disOrderDetailId.getID());
            //修改派工单明细订单
            Integer res2 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderDetailSql.getAutomaticWeldingPaoSql(),
                    qty,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    disOrderDetailId.getID());
            //修改派工单明细状态
            jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderDetailStatusSql.getAutomaticWeldingPaoSql(),
                    disOrderDetailId.getID());
            if (res1 == 0 || res2 == 0) {
                returnOrder.setStatus(0);
            } else {
                returnOrder.setStatus(1);
                returnOrder.setDID(pIds);
                returnOrder.setMID(mIds);
            }
        }
        return returnOrder;
    }

    //修改成原始订单
    private Order returnOrder(Connection conn, String id, Integer compQty) {
        Order returnOrder = new Order();

        //修改零件分批订单
        Integer res = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderBatReturnSql.getAutomaticWeldingPaoSql(),
                compQty,
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                id);
        jdbcutils.update(conn, AutomaticWeldingPaoSql.updateCompOrderBatReturnStatusSql.getAutomaticWeldingPaoSql(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                id);
        if (res == 0)
            throw new RuntimeException("修改分批数据失败!");
        //查询派工单
        List<Order> disOrderId = jdbcutils.getForList(conn, Order.class, AutomaticWeldingPaoSql.selectDisOrderReturnSql.getAutomaticWeldingPaoSql(), id);
        if (disOrderId == null)
            throw new RuntimeException("零件订单id:" + id + "未找到派工单!");
        //修改派工单订单
        List<String> pIds = new ArrayList<>();
        List<String> mIds = new ArrayList<>();
        for (Order order : disOrderId) {
            pIds.add(order.getID());
            Integer res1 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderReturnSql.getAutomaticWeldingPaoSql(),
                    compQty,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    order.getID());
            //派工单订单状态
            jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderStatusReturnSql.getAutomaticWeldingPaoSql(),
                    order.getID());
            //查询派工单明细订单
            Order disOrderDetailId = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingPaoSql.selectDisOrderDetailReturnSql.getAutomaticWeldingPaoSql(), order.getID());
            if (disOrderDetailId == null)
                throw new RuntimeException("零件订单id:" + id + "未找到派工单明细!");
            mIds.add(disOrderDetailId.getID());
            //修改派工单明细订单
            Integer res2 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderDetailReturnSql.getAutomaticWeldingPaoSql(),
                    compQty,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    disOrderDetailId.getID());
            //修改派工单明细状态
            jdbcutils.update(conn, AutomaticWeldingPaoSql.updateDisOrderDetailStatusReturnSql.getAutomaticWeldingPaoSql(),
                    disOrderDetailId.getID());
            if (res1 == 0 || res2 == 0) {
                returnOrder.setStatus(0);
            } else
                returnOrder.setStatus(1);
        }
        return returnOrder;
    }

    //新增报工记录
    private String addBG(Connection conn, String id, List<String> userIds, Order order, Integer qty, String uId, String reportTime) throws Exception {

        for (int i = 0; i < order.getDID().size(); i++) {
            String pId = UUID.randomUUID().toString();
            Integer res = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateBG.getAutomaticWeldingPaoSql(),
                    pId,
                    order.getDID().get(i),
                    order.getMID().get(i),
                    qty,
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    reportTime,
                    id,
                    uId);
            if (res == 0)
                throw new RuntimeException("新增报工记录失败!");
            for (String userId : userIds) {
                Integer res1 = jdbcutils.update(conn, AutomaticWeldingPaoSql.updateBGMX.getAutomaticWeldingPaoSql(),
                        UUID.randomUUID().toString(),
                        pId,
                        qty,
                        new UserData().getUserData(),
                        new UserData().getNowTime().toString(),
                        "0",
                        userId);
                if (res1 == 0)
                    throw new RuntimeException("新增报工记录明细失败!");
            }
        }
        return uId;
    }

}

