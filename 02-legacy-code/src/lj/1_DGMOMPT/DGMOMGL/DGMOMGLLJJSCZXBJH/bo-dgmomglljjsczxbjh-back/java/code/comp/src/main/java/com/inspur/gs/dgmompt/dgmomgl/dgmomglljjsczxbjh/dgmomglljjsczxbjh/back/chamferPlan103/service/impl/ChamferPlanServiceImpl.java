package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.ChamferInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.ChamferPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.ChamferPlanDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.ReportData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.entity.dto.ChamferPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.service.ChamferPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.sql.ChamferPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljbljh.entity.SortMeterHeader;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Connection;
import java.text.Format;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @date 2025/9/24$
 * @see
 */
@Slf4j
@Service
public class ChamferPlanServiceImpl implements ChamferPlanService {
    @Override
    public JSONObject queryDJList(ChamferPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询倒角计划主页数据, 输入参数: {}", dto);
            List<ChamferPlan> list = JDBCUtils.getForList(conn, ChamferPlan.class, PublicDataSql.pageDataSql(ChamferPlanSql.queryDJDataSql(dto),
                    dto.getPageSize(), dto.getCurrentPage()));
            if (CollectionUtil.isNotEmpty(list))
                list.forEach(item -> {
                    ChamferPlan plan = JDBCUtils.getInstance(conn, ChamferPlan.class, ChamferPlanSql.getDJDataSql, item.getId());
                    //赋值左右倒角数
                    if (ObjectUtil.isNotEmpty(plan)) {
                        item.setLeftChamferQty(ObjectUtil.isEmpty(plan.getLeftChamferQty()) ? BigDecimal.ZERO : plan.getLeftChamferQty());
                        item.setRightChamferQty(ObjectUtil.isEmpty(plan.getRightChamferQty()) ? BigDecimal.ZERO : plan.getRightChamferQty());
                        item.setLeftAndRightChamferQty(ObjectUtil.isEmpty(plan.getLeftAndRightChamferQty()) ? BigDecimal.ZERO : plan.getLeftAndRightChamferQty());
                        item.setTotalChamferQty(item.getLeftChamferQty().add(item.getRightChamferQty()).add(item.getLeftAndRightChamferQty()));
                    }
                });
            JS.put("data", CollectionUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("total", CollectionUtil.isEmpty(list) && ObjectUtil.isEmpty(list.get(0).getTotal()) ? 0 : list.get(0).getTotal());
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询倒角计划主页数据结束, 返回结果: {}", JS);
            return JS;
        });
    }

    @Override
    public JSONObject queryDJDetail(ChamferPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询倒角计划明细数据, 输入参数: {}", dto);
//            if (ObjectUtil.isEmpty(dto.getJobNumber()))
//                throw new IllegalArgumentException("工号不能为空");
//            if (ObjectUtil.isEmpty(dto.getPartNumber()))
//                throw new IllegalArgumentException("部件图号不能为空");
            List<ChamferPlanDetail> list = JDBCUtils.getForList(conn, ChamferPlanDetail.class, PublicDataSql.pageDataSql(ChamferPlanSql.queryDJDetailDataSql(dto),
                    dto.getPageSize(), dto.getCurrentPage()));
            JS.put("data", CollectionUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("total", CollectionUtil.isEmpty(list) && ObjectUtil.isEmpty(list.get(0).getTotal()) ? 0 : list.get(0).getTotal());

            log.info(">>>>>>>>>>>>>>>>>>>>>>查询倒角计划明细数据结束, 返回结果: {}", JS);

            return JS;
        });
    }

    @Override
    public JSONObject queryDJInfoList(ChamferPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            log.info(">>>>>>>>>>>>>>>>>>>>>>开始查询倒角信息数据, 输入参数: {}", dto);
            List<ChamferInfo> list = JDBCUtils.getForList(conn, ChamferInfo.class, PublicDataSql.pageDataSql(ChamferPlanSql.DJXXDataSql.replace("#{ids}",
                    StringUtil.conversionDataForIn(dto.getIds())),
                    dto.getPageSize(), dto.getCurrentPage()));
            JS.put("data", CollectionUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("total", CollectionUtil.isEmpty(list) || ObjectUtil.isEmpty(list.get(0).getTotal()) ? 0 : list.get(0).getTotal());

            log.info(">>>>>>>>>>>>>>>>>>>>>>查询倒角信息数据结束, 返回结果: {}", JS);
            return JS;
        });
    }

    @Override
    public JSONObject issued(ChamferPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (ObjectUtil.isEmpty(dto) || ObjectUtil.isEmpty(dto.getIds()))
                throw new IllegalArgumentException("ids不能为空");
            List<ChamferInfo> list = JDBCUtils.getForList(conn, ChamferInfo.class, ChamferPlanSql.DJXXDataXFSql, dto.getIds());
            if (CollectionUtil.isEmpty(list))
                throw new RuntimeException("没有找到对应的倒角数据");
            if (list.stream().map(item -> StringUtils.isEmpty(item.getMomby3())).filter(Boolean::booleanValue).count() > 0)
                throw new RuntimeException("未调整顺序,请先排序");
            HashMap<String, Object> map = arrangeData(list);
            getData(HttpUtil.ESB_ZS, HttpUtil.SubmitAPI, HttpUtil.clientId, map);
            String djIds = String.join(",", list.stream()
                    .filter(Objects::nonNull)
                    .map(ChamferInfo::getId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList()));
            Integer res = JDBCUtils.update(conn, ChamferPlanSql.updateDJStatusSql.replace("#{ids}", StringUtil.conversionDataForIn(djIds)));
            if (res == 0)
                throw new RuntimeException("更新倒角信息表数据失败");
            //修改计划表状态
            Integer res01 = JDBCUtils.update(conn, ChamferPlanSql.updateXFStatusSql, dto.getIds());
            if (res01 == 0)
                throw new RuntimeException("更新计划表数据下发状态失败");
            JS.put("info", "下发成功");
            return JS;
        });
    }

    public static JSONObject getData(String url, String operationCode, String clientId, Map<String, Object> map) throws RuntimeException {
        log.error("请求地址:{},请求接口参数:{}", url + "/" + operationCode, JSON.toJSONString(map));
        String str = HttpRequest
                .post(url + "/" + operationCode)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", clientId)
                .header("OperationCode", operationCode)
                .body(JSON.toJSONString(map), "application/json")
                .timeout(5000)
                .execute().body();

        log.error("请求集控接口返回数据:{}", str);
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("100".equals(code)) {
            return data;
        } else {
            throw new RuntimeException(data.get("mesg").toString());
        }
    }

    /**
     * 整理数据
     */
    private HashMap<String, Object> arrangeData(List<ChamferInfo> list) {
        HashMap<String, Object> returnMap = new HashMap<>();
        List<HashMap<String, Object>> returnData = new ArrayList<>();

        // 定义分隔符常量以增强可读性
        final String KEY_SEPARATOR = "~";
        final String SPEC_MAIN_SEPARATOR = "/";
        final String SPEC_SUB_SEPARATOR = "×";

        //处理数据
        Map<Object, List<ChamferInfo>> map = list.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(t -> {
                    String jobNumber = t.getJobNumber() != null ? t.getJobNumber() : "";
                    String partNumber = t.getPartNumber() != null ? t.getPartNumber() : "";
                    return jobNumber + KEY_SEPARATOR + partNumber;
                }));
        map.forEach((k, v) -> {
            HashMap<String, Object> data = new HashMap<>();
            List<HashMap<String, Object>> details = new ArrayList<>();
            String[] keys = k.toString().split(KEY_SEPARATOR);
            data.put("Jobnumber", keys.length > 0 ? keys[0] : "");
            data.put("part_drawing_no", keys.length > 1 ? keys[1] : "");

            for (ChamferInfo in : v) {
                HashMap<String, Object> inMap = new HashMap<>();
                String specifications = in.getSpecifications();
                String outsideDiameter = "";
                String wallThickness = "";
                String materialQuality = "";
                //处理数据外径、壁厚、材质
                if (specifications != null && !specifications.isEmpty()) {
                    String[] mainParts = specifications.split(SPEC_MAIN_SEPARATOR, -1);
                    if (mainParts.length >= 2) {
                        materialQuality = mainParts[1];

                        String[] subParts = mainParts[0].split(SPEC_SUB_SEPARATOR, -1);
                        if (subParts.length >= 2) {
                            outsideDiameter = subParts[0];
                            wallThickness = subParts[1];
                        } else if (subParts.length == 1) {
                            outsideDiameter = subParts[0]; // 默认外径存在
                        }
                    }
                }

                inMap.put("TaskID", in.getId());
                inMap.put("MomBlankinglength", in.getBlankingLength());
                inMap.put("material_quality", materialQuality);
                inMap.put("outside_diameter", outsideDiameter.replace("φ", ""));
//                inMap.put("MomNumber", in.getMomNumber());
                inMap.put("wall_thickness", wallThickness);
                inMap.put("Num", in.getMomNumber());
                inMap.put("broove_1", StringUtil.isNotEmpty(in.getLeftChamfer()) ? 1 : 0);
                inMap.put("broove_2", StringUtil.isNotEmpty(in.getRightChamfer()) ? 1 : 0);
                inMap.put("sequence_no", Integer.parseInt(in.getMomby3()));
                details.add(inMap);
            }
            data.put("detail", details);
            returnData.add(data);
        });
        //添加returnMap数据
        returnMap.put("MineName", "东锅孪生103");
        returnMap.put("api_id", "PostBevelingOrder");
        returnMap.put("data", returnData);
        return returnMap;
    }

    @Override
    public synchronized JSONObject reportDJ(JSONObject dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();


            log.info(">>>>>>>>>>>>>>>>>>>>>>开始倒角报工, 输入参数: {}", dto);
            //检查参数
            checkParam(dto);
            BigDecimal beforeReportQty = ObjectUtil.isEmpty(dto.get("Num")) ? BigDecimal.ONE : dto.getBigDecimal("Num");
            BigDecimal reportQty = ObjectUtil.isEmpty(dto.get("Num")) ? BigDecimal.ONE : dto.getBigDecimal("Num");
            //查询倒角信息表数据
            List<ReportData> dataList = JDBCUtils.getForList(conn, ReportData.class, ChamferPlanSql.queryDJxxSql, dto.get("TaskID"));
            if (CollectionUtil.isEmpty(dataList) || dataList.size() == 0) {
                dataList = JDBCUtils.getForList(conn, ReportData.class, ChamferPlanSql.queryDJxxByPidSql, dto.get("TaskID"));
                if (CollectionUtil.isEmpty(dataList) || dataList.size() == 0)
                    throw new RuntimeException("未查询到该倒角信息!!!");
            }
            for (ReportData data : dataList) {
                if (reportQty.compareTo(new BigDecimal("0")) <= 0)
                    break;
                if ((data.getQty().subtract(data.getCompQty())).compareTo(new BigDecimal("0")) <= 0)
                    continue;
                BigDecimal nowReportQty = new BigDecimal("0");
                if (reportQty.compareTo(data.getQty().subtract(data.getCompQty())) >= 0) {
                    nowReportQty = data.getQty().subtract(data.getCompQty());
                    reportQty = reportQty.subtract(nowReportQty);
                } else {
                    nowReportQty = reportQty;
                    reportQty = BigDecimal.ZERO;
                }
                //更新倒角信息表
                Integer res = JDBCUtils.update(conn, ChamferPlanSql.updateDJXXData(data, nowReportQty), data.getId());
                if (res == 0)
                    throw new RuntimeException("修改倒角信息表数据失败!");
                //更新坡口报工记录
                updateQFReportDataNew(conn, data, nowReportQty, StringUtil.isEmpty(dto.getString("Reportid")) ? UserData.getInstance().getUserIDData() : dto.getString("Reportid"));

            }
            if (reportQty.compareTo(new BigDecimal("0")) == 1)
                throw new RuntimeException("报工数量大于倒角数量!!!");

            List<ReportData> dispatchData = JDBCUtils.getForList(conn, ReportData.class, ChamferPlanSql.queryDispatchDataSql(dataList.get(0)),
                    dataList.get(0).getMomPartOrderPlanId(), dataList.get(0).getMomBlankingLength().toString());
            if (CollectionUtil.isEmpty(dispatchData))
                throw new RuntimeException("未查询到派工单信息!!!");
            //更新派工单以及派工单明细
            updateDispatchData(conn, dispatchData, beforeReportQty);
//            //更新报工记录
            updateReportData(conn, dispatchData, beforeReportQty,
                    StringUtil.isEmpty(dto.getString("Reportid")) ? UserData.getInstance().getUserIDData() : dto.getString("Reportid"));
//            //更新坡口报工记录
//            updateQFReportDataNew(conn, dataList.get(0), beforeReportQty, StringUtil.isEmpty(dto.getString("Reportid")) ? UserData.getInstance().getUserIDData() : dto.getString("Reportid"));
            //更新在制品
            updateZZP(conn, dataList.get(0), beforeReportQty);
            JS.put("info", "倒角报工成功!!!");
            return JS;


        });
    }

    /**
     * 检查参数
     */
    private void checkParam(JSONObject dto) throws RuntimeException {
        if (ObjectUtil.isEmpty(dto))
            throw new IllegalArgumentException("参数为空!!!");
        if (ObjectUtil.isEmpty(dto.get("TaskID")))
            throw new IllegalArgumentException("TaskID参数为空!!!");
    }

    /**
     * 更新派工单以及派工单明细
     */
    private void updateDispatchData(Connection conn, List<ReportData> data, BigDecimal reportQty) throws RuntimeException {
        for (ReportData update : data) {
            if (reportQty.compareTo(BigDecimal.ZERO) == 0)
                break;
            Integer res = 1;
            Integer res1 = 1;
            if (update.getFinishedNum().add(reportQty).compareTo(update.getQty()) == 1) {
                res = JDBCUtils.update(conn, ChamferPlanSql.updateDispatchData(ChamferPlanSql.updateDispatchSql, update, update.getQty().subtract(update.getFinishedNum()), update.getId()));
                res1 = JDBCUtils.update(conn, ChamferPlanSql.updateDispatchData(ChamferPlanSql.updateDisDetailSql, update, update.getQty().subtract(update.getFinishedNum()), update.getLid()));
                reportQty = reportQty.subtract(update.getQty().subtract(update.getFinishedNum()));
            } else {
                res = JDBCUtils.update(conn, ChamferPlanSql.updateDispatchData(ChamferPlanSql.updateDispatchSql, update, reportQty, update.getId()));
                res1 = JDBCUtils.update(conn, ChamferPlanSql.updateDispatchData(ChamferPlanSql.updateDisDetailSql, update, reportQty, update.getLid()));
                reportQty = BigDecimal.ZERO;
            }

            if (res == 0)
                throw new RuntimeException("修改派工单数据失败!");
            if (res1 == 0)
                throw new RuntimeException("修改派工单明细数据失败!");
        }
    }

    /**
     * 更新报工记录
     */
    private void updateReportData(Connection conn, List<ReportData> data, BigDecimal reportQty, String reportWorker) throws RuntimeException {

        for (ReportData insert : data) {
            String mainId = UUID.randomUUID().toString();
            Integer res = JDBCUtils.update(conn, ChamferPlanSql.reportingForWorkMainSql,
                    mainId, insert.getId(), insert.getLid(), reportQty, UserData.getInstance().getUserData());
            if (res == 0)
                throw new RuntimeException("添加报工记录失败!");
            Integer res2 = JDBCUtils.update(conn, ChamferPlanSql.reportingForWorkDetailSql,
                    UUID.randomUUID().toString(), mainId, reportQty, UserData.getInstance().getUserData(), reportWorker);
            if (res2 == 0)
                throw new RuntimeException("添加报工记录明细失败!");
        }

    }

    /**
     * 更新切法报工记录
     */
    private void updateQFReportDataNew(Connection conn, ReportData data, BigDecimal reportQty, String reportWorker) throws RuntimeException {
        Integer res = JDBCUtils.update(conn, ChamferPlanSql.insertBGJLBSql,
                UUID.randomUUID().toString(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                new UserData().getUserData(),
                new UserData().getNowTime().toString(),
                reportQty,
                new UserData().getNowTime().toString(),
                data.getWorkshopid(),
                reportWorker,
                new UserData().getNowTime().toString(),
                data.getId(),
                data.getMomPljlbid()
        );
        if (res == 0)
            throw new RuntimeException("添加坡口报工记录失败!");

    }

    /**
     * 更新在制品
     */
    private void updateZZP(Connection conn, ReportData data, BigDecimal reportQty) throws RuntimeException {
        //查询直管在制品，有则扣
        ReportData zgData = JDBCUtils.getInstance(conn, ReportData.class, ChamferPlanSql.selectQGQtySql,
                data.getMomJobNumber(), data.getMomMaterial(), data.getMomSpecification(), data.getMomBlankingLength().toString());
        if (ObjectUtil.isNotEmpty(zgData)) {
            Integer res = JDBCUtils.update(conn, ChamferPlanSql.reduceZZPQtySql,
                    UserData.getInstance().getUserData(), reportQty, zgData.getId());
        }
        //查询倒角在制品，有则加，无新增
        ReportData djData = JDBCUtils.getInstance(conn, ReportData.class, ChamferPlanSql.selectDJQtyData(data),
                data.getMomJobNumber(), data.getMomMaterial(), data.getMomSpecification(), data.getMomBlankingLength().toString(), data.getMomPartDrawNo());
        if (ObjectUtil.isNotEmpty(djData)) {
            Integer res = JDBCUtils.update(conn, ChamferPlanSql.addZZPQtySql,
                    UserData.getInstance().getUserData(), reportQty, djData.getId());
            if (res == 0)
                throw new RuntimeException("更新倒角在制品数据失败!");
        } else {
            Integer res = JDBCUtils.update(conn, ChamferPlanSql.insertZZPQtySql,
                    UUID.randomUUID().toString(),
                    UserData.getInstance().getUserData(),
                    UserData.getInstance().getUserData(),
                    data.getMomJobNumber(),
                    data.getMomBlankingLength(),
                    reportQty,
                    "倒角",
                    BigDecimal.ONE.toString(),
                    data.getMomMaterial(),
                    data.getMomSpecification(),
                    data.getMomLeftChamfer(),
                    data.getMomRightChamfer(),
                    data.getMomPartDrawNo(),
                    data.getMomLeftChamfer() + data.getMomBlankingLength() + data.getMomRightChamfer()
            );
            if (res == 0)
                throw new RuntimeException("新增倒角在制品数据失败!");
        }

    }

    /**
     * 获取排序表头
     *
     * @param sortMeterHeader
     * @return
     */
    @Override
    public JSONObject getSortMeterHeader(SortMeterHeader sortMeterHeader) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序表头开始");
            JSONObject JS = new JSONObject();
            List<Object> returnList = new ArrayList<>();
            returnList.add(returnHeaderMap("顺序号", "momno"));
            returnList.add(returnHeaderMap("工号", "momjobnumber"));
            returnList.add(returnHeaderMap("部件图号", "mompartno"));
            returnList.add(returnHeaderMap("材质规格", "momspecifications"));
            returnList.add(returnHeaderMap("原料长度", "materiallength"));
            returnList.add(returnHeaderMap("数量", "momnumber"));
            returnList.add(returnHeaderMap("左倒角", "momLeftChamfer"));
            returnList.add(returnHeaderMap("右倒角", "momRightChamfer"));
            JS.put("data", returnList);
            JS.put("info", "获取数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序表头结束");
            return JS;
        });

    }

    /**
     * 获取排序数据
     *
     * @param sortMeterHeader
     * @return
     */
    @Override
    public JSONObject getSortData(SortMeterHeader sortMeterHeader) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据开始");
            List<Object> returnList = new ArrayList<>();
            List<SortMeterHeader> sortMeterHeaders = JDBCUtils.getForList(conn, SortMeterHeader.class, selectDJData(ChamferPlanSql.selectDJXXDataSql, sortMeterHeader), sortMeterHeader.getID());

            // 数据分组汇总
            if (sortMeterHeaders != null && sortMeterHeaders.size() > 0) {
                // 根据MATERIALLENGTH、MOMSPECIFICATIONS、momLeftChamfer、momRightChamfer分组
                Map<String, List<SortMeterHeader>> groupedData = sortMeterHeaders.stream()
                        .collect(Collectors.groupingBy(item -> {
                            String materialLength = item.getMATERIALLENGTH() != null ? item.getMATERIALLENGTH() : "";
                            String momSpecifications = item.getMOMSPECIFICATIONS() != null ? item.getMOMSPECIFICATIONS() : "";
                            String momLeftChamfer = item.getMomLeftChamfer() != null ? item.getMomLeftChamfer() : "";
                            String momRightChamfer = item.getMomRightChamfer() != null ? item.getMomRightChamfer() : "";
                            return materialLength + "~" + momSpecifications + "~" + momLeftChamfer + "~" + momRightChamfer;
                        }));

                // 处理分组数据，汇总数量并记录id
                for (Map.Entry<String, List<SortMeterHeader>> entry : groupedData.entrySet()) {
                    List<SortMeterHeader> groupList = entry.getValue();
                    if (!groupList.isEmpty()) {
                        SortMeterHeader firstItem = groupList.get(0);
                        Map<String, Object> map = new HashMap<>();
                        map.put("id", firstItem.getID());
                        map.put("momno", firstItem.getMOMBY3());
                        map.put("momjobnumber", firstItem.getMOMJOBNUMBER());
                        map.put("mompartno", firstItem.getMOMPARTNO());
                        map.put("momspecifications", firstItem.getMOMSPECIFICATIONS());
                        map.put("materiallength", firstItem.getMATERIALLENGTH());
                        map.put("momLeftChamfer", firstItem.getMomLeftChamfer());
                        map.put("momRightChamfer", firstItem.getMomRightChamfer());

                        // 汇总数量
                        BigDecimal totalNumber = groupList.stream()
                                .map(item -> item.getMOMNUMBER() != null ? item.getMOMNUMBER() : BigDecimal.ZERO)
                                .reduce(BigDecimal.ZERO, BigDecimal::add);
                        map.put("momnumber", totalNumber);

                        // 记录id，用","隔开
                        String ids = groupList.stream()
                                .map(item -> item.getID())
                                .collect(Collectors.joining(","));
                        map.put("ids", ids);
                        map.put("pid", UUID.randomUUID().toString());
                        returnList.add(map);
                    }
                }
            }
            JS.put("data", returnList);
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询表格数据结束");

            return JS;
        });
    }

    public static String selectDJData(String sql, SortMeterHeader sortMeterHeader) {
        if (sortMeterHeader != null) {
            String sort = "";
            if (sortMeterHeader != null && StringUtils.isNotEmpty(sortMeterHeader.getSort()))
                if (sortMeterHeader.getSort().equals("0"))
                    sort = " DESC ";
                else
                    sort = " ASC ";

            sql += " to_number( nvl( xx.momby3, 0 ) ) " + sort + "," +
                    "to_number( xx.MOMNUMBER ) " + sort;

        }
        log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据sql:{}", sql);
        return sql;
    }

    /**
     * 保存排序数据
     *
     * @param list
     * @return
     */
    @Override
    public JSONObject saveSortData(List<HashMap<String, Object>> list) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            JS.put("info", "保存数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询排序数据开始");
            for (HashMap<String, Object> map : list) {
                List<SortMeterHeader> noList = JDBCUtils.getForList(conn, SortMeterHeader.class, ChamferPlanSql.getDJSXHSql, map.get("ids"));
                if (CollectionUtil.isNotEmpty(noList) && noList.size() > 0) {
                    long count = noList.stream().filter(t -> StringUtils.isNotEmpty(t.getMOMBY3())).count();
                    if (count > 0) {
                        throw new RuntimeException("顺序号已存在,不可修改!");
                    } else {
                        Integer res = JDBCUtils.update(conn, ChamferPlanSql.updateDJSXHSql, map.get("momno").toString(), map.get("pid"), map.get("ids"));
                        if (res == 0) {
                            throw new RuntimeException("保存数据失败!");
                        }
                    }
                }
            }
            log.info(">>>>>>>>>>>>>>>>>>>>>>保存数据结束");
            return JS;
        });
    }

    private Map<String, String> returnHeaderMap(String lm, String zd) {
        Map<String, String> map = new HashMap<>();
        map.put("lm", lm);
        map.put("zd", zd);
        return map;
    }
}
