package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;

import com.inspur.edp.wf.runtime.api.RuntimeExecutionService;
import com.inspur.edp.wf.runtime.api.payload.StartProcessPayload;
import com.inspur.edp.wf.runtime.entity.ExecutionResponse;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.ShotBlasting103.sql.PublicDataSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.logo.logo2Base64;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.delegationIssuance.sql.DelegationIssuanceSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.FlawDetectionPlanDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.WeldDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.WithdrawalData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.WithdrawalDetailData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.entity.dto.FlawDetectionPlanDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.service.FlawDetectionPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.sql.FlawDetectionPlanSql;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.flawDetectionPlan102.vo.FlawDetectionPlanVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.utils.*;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfReader;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.VerticalAlignment;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rpc.api.service.RpcClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/13$
 * @see
 */
@Slf4j
@Service
public class FlawDetectionPlanServiceImpl implements FlawDetectionPlanService {
    private static final String ENTRUSTING_UNIT = "自贡管子检查站";
    private static final int PDF_TABLE_COLS = 19;
    public static final String SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.startProcess";
    public static final String SUNAME = "wf";
    private RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);

    @Override
    public JSONObject queryJobNumberAndPartDrawNo(FlawDetectionPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<FlawDetectionPlanDetail> data = JDBCUtils.getForList(conn, FlawDetectionPlanDetail.class, FlawDetectionPlanSql.queryJobNumberAndPartDrawNo(dto));
            if (ObjectUtil.isNotEmpty(data) && data.size() > 0) {
                data = data.stream().map(obj -> {
                    obj.setId(UUID.randomUUID().toString());
                    return obj;
                }).collect(Collectors.toList());
            }
            JS.put("data", data);
            JS.put("info", "查询成功!!");
            return JS;
        });
    }

    @Override
    public JSONObject queryMainData(FlawDetectionPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<FlawDetectionPlanDetail> data = JDBCUtils.getForList(conn, FlawDetectionPlanDetail.class, FlawDetectionPlanSql.queryMainData(dto));
            if (ObjectUtil.isNotEmpty(data) && data.size() > 0) {
                data = data.stream().map(obj -> {
                    obj.setId(UUID.randomUUID().toString());
                    return obj;
                }).collect(Collectors.toList());
            }
            JS.put("data", data);
            JS.put("info", "查询成功!!");
            return JS;
        });
    }

    @Override
    public JSONObject queryDetailData(FlawDetectionPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<FlawDetectionPlanDetail> data = JDBCUtils.getForList(conn, FlawDetectionPlanDetail.class, FlawDetectionPlanSql.queryDetailData(dto, null));
            JS.put("total", CollectionUtil.isEmpty(data) ? BigDecimal.ZERO : data.get(0).getTotal());
            JS.put("data", data);
            JS.put("info", "查询成功!!");
            return JS;
        });
    }

    @Override
    public JSONObject updateDetailData(FlawDetectionPlanVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (CollectionUtil.isNotEmpty(vo.getDetails()) && vo.getDetails().size() > 0) {
                for (FlawDetectionPlanDetail detail : vo.getDetails()) {
                    Integer res = JDBCUtils.update(conn, FlawDetectionPlanSql.updateDetailData,
                            detail.getFlawType(),
                            detail.getQcStandardName(),
                            detail.getCxmc(),
                            detail.getId());
                    if (res <= 0)
                        throw new RuntimeException("修改探伤表失败!!");
                }

                List<Map<String, Object>> esbDataList = new ArrayList<>();
                for (FlawDetectionPlanDetail detail : vo.getDetails()) {
                    Map<String, Object> esbData = new HashMap<>();
                    esbData.put("momId", detail.getId());
                    esbData.put("detectionStandard", detail.getQcStandardName());
                    esbData.put("detectionMethod", detail.getFlawType());
                    esbData.put("productionLine", detail.getCxmc());
                    esbData.put("creatorName", UserData.getInstance().getUserData());
                    esbDataList.add(esbData);
                }

                JSONObject esbResponse = HttpUtil.callEsbByPost(HttpUtil.sendDispatchTask, esbDataList);
                String code = esbResponse.getString("code");

                if (!"200".equals(code) && !"100".equals(code)) {
                    String errorMsg = esbResponse.getString("mesg") != null ?
                            esbResponse.getString("mesg") : esbResponse.getString("msg");
                    throw new RuntimeException("调用ESB接口失败: " + errorMsg);
                }

                log.info("ESB接口调用成功，返回:{}", esbResponse);
                JS.put("info", "修改成功并同步至数智系统!!");
            } else {
                JS.put("info", "无数据修改!!");
            }
            return JS;
        });
    }

    @Override
    public JSONObject inspection(FlawDetectionPlanVo vo) {
        return null;
    }

    @Override
    public JSONObject queryJobNumberAndPartDrawNoSCGL(FlawDetectionPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<FlawDetectionPlanDetail> data = JDBCUtils.getForList(conn, FlawDetectionPlanDetail.class, PublicDataSql.pageDataSql(FlawDetectionPlanSql.queryJobNumberAndPartDrawNoSCGL(dto),
                    dto.getPageSize(), dto.getCurrentPage()));
            if (ObjectUtil.isNotEmpty(data) && data.size() > 0) {
                data = data.stream().map(obj -> {
                    obj.setId(UUID.randomUUID().toString());
                    return obj;
                }).collect(Collectors.toList());
            }
            JS.put("data", CollectionUtil.isEmpty(data) ? new ArrayList<>() : data);
            JS.put("total", CollectionUtil.isEmpty(data) ? BigDecimal.ZERO : data.get(0).getTotal());
            JS.put("info", "查询成功!!");
            return JS;
        });
    }

    @Override
    public JSONObject addOrUpdateData(FlawDetectionPlanVo vo) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (ObjectUtil.isEmpty(vo.getDetails()) || vo.getDetails().size() == 0) {
                JS.put("info", "没有需要处理的数据!!");
                return JS;
            }

            for (FlawDetectionPlanDetail detail : vo.getDetails()) {
                if (ObjectUtil.isEmpty(detail.getId())) {
                    WeldDetail weldDetail = JDBCUtils.getInstance(conn, WeldDetail.class, FlawDetectionPlanSql.queryWeldDetailSql, detail.getXid());
                    if (ObjectUtil.isEmpty(weldDetail)) {
                        throw new RuntimeException("查询焊缝数据失败，XID: " + detail.getXid());
                    }
                    BigDecimal weldCodeExist = JDBCUtils.getValue(conn, FlawDetectionPlanSql.queryWeldCodeSql, weldDetail.getParentId(), detail.getWeldCode());
                    if (weldCodeExist != null && weldCodeExist.compareTo(BigDecimal.ZERO) > 0)
                        throw new RuntimeException("焊缝编号已存在!!");

                    Integer hkwzxhXn = Integer.parseInt(weldDetail.getHkwzxhXn());
                    String newHkwzxhXn = String.valueOf(hkwzxhXn + 1);
                    String hfId = UUID.randomUUID().toString();
                    Integer res = JDBCUtils.update(conn, FlawDetectionPlanSql.insertHFMXDataSql,
                            hfId,
                            UserData.getInstance().getUserData(),
                            new UserData().getNowTime().toString(),
                            detail.getWeldCode(),
                            weldDetail.getParentId(),
                            weldDetail.getWorkshopId(),
                            weldDetail.getMomIsOccupy(),
                            weldDetail.getQcSyncWeld(),
                            weldDetail.getGzzpId(),
                            weldDetail.getHkwzxh(),
                            weldDetail.getZzpId(),
                            weldDetail.getMomSpellingId(),
                            weldDetail.getMomIsOccupyXn(),
                            weldDetail.getGzzpIdXn(),
                            newHkwzxhXn,
                            weldDetail.getZzpIdXn()
                    );

                    if (res <= 0) {
                        throw new RuntimeException("新增焊缝明细数据失败!!");
                    }
                    String[] baseMetalSpecs = splitSpecification(detail.getBaseMetalSpec());
                    String baseMetalOuterDiameter = baseMetalSpecs[0];
                    String baseMetalWallThickness = baseMetalSpecs[1];

                    String[] sonMetalSpecs = splitSpecification(detail.getSonMetalSpec());
                    String sonMetalOuterDiameter = sonMetalSpecs[0];
                    String sonMetalWallThickness = sonMetalSpecs[1];

                    res = JDBCUtils.update(conn, FlawDetectionPlanSql.insertQcTaskSql,
                            UUID.randomUUID().toString(),
                            detail.getBaseMetal(),
                            baseMetalOuterDiameter,
                            baseMetalWallThickness,
                            detail.getSonMetal(),
                            sonMetalOuterDiameter,
                            sonMetalWallThickness,
                            detail.getWeldCode(),
                            hfId,
                            UserData.getInstance().getUserData(),
                            new UserData().getNowTime().toString(),
                            weldDetail.getId()
                    );

                    if (res <= 0) {
                        throw new RuntimeException("新增QCTask任务数据失败!!");
                    }
                }
            }
            JS.put("info", "更新数据成功!!");
            return JS;
        });
    }


    @Override
    public ExecutionResponse startProcess(StartProcessPayload startProcessPayload) {
//        startProcessPayload.setBizDefKey("838a441a-ee13-4ba6-ab96-bca99ccde780");
        startProcessPayload.setName(null);
        startProcessPayload.setVariables(null);
        try {
//            ExecutionResponse response = this.rpcClient.invoke(ExecutionResponse.class, SERVICE_ID, SUNAME, params, null);
            final RuntimeExecutionService service = SpringBeanUtils.getBean(RuntimeExecutionService.class);
            ExecutionResponse response = service.startProcess(startProcessPayload);
            return response;
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public JSONObject addApprovalData(WithdrawalData data) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (ObjectUtil.isEmpty(data) || data.getDetailData().size() == 0) {
                JS.put("info", "没有需要处理数据!!");
                return JS;
            }

            String mainId = UUID.randomUUID().toString();
            Integer res = JDBCUtils.update(conn, FlawDetectionPlanSql.insertWithdrawalMainSql,
                    mainId,
                    data.getMomJobNumber(),
                    data.getMomPartDrawNo(),
                    data.getMomType(),
                    data.getMomWithdrawalReason(),
                    data.getMomWithdrawalPerson(),
                    data.getMomWithdrawalTime(),
                    UserData.getInstance().getUserData(),
                    new UserData().getNowTime().toString()
            );

            if (res <= 0) {
                throw new RuntimeException("新增撤回申请主表数据失败!!");
            }

            for (WithdrawalDetailData detail : data.getDetailData()) {
                String detailId = UUID.randomUUID().toString();
                res = JDBCUtils.update(conn, FlawDetectionPlanSql.insertWithdrawalDetailSql,
                        detailId,
                        mainId,
                        detail.getMomTaskId(),
                        detail.getBaseMetal(),
                        detail.getBaseMetalDiameter(),
                        detail.getBaseMetalThickness(),
                        detail.getSonMetal(),
                        detail.getSonMetalDiameter(),
                        detail.getSonMetalThickness()
                );

                if (res <= 0) {
                    throw new RuntimeException("新增撤回申请明细表数据失败!!");
                }
            }
            JS.put("mainId", mainId);
            JS.put("info", "新增撤回申请成功!!");
            return JS;
        });
    }

    private String[] splitSpecification(String specification) {
        String outerDiameter = "";
        String wallThickness = "";

        if (ObjectUtil.isNotEmpty(specification)) {
            String[] split = specification.split("[×xX*]");
            if (split.length >= 2) {
                outerDiameter = split[0].trim();
                wallThickness = split[1].trim();
            } else if (split.length == 1) {
                outerDiameter = split[0].trim();
            }
        }

        return new String[]{outerDiameter, wallThickness};
    }

    @Override
    public JSONObject delegate102(FlawDetectionPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            List<FlawDetectionPlanDetail> data = JDBCUtils.getForList(conn, FlawDetectionPlanDetail.class, FlawDetectionPlanSql.queryDetailData(dto, "0"));
            if (CollectionUtil.isEmpty(data))
                throw new RuntimeException("没有查询到数据!!");
            Map<String, List<FlawDetectionPlanDetail>> map = data.stream().collect(Collectors.groupingBy(
                    item -> item.getJobNumber() + "_" +
                            item.getPartDrawNo() + "_" +
                            item.getPartName() + "_" +
                            item.getMomNoNumber() + "_" +
                            item.getXid() + "_" +
                            item.getAssemblyBatchNo() + "_" +
                            item.getGroove() + "_" +
                            item.getCompDrawNo() + "_" +
                            item.getWeldPdfFileId()
            ));
            List<Map<String, Object>> result = organizeData(map);
            String entrustId = getData(result);

            //更新qctask表字段 - 分批处理，每批最多900个ID（预留余量）
            List<String> ids = data.stream().map(item -> item.getId()).collect(Collectors.toList());
            int batchSize = 900;
            int totalUpdated = 0;

            for (int i = 0; i < ids.size(); i += batchSize) {
                int endIndex = Math.min(i + batchSize, ids.size());
                List<String> batchIds = ids.subList(i, endIndex);
                String idsStr = String.join(",", batchIds);

                Integer res = JDBCUtils.update(conn,
                        FlawDetectionPlanSql.updateDelegateIssueSql(idsStr), entrustId);
                if (res <= 0)
                    throw new RuntimeException("更新QCTask表字段失败!!");

                totalUpdated += res;
                log.info("批次更新完成，本批数量: {}, 累计更新: {}", batchIds.size(), totalUpdated);
            }

            log.info("所有批次更新完成，总共更新记录数: {}", totalUpdated);

            JS.put("info", "委托下发成功!!");
            return JS;
        });
    }

    private List<Map<String, Object>> organizeData(Map<String, List<FlawDetectionPlanDetail>> map) {
        List<Map<String, Object>> list = new ArrayList<>();

        for (Map.Entry<String, List<FlawDetectionPlanDetail>> entry : map.entrySet()) {
            Map<String, Object> mainMap = new HashMap<>();
            List<FlawDetectionPlanDetail> details = entry.getValue();

            if (details != null && !details.isEmpty()) {
                // 取第一条记录作为主数据（同组数据这些字段应该相同）
                FlawDetectionPlanDetail firstDetail = details.get(0);

                // 设置主表字段
                mainMap.put("jobNo", firstDetail.getJobNumber()); // 工号/令号
                mainMap.put("partName", firstDetail.getPartName()); // 部件名称
                mainMap.put("figureNumber", firstDetail.getPartDrawNo()); // 部件图号
                mainMap.put("partItemDrawingNo", firstDetail.getCompDrawNo());//零件图号
                mainMap.put("entrustingUnit", "自贡管子检查站"); // 委托单位（根据实际业务补充）
                mainMap.put("componentFigureNumber", firstDetail.getMomNoNumber()); // 元件图号
                mainMap.put("pipeLoopId", firstDetail.getXid()); // 管圈id/线边库id
                mainMap.put("grooveType", firstDetail.getGroove()); // 坡口形式
                mainMap.put("serialNo", firstDetail.getAssemblyBatchNo()); // 流程号/流水号
                mainMap.put("weldingJoint", details.size());// 焊缝数量
                mainMap.put("creatorName", UserData.getInstance().getUserData());//下发人
                mainMap.put("pdfId", firstDetail.getWeldPdfFileId());//pdfId
                // 构建明细列表
                List<Map<String, Object>> detailList = new ArrayList<>();
                for (FlawDetectionPlanDetail detail : details) {
                    Map<String, Object> detailMap = new HashMap<>();
                    detailMap.put("momId", detail.getId()); // MOM探伤任务id
                    detailMap.put("partFigureNumber", detail.getCompDrawNo()); // 零件图号
                    detailMap.put("weldNo", detail.getWeldCode()); // 焊缝编号
                    detailMap.put("material", detail.getBaseMetal()); // 母材材质
                    detailMap.put("specification", detail.getBaseMetalSpec()); // 母材规格
                    detailMap.put("subMaterial", detail.getSonMetal()); // 子材材质
                    detailMap.put("subSpecification", detail.getSonMetalSpec()); // 子材规格
                    detailMap.put("detectionStandard", detail.getQcStandardName()); // 探伤标准/级别
                    detailMap.put("detectionMethod", detail.getFlawType()); // 探伤方式
                    detailMap.put("surfaceDetectionRatio",
                            detail.getSamplingProportion() != null ? detail.getSamplingProportion().toString() : ""); // 探伤比例
                    detailMap.put("detectionOccasion", detail.getFlawNode()); // 探伤节点

                    detailList.add(detailMap);
                }

                mainMap.put("detailList", detailList);
                list.add(mainMap);
            }
        }

        return list;
    }

    /**
     * post请求
     *
     * @param map
     * @return
     * @throws Exception
     */
    public static String getData(List<Map<String, Object>> map) throws RuntimeException {
        JSONObject data = HttpUtil.callEsbByPost(HttpUtil.receiveRayEntrustment, map);
        if (data.getInteger("code") == 200) {
            com.alibaba.fastjson.JSONArray dataArray = data.getJSONArray("data");
            if (dataArray != null && !dataArray.isEmpty()) {
                return dataArray.getJSONObject(0).getString("id");
            } else {
                throw new RuntimeException("返回数据为空");
            }
        } else {
            throw new RuntimeException(data.get("msg").toString());
        }
    }

    @Override
    public JSONObject delegate102Pdf(FlawDetectionPlanDto dto) {
        return PuMethod.method(conn -> {
            JSONObject JS = new JSONObject();
            if (ObjectUtil.isEmpty(dto)) {
                throw new IllegalArgumentException("请选择正确的数据");
            }

            List<FlawDetectionPlanDetail> data = JDBCUtils.getForList(conn, FlawDetectionPlanDetail.class,
                    FlawDetectionPlanSql.queryDetailData(dto, "0"));
            if (CollectionUtil.isEmpty(data)) {
                throw new RuntimeException("没有查询到数据!!");
            }

            Map<String, List<FlawDetectionPlanDetail>> sectionMap = data.stream()
                    .collect(Collectors.groupingBy(item ->
                            nullToEmpty(item.getJobNumber()) + "_" + nullToEmpty(item.getPartDrawNo())));

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            try {
                generateDelegate102Pdf(sectionMap, outputStream);
                Map<String, Object> fileMap = new HashMap<>();
                fileMap.put("multipartFile", outputStream.toByteArray());
                JSONObject response = HttpUtil.callEsbByForm(HttpUtil.ESB_CS, HttpUtil.uploadSingleFileAndReturnId,
                        "delegation.pdf", outputStream.toByteArray());
                if (response.getInteger("code") == 200) {
                    String pdfFileId = response.getString("data");
                    if (StringUtils.isNotEmpty(pdfFileId)) {
                        pdfFileId = pdfFileId.replaceAll("\"", "");
                        List<String> taskIds = data.stream().map(FlawDetectionPlanDetail::getId).collect(Collectors.toList());
                        int batchSize = 900;
                        int totalUpdated = 0;
                        for (int i = 0; i < taskIds.size(); i += batchSize) {
                            int endIndex = Math.min(i + batchSize, taskIds.size());
                            List<String> batchIds = taskIds.subList(i, endIndex);
                            String idsStr = String.join(",", batchIds);
                            Integer res = JDBCUtils.update(conn,
                                    DelegationIssuanceSql.updateWeldPdfFileidSql.replace("#{ids}",
                                            StringUtils.conversionDataForIn(idsStr)),
                                    pdfFileId);
                            if (res <= 0) {
                                throw new RuntimeException("更新委托下发表的pdf字段失败!!!");
                            }
                            totalUpdated += res;
                            log.info("PDF字段批次更新完成，本批数量: {}, 累计更新: {}", batchIds.size(), totalUpdated);
                        }
                    }
                }
            } catch (IOException e) {
                log.error("生成102委托下发PDF失败", e);
                throw new RuntimeException("生成pdf失败!!!");
            }
            JS.put("info", "PDF上传成功!!");
            return JS;
        });
    }

    private static String uploadDelegationPdf(String url, String operationCode, Map<String, Object> map) {
        log.info("委托PDF上传接口请求地址:{}", url);
        HttpResponse res = HttpRequest
                .post(url)
                .header("X-Timestamp", String.valueOf(new Date().getTime() / 1000L))
                .header("Authorization", "Bearer c16ecf2d-f48f-1b86-a773-d0177992f90f")
                .header("X-ECC-Current-Tenant", "921184")
                .header("ClientId", HttpUtil.clientId)
                .header("OperationCode", operationCode)
                .form("multipartFile", (byte[]) map.get("multipartFile"), "delegation.pdf")
                .timeout(5000)
                .execute();
        log.error("委托PDF上传接口返回数据:{}", res.body());
        log.error("委托PDF上传接口返回状态码:{}", res.getStatus());
        if (200 == res.getStatus() && JSONObject.parseObject(res.body()).getInteger("code") == 200) {
            return JSONObject.parseObject(res.body()).getString("data");
        }
        throw new RuntimeException("请求委托PDF上传接口失败!!!");
    }

    private void generateDelegate102Pdf(Map<String, List<FlawDetectionPlanDetail>> sectionMap, OutputStream outputStream) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(baos);
        PdfDocument pdf = new PdfDocument(writer);

        PdfFont font = createChineseFont();
        PdfFont boldFont = createBoldFont(font);

        Document document = new Document(pdf, PageSize.A4.rotate());
        document.setMargins(20, 20, 20, 20);
        boolean firstSection = true;
        for (List<FlawDetectionPlanDetail> sectionDetails : sectionMap.values()) {
            if (CollectionUtil.isEmpty(sectionDetails)) {
                continue;
            }
            if (!firstSection) {
                document.add(new AreaBreak(PageSize.A4.rotate()));
            }
            firstSection = false;
            createDelegate102Page(document, font, boldFont, sectionDetails);
        }

        int totalPages = pdf.getNumberOfPages();
        document.close();

        byte[] finalPdfBytes = addTotalPageNumbers(baos.toByteArray(), totalPages);
        outputStream.write(finalPdfBytes);
        outputStream.flush();
    }

    private void createDelegate102Page(Document document, PdfFont font, PdfFont boldFont, List<FlawDetectionPlanDetail> sectionDetails) {
        FlawDetectionPlanDetail firstDetail = sectionDetails.get(0);
        String jobNumber = nullToEmpty(firstDetail.getJobNumber());
        String partDrawNo = nullToEmpty(firstDetail.getPartDrawNo());
        String partName = nullToEmpty(firstDetail.getPartName());
        String grooveForm = nullToEmpty(firstDetail.getGroove());
        String prepareUser = UserData.getInstance().getUserData();
        String prepareDate = new SimpleDateFormat("yyyy-MM-dd").format(new Date());

        float[] colWidths = new float[PDF_TABLE_COLS];
        Arrays.fill(colWidths, 1f);
        Table mainTable = new Table(colWidths)
                .useAllAvailableWidth()
                .setMarginTop(0);

        addLogoCell(mainTable, document, 4);
        Cell titleCell = new Cell(1, 15)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(4)
                .setBorder(cellBorder())
                .add(createNoWrapParagraph("对接焊缝无损检测委托单", boldFont, 14))
                .add(createNoWrapParagraph("NDT Commissioning form for Butt Welds", font, 10));
        mainTable.addCell(titleCell);

        addBilingualLabelCell(mainTable, 1, "产品工号：", "Job No", font);
        addSpanValueCell(mainTable, 2, jobNumber, font);
        addBilingualLabelCell(mainTable, 3, "部件图号：", "Draw. No", font);
        addSpanValueCell(mainTable, 4, partDrawNo, font);
        addBilingualLabelCell(mainTable, 3, "部件名称：", "Name", font);
        addSpanValueCell(mainTable, 3, partName, font);
        addBilingualLabelCell(mainTable, 1, "坡口形式：", "Grove Form", font);
        addSpanValueCell(mainTable, 2, grooveForm, font);

        addBilingualLabelCell(mainTable, 2, "委托单位：", "Entrusting Party", font);
        addSpanValueCell(mainTable, 5, ENTRUSTING_UNIT, font);
        addBilingualLabelCell(mainTable, 4, "委托编制人:", "Prepare", font);
        addSpanValueCell(mainTable, 4, prepareUser, font);
        addBilingualLabelCell(mainTable, 2, "委托日期:", "Date", font);
        addSpanValueCell(mainTable, 2, prepareDate, font);

        int[] dataColSpans = {1, 1, 3, 3, 1, 3, 2, 2, 2, 1};
        String[] headerCn = {"零件图号:", "母材材质", "母材规格:", "子材材质：", "子材规格:", "检测时机：", "检测方法:", "标准/级别", "检测数量", "备注："};
        String[] headerEn = {"Part Draw.", "Material", "Size", "Material", "Size", "Detection Timing", "NDT Method", "Standard/Level", "Testing Number", "Remark"};
        for (int i = 0; i < headerCn.length; i++) {
            addBilingualLabelCell(mainTable, dataColSpans[i], headerCn[i], headerEn[i], font);
        }

        List<GroupedPdfRow> groupedRows = buildGroupedPdfRows(sectionDetails);
        for (GroupedPdfRow row : groupedRows) {
            addSpanDataCell(mainTable, dataColSpans[0], row.compDrawNo, font);
            addSpanDataCell(mainTable, dataColSpans[1], row.baseMetal, font);
            addSpanDataCell(mainTable, dataColSpans[2], row.baseMetalSpec, font);
            addSpanDataCell(mainTable, dataColSpans[3], row.sonMetal, font);
            addSpanDataCell(mainTable, dataColSpans[4], row.sonMetalSpec, font);
            addSpanDataCell(mainTable, dataColSpans[5], row.flawNode, font);
            addSpanDataCell(mainTable, dataColSpans[6], row.flawType, font);
            addSpanDataCell(mainTable, dataColSpans[7], row.qcStandardName, font);
            addSpanDataCell(mainTable, dataColSpans[8], String.valueOf(row.count), font);
            addSpanDataCell(mainTable, dataColSpans[9], "", font);
        }

        document.add(mainTable);
    }

    private List<GroupedPdfRow> buildGroupedPdfRows(List<FlawDetectionPlanDetail> sectionDetails) {
        Map<String, List<FlawDetectionPlanDetail>> rowMap = sectionDetails.stream()
                .collect(Collectors.groupingBy(this::buildPdfRowGroupKey));

        List<GroupedPdfRow> rows = new ArrayList<>();
        for (List<FlawDetectionPlanDetail> details : rowMap.values()) {
            if (CollectionUtil.isEmpty(details)) {
                continue;
            }
            FlawDetectionPlanDetail first = details.get(0);
            GroupedPdfRow row = new GroupedPdfRow();
            row.compDrawNo = nullToEmpty(first.getCompDrawNo());
            row.baseMetal = nullToEmpty(first.getBaseMetal());
            row.baseMetalSpec = nullToEmpty(first.getBaseMetalSpec());
            row.sonMetal = nullToEmpty(first.getSonMetal());
            row.sonMetalSpec = nullToEmpty(first.getSonMetalSpec());
            row.flawNode = nullToEmpty(first.getFlawNode());
            row.qcStandardName = nullToEmpty(first.getQcStandardName());
            row.flawType = details.stream()
                    .map(FlawDetectionPlanDetail::getFlawType)
                    .filter(StringUtils::isNotEmpty)
                    .distinct()
                    .collect(Collectors.joining("/"));
            row.count = details.size();
            rows.add(row);
        }
        return rows;
    }

    private String buildPdfRowGroupKey(FlawDetectionPlanDetail item) {
        return nullToEmpty(item.getJobNumber()) + "_" +
                nullToEmpty(item.getPartDrawNo()) + "_" +
                nullToEmpty(item.getCompDrawNo()) + "_" +
                nullToEmpty(item.getBaseMetal()) + "_" +
                nullToEmpty(item.getBaseMetalSpec()) + "_" +
                nullToEmpty(item.getSonMetal()) + "_" +
                nullToEmpty(item.getSonMetalSpec()) + "_" +
                nullToEmpty(item.getFlawNode()) + "_" +
                nullToEmpty(item.getQcStandardName());
    }

    private PdfFont createChineseFont() {
        try {
            return PdfFontFactory.createFont("STSongStd-Light", "UniGB-UCS2-H");
        } catch (Exception e) {
            try {
                return PdfFontFactory.createFont();
            } catch (IOException ex) {
                throw new RuntimeException("PDF字体初始化失败", ex);
            }
        }
    }

    private PdfFont createBoldFont(PdfFont fallback) {
        try {
            return PdfFontFactory.createFont("SimHei", "UniGB-UCS2-H");
        } catch (Exception e) {
            return fallback;
        }
    }

    private void addLogoCell(Table table, Document document, int colspan) {
        Cell cell = new Cell(1, colspan)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setTextAlignment(TextAlignment.CENTER)
                .setPadding(0)
                .setBorder(cellBorder());
        try {
            byte[] logoBytes = java.util.Base64.getDecoder().decode(cleanBase64String(logo2Base64.logo));
            com.itextpdf.io.image.ImageData logoImageData = ImageDataFactory.create(logoBytes);
            float contentWidth = PageSize.A4.rotate().getWidth() - document.getLeftMargin() - document.getRightMargin();
            float cellWidth = contentWidth * colspan / PDF_TABLE_COLS;
            float logoWidth = cellWidth - 2;
            float logoHeight = logoWidth * logoImageData.getHeight() / logoImageData.getWidth();

            com.itextpdf.layout.element.Image logo = new com.itextpdf.layout.element.Image(logoImageData);
            logo.scaleToFit(logoWidth, logoHeight);
            logo.setHorizontalAlignment(HorizontalAlignment.CENTER);
            cell.add(logo);
        } catch (Exception e) {
            log.warn("Logo加载失败", e);
        }
        table.addCell(cell);
    }

    private void addBilingualLabelCell(Table table, int colspan, String cn, String en, PdfFont font) {
        Cell cell = new Cell(1, colspan)
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setPadding(2)
                .setBorder(cellBorder())
                .add(createNoWrapParagraph(cn, font, 8));
        if (StringUtils.isNotEmpty(en)) {
            cell.add(createNoWrapParagraph(en, font, 7));
        }
        table.addCell(cell);
    }

    private void addSpanValueCell(Table table, int colspan, String value, PdfFont font) {
        table.addCell(createTextCell(colspan, value, font, 9));
    }

    private void addSpanDataCell(Table table, int colspan, String content, PdfFont font) {
        table.addCell(createTextCell(colspan, content, font, 8));
    }

    private Cell createTextCell(int colspan, String content, PdfFont font, float fontSize) {
        return new Cell(1, colspan)
                .add(createNoWrapParagraph(content, font, fontSize))
                .setTextAlignment(TextAlignment.CENTER)
                .setVerticalAlignment(VerticalAlignment.MIDDLE)
                .setPadding(2)
                .setBorder(cellBorder());
    }

    private Paragraph createNoWrapParagraph(String text, PdfFont font, float fontSize) {
        return new Paragraph(sanitizePdfText(text))
                .setFont(font)
                .setFontSize(fontSize)
                .setMultipliedLeading(1.05f)
                .setTextAlignment(TextAlignment.CENTER)
                .setKeepTogether(true)
                .setMargin(0);
    }

    private String sanitizePdfText(String text) {
        if (text == null) {
            return "";
        }
        return text.replace('\u00A0', ' ')
                .replace("Ⅰ", "I")
                .replace("Ⅱ", "II")
                .replace("Ⅲ", "III")
                .replace('／', '/');
    }

    private com.itextpdf.layout.borders.Border cellBorder() {
        return new com.itextpdf.layout.borders.SolidBorder(ColorConstants.BLACK, 0.75f);
    }

    private byte[] addTotalPageNumbers(byte[] pdfBytes, int totalPages) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PdfReader reader = new PdfReader(new ByteArrayInputStream(pdfBytes));
        PdfWriter writer = new PdfWriter(output);
        PdfDocument pdfDoc = new PdfDocument(reader, writer);
        PdfFont pageFont = createChineseFont();

        for (int i = 1; i <= pdfDoc.getNumberOfPages(); i++) {
            PdfPage page = pdfDoc.getPage(i);
            float pageWidth = page.getPageSize().getWidth();
            String text = "第 " + i + " 页 共 " + totalPages + " 页";
            PdfCanvas canvas = new PdfCanvas(page.newContentStreamBefore(), page.getResources(), pdfDoc);
            canvas.beginText()
                    .setFontAndSize(pageFont, 9)
                    .moveText(pageWidth - 100, 15)
                    .showText(text)
                    .endText()
                    .release();
        }
        pdfDoc.close();
        return output.toByteArray();
    }

    private String cleanBase64String(String base64Str) {
        if (base64Str == null) {
            return null;
        }
        if (base64Str.startsWith("data:")) {
            int commaIndex = base64Str.indexOf(',');
            if (commaIndex != -1) {
                base64Str = base64Str.substring(commaIndex + 1);
            }
        }
        base64Str = base64Str.replaceAll("[^A-Za-z0-9+/=]", "");
        int mod = base64Str.length() % 4;
        if (mod != 0) {
            base64Str += "====".substring(mod);
        }
        return base64Str;
    }

    private String nullToEmpty(String value) {
        return value == null ? "" : value;
    }

    private static class GroupedPdfRow {
        private String compDrawNo;
        private String baseMetal;
        private String baseMetalSpec;
        private String sonMetal;
        private String sonMetalSpec;
        private String flawNode;
        private String flawType;
        private String qcStandardName;
        private int count;
    }
}
