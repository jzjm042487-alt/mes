package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.write.style.column.LongestMatchColumnWidthStyleStrategy;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.chamferPlan103.service.impl.ChamferPlanServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.DelegationIssuance;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.DelegationIssuanceDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.DelegationRecord;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.Diagram;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.entity.dto.DelegationIssuanceDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.logo.logoBase64;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.service.DelegationIssuanceService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.sql.DelegationIssuanceSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.vo.DelegationIssuanceVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;

import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.properties.VerticalAlignment;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import javax.servlet.http.HttpServletResponse;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/18$
 * @see
 */
@Service
@Slf4j
public class DelegationIssuanceServiceImpl implements DelegationIssuanceService {
    @Override
    public JSONObject delegationIssuanceIndex(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<DelegationIssuance> list = JDBCUtils.getForList(conn, DelegationIssuance.class, DelegationIssuanceSql.queryDelegationIssuanceIndexData(dto));
            JS.put("data", StringUtils.isNotEmpty(list) ? list : new ArrayList<>());
            JS.put("total", StringUtils.isNotEmpty(list) ? list.get(0).getTotal() : 0);
            JS.put("info", "查询委托下发首页数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject delegationIssuanceDetail(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<DelegationIssuanceDetail> list = JDBCUtils.getForList(conn, DelegationIssuanceDetail.class, DelegationIssuanceSql.queryDelegationIssuanceDetailData(dto));
            JS.put("data", StringUtils.isNotEmpty(list) ? list : new ArrayList<>());
            JS.put("total", StringUtils.isNotEmpty(list) ? list.get(0).getTotal() : 0);
            JS.put("info", "查询委托下发详情数据成功!");
            return JS;
        });
    }

    @Override
    public JSONObject delegationIssuance(DelegationIssuanceVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
//            List<DelegationIssuanceDetail> list = JDBCUtils.getForList(conn, DelegationIssuanceDetail.class, DelegationIssuanceSql.queryDelegationIssuanceXfSql,
//                    dto.getJobNumber(), dto.getPartDrawingNumber());
//            if (StringUtils.isNotEmpty(list))
//            updateDelegationIssuance(list.stream().map(DelegationIssuanceDetail::getId).collect(Collectors.toList()));
            if(StringUtils.isEmpty(vo.getList())&&vo.getList().size()<=0)
                throw new RuntimeException("请选择委托下发明细数据!");
            //请求委托PDF上传接口数据
            List<DelegationIssuanceDetail> list1 = vo.getList();
            List<Diagram> diagramList = JDBCUtils.getForList(conn, Diagram.class,
                    DelegationIssuanceSql.queryDiagramData,
                    list1.get(0).getJobNumber(), list1.get(0).getPartDrawingNumber(),
                    list1.get(0).getJobNumber(), list1.get(0).getPartDrawingNumber());
            String factoryName = getFactoryName(conn, list1.get(0).getJobNumber(),list1.get(0).getPartDrawingNumber());
            if (StringUtils.isNotEmpty(list1)) {
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                // 生成PDF二进制文件并直接写入响应流
                try {

                    generatePdf(list1, diagramList,  outputStream, factoryName);
                    // 将生成的PDF文件流封装在map中
                    Map<String, Object> fileMap = new HashMap<>();
                    fileMap.put("multipartFile", outputStream.toByteArray());
                    String id = uploadDelegationIssuance(HttpUtil.ESB_CS + "/" + HttpUtil.uploadSingleFileAndReturnId, HttpUtil.uploadSingleFileAndReturnId, fileMap);
                    if (StringUtils.isNotEmpty(id)) {
                        Integer res = JDBCUtils.update(conn,
                                DelegationIssuanceSql.updateWeldPdfFileidSql.replace("#{ids}",
                                        StringUtils.conversionDataForIn(list1.stream().map(DelegationIssuanceDetail::getId).collect(Collectors.joining(",")))),
                                id.replaceAll("\"", ""));
                        if (res == 0)
                            throw new RuntimeException("更新委托下发表的pdf字段失败!!!");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            JS.put("info", "委托下发成功!");
            return JS;
        });
    }

    @Override
    public JSONObject delegationIssuance104(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();

            if(StringUtils.isEmpty(dto.getJobNumber()))
                throw new IllegalArgumentException("工号不能为空!!!");
            if(StringUtils.isEmpty(dto.getPartDrawingNumber()))
                throw new IllegalArgumentException("部件图号不能为空!!!");

            List<DelegationIssuanceDetail> list = JDBCUtils.getForList(conn, DelegationIssuanceDetail.class, DelegationIssuanceSql.queryDelegationIssuanceDetailData(dto));
//            if (StringUtils.isNotEmpty(list))
//            updateDelegationIssuance(list.stream().map(DelegationIssuanceDetail::getId).collect(Collectors.toList()));

            //请求委托PDF上传接口数据
            List<DelegationIssuanceDetail> list1 = list;
            List<Diagram> diagramList = JDBCUtils.getForList(conn, Diagram.class,
                    DelegationIssuanceSql.queryDiagramData,
                    list1.get(0).getJobNumber(), list1.get(0).getPartDrawingNumber(),
                    list1.get(0).getJobNumber(), list1.get(0).getPartDrawingNumber());
            String factoryName = getFactoryName(conn, list1.get(0).getJobNumber(),list1.get(0).getPartDrawingNumber());
            if (StringUtils.isNotEmpty(list1)) {
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                // 生成PDF二进制文件并直接写入响应流
                try {

                    generatePdf(list1, diagramList,  outputStream,factoryName);
                    // 将生成的PDF文件流封装在map中
                    Map<String, Object> fileMap = new HashMap<>();
                    fileMap.put("multipartFile", outputStream.toByteArray());
                    String id = uploadDelegationIssuance(HttpUtil.ESB_CS + "/" + HttpUtil.uploadSingleFileAndReturnId, HttpUtil.uploadSingleFileAndReturnId, fileMap);
                    if (StringUtils.isNotEmpty(id)) {
                        Integer res = JDBCUtils.update(conn,
                                DelegationIssuanceSql.updateWeldPdfFileidSql.replace("#{ids}",
                                        StringUtils.conversionDataForIn(list1.stream().map(DelegationIssuanceDetail::getId).collect(Collectors.joining(",")))),
                                id.replaceAll("\"", ""));
                        if (res == 0)
                            throw new RuntimeException("更新委托下发表的pdf字段失败!!!");
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            JS.put("info", "委托下发成功!");
            return JS;
        });
    }
    private String getFactoryName(Connection conn, String jobNumber, String partDrawingNumber) {
        Map<String, Object> factoryData= JDBCUtils.queryForMap(conn,
                DelegationIssuanceSql.queryFactoryDataSql,
                jobNumber, partDrawingNumber);
        return factoryData.get("momFactoryShortName").toString();
    }
    @Override
    public JSONObject issueDelegation102(DelegationIssuanceVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if(StringUtils.isEmpty(vo.getList())&&vo.getList().size()<=0)
                throw new RuntimeException("请选择委托下发明细数据!");
            List<DelegationIssuanceDetail> list = vo.getList();
            List<Diagram> diagramList = JDBCUtils.getForList(conn, Diagram.class,
                    DelegationIssuanceSql.queryDiagramData,
                    list.get(0).getJobNumber(), list.get(0).getPartDrawingNumber(),
                    list.get(0).getJobNumber(), list.get(0).getPartDrawingNumber());
            if (CollectionUtil.isEmpty(list))
                throw new RuntimeException("未查询到委托下发数据");
            HashMap<String, Object> map = arrangeData(list, diagramList);
            ChamferPlanServiceImpl.getData(HttpUtil.ESB_CS, HttpUtil.saveWithPipeSurfaceDetails, HttpUtil.clientId, map);
            JS.put("info", "下发委托102数据成功");
            return JS;
        });
    }

    @Override
    public JSONObject updateDelegationIssuance(DelegationIssuanceVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if(StringUtils.isEmpty(vo.getList())&&vo.getList().size()<=0)
                throw new RuntimeException("请选择委托下发明细数据!");
            List<DelegationIssuanceDetail> list = vo.getList();
            if (StringUtils.isNotEmpty(list))
                updateDelegationIssuance(list.stream().map(DelegationIssuanceDetail::getId).collect(Collectors.toList()));
            JS.put("info", "更新委托下发数据成功");
            return JS;
        });
    }

    @Override
    public JSONObject updateDelegationIssuance(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if(StringUtils.isEmpty(dto.getJobNumber()))
                throw new IllegalArgumentException("工号不能为空!!!");
            if(StringUtils.isEmpty(dto.getPartDrawingNumber()))
                throw new IllegalArgumentException("部件图号不能为空!!!");
            List<DelegationIssuanceDetail> list = JDBCUtils.getForList(conn, DelegationIssuanceDetail.class, DelegationIssuanceSql.queryDelegationIssuanceDetailData(dto));
            if (StringUtils.isNotEmpty(list))
                updateDelegationIssuance(list.stream().map(DelegationIssuanceDetail::getId).collect(Collectors.toList()));
            JS.put("info", "更新委托下发数据成功");
            return JS;
        });
    }

    @Override
    public JSONObject queryPdfIssueRecord(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if(ObjectUtil.isEmpty(dto))
                throw new IllegalArgumentException("请选择查询的数据");
            if(StringUtils.isEmpty(dto.getJobNumber()))
                throw new IllegalArgumentException("请选择工单号");
            if(StringUtils.isEmpty(dto.getPartDrawingNumber()))
                throw new IllegalArgumentException("请选择部件图号");
            List<DelegationRecord> list = JDBCUtils.getForList(conn, DelegationRecord.class, DelegationIssuanceSql.queryPdfIssueRecordSql,
                    dto.getJobNumber(), dto.getPartDrawingNumber());
            JS.put("info", "更新委托下发数据成功");
            JS.put("data", CollectionUtil.isEmpty( list)? new ArrayList<>():list);
            return JS;
        });
    }

    @Override
    public JSONObject issuePdf101(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if(ObjectUtil.isEmpty(dto))
                throw new IllegalArgumentException("请选择正确的数据");
            if(StringUtils.isEmpty(dto.getEntrustId()))
                throw new IllegalArgumentException("委托id:"+dto.getEntrustId()+"未找到委托单");
            List<DelegationIssuanceDetail> list = JDBCUtils.getForList(conn, DelegationIssuanceDetail.class, DelegationIssuanceSql.queryDelegationIssuanceDetailData(dto));
            String factoryName = getFactoryName(conn, list.get(0).getJobNumber(),list.get(0).getPartDrawingNumber());
            //请求委托PDF上传接口数据
            if (StringUtils.isNotEmpty(list)) {
                List<Diagram> diagramList = JDBCUtils.getForList(conn, Diagram.class,
                        DelegationIssuanceSql.queryDiagramData,
                        list.get(0).getJobNumber(), list.get(0).getPartDrawingNumber(),
                        list.get(0).getJobNumber(), list.get(0).getPartDrawingNumber());
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                // 生成PDF二进制文件并直接写入响应流
                try {

                    generatePdf(list, diagramList,  outputStream, factoryName);
                    // 将生成的PDF文件流封装在map中
                    Map<String, Object> fileMap = new HashMap<>();
                    fileMap.put("multipartFile", outputStream.toByteArray());
                    String id = uploadDelegationIssuance(HttpUtil.ESB_CS + "/" + HttpUtil.uploadSingleFileAndReturnId, HttpUtil.uploadSingleFileAndReturnId, fileMap);
                    if (StringUtils.isNotEmpty(id)) {
                        Integer res = JDBCUtils.update(conn,
                                DelegationIssuanceSql.updateWeldPdfFileidByEntrustIdSql,
                                id.replaceAll("\"", ""),
                                dto.getEntrustId());
                        if (res == 0)
                            throw new RuntimeException("更新委托下发表的pdf字段失败!!!");
                    }
                    //根据委托ID修改PDF ID
                    Map<String, Object> paramMap = new HashMap<>();
                    paramMap.put("id", Long.parseLong(dto.getEntrustId()));
                    paramMap.put("pdfId", id.replaceAll("\"", ""));
                    getData(HttpUtil.ESB_ZS, HttpUtil.updatePdfIdByEntrustId, HttpUtil.clientId, paramMap);
                } catch (IOException e) {
                    e.printStackTrace();
                    throw new RuntimeException("生成pdf失败!!!");
                }
            }
            return JS;
        });
    }

    @Override
    public JSONObject initiatePlan(DelegationIssuanceVo vo) {
        JSONObject JS = new JSONObject();
        if (StringUtils.isEmpty(vo.getList()) || vo.getList().size() <= 0)
            throw new RuntimeException("请选择委托下发明细数据!");
        try {
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("planType",  "常规" );
            List<Map<String, Object>> tableData = new ArrayList<>();
            for (DelegationIssuanceDetail detail : vo.getList()) {
                Map<String, Object> item = new HashMap<>();
                item.put("jobNo", detail.getJobNumber());
                item.put("partFigureNumber", detail.getPDrawingNumber());
                item.put("partName", detail.getPartDrawingName());
                item.put("partNo", detail.getAssemblyBatchNo());
                item.put("detectionNo", detail.getWeldCode());
                item.put("componentName", detail.getPDrawingName());
                item.put("detectionMethod", detail.getFlawType());
                item.put("creatorDeptName", "德阳容器一分厂");
//                item.put("creatorId", UserData.getInstance().getUserData());
                item.put("creatorName", UserData.getInstance().getUserData());
                item.put("createTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
                item.put("dataSources", "104");
                item.put("detailId", detail.getId());
                tableData.add(item);
            }
            requestBody.put("tableData", tableData);
            log.info("发起计划请求参数:{}", JSON.toJSONString(requestBody));
            JSONObject result = HttpUtil.callEsbByPost(HttpUtil.initiatePlan, requestBody);
            String code = result.getString("code");
            if (!"200".equals(code) && !"100".equals(code)) {
                String errorMsg = result.getString("mesg") != null ? result.getString("mesg") : result.getString("msg");
                throw new RuntimeException("发起计划接口调用失败: " + errorMsg);
            }
            JS.put("status", 200);
            JS.put("data", result.get("data"));
            JS.put("info", "发起计划成功!");
        } catch (RuntimeException e) {
            JS.put("status", 510);
            JS.put("info", e.getLocalizedMessage());
        }
        return JS;
    }

    @Override
    public JSONObject queryProcessNo(DelegationIssuanceDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<Map<String, Object>> list = JDBCUtils.queryForList(conn, DelegationIssuanceSql.queryProcessNoData(dto));
            JS.put("data", CollectionUtil.isEmpty(list) ? new ArrayList<>() : list);
            JS.put("info", "查询流程号成功");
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

        log.error("请求变更委托附件接口返回数据:{}", str);
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("200".equals(code)) {
            return data;
        } else {
            throw new RuntimeException(data.get("msg").toString());
        }
    }

    private HashMap<String, Object> arrangeData(List<DelegationIssuanceDetail> list, List<Diagram> diagramList) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("compileDate", new SimpleDateFormat("yyyy-MM-dd").format(new Date()));
        map.put("compiler", UserData.getInstance().getUserData());
        ArrayList dataList = new ArrayList();
        String diagramText = "";
        for (Diagram diagram : diagramList) {
            if (StringUtils.isNotEmpty(diagram.getMomDiagram())) {
                dataList.add(diagram.getMomDiagram());
            }
            if (StringUtils.isNotEmpty(diagram.getRemark())) {
                diagramText += diagram.getRemark() + ",";
            }
        }
        map.put("diagram", dataList);
        map.put("diagramText", diagramText);
        map.put("entrustingUnit", list.get(0).getMomFactoryShortName());
        map.put("entrustmentType", "102".equals(list.get(0).getMomFactoryShortName()) ? "自贡管子检查站" : "德阳管子检查站");
        map.put("figureNumber", list.get(0).getPartDrawingNumber());
        map.put("grooveType", list.get(0).getMomDiagramName());
        map.put("jobNo", list.get(0).getJobNumber());
        map.put("partName", list.get(0).getPartDrawingName());
        map.put("reviewDate", "");
        map.put("reviewer", "");
        List<Map<String, Object>> returnList = new ArrayList<>();
        for (DelegationIssuanceDetail detail : list) {
            Map<String, Object> map1 = new HashMap<>();
            map1.put("componentName", detail.getPDrawingName());
            map1.put("detectionMethod", detail.getFlawType());
            map1.put("weldingMethod", detail.getWeldingMethod());
            map1.put("detectionNumber", detail.getWeldTotalNum().toString());
            map1.put("detectionOccasion", "");
            map1.put("detectionPart", detail.getWeldTypeName());
            map1.put("detectionRatio", detail.getSamplingProportion().toString());
            map1.put("detectionRegulation", detail.getFlawNode());
            map1.put("detectionStandard", detail.getMomLLevelCode());
            map1.put("id", detail.getId());
            map1.put("material", detail.getSonMetal());
            map1.put("momId", detail.getId());
            map1.put("partFigureNumber", detail.getPDrawingNumber());
            map1.put("specification", detail.getBaseMetalDiameter() + "x" + detail.getBaseMetalThickness());
            returnList.add(map1);
        }
        map.put("surfaceDetail", returnList);
        return map;
    }


    @Override
    public void generateDelegationIssuanceDetailPdf(DelegationIssuanceVo vo, HttpServletResponse response) {
        Connection conn = null;
        try {
            // 获取数据库连接
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            if(StringUtils.isEmpty(vo.getList())&&vo.getList().size()<=0)
                throw new RuntimeException("请选择委托下发明细数据!");
            List<DelegationIssuanceDetail> list = vo.getList();
            List<Diagram> diagramList = JDBCUtils.getForList(conn, Diagram.class,
                    DelegationIssuanceSql.queryDiagramData,
                    list.get(0).getJobNumber(), list.get(0).getPartDrawingNumber(),
                    list.get(0).getJobNumber(), list.get(0).getPartDrawingNumber());
            String factoryName = getFactoryName(conn, list.get(0).getJobNumber(),list.get(0).getPartDrawingNumber());
            conn.commit();

            if (StringUtils.isEmpty(list)) {
                // 设置错误响应
                response.setContentType("application/json;charset=UTF-8");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                JSONObject errorJson = new JSONObject();
                errorJson.put("info", "未查询到委托下发详情数据!");
                errorJson.put("status", 500);
                response.getWriter().write(errorJson.toJSONString());
                return;
            }
            DelegationIssuanceDto dto = new DelegationIssuanceDto();
            dto.setJobNumber(list.get(0).getJobNumber());
            dto.setPartDrawingNumber(list.get(0).getPartDrawingNumber());
            // 生成文件名
            String fileName = generateFileName(dto);

            // 设置响应头
            response.setContentType("application/pdf");
            // 设置文件名，支持中文
            String encodedFileName = URLEncoder.encode(fileName, "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-Disposition", "attachment; filename=\"" + encodedFileName + "\"");

            // 生成PDF二进制文件并直接写入响应流
            generatePdf(list, diagramList,  response.getOutputStream(), factoryName);

        } catch (Exception e) {
            log.error("生成无损检测委托单PDF失败", e);
            // 回滚事务
            if (conn != null) {
                JDBCUtils.dataRollback(conn);
            }
            // 设置错误响应
            try {
                response.setContentType("application/json;charset=UTF-8");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                JSONObject errorJson = new JSONObject();
                errorJson.put("info", "生成PDF失败: " + e.getMessage());
                errorJson.put("status", 500);
                response.getWriter().write(errorJson.toJSONString());
            } catch (Exception ex) {
                log.error("返回错误响应失败", ex);
            }
        } finally {
            // 关闭数据库连接
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    @Override
    public void generateDelegationIssuanceDetailExcel(DelegationIssuanceDto dto, HttpServletResponse response) {
        Connection conn = null;
        try {
            // 获取数据库连接
            conn = JDBCUtils.getConnection();
            conn.setAutoCommit(false);
            DelegationIssuanceDto queryDto = new DelegationIssuanceDto();
            queryDto.setJobNumber(dto.getJobNumber());
            queryDto.setPartDrawingNumber(dto.getPartDrawingNumber());
            // 不分页查询
            queryDto.setCurrentPage(null);
            queryDto.setPageSize(null);

            List<DelegationIssuanceDetail> list = JDBCUtils.getForList(conn, DelegationIssuanceDetail.class,
                    DelegationIssuanceSql.queryDelegationIssuanceDetailData(queryDto));
//            List<Diagram> diagramList = JDBCUtils.getForList(conn, Diagram.class,
//                    DelegationIssuanceSql.queryDiagramData,
//                    dto.getJobNumber(), dto.getPartDrawingNumber());
            // 设置响应头
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = null;
            fileName = URLEncoder.encode("委托下发明细_" + System.currentTimeMillis(), "UTF-8")
                    .replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");

            // 写入Excel
            EasyExcel.write(response.getOutputStream(), DelegationIssuanceDetail.class)
                    .registerWriteHandler(new LongestMatchColumnWidthStyleStrategy()) // 自动列宽
                    .sheet("委托下发明细")
                    .doWrite(list);

        } catch (Exception e) {
            log.error("生成委托下发明细Excel失败", e);
            // 回滚事务
            if (conn != null) {
                JDBCUtils.dataRollback(conn);
            }
            // 设置错误响应
            try {
                response.setContentType("application/json;charset=UTF-8");
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                JSONObject errorJson = new JSONObject();
                errorJson.put("info", "生成Excel失败: " + e.getMessage());
                errorJson.put("status", 500);
                response.getWriter().write(errorJson.toJSONString());
            } catch (Exception ex) {
                log.error("返回错误响应失败", ex);
            }
        } finally {
            // 关闭数据库连接
            JDBCUtils.closeResource(conn, null, null);
        }
    }

    /**
     * 生成PDF文件（按照无损检测委托单样式）
     */
    private void generatePdf(List<DelegationIssuanceDetail> list, List<Diagram> diagramList,  OutputStream outputStream, String factoryName) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);

        // 设置中文字体
        PdfFont font;
        PdfFont titleFont;
        try {
            font = PdfFontFactory.createFont("STSongStd-Light", "UniGB-UCS2-H");
            titleFont = PdfFontFactory.createFont("STSongStd-Light", "UniGB-UCS2-H");
        } catch (Exception e) {
            font = PdfFontFactory.createFont();
            titleFont = PdfFontFactory.createFont();
            log.warn("中文字体不可用，使用默认字体", e);
        }

        PdfFont boldFont;
        try {
            boldFont = PdfFontFactory.createFont("SimHei", "UniGB-UCS2-H");
        } catch (Exception e) {
            boldFont = font;
            log.warn("加粗字体不可用，使用默认字体", e);
        }

        // 获取第一条数据的基本信息
        DelegationIssuanceDetail firstDetail = list.get(0);
        String jobNumber = firstDetail.getJobNumber() != null ? firstDetail.getJobNumber() : "";
        String partDrawingNumber = firstDetail.getPartDrawingNumber() != null ? firstDetail.getPartDrawingNumber() : "";
        String partDrawingName = firstDetail.getPartDrawingName() != null ? firstDetail.getPartDrawingName() : "";
        String name = firstDetail.getPDrawingName() != null ? firstDetail.getPDrawingName() : "";
        List<DelegationIssuanceDetail> details = list.stream().filter(t -> StringUtils.isNotEmpty(t.getMomDiagramName())).collect(Collectors.toList());
        String grooveForm = CollectionUtil.isEmpty(details) || details.size() == 0 ? "" : details.get(0).getMomDiagramName();

        // 单一 Document，A4 横向页面
        Document document = new Document(pdf, PageSize.A4.rotate());

        // 封面页
        createFirstPage(document, diagramList, font, titleFont, boldFont, jobNumber, partDrawingName, partDrawingNumber, name, grooveForm, factoryName);

        // 数据页：交给 iText 自动分页
        document.add(new AreaBreak(PageSize.A4.rotate()));
        createDataPages(document, font, boldFont, jobNumber, partDrawingName, partDrawingNumber, name, grooveForm, list);

        // 获取总页数（在关闭文档之前）
        int totalPages = pdf.getNumberOfPages();

        // 关闭Document（这会触发页面刷新）
        document.close();

        // 使用新的方法添加总页数信息，并直接写入输出流
        byte[] pdfBytes = baos.toByteArray();
        byte[] finalPdfBytes = addTotalPageNumbers(pdfBytes, totalPages);

        // 直接写入输出流
        outputStream.write(finalPdfBytes);
        outputStream.flush();
    }

    /**
     * 添加总页数信息到PDF
     */
    private byte[] addTotalPageNumbers(byte[] pdfBytes, int totalPages) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        // 使用PdfReader读取已生成的PDF
        PdfReader reader = new PdfReader(new ByteArrayInputStream(pdfBytes));
        PdfWriter writer = new PdfWriter(output);
        PdfDocument pdfDoc = new PdfDocument(reader, writer);

        // 为新文档创建字体
        PdfFont font;
        try {
            font = PdfFontFactory.createFont("STSongStd-Light", "UniGB-UCS2-H");
        } catch (Exception e) {
            font = PdfFontFactory.createFont();
            log.warn("中文字体不可用，使用默认字体", e);
        }

        // 遍历所有页面，添加页码
        for (int i = 1; i <= pdfDoc.getNumberOfPages(); i++) {
            PdfPage page = pdfDoc.getPage(i);

            // 获取页面尺寸
            float pageWidth = page.getPageSize().getWidth();

            // 页码文本 - 包含总页数
            String text = "第 " + i + " 页 共 " + totalPages + " 页";

            // 使用PdfCanvas绘制页码（右下角）
            PdfCanvas canvas = new PdfCanvas(page.newContentStreamBefore(), page.getResources(), pdfDoc);
            canvas.beginText()
                    .setFontAndSize(font, 9)
                    .moveText(pageWidth - 100, 15)
                    .showText(text)
                    .endText()
                    .release();
        }

        // 关闭文档
        pdfDoc.close();

        return output.toByteArray();
    }


    private String cleanBase64String(String base64Str) {
        if (base64Str == null) return null;

        // 移除 data URL 前缀（如 data:image/png;base64,）
        if (base64Str.startsWith("data:")) {
            int commaIndex = base64Str.indexOf(',');
            if (commaIndex != -1) {
                base64Str = base64Str.substring(commaIndex + 1);
            }
        }

        // 只保留 Base64 合法字符：A-Z a-z 0-9 + / =
        base64Str = base64Str.replaceAll("[^A-Za-z0-9+/=]", "");

        // 确保填充字符正确
        int mod = base64Str.length() % 4;
        if (mod != 0) {
            base64Str += "====".substring(mod);
        }

        return base64Str;
    }

    /**
     * 创建无图片提示区域
     */
    private void createNoImageSection(Document document, PdfFont font) {
        Paragraph diagramTitle = new Paragraph("检测部位示意图:")
                .setFont(font)
                .setFontSize(10)
                .setMarginBottom(5);
        document.add(diagramTitle);

        Table diagramTable = new Table(UnitValue.createPercentArray(new float[]{1}))
                .useAllAvailableWidth()
                .setMarginBottom(10);

        Cell diagramCell = new Cell()
                .setHeight(150)
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE);

        // diagramCell.add(new Paragraph("暂无图片").setFont(font).setFontSize(8));
        diagramTable.addCell(diagramCell);
        document.add(diagramTable);
    }

    /**
     * 创建检测部位示意图区域（简单表格平铺，自动换行）
     */
    private void createDiagramSection(Document document, List<Diagram> diagramList, PdfFont font) {
        if (diagramList == null || diagramList.isEmpty()) {
            createNoImageSection(document, font);
            return;
        }

        // 标题
        Paragraph diagramTitle = new Paragraph("检测部位示意图:")
                .setFont(font)
                .setFontSize(10)
                .setMarginBottom(5);
        document.add(diagramTitle);

        // 根据页面宽度动态计算列数
        float pageWidth = PageSize.A4.rotate().getWidth() - document.getLeftMargin() - document.getRightMargin();
        int columns = calculateOptimalColumns(pageWidth);

        // 限制最多显示图片数量
        int maxImages = 12;
        int imageCount = diagramList.size();

        // 创建表格
        float[] columnWidths = new float[columns];
        for (int i = 0; i < columns; i++) {
            columnWidths[i] = 1; // 等宽列
        }

        Table imageTable = new Table(UnitValue.createPercentArray(columnWidths))
                .useAllAvailableWidth()
                .setVerticalAlignment(VerticalAlignment.MIDDLE) // 确保表格内容垂直居中
                .setMarginBottom(10);

        for (int i = 0; i < imageCount; i++) {
            Diagram diagram = diagramList.get(i);

            // 创建主容器，包含图片和备注
            Div mainContainer = new Div()
                    .setWidth(UnitValue.createPercentValue(100))
                    .setMinHeight(160) // 设置最小高度，允许根据备注内容扩展
                    .setVerticalAlignment(VerticalAlignment.MIDDLE)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setPadding(0)
                    .setMargin(0)
                    .setKeepTogether(true);

            // 创建内容容器，包含图片和备注
            Div contentContainer = new Div()
                    .setWidth(UnitValue.createPercentValue(100))
                    .setVerticalAlignment(VerticalAlignment.MIDDLE)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMargin(0)
                    .setPadding(0)
                    .setKeepTogether(true);

            // 处理图片
            String cleanBase64 = cleanBase64String(diagram.getMomDiagram());
            if (cleanBase64 != null && !cleanBase64.isEmpty()) {
                try {
                    byte[] imageBytes = java.util.Base64.getDecoder().decode(cleanBase64);
                    com.itextpdf.io.image.ImageData imageData = com.itextpdf.io.image.ImageDataFactory.create(imageBytes);
                    com.itextpdf.layout.element.Image img = new com.itextpdf.layout.element.Image(imageData);

                    // 设置图片属性，确保完全居中
                    img.setAutoScale(true);
                    img.setMaxWidth(UnitValue.createPercentValue(90));
                    img.setMaxHeight(100); // 增大最大高度
                    img.setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER);

                    // 创建图片容器，确保图片完全居中
                    Div imageContainer = new Div()
                            .setWidth(UnitValue.createPercentValue(100))
                            .setHeight(110) // 增加高度确保图片位置一致
                            .setVerticalAlignment(VerticalAlignment.MIDDLE)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setMarginTop(0)
                            .setMarginBottom(0) // 减小底部间距，使图片与备注更近
                            .setMarginLeft(0)
                            .setMarginRight(0)
                            .setPadding(5)
                            .setKeepTogether(true); // 确保内容不分散

                    img.setMarginTop(0);
                    img.setMarginBottom(0);
                    img.setMarginLeft(0);
                    img.setMarginRight(0);

                    imageContainer.add(img);
                    contentContainer.add(imageContainer);
                } catch (Exception e) {
                    log.error("处理图片数据失败", e);
                    Div errorContainer = new Div()
                            .setWidth(UnitValue.createPercentValue(100))
                            .setHeight(110) // 与图片容器高度一致
                            .setVerticalAlignment(VerticalAlignment.MIDDLE)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setMarginTop(0)
                            .setMarginBottom(0) // 减少底部边距
                            .setMarginLeft(0)
                            .setMarginRight(0)
                            .setPadding(0)
                            .setKeepTogether(true);

                    Paragraph errorPara = new Paragraph("加载失败")
                            .setFont(font)
                            .setFontSize(8)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setVerticalAlignment(VerticalAlignment.MIDDLE)
                            .setMargin(0);

                    errorContainer.add(errorPara);
                    contentContainer.add(errorContainer);
                }
                // 处理备注信息
                String remarkText = StringUtils.isEmpty(diagram.getRemark()) ? "无" : diagram.getRemark();

                // 创建备注容器，确保备注居中对齐
                Div noteContainer = new Div()
                        .setTextAlignment(TextAlignment.CENTER)
                        .setWidth(UnitValue.createPercentValue(100))
                        .setMinHeight(30) // 设置最小高度，允许根据内容扩展
                        .setVerticalAlignment(VerticalAlignment.MIDDLE)
                        .setMarginTop(0) // 减小上边距，使图片与备注更近
                        .setMarginBottom(0)
                        .setMarginLeft(0)
                        .setMarginRight(0)
                        .setPadding(0)
                        .setKeepTogether(true);

                Paragraph note = new Paragraph()
                        .setFont(font)
                        .setFontSize(7)
                        .setTextAlignment(TextAlignment.CENTER)
                        .setVerticalAlignment(VerticalAlignment.MIDDLE)
                        .setMultipliedLeading(1.1f)
                        .setMarginTop(0)
                        .setMarginBottom(0)
                        .setMarginLeft(0)
                        .setMarginRight(0)
                        .setPadding(0)
                        .add("附：" + remarkText);

                noteContainer.add(note);
                contentContainer.add(noteContainer);

                mainContainer.add(contentContainer);

                // 创建单元格并添加主容器
                Cell imageCell = new Cell()
                        .setMinHeight(160) // 设置最小高度，允许根据内容扩展
                        .setPadding(5)
                        .setBorder(Border.NO_BORDER)
                        .setTextAlignment(TextAlignment.CENTER)
                        .setVerticalAlignment(VerticalAlignment.MIDDLE)
                        .add(mainContainer);

                imageTable.addCell(imageCell);
            }
//            else {
//                Div noImageContainer = new Div()
//                        .setWidth(UnitValue.createPercentValue(100))
//                        .setHeight(85) // 与图片容器高度一致
//                        .setVerticalAlignment(VerticalAlignment.MIDDLE)
//                        .setTextAlignment(TextAlignment.CENTER)
//                        .setMarginTop(0)
//                        .setMarginBottom(0) // 减少底部边距
//                        .setMarginLeft(0)
//                        .setMarginRight(0)
//                        .setPadding(0)
//                        .setKeepTogether(true);
//
//                Paragraph noImagePara = new Paragraph("无图片")
//                        .setFont(font)
//                        .setFontSize(8)
//                        .setTextAlignment(TextAlignment.CENTER)
//                        .setVerticalAlignment(VerticalAlignment.MIDDLE)
//                        .setMargin(0);
//
//                noImageContainer.add(noImagePara);
//                mainContainer.add(noImageContainer);
//            }


        }

        // 填充空白单元格以保持表格完整
        int totalCells = columns * (int) Math.ceil((double) imageCount / columns);
        int emptyCells = totalCells - imageCount;
        for (int i = 0; i < emptyCells; i++) {
            Cell emptyCell = new Cell()
                    .setMinHeight(160) // 设置最小高度确保对齐
                    .setPadding(8)
                    .setBorder(Border.NO_BORDER);
            imageTable.addCell(emptyCell);
        }

        document.add(imageTable);
    }

    /**
     * 根据页面宽度计算最优列数
     */
    private int calculateOptimalColumns(float pageWidth) {
        // 每个单元格最小宽度（包含内边距）
        float minCellWidth = 100;

        // 计算最大列数
        int maxColumns = (int) Math.floor(pageWidth / minCellWidth);
        maxColumns = Math.max(maxColumns, 8); // 最少1列，最多8列

        return maxColumns;
    }

    /**
     * 创建第一页（封面页）
     */
    private void createFirstPage(Document document, List<Diagram> diagrams, PdfFont font, PdfFont titleFont, PdfFont boldFont,
                                 String jobNumber, String partDrawingName, String partDrawingNumber, String name,
                                 String grooveForm, String factoryName) {
        // 创建包含logo和标题的表格（三列：logo、标题、空白）
        Table titleTable = new Table(UnitValue.createPercentArray(new float[]{1, 8, 1}))
                .useAllAvailableWidth()
                .setBorder(Border.NO_BORDER)
                .setMarginBottom(10);

        // 添加logo到第一列
        try {
            byte[] logoBytes = java.util.Base64.getDecoder().decode(cleanBase64String(logoBase64.logo));
            com.itextpdf.io.image.ImageData logoImageData = ImageDataFactory.create(logoBytes);
            com.itextpdf.layout.element.Image logo = new com.itextpdf.layout.element.Image(logoImageData);
            logo.setWidth(75);
            logo.setHeight(45);

            Cell logoCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setPadding(0)
                    .setMargin(0)
                    .setVerticalAlignment(VerticalAlignment.MIDDLE)
                    .add(logo);
            titleTable.addCell(logoCell);
        } catch (Exception e) {
            // logo加载失败，添加空白单元格
            Cell emptyCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setPadding(0)
                    .setMargin(0);
            titleTable.addCell(emptyCell);
        }

        // 添加标题到第二列（居中）
        Paragraph title = new Paragraph("无损检测委托单")
                .setFont(boldFont)
                .setFontSize(20)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setKeepTogether(true);

        Cell titleCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(0)
                .setMargin(0)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .add(title);
        titleTable.addCell(titleCell);

        // 添加空白单元格到第三列（与logo对称）
        titleTable.addCell(new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(0)
                .setMargin(0));

        document.add(titleTable);

        Table outerTable = new Table(UnitValue.createPercentArray(new float[]{2}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBorder(new com.itextpdf.layout.borders.SolidBorder(ColorConstants.BLACK, 1))
                .setMarginTop(0)
                .setMarginBottom(0);

        Table infoTable = new Table(UnitValue.createPercentArray(new float[]{1, 1.5f, 1, 1.5f, 1, 2f, 1, 1.5f, 1, 1.5f}))
                .useAllAvailableWidth()
                .setBorder(Border.NO_BORDER)
                .setMarginTop(0)
                .setMarginBottom(0)
                .setMarginLeft(0)
                .setMarginRight(0);

        addInfoCell(infoTable, "工号", jobNumber, font);
        addInfoCell(infoTable, "图号", partDrawingNumber, font);
        addInfoCell(infoTable, "名称", partDrawingName, font);
        //addInfoCell(infoTable, "委托单位", "自贡集箱检查站", font);
        if("104".contains(factoryName))
            addInfoCell(infoTable, "委托单位", "德阳容器一分厂", font);
        else if("201".contains(factoryName))
            addInfoCell(infoTable, "委托单位", "自贡容器质检组", font);
        else
            addInfoCell(infoTable, "委托单位", "自贡集箱检查站", font);
        addInfoCell(infoTable, "坡口形式", grooveForm, font);

        Cell infoCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(0)
                .add(infoTable);
        outerTable.addCell(infoCell);

        if (diagrams == null || diagrams.isEmpty()) {
            Cell diagramTitleCell = new Cell()
                    .add(new Paragraph("检测部位示意图:").setFont(font).setFontSize(10))
                    .setTextAlignment(TextAlignment.LEFT)
                    .setPadding(2)
                    .setBorder(Border.NO_BORDER);
            outerTable.addCell(diagramTitleCell);

            Cell diagramCell = new Cell()
                    .setHeight(350) // 调整图片容器高度，确保签字字段在第一页
                    .setBorder(Border.NO_BORDER)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setVerticalAlignment(VerticalAlignment.MIDDLE)
//                    .add(new Paragraph("暂无图片").setFont(font).setFontSize(8))
                    ;
            outerTable.addCell(diagramCell);
        } else {
            Cell diagramTitleCell = new Cell()
                    .add(new Paragraph("检测部位示意图:").setFont(font).setFontSize(10))
                    .setTextAlignment(TextAlignment.LEFT)
                    .setPadding(2)
                    .setBorder(Border.NO_BORDER);
            outerTable.addCell(diagramTitleCell);

            // 创建图片容器单元格
            Cell diagramCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setHeight(350)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setVerticalAlignment(VerticalAlignment.TOP);

            // 固定图片容器大小
            int imageCount = diagrams.size();
            int columns = 1;

            // 根据图片数量动态计算列数，确保图片能沾满容器空间
            if (imageCount == 2) {
                columns = 2;
            } else if (imageCount == 3 || imageCount == 4) {
                columns = 2;
            } else if (imageCount >= 5) {
                columns = 3;
            }

            float[] columnWidths = new float[columns];
            for (int i = 0; i < columns; i++) {
                columnWidths[i] = 1;
            }

            // 创建固定大小的图片容器表格
            Table imageTable = new Table(UnitValue.createPercentArray(columnWidths))
                    .useAllAvailableWidth()
                    .setVerticalAlignment(VerticalAlignment.TOP)
                    .setMarginBottom(0)
                    .setBorder(Border.NO_BORDER)
                    .setKeepTogether(true);

            for (int i = 0; i < imageCount; i++) {
                Diagram diagram = diagrams.get(i);

                Div mainContainer = new Div()
                        .setWidth(UnitValue.createPercentValue(100))
                        .setVerticalAlignment(VerticalAlignment.TOP)
                        .setTextAlignment(TextAlignment.CENTER)
                        .setPadding(0)
                        .setMargin(0)
                        .setKeepTogether(true);

                Div contentContainer = new Div()
                        .setWidth(UnitValue.createPercentValue(100))
                        .setVerticalAlignment(VerticalAlignment.TOP)
                        .setTextAlignment(TextAlignment.CENTER)
                        .setMargin(0)
                        .setPadding(0)
                        .setKeepTogether(true);

                String cleanBase64 = cleanBase64String(diagram.getMomDiagram());
                if (cleanBase64 != null && !cleanBase64.isEmpty()) {
                    try {
                        byte[] imageBytes = java.util.Base64.getDecoder().decode(cleanBase64);
                        com.itextpdf.io.image.ImageData imageData = com.itextpdf.io.image.ImageDataFactory.create(imageBytes);
                        com.itextpdf.layout.element.Image img = new com.itextpdf.layout.element.Image(imageData);

                        // 设置图片自适应，占满容器
                        img.setAutoScale(true);
                        img.setWidth(UnitValue.createPercentValue(98));
                        img.setHeight(UnitValue.createPercentValue(98));
                        img.setHorizontalAlignment(com.itextpdf.layout.properties.HorizontalAlignment.CENTER);

                        img.setMarginTop(0);
                        img.setMarginBottom(0);
                        img.setMarginLeft(0);
                        img.setMarginRight(0);

                        // 创建图片容器，确保图片完全居中
                        Div imageContainer = new Div()
                                .setWidth(UnitValue.createPercentValue(100))
                                .setHeight(UnitValue.createPercentValue(100))
                                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                                .setTextAlignment(TextAlignment.CENTER)
                                .setMarginTop(0)
                                .setMarginBottom(0)
                                .setMarginLeft(0)
                                .setMarginRight(0)
                                .setPadding(5)
                                .setKeepTogether(true);

                        imageContainer.add(img);
//                        contentContainer.add(imageContainer);
                        mainContainer.add(imageContainer);
                    } catch (Exception e) {
                        log.error("处理图片数据失败", e);
                        Div errorContainer = new Div()
                                .setWidth(UnitValue.createPercentValue(100))
                                .setHeight(UnitValue.createPercentValue(100))
                                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                                .setTextAlignment(TextAlignment.CENTER)
                                .setMarginTop(0)
                                .setMarginBottom(0)
                                .setMarginLeft(0)
                                .setMarginRight(0)
                                .setPadding(0)
                                .setKeepTogether(true);

                        Paragraph errorPara = new Paragraph("加载失败")
                                .setFont(font)
                                .setFontSize(8)
                                .setTextAlignment(TextAlignment.CENTER)
                                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                                .setMargin(0);

                        errorContainer.add(errorPara);
//                        contentContainer.add(errorContainer);
                        mainContainer.add(errorContainer);
                    }
                    // 注释掉备注字段的显示
                    /*
                    String remarkText = StringUtils.isEmpty(diagram.getRemark()) ? "无" : diagram.getRemark();

                    Div noteContainer = new Div()
                            .setTextAlignment(TextAlignment.CENTER)
                            .setWidth(UnitValue.createPercentValue(100))
                            .setMinHeight(30)
                            .setVerticalAlignment(VerticalAlignment.MIDDLE)
                            .setMarginTop(0)
                            .setMarginBottom(0)
                            .setMarginLeft(0)
                            .setMarginRight(0)
                            .setPadding(0)
                            .setKeepTogether(true);

                    Paragraph note = new Paragraph()
                            .setFont(font)
                            .setFontSize(7)
                            .setTextAlignment(TextAlignment.CENTER)
                            .setVerticalAlignment(VerticalAlignment.MIDDLE)
                            .setMultipliedLeading(1.1f)
                            .setMargin(0)
                            .setPadding(0)
                            .add("附：" + remarkText);

                    noteContainer.add(note);
                    contentContainer.add(noteContainer);
                    */
                }


//                mainContainer.add(contentContainer);

                Cell imageCell = new Cell()
                        .setPadding(2)
                        .setBorder(Border.NO_BORDER)
                        .setTextAlignment(TextAlignment.CENTER)
                        .setVerticalAlignment(VerticalAlignment.TOP)
                        .add(mainContainer);

                imageTable.addCell(imageCell);
            }

            // 填充空白单元格以保持表格完整
//            int totalCells = columns * (int) Math.ceil((double) imageCount / columns);
//            int emptyCells = totalCells - imageCount;
//            for (int i = 0; i < emptyCells; i++) {
//                Cell emptyCell = new Cell()
//                        .setHeight(350 / columns)
//                        .setPadding(8)
//                        .setBorder(Border.NO_BORDER);
//                imageTable.addCell(emptyCell);
//            }

            // 将图片表格添加到图片容器单元格
            diagramCell.add(imageTable);
            // 将图片容器单元格添加到外部表格
            outerTable.addCell(diagramCell);
        }

        Table signTable = new Table(UnitValue.createPercentArray(new float[]{1, 1.5f, 2, 1, 1.5f, 1, 1, 1.5f}))
                .useAllAvailableWidth()
                .setBorder(Border.NO_BORDER)
                .setMarginTop(0)
                .setMarginLeft(0)
                .setMarginRight(0)
                .setMarginBottom(0);
        addSignCell(signTable, "编制人：", "", font);
        addSignCell(signTable, "", UserData.getInstance().getUserData(), font);
        addSignCell(signTable, "编制日期：", "", font);
        addSignCell(signTable, "", new SimpleDateFormat("yyyy-MM-dd").format(new Date()), font);
        addSignCell(signTable, "审批人：", "", font);
        addSignCell(signTable, "", "", font);
        addSignCell(signTable, "审批日期：", "", font);
        addSignCell(signTable, "", "", font);

        Cell signCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(0)
                .add(signTable);
        outerTable.addCell(signCell);

        document.add(outerTable);
    }

    /**
     * 创建数据页面（所有数据，自动分页）
     */
    private void createDataPages(Document document, PdfFont font, PdfFont boldFont, String jobNumber, String partDrawingName,
                                 String partDrawingNumber, String name, String grooveForm,
                                 List<DelegationIssuanceDetail> dataList) {

        // 创建纯数据表格（13列）
        Table dataTable = new Table(UnitValue.createPercentArray(new float[]{
                1, 2f, 1.5f, 0.5f, 2f, 2.5f, 1f, 1, 1.5f, 1, 1, 2f, 1
        })).useAllAvailableWidth()
                .setMarginTop(0);

        // --- 1. 添加标题作为第一行表头 (跨13列) ---
        Div titleContainer = new Div()
                .setMarginBottom(5)
                .setPadding(0)
                .setMargin(0);

        Table titleTable = new Table(UnitValue.createPercentArray(new float[]{1, 4, 1}))
                .useAllAvailableWidth()
                .setBorder(Border.NO_BORDER)
                .setMargin(0)
                .setPadding(0);

        try {
            byte[] logoBytes = java.util.Base64.getDecoder().decode(cleanBase64String(logoBase64.logo));
            com.itextpdf.io.image.ImageData logoImageData = ImageDataFactory.create(logoBytes);
            com.itextpdf.layout.element.Image logo = new com.itextpdf.layout.element.Image(logoImageData);
            logo.setWidth(65);
            logo.setHeight(50);
            Cell logoCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setPadding(0)
                    .setMargin(0)
                    .setVerticalAlignment(VerticalAlignment.MIDDLE)
                    .add(logo);
            titleTable.addCell(logoCell);
        } catch (Exception e) {
            titleTable.addCell(new Cell().setBorder(Border.NO_BORDER).setPadding(0).setMargin(0));
        }

        Paragraph title = new Paragraph("无损检测委托单")
                .setFont(boldFont)
                .setFontSize(18)
                .setBold()
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setKeepTogether(true);
        titleTable.addCell(new Cell().setBorder(Border.NO_BORDER).setPadding(0).setMargin(0).setVerticalAlignment(VerticalAlignment.MIDDLE).add(title));
        titleTable.addCell(new Cell().setBorder(Border.NO_BORDER).setPadding(0).setMargin(0));

        titleContainer.add(titleTable);

        Cell headerTitleCell = new Cell(1, 13) // 占据1行13列
                .setBorder(Border.NO_BORDER)
                .setPadding(0)
                .setMargin(0)
                .add(titleContainer);
        dataTable.addHeaderCell(headerTitleCell);

        // --- 2. 添加基本信息表格作为第二行表头 (跨13列) ---
        Cell infoRowCell = new Cell(1, 13) // 占据1行13列
                .setBorder(Border.NO_BORDER)
                .setPadding(0)
                .setMarginTop(0)
                .setMarginBottom(5);

        Table infoTable = new Table(UnitValue.createPercentArray(new float[]{1, 1.5f, 1, 1.5f, 1, 2f, 1, 1.5f, 1, 1.5f}))
                .useAllAvailableWidth()
                .setBorder(Border.NO_BORDER)
                .setMargin(0);

        addInfoCell(infoTable, "工号", jobNumber, font);
        addInfoCell(infoTable, "图号", partDrawingNumber, font);
        addInfoCell(infoTable, "名称", partDrawingName, font);
        addInfoCell(infoTable, "委托单位", "自贡集箱检查站", font);
        addInfoCell(infoTable, "坡口形式", grooveForm, font);

        infoRowCell.add(infoTable);
        dataTable.addHeaderCell(infoRowCell);

        // --- 3. 添加字段名表头 (真正的13列) ---
        String[] headers = {
                "焊缝编号", "检测部位", "名称", "数量", "焊接方法", "零件图号/流转卡号",
                "材质", "规格", "检测时机", "检测方法", "检测比例", "标准/级别", "备注"
        };
        for (String header : headers) {
            Cell headerCell = new Cell()
                    .add(new Paragraph(header).setFont(font).setFontSize(8))
                    .setTextAlignment(TextAlignment.CENTER)
                    .setPadding(3)
                    .setBackgroundColor(new DeviceRgb(240, 240, 240))
                    .setKeepTogether(true);
            dataTable.addHeaderCell(headerCell);
        }

        // --- 4. 添加数据行 ---
        for (DelegationIssuanceDetail detail : dataList) {
            addDataRow(dataTable, detail, font);
        }

        document.add(dataTable);
    }

    /**
     * 添加基本信息单元格
     */
    private void addInfoCell(Table table, String label, String value, PdfFont font) {
        Cell labelCell = new Cell()
                .add(new Paragraph(label).setFont(font).setFontSize(10))
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(5)
                .setBorder(new com.itextpdf.layout.borders.SolidBorder(ColorConstants.BLACK, 1));
        table.addCell(labelCell);

        Cell valueCell = new Cell()
                .add(new Paragraph(value).setFont(font).setFontSize(10))
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(5)
                .setBorder(new com.itextpdf.layout.borders.SolidBorder(ColorConstants.BLACK, 1));
        table.addCell(valueCell);
    }

    /**
     * 添加签名信息单元格
     */
    private void addSignCell(Table table, String label, String value, PdfFont font) {
        Cell cell = new Cell()
                .add(new Paragraph(label + " " + value).setFont(font).setFontSize(9))
                .setTextAlignment(TextAlignment.LEFT)
                .setPadding(5)
                .setBorder(new com.itextpdf.layout.borders.SolidBorder(ColorConstants.BLACK, 1));
        table.addCell(cell);
    }

    /**
     * 添加数据行
     */
    private void addDataRow(Table table, DelegationIssuanceDetail detail, PdfFont font) {
        // 焊缝编号
        String weldCode = detail.getWeldCode() != null ? detail.getWeldCode() : "/";
        addDataCell(table, weldCode, font);

        // 检测部位
        String weldType = detail.getWeldTypeName() != null ? detail.getWeldTypeName() : "";
        addDataCell(table, weldType, font);

        // 名称
        String partName = detail.getSDrawingName() != null ? detail.getSDrawingName() :
                (detail.getSDrawingName() != null ? detail.getSDrawingName() : "");
        addDataCell(table, partName, font);

        // 数量
        String quantity = detail.getWeldTotalNum() != null ? detail.getWeldTotalNum().toString() : "";
        addDataCell(table, quantity, font);

        // 焊接方法
        String weldingMethod = detail.getWeldingMethod() != null ? detail.getWeldingMethod() : "";
        addDataCell(table, weldingMethod, font);

        // 零件图号/流转卡号
        String partDrawing = detail.getSDrawingLNumber() != null ? detail.getSDrawingLNumber() : "";
        String assemblyBatch = detail.getAssemblyBatchNo() != null ? detail.getAssemblyBatchNo() : "";
        String partDrawingInfo = partDrawing + (assemblyBatch.isEmpty() ? "" : "/" + assemblyBatch);
        addDataCell(table, partDrawingInfo, font);

        // 材质
        String material =
                (detail.getSonMetal() != null ? detail.getSonMetal() : "");
        addDataCell(table, material, font);

        // 规格
        String spec = "";
//        if (detail.getBaseMetalDiameter() != null && detail.getBaseMetalThickness() != null) {
//            spec = "Φ" + detail.getBaseMetalDiameter() + "×" + detail.getBaseMetalThickness();
//        } else
        if (detail.getSonMetalDiameter() != null && detail.getSonMetalThickness() != null) {
            spec = "Φ" + detail.getSonMetalDiameter() + "×" + detail.getSonMetalThickness();
        } else if (detail.getSonMetalThickness() != null) {
            spec =  detail.getSonMetalThickness();
        }
        addDataCell(table, spec, font);

        // 检测时机
        String flawNode = detail.getFlawNode() != null ? detail.getFlawNode() : "";
        addDataCell(table, flawNode, font);

        // 检测方法
        String flawType = detail.getFlawType() != null ? detail.getFlawType() : "";
        addDataCell(table, flawType, font);

        // 检测比例
        String proportion = "";
        if (detail.getSamplingProportion() != null) {
            proportion = detail.getSamplingProportion().toString() + "%";
        }
        addDataCell(table, proportion, font);

        // 标准/级别
        String standard = detail.getMomLLevelCode() != null ? detail.getMomLLevelCode() : "";
        addDataCell(table, standard, font);

        // 备注
        addDataCell(table, "", font);
    }

    /**
     * 添加数据单元格
     */
    private void addDataCell(Table table, String content, PdfFont font) {
        Cell cell = new Cell()
                .add(new Paragraph(content).setFont(font).setFontSize(10.5f))
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(2)
                .setBorder(new com.itextpdf.layout.borders.SolidBorder(ColorConstants.BLACK, 1));
        table.addCell(cell);
    }

    /**
     * 生成文件名
     */
    private String generateFileName(DelegationIssuanceDto dto) {
        String jobNumber = dto.getJobNumber() != null ? dto.getJobNumber() : "";
        String partDrawingNumber = dto.getPartDrawingNumber() != null ? dto.getPartDrawingNumber() : "";
        String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        return "无损委托单_" + jobNumber + "_" + partDrawingNumber + "_" + timestamp + "-101.pdf";
    }

    /**
     * 调郭老板接口(委托下发)
     */
    private static void updateDelegationIssuance(List<String> list) throws RuntimeException {

        String url = "http://" + IpConfig.getRealIp() + ":5200" + HttpUtil.delegateIssue101;
        log.error("委托下发请求地址:{}", url);
        log.error("委托下发请求参数:{}", JSON.toJSONString(list));
        HttpResponse res = HttpRequest
                .post(url)
                .cookie("caf_web_session=" + HttpUtil.caf_web_session())
                .body(JSON.toJSONString(list), "application/json")
                .timeout(60000)
                .execute();
        log.error("委托下发返回数据:{}", res);
        log.error("委托下发返回状态码:{}", res.getStatus());
        log.info("委托下发返回头:{}", res.headers());
        log.info("委托下发返回体:{}", res.body());
        if (res.getStatus() == 500)
            throw new RuntimeException("请求委托下发接口返回值异常");
    }

    /**
     * 委托PDF上传接口
     */
    private static String uploadDelegationIssuance(String url, String operationCode, Map<String, Object> map) throws RuntimeException {
        log.info("委托PDF上传接口请求地址:{}", url);
        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new java.util.Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", operationCode)
                .form("multipartFile", (byte[]) map.get("multipartFile"), "delegation.pdf")
                .timeout(5000)
                .execute();
        log.error("委托PDF上传接口返回数据:{}", res.body());
        log.error("委托PDF上传接口返回状态码:{}", res.getStatus());
        if (200 == res.getStatus() && (JSONObject.parseObject(res.body())).getInteger("code") == 200) {
            return (JSONObject.parseObject(res.body())).getString("data");
        } else {
            throw new RuntimeException("请求委托PDF上传接口失败!!!");
        }
    }
}
