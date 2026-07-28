package com.yuejun.springboot.lj.automaticWeldingSpelling.service.impl;


import com.alibaba.fastjson.JSONObject;
import com.yuejun.springboot.fgmjk.util.JDBCUtils;
import com.yuejun.springboot.fgmjk.util.StringUtils;
import com.yuejun.springboot.lj.automaticWeldingPao.entity.AutomaticWeldPaoDetail;
import com.yuejun.springboot.lj.automaticWeldingPao.sql.AutomaticWeldingPaoSql;
import com.yuejun.springboot.lj.automaticWeldingSpelling.entity.*;
import com.yuejun.springboot.lj.automaticWeldingSpelling.service.AutomaticWeldingSpellingService;
import com.yuejun.springboot.lj.automaticWeldingSpelling.sql.AutomaticWeldingSpellingSql;
import com.yuejun.springboot.lj.automaticWeldingSpelling.vo.AutomaticWeldSpellingVo;
import com.yuejun.springboot.lj.automaticWeldingSpelling.vo.SmallScreenTypeVo;
import com.yuejun.springboot.lj.entity.ExtensionData;
import com.yuejun.springboot.lj.machineWelding102.entity.Device;
import com.yuejun.springboot.lj.machineWelding102.entity.MachineWelding;
import com.yuejun.springboot.lj.machineWelding102.entity.MachineWeldingDetail;
import com.yuejun.springboot.lj.machineWelding102.entity.Spelling;
import com.yuejun.springboot.lj.machineWelding102.service.MachineWeldingService;
import com.yuejun.springboot.lj.machineWelding102.sql.MachineWeldingSql;
import com.yuejun.springboot.lj.machineWelding102.vo.MachineWeldingVo;
import com.yuejun.springboot.lj.machineWelding102.vo.QueryVo;
import com.yuejun.springboot.lj.service.impl.AutomaticWeldingDispatchingServiceImpl;
import com.yuejun.springboot.lj.service.impl.ExtensionPlanServiceImpl;
import com.yuejun.springboot.lj.vo.SaveVo;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import io.swagger.models.auth.In;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/3/12$
 * @see
 */
@Slf4j
@Service
public class AutomaticWeldingSpellingServiceImpl implements AutomaticWeldingSpellingService {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 首页
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getHomePageData(AutomaticWeldSpellingVo vo) {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
        JS.put("info", "获取首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<AutomaticWeldSpelling> data = jdbcutils.getForList(conn, AutomaticWeldSpelling.class, PublicDataSql.pageDataSql(AutomaticWeldingSpellingSql.conditionalQuerySqlNew(AutomaticWeldingSpellingSql.getHomePage.getAutomaticWeldingSpellingSql(), vo), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(AutomaticWeldingSpellingSql.conditionalQuerySqlNew(AutomaticWeldingSpellingSql.getHomePage.getAutomaticWeldingSpellingSql(), vo)));
            if (data != null) {
                data = data.stream().map(object -> {
                    AutomaticWeldSpelling detail = new AutomaticWeldSpelling();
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询拼屏首页数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 明细
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getDetailData(String id, String status) {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
        JS.put("info", "获取明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<AutomaticWeldSpellingDetail> data = new ArrayList<>();
            if (StringUtils.isNotEmpty(status) && status.equals("99")) {
                data = jdbcutils.getForList(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.getDetail.getAutomaticWeldingSpellingSql(), id);
            } else if (StringUtils.isNotEmpty(status)) {
                if (status.equals("0"))
                    data = jdbcutils.getForList(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.getDetail1.getAutomaticWeldingSpellingSql(), id);
                else if ((status.equals("1")))
                    data = jdbcutils.getForList(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.getDetail2.getAutomaticWeldingSpellingSql(), id);
            }
//            if (data != null) {
//                for (int i = 0; i < data.size(); i++) {
//                    AutomaticWeldSpellingDetail material = jdbcutils.getInstance(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.getMaterial.getAutomaticWeldingSpellingSql(),
//                            data.get(i).getMOMJOBNUMBER(),
//                            data.get(i).getMOMCOMPONENTDRAWINGNO(),
//                            data.get(i).getMOMPARTSDRAWINGNUMBER(),
//                            data.get(i).getTUBELENGTH());
//                    data.get(i).setSPECIFICATIONS(material.getSPECIFICATIONS());
//                }
//                data = data.stream().map(object -> {
//                    AutomaticWeldSpellingDetail detail = new AutomaticWeldSpellingDetail();
//                    BeanUtils.copyProperties(object, detail);
//                    if (detail.getSTATUS() == null)
//                        detail.setSTATUS("0");
//                    return detail;
//                }).collect(Collectors.toList());
//            }
//          data = data.stream().map(object -> {
//                AutomaticWeldSpelling detail = new AutomaticWeldSpelling();
//                BeanUtils.copyProperties(object, detail);
//                return detail;
//            }).collect(Collectors.toList());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询拼屏明细数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 拼法
     *
     * @param detail
     * @return
     */
    @Override
    public JSONObject getSpellingData(AutomaticWeldSpellingDetail detail) {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
        JS.put("info", "获取拼法数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //小屏形式
            List<SmallScreenType> smallScreenTypes = new ArrayList<>();
            if (StringUtils.isNotEmpty(detail.getMOMSPLICINGSCREENGROUP())) {
                smallScreenTypes = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.getSpellingData.getAutomaticWeldingSpellingSql(),
                        detail.getMOMSPLICINGSCREENGROUP(),
                        detail.getEID());
            } else {
                smallScreenTypes = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.getSpellingData1.getAutomaticWeldingSpellingSql(),
                        detail.getEID()
                );
            }
            if (smallScreenTypes != null && smallScreenTypes.size() > 0) {
                for (int i = 0; i < smallScreenTypes.size(); i++) {
                    //简图
                    Diagrams diagrams = jdbcutils.getInstance(conn, Diagrams.class, AutomaticWeldingSpellingSql.getDiagramsData.getAutomaticWeldingSpellingSql(),
                            detail.getMOMJOBNUMBER(),
                            detail.getMOMPARTSDRAWINGNUMBER(),
                            detail.getMOMCOMPONENTDRAWINGNO(),
                            smallScreenTypes.get(i).getTUBELENGTH());
                    smallScreenTypes.get(i).setDIAGRAMS(diagrams);
                }
            }

            //排序
            // smallScreenTypes = smallScreenTypes.stream().sorted((a, b) -> new BigDecimal(a.getSEQUENCE()).compareTo(new BigDecimal(b.getSEQUENCE()))).collect(Collectors.toList());
            if (smallScreenTypes != null && smallScreenTypes.size() > 0) {
                smallScreenTypes = smallScreenTypes.stream().map(object -> {
                    SmallScreenType screenType = new SmallScreenType();
                    BeanUtils.copyProperties(object, screenType);
                    screenType.setJID(detail.getID());
                    if (screenType.getDIAGRAMS() == null) {
                        screenType.setDIAGRAMS(null);
                    }
                    return screenType;
                }).collect(Collectors.toList());
            }
            JS.put("smallScreenTypes", smallScreenTypes == null ? new ArrayList<>() : smallScreenTypes);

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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询拼屏拼法数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }


//    @Override
//    public JSONObject getSpellingData(String id) {
//        JSONObject JS = new JSONObject();
//        JS.put("info", "获取拼法数据成功!");
//        JS.put("status", 200);
//        Connection conn = null;
//        try {
//            conn = jdbcutils.getConnection();
//            conn.setAutoCommit(false);
//            //小屏形式
//            List<SmallScreenType> smallScreenTypes = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.getSpellingData.getAutomaticWeldingSpellingSql(), id);
//            //简图
//            Diagrams diagrams = jdbcutils.getInstance(conn, Diagrams.class, AutomaticWeldingSpellingSql.getDiagramsData.getAutomaticWeldingSpellingSql(), id);
//            //排序
//            // smallScreenTypes = smallScreenTypes.stream().sorted((a, b) -> new BigDecimal(a.getSEQUENCE()).compareTo(new BigDecimal(b.getSEQUENCE()))).collect(Collectors.toList());
//            if (smallScreenTypes == null || diagrams == null) {
//                JS.put("info", "获取拼法数据失败!");
//                JS.put("status", 510);
//            }
//            JS.put("smallScreenTypes", smallScreenTypes == null ? new ArrayList<>() : smallScreenTypes);
//            JS.put("diagrams", diagrams);
//            conn.commit();
//        } catch (Exception e) {
//            //异常时数据回滚
//            jdbcutils.dataRollback(conn);
//            e.printStackTrace();
//            if (e.getLocalizedMessage() == null) {
//                JS.put("info", "空指针异常!");
//            } else
//                JS.put("info", e.getLocalizedMessage());
//            JS.put("status", 510);
//        } finally {
//            jdbcutils.closeResource(conn, null, null);
//        }
//        return JS;
//    }

    /**
     * 报工
     *
     * @param vo
     * @return
     */
    @Override

    public JSONObject saveData(SmallScreenTypeVo vo) {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (vo == null || vo.getSmallScreenTypes().size() == 0) {
                throw new RuntimeException("未选择数据,请重新报工!");
            }
            //将当前登录人放入人员数组中
            vo.getUserIds().add(new UserData().getUserIDData());
            //顺序号集合
            List<String> distinctSX = vo.getSmallScreenTypes().stream().map(SmallScreenType::getSEQUENCE).collect(Collectors.toList());
            List<String> distinctSX1 = vo.getSmallScreenTypes().stream().map(SmallScreenType::getSEQUENCE).distinct().collect(Collectors.toList());
            List<SmallScreenType> smallScreenTypes = vo.getSmallScreenTypes();
            String planId = smallScreenTypes.get(0).getJID();
            String planIdStr = planId + ",";
            String spelling = "";
            String nos = "";


            BigDecimal screenMeters=new BigDecimal("0");
            Integer spellNum=0;
            String compIds = smallScreenTypes.get(0).getCOMPIDS();
            Map<String, Map<String, String>> noMap = new HashMap<>();
            List<String> hasIds = new ArrayList<>();
            String ids = "";
            //序列号str
            for (int j = 0; j < distinctSX.size(); j++) {
                if (!nos.contains(distinctSX.get(j)))
                    nos += distinctSX.get(j) + "+";
            }


                //计算屏米数以及拼的次数
                BigDecimal minLength=smallScreenTypes.get(0).getTUBELENGTH();
                for (int i = 1; i < smallScreenTypes.size(); i++) {
                    if(smallScreenTypes.get(i).getSEQUENCE().equals("-1")&&StringUtils.isEmpty(smallScreenTypes.get(i).getCOMPIDS())){
                        screenMeters=screenMeters.add(minLength.multiply(new BigDecimal("1")));
                        spellNum++;
                    } else if(StringUtils.isEmpty(compIds)||!compIds.equals(smallScreenTypes.get(i).getCOMPIDS())){
                        compIds=smallScreenTypes.get(i).getCOMPIDS();
                        if(minLength.compareTo(smallScreenTypes.get(i).getTUBELENGTH())==1){
                            minLength=smallScreenTypes.get(i).getTUBELENGTH();
                        }
                       screenMeters=screenMeters.add(minLength.multiply(new BigDecimal("1")));
                        minLength=smallScreenTypes.get(i).getTUBELENGTH();
                        spellNum++;
                    }
                }


            Integer count = 0;

            for (SmallScreenType type : smallScreenTypes) {
//                if(StringUtils.isNotEmpty(compIds)&&StringUtils.isNotEmpty(type.getCOMPIDS())){
//                  if(hasNos.equals("")){
//                      hasNos+="(";
//                  }
//                  if(compIds.equals(type.getCOMPIDS())){
//                      if(count<smallScreenTypes.size()-1) {
//                          hasNos += type.getTUBENUM() + "+";
//                          if(minLength.compareTo(type.getTUBELENGTH())==1)
//                              minLength=type.getTUBELENGTH();
//                      }else {
//                          hasNos += type.getTUBENUM() + ")+";
//                      }
//                  }else {
//                          hasNos = hasNos.substring(0, hasNos.length() - 1);
//                          if (StringUtils.isNotEmpty(type.getCOMPIDS()))
//                              hasNos += ")+(" + type.getTUBENUM() + "+";
//                          else
//                              hasNos += ")+" + type.getTUBENUM() + "+";
//                      if(minLength.compareTo(type.getTUBELENGTH())==1)
//                          minLength=type.getTUBELENGTH();
//                      screenMeters = screenMeters.add(minLength);
//                      spellNum++;
//                  }
//
//                }else {
//                    if(minLength.compareTo(type.getTUBELENGTH())==1)
//                        minLength=type.getTUBELENGTH();
//                    if(spellNum>0)
//                    screenMeters = screenMeters.add(minLength);
//                    hasNos+=type.getTUBENUM()+"+";
//                    spellNum++;
//
//                }
//                compIds= type.getCOMPIDS();


                if (type.getISGROUPSCREEN() != null && type.getISGROUPSCREEN().contains(planId)) {
                    count++;
                    hasIds.add(type.getID());
                }
                if (StringUtils.isNotEmpty(type.getCOMPIDS()))
                    if (!noMap.containsKey(type.getCOMPIDS())) {
                        Map<String, String> map = new HashMap<>();
                        if (!map.containsKey(type.getSEQUENCE())) {
                            map.put(type.getSEQUENCE(), type.getTUBENUM().toString());
                        } else
                            map.put(type.getSEQUENCE(), map.get(type.getSEQUENCE()) + "+" + type.getTUBENUM());
                        noMap.put(type.getCOMPIDS(), map);
                    } else {
                        if (!noMap.get(type.getCOMPIDS()).containsKey(type.getSEQUENCE())) {
                            String str = "";
                            String value = "";
                            for (Map.Entry<String, String> s : noMap.get(type.getCOMPIDS()).entrySet()) {
                                if(!s.getKey().contains(type.getSEQUENCE()))
                                str = s.getKey() + "+" + type.getSEQUENCE();
                                else
                                str = s.getKey();
                                value = s.getValue() + "+" + type.getTUBENUM();
                            }
                            Map<String, String> map = new HashMap<>();
                            map.put(str, value);
                            noMap.put(type.getCOMPIDS(), map);
                        } else {
                            String str = "";
                            String value = "";
                            for (Map.Entry<String, String> s : noMap.get(type.getCOMPIDS()).entrySet()) {
                                str = s.getKey();
                                value = s.getValue() + "+" + type.getTUBENUM();
                            }
                            Map<String, String> map = new HashMap<>();
                            map.put(str, value);
                            noMap.put(type.getCOMPIDS(), map);
                        }
                    }
                ids += type.getID() + ",";
                spelling += type.getTUBENUM() + "+";
            }
//            hasNos=hasNos.substring(0,hasNos.length()-1);
            nos = nos.substring(0, nos.length() - 1);
            spelling = spelling.substring(0, spelling.length() - 1);
            for (SmallScreenType type : smallScreenTypes) {
                int number = 0;
                for (int j = 0; j < distinctSX.size(); j++) {
                    if (type.getSEQUENCE().equals(distinctSX.get(j)))
                        number++;
                }
                if (number > 1 && type.getISGROUPSCREEN() == null && distinctSX1.size() > 1) {
                    throw new RuntimeException("相同顺序拼屏未拼完,请检查后重新报工!");
                }
                if (count == 0) {//都没有计划id1
                    if (number > 1) {
                        Integer res1 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateCompOrderStatusSql1.getAutomaticWeldingSpellingSql(),
                                new UserData().getUserData(),
                                new UserData().getNowTime().toString(),
                                planIdStr,
                                ids,
                                type.getID());
                        if (res1 == 0)
                            throw new RuntimeException("零件订单id:" + type.getID() + "不存在!");
                    }

                }
                if ((count > 0 && count < smallScreenTypes.size()) || (count == 0 && number == 1)) {//计划id1与没有计划id拼接
                    Integer res1 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateCompOrderStatusSql2.getAutomaticWeldingSpellingSql(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            planIdStr,
                            planIdStr,
                            ids,
                            type.getID());
                    if (res1 == 0)
                        throw new RuntimeException("零件订单id:" + type.getID() + "不存在!");
                } else if (count == smallScreenTypes.size()) {
                    Integer res1 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateCompOrderStatusSql.getAutomaticWeldingSpellingSql(),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString(),
                            planIdStr,
                            ids,
                            type.getID());
                    if (res1 == 0)
                        throw new RuntimeException("零件订单id:" + type.getID() + "不存在!");
                }
            }
            addBG(conn, planId, vo.getUserIds(), ids, spelling, nos,screenMeters.toString(),spellNum.toString());
            //修改计划状态为1
            jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateJHReturnById.getAutomaticWeldingSpellingSql(), planId);
            Order order = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.getCompParentId.getAutomaticWeldingSpellingSql(), planId);
            if (order==null) {
                throw new RuntimeException("通过计划id:" + planId + "未找到分批订单信息,请查看计划id是否正确!");
            }
            List<SmallScreenType> list = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.getCompsCount.getAutomaticWeldingSpellingSql(), order.getID());
            if (list != null && list.size() == 1) {
                if (StringUtils.isNotEmpty(list.get(0).getCOMPIDS())) {
                    String[] idstr = list.get(0).getCOMPIDS().split(",");
                    Integer count1 = 0;
                    for (String s : idstr) {
                        if (StringUtils.isNotEmpty(s))
                            count1++;
                    }
                    if (count1 == list.get(0).getQTY().intValue()) {
                        Order res2 = updateOrder(conn, order.getBID(), planId);
                        //修改计划表
                        Integer res001 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateJHById.getAutomaticWeldingSpellingSql(),
                                planId);
                        if (res001 == 0 || res2.getStatus() == 0)
                            throw new RuntimeException("报工失败!");
                    }
                }
            }
//                    beforeIdMap.put(orders.get(0).getID(), "1");
//
//                if (StringUtils.isNotEmpty(orders.get(0).getISGROUPSCREEN()) && StringUtils.isNotEmpty(orders.get(0).getISGROUPSCREEN1()))
//                    if (orders.size() == 1 && orders.get(0).getISGROUPSCREEN().contains(planId) && orders.get(0).getISGROUPSCREEN1().contains(planId)) {
//                        Order order = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.getCompsIds.getAutomaticWeldingSpellingSql(), planId);
//                        for (Order o : compBatchIds) {
//                            if (o.getID().equals(order.getBID())) {
//                                //修改零件分批、派工单、明细
//                                Order res2 = updateOrder(conn, orders.get(0).getID());

//                                if (res2.getStatus() == 0)
//                                    throw new RuntimeException("修改次大屏派工单数据失败!");
//                            }
//                        }
//                    }
            for (int i = 0; i < smallScreenTypes.size(); i++) {
                if (StringUtils.isEmpty(smallScreenTypes.get(i).getCOMPIDS())) {
                    SmallScreenType qty = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.selectXPZZP.getAutomaticWeldingSpellingSql(),
                            vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                            vo.getDetail().getMOMJOBNUMBER(),
                            vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
//                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
//                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                            smallScreenTypes.get(i).getTUBENUM(),
                            smallScreenTypes.get(i).getTUBELENGTH());
                    SmallScreenType qtyNoComp = null;
                    if (qty == null) {
                        qtyNoComp = jdbcutils.getInstance(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.selectXPZZPNoComp.getAutomaticWeldingSpellingSql(),
                                vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                                vo.getDetail().getMOMJOBNUMBER(),
//                                vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
//                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
//                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                                smallScreenTypes.get(i).getTUBENUM(),
                                smallScreenTypes.get(i).getTUBELENGTH());
//                        if (qtyNoComp == null)
//                            throw new RuntimeException("在制品库存不足!");
                    }
                    if (qty != null || qtyNoComp != null) {
                        Integer res0 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateZZPById.getAutomaticWeldingSpellingSql(),
                                new UserData().getUserData(),
                                qty == null ? qtyNoComp.getID() : qty.getID());
                        if (res0 == 0)
                            throw new RuntimeException("修改在制品数据失败!");
                    }
                }
            }
            //减在制品库存
            for (Map.Entry<String, Map<String, String>> no : noMap.entrySet()) {
                for (Map.Entry<String, String> s : no.getValue().entrySet()) {
                    List<SmallScreenType> qty = new ArrayList<>();
                    qty = jdbcutils.getForList(conn, SmallScreenType.class,
                            AutomaticWeldingSpellingSql.selectCDPZZP.getAutomaticWeldingSpellingSql(),
                            vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                            vo.getDetail().getMOMJOBNUMBER(),
                            vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
//                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
//                            vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                            s.getKey(),
                            s.getValue().length()
                    );

                    String updateId = getXBKId(qty, s.getValue());
                    if (StringUtils.isEmpty(updateId)) {
//                        throw new RuntimeException("在制品库存不足");
                    }
                    else {
                        Integer res0 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateZZPById.getAutomaticWeldingSpellingSql(),
                                new UserData().getUserData(),
                                updateId);
//                        if (res0 == 0)
//                            throw new RuntimeException("修改在制品数据失败!");
                    }
                }
            }
            //新增在制品
            Integer res0 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.insertZZP.getAutomaticWeldingSpellingSql(),
                    UUID.randomUUID().toString(),
                    vo.getDetail().getMOMPARTSDRAWINGNUMBER(),
                    "0",
                    vo.getDetail().getMOMJOBNUMBER(),
                    0,
                    vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[1],
                    "1",
                    1,
                    vo.getDetail().getMOMCOMPONENTDRAWINGNO(),
                    "自动焊",
                    spelling,
                    vo.getDetail().getSPECIFICATIONS() == null ? null : vo.getDetail().getSPECIFICATIONS().split("/")[0],
                    new UserData().getSysIDData(),
                    new UserData().getUserData(),
                    nos,
                    "次大屏",
                    ""
            );
            if (res0 == 0)
                throw new RuntimeException("新增在制品失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>拼屏报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    private String getXBKId(List<SmallScreenType> t, String s) {
        String updateId = "";
        for (SmallScreenType sm : t) {
            Map<String, Integer> map = new HashMap<>();
            Map<String, Integer> map1 = new HashMap<>();
            String[] strs = sm.getMOMSCREENSPLICINGFORM().split("\\+");
            for (String s1 : strs) {
                if (!map.containsKey(s1)) {
                    map.put(s1, 1);
                } else if (map.containsKey(s1)) {
                    map.put(s1, map.get(s1) + 1);
                }
            }
            String[] strNo = s.split("\\+");
            for (String nStr : strNo) {
                if (!map1.containsKey(nStr)) {
                    map1.put(nStr, 1);
                } else if (map1.containsKey(nStr)) {
                    map1.put(nStr, map1.get(nStr) + 1);
                }
            }
            if (map.size() != map1.size()) {
                continue;
            } else {
                Integer countNo = 0;
                for (Map.Entry<String, Integer> ma : map.entrySet()) {
                    if (map1.containsKey(ma.getKey())) {
                        if (map1.get(ma.getKey()) != ma.getValue()) {
                            countNo = 0;
                        } else {
                            countNo++;
                        }
                    }
                }
                if (countNo == map.size()) {
                    updateId = sm.getID();
                    break;
                }
            }
        }
        return updateId;
    }

    /**
     * 报工记录
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getBGData(String id) {
        com.alibaba.fastjson.JSONObject JS = new com.alibaba.fastjson.JSONObject();
        JS.put("info", "获取报工数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ReportingRecords> records = jdbcutils.getForList(conn, ReportingRecords.class, AutomaticWeldingSpellingSql.selectBGJL.getAutomaticWeldingSpellingSql(), id);
            if (records == null || records.size() == 0) {
                JS.put("info", "获取报工数据失败!");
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询拼屏报工数据结束");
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
        com.alibaba.fastjson.JSONObject JS = new JSONObject();
        JS.put("info", "获取报工数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            BigDecimal status = jdbcutils.getValue(conn, AutomaticWeldingSpellingSql.selectStatus.getAutomaticWeldingSpellingSql(), records.getID());
            if (status.compareTo(new BigDecimal("2")) == 0) {
                Order order = returnOrder(conn, records.getID());
                if (order.getStatus() == 0)
                    throw new RuntimeException("报工失败!");
            }
            //修改计划状态为1
            jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateJHReturnById.getAutomaticWeldingSpellingSql(), records.getID());

            ReportingRecords records1 = jdbcutils.getInstance(conn, ReportingRecords.class, AutomaticWeldingSpellingSql.selectBGJLFirst.getAutomaticWeldingSpellingSql(),
                    records.getID(),
                    records.getBID(),
                    records.getCOMPIDS(),
                    records.getREPORTTIME());
            String[] ids = records.getCOMPIDS().substring(0, records.getCOMPIDS().length() - 1).split(",");
            for (String id : ids) {
                AutomaticWeldSpellingDetail data = jdbcutils.getInstance(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.getCompDataByJHId.getAutomaticWeldingSpellingSql(), id);
                String pid = records.getID() + ",";
                String cid = id + ",";
                if (records1 == null || !records1.getCOMPIDS().contains(id)) {
                    Integer res = jdbcutils.update(conn, AutomaticWeldingSpellingSql.replace.getAutomaticWeldingSpellingSql(),
                            pid,
                            pid,
                            cid,
                            id);
                    if (res == 0) {
                        throw new RuntimeException("撤销失败!");
                    }
                    Order order1 = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.selectReturnXPZZP.getAutomaticWeldingSpellingSql(),
                            data.getMOMPARTSDRAWINGNUMBER(),
                            data.getMOMJOBNUMBER(),
                            data.getMOMCOMPONENTDRAWINGNO(),
                            data.getTUBENUM(),
                            data.getTUBELENGTH());
                    Integer res0 = 1;
                    Order order2 = null;
                    if (order1 == null) {
                        order2 = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.selectReturnXPZZPNoComp.getAutomaticWeldingSpellingSql(),
                                data.getMOMPARTSDRAWINGNUMBER(),
                                data.getMOMJOBNUMBER(),
                                data.getTUBENUM(),
                                data.getTUBELENGTH());
                        if (order2 != null) {

                        }
                    }
                    if (order1 != null || order2 != null) {
                        res0 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateZZPReturnById.getAutomaticWeldingSpellingSql(),
                                new UserData().getUserData(),
                                order1 == null ? order2.getID() : order1.getID());
                    }
                    if (res0 == 0)
                        throw new RuntimeException("修改在制品数据失败!");
                    Integer res11 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateCompOrderReturnSql.getAutomaticWeldingSpellingSql(), id);
                    if (res11 == 0)
                        throw new RuntimeException("撤销失败!");
                }
            }
            //修改线边库库存
            AutomaticWeldSpellingDetail data = jdbcutils.getInstance(conn, AutomaticWeldSpellingDetail.class, AutomaticWeldingSpellingSql.getCompDataByJHId.getAutomaticWeldingSpellingSql(), ids[0]);
            List<SmallScreenType> order2 = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.selectCDPZZP.getAutomaticWeldingSpellingSql(),
                    data.getMOMPARTSDRAWINGNUMBER(),
                    data.getMOMJOBNUMBER(),
                    data.getMOMCOMPONENTDRAWINGNO(),
                    records.getNOS(),
                    records.getSPELLINGS().length());
            String updateId = getXBKId(order2, records.getSPELLINGS());
            if (StringUtils.isEmpty(updateId))
                throw new RuntimeException("在制品库存不足!");
            Integer res01 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateZZPById.getAutomaticWeldingSpellingSql(),
                    new UserData().getUserData(),
                    updateId);
            if (records1 != null) {
                List<SmallScreenType> order1 = jdbcutils.getForList(conn, SmallScreenType.class, AutomaticWeldingSpellingSql.selectCDPZZP.getAutomaticWeldingSpellingSql(),
                        data.getMOMPARTSDRAWINGNUMBER(),
                        data.getMOMJOBNUMBER(),
                        data.getMOMCOMPONENTDRAWINGNO(),
                        records1.getNOS(),
                        records1.getSPELLINGS().length());
                String updateId1 = getXBKId(order1, records1.getSPELLINGS());
                Integer res0 = 1;
                if (StringUtils.isEmpty(updateId1)) {
                    //新增在制品
                    res0 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.insertZZP.getAutomaticWeldingSpellingSql(),
                            UUID.randomUUID().toString(),
                            data.getMOMPARTSDRAWINGNUMBER(),
                            "0",
                            data.getMOMJOBNUMBER(),
                            0,
                            data.getSPECIFICATIONS() == null ? null : data.getSPECIFICATIONS().split("/")[1],
                            "1",
                            1,
                            data.getMOMCOMPONENTDRAWINGNO(),
                            "自动焊",
                            records1.getSPELLINGS(),
                            data.getSPECIFICATIONS() == null ? null : data.getSPECIFICATIONS().split("/")[0],
                            new UserData().getSysIDData(),
                            new UserData().getUserData(),
                            records1.getNOS(),
                            "次大屏",
                            ""
                    );

                } else {
                    res0 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateZZPReturnById.getAutomaticWeldingSpellingSql(),
                            new UserData().getUserData(),
                            updateId1);
                }
                if (res0 == 0 || res01 == 0)
                    throw new RuntimeException("修改在制品数据失败!");
            }
            //删除报工记录
            Integer res11 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.deleteBGJL.getAutomaticWeldingSpellingSql(), records.getID(), records.getBID());
            if (res11 == 0) {
                throw new RuntimeException("撤销失败!");
            }

            List<ReportingRecords> recordsBG = jdbcutils.getForList(conn, ReportingRecords.class, AutomaticWeldingSpellingSql.selectBGJL.getAutomaticWeldingSpellingSql(), records.getID());
            if (recordsBG == null || recordsBG.size() == 0) {
                jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateJHReturnStatusById.getAutomaticWeldingSpellingSql(), records.getID());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>拼屏撤销数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject Completion(String jid) {
        log.info(">>>>>>>>>>>>>>>>>>>>>>请求完工接口开始");
        JSONObject JS = new JSONObject();
        JS.put("info", "完工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateJHStatusSql.getAutomaticWeldingSpellingSql(), new UserData().getUserData(), new UserData().getNowTime().toString(), jid);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>请求完工接口结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    //修改订单
    private Order updateOrder(Connection conn, String id, String planId) {
        Order returnOrder = new Order();
        //修改零件分批订单
        Integer res = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateCompOrderBatSql.getAutomaticWeldingSpellingSql(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                id);
        //查询派工单
        List<Order> disOrderId = jdbcutils.getForList(conn, Order.class, AutomaticWeldingSpellingSql.selectDisOrderSql.getAutomaticWeldingSpellingSql(), id);
        if (disOrderId == null || disOrderId.size() == 0)
            throw new RuntimeException("零件订单id:" + id + "未找到派工单!");
        //修改派工单订单
        List<String> pIds = new ArrayList<>();
        List<String> mIds = new ArrayList<>();
        for (Order order : disOrderId) {
            pIds.add(order.getID());
            Integer res1 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderSql.getAutomaticWeldingSpellingSql(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    order.getID());
            //派工单订单状态
//            Integer res11 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderStatusSql.getAutomaticWeldingSpellingSql(),
//                    order.getID());
            //查询派工单明细订单
            Order disOrderDetailId = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.selectDisOrderDetailSql.getAutomaticWeldingSpellingSql(), order.getID(), planId);
            if (disOrderDetailId == null)
                throw new RuntimeException("零件订单id:" + id + "未找到派工单明细!");
            mIds.add(disOrderDetailId.getID());
            //修改派工单明细订单
            Integer res2 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderDetailSql.getAutomaticWeldingSpellingSql(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    disOrderDetailId.getID());
            //修改派工单明细状态
            Integer res22 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderDetailStatusSql.getAutomaticWeldingSpellingSql(),
                    disOrderDetailId.getID());
            if (res1 == 0 || res2 == 0 || res22 == 0) {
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
    private Order returnOrder(Connection conn, String id) {
        Order returnOrder = new Order();
        Order order1 = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.getCompsIds.getAutomaticWeldingSpellingSql(), id);
        //修改零件分批订单
        jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateCompOrderBatReturnSql.getAutomaticWeldingSpellingSql(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                order1.getBID());
        //查询派工单
        List<Order> disOrderId = jdbcutils.getForList(conn, Order.class, AutomaticWeldingSpellingSql.selectDisOrderReturnSql.getAutomaticWeldingSpellingSql(), order1.getBID());
        if (disOrderId == null || disOrderId.size() == 0)
            throw new RuntimeException("分批订单id:" + id + "未找到派工单!");
        //修改派工单订单
        List<String> pIds = new ArrayList<>();
        List<String> mIds = new ArrayList<>();
        for (Order order : disOrderId) {
            pIds.add(order.getID());
            Integer res1 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderReturnSql.getAutomaticWeldingSpellingSql(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    order.getID());
            //派工单订单状态
            Integer res11 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderStatusReturnSql.getAutomaticWeldingSpellingSql(),
                    order.getID());
            //查询派工单明细订单
            Order disOrderDetailId = jdbcutils.getInstance(conn, Order.class, AutomaticWeldingSpellingSql.selectDisOrderDetailReturnSql.getAutomaticWeldingSpellingSql(), order.getID(), id);
            if (disOrderDetailId == null)
                throw new RuntimeException("零件订单id:" + id + "未找到派工单明细!");
            mIds.add(disOrderDetailId.getID());
            //修改派工单明细订单
            Integer res2 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderDetailReturnSql.getAutomaticWeldingSpellingSql(),
                    new UserData().getUserData(),
                    new UserData().getNowTime().toString(),
                    disOrderDetailId.getID());
            //修改派工单明细状态
            Integer res22 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateDisOrderDetailStatusReturnSql.getAutomaticWeldingSpellingSql(),
                    disOrderDetailId.getID());
            if (res1 == 0 || res2 == 0 || res11 == 0 || res22 == 0) {
                returnOrder.setStatus(0);
            } else {
                returnOrder.setStatus(1);
                returnOrder.setDID(pIds);
                returnOrder.setMID(mIds);
            }
        }
        return returnOrder;
    }

    //新增报工记录
    private void addBG(Connection conn, String id, List<String> userIds, String ids, String spelling, String nos,String screenMeters,String spellNum) {
        String uId = UUID.randomUUID().toString();
        String pId = UUID.randomUUID().toString();
        Integer res = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateBG.getAutomaticWeldingSpellingSql(),
                pId,
//                    order.getDID().get(i),
//                    order.getMID().get(i),
                1,
                new UserData().getUserIDData(),
                new UserData().getNowTime().toString(),
                "0",
                new UserData().getNowTime().toString(),
                id,
                uId,
                ids,
                spelling,
                nos,
                spellNum,
                screenMeters);
        if (res == 0)
            throw new RuntimeException("新增报工记录失败!");
        for (String userId : userIds) {
            Integer res1 = jdbcutils.update(conn, AutomaticWeldingSpellingSql.updateBGMX.getAutomaticWeldingSpellingSql(),
                    UUID.randomUUID().toString(),
                    pId,
                    "1",
                    new UserData().getUserIDData(),
                    new UserData().getNowTime().toString(),
                    "0",
                    userId);
            if (res1 == 0)
                throw new RuntimeException("新增报工记录失败!");
        }
    }
}

