package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums.QcReportType;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums.QcTaskTypeRecord;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums.TaskCycle;
import io.iec.edp.caf.boot.context.CAFContext;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.text.ParseException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: WeldQcTaskServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:40
 */
public class InspectTaskServiceImpl extends BaseService implements InspectTaskService {
    private String deleteQcReportRecordByQcRelationId = "delete from " + NameSpaceEnum.QcReportRecord + "." + NameSpaceEnum.QcReportRecord + " where reportSourceId in (@reportSourceId) and reportType = @reportType and qcTaskType = @qcTaskType";
    private String deleteQcTypeInResultsByQcRelationId = "delete from " + NameSpaceEnum.QcTypeInResult + "." + NameSpaceEnum.QcTypeInResult + " where qcRelationId in (@qcRelationIds)";

    @Override
    public void configAdd(InspectTaskConfig inspectTaskConfig) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkParam(inspectTaskConfig);
                if (StringUtils.isNotEmpty(inspectTaskConfig.getId())) {
                    throw new RuntimeException("参数id有误!");
                }
                checkParamExist(inspectTaskConfig);
                String firstTaskTimeStr = inspectTaskConfig.getFirstTaskTimeStr();
                try {
                    Date date = DateUtils.parseDate(firstTaskTimeStr, "yyyy-MM-dd HH:mm:ss");
                    inspectTaskConfig.setFirstTaskTime(date);
                } catch (ParseException e) {
                    throw new RuntimeException(e);
                }
                inspectTaskConfig.setId(null);
                inspectTaskConfig.setMomWorkshopId(inspectTaskConfig.getWorkshopId());
                save(inspectTaskConfig);
            }
        });
    }

    @Override
    public void inspectTaskAdd(InspectTaskConfig inspectTaskConfig) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                InspectTaskConfig inspectTaskConfigFromDb = checkInspectTaskConfig(inspectTaskConfig);
                InspectTask inspectTask = new InspectTask();
                BeanUtils.copyProperties(inspectTaskConfigFromDb, inspectTask);
                inspectTask.setGenerateTime(new Date());
                inspectTask.setId(null);
                inspectTask.setInspectConfigId(inspectTaskConfigFromDb.getId());
                inspectTask.setMomWorkshopId(inspectTaskConfigFromDb.getWorkshopId());
                save(inspectTask, NameSpaceEnum.InspectTask);
            }
        });
    }

    private void setFirstTaskTime(InspectTaskConfig inspectTaskConfigFromDb, InspectTaskConfig inspectTaskConfig) {
        String firstTaskTimeStr = inspectTaskConfig.getFirstTaskTimeStr();
        try {
            Date date = DateUtils.parseDate(firstTaskTimeStr, "yyyy-MM-dd HH:mm:ss");
            inspectTaskConfigFromDb.setFirstTaskTime(date);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void configUpdate(InspectTaskConfig inspectTaskConfig) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkParam(inspectTaskConfig);
                InspectTaskConfig inspectTaskConfigFromDb = checkInspectTaskConfig(inspectTaskConfig);
                BeanUtils.copyProperties(inspectTaskConfig, inspectTaskConfigFromDb);
                setFirstTaskTime(inspectTaskConfigFromDb, inspectTaskConfig);

                save(inspectTaskConfigFromDb);
            }
        });
    }


    @Override
    public void typeIn(QcReportDto qcReportDto, String upsert) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                boolean report = "insert".equals(upsert);
                String id = qcReportDto.getId();
                InspectTask inspectTask = checkInspectTask(id);
                List<String> reportWorkerIds = qcReportDto.getReportWorkerIds();
                if (CollectionUtils.isEmpty(reportWorkerIds)) {
                    throw new RuntimeException("reportWorkerIds参数为空!");
                }
                List<String> ids = Arrays.asList(id);
                handleQcReportRecord(reportWorkerIds, ids, QcTaskTypeRecord.INSPECT, QcReportType.InspectTypeIn);
                handelQcTypeInResults(report, ids, qcReportDto);
                if (report) {
                    inspectTask.setReporter(getUserNamesByIds(reportWorkerIds));
                    inspectTask.setReportTime(new Date());
                } else {
                    inspectTask.setReportUpdater(getUserNamesByIds(reportWorkerIds));
                    inspectTask.setReportUpdateTime(new Date());
                }

                String batchOrderId = qcReportDto.getBatchOrderId();
                if (StringUtils.isNotEmpty(batchOrderId)) {
                    BatchOrder batchOrder = getBatchOrderByCboId(batchOrderId);
                    inspectTask.setJobNumber(batchOrder.getJobNumber());
                    inspectTask.setPartsDrawingNumber(batchOrder.getPartsDrawingNumber());
                    inspectTask.setComponentDrawingNumber(batchOrder.getComponentDrawingNumber());
                    inspectTask.setMrl(qcReportDto.getMrl());
                } else {
                    inspectTask.setJobNumber(qcReportDto.getJobNumber());
                    inspectTask.setPartsDrawingNumber(qcReportDto.getPartsDrawingNumber());
                    inspectTask.setComponentDrawingNumber(qcReportDto.getComponentDrawingNumber());
                    inspectTask.setMrl(qcReportDto.getMrl());
                }
                String hasCheckItems = qcReportDto.getHasCheckItems();
                if (StringUtils.isNotBlank(hasCheckItems)) {
                    inspectTask.setHasCheckItems(hasCheckItems);
                }
                Date beginDate = qcReportDto.getBeginDate();
                beginDate = beginDate == null ? beginDate : new Date(beginDate.getTime() - 8 * 60 * 60 * 1000);
                Date endDate = qcReportDto.getEndDate();
                endDate = endDate == null ? endDate : new Date(endDate.getTime() - 8 * 60 * 60 * 1000);
                inspectTask.setBeginDate(beginDate);
                inspectTask.setEndDate(endDate);


                String momWorkshopId = inspectTask.getMomWorkshopId();
                IEntityData workshopData = getById(momWorkshopId, NameSpaceEnum.GCJMSYMGCGL);
                String fsn = (String) workshopData.getValue("MomFactoryShortName");
                inspectTask.setTaskStatus("1");
                if (!"104".equals(fsn)) {
                }
                inspectTask.setQualified(qcReportDto.getQualified());
                save(inspectTask, NameSpaceEnum.InspectTask);
            }
        });
    }

    @Override
    public void exceptionTypeIn(List<QcExceptionReportDto> qcExceptionReportDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (QcExceptionReportDto qcExceptionReportDto : qcExceptionReportDtos) {
                    String id = qcExceptionReportDto.getId();
                    InspectTask inspectTask = checkInspectTask(id);
                    String overdueStatus = inspectTask.getOverdueStatus();
                    inspectTask.setExceptionInfo(qcExceptionReportDto.getExceptionInfo());
                    inspectTask.setTaskStatus("1");
                    inspectTask.setReporter(getUserNamesByIds(Arrays.asList(CAFContext.current.getUserId())));
                    inspectTask.setReportTime(new Date());
                    save(inspectTask, NameSpaceEnum.InspectTask);
                }
            }
        });
    }

    @Override
    public List<String> jobNumber() {
        return beginBefSession(new CallBackReturn<List<String>>() {
            @Override
            public List<String> execute() {
                List<String> jobNumbers = new ArrayList<>();
                String bql = "select distinct co.JOBNUMBER jobNumber from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo where co.id = cbo.COMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = '0') and cbo.id not in (select it.BATCHORDERID from InspectTask.InspectTask it  where it.BATCHORDERID is not null)";
                List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(bql, Arrays.asList(NameSpaceEnum.componentOrder.getMetaId(), NameSpaceEnum.componentBatchOrder.getMetaId(), NameSpaceEnum.InspectTask.getMetaId()));
                if (!CollectionUtils.isEmpty(resultRows)) {
                    for (DynamicResultRow resultRow : resultRows) {
                        String jobNumber = (String) resultRow.get("jobNumber");
                        jobNumbers.add(jobNumber);
                    }
                }
                return jobNumbers;
            }
        });
    }

    @Override
    public List<String> partDrawingNumber(String jobNumber) {
        return beginBefSession(new CallBackReturn<List<String>>() {
            @Override
            public List<String> execute() {
                List<String> partDrawingNumbers = new ArrayList<>();
                String bql = "select distinct co.partsDrawingNumber partsDrawingNumber from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo where co.id = cbo.COMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = '0') and cbo.id not in (select it.BATCHORDERID from InspectTask.InspectTask it where it.BATCHORDERID is not null)";
                bql += " and co.JOBNUMBER = '" + jobNumber + "' ";
                List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(bql, Arrays.asList(NameSpaceEnum.componentOrder.getMetaId(), NameSpaceEnum.componentBatchOrder.getMetaId(), NameSpaceEnum.InspectTask.getMetaId()));
                if (!CollectionUtils.isEmpty(resultRows)) {
                    for (DynamicResultRow resultRow : resultRows) {
                        String partDrawingNumber = (String) resultRow.get("partsDrawingNumber");
                        partDrawingNumbers.add(partDrawingNumber);
                    }
                }
                return partDrawingNumbers;
            }
        });
    }

    @Override
    public List<String> componentDrawingNumber(String jobNumber, String partDrawingNumber) {
        return beginBefSession(new CallBackReturn<List<String>>() {
            @Override
            public List<String> execute() {
                List<String> componentDrawingNumbers = getComponentDrawingNumbers(jobNumber, partDrawingNumber);
                return componentDrawingNumbers;
            }
        });
    }

    @NotNull
    public List<String> getComponentDrawingNumbers(String jobNumber, String partDrawingNumber) {
        List<String> componentDrawingNumbers = new ArrayList<>();
        String bql = "select distinct co.componentDrawingNumber componentDrawingNumber,cbo.BATCHNO batchNo from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo where co.id = cbo.COMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = '0') and cbo.id not in (select it.BATCHORDERID from InspectTask.InspectTask it where it.BATCHORDERID is not null)";
        bql += " and co.JOBNUMBER = '" + jobNumber + "' ";
        bql += " and co.partsDrawingNumber = '" + partDrawingNumber + "' ";
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(bql, Arrays.asList(NameSpaceEnum.componentOrder.getMetaId(), NameSpaceEnum.componentBatchOrder.getMetaId(), NameSpaceEnum.InspectTask.getMetaId()));
        if (!CollectionUtils.isEmpty(resultRows)) {
            for (DynamicResultRow resultRow : resultRows) {
                String componentDrawingNumber = (String) resultRow.get("componentDrawingNumber");
                if (resultRow.get("batchNo") != null) {
                    String batchNo = (String) resultRow.get("batchNo");
                    componentDrawingNumber += " " + batchNo;
                }
                componentDrawingNumbers.add(componentDrawingNumber);
            }
        }
        return componentDrawingNumbers;
    }

    @Override
    public BatchOrderVo componentDrawingNumberNew(String jobNumber, String partDrawingNumber) {
        return beginBefSession(new CallBackReturn<BatchOrderVo>() {
            @Override
            public BatchOrderVo execute() {
                BatchOrderVo batchOrderVo = new BatchOrderVo();
                batchOrderVo.setComponentDrawingNumbers(getComponentDrawingNumbers(jobNumber, partDrawingNumber));
                BatchOrder batchOrder = new BatchOrder();
                batchOrder.setJobNumber(jobNumber);
                batchOrder.setPartsDrawingNumber(partDrawingNumber);
                List<BatchOrder> batchOrders = getBatchOrders(batchOrder);

                TreeSet<BatchOrder> distinctBatchOrder = new TreeSet<>(Comparator.comparing(s -> {
                    return StringUtils.isNotEmpty(s.getMaterial()) ? s.getMaterial() : "" + "-" + (StringUtils.isNotEmpty(s.getSpec()) ? s.getSpec() : "");
                }));
                for (BatchOrder bo : batchOrders) {
                    distinctBatchOrder.add(bo);
                }

                batchOrderVo.setBatchOrders(new ArrayList<>(distinctBatchOrder));
                return batchOrderVo;
            }

        });
    }

    @Override
    public BatchOrder queryBatchOrder(BatchOrder batchOrder) {
        return beginBefSession(new CallBackReturn<BatchOrder>() {
            @Override
            public BatchOrder execute() {
                return getBatchOrder(batchOrder);
            }
        });
    }

    @Nullable
    public BatchOrder getBatchOrder(BatchOrder batchOrder) {
        List<BatchOrder> batchOrders = getBatchOrders(batchOrder);
        Optional<BatchOrder> op = batchOrders.stream().filter(bo -> StringUtils.isNotEmpty(bo.getLeftChamfer()) || StringUtils.isNotEmpty(bo.getRightChamfer()) || StringUtils.isNotEmpty(bo.getLeftPolish()) || StringUtils.isNotEmpty(bo.getRightPolish()) || StringUtils.isNotEmpty(bo.getLeftInsideBoring()) || StringUtils.isNotEmpty(bo.getRightInsideBoring())).findAny();
        return op.isPresent() ? op.get() : batchOrders.get(0);
    }

    @NotNull
    public List<BatchOrder> getBatchOrders(BatchOrder batchOrder) {
        String componentDrawingNumber = batchOrder.getComponentDrawingNumber();
        String bql = "select distinct cbo.id id,CONCAT('φ',comp.DIAMETER , '×' , comp.WALLTHICK) spec,co.COMPONENTDRAWINGNAME componentDrawingName,co.jobNumber jobNumber,co.partsDrawingNumber partsDrawingNumber,co.componentDrawingNumber componentDrawingNumber,cbo.batchNo batchNo,bzcomp.MOMMATERIAL material,comp.BENDREGION bendContent,comp.Diameter outDiameter,comp.WallThick wallThickness,cbo.leftPolish leftPolish,cbo.leftChamfer leftChamfer,cbo.leftInsideBoring leftInsideBoring,cbo.rightPolish rightPolish,cbo.rightChamfer rightChamfer,cbo.rightInsideBoring rightInsideBoring from componentOrder.componentOrder co left join componentBatchOrder.componentBatchOrder cbo on co.id = cbo.COMPONENTORDERID left join DgFgmComponent.DgFgmComponent comp on co.COMPONENTGID = comp.id left join DgFgmBzComponent.DgFgmBzComponent bzcomp on co.MATERIALID = bzcomp.id where (co.HASDELETED is null or co.HASDELETED = '0') and co.JOBNUMBER = @jobNumber and co.PARTSDRAWINGNUMBER = @partsDrawingNumber and cbo.id is not null and bzcomp.MOMMATERIAL is not null and bzcomp.MOMMATERIAL <> '装配件' and bzcomp.MOMMATERIAL <> '空' ";
        List<String> fields = null;
        List<String> values = null;
        if (StringUtils.isEmpty(componentDrawingNumber)) {
            fields = Arrays.asList("jobNumber", "partsDrawingNumber");
            values = Arrays.asList(batchOrder.getJobNumber(), batchOrder.getPartsDrawingNumber());
        } else {
            String[] componentDrawingNumberAndBatchNo = componentDrawingNumber.split(" ");
            bql += " and co.COMPONENTDRAWINGNUMBER = @componentDrawingNumber and cbo.BATCHNO = @batchNo  ";
            fields = Arrays.asList("jobNumber", "partsDrawingNumber", "componentDrawingNumber", "batchNo");
            values = Arrays.asList(batchOrder.getJobNumber(), batchOrder.getPartsDrawingNumber(), componentDrawingNumberAndBatchNo[0], componentDrawingNumberAndBatchNo[1]);
        }
        List<BatchOrder> batchOrders = bqlQuery(bql, Arrays.asList(NameSpaceEnum.DgFgmBzComponent, NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.DgFgmComponent), new BaseConvertToList<BatchOrder>() {
        }, fields, values);
        if (batchOrders.isEmpty()) {
            throw new RuntimeException("查询不到零件分批订单.");
        }
        return batchOrders;
    }

    @Nullable
    public BatchOrder getBatchOrderByCboId(String cboId) {
        String bql = "select cbo.id id,co.jobNumber jobNumber,co.partsDrawingNumber partsDrawingNumber,co.componentDrawingNumber componentDrawingNumber,cbo.batchNo batchNo from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo where co.id = cbo.COMPONENTORDERID and (co.HASDELETED is null or co.HASDELETED = '0') and cbo.id = @cboId";
        List<BatchOrder> batchOrders = bqlQuery(bql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder), new BaseConvertToList<BatchOrder>() {
        }, Arrays.asList("cboId"), Arrays.asList(cboId));
        if (batchOrders.size() != 1) {
            throw new RuntimeException(String.format("通过cboId[%s],查询不到或查出多个零件分批订单.", cboId));
        }
        return batchOrders.isEmpty() ? null : batchOrders.get(0);
    }

    private void checkParam(InspectTaskConfig inspectTaskConfig) {
        if (StringUtils.isAnyEmpty(inspectTaskConfig.getCycle(), inspectTaskConfig.getDataTemplateId(), inspectTaskConfig.getDataTemplateName(), inspectTaskConfig.getFormTemplateName(), inspectTaskConfig.getFormTemplateId(), inspectTaskConfig.getName(), inspectTaskConfig.getProcessName(), inspectTaskConfig.getWorkshopName(), inspectTaskConfig.getWorkshopId())) {
            throw new RuntimeException("参数有误!");
        }

        if (inspectTaskConfig.getFrequency() == null || inspectTaskConfig.getFrequency() < 1) {
            throw new RuntimeException("参数frequency有误!");
        }
        if (StringUtils.isEmpty(inspectTaskConfig.getFirstTaskTimeStr())) {
            throw new RuntimeException("参数firstTaskTimeStr有误!");
        }

        if (TaskCycle.CUSTOMIZE.status.equals(inspectTaskConfig.getCycle()) && StringUtils.isEmpty(inspectTaskConfig.getCustomCycleReg())) {
            throw new RuntimeException("参数customCycleReg有误!");
        }
    }

    public void checkParamExist(InspectTaskConfig inspectTaskConfig) {
        String dataTemplateId = inspectTaskConfig.getDataTemplateId();
        String formTemplateId = inspectTaskConfig.getFormTemplateId();
        String workshopId = inspectTaskConfig.getWorkshopId();
        checkExistById(dataTemplateId, NameSpaceEnum.QcDataTemplate);
        checkExistById(formTemplateId, NameSpaceEnum.QcFormTemplate);
        checkExistById(workshopId, NameSpaceEnum.GCJMSYMGCGL);
    }


    public void save(InspectTaskConfig inspectTaskConfigFromDb) {
        save(inspectTaskConfigFromDb, NameSpaceEnum.InspectTaskConfig);
    }

    public InspectTaskConfig checkInspectTaskConfig(InspectTaskConfig inspectTaskConfig) {
        String id = inspectTaskConfig.getId();
        if (StringUtils.isEmpty(id)) {
            throw new RuntimeException("参数id有误!");
        }
        checkExistById(id, NameSpaceEnum.InspectTaskConfig);
        InspectTaskConfig inspectTaskConfigFromDb = getById(id, NameSpaceEnum.InspectTaskConfig, new BaseConverter<InspectTaskConfig>() {
        });
        return inspectTaskConfigFromDb;
    }

    public InspectTask checkInspectTask(String id) {
        if (StringUtils.isEmpty(id)) {
            throw new RuntimeException("参数id有误!");
        }
        checkExistById(id, NameSpaceEnum.InspectTask);
        InspectTask inspectTask = getById(id, NameSpaceEnum.InspectTask, new BaseConverter<InspectTask>() {
        });

        int expiredDays = 7;
        if ("1".equals(inspectTask.getTaskStatus()) && inspectTask.getReportTime() != null && LocalDateTime.ofInstant(inspectTask.getReportTime().toInstant(), ZoneId.systemDefault()).plusDays(expiredDays).compareTo(LocalDateTime.now()) < 0) {
            throw new RuntimeException("当前任务已报检,并且已过[" + expiredDays + "]天超期时间,暂不能编辑.");
        }
        return inspectTask;
    }

    public void handleQcReportRecord(List<String> reportWorkerIds, List<String> relationIds, QcTaskTypeRecord qcTaskTypeRecord, QcReportType qcReportType) {
        deleteQcReportRecordByReportSourceId(relationIds, qcTaskTypeRecord, qcReportType);
        List<QcReportRecord> reportRecords = buildQcReportRecord(reportWorkerIds, relationIds, qcTaskTypeRecord, qcReportType);
        reportRecords.forEach(qcReportRecord -> qcReportRecord.setId(""));
        saveQcReportRecords(reportRecords);
    }

    public List<QcReportRecord> buildQcReportRecord(List<String> reportWorkerIds
            , List<String> relationIds
            , QcTaskTypeRecord qcTaskTypeRecord, QcReportType qcReportType) {
        List<QcReportRecord> qcReportRecords = new ArrayList<>();
        for (String sliceBitId : relationIds) {
            for (String reportWorkerId : reportWorkerIds) {
                QcReportRecord qcReportRecord = new QcReportRecord();
                String qcReportTypeStatus = qcReportType.status;
                qcReportRecord.setQcTaskType(qcTaskTypeRecord.status);
                qcReportRecord.setReportTime(new Date());
                qcReportRecord.setReportWorker(getUserNamesByIds(Arrays.asList(reportWorkerId)));
                qcReportRecord.setReportWorkerId(reportWorkerId);
                qcReportRecord.setReportSourceId(sliceBitId);
                qcReportRecord.setReportType(qcReportTypeStatus);
                qcReportRecords.add(qcReportRecord);
            }
        }
        return qcReportRecords;
    }

    public String getUserNamesByIds(List<String> userIds) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.GspUser.getNameSpace());
        List<IEntityData> iEntityDataList = lcp.query(getEntityFilterIn("ID", userIds));
        BaseConverter<User> userBaseConverter = new BaseConverter<User>() {
        };
        List<User> users = userBaseConverter.convertList(iEntityDataList);
        return users.isEmpty() ? "" : users.stream().distinct().map(User::getName).collect(Collectors.joining(","));
    }

    public void deleteQcReportRecordByReportSourceId(List<String> sliceBitIds, QcTaskTypeRecord qcTaskTypeRecord, QcReportType qcReportType) {
        int qcRelationIds = getBqlExecuter().executeBqlStatement(deleteQcReportRecordByQcRelationId, Arrays.asList(NameSpaceEnum.QcReportRecord.getMetaId()), new IDbParameter[]{
                getBqlExecuter().makeInParam("reportSourceId", sliceBitIds),
                getBqlExecuter().makeInParam("qcTaskType", qcTaskTypeRecord.status),
                getBqlExecuter().makeInParam("reportType", qcReportType.status),
        });
    }

    public void saveQcReportRecords(List<QcReportRecord> reportRecords) {
        for (QcReportRecord reportRecord : reportRecords) {
            saveQcReportRecord(reportRecord);
        }
    }

    public void saveQcReportRecord(QcReportRecord reportRecord) {
        String id = reportRecord.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.QcReportRecord.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        reportRecord.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, reportRecord, lcp);
        lcp.save();
    }

    public void handelQcTypeInResults(boolean report, List<String> relationIds, QcReportDto qcReportDto) {
        List<QcTypeInResult> qcTypeInResults = qcReportDto.getQcTypeInResults();
        if (CollectionUtils.isEmpty(qcTypeInResults)) {
            if (report) {
                throw new RuntimeException("qcTypeInResults参数为空!");
            } else {
                return;
            }
        }
        qcTypeInResults = buildQcTypeInResults(qcTypeInResults, relationIds);
        deleteQcTypeInResultsByQcRelationId(relationIds);
        saveQcTypeInResults(qcTypeInResults);
    }

    private List<QcTypeInResult> buildQcTypeInResults(List<QcTypeInResult> qcTypeInResults, List<String> relationIds) {
        qcTypeInResults.stream().forEach(qcTypeInResult -> qcTypeInResult.setId(""));
        List<QcTypeInResult> results = new ArrayList<>();
        for (String relationId : relationIds) {
            List<QcTypeInResult> newQcTypeInResults = qcTypeInResults.stream().map(o -> {
                QcTypeInResult q = new QcTypeInResult();
                BeanUtils.copyProperties(o, q);
                return q;
            }).collect(Collectors.toList());
            newQcTypeInResults.stream().forEach(qcTypeInResult -> qcTypeInResult.setQcRelationId(relationId));
            results.addAll(newQcTypeInResults);
        }
        return results;
    }

    public void deleteQcTypeInResultsByQcRelationId(List<String> relationIds) {
        int i = getBqlExecuter().executeBqlStatement(deleteQcTypeInResultsByQcRelationId, Arrays.asList(NameSpaceEnum.QcTypeInResult.getMetaId()), getBqlExecuter().makeInParam("qcRelationIds", relationIds));
    }

    public void saveQcTypeInResults(List<QcTypeInResult> qcTypeInResults) {
        for (QcTypeInResult qcTypeInResult : qcTypeInResults) {
            saveQcTypeInResult(qcTypeInResult);
        }
    }

    public void saveQcTypeInResult(QcTypeInResult qcTypeInResult) {
        String id = qcTypeInResult.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.QcTypeInResult.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        qcTypeInResult.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, qcTypeInResult, lcp);
        lcp.save();
    }
}
