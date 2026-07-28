package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomljkzjjh.entity.HoleAssemblyDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.sql.FlawDetectionPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.service.ThirdPartyApiService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.thirdPartyApi.sql.ApiSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.PuMethod;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.StringUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.UserData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.*;
import java.util.stream.Collectors;

import static com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.service.impl.MaterialPreparationPlanServiceImpl106.handleException;

/**
 * @author LJ
 * @date 2025/4/29$
 * @see
 */
@Slf4j
@Service
public class ThirdPartyApiServiceImpl implements ThirdPartyApiService {
    JDBCUtils jdbcutils = new JDBCUtils();

    @Override
    public JSONObject partProcessParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求各部件备料的工艺参数数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各部件备料的工艺参数数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            BigDecimal data = jdbcutils.getValue(conn, ApiSql.partProcessParametersSql, workNumber, componentDrawingNumber);

            JS.put("knifeEdgesNumber", data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各部件备料的工艺参数数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject elbowProcessParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求各零件弯管的工艺参数数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各零件弯管的工艺参数数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            List<BendingGroup> data = jdbcutils.getForList(conn, BendingGroup.class, ApiSql.elbowProcessParametersSql, workNumber, componentDrawingNumber);

            JS.put("bendingGroup", data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各零件弯管的工艺参数数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject spellingProcessParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求各部件自动焊的工艺参数数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各部件自动焊的工艺参数数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            List<SpellingMethod> data = jdbcutils.getForList(conn, SpellingMethod.class, ApiSql.spellingProcessParametersSql, workNumber, componentDrawingNumber);
            JS.put("Method", data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各部件自动焊的工艺参数数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject holeAssemblyProcessParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求孔组件的工艺参数数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求孔组件的工艺参数数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            List<HoleAssemblyDetail> wgData = jdbcutils.getForList(conn, HoleAssemblyDetail.class, ApiSql.getWGDataSql,
                    workNumber,
                    componentDrawingNumber);
            List<Map<String, Object>> returnData = new ArrayList<>();
            if (wgData == null || wgData.size() == 0) {
                JS.put("holeComponents", returnData);
                return JS;
            }
            Map<String, List<HoleAssemblyDetail>> data = wgData.stream().collect(Collectors.groupingBy(HoleAssemblyDetail::getCOMPONENTDRAWINGNUMBER));
            for (Map.Entry<String, List<HoleAssemblyDetail>> details : data.entrySet()) {
                List<HoleAssemblyDetail> holeAssemblyDetailList = details.getValue();
                //计算焊缝米数
                for (int j = 0; j < holeAssemblyDetailList.size(); j++) {
                    String strNo = holeAssemblyDetailList.get(j).getCOMPONENTDRAWINGNUMBER().split("-")[holeAssemblyDetailList.get(j).getCOMPONENTDRAWINGNUMBER().split("-").length - 1]
                            .replaceAll("[^0-9]", "");
                    holeAssemblyDetailList.get(j).setSerNo(Integer.parseInt(strNo));
                }
                List<HoleAssemblyDetail> wgDataNew = holeAssemblyDetailList.stream().sorted(Comparator.comparing(HoleAssemblyDetail::getSerNo)).collect(Collectors.toList());
                BigDecimal head = new BigDecimal("0");
                BigDecimal tail = new BigDecimal("0");
                for (int j = 0; j < wgDataNew.size(); j++) {
                    BigDecimal add = wgDataNew.get(j).getMOMSTRAIGHTLENGTH1()
                            .add(wgDataNew.get(j).getMOMSTRAIGHTLENGTH2())
                            .add(wgDataNew.get(j).getMOMSTRAIGHTLENGTH3())
                            .add(wgDataNew.get(j).getMOMSTRAIGHTLENGTH4());
                    if (j == 0 || j == wgDataNew.size() - 1) {
                        head = head.add(add);
                    } else
                        tail = tail.add(add);
                }
                head = head.multiply(new BigDecimal("2"));
                tail = tail.multiply(new BigDecimal("4"));
                Map<String, Object> map = new HashMap<>();
                map.put("TubeScreenDrawingNumber", wgDataNew.get(0).getCOMPONENTDRAWINGNUMBER());
                map.put("weldSeamMeter", head.add(tail));
                map.put("reinforceMeter", (head.add(tail)).divide(new BigDecimal("2"), 2, RoundingMode.HALF_UP));
                returnData.add(map);
            }
            JS.put("holeComponents", returnData);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求孔组件的工艺参数数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject waterPressureProcessParameters(String startTime, String endTime) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据时间范围请求已完工的部件图号，以水压工序作为截止获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据时间范围请求已完工的部件图号，以水压工序作为截止获取数据开始, 输入参数workNumber:" + startTime + ",componentDrawingNumber:" + endTime);

            List<WaterPressureData> data = jdbcutils.getForList(conn, WaterPressureData.class, ApiSql.getWaterPressureData(startTime, endTime));
            JS.put("data", data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据时间范围请求已完工的部件图号，以水压工序作为截止获取数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject materialParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求焊材的参数数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求焊材的参数数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            List<MaterialData> data = jdbcutils.getForList(conn, MaterialData.class, ApiSql.getMaterialSql,
                    workNumber,
                    componentDrawingNumber);

            JS.put("weldingConsumable", ObjectUtil.isEmpty(data)?new ArrayList<>():data);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求焊材的参数数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject bLAndJcProcessParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求经过的大工序（备料、接长）获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求经过的大工序（备料、接长）获取数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            //备料
            blQuery(workNumber, componentDrawingNumber, JS, conn);
            //接长
            jcQuery(workNumber, componentDrawingNumber, JS, conn);
            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求经过的大工序（备料、接长）获取数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }
    @Override
    public JSONObject bigProcessParameters(String workNumber, String componentDrawingNumber) {
        JSONObject JS = new JSONObject();
        JS.put("info", "根据工号、部件图号请求各零件经过的大工序（其他工序）获取数据成功!");
        JS.put("status", 200);
        Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各零件经过的大工序（其他工序）获取数据开始, 输入参数workNumber:" + workNumber + ",componentDrawingNumber:" + componentDrawingNumber);
            if (StringUtils.isEmpty(workNumber))
                throw new RuntimeException("工号不能为空!");
            if (StringUtils.isEmpty(componentDrawingNumber))
                throw new RuntimeException("部件图号不能为空!");
            Map<String, String> params = new HashMap<>();
            params.put("workNumber", workNumber);
            params.put("componentDrawingNumber", componentDrawingNumber);
            params.put("ljlb","弯管");
            //弯管
            query("bendCompleted","bendCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);
            params.put("ljlb","次大屏,小屏");
            //自动焊
            query("autoWeldCompleted","autoWeldCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);
            //孔组件
            params.put("ljlb","孔组件");
            params.put("processNo","M811051320");
            query("holeProcessingCompleted","holeProcessingCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);
            params.remove("ljlb");
            //固定焊
            params.put("processNo","GDH");
            query("fixedWeldCompleted","fixedWeldCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);
            //龙门焊
            params.put("processNo","M2024031901");
            query("gantryWeldCompleted","gantryWeldCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);
            //装配
            params.put("processNo","M211011320");
            query("assemblyCompleted","assemblyCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);
            //销钉焊
            params.put("processNo","M211011318");
            query("pinWeldCompleted","pinWeldCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);

            //热处理
            params.put("processNo","M511011301");
            query("heatTreatmentCompleted","heatTreatmentCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);

            //水压
            params.put("processNo","M821101300,M822011302");
            query("waterTreatmentCompleted","waterTreatmentCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);

            //油包
            params.put("processNo","M672151300");
            query("paintTreatmentCompleted","paintTreatmentCompletedTime",ApiSql.returnSql(params,0),ApiSql.returnSql(params,1), JS, conn);

            conn.commit();
        } catch (SQLException e) {
            handleException(conn, JS, e, "数据库操作失败");
        } catch (IllegalArgumentException e) {
            handleException(conn, JS, e, "参数校验失败");
        } catch (Exception e) {
            handleException(conn, JS, e, "系统异常,异常信息");
        } finally {
            log.info(">>>>>>>>>>>>>>>>>>>>>>根据工号、部件图号请求各零件经过的大工序（其他工序）获取数据结束");
            JDBCUtils.closeResource(conn, null, null);
        }
        return JS;
    }

    @Override
    public JSONObject weldData(String momJobNumber, String momPartDrawNo) {
        return PuMethod.method(conn -> {

            JSONObject JS = new JSONObject();
            try {
                // 校验输入数据
                if (StringUtils.isEmpty(momJobNumber)) {
                    throw new IllegalArgumentException("查询焊缝数据参数momJobNumber不能为空！");
                }
                if (StringUtils.isEmpty(momPartDrawNo)) {
                    throw new IllegalArgumentException("查询焊缝数据参数momPartDrawNo不能为空！");
                }
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询焊缝数据开始,参数momJobNumber:{},参数momPartDrawNo:{}", momJobNumber, momPartDrawNo);
                WeldData weldData = JDBCUtils.getInstance(conn, WeldData.class, ApiSql.getWeldDataSql,
                        momJobNumber, momPartDrawNo,momJobNumber, momPartDrawNo);
                JS.put("data", weldData == null ? new WeldData() : weldData);
                JS.put("info", "查询焊缝数据成功!");

            } catch (Exception e) {
                throw new RuntimeException(e.getLocalizedMessage());
            } finally {
                log.info(">>>>>>>>>>>>>>>>>>>>>>查询焊缝数据结束");
            }
            return JS;
        });
    }

    @Override
    public JSONObject submitShipmentInformation106() {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<ShipmentInformation> data = jdbcutils.getForList(conn, ShipmentInformation.class, ApiSql.getShipmentInformationSql);
            JS.put("data", CollectionUtil.isEmpty(data)? new ArrayList<>():data);
            JS.put("info", "获取报交发运信息成功!");
            return JS;
        });
    }

    @Override
    public JSONObject momJobCompletion(JSONObject json) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送工号完成情况开始");
            if (ObjectUtil.isEmpty(json.getString("dataTime")))
                throw new IllegalArgumentException("请选择具体的年月时间进行查询");
            JSONObject JS = new JSONObject();
            List<JobCompletion> data = JDBCUtils.getForList(conn, JobCompletion.class, ApiSql.getMomJobCompletion(json.getString("dataTime")));
            if(CollectionUtil.isNotEmpty( data))
                for (JobCompletion comp: data) {
                    BigDecimal completedRatio = JDBCUtils.getValue(conn,ApiSql.queryCompRatioSql,comp.getMomJobNumber(),json.getString("dataTime"));
                    comp.setCompletedRatio(completedRatio == null ? BigDecimal.ZERO : completedRatio);
                }
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "MOM推送工号完成情况成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送工号完成情况结束");
            return JS;
        });
    }

    @Override
    public JSONObject momPartCompletion(JSONObject json) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送工号、部件图号的备料、机加、装配完成情况开始");
            if (ObjectUtil.isEmpty(json.getString("jobNumber")))
                throw new IllegalArgumentException("请选择正确的工号数据");
            if (ObjectUtil.isEmpty(json.getString("dataTime")))
                throw new IllegalArgumentException("请选择具体的年月时间进行查询");
            JSONObject JS = new JSONObject();
            List<PartCompletion> data = JDBCUtils.getForList(conn, PartCompletion.class, ApiSql.getMomPartCompletionSql, json.getString("jobNumber"),
                    json.getString("dataTime"),
                    json.getString("jobNumber"),
                    json.getString("dataTime"));
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "MOM推送工号、部件图号的备料、机加、装配完成情况成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送工号、部件图号的备料、机加、装配完成情况完成");
            return JS;
        });
    }
    @Override
    public JSONObject momCompCompletion(JSONObject json) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送工号、部件图号的零件完成情况开始");
            if (ObjectUtil.isEmpty(json.getString("jobNumber")))
                throw new IllegalArgumentException("请选择正确的工号数据");
            if (ObjectUtil.isEmpty(json.getString("partDrawNo")))
                throw new IllegalArgumentException("请选择正确的部件图号数据");
            if (ObjectUtil.isEmpty(json.getString("serialNo")))
                throw new IllegalArgumentException("请选择正确的零件序号数据");

            List<CompCompletion> dataList = JDBCUtils.getForList(conn, CompCompletion.class,
                    ApiSql.getMomCompCompletionData(json.getString("serialNo")),
                    json.getString("jobNumber"),
                    json.getString("partDrawNo"));

            List<CompCompletion> treeData = buildCompCompletionTree(dataList);

            JSONObject JS = new JSONObject();
            JS.put("data", treeData);
            JS.put("info", "MOM推送工号、部件图号的零件完成情况成功!");
            return JS;
        });
    }

    private List<CompCompletion> buildCompCompletionTree(List<CompCompletion> dataList) {
        if (CollectionUtil.isEmpty(dataList)) {
            return new ArrayList<>();
        }

        Map<String, CompCompletion> nodeMap = new LinkedHashMap<>();
        List<CompCompletion> rootNodes = new ArrayList<>();

        for (CompCompletion data : dataList) {
            data.setChildren(new ArrayList<>());

            String serialNo = data.getSerialNo();
            nodeMap.put(serialNo, data);

            int lastSlashIndex = serialNo.lastIndexOf("/");
            int lastDashIndex = serialNo.lastIndexOf("-");

            if (lastSlashIndex == -1 && lastDashIndex == -1) {
                rootNodes.add(data);
            } else {
                int splitIndex = lastSlashIndex > lastDashIndex ? lastSlashIndex : lastDashIndex;
                String parentSerialNo = serialNo.substring(0, splitIndex);

                CompCompletion parentNode = nodeMap.get(parentSerialNo);
                if (parentNode != null) {
                    parentNode.getChildren().add(data);
                } else {
                    rootNodes.add(data);
                }
            }
        }

        return rootNodes;
    }

    @Override
    public JSONObject momAssemblyProgress(JSONObject json) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送装配件进度开始");
            if(ObjectUtil.isEmpty(json.getString("jobNumber")))
                throw new IllegalArgumentException("请选择正确的工号数据");
            if(ObjectUtil.isEmpty(json.getString("partDrawNo")))
                throw new IllegalArgumentException("请选择正确的部件图号数据");
            JSONObject JS = new JSONObject();
            List<AssemblyProgressData> data = JDBCUtils.getForList(conn, AssemblyProgressData.class, ApiSql.getMomAssemblyProgressSql,json.getString("jobNumber"),json.getString("partDrawNo"));
            JS.put("data", CollectionUtil.isEmpty(data)? new ArrayList<>():data);
            JS.put("info", "MOM推送装配件进度成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送装配件进度完成");
            return JS;
        });
    }

    @Override
    public JSONObject momOutSourcingCompletion(JSONObject json) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送外购件齐套情况开始");
            if(ObjectUtil.isEmpty(json.getString("jobNumber")))
                throw new IllegalArgumentException("请选择正确的工号数据");
            if(ObjectUtil.isEmpty(json.getString("partDrawNo")))
                throw new IllegalArgumentException("请选择正确的部件图号数据");
            JSONObject JS = new JSONObject();
            List<OutSourcingCompletion> data = JDBCUtils.getForList(conn, OutSourcingCompletion.class, ApiSql.getMomOutSourcingCompletionSql,json.getString("jobNumber"),json.getString("partDrawNo"));
            JS.put("data", CollectionUtil.isEmpty(data)? new ArrayList<>():data);
            JS.put("info", "MOM推送外购件齐套情况成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送外购件齐套情况完成");
            return JS;
        });
    }
    @Override
    public JSONObject momResultFeedback(JSONArray array) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM接收结果反馈开始,参数:{}", array);
            JSONObject JS = new JSONObject();
            if(ObjectUtil.isEmpty(array))
                throw new IllegalArgumentException("请检查参数格式是否正确!!!");
            List<ResultFeedback> list =array.toJavaList(ResultFeedback.class);
            for (ResultFeedback data : list) {
                if(StringUtils.isEmpty(data.getQualified()))
                    throw new IllegalArgumentException("参数qualified为空!!!");
                if(StringUtils.isEmpty(data.getWeldQcTaskId()))
                    throw new IllegalArgumentException("参数weldQcTaskId为空!!!");
                JDBCUtils.update(conn, ApiSql.updateMomResultFeedbackSql, data.getQualified(),data.getWeldQcTaskId());
                if(CollectionUtil.isEmpty(data.getDetails()))
                    throw new IllegalArgumentException("参数details为空!!!");
                for (ResultDetail detail : data.getDetails()) {
                    checkout(detail);
                    Integer res=JDBCUtils.update(conn, ApiSql.insertMomResultFeedbackDetailSql,
                            UUID.randomUUID().toString(),
                            detail.getFeedBackDate(),
                            detail.getFeedBackText(),
                            UserData.getInstance().getUserData(),
                            UserData.getInstance().getUserIDData(),
                            new UserData().getNowTime(),
                            detail.getUserName(),
                            new UserData().getNowTime(),
                            data.getWeldQcTaskId(),
                            detail.getDefectNum(),
                            detail.getGph(),
                            detail.getQcNum(),
                            detail.getZfm()
                    );
                    if(res==0)
                        throw new IllegalArgumentException("MOM接收结果反馈失败!!!");
                }
            }
            JS.put("info", "MOM接收结果反馈成功!");
            return JS;
        });
    }

    @Override
    public JSONObject momEntrustReturnData(JSONArray array) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送委托退回数据开始,参数:{}", array);
            JSONObject JS = new JSONObject();
            if(ObjectUtil.isEmpty(array))
                throw new IllegalArgumentException("请检查参数格式是否正确!!!");

            List<EntrustReturn> list = array.toJavaList(EntrustReturn.class);
            UserData userData = UserData.getInstance();

            for (EntrustReturn data : list) {
                checkOutData(data);

                WeldQcTask weldQcTask = JDBCUtils.getInstance(conn, WeldQcTask.class, ApiSql.queryWeldQcTaskByIdSql, data.getWeldQcTaskId());
                if(ObjectUtil.isEmpty(weldQcTask))
                    throw new IllegalArgumentException("未找到探伤任务ID为" + data.getWeldQcTaskId() + "的数据!!!");

                String mainId = UUID.randomUUID().toString();
                Integer res = JDBCUtils.update(conn, FlawDetectionPlanSql.insertWithdrawalMainSql,
                        mainId,
                        weldQcTask.getJobNumber(),
                        weldQcTask.getPartDrawingNumber(),
                        "0",
                        data.getMomWithdrawalReason(),
                        data.getMomWithdrawalPerson(),
                        data.getMomWithdrawalTime(),
                        userData.getUserData(),
                        userData.getNowTime().toString()
                );

                if (res <= 0) {
                    throw new RuntimeException("新增撤回申请主表数据失败!!");
                }

                String detailId = UUID.randomUUID().toString();
                res = JDBCUtils.update(conn, FlawDetectionPlanSql.insertWithdrawalDetailSql,
                        detailId,
                        mainId,
                        data.getWeldQcTaskId(),
                        weldQcTask.getBaseMetal(),
                        weldQcTask.getBaseMetalDiameter(),
                        weldQcTask.getBaseMetalThickness(),
                        weldQcTask.getSonMetal(),
                        weldQcTask.getSonMetalDiameter(),
                        weldQcTask.getSonMetalThickness()
                );

                if (res <= 0) {
                    throw new RuntimeException("新增撤回申请明细表数据失败!!");
                }

                //更新qctask表delegateIssue字段
                res = JDBCUtils.update(conn, ApiSql.updateDelegateIssueSql, data.getWeldQcTaskId());
                if (res <= 0) {
                    throw new RuntimeException("更新qctask表字段失败!!");
                }
            }

            JS.put("info", "MOM推送委托退回数据成功!");
            log.info(">>>>>>>>>>>>>>>>>>>>>>MOM推送委托退回数据结束");
            return JS;
        });
    }

    private void checkOutData(EntrustReturn data) throws IllegalArgumentException{
        if(StringUtils.isEmpty(data.getWeldQcTaskId()))
            throw new IllegalArgumentException("参数weldQcTaskId为空!!!");
        if(StringUtils.isEmpty(data.getMomWithdrawalReason()))
            throw new IllegalArgumentException("参数momWithdrawalReason为空!!!");
        if(StringUtils.isEmpty(data.getMomWithdrawalPerson()))
            throw new IllegalArgumentException("参数momWithdrawalPerson为空!!!");
        if(StringUtils.isEmpty(data.getMomWithdrawalTime()))
            throw new IllegalArgumentException("参数momWithdrawalTime为空!!!");
    }

    private void checkout(ResultDetail detail) throws IllegalArgumentException{
        if(ObjectUtil.isEmpty(detail.getDefectNum()))
            throw new IllegalArgumentException("参数defectNum为空!!!");
        if(StringUtils.isEmpty(detail.getFeedBackDate()))
            throw new IllegalArgumentException("参数feedBackDate为空!!!");
        if (StringUtils.isEmpty(detail.getFeedBackText()))
            throw new IllegalArgumentException("参数feedBackText为空!!!");
        if(StringUtils.isEmpty(detail.getGph()))
            throw new IllegalArgumentException("参数gph为空!!!");
        if(ObjectUtil.isEmpty(detail.getQcNum()))
            throw new IllegalArgumentException("参数qcNum为空!!!");
        if (StringUtils.isEmpty(detail.getUserName()))
            throw new IllegalArgumentException("参数userName为空!!!");
        if(StringUtils.isEmpty(detail.getZfm()))
            throw new IllegalArgumentException("参数zfm为空!!!");
    }

    private void jcQuery(String workNumber, String componentDrawingNumber, JSONObject JS, Connection conn) {
        BigDecimal jcStatus = jdbcutils.getValue(conn, ApiSql.getJCStatusSql, workNumber, componentDrawingNumber);
        boolean lengthStatus = (jcStatus == null || jcStatus.intValue() == 0) ? false : true;
        JS.put("lengthComplete", lengthStatus);
        if (lengthStatus) {
            BigDecimal jcjhStatus = jdbcutils.getValue(conn, ApiSql.getJCJHStatusSql, workNumber, componentDrawingNumber);
            if (jcjhStatus == null || jcjhStatus.intValue() == 0) {
                JS.put("lengthCompleteTime", "");
            } else {
                String lengthCompleteTime = jdbcutils.getValue(conn, ApiSql.getJCJHDateSql, workNumber, componentDrawingNumber);
                if (StringUtils.isNotEmpty(lengthCompleteTime)) {
                    JS.put("lengthCompleteTime", lengthCompleteTime);
                } else {
                    JS.put("lengthCompleteTime", "");
                }
            }
        } else {
            JS.put("lengthCompleteTime", "");
        }
    }
    private void query(String completed, String completedTime, String sql1, String sql2,JSONObject JS, Connection conn) {
        BigDecimal result = jdbcutils.getValue(conn, sql1);
        boolean status = (result == null || result.intValue() == 0) ? false : true;
        JS.put(completed, status);
        if (status) {
            String preparationCompleteTime = jdbcutils.getValue(conn, sql2);
            if (StringUtils.isNotEmpty(preparationCompleteTime)) {
                JS.put(completedTime, preparationCompleteTime);
            } else {
                JS.put(completedTime, "");
            }
        } else {
            JS.put(completedTime, "");
        }
    }
    private void blQuery(String workNumber, String componentDrawingNumber, JSONObject JS, Connection conn) {
        BigDecimal blStatus = jdbcutils.getValue(conn, ApiSql.getBLStatusSql, workNumber, componentDrawingNumber);
        boolean preparationStatus = (blStatus == null || blStatus.intValue() == 0) ? false : true;
        JS.put("preparationComplete", preparationStatus);
        if (preparationStatus) {
            String preparationCompleteTime = jdbcutils.getValue(conn, ApiSql.getBLDateSql, workNumber, componentDrawingNumber);
            if (StringUtils.isNotEmpty(preparationCompleteTime)) {
                JS.put("preparationCompleteTime", preparationCompleteTime);
            } else {
                JS.put("preparationCompleteTime", "");
            }
        } else {
            JS.put("preparationCompleteTime", "");
        }
    }

    @Override
    public JSONObject tubePanelNodeCompletion(String componentOrderIds, String type) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>管屏节点完成接口开始,参数:componentOrderIds={}, type={}", componentOrderIds, type);

            if (ObjectUtil.isEmpty(componentOrderIds)) {
                throw new IllegalArgumentException("零件订单ID列表不能为空");
            }

            if (ObjectUtil.isEmpty(type)) {
                throw new IllegalArgumentException("类型不能为空");
            }

            if (!"0".equals(type) && !"1".equals(type)) {
                throw new IllegalArgumentException("类型参数错误，0:发运 1:装配");
            }

            UserData userData = UserData.getInstance();

            // 将逗号分隔的ID字符串转换为数组
            String[] idArray = componentOrderIds.split(",");

            int successCount = 0;
            int failCount = 0;
            StringBuilder failedIds = new StringBuilder();

            for (String componentOrderId : idArray) {
                try {
                    componentOrderId = componentOrderId.trim();
                    if (ObjectUtil.isEmpty(componentOrderId)) {
                        continue;
                    }

                    Integer res = 0;

                    if ("0".equals(type)) {
                        res = jdbcutils.update(conn, ApiSql.updateIsShippedSql, "1", new UserData().getNowTime(), userData.getUserData(), componentOrderId);
                        log.info("更新零件订单{}的发运状态为是", componentOrderId);
                    } else if ("1".equals(type)) {
                        res = jdbcutils.update(conn, ApiSql.updateAssemblyTransferSql, "1", new UserData().getNowTime(), userData.getUserData(), componentOrderId);
                        log.info("更新零件订单{}的装配转序状态为是", componentOrderId);
                    }

                    if (res > 0) {
                        successCount++;
                    } else {
                        failCount++;
                        if (failedIds.length() > 0) {
                            failedIds.append(",");
                        }
                        failedIds.append(componentOrderId);
                        log.warn("更新零件订单{}状态失败", componentOrderId);
                    }
                } catch (Exception e) {
                    failCount++;
                    if (failedIds.length() > 0) {
                        failedIds.append(",");
                    }
                    failedIds.append(componentOrderId);
                    log.error("更新零件订单{}时发生异常: {}", componentOrderId, e.getMessage());
                }
            }

            JSONObject JS = new JSONObject();
            JS.put("info", "管屏节点完成接口执行完成!");
            JS.put("status", 200);
            JS.put("totalCount", idArray.length);
            JS.put("successCount", successCount);
            JS.put("failCount", failCount);
            JS.put("failedIds", failedIds.toString());
            JS.put("type", "0".equals(type) ? "发运" : "装配");

            log.info(">>>>>>>>>>>>>>>>>>>>>>管屏节点完成接口结束,成功:{},失败:{}", successCount, failCount);
            return JS;
        });
    }
    @Override
    public JSONObject keroseneInspectionRate(String date) {
        return PuMethod.method(conn -> {
            log.info(">>>>>>>>>>>>>>>>>>>>>>查询煤油渗漏检查合格率数据开始, 输入参数date:" + date);

            if (StringUtils.isEmpty(date)) {
                throw new IllegalArgumentException("日期不能为空!");
            }

            if (!date.matches("\\d{4}-\\d{2}") && !date.matches("\\d{4}")) {
                throw new IllegalArgumentException("日期格式不正确,请使用yyyy或yyyy-mm格式!");
            }

            JSONObject JS = new JSONObject();

            List<Map<String, Object>> data;
            if (date.matches("\\d{4}-\\d{2}")) {
                data = JDBCUtils.queryForList(
                        conn,
                        ApiSql.getKeroseneInspectionRateSql(date),
                        date,
                        date
                );
            } else {
                data = JDBCUtils.queryForList(
                        conn,
                        ApiSql.getKeroseneInspectionRateSql(date),
                        date
                );
            }

            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("info", "查询煤油渗漏检查合格率数据成功!");

            log.info(">>>>>>>>>>>>>>>>>>>>>>查询煤油渗漏检查合格率数据结束, 返回{}条记录", data == null ? 0 : data.size());
            return JS;
        });
    }
}
