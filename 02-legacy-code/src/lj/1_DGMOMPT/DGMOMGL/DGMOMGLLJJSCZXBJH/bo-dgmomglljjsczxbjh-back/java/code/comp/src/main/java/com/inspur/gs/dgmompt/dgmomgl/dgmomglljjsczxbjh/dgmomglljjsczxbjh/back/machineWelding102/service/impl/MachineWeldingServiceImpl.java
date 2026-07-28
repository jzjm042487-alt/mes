package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.service.impl;


import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.entity.ExtensionData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.service.impl.ExtensionServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljjczx.vo.SaveVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.service.MachineWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.sql.MachineWeldingSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.vo.MachineWeldingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.machineWelding102.vo.QueryVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.SqlUtils;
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
public class MachineWeldingServiceImpl implements MachineWeldingService {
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
            List<MachineWelding> data = jdbcutils.getForList(conn, MachineWelding.class, MachineWeldingSql.getStartTime.getMachineWeldingSql());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询计划时间结束");
            JDBCUtils.closeResource(conn, null, null);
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
            List<MachineWelding> data = jdbcutils.getForList(conn, MachineWelding.class, PublicDataSql.pageDataSql(MachineWeldingSql.conditionalQuerySqlNew(MachineWeldingSql.getHomePage.getMachineWeldingSql(), vo, 0, vo.getMOMMACHINEWELDTYPE()), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(MachineWeldingSql.conditionalQuerySqlNew(MachineWeldingSql.getHomePage.getMachineWeldingSql(), vo, 0, vo.getMOMMACHINEWELDTYPE())));
            if (data != null && data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    MachineWelding xfStatus=jdbcutils.getInstance(conn,MachineWelding.class,MachineWeldingSql.getxfStatus.getMachineWeldingSql(),
                            data.get(i).getID(),
                            data.get(i).getID(),
                            data.get(i).getID());
                    MachineWelding qty = jdbcutils.getInstance(conn, MachineWelding.class, MachineWeldingSql.getHomePageQty.getMachineWeldingSql(), data.get(i).getID(), data.get(i).getMOMMACHINEWELDTYPE());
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
            List<MachineWeldingDetail> data = jdbcutils.getForList(conn, MachineWeldingDetail.class, PublicDataSql.pageDataSql(MachineWeldingSql.conditionalQuerySqlNew(MachineWeldingSql.getDetail.getMachineWeldingSql(), vo, 1, vo.getMOMMACHINEWELDTYPE()), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(MachineWeldingSql.conditionalQuerySqlNew(MachineWeldingSql.getDetail.getMachineWeldingSql(), vo, 1, vo.getMOMMACHINEWELDTYPE())));
            if (data != null && data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    BigDecimal compQty = jdbcutils.getValue(conn, MachineWeldingSql.selectCompQty.getMachineWeldingSql(), data.get(i).getPFID());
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
            List<Spelling> data = jdbcutils.getForList(conn, Spelling.class, MachineWeldingSql.conditionalQuerySqlNew(MachineWeldingSql.getSpelling.getMachineWeldingSql(), vo, 99, vo.getMOMMACHINEWELDTYPE()));
            List<Spelling> dataJH = jdbcutils.getForList(conn, Spelling.class, MachineWeldingSql.getGYDQty.getMachineWeldingSql(), vo.getPFID());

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
                        Spelling sp=jdbcutils.getInstance(conn,Spelling.class,MachineWeldingSql.getSpe.getMachineWeldingSql(),vo.getPFID(),s);
                        spellingForm+=sp.getSPELLINGFORM()+"+";
                        momLength+=sp.getLENGTH()+"+";
                        momMaterial+=sp.getMATERIAL()+",";
                        momSpecification+=sp.getSPECIFICATIONS()+",";
                    }
                    dataJHNew.setSPELLINGFORM(spellingForm.substring(0,spellingForm.length()-1));
                    dataJHNew.setLENGTH(momLength.substring(0,momLength.length()-1));
                    dataJHNew.setMATERIAL(momMaterial.substring(0,momMaterial.length()-1));
                    dataJHNew.setSPECIFICATIONS(momSpecification.substring(0,momSpecification.length()-1));
                    BigDecimal hasQty = jdbcutils.getValue(conn, MachineWeldingSql.getGYDQtyByNos.getMachineWeldingSql(), vo.getPFID(), dataJHNew.getNOS());
                    dataJHNew.setHASDISPATCHEDQTY(hasQty);
                    String[] nos = dataJHNew.getNOS().split("\\+");
                    Spelling hanKouZ = jdbcutils.getInstance(conn, Spelling.class, MachineWeldingSql.getHanKouSql.getMachineWeldingSql(), dataJHNew.getID(), nos[0]);
                    dataJHNew.setMOMLEFTWELD(hanKouZ == null ? null : hanKouZ.getMOMLEFTWELD());
                    Spelling hanKouY = jdbcutils.getInstance(conn, Spelling.class, MachineWeldingSql.getHanKouSql.getMachineWeldingSql(), dataJHNew.getID(), nos[nos.length - 1].replace(")", ""));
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
                    BigDecimal qty = jdbcutils.getValue(conn, MachineWeldingSql.getXbkQtyJH.getMachineWeldingSql(),
                            s.getID(),
                            s.getNOS()
                    );
                    s.setINVENTORYQTY(qty);
                    dataSY.add(s);
                } else if (vo.getMOMMACHINEWELDTYPE().equals("1")) {
                    List<IsElbow> isElbows = jdbcutils.getForList(conn, IsElbow.class, MachineWeldingSql.getXbkQtySY.getMachineWeldingSql(),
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
                        //BigDecimal disQtys = jdbcutils.getValue(conn, MachineWeldingSql.getDisQty.getMachineWeldingSql(), s.getID(), s.getNO(), vo.getMOMMACHINEWELDTYPE(), s.getNO());
                        List<Nos> nosList = jdbcutils.getForList(conn, Nos.class,MachineWeldingSql.getDisQtyAndMomby9.getMachineWeldingSql(), s.getID(), vo.getMOMMACHINEWELDTYPE(), s.getNO());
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
            StringBuilder sql = new StringBuilder(MachineWeldingSql.getDevice.getMachineWeldingSql());
            if ("1".equals(type)) {
                sql.append(" AND nt.MOMLINENAME LIKE '102%手氩%' ");
            } else {
                sql.append(" AND nt.MOMLINENAME LIKE '102%焊%'");
            }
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
        JS.put("info", "获取设备数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<Device> data = jdbcutils.getForList(conn, Device.class, MachineWeldingSql.getWorkCenter.getMachineWeldingSql());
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
     * 报工
     * @param vo
     * @return
     */
    @Override
    public synchronized JSONObject saveData(MachineWeldingVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            //获取共用段
            List<Spelling> spellings = jdbcutils.getForList(conn, Spelling.class, MachineWeldingSql.getGYD.getMachineWeldingSql(), vo.getPFID());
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
            Spelling spelling1 = jdbcutils.getInstance(conn, Spelling.class, MachineWeldingSql.getNos.getMachineWeldingSql(), vo.getPFID());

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
                            Spelling spelling = jdbcutils.getInstance(conn, Spelling.class, MachineWeldingSql.getGYDData.getMachineWeldingSql(), vo.getPFID(), sp.getNOS().split("\\+")[i]);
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
                    String sId=s.getKey();
                    List<Spelling> sp = s.getValue().stream().sorted(Comparator.comparingInt(t -> Integer.parseInt(t.getNO()))).collect(Collectors.toList());
                    Map<String,String> addNos = new HashMap<>();
                    for (int i = 0; i < sp.size(); i++) {
                        if (sp.size() >= allNos.size()) {
                            String spelling = "";
                            String no = sId+"/";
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
                            String no = sId;
                            b:
                            for (int j = i; j > i - allNos.size(); j--) {
                                if (j < 0) {
                                    break b;
                                }
                                spelling += sp.get(j).getSPELLINGFORMR();
                                if(no.contains("/")){
                                    String[] nostr=no.split("/");
                                    no = nostr[0] + "/" + sp.get(j).getNO() + "+" + nostr[1];
                                }else
                                    no = no + "/" + sp.get(j).getNO()+ "+";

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
                Spelling count = jdbcutils.getInstance(conn, Spelling.class, MachineWeldingSql.selectGYD.getMachineWeldingSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));
                String pId = UUID.randomUUID().toString();
                if (count == null && returnData.size() > 0) {
                    Integer res1 = jdbcutils.update(conn, MachineWeldingSql.insertGYD.getMachineWeldingSql(),
                            pId,
                            vo.getPFID(),
                            noNew.substring(0, noNew.length() - 1),
                            new UserData().getUserData(),
                            new UserData().getNowTime().toString());
                    if (res1 == 0)
                        throw new RuntimeException("新增共用段数据失败!");
                    for (Map.Entry<String, Map<String,String>> data : returnData.entrySet()) {
                        for (Map.Entry<String,String> data1 : data.getValue().entrySet()) {
                            Integer res = jdbcutils.update(conn, MachineWeldingSql.insertGYDMX.getMachineWeldingSql(),
                                    UUID.randomUUID().toString(),
                                    data.getKey(),
                                    data1.getKey().split("/")[1].substring(0,data1.getKey().split("/")[1].length()-1),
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
                    Integer res = jdbcutils.update(conn, MachineWeldingSql.updateGYDMX.getMachineWeldingSql(),
                            vo.getDistributionQty(),
                            count.getID());
                    if (res == 0)
                        throw new RuntimeException("修改共用段数据失败!");
                }
                BigDecimal totalNumber = jdbcutils.getValue(conn, MachineWeldingSql.selectTotalNumber.getMachineWeldingSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                BigDecimal useNumber = jdbcutils.getValue(conn, MachineWeldingSql.selectUseNumber.getMachineWeldingSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                if ((totalNumber.subtract((useNumber == null ? new BigDecimal("0") : useNumber))).compareTo(vo.getDistributionQty()) == -1)
                    throw new RuntimeException("请查看其他共用段是否超派!");
                List<Nos> nosList = jdbcutils.getForList(conn, Nos.class, MachineWeldingSql.selectNos.getMachineWeldingSql(), vo.getPFID(), noNew.substring(0, noNew.length() - 1));

                for (int j = 0; j < nosList.get(0).getMOMNOS().split("\\+").length; j++) {
                    BigDecimal useTotalNumberByNo = new BigDecimal("0");
                    for (int i = 0; i < nosList.size(); i++) {
                        List<Nos> nosList1 = jdbcutils.getForList(conn,Nos.class, MachineWeldingSql.getDisQtyAndMomby9.getMachineWeldingSql(), nosList.get(i).getMOMSPELLINGID(), vo.getMOMMACHINEWELDTYPE(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                        BigDecimal useNumberByNo = new BigDecimal("0");
                        if(nosList1!=null&&nosList1.size()>0)
                            for (Nos nos1 : nosList1) {

                                for (String s1 : nos1.getMOMNOS().split(",")) {
                                    if(dNos.contains(s1))
                                    if("0".equals(nos1.getMOMTYPE())){
                                        if (s1.equals(nosList.get(i).getMOMNOS().split("\\+")[j])) {
//                                    BigDecimal useNumberByNo=jdbcutils.getValue(conn, MachineWeldingSql.selectUseNumberByNo.getMachineWeldingSql(),nosList.get(i).getMOMSPELLINGID(),nosList.get(i).getMOMNOS().split("\\+")[j]);
                                            useNumberByNo = useNumberByNo.add(nos1.getQTY());
                                        }}
                                    else{
                                        if (s1.equals(nosList.get(i).getMOMNOS().split("\\+")[nosList.get(0).getMOMNOS().split("\\+").length-1-j])) {
//                                    BigDecimal useNumberByNo=jdbcutils.getValue(conn, MachineWeldingSql.selectUseNumberByNo.getMachineWeldingSql(),nosList.get(i).getMOMSPELLINGID(),nosList.get(i).getMOMNOS().split("\\+")[j]);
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
                extensionData.setMomRepairWeld(vo.getMomRepairWeld());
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

    /**
     * 转码扫码/返修贴码扫码
     *
     * @param code
     * @return
     */
    @Override
    public JSONObject getMessageByCode(String code) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            CodeMessage codeMessage=jdbcutils.getInstance(conn,CodeMessage.class,MachineWeldingSql.selectDataByCode.getMachineWeldingSql(),code,code);
            if(codeMessage!=null){
                if(codeMessage.getFORM().equals("0")){
                    codeMessage.setFORM("机焊后管圈");
                }else if(codeMessage.getFORM().equals("1")) {
                    codeMessage.setFORM("弯管后管圈");
                }else if(codeMessage.getFORM().equals("2")) {
                    codeMessage.setFORM("装配管屏");
                }else if(codeMessage.getFORM().equals("3")) {
                    codeMessage.setFORM("热处理管屏");
                }else if(codeMessage.getFORM().equals("4")) {
                    codeMessage.setFORM("水压管屏");
                }else if(codeMessage.getFORM().equals("5")) {
                    codeMessage.setFORM("油包管屏");
                }else if(codeMessage.getFORM().equals("6")) {
                    codeMessage.setFORM("备料管段");
                }else if(codeMessage.getFORM().equals("7")) {
                    codeMessage.setFORM("共用段管圈");
                }
            }
            JS.put("data",codeMessage);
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
     * 转码保存
     * @param codeMessage
     * @return
     */
    @Override
    public JSONObject saveByCode(CodeMessage codeMessage) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Integer res=jdbcutils.update(conn,MachineWeldingSql.updateXBKById.getMachineWeldingSql(),codeMessage.getHEADCODE(),codeMessage.getTAILCODE(),codeMessage.getID());
            if(res==0){
                throw new RuntimeException("保存失败!");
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
    /**
     * 返修贴码保存
     * @param codeMessage
     * @return
     */
    @Override
    public JSONObject saveByRepairCode(CodeMessage codeMessage) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存返修贴码数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            CodeMessage code=jdbcutils.getInstance(conn,CodeMessage.class,MachineWeldingSql.selectCodeXBK.getMachineWeldingSql(),codeMessage.getID());
            if(code==null||StringUtils.isEmpty(code.getTAILCODE()))
                throw new RuntimeException("查询线边库数据有误,请检查后重试!!!");
            String beforeCode=code.getTAILCODE()+","+codeMessage.getTAILCODE()+",";
            Integer res = jdbcutils.update(conn, MachineWeldingSql.updateXBKById1.getMachineWeldingSql(), beforeCode, codeMessage.getTAILCODE(), codeMessage.getID());
            if (res == 0) {
                throw new RuntimeException("保存返修贴码数据失败!");
            }
            conn.commit();
        }catch (RuntimeException e) {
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存返修贴码数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 扫码识物
     * @param code
     * @return
     */
    @Override
    public JSONObject queryIdentifyByCode(String code) {
        JSONObject JS = new JSONObject();
        JS.put("info", "扫码识物查询数据数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>扫码识物查询数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Map<String, String> paramMap = new HashMap<>();
            paramMap.put("code", code);
            ScanCode data = jdbcutils.getInstance(conn, ScanCode.class, SqlUtils.getSaveSql(MachineWeldingSql.queryDataByCode.getMachineWeldingSql(), paramMap));
            JS.put("data",  data);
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>扫码识物查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 扫码识物103
     * @param code
     * @return
     */
    @Override
    public JSONObject queryIdentifyByCode103(String code) {
        JSONObject JS = new JSONObject();
        JS.put("info", "扫码识物查询数据数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>扫码识物查询数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            Map<String, String> paramMap = new HashMap<>();
            paramMap.put("code", code);
            ScanCode103 data = jdbcutils.getInstance(conn, ScanCode103.class, SqlUtils.getSaveSql(MachineWeldingSql.queryDataByCode103.getMachineWeldingSql(), paramMap));
            if(data!=null) {
                List<Flawdetection> flawdetections=jdbcutils.getForList(conn,Flawdetection.class,MachineWeldingSql.getFlawdetectionDataSql.getMachineWeldingSql(),data.getID());
                data.setFlawdetections(flawdetections);
                data.setMOMTUBECOILCODE(code);
                if(StringUtils.isNotEmpty(data.getMOMPASSBALLSTATUS()))
                    data.setMOMPASSBALLSTATUS("0".equals(data.getMOMPASSBALLSTATUS())?"不合格":"合格");
            }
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>扫码识物查询数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
