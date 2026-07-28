package com.yuejun.springboot.lj.manualElbow.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.yuejun.springboot.fgmjk.util.*;
import com.yuejun.springboot.lj.machineWelding102.entity.IsElbow;
import com.yuejun.springboot.lj.machineWelding102.entity.MachineWelding;
import com.yuejun.springboot.lj.machineWelding102.entity.MachineWeldingDetail;
import com.yuejun.springboot.lj.machineWelding102.entity.Spelling;
import com.yuejun.springboot.lj.machineWelding102.sql.MachineWeldingSql;
import com.yuejun.springboot.lj.machineWelding102.vo.QueryVo;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbowDetailWeb;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbowSpelling;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbowWeb;
import com.yuejun.springboot.lj.manualElbow.sql.ManualElbowSql;
import com.yuejun.springboot.lj.manualElbow.entity.ManualElbow;
import com.yuejun.springboot.lj.manualElbow.service.ManualElbowService;
import com.yuejun.springboot.lj.manualElbow.vo.ManualElbowVo;

import com.yuejun.springboot.lj.manualElbow.vo.SaveSpellingVo;
import com.yuejun.springboot.mapper.PublicDataSql;
import com.yuejun.springboot.mapper.UserData;
import jdk.nashorn.internal.scripts.JS;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2024/4/13$
 * @see
 */
@Slf4j
@Service
public class ManualElbowServiceImpl implements ManualElbowService {
    JDBCUtils jdbcutils = new JDBCUtils();

    /**
     * 通过工号部件图号查询
     *
     * @param vo
     * @return
     */
    @Override
    public JSONObject getCompData(ManualElbowVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取手弯数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            if (StringUtils.isEmpty(vo.getMOMPARTNO()) && StringUtils.isEmpty(vo.getMOMJOBNUMBER()))
                throw new RuntimeException("工号和部件图号不能同时为空!");
            List<ManualElbow> data = jdbcutils.getForList(conn, ManualElbow.class, ManualElbowSql.queryJobNumberAndPartNo(vo));
            List<ManualElbow> returnData = new ArrayList<>();
            if(data!=null&&data.size()>0) {
                Map<String, List<ManualElbow>> map = data.stream().collect(Collectors.groupingBy(ManualElbow::getID));
                for (Map.Entry<String, List<ManualElbow>> manuals : map.entrySet()) {
                    String nos = "";
                    String lengthStr = "";
                    BigDecimal bendNumber = new BigDecimal("0");
                    for (int i = 0; i < manuals.getValue().size(); i++) {
                        if (manuals.getValue().size() == 1 ||("手氩").equals(manuals.getValue().get(i).getMOMRIGHTWELD())) {
                            manuals.getValue().get(i).setMOMLENGTHSTR(manuals.getValue().get(i).getMOMLENGTH().toString());
                            returnData.add(manuals.getValue().get(i));
                            if (nos != null && !"".equals(nos)) {
                                ManualElbow manualElbow = createManualElbow(manuals.getValue().get(0), nos, bendNumber, lengthStr);
                                returnData.add(manualElbow);
                                nos = "";
                                lengthStr = "";
                            }
                        } else if (i < manuals.getValue().size() - 1) {
                            if (Integer.parseInt(manuals.getValue().get(i + 1).getNOS()) - Integer.parseInt(manuals.getValue().get(i).getNOS()) == 1) {
                                if (StringUtils.isEmpty(nos)) {
                                    nos = manuals.getValue().get(i).getNOS();
                                    lengthStr = manuals.getValue().get(i).getMOMLENGTH().toString();
                                } else {
                                    nos += "+" + manuals.getValue().get(i).getNOS();
                                    lengthStr += "+" + manuals.getValue().get(i).getMOMLENGTH().toString();
                                }
                                if (manuals.getValue().get(i).getMOMBENDNUMBER() != null)
                                    bendNumber = bendNumber.add(manuals.getValue().get(i).getMOMBENDNUMBER());

                            } else {
                                if (StringUtils.isEmpty(nos)) {
                                    nos = manuals.getValue().get(i).getNOS();
                                    lengthStr = manuals.getValue().get(i).getMOMLENGTH().toString();
                                } else {
                                    nos += "+" + manuals.getValue().get(i).getNOS();
                                    lengthStr += "+" + manuals.getValue().get(i).getMOMLENGTH().toString();
                                }
                                if (manuals.getValue().get(i).getMOMBENDNUMBER() != null)
                                    bendNumber = bendNumber.add(manuals.getValue().get(i).getMOMBENDNUMBER());
                                ManualElbow manualElbow = createManualElbow(manuals.getValue().get(0), nos, bendNumber, lengthStr);
                                returnData.add(manualElbow);
                                nos = "";
                                lengthStr = "";
                                bendNumber = new BigDecimal("0");
                            }
                        } else {
                            if (StringUtils.isEmpty(nos)) {
                                nos = manuals.getValue().get(i).getNOS();
                                lengthStr = manuals.getValue().get(i).getMOMLENGTH().toString();
                            } else {
                                nos += "+" + manuals.getValue().get(i).getNOS();
                                lengthStr += "+" + manuals.getValue().get(i).getMOMLENGTH().toString();
                            }
                            if (manuals.getValue().get(i).getMOMBENDNUMBER() != null)
                                bendNumber = bendNumber.add(manuals.getValue().get(i).getMOMBENDNUMBER());
                            ManualElbow manualElbow = createManualElbow(manuals.getValue().get(0), nos, bendNumber, lengthStr);
                            returnData.add(manualElbow);
                        }
                    }
                }
                if (returnData != null && returnData.size() > 0)
                    for (int i = 0; i < returnData.size(); i++) {
                        BigDecimal compQty = jdbcutils.getValue(conn, ManualElbowSql.getCompQty.getManualElbowSql(), returnData.get(i).getID(), returnData.get(i).getNOS());
                        if (compQty == null)
                            compQty = new BigDecimal("0");
                        returnData.get(i).setCOMPQTY(compQty);
                    }
                returnData.stream().map(object -> {
                    ManualElbow detail = new ManualElbow();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getCOMPQTY() == null)
                        detail.setCOMPQTY(new BigDecimal("0"));
                    return detail;
                }).collect(Collectors.toList());
                if ("0".equals(vo.getStatus())) {
                    returnData = returnData.stream().filter(t -> t.getQTY().compareTo(t.getCOMPQTY()) == 1).collect(Collectors.toList());
                } else
                    returnData = returnData.stream()
                            .filter(t -> t.getQTY().compareTo(t.getCOMPQTY()) < 1)
                            .collect(Collectors.toList());
                returnData = returnData.stream().sorted(Comparator.comparing(ManualElbow::getMOMCOMPNO)).collect(Collectors.toList());
            }
            JS.put("data",  returnData);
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
    public JSONObject queryJobNumberAndPartNo(ManualElbowVo vo,String status) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取手弯数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);

            List<ManualElbow> data = jdbcutils.getForList(conn, ManualElbow.class, ManualElbowSql.queryJobNumberAndPartNo(vo));
            List<ManualElbow> returnData = new ArrayList<>();
            if(data!=null&&data.size()>0) {
                Map<String, List<ManualElbow>> map = data.stream().collect(Collectors.groupingBy(ManualElbow::getID));
                for (Map.Entry<String, List<ManualElbow>> manuals : map.entrySet()) {
                    String nos = "";
                    String lengthStr = "";
                    BigDecimal bendNumber = new BigDecimal("0");
                    for (int i = 0; i < manuals.getValue().size(); i++) {
                        if (manuals.getValue().size() == 1 ||("手氩").equals(manuals.getValue().get(i).getMOMRIGHTWELD())) {
                            manuals.getValue().get(i).setMOMLENGTHSTR(manuals.getValue().get(i).getMOMLENGTH().toString());
                            returnData.add(manuals.getValue().get(i));
                            if (nos != null && !"".equals(nos)) {
                                ManualElbow manualElbow = createManualElbow(manuals.getValue().get(0), nos, bendNumber, lengthStr);
                                returnData.add(manualElbow);
                                nos = "";
                                lengthStr = "";
                            }
                        } else if (i < manuals.getValue().size() - 1) {
                            if (Integer.parseInt(manuals.getValue().get(i + 1).getNOS()) - Integer.parseInt(manuals.getValue().get(i).getNOS()) == 1) {
                                if (StringUtils.isEmpty(nos)) {
                                    nos = manuals.getValue().get(i).getNOS();
                                    lengthStr = manuals.getValue().get(i).getMOMLENGTH().toString();
                                } else {
                                    nos += "+" + manuals.getValue().get(i).getNOS();
                                    lengthStr += "+" + manuals.getValue().get(i).getMOMLENGTH().toString();
                                }
                                if (manuals.getValue().get(i).getMOMBENDNUMBER() != null)
                                    bendNumber = bendNumber.add(manuals.getValue().get(i).getMOMBENDNUMBER());

                            } else {
                                if (StringUtils.isEmpty(nos)) {
                                    nos = manuals.getValue().get(i).getNOS();
                                    lengthStr = manuals.getValue().get(i).getMOMLENGTH().toString();
                                } else {
                                    nos += "+" + manuals.getValue().get(i).getNOS();
                                    lengthStr += "+" + manuals.getValue().get(i).getMOMLENGTH().toString();
                                }
                                if (manuals.getValue().get(i).getMOMBENDNUMBER() != null)
                                    bendNumber = bendNumber.add(manuals.getValue().get(i).getMOMBENDNUMBER());
                                ManualElbow manualElbow = createManualElbow(manuals.getValue().get(0), nos, bendNumber, lengthStr);
                                returnData.add(manualElbow);
                                nos = "";
                                lengthStr = "";
                                bendNumber = new BigDecimal("0");
                            }
                        } else {
                            if (StringUtils.isEmpty(nos)) {
                                nos = manuals.getValue().get(i).getNOS();
                                lengthStr = manuals.getValue().get(i).getMOMLENGTH().toString();
                            } else {
                                nos += "+" + manuals.getValue().get(i).getNOS();
                                lengthStr += "+" + manuals.getValue().get(i).getMOMLENGTH().toString();
                            }
                            if (manuals.getValue().get(i).getMOMBENDNUMBER() != null)
                                bendNumber = bendNumber.add(manuals.getValue().get(i).getMOMBENDNUMBER());
                            ManualElbow manualElbow = createManualElbow(manuals.getValue().get(0), nos, bendNumber, lengthStr);
                            returnData.add(manualElbow);
                        }
                    }
                }
                if (returnData != null && returnData.size() > 0)
                    for (int i = 0; i < returnData.size(); i++) {
                        BigDecimal compQty = jdbcutils.getValue(conn, ManualElbowSql.getCompQty.getManualElbowSql(), returnData.get(i).getID(), returnData.get(i).getNOS());
                        if (compQty == null)
                            compQty = new BigDecimal("0");
                        returnData.get(i).setCOMPQTY(compQty);
                    }
                returnData.stream().map(object -> {
                    ManualElbow detail = new ManualElbow();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getCOMPQTY() == null)
                        detail.setCOMPQTY(new BigDecimal("0"));
                    return detail;
                }).collect(Collectors.toList());
                if ("0".equals(vo.getStatus())) {
                    returnData = returnData.stream().filter(t -> t.getQTY().compareTo(t.getCOMPQTY()) == 1).collect(Collectors.toList());
                } else
                    returnData = returnData.stream()
                            .filter(t -> t.getQTY().compareTo(t.getCOMPQTY()) < 1)
                            .collect(Collectors.toList());
                returnData = returnData.stream().sorted(Comparator.comparing(ManualElbow::getMOMCOMPNO)).collect(Collectors.toList());
            }
            if("0".equals(status)){
                JS.put("data",  returnData.stream().filter(t->t.getMOMPARTNO()!=null).map(object -> {
                   String momjobnumber=object.getMOMJOBNUMBER();
                    return momjobnumber;
                }).distinct().collect(Collectors.toList()));
            }else{
                JS.put("data",  returnData.stream().filter(t->t.getMOMPARTNO()!=null).map(object -> {
                    String mompartno=object.getMOMPARTNO();
                    return mompartno;
                }).distinct().collect(Collectors.toList()));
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
    private ManualElbow createManualElbow(ManualElbow elbow, String nos, BigDecimal bendNumber,String lengthStr) {
        ManualElbow manualElbow = new ManualElbow();
        manualElbow.setID(elbow.getID());
        manualElbow.setMOMJOBNUMBER(elbow.getMOMJOBNUMBER());
        manualElbow.setMOMBENDNUMBER(bendNumber);
        manualElbow.setCOMPQTY(elbow.getCOMPQTY());
        manualElbow.setNOS(nos);
        manualElbow.setMOMBENDRADIUS(elbow.getMOMBENDRADIUS());
        manualElbow.setMOMNUMBER(elbow.getMOMNUMBER());
        manualElbow.setMOMCOMPNO(elbow.getMOMCOMPNO());
        manualElbow.setQTY(elbow.getQTY());
        manualElbow.setMOMPARTNO(elbow.getMOMPARTNO());
        manualElbow.setMOMLENGTHSTR(lengthStr);
        return manualElbow;
    }

    /**
     * 获取接口异常message
     *
     * @param res
     * @return
     * @throws Exception
     */
    private String getCodeMessage(JSONObject res) throws Exception {
        if (StringUtils.isEmpty((String) res.get("data"))) {
            return "返回数据为空!";
        }
        String result = res.get("data").toString();
        JSONObject js=JSON.parseObject(result);
//        JsonNode jsonNode = objectMapper.readTree(result);
        String message = js.getString("Message");
        return message;
    }

    /**
     * 报工
     *
     * @param elbow
     * @return
     */
    @Override
    public JSONObject saveData(ManualElbow elbow) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>手工弯管报工开始");
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
            ManualElbow nos=jdbcutils.getInstance(conn,ManualElbow.class,ManualElbowSql.getNos.getManualElbowSql(),elbow.getID());
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> map = new HashMap<>();
            map.put("jobNumber", elbow.getMOMJOBNUMBER());
            map.put("partsDrawingNumber", elbow.getMOMPARTNO());
            map.put("componentDrawingNumber", elbow.getMOMCOMPNO());
            map.put("qty", elbow.getMOMNUMBER());
            if(nos.getNOS().equals(elbow.getNOS()))
                map.put("planMode", "1");
            else
                map.put("planMode", "2");
            map.put("planBeginDate", dateFormat.format(new Date()));
            map.put("planEndDate", dateFormat.format(new Date()));
            map.put("momSpellingId", elbow.getID());
            map.put("momNos", elbow.getNOS());
            List<String> peportingWorkerId = new ArrayList<>();
            peportingWorkerId.add(new UserData().getUserIDData());
            map.put("peportingworkerid", peportingWorkerId);

            //请求gzy的弯管计划以及报工接口
            JSONObject res = elbowClassPlanAndReport(map);
//            if ((Integer) res.get("status") == 200) {
//                Map<String, Object> saveMap = new HashMap<>();
//                saveMap.put("plan_id", Arrays.asList(res.get("data")).get(0).toString());
//                saveMap.put("num", elbow.getMOMNUMBER().intValue());
//                saveMap.put("momSpellingId", elbow.getID());
//                saveMap.put("momNos", elbow.getNOS());
//                List<String> peportingWorkerId = new ArrayList<>();
//                peportingWorkerId.add(new UserData().getUserIDData());
//                saveMap.put("peportingworkerid", peportingWorkerId);
//
//               // 请求弯管报工接口
//                JSONObject resSave = report(saveMap);
//                Integer resStatus = resSave.getInteger("status");
//                if (resStatus != 204) {
//                    String message = getCodeMessage(resSave);
//                    throw new RuntimeException(message);
//                }
//            }
            if ((Integer) res.get("status") != 200) {
                String message = getCodeMessage(res);
                throw new RuntimeException(message);
            }
            conn.commit();
        } catch (BaseRuntimeException e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 510);
            log.error("系统异常,异常信息>>>>>>>>>>>>>>>>>>>>>>:" + e.getAlterErrMessage());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>手工弯管报工结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    /**
     * 请求gzy的弯管计划以及报工接口
     *
     * @param list
     * @return
     * @throws RuntimeException
     */
    private JSONObject elbowClassPlanAndReport(Map<String, Object> list) throws RuntimeException {
        JSONObject JS = new JSONObject();
        long timestamp = new java.util.Date().getTime() / 1000L;
        String caf_web_session = "";
        ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = servletRequestAttributes.getRequest();
        Cookie[] cookies = request.getCookies();
        if (cookies != null && cookies.length > 0) {
            for (Cookie value : cookies) {
                if ("caf_web_session".equals(value.getName())) {
                    caf_web_session = value.getValue();
                }
            }
        }
        String url = "http://"+IpConfig.getIp()+":5200/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/elbowClassPlanAndReport";
        HttpResponse res = HttpRequest
                .post(url)
//                .header("X-Timestamp", String.valueOf(timestamp))
//                .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
//                .header("X-ECC-Current-Tenant", "921184")
                .cookie("caf_web_session="+caf_web_session)
                .body(JSON.toJSONString(list), "application/json")
                .execute();
        JS.put("data", res.body());
        JS.put("status", res.getStatus());
        return JS;
    }




    /**
     * 请求gzy的弯管报工接口
     *
     * @param map
     * @return
     * @throws RuntimeException
     */
    private JSONObject report(Map<String, Object> map) throws RuntimeException {
        JSONObject JS = new JSONObject();
        long timestamp = new java.util.Date().getTime() / 1000L;
        String url = "http://"+IpConfig.getRealIp()+":5200/api/dgmompt/dgmomgl/v1.0/elbowClassPlan/ep/scada/report";
        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
                .header("X-ECC-Current-Tenant", "921184")
                .header("Accept-Language", "zh-CHS")
                .body(JSON.toJSONString(map), "application/json")
                .execute();

        JS.put("data", StringUtils.isEmpty(res.body()) ? "" : JSON.parseObject(res.body()));
        JS.put("status", res.getStatus());
        return JS;
    }

    /**
     * 计划开始时间
     *
     * @return
     */
    @Override
    public JSONObject getManualElbowStartTimesData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询手弯计划时间成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯计划时间开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ManualElbowWeb> data = jdbcutils.getForList(conn, ManualElbowWeb.class, ManualElbowSql.getStartTime.getManualElbowSql());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯计划时间结束");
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
    public JSONObject getManualElbowHomePageData(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取首页数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯首页开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ManualElbowWeb> data = jdbcutils.getForList(conn, ManualElbowWeb.class, PublicDataSql.pageDataSql(ManualElbowSql.conditionalQuerySqlNew(ManualElbowSql.getHomePage.getManualElbowSql(), vo), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(ManualElbowSql.conditionalQuerySqlNew(ManualElbowSql.getHomePage.getManualElbowSql(), vo)));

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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯首页结束");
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
    public JSONObject getManualElbowDetailData(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取明细数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯明细开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ManualElbowDetailWeb> data = jdbcutils.getForList(conn, ManualElbowDetailWeb.class, PublicDataSql.pageDataSql(ManualElbowSql.conditionalQuerySqlNew(ManualElbowSql.getDetail.getManualElbowSql(), vo), vo.getPageSize(), vo.getCurrentPage()));
            BigDecimal total = jdbcutils.getValue(conn, PublicDataSql.countDataSql(ManualElbowSql.conditionalQuerySqlNew(ManualElbowSql.getDetail.getManualElbowSql(), vo)));
            if (data != null && data.size() > 0) {
//                for (int i = 0; i < data.size(); i++) {
//                    BigDecimal compQty = jdbcutils.getValue(conn, MachineWeldingSql.selectCompQty.getMachineWeldingSql(), data.get(i).getPFID());
//                    data.get(i).setCOMPLETEQTY(compQty);
//                }
//                data = data.stream().map(object -> {
//                    MachineWeldingDetail detail = new MachineWeldingDetail();
//                    BeanUtils.copyProperties(object, detail);
//                    if (detail.getMOMMACHINEWELDINGOUTPUT() == null)
//                        detail.setMOMMACHINEWELDINGOUTPUT(new BigDecimal("0"));
//                    if (detail.getCOMPLETEQTY() == null)
//                        detail.setCOMPLETEQTY(new BigDecimal("0"));
//                    return detail;
//                }).collect(Collectors.toList());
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯明细结束");
            JDBCUtils.closeResource(conn, null, null);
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
    public JSONObject getManualElbowSpellingData(QueryVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取拼法数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯拼法开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            List<ManualElbowSpelling> data = jdbcutils.getForList(conn, ManualElbowSpelling.class, ManualElbowSql.conditionalQuerySqlNew(ManualElbowSql.getSpelling.getManualElbowSql(), vo));
            if (data != null && data.size() > 0) {
//                for (ManualElbowSpelling s : data) {
//                    BigDecimal disQtys = jdbcutils.getValue(conn, MachineWeldingSql.getDisQty.getMachineWeldingSql(), s.getID(), s.getNO(), vo.getMOMMACHINEWELDTYPE(), s.getNO());
//                    s.setHASDISPATCHEDQTY(disQtys);
//
//                }
                //赋默认值
                data = data.stream().map(object -> {
                    ManualElbowSpelling detail = new ManualElbowSpelling();
                    BeanUtils.copyProperties(object, detail);
                    if (detail.getNO() != null && !detail.getNO().contains("+") && detail.getNOS() == null)
                        detail.setNOS(detail.getNO());
                    if (detail.getNOS() != null && detail.getNOS().contains("+") && detail.getNO() == null)
                        detail.setNO(detail.getNOS().split("\\+")[detail.getNOS().split("\\+").length - 1].replace(")", ""));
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询手弯拼法结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject saveManualElbowData(SaveSpellingVo vo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存手弯数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存手弯数据开始");
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            PreparedStatement ps = null;
            ps = conn.prepareStatement(ManualElbowSql.updatePFMXData.getManualElbowSql());
            for (ManualElbowSpelling s : vo.getSpellings()) {
                ps.setObject(1, s.getMOMISHANDBEND());
                ps.setObject(2, s.getID());
                ps.addBatch();
            }
            ps.executeBatch();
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
            log.info(">>>>>>>>>>>>>>>>>>>>>>手弯保存结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
}
