package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.service.impl;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.ExtensionData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.service.impl.ExtensionServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo.SaveVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.service.ExtensionPlan103Service;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.sql.ExtensionPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.vo.ExtensionPlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.extensiosnPlan103.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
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
public class ExtensionPlanService103Impl implements ExtensionPlan103Service {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 计划开始时间
     *
     * @return
     */
    @Override
    public JSONObject getMachineWeldingStartTimesData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取计划开始时间数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<MachineWelding> data = jdbcutils.getForList(conn, MachineWelding.class, ExtensionPlanSql.getStartTime.getExtensionPlanSql());
            JS.put("data", data == null ? new ArrayList<>() : data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 首页
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getMachineWeldingHomePageData(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<MachineWelding> data = jdbcutils.getForList(conn, MachineWelding.class, PublicDataSql.pageDataSql(ExtensionPlanSql.conditionalQuerySqlNew(ExtensionPlanSql.getHomePage.getExtensionPlanSql(), vo, 0, vo.getMOMMACHINEWELDTYPE()), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(ExtensionPlanSql.conditionalQuerySqlNew(ExtensionPlanSql.getHomePage.getExtensionPlanSql(), vo, 0, vo.getMOMMACHINEWELDTYPE())));
            if (data != null && data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    MachineWelding xfStatus=jdbcutils.getInstance(conn, MachineWelding.class, ExtensionPlanSql.getxfStatus.getExtensionPlanSql(),
                            data.get(i).getID(),
                            data.get(i).getID(),
                            data.get(i).getID());
                    MachineWelding qty = jdbcutils.getInstance(conn, MachineWelding.class, ExtensionPlanSql.getHomePageQty.getExtensionPlanSql(), data.get(i).getID(), data.get(i).getMOMMACHINEWELDTYPE());
                    data.get(i).setHASDISPQTY(qty == null ? new BigDecimal("0") : qty.getHASDISPQTY() == null ? new BigDecimal("0") : qty.getHASDISPQTY());
                    data.get(i).setCOMPLETEQTY(qty == null ? new BigDecimal("0") : qty.getCOMPLETEQTY() == null ? new BigDecimal("0") : qty.getCOMPLETEQTY());
                    data.get(i).setMOMXFSTATUS(xfStatus.getMOMXFSTATUS());
                }
            }
            JS.put("data", data == null ? new ArrayList<>() : data);
            JS.put("total", total == null ? new BigDecimal("0") : total);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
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
    public JSONObject getMachineWeldingHomeDetailData(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<MachineWeldingDetail> data = jdbcutils.getForList(conn, MachineWeldingDetail.class, PublicDataSql.pageDataSql(ExtensionPlanSql.conditionalQuerySqlNew(ExtensionPlanSql.getDetail.getExtensionPlanSql(), vo, 1, vo.getMOMMACHINEWELDTYPE()), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(ExtensionPlanSql.conditionalQuerySqlNew(ExtensionPlanSql.getDetail.getExtensionPlanSql(), vo, 1, vo.getMOMMACHINEWELDTYPE())));
            if (data != null && data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    BigDecimal compQty = jdbcutils.getValue(conn, ExtensionPlanSql.selectCompQty.getExtensionPlanSql(), data.get(i).getPFID());
                    data.get(i).setCOMPLETEQTY(compQty);
                }
                data = data.stream().map(object -> {
                    MachineWeldingDetail detail = new MachineWeldingDetail();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getMOMMACHINEWELDINGOUTPUT() == null)
                        detail.setMOMMACHINEWELDINGOUTPUT(new BigDecimal("0"));
                    if (detail.getCOMPLETEQTY() == null)
                        detail.setCOMPLETEQTY(new BigDecimal("0"));
                    return detail;
                }).collect(Collectors.toList());
            }
            JS.put("data", data == null ? new ArrayList<>() : data);
            JS.put("total", total == null ? new BigDecimal("0") : total);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 拼法
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getMachineWeldingSpellingData(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取拼法数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Spelling> data = jdbcutils.getForList(conn, Spelling.class, ExtensionPlanSql.conditionalQuerySqlNew(ExtensionPlanSql.getSpelling.getExtensionPlanSql(), vo, 99, vo.getMOMMACHINEWELDTYPE()));
            List<Spelling> dataJH = jdbcutils.getForList(conn, Spelling.class, ExtensionPlanSql.getGYDQty.getExtensionPlanSql(), vo.getPFID());

            if (dataJH != null && dataJH.size() > 0) {
                //赋材质、规格、长度
                Iterator<Spelling> iterator = dataJH.iterator();  // 迭代器遍历
                while (iterator.hasNext()) {
                    Spelling dataJHNew = iterator.next();
                    String spellingForm="";
                    String momLength="";
                    String momMaterial="";
                    String momSpecification ="";
                    for (String s:dataJHNew.getNOS().split("\\+")) {
                        Spelling sp=jdbcutils.getInstance(conn, Spelling.class, ExtensionPlanSql.getSpe.getExtensionPlanSql(),vo.getPFID(),s);
                        spellingForm+=sp.getSPELLINGFORM()+"+";
                        momLength+=sp.getLENGTH()+"+";
                        momMaterial+=sp.getMATERIAL()+",";
                        momSpecification+=sp.getSPECIFICATIONS()+",";
                    }
                    dataJHNew.setSPELLINGFORM(spellingForm.substring(0,spellingForm.length()-1));
                    dataJHNew.setLENGTH(momLength.substring(0,momLength.length()-1));
                    dataJHNew.setMATERIAL(momMaterial.substring(0,momMaterial.length()-1));
                    dataJHNew.setSPECIFICATIONS(momSpecification.substring(0,momSpecification.length()-1));
                    BigDecimal hasQty = jdbcutils.getValue(conn, ExtensionPlanSql.getGYDQtyByNos.getExtensionPlanSql(), vo.getPFID(), dataJHNew.getNOS());
                    dataJHNew.setHASDISPATCHEDQTY(hasQty);
                    String[] nos = dataJHNew.getNOS().split("\\+");
                    Spelling hanKouZ = jdbcutils.getInstance(conn, Spelling.class, ExtensionPlanSql.getHanKouSql.getExtensionPlanSql(), dataJHNew.getID(), nos[0]);
                    dataJHNew.setMOMLEFTWELD(hanKouZ == null ? null : hanKouZ.getMOMLEFTWELD());
                    Spelling hanKouY = jdbcutils.getInstance(conn, Spelling.class, ExtensionPlanSql.getHanKouSql.getExtensionPlanSql(), dataJHNew.getID(), nos[nos.length - 1].replace(")", ""));
                    dataJHNew.setMOMRIGHTWELD(hanKouY == null ? null : hanKouY.getMOMRIGHTWELD());

                    if (vo.getMOMMACHINEWELDTYPE().equals("0")) {
                        if (!"机焊".equals(dataJHNew.getMOMLEFTWELD()) && !"机焊".equals(dataJHNew.getMOMRIGHTWELD())) {
                            iterator.remove();
                        }
                    }
                    if (vo.getMOMMACHINEWELDTYPE().equals("1")) {
                        if ((!"手氩".equals(dataJHNew.getMOMLEFTWELD()) && !"手氩".equals(dataJHNew.getMOMRIGHTWELD()))
                                || ("手氩".equals(dataJHNew.getMOMLEFTWELD())) && "机焊".equals(dataJHNew.getMOMRIGHTWELD())
                                || ("机焊".equals(dataJHNew.getMOMLEFTWELD())) && "手氩".equals(dataJHNew.getMOMRIGHTWELD())) {
                            iterator.remove();
                        }
                    }
                }
            }
            List<Spelling> dataSY = new ArrayList<>();
            for (Spelling s : dataJH) {
                if (vo.getMOMMACHINEWELDTYPE().equals("0")) {
                    //查库存
                    BigDecimal qty = jdbcutils.getValue(conn, ExtensionPlanSql.getXbkQtyJH.getExtensionPlanSql(),
                            s.getID(),
                            s.getNOS()
                    );
                    s.setINVENTORYQTY(qty);
                    dataSY.add(s);
                } else if (vo.getMOMMACHINEWELDTYPE().equals("1")) {
                    List<IsElbow> isElbows = jdbcutils.getForList(conn, IsElbow.class, ExtensionPlanSql.getXbkQtySY.getExtensionPlanSql(),
                            s.getID(),
                            s.getNOS());
                    if (isElbows != null && isElbows.size() > 0) {
                        for (IsElbow elbow : isElbows) {
                            Spelling spelling = new Spelling();
                            spelling.setID(s.getID());
                            spelling.setLENGTH(s.getLENGTH());
                            spelling.setPLANQTY(s.getPLANQTY());
                            spelling.setHASDISPATCHEDQTY(s.getHASDISPATCHEDQTY());
                            spelling.setNOS(s.getNOS());
                            spelling.setMATERIAL(s.getMATERIAL());
                            spelling.setSPECIFICATIONS(s.getSPECIFICATIONS());
                            spelling.setMOMLEFTWELD(s.getMOMLEFTWELD());
                            spelling.setJOBNUMBER(s.getJOBNUMBER());
                            spelling.setPARTDRAWINGNO(s.getPARTDRAWINGNO());
                            spelling.setCOMPDRAWINGNO(s.getCOMPDRAWINGNO());
                            spelling.setSPELLINGFORM(s.getSPELLINGFORM());
                            spelling.setISELBOW(elbow.getMOMTYPE());
                            spelling.setINVENTORYQTY(elbow.getMOMNUMBER());
                            dataSY.add(spelling);
                        }
                    } else {

                        s.setISELBOW("否");
                        s.setINVENTORYQTY(new BigDecimal("0"));
                        dataSY.add(s);
                    }
                }
            }

            data.addAll(dataSY);
            if (data != null && data.size() > 0) {
                for (Spelling s : data) {
                    if( s.getHASDISPATCHEDQTY()==null)
                        s.setHASDISPATCHEDQTY(new BigDecimal("0"));
                    if (StringUtils.isEmpty(s.getNOS())) {
                        //BigDecimal disQtys = jdbcutils.getValue(conn, MachineWeldingSql.getDisQty.getExtensionPlanSql(), s.getID(), s.getNO(), vo.getMOMMACHINEWELDTYPE(), s.getNO());
                        List<Nos> nosList = jdbcutils.getForList(conn, Nos.class, ExtensionPlanSql.getDisQtyAndMomby9.getExtensionPlanSql(), s.getID(), vo.getMOMMACHINEWELDTYPE(), s.getNO());
                        if(nosList!=null&&nosList.size()>0)
                            for (Nos nos : nosList) {
                                for (String s1 : nos.getMOMNOS().split(",")) {
                                    if (s1.equals(s.getNO())) {
                                        s.setHASDISPATCHEDQTY(s.getHASDISPATCHEDQTY().add(nos.getQTY()));
                                    }
                                }
                            }

                    }
                }
            }

            //赋默认值
            data = data.stream().map(object -> {
                Spelling detail = new Spelling();
                BeanUtils.copyProperties(object, detail);
                if (detail.getNO() != null && !detail.getNO().contains("+") && detail.getNOS() == null)
                    detail.setNOS(detail.getNO());
                if (detail.getNOS() != null && detail.getNOS().contains("+") && detail.getNO() == null)
                    detail.setNO(detail.getNOS().split("\\+")[detail.getNOS().split("\\+").length - 1].replace(")", ""));
                if (detail.getNOS() != null && !detail.getNOS().contains("+") && detail.getNO() == null)
                    detail.setNO(detail.getNOS());

                if (detail.getHASDISPATCHEDQTY() == null) {
                    detail.setHASDISPATCHEDQTY(new BigDecimal("0"));
                    detail.setUNHASDISPATCHEDQTY(detail.getPLANQTY());
                }
                if (detail.getINVENTORYQTY() == null)
                    detail.setINVENTORYQTY(new BigDecimal("0"));
                return detail;
            }).collect(Collectors.toList());
            //排序
            if (data != null && data.size() > 0)
                data = data.stream().sorted((a, b) -> new BigDecimal(a.getNO()).compareTo(new BigDecimal(b.getNO()))).collect(Collectors.toList());

            JS.put("data", data == null ? new ArrayList<>() : data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 设备查询
     *
     * @return
     */
    @Override
    public JSONObject getMachineWeldingDeviceData(String type) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取设备数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            StringBuilder sql = new StringBuilder(ExtensionPlanSql.getDevice.getExtensionPlanSql());

            List<Device> data = jdbcutils.getForList(conn, Device.class, sql.toString());
            if (data != null) {
                data = data.stream().map(object -> {
                    Device detail = new Device();
                    BeanUtils.copyProperties(object, detail);
                    detail.setUID(UUID.randomUUID().toString());
                    return detail;
                }).collect(Collectors.toList());
            }
            JS.put("data", data == null ? new ArrayList<>() : data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 工作中心下拉
     *
     * @return
     */
    @Override
    public JSONObject getMachineWeldingWorkCenterData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取工作中心数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Device> data = jdbcutils.getForList(conn, Device.class, ExtensionPlanSql.getWorkCenter.getExtensionPlanSql());
            JS.put("data", data == null ? new ArrayList<>() : data);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject saveData(ExtensionPlanVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取共用段
            List<Spelling> spellings = jdbcutils.getForList(conn, Spelling.class, ExtensionPlanSql.getGYD.getExtensionPlanSql(), vo.getPFID());
            Map<String, List<Spelling>> map = spellings.stream().collect(Collectors.groupingBy(Spelling::getID));
            Map<String, Map<String,String>> returnData = new HashMap<>();
            String detail = "";
            List<String> allNos = new ArrayList<>();
            String nos = "";
            String spellingDetail = "";
            String dNos = "";
            String lNos = "";
            for (int i = 0; i < vo.getSpellings().size(); i++) {
                if (vo.getSpellings().get(i).getNOS().contains("+")) {
                    nos += "(" + vo.getSpellings().get(i).getNOS() + ")+";
                    lNos += vo.getSpellings().get(i).getNOS() + ",";
                } else {
                    nos += vo.getSpellings().get(i).getNOS() + "+";
                    dNos += vo.getSpellings().get(i).getNOS() + ",";
                }
            }
            for (int i = 0; i < vo.getSpellings().size(); i++) {
                spellingDetail += vo.getSpellings().get(i).getSPELLINGFORM() + "+";
            }
            Spelling spelling1 = jdbcutils.getInstance(conn, Spelling.class, ExtensionPlanSql.getNos.getExtensionPlanSql(), vo.getPFID());

            nos = nos.substring(0, nos.length() - 1);
            String noNewt = nos;
            noNewt = noNewt.replace("(", "").replace(")", "");
            if (noNewt.equals(spelling1.getNOS())) {
                vo.setFullTurn("1");
            } else {
                vo.setFullTurn("0");
            }
            if (vo.getFullTurn().equals("0")) {
                for (Spelling sp : vo.getSpellings()) {
                    if (sp.getNOS().contains("+")) {
                        allNos.addAll(Arrays.stream(sp.getNOS().split("\\+")).collect(Collectors.toList()));
                        for (int i = 0; i < sp.getNOS().split("\\+").length; i++) {
                            Spelling spelling = jdbcutils.getInstance(conn, Spelling.class, ExtensionPlanSql.getGYDData.getExtensionPlanSql(), vo.getPFID(), sp.getNOS().split("\\+")[i]);
                            detail += spelling.getSPELLINGFORM();
                        }
                    } else {
                        detail += sp.getMATERIAL() + sp.getSPECIFICATIONS() + (sp.getMOMLEFTCHAMFER() == null ? "" : sp.getMOMLEFTCHAMFER()) + sp.getLENGTH() + (sp.getMOMRIGHTCHAMFER() == null ? "" : sp.getMOMRIGHTCHAMFER()) + (sp.getMOMLEFTWELD() == null ? "" : sp.getMOMLEFTWELD()) + (sp.getMOMRIGHTWELD() == null ? "" : sp.getMOMRIGHTWELD());
                        allNos.add(sp.getNOS());
                    }
                }
                String noNew = "";
                for (String s : allNos) {
                    noNew += s + "+";
                }
                for (Map.Entry<String, List<Spelling>> s : map.entrySet()) {
                    List<Spelling> sp = s.getValue().stream().sorted(Comparator.comparingInt(t -> Integer.parseInt(t.getNO()))).collect(Collectors.toList());
                    Map<String,String> addNos = new HashMap<>();
                    for (int i = 0; i < sp.size(); i++) {
                        if (sp.size() >= allNos.size()) {
                            String spelling = "";
                            String no = "";
                            b:
                            for (int j = i; j < i + allNos.size(); j++) {
                                if (j > sp.size() - 1) {
                                    break b;
                                }
                                spelling += sp.get(j).getSPELLINGFORM();
                                no += sp.get(j).getNO() + "+";
                            }
                            if (detail.equals(spelling)) {
                                addNos.put(no,"0");
                            }
                        }
                        if (addNos != null && addNos.size() > 0) {
                            returnData.put(s.getKey(), addNos);
                        }
                    }
                    for (int i = sp.size() - 1; i >= 0; i--) {

                        if (sp.size() >= allNos.size()) {
                            String spelling = "";
                            String no = "";
                            b:
                            for (int j = i; j > i - allNos.size(); j--) {
                                if (j < 0) {
                                    break b;
                                }
                                spelling += sp.get(j).getSPELLINGFORMR();
                                no = sp.get(j).getNO() + "+" + no;
                            }
                            if (detail.equals(spelling)) {
                                addNos.put(no,"1");
                            }
                        }
                        if (addNos != null && addNos.size() > 0) {
                            returnData.put(s.getKey(), addNos);
                        }
                    }
                }
                Spelling count = jdbcutils.getInstance(conn, Spelling.class, ExtensionPlanSql.selectGYD.getExtensionPlanSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));
                String pId = UUID.randomUUID().toString();
                if (count == null && returnData.size() > 0) {
                    Integer res1 = jdbcutils.update(conn, ExtensionPlanSql.insertGYD.getExtensionPlanSql(),
                            pId,
                            vo.getPFID(),
                            noNew.substring(0, noNew.length() - 1),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString());
                    if (res1 == 0)
                        throw new RuntimeException("新增共用段数据失败!");
                    for (Map.Entry<String, Map<String,String>> data : returnData.entrySet()) {
                        for (Map.Entry<String,String> data1 : data.getValue().entrySet()) {
                            Integer res = jdbcutils.update(conn, ExtensionPlanSql.insertGYDMX.getExtensionPlanSql(),
                                    UUID.randomUUID().toString(),
                                    data.getKey(),
                                    data1.getKey().substring(0,data1.getKey().length()-1),
                                    pId,
                                    new UserData().getUserData(),
                                    new UserData().getNowTime().toString(),
                                    vo.getDistributionQty().toString(),
                                    data1.getValue());
                            if (res == 0)
                                throw new RuntimeException("新增共用段数据失败!");
                        }
                    }
                }
                if (count != null && StringUtils.isNotEmpty(count.getID()) && returnData.size() > 0) {
                    Integer res = jdbcutils.update(conn, ExtensionPlanSql.updateGYDMX.getExtensionPlanSql(),
                            vo.getDistributionQty(),
                            count.getID());
                    if (res == 0)
                        throw new RuntimeException("修改共用段数据失败!");
                }
                BigDecimal totalNumber = jdbcutils.getValue(conn, ExtensionPlanSql.selectTotalNumber.getExtensionPlanSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                BigDecimal useNumber = jdbcutils.getValue(conn, ExtensionPlanSql.selectUseNumber.getExtensionPlanSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                if ((totalNumber.subtract((useNumber == null ? new BigDecimal("0") : useNumber))).compareTo(vo.getDistributionQty()) == -1)
                    throw new RuntimeException("公用段派工量超出可派发量!");
                List<Nos> nosList = jdbcutils.getForList(conn, Nos.class, ExtensionPlanSql.selectNos.getExtensionPlanSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                for (int j = 0; j < nosList.get(0).getMOMNOS().split("\\+").length; j++) {
                    BigDecimal useTotalNumberByNo = new BigDecimal("0");
                    for (int i = 0; i < nosList.size(); i++) {
                        List<Nos> nosList1 = jdbcutils.getForList(conn, Nos.class, ExtensionPlanSql.getDisQtyAndMomby9.getExtensionPlanSql(), nosList.get(i).getMOMSPELLINGID(), vo.getMOMMACHINEWELDTYPE(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                        BigDecimal useNumberByNo = new BigDecimal("0");
                        if(nosList1!=null&&nosList1.size()>0)
                            for (Nos nos1 : nosList1) {

                                for (String s1 : nos1.getMOMNOS().split(",")) {
                                    if(dNos.contains(s1))
                                    if("0".equals(nos1.getMOMTYPE())){
                                        if (s1.equals(nosList.get(i).getMOMNOS().split("\\+")[j])) {
//                                    BigDecimal useNumberByNo=jdbcutils.getValue(conn, MachineWeldingSql.selectUseNumberByNo.getExtensionPlanSql(),nosList.get(i).getMOMSPELLINGID(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                                            useNumberByNo = useNumberByNo.add(nos1.getQTY());
                                        }}
                                    else{
                                        if (s1.equals(nosList.get(i).getMOMNOS().split("\\+")[nosList.get(0).getMOMNOS().split("\\+").length-1-j])) {
//                                    BigDecimal useNumberByNo=jdbcutils.getValue(conn, MachineWeldingSql.selectUseNumberByNo.getExtensionPlanSql(),nosList.get(i).getMOMSPELLINGID(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                                            useNumberByNo = useNumberByNo.add(nos1.getQTY());
                                        }
                                    }

                                }
                            }
                        useTotalNumberByNo = useTotalNumberByNo.add(useNumberByNo == null ? new BigDecimal("0") : useNumberByNo);
                    }
                    if ((totalNumber.subtract((useTotalNumberByNo == null ? new BigDecimal("0") : useTotalNumberByNo))).compareTo(vo.getDistributionQty()) == -1)
                        throw new RuntimeException("原始管段派工量超出可派发量!");
                }

            }

            if (vo != null && vo.getSpellings() != null && vo.getSpellings().size() > 0) {
                ExtensionData extensionData = new ExtensionData();
                extensionData.setMOMPRODUCTIONLINESID(vo.getLineId());
                extensionData.setMOMISFULLTURN(vo.getFullTurn());
                extensionData.setMOMPLANQUANTITY(vo.getDistributionQty().intValue());
                extensionData.setWORKSHOPLD(vo.getMOMWORKSHOPLD());
                extensionData.setMOMBY10(StringUtils.isNotEmpty(lNos) ? lNos.substring(0, lNos.length() - 1) : "");
                extensionData.setMOMBY9(StringUtils.isNotEmpty(dNos) ? dNos.substring(0, dNos.length() - 1) : "");
                extensionData.setMOMSPELLINGDETAIL(spellingDetail.substring(0, spellingDetail.length() - 1));
                extensionData.setNOS(nos);
                extensionData.setMOMSPELLINGID(vo.getPFID());
                extensionData.setMOMPRODUCTIONORDERID(vo.getLID());
                extensionData.setMOMPARTID(vo.getPID());
                extensionData.setMOMPLANSTARTTIME(new UserData().getNowTime().toString());
                extensionData.setMOMPLANENDTIME(new UserData().getNowTime().toString());
                extensionData.setMOMMACHINEWELDTYPE(vo.getMOMMACHINEWELDTYPE());
                extensionData.setMOMWELDTYPE(vo.getMOMWELDTYPE());
                extensionData.setYJTH(vo.getTUBECOILNO());
                List<ExtensionData> list = new ArrayList<>();
                list.add(extensionData);
                SaveVo saveVo = new SaveVo();
                saveVo.setExtensionDatas(list);
                ExtensionServiceImpl service = new ExtensionServiceImpl();
                JSONObject data = service.saveSelectionData102(conn, saveVo);
                Integer info = (Integer) data.get("status");
                if (info != 200) {
                    throw new RuntimeException("保存失败!");
                }
            } else {
                throw new RuntimeException("请输入正确的数据!");
            }
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            if (e.getLocalizedMessage() == null) {
                JS.put("info", "空指针异常!");
            } else
                JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }
        return JS;
    }

}
