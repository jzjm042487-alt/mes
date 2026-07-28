package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.clone.CloneParameter;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.condition.SortCondition;
import com.inspur.edp.cef.entity.condition.SortType;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.wf.runtime.api.payload.StartProcessPayload;
import com.inspur.edp.wf.runtime.entity.ExecutionResponse;
import com.inspur.edp.wf.runtime.entity.ProcessDefinition;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.upgraded.BatchComponentOrderUpgradedBe;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.upgraded.ComponentOrderBe;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.upgraded.ComponentOrderUpgraded;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.utils.HttpClientResult;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.utils.HttpClientUtils;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.utils.InterfaceConfig;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.utils.JDBCUtils;
import com.zaxxer.hikari.HikariDataSource;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.rpc.api.service.RpcClient;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.StreamingOutput;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author guozy
 * @title: OutSourcingServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2025年04月25日 10:47
 */
public class OutSourcingServiceImpl extends BaseService implements OutSourcingService {
    private static final String ZYDF_URL = "https://moa.dongfang.com/bot/dum-e/api/v0/bot/enterprise/921184/text?api_key=057c77da-9e77-4cf3-862a-c91ff8186cac";
    private static final Pattern CODE_PATTERN = Pattern.compile("^([a-zA-Z]+)(\\d+)$");
    private List<String> ORDER_TYPE = Arrays.asList("1", "2", "4", "5", "6", "7");
    private List<String> TOOLSFIXTURES_ORDER_TYPE = Arrays.asList("1", "2", "3");

    private List<String> OUTSOURCING_TYPE = Arrays.asList("1", "2");
    private List<String> ALL_WORK_SHOP = Arrays.asList("101", "102", "103", "104", "106", "201");
    private static final int TOP_LEVEL_CODE_LENGTH = 6;
    private static final int DEFAULT_IN_BATCH_NUM = 99999;
    private Logger logger = LoggerFactory.getLogger(OutSourcingServiceImpl.class);
    //    private String batchOrderSql = "select cbo.id,cbo.QTY,c.SUMWEIGHT sumWeight from DGMOMPTCOMPONENTBATCHORDER cbo left join DGMOMPTCOMPONENTORDER co on cbo.COMPONENTORDERID = co.ID left join DGMOMPTDGFGMCOMPONENT c on co.COMPONENTGID = c.id where co.JOBNUMBER = '%s' and co.PARTSDRAWINGNUMBER = '%s' and co.COMPONENTDRAWINGNUMBER = '%s' and co.COMPONENTDRAWINGNAME = '%s' and cbo.HASDELETED = '0' and co.HASDELETED = '0' and c.UDA2N in ('1','2','4','5','6','7') AND c.GYSL IS NOT NULL";
    private String batchOrderSql = "select cbo.id,cbo.QTY,c.SUMWEIGHT sumWeight from DGMOMPTCOMPONENTBATCHORDER cbo left join DGMOMPTCOMPONENTORDER co on cbo.COMPONENTORDERID = co.ID left join DGMOMPTDGFGMCOMPONENT c on co.COMPONENTGID = c.id where co.JOBNUMBER = '%s' and co.PARTSDRAWINGNUMBER = '%s' and co.COMPONENTDRAWINGNUMBER = '%s' and co.COMPONENTDRAWINGNAME = '%s'  and cbo.batchno = '%s' and cbo.HASDELETED = '0' and co.HASDELETED = '0' and c.UDA2N in ('1','2','4','5','6','7')";
    private String countQty = "select count(*) total from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = '%s' and OUTSOURCINGDETAILID is null";

    private String dataSqlByBatchOrderId = "select a.PROCESSCONTEXT processName,a.QTY qty,a.id id from DGMOMPTOUTSOURCINGDATA a,DGMOMPTOUTSOURCINGPLAN sp where a.PARENTID = sp.id and sp.planType != '3' and sp.EXECSTATUS != '4' and a.BATCHORDERID like %s";
    private String dataSqlByBatchOrderId2 = "select a.PROCESSCONTEXT processName,a.QTY qty,a.id id from DGMOMPTOUTSOURCINGDATA a,DGMOMPTOUTSOURCINGPLAN sp where a.PARENTID = sp.id and sp.planType != '3' and sp.EXECSTATUS != '4' and a.BATCHORDERID in (%s)";
    private String processNameByBatchOrderId = "select distinct do.PROCESSSERIALNUMBER,do.PROCESSNAME processName from DGMOMPTDISPATCHORDER do where do.PROCESSNAME is not null and do.BATCHCOMPONENTORDERID = '%s' and do.DISPATCHTYPE in ('2','3','7','8','9','10') order by to_number(do.PROCESSSERIALNUMBER)";
    private String countOdQty = "select do.id  id,do.PROCESSNAME processName,do.PROCESSNO processNo,sum(d.qty) qty from DGMOMPTDISPATCHORDER do left join DGMOMPTCOMPONENTBATCHORDER cbo on do.BATCHCOMPONENTORDERID = cbo.id left join DGMOMPTOUTSOURCINGDATA d on do.BATCHCOMPONENTORDERID = d.BATCHORDERID and instr(d.PROCESSCONTEXT,do.PROCESSNAME) > 0  where do.DISPATCHTYPE in ('2','3','7','8','9','10') and do.BATCHCOMPONENTORDERID = '%s' group by do.id,do.PROCESSNAME,do.PROCESSNO";
    private String planOrderSql = "select id id,MOMORDERSTATUS momOrderStatus,materialParseStatus materialParseStatus from DGMOMPTDGMOMGLCLFSCGL where MOMJOBNUMBER = '%s' and MOMPARTSDRAWINGNUMBER = '%s' and HASDELETED = '0'";
    private String dispatchOrderByBatchOrderId = "select do.BASETOTALMANHOUR baseTotalManHour,do.QUASIMANHOUR quasiManHour,do.SINGLEMANHOUR singleManHour,do.id,do.PROJECTNAME projectName,do.JOBNUMBER jobNumber,do.PARTSDRAWINGNUMBER partsDrawingNumber,do.PARTSDRAWINGNAME partsDrawingName,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.COMPONENTDRAWINGNAME componentDrawingName, do.MomWorkshopld, do.partOrderPlanId, do.batchComponentOrderId, do.componentGid, do.routingDetailId, do.qcFormId, do.inspectionStandardsId, do.batchNo, do.qcPointType, do.qty, do.dispatchType, do.productionStatus, do.processName, do.processContent, do.processNo, do.processSerialNumber from dispatchOrder.dispatchOrder do where do.BATCHCOMPONENTORDERID = @batchOrderId and do.HASDELETED = '0' and do.DISPATCHTYPE in ('2','3','7','8','9','10') and do.PROCESSNAME in (@processNames) and do.OUTSOURCINGDETAILID is null";
    private String queryComponentOrderBql = "select bom.MOMADVANCETIME advanceTime,bom.MOMPROCESSROUTEID processRouteId,bom.MOMBATCHQUANTITY batchQuantity,bom.MOMLOTQUANTITY lotQuantity, bom.MOMLEVELCODE levelCode,bom.MOMBOMID bomId,bom.MOMPBOMID pbomId,bom.MOMSSBJGUID ssbjGuid, bom.MOMBJGUID bjGuid,bom.momConversionQuantity conversionQuantity,bom.MOMCOMPONENTID materialId, bom.MOMCOMPONENTGID componentGid,comp.SEQNO seqNumber,comp.COMPNAME componentDrawingName,comp.COMPCODE componentDrawingCode,comp.UDA2N orderType,comp.mrl MomBy3,comp.DRAWING componentDrawingNumber,comp.LJLB ljlb,comp.QTY qty,comp.SUMWEIGHT sumWeight,route.MOMFILENUMBERS craftFileNumber from DgFgmBom.DgFgmBom bom,DgFgmComponent.DgFgmComponent comp ,DgFgmProcessRoute.DgFgmProcessRoute route  where bom.MOMCOMPONENTGID = comp.id and bom.MOMBOMID = route.MOMBY10 and (comp.momVirtualPartStatus is null or comp.MomVirtualPartStatus = 1) and bom.MOMSSBJGUID = @ssbjguid order by TO_NUMBER(bom.MOMLEVELCODE)";
    public static final String COMMA = ",";
    public static final String ZG = "101.201.102";
    public static final String DY = "106.103.104";

    private RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);
    public static final String SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.startProcess";
    public static final String CANCEL_SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.cancelSubmit";

    @Override
    public synchronized void savePlan(OutSourcingDto outSourcingDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {

                List<OutSourcingDataDto> sourcingDataDtoList = outSourcingDto.getSourcingDataDtoList();
                String recipient = outSourcingDto.getRecipient();
                String recipientNames = outSourcingDto.getRecipientNames();
                String remark = outSourcingDto.getRemark();
                String planType = outSourcingDto.getPlanType();
                checkOutsourcingPlanParam(outSourcingDto);

                handleOutsourcingPlan(false, "", sourcingDataDtoList, recipient, recipientNames, remark, planType, outSourcingDto.getSuddenChange());
            }
        });
    }

    @Override
    public Response downloadWarrantyFile(String partsOrderId) {
        return beginBefSession(new CallBackReturn<Response>() {
            @Override
            public Response execute() {
                PlanOrder planOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                String checkCode = "";//待查询
                String targetUrl = "http://10.81.201.80:9292/com.dec.pur.scm.service.downloadWarrantyFile?checkCode=" + checkCode;
                CloseableHttpClient httpClient = HttpClients.createDefault();
                HttpGet httpGet = new HttpGet(targetUrl);
                try {
                    httpGet.setHeader("X-ECC-Current-Tenant", "921184");
                    httpGet.setHeader("Authorization", "Bearer 9b39b0a3-7464-fac6-a62e-e2cb390a39a3");
                    httpGet.setHeader("Content-Type", "application/json");
                    CloseableHttpResponse httpResponse = httpClient.execute(httpGet);
                    int statusCode = httpResponse.getStatusLine().getStatusCode();
                    HttpEntity entity = httpResponse.getEntity();
                    String contentType = (entity != null && entity.getContentType() != null)
                            ? entity.getContentType().getValue().toLowerCase() : "";
                    String contentDisposition = httpResponse.getFirstHeader("Content-Disposition") != null
                            ? httpResponse.getFirstHeader("Content-Disposition").getValue().toLowerCase() : "";

                    if (statusCode == 200 && isFileResponse(contentType, contentDisposition)) {
                        StreamingOutput streamingOutput = output -> {
                            try (InputStream inputStream = entity.getContent();
                                 CloseableHttpClient c1 = httpClient;
                                 CloseableHttpResponse r1 = httpResponse) {
                                byte[] buffer = new byte[4096];
                                int bytesRead;
                                while ((bytesRead = inputStream.read(buffer)) != -1) {
                                    output.write(buffer, 0, bytesRead);
                                }
                                output.flush();
                            }
                        };
                        Response.ResponseBuilder responseBuilder = Response.ok(streamingOutput).type(contentType);
                        if (httpResponse.getFirstHeader("Content-Disposition") != null) {
                            responseBuilder.header("Content-Disposition", httpResponse.getFirstHeader("Content-Disposition").getValue());
                        }
                        if (entity.getContentLength() > 0) {
                            responseBuilder.header("Content-Length", entity.getContentLength());
                        }
                        return responseBuilder.build();

                    } else {
                        int finalStatus = (statusCode == 200) ? Response.Status.BAD_REQUEST.getStatusCode() : statusCode;
                        String errorBody = "";
                        if (entity != null) {
                            errorBody = EntityUtils.toString(entity, StandardCharsets.UTF_8);
                        }

                        httpResponse.close();
                        httpClient.close();
                        return Response.status(finalStatus)
                                .type(contentType.isEmpty() ? "application/json;charset=UTF-8" : contentType)
                                .entity(errorBody)
                                .build();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    try {
                        httpClient.close();
                    } catch (IOException ignored) {
                    }
                    return Response.status(Response.Status.INTERNAL_SERVER_ERROR).build();
                }
            }
        });
    }

    /**
     * 判断是否为合法的下载文件响应
     */
    private boolean isFileResponse(String contentType, String contentDisposition) {
        if (contentDisposition.contains("attachment") || contentDisposition.contains("filename")) {
            return true;
        }
        if (contentType.contains("application/json") || contentType.contains("text/html") || contentType.contains("text/plain")) {
            return false;
        }
        return contentType.contains("application/octet-stream")
                || contentType.contains("application/pdf")
                || contentType.contains("application/zip")
                || contentType.startsWith("image/")
                || contentType.startsWith("audio/")
                || contentType.startsWith("video/");
    }

    public void handleOutsourcingPlan(Boolean customizeBalanceNo, String partsOrderId, List<OutSourcingDataDto> sourcingDataDtoList
            , String recipient, String recipientNames, String remark, String planType, String suddenChange) {
        OutSourcingPlan outSourcingPlan = buildOutSourcingPlan(customizeBalanceNo, suddenChange, planType, sourcingDataDtoList, recipient, recipientNames, remark);
        if (customizeBalanceNo) {
            outSourcingPlan.setPartsOrderId(partsOrderId);
            String syncRemark = sourcingDataDtoList.get(0).getRemark();
            if (StringUtils.isNotBlank(syncRemark)) {
                String sql = "update DGMOMPTOUTSOURCINGDATA set REMARK = '" + syncRemark + "' where id in (select d.id from DGMOMPTOUTSOURCINGPLAN p,DGMOMPTOUTSOURCINGDATA d where p.id = d.PARENTID and p.PLANTYPE = '4' and p.PARTSORDERID = '" + partsOrderId + "')";
                sqlExecute(sql);
            }
        }
        save(outSourcingPlan, NameSpaceEnum.OutsourcingPlan);
        List<String> batchOrderIds = outSourcingPlan.getOutSourcingDataList().stream().flatMap(x -> Arrays.stream(x.getBatchOrderId().split(","))).map(String::trim).distinct().collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(batchOrderIds)) {
            String conIds = batchOrderIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
            String sql = " update DGMOMPTCOMPONENTBATCHORDER set outSourcingIssued = '1' where id in (" + conIds + ") ";
            int i = sqlExecute(sql);
        }

        String suName = "wf";
        StartProcessPayload sppl = new StartProcessPayload();
        sppl.setName(null);
        sppl.setVariables(null);
        sppl.setDataId(outSourcingPlan.getId());
        sppl.setBizDefKey("a922bac8-a59f-4dc1-bfdf-e93437be04be");
//                sppl.setProcessDefinitionKey("_ZMJK8YP5");
        LinkedHashMap<String, Object> params = new LinkedHashMap<>();
        params.put("startProcessPayload", sppl);
        String workShop = sourcingDataDtoList.get(0).getWorkshop();
        //101.201.102-自贡
        //106.103.104-德阳
        String wsKey = ZG.contains(workShop) ? "102" : DY.contains(workShop) ? "103" : "外协外委扩散-其他";
        try {
            ExecutionResponse response = rpcClient.invoke(ExecutionResponse.class, SERVICE_ID, suName, params, null);
            logger.error("手动提交审批->response:{}", response);
            List<ProcessDefinition> procDefs = response.getProcDefs();
            if (procDefs.size() > 1) {
                String processId = procDefs.stream().filter(x -> x.getProcDefName().contains(wsKey)).findFirst().map(ProcessDefinition::getProcDefId).orElse("");
                //通过name判断（包含车间短名 102）
                if (StringUtils.isNotBlank(processId)) {
                    sppl.setProcessDefinitionId(processId);
                    response = rpcClient.invoke(ExecutionResponse.class, SERVICE_ID, suName, params, null);
                    logger.error("手动提交审批->response:{}", response);
                } else {
                    logger.error("手动提交审批未匹配默认流程");
                }
            }
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void addPartsOrder(AddPlanOrder addPlanOrder) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = addPlanOrder.getId();
                checkExistById(id, NameSpaceEnum.DGMOMGLCLFSCGL);
                String momJobNumber = addPlanOrder.getMomJobNumber();
                String momPartsDrawingNumber = addPlanOrder.getMomPartsDrawingNumber();
                String momProjectName = addPlanOrder.getMomProjectName();
                String momPartsDrawingName = addPlanOrder.getMomPartsDrawingName();
                if (StringUtils.isAnyBlank(momJobNumber, momPartsDrawingNumber, momProjectName, momPartsDrawingName)) {
                    throw new RuntimeException("参数异常.");
                }
                IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
                IEntityData target = lcp.retrieveDefault();
                IEntityData partsOrderClone = lcp.clone(id, target.getID(), new CloneParameter());
                partsOrderClone.setValue("ssbjId", "");
                partsOrderClone.setValue("momJobNumber", momJobNumber);
                partsOrderClone.setValue("momPartsDrawingNumber", momPartsDrawingNumber);
                partsOrderClone.setValue("momProjectName", momProjectName);
                partsOrderClone.setValue("momPartsDrawingName", momPartsDrawingName);
                partsOrderClone.setValue("momOrderStatus", "1");
                lcp.save();
            }
        });
    }

    @Override
    public void wholePartsOutsourcing(WholePartsOutsourcingDto wholePartsOutsourcingDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<OutSourcingDataDto> sourcingDataDto = new ArrayList<>();
                String planType = "4";
                PlanOrder planOrder = null;
                List<WholePartsOutsourcing> wholePartsOutsourcings = wholePartsOutsourcingDto.getWholePartsOutsourcingList();
                String illustrate = wholePartsOutsourcingDto.getIllustrate();
                String recipient = wholePartsOutsourcingDto.getRecipient();
                String recipientNames = wholePartsOutsourcingDto.getRecipientNames();
                for (WholePartsOutsourcing wholePartsOutsourcing : wholePartsOutsourcings) {
                    String partsOrderId = wholePartsOutsourcing.getPartsOrderId();
                    String outSourcingFactory = wholePartsOutsourcing.getOutSourcingFactory();
//                    String planType = wholePartsOutsourcing.getPlanType();
                    String workshop = wholePartsOutsourcing.getWorkshop();
                    BigDecimal weight = wholePartsOutsourcing.getWeight();
                    String remark = wholePartsOutsourcing.getRemark();
                    if (StringUtils.isAnyBlank(partsOrderId, outSourcingFactory, planType, workshop)) {
                        throw new RuntimeException("参数异常.");
                    }
                    checkExistById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                    checkXzdw(outSourcingFactory);
                    if (!checkExistByEntityFilter(getEntityFilter(Arrays.asList("MomFactoryShortName", "MomDataState"), Arrays.asList(workshop, "0")), NameSpaceEnum.GCJMSYMGCGL)) {
                        throw new RuntimeException("出产单位[" + workshop + "],在工厂管理表查无数据.");
                    }

                    planOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                    });
                    String momPartsDrawingNumber = planOrder.getMomPartsDrawingNumber();
                    String momPartsDrawingName = planOrder.getMomPartsDrawingName();
                    String momJobNumber = planOrder.getMomJobNumber();

                    ComponentOrderBe componentOrderBe = new ComponentOrderBe();
                    componentOrderBe.setPartOrderPlanId(partsOrderId);
                    componentOrderBe.setMomBy2("整部件外协外委");
                    componentOrderBe.setPartsDrawingName(momPartsDrawingName);
                    componentOrderBe.setPartsDrawingNumber(momPartsDrawingNumber);
                    componentOrderBe.setProjectName(planOrder.getMomProjectName());
                    componentOrderBe.setMomWorkshopLd(planOrder.getMomWorkshopld());
                    componentOrderBe.setJobNumber(momJobNumber);
                    componentOrderBe.setOrderType(planType);
                    componentOrderBe.setSeqNumber("1");
                    componentOrderBe.setQty(1);
                    componentOrderBe.setComponentDrawingName(momPartsDrawingName);
                    componentOrderBe.setComponentDrawingNumber(momPartsDrawingNumber);
                    save(componentOrderBe, NameSpaceEnum.componentOrder);

                    BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                    batchComponentOrderBe.setBatchNo("1#");
                    batchComponentOrderBe.setQty(1);
                    batchComponentOrderBe.setMomBy1(weight == null ? "" : weight.toString());
                    save(batchComponentOrderBe, NameSpaceEnum.componentBatchOrder);

                    OutSourcingDataDto outSourcingDataDto = new OutSourcingDataDto();
                    outSourcingDataDto.setOutSourcingFactory(outSourcingFactory);
                    outSourcingDataDto.setBatchNo("1#");
                    outSourcingDataDto.setProcessContext("整部件全工序");
                    outSourcingDataDto.setQty(new BigDecimal("1"));
                    outSourcingDataDto.setCompletedDate(planOrder.getMomTowerDate());
                    outSourcingDataDto.setComponentDrawing(momPartsDrawingNumber);
                    outSourcingDataDto.setComponentName(momPartsDrawingName);
                    outSourcingDataDto.setPartsDrawingNumber(momPartsDrawingNumber);
                    outSourcingDataDto.setJobNumber(momJobNumber);
                    outSourcingDataDto.setBatchOrderId(batchComponentOrderBe.getId());
                    outSourcingDataDto.setRemark(remark);
                    outSourcingDataDto.setWeight(weight);
                    outSourcingDataDto.setWorkshop(workshop);
                    sourcingDataDto.add(outSourcingDataDto);

                }
                handleOutsourcingPlan(true, planOrder.getId(), sourcingDataDto, recipient, recipientNames, illustrate, planType, "0");
            }
        });
    }

    @Override
    public JSONObject toolsFixtures(ToolsFixtures toolsFixtures) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("code", 200);
                jsonObject.put("msg", "success");

                String jobNumber = toolsFixtures.getJobNumber();
                String partsDrawingNumber = toolsFixtures.getPartsDrawingNumber();
                String workshop = toolsFixtures.getWorkshop();
                String projectName = toolsFixtures.getProjectName();
                List<ToolsFixturesSub> toolsFixturesSubs = toolsFixtures.getToolsFixturesSubs();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber, projectName, workshop) || !ALL_WORK_SHOP.contains(workshop)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "工号、部件图号、项目名称、工厂短名不能为空,且工厂短名需为:101/102/103/104/106/201其中的一个.");
                    return jsonObject;
                }
                if (CollectionUtils.isEmpty(toolsFixturesSubs)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "工具工装明细不能为空.");
                    return jsonObject;
                }

                PlanOrder planOrder = createPlanOrder(jobNumber, partsDrawingNumber, workshop, projectName);
                String partsOrderId = planOrder.getId();
                for (ToolsFixturesSub toolsFixturesSub : toolsFixturesSubs) {
                    String componentDrawing = toolsFixturesSub.getComponentDrawing();
                    String componentName = toolsFixturesSub.getComponentName();
                    BigDecimal weight = toolsFixturesSub.getWeight();
                    BigDecimal unitWeight = toolsFixturesSub.getUnitWeight();
                    String planType = toolsFixturesSub.getPlanType();
                    String seqNo = toolsFixturesSub.getSeqNo();
                    if (!TOOLSFIXTURES_ORDER_TYPE.contains(planType)) {
                        jsonObject.put("code", 500);
                        jsonObject.put("msg", "外协外委类型(1:外协 2:外委 3:平衡),需为1/2/3.");
                        return jsonObject;
                    }
                    //partOrderPlanId
                    //componentDrawingNumber
                    //componentDrawingName
                    if (checkExistByEntityFilter(getEntityFilter(Arrays.asList("partOrderPlanId", "componentDrawingNumber", "componentDrawingName", "MomBy2"), Arrays.asList(partsOrderId, componentDrawing, componentName, "零改")), NameSpaceEnum.componentOrder)) {
                        continue;
                    }

                    ComponentOrderBe componentOrderBe = new ComponentOrderBe();
                    componentOrderBe.setPartOrderPlanId(partsOrderId);
                    componentOrderBe.setMomBy2("零改");
                    componentOrderBe.setPartsDrawingName(planOrder.getMomPartsDrawingName());
                    componentOrderBe.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
                    componentOrderBe.setProjectName(planOrder.getMomProjectName());
                    componentOrderBe.setMomWorkshopLd(planOrder.getMomWorkshopld());
                    componentOrderBe.setJobNumber(planOrder.getMomJobNumber());

                    componentOrderBe.setOrderType(toolsFixturesSub.getPlanType());
                    componentOrderBe.setSeqNumber(seqNo);
                    componentOrderBe.setQty(toolsFixturesSub.getQty());
                    componentOrderBe.setComponentDrawingName(componentName);
                    componentOrderBe.setComponentDrawingNumber(componentDrawing);

                    save(componentOrderBe, NameSpaceEnum.componentOrder);

                    BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                    batchComponentOrderBe.setBatchNo("1#");
                    batchComponentOrderBe.setQty(componentOrderBe.getQty());
                    batchComponentOrderBe.setMaterial(toolsFixturesSub.getMrl());
                    batchComponentOrderBe.setSpecification(toolsFixturesSub.getSpec());
                    batchComponentOrderBe.setMomBy1(weight == null ? "" : weight.toString());
                    batchComponentOrderBe.setMomBy2(toolsFixturesSub.getRouteLine());
                    batchComponentOrderBe.setMomBy3(unitWeight == null ? "" : unitWeight.toString());
                    save(batchComponentOrderBe, NameSpaceEnum.componentBatchOrder);
                }

                return jsonObject;
            }
        });
    }

    public PlanOrder createPlanOrder(String jobNumber, String partsDrawingNumber, String workshop, String projectName) {
        PlanOrder planOrder = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momJobNumber", "momPartsDrawingNumber", "hasDeleted"), Arrays.asList(jobNumber, partsDrawingNumber, "0")), new BaseConverter<PlanOrder>() {
        });
        if (Objects.isNull(planOrder)) {
            planOrder = new PlanOrder();
            planOrder.setMomJobNumber(jobNumber);
            planOrder.setMomPartsDrawingNumber(partsDrawingNumber);
            planOrder.setMomWorkshopld(getShopWorkIdBySfn(workshop));
            planOrder.setMomProjectName(projectName);
            planOrder.setOrderStatus("3");
            planOrder.setMomBy2("三包件");
            save(planOrder, NameSpaceEnum.DGMOMGLCLFSCGL);
        }
        return planOrder;
    }

    @Override
    public void threeToolsFixtures(ThreeToolsFixturesDto threeToolsFixturesDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                Boolean projectThreeFix = threeToolsFixturesDto.getProjectThreeFix();
                checkThreeToolsFixturesParam(threeToolsFixturesDto, projectThreeFix);
                List<ThreeToolsFixtures> threeToolsFixtures = threeToolsFixturesDto.getThreeToolsFixtures();
                String remark = threeToolsFixturesDto.getRemark();
                String planType = projectThreeFix ? "4" : "3";
                String shortWorkshopName = "102";
                String shopWorkIdBySfn = getShopWorkIdBySfn(shortWorkshopName);
                String partsOrderId = "";
                List<OutSourcingData> outSourcingData = new ArrayList<>();
                Map<String, List<ThreeToolsFixtures>> jpGroup = threeToolsFixtures.stream().collect(Collectors.groupingBy(x -> x.getJobNumber() + "@" + x.getPartsDrawingNumber()));
                for (String jp : jpGroup.keySet()) {
                    String[] split = jp.split("@");
                    PlanOrder planOrder = createPlanOrder(split[0], split[1], shortWorkshopName, projectThreeFix ? "项目三包件" : "平衡三包件");
                    partsOrderId = planOrder.getId();
                    List<ThreeToolsFixtures> tf = jpGroup.get(jp);
                    for (ThreeToolsFixtures toolsFixtures : tf) {
                        String componentDrawing = toolsFixtures.getComponentDrawing();
                        String componentName = toolsFixtures.getComponentName();
                        BigDecimal weight = toolsFixtures.getWeight();
                        BigDecimal unitWeight = toolsFixtures.getUnitWeight();
                        if (checkExistByEntityFilter(getEntityFilter(Arrays.asList("partOrderPlanId", "componentDrawingNumber", "componentDrawingName", "MomBy2"), Arrays.asList(partsOrderId, componentDrawing, componentName, "三包件")), NameSpaceEnum.componentOrder)) {
                            continue;
                        }
                        ComponentOrderBe componentOrderBe = new ComponentOrderBe();
                        componentOrderBe.setPartOrderPlanId(partsOrderId);
                        componentOrderBe.setMomBy2(projectThreeFix ? "项目三包件" : "平衡三包件");
                        componentOrderBe.setPartsDrawingName(planOrder.getMomPartsDrawingName());
                        componentOrderBe.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
                        componentOrderBe.setProjectName(planOrder.getMomProjectName());
                        componentOrderBe.setMomWorkshopLd(planOrder.getMomWorkshopld());
                        componentOrderBe.setJobNumber(planOrder.getMomJobNumber());
                        componentOrderBe.setOrderType(planType);
                        componentOrderBe.setQty(toolsFixtures.getQty());
                        componentOrderBe.setComponentDrawingName(componentName);
                        componentOrderBe.setComponentDrawingNumber(componentDrawing);
                        save(componentOrderBe, NameSpaceEnum.componentOrder);

                        BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                        batchComponentOrderBe.setBatchNo("1#");
                        batchComponentOrderBe.setQty(componentOrderBe.getQty());
                        batchComponentOrderBe.setMaterial(toolsFixtures.getMrl());
                        batchComponentOrderBe.setSpecification(toolsFixtures.getSpec());
                        batchComponentOrderBe.setMomBy1(weight == null ? "" : weight.toString());
                        batchComponentOrderBe.setMomBy2(toolsFixtures.getRouteLine());
                        batchComponentOrderBe.setMomBy3(unitWeight == null ? "" : unitWeight.toString());
                        save(batchComponentOrderBe, NameSpaceEnum.componentBatchOrder);

                        OutSourcingData sourcingData = new OutSourcingData();
                        String batchOrderId = batchComponentOrderBe.getId();
                        sourcingData.setBatchOrderId(batchOrderId);
                        sourcingData.setJobNumber(planOrder.getMomJobNumber());
                        sourcingData.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
                        sourcingData.setWorkshop(shortWorkshopName);
                        sourcingData.setWorkshopld(shopWorkIdBySfn);
                        sourcingData.setMrl(toolsFixtures.getMrl());
                        sourcingData.setSpec(toolsFixtures.getSpec());
                        sourcingData.setComponentName(toolsFixtures.getComponentName());
                        sourcingData.setComponentDrawing(toolsFixtures.getComponentDrawing());
                        sourcingData.setQty(new BigDecimal(String.valueOf(toolsFixtures.getQty())));
                        sourcingData.setWeight(toolsFixtures.getWeight());
                        sourcingData.setUnitWeight(toolsFixtures.getUnitWeight());
                        sourcingData.setProcessContext(toolsFixtures.getProcessContext());
                        sourcingData.setOutSourcingFactory(toolsFixtures.getOutSourcingFactory());
                        sourcingData.setCompletedDate(toolsFixtures.getCompletedDate());
                        sourcingData.setWorkingHoursAll(toolsFixtures.getWorkingHours() != null ? toolsFixtures.getWorkingHours().toString() : "");
                        outSourcingData.add(sourcingData);
                    }
                }

                OutSourcingPlan outSourcingPlan = new OutSourcingPlan();
                outSourcingPlan.setCreateOnTime(new Date());
                outSourcingPlan.setPartsOrderId(partsOrderId);
                String balanceOrderNo = getBalanceOrderNo(false, shortWorkshopName);
                outSourcingPlan.setBalanceOrderNo(projectThreeFix ? "XMPHD" + balanceOrderNo.substring(5) : balanceOrderNo);
                outSourcingPlan.setPlanType(planType);
                outSourcingPlan.setDrawingMsg(jpGroup.keySet().stream().collect(Collectors.joining("-")));
                outSourcingPlan.setRemark(remark);
                outSourcingPlan.setWorkshopld(shopWorkIdBySfn);
                outSourcingPlan.setOutSourcingDataList(outSourcingData);
                outSourcingPlan.setOutSourcingFactory(outSourcingData.stream().map(x -> x.getOutSourcingFactory().replaceAll(" ", "").replaceAll("，", ",")).flatMap(y -> Stream.of(y.split(","))).distinct().collect(Collectors.joining(",")));
                save(outSourcingPlan, NameSpaceEnum.OutsourcingPlan);
            }
        });
    }

    public void checkThreeToolsFixturesParam(ThreeToolsFixturesDto threeToolsFixturesDto, Boolean projectThreeFix) {
        List<ThreeToolsFixtures> threeToolsFixtures = threeToolsFixturesDto.getThreeToolsFixtures();
        if (CollectionUtils.isEmpty(threeToolsFixtures)) {
            throw new RuntimeException("参数异常.");
        }
        if (threeToolsFixtures.stream().anyMatch(x -> StringUtils.isAnyBlank(projectThreeFix ? x.getJobNumber() : x.getOutSourcingFactory()
                , x.getJobNumber()
                , x.getComponentDrawing()
                , x.getPartsDrawingNumber()
                , x.getProcessContext()
        ) || x.getQty() == null || x.getQty() < 1)) {
            throw new RuntimeException("参数异常:工号、部件图号、零件图号、协作单位、工序内容、数量不能为空.");
        }
        threeToolsFixtures.forEach(x -> checkXzdw(x.getOutSourcingFactory()));
    }

    @Override
    public JobNumberVo queryPartsUpGraded(UpgradedQo upgradedQo) {
        return beginBefSession(new CallBackReturn<JobNumberVo>() {
            @Override
            public JobNumberVo execute() {
                String partsOrderId = upgradedQo.getPartsOrderId();
                String componentId = upgradedQo.getComponentId();
                PlanOrder planOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                ComponentUpgraded componentUpgraded = getById(componentId, NameSpaceEnum.DgFgmComponent, new BaseConverter<ComponentUpgraded>() {
                });
                if (Objects.isNull(planOrder) || Objects.isNull(componentUpgraded)) {
                    throw new RuntimeException("参数异常.");
                }

                String momWorkshopld = planOrder.getMomWorkshopld();
                String shortWorkshopName = getShortWorkshopName(momWorkshopld);

                String ssbjGuid = componentUpgraded.getSsbjGuid();
                JobNumberVo jobNumberVo = new JobNumberVo();
                buildJobNumberVo(planOrder, ssbjGuid, jobNumberVo);

                String oldComponentSql = "SELECT diffMaterial,materialId, componentDrawingCode, componentDrawingNumber, componentDrawingName, craftFileNumbers, batchComponentOrderId, zjlxh FROM ( SELECT co.MATERIALID             AS materialId, co.COMPONENTDRAWINGCODE   AS componentDrawingCode,bzcomp.momby1 AS diffMaterial, co.COMPONENTDRAWINGNUMBER AS componentDrawingNumber, co.COMPONENTDRAWINGNAME   AS componentDrawingName, cbo.CRAFTFILENUMBER       AS craftFileNumbers, cbo.id                    AS batchComponentOrderId, NVL(c.ZJLXH, 0)           AS zjlxh, ROW_NUMBER() OVER ( PARTITION BY co.MATERIALID,bzcomp.momby1, co.COMPONENTDRAWINGCODE, co.COMPONENTDRAWINGNUMBER, co.COMPONENTDRAWINGNAME, cbo.CRAFTFILENUMBER, NVL(c.ZJLXH, 0) ORDER BY cbo.id ASC ) rn FROM DGMOMPTCOMPONENTORDER co JOIN DGMOMPTCOMPONENTBATCHORDER cbo ON cbo.COMPONENTORDERID = co.id    AND cbo.HASDELETED = '0' JOIN DGMOMPTDGFGMBZCOMPONENT bzcomp ON co.MATERIALID = bzcomp.id LEFT JOIN DGMOMPTDGFGMCOMPONENT c     ON c.id = co.COMPONENTGID WHERE co.HASDELETED = '0' and cbo.HASDELETED = '0' AND cbo.CRAFTFILENUMBER IS NOT NULL AND cbo.PARTORDERPLANID = '" + partsOrderId + "' ) WHERE rn = 1 ORDER BY zjlxh";
                List<PartsDrawingNumberVo> oldPartsDrawingNumberVos = sqlQuery(oldComponentSql, new BaseConvertToList<PartsDrawingNumberVo>() {
                });
                if (oldPartsDrawingNumberVos.isEmpty()) {
                    throw new RuntimeException("查无零件订单.");
                }
                String newComponentSql = "SELECT materialId,diffMaterial, componentDrawingCode, componentDrawingNumber, componentDrawingName, craftFileNumbers, zjlxh FROM ( SELECT bom.MOMCOMPONENTID   AS materialId, comp.COMPCODE        AS componentDrawingCode,bzcomp.momby1 AS diffMaterial, comp.DRAWING         AS componentDrawingNumber, comp.COMPNAME        AS componentDrawingName, route.MOMFILENUMBERS AS craftFileNumbers, NVL(comp.ZJLXH, 0)   AS zjlxh, ROW_NUMBER() OVER ( PARTITION BY bom.MOMCOMPONENTID ORDER BY NVL(comp.ZJLXH, 0) DESC ) rn FROM DGMOMPTDGFGMBOM bom JOIN DGMOMPTDGFGMCOMPONENT comp ON bom.MOMCOMPONENTGID = comp.id JOIN DGMOMPTDGFGMBZCOMPONENT bzcomp ON bom.MOMCOMPONENTID = bzcomp.id JOIN DGMOMPTDGFGMPROCESSROUTE route ON bom.MOMBOMID = route.MOMBY10 WHERE (comp.momVirtualPartStatus IS NULL OR comp.MomVirtualPartStatus = 1) AND bom.MOMSSBJGUID = '" + ssbjGuid + "' AND route.MOMFILENUMBERS IS NOT NULL ) WHERE rn = 1 ORDER BY zjlxh DESC";
                List<PartsDrawingNumberVo> newPartsDrawingNumberVos = sqlQuery(newComponentSql, new BaseConvertToList<PartsDrawingNumberVo>() {
                });
                if (newPartsDrawingNumberVos.isEmpty()) {
                    throw new RuntimeException("查询异常,没有查询到升版工序.");
                }

                //处理零件升版逻辑
                List<PartsDrawingNumberVo> finalPartsDrawingNumberVo = compareDiff(oldPartsDrawingNumberVos, newPartsDrawingNumberVos);
                for (PartsDrawingNumberVo partsDrawingNumberVo : finalPartsDrawingNumberVo) {
                    List<CraftFileNumbersVo> children = partsDrawingNumberVo.getChildren();
                    if (CollectionUtils.isEmpty(children)) {
                        throw new RuntimeException("查询零件工艺文件号异常.");
                    }
                    partsDrawingNumberVo.setConfirmation(children.size() > 1);
                    if (!children.isEmpty() && children.size() == 1) {
                        CraftFileNumbersVo craftFileNumbersVo = children.get(0);
                        String craftFileNumbers = craftFileNumbersVo.getCraftFileNumbers();
                        String newCraftFileNumbers = craftFileNumbersVo.getNewCraftFileNumbers();
                        List<ProcessCompare> processCompare = getProcessCompare(shortWorkshopName, partsDrawingNumberVo.getStatus(), craftFileNumbers, newCraftFileNumbers);
                        processCompare.stream().forEach(x -> {
                            x.setCurVersion(upgradedQo.getCurVersion());
                            x.setUpGradedVersion(upgradedQo.getUpGradedVersion());
                        });
                        craftFileNumbersVo.setProcessCompareList(processCompare);
                    } else {
                        children.stream().forEach(x -> x.setProcessCompareList(new ArrayList<>()));
                    }
                }
                finalPartsDrawingNumberVo.sort(Comparator.comparing(PartsDrawingNumberVo::getStatus).reversed().thenComparing(PartsDrawingNumberVo::getZjlxh));
                List<TopPartsDrawingVo> topPartsDrawingVos = new ArrayList<>();
                TopPartsDrawingVo topPartsDrawingVo = buildTopPartsDrawingVo(planOrder);
                topPartsDrawingVo.setChildren(finalPartsDrawingNumberVo);
                topPartsDrawingVos.add(topPartsDrawingVo);
                jobNumberVo.setChildren(topPartsDrawingVos);
                jobNumberVo.setUpGradedVersion(upgradedQo.getUpGradedVersion());
                jobNumberVo.setCurVersion(upgradedQo.getCurVersion());
                return jobNumberVo;
            }
        });
    }

    @Override
    public JobNumberWeldVo queryPartsWeldConfig(UpgradedQo upgradedQo) {
        return beginBefSession(new CallBackReturn<JobNumberWeldVo>() {
            @Override
            public JobNumberWeldVo execute() {
                JobNumberWeldVo jobNumberVo = new JobNumberWeldVo();
                String partsOrderId = upgradedQo.getPartsOrderId();
                PlanOrder planOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                if (Objects.isNull(planOrder)) {
                    throw new RuntimeException("参数异常,查无部件订单.");
                }

                String momJobNumber = planOrder.getMomJobNumber();
//                List<PlanOrder> allPlanOrders = getAllPlanOrdersByJobNumber(momJobNumber);
                List<PlanOrder> allPlanOrders = Arrays.asList(planOrder);

                String sqlDispatchWeld = "SELECT DISTINCT mdo.PARTORDERPLANID partOrderPlanId,mdo.id   AS dispatchOrderId, mdo.BATCHCOMPONENTORDERID AS batchComponentOrderId FROM DGMOMPTDISPATCHORDER mdo JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON mdo.PARTORDERPLANID = scgl.ID AND scgl.HASDELETED = '0' JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON scgl.SSBJID = gyk.SSBJGUID JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON gyk.ID = gykmx.PARENTID AND mdo.PROCESSSERIALNUMBER = gykmx.SERIALNUMBER AND mdo.PROCESSNO = gykmx.PROCESSNUMBER JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.CARDFILEID = gyk.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID WHERE mdo.HASDELETED = '0' AND mdo.PARTORDERPLANID in (" + allPlanOrders.stream().map(x -> "'" + x.getId() + "'").collect(Collectors.joining(",")) + ")";
                List<WeldBatchAndDispatch> weldBatchAndDispatches = sqlQuery(sqlDispatchWeld, new BaseConvertToList<WeldBatchAndDispatch>() {
                });
                if (CollectionUtils.isEmpty(weldBatchAndDispatches)) {
                    return null;
                }
                Map<String, List<WeldBatchAndDispatch>> popIdGroup = weldBatchAndDispatches.stream().collect(Collectors.groupingBy(WeldBatchAndDispatch::getPartOrderPlanId));

                PlanOrder topPlanOrder = allPlanOrders.get(0);
                buildJobNumberVo(topPlanOrder, jobNumberVo);

                Map<String, List<PlanOrder>> groupByIdAndSortPo = groupByIdAndSort(allPlanOrders);
                List<TopPartsDrawingWeldVo> topPartsDrawingVos = new ArrayList<>();
                groupByIdAndSortPo.forEach((id, pos) -> {
                    for (PlanOrder po : pos) {
                        TopPartsDrawingWeldVo topPartsDrawingVo = buildTopPartsDrawingWeldVo(po);
                        topPartsDrawingVo.setChildren(buildDrawingVoChildren(po, popIdGroup));
                        topPartsDrawingVos.add(topPartsDrawingVo);
                    }
                });
                jobNumberVo.setChildren(topPartsDrawingVos);
                /*List<String> batchOrderIdsParam = oldPartsDrawingNumberVos.stream().map(PartsDrawingNumberWeldVo::getBatchComponentOrderId).collect(Collectors.toList());
                List<DispatchOrderWeldBe> dispatchOrderWeldBes = getManyByEntityFilter(NameSpaceEnum.dispatchOrder, getEntityFilterWithCompareHasIn(Arrays.asList("batchComponentOrderId"), Arrays.asList(batchOrderIdsParam),Arrays.asList(ExpressCompareType.In)), new BaseConverter<DispatchOrderWeldBe>() {
                });
                if (!CollectionUtils.isEmpty(dispatchOrderWeldBes)) {
                    dispatchOrderWeldBes.forEach(x->{
                        x.setHasWeld(dispatchOrderIds.contains(x));
                    });
                    Map<String, List<DispatchOrderWeldBe>> cboId2Dis = dispatchOrderWeldBes.stream().collect(Collectors.groupingBy(DispatchOrderWeldBe::getBatchComponentOrderId));
                    if (cboId2Dis != null && !cboId2Dis.isEmpty()) {
                        for (PartsDrawingNumberWeldVo oldPartsDrawingNumberVo : oldPartsDrawingNumberVos) {
                            List<DispatchOrderWeldBe> dowb = cboId2Dis.get(oldPartsDrawingNumberVo.getBatchComponentOrderId());
                            if (!CollectionUtils.isEmpty(dowb)) {
                                dowb.sort(Comparator.comparing(x->StringUtils.isBlank(x.getProcessSerialNumber()) ? 0 : Integer.parseInt(x.getProcessSerialNumber())));
                                oldPartsDrawingNumberVo.setDispatchOrderBes(dowb);
                            }
                        }
                    }
                }*/
                return jobNumberVo;
            }
        });
    }

    public List<PlanOrder> getAllPlanOrdersByJobNumber(String momJobNumber) {
        String allPlanOrderByJnSql = "select distinct s.id,s.momJobNumber,s.momPartsDrawingNumber,s.momPartsDrawingName,s.momProjectName from DGMOMPTDGMOMGLCLFSCGL s,DGMOMPTCOMPONENTORDER co where s.id = co.PARTORDERPLANID and co.CRAFTFILENUMBER is not null and s.MOMJOBNUMBER = '" + momJobNumber + "' and s.HASDELETED = '0' and co.HASDELETED = '0'";
        List<PlanOrder> allPlanOrders = sqlQuery(allPlanOrderByJnSql, new BaseConvertToList<PlanOrder>() {
        });
        return allPlanOrders;
    }

    public List<PartsDrawingNumberWeldVo> buildDrawingVoChildren(PlanOrder po, Map<String, List<WeldBatchAndDispatch>> popIdGroup) {
        String id = po.getId();
        List<WeldBatchAndDispatch> weldBatchAndDispatches = popIdGroup.get(id);
        if (CollectionUtils.isEmpty(weldBatchAndDispatches)) {
            return null;
        }
        String batchOrderIds = weldBatchAndDispatches.stream().map(WeldBatchAndDispatch::getBatchComponentOrderId).distinct().map(x -> "'" + x + "'").collect(Collectors.joining(","));
        String oldComponentSql = "SELECT co.MATERIALID AS materialId,co.COMPONENTDRAWINGCODE AS componentDrawingCode,co.MATERIALCODE AS materialCode,co.id AS componentOrderId,co.COMPONENTDRAWINGNUMBER AS componentDrawingNumber,co.COMPONENTDRAWINGNAME AS componentDrawingName,gyk.CARDNAMEHZ AS craftFileNumbers,cbo.id AS batchComponentOrderId,cbo.finishDetection AS finishDetection,NVL(c .ZJLXH, 0) AS zjlxh FROM DGMOMPTCOMPONENTORDER co JOIN DGMOMPTCOMPONENTBATCHORDER cbo ON cbo.COMPONENTORDERID = co.id AND cbo.HASDELETED = '0' LEFT JOIN DGMOMPTDGFGMCOMPONENT c ON c.id = co.COMPONENTGID LEFT JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON cbo.CRAFTFILENUMBER = gyk.id WHERE co.HASDELETED = '0' and cbo.HASDELETED = '0' AND cbo.CRAFTFILENUMBER IS NOT NULL and (co.ISSPLIT is null or co.ISSPLIT = '0') and (gyk.MOMDATASTATE is null or gyk.MOMDATASTATE = '0') and cbo.id in (" + batchOrderIds + ") AND cbo.PARTORDERPLANID = '" + id + "' order by NVL(c.ZJLXH, 0) ";
        List<PartsDrawingNumberWeldVo> partsDrawingNumberWeldVos = sqlQuery(oldComponentSql, new BaseConvertToList<PartsDrawingNumberWeldVo>() {
        });
        partsDrawingNumberWeldVos.sort(Comparator.comparing(PartsDrawingNumberWeldVo::getZjlxh).thenComparing(PartsDrawingNumberWeldVo::getLabel));
        return partsDrawingNumberWeldVos;
    }

    @Override
    public List<DispatchOrderWeldBe> queryDispatchOrderWeldConfig(String batchOrderId) {
        return beginBefSession(new CallBackReturn<List<DispatchOrderWeldBe>>() {
            @Override
            public List<DispatchOrderWeldBe> execute() {
                String sqlDispatchWeld = "SELECT DISTINCT mdo.id   AS dispatchOrderId, mdo.BATCHCOMPONENTORDERID AS batchComponentOrderId FROM DGMOMPTDISPATCHORDER mdo JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON mdo.PARTORDERPLANID = scgl.ID AND scgl.HASDELETED = '0' JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON scgl.SSBJID = gyk.SSBJGUID JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON gyk.ID = gykmx.PARENTID AND mdo.PROCESSSERIALNUMBER = gykmx.SERIALNUMBER AND mdo.PROCESSNO = gykmx.PROCESSNUMBER JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.CARDFILEID = gyk.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID WHERE mdo.HASDELETED = '0' AND mdo.BATCHCOMPONENTORDERID = '" + batchOrderId + "'";
                List<WeldBatchAndDispatch> weldBatchAndDispatches = sqlQuery(sqlDispatchWeld, new BaseConvertToList<WeldBatchAndDispatch>() {
                });

                List<String> dispatchOrderIds = weldBatchAndDispatches.stream().map(WeldBatchAndDispatch::getDispatchOrderId).distinct().collect(Collectors.toList());
                List<DispatchOrderWeldBe> dispatchOrderWeldBes = getManyByEntityFilter(NameSpaceEnum.dispatchOrder, getEntityFilter(Arrays.asList("batchComponentOrderId", "hasDeleted"), Arrays.asList(batchOrderId, "0")), new BaseConverter<DispatchOrderWeldBe>() {
                });
                if (!dispatchOrderWeldBes.isEmpty()) {
                    DispatchOrderWeldBe dispatchOrderWeldBe = dispatchOrderWeldBes.get(0);
                    String partOrderPlanId = dispatchOrderWeldBe.getPartOrderPlanId();
                    List<WeldModelingConfig104> weldModelingConfig104s = getManyByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partOrderPlanId)), new BaseConverter<WeldModelingConfig104>() {
                    });
                    Map<String, String> id2WeldContext = weldModelingConfig104s.stream().collect(Collectors.toMap(WeldModelingConfig104::getId, WeldModelingConfig104::getWeldContext));
                    dispatchOrderWeldBes.forEach(x -> {
                        x.setHasWeld(dispatchOrderIds.contains(x.getId()));
                        String weldModelConfigIds = x.getWeldModelConfigIds();
                        if (StringUtils.isNotBlank(weldModelConfigIds)) {
                            String[] weldModelConfigIdsArr = weldModelConfigIds.split(",");
                            for (String s : weldModelConfigIdsArr) {
                                x.setWeldContext(StringUtils.isNotBlank(x.getWeldContext()) ? x.getWeldContext() + "," + id2WeldContext.getOrDefault(s,"") : id2WeldContext.getOrDefault(s,""));
                            }
                        }
                    });
                }
                return dispatchOrderWeldBes.stream().sorted(Comparator.comparing(x -> StringUtils.isBlank(x.getProcessSerialNumberView()) ? "0" : x.getProcessSerialNumberView(), DispatchOrderWeldBe::compareNatural)).collect(Collectors.toList());
            }
        });
    }


    @Override
    public List<WeldMrlSpec> queryWeldMrlSpec(String partsOrderId) {
        return beginBefSession(new CallBackReturn<List<WeldMrlSpec>>() {
            @Override
            public List<WeldMrlSpec> execute() {
                PlanOrder byId = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                if (Objects.isNull(byId)) {
                    return null;
                }
                String sql = "select distinct drawing drawing,MRL mrl,PLMGUIGE spec,SEQNO seqNo,DIAMETER diameter,THICK thick from DGMOMPTDGFGMCOMPONENT where SSBJGUID = '" + byId.getSsbjId() + "' and SEQNO is not null order by SEQNO";
                return sqlQuery(sql, new BaseConvertToList<WeldMrlSpec>() {
                });
            }
        });
    }

    @Override
    public List<WeldModelingConfig104> queryWeldConfig104(DispatchAndWeldQo dispatchAndWeldQo) {
        return beginBefSession(new CallBackReturn<List<WeldModelingConfig104>>() {
            @Override
            public List<WeldModelingConfig104> execute() {
                String dispatchOrderId = dispatchAndWeldQo.getDispatchOrderId();
                String partsOrderId = dispatchAndWeldQo.getPartsOrderId();

                PlanOrder planOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                if (planOrder == null) {
                    throw new RuntimeException("通过部件订单id[" + partsOrderId + "],查询不到数据.");
                }
                checkExistById(dispatchOrderId, NameSpaceEnum.dispatchOrder);
                String weldModelConfigIds = dispatchAndWeldQo.getWeldModelConfigIds();
                String weldNos = dispatchAndWeldQo.getWeldNos();

                if (StringUtils.isNotEmpty(weldModelConfigIds)) {
                    if (StringUtils.isNotEmpty(weldNos) && weldModelConfigIds.split(",").length == weldNos.split(",").length) {
                        List<String> ids = Stream.of(weldModelConfigIds.split(",")).collect(Collectors.toList());
                        return getByIds(ids, NameSpaceEnum.WeldModelingConfig, new BaseConverter<WeldModelingConfig104>() {
                        });
                    }
                }

                if (StringUtils.isNotBlank(weldNos) && dispatchAndWeldQo.getHasTs()) {
                    List<String> weldNosCondition = Stream.of(weldNos.split(",")).collect(Collectors.toList());
                    return getManyByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilterWithCompareHasIn(Arrays.asList("weldNo", "partsOrderId"), Arrays.asList(weldNosCondition, partsOrderId), Arrays.asList(ExpressCompareType.In, ExpressCompareType.Equal)), new BaseConverter<WeldModelingConfig104>() {
                    });
                }

//                String sourceSql = "SELECT dhf.BASEMETAL1SERIALNUMBER pSeqNo, dhf.BASEMETAL1NAME pName, dhf.BASEMETAL2NAME sName, dhf.BASEMETAL2SERIALNUMBER sSeqNo, dhf.id weldDetailId, dhf.WPSNUMBER weldMethod, dhf.PARENTDRAWING1 pDrawing, dhf.BASEMETAL1GRADE pMrl, dhf.BASEMETAL1SPECIFICATION pSpec, dhf.PARENTDRAWING2 sDrawing, dhf.BASEMETAL2GRADES sMrl, dhf.BASEMETAL2SPECIFICATIONS sSpec, dhf.hflx weldTypeName FROM DGMOMPTDISPATCHORDER mdo LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON mdo.PARTORDERPLANID = scgl.ID LEFT JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON scgl.SSBJID = gyk.SSBJGUID LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON (gyk.ID = gykmx.PARENTID AND mdo.PROCESSSERIALNUMBER = GYKMX.SERIALNUMBER AND mdo.PROCESSNO = gykmx.PROCESSNUMBER) LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON (dhf.CARDFILEID = GYK.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID) WHERE mdo.HASDELETED = '0' and mdo.id = '" + dispatchOrderId + "' and dhf.id is not null  and dhf.SSBJBB = '" + planOrder.getUpGradedLog() + "'";
                String sourceSql = "SELECT dhf.BASEMETAL1SERIALNUMBER pSeqNo,dhf.BASEMETAL1NAME pName,dhf.BASEMETAL2NAME sName,dhf.BASEMETAL2SERIALNUMBER sSeqNo,dhf.id weldDetailId,dhf.WPSNUMBER weldMethod,dhf.PARENTDRAWING1 pDrawing,dhf.BASEMETAL1GRADE pMrl,dhf.BASEMETAL1SPECIFICATION pSpec,dhf.PARENTDRAWING2 sDrawing,dhf.BASEMETAL2GRADES sMrl,dhf.BASEMETAL2SPECIFICATIONS sSpec,dhf.hflx weldTypeName FROM DGMOMPTDISPATCHORDER mdo JOIN DGMOMPTCOMPONENTBATCHORDER cbo ON cbo.ID = mdo.BATCHCOMPONENTORDERID JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON gyk.ID = cbo.CRAFTFILENUMBER JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON gykmx.PARENTID = gyk.ID AND gykmx.SERIALNUMBER = mdo.PROCESSSERIALNUMBER AND gykmx.PROCESSNUMBER = mdo.PROCESSNO LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.CARDFILEID = gyk.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID WHERE mdo.HASDELETED = '0' AND mdo.id = '" + dispatchOrderId + "' and dhf.id is not null and dhf.SSBJBB = '" + planOrder.getUpGradedLog() + "' ORDER BY mdo.PROCESSSERIALNUMBER, dhf.NUM";
                List<WeldModelingConfig104> weldModelingConfig104s = sqlQuery(sourceSql, new BaseConvertToList<WeldModelingConfig104>() {
                });
                weldModelingConfig104s.forEach(x -> x.setPartsOrderId(partsOrderId));
                return weldModelingConfig104s;
            }
        });
    }

    @Override
    public List<WeldModelingConfig104WithParts> queryWeldModelingConfig104WithParts(DispatchAndWeldWithPartsQo dispatchAndWeldWithPartsQo) {
        return beginBefSession(new CallBackReturn<List<WeldModelingConfig104WithParts>>() {
            @Override
            public List<WeldModelingConfig104WithParts> execute() {
                String momJobNumber = dispatchAndWeldWithPartsQo.getMomJobNumber();
                String momPartsDrawingNumber = dispatchAndWeldWithPartsQo.getMomPartsDrawingNumber();
                String weldNos = dispatchAndWeldWithPartsQo.getWeldNos();
                if (StringUtils.isBlank(momJobNumber)) {
                    return new ArrayList<>();
                }
                List<PlanOrder> allPlanOrdersByJobNumber = getAllPlanOrdersByJobNumber(momJobNumber);
                if (allPlanOrdersByJobNumber.isEmpty()) {
                    return new ArrayList<>();
                }
                if (StringUtils.isNotBlank(momPartsDrawingNumber)) {
                    allPlanOrdersByJobNumber = allPlanOrdersByJobNumber.stream().filter(x -> x.getMomPartsDrawingNumber().equals(momPartsDrawingNumber)).collect(Collectors.toList());
                    if (allPlanOrdersByJobNumber.isEmpty()) {
                        return new ArrayList<>();
                    }
                }
                Map<String, PlanOrder> planOrderMap = allPlanOrdersByJobNumber.stream().collect(Collectors.toMap(PlanOrder::getId, Function.identity()));
                List<WeldModelingConfig104WithParts> weldModelingConfig104WithParts = new ArrayList<>();
                List<WeldModelingConfig104> weldModelingConfig104s = getManyByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilterWithCompareHasIn(Arrays.asList("partsOrderId"), Arrays.asList(allPlanOrdersByJobNumber.stream().map(PlanOrder::getId).collect(Collectors.toList())), Arrays.asList(ExpressCompareType.In)), new BaseConverter<WeldModelingConfig104>() {
                });
                if (StringUtils.isNotBlank(weldNos)) {
                    weldModelingConfig104s = weldModelingConfig104s.stream().filter(x -> weldNos.equals(x.getWeldNo())).collect(Collectors.toList());
                }
                weldModelingConfig104s.sort(Comparator.comparing(WeldModelingConfig104::getWeldNo));
                for (WeldModelingConfig104 weldModelingConfig104 : weldModelingConfig104s) {
                    WeldModelingConfig104WithParts one = new WeldModelingConfig104WithParts();
                    BeanUtils.copyProperties(weldModelingConfig104, one);
                    PlanOrder planOrder = planOrderMap.get(one.getPartsOrderId());
                    if (planOrder != null) {
                        one.setMomJobNumber(planOrder.getMomJobNumber());
                        one.setMomPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
                    }
                    weldModelingConfig104WithParts.add(one);
                }
                return weldModelingConfig104WithParts;
            }
        });
    }


    @Override
    public void saveWeldConfig104(DispatchAndWeldConfigDto dispatchAndWeldConfigDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<WeldModelingConfig104> weldModelingConfigs = dispatchAndWeldConfigDto.getWeldModelingConfigs();
                String dispatchOrderId = dispatchAndWeldConfigDto.getDispatchOrderId();
                String caftFileNos = dispatchAndWeldConfigDto.getCaftFileNos();
                String componentDrawingNumber = dispatchAndWeldConfigDto.getComponentDrawingNumber();
                String materialCode = dispatchAndWeldConfigDto.getMaterialCode();

                if (CollectionUtils.isEmpty(weldModelingConfigs)) {
                    throw new RuntimeException("参数异常.");
                }
                DispatchOrderWeldBe dispatchOrderWeldBe = getById(dispatchOrderId, NameSpaceEnum.dispatchOrder, new BaseConverter<DispatchOrderWeldBe>() {
                });
                if (Objects.isNull(dispatchOrderWeldBe)) {
                    throw new RuntimeException("通过id[" + dispatchOrderId + "],查无派工单.");
                }

                List<String> allWeldNos = weldModelingConfigs.stream().map(WeldModelingConfig104::getWeldNo).filter(Objects::nonNull).flatMap(x -> expandToList(x).stream()).collect(Collectors.toList());
                Set<String> set = new HashSet<>();
                List<String> duplicates = allWeldNos.stream()
                        .filter(weldNo -> !set.add(weldNo))
                        .distinct()
                        .collect(Collectors.toList());

                if (!duplicates.isEmpty()) {
                    throw new RuntimeException("检测到焊缝编号重复，请检查输入：" + String.join(", ", duplicates));
                }

                List<WeldModelingConfig104SplitProcess> weldModelingConfig104SplitProcesses = new ArrayList<>();
                for (WeldModelingConfig104 weldModelingConfig : weldModelingConfigs) {
                    String id = weldModelingConfig.getId();
                    String weldNo = weldModelingConfig.getWeldNo();
                    if (StringUtils.isBlank(weldNo)) {
                        throw new RuntimeException("焊缝编码为空.");
                    }
                    if (StringUtils.isNotBlank(id)) {
                        WeldModelingConfig104 fromDbWmc = getById(id, NameSpaceEnum.WeldModelingConfig, new BaseConverter<WeldModelingConfig104>() {
                        });
                        String weldNoFromDb = fromDbWmc.getWeldNo();
                        if (!weldNoFromDb.equals(weldNo)) {
                            WeldModelingConfig104SplitProcess wmcsp = new WeldModelingConfig104SplitProcess(id, weldNoFromDb, weldNo);
                            weldModelingConfig104SplitProcesses.add(wmcsp);
                        }
                    }
                    String afterHt1Desc = weldModelingConfig.getAfterHt1Desc();
                    String afterHt2Desc = weldModelingConfig.getAfterHt2Desc();
                    String afterHt3Desc = weldModelingConfig.getAfterHt3Desc();
                    String afterHt4Desc = weldModelingConfig.getAfterHt4Desc();
                    String afterHt5Desc = weldModelingConfig.getAfterHt5Desc();
                    String beforeHtDesc = weldModelingConfig.getBeforeHtDesc();
                    String afterWpDesc = weldModelingConfig.getAfterWpDesc();


                    String afterHt1DescJson = weldModelingConfig.getAfterHt1DescJson();
                    String afterHt2DescJson = weldModelingConfig.getAfterHt2DescJson();
                    String afterHt3DescJson = weldModelingConfig.getAfterHt3DescJson();
                    String afterHt4DescJson = weldModelingConfig.getAfterHt4DescJson();
                    String afterHt5DescJson = weldModelingConfig.getAfterHt5DescJson();

                    String afterWpDescJson = weldModelingConfig.getAfterWpDescJson();
                    String beforeHtDescJson = weldModelingConfig.getBeforeHtDescJson();
                    if (StringUtils.isNotBlank(afterHt1Desc)) {
                        weldModelingConfig.setAfterHt1DescJson(buildDescJson(afterHt1Desc, afterHt1DescJson, dispatchOrderId));
                    }
                    if (StringUtils.isNotBlank(afterHt2Desc)) {
                        weldModelingConfig.setAfterHt2DescJson(buildDescJson(afterHt2Desc, afterHt2DescJson, dispatchOrderId));
                    }
                    if (StringUtils.isNotBlank(afterHt3Desc)) {
                        weldModelingConfig.setAfterHt3DescJson(buildDescJson(afterHt3Desc, afterHt3DescJson, dispatchOrderId));
                    }
                    if (StringUtils.isNotBlank(afterHt4Desc)) {
                        weldModelingConfig.setAfterHt4DescJson(buildDescJson(afterHt4Desc, afterHt4DescJson, dispatchOrderId));
                    }
                    if (StringUtils.isNotBlank(afterHt5Desc)) {
                        weldModelingConfig.setAfterHt5DescJson(buildDescJson(afterHt5Desc, afterHt5DescJson, dispatchOrderId));
                    }
                    if (StringUtils.isNotBlank(beforeHtDesc)) {
                        weldModelingConfig.setBeforeHtDescJson(buildDescJson(beforeHtDesc, beforeHtDescJson, dispatchOrderId));
                    }
                    if (StringUtils.isNotBlank(afterWpDesc)) {
                        weldModelingConfig.setAfterWpDescJson(buildDescJson(afterWpDesc, afterWpDescJson, dispatchOrderId));
                    }

                    weldNo = weldNo.replaceAll(" ", "");
                    List<String> weldNosForSplit = expandToList(weldNo);
                    checkWeldNoOfOneJobNumber(id, weldNosForSplit, dispatchOrderWeldBe.getJobNumber());
                    weldModelingConfig.setWeldNos(String.join(",", weldNosForSplit));
                    weldModelingConfig.setCaftFileNos(caftFileNos);
                }

                batchSave(weldModelingConfigs, NameSpaceEnum.WeldModelingConfig);
                dispatchOrderWeldBe.setWeldModelConfigIds(weldModelingConfigs.stream().map(WeldModelingConfig104::getId).collect(Collectors.joining(",")));
                dispatchOrderWeldBe.setWeldNo(weldModelingConfigs.stream().map(WeldModelingConfig104::getWeldNo).collect(Collectors.joining(",")));
                save(dispatchOrderWeldBe, NameSpaceEnum.dispatchOrder);
                String partOrderPlanId = dispatchOrderWeldBe.getPartOrderPlanId();
//                String usql = "SELECT DISTINCT mdo.id AS id, wc.WELDNO weldNo, wc.id weldModelConfigIds FROM DGMOMPTDISPATCHORDER mdo JOIN DGMOMPTCOMPONENTBATCHORDER cbo ON cbo.ID = mdo.BATCHCOMPONENTORDERID JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON gyk.ID = cbo.CRAFTFILENUMBER JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON gykmx.PARENTID = gyk.ID AND gykmx.SERIALNUMBER = mdo.PROCESSSERIALNUMBER AND gykmx.PROCESSNUMBER = mdo.PROCESSNO LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.CARDFILEID = gyk.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID inner JOIN DGMOMPTWELDMODELINGCONFIG wc ON (dhf.BASEMETAL1SERIALNUMBER = wc.PSEQNO AND dhf.BASEMETAL2SERIALNUMBER = wc.SSEQNO AND wc.PARTSORDERID = mdo.PARTORDERPLANID) WHERE wc.PARTSORDERID = '" + partOrderPlanId + "'  and mdo.id != '" + dispatchOrderId + "'";
                String usql = "SELECT DISTINCT mdo.id AS id, wc.WELDNO weldNo, wc.id weldModelConfigIds FROM DGMOMPTDISPATCHORDER mdo JOIN DGMOMPTCOMPONENTBATCHORDER cbo ON cbo.ID = mdo.BATCHCOMPONENTORDERID JOIN DGMOMPTCOMPONENTORDER co ON co.ID = cbo.COMPONENTORDERID JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON gyk.ID = cbo.CRAFTFILENUMBER AND gyk.CARDNAMEHZ = '" + caftFileNos + "' JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON gykmx.PARENTID = gyk.ID AND gykmx.SERIALNUMBER = mdo.PROCESSSERIALNUMBER AND gykmx.PROCESSNUMBER = mdo.PROCESSNO LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON dhf.CARDFILEID = gyk.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID INNER JOIN DGMOMPTWELDMODELINGCONFIG wc ON dhf.BASEMETAL1SERIALNUMBER = wc.PSEQNO AND dhf.BASEMETAL2SERIALNUMBER = wc.SSEQNO AND wc.PARTSORDERID = mdo.PARTORDERPLANID  and wc.caftFileNos = '" + caftFileNos + "' WHERE wc.PARTSORDERID = '" + partOrderPlanId + "'  and mdo.momby4 is null AND mdo.id != '" + dispatchOrderId + "' AND co.COMPONENTDRAWINGNUMBER = '" + componentDrawingNumber + "' ";
                if (StringUtils.isNotBlank(materialCode)) {
                    usql += "  and co.MATERIALCODE = '" + materialCode + "' ";
                }
                List<UpdateDispatchOrderWeldConfig> updateDispatchOrderWeldConfigs = sqlQuery(usql, new BaseConvertToList<UpdateDispatchOrderWeldConfig>() {
                });
                if (!updateDispatchOrderWeldConfigs.isEmpty()) {
                    List<UpdateDispatchOrderWeldConfig> toDb = new ArrayList<>();
                    Map<String, List<UpdateDispatchOrderWeldConfig>> listMap = updateDispatchOrderWeldConfigs.stream().collect(Collectors.groupingBy(UpdateDispatchOrderWeldConfig::getId));
                    listMap.forEach((k, v) -> {
                        UpdateDispatchOrderWeldConfig t = new UpdateDispatchOrderWeldConfig();
                        t.setId(k);
                        List<UpdateDispatchOrderWeldConfig> sortedList = v.stream()
                                .sorted(Comparator.comparing(UpdateDispatchOrderWeldConfig::getWeldNo))
                                .collect(Collectors.toList());
                        t.setWeldNo(sortedList.stream().map(UpdateDispatchOrderWeldConfig::getWeldNo).collect(Collectors.joining(",")));
                        t.setWeldModelConfigIds(sortedList.stream().map(UpdateDispatchOrderWeldConfig::getWeldModelConfigIds).collect(Collectors.joining(",")));
                        toDb.add(t);
                    });
                    batchSave(toDb, NameSpaceEnum.dispatchOrder);
                }

                if (!weldModelingConfig104SplitProcesses.isEmpty()) {
                    for (WeldModelingConfig104SplitProcess weldModelingConfig104SplitProcess : weldModelingConfig104SplitProcesses) {
                        String splitUpdateWeldNosSql = "UPDATE DGMOMPTDISPATCHORDER SET WELDNO = RTRIM(LTRIM( REPLACE( ',' || WELDNO || ',', ',' || '" + weldModelingConfig104SplitProcess.getSourceWeldNo() + "' || ',', ',' || '" + weldModelingConfig104SplitProcess.getTargetWeldNo() + "' || ',' ), ','), ',') WHERE PARTORDERPLANID = '" + dispatchOrderWeldBe.getPartOrderPlanId() + "' and id != '" + dispatchOrderWeldBe.getId() + "' AND WELDMODELCONFIGIDS LIKE '%" + weldModelingConfig104SplitProcess.getId() + "%'";
                        sqlExecute(splitUpdateWeldNosSql);
                    }
                }

            }
        });

    }

    public void checkWeldNoOfOneJobNumber(String id, List<String> weldNosForSplit, String jobNumber) {
        for (String s : weldNosForSplit) {
            String sql = "select count(wmc.id) total from DGMOMPTWELDMODELINGCONFIG wmc,DGMOMPTDGMOMGLCLFSCGL f where wmc.PARTSORDERID = f.id and f.MOMJOBNUMBER = '" + jobNumber + "' and wmc.WELDNOS like '%" + s + "%'";
            if (sqlExecuteCount(sql) > 0 && StringUtils.isBlank(id)) {
                throw new RuntimeException("工号为[" + jobNumber + "]的焊缝编码[" + s + "]重复.");
            }
        }
    }

    public List<String> expandToList(String input) {
        return Arrays.asList(input);
        /*
        if (input == null || input.isEmpty()) {
            return Collections.emptyList();
        }

        // 1. 处理不含连字符的情况（单值原样返回）
        if (!input.contains("-")) {
            return Collections.singletonList(input);
        }

        // 2. 校验连字符数量：split("-", -1) 确保末尾连字符也能被发现
        String[] parts = input.split("-");
        if (parts.length > 2) {
            throw new IllegalArgumentException("格式错误：不支持多段范围输入 [" + input + "]");
        }
        if (parts.length < 2 || parts[0].isEmpty() || parts[1].isEmpty()) {
            throw new IllegalArgumentException("格式错误：连字符前后不能为空 [" + input + "]");
        }

        // 3. 解析起始和结束位置
        Matcher m1 = CODE_PATTERN.matcher(parts[0]);
        Matcher m2 = CODE_PATTERN.matcher(parts[1]);

        if (m1.find() && m2.find()) {
            String prefix1 = m1.group(1);
            String prefix2 = m2.group(1);

            // 校验前后缀是否一致（如 A1-B2 这种通常也是非法的）
            if (!prefix1.equalsIgnoreCase(prefix2)) {
                throw new IllegalArgumentException("前缀不一致：[" + prefix1 + "] vs [" + prefix2 + "]");
            }

            int start = Integer.parseInt(m1.group(2));
            int end = Integer.parseInt(m2.group(2));

            // 4. 生成结果集
            List<String> results = new ArrayList<>();
            // 业务逻辑：包含 start 到 end，并额外外推 1 位
            for (int i = start; i <= end; i++) {
                results.add(prefix1 + i);
            }
            return results;
        }

        // 如果带了连字符但不符合 [字母+数字] 的规则
        throw new IllegalArgumentException("无法解析的编号格式：[" + input + "]");*/
    }

    public String buildDescJson(String desc, String descJson, String dispatchOrderId) {
        Map<String, List<String>> type2DispatchOrderId = new HashMap<>();
        List<DetectionItem> detectionItems = checkGetTsMethod(desc);
        if (StringUtils.isNotBlank(descJson)) {
            type2DispatchOrderId =
                    JSON.parseObject(
                            descJson,
                            new TypeReference<Map<String, List<String>>>() {
                            }
                    );
        }
        List<String> names = detectionItems.stream().map(DetectionItem::getName).distinct().collect(Collectors.toList());

        type2DispatchOrderId.keySet().removeIf(
                key -> !names.contains(key)
        );

        for (DetectionItem detectionItem : detectionItems) {

            String name = detectionItem.getName();
            List<String> dispatchOrderIds = type2DispatchOrderId.get(name);
            if (CollectionUtils.isEmpty(dispatchOrderIds)) {
                dispatchOrderIds = new ArrayList<>();
                dispatchOrderIds.add(dispatchOrderId);
                type2DispatchOrderId.put(name, dispatchOrderIds);
            } else {
                if (!dispatchOrderIds.contains(dispatchOrderId)) {
                    dispatchOrderIds.add(dispatchOrderId);
                }
            }
        }
        return JSON.toJSONString(type2DispatchOrderId);
    }

    public List<DetectionItem> checkGetTsMethod(String beforeHtDesc) {
        List<DetectionItem> detectionItems = DetectionItem.parseLine(beforeHtDesc);
        for (DetectionItem detectionItem : detectionItems) {
            String name = detectionItem.getName();
            IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momRemark", "momDataState"), Arrays.asList(name, "0")));
            oneByEntityFilter = oneByEntityFilter == null ? getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momTsMethod", "momDataState"), Arrays.asList(name, "0"))) : oneByEntityFilter;
            if (oneByEntityFilter == null) {
                throw new RuntimeException("请先确认探伤方式维护是否已添加:" + name);
            }
        }
        return detectionItems;
    }

    private TopPartsDrawingVo buildTopPartsDrawingVo(PlanOrder planOrder) {
        TopPartsDrawingVo topPartsDrawingVo = new TopPartsDrawingVo();
        topPartsDrawingVo.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
        topPartsDrawingVo.setPartsDrawingName(planOrder.getMomPartsDrawingName());
        topPartsDrawingVo.setPartsOrderId(planOrder.getId());
        return topPartsDrawingVo;
    }

    private TopPartsDrawingWeldVo buildTopPartsDrawingWeldVo(PlanOrder planOrder) {
        TopPartsDrawingWeldVo topPartsDrawingVo = new TopPartsDrawingWeldVo();
        topPartsDrawingVo.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
        topPartsDrawingVo.setPartsDrawingName(planOrder.getMomPartsDrawingName());
        topPartsDrawingVo.setPartsOrderId(planOrder.getId());
        return topPartsDrawingVo;
    }

    public List<ProcessCompare> getProcessCompare(String shortWorkshopName, Integer status, String craftFileNumbers, String newCraftFileNumbers) {
        List<ProcessCompare> finalProcessCompares = new ArrayList<>();
        //routeDetailId
        //upgradeRouteDetailId
        String sql = "select rmx.id routeDetailId,rmx.MOMFILENUMBERS momFileNumbers,pfc.ythgxxh,rmx.MOMGZ momGz,rmx.momGzth momGzth,rmx.momSb momSb,rmx.momZcwjandhc momZcwjandhc,rmx.MOMPROCEDURENAME processName,rmx.MOMPROCEDURECONTENT processContent,rmx.MOMPROCEDURECODE processNo,rmx.MOMPROCEDURENUMBER processSerialNumber,rmx.MOMQUALITYPOINT qcPointType,pfc.HJGS baseTotalManHour,pfc.ZJGS quasiManHour,pfc.DJGS singleManHour from DGMOMPTDGFGMPROCESSROUTE route LEFT OUTER JOIN DGMOMPTDGFGMPROCESSROUTEMX rmx ON route.ID = rmx.PARENTID LEFT OUTER JOIN DGMOMPTDGFGMPROCESSFLOWCARD pfc ON rmx.MOMPROCEDURELD = pfc.id where rmx.MOMFILENUMBERS = '%s' and rmx.MOMPROCEDURECODE is not null and rmx.MOMPROCEDURENUMBER is not null";
        List<ProcessCompare> oldProcessCompares = new ArrayList<>();
        if (StringUtils.isNotBlank(craftFileNumbers)) {
            oldProcessCompares = sqlQuery(String.format(sql, craftFileNumbers), new BaseConvertToList<ProcessCompare>() {
            });
        }
        List<ProcessCompare> newProcessCompares = new ArrayList<>();
        if (StringUtils.isNotBlank(newCraftFileNumbers)) {
            newProcessCompares = sqlQuery(String.format(sql, newCraftFileNumbers), new BaseConvertToList<ProcessCompare>() {
            });
        }
        oldProcessCompares.forEach(x -> x.setShortWorkshopName(shortWorkshopName));
        newProcessCompares.forEach(x -> x.setShortWorkshopName(shortWorkshopName));
        if (status == 0) {
            finalProcessCompares = compareDiffProcess(oldProcessCompares, newProcessCompares);
        } else if (status == 1) {
            for (ProcessCompare newProcessCompare : newProcessCompares) {
                ProcessCompare p = new ProcessCompare();
                setNewProcessCompareProperty(p, newProcessCompare);
                //(0:相同,1:不同,2:新增,3:删除)
                p.setStatus(2);
                finalProcessCompares.add(p);
            }
            return finalProcessCompares;
        } else if (status == 2) {
            oldProcessCompares.forEach(x -> x.setStatus(3));
            return oldProcessCompares;
        } else {
            throw new RuntimeException("status异常,原工序与升版工序比较失败.");
        }
        finalProcessCompares.sort(Comparator.comparing(ProcessCompare::getStatus).reversed().thenComparing(y -> Objects.isNull(y.getProcessSerialNumber()) ? y.getUpGradedProcessSerialNumber() : y.getProcessSerialNumber()));
        return finalProcessCompares;
    }

    private ProcessCompare setNewProcessCompareProperty(ProcessCompare p, ProcessCompare newProcessCompare) {
        p.setUpGradedProcessContent(newProcessCompare.getProcessContent());
        p.setUpGradedProcessName(newProcessCompare.getProcessName());
        p.setUpGradedProcessNo(newProcessCompare.getProcessNo());
        p.setUpGradedYthgxxh(newProcessCompare.getYthgxxh());
        p.setUpgradeRouteDetailId(newProcessCompare.getRouteDetailId());
        p.setUpgradeMomFileNumbers(newProcessCompare.getMomFileNumbers());

        p.setUpGradedMomGz(newProcessCompare.getMomGz());
        p.setUpGradedMomGzth(newProcessCompare.getMomGzth());
        p.setUpGradedMomSb(newProcessCompare.getMomSb());
        p.setUpGradedMomZcwjandhc(newProcessCompare.getMomZcwjandhc());

        p.setUpGradedBaseTotalManHour(newProcessCompare.getBaseTotalManHour());
        p.setUpGradedQuasiManHour(newProcessCompare.getQuasiManHour());
        p.setUpGradedSingleManHour(newProcessCompare.getSingleManHour());
        p.setUpGradedQcPointType(newProcessCompare.getQcPointType());

//        p.setProcessNo(newProcessCompare.getProcessNo());
//        p.setProcessName(newProcessCompare.getProcessName());
//        p.setProcessContent(newProcessCompare.getProcessContent());
        p.setUpGradedProcessSerialNumber(newProcessCompare.getProcessSerialNumber());

        return p;
    }

    public List<PartsDrawingNumberVo> compareDiff(
            List<PartsDrawingNumberVo> oldList,
            List<PartsDrawingNumberVo> newList) {

        Map<String, PartsDrawingNumberVo> newMap = newList.stream()
                .collect(Collectors.toMap(
                        PartsDrawingNumberVo::getDiffMaterial,
                        v -> v,
                        (a, b) -> a
                ));

        Set<String> oldIds = oldList.stream()
                .map(PartsDrawingNumberVo::getDiffMaterial)
                .collect(Collectors.toSet());

        List<PartsDrawingNumberVo> result = new ArrayList<>();

        for (PartsDrawingNumberVo oldVo : oldList) {

            PartsDrawingNumberVo vo = new PartsDrawingNumberVo();
            BeanUtils.copyProperties(oldVo, vo);

            PartsDrawingNumberVo newVo = newMap.get(oldVo.getDiffMaterial());

            if (newVo != null) {
                vo.setStatus(0);
                vo.setChildren(buildChildrenForSame(oldVo, newVo));
            } else {
                vo.setStatus(2);
                vo.setChildren(buildChildrenForDelete(oldVo));
            }

            result.add(vo);
        }

        for (PartsDrawingNumberVo newVo : newList) {
            if (!oldIds.contains(newVo.getDiffMaterial())) {
                PartsDrawingNumberVo vo = new PartsDrawingNumberVo();
                BeanUtils.copyProperties(newVo, vo);
                vo.setStatus(1);
                vo.setChildren(buildChildrenForAdd(newVo));
                result.add(vo);
            }
        }

        return result;
    }

    public List<ProcessCompare> compareDiffProcess(
            List<ProcessCompare> oldProcessCompares,
            List<ProcessCompare> newProcessCompares) {

        Map<String, ProcessCompare> newMap = newProcessCompares.stream()
                .collect(Collectors.toMap(
                        ProcessCompare::buildKey,
                        Function.identity(),
                        (a, b) -> a
                ));

        Set<String> oldProcessNos = oldProcessCompares.stream()
                .map(ProcessCompare::buildKey)
                .collect(Collectors.toSet());

        List<ProcessCompare> result = new ArrayList<>();
        //状态(0:相同,1:不同,2:新增,3:删除)
        for (ProcessCompare oldVo : oldProcessCompares) {
            ProcessCompare vo = new ProcessCompare();
            BeanUtils.copyProperties(oldVo, vo);
            ProcessCompare newVo = newMap.get(oldVo.buildKey());
            if (newVo != null) {
                setNewProcessCompareProperty(vo, newVo);
                vo.setStatus(getProcessStatus(vo));
            } else {
                vo.setStatus(3);
            }
            result.add(vo);
        }

        for (ProcessCompare newVo : newProcessCompares) {
            if (!oldProcessNos.contains(newVo.buildKey())) {
                ProcessCompare vo = new ProcessCompare();
                setNewProcessCompareProperty(vo, newVo);
                vo.setStatus(2);
                result.add(vo);
            }
        }

        return result;
    }


    private Integer getProcessStatus(ProcessCompare dispatchOrderBe) {
        String processNo = StringUtils.isNotEmpty(dispatchOrderBe.getProcessNo()) ? dispatchOrderBe.getProcessNo() : "";
        String processName = StringUtils.isNotEmpty(dispatchOrderBe.getProcessName()) ? dispatchOrderBe.getProcessName() : "";
        String processContent = StringUtils.isNotEmpty(dispatchOrderBe.getProcessContent()) ? dispatchOrderBe.getProcessContent() : "";
        String momGz = StringUtils.isNotEmpty(dispatchOrderBe.getMomGz()) ? dispatchOrderBe.getMomGz() : "";
        String momGzth = StringUtils.isNotEmpty(dispatchOrderBe.getMomGzth()) ? dispatchOrderBe.getMomGzth() : "";
        String momZcwjandhc = StringUtils.isNotEmpty(dispatchOrderBe.getMomZcwjandhc()) ? dispatchOrderBe.getMomZcwjandhc() : "";
        String momSb = StringUtils.isNotEmpty(dispatchOrderBe.getMomSb()) ? dispatchOrderBe.getMomSb() : "";
        String singleManHour = StringUtils.isBlank(dispatchOrderBe.getSingleManHour()) ? "" : dispatchOrderBe.getSingleManHour();
        String baseTotalManHour = StringUtils.isBlank(dispatchOrderBe.getBaseTotalManHour()) ? "" : dispatchOrderBe.getBaseTotalManHour();
        String quasiManHour = StringUtils.isBlank(dispatchOrderBe.getQuasiManHour()) ? "" : dispatchOrderBe.getQuasiManHour();
        String qcPointType = StringUtils.isBlank(dispatchOrderBe.getQcPointType()) ? "" : dispatchOrderBe.getQcPointType();
        boolean statusB = momGz.equals(StringUtils.isNotEmpty(dispatchOrderBe.getUpGradedMomGz()) ? dispatchOrderBe.getUpGradedMomGz() : "")
                && momGzth.equals(StringUtils.isNotEmpty(dispatchOrderBe.getUpGradedMomGzth()) ? dispatchOrderBe.getUpGradedMomGzth() : "")
                && momZcwjandhc.equals(StringUtils.isNotEmpty(dispatchOrderBe.getUpGradedMomZcwjandhc()) ? dispatchOrderBe.getUpGradedMomZcwjandhc() : "")
                && momSb.equals(StringUtils.isNotEmpty(dispatchOrderBe.getMomSb()) ? dispatchOrderBe.getMomSb() : "")
                && singleManHour.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedSingleManHour()) ? "" : dispatchOrderBe.getUpGradedSingleManHour())
                && baseTotalManHour.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedBaseTotalManHour()) ? "" : dispatchOrderBe.getUpGradedBaseTotalManHour())
                && quasiManHour.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedQuasiManHour()) ? "" : dispatchOrderBe.getUpGradedQuasiManHour())
                && processNo.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedProcessNo()) ? "" : dispatchOrderBe.getUpGradedProcessNo())
                && processName.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedProcessName()) ? "" : dispatchOrderBe.getUpGradedProcessName())
                && processContent.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedProcessContent()) ? "" : dispatchOrderBe.getUpGradedProcessContent())
                && qcPointType.equals(StringUtils.isBlank(dispatchOrderBe.getUpGradedQcPointType()) ? "" : dispatchOrderBe.getUpGradedQcPointType());
        return statusB ? 0 : 1;
    }

    private static List<String> splitCraftFileNumbers(String value) {
        if (value == null || value.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .distinct()
                .collect(Collectors.toList());
    }

    private List<CraftFileNumbersVo> buildChildrenForAdd(
            PartsDrawingNumberVo newVo) {

        List<CraftFileNumbersVo> children = new ArrayList<>();

        for (String newNum : splitCraftFileNumbers(newVo.getCraftFileNumbers())) {
            CraftFileNumbersVo c = new CraftFileNumbersVo();
            c.setCraftFileNumbers(null);
            c.setNewCraftFileNumbers(newNum);
            children.add(c);
        }

        return children;
    }


    private List<CraftFileNumbersVo> buildChildrenForDelete(
            PartsDrawingNumberVo oldVo) {

        List<CraftFileNumbersVo> children = new ArrayList<>();

        for (String oldNum : splitCraftFileNumbers(oldVo.getCraftFileNumbers())) {
            CraftFileNumbersVo c = new CraftFileNumbersVo();
            c.setCraftFileNumbers(oldNum);
            c.setNewCraftFileNumbers(null);
            children.add(c);
        }

        return children;
    }


    private List<CraftFileNumbersVo> buildChildrenForSame(
            PartsDrawingNumberVo oldVo,
            PartsDrawingNumberVo newVo) {

        List<String> oldList = splitCraftFileNumbers(oldVo.getCraftFileNumbers());
        List<String> newList = splitCraftFileNumbers(newVo.getCraftFileNumbers());

        List<CraftFileNumbersVo> children = new ArrayList<>();
        if (oldList.size() != newList.size()) {
            throw new RuntimeException("文件号异常.");
        }

        if (oldList.size() == 1 && newList.size() == 1) {
            CraftFileNumbersVo c = new CraftFileNumbersVo();
            c.setCraftFileNumbers(oldList.get(0));
            c.setNewCraftFileNumbers(newList.get(0));
            children.add(c);
            return children;
        }

        for (int i = 0; i < oldList.size(); i++) {
            CraftFileNumbersVo craftFileNumbersVo = new CraftFileNumbersVo();
            craftFileNumbersVo.setCraftFileNumbers(oldList.get(i));
            craftFileNumbersVo.setNewCraftFileNumbers(newList.get(i));
            children.add(craftFileNumbersVo);
        }

        return children;
    }


    private void buildJobNumberVo(PlanOrder planOrder, String ssbjGuid, JobNumberVo jobNumberVo) {
        jobNumberVo.setSsbjguid(ssbjGuid);
        jobNumberVo.setPartsOrderId(planOrder.getId());
        jobNumberVo.setProjectName(planOrder.getMomProjectName());
        jobNumberVo.setJobNumber(planOrder.getMomJobNumber());
        jobNumberVo.setPartsDrawingName(planOrder.getMomPartsDrawingName());
        jobNumberVo.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
        jobNumberVo.setMomWorkshopld(planOrder.getMomWorkshopld());
    }

    private void buildJobNumberVo(PlanOrder planOrder, JobNumberWeldVo jobNumberVo) {
        jobNumberVo.setSsbjguid(planOrder.getSsbjId());
        jobNumberVo.setPartsOrderId(planOrder.getId());
        jobNumberVo.setProjectName(planOrder.getMomProjectName());
        jobNumberVo.setJobNumber(planOrder.getMomJobNumber());
//        jobNumberVo.setPartsDrawingName(planOrder.getMomPartsDrawingName());
//        jobNumberVo.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
        jobNumberVo.setMomWorkshopld(planOrder.getMomWorkshopld());
    }


    @Override
    public void submitPartsUpGraded(JobNumberVo jobNumberVo) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String partsOrderId = jobNumberVo.getPartsOrderId();
                String ssbjguid = jobNumberVo.getSsbjguid();
                List<TopPartsDrawingVo> children = jobNumberVo.getChildren();
                if (StringUtils.isBlank(ssbjguid) || CollectionUtils.isEmpty(children) || children.stream().anyMatch(x -> CollectionUtils.isEmpty(x.getChildren()) || x.getChildren().stream().anyMatch(y -> CollectionUtils.isEmpty(y.getChildren()) || y.getChildren().stream().anyMatch(z -> /*CollectionUtils.isEmpty(z.getProcessCompareList()) ||*/ StringUtils.isAllBlank(z.getCraftFileNumbers(), z.getNewCraftFileNumbers()))))) {
                    throw new RuntimeException("参数异常.");
                }
                //暂处理一层
                TopPartsDrawingVo topPartsDrawingVo = children.get(0);
                List<PartsDrawingNumberVo> partsDrawingNumberVos = topPartsDrawingVo.getChildren();

                Set<String> delComponentOrderIds = new HashSet<>();
                Set<String> delBatchComponentOrderIds = new HashSet<>();
                //升版派工单
                Map<String, List<ProcessCompare>> delBatchOrderId2Proccess = new HashMap<>();
                Map<String, List<ProcessCompare>> updateBatchOrderId2Proccess = new HashMap<>();
                Map<String, List<ProcessCompare>> addBatchOrderId2Proccess = new HashMap<>();
                //升版零件订单、派工单
                Map<String, List<ProcessCompare>> addComponentAndProccessMap = new HashMap<>();

                for (PartsDrawingNumberVo partsDrawingNumberVo : partsDrawingNumberVos) {
                    String batchComponentOrderId = partsDrawingNumberVo.getBatchComponentOrderId();
                    String materialId = partsDrawingNumberVo.getMaterialId();
                    List<CraftFileNumbersVo> craftFileNumbersVos = partsDrawingNumberVo.getChildren();
                    //0:相同,1:新增,2:删除
                    if (Objects.isNull(partsDrawingNumberVo.getStatus())) {
                        throw new RuntimeException("partsDrawingNumber的status参数为空.");
                    }
                    int status = partsDrawingNumberVo.getStatus().intValue();
                    if (status == 0) {
                        checkBatchOrderId(batchComponentOrderId);
                        // 工序升版：处理原始工时 qcpointtype
                        for (CraftFileNumbersVo craftFileNumbersVo : craftFileNumbersVos) {
                            List<ProcessCompare> processCompareList = craftFileNumbersVo.getProcessCompareList();
                            handleProcessUpgraded(delBatchOrderId2Proccess, updateBatchOrderId2Proccess
                                    , addBatchOrderId2Proccess, batchComponentOrderId, processCompareList);
                        }
                    } else if (status == 1) {
                        addComponentAndProccessMap.put(materialId, craftFileNumbersVos.stream().flatMap(x -> x.getProcessCompareList().stream()).collect(Collectors.toList()));
                    } else if (status == 2) {
                        checkBatchOrderId(batchComponentOrderId);
                        manyByOneBatchComponentOrderId(delComponentOrderIds, delBatchComponentOrderIds, batchComponentOrderId);
                    } else {
                        throw new RuntimeException("partsDrawingNumber的status参数异常[" + status + "].");
                    }
                }
                //升版工序
                doUpgradedProcess(delBatchOrderId2Proccess, updateBatchOrderId2Proccess, addBatchOrderId2Proccess);
                //升版删除
                doDelComponentAndDispatchOrder(delComponentOrderIds, delBatchComponentOrderIds);

                //升版零件、派工单
                if (!addComponentAndProccessMap.isEmpty()) {
                    handleNewMaterial(ssbjguid, addComponentAndProccessMap, jobNumberVo);
                }
                String curVersion = jobNumberVo.getCurVersion();
                String upGradedVersion = jobNumberVo.getUpGradedVersion();
                saveUpGradedVersionLog(partsOrderId, upGradedVersion, curVersion);

                PlanOrder partsOrder = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                partsOrder.setUpGradedLog(upGradedVersion);
                save(partsOrder, NameSpaceEnum.DGMOMGLCLFSCGL);

                /*CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    try {
                        String msg = "工号: %s,部件图号: %s,下发版本: %s,已升版: %s, 升版时间: %s.";
                        //工号: 1425018N  部件图号: 148FN33.08MX 下发版本: K  已升版: L 升版时间: 2026年2月2日09:46:27
                        sendMessageToZYDFByPhones(Arrays.asList("19979794061"), String.format(msg, partsOrder.getMomJobNumber()
                                , partsOrder.getMomPartsDrawingNumber(), curVersion, upGradedVersion, LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy年MM月dd日HH:mm:ss"))), new HashMap<>());
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.info("部件升版消息发送正常：" + v.toString());
                    } else {
                        logger.error("部件升版消息发送异常: " + e.getMessage());
                    }
                });*/
            }
        });
    }

    public void sendMessageToZYDFByPhones(List<String> phones, String msg, Map<String, Object> urls) {
        if (!CollectionUtils.isEmpty(phones)) {
            Map<String, Object> map = new HashMap<>();
            map.put("text", msg);
            map.put("phones", phones);
            map.put("urls", urls);

            Map<String, String> headers = new HashMap<>();
            headers.put("Content-Type", "application/json");
            try {
                logger.error(String.format("消息发送到智云app的参数信息----------------手机号：【%s】,发送消息：【%s】", JSON.toJSONString(phones), JSON.toJSONString(msg)));
                HttpClientResult post = HttpClientUtils.post(ZYDF_URL, headers, map);
            } catch (Exception e) {
                logger.error(String.format("消息发送失败: %s", e.getMessage()));
            }
        }
    }

    public void handleNewMaterial(String ssbjguid, Map<String, List<ProcessCompare>> addComponentAndProccessMap, JobNumberVo jobNumberVo) {
        String newMaterialSql = "select bom.MOMADVANCETIME advanceTime,bom.MOMLOTQUANTITY lotQuantity,bom.MOMLEVELCODE levelCode,bom.MOMBOMID bomId,bom.MOMPBOMID pbomId,bom.MOMSSBJGUID ssbjGuid,bom.MOMBJGUID bjGuid,bom.momConversionQuantity conversionQuantity,bom.MOMCOMPONENTID materialId,bom.MOMCOMPONENTGID componentGid,comp.SEQNO seqNumber,comp.COMPNAME componentDrawingName,comp.COMPCODE componentDrawingCode,comp.UDA2N orderType,comp.mrl MomBy3,comp.DRAWING componentDrawingNumber,comp.LJLB ljlb,comp.QTY qty,comp.SUMWEIGHT sumWeight,route.MOMFILENUMBERS craftFileNumber from DGMOMPTDGFGMBOM bom, DGMOMPTDGFGMCOMPONENT comp, DGMOMPTDGFGMPROCESSROUTE route where bom.MOMCOMPONENTGID = comp.id and bom.MOMBOMID = route.MOMBY10 and (comp.momVirtualPartStatus is null or comp.MomVirtualPartStatus = 1) and bom.MOMSSBJGUID = '%s' and bom.MOMCOMPONENTID in (%s) and bom.MOMLEVELCODE is not null and comp.DRAWING is not null order by TO_NUMBER(bom.MOMLEVELCODE)";
        Set<String> materialIds = addComponentAndProccessMap.keySet();
        List<ComponentOrderBe> componentOrderBes = sqlQuery(String.format(newMaterialSql, ssbjguid, materialIds.stream().map(mid -> "'" + mid + "'").collect(Collectors.joining(","))), new BaseConvertToList<ComponentOrderBe>() {
        });
        if (CollectionUtils.isEmpty(componentOrderBes)) {
            throw new RuntimeException("查询新增零件失败,materialId:[" + materialIds + "]");
        }
        if (componentOrderBes.stream().map(ComponentOrderBe::getLevelCode).distinct().count() != componentOrderBes.size()) {
            throw new RuntimeException("层级码(levelCode)重复,请联系管理员处理");
        }
        componentOrderBes.stream().forEach(componentOrderBe -> {
            buildComponentOrderBe(componentOrderBe, jobNumberVo);
        });
        List<BatchComponentOrderUpgradedBe> batchComponentOrderBes = new ArrayList<>();
        handleCombinedBatch(componentOrderBes, batchComponentOrderBes);
        batchSave(componentOrderBes, NameSpaceEnum.componentOrder);
        Map<String, String> levelCode2ComponentOrderId = componentOrderBes.stream().collect(Collectors.toMap(ComponentOrderBe::getBaseLevelCode, ComponentOrderBe::getId));
        batchComponentOrderBes.stream().forEach(x -> {
            setComponentOrderId(levelCode2ComponentOrderId, x);
        });
        batchSave(batchComponentOrderBes, NameSpaceEnum.componentBatchOrder);

        List<DispatchOrderBe> dispatchOrderBes = new ArrayList<>();
        batchComponentOrderBes.forEach(bco -> {
            String materialId = bco.getMaterialId();
            List<ProcessCompare> processCompares = addComponentAndProccessMap.get(materialId);
            buildAddDispatchOrderBes(dispatchOrderBes, bco.getId(), processCompares);
        });
        batchSave(dispatchOrderBes, NameSpaceEnum.dispatchOrder);
    }

    public void saveUpGradedVersionLog(String partOrderPlanId, String upGradedVersion, String curVersion) {
        UpGradedVersionLog upGradedVersionLog = new UpGradedVersionLog();
        upGradedVersionLog.setPartsOrderId(partOrderPlanId);
        upGradedVersionLog.setUpGradedVersion(upGradedVersion);
        upGradedVersionLog.setSourceVersion(curVersion);
        save(upGradedVersionLog, NameSpaceEnum.UpGradedVersionLog);
    }

    private void setComponentOrderId(Map<String, String> levelCode2ComponentOrderId, BatchComponentOrderUpgradedBe x) {
        String baseLevelCode = x.getBaseLevelCode();
        String coId = levelCode2ComponentOrderId.get(baseLevelCode);
        if (StringUtils.isBlank(coId)) {
            throw new RuntimeException("零件订单为空!;level code:" + baseLevelCode);
        }

        String baseLevelCodes = x.getComponentOrderIds();
        String[] split = baseLevelCodes.split(",");
        String coIds = "";
        for (String s : split) {
            coIds += (levelCode2ComponentOrderId.get(s) == null ? "" : levelCode2ComponentOrderId.get(s)) + ",";
        }
        x.setComponentOrderIds(coIds.substring(0, coIds.length() - 1));
        x.setComponentOrderId(coId);
    }

    private void buildComponentOrderBe(ComponentOrderBe componentOrderBe, JobNumberVo jobNumberVo) {
        componentOrderBe.setProjectName(jobNumberVo.getProjectName());
        componentOrderBe.setJobNumber(jobNumberVo.getJobNumber());
        componentOrderBe.setPartsDrawingNumber(jobNumberVo.getPartsDrawingNumber());
        componentOrderBe.setPartsDrawingName(jobNumberVo.getPartsDrawingName());
        componentOrderBe.setMomWorkshopLd(jobNumberVo.getMomWorkshopld());
        componentOrderBe.setPartOrderPlanId(jobNumberVo.getPartsOrderId());
        String levelCode = componentOrderBe.getLevelCode();
        componentOrderBe.setBaseLevelCode(levelCode);
        String orderType = componentOrderBe.getOrderType();
        if (StringUtils.isNotBlank(orderType)) {
            if (!ORDER_TYPE.contains(orderType)) {
                orderType = "";
            }
        }
        componentOrderBe.setOrderType(orderType);
        componentOrderBe.setFinishQty(0);
        componentOrderBe.setWasteQty(0);
        componentOrderBe.setOrderStatus("0");
        componentOrderBe.setLevelCode(changeLevelCode(componentOrderBe.getLevelCode()));

    }

    private String changeLevelCode(String levelCode) {
        int length = levelCode.length();
        switch (length) {
            case TOP_LEVEL_CODE_LENGTH:
                return "1";
            case 10:
                return "2";
            case 14:
                return "3";
            case 18:
                return "4";
            case 22:
                return "5";
            case 26:
                return "6";
        }
        return "1";
    }

    /**
     * 合批处理
     *
     * @param componentOrderBes      生成订单
     * @param batchComponentOrderBes 分批订单
     */
    public void handleCombinedBatch
    (List<ComponentOrderBe> componentOrderBes, List<BatchComponentOrderUpgradedBe> batchComponentOrderBes) {
        List<ComponentOrderBe> fp = componentOrderBes.stream().filter(componentOrderBe -> componentOrderBe.getInBatchNum() != DEFAULT_IN_BATCH_NUM).collect(Collectors.toList());
        List<ComponentOrderBe> hp = componentOrderBes.stream().filter(componentOrderBe -> componentOrderBe.getInBatchNum() == DEFAULT_IN_BATCH_NUM).collect(Collectors.toList());
        //相同的物料ID 文件号 , 先和(分组),再根据合批数 分批;
        Map<String, List<ComponentOrderBe>> inCombineBatch = hp.stream().collect(Collectors.groupingBy(co -> co.getMaterialId() + "," + co.getCraftFileNumber()));
        inCombineBatch.forEach((k, v) -> {
            ComponentOrderBe componentOrderBe = v.get(0);
            int inBatchNum = componentOrderBe.getInBatchNum();
            int tmp = inBatchNum;
            int batchNo = 0;
            List<String> inCombineBatchComponentOrderIds = new ArrayList<>();
            for (int i = 0; i < v.size(); i++) {
                ComponentOrderBe cob = v.get(i);
                inCombineBatchComponentOrderIds.add(cob.getBaseLevelCode());
                int qty = cob.getQty();
                tmp -= qty;
                if (i == v.size() - 1) {
                    if (tmp <= 0) {
                        setInCombineBatchComponentOrderIds(inCombineBatchComponentOrderIds, cob);
                        BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(cob, "2");
                        batchComponentOrderBe.setBatchNo(++batchNo + "#");
                        batchComponentOrderBe.setQty(qty);
                        batchComponentOrderBes.add(batchComponentOrderBe);
                    } else {
                        setInCombineBatchComponentOrderIds(inCombineBatchComponentOrderIds, cob);
                        BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(cob, "2");
                        batchComponentOrderBe.setQty(inBatchNum - tmp);
                        batchComponentOrderBe.setBatchNo(++batchNo + "#");
                        batchComponentOrderBes.add(batchComponentOrderBe);
                    }
                } else {
                    if (tmp <= 0) {
                        setInCombineBatchComponentOrderIds(inCombineBatchComponentOrderIds, cob);
                        BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(cob, "2");
                        batchComponentOrderBe.setBatchNo(++batchNo + "#");
                        batchComponentOrderBe.setQty(inBatchNum);
                        batchComponentOrderBes.add(batchComponentOrderBe);
                        tmp += inBatchNum;
                    }
                }
            }
        });

        fp.forEach(componentOrderBe -> {
            int qty = componentOrderBe.getQty();
            //管屏
            //根据用量分批
            Integer conversionQuantity = componentOrderBe.getInBatchNum();
            int divide = qty / conversionQuantity;
            int remainder = qty % conversionQuantity;
            for (int i = 0; i < divide; i++) {
                componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
                BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                batchComponentOrderBe.setBatchNo(i + 1 + "#");
                batchComponentOrderBe.setQty(conversionQuantity);
                batchComponentOrderBes.add(batchComponentOrderBe);
            }
            if (remainder > 0) {
                componentOrderBe.setInCombineBatchComponentOrderIds(componentOrderBe.getBaseLevelCode());
                BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
                batchComponentOrderBe.setBatchNo(1 + "#");
                batchComponentOrderBe.setQty(remainder);
                batchComponentOrderBes.add(batchComponentOrderBe);
            }
        });
    }

    private void setInCombineBatchComponentOrderIds
            (List<String> inCombineBatchComponentOrderIds, ComponentOrderBe cob) {
        cob.setInCombineBatchComponentOrderIds(String.join(",", inCombineBatchComponentOrderIds));
        inCombineBatchComponentOrderIds.clear();
    }

    @NotNull
    private BatchComponentOrderUpgradedBe getBatchComponentOrderBe(ComponentOrderBe componentOrderBe, String
            batchOrCombined) {
        BatchComponentOrderUpgradedBe batchComponentOrderBe = new BatchComponentOrderUpgradedBe();
        buildCommonBatchComponentsOrderBe(componentOrderBe, batchComponentOrderBe, batchOrCombined);
        return batchComponentOrderBe;
    }

    private void buildCommonBatchComponentsOrderBe(ComponentOrderBe componentOrderBe, BatchComponentOrderUpgradedBe
            batchComponentOrderBe, String batchOrCombined) {
        batchComponentOrderBe.setBaseLevelCode(componentOrderBe.getBaseLevelCode());
        batchComponentOrderBe.setPartOrderPlanId(componentOrderBe.getPartOrderPlanId());
        batchComponentOrderBe.setComponentOrderId(componentOrderBe.getId());
        batchComponentOrderBe.setSeqNumber(componentOrderBe.getSeqNumber());
        //是否补料批次(0:否,1:是)
        batchComponentOrderBe.setHasReplenishmented("0");
        //分批合批(1:分批,2:合批)
        batchComponentOrderBe.setBatchOrCombined(batchOrCombined);
        batchComponentOrderBe.setOrderType(componentOrderBe.getOrderType());
        batchComponentOrderBe.setHasIssued("0");
        batchComponentOrderBe.setOrderStatus("0");
        batchComponentOrderBe.setFinishQty(0);
        batchComponentOrderBe.setWasteQty(0);
        batchComponentOrderBe.setMomWorkshopLd(componentOrderBe.getMomWorkshopLd());
        batchComponentOrderBe.setComponetOrderQty(componentOrderBe.getQty());
        batchComponentOrderBe.setBeginDate(componentOrderBe.getPlanBeginDate());
        batchComponentOrderBe.setEndDate(componentOrderBe.getPlanEndDate());

        batchComponentOrderBe.setComponentGid(componentOrderBe.getComponentGid());
        batchComponentOrderBe.setComponentPgid(componentOrderBe.getComponentPgid());
        batchComponentOrderBe.setComponentOrderIds(componentOrderBe.getInCombineBatchComponentOrderIds());
        batchComponentOrderBe.setMaterialId(componentOrderBe.getMaterialId());
        batchComponentOrderBe.setCraftFileNumber(componentOrderBe.getCraftFileNumber());
        batchComponentOrderBe.setSsbjGuid(componentOrderBe.getSsbjGuid());
    }

    private void buildCommonComponentBe(ComponentOrderBe componentOrderBe, ComponentOrderUpgraded componentOrder, JobNumberVo jobNumberVo) {
        componentOrderBe.setLjlb(componentOrder.getLjlb());
        componentOrderBe.setMomBy3(componentOrder.getMomBy3());

        componentOrderBe.setBomId(componentOrder.getBomId());
        componentOrderBe.setSeqNumber(componentOrder.getSeqNumber());

        componentOrderBe.setMomBy1(componentOrder.getLevelCode());
        componentOrderBe.setMomBy2("升版新增");
//        componentOrderBe.setLevelCode(componentOrder.getLevelCode());
        componentOrderBe.setQty(Integer.parseInt(componentOrder.getQty()));


        componentOrderBe.setMaterialId(componentOrder.getMaterialId());
        componentOrderBe.setSsbjGuid(componentOrder.getSsbjGuid());
        //0:未开工,1:已开工,2:已完工

        //生产类型(0:厂内,1:外协,2:外委,3:平衡)
        String orderType = componentOrder.getOrderType();
        if (StringUtils.isNotBlank(orderType)) {
            if (!ORDER_TYPE.contains(orderType)) {
                orderType = "";
            }
        }
        componentOrderBe.setOrderType(orderType);

        //零件订单生成方式(0:手动下发,1:ERP同步,2:共同整合)
        componentOrderBe.setOrderGenerateType("0");
        componentOrderBe.setConversionQuantity(componentOrder.getConversionQuantity());
        componentOrderBe.setComponentDrawingName(componentOrder.getComponentDrawingName());
        componentOrderBe.setComponentDrawingNumber(componentOrder.getComponentDrawingNumber());
        componentOrderBe.setComponentDrawingCode(componentOrder.getComponentDrawingCode());
        componentOrderBe.setCraftFileNumber(componentOrder.getCraftFileNumber());

    }

    public void doUpgradedProcess(Map<String, List<ProcessCompare>> delBatchOrderId2Proccess, Map<String, List<ProcessCompare>> updateBatchOrderId2Proccess, Map<String, List<ProcessCompare>> addBatchOrderId2Proccess) {
        String delDis = " update DGMOMPTDISPATCHORDER set HASDELETED = '1' where BATCHCOMPONENTORDERID = '%s' and PROCESSNO in (%s) and PROCESSNAME in (%s) and PROCESSSERIALNUMBER in (%s)";
        String delDisDetail = " update DGMOMPTDISPATCHORDERDETAIL set HASDELETED = '1' where DISPATCHORDERID in (select id from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = '%s' and PROCESSNO in (%s) and PROCESSNAME in (%s) and PROCESSSERIALNUMBER in (%s) ) ";
        delBatchOrderId2Proccess.forEach((batchComponentOrderId, processCompare) -> {
            sqlExecute(String.format(delDis, batchComponentOrderId
                    , processCompare.stream().map(x -> "'" + x.getProcessNo() + "'").collect(Collectors.joining(","))
                    , processCompare.stream().map(x -> "'" + x.getProcessName() + "'").collect(Collectors.joining(","))
                    , processCompare.stream().map(x -> "'" + x.getProcessSerialNumber() + "'").collect(Collectors.joining(","))
            ));
            sqlExecute(String.format(delDisDetail, batchComponentOrderId
                    , processCompare.stream().map(x -> "'" + x.getProcessNo() + "'").collect(Collectors.joining(","))
                    , processCompare.stream().map(x -> "'" + x.getProcessName() + "'").collect(Collectors.joining(","))
                    , processCompare.stream().map(x -> "'" + x.getProcessSerialNumber() + "'").collect(Collectors.joining(","))
            ));
        });
        List<DispatchOrderBe> dispatchOrderBes = new ArrayList<>();
        updateBatchOrderId2Proccess.forEach((batchComponentOrderId, processCompare) -> {
            buildUpdateDispatchOrderBes(dispatchOrderBes, batchComponentOrderId, processCompare);

            String fileNumbers = processCompare.stream().map(ProcessCompare::getUpgradeMomFileNumbers).distinct().collect(Collectors.joining(","));
            String updateFileNumbersSql = "update DGMOMPTCOMPONENTBATCHORDER set CRAFTFILENUMBER = '" + fileNumbers + "' where id = '" + batchComponentOrderId + "'";
            sqlExecute(updateFileNumbersSql);
        });

        addBatchOrderId2Proccess.forEach((batchComponentOrderId, processCompare) -> {
            buildAddDispatchOrderBes(dispatchOrderBes, batchComponentOrderId, processCompare);
            String fileNumbers = processCompare.stream().map(ProcessCompare::getUpgradeMomFileNumbers).distinct().collect(Collectors.joining(","));
            String updateFileNumbersSql = "update DGMOMPTCOMPONENTBATCHORDER set CRAFTFILENUMBER = '" + fileNumbers + "' where id = '" + batchComponentOrderId + "'";
            sqlExecute(updateFileNumbersSql);
        });

        batchSave(dispatchOrderBes, NameSpaceEnum.dispatchOrder);
    }

    public void buildUpdateDispatchOrderBes(List<DispatchOrderBe> dispatchOrderBes, String batchComponentOrderId, List<ProcessCompare> processCompare) {
        if (!CollectionUtils.isEmpty(processCompare)) {
            String sql = "select MomWorkshopld,batchComponentOrderId,componentGid,batchNo,id,projectName,PROCESSNO processNo,jobNumber,partsDrawingNumber,partsDrawingName,componentDrawingNumber,componentDrawingName,partOrderPlanId,processName,processContent,qty,routingDetailId,PROCESSSERIALNUMBER processSerialNumber from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = '" + batchComponentOrderId + "'  and HASDELETED = '0' and PROCESSSERIALNUMBER is not null";
            List<DispatchOrderBeTmp> baseDispatchOrderBes = sqlQuery(sql, new BaseConvertToList<DispatchOrderBeTmp>() {
            });
            if (CollectionUtils.isEmpty(baseDispatchOrderBes)) {
                throw new RuntimeException("通过分批订单id[" + batchComponentOrderId + "],查不到派工单.");
            }
            Map<String, List<DispatchOrderBeTmp>> processNoAndSerialGroup = baseDispatchOrderBes.stream().collect(Collectors.groupingBy(x -> x.getProcessNo() + "-" + x.getProcessSerialNumber()));
            for (ProcessCompare compare : processCompare) {
                String processNo = compare.getProcessNo();
                Integer processSerialNumber = compare.getProcessSerialNumber();
                List<DispatchOrderBeTmp> dispatchOrderBeTmps = processNoAndSerialGroup.get(processNo + "-" + processSerialNumber);
                if (CollectionUtils.isEmpty(dispatchOrderBeTmps)) {
                    throw new RuntimeException("通过分批订单id[" + batchComponentOrderId + "],未查询出工序编码[" + processNo + "],工序序号[" + processSerialNumber + "]的派工单.");
                }
                if (dispatchOrderBeTmps.size() != 1) {
                    throw new RuntimeException("通过分批订单id[" + batchComponentOrderId + "],查询出多个工序编码[" + processNo + "],工序序号[" + processSerialNumber + "]相同的派工单.");
                }
                DispatchOrderBeTmp dispatchOrderBeTmp = dispatchOrderBeTmps.get(0);
                DispatchOrderBe dispatchOrderBe = new DispatchOrderBe();
                BeanUtils.copyProperties(dispatchOrderBeTmp, dispatchOrderBe);
                dispatchOrderBe.setProcessNo(compare.getUpGradedProcessNo());
                dispatchOrderBe.setProcessName(compare.getUpGradedProcessName());
                dispatchOrderBe.setProcessContent(compare.getUpGradedProcessContent());
                dispatchOrderBe.setRoutingDetailId(compare.getUpgradeRouteDetailId());
                dispatchOrderBe.setBalanceStatus("2");

                dispatchOrderBe.setMomGz(compare.getUpGradedMomGz());
                dispatchOrderBe.setMomGzth(compare.getUpGradedMomGzth());
                dispatchOrderBe.setMomSb(compare.getUpGradedMomSb());
                dispatchOrderBe.setMomZcwjandhc(compare.getUpGradedMomZcwjandhc());
                dispatchOrderBe.setQcPointType(compare.getUpGradedQcPointType());
                dispatchOrderBe.setProcessSerialNumber(compare.getUpGradedProcessSerialNumber());
                dispatchOrderBe.setSingleManHour(compare.getUpGradedSingleManHour());
                dispatchOrderBe.setQuasiManHour(compare.getUpGradedQuasiManHour());
                dispatchOrderBe.setBaseTotalManHour(compare.getUpGradedBaseTotalManHour());
                dispatchOrderBes.add(dispatchOrderBe);
            }
        }
    }

    public void buildAddDispatchOrderBes(List<DispatchOrderBe> dispatchOrderBes, String batchComponentOrderId, List<ProcessCompare> processCompare) {
        String sql = "select cbo.MomWorkshopld,cbo.id batchComponentOrderId,co.componentGid,cbo.batchNo,co.projectName,co.jobNumber,co.partsDrawingNumber,co.partsDrawingName,co.componentDrawingNumber,co.componentDrawingName,co.partOrderPlanId,cbo.qty from DGMOMPTCOMPONENTORDER co,DGMOMPTCOMPONENTBATCHORDER cbo where co.id = cbo.COMPONENTORDERID and cbo.id = '" + batchComponentOrderId + "' and cbo.HASDELETED = '0' and ROWNUM = 1";
        List<BaseDispatchOrderBe> baseDispatchOrderBes = sqlQuery(sql, new BaseConvertToList<BaseDispatchOrderBe>() {
        });
        if (CollectionUtils.isEmpty(baseDispatchOrderBes)) {
            throw new RuntimeException("通过分批订单id[" + batchComponentOrderId + "],查不到派工单.");
        }
        BaseDispatchOrderBe baseDispatchOrderBe = baseDispatchOrderBes.get(0);
        processCompare.forEach(compare -> {
            DispatchOrderBe dispatchOrderBe = new DispatchOrderBe();
            BeanUtils.copyProperties(baseDispatchOrderBe, dispatchOrderBe);
            dispatchOrderBe.setRoutingDetailId(compare.getUpgradeRouteDetailId());
            dispatchOrderBe.setProcessNo(compare.getUpGradedProcessNo());
            dispatchOrderBe.setProcessName(compare.getUpGradedProcessName());
            dispatchOrderBe.setProcessContent(compare.getUpGradedProcessContent());
            dispatchOrderBe.setMomGz(compare.getUpGradedMomGz());
            dispatchOrderBe.setMomGzth(compare.getUpGradedMomGzth());
            dispatchOrderBe.setMomSb(compare.getUpGradedMomSb());
            dispatchOrderBe.setMomZcwjandhc(compare.getUpGradedMomZcwjandhc());
            dispatchOrderBe.setQcPointType(compare.getUpGradedQcPointType());
            dispatchOrderBe.setProcessSerialNumber(compare.getUpGradedProcessSerialNumber());
            dispatchOrderBe.setSingleManHour(compare.getUpGradedSingleManHour());
            dispatchOrderBe.setQuasiManHour(compare.getUpGradedQuasiManHour());
            dispatchOrderBe.setBaseTotalManHour(compare.getUpGradedBaseTotalManHour());

            dispatchOrderBes.add(dispatchOrderBe);
        });
    }

    private void checkBatchOrderId(String batchComponentOrderId) {
        if (StringUtils.isBlank(batchComponentOrderId)) {
            throw new RuntimeException("batchComponentOrderId参数异常[" + batchComponentOrderId + "].");
        }
    }

    public void doDelComponentAndDispatchOrder(Set<String> delComponentOrderIds, Set<String> delBatchComponentOrderIds) {
        if (!delComponentOrderIds.isEmpty() && !delBatchComponentOrderIds.isEmpty()) {
            String delDisDetailSql = "update DGMOMPTDISPATCHORDERDETAIL set HASDELETED = '1' where DISPATCHORDERID IN (SELECT ID from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID IN (%s))";
            String delDisSql = "update DGMOMPTDISPATCHORDER set HASDELETED = '1' where BATCHCOMPONENTORDERID IN (%s)";
            String delBatchOrderSql = "update DGMOMPTCOMPONENTBATCHORDER set HASDELETED = '1' where id IN (%s)";
            String delOrderSql = "update DGMOMPTCOMPONENTORDER set HASDELETED = '1' where id in (%s)";
            String delComponentOrderIdsCondition = delComponentOrderIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
            String delBatchComponentOrderIdsCondition = delBatchComponentOrderIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
            sqlExecute(String.format(delDisDetailSql, delBatchComponentOrderIdsCondition));
            sqlExecute(String.format(delDisSql, delBatchComponentOrderIdsCondition));
            sqlExecute(String.format(delBatchOrderSql, delBatchComponentOrderIdsCondition));
            sqlExecute(String.format(delOrderSql, delComponentOrderIdsCondition));
        }
    }

    public void manyByOneBatchComponentOrderId(Set<String> delComponentOrderIds, Set<String> delBatchComponentOrderIds, String batchComponentOrderId) {
        String delBatchComponentOrderSql = "select id,componentOrderId,batchOrCombined,partOrderPlanId,componentOrderIds from DGMOMPTCOMPONENTBATCHORDER where id = '" + batchComponentOrderId + "' and HASDELETED = '0'";
        List<BatchComponentOrderBe> batchComponentOrderBes = sqlQuery(delBatchComponentOrderSql, new BaseConvertToList<BatchComponentOrderBe>() {
        });
        BatchComponentOrderBe batchComponentOrderBe = batchComponentOrderBes.get(0);
        String componentOrderId = batchComponentOrderBe.getComponentOrderId();
        String componentOrderIds = batchComponentOrderBe.getComponentOrderIds();
        String batchOrCombined = batchComponentOrderBe.getBatchOrCombined();
        //1分批 2合批
        if ("1".equals(batchOrCombined)) {
            String delBatchComponentOrderSqlByComponentOrderId = "select id,componentOrderId,batchOrCombined,partOrderPlanId,componentOrderIds from DGMOMPTCOMPONENTBATCHORDER where componentOrderId = '%s' and HASDELETED = '0'";
            delComponentOrderIds.add(componentOrderId);
            List<BatchComponentOrderBe> bcos = sqlQuery(String.format(delBatchComponentOrderSqlByComponentOrderId, componentOrderId), new BaseConvertToList<BatchComponentOrderBe>() {
            });
            delBatchComponentOrderIds.addAll(bcos.stream().map(BatchComponentOrderBe::getId).collect(Collectors.toSet()));
        } else {
            delComponentOrderIds.addAll(Stream.of(componentOrderIds.split(",")).collect(Collectors.toSet()));
            delBatchComponentOrderIds.add(batchComponentOrderId);
        }
    }

    public void handleProcessUpgraded(Map<String, List<ProcessCompare>> delBatchOrderId2Proccess, Map<String, List<ProcessCompare>> updateBatchOrderId2Proccess, Map<String, List<ProcessCompare>> addMaterialId2Proccess, String batchComponentOrderId, List<ProcessCompare> processCompareList) {
        Set<String> componentOrderIds = new HashSet<>();
        Set<String> batchComponentOrderIds = new HashSet<>();
        manyByOneBatchComponentOrderId(componentOrderIds, batchComponentOrderIds, batchComponentOrderId);
        for (ProcessCompare processCompare : processCompareList) {
            if (Objects.isNull(processCompare.getStatus())) {
                throw new RuntimeException("processCompare的status参数为空.");
            }
            Integer processCompareStatus = processCompare.getStatus();
            int processCompareStatusInt = processCompareStatus.intValue();
            // 状态(0:相同,1:不同,2:新增,3:删除)
            if (processCompareStatusInt == 1) {
                List<ProcessCompare> processCompares = mergeProcessByMap(processCompare, updateBatchOrderId2Proccess, batchComponentOrderId);
                batchComponentOrderIds.forEach(k -> {
                    if (!k.equals(batchComponentOrderId)) {
                        updateBatchOrderId2Proccess.put(k, processCompares);
                    }
                });
            } else if (processCompareStatusInt == 2) {
                List<ProcessCompare> processCompares = mergeProcessByMap(processCompare, addMaterialId2Proccess, batchComponentOrderId);
                batchComponentOrderIds.forEach(k -> {
                    if (!k.equals(batchComponentOrderId)) {
                        addMaterialId2Proccess.put(k, processCompares);
                    }
                });
            } else if (processCompareStatusInt == 3) {
                List<ProcessCompare> processCompares = mergeProcessByMap(processCompare, delBatchOrderId2Proccess, batchComponentOrderId);
                batchComponentOrderIds.forEach(k -> {
                    if (!k.equals(batchComponentOrderId)) {
                        delBatchOrderId2Proccess.put(k, processCompares);
                    }
                });
            }
        }
    }

    private List<ProcessCompare> mergeProcessByMap(ProcessCompare newProcessCompare, Map<String, List<ProcessCompare>> map, String batchComponentOrderId) {
        List<ProcessCompare> processCompares =
                map.computeIfAbsent(batchComponentOrderId, k -> new ArrayList<>());
        processCompares.add(newProcessCompare);
        return processCompares;
    }

    @Override
    public List<ProcessCompare> queryProcessUpGraded(UpgradedProcessQo upgradedProcessQo) {
        return beginBefSession(new CallBackReturn<List<ProcessCompare>>() {
            @Override
            public List<ProcessCompare> execute() {
                String craftFileNumbers = upgradedProcessQo.getCraftFileNumbers();
                Integer status = upgradedProcessQo.getStatus();
                String newCraftFileNumbers = upgradedProcessQo.getNewCraftFileNumbers();
                String curVersion = upgradedProcessQo.getCurVersion();
                String upGradedVersion = upgradedProcessQo.getUpGradedVersion();
                List<ProcessCompare> processCompare = getProcessCompare("", status, craftFileNumbers, newCraftFileNumbers);
                processCompare.stream().forEach(x -> {
                    x.setCurVersion(curVersion);
                    x.setUpGradedVersion(upGradedVersion);
                });
                processCompare.stream().sorted(Comparator.comparing(ProcessCompare::getStatus).reversed().thenComparing(ProcessCompare::getProcessSerialNumber));
                return processCompare;
            }
        });
    }

    private List<OutSourcingData> buildOutSourcingData(List<OutSourcingDataDto> sourcingDataDtoList) {
        if (CollectionUtils.isEmpty(sourcingDataDtoList)) {
            throw new RuntimeException("参数异常,外协外委数据为空.");
        }
        List<OutSourcingData> outSourcingDatas = new ArrayList<>();
        for (OutSourcingDataDto outSourcingDataDto : sourcingDataDtoList) {
            OutSourcingData outSourcingData = new OutSourcingData();
            outSourcingData.setJobNumber(outSourcingDataDto.getJobNumber());
            outSourcingData.setRouteLine(outSourcingDataDto.getRouteLine());
            outSourcingData.setPartsDrawingNumber(outSourcingDataDto.getPartsDrawingNumber());
            outSourcingData.setComponentDrawing(outSourcingDataDto.getComponentDrawing());
            outSourcingData.setComponentName(outSourcingDataDto.getComponentName());
            outSourcingData.setOutSourcingFactory(outSourcingDataDto.getOutSourcingFactory());
            outSourcingData.setRemark(outSourcingDataDto.getRemark());
            outSourcingData.setCompletedDate(outSourcingDataDto.getCompletedDate());
            outSourcingData.setProcessContext(outSourcingDataDto.getProcessContext());
            outSourcingData.setQty(outSourcingDataDto.getQty());
            outSourcingData.setUnit(outSourcingDataDto.getUnit());
            outSourcingData.setWeight(outSourcingDataDto.getWeight() == null ? BigDecimal.ZERO : outSourcingDataDto.getWeight().setScale(2, RoundingMode.UP));
            outSourcingData.setWorkingHours(outSourcingDataDto.getWorkingHours());
            outSourcingData.setBatchOrderId(outSourcingDataDto.getBatchOrderId());
            outSourcingData.setWorkshop(outSourcingDataDto.getWorkshop());
            outSourcingData.setBidNumber(outSourcingDataDto.getBidNumber());
            outSourcingData.setMrl(outSourcingDataDto.getMrl());
            outSourcingData.setSpec(outSourcingDataDto.getSpec());
            outSourcingData.setBidNumber(outSourcingDataDto.getBidNumber());
            outSourcingData.setUnitWeight(outSourcingDataDto.getUnitWeight() == null ? BigDecimal.ZERO : outSourcingDataDto.getUnitWeight().setScale(2, RoundingMode.UP));
            outSourcingDatas.add(outSourcingData);
        }
        return outSourcingDatas;
    }

    public void checkOutsourcingPlanParam(OutSourcingDto outSourcingDto) {
        List<OutSourcingDataDto> sourcingDataDtoList = outSourcingDto.getSourcingDataDtoList();
        String planType = outSourcingDto.getPlanType();

        if (sourcingDataDtoList.stream().anyMatch(dot -> "是".equals(dot.getSuddenChange()))) {
            if (!sourcingDataDtoList.stream().allMatch(dot -> "是".equals(dot.getSuddenChange()))) {
                throw new RuntimeException("当前提交的数据中有零改,需全为零改,不能有非零改数据.");
            }
            outSourcingDto.setSuddenChange("1");
        }
        Boolean suddenChange = "0".equals(outSourcingDto.getSuddenChange()) ? false : true;
        if (CollectionUtils.isEmpty(sourcingDataDtoList)) {
            throw new RuntimeException("参数异常,外协外委数据为空.");
        }
        if (sourcingDataDtoList.stream().anyMatch(x -> StringUtils.isAnyBlank(x.getProcessContext(), x.getJobNumber(), x.getPartsDrawingNumber(), x.getComponentDrawing(), x.getComponentName(), x.getBatchNo(), x.getOutSourcingFactory(), x.getWorkshop()) || x.getQty() == null || x.getQty().intValue() <= 0)) {
            throw new RuntimeException("参数异常,外协外委数据异常[工号、部件图号、部件名称、零件图号、零件名称、批次号、协作厂商、出产单位、数量都不能为空].");
        }
        Map<String, List<OutSourcingDataDto>> group = sourcingDataDtoList.stream().collect(Collectors.groupingBy(x -> x.getJobNumber() + "|" + x.getPartsDrawingNumber() + "|" + x.getComponentDrawing() + "|" + x.getComponentName() + "|" + x.getBatchNo() + "|" + (Objects.isNull(x.getWeight()) ? 0 : x.getWeight())));
        group.forEach((k, v) -> {
            String[] keys = k.split("\\|");
            String jobNumber = keys[0];
            String partsDrawingNumber = keys[1];
            String componentDrawing = keys[2];
            String componentName = keys[3];
            String batchNo = keys[4];
            String weight = keys[5];
            OutSourcingDataDto outSourcingDataDto = v.get(0);
            int maxQty = v.stream().filter(x -> Objects.nonNull(x.getQty())).mapToInt(x -> x.getQty().intValue()).max().getAsInt();
            Map<String, BigDecimal> reqProcessName2Qty = sumByProcessContext(v);
            String workshop = outSourcingDataDto.getWorkshop();
            String outSourcingFactory = outSourcingDataDto.getOutSourcingFactory();
            if (!checkExistByEntityFilter(getEntityFilter(Arrays.asList("MomFactoryShortName", "MomDataState"), Arrays.asList(workshop, "0")), NameSpaceEnum.GCJMSYMGCGL)) {
                throw new RuntimeException("出产单位[" + workshop + "],在工厂管理表查无数据.");
            }
            String osf = outSourcingFactory.replaceAll("，", COMMA);
            String[] osfs = osf.split(COMMA);
            for (String s : osfs) {
               /* if (!checkExistByEntityFilter(getEntityFilter(Arrays.asList("MomManufacturer", "MomDataState"), Arrays.asList(s, "0")), NameSpaceEnum.DGMOMGLSYMCSGL)) {
                    throw new RuntimeException("协作单位[" + s + "],在厂商管理表查无数据.");
                }*/
                checkXzdw(s);
            }

            List<PlanOrder> planOrders = sqlQuery(String.format(planOrderSql, jobNumber, partsDrawingNumber), new BaseConvertToList<PlanOrder>() {
            });

            if (CollectionUtils.isEmpty(planOrders)) {
                if (!suddenChange) {
                    throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "];查无部件订单数据.");
                } else {
                    PlanOrder po = createPlanOrder(jobNumber, partsDrawingNumber, workshop, "零改");
                    planOrders.add(po);
                }
            }
            if (planOrders.size() > 1) {
                throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "];查出多条部件订单数据.");
            }

            PlanOrder planOrder = planOrders.get(0);
            String orderStatus = suddenChange ? "2" : planOrder.getOrderStatus();
            //未下发
            if (!"1".equals(orderStatus)) {
                BatchOrder batchOrder = null;
                List<String> reqBatchOrderIds = v.stream().filter(x -> StringUtils.isNotBlank(x.getBatchOrderId())).flatMap(x -> Arrays.stream(x.getBatchOrderId().split(","))).map(String::trim).distinct().collect(Collectors.toList());
                int batchOrderQty = v.stream().mapToInt(x -> x.getQty().intValue()).sum();
                String batchOrderId = reqBatchOrderIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
                if (reqBatchOrderIds.isEmpty()) {
                    List<BatchOrder> batchOrders = sqlQuery(String.format(batchOrderSql, jobNumber,
                            partsDrawingNumber, componentDrawing,
                            componentName, batchNo), new BaseConvertToList<BatchOrder>() {
                    });
                    if (CollectionUtils.isEmpty(batchOrders)) {
                        if (suddenChange) {
                            batchOrders = saveComponentOrderForSuddenChange(v, planType);
                        } else {
                            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawing + "],零件名称[" + componentName + "];查无分批订单数据,并且为非零改数据.");
                        }
                    }
                    if (!suddenChange) {
                        batchOrders = batchOrders.stream().filter(x -> {
                            boolean b = isNumeric(x.getSumWeight());
                            BigDecimal a = new BigDecimal(x.getSumWeight()).setScale(5, RoundingMode.DOWN);
                            BigDecimal r = new BigDecimal(weight).setScale(5, RoundingMode.DOWN);
                            return b && a.compareTo(r) == 0;
                        }).collect(Collectors.toList());
                    }
                    if (CollectionUtils.isEmpty(batchOrders)) {
                        throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawing + "],零件名称[" + componentName + "],重量[" + weight + "];查无分批订单数据.");
                    }
                    if (batchOrders.size() > 1) {
                        throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawing + "],零件名称[" + componentName + "],重量[" + weight + "];查出多条分批订单数据.");
                    }
                    batchOrder = batchOrders.get(0);
                    batchOrderQty = batchOrder.getQty().intValue();
                    batchOrderId = "'" + batchOrder.getId() + "'";
                    reqBatchOrderIds.add(batchOrder.getId());
                }

                countOdQty = "select  distinct do.PROCESSNAME processName, do.PROCESSNO processNo,d.id,d.qty from    DGMOMPTOUTSOURCINGPLAN sp ,DGMOMPTOUTSOURCINGDATA d ,DGMOMPTDISPATCHORDER do, DGMOMPTCOMPONENTBATCHORDER cbo where sp.id = d.PARENTID and sp.EXECSTATUS != '4' and do.BATCHCOMPONENTORDERID = cbo.id and do.BATCHCOMPONENTORDERID = d.BATCHORDERID and instr(d.PROCESSCONTEXT, do.PROCESSNAME) > 0 and do.dispatchtype in ('2', '3', '7', '8', '9', '10') and do.HASDELETED = '0' and do.PROCESSNAME is not null and d.id is not null  and do.BATCHCOMPONENTORDERID in (%s)";
                List<OutsourcingDataQty> outsourcingDataQtyList = sqlQuery(String.format(countOdQty, batchOrderId), new BaseConvertToList<OutsourcingDataQty>() {
                });
                outsourcingDataQtyList = outsourcingDataQtyList.isEmpty() ? sqlQuery(String.format(dataSqlByBatchOrderId2, batchOrderId), new BaseConvertToList<OutsourcingDataQty>() {
                }) : outsourcingDataQtyList;
                checkOverPlanQty(jobNumber, partsDrawingNumber, componentDrawing, componentName, reqProcessName2Qty, batchOrderQty, outsourcingDataQtyList);

                sourcingDataDtoList.stream().filter(x -> x.getJobNumber().equals(jobNumber)
                        && x.getPartsDrawingNumber().equals(partsDrawingNumber)
                        && x.getComponentName().equals(componentName)
                        && x.getComponentDrawing().equals(componentDrawing)
                        && String.valueOf(x.getWeight() == null ? "0" : x.getWeight()).equals(weight)
                        && StringUtils.isBlank(x.getBatchOrderId())
                ).forEach(x -> x.setBatchOrderId(reqBatchOrderIds.stream().collect(Collectors.joining(","))));
            } else {
                String materialParseStatus = planOrder.getMaterialParseStatus();
                if (!"0".equals(materialParseStatus)) {
                    ArrayList<SortCondition> sortConditions = new ArrayList<>();
                    SortCondition sc = new SortCondition();
                    sc.setSortField("SSBJBB");
                    sc.setSortType(SortType.Desc);
                    sortConditions.add(sc);
                    IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgFgmComponent, getEntityFilterWithSortConditions(Arrays.asList("DRAWING", "SEQNO", "ISDELETE"), Arrays.asList(partsDrawingNumber, "0", "0"), sortConditions));
                    String ssbjguid = (String) oneByEntityFilter.getValue("SsbjGuid");
                    if (StringUtils.isNotBlank(ssbjguid)) {
                        List<ComponentOrder> componentOrders = bqlQuery(queryComponentOrderBql
                                , Arrays.asList(NameSpaceEnum.DgFgmComponent, NameSpaceEnum.DgFgmProcessRoute, NameSpaceEnum.DgFgmBom)
                                , new BaseConvertToList<ComponentOrder>() {
                                }
                                , Arrays.asList("ssbjguid")
                                , Arrays.asList(ssbjguid)
                        );
                        if (!CollectionUtils.isEmpty(componentOrders)) {
                            List<ComponentOrder> orderList = componentOrders.stream().filter(x -> x.getComponentDrawingNumber().equals(componentDrawing)
                                    && x.getComponentDrawingName().equals(componentName)
                                    && x.getSumWeight().equals(weight)
                            ).collect(Collectors.toList());
                            if (CollectionUtils.isEmpty(orderList)) {
                                throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawing + "],零件名称[" + componentName + "],重量[" + weight + "];查无零件清单数据.");
                            }
                            ComponentOrder componentOrder = orderList.get(0);
                            String coQty = componentOrder.getQty();
                            if (Integer.parseInt(coQty) < maxQty) {
                                throw new RuntimeException("工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawing + "],零件名称[" + componentName + "]的数量[" + maxQty + "] 大于 零件清单数量[" + coQty + "].");
                            }
                        } else {
                            throw new RuntimeException("提交的数据有误(该部件订单未下发,且未查询出工艺零件)!");
                        }
                    } else {
                        throw new RuntimeException("提交的数据有误(该部件订单未下发,且未查询出零件清单)!");
                    }
                } else {
                    throw new RuntimeException("提交的数据有误(该部件订单未下发,且工艺路线也还未解析)!");
                }
            }
        });

    }

    public List<BatchOrder> saveComponentOrderForSuddenChange(List<OutSourcingDataDto> outSourcingDataDtos, String planType) {
        /**
         * 1:外协 2:外委 3:平衡
         *
         */
        OutSourcingDataDto osdd = outSourcingDataDtos.get(0);
        String jobNumber = osdd.getJobNumber();
        String partsDrawingNumber = osdd.getPartsDrawingNumber();
        PlanOrder planOrder = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momJobNumber", "momPartsDrawingNumber", "hasDeleted"), Arrays.asList(jobNumber, partsDrawingNumber, "0")), new BaseConverter<PlanOrder>() {
        });
        if (Objects.isNull(planOrder)) {
            throw new RuntimeException("通过工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],查无部件订单.");
        }
        List<BatchOrder> batchOrders = new ArrayList<>();
        for (OutSourcingDataDto outSourcingDataDto : outSourcingDataDtos) {
            BigDecimal qty = outSourcingDataDto.getQty();
            String componentDrawing = outSourcingDataDto.getComponentDrawing();
            String componentName = outSourcingDataDto.getComponentName();
            BigDecimal weight = outSourcingDataDto.getWeight();

            ComponentOrderBe componentOrderBe = new ComponentOrderBe();
            componentOrderBe.setMomWorkshopLd(planOrder.getMomWorkshopld());
            componentOrderBe.setPartOrderPlanId(planOrder.getId());
            componentOrderBe.setProjectName(planOrder.getMomProjectName());
            componentOrderBe.setJobNumber(planOrder.getMomJobNumber());
            componentOrderBe.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
            componentOrderBe.setPartsDrawingName(planOrder.getMomPartsDrawingName());

            componentOrderBe.setComponentDrawingNumber(componentDrawing);
            componentOrderBe.setComponentDrawingName(componentName);
            componentOrderBe.setQty(qty.intValue());
            componentOrderBe.setOrderType(planType);
            componentOrderBe.setMomBy2("零改");
            save(componentOrderBe, NameSpaceEnum.componentOrder);

            BatchComponentOrderUpgradedBe batchComponentOrderBe = getBatchComponentOrderBe(componentOrderBe, "1");
            batchComponentOrderBe.setBatchNo("1#");
            batchComponentOrderBe.setQty(componentOrderBe.getQty());
            batchComponentOrderBe.setMaterial(outSourcingDataDto.getMrl());
            batchComponentOrderBe.setSpecification(outSourcingDataDto.getSpec());
            batchComponentOrderBe.setMomBy1(weight == null ? "" : weight.toString());
            save(batchComponentOrderBe, NameSpaceEnum.componentBatchOrder);

            BatchOrder batchOrder = new BatchOrder();
            batchOrder.setQty(qty);
            batchOrder.setId(batchComponentOrderBe.getId());
            batchOrder.setComponentDrawingName(componentName);
            batchOrder.setComponentDrawingNumber(componentDrawing);
            batchOrder.setSumWeight(weight == null ? "0" : weight.toString());
            batchOrders.add(batchOrder);
        }
        return batchOrders;
    }

    // 判断是否是合法数字（整数或小数）
    public static boolean isNumeric(String str) {
        if (str == null || str.trim().isEmpty()) return false;
        try {
            new BigDecimal(str.trim());
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void checkOverPlanQty(String jobNumber, String partsDrawingNumber, String componentDrawing, String componentName, Map<String, BigDecimal> reqProcessName2Qty, int batchOrderQty, List<OutsourcingDataQty> outsourcingDataQtyList) {
        Map<String, Integer> processName2PlanedQty = sumByProcessName(outsourcingDataQtyList);
        for (String reqProcessName : reqProcessName2Qty.keySet()) {
            BigDecimal reqQtyByProcessName = reqProcessName2Qty.get(reqProcessName);
            Integer planedQty = processName2PlanedQty.get(reqProcessName);
            planedQty = planedQty == null ? 0 : planedQty;
            if (Objects.nonNull(reqQtyByProcessName) && reqQtyByProcessName.intValue() + planedQty > batchOrderQty) {
                throw new RuntimeException("工号[" + jobNumber + "],部件图号[" + partsDrawingNumber + "],零件图号[" + componentDrawing + "],零件名称[" + componentName + "],工序名称[" + reqProcessName + "]的当前提交数量[" + reqQtyByProcessName.intValue() + "]  + 该工序的已计划数量[" + planedQty.intValue() + "] 大于了分批订单计划数量[" + batchOrderQty + "].");
            }
        }
    }

    public IEntityData checkXzdw(String s) {
        EntityFilter entityFilter = getEntityFilter(Arrays.asList("momFactoryName", "MomDataState"), Arrays.asList(s, "0"));
        if (!checkExistByEntityFilter(entityFilter, NameSpaceEnum.GCJMSYMGCGL)) {
            throw new RuntimeException("协作单位[" + s + "],在工厂管理表查无数据.");
        }

        List<IEntityData> entityData = getLcp(NameSpaceEnum.GCJMSYMGCGL.getNameSpace()).query(entityFilter);
        IEntityData ed = entityData.get(0);
        return ed;
    }

    public static Map<String, BigDecimal> sumByProcessContext(List<OutSourcingDataDto> list) {
        Map<String, BigDecimal> res = new LinkedHashMap<>();
        for (OutSourcingDataDto dto : list) {
            if (dto == null) continue;
            BigDecimal qty = dto.getQty() == null ? BigDecimal.ZERO : dto.getQty();
            String pcs = dto.getProcessContext() == null ? "" : dto.getProcessContext();
            for (String pc : pcs.split("\\s*,\\s*")) {
                if (pc.isEmpty()) continue;
                res.merge(pc, qty, BigDecimal::add);
            }
        }
        return res;
    }

    public static Map<String, Integer> sumByProcessName(List<OutsourcingDataQty> list) {
        Map<String, Integer> res = new LinkedHashMap<>();
        for (OutsourcingDataQty dto : list) {
            if (dto == null) continue;
            Integer qty = dto.getQty() == null ? 0 : dto.getQty();
            String pcs = dto.getProcessName() == null ? "" : dto.getProcessName();
            for (String pc : pcs.split("\\s*,\\s*")) {
                if (pc.isEmpty()) continue;
                res.merge(pc, qty, Integer::sum);
            }
        }
        return res;
    }

    @NotNull
    private OutSourcingPlan buildOutSourcingPlan(Boolean customizeBalanceNo, String suddenChange, String planType, List<OutSourcingDataDto> sourcingDataDtoList, String recipient, String recipientNames, String remark) {
        OutSourcingPlan outSourcingPlan = new OutSourcingPlan();
        outSourcingPlan.setPlanType(planType);
        outSourcingPlan.setCreateOnTime(new Date());
        outSourcingPlan.setSuddenChange(suddenChange);
        outSourcingPlan.setRecipientNames(recipientNames);
        String shortFactoryName = sourcingDataDtoList.stream().filter(x -> StringUtils.isNotBlank(x.getWorkshop())).map(x -> x.getWorkshop().replaceAll(" ", "")).findFirst().get();
        outSourcingPlan.setBalanceOrderNo(getBalanceOrderNo(customizeBalanceNo, shortFactoryName));
        String drawingMsg = sourcingDataDtoList.stream().map(x -> x.getJobNumber() + "-" + x.getPartsDrawingNumber()).collect(Collectors.toSet()).stream().collect(Collectors.joining(COMMA));
        outSourcingPlan.setWorkshopld(getShopWorkIdBySfn(shortFactoryName));
        outSourcingPlan.setRecipient(recipient);
        outSourcingPlan.setDrawingMsg(drawingMsg);
        outSourcingPlan.setRemark(remark);
        outSourcingPlan.setOutSourcingFactory(sourcingDataDtoList.stream().map(x -> x.getOutSourcingFactory().replaceAll(" ", "").replaceAll("，", ",")).flatMap(y -> Stream.of(y.split(","))).distinct().collect(Collectors.joining(",")));
        outSourcingPlan.setOutSourcingDataList(buildOutSourcingData(sourcingDataDtoList));
        return outSourcingPlan;
    }

    public String getShopWorkIdBySfn(String shortFactoryName) {
        IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.GCJMSYMGCGL, getEntityFilter(Arrays.asList("MomFactoryShortName", "momDataState"), Arrays.asList(shortFactoryName, "0")));
        String s = Optional.ofNullable(oneByEntityFilter).map(x -> x.getID()).orElse("");
        if (StringUtils.isBlank(s)) {
            throw new RuntimeException("通过[" + shortFactoryName + "],查询工厂失败.");
        }
        return s;
    }

    private String getPhdNum() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMM");
        String phdNum = now.format(formatter);
        return phdNum;
    }


    @Override
    public void approvalPassed(List<String> outsourcingIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                /**
                 * 1、分批 分批订单
                 * 2、派工单  新增 或 更新派工单
                 *  分批：10  派工单：10   外协数量：5
                 *
                 *   外协厂商 2个(厂商1 厂商2)、 外协数量：5  (已有工艺下发的派工单)
                 *   派工单1 工序1 数量 10
                 *   派工单2 工序2 数量 10
                 *   派工单3 工序3 数量 10
                 *
                 *   分厂商:
                 *   厂商1 -> 派工单1 派工单2
                 *   厂商2 -> 派工单3
                 *   注:保留原有派工单,新增派工单1、2、3
                 *
                 *  外协数量：5 (还没有工艺下发的派工单)
                 *  直接创建派工单
                 *  分厂商:
                 *  厂商1 -> 新增派工单1
                 *  厂商2 -> 新增派工单2
                 *
                 *
                 *  平衡审批通过
                 *
                 *
                 *
                 */
                if (CollectionUtils.isEmpty(outsourcingIds)) {
                    return;
                }
                for (String outsourcingId : outsourcingIds) {
                    OutSourcingPlan outSourcingPlan = getById(outsourcingId, NameSpaceEnum.OutsourcingPlan, new BaseConverter<OutSourcingPlan>() {
                    });
                    if (Objects.isNull(outSourcingPlan)) {
                        throw new RuntimeException("approvalPassed,通过id:{" + outsourcingId + "},查询不到外协计划数据.");
                    }
                    String planType = outSourcingPlan.getPlanType();
                    List<OutSourcingData> outSourcingDataList = outSourcingPlan.getOutSourcingDataList();
                    if (CollectionUtils.isEmpty(outSourcingDataList)) {
                        throw new RuntimeException("approvalPassed,通过id:{" + outsourcingId + "},查询不到外协外委数据.");
                    }
                    for (OutSourcingData outSourcingData : outSourcingDataList) {
                        List<DispatchOrder> dispatchOrdersToDb = new ArrayList<>();
                        String batchOrderIds = outSourcingData.getBatchOrderId();
                        if (StringUtils.isBlank(batchOrderIds)) {
                            logger.error("审批通过,但还没有分批订单,计划id:{}", outsourcingId);
                            continue;
                        }
                        String outSourcingFactory = outSourcingData.getOutSourcingFactory();
                        String processContext = outSourcingData.getProcessContext();
                        if (StringUtils.isBlank(outSourcingFactory)) {
                            throw new RuntimeException("请先配置协作单位,计划id:{" + outsourcingId + "}");
                        }
                        if (StringUtils.isBlank(processContext)) {
                            throw new RuntimeException("请先配置工序内容,计划id:{" + outsourcingId + "}");
                        }

                        String[] osfs = outSourcingFactory.split(COMMA);
                        int outsourcingQty = outSourcingData.getQty().intValue();

                        List<DispatchOrder> dispatchOrders = getAndBuildDispatchOrders(outsourcingId, planType, outSourcingData);

                        int len = osfs.length;
                        DispatchOrder remove = null;
                        for (int i = 0; i < len; i++) {
                            IEntityData csgl = checkXzdw(osfs[i]);
                            OutSourcingDetail outSourcingDetail = buildOutSourcingDetail(outSourcingPlan, outSourcingData, csgl.getID());
                            outSourcingDetail.setSeqNum(i + 1);
                            String outsourcingDetailId = save(outSourcingDetail, NameSpaceEnum.OutsourcingDetail);
                            int size = dispatchOrders.size();
                            if (i == len - 1) {
                                if (size >= 1) {
                                    for (DispatchOrder dispatchOrder : dispatchOrders) {
                                        dispatchOrdersToDb.add(getDispatchOrder(planType, outsourcingQty, outsourcingDetailId, dispatchOrder));
                                    }
                                } else {
                                    dispatchOrdersToDb.add(getDispatchOrder(planType, outsourcingQty, outsourcingDetailId, remove));
                                }
                            } else {
                                if (size >= 1) {
                                    remove = dispatchOrders.remove(0);
                                    dispatchOrdersToDb.add(getDispatchOrder(planType, outsourcingQty, outsourcingDetailId, remove));
                                } else {
                                    dispatchOrdersToDb.add(getDispatchOrder(planType, outsourcingQty, outsourcingDetailId, remove));
                                }
                            }
                        }
                        String[] boIds = batchOrderIds.split(",");
                        List<DispatchOrder> batchDos = new ArrayList<>();
                        for (int i = 1; i < boIds.length; i++) {
                            for (DispatchOrder dispatchOrder : dispatchOrdersToDb) {
                                DispatchOrder newDo = new DispatchOrder();
                                BeanUtils.copyProperties(dispatchOrder, newDo);
                                newDo.setBatchComponentOrderId(boIds[i]);
                                batchDos.add(newDo);
                            }
                        }
                        batchSave(batchDos, NameSpaceEnum.dispatchOrder);
                        batchSave(dispatchOrdersToDb, NameSpaceEnum.dispatchOrder);
                    }
                }
            }
        });
    }

    @Override
    public JSONObject queryOutSourcingPlanList(ExternalApprovalQuery externalApprovalQuery) {
        return beginBefSession(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("code", 200);
                jsonObject.put("msg", "success");
                Pagination pagination = externalApprovalQuery.getPagination();
                Boolean approvalByMe = externalApprovalQuery.getApprovalByMe();
                int pageIndex = pagination.getPageIndex();
                int pageSize = pagination.getPageSize() == 0 ? 10 : pagination.getPageSize();

                int offset = (pageIndex - 1) * pageSize;

                ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                HttpServletRequest request = requestAttributes.getRequest();
                String userCode = request.getHeader("userCode");
                if (StringUtils.isBlank(userCode)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "用户userCode为空.");
                    return jsonObject;
                }

                IEntityData codeEd = getOneByEntityFilter(NameSpaceEnum.GspUser, getEntityFilter(Arrays.asList("Code"), Arrays.asList(userCode)));
                String userId = Optional.ofNullable(codeEd).map(x -> x.getID()).orElse("");
                if (StringUtils.isBlank(userId)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "通过用户:[" + userCode + "],在mom系统查询不到用户.");
                    return jsonObject;
                }


                String sql = "";
                String fields = " osp.ID id, osp.REMARK remark, osp.PROCESSINSTANCE processInstanceId, osp.BILLSTATUS billStatus, osp.DRAWINGMSG drawingMsg, osp.BALANCEORDERNO balanceOrderNo, osp.PLANTYPE planType, osp.EXECSTATUS execStatus, osp.RECIPIENT recipient, osp.MOMCREATEEDIT_CREATEDON createOn, osp.MOMCREATEEDIT_CREATEDBY createBy ";
                String countFields = " count(*) total ";
                if (approvalByMe) {
                    sql = "select %s from DGMOMPTOUTSOURCINGPLAN osp,GSPWFRUACTINST s,GSPWFRUWORKITEM t where osp.PROCESSINSTANCE = s.processInstanceId and s.id = t.activityInstanceId and t.isDeleted = '0' and t.state = '2' and t.PARTICIPANT = '" + userId + "' and t.name = '审批(智云东方)'";
                    sql += fillCondition(externalApprovalQuery);
                } else {
                    sql = "select %s from DGMOMPTOUTSOURCINGPLAN osp where 1=1";
                    sql += fillCondition(externalApprovalQuery);
                }

                Object oTotal = sqlQuery(String.format(sql, countFields));
                if (Objects.nonNull(oTotal)) {
                    pagination.setTotalCount(((BigDecimal) oTotal).intValue());
                }
                sql = String.format(sql, fields);
                sql += " offset " + offset + " rows fetch next " + pageSize + " rows only ";
                List<ExternalOutSourcingPlan> externalOutSourcingPlans = sqlQuery(sql, new BaseConvertToList<ExternalOutSourcingPlan>() {
                });
                jsonObject.put("pagination", pagination);
                jsonObject.put("data", externalOutSourcingPlans);
                return jsonObject;
            }
        });
    }

    @Override
    public List<TodoTaskList> queryOutSourcingPlanList() {
        return beginBefSession(new CallBackReturn<List<TodoTaskList>>() {
            @Override
            public List<TodoTaskList> execute() {
                ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                HttpServletRequest request = requestAttributes.getRequest();
                String userCode = request.getHeader("userCode");
                if (StringUtils.isBlank(userCode)) {
                    return new ArrayList<>();
                }
                String sql = "select w.id as Id,w.createdtime as fromDate,w.creator as fqryName,c.LASTMODIFIER || '的' || c.NAME_CHS || '-' || w.NAME_CHS  as title from GSPWFTASK w,GSPWFTASKCATEGORY c where w.CATEGORYID = c.id and w.owner in ( select id from GSPUSER where CODE = '" + userCode + "') and (w.state in (1, 2)) and (w.hiddenweb = '0' or w.hiddenweb is null) order by w.priority desc, w.starttime desc";
                List<TodoTaskList> todoTaskLists = sqlQuery(sql, new BaseConvertToList<TodoTaskList>() {
                });
                todoTaskLists.forEach(x -> {
                    x.setGzmsName("MOM系统");
                    x.setUrl("http://10.81.132.33:5200/platform/runtime/sys/web/index.html#/main");
                });
                return todoTaskLists;
            }
        });
    }

    private String fillCondition(ExternalApprovalQuery externalApprovalQuery) {
        String condition = "";
        String planType = externalApprovalQuery.getPlanType();
        String balanceOrderNo = externalApprovalQuery.getBalanceOrderNo();
        String billState = externalApprovalQuery.getBillState();
        // and osp.BILLSTATUS = '1'  and osp.planType = '' and osp.balanceOrderNo = '' order by osp.MOMCREATEEDIT_CREATEDON desc;
        if (StringUtils.isNotEmpty(planType)) {
            planType.replaceAll("%", "");
            condition += " and osp.planType = '" + planType + "' ";
        }

        if (StringUtils.isNotEmpty(balanceOrderNo)) {
            balanceOrderNo.replaceAll("%", "");
            condition += " and osp.balanceOrderNo = '" + balanceOrderNo + "' ";
        }

        if (StringUtils.isNotEmpty(billState)) {
            billState.replaceAll("%", "");
            condition += " and osp.BILLSTATUS = '" + billState + "' ";
        }
        condition += "  order by osp.MOMCREATEEDIT_CREATEDON desc ";
        return condition;
    }

    @Override
    public JSONObject queryOutSourcingDataList(String outSourcingPlanId) {
        return beginBefSession(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("code", 200);
                jsonObject.put("msg", "success");
                OutSourcingPlan outSourcingPlan = getById(outSourcingPlanId, NameSpaceEnum.OutsourcingPlan, new BaseConverter<OutSourcingPlan>() {
                });
                jsonObject.put("data", outSourcingPlan == null ? new ArrayList<>() : outSourcingPlan.getOutSourcingDataList());
                return jsonObject;
            }
        });
    }

    @Override
    public JSONObject preApproval(String processInstancesId) {
        return beginBefSession(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("code", 200);
                jsonObject.put("msg", "success");
                ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                HttpServletRequest request = requestAttributes.getRequest();
                String userCode = request.getHeader("userCode");
                if (StringUtils.isBlank(userCode)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "用户userCode为空.");
                    return jsonObject;
                }

                IEntityData codeEd = getOneByEntityFilter(NameSpaceEnum.GspUser, getEntityFilter(Arrays.asList("Code"), Arrays.asList(userCode)));
                String userId = Optional.ofNullable(codeEd).map(x -> x.getID()).orElse("");
                if (StringUtils.isBlank(userId)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "通过用户:[" + userCode + "],在mom系统查询不到用户.");
                    return jsonObject;
                }

                String sql = "select t.id id from GSPWFRUWORKITEM t where t.isDeleted = '0' and (t.processInstanceId = '" + processInstancesId + "' or t.rootProcInstId = '" + processInstancesId + "') and t.PARTICIPANT = '" + userId + "' and t.name = '审批(智云东方)' and t.state = 2 and ROWNUM = 1";
                Object o = sqlQuery(sql);
                if (Objects.nonNull(o)) {
                    jsonObject.put("data", o);
                }
                return jsonObject;
            }
        });
    }

    @Override
    public JSONObject approvalComplete(ExternalApprovalDto externalApprovalDto) {
        return beginBefSession(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {

                JSONObject jsonObject = new JSONObject();
                jsonObject.put("code", 200);
                jsonObject.put("msg", "success");

                if (StringUtils.isAnyBlank(externalApprovalDto.getComment(), externalApprovalDto.getConclusionValue(), externalApprovalDto.getWorkItemId())) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "参数为空.");
                    return jsonObject;
                }
                ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                HttpServletRequest request = requestAttributes.getRequest();
                String userCode = request.getHeader("userCode");
                IEntityData iEntityDataUser = getOneByEntityFilter(NameSpaceEnum.ExternalUserConfig, getEntityFilter(Arrays.asList("userCode"), Arrays.asList(userCode)));
                String apiKey = Optional.ofNullable(iEntityDataUser).map(x -> (String) x.getValue("apiKey")).orElse("");
                if (StringUtils.isBlank(apiKey)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "用户:[" + userCode + "],未配置apiKey,请联系mom管理员配置.");
                    return jsonObject;
                }

                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + apiKey);
                headers.put("X-ECC-Current-Tenant", "921184");
                String serverRealIp = getServerRealIp();
                serverRealIp = serverRealIp.equals("192.168.132.31") ? "10.81.132.33" : serverRealIp;
                try {
                    HttpClientResult httpClientResult = HttpClientUtils.doPost("http://" + serverRealIp + ":5200/api/runtime/wf/v1.0/workItems/complete"
                            , headers
                            , externalApprovalDto);
                    int code = httpClientResult.getCode();
                    if (200 != code) {
                        jsonObject.put("code", 500);
                        jsonObject.put("msg", StringUtils.isBlank(httpClientResult.getContent()) ? "任务办理失败." : JSON.parseObject(httpClientResult.getContent()).get("innerMessage"));
                    }
                } catch (Exception e) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", e.getMessage());
                }
                return jsonObject;
            }
        });
    }

    @Override
    public JSONObject processInstancesLogs(String processInstancesId) {
        return beginBefSession(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("code", 200);
                jsonObject.put("msg", "success");


                ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                HttpServletRequest request = requestAttributes.getRequest();
                String userCode = request.getHeader("userCode");
                IEntityData iEntityDataUser = getOneByEntityFilter(NameSpaceEnum.ExternalUserConfig, getEntityFilter(Arrays.asList("userCode"), Arrays.asList(userCode)));
                String apiKey = Optional.ofNullable(iEntityDataUser).map(x -> (String) x.getValue("apiKey")).orElse("");
                if (StringUtils.isBlank(apiKey)) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", "用户:[" + userCode + "],未配置apiKey,请联系mom管理员配置.");
                    return jsonObject;
                }


                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer " + apiKey);
                headers.put("X-ECC-Current-Tenant", "921184");
                String serverRealIp = getServerRealIp();
                serverRealIp = serverRealIp.equals("192.168.132.31") ? "10.81.132.33" : serverRealIp;
                try {
                    HttpClientResult httpClientResult = HttpClientUtils.doGet("http://" + serverRealIp + ":5200/api/runtime/wf/v1.0/processInstances/" + processInstancesId + "/logs"
                            , headers
                            , null);
                    int code = httpClientResult.getCode();
                    if (200 == code) {
                        String content = httpClientResult.getContent();
                        jsonObject.put("data", JSON.parseArray(content));
                    } else {
                        jsonObject.put("code", 500);
                        jsonObject.put("msg", httpClientResult.getContent());
                    }
                } catch (Exception e) {
                    jsonObject.put("code", 500);
                    jsonObject.put("msg", e.getMessage());
                }
                return jsonObject;
            }
        });
    }

    public String getServerRealIp() {
        HikariDataSource hikariDataSource = SpringBeanUtils.getBean(HikariDataSource.class);
        String jdbcUrl = hikariDataSource.getJdbcUrl();
        String realIp = jdbcUrl.substring(jdbcUrl.indexOf("//") + 2, jdbcUrl.lastIndexOf(":"));
        return realIp;
    }

    public List<DispatchOrder> getAndBuildDispatchOrders(String outsourcingId, String planType, OutSourcingData outSourcingData) {
        String batchOrderIds = outSourcingData.getBatchOrderId();
        String batchOrderId = batchOrderIds.split(",")[0];
        String processContext = outSourcingData.getProcessContext();
        String[] processContexts = processContext.split(COMMA);
        IEntityData batchOder = getById(batchOrderId, NameSpaceEnum.componentBatchOrder);
        List<DispatchOrder> dispatchOrders = new ArrayList<>();

        for (int i = 0; i < processContexts.length; i++) {
            List<DispatchOrder> dos = bqlQuery(dispatchOrderByBatchOrderId, Arrays.asList(NameSpaceEnum.dispatchOrder), new BaseConvertToList<DispatchOrder>() {
            }, Arrays.asList("batchOrderId", "processNames"), Arrays.asList(batchOrderId, Arrays.asList(processContexts[i])));
            if (dos.isEmpty()) {
                logger.error("分批订单id:{},外协外委计划数据id:{},工序名称:{},查询无派工单.", batchOrderId, outSourcingData.getId(), processContexts[i]);
                dispatchOrders.add(buildDispatchOrder(planType, processContexts[i], outSourcingData, batchOder, null));
            } else {
                logger.error("分批订单id:{},工序名称:{},查询出多个派工单.", batchOrderId, processContexts[i]);
                dispatchOrders.add(dos.get(0));
            }
        }
        return dispatchOrders;
    }

    @Override
    public BalanceVo approvalPassed(String partsOrderId) {
        return beginBefSession(new CallBackReturn<BalanceVo>() {
            @Override
            public BalanceVo execute() {
                BalanceVo balanceVo = new BalanceVo();
                balanceVo.setPartsOrderId(partsOrderId);
                String[] poIdArr = partsOrderId.split(",");
                String partsOrderIds = Stream.of(poIdArr).map(x -> "'" + x + "'").collect(Collectors.joining(","));
                String poId = poIdArr[0];
                checkExistById(poId, NameSpaceEnum.DGMOMGLCLFSCGL);
                PlanOrder planOrder = getById(poId, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                String shortWorkshopName = getShortWorkshopName(planOrder.getMomWorkshopld());
                String balanceSql = "";
                if ("101".equals(shortWorkshopName) || "201".equals(shortWorkshopName)) {
                    balanceSql = "select co.ID componentOrderId,bzmx.MOMCODENUMBER cylinderSection,com.MRL mrl,com.PLMGUIGE spec,com.gybz gybz,com.SEQNO seqNo,com.ROUTELINE routeLine,cbo.batchNo batchNo,cbo.outSourcingIssued outSourcingIssued,co.PARTORDERPLANID partsOrderIdOther,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME componentDrawingName,cbo.id batchOrderId,cbo.QTY qty,do.id dispatchOrderId,do.processSerialNumber processSerialNumber,do.PROCESSNO processCode,do.processName processName,do.BASETOTALMANHOUR workingHours,do.processContent processContent,osd.id outsourcingDataId,osd.PROCESSCONTEXT processContext,osd.DISPATCHORDERIDS dispatchOrderIds,osd.WORKINGHOURSALL workingHoursAll,mx.MOMPROCEDWORKSHOP workShop from DGMOMPTCOMPONENTBATCHORDER cbo LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX bzmx ON cbo.id = bzmx.MOMCOMPONENTBATCHID and (bzmx.MOMDATASTATE = '0' or bzmx.MOMDATASTATE is null) LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.id = cbo.COMPONENTGID left join DGMOMPTCOMPONENTORDER co on cbo.COMPONENTORDERID = co.id left join DGMOMPTOUTSOURCINGDATA osd on cbo.id = osd.BATCHORDERID left join DGMOMPTDISPATCHORDER do on cbo.id = do.BATCHCOMPONENTORDERID and do.OUTSOURCINGDETAILID is null left join DGMOMPTDGFGMPROCESSROUTEMX mx on do.ROUTINGDETAILID = mx.id where co.PARTORDERPLANID in (%s) and co.HASDELETED = '0' and cbo.HASDELETED = '0'  and (do.HASDELETED = '0' OR do.HASDELETED IS NULL ) and co.HASDELETED = '0' order by com.seqno ,do.PROCESSSERIALNUMBER";
                } else {
                    balanceSql = "select co.ID componentOrderId,com.MRL mrl,com.PLMGUIGE spec,com.gybz gybz,com.SEQNO seqNo,com.ROUTELINE routeLine,cbo.batchNo batchNo,cbo.outSourcingIssued outSourcingIssued,co.PARTORDERPLANID partsOrderIdOther,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME componentDrawingName,cbo.id batchOrderId,cbo.QTY qty,do.id dispatchOrderId,do.processSerialNumber processSerialNumber,do.PROCESSNO processCode,do.processName processName,do.BASETOTALMANHOUR workingHours,do.processContent processContent,osd.id outsourcingDataId,osd.PROCESSCONTEXT processContext,osd.DISPATCHORDERIDS dispatchOrderIds,osd.WORKINGHOURSALL workingHoursAll,mx.MOMPROCEDWORKSHOP workShop from DGMOMPTCOMPONENTBATCHORDER cbo LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.id = cbo.COMPONENTGID left join DGMOMPTCOMPONENTORDER co on cbo.COMPONENTORDERID = co.id left join DGMOMPTOUTSOURCINGDATA osd on cbo.id = osd.BATCHORDERID left join DGMOMPTDISPATCHORDER do on cbo.id = do.BATCHCOMPONENTORDERID and do.OUTSOURCINGDETAILID is null left join DGMOMPTDGFGMPROCESSROUTEMX mx on do.ROUTINGDETAILID = mx.id where co.PARTORDERPLANID in (%s) and co.HASDELETED = '0' and cbo.HASDELETED = '0' and co.COMPONENTTYPE = '0'  and (do.HASDELETED = '0' OR do.HASDELETED IS NULL ) and co.HASDELETED = '0' order by com.seqno ,do.PROCESSSERIALNUMBER";
                }
                List<BalanceBatchOrderVo> balanceBatchOrderVos = sqlQuery(String.format(balanceSql, partsOrderIds), new BaseConvertToList<BalanceBatchOrderVo>() {
                });
                String sql = "SELECT distinct TO_CHAR(MOMLENGTH) length, letter FROM ( SELECT c.MOMCODENUMBER, substr(c.MOMCODENUMBER, instr(c.MOMCODENUMBER, '-') + 1) CODENUMBER, d.MOMSERIALNUMBER, d.momlength, CASE WHEN d.MOMSERIALNUMBER = 1 THEN 'A' WHEN d.MOMSERIALNUMBER = 2 THEN 'B' WHEN d.MOMSERIALNUMBER = 3 THEN 'C' WHEN d.MOMSERIALNUMBER = 4 THEN 'D' WHEN d.MOMSERIALNUMBER = 5 THEN 'E' WHEN d.MOMSERIALNUMBER = 6 THEN 'F' ELSE 'NULL' END AS letter FROM DGMOMPTDISPATCHORDER a LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB b ON a.REMARK = b.id LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX d ON b.id = d.PARENTID LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX c ON a.BATCHCOMPONENTORDERID = c.MOMCOMPONENTBATCHID AND c.MOMDATASTATE = 0 WHERE 1=1 and  a.BATCHCOMPONENTORDERID ='%s' ) WHERE letter = CODENUMBER";
                if (!CollectionUtils.isEmpty(balanceBatchOrderVos)) {
                    balanceVo.setBalanceBatchOrders(balanceBatchOrderVos);
                    for (BalanceBatchOrderVo balanceBatchOrderVo : balanceBatchOrderVos) {
                        String batchOrderId = balanceBatchOrderVo.getBatchOrderId();
                        List<LenLetter> lenLetters = sqlQuery(String.format(sql,batchOrderId),new BaseConvertToList<LenLetter>(){});
                        String spec = balanceBatchOrderVo.getSpec();
                        if (!lenLetters.isEmpty()) {
                            LenLetter lenLetter = lenLetters.get(0);
                            String letter = lenLetter.getLetter();
                            String length = lenLetter.getLength();
                            balanceBatchOrderVo.setSpec(StringUtils.isNotBlank(spec) ? spec + " " + (letter + "-" + length) : (letter + "-" + length));
                        }
                        List<BalanceDispatchOrderVo> balanceDispatchOrders = balanceBatchOrderVo.getBalanceDispatchOrders();
                        List<BalanceOutSourcingDataVo> balanceOutSourcingDatas = balanceBatchOrderVo.getBalanceOutSourcingDatas();
                        if (!CollectionUtils.isEmpty(balanceDispatchOrders) && !CollectionUtils.isEmpty(balanceOutSourcingDatas)) {
                            Map<String, String> id2wh = toId2Wh(balanceOutSourcingDatas);
                            for (BalanceDispatchOrderVo balanceDispatchOrder : balanceDispatchOrders) {
                                String dispatchOrderId = balanceDispatchOrder.getDispatchOrderId();
                                String whStr = id2wh.get(dispatchOrderId);
//                                balanceDispatchOrder.setWorkingHours(new BigDecimal(StringUtils.isBlank(whStr) ? "0" : whStr));
                                balanceDispatchOrder.setBalanced(id2wh.containsKey(dispatchOrderId));
                            }
                        }

                        if (CollectionUtils.isEmpty(balanceDispatchOrders)) {
                            balanceBatchOrderVo.setBalanceDispatchOrders(balanceBatchOrderVo.buildDefaultDos());
                        }
                    }
                }
                return balanceVo;
            }
        });
    }

    @Override
    public BalanceVo balancedByProcessAndPoId(String partsOrderId, List<String> processIds) {
        return beginBefSession(new CallBackReturn<BalanceVo>() {
            @Override
            public BalanceVo execute() {
                BalanceVo balanceVo = new BalanceVo();
                balanceVo.setPartsOrderId(partsOrderId);
                if (StringUtils.isBlank(partsOrderId)) {
                    throw new RuntimeException("部件订单id为空.");
                }
                String partsOrderIds = Stream.of(partsOrderId.split(",")).map(x -> "'" + x + "'").collect(Collectors.joining(","));
                String processConditions = processIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
                String processSql = "select distinct gxmx.STANDARDPROCESSCODE processCode from DGMOMPTDGMOMGLYJYGSDGX gx,DGMOMPTprosassociationmx gxmx where gx.id = gxmx.PARENTID and gx.MOMISPROBALANCE = '1' and gx.id in (" + processConditions + ") and (gx.MOMDATASTATE is null or gx.MOMDATASTATE = '0') and (gxmx.MOMDATASTATE is null or gxmx.MOMDATASTATE = '0')";
                List<DispatchProcessCode> dispatchProcessCodes = sqlQuery(processSql, new BaseConvertToList<DispatchProcessCode>() {
                });
                if (dispatchProcessCodes.isEmpty()) {
                    throw new RuntimeException("未查询到大工序下的工序明细,请检查是否配置.");
                }
                String dispatchProcessCodesConditions = dispatchProcessCodes.stream().filter(x -> StringUtils.isNotBlank(x.getProcessCode())).map(x -> "'" + x.getProcessCode() + "'").collect(Collectors.joining(","));
                String balanceSql = "select co.ID componentOrderId,com.GYBZ gybz,com.ROUTELINE routeLine,cbo.batchNo batchNo,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.PARTORDERPLANID partsOrderIdOther,co.COMPONENTDRAWINGNAME componentDrawingName,cbo.id batchOrderId,cbo.outSourcingIssued outSourcingIssued,cbo.QTY qty,do.id dispatchOrderId,do.processSerialNumber processSerialNumber,do.PROCESSNO processCode,do.processName processName,do.BASETOTALMANHOUR workingHours,do.processContent processContent,osd.id outsourcingDataId,osd.PROCESSCONTEXT processContext,osd.DISPATCHORDERIDS dispatchOrderIds,osd.WORKINGHOURSALL workingHoursAll from DGMOMPTCOMPONENTBATCHORDER cbo LEFT JOIN DGMOMPTDGFGMCOMPONENT com ON com.id = cbo.COMPONENTGID left join DGMOMPTCOMPONENTORDER co on cbo.COMPONENTORDERID = co.id left join DGMOMPTOUTSOURCINGDATA osd on cbo.id = osd.BATCHORDERID left join DGMOMPTDISPATCHORDER do on cbo.id = do.BATCHCOMPONENTORDERID and do.OUTSOURCINGDETAILID is null where co.PARTORDERPLANID in (%s) and co.HASDELETED = '0' and cbo.HASDELETED = '0' and do.HASDELETED = '0'  and do.PROCESSNO in (" + dispatchProcessCodesConditions + ") and (cbo.ORDERTYPE in ('0','1','3','4','5','6','7') or cbo.ORDERTYPE is null)  and co.COMPONENTTYPE = '0' and co.HASDELETED = '0' order by do.PROCESSSERIALNUMBER";
                List<BalanceBatchOrderVo> balanceBatchOrderVos = sqlQuery(String.format(balanceSql, partsOrderIds), new BaseConvertToList<BalanceBatchOrderVo>() {
                });
                if (!CollectionUtils.isEmpty(balanceBatchOrderVos)) {
                    balanceVo.setBalanceBatchOrders(balanceBatchOrderVos);
                    for (BalanceBatchOrderVo balanceBatchOrderVo : balanceBatchOrderVos) {
                        List<BalanceDispatchOrderVo> balanceDispatchOrders = balanceBatchOrderVo.getBalanceDispatchOrders();
                        List<BalanceOutSourcingDataVo> balanceOutSourcingDatas = balanceBatchOrderVo.getBalanceOutSourcingDatas();
                        if (!CollectionUtils.isEmpty(balanceDispatchOrders) && !CollectionUtils.isEmpty(balanceOutSourcingDatas)) {
                            Map<String, String> id2wh = toId2Wh(balanceOutSourcingDatas);
                            for (BalanceDispatchOrderVo balanceDispatchOrder : balanceDispatchOrders) {
                                String dispatchOrderId = balanceDispatchOrder.getDispatchOrderId();
                                String whStr = id2wh.get(dispatchOrderId);
//                                balanceDispatchOrder.setWorkingHours(new BigDecimal(StringUtils.isBlank(whStr) ? "0" : whStr));
                                balanceDispatchOrder.setBalanced(id2wh.containsKey(dispatchOrderId));
                            }
                        }
                    }
                }
                return balanceVo;
            }
        });
    }

    @Override
    public String queryDocSystemDataByFileName(String cdn) {
        return beginBefSession(new CallBackReturn<String>() {
            @Override
            public String execute() {
                String fileId = "";
                String code = "com.dec.rnd.nplm.rest.queryDocSystemDataByFileName";
                String client = "com.dec.mfg.mom";
                String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
                List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
                }, new IDbParameter[]{getBqlExecuter().makeInParam("code", code)});
                if (resultList.size() == 1) {
                    InterfaceConfig interfaceConfig = resultList.get(0);
                    Map<String, String> params = new HashMap<>();
                    params.put("fileName", cdn);
                    try {
                        HttpClientResult httpClientResult = HttpClientUtils.doGet(interfaceConfig.getHost() + interfaceConfig.getUri(), createHeaders(client, code), params);
                        logger.error("响应结果:{}", httpClientResult);
                        JSONObject r = (JSONObject) JSON.parse(httpClientResult.getContent());
                        Boolean res = r.getBoolean("success");
                        if (res) {
                            JSONArray data = r.getJSONArray("data");
                            if (!data.isEmpty()) {
                                JSONObject jsonObject = data.getJSONObject(0);
                                fileId = jsonObject.getString("objOid");
                            }
                        }
                    } catch (Exception e) {
                        throw new RuntimeException(e.getMessage());
                    }
                } else {
                    throw new RuntimeException("通过urlCode[" + code + "],查询第三方接口配置出错!");
                }
                return fileId;
            }
        });
    }

    public Map<String, String> createHeaders(String clientId, String operationCode) {
        Map<String, String> headers = new HashMap<>();
        headers.put("ClientId", clientId);
        headers.put("OperationCode", operationCode);
        return headers;
    }

    @Override
    public List<ComponentData> queryComponent(ComponentParam componentParam) {
        return beginBefSession(new CallBackReturn<List<ComponentData>>() {
            @Override
            public List<ComponentData> execute() {
                String jobNumber = componentParam.getJobNumber();
                String componentDrawing = componentParam.getComponentDrawing();
                String partsDrawingNumber = componentParam.getPartsDrawingNumber();
                String componentName = componentParam.getComponentName();
                String type = componentParam.getType();
                String outSourcingIssued = componentParam.getOutSourcingIssued();
                String routeLine = componentParam.getRouteLine();
                String mrl = componentParam.getMrl();
                String spec = componentParam.getSpec();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber)) {
                    throw new RuntimeException("请输入工号和部件图号.");
                }
                String sql = "select LJQD.SEQNO seqNo,co.COMPONENTDRAWINGNUMBER componentDrawing,co.COMPONENTDRAWINGNAME   componentName,co.id   componentOrderId,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,gcgl.MOMFACTORYSHORTNAME workshop,LJQD.SUMWEIGHT weight,LJQD.PLMGUIGE spec,LJQD.MRL mrl,LJQD.wl sourceMrl,LJQD.SINGLEWEIGHT unitWeight,LJQD.routeLine routeLine " +
                        ",cbo.id batchComponentOrderId,cbo.BATCHNO batchNo,cbo.COMPONENTORDERIDS componentOrderIds,cbo.outSourcingIssued outSourcingIssued,cbo.QTY qty from DGMOMPTCOMPONENTORDER co,DGMOMPTCOMPONENTBATCHORDER cbo,DGMOMPTGCJMSYMGCGL gcgl,DGMOMPTDGFGMCOMPONENT LJQD where co.id = cbo.COMPONENTORDERID and co.MOMWORKSHOPLD = gcgl.ID and LJQD.id = cbo.COMPONENTGID and co.HASDELETED = '0' and cbo.HASDELETED = '0' and co.COMPONENTTYPE = '0' ";

                sql = getCondition(0, jobNumber, componentDrawing, partsDrawingNumber, componentName, type, outSourcingIssued, mrl, spec, sql);

                if (StringUtils.isNotBlank(routeLine)) {
                    sql += " and LJQD.routeLine = '" + routeLine + "' ";
                }
                sql += " ORDER BY LJQD.SEQNO ";

                List<ComponentData> dataList = sqlQuery(sql, new BaseConvertToList<ComponentData>() {
                });
                if (CollectionUtils.isEmpty(dataList)) {
                    //工具工装
                    String toolsFixturesSql = "select co.COMPONENTDRAWINGNUMBER componentDrawing,co.COMPONENTDRAWINGNAME componentName,co.id   componentOrderId,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,gcgl.MOMFACTORYSHORTNAME workshop,cbo.id batchComponentOrderId,cbo.COMPONENTORDERIDS componentOrderIds,cbo.outSourcingIssued outSourcingIssued,cbo.QTY qty,cbo.BATCHNO batchNo,cbo.MOMBY1 weight,cbo.SPECIFICATION spec,cbo.material mrl,cbo.MOMBY3 unitWeight,cbo.MOMBY2 routeLine,cbo.SEQNUMBER seqNo from DGMOMPTCOMPONENTBATCHORDER cbo, DGMOMPTCOMPONENTORDER co, DGMOMPTGCJMSYMGCGL gcgl where co.id = cbo.COMPONENTORDERID and co.MOMWORKSHOPLD = gcgl.ID and co.HASDELETED = '0' and cbo.HASDELETED = '0'";
                    toolsFixturesSql = getCondition(1, jobNumber, componentDrawing, partsDrawingNumber, componentName, type, outSourcingIssued, mrl, spec, toolsFixturesSql);
                    if (StringUtils.isNotBlank(routeLine)) {
                        toolsFixturesSql += " and cbo.MOMBY2 = '" + routeLine + "' ";
                    }
                    toolsFixturesSql += " ORDER BY cbo.SEQNUMBER ";
                    dataList = sqlQuery(toolsFixturesSql, new BaseConvertToList<ComponentData>() {
                    });
                }

                List<ComponentData> result = new ArrayList<>();


                dataList.sort((o1, o2) -> {
                    // 1. 基础判空
                    if (o1 == null || o1.getSeqNo() == null) return (o2 == null || o2.getSeqNo() == null) ? 0 : 1;
                    if (o2 == null || o2.getSeqNo() == null) return -1;

                    String s1 = o1.getSeqNo();
                    String s2 = o2.getSeqNo();
                    if (s1.equals(s2)) return 0;

                    // 2. 正则拆分：匹配所有非数字字符（/、-、空格等均作为分隔符）
                    // 注意：如果首尾有非数字字符，split 可能产生空字符串，需要处理
                    String[] parts1 = s1.split("[^0-9]+");
                    String[] parts2 = s2.split("[^0-9]+");

                    int length = Math.min(parts1.length, parts2.length);
                    for (int i = 0; i < length; i++) {
                        String p1 = parts1[i];
                        String p2 = parts2[i];

                        // 过滤空字符串（常见于分隔符连续或在首尾的情况）
                        if (p1.isEmpty() || p2.isEmpty()) {
                            if (p1.equals(p2)) continue;
                            return p1.isEmpty() ? -1 : 1;
                        }

                        try {
                            // 3. 核心：转数字比较，解决 "10" > "2" 的问题
                            int v1 = Integer.parseInt(p1);
                            int v2 = Integer.parseInt(p2);
                            if (v1 != v2) {
                                return v1 - v2;
                            }
                        } catch (NumberFormatException e) {
                            // 4. 异常兜底：如果拆出的部分不是纯数字（比如 "12a"），则按字符串自然顺序比
                            int res = p1.compareTo(p2);
                            if (res != 0) return res;
                        }
                    }

                    // 5. 长度补偿：前缀相同时，较短的排前面（例如 "1/15" 排在 "1/15-1" 之前）
                    return Integer.compare(parts1.length, parts2.length);
                });

                for (ComponentData data : dataList) {
                    String batchComponentOrderId = data.getBatchComponentOrderId();
                    int qty = data.getQty().intValue();
                    List<OutsourcingDataQty> outsourcingDataQties = sqlQuery(String.format(dataSqlByBatchOrderId, "'%" + batchComponentOrderId + "%'"), new BaseConvertToList<OutsourcingDataQty>() {
                    });
                    List<OutsourcingDataQty> outsourcingDataQtyList = sqlQuery(String.format(processNameByBatchOrderId, batchComponentOrderId), new BaseConvertToList<OutsourcingDataQty>() {
                    });

                    Map<String, Integer> sumByProcessName = new HashMap<>();
                    if (sqlExecuteCount(String.format(countQty, batchComponentOrderId)) > 0) {
                        if (!outsourcingDataQties.isEmpty()) {
                            if (!outsourcingDataQtyList.isEmpty()) {
                                sumByProcessName = sumByProcessName(outsourcingDataQties);
                                if (sumByProcessName.size() >= outsourcingDataQtyList.size()) {
                                    if (outsourcingDataQtyList.stream().allMatch(planedPredicate(qty, sumByProcessName, true))) {
                                        continue;
                                    }
                                }
                            }
                        }
                    }

                    data.setProcessContext(outsourcingDataQtyList.stream().filter(planedPredicate(qty, sumByProcessName, false)).map(OutsourcingDataQty::getProcessName).collect(Collectors.joining(",")));
                    result.add(data);
                }
                return result;
            }
        });
    }

    @NotNull
    private String getCondition(int s, String jobNumber, String componentDrawing, String partsDrawingNumber, String componentName
            , String type, String outSourcingIssued
            , String mrl, String spec
            , String sql) {

        if (StringUtils.isNotBlank(spec)) {
            if (s == 1) {
                sql += "  and cbo.SPECIFICATION = '" + spec + "' ";
            } else {
                sql += "  and LJQD.PLMGUIGE = '" + spec + "' ";
            }

        }
        if (StringUtils.isNotBlank(mrl)) {
            if (s == 1) {
                sql += "  and cbo.material = '" + mrl + "' ";
            } else {
                sql += "  and LJQD.MRL = '" + mrl + "' ";
            }
        }
        if ("1".equals(type)) {
            sql += "  and co.ORDERTYPE in ('1','4','5','7') ";
        } else if ("2".equals(type)) {
            sql += "  and co.ORDERTYPE in ('2','4','6','7') ";
        } else {
            throw new RuntimeException("type不合法.");
        }
        if (StringUtils.isNotBlank(jobNumber)) {
            String[] jns = jobNumber.replaceAll(" ", "").replaceAll("，", ",").split(",");
            sql += " AND ( ";
            for (int i = 0; i < jns.length; i++) {
                if (i == 0) {
                    sql += " co.JOBNUMBER like '%" + jns[i] + "%' ";
                } else {
                    sql += " or co.JOBNUMBER like '%" + jns[i] + "%' ";
                }
            }
            sql += " ) ";
        }
        if (StringUtils.isNotBlank(outSourcingIssued)) {
            if ("0".equals(outSourcingIssued)) {
                sql += " and ( cbo.outsourcingissued is null or cbo.outsourcingissued = '" + outSourcingIssued + "' )";
            } else {
                sql += " and cbo.outsourcingissued = '" + outSourcingIssued + "' ";
            }
        }

        if (StringUtils.isNotBlank(partsDrawingNumber)) {
            String[] pdns = partsDrawingNumber.replaceAll(" ", "").replaceAll("，", ",").split(",");

            sql += " AND ( ";
            for (int i = 0; i < pdns.length; i++) {
                if (i == 0) {
                    sql += " co.PARTSDRAWINGNUMBER like '%" + pdns[i] + "%' ";
                } else {
                    sql += " or co.PARTSDRAWINGNUMBER like '%" + pdns[i] + "%' ";
                }
            }
            sql += " ) ";
        }
        if (StringUtils.isNotBlank(componentDrawing)) {
            String[] cds = componentDrawing.replaceAll(" ", "").replaceAll("，", ",").split(",");
            sql += " AND ( ";
            for (int i = 0; i < cds.length; i++) {
                if (i == 0) {
                    sql += " co.COMPONENTDRAWINGNUMBER like '%" + cds[i] + "%' ";
                } else {
                    sql += " or co.COMPONENTDRAWINGNUMBER like '%" + cds[i] + "%' ";
                }
            }
            sql += " ) ";
        }
        if (StringUtils.isNotBlank(componentName)) {
            String[] cds = componentName.replaceAll(" ", "").replaceAll("，", ",").split(",");
            sql += " AND ( ";
            for (int i = 0; i < cds.length; i++) {
                if (i == 0) {
                    sql += " co.COMPONENTDRAWINGNAME like '%" + cds[i] + "%' ";
                } else {
                    sql += " or co.COMPONENTDRAWINGNAME like '%" + cds[i] + "%' ";
                }
            }
            sql += " ) ";
        }
        return sql;
    }

    private Predicate<OutsourcingDataQty> planedPredicate(int qty, Map<String, Integer> sumByProcessName, boolean b) {
        return x -> {
            String processName = x.getProcessName();
            Integer planedQty = sumByProcessName.get(processName);
            boolean r = planedQty != null && planedQty >= qty;
            return b ? r : !r;
        };
    }

    private Map<String, String> toId2Wh(List<BalanceOutSourcingDataVo> balanceOutSourcingDatas) {
        Map<String, String> result = new LinkedHashMap<>();
        if (CollectionUtils.isEmpty(balanceOutSourcingDatas)) {
            return result;
        }
        for (BalanceOutSourcingDataVo vo : balanceOutSourcingDatas) {
            String dispatchStr = vo.getDispatchOrderIds();
            String hoursStr = vo.getWorkingHoursAll();

            if (StringUtils.isBlank(dispatchStr) || StringUtils.isBlank(hoursStr)) {
                continue; // 跳过
            }

            String[] dispatchArr = dispatchStr.split(",");
            String[] hoursArr = hoursStr.split(",");

            int len = Math.min(dispatchArr.length, hoursArr.length);

            for (int i = 0; i < len; i++) {
                String dispatchId = dispatchArr[i].trim();
                String hour = hoursArr[i].trim();
                result.put(dispatchId, hour);
            }
        }
        return result;
    }

    @Override
    public void approvalPassed(BalanceApplyDtoMulti balanceApplyDtoMulti) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<BalanceApplyDto> balanceApplyDtos = balanceApplyDtoMulti.getBalanceApplyDtos();
                if (CollectionUtils.isEmpty(balanceApplyDtos) || balanceApplyDtos.stream().anyMatch(x -> StringUtils.isBlank(x.getPartsOrderId()) || CollectionUtils.isEmpty(x.getBalanceBatchOrders()))) {
                    throw new RuntimeException("参数异常.");
                }

                List<String> partsOrderIds = balanceApplyDtos.stream().map(BalanceApplyDto::getPartsOrderId).distinct().collect(Collectors.toList());
                List<PlanOrder> planOrders = getByIds(partsOrderIds, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
                });
                if (CollectionUtils.isEmpty(planOrders)) {
                    throw new RuntimeException("查无部件订单.");
                }
                PlanOrder planOrder = planOrders.get(0);
                String momWorkshopld = planOrder.getMomWorkshopld();
                String shortWorkshopName = getShortWorkshopName(momWorkshopld);

                OutSourcingPlan outSourcingPlan = new OutSourcingPlan();
                outSourcingPlan.setPartsOrderId(planOrder.getId());
                outSourcingPlan.setCreateOnTime(new Date());
                outSourcingPlan.setBalanceOrderNo(getBalanceOrderNo(false, shortWorkshopName));
                outSourcingPlan.setPlanType("3");
                outSourcingPlan.setDrawingMsg(planOrders.stream().map(x -> x.getMomJobNumber() + "-" + x.getMomPartsDrawingNumber()).collect(Collectors.toSet()).stream().collect(Collectors.joining(COMMA)));
                outSourcingPlan.setRemark(balanceApplyDtoMulti.getRemark());
                outSourcingPlan.setWorkshopld(momWorkshopld);

                List<OutSourcingData> outSourcingDataList = new ArrayList<>();
                for (BalanceApplyDto balanceApplyDto : balanceApplyDtos) {
                    outSourcingDataList.addAll(buildOutSourcingDataWithBalanceBatchOrder(balanceApplyDto));
                }
                outSourcingPlan.setOutSourcingDataList(outSourcingDataList);
                save(outSourcingPlan, NameSpaceEnum.OutsourcingPlan);

            }
        });
    }

    public String getShortWorkshopName(String momWorkshopld) {
        IEntityData byId = getById(momWorkshopld, NameSpaceEnum.GCJMSYMGCGL);
        return Optional.ofNullable(byId).map(x -> (String) x.getValue("MomFactoryShortName")).orElse("");
    }

    public List<OutSourcingData> buildOutSourcingDataWithBalanceBatchOrder(BalanceApplyDto balanceApplyDto) {
        PlanOrder planOrder = getById(balanceApplyDto.getPartsOrderId(), NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<PlanOrder>() {
        });
        String momWorkshopld = planOrder.getMomWorkshopld();
        String shortWorkshopName = getShortWorkshopName(momWorkshopld);

        List<OutSourcingData> outSourcingData = new ArrayList<>();
        String sql = "select comp.SUMWEIGHT weight,comp.SINGLEWEIGHT unitWeight,cbo.id id,co.COMPONENTDRAWINGNAME componentDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,cbo.QTY qty from DGMOMPTCOMPONENTBATCHORDER cbo,DGMOMPTCOMPONENTORDER co,DGMOMPTDGFGMCOMPONENT  comp where cbo.COMPONENTORDERID = co.id and cbo.COMPONENTGID = comp.ID and cbo.HASDELETED = '0' and co.HASDELETED = '0' and cbo.id ='%s'";
        List<BalanceBatchOrderDto> balanceBatchOrders = balanceApplyDto.getBalanceBatchOrders();
        for (BalanceBatchOrderDto balanceBatchOrderDto : balanceBatchOrders) {
            BigDecimal qty = balanceBatchOrderDto.getQty();
            if (Objects.isNull(qty) || qty.intValue() < 1) {
                throw new RuntimeException("数量异常.");
            }
            OutSourcingData sourcingData = new OutSourcingData();
            String batchOrderId = balanceBatchOrderDto.getBatchOrderId();

            sourcingData.setBatchOrderId(batchOrderId);
            sourcingData.setCylinderSection(balanceBatchOrderDto.getCylinderSection());
            sourcingData.setJobNumber(planOrder.getMomJobNumber());
            sourcingData.setPartsDrawingNumber(planOrder.getMomPartsDrawingNumber());
            sourcingData.setWorkshop(shortWorkshopName);
            sourcingData.setWorkshopld(momWorkshopld);
            String[] batchOrderIdArr = batchOrderId.split(",");
            List<BatchOrder> batchOrders = sqlQuery(String.format(sql, batchOrderIdArr[0]), new BaseConvertToList<BatchOrder>() {
            });
            if (batchOrders.isEmpty()) {
                throw new RuntimeException("查无分批订单[" + batchOrderId + "]");
            }
            BatchOrder batchOrder = batchOrders.get(0);
            sourcingData.setMrl(balanceBatchOrderDto.getMrl());
            sourcingData.setSpec(balanceBatchOrderDto.getSpec());
            sourcingData.setComponentName(batchOrder.getComponentDrawingName());
            sourcingData.setComponentDrawing(batchOrder.getComponentDrawingNumber());
            sourcingData.setQty(qty);
            sourcingData.setWeight(StringUtils.isBlank(batchOrder.getSumWeight()) ? BigDecimal.ZERO : new BigDecimal(batchOrder.getSumWeight()).setScale(2, RoundingMode.HALF_DOWN));
            sourcingData.setUnitWeight(StringUtils.isBlank(batchOrder.getUnitWeight()) ? BigDecimal.ZERO : new BigDecimal(batchOrder.getUnitWeight()).setScale(2, RoundingMode.HALF_DOWN));
            List<BalanceDispatchOrderDto> balanceDispatchOrders = balanceBatchOrderDto.getBalanceDispatchOrders();
            sourcingData.setProcessContext(balanceDispatchOrders.stream().filter(x -> StringUtils.isNotEmpty(x.getProcessName())).map(BalanceDispatchOrderDto::getProcessName).collect(Collectors.joining(COMMA)));
            sourcingData.setDispatchOrderIds(balanceDispatchOrders.stream().filter(x -> StringUtils.isNotEmpty(x.getDispatchOrderId())).map(BalanceDispatchOrderDto::getDispatchOrderId).collect(Collectors.joining(COMMA)));
            sourcingData.setWorkingHoursAll(balanceDispatchOrders.stream().map(x -> x.getWorkingHours() == null ? "0" : x.getWorkingHours().toString()).collect(Collectors.joining(COMMA)));

            outSourcingData.add(sourcingData);
        }
        return outSourcingData;
    }

    public String getBalanceOrderNo(boolean customizeBalanceNo, String shortWorkShop) {
        if (StringUtils.isBlank(shortWorkShop)) {
            throw new RuntimeException("出产车间为空.");
        }
        String pre = "";
        shortWorkShop = shortWorkShop.replaceAll(" ", "");
        //101、102、201--SCPHD
        //104、106、103--ZZPHD
        switch (shortWorkShop) {
            case "101":
            case "102":
            case "201":
                pre = "SCPHD";
                break;
            case "104":
            case "106":
            case "103":
                pre = "ZZPHD";
                break;
            case "自贡材料研发部":
            case "德阳材料研发部":
                pre = "CLYJS";
                break;
            default:
//                throw new RuntimeException("出产车间[" + shortWorkShop + "]有误.");
                pre = "SCPHD";
        }
        return (customizeBalanceNo ? "SCKSD" : pre) + getFinalSeqNo(getPhdNum());
    }

    public String getFinalSeqNo(String s) {
        int currentMax = 0;
        String sql = "select BALANCEORDERNO lastNo from DGMOMPTOUTSOURCINGPLAN where BALANCEORDERNO like '%" + s.substring(0, 4) + "%' order by substr(BALANCEORDERNO,6) desc fetch first row only";
        Object o = sqlQuery(sql);
        if (Objects.nonNull(o)) {
            String cur = (String) o;
            currentMax = Integer.parseInt(cur.substring(cur.length() - 6));
        }
        return s + nextSeqByYear(currentMax);
    }

    private String nextSeqByYear(int currentMax) {
        int next = currentMax + 1;
        if (next > 999999) {
            throw new IllegalStateException("当年序号超过 999999");
        }
        return String.format("%06d", next);
    }

    @NotNull
    private DispatchOrder getDispatchOrder(String planType, int outsourcingQty, String outsourcingDetailId, DispatchOrder dispatchOrder) {
        DispatchOrder newDispatchOrder = new DispatchOrder();
        BeanUtils.copyProperties(dispatchOrder, newDispatchOrder);
        newDispatchOrder.setId("");
        if ("1".equals(planType) || "2".equals(planType)) {
            newDispatchOrder.setQty(outsourcingQty);
        }
//        newDispatchOrder.setDispatchType("1".equals(planType) ? "2" : "3");
        newDispatchOrder.setOutsourcingDetailId(outsourcingDetailId);
        return newDispatchOrder;
    }

    @NotNull
    private DispatchOrder buildDispatchOrder(String planType, String processContext, OutSourcingData outSourcingData, IEntityData batchOder, String outsourcingDetailId) {
        DispatchOrder newDispatchOrders = new DispatchOrder();
        int planQty = outSourcingData.getQty().intValue();
        int realQty = (Integer) batchOder.getValue("qty");
//        newDispatchOrders.setQty(planQty < realQty);
        newDispatchOrders.setQty(realQty);
        newDispatchOrders.setDispatchType("1".equals(planType) ? "2" : "3");
        newDispatchOrders.setJobNumber(outSourcingData.getJobNumber());
        newDispatchOrders.setPartsDrawingNumber(outSourcingData.getPartsDrawingNumber());
        newDispatchOrders.setComponentDrawingName(outSourcingData.getComponentName());
        newDispatchOrders.setComponentDrawingNumber(outSourcingData.getComponentDrawing());
        newDispatchOrders.setBatchComponentOrderId(batchOder.getID());
        newDispatchOrders.setMomWorkshopld((String) batchOder.getValue("MomWorkshopld"));
        Object partOrderPlanId = batchOder.getValue("partOrderPlanId");
        if (Objects.nonNull(partOrderPlanId)) {
            newDispatchOrders.setPartOrderPlanId((String) ((AssociationInfo) partOrderPlanId).getValue("partOrderPlanId"));
        }
        newDispatchOrders.setProcessName(processContext);
        newDispatchOrders.setProcessContent(processContext);
        newDispatchOrders.setProcessNo(processContext);
        newDispatchOrders.setOutsourcingDetailId(outsourcingDetailId);
        newDispatchOrders.setSingleManHour(outSourcingData.getWorkingHours());
        newDispatchOrders.setQuasiManHour(outSourcingData.getWorkingHours());
        newDispatchOrders.setBaseTotalManHour(outSourcingData.getWorkingHours());
        newDispatchOrders.setOutsourcingDetailId(outsourcingDetailId);
        return newDispatchOrders;
    }

    @NotNull
    private OutSourcingDetail buildOutSourcingDetail(OutSourcingPlan outSourcingPlan, OutSourcingData outSourcingData, String csglId) {
        OutSourcingDetail outSourcingDetail = new OutSourcingDetail();
        outSourcingDetail.setOutSourcingDataId(outSourcingData.getId());
        outSourcingDetail.setOutSourcingPlanId(outSourcingPlan.getId());
        outSourcingDetail.setQty(outSourcingData.getQty());
        outSourcingDetail.setFactoryId(csglId);
        return outSourcingDetail;
    }

    @Override
    public void deletedOutsourcingPlan(List<String> outsourcingIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                /**
                 * 1、删除派工单
                 * 2、删除外协外委明细
                 */
                for (String outsourcingId : outsourcingIds) {
                    OutSourcingPlan outSourcingPlan = getById(outsourcingId, NameSpaceEnum.OutsourcingPlan, new BaseConverter<OutSourcingPlan>() {
                    });
                    if (Objects.isNull(outSourcingPlan)) {
                        logger.error("deletedOutsourcingPlan,通过id:{},查询不到外协计划数据.");
                        continue;
                    }
                    updateBatchOrderIssued(outSourcingPlan);
                    deleteOutsourcingDetails(outSourcingPlan);
                    deleteById(outsourcingId, NameSpaceEnum.OutsourcingPlan);

                    String delWfTask = "delete from GSPWFTASK where PROCESSINSTANCEID in (select PROCESSINSTANCE from DGMOMPTOUTSOURCINGPLAN where id = '" + outsourcingId + "')";
                    String delWfTaskCategory = "delete from GSPWFTASKCATEGORY where id in (select CATEGORYID from GSPWFTASK where PROCESSINSTANCEID in (select PROCESSINSTANCE from DGMOMPTOUTSOURCINGPLAN where id = '" + outsourcingId + "'))";
                    sqlExecute(delWfTask);
                    sqlExecute(delWfTaskCategory);
                }
            }
        });
    }

    @Override
    public void deletedOutsourcingPlanDetails(List<String> outsourcingDetailsIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String del = "delete from DGMOMPTOUTSOURCINGDATA where id in (%s)";
                String ubi = "UPDATE DGMOMPTCOMPONENTBATCHORDER cbo SET cbo.OUTSOURCINGISSUED = '0' WHERE EXISTS ( SELECT 1 FROM DGMOMPTOUTSOURCINGDATA d WHERE d.id IN (%s) AND INSTR(',' || d.batchorderid || ',', ',' || cbo.id || ',') > 0 )";
                String ids = outsourcingDetailsIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(","));
                sqlExecute(String.format(del, ids));
                sqlExecute(String.format(ubi, ids));
            }
        });
    }

    public void updateBatchOrderIssued(OutSourcingPlan outSourcingPlan) {
        String batchOrderIds = outSourcingPlan.getOutSourcingDataList().stream().filter(x -> StringUtils.isNotBlank(x.getBatchOrderId())).flatMap(x -> Arrays.stream(x.getBatchOrderId().split(","))).map(x -> "'" + x + "'").collect(Collectors.joining(","));
        int i = sqlExecute("update DGMOMPTCOMPONENTBATCHORDER set OUTSOURCINGISSUED = '0'  where id in (" + batchOrderIds + ")");
        logger.error("更新分批订单下发数量:{}", i);
    }

    public void deleteOutsourcingDetails(OutSourcingPlan outSourcingPlan) {
        List<String> outSourcingDataIds = outSourcingPlan.getOutSourcingDataList().stream().map(OutSourcingData::getId).collect(Collectors.toList());

        List<OutSourcingDetail> outSourcingDetails = getManyByEntityFilter(NameSpaceEnum.OutsourcingDetail, getEntityFilterWithCompareHasIn(Arrays.asList("outSourcingDataId"), Arrays.asList(outSourcingDataIds), Arrays.asList(ExpressCompareType.In)), new BaseConverter<OutSourcingDetail>() {
        });
        if (!CollectionUtils.isEmpty(outSourcingDetails)) {
            List<String> outSourcingDetailIds = outSourcingDetails.stream().map(OutSourcingDetail::getId).collect(Collectors.toList());
            String delDispatchOrderBql = "delete from dispatchOrder.dispatchOrder where outsourcingDetailId in (@outSourcingDetails)";
            int delDoCount = bqlExecute(delDispatchOrderBql, Arrays.asList(NameSpaceEnum.dispatchOrder), Arrays.asList("outSourcingDetails"), Arrays.asList(outSourcingDetailIds));
            logger.error("deletedOutsourcingPlan:删除派工单数量:{}", delDoCount);
            batchDeleteByIds(outSourcingDetailIds, NameSpaceEnum.OutsourcingDetail);
        }
    }

    @Override
    public void revocation(List<String> outsourcingIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (String outsourcingId : outsourcingIds) {
                    OutSourcingPlan outSourcingPlan = getById(outsourcingId, NameSpaceEnum.OutsourcingPlan, new BaseConverter<OutSourcingPlan>() {
                    });
                    if (Objects.isNull(outSourcingPlan)) {
                        logger.error("deletedOutsourcingPlan,通过id:{},查询不到外协计划数据.");
                        continue;
                    }
                    String count = "select count(*) total from DGMOMPTOUTSOURCINGPLAN WHERE MOMCREATEEDIT_CREATEDBY in (select NAME_CHS from GSPUSER where CODE = '" + CAFContext.current.getCurrentSession().getUserName() + "') and id = '" + outsourcingId + "'";
                    if (sqlExecute(count) != 1) {
                        throw new RuntimeException("只能撤回自己提交的计划.");
                    }
                    deleteOutsourcingDetails(outSourcingPlan);
                    String sql = "update DGMOMPTOUTSOURCINGPLAN op set BILLSTATUS = '0' , PROCESSINSTANCE = null where id = '" + outsourcingId + "'";
                    int i = sqlExecute(sql);
                }
            }
        });
    }

    @Override
    public void revocationStatus(List<String> outsourcingIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (String outsourcingId : outsourcingIds) {
                    OutSourcingPlan outSourcingPlan = getById(outsourcingId, NameSpaceEnum.OutsourcingPlan, new BaseConverter<OutSourcingPlan>() {
                    });
                    if (Objects.isNull(outSourcingPlan)) {
                        logger.error("deletedOutsourcingPlan,通过id:{},查询不到外协计划数据.");
                        continue;
                    }
                    outSourcingPlan.setExecStatus("4");
                    List<OutSourcingData> outSourcingDataList = outSourcingPlan.getOutSourcingDataList();
                    String batchOrderIdsT = outSourcingDataList.stream().map(OutSourcingData::getBatchOrderId).map(x -> "'" + x + "'").collect(Collectors.joining(","));
                    if (StringUtils.isNotBlank(batchOrderIdsT)) {
                        String batchOrderIds = Arrays.stream(batchOrderIdsT.split(",")).map(x -> "'" + x + "'").collect(Collectors.joining(","));
                        String sql = "update DGMOMPTCOMPONENTBATCHORDER set OUTSOURCINGISSUED = '0' where id in (%s)";
                        sqlExecute(String.format(sql, batchOrderIds));
                    }
                    save(outSourcingPlan, NameSpaceEnum.OutsourcingPlan);
                }
            }
        });
    }

    @Override
    public void qcGuaranteeHt(List<QcGuaranteeHt> qcGuaranteeHts) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                batchSave(qcGuaranteeHts, NameSpaceEnum.QcGuaranteeHt);
            }
        });
    }

    @Override
    public void qcGuaranteePm(List<QcGuaranteePm> qcGuaranteePms) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                batchSave(qcGuaranteePms, NameSpaceEnum.QcGuaranteePm);
            }
        });
    }

    @Override
    public void qcGuaranteeWelding(List<QcGuaranteeWelding> qcGuaranteeWeldings) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                batchSave(qcGuaranteeWeldings, NameSpaceEnum.QcGuaranteeWelding);
            }
        });
    }

    @Override
    public void qcGuaranteeWm(List<QcGuaranteeWm> qcGuaranteeWms) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                batchSave(qcGuaranteeWms, NameSpaceEnum.QcGuaranteeWm);
            }
        });
    }

    @Override
    public List<JobNumberTree> jobNumberWithPartsNumbersTree(JnTreeDto jnTreeDto) {
        return beginBefSession(new CallBackReturn<List<JobNumberTree>>() {
            @Override
            public List<JobNumberTree> execute() {
                String jobNumber = jnTreeDto.getJobNumber();
                String partsDrawingNumber = jnTreeDto.getPartsDrawingNumber();
                String partsDrawingName = jnTreeDto.getPartsDrawingName();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber)) {
                    throw new RuntimeException("工号和部件图号不能为空!");
                }
                String sql = "select MOMJOBNUMBER jobNumber,MOMPROJECTNAME projectName,MOMPARTSDRAWINGNUMBER partsDrawingNumber,MOMPARTSDRAWINGNAME partsDrawingName from DGMOMPTDGMOMGLCLFSCGL where HASDELETED = '0' and MOMJOBNUMBER like '%" + jobNumber + "%' and MOMPARTSDRAWINGNUMBER like '%" + partsDrawingNumber + "%'";
                if (StringUtils.isNotBlank(partsDrawingName)) {
                    sql += " and MOMPARTSDRAWINGNAME like '%" + partsDrawingName + "%' ";
                }
                return sqlQuery(sql, new BaseConvertToList<JobNumberTree>() {
                });
            }
        });
    }

    @Override
    public void wlqtjl(List<Wlqtjl> wlqtjls) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                batchSave(wlqtjls, NameSpaceEnum.Wlqtjl);
            }
        });
    }

    @Override
    public void bzjgnlGx(List<BzjgnlPx> bzjgnlPxes) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String bzIds = bzjgnlPxes.stream().map(BzjgnlPx::getBzjgnlpzId).distinct().map(x -> "'" + x + "'").collect(Collectors.joining(","));
                String sql = "delete from DGMOMPTJGNLGX where BZJGNLPZID in (%s)";
                sqlExecute(String.format(sql, bzIds));
                batchSave(bzjgnlPxes, NameSpaceEnum.JgNlGx);
            }
        });
    }

    @Override
    public void bzJgNlPz(List<BzJgNlPzEntity> bzJgNlPzEntities) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                batchSave(bzJgNlPzEntities, NameSpaceEnum.BzJgNlPz);
            }
        });
    }

    @Override
    public List<WlqtVo> wlqtjl(String drawing) {
        return beginBefSessionWithTransaction(new CallBackReturn<List<WlqtVo>>() {
            @Override
            public List<WlqtVo> execute() {
                String sql = "WITH latest_hz AS (\n" +
                        "    SELECT hz.*\n" +
                        "    FROM (\n" +
                        "             SELECT h.*,\n" +
                        "                    ROW_NUMBER() OVER (\n" +
                        "                        PARTITION BY h.BJTH, NVL(h.FILENAME, ' ')\n" +
                        "                        ORDER BY TO_NUMBER(REGEXP_SUBSTR(h.CRAFTCARDREVISIONNUMBER, '^[0-9]+')) DESC NULLS LAST,\n" +
                        "                            h.MOMCREATEEDIT_CREATEDON DESC NULLS LAST\n" +
                        "                        ) AS rn\n" +
                        "             FROM DGMOMPTDGMOMGLLJJNPLMCLHZB h\n" +
                        "             WHERE h.MOMDATASTATE = '0'\n" +
                        "         ) hz\n" +
                        "    WHERE hz.rn = 1\n" +
                        "),\n" +
                        "     demand_raw AS (\n" +
                        "         SELECT\n" +
                        "             hz.BJTH,\n" +
                        "             hz.PARTNAME,\n" +
                        "             mx.MDMUMBER,\n" +
                        "             mx.MATERIELNAME,\n" +
                        "             mx.MATERIELSIZE,\n" +
                        "             mx.CLPH,\n" +
                        "             TO_NUMBER(REGEXP_SUBSTR(mx.CONSUMPTIONQUOTA, '^[0-9.]+')) AS qty_primary,\n" +
                        "             TO_NUMBER(REGEXP_SUBSTR(mx.CONSUMPTIONQUOTA, '\\(([0-9.]+)\\)', 1, 1, NULL, 1)) AS qty_secondary,\n" +
                        "             TRIM(REGEXP_SUBSTR(mx.UNIT, '^[^(]+')) AS unit_primary,\n" +
                        "             TRIM(REGEXP_SUBSTR(mx.UNIT, '\\(([^)]+)\\)', 1, 1, NULL, 1)) AS unit_secondary,\n" +
                        "             REGEXP_SUBSTR(mx.CLPH, '[^ -]+$', 1, 1) AS grade_token,\n" +
                        "             UPPER(REPLACE(REPLACE(REPLACE(mx.MATERIELSIZE, 'Φ', ''), 'φ', ''), '×', 'X')) AS size_token\n" +
                        "         FROM latest_hz hz\n" +
                        "                  JOIN DGMOMPTDGMOMGLNPLMCLHZMXB mx\n" +
                        "                       ON mx.PARENTID = hz.ID\n" +
                        "                           AND mx.MOMDATASTATE = '0'\n" +
                        "         WHERE hz.BJTH = '" + drawing + "'" +
                        "     ),\n" +
                        "     demand AS (\n" +
                        "         SELECT\n" +
                        "             BJTH,\n" +
                        "             MAX(PARTNAME) AS PARTNAME,\n" +
                        "             MDMUMBER,\n" +
                        "             MATERIELNAME,\n" +
                        "             MATERIELSIZE,\n" +
                        "             CLPH,\n" +
                        "             unit_primary,\n" +
                        "             unit_secondary,\n" +
                        "             grade_token,\n" +
                        "             size_token,\n" +
                        "             SUM(qty_primary)   AS demand_qty_primary,\n" +
                        "             SUM(qty_secondary) AS demand_qty_secondary\n" +
                        "         FROM demand_raw\n" +
                        "         GROUP BY BJTH, MDMUMBER, MATERIELNAME, MATERIELSIZE, CLPH,\n" +
                        "                  unit_primary, unit_secondary, grade_token, size_token\n" +
                        "     ),\n" +
                        "     wms_inv AS (\n" +
                        "         SELECT\n" +
                        "             w.SKU,\n" +
                        "             w.WLMS,\n" +
                        "             w.CKID,\n" +
                        "             w.CKMC,\n" +
                        "             w.KWID,\n" +
                        "             w.GLDW,\n" +
                        "             TO_NUMBER(w.KYSL) AS kysl,\n" +
                        "             UPPER(REPLACE(REPLACE(REPLACE(w.WLMS, 'Φ', ''), 'φ', ''), '×', 'X')) AS wlms_norm,\n" +
                        "             CASE\n" +
                        "                 WHEN w.CKMC LIKE '%德阳%' THEN '德阳'\n" +
                        "                 WHEN w.CKMC LIKE '%自贡%' THEN '自贡'\n" +
                        "                 ELSE NULL\n" +
                        "                 END AS region_name\n" +
                        "         FROM DWR_WMS_INV_WMS_QUERY  w\n" +
                        "         WHERE w.CKMC LIKE '%德阳%'\n" +
                        "            OR w.CKMC LIKE '%自贡%'\n" +
                        "     ),\n" +
                        "     inv_agg AS (\n" +
                        "         SELECT\n" +
                        "             d.BJTH,\n" +
                        "             d.PARTNAME,\n" +
                        "             d.MDMUMBER,\n" +
                        "             d.MATERIELNAME,\n" +
                        "             d.MATERIELSIZE,\n" +
                        "             d.CLPH,\n" +
                        "             d.unit_primary,\n" +
                        "             d.unit_secondary,\n" +
                        "             d.grade_token,\n" +
                        "             d.size_token,\n" +
                        "             d.demand_qty_primary,\n" +
                        "             d.demand_qty_secondary,\n" +
                        "             SUM(\n" +
                        "                     CASE\n" +
                        "                         WHEN w.region_name = '德阳'\n" +
                        "                             AND (\n" +
                        "                                          UPPER(w.GLDW) = UPPER(d.unit_primary)\n" +
                        "                                      OR (UPPER(d.unit_primary) IN ('M', '米') AND UPPER(w.GLDW) = 'M')\n" +
                        "                                      OR (UPPER(d.unit_primary) IN ('件', '个') AND UPPER(w.GLDW) IN ('件', '个'))\n" +
                        "                                  )\n" +
                        "                             THEN w.kysl ELSE 0\n" +
                        "                         END\n" +
                        "                 ) AS dy_inv_primary,\n" +
                        "             SUM(CASE WHEN w.region_name = '德阳' AND UPPER(w.GLDW) = 'KG' THEN w.kysl ELSE 0 END) AS dy_inv_kg,\n" +
                        "             SUM(\n" +
                        "                     CASE\n" +
                        "                         WHEN w.region_name = '自贡'\n" +
                        "                             AND (\n" +
                        "                                          UPPER(w.GLDW) = UPPER(d.unit_primary)\n" +
                        "                                      OR (UPPER(d.unit_primary) IN ('M', '米') AND UPPER(w.GLDW) = 'M')\n" +
                        "                                      OR (UPPER(d.unit_primary) IN ('件', '个') AND UPPER(w.GLDW) IN ('件', '个'))\n" +
                        "                                  )\n" +
                        "                             THEN w.kysl ELSE 0\n" +
                        "                         END\n" +
                        "                 ) AS zg_inv_primary,\n" +
                        "             SUM(CASE WHEN w.region_name = '自贡' AND UPPER(w.GLDW) = 'KG' THEN w.kysl ELSE 0 END) AS zg_inv_kg\n" +
                        "         FROM demand d\n" +
                        "                  LEFT JOIN wms_inv w\n" +
                        "                            ON d.grade_token IS NOT NULL\n" +
                        "                                AND d.size_token IS NOT NULL\n" +
                        "                                AND INSTR(w.wlms_norm, UPPER(d.grade_token)) > 0\n" +
                        "                                AND INSTR(w.wlms_norm, d.size_token) > 0\n" +
                        "         GROUP BY d.BJTH, d.PARTNAME, d.MDMUMBER, d.MATERIELNAME, d.MATERIELSIZE, d.CLPH,\n" +
                        "                  d.unit_primary, d.unit_secondary, d.grade_token, d.size_token,\n" +
                        "                  d.demand_qty_primary, d.demand_qty_secondary\n" +
                        "     ),\n" +
                        "     kit_eval AS (\n" +
                        "         SELECT\n" +
                        "             a.*,\n" +
                        "             NVL(a.dy_inv_primary, 0) + NVL(a.zg_inv_primary, 0) AS total_inv_primary,\n" +
                        "             NVL(a.dy_inv_kg, 0) + NVL(a.zg_inv_kg, 0) AS total_inv_kg\n" +
                        "         FROM inv_agg a\n" +
                        "     )\n" +
                        "SELECT\n" +
                        "    BJTH              AS drawing,\n" +
                        "    PARTNAME          AS drawingName,\n" +
                        "    MDMUMBER          AS wlbm,\n" +
                        "    MATERIELNAME      AS wlbmMc,\n" +
                        "    MATERIELSIZE      AS ggxh,\n" +
                        "    CLPH              AS czph,\n" +
                        "    to_char(demand_qty_primary,'FM999999990.099')   AS yql2,\n" +
                        "    unit_primary         AS dw2,\n" +
                        "    to_char(demand_qty_secondary,'FM999999990.099') AS yql,\n" +
                        "    unit_secondary       AS dw,\n" +
                        "    to_char(NVL(total_inv_primary, 0),'FM999999990.099') AS kcl2,\n" +
                        "    to_char(NVL(total_inv_kg, 0),'FM999999990.099')     AS kcl,\n" +
                        "    CASE\n" +
                        "        WHEN UPPER(unit_primary) IN ('M', '米', '件', '个')\n" +
                        "            AND NVL(total_inv_primary, 0) >= NVL(demand_qty_primary, 0) THEN '齐套'\n" +
                        "        WHEN demand_qty_secondary IS NOT NULL\n" +
                        "            AND NVL(total_inv_kg, 0) >= NVL(demand_qty_secondary, 0) THEN '齐套'\n" +
                        "        WHEN demand_qty_secondary IS NULL\n" +
                        "            AND UPPER(unit_primary) IN ('KG', '千克', '公斤')\n" +
                        "            AND NVL(total_inv_kg, 0) >= NVL(demand_qty_primary, 0) THEN '齐套'\n" +
                        "        ELSE '缺料'\n" +
                        "        END AS qtzt\n" +
                        "FROM kit_eval\n" +
                        "ORDER BY qtzt, MATERIELNAME, MATERIELSIZE, CLPH";
                List<WlqtVo> forList = new ArrayList<>();
                try (Connection connection = JDBCUtils.getConnection("")) {
                    forList = JDBCUtils.getForList(connection, WlqtVo.class, sql);
                    if (CollectionUtils.isEmpty(forList)) {
                        return forList;
                    }
                    for (WlqtVo ljqt : forList) {
                        String d = ljqt.getDrawing();
                        String wlbm = ljqt.getWlbm();
                        Wlqtjl wlqtjl = getOneByEntityFilter(NameSpaceEnum.Wlqtjl, getEntityFilter(Arrays.asList("drawing", "wlbm"), Arrays.asList(d, wlbm)), new BaseConverter<Wlqtjl>() {
                        });
                        PlanOrder planOrder = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momPartsDrawingNumber", "hasDeleted"), Arrays.asList(drawing, "0")), new BaseConverter<PlanOrder>() {
                        });
                        ljqt.setWlqtjl(wlqtjl);
                        ljqt.setCjyqsj(planOrder.getWorkshopDueDate());
                        ljqt.setSpjhsj(planOrder.getMonthlyProduct());
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                return forList;
            }
        });
    }

    @Override
    public List<BzJgNlGxPzVo> bzjgnlTree(BzJgNlPzDto bzJgNlPzDto) {
        return beginBefSession(new CallBackReturn<List<BzJgNlGxPzVo>>() {
            @Override
            public List<BzJgNlGxPzVo> execute() {
                String sql = "select id, bzid, bzmc, cj, gxmc, jgnlmc, parentid from DGMOMPTBZJGNLPZ where 1=1";
                String bzmc = bzJgNlPzDto.getBzmc();
                String jgnlmc = bzJgNlPzDto.getJgnlmc();
                String gxmc = bzJgNlPzDto.getGxmc();
                if (StringUtils.isNotBlank(bzmc)) {
                    sql += " and BZMC like '%" + bzmc + "%' ";
                }
                if (StringUtils.isNotBlank(jgnlmc)) {
                    sql += " and JGNLMC like '%" + jgnlmc + "%' ";
                }
                if (StringUtils.isNotBlank(gxmc)) {
                    sql += " and GXMC like '%" + gxmc + "%' ";
                }
                List<BzJgNlGxPzVo> bzJgNlGxPzVos = sqlQuery(sql, new BaseConvertToList<BzJgNlGxPzVo>() {
                });
                return buildTree(bzJgNlGxPzVos);
            }

        });
    }

    @Override
    public SkillMatrixQueryVo bzjgnlMatrix(String jgnlpzId) {
        return beginBefSession(new CallBackReturn<SkillMatrixQueryVo>() {
            @Override
            public SkillMatrixQueryVo execute() {
                SkillMatrixQueryVo skillMatrixQueryVo = new SkillMatrixQueryVo();
                checkExistById(jgnlpzId, NameSpaceEnum.BzJgNlPz);
                BzJgNlPzEntity bzJgNlPzEntity = getById(jgnlpzId, NameSpaceEnum.BzJgNlPz, new BaseConverter<BzJgNlPzEntity>() {
                });
                String bzId = bzJgNlPzEntity.getBzId();
                if (StringUtils.isBlank(bzId)) {
                    return skillMatrixQueryVo;
                }
                String bzIds = Stream.of(bzId.split(",")).map(x -> "'" + x + "'").collect(Collectors.joining(","));
                String uSql = "select u.CODE empCode, u.NAME_CHS empName,g.id bzId,g.MOMTEAMNAME bzmc from DGMOMPTDGMOMGLHQYBZGL g,DGMOMPTABOUTUSERS a,GspUser u where g.id = a.PARENTID and a.MOMEMPLOYEEID = u.id and (g.MOMDATASTATE = '0' or g.MOMDATASTATE is null) and (a.MomDataState <> '1' OR a.MomDataState IS NULL) and g.id in (%s)";
                String sql = "SELECT id, bzid, bzmc, cj, gxmc, jgnlmc, parentid FROM DGMOMPTBZJGNLPZ START WITH id = '" + jgnlpzId + "' CONNECT BY PRIOR id = parentid";
                List<BzJgNlGxPzVo> bzJgNlGxPzVos = new ArrayList<>();
                try (Connection connection = JDBCUtils.getConnection("")) {
                    bzJgNlGxPzVos = JDBCUtils.getForList(connection, BzJgNlGxPzVo.class, sql);
                    if (CollectionUtils.isEmpty(bzJgNlGxPzVos)) {
                        return skillMatrixQueryVo;
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }

                List<EmpSkillRowVo> empSkillRowVos = sqlQuery(String.format(uSql, bzIds), new BaseConvertToList<EmpSkillRowVo>() {
                });

                skillMatrixQueryVo.setHeaders(buildTree(bzJgNlGxPzVos));

                LinkedHashMap<String, EmpSkillRowVo> empMap = empSkillRowVos.stream()
                        .collect(Collectors.toMap(
                                EmpSkillRowVo::getEmpCode,
                                vo -> vo,
                                (existing, replacement) -> existing,
                                LinkedHashMap::new
                        ));
                String scoreSql = "select id id, bzid bzId, empcode empCode, empname empName, pzid pzId, skilllevel skillLevel from DGMOMPTEMPLOYEESKILL  where BZID in (%s)";
                List<EmpSkill> empSkills = sqlQuery(String.format(scoreSql, bzIds), new BaseConvertToList<EmpSkill>() {
                });
                for (EmpSkill score : empSkills) {
                    String empCode = score.getEmpCode();
                    String pzId = score.getPzId();
                    String skillLevel = score.getSkillLevel();
                    EmpSkillRowVo rowVo = empMap.get(empCode);
                    if (rowVo != null) {
                        if (rowVo.getSkills() == null) {
                            rowVo.setSkills(new HashMap<>());
                        }
                        rowVo.getSkills().put(pzId, skillLevel);
                    }
                }
                skillMatrixQueryVo.setRows(new ArrayList<>(empMap.values()));
                return skillMatrixQueryVo;
            }
        });
    }

    @Override
    public void saveMatrix(List<EmpSkillSaveDto> saveList) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String empCodes = saveList.stream()
                        .map(x -> "'" + x.getEmpCode() + "'")
                        .collect(Collectors.joining(","));
                String bzIds = saveList.stream()
                        .map(x -> "'" + x.getBzId() + "'")
                        .collect(Collectors.joining(","));
                if (StringUtils.isEmpty(empCodes)) {
                    throw new RuntimeException("参数有误.");
                }
                String delsql = "delete from DGMOMPTEMPLOYEESKILL where BZID in (%s) and EMPCODE in (%s)";
                sqlExecute(String.format(delsql, bzIds, empCodes));

                List<EmpSkill> insertList = new ArrayList<>();
                List<EmpSkillLog> insertListLog = new ArrayList<>();
                for (EmpSkillSaveDto emp : saveList) {
                    String empCode = emp.getEmpCode();
                    String empName = emp.getEmpName();
                    String bzId = emp.getBzId();
                    Map<String, String> skills = emp.getSkills();

                    for (Map.Entry<String, String> entry : skills.entrySet()) {
                        String pzId = entry.getKey();
                        String level = entry.getValue();
                        if (level != null && !"".equals(level.trim())) {
                            String[] levelArr = level.split(",");
                            int length = levelArr.length;
                            EmpSkill po = new EmpSkill();
                            po.setBzId(bzId);
                            po.setEmpCode(empCode);
                            po.setEmpName(empName);
                            po.setPzId(pzId);
                            po.setSkillLevel(levelArr[0]);
                            insertList.add(po);

                            EmpSkillLog empSkillLog = new EmpSkillLog();
                            empSkillLog.setSourceSkillLevel(length > 1 ? levelArr[1] : "");
                            empSkillLog.setCurSkillLevel(level);
                            empSkillLog.setEmpCode(empCode);
                            empSkillLog.setBzId(bzId);
                            empSkillLog.setPzId(pzId);
                            insertListLog.add(empSkillLog);
                        }
                    }
                }
                batchSave(insertListLog, NameSpaceEnum.EmployeeSkillLog);
                batchSave(insertList, NameSpaceEnum.EmployeeSkill);
            }
        });
    }

    private List<BzJgNlGxPzVo> buildTree(List<BzJgNlGxPzVo> allList) {
        List<BzJgNlGxPzVo> roots = new ArrayList<>();
        Map<String, BzJgNlGxPzVo> nodeMap = new LinkedHashMap<>();
        for (BzJgNlGxPzVo vo : allList) {
            vo.setChildren(new ArrayList<>());
            nodeMap.put(vo.getId(), vo);
        }

        for (BzJgNlGxPzVo vo : allList) {
            String parentId = vo.getParentId();
            if (StringUtils.isBlank(parentId)) {
                roots.add(vo);
            } else {
                BzJgNlGxPzVo parentVo = nodeMap.get(parentId);
                if (Objects.nonNull(parentVo)) {
                    parentVo.getChildren().add(vo);
                }
            }
        }

        return roots;
    }

    public Map<String, List<PlanOrder>> groupByIdAndSort(List<PlanOrder> allOrders) {

        // 1. 提取“基础图号”的辅助函数（94FS410.01MX -> 94FS410MX）
        // 假设图号格式固定，或者通过正则提取点号前的部分
        java.util.function.Function<PlanOrder, String> getBaseNum = order -> {
            String num = order.getMomPartsDrawingNumber();
            return num.contains(".") ? num.split("\\.")[0] + "MX" : num;
        };

        // 2. 建立 基础图号 -> 顶层ID 的映射
        // 遍历一遍，找到那些不带点的对象，取其 ID
        Map<String, String> baseNumToIdMap = allOrders.stream()
                .filter(o -> !o.getMomPartsDrawingNumber().contains("."))
                .collect(Collectors.toMap(getBaseNum, PlanOrder::getId, (existing, replacement) -> existing));

        // 3. 执行核心排序逻辑
        List<PlanOrder> sortedList = allOrders.stream()
                .sorted((o1, o2) -> {
                    String s1 = o1.getMomPartsDrawingNumber();
                    String s2 = o2.getMomPartsDrawingNumber();
                    String b1 = getBaseNum.apply(o1);
                    String b2 = getBaseNum.apply(o2);

                    // 组间按基础图号排序
                    if (!b1.equals(b2)) return b1.compareTo(b2);

                    // 组内排序：顶层在前
                    if (!s1.contains(".")) return -1;
                    if (!s2.contains(".")) return 1;

                    // 子集按字典序（.01, .02...）
                    return s1.compareTo(s2);
                })
                .collect(Collectors.toList());

        // 4. 按顶层 ID 进行最终分组
        return sortedList.stream().collect(Collectors.groupingBy(
                order -> {
                    String base = getBaseNum.apply(order);
                    // 返回该组顶层的 ID，如果没有找到顶层（数据异常情况），降级使用基础图号
                    return baseNumToIdMap.getOrDefault(base, "UNKNOWN_" + base);
                },
                LinkedHashMap::new,
                Collectors.toList()
        ));
    }
}
