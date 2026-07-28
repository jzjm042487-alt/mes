package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.fpis.*;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling.PartType;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: QcPointTemplateServiceImpl
 * @date 2023年10月04日 10:32
 */
public class FpisServiceImpl extends BaseService implements FpisService {
    private List<String> dgFgmPartTypeMetaConfigId = Arrays.asList("28b75b3e-cfcc-4524-9c86-0589cb694ead");
    private String getPartTypeIdBql = "select py.id partTypeId, py.momPartType partTypeName from DGMOMPTDGFGMPARTTYPE py, DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = '%s' and py.MomDataType = '%s' and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0) and py.MOMWORKSHOP = '%s'";
    private String queryProcessByStandardTemplateId = "select MOMPROCESSID processId,MOMSERIALNUMBER serialNumber,MOMPROCESSCODE processCode,MOMPROCESSNAME processName,MOMQUALITYPOINT qcPointType from " + NameSpaceEnum.DGMOMGLLJBZGXMB + ".DGMOMGLLJBZGXMXB" + " where PARENTID = @standardProcessTemplateId and MOMDATASTATE = 0 and momlsabandon = 0 order by MOMSERIALNUMBER";

    @Override
    public Fpis queryQcPointTemplate(String id, String action) {
        return beginBefSession(new CallBackReturn<Fpis>() {
            @Override
            public Fpis execute() {
                Fpis fpis = getFpisById(id);
                if (fpis != null) {
                    fpis.setFpisDetail(getFpisDetailVo(id, action));
                }
                return fpis;
            }
        });
    }

    @Override
    public List<HashMap<String, Object>> generalStatistics() {
        List<HashMap<String, Object>> results = new ArrayList<>();
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = requestAttributes.getRequest();
        String sql = request.getHeader("customer_sql");
        if (StringUtils.isBlank(sql)) {
            sql = "SELECT SCGL.MOMJOBNUMBER 工号, SCGL.MOMPARTSDRAWINGNUMBER 部件图号, SCGL.MOMPARTSDRAWINGNAME 部件名称, SCGL.MOMPROJECTPLAN 计划出产时间, LJQD.FARM 出产车间, CASE WHEN EXISTS ( SELECT 1 FROM DGMOMPTDISPATCHORDER DIS WHERE DIS.PARTORDERPLANID = SCGL.ID AND DIS.PROCESSNAME = '弯管' AND DIS.PLANSTATUS != 2 ) THEN '未全部报工' ELSE '已全部报工' END AS 弯管报工状态, ( SELECT nvl(SUM(FINISHEDNUM),0)  from DGMOMPTDISPATCHORDER WHERE JOBNUMBER= SCGL.MOMJOBNUMBER  AND PARTSDRAWINGNUMBER=SCGL.MOMPARTSDRAWINGNUMBER and PROCESSNO ='S821101300' ) AS 水压管屏完成数量, CASE WHEN ( SELECT nvl(SUM(FINISHEDNUM),0)  from DGMOMPTDISPATCHORDER WHERE JOBNUMBER= SCGL.MOMJOBNUMBER  AND PARTSDRAWINGNUMBER=SCGL.MOMPARTSDRAWINGNUMBER and PROCESSNO ='S821101300' ) = ASSEMBLY.装配总数量 THEN ( SELECT MAX(XBK.MOMCREATEEDIT_LASTCHANGEDON) FROM DGMOMPTDGMOMGLLJEJKGLXBK XBK WHERE XBK.MOMJOBNUMBER = SCGL.MOMJOBNUMBER AND XBK.MOMCOMPONENTDRAWINGNO = SCGL.MOMPARTSDRAWINGNUMBER AND XBK.MOMMATERIALFORM = '3' AND XBK.MOMNUMBER <= 0 ) ELSE NULL END AS 水压完工时间, ( SELECT COUNT(XBK.ID) FROM DGMOMPTDGMOMGLLJEJKGLXBK XBK WHERE XBK.MOMJOBNUMBER = SCGL.MOMJOBNUMBER AND XBK.MOMCOMPONENTDRAWINGNO = SCGL.MOMPARTSDRAWINGNUMBER AND XBK.MOMMATERIALFORM = '2' AND XBK.MOMNUMBER <= 0 ) AS 热处理管屏完成数量, CASE WHEN ( SELECT COUNT(XBK.ID) FROM DGMOMPTDGMOMGLLJEJKGLXBK XBK WHERE XBK.MOMJOBNUMBER = SCGL.MOMJOBNUMBER AND XBK.MOMCOMPONENTDRAWINGNO = SCGL.MOMPARTSDRAWINGNUMBER AND XBK.MOMMATERIALFORM = '2' AND XBK.MOMNUMBER <= 0 ) = ASSEMBLY.装配总数量 THEN ( SELECT MAX(XBK.MOMCREATEEDIT_LASTCHANGEDON) FROM DGMOMPTDGMOMGLLJEJKGLXBK XBK WHERE XBK.MOMJOBNUMBER = SCGL.MOMJOBNUMBER AND XBK.MOMCOMPONENTDRAWINGNO = SCGL.MOMPARTSDRAWINGNUMBER AND XBK.MOMMATERIALFORM = '2' AND XBK.MOMNUMBER <= 0 ) ELSE NULL END AS 热处理完工时间, ( SELECT nvl(SUM(FINISHEDNUM),0)  from DGMOMPTDISPATCHORDER WHERE JOBNUMBER= SCGL.MOMJOBNUMBER  AND PARTSDRAWINGNUMBER=SCGL.MOMPARTSDRAWINGNUMBER and PROCESSNO ='S672151300' ) AS 油包管屏完成数量, CASE WHEN ( SELECT nvl(SUM(FINISHEDNUM),0)  from DGMOMPTDISPATCHORDER WHERE JOBNUMBER= SCGL.MOMJOBNUMBER  AND PARTSDRAWINGNUMBER=SCGL.MOMPARTSDRAWINGNUMBER and PROCESSNO ='S672151300' ) = ASSEMBLY.装配总数量 THEN ( SELECT MAX(XBK.MOMCREATEEDIT_LASTCHANGEDON) FROM DGMOMPTDGMOMGLLJEJKGLXBK XBK WHERE XBK.MOMJOBNUMBER = SCGL.MOMJOBNUMBER AND XBK.MOMCOMPONENTDRAWINGNO = SCGL.MOMPARTSDRAWINGNUMBER AND XBK.MOMMATERIALFORM = '4' AND XBK.MOMNUMBER <= 0 ) ELSE NULL END AS 油包完工时间, ASSEMBLY.装配总数量, ASSEMBLY.装配已报工数量, CASE WHEN ASSEMBLY.装配总数量 = ASSEMBLY.装配已报工数量 THEN ASSEMBLY.最大最后修改时间 ELSE NULL END AS 装配完工日期 FROM DGMOMPTDGMOMGLCLFSCGL SCGL LEFT JOIN DGMOMPTDGFGMCOMPONENT LJQD ON SCGL.SSBJID = LJQD.SSBJGUID LEFT JOIN ( SELECT DER.PARTORDERPLANID, SUM(PLAN.dailyDischargeNum) AS 装配总数量, SUM(PLAN.reportNum) AS 装配已报工数量, MAX(PLAN.MOMCREATEEDIT_LASTCHANGEDON) AS 最大最后修改时间 FROM DGMOMPTAssemblyPlan PLAN LEFT OUTER JOIN DGMOMPTcomponentOrder DER ON PLAN.componentOrderId = DER.ID LEFT JOIN DGMOMPTDGMOMGLCLFSCGL SCGL2 ON SCGL2.ID = DER.PARTORDERPLANID GROUP BY DER.PARTORDERPLANID ) ASSEMBLY ON ASSEMBLY.PARTORDERPLANID = SCGL.ID WHERE SCGL.MOMWORKSHOPLD = '14720016-072c-4752-8a16-d37d1ad866af' AND SCGL.HASDELETED = '0' AND LJQD.DRAWING LIKE '%-0%' AND SCGL.MOMJOBNUMBER NOT LIKE '%Z%' AND SCGL.MOMJOBNUMBER NOT LIKE '%测试%' AND SCGL.MOMJOBNUMBER NOT LIKE '%CS%' AND SCGL.MOMJOBNUMBER NOT LIKE '%z%' AND SCGL.MOMJOBNUMBER NOT LIKE '%hhh%' AND SCGL.MOMJOBNUMBER NOT LIKE '%cs%' AND SCGL.MOMJOBNUMBER NOT LIKE '%不要点%' AND LJQD.LJLB = '管屏' AND LJQD.FARM NOT LIKE '外委' AND SCGL.MOMORDERSTATUS = '3' GROUP BY SCGL.MOMJOBNUMBER, SCGL.MOMPARTSDRAWINGNUMBER, SCGL.MOMPARTSDRAWINGNAME, SCGL.MOMPROJECTPLAN, LJQD.FARM, SCGL.ID, ASSEMBLY.装配总数量, ASSEMBLY.装配已报工数量, ASSEMBLY.最大最后修改时间";
        }
        if (sql.toUpperCase().contains("FOR UPDATE")) {
            return null;
        }
        List<DynamicResultRow> resultRows = sqlQueryWithDynamicResultRow(sql);
        if (!CollectionUtils.isEmpty(resultRows)) {
            for (DynamicResultRow resultRow : resultRows) {
                HashMap<String, Object> r = new HashMap<>();
                List<String> columnNames = resultRow.get_columnNames();
                for (String columnName : columnNames) {
                    r.put(columnName, resultRow.get(columnName));
                }
                results.add(r);
            }
        }
        return results;
    }

    @Override
    public Fpis queryQcPointTemplate(String id) {
        return beginBefSession(new CallBackReturn<Fpis>() {
            @Override
            public Fpis execute() {
                Fpis fpis = getFpisById(id);
                if (fpis != null) {
                    fpis.setFpisDetail(getFpisDetailVo(id, "query"));
                }
                return fpis;
            }
        });
    }

    @Override
    public List<FpisDetailVo> queryFpisDetailByPartTypeId(String partTypeId) {
        return beginBefSession(new CallBackReturn<List<FpisDetailVo>>() {
            @Override
            public List<FpisDetailVo> execute() {
                List<FpisDetailVo> fpisDetailVos = getProcessTemplateByPartsTypeId(partTypeId);
                fpisDetailVos.forEach(fpisDetailVo -> {
                    fpisDetailVo.setFpisProcessList(getFpisProcessVoList(fpisDetailVo.getProcessTemplateId()));
                });
                return fpisDetailVos.stream().sorted(Comparator.comparing(FpisDetailVo::getProcessTemplateName)).collect(Collectors.toList());
            }
        });
    }

    public List<FpisDetailVo> getProcessTemplateByPartsTypeId(String partTypeId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLLJBZGXMB.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(getEntityFilter(Arrays.asList("MomPartCategory", "MomLsAbandon", "MomDataState"), Arrays.asList(partTypeId, "0", "0")));
        BaseConverter<FpisDetailVo> fpisDetailVoBaseConverter = new BaseConverter<FpisDetailVo>() {
        };
        List<FpisDetailVo> fpisDetailVos = fpisDetailVoBaseConverter.convertList(entityDataList);
        return fpisDetailVos;
    }

    @Override
    public List<FpisDetail> queryFpisDetailByFacStandardId(String partPlanOrderId, String facStandardId) {
        return beginBefSession(new CallBackReturn<List<FpisDetail>>() {
            @Override
            public List<FpisDetail> execute() {
                List<FpisDetail> result = new ArrayList<>();
                String momPartsDrawingName = getPartsDrawingName(partPlanOrderId);
                PartType partType = new PartType();
                queryPartType(partType, momPartsDrawingName, getWorkShopId(partPlanOrderId));
                if (Objects.nonNull(partType)) {
                    List<Fpis> fpis = getFpisByFacStandardId(facStandardId, partType.getPartTypeId());
                    for (Fpis fpi : fpis) {
                        IStandardLcp lcp = getLcp(NameSpaceEnum.FPIS_DETAIL.getNameSpace());
                        List<IEntityData> entityDataList = lcp.query(getEntityFilter(Arrays.asList("fpisId"), Arrays.asList(fpi.getId())));
                        BaseConverter<FpisDetail> fpisDetailVoBaseConverter = new BaseConverter<FpisDetail>() {
                        };
                        List<FpisDetail> fpisDetailVos = fpisDetailVoBaseConverter.convertList(entityDataList);
                        result.addAll(fpisDetailVos);
                    }
                }
                return result.stream().map(r -> r.getProcessTemplateId() + ":" + r.getProcessTemplateName()).distinct().map(rr -> {
                    String[] arr = rr.split(":");
                    FpisDetail fpisDetail = new FpisDetail();
                    fpisDetail.setProcessTemplateId(arr[0]);
                    fpisDetail.setProcessTemplateName(arr[1]);
                    return fpisDetail;
                }).collect(Collectors.toList());
            }
        });
    }

    public String getPartsDrawingName(String partPlanOrderId) {
        checkExistById(partPlanOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        IEntityData data = lcp.retrieve(partPlanOrderId).getData();
        String momPartsDrawingName = (String) data.getValue("momPartsDrawingName");
        return momPartsDrawingName;
    }

    public String getWorkShopId(String partPlanOrderId) {
        checkExistById(partPlanOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
        IStandardLcp lcp = getLcp(NameSpaceEnum.DGMOMGLCLFSCGL.getNameSpace());
        IEntityData data = lcp.retrieve(partPlanOrderId).getData();
        String momworkshopld = (String) data.getValue("MomWorkshopld");
        return momworkshopld;
    }

    public String getWorkShopIdByShortName(String shortCode) {
        EntityFilter filters = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition momWorkshopfilterCondition = new FilterCondition(0, "MomFactoryShortName", ExpressCompareType.Equal, shortCode, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(momWorkshopfilterCondition);
        filters.addFilterConditions(list);
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL");
        List<IEntityData> uniqueDataList = lcp.query(filters);
        if (uniqueDataList.isEmpty()) {
            return "";
        }
        return uniqueDataList.get(0).getID();
    }

    public void queryPartType(PartType partType, String partDrawingName, String workShopId) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);

//        workShopId = changeWsIdByPdn(partDrawingName,workShopId);

        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdBql, partDrawingName, "质量", workShopId));
        if (CollectionUtils.isEmpty(resultRows)) {
            String workShopId201 = getWorkShopIdByShortName("201");
            if (workShopId201.equals(workShopId)) {
                resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdBql, partDrawingName, "质量", getWorkShopIdByShortName("101")));
                if (CollectionUtils.isEmpty(resultRows)) {
                    resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdBql, partDrawingName, "质量", getWorkShopIdByShortName("104")));
                }
            }
        }
        if (!CollectionUtils.isEmpty(resultRows)) {
            DynamicResultRow resultRow = resultRows.size() == 1 ? resultRows.get(0) : resultRows.get(1);
            partType.setPartTypeId((String) resultRow.get("partTypeId"));
            partType.setPartTypeName((String) resultRow.get("partTypeName"));
        }
        getBqlExecuter().getOptions().setOptionType(optionType);
    }

    public String changeWsIdByPdn(String partDrawingName, String workShopId) {
        //todo 201   101:集箱  104:容器  201:汽水分离器、锅筒、储水罐
        String wsId = workShopId;
        switch (partDrawingName) {
            case "集箱":
                wsId = getWorkShopIdByShortName("101");
                break;
            case "容器":
                wsId = getWorkShopIdByShortName("104");
                break;
            case "汽水分离器":
            case "锅筒":
            case "储水罐":
                break;
            default:
                break;
        }
        return wsId;
    }

    public List<FpisProcessVo> getFpisProcessVoList(String processTemplateId) {
        String queryProcessByStandardTemplateId = "select MOMPROCESSID processId,MOMSERIALNUMBER serialNumber,MOMPROCESSCODE processCode,MOMPROCESSNAME processName,MOMQUALITYPOINT qcPointType from " + NameSpaceEnum.DGMOMGLLJBZGXMB + ".DGMOMGLLJBZGXMXB" + " where PARENTID = @standardProcessTemplateId and (MOMDATASTATE is null or MOMDATASTATE = 0) and (momlsabandon is null or momlsabandon = 0) order by MOMSERIALNUMBER";
        List<FpisProcessVo> fpisProcessVos = getBqlExecuter().executeSelectStatement(queryProcessByStandardTemplateId, Arrays.asList(NameSpaceEnum.DGMOMGLLJBZGXMB.getMetaId()), new BaseConvertToList<FpisProcessVo>() {
        }, getBqlExecuter().makeInParam("standardProcessTemplateId", processTemplateId));
        return fpisProcessVos;
    }


    @Override
    public void upsertFpis(Fpis fpis) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String id = fpis.getId();
                checkExistById(id, NameSpaceEnum.FPIS);
                saveFpis(fpis);

                List<FpisDetail> fpisDetail = fpis.getFpisDetail();
                if (CollectionUtils.isEmpty(fpisDetail)) {
                    throw new RuntimeException("fpisDetail参数为空!");
                }
                String deleteFpisDetailSql = "delete from DGMOMPTFPISDETAIL where FPISID = '" + id + "'";
                sqlExecute(deleteFpisDetailSql);
                for (FpisDetail detail : fpisDetail) {
                    String processTemplateId = detail.getProcessTemplateId();
                    String processTemplateName = detail.getProcessTemplateName();
                    /*if (StringUtils.isAnyEmpty(processTemplateId,processTemplateName)) {
                        throw new RuntimeException("标准工序模板ID或名称为空!");
                    }*/
                    List<FpisProcess> fpisProcessList = detail.getFpisProcessList();
                    if (CollectionUtils.isEmpty(fpisProcessList)) {
                        throw new RuntimeException("fpisProcessList参数为空!");
                    }
                    for (FpisProcess fpisProcess : fpisProcessList) {
                        fpisProcess.setId("");
//                        String did = fpisProcess.getId();
//                        checkExistById(did, NameSpaceEnum.FPIS_DETAIL);
                        if (StringUtils.isNotEmpty(processTemplateId)) {
                            fpisProcess.setProcessTemplateId(processTemplateId);
                        }
                        if (StringUtils.isNotEmpty(processTemplateName)) {
                            fpisProcess.setProcessTemplateName(processTemplateName);
                        }

                        fpisProcess.setFpisId(fpis.getId());
                    }
                    batchSave(fpisProcessList, NameSpaceEnum.FPIS_DETAIL);
                }
            }
        });
    }

    public void saveFpisDetail(FpisProcess fpisProcess) {
        String id = fpisProcess.getId();
        IStandardLcp lcp = getLcp(NameSpaceEnum.FPIS_DETAIL.getNameSpace());
        IEntityData entityData = StringUtils.isEmpty(id) ? lcp.retrieveDefault() : lcp.retrieve(id).getData();
        fpisProcess.setId(entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, fpisProcess);
        lcp.save();
    }

    public void saveFpis(Fpis fpis) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.FPIS.getNameSpace());
        String id = fpis.getId();
        IEntityData entityData = StringUtils.isEmpty(id) ? lcp.retrieveDefault() : lcp.retrieve(id).getData();
        fpis.setId(entityData.getID());

        LcpEntityDataUtils.generateByBe(entityData, fpis);
        lcp.save();
    }

    public List<FpisDetail> getFpisDetailVo(String id, String action) {
        boolean edit = "edit".equals(action);
        List<FpisDetail> fpisDetailVo = new ArrayList<>();
        List<FpisProcess> fpisProcessList = getFpisDetailByFpisId(id);
        if (!fpisProcessList.isEmpty()) {
            FpisProcess fp = fpisProcessList.get(0);
            String partTypeId = Optional.ofNullable(getFpisById(fp.getFpisId())).map(Fpis::getPartTypeId).orElse("");
            List<FpisDetailVo> processTemplateByPartsTypeId = getProcessTemplateByPartsTypeId(partTypeId);
            Map<String, String> processTemplateId2Name = processTemplateByPartsTypeId.stream().collect(Collectors.toMap(FpisDetailVo::getProcessTemplateId, FpisDetailVo::getProcessTemplateName));
            Map<String, List<FpisProcess>> template2ProcessList = fpisProcessList.stream().collect(Collectors.groupingBy(fpisProcess -> fpisProcess.getProcessTemplateId() + "," + fpisProcess.getProcessTemplateName()));
            template2ProcessList.forEach((k, v) -> {
                FpisDetail fpisDetail = new FpisDetail();
                String[] split = k.split(",");
                String processTemplateId = split[0];
                String processTemplateName = split[1];
                if (edit) {
                    fpisDetail.setDataStatus(processTemplateId2Name.containsKey(processTemplateId) ? 3 : 2);
                }
                setDetailProcessList(edit, v, fpisDetail, processTemplateId, processTemplateName);
                fpisDetailVo.add(fpisDetail);
            });
            if (edit) {
                List<String> template2ProcessListKeys = template2ProcessList.keySet().stream().map(k -> {
                    return k.split(",")[0];
                }).distinct().collect(Collectors.toList());
                processTemplateId2Name.forEach((processTemplateId, processTemplateName) -> {
                    if (!template2ProcessListKeys.contains(processTemplateId)) {
                        FpisDetail fpisDetail = new FpisDetail();
                        fpisDetail.setDataStatus(1);
                        setDetailProcessList(edit, new ArrayList<FpisProcess>(), fpisDetail, processTemplateId, processTemplateName);
                        fpisDetailVo.add(fpisDetail);
                    }
                });
            }
        }
        return fpisDetailVo.stream().sorted(Comparator.comparing(FpisDetail::getDataStatus).reversed()).collect(Collectors.toList());
    }

    private void setDetailProcessList(boolean edit, List<FpisProcess> v, FpisDetail fpisDetail, String processTemplateId, String processTemplateName) {
        List<FpisProcess> latestDataForFpisProcessList = v;
        if (edit) {
            latestDataForFpisProcessList = buildLatestDataIfNecessary(v, getFpisProcessVoList(processTemplateId));
            latestDataForFpisProcessList.forEach(x -> {
                if (StringUtils.isBlank(x.getProcessTemplateId())) {
                    x.setProcessTemplateId(processTemplateId);
                    x.setProcessTemplateName(processTemplateName);
                }
            });
        }
        fpisDetail.setProcessTemplateId(processTemplateId);
        fpisDetail.setProcessTemplateName(processTemplateName);
        fpisDetail.setFpisProcessList(latestDataForFpisProcessList.stream().sorted(Comparator.comparing(FpisProcess::getDataStatus).thenComparing(FpisProcess::getSerialNumber)).collect(Collectors.toList()));
    }

    private List<FpisProcess> buildLatestDataIfNecessary(List<FpisProcess> resultData, List<FpisProcessVo> newData) {
        if (CollectionUtils.isEmpty(newData)) {
            resultData.forEach(r -> r.setDataStatus(2));
            return resultData;
        }
        List<String> newDataProcessIds = newData.stream().map(FpisProcessVo::getProcessId).distinct().collect(Collectors.toList());
        List<String> oldDataProcessIds = resultData.stream().map(FpisProcess::getProcessId).distinct().collect(Collectors.toList());
        resultData.stream().filter(o -> newDataProcessIds.contains(o.getProcessId())).forEach(x -> {
            x.setDataStatus(3);
        });
        resultData.stream().filter(o -> !newDataProcessIds.contains(o.getProcessId())).forEach(x -> {
            x.setDataStatus(2);
        });
        List<FpisProcessVo> addDatas = newData.stream().filter(n -> !oldDataProcessIds.contains(n.getProcessId())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(addDatas)) {
            addDatas.stream().forEach(x -> {
                FpisProcess fpisProcess = new FpisProcess();
                BeanUtils.copyProperties(x, fpisProcess);
                fpisProcess.setDataStatus(1);
                resultData.add(fpisProcess);
            });
        }
        return resultData;
    }

    public List<FpisProcess> getFpisDetailByFpisId(String fpisId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.FPIS_DETAIL.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(getEntityFilter(Arrays.asList("fpisId"), Arrays.asList(fpisId)));
        BaseConverter<FpisProcess> baseConverter = new BaseConverter<FpisProcess>() {
        };
        List<FpisProcess> fpisProcesses = baseConverter.convertList(entityDataList);
        return fpisProcesses;
    }

    public Fpis getFpisById(String id) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.FPIS.getNameSpace());
        RespectiveRetrieveResult retrieve = lcp.retrieve(id);
        IEntityData data = retrieve.getData();
        BaseConverter<Fpis> fpisBaseConverter = new BaseConverter<Fpis>() {
        };
        Fpis fpis = fpisBaseConverter.convert(data);
        return fpis;
    }


    public List<Fpis> getFpisByFacStandardId(String facStandardId, String partTypeId) {
        IStandardLcp lcp = getLcp(NameSpaceEnum.FPIS.getNameSpace());
        List<IEntityData> entityDatas = lcp.query(getEntityFilter(Arrays.asList("facStandardId", "partTypeId"), Arrays.asList(facStandardId, partTypeId)));
        BaseConverter<Fpis> baseConverter = new BaseConverter<Fpis>() {
        };
        return baseConverter.convertList(entityDatas);
    }

}
