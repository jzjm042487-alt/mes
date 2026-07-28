package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.TeamGroup;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.TubeStatistics;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.TubeStatisticsPage;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.TubeStatisticsQo;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection.*;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.utils.HttpClientUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.security.core.spring.authentication.CAFSpringSecurityAuthentication;
import jodd.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: WorkshopSectionServiceImpl
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:24
 */
public class WorkshopSectionServiceImpl extends BaseServiceImpl implements WorkshopSectionService {
    private Logger logger = LoggerFactory.getLogger(WorkshopSectionServiceImpl.class);

    @Override
    public void updateHk(List<Hk> hks) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                NameSpaceEnum workShopSectionEnum = NameSpaceEnum.WorkshopSection;
                if (CollectionUtils.isEmpty(hks)) {
                    throw new RuntimeException("参数为空!");
                }
                for (Hk hk : hks) {
                    String id = hk.getId();
                    checkHkParam(hk);
                    checkExistById(id, workShopSectionEnum);
//                    hasIssuedByWorkshopSectionId(id);
                    hk.setWeldingJointTotalNum(hk.getButtJointNum() + hk.getHoleDiggingNum());
                    WorkshopSection workshopSection = getById(id, workShopSectionEnum, new BaseConverter<WorkshopSection>() {
                    });
                    BeanUtils.copyProperties(hk, workshopSection);
                    save(workshopSection, workShopSectionEnum);
                }
            }
        });
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        CAFSpringSecurityAuthentication currentSession = (CAFSpringSecurityAuthentication) CAFContext.current.getCurrentSession();
        String origin = currentSession.getOrigin();
        String servletPath = request.getServletPath();
        String baseUrl = origin + servletPath + "/dgmompt/dgmomgl/v1.0/mom/FixedWelding2/addHkTask/";
        String cookies = request.getHeader("Cookie");
        Map<String, String> headers = new HashMap<>();
        headers.put("Cookie", cookies);
        for (Hk hk : hks) {
            HttpClientUtils.post(baseUrl + hk.getId(), headers, null);
        }
    }


    @Override
    public void updateWorkshopSectionDetail(List<WorkshopSectionDto> workshopSectionDtos) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (WorkshopSectionDto workshopSectionDto : workshopSectionDtos) {
                    String id = workshopSectionDto.getId();
                    checkParamId(id);
                    checkExistById(id, NameSpaceEnum.WorkshopSection);

                    List<WorkshopSectionEditDto> workshopSectionDetail = workshopSectionDto.getWorkshopSectionDetail();
                    checkParamWorkshopSectionDetail(workshopSectionDetail);
                    workshopSectionDetail.stream().filter(ws -> StringUtils.isNotEmpty(ws.getPartTypeId()) && StringUtils.isNotEmpty(ws.getWorkGroupId())).forEach(ws -> ws.setSectionStatus("1"));
                    for (WorkshopSectionEditDto workshopSectionEditDto : workshopSectionDetail) {
                        save(workshopSectionEditDto, NameSpaceEnum.componentBatchOrder);
                    }
                    upsertGpGradeRecord(workshopSectionDetail);


                    WorkshopSection workshopSection = getById(id, NameSpaceEnum.WorkshopSection, new BaseConverter<WorkshopSection>() {
                    });
                    String status = hasAllPlanByWorkshopSectionId(id) ? "2" : "1";
                    workshopSection.setIssuedStatus(status);
                    workshopSection.setIssuedNum(hasPlanedByWorkshopSectionId(id));

                    String sql = "update DGMOMPTDGMOMGLCLFSCGL s set s.PLANNINGSTATUS = '" + status + "' where s.id in (select w.PARTORDERPLANID partsOrderId from DGMOMPTWORKSHOPSECTION w where w.id = '" + id + "')";
                    sqlExecute(sql);
                    List<String> workGroupIds = workshopSectionDetail.stream().filter(x -> StringUtils.isNotEmpty(x.getWorkGroupId())).map(WorkshopSectionEditDto::getWorkGroupId).distinct().collect(Collectors.toList());
                    if (!CollectionUtils.isEmpty(workGroupIds)) {
                        List<TeamGroup> teamGroups = getByIds(workGroupIds, NameSpaceEnum.DGMOMGLHQYBZGL, new BaseConverter<TeamGroup>() {
                        });
                        workshopSection.setWorkGroupNames(teamGroups.stream().map(TeamGroup::getName).collect(Collectors.joining(",")));
                    }
                    save(workshopSection, NameSpaceEnum.WorkshopSection);
                }
            }
        });
    }

    private void checkParamWorkshopSectionDetail(List<WorkshopSectionEditDto> workshopSectionDetail) {
        if (CollectionUtils.isEmpty(workshopSectionDetail)) {
            throw new RuntimeException("参数workshopSectionDetail为空.");
        }
        if (workshopSectionDetail.stream().anyMatch(wsd -> StringUtils.isEmpty(wsd.getPartsDrawingNumber()) || StringUtils.isEmpty(wsd.getComponentDrawingNumber()) || StringUtils.isEmpty(wsd.getValueRatio()))) {
            throw new RuntimeException("部分必传参数为空.");
        }
    }


    @Override
    public List<WorkshopSectionEditPVo> queryWorkshopSectionDetail(WorkshopSectionQo workshopSectionQo) {
        return beginBefSession(new CallBackReturn<List<WorkshopSectionEditPVo>>() {
            @Override
            public List<WorkshopSectionEditPVo> execute() {
                List<String> ids = workshopSectionQo.getIds();
                if (CollectionUtils.isEmpty(ids)) {
                    return null;
                }
                List<String> fields = new ArrayList<>();
                List<Object> values = new ArrayList<>();
                fields.add("ids");
                values.add(ids);
                String bql = getBql(fields, values, workshopSectionQo);

                List<WorkshopSectionEditVo> workshopSectionEditVos = bqlQuery(bql, Arrays.asList(NameSpaceEnum.componentBatchOrder, NameSpaceEnum.componentOrder, NameSpaceEnum.WorkshopSection), new BaseConvertToList<WorkshopSectionEditVo>() {
                }, fields, values);
                if (workshopSectionEditVos.isEmpty()) {
                    return null;
                }
                for (int i = 0; i < workshopSectionEditVos.size(); i++) {
                    WorkshopSectionEditVo workshopSectionEditVo = workshopSectionEditVos.get(i);
                    String tubePanelLvId = workshopSectionEditVo.getTubePanelLv();
                    if (StringUtils.isEmpty(tubePanelLvId)) {
                        setTubePanelLvId(workshopSectionEditVo);
                    }
                }
                Map<String, List<WorkshopSectionEditVo>> wsIdGroup = workshopSectionEditVos.stream().collect(Collectors.groupingBy(ws -> ws.getWsId() + "," + ws.getJobNumber() + "," + ws.getPartsDrawingNumber()));
                List<WorkshopSectionEditPVo> workshopSectionEditPVos = new ArrayList<>();
                wsIdGroup.forEach((k, v) -> {
                    String[] split = k.split(",");
                    String wsId = split[0];
                    String jobNumber = split[1];
                    String partsDrawingNumber = split[2];
                    WorkshopSectionEditPVo workshopSectionEditPVo = new WorkshopSectionEditPVo();
                    workshopSectionEditPVo.setId(wsId);
                    workshopSectionEditPVo.setJobNumber(jobNumber);
                    workshopSectionEditPVo.setPartsDrawingNumber(partsDrawingNumber);
                    workshopSectionEditPVo.setWorkshopSectionEditVos(v.stream().sorted(Comparator.comparing(wss -> Integer.parseInt(wss.getComponentDrawingNumber().split("-")[1]))).collect(Collectors.toList()));
                    workshopSectionEditPVos.add(workshopSectionEditPVo);
                });
                return workshopSectionEditPVos;
            }
        });
    }

    @Override
    public TubeStatisticsPage queryTubeStatistics(TubeStatisticsQo tubeStatisticsQo) {
        return beginBefSession(new CallBackReturn<TubeStatisticsPage>() {
            @Override
            public TubeStatisticsPage execute() {
//                String bql = "SELECT zyz.MOMTEAMNAME teamName,fscgl.MOMPROJECTNAME projectName,fscgl.MOMJOBNUMBER jobNumber,fscgl.MOMPARTSDRAWINGNUMBER partsDrawingNumber,fscgl.MOMPROJECTPLAN projectPlan,fscgl.MOMTOTALWEIGHT totalWeight,count(cbo.id) tubeNum,sum(ws.WELDINGJOINTTOTALNUM) weldingJointTotalNum,sum(ws.BUTTJOINTNUM) buttJointTotalNum,sum(ws.HOLEDIGGINGNUM) holeDiggingTotalNum  FROM WorkshopSection.WorkshopSection ws,DGMOMGLCLFSCGL.DGMOMGLCLFSCGL fscgl,componentBatchOrder.componentBatchOrder cbo,DGMOMGLHQYBZGL.DGMOMGLHQYBZGL zyz where ws.PARTORDERPLANID = fscgl.id AND ws.ID = cbo.workshopSectionId AND cbo.WORKGROUPID = zyz.ID and (fscgl.HASDELETED is null or fscgl.HASDELETED = '0') and (ws.HASDELETED is null or ws.HASDELETED = '0') and (cbo.HASDELETED is null or cbo.HASDELETED = '0') and (zyz.MOMDATASTATE is null or zyz.MOMDATASTATE = '0') /*and ws.ISSUEDSTATUS in ('1','2') and cbo.SECTIONSTATUS = '1'*/";
                String bql = "SELECT zyz.MOMTEAMNAME teamName,fscgl.MOMPROJECTNAME projectName,fscgl.MOMJOBNUMBER jobNumber,fscgl.MOMPARTSDRAWINGNUMBER partsDrawingNumber,fscgl.MOMPROJECTPLAN projectPlan,fscgl.MOMTOTALWEIGHT totalWeight,count(cbo.id) tubeNum,sum(ws.WELDINGJOINTTOTALNUM) weldingJointTotalNum,sum(ws.BUTTJOINTNUM) buttJointTotalNum,sum(ws.HOLEDIGGINGNUM) holeDiggingTotalNum  FROM WorkshopSection.WorkshopSection ws,DGMOMGLCLFSCGL.DGMOMGLCLFSCGL fscgl,componentBatchOrder.componentBatchOrder cbo,DGMOMGLHQYBZGL.DGMOMGLHQYBZGL zyz where ws.PARTORDERPLANID = fscgl.id AND ws.ID = cbo.workshopSectionId AND cbo.WORKGROUPID = zyz.ID and (fscgl.HASDELETED is null or fscgl.HASDELETED = '0') and (ws.HASDELETED is null or ws.HASDELETED = '0') and (cbo.HASDELETED is null or cbo.HASDELETED = '0') and (zyz.MOMDATASTATE is null or zyz.MOMDATASTATE = '0') ";
                Pagination pagination = tubeStatisticsQo.getPagination();
                if (pagination == null) {
                    pagination = new Pagination(10, 1);
                }
                RowCount rowCount = new RowCount();
                RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
                if (tubeStatisticsQo != null) {
                    String jobNumber = tubeStatisticsQo.getJobNumber();
                    String partsDrawingNumber = tubeStatisticsQo.getPartsDrawingNumber();
                    List<String> planMonthly = tubeStatisticsQo.getPlanMonthly();
                    String planYear = tubeStatisticsQo.getPlanYear();
                    String teamId = tubeStatisticsQo.getTeamId();

                    if (StringUtils.isNotEmpty(jobNumber)) {
                        bql += " and fscgl.MOMJOBNUMBER = '" + jobNumber + "' ";
                    }
                    if (StringUtils.isNotEmpty(partsDrawingNumber)) {
                        bql += " and fscgl.MOMPARTSDRAWINGNUMBER = '" + partsDrawingNumber + "' ";
                    }
                    if (StringUtils.isNotEmpty(planYear)) {
                        bql += " and fscgl.MOMPLANYEAR = '" + planYear + "' ";
                    }
                    if (StringUtils.isNotEmpty(teamId)) {
                        bql += " and zyz.id = '" + teamId + "' ";
                    }
                    if (!CollectionUtils.isEmpty(planMonthly)) {
                        bql += " and fscgl.MOMPLANMONTHLY in (" + conversionDataForIn(String.join(",", planMonthly)) + ") ";
                    }
                }
                bql += " group by zyz.MOMTEAMNAME ,fscgl.MOMPROJECTNAME,fscgl.MOMJOBNUMBER,fscgl.MOMPARTSDRAWINGNUMBER,fscgl.MOMPROJECTPLAN,fscgl.MOMTOTALWEIGHT order by zyz.MOMTEAMNAME ";

                List<TubeStatistics> tubeStatistics = bqlQueryByPagination(bql, Arrays.asList(NameSpaceEnum.DGMOMGLCLFSCGL, NameSpaceEnum.WorkshopSection, NameSpaceEnum.componentBatchOrder, NameSpaceEnum.DGMOMGLHQYBZGL), new BaseConvertToList<TubeStatistics>() {
                }, pagination, rowCount, revisedPageNumber);
                pagination.setTotalCount(rowCount.number);
                pagination.setPageCount(revisedPageNumber.number);

                TubeStatisticsPage tubeStatisticsPage = new TubeStatisticsPage();
                tubeStatisticsPage.setPagination(pagination);
                tubeStatisticsPage.setTubeStatistics(tubeStatistics);
                return tubeStatisticsPage;
            }
        });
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

    public void upsertGpGradeRecord(List<WorkshopSectionEditDto> workshopSectionDetail) {
        for (WorkshopSectionEditDto workshopSectionEditDto : workshopSectionDetail) {
            String tubePanelLvId = workshopSectionEditDto.getTubePanelLv();
            if (StringUtils.isNotEmpty(tubePanelLvId)) {
                String partsDrawingNumber = workshopSectionEditDto.getPartsDrawingNumber();
                String componentDrawingNumber = workshopSectionEditDto.getComponentDrawingNumber();
                GpGradeRecord gpGradeRecord = getGpGradeRecord(partsDrawingNumber, componentDrawingNumber);
                if (gpGradeRecord == null) {
                    gpGradeRecord = new GpGradeRecord();
                    gpGradeRecord.setTubePanelLvId(tubePanelLvId);
                    gpGradeRecord.setComponentDrawingNumber(componentDrawingNumber);
                    gpGradeRecord.setPartsDrawingNumber(partsDrawingNumber);
                } else {
                    gpGradeRecord.setTubePanelLvId(tubePanelLvId);
                }
                save(gpGradeRecord, NameSpaceEnum.GpGradeRecord);
            }
        }
    }


    @NotNull
    private String getBql(List<String> fields, List<Object> values, WorkshopSectionQo workshopSectionQo) {
        String bql = "select ws.id wsId,cbo.hasIssued hasIssued,cbo.BATCHNO batchNo,cbo.MOMBY5 assemblyIssued,cbo.id id,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNAME partsDrawingName,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.componentDrawingName componentDrawingName,co.componentDrawingNumber componentDrawingNumber,co.projectName projectName,cbo.workGroupId workGroupId,cbo.TUBEPANELLV tubePanelLv,cbo.partTypeId partTypeId,cbo.sectionStatus sectionStatus,cbo.valueRatio valueRatio,co.PLANENDDATE projectPlan from WorkshopSection.WorkshopSection ws,componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co where ws.id = cbo.WORKSHOPSECTIONID and cbo.COMPONENTORDERID = co.ID and (co.HASDELETED is null or co.HASDELETED = 0) and (cbo.HASDELETED is null or cbo.HASDELETED = 0) and ws.id in (@ids) ";
        String jobNumber = workshopSectionQo.getJobNumber();
        String partsDrawingNumber = workshopSectionQo.getPartsDrawingNumber();
        String componentDrawingNumber = workshopSectionQo.getComponentDrawingNumber();
        String sectionStatus = workshopSectionQo.getSectionStatus();
        if (StringUtils.isNotEmpty(jobNumber)) {
            bql += " and co.JOBNUMBER = @jobNumber ";
            fields.add("jobNumber");
            values.add(jobNumber);
        }
        if (StringUtils.isNotEmpty(partsDrawingNumber)) {
            bql += " and co.partsDrawingNumber = @partsDrawingNumber ";
            fields.add("partsDrawingNumber");
            values.add(partsDrawingNumber);
        }
        if (StringUtils.isNotEmpty(componentDrawingNumber)) {
            bql += " and co.componentDrawingNumber = @componentDrawingNumber ";
            fields.add("componentDrawingNumber");
            values.add(componentDrawingNumber);
        }
        if (StringUtils.isNotEmpty(sectionStatus)) {
            bql += " and cbo.sectionStatus = @sectionStatus ";
            fields.add("sectionStatus");
            values.add(sectionStatus);
        }
        return bql + " order by co.componentDrawingNumber ";
    }


    public void setTubePanelLvId(WorkshopSectionEditVo workshopSectionEditVo) {
        String partsDrawingNumber = workshopSectionEditVo.getPartsDrawingNumber();
        String componentDrawingNumber = workshopSectionEditVo.getComponentDrawingNumber();
        GpGradeRecord gpGradeRecord = getGpGradeRecord(partsDrawingNumber, componentDrawingNumber);
        workshopSectionEditVo.setTubePanelLv(gpGradeRecord == null ? "" : gpGradeRecord.getTubePanelLvId());
    }

    public GpGradeRecord getGpGradeRecord(String partsDrawingNumber, String componentDrawingNumber) {
        GpGradeRecord gpGradeRecord = getOneByEntityFilter(NameSpaceEnum.GpGradeRecord, getEntityFilter(Arrays.asList("partsDrawingNumber", "componentDrawingNumber"), Arrays.asList(partsDrawingNumber, componentDrawingNumber)), new BaseConverter<GpGradeRecord>() {
        });
        return gpGradeRecord;
    }

    private void checkParamId(String id) {
        if (StringUtils.isEmpty(id)) {
            throw new RuntimeException("参数错误,id为空.");
        }
    }


    public void hasIssuedByWorkshopSectionId(String id) {
        String issueCountBql = "select count(id) as issueCount from componentBatchOrder.componentBatchOrder where WORKSHOPSECTIONID = @workShopSectionId and MOMBY5 = 1";
        int issueCount = bqlExecuteScalar(issueCountBql, Arrays.asList(NameSpaceEnum.componentBatchOrder), Arrays.asList("workShopSectionId"), Arrays.asList(id));
        if (issueCount > 0) {
            throw new RuntimeException("该工段计划包含的管屏图号已在装配班计划下发.");
        }
    }

    public boolean hasAllPlanByWorkshopSectionId(String id) {
        String notPlanCountBql = "select count(id) as planCount from componentBatchOrder.componentBatchOrder where WORKSHOPSECTIONID = @workShopSectionId and (sectionStatus is null or sectionStatus = 0)";
        int notPlanCount = bqlExecuteScalar(notPlanCountBql, Arrays.asList(NameSpaceEnum.componentBatchOrder), Arrays.asList("workShopSectionId"), Arrays.asList(id));
        return notPlanCount == 0;
    }

    public Integer hasPlanedByWorkshopSectionId(String id) {
        String notPlanCountBql = "select count(id) as planCount from componentBatchOrder.componentBatchOrder where WORKSHOPSECTIONID = @workShopSectionId and (sectionStatus = 1)";
        int notPlanCount = bqlExecuteScalar(notPlanCountBql, Arrays.asList(NameSpaceEnum.componentBatchOrder), Arrays.asList("workShopSectionId"), Arrays.asList(id));
        return notPlanCount;
    }

    private void checkHkParam(Hk hk) {
        String buttJoint = hk.getButtJoint();
        Integer buttJointNum = hk.getButtJointNum();
        String holeDigging = hk.getHoleDigging();
        Integer holeDiggingNum = hk.getHoleDiggingNum();
        String id = hk.getId();
        checkParamId(id);
        if (buttJointNum != null && buttJointNum < 0) {
            throw new RuntimeException("请输入正确的对接数.");
        }
        if (holeDiggingNum != null && holeDiggingNum < 0) {
            throw new RuntimeException("请输入正确的挖孔数.");
        }

        if ("1".equals(buttJoint) && buttJointNum == 0) {
            throw new RuntimeException("请输入对接数.");
        }

        if ("1".equals(holeDigging) && holeDiggingNum == 0) {
            throw new RuntimeException("请输入挖孔数.");
        }

        if ("0".equals(holeDigging) && holeDiggingNum != 0) {
            throw new RuntimeException("挖孔数为否,请勿输入挖孔数.");
        }
        if ("0".equals(buttJoint) && buttJointNum != 0) {
            throw new RuntimeException("对接数为否,请勿输入对接数.");
        }
    }
}
