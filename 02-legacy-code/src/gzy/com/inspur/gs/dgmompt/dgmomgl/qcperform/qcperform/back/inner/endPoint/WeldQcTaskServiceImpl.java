package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.endPoint;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.common.base.CharMatcher;
import com.google.common.collect.Lists;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.condition.ExpressCompareType;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.JDBCUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.QcTask;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums.QcTaskStatus;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums.QcTaskTypeRecord;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity.enums.*;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask.*;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils.HttpClientResult;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils.HttpClientUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.utils.UrlConstant;
import com.zaxxer.hikari.HikariDataSource;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.permission.api.data.runtime.datapermission.DataPermissionQueryFilter;
import io.iec.edp.caf.permission.api.manager.runtime.DataPermissionManager;
import jodd.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.time.DateUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.Timestamp;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author guozy
 * @title: WeldQcTaskServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:40
 */
public class WeldQcTaskServiceImpl extends BaseService implements WeldQcTaskService {
    private Logger logger = LoggerFactory.getLogger(WeldQcTaskServiceImpl.class);
    private List<String> QUALIFIED_ENUM = Arrays.asList("0", "1");

    private List<String> flawTypes = Arrays.asList("RT", "TOFT");
    private String deleteQcTypeInResultsByQcRelationId = "delete from " + NameSpaceEnum.QcTypeInResult + "." + NameSpaceEnum.QcTypeInResult + " where qcRelationId in (@qcRelationIds)";

    private String deleteQcReportRecordByQcRelationId = "delete from " + NameSpaceEnum.QcReportRecord + "." + NameSpaceEnum.QcReportRecord + " where reportSourceId in (@reportSourceId) and reportType = @reportType and qcTaskType = @qcTaskType";
    private String deleteQcReportRecordByQcRelationId2 = "delete from " + NameSpaceEnum.QcReportRecord + "." + NameSpaceEnum.QcReportRecord + " where reportSourceId in (@reportSourceId) ";

    private String deleteWeldSliceBitByWeldTaskId = "delete from " + NameSpaceEnum.WeldSliceBit + "." + NameSpaceEnum.WeldSliceBit + " where weldQcTaskId = @weldQcTaskId";

    private String queryTubeQcTask = "select qt.id id,qt.PROJECTNAME projectName,qt.JOBNUMBER jobNumber,qt.partDrawingNumber partDrawingNumber,qt.pDrawingNumber pDrawingNumber,qt.pDrawingName pDrawingName,qt.weldTypeName weldTypeName,qt.weldCodes weldCodes,qt.QCSTANDARDID qcStandardId,qt.qcStandardName qcStandardName,qt.QCFORMTEMPLATEID qcFormTemplateId,qt.qcFormTemplateName qcFormTemplateName,qt.currentworker currentWorker,qt.declaranter declaranter,qt.declaranttime declarantTime,qt.dispatchtime dispatchTime,qt.dispatchworker dispatchWorker,qt.flawprocessid flawProcessId,qt.flawprocessname flawProcessName,qt.qualified qualified,qt.samplingproportion samplingProportion,qt.taskstatus taskStatus,xbk.MOMTUBECOILTOPCODE headerQrCode,xbk.MOMTUBECOILTAILCODE tailQrCode from WeldQcTask.WeldQcTask qt left join DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK xbk on qt.zzpid = xbk.id where qt.QCTASKTYPE = 1 and qt.FLAWNODE = @flawNode and qt.FLAWTYPE = @flawType and xbk.MOMTUBECOILTOPCODE = @headerQcCode and xbk.MOMTUBECOILTOPCODE = @tailQcCode";
    private String typeInCount = "select count(*) typeInCount from WeldSliceBit.WeldSliceBit where WELDQCTASKID = @weldQcTaskId and (TYPEIN != '1')";
    private String checkInCount = "select count(*) checkInCount from WeldSliceBit.WeldSliceBit where WELDQCTASKID = @weldQcTaskId and (CHECKIN != '1')";

    private String bdPartsSql = "select distinct p.JOBNUMBER jobNumber,p.PARTSDRAWINGNUMBER partsDrawingNumber,p.COMPONENTDRAWINGNUMBER tubeDrawingNumber,s.COMPONENTDRAWINGNUMBER componentDrawingNumber from (select co.id, co.JOBNUMBER, co.PARTSDRAWINGNUMBER,co.PARTSDRAWINGNAME,co.COMPONENTDRAWINGNAME,co.COMPONENTDRAWINGNUMBER from DGMOMPTCOMPONENTORDER co where  co.PARTORDERPLANID = '%s' and co.LJLB in ('管屏','管件','管束')) p left join (select co.id,co.COMPONENTORDERPID,co.COMPONENTDRAWINGNUMBER,co.COMPONENTDRAWINGNAME from DGMOMPTCOMPONENTORDER co where  co.PARTORDERPLANID = '%s' and co.LJLB in ('管圈','连接管管段','连接管')) s on p.id = s.COMPONENTORDERPID where s.COMPONENTDRAWINGNUMBER is not null";
    private String bdPfSql = "select pf.MOMCOMPONENTDRAWINGNO componentDrawingNumber,pfmx.MOMBENDRADIUS bendRadius,pfmx.MOMLEFTWELD leftWeld,pfmx.MOMRIGHTWELD rightWeld from DGMOMPTDGMOMGLLXWLGLLJPFB pf,DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx where pf.id = pfmx.PARENTID and pf.MOMPLJLBID = '%s' and pf.MOMDATASTATE = '0' and pfmx.MOMDATASTATE = '0' order by pf.MOMCOMPONENTDRAWINGNO";

    private String ballDiametersql = "select id id,jobNumber jobNumber,partsDrawingNumber partsDrawingNumber,componentDrawingNumber componentDrawingNumber,tubeDrawingNumber tubeDrawingNumber,baseDiameter baseDiameter,tubeType tubeType,partsOrderPlanId partsOrderPlanId from DGMOMPTBALLDIAMETERCONFIG where PARTSORDERPLANID = '%s'";

    @Override
    public List<BallDiameter> ballDiameter(String id) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<BallDiameter> ballDiameters = new ArrayList<>();
        try {
            IEntityData pljl = getById(id, NameSpaceEnum.MOMGLLJWLGLPLJLB);
            if (pljl == null) {
                throw new RuntimeException("查询出排料记录为空,id:" + id);
            }
            String partsOrderId = (String) pljl.getValue("MomProductionOrderId");

            List<BallDiameter> ballDiametersFromDb = sqlQuery(String.format(ballDiametersql, partsOrderId), new BaseConvertToList<BallDiameter>() {
            });
            if (!ballDiametersFromDb.isEmpty()) {
                return ballDiametersFromDb;
            }

            String sqlDsjb = "select distinct MOMCOMPDRAWNO componentDrawingNumber,MOMWELDTYPE weldType,MOMPASSBALLDIAMETER ballDiameter from DGMOMPTDGMOMGLLJJWLGLLDSJB where (MOMWELDTYPE is not null or MOMPASSBALLDIAMETER is not null) and  MOMPLJLBID = '" + id + "' and MOMDATASTATE = '0' and MOMCOMPDRAWNO is not null";
            List<Ldsj> ldsjs = sqlQuery(sqlDsjb, new BaseConvertToList<Ldsj>() {
            });
            Map<String, List<Ldsj>> componentDrawingNumberGroup = ldsjs.stream().collect(Collectors.groupingBy(Ldsj::getComponentDrawingNumber));
            Map<String, Ldsj> componentDrawingNumber2Ldsj = new HashMap<>();
            componentDrawingNumberGroup.forEach((componentDrawingNumber, v) -> {
                Ldsj ldsj = v.stream().filter(x -> StringUtils.isNotBlank(x.getWeldType()) && StringUtils.isNotBlank(x.getBallDiameter())).findFirst().orElse(v.get(0));
                componentDrawingNumber2Ldsj.put(componentDrawingNumber, ldsj);
            });

            ballDiameters = sqlQuery(String.format(bdPartsSql, partsOrderId, partsOrderId), new BaseConvertToList<BallDiameter>() {
            });
            if (!ballDiameters.isEmpty()) {
                for (BallDiameter ballDiameter : ballDiameters) {
                    Ldsj ldsj = componentDrawingNumber2Ldsj.get(ballDiameter.getComponentDrawingNumber());
                    if (ldsj != null) {
                        String bd = ldsj.getBallDiameter();
                        String weldType = ldsj.getWeldType();
                        ballDiameter.setTubeType(weldType);
                        ballDiameter.setBaseDiameter(StringUtils.isNotBlank(bd) ? new BigDecimal(bd).setScale(4, RoundingMode.DOWN) : null);
                    }
                }
            }
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return ballDiameters;
    }

    @Override
    public List<ComponentsVo> getComponentsByCode(String type, String code) {
        return beginBefSession(new CallBackReturn<List<ComponentsVo>>() {
            @Override
            public List<ComponentsVo> execute() {
                String sql = "";
                if ("1".equals(type)) {
                    // 炉次号
                    sql = "select distinct xbk.MOMJOBNUMBER jobNumber,xbk.MOMPARTDRAWINGNUMBER componentDrawingNumber,xbk.MOMCOMPONENTDRAWINGNO partsDrawingNumber,xbk.MOMBATCHNO seqNo from DGMOMPTDGMOMGLSYMRCLLCB lc,DGMOMPTDGMOMGLSYMRCLLCMXB lcmx,DGMOMPTDGMOMGLLJEJKGLXBK xbk where lc.id = lcmx.PARENTID and xbk.id = lcmx.MOMXBKID and lc.MOMFURNACEBATCH = '" + code + "' and lc.MOMDATASTATE = '0' and xbk.MOMDATASTATE = '0' and lcmx.MOMDATASTATE = '0' order by xbk.MOMCOMPONENTDRAWINGNO,xbk.MOMPARTDRAWINGNUMBER,xbk.MOMBATCHNO";
                } else if ("0".equals(type)) {
                    // 0 包号
                    sql = "select distinct xbk.MOMJOBNUMBER jobNumber,xbk.MOMPARTDRAWINGNUMBER componentDrawingNumber,xbk.MOMCOMPONENTDRAWINGNO partsDrawingNumber,xbk.MOMBATCHNO seqNo from DGMOMPTDGMOMGLLJJSCZXBHJLB lc,DGMOMPTDGMOMGLLJJBHMXB lcmx,DGMOMPTDGMOMGLLJEJKGLXBK xbk where lc.id = lcmx.PARENTID and xbk.id = lcmx.MOMXBKID and lc.MOMPACKAGENO = '" + code + "' and lc.MOMDATASTATE = '0' and xbk.MOMDATASTATE = '0' and lc.MOMTYPE = '1' order by xbk.MOMCOMPONENTDRAWINGNO,xbk.MOMPARTDRAWINGNUMBER,xbk.MOMBATCHNO";
                } else {
                    return null;
                }
                return sqlQuery(sql, new BaseConvertToList<ComponentsVo>() {
                });
            }
        });
    }

    @Override
    public void saveSpecialFinalQc(SpecialFinalQcDto specialFinalQcDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<SpecialFinalQcValueDto> specialFinalQcValues = specialFinalQcDto.getSpecialFinalQcValues();
                List<String> weldQcTaskIds = specialFinalQcDto.getWeldQcTaskIds();
                if (CollectionUtils.isEmpty(specialFinalQcValues)
                        || CollectionUtils.isEmpty(weldQcTaskIds)
                        || specialFinalQcValues.stream().allMatch(x -> StringUtils.isAnyBlank(x.getItemValue(), x.getItemName()))
                ) {
                    throw new RuntimeException("参数有误!");
                }
                List<SpecialFinalQc> specialFinalQcs = new ArrayList<>();
                String specialQcStatus = specialFinalQcValues.size() == 4 ? "2" : "1";

                String delOldSpecialFinalQcs = "delete from SpecialFinalQc.SpecialFinalQc where weldQcTaskId in (@weldQcTaskIds)";
                int delCount = bqlExecute(delOldSpecialFinalQcs, Arrays.asList(NameSpaceEnum.SpecialFinalQc), Arrays.asList("weldQcTaskIds"), Arrays.asList(weldQcTaskIds));

                for (SpecialFinalQcValueDto specialFinalQcValue : specialFinalQcValues) {
                    String itemName = specialFinalQcValue.getItemName();
                    String itemValue = specialFinalQcValue.getItemValue();
                    if (specialQcStatus.equals("2") && StringUtils.isAnyBlank(itemValue, itemName)) {
                        specialQcStatus = "1";
                    } else {
                        String userName = getUserNamesByIds(Arrays.asList(itemValue));
                        for (String weldQcTaskId : weldQcTaskIds) {
                            SpecialFinalQc specialFinalQc = new SpecialFinalQc();
                            specialFinalQc.setWeldQcTaskId(weldQcTaskId);
                            specialFinalQc.setItemName(itemName);
                            specialFinalQc.setItemValue(itemValue);
                            specialFinalQc.setUserName(userName);
                            specialFinalQcs.add(specialFinalQc);
                        }
                    }
                }
                String updateWeldQcTaskSpecialQcStatus = "update WeldQcTask.WeldQcTask set specialQcStatus = @specialQcStatus where id in (@weldQcTaskIds)";
                int updateCount = bqlExecute(updateWeldQcTaskSpecialQcStatus, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("specialQcStatus", "weldQcTaskIds"), Arrays.asList(specialQcStatus, weldQcTaskIds));
                batchSave(specialFinalQcs, NameSpaceEnum.SpecialFinalQc);
            }
        });
    }

    @Override
    public void copyWeldQcTask(QcCopy qcCopy) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                Integer count = qcCopy.getCount();
                List<String> weldQcTaskIds = qcCopy.getWeldQcTaskIds();
                if (count == null || count < 1 || CollectionUtils.isEmpty(weldQcTaskIds)) {
                    throw new RuntimeException("参数异常!");
                }
                List<QcTask> qcTasks = getByIds(weldQcTaskIds, NameSpaceEnum.WeldQcTask, new BaseConverter<QcTask>() {
                });
                if (CollectionUtils.isEmpty(qcTasks)) {
                    throw new RuntimeException("参数异常,查询不到质检任务.");
                }
                List<QcTask> qcTasksToDb = new ArrayList<>();
                //assemblyBnNum
                for (QcTask qcTask : qcTasks) {
                    for (Integer i = 0; i < count; i++) {
                        QcTask n = new QcTask();
                        BeanUtils.copyProperties(qcTask, n);
                        n.setAssemblyBnNum(count + 1);
                        n.setId("");
                        qcTasksToDb.add(n);
                    }
                }
                batchSave(qcTasksToDb, NameSpaceEnum.WeldQcTask);
            }
        });
    }

    @Override
    public JSONObject feedback(List<QcFeedbackDto> qcFeedbackDtos) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject result = new JSONObject();
                result.put("code", 200);
                for (QcFeedbackDto qcFeedbackDto : qcFeedbackDtos) {
                    String weldQcTaskId = qcFeedbackDto.getWeldQcTaskId();
                    List<QcFeedback> qcFeedbacks = qcFeedbackDto.getQcFeedbacks();
                    if (CollectionUtils.isEmpty(qcFeedbacks)) {
                        result.put("msg", "qcFeedbacks参数为空.");
                        return result;
                    }
                    try {
                        checkExistById(weldQcTaskId, NameSpaceEnum.WeldQcTask);
                    } catch (RuntimeException e) {
                        result.put("code", 500);
                        result.put("msg", e.getMessage());
                        return result;
                    }
                    qcFeedbacks.stream().forEach(x -> {
                        x.setId(null);
                        x.setWeldQcTaskId(weldQcTaskId);
                        x.setFbType("0");
                    });
                    batchSave(qcFeedbacks, NameSpaceEnum.WeldFeedback);
                }
                result.put("msg", "操作成功.");
                return result;
            }
        });
    }

    @Override
    public JSONObject qcFeedback(List<QcFeedbackDto> qcFeedbackDtos) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject result = new JSONObject();
                result.put("code", 200);
                for (QcFeedbackDto qcFeedbackDto : qcFeedbackDtos) {
                    String weldQcTaskId = qcFeedbackDto.getWeldQcTaskId();
                    List<QcFeedback> qcFeedbacks = qcFeedbackDto.getQcFeedbacks();
                    if (CollectionUtils.isEmpty(qcFeedbacks)) {
                        result.put("msg", "qcFeedbacks参数为空.");
                        return result;
                    }
                    try {
                        checkExistById(weldQcTaskId, NameSpaceEnum.WeldQcTask);
                    } catch (RuntimeException e) {
                        result.put("code", 500);
                        result.put("msg", e.getMessage());
                        return result;
                    }
                    qcFeedbacks.stream().forEach(x -> {
                        x.setId(null);
                        x.setWeldQcTaskId(weldQcTaskId);
                        x.setFbType("1");
                    });
                    batchSave(qcFeedbacks, NameSpaceEnum.WeldFeedback);
                }
                result.put("msg", "操作成功.");
                return result;
            }
        });
    }

    @Override
    public JSONObject repair(WeldQcRepairDto weldQcRepairDto) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject result = new JSONObject();
                result.put("code", 200);
                result.put("msg", "操作成功.");
                List<WeldQcRepair> weldQcRepairs = weldQcRepairDto.getWeldQcRepairs();
                String jobNumber = weldQcRepairDto.getJobNumber();
                String partsDrawingNumber = weldQcRepairDto.getPartsDrawingNumber();
                if (StringUtils.isAnyBlank(jobNumber, partsDrawingNumber)) {
                    result.put("code", 500);
                    result.put("msg", "操作失败,工号、部件图号不能为空.");
                    return result;
                }
                weldQcRepairs.forEach(x -> {
                    x.setJobNumber(jobNumber);
                    x.setPartDrawingNo(partsDrawingNumber);
                });
                batchSave(weldQcRepairs, NameSpaceEnum.WeldQcRepair);


                WeldQcRepairImg weldQcRepairImg = new WeldQcRepairImg();
                weldQcRepairImg.setImg1(weldQcRepairDto.getImg1());
                weldQcRepairImg.setImg2(weldQcRepairDto.getImg2());
                weldQcRepairImg.setImg3(weldQcRepairDto.getImg3());
                weldQcRepairImg.setImg4(weldQcRepairDto.getImg4());
                weldQcRepairImg.setImg5(weldQcRepairDto.getImg5());
                weldQcRepairImg.setJobNumber(weldQcRepairDto.getJobNumber());
                weldQcRepairImg.setPartsDrawingNumber(weldQcRepairDto.getPartsDrawingNumber());
                save(weldQcRepairImg, NameSpaceEnum.WeldQcRepairImg);
                return result;
            }
        });
    }

    @Override
    public void delegateIssue101(List<String> qcTaskIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String bqlQ = "select b.MOMDIAGRAMNAME groove,a.MOMDIAGRAM diagram,wt.WELDPDFFILEID weldPdfFileId,wt.sDrawingName pDrawingName,wt.WELDPICID weldPicId,wt.flawType,wt.weldingMethod,wt.weldTotalNum,wt.flawNode,wt.weldTypeName,wt.samplingProportion,jy.momLLevelCode qcStandardName,wt.qcTaskType,wt.partDrawingNumber,wt.ID,wt.jobNumber,wt.baseMetal,wt.baseMetalDiameter,wt.baseMetalThickness,wt.sonMetal,wt.sonMetalDiameter,wt.sonMetalThickness,wt.pDrawingNumber,wt.partDrawingName,wt.assemblyBatchNo,wt.weldCode,wt.momCreateEdit_createdOn,wt.momCreateEdit_createdBy,wt.momworkshopid momWorkShopId from WeldQcTask.WeldQcTask wt left join DGMOMGLYJYZZJY.DGMOMGLYJYZZJY jy on wt.QCSTANDARDID = jy.id  left join DGMOMGLLJTSJT.DGMOMGLLJTSJT a on wt.WELDPICID = a.id  left join DGMOMGLLJTSJT.DGMOMGLLJTSJT b on wt.GROOVEPICID = b.id where wt.id in (@ids)";

                // /rocan-detection-zigong/detectionEntrustment/saveWithDetails
                List<QcTaskIssuedDb> qcTaskIssueds = bqlQuery(bqlQ, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.DGMOMGLYJYZZJY, NameSpaceEnum.DGMOMGLLJTSJT), new BaseConvertToList<QcTaskIssuedDb>() {
                }, Arrays.asList("ids"), Arrays.asList(qcTaskIds));
                if (qcTaskIssueds.isEmpty()) {
                    throw new RuntimeException("查无数据.");
                }
                HttpClientResult post = null;
                JSONObject parse = null;
                try {
                    String userId = CAFContext.current.getUserId();
                    List<QcTaskIssued> reqs = new ArrayList<>();
                    QcTaskIssuedDb qcTaskIssued = qcTaskIssueds.get(0);
                    String userName = getNameZhByUserId(userId);
                    String workShopShortName = getWorkShopShortNameById(qcTaskIssued.getMomWorkShopId());
                    /**
                     * entrustingUnit	委托单位 ：自贡容器检查站
                     * entrustmentType	委托类型：201
                     * entrustingUnit	委托单位 ：德阳容器检查站
                     * entrustmentType	委托类型：104
                     * 101委托下发接口（判断车间，101，201，104三个车间）
                     */
                    qcTaskIssueds.forEach(x -> {
                        x.setCreatorId(userId);
                        x.setCreatorName(userName);
                        x.setEntrustmentType(workShopShortName);
                        x.setEntrustingUnit("201".equals(workShopShortName) ? "自贡容器检查站" : "101".equals(workShopShortName) ? "自贡集箱检查站" : "104".equals(workShopShortName) ? "德阳容器检查站" : workShopShortName);
                        x.setCreatorDeptName(workShopShortName + "车间");
                        x.setBaseSpecification();
                        x.setParentSpecification();
                        QcTaskIssued qi = new QcTaskIssued();
                        BeanUtils.copyProperties(x, qi);
                        reqs.add(qi);
                    });
                    Map<String, String> headers = new HashMap<>();
                    post = HttpClientUtils.doPost(getUrlByCode(UrlConstant.SAVE_WITH_DETAILS), headers, reqs);
                    logger.error("响应结果:{}", post);
                    if (post.getCode() != 200) {
                        throw new RuntimeException("接口异常");
                    }
                    parse = (JSONObject) JSON.parse(post.getContent());
                } catch (Exception e) {
                    throw new RuntimeException(e.getMessage());
                }

                String entrustId = "";
                String entrustNo = "";
                if (parse != null) {
                    JSONObject data = parse.getJSONObject("data");
                    if (data != null) {
                        entrustId = data.getString("entrustId");
                        entrustNo = data.getString("entrustNo");
                    }
                }

                String bql = "update WeldQcTask.WeldQcTask set delegateIssue = '1',entrustId = @entrustId,entrustNo = @entrustNo where id in (@ids)";
                int ids = bqlExecute(bql, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("entrustId", "entrustNo", "ids"), Arrays.asList(entrustId == null ? "" : entrustId, entrustNo == null ? "" : entrustNo, qcTaskIds));
                logger.error("下发数量:{}", ids);
            }
        });
    }

    public String getUserIdByNameZh(String creatorName) {
        String sql = "select id from GSPUSER where NAME_CHS = '" + creatorName + "' and ROWNUM = 1";
        Object o = sqlQuery(sql);
        return Objects.isNull(o) ? "" : (String) o;
    }

    public String getNameZhByUserId(String id) {
        String sql = "select NAME_CHS from GSPUSER where id = '" + id + "' and ROWNUM = 1";
        Object o = sqlQuery(sql);
        return Objects.isNull(o) ? "" : (String) o;
    }

    @Override
    public void delegatePlan101(List<String> qcTaskIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String bqlQ = "select ID,jobNumber,pDrawingNumber,partDrawingName,assemblyBatchNo,weldCode,sDrawingName pDrawingName,flawType,momCreateEdit_createdOn,momCreateEdit_createdBy,momWorkShopId momWorkShopId from WeldQcTask.WeldQcTask where id in (@ids)";
                // /rocan-detection-zigong/workshopPlan/initiatePlan
                List<QcTaskPlan> qcTaskPlans = bqlQuery(bqlQ, Arrays.asList(NameSpaceEnum.WeldQcTask), new BaseConvertToList<QcTaskPlan>() {
                }, Arrays.asList("ids"), Arrays.asList(qcTaskIds));
                if (qcTaskPlans.isEmpty()) {
                    throw new RuntimeException("查无数据.");
                }
                HttpClientResult post = null;
                try {
                    String userId = CAFContext.current.getUserId();
                    String workShopShortName = getWorkShopShortNameById(qcTaskPlans.get(0).getMomWorkShopId());
                    String userName = getNameZhByUserId(userId);
                    qcTaskPlans.forEach(x -> {
                        x.setCreatorName(userName);
                        x.setDataSources(workShopShortName);
                        x.setCreatorDeptName(workShopShortName + "车间");
                    });

                    Map<String, String> headers = new HashMap<>();
                    QcTaskPlanQo qcTaskPlanQo = new QcTaskPlanQo();
                    qcTaskPlanQo.setPlanType("常规");
                    qcTaskPlanQo.setTableData(qcTaskPlans);
                    post = HttpClientUtils.doPost(getUrlByCode(UrlConstant.INITIATE_PLAN), headers, qcTaskPlanQo);
                    logger.error("响应结果:{}", post);
                } catch (Exception e) {
                    throw new RuntimeException(e.getMessage());
                }
                String bql = "update WeldQcTask.WeldQcTask set delegatePlan = '1' where id in (@ids)";
                int ids = bqlExecute(bql, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("ids"), Arrays.asList(qcTaskIds));
                logger.error("计划数量:{}", ids);
            }
        });

    }

    @Override
    public void orderQtAction(String type, String partsOrderPlanId) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkExistById(partsOrderPlanId, NameSpaceEnum.DGMOMGLCLFSCGL);
                if (type.equals("zcqt")) {
                    String sql = "update DGMOMPTDGMOMGLCLFSCGL set MOMFULLSET = '1' where id = '" + partsOrderPlanId + "'";
                    sqlExecute(sql);
                } else if (type.equals("ljqt")) {
                    String sql = "update DGMOMPTDGMOMGLCLFSCGL set ljqtSet = '1' where id = '" + partsOrderPlanId + "'";
                    sqlExecute(sql);
                }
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
    public void batchEdit(List<com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask.QcTask> qcTasks) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (qcTasks.stream().anyMatch(x -> StringUtils.isBlank(x.getId()))) {
                    throw new RuntimeException("参数有误,id为空.");
                }
                List<String> ids = qcTasks.stream().flatMap(x -> Stream.of(x.getId().split(","))).collect(Collectors.toList());
                String bql = "update WeldQcTask.WeldQcTask w set w.TASKSTATUS = '2' where w.id in (@ids)";
                int ids1 = bqlExecute(bql, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("ids"), Arrays.asList(ids));
            }
        });
    }

    private String getTubeType(List<PfDetail> v) {
        String wt = v.stream().anyMatch(x -> StringUtils.isNotBlank(x.getBendRadius())) ? "有弯头" : "无弯头";
        String hk = v.stream().anyMatch(x -> StringUtils.isNotBlank(x.getLeftWeld()) || StringUtils.isNotBlank(x.getRightWeld())) ? "有焊口" : "无焊口";
        return wt + " " + hk;
    }

    @Override
    public void saveBallDiameter(List<BallDiameter> ballDiameters) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            if (!CollectionUtils.isEmpty(ballDiameters)) {
                batchSave(ballDiameters, NameSpaceEnum.BallDiameterConfig);
            }
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public void typeInBallDiameter(BallDiameterTypeIn ballDiameterTypeIn) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkBallDiameterTypeIn(ballDiameterTypeIn);
                List<BdTypeInDetail> allBdTypeInDetails = new ArrayList<>();
                List<BdQcDetail> allBdQcDetail = new ArrayList<>();
                String ballDiameterQcId = ballDiameterTypeIn.getBallDiameterQcId();
                List<BdTypeInDetail> bdTypeInDetails = ballDiameterTypeIn.getBdTypeInDetails();
                List<String> bdQcDetailIds = ballDiameterTypeIn.getBdQcDetailIds();

                BallDiameterQc ballDiameterQc = getById(ballDiameterQcId, NameSpaceEnum.BallDiameterQc, new BaseConverter<BallDiameterQc>() {
                });
                if (ballDiameterQc == null) {
                    throw new RuntimeException("通球检查,查无数据,id:" + ballDiameterQcId);
                }

                for (String bdQcDetailId : bdQcDetailIds) {
                    List<BdTypeInDetail> newBdTypeInDetails = copyToNew(bdTypeInDetails);
                    BdQcDetail bdQcDetail = getById(bdQcDetailId, NameSpaceEnum.BdQcDetail, new BaseConverter<BdQcDetail>() {
                    });
                    if (ballDiameterQc == null) {
                        throw new RuntimeException("通球检查详情,查无数据,id:" + bdQcDetailId);
                    }
                    bdQcDetail.setReportStatus("1");
                    allBdQcDetail.add(bdQcDetail);

                    newBdTypeInDetails.forEach(x -> x.setBdQcDetailId(bdQcDetailId));
                    allBdTypeInDetails.addAll(newBdTypeInDetails);
                }

                ballDiameterQc.setCheckedTotal((ballDiameterQc.getCheckedTotal() == null ? 0 : ballDiameterQc.getCheckedTotal()) + allBdQcDetail.size());
                ballDiameterQc.setReportStatus(ballDiameterQc.getTotal().intValue() <= ballDiameterQc.getCheckedTotal().intValue() ? "1" : "0");

                save(ballDiameterQc, NameSpaceEnum.BallDiameterQc);
                batchSave(allBdQcDetail, NameSpaceEnum.BdQcDetail);
                List<List<BdTypeInDetail>> partition = Lists.partition(allBdTypeInDetails, 999);
                for (List<BdTypeInDetail> typeInDetails : partition) {
                    batchSave(typeInDetails, NameSpaceEnum.BdQcRecord);
                }
            }
        });
    }

    private List<BdTypeInDetail> copyToNew(List<BdTypeInDetail> bdTypeInDetails) {
        List<BdTypeInDetail> typeInDetails = new ArrayList<>();
        for (BdTypeInDetail o : bdTypeInDetails) {
            BdTypeInDetail n = new BdTypeInDetail();
            BeanUtils.copyProperties(o, n);
            typeInDetails.add(n);
        }
        return typeInDetails;
    }

    private void checkBallDiameterTypeIn(BallDiameterTypeIn ballDiameterTypeIn) {
        if (StringUtils.isBlank(ballDiameterTypeIn.getBallDiameterQcId())
                || CollectionUtils.isEmpty(ballDiameterTypeIn.getBdTypeInDetails())
                || CollectionUtils.isEmpty(ballDiameterTypeIn.getBdQcDetailIds())) {
            throw new RuntimeException("部分参数为空.");
        }
    }

    @Override
    public List<QcUser> getQcUsers(QcUserDto qcUserDto) {
        return beginBefSession(new CallBackReturn<List<QcUser>>() {
            @Override
            public List<QcUser> execute() {

                DataPermissionManager dataPermissionMgr = SpringBeanUtils.getBean(DataPermissionManager.class);
                DataPermissionQueryFilter x = dataPermissionMgr.getGlobalQueryFilterByUser(CAFContext.current.getUserId(), "AuthByWs");
                String sql = x.getDataAuthResultFilter();

                Set<String> ids = new LinkedHashSet<>();
                if (StringUtils.isNotBlank(sql)) {
                    // 提取 ID = 'xxx'
                    Pattern singleIdPattern = Pattern.compile("ID\\s*=\\s*'([^']+)'", Pattern.CASE_INSENSITIVE);
                    Matcher singleMatcher = singleIdPattern.matcher(sql);
                    while (singleMatcher.find()) {
                        ids.add(singleMatcher.group(1));
                    }

                    // 提取 ID in ('xxx','yyy',...)
                    Pattern inPattern = Pattern.compile("ID\\s+in\\s*\\(([^)]+)\\)", Pattern.CASE_INSENSITIVE);
                    Matcher inMatcher = inPattern.matcher(sql);
                    while (inMatcher.find()) {
                        String[] parts = inMatcher.group(1).split(",");
                        for (String part : parts) {
                            ids.add(part.trim().replace("'", ""));
                        }
                    }
                }

                List<QcUser> qcUsers = new ArrayList<>();
                List<String> teamNames = qcUserDto.getTeamNames();
                List<IEntityData> eds = getManyByEntityFilter(NameSpaceEnum.DGMOMGLHQYBZGL, CollectionUtils.isEmpty(teamNames) ? null : getEntityFilterExpress(Arrays.asList("MomTeamName", "MomAssociatedFactory"), Arrays.asList(teamNames, new ArrayList<>(ids)), Arrays.asList(ExpressCompareType.In, ExpressCompareType.In)));
                if (!CollectionUtils.isEmpty(eds)) {
                    for (IEntityData ed : eds) {
                        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLHQYBZGL.getNameSpace());
                        IEntityData entityData = lcp.retrieve(ed.getID()).getData();
                        IEntityDataCollection iEntityDataCollection = entityData.getChilds().get("AboutUsers");
                        if (!CollectionUtils.isEmpty(iEntityDataCollection)) {
                            for (IEntityData iEntityData : iEntityDataCollection) {
                                AssociationInfo momEmployeeAssociationInfo = (AssociationInfo) iEntityData.getValue("MomEmployeeID");
                                String momEmployeeID = (String) momEmployeeAssociationInfo.getValue("MomEmployeeID");
                                String MomEmployeeID_Name = (String) momEmployeeAssociationInfo.getValue("MomEmployeeID_Name");
                                String MomEmployeeID_Code = (String) momEmployeeAssociationInfo.getValue("MomEmployeeID_Code");
                                QcUser qcUser = new QcUser();
                                qcUser.setUserId(momEmployeeID);
                                qcUser.setUserCode(MomEmployeeID_Code);
                                qcUser.setUserName(MomEmployeeID_Name);
                                qcUser.setTeamName((String) ed.getValue("MomTeamName"));
                                qcUsers.add(qcUser);
                            }
                        }
                    }
                }
                return qcUsers;
            }
        });
    }

    @Override
    public void addQcPerformDocument(QcPerformDocument qcPerformDocument) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (StringUtils.isAnyBlank(qcPerformDocument.getWeldQcTaskid(), qcPerformDocument.getUserCode())) {
                    throw new RuntimeException("部分参数为空.");
                }
                String weldQcTaskid = qcPerformDocument.getWeldQcTaskid();
                String[] ids = weldQcTaskid.split(",");
                String bql = "delete from QcPerformDocument.QcPerformDocument where weldQcTaskid in (@wtIds)";
                int count = bqlExecute(bql, Arrays.asList(NameSpaceEnum.QcPerformDocument), Arrays.asList("wtIds"), Arrays.asList(Arrays.asList(ids)));
                logger.error("addQcPerformDocument deleted QcPerformDocument count:{}", count);
                for (String id : ids) {
                    checkExistById(id, NameSpaceEnum.WeldQcTask);
                    QcTask qcTask = getQcTask(id);
                    qcTask.setTaskStatus(QcTaskStatus.PPWG.status);
                    saveQcTask(qcTask);
                    qcPerformDocument.setWeldQcTaskid(id);
                    qcPerformDocument.setId("");
                    save(qcPerformDocument, NameSpaceEnum.QcPerformDocument);
                }
            }
        });
    }

    @Override
    public List<AssemblyBatchNo> assemblyBatchNoById(String weldQcTaskId) {
        return beginBefSession(new CallBackReturn<List<AssemblyBatchNo>>() {
            @Override
            public List<AssemblyBatchNo> execute() {
                String sql = "select wqt2.id,wqt2.ASSEMBLYBATCHNO batchNo from DGMOMPTWELDQCTASK wqt1, DGMOMPTWELDQCTASK wqt2 where wqt1.id = '" + weldQcTaskId + "' and wqt1.ASSEMBLYBATCHNO is not null and wqt2.ASSEMBLYBATCHNO is not null and wqt1.ASSEMBLYBATCHNO <> wqt2.ASSEMBLYBATCHNO and wqt1.JOBNUMBER = wqt2.JOBNUMBER and wqt1.PARTDRAWINGNUMBER = wqt2.PARTDRAWINGNUMBER and wqt1.QCSTANDARDID = wqt2.QCSTANDARDID and wqt1.QCFORMTEMPLATEID = wqt2.QCFORMTEMPLATEID and wqt2.TASKSTATUS = '2'";
                List<AssemblyBatchNo> assemblyBatchNos = sqlQuery(sql, new BaseConvertToList<AssemblyBatchNo>() {
                });
                assemblyBatchNos = assemblyBatchNos.stream().sorted(Comparator.comparing(x -> Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom(x.getBatchNo())))).collect(Collectors.toList());
                return assemblyBatchNos;
            }
        });
    }

    @Override
    public List<AssemblyBatchNo> assemblyBatchNoById(String weldQcTaskId, String taskStatus) {
        return beginBefSession(new CallBackReturn<List<AssemblyBatchNo>>() {
            @Override
            public List<AssemblyBatchNo> execute() {
                String sql = "select wqt2.id,wqt2.ASSEMBLYBATCHNO batchNo from DGMOMPTWELDQCTASK wqt1, DGMOMPTWELDQCTASK wqt2 where wqt1.id = '" + weldQcTaskId + "' and wqt1.ASSEMBLYBATCHNO is not null and wqt2.ASSEMBLYBATCHNO is not null and wqt1.ASSEMBLYBATCHNO <> wqt2.ASSEMBLYBATCHNO and wqt1.JOBNUMBER = wqt2.JOBNUMBER and wqt1.PARTDRAWINGNUMBER = wqt2.PARTDRAWINGNUMBER and wqt1.QCSTANDARDID = wqt2.QCSTANDARDID and wqt1.QCFORMTEMPLATEID = wqt2.QCFORMTEMPLATEID and wqt2.TASKSTATUS = '" + taskStatus + "'";
                List<AssemblyBatchNo> assemblyBatchNos = sqlQuery(sql, new BaseConvertToList<AssemblyBatchNo>() {
                });
                assemblyBatchNos = assemblyBatchNos.stream().sorted(Comparator.comparing(x -> Integer.parseInt(CharMatcher.inRange('0', '9').retainFrom(x.getBatchNo())))).collect(Collectors.toList());
                return assemblyBatchNos;
            }
        });
    }

    @Override
    public JSONObject postXDetection(Detection detection) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject result = new JSONObject();
                result.put("code", 500);
                String errorMsg = checkDetection(detection);
                if (StringUtils.isNotBlank(errorMsg)) {
                    result.put("msg", errorMsg);
                    return result;
                }

                String workers = detection.getWorkers();
                List<String> workerIds = Arrays.asList(workers.split(","));
                String userNamesByIds = getUserNamesByCodes(workerIds);
                if (StringUtils.isBlank(userNamesByIds)) {
                    result.put("msg", "通过workers[" + workers + "],查询不到用户.");
                    return result;
                }

                String qrcode = detection.getQrcode();
                String qcTaskByQrCodeSql = "select distinct qc.id,qc.WELDCODE weldCode,qc.zzpId zzpId from DGMOMPTWELDQCTASK qc,DGMOMPTDGMOMGLLJEJKGLXBK xbk where qc.ZZPID = xbk.ID and qc.FLAWNODE = '热处理前' and qc.FLAWTYPE = 'RT' and xbk.MOMBY3 is not null and xbk.MOMBY3 like '%" + qrcode + "%'";
                List<QcTaskDetection> qcTaskDetections = sqlQuery(qcTaskByQrCodeSql, new BaseConvertToList<QcTaskDetection>() {
                });
                if (CollectionUtils.isEmpty(qcTaskDetections)) {
                    result.put("msg", "通过qrcode[" + qrcode + "]查询不到探伤任务.");
                    return result;
                }

                List<DetectionDetail> defectives = detection.getDefectives();
                List<QcTaskDetection> qcTaskDetectionsToDb = new ArrayList<>();
                List<QcDefectRecord> qcDefectRecords = new ArrayList<>();
                if (CollectionUtils.isEmpty(defectives)) {
                    for (QcTaskDetection qcTaskDetection : qcTaskDetections) {
                        qcTaskDetectionsToDb.add(buildQcTaskDetection(userNamesByIds, detection.getPassed() ? "0" : "1", qcTaskDetection.getWeldCode(), qcTaskDetection.getId(), detection.getEnddt()));
                    }
                } else {
                    Map<String, String> weldCodeToId = qcTaskDetections.stream().collect(Collectors.toMap(QcTaskDetection::getWeldCode, QcTaskDetection::getId));
                    Set<Integer> allWeldCodeByParams = defectives.stream().map(DetectionDetail::getWeldindex).collect(Collectors.toSet());
                    if (allWeldCodeByParams.stream().anyMatch(x -> !weldCodeToId.containsKey(String.valueOf(x)))) {
                        result.put("msg", "焊缝编号未匹配,提交的焊缝编号" + allWeldCodeByParams + ";实际探伤任务的焊缝编号" + qcTaskDetections.stream().map(QcTaskDetection::getWeldCode).collect(Collectors.toSet()));
                        return result;
                    }
                    for (DetectionDetail defective : defectives) {
                        Integer weldindex = defective.getWeldindex();
                        String qcTaskId = weldCodeToId.get(String.valueOf(weldindex));
                        if (StringUtils.isNotBlank(qcTaskId)) {
                            qcTaskDetectionsToDb.add(buildQcTaskDetection(userNamesByIds, defective.getIspass() ? "0" : "1", String.valueOf(weldindex), qcTaskId, detection.getEnddt()));
                            if (!StringUtils.isAllBlank(defective.getDefective(), defective.getImagename())) {
                                qcDefectRecords.add(buildQcDefectRecord(defective, qcTaskId, detection));
                            }
                        }
                    }
                }

                if (!qcTaskDetectionsToDb.isEmpty()) {
                    batchSave(qcTaskDetectionsToDb, NameSpaceEnum.WeldQcTask);
                }
                if (!qcDefectRecords.isEmpty()) {
                    batchSave(qcDefectRecords, NameSpaceEnum.QcDefectRecord);
                }
                scadaReportForXbk(qcTaskDetections);
                //返修
                generateRepairTask(userNamesByIds, qcTaskDetectionsToDb, qcDefectRecords);
                result.put("code", 100);
                result.put("msg", "成功!");
                return result;
            }
        });
    }

    public void scadaReportForXbk(List<QcTaskDetection> qcTaskDetections) {
        Set<String> zzpIds = qcTaskDetections.stream().map(QcTaskDetection::getZzpId).collect(Collectors.toSet());
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLLJEJKGLXBK.getNameSpace());
        RetrieveResult retrieve = lcp.retrieve(new ArrayList<>(zzpIds));
        if (retrieve != null) {
            HashMap<String, IEntityData> zppIdData = retrieve.getDatas();
            if (zppIdData != null && !zppIdData.isEmpty()) {
                for (String s : zppIdData.keySet()) {
                    IEntityData entityData = zppIdData.get(s);
                    entityData.setValue("MomFilmReviewReturnMessage", "103:scada已报工.");
                    Object momRepairFrequency = entityData.getValue("MomRepairFrequency");
                    Integer repairFrequencyFromDb = Optional.ofNullable(momRepairFrequency).map(x -> {
                        int z = 0;
                        if (x.getClass().isAssignableFrom(BigDecimal.class)) {
                            z = ((BigDecimal) x).intValue();
                        } else {
                            z = (Integer) x;
                        }
                        return z;
                    }).orElse(0);
                    entityData.setValue("MomRepairFrequency", repairFrequencyFromDb + 1);
                }
                lcp.save();
            }
        }
    }

    public void generateRepairTask(String userNamesByIds, List<QcTaskDetection> qcTaskDetectionsToDb, List<QcDefectRecord> qcDefectRecords) {
        Set<String> unQualifiedIds = qcTaskDetectionsToDb.stream().filter(x -> "1".equals(x.getQualified())).map(QcTaskDetection::getId).collect(Collectors.toSet());
        if (!CollectionUtils.isEmpty(unQualifiedIds)) {
            Map<String, String> weldQcTaskId2ImgName = qcDefectRecords.stream().collect(Collectors.toMap(QcDefectRecord::getWeldQcTaskId, QcDefectRecord::getImageName));
            String repairSql = "select wt.id weldQcTaskId,xb.MOMPARTDRAWINGNUMBER      AS    MomComponentDrawingNo , xb.MOMPARTNAME as    MomComponentName , xb.MOMBY1 MomExtensionPlanId , xb.MOMTUBECOILTAILCODE MomTailCode , xb.MOMTUBECOILTOPCODE MomHeaderCode , wt.JOBNUMBER as    MomJobNumber , wt.PROJECTNAME MomProjectName , wt.PARTDRAWINGNAME MomPartName , wt.PARTDRAWINGNUMBER MomPartDrawingNo , wt.PARTORDERID as    MomPartOrderPlanId , jc.MOMBATCHPRODUCTIONORDERID as    MomBatchComponentOrderId , wt.WELDTYPENAME weldTypeName,wt.ZZPID MomZzpId , jc.MOMSPELLINGID MomSpellingId , pf.MOMNONUMBER MomNoNumber , wt.MOMWORKSHOPID WorkshopId , wt.WELDDETAILID hfmxId , wt.BASEMETAL mrl, 'φ' || wt.BASEMETALDIAMETER || '×' || wt.BASEMETALTHICKNESS spec from DGMOMPTDGMOMGLLJEJKGLXBK xb left join DGMOMPTWELDQCTASK wt  on xb.id = wt.ZZPID LEFT JOIN DGMOMPTDGMOMGLLJSCZXJCBJH jc on jc.id = xb.MOMBY1 LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pf on pf.id = jc.MOMSPELLINGID where wt.id in (" + unQualifiedIds.stream().map(x -> "'" + x + "'").collect(Collectors.joining(",")) + ")  and (xb.MOMDATASTATE is null or xb.MOMDATASTATE = '0')  and (pf.MOMDATASTATE is null or pf.MOMDATASTATE = '0')  and (jc.MOMDATASTATE is null or jc.MOMDATASTATE = '0') and wt.PARTDRAWINGNUMBER is not null  and wt.JOBNUMBER is not null and xb.MOMPARTDRAWINGNUMBER is not null";
            List<RepairTask> repairTasks = sqlQuery(repairSql, new BaseConvertToList<RepairTask>() {
            });
            if (!CollectionUtils.isEmpty(repairTasks)) {
                RepairTask repairTaskToDb = repairTasks.get(0);
                repairTaskToDb.setMomDetectionUser(userNamesByIds);
                Map<String, List<RepairTask>> jnPwnCwnGroup = repairTasks.stream().collect(Collectors.groupingBy(x -> x.getMomJobNumber() + "|" + x.getMomPartDrawingNo() + "|" + x.getMomComponentDrawingNo()));
                List<RepairTaskDetail> newRepairTaskDetails = new ArrayList<>();
                jnPwnCwnGroup.forEach((jnPwnCwn, repairTask) -> {
                    repairTask.forEach(x -> {
                        RepairTaskDetail newRepairTaskDetail = new RepairTaskDetail();
                        newRepairTaskDetail.setWeldQcTaskId(x.getWeldQcTaskId());
                        newRepairTaskDetail.setWeldDetailId(x.getHfmxId());
                        newRepairTaskDetail.setWeldTypeName(x.getWeldTypeName());
                        newRepairTaskDetail.setMaterialGroup(x.getMrl());
                        newRepairTaskDetail.setSpecificationGroup(x.getSpec());
                        newRepairTaskDetail.setWorkshopId(x.getWorkshopId());
                        newRepairTaskDetail.setPhotoNumber(weldQcTaskId2ImgName.get(x.getWeldQcTaskId()));
                        newRepairTaskDetails.add(newRepairTaskDetail);
                    });
                });
                if (!CollectionUtils.isEmpty(newRepairTaskDetails)) {
                    repairTaskToDb.setRepairTaskDetails(newRepairTaskDetails);
                    save(repairTaskToDb, NameSpaceEnum.DGMOMGLLXFXRW);
                }
            }

        }
    }

    private QcTaskDetection buildQcTaskDetection(String userNamesByIds, String qualified, String weldCode, String qcTaskId, String scadaReportDate) {
        QcTaskDetection qcTaskDetection = new QcTaskDetection();
        qcTaskDetection.setTaskStatus(QcTaskStatus.PPWG.status);
        qcTaskDetection.setScadaReport("1");
        qcTaskDetection.setQualified(qualified);
        qcTaskDetection.setCurrentWorker(userNamesByIds);
        qcTaskDetection.setId(qcTaskId);
        if (StringUtils.isNotBlank(scadaReportDate)) {
            qcTaskDetection.setScadaReportDate(Date.from(LocalDateTime.parse(scadaReportDate, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).atZone(ZoneId.systemDefault()).toInstant()));
        } else {
            qcTaskDetection.setScadaReportDate(new Date());
        }
        qcTaskDetection.setWeldCode(weldCode);
        return qcTaskDetection;
    }

    private QcDefectRecord buildQcDefectRecord(DetectionDetail defective, String qcTaskId, Detection detection) {
        QcDefectRecord qcDefectRecord = new QcDefectRecord();
        qcDefectRecord.setDefectDesc(defective.getDefective());
        qcDefectRecord.setImageName(defective.getImagename());
        qcDefectRecord.setWeldQcTaskId(qcTaskId);
        qcDefectRecord.setRemark(detection.getLine_name() + "--" + detection.getTeamplanid() + "--" + detection.getEnddt());
        return qcDefectRecord;
    }

    private String checkDetection(Detection detection) {
        if (StringUtils.isBlank(detection.getQrcode())) {
            return "参数qrcode不能为空.";
        }
        if (StringUtils.isBlank(detection.getWorkers())) {
            return "参数workers不能为空.";
        }
        if (Objects.isNull(detection.getPassed())) {
            return "参数passed不能为空.";
        }
        List<DetectionDetail> defectives = detection.getDefectives();
        if (!CollectionUtils.isEmpty(defectives)) {
            if (defectives.stream().anyMatch(x -> Objects.isNull(x.getIspass()) || Objects.isNull(x.getWeldindex()))) {
                return "参数ispass、weldindex不能为空.";
            }
        }
        return "";
    }

    @Override
    public List<FlawDetectBatchNo> findFlawDetectModelBatchNo(String weldQcTaskId) {
        return beginBefSession(new CallBackReturn<List<FlawDetectBatchNo>>() {
            @Override
            public List<FlawDetectBatchNo> execute() {
//                FdReoportRecord;
                QcTask qcTask = getQcTask(weldQcTaskId);
                if (Objects.isNull(qcTask)) {
                    return null;
                }
                String allBatchNo = "select distinct MOMBATCHNO batchNo from DGMOMPTDGMOMGLLJEJKGLXBK where MOMJOBNUMBER = '" + qcTask.getJobNumber() + "' and MOMCOMPONENTDRAWINGNO = '" + qcTask.getPartDrawingNumber() + "' and momMaterialForm = '2' and MOMRELATEDPROCESSES = '装配' and momMaterialType = '1' and MOMBATCHNO is not null";
                List<FlawDetectBatchNo> flawDetectBatchNos = sqlQuery(allBatchNo, new BaseConvertToList<FlawDetectBatchNo>() {
                });
                List<FlawDetectReportLog> logs = getManyByEntityFilter(NameSpaceEnum.FdReoportRecord, getEntityFilter(Arrays.asList("weldQcTaskId"), Arrays.asList(weldQcTaskId)), new BaseConverter<FlawDetectReportLog>() {
                });
                List<String> reportedBatchNos = logs.stream().map(FlawDetectReportLog::getBatchNo).distinct().collect(Collectors.toList());
                flawDetectBatchNos.stream().forEach(x -> {
                    x.setHasReported(reportedBatchNos.contains(x.getBatchNo()));
                });
                return flawDetectBatchNos;
            }
        });
    }

    @Override
    public void flawDetectModelTypeIn(FlawDetectQcReportDto flawDetectQcReportDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                checkFlawDetectQcReportDto(flawDetectQcReportDto);
                List<String> ids = flawDetectQcReportDto.getIds();
                for (String id : ids) {
                    List<String> reportWorkerIds = flawDetectQcReportDto.getReportWorkerIds();
                    handleQcTask(id, flawDetectQcReportDto.getQdtDefaultId(), flawDetectQcReportDto.getQualified(), true, QcTaskStatus.YPG, getWeldTaskStatus(id, QcReportType.TypeIn, QcTaskTypeRecord.NORMAL), reportWorkerIds);
                    List<String> relationIds = Arrays.asList(id);
                    handleQcReportRecord("", reportWorkerIds, relationIds, QcTaskTypeRecord.NORMAL, QcReportType.TypeIn);
                    handelQcTypeInResults(relationIds, flawDetectQcReportDto.getQcTypeInResults());
                    recordReportingWorkers(id, reportWorkerIds);
                    saveFlawDetectReportLog(id, flawDetectQcReportDto.getBatchNo());
                }
            }
        });
    }

    public void saveFlawDetectReportLog(String id, List<String> batchNos) {
        String deleteOldLogBql = "delete from FdReoportRecord.FdReoportRecord where WELDQCTASKID = @weldQcTaskId";
        bqlExecute(deleteOldLogBql, Arrays.asList(NameSpaceEnum.FdReoportRecord), Arrays.asList("weldQcTaskId"), Arrays.asList(id));
        List<FlawDetectReportLog> flawDetectReportLogs = new ArrayList<>();
        for (String batchNo : batchNos) {
            FlawDetectReportLog flawDetectReportLog = new FlawDetectReportLog();
            flawDetectReportLog.setBatchNo(batchNo);
            flawDetectReportLog.setWeldQcTaskId(id);
            flawDetectReportLogs.add(flawDetectReportLog);
        }
        batchSave(flawDetectReportLogs, NameSpaceEnum.FdReoportRecord);
    }

    private void checkFlawDetectQcReportDto(FlawDetectQcReportDto flawDetectQcReportDto) {
        if (CollectionUtils.isEmpty(flawDetectQcReportDto.getIds())
                || CollectionUtils.isEmpty(flawDetectQcReportDto.getReportWorkerIds())
                || CollectionUtils.isEmpty(flawDetectQcReportDto.getBatchNo())
                || CollectionUtils.isEmpty(flawDetectQcReportDto.getQcTypeInResults())
                || flawDetectQcReportDto.getQcTypeInResults().stream().anyMatch(x -> StringUtils.isAnyBlank(x.getQcGroupName(), x.getQcItemName()))
        ) {
            throw new RuntimeException("部分参数为空.");
        }
    }

    /**
     * 报检
     *
     * @param ids
     */
    @Override
    public void reportForInspection(List<String> ids) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (CollectionUtils.isEmpty(ids)) {
                    throw new RuntimeException("ids参数为空!");
                }
                for (String id : ids) {
                    reportForInspection(id, true);
                }
            }
        });

    }

    public void reportForInspection(String id, boolean checkStatus) {
        paramRequired(id, "id");
        checkExistById(id, NameSpaceEnum.WeldQcTask);
        QcTask qcTask = getQcTask(id);
        if (checkStatus) {
            checkTaskStatus(qcTask.getTaskStatus(), QcTaskStatus.DBJ);
        }
        String userId = CAFContext.current.getUserId();
        qcTask.setDeclaranter(getUserNamesByIds(Arrays.asList(userId)));
        qcTask.setDeclaranterId(userId);
        qcTask.setDeclarantTime(new Date());
        qcTask.setTaskStatus(QcTaskStatus.YBJ.status);
        saveQcTask(qcTask);
    }

    /**
     * 派工
     *
     * @param qcDispatchDtos
     */
    @Override
    public void qcDispatch(List<QcDispatchDto> qcDispatchDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (QcDispatchDto qcDispatchDto : qcDispatchDtos) {
                    doDispatch(qcDispatchDto, true);
                }
            }
        });

    }

    public void doDispatch(QcDispatchDto qcDispatchDto, boolean checkStatus) {
        String id = qcDispatchDto.getId();
        String dispatchWorker = qcDispatchDto.getDispatchWorker();
        checkQcDispatchDtoParam(id, dispatchWorker);
        checkExistById(id, NameSpaceEnum.WeldQcTask);
        QcTask qcTask = getQcTask(id);
        if (checkStatus) {
            checkTaskStatus(qcTask.getTaskStatus(), QcTaskStatus.YBJ);
        }
        qcTask.setDispatchWorker(getUserNamesByIds(Arrays.asList(dispatchWorker)));
        qcTask.setDispatchWorkerId(dispatchWorker);
        qcTask.setDispatchTime(qcDispatchDto.getDispatchTime() == null ? new Date() : qcDispatchDto.getDispatchTime());
        qcTask.setTaskStatus(QcTaskStatus.YPG.status);
        saveQcTask(qcTask);
    }

    /**
     * 普通质检录入
     *
     * @param qcReportDto
     */
    @Override
    public void normalTypeIn(QcReportDto qcReportDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String idP = qcReportDto.getId();
                if (StringUtils.isEmpty(idP)) {
                    throw new RuntimeException("id参数为空!");
                }
                String[] ids = idP.split(",");
                List<QcTask> qcTasks = new ArrayList<>();
                typeInOne(qcTasks, ids[0], qcReportDto);

                ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
                HttpServletRequest request = requestAttributes.getRequest();
                String cookies = request.getHeader("Cookie");
                Map<String, String> headers2 = createHeaders2();

                CompletableFuture future = CompletableFuture.supplyAsync(() -> {
                    SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                    JpaTransaction tran = JpaTransaction.getTransaction();
                    try {
                        tran.begin(TransactionPropagation.REQUIRED);
                        if (ids.length > 1) {
                            for (int i = 1; i < ids.length; i++) {
                                typeInOne(qcTasks, ids[i], qcReportDto);
                            }
                            recordReportingWorkers(ids, getUserNamesByIds(qcReportDto.getReportWorkerIds()), headers2);
                        }

                        if (!qcTasks.isEmpty()) {
                            QcTask task = qcTasks.get(0);

                            String momWorkshopId = task.getMomWorkshopId();
                            String workShopShortNameById = getWorkShopShortNameById(momWorkshopId);
                            boolean ws104 = "104".equals(workShopShortNameById);
                            if (ws104) {
                                logger.error("do Request UpdateNextOrderStatus begin.");
                                String serverRealIp = getServerRealIp();
                                try {
                                    for (QcTask qcTask : qcTasks) {
                                        doRequestUpdateNextOrderStatus(qcTask.getDispatchOrderId(), cookies, serverRealIp.equals("192.168.132.31") ? "10.81.132.33" : serverRealIp);
                                    }
                                } catch (Exception e) {
                                    logger.error("do Request UpdateNextOrderStatus error:{}.", e.getMessage());
                                }
                                logger.error("do Request UpdateNextOrderStatus end.");
                            }
                            if ("103".equals(workShopShortNameById)) {
                                String qcFormTemplateName = task.getQcFormTemplateName();
                                String partOrderId = task.getPartOrderId();
                                if (qcFormTemplateName.contains("水冷壁完工检查记录")) {
                                    String finishSql = "update DGMOMPTDGMOMGLCLFSCGL set MOMBY1 = '3' where id = '" + partOrderId + "'";
                                    sqlExecute(finishSql);
                                }
                            }
                        }
                        tran.commit();
                    } catch (Exception e) {
                        tran.rollback();
                        logger.error("BaseService: " + e.getMessage());
                        throw e;
                    } finally {
                        SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
                    }
                    return true;
                }).whenComplete((v, e) -> {
                    if (e == null) {
                        logger.error("批量报工：" + v.toString());
                    } else {
                        logger.error("批量报工：" + e.getMessage());
                    }
                });
            }
        });
    }

    public void typeInOne(List<QcTask> qcTasks, String id, QcReportDto qcReportDto) {
        List<String> reportWorkerIds = qcReportDto.getReportWorkerIds();
        if (CollectionUtils.isEmpty(reportWorkerIds)) {
            throw new RuntimeException("reportWorkerIds参数为空!");
        }
        QcTask qcTask = handleQcTask(id, qcReportDto.getQdtDefaultId(), qcReportDto.getQualified(), false, QcTaskStatus.YPG, getWeldTaskStatus(id, QcReportType.TypeIn, QcTaskTypeRecord.NORMAL), reportWorkerIds);
        String actualStandardId = qcReportDto.getActualStandardId();
        if (StringUtils.isNotBlank(actualStandardId)) {
            qcTask.setActualStandardId(actualStandardId);
            qcTask.setActualStandardName(qcReportDto.getActualStandardName());
            saveQcTask(qcTask);
        }
        List<String> relationIds = Arrays.asList(id);
        handleQcReportRecord(qcReportDto.getQcReportingDate(), reportWorkerIds, relationIds, QcTaskTypeRecord.NORMAL, QcReportType.TypeIn);
        handelQcTypeInResults(relationIds, qcReportDto.getQcTypeInResults());
        //更新线边库
        updateXbkQualifiedByWeldQcTaskId(id);
        qcTasks.add(qcTask);
    }

    @Override
    public void withdrawTypeIn(List<String> ids) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (String id : ids) {
                    paramRequired(id, "id");
                    checkExistById(id, NameSpaceEnum.WeldQcTask);
                    QcTask qcTask = getQcTask(id);
                    String taskStatus = qcTask.getTaskStatus();
                    if (QcTaskStatus.LRWG.status.equals(taskStatus)
                            || QcTaskStatus.PPWG.status.equals(taskStatus)) {
                        qcTask.setTaskStatus(QcTaskStatus.YPG.status);
                        qcTask.setTypeInDate(null);
                        qcTask.setQualified("0");

                        String qcTaskType = qcTask.getQcTaskType();
                        boolean weldType = QcTaskTypeRecord.WELD.status.equals(qcTaskType);
                        List<WeldSliceBit> weldSliceBits = null;
                        if (weldType) {
                            weldSliceBits = sqlQuery("select id from DGMOMPTWELDSLICEBIT where WELDQCTASKID = '" + id + "'", new BaseConvertToList<WeldSliceBit>() {
                            });
                            if (weldSliceBits.isEmpty()) {
                                throw new RuntimeException("未找到片位数据.");
                            }
                        }

                        List<String> relationIds = weldType ? weldSliceBits.stream().map(WeldSliceBit::getId).collect(Collectors.toList()) : Arrays.asList(id);
                        deleteQcReportRecordByReportSourceId(relationIds);
                        deleteQcTypeInResultsByQcRelationId(relationIds);
                        if (!CollectionUtils.isEmpty(weldSliceBits)) {
                            batchDeleteByIds(weldSliceBits.stream().map(WeldSliceBit::getId).collect(Collectors.toList()), NameSpaceEnum.WeldSliceBit);
                        }

                        save(qcTask, NameSpaceEnum.WeldQcTask);
                        logger.error(" user: {} withdraw TypeIn with id: {}", CAFContext.current.getUserId(), id);
                    }
                }
            }
        });
    }

    public void updateXbkQualifiedByWeldQcTaskId(String id) {
        QcTask qcTask = getQcTask(id);
        String taskAssemblyBatchNo = qcTask.getAssemblyBatchNo();
        if (StringUtils.isNotBlank(taskAssemblyBatchNo)) {
            String jobNumber = qcTask.getJobNumber();
            String partDrawingNumber = qcTask.getPartDrawingNumber();
            String unQualifiedTotalSql = "select count(id) unQualifiedTotal from DGMOMPTWELDQCTASK where JOBNUMBER = '" + jobNumber + "' and PARTDRAWINGNUMBER = '" + partDrawingNumber + "' and ASSEMBLYBATCHNO = '" + taskAssemblyBatchNo + "' and QUALIFIED in ('%s')";
            int unQualifiedTotal = sqlExecuteCount(String.format(unQualifiedTotalSql, "1"));
            if (unQualifiedTotal > 0) {
                updateXbkQualified(taskAssemblyBatchNo, jobNumber, partDrawingNumber, "0");
            } else {
                boolean noneQcCheck = sqlExecuteCount(String.format(unQualifiedTotalSql, "2")) == 0;
                if (noneQcCheck && sqlExecuteCount(String.format(unQualifiedTotalSql, "0")) > 0) {
                    updateXbkQualified(taskAssemblyBatchNo, jobNumber, partDrawingNumber, "1");
                }
            }
        }
    }

    public void updateXbkQualified(String taskAssemblyBatchNo, String jobNumber, String partDrawingNumber, String qualified) {
        String updateXbkQualifiedSql = "update DGMOMPTDGMOMGLLJEJKGLXBK set QUALIFIED = '" + qualified + "' where MOMJOBNUMBER = '" + jobNumber + "' and MOMCOMPONENTDRAWINGNO = '" + partDrawingNumber + "' and MOMBATCHNO = '" + taskAssemblyBatchNo + "'";
        sqlExecute(updateXbkQualifiedSql);
    }
    /*
     *//**
     * 普通质检 评片
     *
     * @param qcCheckInDtos
     *//*
    @Override
    public void normalCheckIn(List<QcCheckInDto> qcCheckInDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (QcCheckInDto qcCheckInDto : qcCheckInDtos) {
                    String id = qcCheckInDto.getId();
                    handleQcTask(id, QcTaskStatus.YPG, QcTaskStatus.PPWG);
                    List<String> reportWorkerIds = Arrays.asList(CAFContext.current.getUserId());
                    List<String> relationIds = Arrays.asList(id);
                    handleQcReportRecord(reportWorkerIds, relationIds, QcTaskTypeRecord.NORMAL, QcReportType.CheckIn);
                }
            }
        });
    }*/

    /**
     * 探伤质检 评片
     *
     * @param qcCheckInDtos
     */
    @Override
    public void weldCheckIn(List<QcCheckInDto> qcCheckInDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                Set<String> ids = qcCheckInDtos.stream().map(QcCheckInDto::getId).collect(Collectors.toSet());
                if (CollectionUtils.isEmpty(ids) || ids.size() != 1) {
                    throw new RuntimeException("参数[id]有误!");
                }
                if (qcCheckInDtos.stream().anyMatch(q -> StringUtils.isEmpty(q.getQualified()) || !QUALIFIED_ENUM.contains(q.getQualified()))) {
                    throw new RuntimeException("参数[qualified]有误!");
                }
                List<String> qcTaskId = new ArrayList<>(ids);
                String id = qcTaskId.get(0);
                List<String> reportWorkerIds = Arrays.asList(CAFContext.current.getUserId());
                for (QcCheckInDto qcCheckInDto : qcCheckInDtos) {
                    List<String> relationIds = Arrays.asList(qcCheckInDto.getSliceBitId());
                    handleQcReportRecord("", reportWorkerIds, relationIds, QcTaskTypeRecord.WELD, QcReportType.CheckIn);
                }
                List<WeldSliceBit> weldSliceBits = handleWeldSliceBitsCheckIn(id, reportWorkerIds, qcCheckInDtos.stream().map(QcCheckInDto::getSliceBitId).collect(Collectors.toList()), qcCheckInDtos.stream().map(QcCheckInDto::getQualified).collect(Collectors.toList()));
                handleQcTask(id, false, QcTaskStatus.LRWG, getWeldTaskStatus(id, QcReportType.CheckIn, QcTaskTypeRecord.WELD), reportWorkerIds);
                updateQcTaskForSliceBits(id, weldSliceBits);
            }
        });
    }

    @Override
    public JSONObject weldCheckInOther(List<QcCheckInDtoOther> qcCheckInDtos) {
        return beginBefSessionWithTransaction(new CallBackReturn<JSONObject>() {
            @Override
            public JSONObject execute() {
                JSONObject result = new JSONObject();
                result.put("code", 500);
                if (qcCheckInDtos.stream().anyMatch(q -> StringUtils.isEmpty(q.getId()))) {
                    result.put("msg", "参数[id]有误!");
                    return result;
                }
                if (qcCheckInDtos.stream().anyMatch(q -> StringUtils.isEmpty(q.getQualified()) || !QUALIFIED_ENUM.contains(q.getQualified()))) {
                    result.put("msg", "参数[qualified]有误!");
                    return result;
                }

                for (QcCheckInDtoOther qcCheckInDto : qcCheckInDtos) {
                    QcTask qcTask = getQcTask(qcCheckInDto.getId());
                    if (Objects.isNull(qcTask)) {
                        result.put("msg", "通过id[" + qcCheckInDto.getId() + "],查无任务.");
                        return result;
                    }
                    qcTask.setQualified(qcCheckInDto.getQualified());
                    saveQcTask(qcTask);
                }

                result.put("code", 200);
                result.put("msg", "操作成功!");
                return result;
            }
        });

    }

    /**
     * 探伤质检 评片
     *
     * @param qcCheckInDtos
     */
    @Override
    public void weldGqCheckIn(List<QcCheckInDto> qcCheckInDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (qcCheckInDtos.stream().anyMatch(q -> StringUtils.isEmpty(q.getQualified()) || !QUALIFIED_ENUM.contains(q.getQualified()))) {
                    throw new RuntimeException("参数[qualified]有误!");
                }
                List<String> reportWorkerIds = Arrays.asList(CAFContext.current.getUserId());
                for (QcCheckInDto qcCheckInDto : qcCheckInDtos) {
                    String id = qcCheckInDto.getId();
                    if (StringUtils.isEmpty(id)) {
                        throw new RuntimeException("参数[id]有误,不能为空!");
                    }
                    List<String> relationIds = Arrays.asList(qcCheckInDto.getSliceBitId());
                    handleQcReportRecord("", reportWorkerIds, relationIds, QcTaskTypeRecord.WELD, QcReportType.CheckIn);
                    List<WeldSliceBit> weldSliceBits = handleWeldSliceBitsCheckIn(id, reportWorkerIds, Arrays.asList(qcCheckInDto.getSliceBitId()), Arrays.asList(qcCheckInDto.getQualified()));
                    handleQcTask(id, false, QcTaskStatus.LRWG, getWeldTaskStatus(id, QcReportType.CheckIn, QcTaskTypeRecord.WELD), reportWorkerIds);
                    updateQcTaskForSliceBits(id, weldSliceBits);
                }
            }
        });
    }

    public void updateQcTaskForSliceBits(String id, List<WeldSliceBit> weldSliceBits) {
        boolean allQualified = weldSliceBits.stream().allMatch(a -> "0".equals(a.getCheckInResult()));
        QcTask qcTask = getQcTask(id);
        qcTask.setQualified(allQualified ? "2" : "1");
        qcTask.setFinishSliceBitsLen((qcTask.getFinishSliceBitsLen() == null ? 0 : qcTask.getFinishSliceBitsLen()) + weldSliceBits.stream().filter(w -> !w.getRepeatCheckIn()).mapToInt(q -> q.getSliceBitLength() == null ? 0 : q.getSliceBitLength()).sum());
        qcTask.setFinishSliceBitsNum((qcTask.getFinishSliceBitsNum() == null ? 0 : qcTask.getFinishSliceBitsNum()) + (int) weldSliceBits.stream().filter(w -> !w.getRepeatCheckIn()).count());
        qcTask.setUnqualifiedLen((qcTask.getUnqualifiedLen() == null ? 0 : qcTask.getUnqualifiedLen()) + weldSliceBits.stream().filter(w -> !w.getRepeatCheckIn()).filter(w -> "1".equals(w.getCheckInResult())).mapToInt(q -> q.getSliceBitLength() == null ? 0 : q.getSliceBitLength()).sum());
        qcTask.setUnqualifiedNum((qcTask.getUnqualifiedNum() == null ? 0 : qcTask.getUnqualifiedNum()) + (int) weldSliceBits.stream().filter(w -> !w.getRepeatCheckIn()).filter(w -> "1".equals(w.getCheckInResult())).count());
        saveQcTask(qcTask);
    }

    @Override
    public QcWeldPipeTaskData queryQcWeldTask(QcWeldPipeTaskParam qcWeldPipeTaskParam) {
        return beginBefSession(new CallBackReturn<QcWeldPipeTaskData>() {
            @Override
            public QcWeldPipeTaskData execute() {
                QcWeldPipeTaskData qcWeldPipeTaskData = new QcWeldPipeTaskData();
                RowCount rowCount = new RowCount();
                RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
                Pagination pagination = qcWeldPipeTaskParam.getPagination();
                String weldPipeTaskSql = getWeldPipeTaskSql(qcWeldPipeTaskParam);
                List<QcWeldPipeTask> qcWeldPipeTasks = bqlQueryByPagination(weldPipeTaskSql, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.DGMOMGLLJEJKGLXBK), new BaseConvertToList<QcWeldPipeTask>() {
                }, pagination, rowCount, revisedPageNumber);

                if (!qcWeldPipeTasks.isEmpty()) {
                    qcWeldPipeTaskData.setPagination(pagination);
                    setBaseValueForQcWeldPipeTasks(qcWeldPipeTasks);
                    qcWeldPipeTaskData.setQcWeldPipeTasks(qcWeldPipeTasks);
                }
                pagination.setTotalCount(rowCount.number);
                pagination.setPageCount(revisedPageNumber.number);
                qcWeldPipeTaskData.setPagination(pagination);
                return qcWeldPipeTaskData;
            }
        });
    }

    @Override
    public QcTaskHtData queryHtQcWeldTask(QcWeldPipeTaskParam qcWeldPipeTaskParam) {
        return beginBefSession(new CallBackReturn<QcTaskHtData>() {
            @Override
            public QcTaskHtData execute() {
                String taskStatus = qcWeldPipeTaskParam.getTaskStatus();
                Date htBeginTime = qcWeldPipeTaskParam.getHtBeginTime();
                Date htEndTime = qcWeldPipeTaskParam.getHtEndTime();
                if (StringUtils.isBlank(taskStatus)) {
                    throw new RuntimeException("参数任务状态[taskStatus]为空.");
                }
                QcTaskHtData qcTaskHtData = new QcTaskHtData();
                Pagination pagination = qcWeldPipeTaskParam.getPagination();
                /*String bql = getQcTaskHtBql(qcWeldPipeTaskParam);
                List<QcTaskHt> qcTaskHts = bqlQueryByPagination(bql, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.dispatchOrder), new BaseConvertToList<QcTaskHt>() {
                }, pagination);
                qcTaskHts.forEach(x -> {
                    setHtFurnaceNumberAndHtPointCard(x);
                });*/


                String bql = getQcTaskHtSql(qcWeldPipeTaskParam);
                List<IDbParameter> idbps = Stream.of(getIDbParametersByFieldsAndValues(Arrays.asList("taskStatus"), Arrays.asList(taskStatus))).collect(Collectors.toList());
                if (htBeginTime != null) {
                    idbps.add(getBqlExecuter().makeInParam("htBeginTime", htBeginTime));
                }

                if (htEndTime != null) {
                    idbps.add(getBqlExecuter().makeInParam("htEndTime", htEndTime));
                }

                List<QcTaskHt> qcTaskHts = bqlQueryByPagination(bql, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.dispatchOrder, NameSpaceEnum.DGMOMGLSYMRCLLCB, NameSpaceEnum.DgYjyheatTreatment), new BaseConvertToList<QcTaskHt>() {
                }, pagination, idbps.stream().toArray(IDbParameter[]::new));
                qcTaskHtData.setPagination(pagination);
                qcTaskHts.forEach(x -> x.setHtPointCard(StringUtils.isBlank(x.getHtPointCard()) ? "" : (x.getHtPointCard() + "  " + (StringUtils.isBlank(x.getMomPage()) ? "" : x.getMomPage()))));
                qcTaskHtData.setQcTaskHts(qcTaskHts);
                return qcTaskHtData;
            }
        });
    }

    public void setHtFurnaceNumberAndHtPointCard(QcTaskHt x) {
        String id = x.getId();
        //自检
        String column = "MOMQCTASKID";
        String qcTaskType = x.getQcTaskType();
        if (com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.qcTask.QcTaskTypeRecord.NORMAL.status.equals(qcTaskType)) {
            column = "MOMQCTASKIDZJ";
        }

        String sql = "select distinct rcl.MOMHEATTREATMENTTIME htBeginTime,rcl.MOMCOMPLETETIME htEndTime,rcl.MOMFURNACEBATCH htFurnaceNumber,dk.MOMHEATNUMBER htPointCard from  DGMOMPTDGMOMGLSYMRCLLCB rcl left join DGMOMPTDGYJYHEATTREATMENT dk on dk.id = rcl.MOMSTANDARDCARDID where rcl." + column + " = '" + id + "'";
        List<QcTaskHt> qcTaskHts = sqlQuery(sql, new BaseConvertToList<QcTaskHt>() {
        });
        if (!CollectionUtils.isEmpty(qcTaskHts)) {
            QcTaskHt qcTaskHt = qcTaskHts.get(0);
            x.setHtFurnaceNumber(qcTaskHt.getHtFurnaceNumber());
            x.setHtPointCard(qcTaskHt.getHtPointCard());
            x.setHtBeginTime(qcTaskHt.getHtBeginTime());
            x.setHtEndTime(qcTaskHt.getHtEndTime());
        }
    }

    @NotNull
    private String getQcTaskHtBql(QcWeldPipeTaskParam qcWeldPipeTaskParam) {
        String bql = "select wqt.QCTASKTYPE qcTaskType,wqt.id id,wqt.QCFORMTEMPLATEID qcFormTemplateId,wqt.PACKAGENO packageNo,wqt.PACKAGENOID packageNoId,wqt.QCFORMTEMPLATENAME qcFormTemplateName,wqt.qcStandardId qcStandardId,wqt.qcStandardName qcStandardName,wqt.taskStatus taskStatus,wqt.jobNumber jobNumber,wqt.partDrawingNumber partDrawingNumber,do.COMPONENTDRAWINGNUMBER componentDrawingNumber,do.PROCESSNO processCode,do.processName processName,do.processSerialNumber processSerialNumber,wqt.qualified qualified,wqt.qcPointTypeName qcPointTypeName,wqt.assemblyBatchNo assemblyBatchNo from WeldQcTask.WeldQcTask wqt left join dispatchOrder.dispatchOrder do on wqt.DISPATCHORDERID = do.ID where 1=1";
        String qcFormTemplateId = qcWeldPipeTaskParam.getQcFormTemplateId();
        String qcFormTemplateName = qcWeldPipeTaskParam.getQcFormTemplateName();
        String jobNumber = qcWeldPipeTaskParam.getJobNumber();
        String partDrawingNumber = qcWeldPipeTaskParam.getPartDrawingNumber();
        String componentDrawingNumber = qcWeldPipeTaskParam.getComponentDrawingNumber();
        String assemblyBatchNo = qcWeldPipeTaskParam.getAssemblyBatchNo();
        String taskStatus = qcWeldPipeTaskParam.getTaskStatus();

        if (StringUtils.isNotBlank(qcFormTemplateId)) {
            bql += " and wqt.QCFORMTEMPLATEID = '" + qcFormTemplateId + "' ";
        }
        if (StringUtils.isNotBlank(qcFormTemplateName)) {
            bql += " and wqt.QCFORMTEMPLATENAME = '" + qcFormTemplateName + "' ";
        }
        if (StringUtils.isNotBlank(jobNumber)) {
            bql += " and wqt.JOBNUMBER like '%" + jobNumber + "%' ";
        }
        if (StringUtils.isNotBlank(partDrawingNumber)) {
            bql += " and wqt.PARTDRAWINGNUMBER like '%" + partDrawingNumber + "%' ";
        }
        if (StringUtils.isNotBlank(componentDrawingNumber)) {
            bql += " and do.COMPONENTDRAWINGNUMBER like '%" + componentDrawingNumber + "%' ";
        }
        if (StringUtils.isNotBlank(assemblyBatchNo)) {
            bql += " and wqt.assemblyBatchNo = '" + assemblyBatchNo + "' ";
        }
        if (StringUtils.isNotBlank(taskStatus)) {
            bql += " and wqt.taskStatus = '" + taskStatus + "' ";
        }
        return bql;
    }

    @NotNull
    private String getQcTaskHtSql(QcWeldPipeTaskParam qcWeldPipeTaskParam) {
        String bql = "SELECT dk.MOMPAGE momPage,wqt.qcTaskType AS qcTaskType,wqt.ID AS id,wqt.qcFormTemplateId AS qcFormTemplateId,wqt.packageNo  AS packageNo,wqt.packageNoId   AS packageNoId,wqt.qcFormTemplateName    AS qcFormTemplateName,wqt.qcStandardId          AS qcStandardId,wqt.qcStandardName        AS qcStandardName,wqt.taskStatus    AS taskStatus,wqt.jobNumber  AS jobNumber,wqt.partDrawingNumber     AS partDrawingNumber,do.componentDrawingNumber AS componentDrawingNumber,do.processNo   AS processCode,do.processName    AS processName,do.processSerialNumber    AS processSerialNumber,wqt.qualified  AS qualified,wqt.qcPointTypeName       AS qcPointTypeName,wqt.assemblyBatchNo       AS assemblyBatchNo,rcl.MOMHEATTREATMENTTIME  AS   htBeginTime,rcl.MOMCOMPLETETIME       AS   htEndTime,rcl.MOMFURNACEBATCH       AS   htFurnaceNumber,dk.MOMHEATNUMBER          AS   htPointCard from WeldQcTask.WeldQcTask wqt LEFT OUTER JOIN dispatchOrder.dispatchOrder do ON wqt.dispatchOrderId = do.ID LEFT OUTER JOIN DGMOMGLSYMRCLLCB.DGMOMGLSYMRCLLCB rcl ON (wqt.id = rcl.MOMQCTASKID or wqt.id = rcl.MOMQCTASKIDZJ) left join DgYjyheatTreatment.DgYjyheatTreatment dk on dk.id = rcl.MOMSTANDARDCARDID WHERE 1 = 1";
        String qcFormTemplateId = qcWeldPipeTaskParam.getQcFormTemplateId();
        String qcFormTemplateName = qcWeldPipeTaskParam.getQcFormTemplateName();
        String jobNumber = qcWeldPipeTaskParam.getJobNumber();
        String partDrawingNumber = qcWeldPipeTaskParam.getPartDrawingNumber();
        String componentDrawingNumber = qcWeldPipeTaskParam.getComponentDrawingNumber();
        String assemblyBatchNo = qcWeldPipeTaskParam.getAssemblyBatchNo();
        String taskStatus = qcWeldPipeTaskParam.getTaskStatus();
        String id = qcWeldPipeTaskParam.getId();
        String htFurnaceNumber = qcWeldPipeTaskParam.getHtFurnaceNumber();
        String packageNo = qcWeldPipeTaskParam.getPackageNo();
        Date htBeginTime = qcWeldPipeTaskParam.getHtBeginTime();
        Date htEndTime = qcWeldPipeTaskParam.getHtEndTime();
        Boolean nonNullPackageNo = qcWeldPipeTaskParam.getNonNullPackageNo();
        Boolean approvalHt = qcWeldPipeTaskParam.getApprovalHt();
        if (StringUtils.isNotBlank(qcFormTemplateId)) {
            bql += " and wqt.QCFORMTEMPLATEID = '" + qcFormTemplateId + "' ";
        }
        if (StringUtils.isNotBlank(id)) {
            bql += " and wqt.id = '" + id + "' ";
        }
        if (StringUtils.isNotBlank(qcFormTemplateName)) {
            bql += " and wqt.QCFORMTEMPLATENAME = '" + qcFormTemplateName + "' ";
        }
        if (StringUtils.isNotBlank(jobNumber)) {
            bql += " and wqt.JOBNUMBER like '%" + jobNumber + "%' ";
        }
        if (StringUtils.isNotBlank(partDrawingNumber)) {
            bql += " and wqt.PARTDRAWINGNUMBER like '%" + partDrawingNumber + "%' ";
        }
        if (StringUtils.isNotBlank(componentDrawingNumber)) {
            bql += " and do.COMPONENTDRAWINGNUMBER like '%" + componentDrawingNumber + "%' ";
        }
        if (StringUtils.isNotBlank(assemblyBatchNo)) {
            bql += " and wqt.assemblyBatchNo = '" + assemblyBatchNo + "' ";
        }
        if (StringUtils.isNotBlank(taskStatus)) {
            bql += " and wqt.taskStatus = @taskStatus";
        }

        if (StringUtils.isNotBlank(packageNo)) {
            bql += " and wqt.PACKAGENO like '%" + packageNo + "%' ";
        }

        if (StringUtils.isNotBlank(htFurnaceNumber)) {
            bql += " AND rcl.MOMFURNACEBATCH like '%" + htFurnaceNumber + "%' ";
        }

        if (htBeginTime != null) {
            bql += " AND rcl.MOMHEATTREATMENTTIME >= @htBeginTime";
        }

        if (htEndTime != null) {
            bql += " AND rcl.MOMCOMPLETETIME <= @htEndTime";
        }

        if (nonNullPackageNo && !approvalHt) {
            bql += " and wqt.PACKAGENO is not null ";
        }

        if (approvalHt) {
            bql += " and rcl.MomFurnaceBatch is not null ";
        }

        String orderBy = approvalHt ? "rcl.MomFurnaceBatch" : "wqt.PACKAGENO";

        bql += " order by " + orderBy + " desc ";
        return bql;
    }

    public void setBaseValueForQcWeldPipeTasks(List<QcWeldPipeTask> qcWeldPipeTasks) {
        String sql = "select to_char(NVL2(xbk.MOMFILMREVIEWRETURNMESSAGE, 1, 0)) hasFlawDetection,wqt.scadaReportDate scadaReportDate,wqt.TASKSTATUS taskStatus,wqt.sliceBitStatus sliceBitStatus,wqt.qcFormTemplateId qcFormTemplateId,wqt.QCSTANDARDID qcStandardId,wqt.id,xbk.MOMTUBECOILTOPCODE headerQrCode,xbk.MOMTUBECOILTAILCODE tailQrCode,xbk.MOMBY3 allCode,wqt.QUALIFIED qualified,wqt.JOBNUMBER jobNumber,wqt.PARTDRAWINGNUMBER partDrawingNumber,xbk.MOMPARTDRAWINGNUMBER componentDrawingNumber,xbk.MOMREPAIRFREQUENCY repairNum,xbk.id zzpId from WeldQcTask.WeldQcTask wqt,DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK xbk where wqt.ZZPID = xbk.id and (xbk.MOMDATASTATE = 0 or xbk.MOMDATASTATE is null) and wqt.FLAWNODE = '热处理前' and wqt.FLAWTYPE in ('RT','TOFT') and wqt.id = @oneId ";
        for (QcWeldPipeTask qcWeldPipeTask : qcWeldPipeTasks) {
            List<IEntityData> qwts = getManyByEntityFilter(NameSpaceEnum.WeldQcTask
                    , getEntityFilterExpress(Arrays.asList("zzpId", "flawNode", "flawType"), Arrays.asList(qcWeldPipeTask.getZzpId(), "热处理前", Arrays.asList("RT", "TOFT")), Arrays.asList(ExpressCompareType.Equal, ExpressCompareType.Equal, ExpressCompareType.In))
            );
            if (CollectionUtils.isEmpty(qwts)) {
                throw new RuntimeException("zppId[" + qcWeldPipeTask.getZzpId() + "],查询不到探伤任务.");
            }
            qcWeldPipeTask.setId(qwts.stream().map(x -> x.getID()).collect(Collectors.joining(",")));
            String id = qcWeldPipeTask.getId();
            String[] ids = id.split(",");
            String oneId = ids[0];
            logger.error("oneId:" + oneId);
            List<QcWeldPipeTask> oneQcWeldPipeTask = bqlQuery(sql, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.DGMOMGLLJEJKGLXBK), new BaseConvertToList<QcWeldPipeTask>() {
            }, Arrays.asList("oneId"), Arrays.asList(oneId));
            if (!CollectionUtils.isEmpty(oneQcWeldPipeTask)) {
                BeanUtils.copyProperties(oneQcWeldPipeTask.get(0), qcWeldPipeTask,
                        "id",
                        "weldsTotal",
                        "qualifiedTotal",
                        "noneQualifiedTotal",
                        "weldPipeRepair");
                Integer noneQualifiedTotal = qcWeldPipeTask.getNoneQualifiedTotal();
                qcWeldPipeTask.setQualified(noneQualifiedTotal == null || noneQualifiedTotal < 1 ? "0" : "1");
            }
        }
    }
/*
    private void buildWeldPipeTaskResult(List<QcWeldPipeTask> results, List<QcWeldPipeTask> qcWeldPipeTasks) {
        Map<String, List<QcWeldPipeTask>> xbkIdGroup = qcWeldPipeTasks.stream().collect(Collectors.groupingBy(QcWeldPipeTask::getZzpId));
        xbkIdGroup.forEach((xbkId, qwpts) -> {
            QcWeldPipeTask result = new QcWeldPipeTask();
            QcWeldPipeTask qwpt = qwpts.get(0);
            BeanUtils.copyProperties(qwpt, result);
            result.setQualified(qwpts.stream().filter(x -> "1".equals(x.getQualified())).count() > 0 ? "1" : "0");
            result.setWeldsTotal(qwpts.size());
            result.setQualifiedTotal((int) qwpts.stream().filter(x -> "0".equals(x.getQualified())).count());
            result.setNoneQualifiedTotal((int) qwpts.stream().filter(x -> "1".equals(x.getQualified())).count());
            result.setId(qwpts.stream().map(QcWeldPipeTask::getId).collect(Collectors.joining(",")));
            results.add(result);
        });
    }*/

    @NotNull
    private String getWeldPipeTaskSql(QcWeldPipeTaskParam qcWeldPipeTask) {
//        String sql = "select listagg(wqt.id,',') within group (order by wqt.id) as id,count(wqt.id) weldsTotal,count(CASE wqt.QUALIFIED WHEN '0' THEN '1' WHEN '2' THEN '1' ELSE null END) qualifiedTotal,count(CASE wqt.QUALIFIED WHEN '1' THEN '1' ELSE null END) noneQualifiedTotal from DGMOMPTWELDQCTASK wqt,DGMOMPTDGMOMGLLJEJKGLXBK xbk where wqt.ZZPID = xbk.id and (xbk.MOMDATASTATE = 0 or xbk.MOMDATASTATE is null) and wqt.FLAWNODE = '热处理前' and wqt.FLAWTYPE in ('RT', 'TOFT') ";
        String sql = "select xbk.id zzpId,count(wqt.id) weldsTotal,count(CASE wqt.QUALIFIED WHEN '0' THEN '1' WHEN '2' THEN '1' ELSE null END) qualifiedTotal,count(CASE wqt.QUALIFIED WHEN '1' THEN '1' ELSE null END) noneQualifiedTotal from WeldQcTask.WeldQcTask wqt,DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK xbk where wqt.ZZPID = xbk.id and (xbk.MOMDATASTATE = 0 or xbk.MOMDATASTATE is null) and wqt.FLAWNODE = '热处理前' and wqt.FLAWTYPE in ('RT', 'TOFT') AND xbk.MOMMATERIALFORM in ('0','1','7','8') ";
        String jobNumber = qcWeldPipeTask.getJobNumber();
        String partDrawingNumber = qcWeldPipeTask.getPartDrawingNumber();
        String componentDrawingNumber = qcWeldPipeTask.getComponentDrawingNumber();
        String qualified = qcWeldPipeTask.getQualified();
        String hasFlawDetection = qcWeldPipeTask.getHasFlawDetection();
        String allCode = qcWeldPipeTask.getAllCode();
        String taskStatus = qcWeldPipeTask.getTaskStatus();
        boolean codeBlank = StringUtils.isBlank(allCode);

        if (StringUtils.isNotBlank(jobNumber)) {
            sql += " and xbk.MOMJOBNUMBER = '" + jobNumber + "' ";
        }
        if (StringUtils.isNotBlank(partDrawingNumber)) {
            sql += " and xbk.MOMCOMPONENTDRAWINGNO = '" + partDrawingNumber + "' ";
        }

        if (StringUtils.isNotBlank(componentDrawingNumber)) {
            sql += " and xbk.MOMPARTDRAWINGNUMBER = '" + componentDrawingNumber + "' ";
        }

        if (!codeBlank) {
            sql += " and xbk.MOMBY3 like '%" + allCode + "%' ";
        }

        if (StringUtils.isNotBlank(taskStatus)) {
            sql += " and wqt.TASKSTATUS = '" + taskStatus + "' ";
        }

        if (StringUtils.isNotBlank(qualified)) {
            sql += " and wqt.QUALIFIED = '" + qualified + "' ";
        }

        if (StringUtils.isNotBlank(hasFlawDetection) && "0".equals(hasFlawDetection)) {
            sql += " and xbk.MOMFILMREVIEWRETURNMESSAGE is null ";
        }

        if (StringUtils.isNotBlank(hasFlawDetection) && "1".equals(hasFlawDetection)) {
            sql += " and xbk.MOMFILMREVIEWRETURNMESSAGE is not null ";
        }
        sql += " group by xbk.id  ";

        Integer weldsTotal = qcWeldPipeTask.getWeldsTotal();
        if (weldsTotal != null && weldsTotal > 0) {
            sql += " group by count(wqt.id) >=  " + weldsTotal;
        }
        return sql;
    }

    @NotNull
    private String getWeldPipeTaskSql(QcWeldPipeTask qcWeldPipeTask) {
        String sql = "select to_char(NVL2(xbk.MOMFILMREVIEWRETURNMESSAGE, 1, 0)) hasFlawDetection,wqt.TASKSTATUS taskStatus,wqt.sliceBitStatus sliceBitStatus,wqt.qcFormTemplateId qcFormTemplateId,wqt.QCSTANDARDID qcStandardId,wqt.id,xbk.MOMTUBECOILTOPCODE headerQrCode,xbk.MOMTUBECOILTAILCODE tailQrCode,xbk.MOMBY3 allCode,wqt.QUALIFIED qualified,wqt.JOBNUMBER jobNumber,wqt.PARTDRAWINGNUMBER partDrawingNumber,xbk.MOMPARTDRAWINGNUMBER componentDrawingNumber,xbk.MOMREPAIRFREQUENCY repairNum,xbk.id zzpId from DGMOMPTWELDQCTASK wqt,DGMOMPTDGMOMGLLJEJKGLXBK xbk where wqt.ZZPID = xbk.id and (xbk.MOMDATASTATE = 0 or xbk.MOMDATASTATE is null) and wqt.FLAWNODE = '热处理前' and wqt.FLAWTYPE in ('RT','TOFT') ";
        String jobNumber = qcWeldPipeTask.getJobNumber();
        String partDrawingNumber = qcWeldPipeTask.getPartDrawingNumber();
        String componentDrawingNumber = qcWeldPipeTask.getComponentDrawingNumber();
        String qualified = qcWeldPipeTask.getQualified();
        String hasFlawDetection = qcWeldPipeTask.getHasFlawDetection();
        String allCode = qcWeldPipeTask.getAllCode();
        boolean anyJPCBlank = StringUtils.isAnyBlank(jobNumber, partDrawingNumber);
        boolean codeBlank = StringUtils.isBlank(allCode);
        if (anyJPCBlank && codeBlank) {
            throw new RuntimeException("请输入[工号、部件图号]或[管圈条码]查询.");
        }

        if (!anyJPCBlank) {
            sql += " and xbk.MOMJOBNUMBER = '" + jobNumber + "' ";
            sql += " and xbk.MOMCOMPONENTDRAWINGNO = '" + partDrawingNumber + "' ";
            if (StringUtils.isNotBlank(componentDrawingNumber)) {
                sql += " and xbk.MOMPARTDRAWINGNUMBER = '" + componentDrawingNumber + "' ";
            }
        }
        if (!codeBlank) {
            sql += " and xbk.MOMBY3 like '%" + allCode + "%' ";
        }

        if (StringUtils.isNotBlank(qualified)) {
            sql += " and wqt.QUALIFIED = '" + qualified + "' ";
        }

        if (StringUtils.isNotBlank(hasFlawDetection) && "0".equals(hasFlawDetection)) {
            sql += " and xbk.MOMFILMREVIEWRETURNMESSAGE is null ";
        }

        if (StringUtils.isNotBlank(hasFlawDetection) && "1".equals(hasFlawDetection)) {
            sql += " and xbk.MOMFILMREVIEWRETURNMESSAGE is not null ";
        }
        sql += " order by wqt.TASKSTATUS ";
        return sql;
    }

    public void setWeldPipeRepair(String sql, QcWeldPipeTask x) {
        String id = x.getId();
        String[] idsArr = id.split(",");
        List<String> ids = Arrays.asList(idsArr);
        List<DynamicResultRow> resultRows = bqlQuery(sql, Arrays.asList(NameSpaceEnum.QcDefectRecord), Arrays.asList("weldQcTaskIds"), Arrays.asList(ids));
        if (!CollectionUtils.isEmpty(resultRows)) {
            WeldPipeRepair weldPipeRepair = new WeldPipeRepair();
            int size = resultRows.size();
            DynamicResultRow first = resultRows.get(0);
            DynamicResultRow end = resultRows.get(size - 1);
            Object flawDetectionWeldDate = first.get("flawDetectionWeldDate");
            if (Objects.nonNull(flawDetectionWeldDate)) {
                weldPipeRepair.setFirstDate(new Date(((Timestamp) flawDetectionWeldDate).getTime()));
            }
            weldPipeRepair.setFirstUser((String) first.get("flawDetectionUserName"));
            Object flawDetectionWeldDateLast = end.get("flawDetectionWeldDate");
            if (Objects.nonNull(flawDetectionWeldDateLast)) {
                weldPipeRepair.setLastDate(new Date(((Timestamp) flawDetectionWeldDateLast).getTime()));
            }
            weldPipeRepair.setLastUser((String) end.get("flawDetectionUserName"));
            x.setWeldPipeRepair(weldPipeRepair);
        }
    }

    public void groupTask(List<QcTask> qcTaskGroups) {
        // 关联工序 todo
        String queryTubeQcTask = "select qt.id id,qt.sliceBitStatus sliceBitStatus,qt.sDrawinglNumber sDrawinglNumber,qt.weldProcessName weldProcessName,qt.weldTotalNum weldTotalNum,qt.GENERATEQCREPORT generateQcReport,qt.WELDQCREPORTID weldQcReportId,qt.flawType flawType,qt.flawNode flawNode,qt.PROJECTNAME projectName,qt.JOBNUMBER jobNumber,qt.partDrawingNumber partDrawingNumber,qt.pDrawingNumber pDrawingNumber,qt.pDrawingName pDrawingName,qt.weldTypeName weldTypeName,qt.weldCodes weldCodes,qt.QCSTANDARDID qcStandardId,qt.qcStandardName qcStandardName,qt.weldingMethod weldingMethod,qt.QCFORMTEMPLATEID qcFormTemplateId,qt.qcFormTemplateName qcFormTemplateName,qt.currentworker currentWorker,qt.declaranter declaranter,qt.declaranttime declarantTime,qt.dispatchtime dispatchTime,qt.dispatchworker dispatchWorker,qt.flawprocessid flawProcessId,qt.flawprocessname flawProcessName,qt.qualified qualified,qt.samplingproportion samplingProportion,qt.taskstatus taskStatus,xbk.MOMTUBECOILTOPCODE headerQrCode,xbk.MOMTUBECOILTAILCODE tailQrCode from WeldQcTask.WeldQcTask qt left join DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK xbk on qt.zzpid = xbk.id where qt.QCTASKTYPE = 1 and qt.FLAWNODE = @flawNode and qt.FLAWTYPE = @flawType and xbk.MOMTUBECOILTOPCODE = @headerQcCode and xbk.MOMTUBECOILTAILCODE = @tailQcCode";
        List<String> fields = new ArrayList<>();
        fields.add("flawType");
        fields.add("flawNode");
        fields.add("tailQcCode");
        fields.add("headerQcCode");
        for (QcTask qcTaskGroup : qcTaskGroups) {
            List<String> values = new ArrayList<>();
            values.add(qcTaskGroup.getFlawType());
            values.add(qcTaskGroup.getFlawNode());
            values.add(qcTaskGroup.getTailQrCode());
            values.add(qcTaskGroup.getHeaderQrCode());
            List<QcTask> qcTasks = bqlQuery(queryTubeQcTask, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.DGMOMGLLJEJKGLXBK), new BaseConvertToList<QcTask>() {
            }, fields, values);
            if (qcTasks.isEmpty()) {
                throw new RuntimeException("分组查询错误!");
            }
            QcTask qt = qcTasks.get(0);
            BeanUtils.copyProperties(qt, qcTaskGroup, "extensionForm", "momLength");
            String sameWeldQcTaskIds = qcTasks.stream().map(QcTask::getId).distinct().collect(Collectors.joining(","));
            qcTaskGroup.setId(sameWeldQcTaskIds);
        }
    }

    @Override
    public List<WeldSliceBit> weldPreSlice(WeldSliceDto weldSliceDto) {
        return beginBefSession(new CallBackReturn<List<WeldSliceBit>>() {
            @Override
            public List<WeldSliceBit> execute() {
                return generateWeldSliceBits(weldSliceDto);
            }
        });
    }

    @Override
    public void weldDoTubeSlice(List<String> weldQcTaskIds) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (CollectionUtils.isEmpty(weldQcTaskIds)) {
                    throw new RuntimeException("参数weldQcTaskIds为空!");
                }
                List<WeldSliceDto> weldSliceDtos = buildWeldSliceDtos(weldQcTaskIds);
                for (WeldSliceDto weldSliceDto : weldSliceDtos) {
                    handleWeldSliceBits(weldSliceDto, true);
                }
            }
        });
    }

    @Override
    public List<WeldSliceBit> weldDoSlice(WeldSliceDto weldSliceDto) {
        return beginBefSession(new CallBackReturn<List<WeldSliceBit>>() {
            @Override
            public List<WeldSliceBit> execute() {
                return handleWeldSliceBits(weldSliceDto, false);
            }
        });
    }

    @Override
    public void weldDefaultDoSlice(WeldSliceDefaultDto weldSliceDefaultDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String weldQcTaskId = weldSliceDefaultDto.getWeldQcTaskId();
                if (StringUtils.isEmpty(weldQcTaskId)) {
                    throw new RuntimeException("参数weldQcTaskId为空!");
                }
                checkExistById(weldQcTaskId, NameSpaceEnum.WeldQcTask);
                WeldSliceBit weldSliceBit = buildWeldDefaultSlice(weldSliceDefaultDto);
                save(weldSliceBit, NameSpaceEnum.WeldSliceBit);

                int addSliceBitsNum = 1;
                addSliceBitNumToQcTask(weldQcTaskId, addSliceBitsNum);
            }
        });
    }

    public void addSliceBitNumToQcTask(String weldQcTaskId, int addSliceBitsNum) {
        QcTask qcTask = getQcTask(weldQcTaskId);
        Integer sliceBitsNum = qcTask.getSliceBitsNum();
        qcTask.setSliceBitsNum(getManyByEntityFilter(NameSpaceEnum.WeldSliceBit, getEntityFilter(Arrays.asList("weldQcTaskId"), Arrays.asList(weldQcTaskId)), new BaseConverter<WeldSliceBit>() {
        }).size());
        qcTask.setSliceBitStatus("1");
        save(qcTask, NameSpaceEnum.WeldQcTask);
    }

    @Override
    public void generateReport(List<String> ids) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                doGenerateReport(ids, "", true);
            }
        });
    }

    @Override
    public void generateReportWithHeatNumber(List<String> ids, String heatNumber) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                doGenerateReport(ids, heatNumber, false);
            }
        });
    }

    public void doGenerateReport(List<String> ids, String heatNumber, boolean normal) {

        if (CollectionUtils.isEmpty(ids)) {
            throw new RuntimeException("参数异常!");
        }
        boolean heatNumberBlank = StringUtils.isBlank(heatNumber);
        if (!normal && heatNumberBlank) {
            throw new RuntimeException("参数heatNumber为空!");
        }
        if (!heatNumberBlank) {
            String countSql = "select count(*) total from DGMOMPTWELDQCREPORT where HERTNUMBER = '" + heatNumber + "'";
            int i = sqlExecuteCount(countSql);
            if (i > 0) {
                throw new RuntimeException("参数heatNumber[" + heatNumber + "],已生成报告!");
            }
        }
        List<QcTask> qcTasks = getByIds(ids, NameSpaceEnum.WeldQcTask, new BaseConverter<QcTask>() {
        });
        if (CollectionUtils.isEmpty(qcTasks)) {
            throw new RuntimeException("通过ids[" + ids + "],查无数据!");
        }
        if (normal) {
            if (qcTasks.stream().anyMatch(qcTask -> !(QcTaskStatus.PPWG.status.equals(qcTask.getTaskStatus()) || QcTaskStatus.LRWG.status.equals(qcTask.getTaskStatus())))) {
                throw new RuntimeException(String.format("请选择已评片或已录入完工的数据!"));
            }
            long count = qcTasks.stream().map(qt -> (StringUtils.isBlank(qt.getFlawNode()) ? "" : qt.getFlawNode()) + (StringUtils.isBlank(qt.getFlawType()) ? "" : qt.getFlawType()) + qt.getJobNumber() + qt.getPartDrawingNumber() + qt.getQcFormTemplateName()).distinct().count();
            if (count != 1) {
                throw new RuntimeException(String.format("请选择相同工号、部件号、探伤节点、探伤类型、表单模板!"));
            }
        } else {
            if (qcTasks.stream().allMatch(qcTask -> !(QcTaskStatus.PPWG.status.equals(qcTask.getTaskStatus()) || QcTaskStatus.LRWG.status.equals(qcTask.getTaskStatus())))) {
                throw new RuntimeException(String.format("请选择已评片或已录入完工的数据!"));
            }
        }

        QcTask task = qcTasks.get(0);
        String reportCodeWithFactoryCode = getReportFactoryNumber(task.getMomWorkshopId());
        WeldQcReport weldQcReport = new WeldQcReport();
        BeanUtils.copyProperties(task, weldQcReport);
        weldQcReport.setWeldCodes(qcTasks.stream().map(QcTask::getWeldCode).distinct().collect(Collectors.joining(",")));
        weldQcReport.setWeldLength(new BigDecimal(qcTasks.stream().filter(qcTask -> qcTask.getWeldLength() != null).mapToInt(QcTask::getWeldLength).sum()));
        LocalDateTime now = LocalDateTime.now();
        String codeT = new Random()
                .ints(0, 10)
                .distinct()
                .limit(6)
                .collect(StringBuilder::new,
                        StringBuilder::append,
                        StringBuilder::append)
                .toString();
        weldQcReport.setReportCode(now.getYear() + "-" + reportCodeWithFactoryCode + "RTV-" + now.format(DateTimeFormatter.ofPattern("MMddHHmm")) + codeT);
        weldQcReport.setFormTemplateName(task.getQcFormTemplateName());
        QcFormTemplate qcFormTemplate = getById(task.getQcFormTemplateId(), NameSpaceEnum.QcFormTemplate, new BaseConverter<QcFormTemplate>() {
        });
        weldQcReport.setReportLinkUrl(Optional.ofNullable(qcFormTemplate).map(QcFormTemplate::getReportUrl).orElse(""));
        weldQcReport.setId(null);
        weldQcReport.setHertNumber(heatNumber);
        String weldQcReportId = save(weldQcReport, NameSpaceEnum.WeldQcReport);
        logger.error("oqty:{},qctasktype:{}", QcTaskTypeRecord.WELD.status, task.getQcTaskType());
        String sql = QcTaskTypeRecord.WELD.status.equals(task.getQcTaskType()) ?
                "SELECT t.projectName, LISTAGG(t.QCGROUPNAME, ',') WITHIN GROUP (ORDER BY t.QCGROUPNAME) AS projectGroupName, LISTAGG(t.QCRESULT, ',') WITHIN GROUP (ORDER BY t.QCRESULT) AS qcResult FROM ( SELECT DISTINCT tir.QCITEMNAME AS projectName, tir.QCGROUPNAME, tir.QCRESULT FROM DGMOMPTWELDQCTASK qt JOIN DGMOMPTWELDSLICEBIT wb ON qt.id = wb.WELDQCTASKID JOIN DGMOMPTQCTYPEINRESULT tir ON wb.id = tir.QCRELATIONID WHERE qt.id IN (" + conversionDataForIn(String.join(",", ids)) + ") ) t GROUP BY t.projectName"
                : "SELECT t.projectName, LISTAGG(t.QCGROUPNAME, ',') WITHIN GROUP (ORDER BY t.QCGROUPNAME) AS projectGroupName, LISTAGG(t.QCRESULT, ',') WITHIN GROUP (ORDER BY t.QCRESULT) AS qcResult FROM ( SELECT DISTINCT tir.QCITEMNAME AS projectName, tir.QCGROUPNAME, tir.QCRESULT from DGMOMPTWELDQCTASK qt, DGMOMPTQCTYPEINRESULT tir where qt.id = tir.QCRELATIONID and qt.id in (" + conversionDataForIn(String.join(",", ids)) + ") ) t GROUP BY t.projectName";
        List<QcReportDetail> qcReportDetails = getQcReportDetails(sql);

        if (!CollectionUtils.isEmpty(qcReportDetails)) {
            qcReportDetails.stream().forEach(qcReportDetail -> {
                qcReportDetail.setWeldQcReportId(weldQcReportId);
                qcReportDetail.setParentID(weldQcReportId);
            });
            batchSave(qcReportDetails, NameSpaceEnum.QcReportDetail);
        }

        qcTasks.stream().forEach(qcTask -> {
            qcTask.setGenerateQcReport("1");
            qcTask.setWeldQcReportId(weldQcReportId);
        });
        for (QcTask qcTask : qcTasks) {
            save(qcTask, NameSpaceEnum.WeldQcTask);
        }
    }

    public String getReportFactoryNumber(String momWorkshopId) {
        String reportFactoryNumber = "103";
        IEntityData gcgl = getById(momWorkshopId, NameSpaceEnum.GCJMSYMGCGL);
        if (gcgl != null) {
            String momFactoryShortName = (String) gcgl.getValue("MomFactoryShortName");
            reportFactoryNumber = momFactoryShortName;
        }
        return reportFactoryNumber;
    }

    @Override
    public void revokeReport(List<String> ids) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<QcTask> qcTasks = getByIds(ids, NameSpaceEnum.WeldQcTask, new BaseConverter<QcTask>() {
                });
                if (CollectionUtils.isEmpty(qcTasks)) {
                    throw new RuntimeException("通过ids[" + ids + "],查无数据!");
                }
                QcTask qt = qcTasks.get(0);
                String weldQcReportId = qt.getWeldQcReportId();
                if (StringUtils.isNotBlank(weldQcReportId)) {
                    String sqlweldqcreport = "delete from DGMOMPTWELDQCREPORT where id = '%s'";
                    String sqlqcreportdetail = "delete from DGMOMPTQCREPORTDETAIL where PARENTID = '%s'";
                    sqlExecute(String.format(sqlweldqcreport, weldQcReportId));
                    sqlExecute(String.format(sqlqcreportdetail, weldQcReportId));
                }

                qcTasks.stream().forEach(qcTask -> {
                    qcTask.setGenerateQcReport("0");
                    qcTask.setWeldQcReportId("");
                });
                for (QcTask qcTask : qcTasks) {
                    save(qcTask, NameSpaceEnum.WeldQcTask);
                }
            }
        });
    }

    @Override
    public Map<String, Object> externalReport(ExternalQcReportDto externalQcReportDto) {
        Map<String, Object> result = new HashMap<>();
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<ExternalQcReportDetailDto> qcReportDetail = externalQcReportDto.getQcReportDetail();
            if (CollectionUtils.isEmpty(qcReportDetail) || qcReportDetail.stream().anyMatch(x -> StringUtils.isAnyEmpty(x.getId(), x.getQualified()))) {
                throw new RuntimeException("参数异常,任务id或检测结果不能为空.");
            }
            if (qcReportDetail.stream().anyMatch(q -> !QUALIFIED_ENUM.contains(q.getQualified()))) {
                throw new RuntimeException("参数[qualified]有误!");
            }
            String qcReportingDate = externalQcReportDto.getQcReportingDate();
            String remark = externalQcReportDto.getRemark();
            List<String> reportWorkerIds = externalQcReportDto.getReportWorkerIds();
            List<String> ids = qcReportDetail.stream().map(ExternalQcReportDetailDto::getId).collect(Collectors.toList());
            String userNamesByIds = getUserNamesByIds(reportWorkerIds);

            for (ExternalQcReportDetailDto externalQcReportDetailDto : qcReportDetail) {
                String id = externalQcReportDetailDto.getId();
                checkExistById(id, NameSpaceEnum.WeldQcTask);
                QcTask qcTask = getQcTask(id);
                qcTask.setTaskStatus(QcTaskStatus.LRWG.status);
                qcTask.setRemark(remark);
                qcTask.setQualified(externalQcReportDetailDto.getQualified());
                if (!CollectionUtils.isEmpty(reportWorkerIds)) {
                    qcTask.setCurrentWorker(userNamesByIds);
                }
                saveQcTask(qcTask);
            }
            handleQcReportRecord(qcReportingDate, reportWorkerIds, ids, QcTaskTypeRecord.WELD, QcReportType.TypeIn);
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            result.put("code", 500);
            result.put("msg", e.getMessage());
            return result;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        result.put("code", 200);
        result.put("msg", "success");
        return result;
    }

    @Override
    public Map<String, Object> externalModify(List<QcTaskUpdate> qcTasks) {
        Map<String, Object> result = new HashMap<>();
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (CollectionUtils.isEmpty(qcTasks) || qcTasks.stream().anyMatch(x -> StringUtils.isAnyEmpty(x.getId()))) {
                throw new RuntimeException("参数异常,任务id不能为空.");
            }
            batchSave(qcTasks, NameSpaceEnum.WeldQcTask);
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            result.put("code", 500);
            result.put("msg", e.getMessage());
            return result;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        result.put("code", 200);
        result.put("msg", "success");
        return result;
    }

    @Override
    public void sopFile(SopFile sopFile) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String fileName = sopFile.getFileName();
                String id = sopFile.getId();
                if (StringUtils.isAnyBlank(sopFile.getSopName(),
                        sopFile.getFileName(),
                        sopFile.getAttachmentId(),
                        sopFile.getWorkShopId())) {
                    throw new RuntimeException("部分参数为空.");
                }
                if (StringUtils.isBlank(id)) {
                    List<IEntityData> sopFiles = getManyByEntityFilter(NameSpaceEnum.SopFile, getEntityFilter(Arrays.asList("fileName"), Arrays.asList(fileName)));
                    if (!CollectionUtils.isEmpty(sopFiles)) {
                        throw new RuntimeException("文件名重复：" + fileName);
                    }
                }
                save(sopFile, NameSpaceEnum.SopFile);
            }
        });
    }

    @Override
    public void sop(SopInfoDto sopInfoDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {


                List<String> sopFileIds = sopInfoDto.getSopFileIds();
                List<SopInfo> sopInfos = new ArrayList<>();
                if (CollectionUtils.isEmpty(sopFileIds)) {
                    SopInfo sopInfo = new SopInfo();
                    BeanUtils.copyProperties(sopInfoDto, sopInfo);
                    sopInfos.add(sopInfo);
                } else {
                    String id = sopInfoDto.getId();
                    if (StringUtils.isNotBlank(id)) {
                        deleteById(id, NameSpaceEnum.SopInfo);
                    }
                    for (String sopFileId : sopFileIds) {
                        SopFile sopFile = getById(sopFileId, NameSpaceEnum.SopFile, new BaseConverter<SopFile>() {
                        });
                        if (sopFile == null) {
                            throw new RuntimeException("未查到sop文件数据,sopFileId" + sopFileId);
                        }
                        SopInfo sopInfo = new SopInfo();
                        BeanUtils.copyProperties(sopInfoDto, sopInfo, "id");
                        sopInfo.setSopFileId(sopFileId);
                        sopInfo.setAttachmentId(sopFile.getAttachmentId());
                        sopInfo.setFileName(sopFile.getFileName());
                        sopInfo.setSopName(sopFile.getSopName());
                        sopInfos.add(sopInfo);
                    }
                }

                batchSave(sopInfos, NameSpaceEnum.SopInfo);
            }
        });
    }

    @Override
    public void sopViewRecords(SopViewRecords sopViewRecord) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                save(sopViewRecord, NameSpaceEnum.SopViewRecords);
            }
        });
    }

    @Override
    public void sliceBitDelete(String id) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                List<String> relationIds = Arrays.asList(id);
                deleteQcTypeInResultsByQcRelationId(relationIds);
                deleteQcReportRecordByReportSourceId(relationIds, QcTaskTypeRecord.WELD, QcReportType.TypeIn);
                deleteQcReportRecordByReportSourceId(relationIds, QcTaskTypeRecord.WELD, QcReportType.CheckIn);
                deleteById(id, NameSpaceEnum.WeldSliceBit);
            }
        });
    }

    public List<QcReportDetail> getQcReportDetails(String sql) {
        List<QcReportDetail> qcReportDetails = null;
        Connection connection = null;
        try {
            HikariDataSource hikariDataSource = SpringBeanUtils.getBean(HikariDataSource.class);
            connection = hikariDataSource.getConnection();
            qcReportDetails = JDBCUtils.getForList(connection, QcReportDetail.class, sql);
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            JDBCUtils.closeResource(connection, null);
        }
        if (!CollectionUtils.isEmpty(qcReportDetails)) {
            for (QcReportDetail qcReportDetail : qcReportDetails) {
                String projectGroupName = qcReportDetail.getProjectGroupName();
                String qcResult = qcReportDetail.getQcResult();
                if (StringUtils.isNotEmpty(projectGroupName)) {
                    qcReportDetail.setProjectGroupName(Stream.of(projectGroupName.split(",")).distinct().collect(Collectors.joining(",")));
                }
                if (StringUtils.isNotEmpty(qcResult)) {
                    Stream<String> qcResultStream = Stream.of(qcResult.split(",")).filter(x -> StringUtils.isNotBlank(x)).distinct();
                    if (qcResultStream.allMatch(StringUtils::isNumeric)) {
                        Double min = Stream.of(qcResult.split(",")).filter(x -> StringUtils.isNotBlank(x)).distinct().map(Double::parseDouble).min(Double::compare).orElse(0D);
                        Double max = Stream.of(qcResult.split(",")).filter(x -> StringUtils.isNotBlank(x)).distinct().map(Double::parseDouble).max(Double::compare).orElse(0D);
                        if (max.compareTo(min) == 0) {
                            qcReportDetail.setQcResult(max + "");
                        } else {
                            qcReportDetail.setQcResult(min + "-" + max);
                        }
                    } else {
                        qcReportDetail.setQcResult(Stream.of(qcResult.split(",")).filter(x -> StringUtils.isNotBlank(x)).distinct().collect(Collectors.joining(",")));
                    }
                }
            }
        }
        return qcReportDetails;
    }

    public String conversionDataForIn(String ids) {

        if (StringUtils.isEmpty(ids)) {
            return "";
        }

        StringBuilder argFieldCondition = new StringBuilder("");

        String[] tempStr = ids.split(",");
        // 异常情况
        if (tempStr.length < 0) {

            return "";
        }
        tempStr = distinctArr(tempStr);
        for (int i = 0; i < tempStr.length; i++) {

            if (!StringUtil.isEmpty(tempStr[i])) {
                argFieldCondition.append("'" + tempStr[i] + "',");
            }
        }

        if (argFieldCondition != null && argFieldCondition.length() > 0 && !"".equals(argFieldCondition.toString())) {
            argFieldCondition.deleteCharAt(argFieldCondition.length() - 1);
        }
        return argFieldCondition.toString();
    }

    private String[] distinctArr(String[] tempStr) {
        String[] r = {};
        return Arrays.stream(tempStr).distinct().collect(Collectors.toList()).toArray(r);
    }

    public List<WeldSliceBit> handleWeldSliceBits(WeldSliceDto weldSliceDto, boolean gq) {
        String weldQcTaskId = weldSliceDto.getWeldQcTaskId();
        checkExistById(weldQcTaskId, NameSpaceEnum.WeldQcTask);
        QcTask qcTask = getQcTask(weldQcTaskId);
        String flawType = qcTask.getFlawType();
        List<WeldSliceBit> weldSliceBits = new ArrayList<>();
        if (!gq && (FlawType.RT.name().equals(flawType) || FlawType.TOFD.name().equals(flawType))) {
            weldSliceBits = generateWeldSliceBits(weldSliceDto);
        } else {
            WeldSliceBit weldSliceBit = new WeldSliceBit();
            weldSliceBit.setSliceBitCode(qcTask.getWeldCode());
            weldSliceBit.setSliceBitLength(1000);
            weldSliceBit.setTypeIn("0");
            weldSliceBit.setCheckIn("0");
            weldSliceBit.setWeldQcTaskId(weldQcTaskId);
            weldSliceBits.add(weldSliceBit);
        }
        weldSliceBits.forEach(weldSliceBit -> weldSliceBit.setId(""));

        //删除片位录入的质检结果、删除评片记录
        deleteWeldSliceQcResultAndCheckInRecord(weldQcTaskId);
        //删除原来的片位明细
        deleteWeldSliceBitByWeldTaskId(weldQcTaskId);
        //保存最新片位明细
        saveWeldSliceBits(weldSliceBits);
        //更新探伤质检任务   生成片位 记录
        updateQcTaskForSliceBit(weldSliceDto, qcTask, weldSliceBits);

        return weldSliceBits;
    }

    public void updateQcTaskForSliceBit(WeldSliceDto weldSliceDto, QcTask qcTask, List<WeldSliceBit> weldSliceBits) {
        qcTask.setWeldLength(weldSliceDto.getWeldLength());
        qcTask.setWeldSliceBitCount(weldSliceDto.getWeldSliceBitCount());
        Integer sliceBitsNum = qcTask.getSliceBitsNum();
        qcTask.setSliceBitsNum(sliceBitsNum == null ? weldSliceBits.size() : sliceBitsNum + weldSliceBits.size());
        qcTask.setSliceBitStatus("1");
        save(qcTask, NameSpaceEnum.WeldQcTask);
    }

    public void deleteWeldSliceQcResultAndCheckInRecord(String weldQcTaskId) {
        List<WeldSliceBit> weldSliceBitFromDb = queryWeldSliceBitsByWeldQcTaskId(weldQcTaskId);
        List<String> weldSliceBitIds = weldSliceBitFromDb.stream().map(WeldSliceBit::getId).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(weldSliceBitIds)) {
            deleteQcTypeInResultsByQcRelationId(weldSliceBitIds);
            deleteQcReportRecordByReportSourceId(weldSliceBitIds, QcTaskTypeRecord.WELD, QcReportType.TypeIn);
            deleteQcReportRecordByReportSourceId(weldSliceBitIds, QcTaskTypeRecord.WELD, QcReportType.CheckIn);
        }
    }

    private List<WeldSliceDto> buildWeldSliceDtos(List<String> weldQcTaskIds) {
        List<WeldSliceDto> weldSliceDtos = new ArrayList<>();
        for (String weldQcTaskId : weldQcTaskIds) {
            if (StringUtils.isNotEmpty(weldQcTaskId)) {
                WeldSliceDto weldSliceDto = new WeldSliceDto();
                weldSliceDto.setWeldQcTaskId(weldQcTaskId);
                weldSliceDto.setWeldLength(1);
                weldSliceDto.setWeldSliceBitCount(1);
                weldSliceDto.setWeldSeamType(1);
                weldSliceDtos.add(weldSliceDto);
            }
        }
        return weldSliceDtos;
    }

    private WeldSliceBit buildWeldDefaultSlice(WeldSliceDefaultDto weldSliceDefaultDto) {
        String weldQcTaskId = weldSliceDefaultDto.getWeldQcTaskId();
        QcTask qcTask = getQcTask(weldQcTaskId);
        WeldSliceBit weldSliceBit = new WeldSliceBit();
        weldSliceBit.setWeldQcTaskId(weldQcTaskId);

        weldSliceBit.setSliceBitLength(weldSliceDefaultDto.getWeldLength() == null ? 0 : weldSliceDefaultDto.getWeldLength());

        String weldCode = qcTask.getWeldCode();
        weldSliceBit.setSliceBitCode(weldCode);
        weldSliceBit.setXRayNo(weldCode);
        weldSliceBit.setTypeIn("0");
        weldSliceBit.setCheckIn("0");
        return weldSliceBit;
    }

    public List<WeldSliceBit> queryWeldSliceBitsByWeldQcTaskId(String weldQcTaskId) {
        List<IEntityData> iEntityDataList = getLcp(NameSpaceEnum.WeldSliceBit.getNameSpace()).query(getEntityFilter(Arrays.asList("weldQcTaskId"), Arrays.asList(weldQcTaskId)));
        BaseConverter<WeldSliceBit> baseConverter = new BaseConverter<WeldSliceBit>() {
        };
        List<WeldSliceBit> weldSliceBitFromDb = baseConverter.convertList(iEntityDataList);
        return weldSliceBitFromDb;
    }

    public void deleteWeldSliceBitByWeldTaskId(String weldQcTaskId) {
        int count = getBqlExecuter().executeBqlStatement(deleteWeldSliceBitByWeldTaskId, Arrays.asList(NameSpaceEnum.WeldSliceBit.getMetaId()), getBqlExecuter().makeInParam("weldQcTaskId", weldQcTaskId));
    }

    public void updateWeldTaskSliceRecord(WeldSliceDto weldSliceDto) {
        QcTask qcTask = getQcTask(weldSliceDto.getWeldQcTaskId());
        qcTask.setWeldLength(weldSliceDto.getWeldLength());
        qcTask.setWeldSliceBitCount(weldSliceDto.getWeldSliceBitCount());
        qcTask.setSliceBitStatus("1");
        saveQcTask(qcTask);
    }


    @NotNull
    private List<WeldSliceBit> generateWeldSliceBits(WeldSliceDto weldSliceDto) {
        List<WeldSliceBit> details = new ArrayList<>();
        Integer weldTaskType = weldSliceDto.getWeldSeamType();
        //总数量
        Integer tpSizeInt = weldSliceDto.getWeldSliceBitCount();
        Integer weldTaskLengthInt = weldSliceDto.getWeldLength();
        String weldingTaskId = weldSliceDto.getWeldQcTaskId();
        if (StringUtil.isEmpty(weldingTaskId)) {
            throw new RuntimeException("参数有误,焊缝探伤任务ID为空!");
        }
        if (weldTaskType == null || tpSizeInt == null || tpSizeInt < 0 || weldTaskLengthInt == null || weldTaskLengthInt < 0) {
            throw new RuntimeException("tpSizeInt、weldTaskType、weldTaskLengthInt参数有误!");
        }
        if (weldTaskLengthInt >= tpSizeInt && (weldTaskType == 1 || weldTaskType == 2)) {
            int rem = weldTaskLengthInt % tpSizeInt;
            int segment = weldTaskLengthInt / tpSizeInt;
            //片位名称:环缝时首尾相连（例如：1-2、2-3、3-1），纵缝时，首尾不相连（例如1-2、2-3、3-4）
            int begin = 1;

            for (int i = 1; i < tpSizeInt + 1; i++) {
                WeldSliceBit.WeldSliceBitBuilder builder = WeldSliceBit.builder();
                //焊缝类型(1:环缝,2:纵缝) 纵缝1-2 2-3 , 环缝1-2,2-1
                if (weldTaskType == 1 && tpSizeInt == i && tpSizeInt > 1) {
                    builder.sliceBitCode((i) + "-" + begin);
                } else {
                    builder.sliceBitCode(i + "-" + (i + 1));
                }

                if (tpSizeInt == i) {
                    builder.sliceBitLength(segment + rem);
                } else {
                    builder.sliceBitLength(segment);
                }
                builder.weldQcTaskId(weldingTaskId);
                builder.typeIn("0");
                builder.checkIn("0");
                details.add(builder.build());
            }
        } else {
            throw new RuntimeException("参数有误!");
        }
        return details;
    }

    /**
     * 探伤质检录入
     *
     * @param qcReportDto
     */
    @Override
    public void weldTypeIn(QcReportDto qcReportDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String idP = qcReportDto.getId();
                if (StringUtils.isEmpty(idP)) {
                    throw new RuntimeException("id参数为空!");
                }
                String[] ids = idP.split(",");
                List<String> reportWorkerIds = qcReportDto.getReportWorkerIds();
                if (CollectionUtils.isEmpty(reportWorkerIds)) {
                    throw new RuntimeException("reportWorkerIds参数为空!");
                }
                List<String> sliceBitIds = qcReportDto.getSliceBitIds();
                if (CollectionUtils.isEmpty(sliceBitIds)) {
                    throw new RuntimeException("sliceBitIds参数为空!");
                }
                handleQcReportRecord(qcReportDto.getQcReportingDate(), reportWorkerIds, sliceBitIds, QcTaskTypeRecord.WELD, QcReportType.TypeIn);
                handleWeldSliceBitsTypeIn(ids, reportWorkerIds, sliceBitIds);
                handelQcTypeInResults(sliceBitIds, qcReportDto.getQcTypeInResults());

                String userId = CAFContext.current.getUserId();
                String userNamesByIds = getUserNamesByIds(Arrays.asList(userId));
                String updateWeldQcTaskBql = "update WeldQcTask.WeldQcTask wqt set wqt.qdtDefaultId = '" + qcReportDto.getQdtDefaultId() + "',wqt.typeInDate = @currentDate,wqt.Declaranter   = '" + userNamesByIds + "',wqt.DECLARANTERID = '" + userId + "',wqt.DECLARANTTIME = @currentDate,wqt.DispatchWorker = '" + userNamesByIds + "',wqt.DispatchWorkerId = '" + userId + "',wqt.DISPATCHTIME = @currentDate,wqt.CurrentWorker = '" + userNamesByIds + "',wqt.TASKSTATUS = '3' where wqt.id in (@weldQcTaskIds)";
                bqlExecute(updateWeldQcTaskBql, Arrays.asList(NameSpaceEnum.WeldQcTask), Arrays.asList("currentDate", "weldQcTaskIds"), Arrays.asList(new Date(), Arrays.asList(ids)));
                recordReportingWorkers(ids, getUserNamesByIds(reportWorkerIds), createHeaders2());
            }
        });
    }

    @Override
    public String typeInWeldSliceBitId(String jobNumber, String partsDrawingNumber) {
        return beginBefSession(new CallBackReturn<String>() {
            @Override
            public String execute() {
                String bql = "select distinct wb.ID as wbId from WeldQcTask.WeldQcTask wt,WeldSliceBit.WeldSliceBit wb where wt.id = wb.WELDQCTASKID and wt.JOBNUMBER = @jobNumber and wt.PARTDRAWINGNUMBER = @partsDrawingNumber and wt.ZZPID is not null and wt.FLAWTYPE in ('RT', 'TOFT') and wt.FLAWNODE = '热处理前' and wt.TASKSTATUS in ('3','4')";
                List<DynamicResultRow> resultRows = bqlQuery(bql, Arrays.asList(NameSpaceEnum.WeldQcTask, NameSpaceEnum.WeldSliceBit), Arrays.asList("jobNumber", "partsDrawingNumber"), Arrays.asList(jobNumber, partsDrawingNumber));
                if (CollectionUtils.isEmpty(resultRows)) {
                    return "";
                }
                return (String) resultRows.get(0).get("wbId");
            }
        });
    }

    public void inspectionAndDispatchIfNecessary(String id) {
        QcTask qcTask = getQcTask(id);
        String zzpId = qcTask.getZzpId();
        if (StringUtils.isNotBlank(zzpId) && "热处理前".equals(qcTask.getFlawNode()) && flawTypes.contains(qcTask.getFlawType())) {
            //报检
            reportForInspection(id, false);
            //派工
            doDispatch(new QcDispatchDto(id, CAFContext.current.getUserId(), new Date()), false);
        }
    }

    public void recordReportingWorkers(String id, List<String> reportWorkerIds) {
        QcTask qcTask = getQcTask(id);
        String dispatchOrderId = qcTask.getDispatchOrderId();
        if (StringUtils.isEmpty(dispatchOrderId)) {
            logger.error("更新派工单报工人时,派工单id为空.");
        }
        if (CollectionUtils.isEmpty(reportWorkerIds)) {
            logger.error("更新派工单报工人时,报工人id为空.");
        }
        ReportingRecord reportingRecord = new ReportingRecord();
        reportingRecord.setDispatchorderid(dispatchOrderId);
        reportingRecord.setReportingworker(getUserNamesByIds(reportWorkerIds));
        reportingRecord.setReportworktime(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
        List<ReportingRecord> reportingRecords = new ArrayList<>();
        reportingRecords.add(reportingRecord);
        try {
            HttpClientUtils.post(getUrlByCode(UrlConstant.RECORDS_DISPATCH_ORDER_CHECK_PERSONNELAND_TIME), createHeaders(), reportingRecords);
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    public void recordReportingWorkers(String[] ids, String userNamesByIds, Map<String, String> headers) {
        CompletableFuture future = CompletableFuture.supplyAsync(() -> {
            List<ReportingRecord> reportingRecords = new ArrayList<>();
            for (int i = 0; i < ids.length; i++) {
                QcTask qcTask = getQcTask(ids[i]);
                String dispatchOrderId = qcTask.getDispatchOrderId();
                if (StringUtils.isEmpty(dispatchOrderId)) {
                    logger.error("更新派工单报工人时,派工单id为空.");
                }
                if (StringUtils.isEmpty(userNamesByIds)) {
                    logger.error("更新派工单报工人时,报工人id为空.");
                }
                ReportingRecord reportingRecord = new ReportingRecord();
                reportingRecord.setDispatchorderid(dispatchOrderId);
                reportingRecord.setReportingworker(userNamesByIds);
                reportingRecord.setReportworktime(LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                reportingRecords.add(reportingRecord);
            }
            try {
                HttpClientUtils.post(getUrlByCode(UrlConstant.RECORDS_DISPATCH_ORDER_CHECK_PERSONNELAND_TIME), headers, reportingRecords);
            } catch (Exception e) {
                logger.error(e.getMessage());
            }
            return true;
        }).whenComplete((v, e) -> {
            if (e == null) {
                logger.error("success,写入派工单报工人、报工时间：" + v.toString());
            } else {
                logger.error("fail,写入派工单报工人、报工时间：" + e.getMessage());
            }
        });
    }

    public Map<String, String> createHeaders() {
        Map<String, String> map = new HashMap<>();
        map.put("Content-Type", "application/json");
        map.put("Authorization", "Bearer cc224a9b-937d-cfe7-1c10-5eb7b72f7d92");
        map.put("X-ECC-Current-Tenant", "921184");
        map.put("Accept-Language", "zh-CHS");
        return map;
    }

    public Map<String, String> createHeaders2() {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String cookies = request.getHeader("Cookie");
        Map<String, String> headers = new HashMap<>();
        headers.put("Cookie", cookies);
        return headers;
    }

    public String getUrlByCode(String urlCode) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        if (!OptionType.ExecuteBql.equals(optionType)) {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        }
        String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
        List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
        }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
        getBqlExecuter().getOptions().setOptionType(optionType);
        if (resultList.size() == 1) {
            InterfaceConfig interfaceConfig = resultList.get(0);
            return interfaceConfig.getHost() + interfaceConfig.getUri();
        } else {
            throw new RuntimeException("通过urlCode[" + urlCode + "],查询第三方接口配置出错!");
        }
    }

    public QcTaskStatus getQcTaskStatus(String id) {
        QcTask qcTask = getQcTask(id);
        String flawType = qcTask.getFlawType();
        QcTaskStatus qcTaskStatus = FlawType.RT.name().equals(flawType) || FlawType.TOFD.name().equals(flawType) ? getWeldTaskStatus(id, QcReportType.TypeIn, QcTaskTypeRecord.WELD) : QcTaskStatus.YPG;
        return qcTaskStatus;
    }

    @Override
    public void submit(QcSubmitDto submitDto) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = submitDto.getId();
                String[] ids = id.split(",");
                for (String s : ids) {
                    QcTaskStatus weldTaskStatus = getWeldTaskStatus(s, QcReportType.TypeIn, QcTaskTypeRecord.WELD);
                    if (!QcTaskStatus.LRWG.status.equals(weldTaskStatus.status)) {
                        throw new RuntimeException("通过id[" + s + "],查询到当前任务还有未录入质检结果的片位,请录入完成后再提交.");
                    }
                    handleQcTaskQcSubmitDto(s, weldTaskStatus, null, submitDto);
                }
            }
        });
    }

    public void handelQcTypeInResults(List<String> relationIds, List<QcTypeInResult> qcTypeInResults) {
        if (CollectionUtils.isEmpty(qcTypeInResults)) {
            throw new RuntimeException("qcTypeInResults参数为空!");
        }
        qcTypeInResults = buildQcTypeInResults(qcTypeInResults, relationIds);
        deleteQcTypeInResultsByQcRelationId(relationIds);
        saveQcTypeInResults(qcTypeInResults);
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

    public void deleteQcTypeInResultsByQcRelationId(List<String> relationIds) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        if (OptionType.ExecuteSql.equals(optionType)) {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        }
        int i = getBqlExecuter().executeBqlStatement(deleteQcTypeInResultsByQcRelationId, Arrays.asList(NameSpaceEnum.QcTypeInResult.getMetaId()), getBqlExecuter().makeInParam("qcRelationIds", relationIds));
        getBqlExecuter().getOptions().setOptionType(optionType);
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

    public QcTaskStatus getWeldTaskStatus(String id, QcReportType qcReportType, QcTaskTypeRecord qcTaskTypeRecord) {
        String typeInCount = "select count(id) typeInCount from WeldSliceBit.WeldSliceBit a where a.WELDQCTASKID = @weldQcTaskId and a.TYPEIN != '1'";
        String checkInCount = "select count(id) checkInCount from WeldSliceBit.WeldSliceBit a where a.WELDQCTASKID = @weldQcTaskId and a.CHECKIN != '1'";
        if (QcReportType.TypeIn.equals(qcReportType)) {
            if (QcTaskTypeRecord.NORMAL.equals(qcTaskTypeRecord)) {
                return QcTaskStatus.LRWG;
            } else {
                int notTypeInCount = bqlExecuteScalar(typeInCount, Arrays.asList(NameSpaceEnum.WeldSliceBit), Arrays.asList("weldQcTaskId"), Arrays.asList(id));
                if (notTypeInCount == 0) {
                    return QcTaskStatus.LRWG;
                }
            }
        } else {
            if (QcTaskTypeRecord.NORMAL.equals(qcTaskTypeRecord)) {
                return QcTaskStatus.PPWG;
            } else {
                int notCheckInCount = bqlExecuteScalar(checkInCount, Arrays.asList(NameSpaceEnum.WeldSliceBit), Arrays.asList("weldQcTaskId"), Arrays.asList(id));
                if (notCheckInCount == 0) {
                    return QcTaskStatus.PPWG;
                }
            }
        }

        //todo 判断是否全已录入  是否已全评片
        return QcTaskStatus.YPG;
    }

    public String getWorkShopShortNameById(String workShopId) {
        IEntityData data = getById(workShopId, NameSpaceEnum.GCJMSYMGCGL);
        String momFactoryShortName = Optional.ofNullable(data).map(x -> (String) x.getValue("momFactoryShortName")).orElse("");
        return momFactoryShortName;
    }

    public QcTask handleQcTask(String id, String qdtDefaultId, String qualified, boolean checkStatus, QcTaskStatus qcTaskCurrentStatus, QcTaskStatus qcTaskStatus, List<String> reportWorkerIds) {
        paramRequired(id, "id");
        checkExistById(id, NameSpaceEnum.WeldQcTask);
        QcTask qcTask = getQcTask(id);
        boolean not104 = !"104".equals(getWorkShopShortNameById(qcTask.getMomWorkshopId()));
        if (checkStatus && not104) {
            checkTaskStatus(qcTask.getTaskStatus(), qcTaskCurrentStatus);
        }
        qcTask.setTypeInDate(new Date());
        qcTask.setQualified(qualified);
        qcTask.setTaskStatus(qcTaskStatus.status);
        qcTask.setQdtDefaultId(qdtDefaultId);
        if (!CollectionUtils.isEmpty(reportWorkerIds)) {
            qcTask.setCurrentWorker(getUserNamesByIds(reportWorkerIds));
        }
        saveQcTask(qcTask);
        return qcTask;
    }

    public void doRequestUpdateNextOrderStatus(String dispatchOrderId, String cookies, String serverRealIp) {
        String baseUrl = "http://" + serverRealIp + ":5200/api/dgmompt/dgmomgl/v1.0/Material/updateNextOrderStatus?orderid=" + dispatchOrderId;
        Map<String, String> headers = new HashMap<>();
        HttpClientUtils.post(baseUrl, headers, null);
        headers.put("Cookie", cookies);
    }

    public String getServerRealIp() {
        HikariDataSource hikariDataSource = SpringBeanUtils.getBean(HikariDataSource.class);
        String jdbcUrl = hikariDataSource.getJdbcUrl();
        String realIp = jdbcUrl.substring(jdbcUrl.indexOf("//") + 2, jdbcUrl.lastIndexOf(":"));
        return realIp;
    }


    public void handleQcTask(String id, boolean checkStatus, QcTaskStatus qcTaskCurrentStatus, QcTaskStatus qcTaskStatus, List<String> reportWorkerIds) {
        paramRequired(id, "id");
        checkExistById(id, NameSpaceEnum.WeldQcTask);
        QcTask qcTask = getQcTask(id);
        if (checkStatus) {
            checkTaskStatus(qcTask.getTaskStatus(), qcTaskCurrentStatus);
        }
        qcTask.setTaskStatus(qcTaskStatus.status);
        if (!CollectionUtils.isEmpty(reportWorkerIds)) {
            qcTask.setCurrentWorker(getUserNamesByIds(reportWorkerIds));
        }
        saveQcTask(qcTask);
    }

    public void handleQcTaskQcSubmitDto(String id, QcTaskStatus qcTaskStatus, List<String> reportWorkerIds, QcSubmitDto submitDto) {
        paramRequired(id, "id");
        checkExistById(id, NameSpaceEnum.WeldQcTask);
        QcTask qcTask = getQcTask(id);
        qcTask.setTaskStatus(qcTaskStatus.status);
        if (!CollectionUtils.isEmpty(reportWorkerIds)) {
            qcTask.setCurrentWorker(getUserNamesByIds(reportWorkerIds));
        }
        qcTask.setGuidingId(submitDto.getGuidingId());
        qcTask.setSurfaceCondition(submitDto.getSurfaceCondition());
        qcTask.setBevelForm(submitDto.getBevelForm());
        saveQcTask(qcTask);
    }

    public void handleWeldSliceBitsTypeIn(String[] qcTaskIds, List<String> reportWorkerIds, List<String> sliceBitIds) {
        List<WeldSliceBit> weldSliceBits = new ArrayList<>();
        String userNamesByIds = getUserNamesByIds(reportWorkerIds);
        for (String sliceBitId : sliceBitIds) {
            WeldSliceBit weldSliceBit = getWeldSliceBit(sliceBitId);
            weldSliceBit.setTypeIn(QcTypeInStatus.HAVE_BEEN_ENTERED.status);
            weldSliceBit.setTypeInTime(new Date());
            String userNames = userNamesByIds;
            if (StringUtils.isEmpty(userNames)) {
                throw new RuntimeException("通过reportWorkerIds[" + reportWorkerIds + "],查不到用户!");
            }
            weldSliceBit.setTypeInWorker(userNames);
            weldSliceBits.add(weldSliceBit);
        }
        saveWeldSliceBits(weldSliceBits);
    }

    public List<WeldSliceBit> handleWeldSliceBitsCheckIn(String qcTaskId, List<String> reportWorkerIds, List<String> sliceBitIds, List<String> checkInResults) {
        List<WeldSliceBit> weldSliceBits = new ArrayList<>();
        for (int i = 0; i < sliceBitIds.size(); i++) {
            String sliceBitId = sliceBitIds.get(i);
            checkExistById(sliceBitId, NameSpaceEnum.WeldSliceBit);
            WeldSliceBit weldSliceBit = getWeldSliceBit(sliceBitId);
            String checkIn = weldSliceBit.getCheckIn();
            weldSliceBit.setRepeatCheckIn(QcCheckInStatus.CHECKED.status.equals(checkIn));
            weldSliceBit.setCheckIn(QcCheckInStatus.CHECKED.status);
            weldSliceBit.setCheckInTime(new Date());
            weldSliceBit.setWeldQcTaskId(qcTaskId);
            String userNames = getUserNamesByIds(reportWorkerIds);
            if (StringUtils.isEmpty(userNames)) {
                throw new RuntimeException("通过reportWorkerIds[" + reportWorkerIds + "],查不到用户!");
            }
            weldSliceBit.setCheckInResult(checkInResults.get(i));
            weldSliceBit.setCheckInWorker(userNames);
            weldSliceBits.add(weldSliceBit);
        }
        saveWeldSliceBits(weldSliceBits);
        return weldSliceBits;
    }

    public void handleQcReportRecord(String qcReportingDate, List<String> reportWorkerIds, List<String> relationIds, QcTaskTypeRecord qcTaskTypeRecord, QcReportType qcReportType) {
        deleteQcReportRecordByReportSourceId(relationIds, qcTaskTypeRecord, qcReportType);
        List<QcReportRecord> reportRecords = buildQcReportRecord(reportWorkerIds, relationIds, qcTaskTypeRecord, qcReportType);
        if (StringUtils.isNotBlank(qcReportingDate)) {
            try {
                Date date = DateUtils.parseDate(qcReportingDate, "yyyy-MM-dd HH:mm:ss");
                reportRecords.forEach(x -> x.setReportTime(date));
            } catch (ParseException e) {
                logger.error("error qcReportingDate:" + qcReportingDate);
            }
        }
        reportRecords.forEach(qcReportRecord -> qcReportRecord.setId(""));
        saveQcReportRecords(reportRecords);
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

    public void deleteQcReportRecordByReportSourceId(List<String> sliceBitIds, QcTaskTypeRecord qcTaskTypeRecord, QcReportType qcReportType) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        if (OptionType.ExecuteSql.equals(optionType)) {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        }
        int qcRelationIds = getBqlExecuter().executeBqlStatement(deleteQcReportRecordByQcRelationId, Arrays.asList(NameSpaceEnum.QcReportRecord.getMetaId()), new IDbParameter[]{
                getBqlExecuter().makeInParam("reportSourceId", sliceBitIds),
                getBqlExecuter().makeInParam("qcTaskType", qcTaskTypeRecord.status),
                getBqlExecuter().makeInParam("reportType", qcReportType.status),
        });
        getBqlExecuter().getOptions().setOptionType(optionType);
    }

    public void deleteQcReportRecordByReportSourceId(List<String> sliceBitIds) {
        int qcRelationIds = getBqlExecuter().executeBqlStatement(deleteQcReportRecordByQcRelationId2, Arrays.asList(NameSpaceEnum.QcReportRecord.getMetaId()), new IDbParameter[]{
                getBqlExecuter().makeInParam("reportSourceId", sliceBitIds)
        });
    }

    public void saveWeldSliceBits(List<WeldSliceBit> weldSliceBits) {
        for (WeldSliceBit weldSliceBit : weldSliceBits) {
            saveWeldSliceBit(weldSliceBit);
        }
    }

    public void saveWeldSliceBit(WeldSliceBit weldSliceBit) {
        String id = weldSliceBit.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldSliceBit.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        weldSliceBit.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, weldSliceBit, lcp);
        lcp.save();
    }

    public WeldSliceBit getWeldSliceBit(String id) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldSliceBit.getNameSpace());
        IEntityData data = lcp.retrieve(id).getData();
        BaseConverter<WeldSliceBit> baseConverter = new BaseConverter<WeldSliceBit>() {
        };
        WeldSliceBit weldSliceBit = baseConverter.convert(data);
        return weldSliceBit;
    }

    public String getUserNamesByIds(List<String> userIds) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.GspUser.getNameSpace());
        List<IEntityData> iEntityDataList = lcp.query(getEntityFilterIn("ID", userIds));
        BaseConverter<User> userBaseConverter = new BaseConverter<User>() {
        };
        List<User> users = userBaseConverter.convertList(iEntityDataList);
        return users.isEmpty() ? userIds.stream().collect(Collectors.joining(",")) : users.stream().map(User::getName).distinct().collect(Collectors.joining(","));
    }

    public String getUserNamesByCodes(List<String> codes) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.GspUser.getNameSpace());
        List<IEntityData> iEntityDataList = lcp.query(getEntityFilterIn("Code", codes));
        BaseConverter<User> userBaseConverter = new BaseConverter<User>() {
        };
        List<User> users = userBaseConverter.convertList(iEntityDataList);
        return users.isEmpty() ? "" : users.stream().map(User::getName).distinct().collect(Collectors.joining(","));
    }


    private void checkQcDispatchDtoParam(String id, String dispatchWorker) {
        paramRequired(id, "id");
        paramRequired(dispatchWorker, "dispatchWorker");
    }

    private void paramRequired(String param, String desc) {
        if (StringUtils.isEmpty(param)) {
            throw new RuntimeException("参数[" + desc + "]为空!");
        }
    }

    public void saveQcTask(QcTask qcTask) {
        String id = qcTask.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        IEntityData entityData = StringUtils.isNotEmpty(id) ? lcp.retrieve(id).getData() : lcp.retrieveDefault();
        qcTask.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, qcTask, lcp);
        lcp.save();
    }

    private void checkTaskStatus(String taskStatus, QcTaskStatus qcTaskStatus) {
        if (!qcTaskStatus.status.equals(taskStatus)) {
            throw new RuntimeException("当前任务为非[" + qcTaskStatus.desc + "]状态.");
        }
    }

    public QcTask getQcTask(String id) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.WeldQcTask.getNameSpace());
        RespectiveRetrieveResult retrieve = lcp.retrieve(id);
        BaseConverter<QcTask> qcTaskBaseConverter = new BaseConverter<QcTask>() {
        };
        QcTask qcTask = qcTaskBaseConverter.convert(retrieve.getData());
        return qcTask;
    }


    @NotNull
    private String getWeldQcTasksBql(QcTask qcTask) {
        String weldIdGroupBql = "select xbk.MOMEXTENSIONFORM extensionForm,xbk.MOMLENGTH momLength,qt.FLAWTYPE flawType,qt.FLAWNODE flawNode,xbk.MOMTUBECOILTAILCODE tailQrCode,xbk.MOMTUBECOILTOPCODE headerQrCode from " + NameSpaceEnum.WeldQcTask + "." + NameSpaceEnum.WeldQcTask + " qt left join DGMOMGLLJEJKGLXBK.DGMOMGLLJEJKGLXBK xbk on qt.zzpid = xbk.id where qt.QCTASKTYPE = 1 ";
        String jobNumber = qcTask.getJobNumber();
        String projectName = qcTask.getProjectName();
        String partDrawingNumber = qcTask.getPartDrawingNumber();
        String partDrawingName = qcTask.getPartDrawingName();
        String sDrawinglNumber = qcTask.getSDrawinglNumber();
        String pDrawingNumber = qcTask.getPDrawingNumber();
        String flawNode = qcTask.getFlawNode();
        String flawType = qcTask.getFlawType();
        String weldTypeName = qcTask.getWeldTypeName();
        String weldCode = qcTask.getWeldCode();
        String taskStatus = qcTask.getTaskStatus();
        String headerQrCode = qcTask.getHeaderQrCode();
        String tailQrCode = qcTask.getTailQrCode();
        weldIdGroupBql += " and qt.zzpId is not null ";
        if (StringUtils.isNotEmpty(jobNumber)) {
            weldIdGroupBql += " and qt.jobNumber like '%" + jobNumber + "%'";
        }
        if (StringUtils.isNotEmpty(projectName)) {
            weldIdGroupBql += " and qt.projectName = '" + projectName + "'";
        }
        if (StringUtils.isNotEmpty(partDrawingNumber)) {
            weldIdGroupBql += " and qt.partDrawingNumber like '%" + partDrawingNumber + "%'";
        }
        if (StringUtils.isNotEmpty(partDrawingName)) {
            weldIdGroupBql += " and qt.partDrawingName = '" + partDrawingName + "'";
        }
        if (StringUtils.isNotEmpty(sDrawinglNumber)) {
            weldIdGroupBql += " and qt.sDrawinglNumber = '" + sDrawinglNumber + "'";
        }
        if (StringUtils.isNotEmpty(pDrawingNumber)) {
            weldIdGroupBql += " and qt.pDrawingNumber = '" + pDrawingNumber + "'";
        }
        if (StringUtils.isNotEmpty(flawNode)) {
            weldIdGroupBql += " and qt.flawNode = '" + flawNode + "'";
        }
        if (StringUtils.isNotEmpty(flawType)) {
            weldIdGroupBql += " and qt.flawType = '" + flawType + "'";
        }
        if (StringUtils.isNotEmpty(weldTypeName)) {
            weldIdGroupBql += " and qt.weldTypeName = '" + weldTypeName + "'";
        }
        if (StringUtils.isNotEmpty(weldCode)) {
            weldIdGroupBql += " and qt.weldCode = '" + weldCode + "'";
        }
        if (StringUtils.isNotEmpty(headerQrCode)) {
            weldIdGroupBql += " and xbk.MOMTUBECOILTOPCODE like '%" + headerQrCode + "%'";
        }
        if (StringUtils.isNotEmpty(tailQrCode)) {
            weldIdGroupBql += " and xbk.MOMTUBECOILTAILCODE like '%" + tailQrCode + "%'";
        }
        if (StringUtils.isNotEmpty(taskStatus)) {
            weldIdGroupBql += " and qt.taskStatus = '" + taskStatus + "'";
        } else {
            weldIdGroupBql += " and qt.taskStatus != '" + QcTaskStatus.WBG.status + "'";
        }
        weldIdGroupBql += "  group by qt.FLAWTYPE,qt.FLAWNODE,xbk.MOMTUBECOILTAILCODE,xbk.MOMTUBECOILTOPCODE,xbk.MOMEXTENSIONFORM,xbk.MOMLENGTH ";
        return weldIdGroupBql;
    }

}
