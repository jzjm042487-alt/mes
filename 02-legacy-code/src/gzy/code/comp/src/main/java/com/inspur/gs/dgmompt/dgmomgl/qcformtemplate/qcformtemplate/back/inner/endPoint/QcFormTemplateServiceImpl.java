package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.endPoint;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.EntityFilter;
import com.inspur.edp.cef.entity.condition.SortType;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.SqlValidator;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.enums.QcPerformType;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.param.PerformAndPartType;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.Nullable;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: QcFormTemplateServiceImpl
 * @date 2023年10月04日 10:32
 */
public class QcFormTemplateServiceImpl extends BaseService implements QcFormTemplateService {
    private List<String> itemGroupMetaId = Arrays.asList("d5c9f241-8a79-4d97-a806-aa36686a086f");
    private List<String> itemMetaId = Arrays.asList("28ee7fab-0d3d-4781-bd09-71c2b57080f3");
    private List<String> qtQsDetailMetaId = Arrays.asList("eff1a685-6800-4d43-9782-ef9bc564f4e8");
    private String deleteQtQsDetailBql = "delete from QtQsDetail.QtQsDetail where qcTemplateQcStandardId = @qcStandardManId";
    private String qcDefaultTemplateVoBql = "select qcd.ID id,qcs.ID qcsId,qcs.QCSTANDARDNAMES qcStandardNames,qcd.NAME qcDataTemplateName,qcd.remark remark,qcf.PERFORMTYPE performType,qcf.PARTTYPENAME partTypeName,qcf.NAME qcFormTemplateName,qcf.reportUrl reportUrl from QcTemplateQcStandard.QcTemplateQcStandard qcs left join QcDataTemplate.QcDataTemplate qcd on qcs.ID = qcd.QCTEMPLATEQCSTANDARDID  left join QcFormTemplate.QcFormTemplate qcf on qcs.QCFORMTEMPLATEID = qcf.ID where qcd.ID = @qcDataTemplateId";

    private String qcDefaultTemplateVoByTemplateIdStandardIdBql = "select distinct qcd.ID id,qcd.NAME name from QcDataTemplate.QcDataTemplate qcd, QtQsDetail.QtQsDetail qsd, QcTemplateQcStandard.QcTemplateQcStandard qcs,QcFormTemplate.QcFormTemplate qcf " +
            " where qcs.QCFORMTEMPLATEID = qcf.ID and qcs.ID = qsd.QCTEMPLATEQCSTANDARDID and qcd.QCTEMPLATEQCSTANDARDID = qcs.ID and qsd.QCSTANDARDID = @qcStandardId and qcf.ID in (@qcFormTemplateIds) and (qcf.HASDISABLE = 0 or qcf.HASDISABLE is null)";

    private List<String> qcDefaultTemplateVoByTemplateIdStandardIdMetaIds = Arrays.asList("a1f72a5f-e077-486c-8198-72a78870ad29", "eff1a685-6800-4d43-9782-ef9bc564f4e8", "34d53839-93fc-46c0-b2eb-155db142b278", "f40777b9-9349-47c5-8e88-e5785ca1a074");
    private String qcDefaultTemplateVoByQcStandardMainIdBql = "select qcd.ID id,qcs.QCSTANDARDNAMES qcStandardNames,qcd.NAME qcDataTemplateName,qcd.remark remark,qcf.PERFORMTYPE performType,qcf.PARTTYPENAME partTypeName,qcf.NAME qcFormTemplateName,qcf.reportUrl reportUrl from QcTemplateQcStandard.QcTemplateQcStandard qcs left join QcDataTemplate.QcDataTemplate qcd on qcs.ID = qcd.QCTEMPLATEQCSTANDARDID  left join QcFormTemplate.QcFormTemplate qcf on qcs.QCFORMTEMPLATEID = qcf.ID where qcs.ID = @qcStandardMainId";
    private String qcDefaultVoBql = "select qdt.hasConclusion hasConclusion,qdt.dynamicValue dynamicValue,qdt.sourceDataId sourceDataId,qdt.referenceNames referenceNames,qdt.dataSql dataSql,qdt.downBoxDisplay downBoxDisplay,qdt.ID qdtDefaultId,qdt.DEFAULTVALUE defaultValue,qdt.UPPERLIMITS upperLimits,qdt.LOWERLIMITS lowerLimits,qdt.PRECISIONNUM precisionNum,qci.id qcTemplateItemId,qci.SORTNO sortNo,qci.RESULTSETSNUM resultSetsNum,qi.ID itemId,qi.NAME name,qi.PERFORMTYPE performType,qi.GROUPID groupId,qi.GROUPNAME groupName,qi.PARTTYPENAME partTypeName,qi.PARTTYPEID partTypeId,qi.qcType qcType,qi.MODULETYPE moduleType,qdt.technicalFile technicalFile,qi.itemValue itemValue from QdtDefault.QdtDefault qdt , QcTemplateItem.QcTemplateItem qci , QcItem.QcItem qi where qdt.QCTEMPLATEITEMID = qci.ID  and qci.ITEMID = qi.ID and qdt.qcDataTemplateId = @qcDataTemplateId order by qci.SORTNO ";

    private String qcQcStandardQcItemVoByBql = "select '' qdtDefaultId,'' defaultValue,0 upperLimits,0 lowerLimits,qcs.id id,qci.id qcTemplateItemId,qci.SORTNO sortNo,qci.RESULTSETSNUM resultSetsNum,qi.ID itemId,qi.NAME  name,qi.PERFORMTYPE performType,qi.GROUPID groupId,qi.GROUPNAME groupName,qi.PARTTYPENAME  partTypeName,qi.PARTTYPEID  partTypeId,qi.qcType qcType,qi.MODULETYPE moduleType,qi.TECHNICALFILE  technicalFile,qi.itemValue  itemValue,qi.precisionNum   precisionNum " +
            "from QcTemplateQcStandard.QcTemplateQcStandard qcs left join QcTemplateItem.QcTemplateItem qci on qcs.id = qci.QCTEMPLATEQCSTANDARDID left join QcItem.QcItem qi on qci.ITEMID = qi.ID " +
            " where qcs.id = @qcStandardMainId order by qci.SORTNO";

    private List<String> qcDefaultTemplateVoMetaDataIds = Arrays.asList("34d53839-93fc-46c0-b2eb-155db142b278", "f40777b9-9349-47c5-8e88-e5785ca1a074", "a1f72a5f-e077-486c-8198-72a78870ad29");

    private List<String> qcQcStandardQcItemVoByBqlMetaDataId = Arrays.asList("a1f72a5f-e077-486c-8198-72a78870ad29", "824c6a3c-0c9f-4f72-979a-ce2b66034d57", "28ee7fab-0d3d-4781-bd09-71c2b57080f3");
    private List<String> qcDefaultVoMetaDataIds = Arrays.asList("32e73124-4cf8-4828-bc61-967cc629dfc0", "824c6a3c-0c9f-4f72-979a-ce2b66034d57", "28ee7fab-0d3d-4781-bd09-71c2b57080f3");

    List<String> qcTemplateQcStandardIdFields = Arrays.asList("qcTemplateQcStandardId");

    @Override
    public List<QcItemGroup> queryQcGroupItem(PerformAndPartType performAndPartType) {
        return beginBefSession(new CallBackReturn<List<QcItemGroup>>() {
            @Override
            public List<QcItemGroup> execute() {
                List<QcItemGroup> qcItemGroups = new ArrayList<>();
                String itemGroupBql = "select id id,MOMITEMGROUPING momItemGrouping,MOMGROUPINGTYPE momGroupingType from DGMOMQUALITYDATAXCFZ.DGMOMQUALITYDATAXCFZ where (MOMDATASTATE = 0 or MOMDATASTATE is null) ";
                String itemBql = "select id id, groupid groupId, groupname groupName, itemvalue itemValue, moduletype moduleType, name name, parttypeid partTypeId, parttypename partTypeName, performtype performType, precisionnum precisionNum, qctype qcType, remark remark, technicalfile technicalFile from QcItem.QcItem where GROUPID = @groupId and (HASDELETED = 0 or HASDELETED is null) order by MOMCREATEEDIT_CREATEDON";
                List<IDbParameter> iDbParameters = new ArrayList<>();
                if (performAndPartType != null) {
                    String performType = performAndPartType.getPerformType();
                    String partTypeIds = performAndPartType.getPartTypeIds();
                    if (StringUtils.isNotEmpty(performType)) {
                        itemGroupBql += " and MOMGROUPINGTYPE = '" + performType + "' ";
                    }
                    if (StringUtils.isNotEmpty(partTypeIds)) {
                        itemBql += " and PARTTYPEID in (@partTypeIds)";
                        iDbParameters.add(getBqlExecuter().makeInOutParam("partTypeIds", Arrays.asList(partTypeIds.split(","))));
                    }
                }
                qcItemGroups = getBqlExecuter().executeSelectStatement(itemGroupBql, itemGroupMetaId, new BaseConvertToList<QcItemGroup>() {
                });
                for (QcItemGroup qcItemGroup : qcItemGroups) {
                    iDbParameters.add(getBqlExecuter().makeInOutParam("groupId", qcItemGroup.getId()));
                    List<QcItem> qcItems = getBqlExecuter().executeSelectStatement(itemBql, itemMetaId, new BaseConvertToList<QcItem>() {
                    }, iDbParameters.toArray(new IDbParameter[iDbParameters.size()]));
                    qcItemGroup.setQcItems(qcItems);
                }
                return qcItemGroups;
            }
        });
    }

    @Override
    public QcFormTemplate queryQcFormTemplate(String id) {
        return beginBefSession(new CallBackReturn<QcFormTemplate>() {
            @Override
            public QcFormTemplate execute() {
                QcFormTemplate qcFormTemplate = getQcFormTemplate(id);
                if (qcFormTemplate == null) return null;
                List<QcStandardMain> qcStandardMains = queryQcStandardMain(getEntityFilter(Arrays.asList("qcFormTemplateId"), Arrays.asList(qcFormTemplate.getId())));
                qcFormTemplate.setQcStandardMains(qcStandardMains);
                for (QcStandardMain qcStandardMain : qcStandardMains) {

                    List<String> qcStandardMainId = Arrays.asList(qcStandardMain.getId());
                    List<QcItemForQcFormTemplate> qcItems = queryQcItem(getEntityFilter(qcTemplateQcStandardIdFields, qcStandardMainId, "sortNo", SortType.Asc));
                    List<QtQsDetail> qtQsDetails = queryQtQsDetail(getEntityFilter(qcTemplateQcStandardIdFields, qcStandardMainId));
                    qcStandardMain.setQcItems(qcItems);
                    qcStandardMain.setQtQsDetails(qtQsDetails);
                }
                return qcFormTemplate;
            }
        });
    }

    @Override
    public QcDefaultTemplateVo queryQdtDefaultById(String id) {
        return beginBefSession(new CallBackReturn<QcDefaultTemplateVo>() {
            @Override
            public QcDefaultTemplateVo execute() {
                return getQcDefaultTemplate(id);
            }
        });
    }

    @Override
    public QcDefaultGroupTemplateVo queryQdtDefaultByAppId(String id) {
        return beginBefSession(new CallBackReturn<QcDefaultGroupTemplateVo>() {
            @Override
            public QcDefaultGroupTemplateVo execute() {
                return getQcDefaultGroupTemplate(id);
            }
        });
    }

    @Override
    public QcDefaultTemplateVo queryQdtDefaultByQcStandardMainId(String qcStandardMainId) {
        return beginBefSession(new CallBackReturn<QcDefaultTemplateVo>() {
            @Override
            public QcDefaultTemplateVo execute() {
                return getQcDefaultTemplateByQcStandardMainId(qcStandardMainId);
            }
        });
    }

    @Override
    public List<QcDataTemplateVo> queryQcDataTemplateVo(QcDataTemplateDto qcDataTemplateDto) {
        return beginBefSession(new CallBackReturn<List<QcDataTemplateVo>>() {
            @Override
            public List<QcDataTemplateVo> execute() {
                if (qcDataTemplateDto == null) {
                    throw new RuntimeException("参数不能为空!");
                }
                String qcFormTemplateId = qcDataTemplateDto.getQcFormTemplateId();
                if (StringUtils.isEmpty(qcFormTemplateId)) {
                    throw new RuntimeException("参数表单模版ID[qcFormTemplateId]不能为空!");
                }
                String[] qcFormTemplateIds = qcFormTemplateId.split(",");
                List<QcDataTemplateVo> qcDataTemplateVos = getBqlExecuter().executeSelectStatement(qcDefaultTemplateVoByTemplateIdStandardIdBql
                        , qcDefaultTemplateVoByTemplateIdStandardIdMetaIds, new BaseConvertToList<QcDataTemplateVo>() {
                        }, new IDbParameter[]{
                                getBqlExecuter().makeInParam("qcFormTemplateIds", Arrays.asList(qcFormTemplateIds)),
                                getBqlExecuter().makeInParam("qcStandardId", qcDataTemplateDto.getQcStandardId())
                        });
                return qcDataTemplateVos;
            }
        });
    }

    public QcDefaultTemplateVo getQcDefaultTemplateByQcStandardMainId(String qcStandardMainId) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<QcDefaultTemplateVo> qcds = getBqlExecuter().executeSelectStatement(qcDefaultTemplateVoByQcStandardMainIdBql, qcDefaultTemplateVoMetaDataIds, new BaseConvertToList<QcDefaultTemplateVo>() {
        }, getBqlExecuter().makeInParam("qcStandardMainId", qcStandardMainId));
        if (!qcds.isEmpty()) {
            QcDefaultTemplateVo qcDefaultTemplateVo = qcds.get(0);
            qcDefaultTemplateVo.setQcItemVoList(getQcItemVoByQcStandardMainId(qcStandardMainId));
            return qcDefaultTemplateVo;
        }
        return null;
    }

    public List<DefaultQcItemVo> getQcItemVoByQcStandardMainId(String qcStandardMainId) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<DefaultQcItemVo> qcds = getBqlExecuter().executeSelectStatement(qcQcStandardQcItemVoByBql, qcQcStandardQcItemVoByBqlMetaDataId, new BaseConvertToList<DefaultQcItemVo>() {
        }, getBqlExecuter().makeInParam("qcStandardMainId", qcStandardMainId));
        return qcds;
    }

    @Override
    public void upsertQcItem(List<QcItem> qcItems) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                for (QcItem qcItem : qcItems) {
                    String id = qcItem.getId();
                    checkQcItemExist(id);
                    saveQcItem(qcItem);
                }
            }
        });
    }

    public void checkQcItemExist(String id) {
        if (StringUtils.isNotEmpty(id)) {
            RespectiveRetrieveResult retrieve = getQcItemLcp().retrieve(id);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过项次id[%s],查询不到数据.", id));
            }
        }
    }

    public QcDefaultTemplateVo getQcDefaultTemplate(String id) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<QcDefaultTemplateVo> qcds = getBqlExecuter().executeSelectStatement(qcDefaultTemplateVoBql, qcDefaultTemplateVoMetaDataIds, new BaseConvertToList<QcDefaultTemplateVo>() {
        }, getBqlExecuter().makeInParam("qcDataTemplateId", id));
        if (!qcds.isEmpty()) {

            QcDefaultTemplateVo qcDefaultTemplateVo = qcds.get(0);
            List<DefaultQcItemVo> defaultQcItemVos = getQcItemVoByQcDataTemplateId(id);
            if (!CollectionUtils.isEmpty(defaultQcItemVos)) {
                handleQcItemDefaultValue(defaultQcItemVos);
            }
            String qcsId = qcDefaultTemplateVo.getQcsId();
            List<DefaultQcItemVo> qcItemVoByQcStandardMain = getQcItemVoByQcStandardMainId(qcsId);
            if (!CollectionUtils.isEmpty(qcItemVoByQcStandardMain) && !CollectionUtils.isEmpty(defaultQcItemVos) && qcItemVoByQcStandardMain.size() != defaultQcItemVos.size()) {
                Map<String, DefaultQcItemVo> itemIdMap = defaultQcItemVos.stream().collect(Collectors.toMap(DefaultQcItemVo::getItemId, Function.identity()));
                List<DefaultQcItemVo> finalQcItemVos = new ArrayList<>();
                for (DefaultQcItemVo qcItemQcStandardMainVo : qcItemVoByQcStandardMain) {
                    DefaultQcItemVo finalQcItemVo = new DefaultQcItemVo();
                    DefaultQcItemVo defaultQcItemVo = itemIdMap.get(qcItemQcStandardMainVo.getItemId());
                    if (Objects.nonNull(defaultQcItemVo)) {
                        BeanUtils.copyProperties(defaultQcItemVo, finalQcItemVo);
                    } else {
                        BeanUtils.copyProperties(qcItemQcStandardMainVo, finalQcItemVo);
                    }
                    finalQcItemVos.add(finalQcItemVo);
                }
                qcDefaultTemplateVo.setQcItemVoList(finalQcItemVos);
            } else {
                qcDefaultTemplateVo.setQcItemVoList(defaultQcItemVos);
            }
            return qcDefaultTemplateVo;
        }
        return null;
    }

    public QcDefaultGroupTemplateVo getQcDefaultGroupTemplate(String id) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<QcDefaultTemplateVo> qcds = getBqlExecuter().executeSelectStatement(qcDefaultTemplateVoBql, qcDefaultTemplateVoMetaDataIds, new BaseConvertToList<QcDefaultTemplateVo>() {
        }, getBqlExecuter().makeInParam("qcDataTemplateId", id));
        if (!qcds.isEmpty()) {
            QcDefaultTemplateVo qcDefaultTemplateVo = qcds.get(0);
            QcDefaultGroupTemplateVo vo = new QcDefaultGroupTemplateVo();
            BeanUtils.copyProperties(qcDefaultTemplateVo, vo);
            List<DefaultQcItemVo> qcItemVoByQcData = getQcItemVoByQcDataTemplateId(id);
            if (!qcItemVoByQcData.isEmpty()) {
                List<DefaultGroupQcItemVo> groupQcItemVos = new ArrayList<>();
                Map<String, List<DefaultQcItemVo>> groupMap = qcItemVoByQcData.stream().collect(Collectors.groupingBy(d -> d.getGroupId() + "," + d.getGroupName()));
                groupMap.forEach((k, v) -> {
                    String[] split = k.split(",");
                    DefaultGroupQcItemVo defaultGroupQcItemVo = new DefaultGroupQcItemVo();
                    defaultGroupQcItemVo.setGroupId(split[0]);
                    defaultGroupQcItemVo.setGroupName(split[1]);
                    if (!CollectionUtils.isEmpty(v)) {
                        handleQcItemDefaultValue(v);
                    }
                    defaultGroupQcItemVo.setQcItems(v);
                    groupQcItemVos.add(defaultGroupQcItemVo);
                });
                vo.setQcGroups(groupQcItemVos);
            }
            return vo;
        }
        return null;
    }

    public void handleQcItemDefaultValue(List<DefaultQcItemVo> v) {
        for (DefaultQcItemVo defaultQcItemVo : v) {
            String dynamicValue = defaultQcItemVo.getDynamicValue();
            String sourceDataId = defaultQcItemVo.getSourceDataId();
            String dataSql = defaultQcItemVo.getDataSql();
            if ("1".equals(dynamicValue) && StringUtils.isBlank(sourceDataId) && StringUtils.isNotBlank(dataSql)) {
                List<DynamicResultRow> resultRows = sqlQueryWithDynamicResultRow(dataSql);
                List<HashMap<String, Object>> values = new ArrayList<>();
                for (DynamicResultRow resultRow : resultRows) {
                    List<String> columnNames = resultRow.get_columnNames();
                    HashMap<String, Object> val = new HashMap<>();
                    for (String columnName : columnNames) {
                        Object o = resultRow.get(columnName);
                        val.put(columnName, o);
                    }
                    values.add(val);
                }
                defaultQcItemVo.setDefaultValue(JSON.toJSONString(values));
            }
        }
    }

    public List<DefaultQcItemVo> getQcItemVoByQcDataTemplateId(String id) {
        return getBqlExecuter().executeSelectStatement(qcDefaultVoBql, qcDefaultVoMetaDataIds, new BaseConvertToList<DefaultQcItemVo>() {
        }, getBqlExecuter().makeInParam("qcDataTemplateId", id));
    }

    @Nullable
    public QcFormTemplate getQcFormTemplate(String id) {
        RespectiveRetrieveResult retrieve = getQcFormTemplateRetrieveById(id);
        if (retrieve == null || retrieve.getData() == null) {
            return null;
        }
        IEntityData data = retrieve.getData();
        BaseConverter<QcFormTemplate> qcFormTemplateBaseConverter = new BaseConverter<QcFormTemplate>() {
        };
        QcFormTemplate qcFormTemplate = qcFormTemplateBaseConverter.convert(data);
        return qcFormTemplate;
    }

    /**
     * 质量检测模版 新增/编辑
     *
     * @param qcFormTemplate 模版参数
     */
    @Override
    public void upsertQcFormTemplate(QcFormTemplate qcFormTemplate) {
        String performType = qcFormTemplate.getPerformType();
        if (QcPerformType.TS.equals(performType) && (StringUtils.isEmpty(qcFormTemplate.getFlawDetecTypeId()) || StringUtils.isEmpty(qcFormTemplate.getFlawDetecTypeName()))) {
            throw new RuntimeException("如果模板类型为探伤模板,请选择探伤类型.");
        }
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String qcFormTemplateId = qcFormTemplate.getId();
                checkQcFormTemplateExist(qcFormTemplateId);
                qcFormTemplateId = saveQcFormTemplate(qcFormTemplate);
                List<QcStandardMain> qcStandardMains = qcFormTemplate.getQcStandardMains();
                if (!CollectionUtils.isEmpty(qcStandardMains)) {
                    handleQcStandardMains(qcFormTemplateId, qcStandardMains);
                }
            }
        });
    }

    @Override
    public void upsertQcDataTemplate(QcDataTemplate qcDataTemplate) {
        String qcTemplateQcStandardId = qcDataTemplate.getQcTemplateQcStandardId();
        if (StringUtils.isEmpty(qcTemplateQcStandardId)) {
            throw new RuntimeException("表单模板-检验标准主表ID不能为空!");
        }
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String qcDataTemplateId = qcDataTemplate.getId();
                checkQcDataTemplateExist(qcDataTemplateId);
                qcDataTemplateId = saveQcDataTemplate(qcDataTemplate);

                List<QdtDefault> qdtDefaults = qcDataTemplate.getQdtDefaults();
                if (!CollectionUtils.isEmpty(qdtDefaults)) {
                    for (int i = 0; i < qdtDefaults.size(); i++) {
                        QdtDefault qdtDefault = qdtDefaults.get(i);
                        checkDynamicSql(qdtDefault);
                        String id = qdtDefault.getId();
                        checkQdtDefaultExist(id);
                        String itemId = qdtDefault.getItemId();
                        String qcTemplateItemId = qdtDefault.getQcTemplateItemId();
                        if (StringUtils.isEmpty(itemId)) {
                            throw new RuntimeException(String.format("项次id为空."));
                        }
                        if (StringUtils.isEmpty(qcTemplateItemId)) {
                            throw new RuntimeException(String.format("表单项次id为空."));
                        }
                        qdtDefault.setQcDataTemplateId(qcDataTemplateId);
                        saveQdtDefault(qdtDefault);
                    }
                }
            }
        });
    }

    @Override
    public List<WeldModelingConfig104> getWeldModelingConfig104(String partsOrderId) {
        return beginBefSession(new CallBackReturn<List<WeldModelingConfig104>>() {
            @Override
            public List<WeldModelingConfig104> execute() {
                checkExistById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                IEntityData po = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                String momPartsDrawingNumber = (String) po.getValue("momPartsDrawingNumber");
                List<WeldModelingConfig104> weldModelingConfig104s = getManyByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partsOrderId), "weldNo", SortType.Asc), new BaseConverter<WeldModelingConfig104>() {
                });
                if (CollectionUtils.isEmpty(weldModelingConfig104s)) {
                    String sql = "select BASEMETAL1SERIALNUMBER pSeqNo,BASEMETAL1NAME pName,BASEMETAL2NAME sName,BASEMETAL2SERIALNUMBER sSeqNo,id weldDetailId, hjff weldMethod, PARENTDRAWING1 pDrawing, BASEMETAL1GRADE pMrl, BASEMETAL1SPECIFICATION pSpec, PARENTDRAWING2 sDrawing, BASEMETAL2GRADES sMrl, BASEMETAL2SPECIFICATIONS sSpec, hflx weldTypeName from DGMOMPTDGMOMGLLJPLMGXHFTEMP where BJTH = '" + momPartsDrawingNumber + "'";
                    weldModelingConfig104s = sqlQuery(sql, new BaseConvertToList<WeldModelingConfig104>() {
                    });
                    weldModelingConfig104s.forEach(x -> x.setPartsOrderId(partsOrderId));
                }
                /*String ssbjId = (String) po.getValue("ssbjId");
                String sql = "SELECT dhfmx.ID weldDetailId,dhfmx.hflx  weldTypeName,dhfmx.hfbm  weldNo,comp1.MRL   pMrl,comp2.MRL   sMrl,dhfmx.PARENTDRAWING1           pDrawing,dhfmx.PARENTDRAWING2           sDrawing,dhfmx.MATERIAL1SPEC pSpec,dhfmx.MATERIAL2SPEC sSpec,to_number(dhfmx.WELDINGNUMBER) weldsNumber FROM DGMOMPTSYNCWELDING dhf LEFT JOIN DGMOMPTSYNCWELDINGDETAIL dhfmx ON dhfmx.idoftheprimarytable = dhf.id left join DGMOMPTDGFGMCOMPONENT comp1 on dhf.SSBJGUID = comp1.SSBJGUID and dhfmx.WELDBASEMETAL1 = comp1.SEQNO left join DGMOMPTDGFGMCOMPONENT comp2 on dhf.SSBJGUID = comp2.SSBJGUID and dhfmx.WELDBASEMETAL2 = comp2.SEQNO WHERE dhf.SSBJGUID = '%s' and dhfmx.MATERIAL1SPEC is not null and dhfmx.MATERIAL2SPEC is not null order by dhfmx.hfbm,dhfmx.WELDBASEMETAL1,dhfmx.WELDBASEMETAL2";
                List<WeldModelingConfig104> weldModelingConfig104s = getManyByEntityFilter(NameSpaceEnum.WeldModelingConfig, getEntityFilter(Arrays.asList("partsOrderId"), Arrays.asList(partsOrderId), "weldNo", SortType.Asc), new BaseConverter<WeldModelingConfig104>() {
                });

                if (CollectionUtils.isEmpty(weldModelingConfig104s)) {
                    weldModelingConfig104s = sqlQuery(String.format(sql, ssbjId), new BaseConvertToList<WeldModelingConfig104>() {
                    });
                    weldModelingConfig104s.forEach(x -> x.setPartsOrderId(partsOrderId));
                }
                weldModelingConfig104s.sort(Comparator.comparing(o -> CustomCodeSorter.parseKey(o.getWeldNo())));*/
                return weldModelingConfig104s;
            }
        });
    }


    @Override
    public void saveWeldModelingConfig104(List<WeldModelingConfig104> weldModelingConfig104s) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                String partsOrderId = weldModelingConfig104s.get(0).getPartsOrderId();
                checkExistById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                IEntityData entityData = getById(partsOrderId, NameSpaceEnum.DGMOMGLCLFSCGL);
                Object ssbjId = entityData.getValue("ssbjId");
                if (ssbjId == null) {
                    throw new RuntimeException("请检查该部件是否已做生产订单下发.");
                }
                String del = "delete from DGMOMPTWELDMODELINGCONFIG where PARTSORDERID = '" + partsOrderId + "'";
                sqlExecute(del);
                for (WeldModelingConfig104 weldModelingConfig104 : weldModelingConfig104s) {
                    weldModelingConfig104.setId("");
                    String sMrl = weldModelingConfig104.getSMrl();
                    String pMrl = weldModelingConfig104.getPMrl();
                    String weldNo = weldModelingConfig104.getWeldNo();
                    String weldDetailId = weldModelingConfig104.getWeldDetailId();
                    partsOrderId = weldModelingConfig104.getPartsOrderId();
                    String pDrawing = weldModelingConfig104.getPDrawing();
                    String sDrawing = weldModelingConfig104.getSDrawing();
                    String pSeqNo = weldModelingConfig104.getPSeqNo();
                    String sSeqNo = weldModelingConfig104.getSSeqNo();
                    if (StringUtils.isAnyBlank(weldDetailId, partsOrderId, pDrawing, weldNo, pSeqNo)) {
                        throw new RuntimeException("参数异常,部件订单id、母材图号、焊缝编号、母材序号不能为空.");
                    }
                    if (weldModelingConfig104.getWeldsNumber() == null || weldModelingConfig104.getWeldsNumber() < 1) {
                        weldModelingConfig104.setWeldsNumber(parseCount(weldNo));
                    }


                    String beforeHtDesc = weldModelingConfig104.getBeforeHtDesc();
                    String afterHt1Desc = weldModelingConfig104.getAfterHt1Desc();
                    String afterHt2Desc = weldModelingConfig104.getAfterHt2Desc();
                    String afterHt3Desc = weldModelingConfig104.getAfterHt3Desc();
                    String afterHt4Desc = weldModelingConfig104.getAfterHt4Desc();
                    String afterHt5Desc = weldModelingConfig104.getAfterHt5Desc();
                    String afterWpDesc = weldModelingConfig104.getAfterWpDesc();

                    if (StringUtils.isNotBlank(beforeHtDesc)) {
                        checkTsMethod(beforeHtDesc);
                    }
                    if (StringUtils.isNotBlank(afterHt1Desc)) {
                        checkTsMethod(afterHt1Desc);
                    }
                    if (StringUtils.isNotBlank(afterHt2Desc)) {
                        checkTsMethod(afterHt2Desc);
                    }
                    if (StringUtils.isNotBlank(afterHt3Desc)) {
                        checkTsMethod(afterHt3Desc);
                    }
                    if (StringUtils.isNotBlank(afterHt4Desc)) {
                        checkTsMethod(afterHt4Desc);
                    }
                    if (StringUtils.isNotBlank(afterHt5Desc)) {
                        checkTsMethod(afterHt5Desc);
                    }
                    if (StringUtils.isNotBlank(afterWpDesc)) {
                        checkTsMethod(afterWpDesc);
                    }

                    /*if (StringUtils.isBlank(pMrl)) {
                        IEntityData pByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgFgmComponent, getEntityFilter(Arrays.asList("SsbjGuid", "SeqNo", "Drawing", "IsDelete"), Arrays.asList((String) ssbjId, pSeqNo, pDrawing, "0")));
                        if (pByEntityFilter != null) {
                            weldModelingConfig104.setPMrl((String) pByEntityFilter.getValue("Mrl"));
                            weldModelingConfig104.setPSpec((String) pByEntityFilter.getValue("PlmGuige"));
                        }
                    }
                    if (StringUtils.isBlank(sMrl) && StringUtils.isNotBlank(sDrawing) && StringUtils.isNotBlank(sSeqNo)) {
                        IEntityData sByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgFgmComponent, getEntityFilter(Arrays.asList("SsbjGuid", "SeqNo", "Drawing", "IsDelete"), Arrays.asList((String) ssbjId, sSeqNo, sDrawing, "0")));
                        if (sByEntityFilter != null) {
                            weldModelingConfig104.setSMrl((String) sByEntityFilter.getValue("Mrl"));
                            weldModelingConfig104.setSSpec((String) sByEntityFilter.getValue("PlmGuige"));
                        }
                    }*/
                }
                batchSave(weldModelingConfig104s, NameSpaceEnum.WeldModelingConfig);
            }
        });
    }

    public void checkTsMethod(String beforeHtDesc) {
        List<DetectionItem> detectionItems = DetectionItem.parseLine(beforeHtDesc);
        for (DetectionItem detectionItem : detectionItems) {
            String name = detectionItem.getName();
            IEntityData oneByEntityFilter = getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momRemark", "momDataState"), Arrays.asList(name, "0")));
            oneByEntityFilter = oneByEntityFilter == null ? getOneByEntityFilter(NameSpaceEnum.DgMomFgmTSmethod, getEntityFilter(Arrays.asList("momTsMethod", "momDataState"), Arrays.asList(name, "0"))) : oneByEntityFilter;
            if (oneByEntityFilter == null) {
                throw new RuntimeException("请先确认探伤方式维护是否已添加:" + name);
            }
        }
    }

    @Override
    public void saveWeldProductionMsg(List<WeldProductionMsg> weldProductionMsgs) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (weldProductionMsgs.stream().anyMatch(x -> StringUtils.isBlank(x.getPartsOrderId()))) {
                    throw new RuntimeException("部件订单id不能为空!");
                }
                if (weldProductionMsgs.stream().map(WeldProductionMsg::getPartsOrderId).distinct().count() != 1) {
                    throw new RuntimeException("部件订单id不相同!");
                }
                String partsOrderId = weldProductionMsgs.get(0).getPartsOrderId();
                String sql = "delete from DGMOMPTWELDPRODUCTIONMSG where partsOrderId = '" + partsOrderId + "'";
                sqlExecute(sql);
                weldProductionMsgs.forEach(x -> x.setId(null));
                batchSave(weldProductionMsgs, NameSpaceEnum.WeldProductionMsg);
            }
        });
    }

    /**
     * 根据输入字符串计算数量
     *
     * @param input 例如 "K50-52", "H1-2", "K11"
     * @return 数量
     */
    public static int parseCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        input = input.trim().toUpperCase();

        // 判断是否有范围（-号）
        if (input.contains("-")) {
            String[] parts = input.split("-");
            if (parts.length != 2) {
                return 0; // 无效输入
            }

            String left = parts[0].trim();
            String right = parts[1].trim();

            // 左边可能有字母+数字
            String prefix = left.replaceAll("\\d", ""); // 提取字母部分
            String leftNumStr = left.replaceAll("\\D", ""); // 提取数字部分
            String rightNumStr = right.replaceAll("\\D", ""); // 提取数字部分

            if (leftNumStr.isEmpty() || rightNumStr.isEmpty()) {
                return 0;
            }

            int leftNum = Integer.parseInt(leftNumStr);
            int rightNum = Integer.parseInt(rightNumStr);

            // 仅在前后字母相同的情况下有效
            if (!prefix.equals(right.replaceAll("\\d", "")) && !right.matches("\\d+")) {
                return 0;
            }

            return Math.max(0, rightNum - leftNum + 1);
        } else {
            // 单个编号，返回 1
            return 1;
        }
    }

    private void checkDynamicSql(QdtDefault qdtDefault) {
        String dynamicValue = qdtDefault.getDynamicValue();
        if ("1".equals(dynamicValue)) {
            String sourceDataId = qdtDefault.getSourceDataId();
            String dataSql = qdtDefault.getDataSql();
            if (StringUtils.isBlank(sourceDataId)) {
                if (StringUtils.isBlank(dataSql)) {
                    throw new RuntimeException("请检查质检项目配置的[动态值且非引用数据源],是否配置数据源的SQL.");
                }
                if (!SqlValidator.isSafeSelectSql(dataSql)) {
                    throw new RuntimeException("无效SQL.");
                }
            } else {
                if (StringUtils.isNotBlank(dataSql)) {
                    throw new RuntimeException("请检查质检项目配置的[动态值且引用数据源],无需配置数据源的SQL.");
                }
            }
        }
    }

    public void saveQdtDefault(QdtDefault qdtDefault) {
        String id = qdtDefault.getId();
        IStandardLcp qdtDefaultLcp = getQdtDefaultLcp();
        IEntityData qdtDefaultLcpEntityData = StringUtils.isEmpty(id) ? qdtDefaultLcp.retrieveDefault() : qdtDefaultLcp.retrieve(id).getData();
        qdtDefault.setId(qdtDefaultLcpEntityData.getID());
        LcpEntityDataUtils.generateByBe(qdtDefaultLcpEntityData, qdtDefault);
        qdtDefaultLcp.save();
    }

    public void checkQdtDefaultExist(String id) {
        if (StringUtils.isNotEmpty(id)) {
            RespectiveRetrieveResult retrieve = getQdtDefaultLcp().retrieve(id);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过数据模板默认值id[%s],查询不到数据.", id));
            }
        }
    }

    public String saveQcDataTemplate(QcDataTemplate qcDataTemplate) {
        String id = qcDataTemplate.getId();
        IStandardLcp qcDataTemplateLcp = getQcDataTemplateLcp();
        IEntityData qcDataTemplateEntityData = StringUtils.isEmpty(id) ? qcDataTemplateLcp.retrieveDefault() : qcDataTemplateLcp.retrieve(id).getData();
        qcDataTemplate.setId(qcDataTemplateEntityData.getID());
        LcpEntityDataUtils.generateByBe(qcDataTemplateEntityData, qcDataTemplate);
        qcDataTemplateLcp.save();
        return qcDataTemplate.getId();
    }


    public String saveQcItem(QcItem qcItem) {
        String id = qcItem.getId();
        IStandardLcp qcItemLcp = getQcItemLcp();
        IEntityData qcItemEntityData = StringUtils.isEmpty(id) ? qcItemLcp.retrieveDefault() : qcItemLcp.retrieve(id).getData();
        qcItem.setId(qcItemEntityData.getID());
        LcpEntityDataUtils.generateByBe(qcItemEntityData, qcItem);
        qcItemLcp.save();
        return qcItem.getId();
    }

    public void checkQcDataTemplateExist(String id) {
        if (StringUtils.isNotEmpty(id)) {
            RespectiveRetrieveResult retrieve = getQcDataTemplateLcp().retrieve(id);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过数据模板id[%s],查询不到数据.", id));
            }
        }
    }


    public void handleQcStandardMains(String qcFormTemplateId, List<QcStandardMain> qcStandardMains) {
        for (int i = 0; i < qcStandardMains.size(); i++) {
            QcStandardMain qcStandardMain = qcStandardMains.get(i);
            String qcStandardMainId = qcStandardMain.getId();

            checkQcStandardMainExist(qcStandardMainId);
            qcStandardMain.setQcFormTemplateId(qcFormTemplateId);
            qcStandardMainId = saveQcStandardMain(qcStandardMain);

            List<QcItemForQcFormTemplate> qcItems = qcStandardMain.getQcItems();
            handleQcTemplateItems(qcStandardMainId, qcItems);

            List<QtQsDetail> qtQsDetails = qcStandardMain.getQtQsDetails();
            handleQtQsDetails(qcStandardMainId, qtQsDetails);
        }
    }

    public void handleQtQsDetails(String qcStandardMainId, List<QtQsDetail> qtQsDetails) {
        if (!CollectionUtils.isEmpty(qtQsDetails)) {
            deleteQtQsDetailByQcStandardMainId(qcStandardMainId);
            for (int y = 0; y < qtQsDetails.size(); y++) {
                QtQsDetail qtQsDetail = qtQsDetails.get(y);
//                checkQtQsDetailExist(qtQsDetail.getId());
                qtQsDetail.setQcTemplateQcStandardId(qcStandardMainId);
                saveQtQsDetail(qtQsDetail);
            }
        }
    }

    public void deleteQtQsDetailByQcStandardMainId(String qcStandardMainId) {
        int qcDataTemplateId = getBqlExecuter().executeBqlStatement(deleteQtQsDetailBql, qtQsDetailMetaId, getBqlExecuter().makeInParam("qcStandardManId", qcStandardMainId));
    }

    public void handleQcTemplateItems(String qcStandardMainId, List<QcItemForQcFormTemplate> qcItems) {
        if (!CollectionUtils.isEmpty(qcItems)) {
            for (int x = 0; x < qcItems.size(); x++) {
                QcItemForQcFormTemplate qcItemForQcFormTemplate = qcItems.get(x);
                if (qcItemForQcFormTemplate.getSortNo() == null || qcItemForQcFormTemplate.getResultSetsNum() == null) {
                    throw new RuntimeException("项次配置缺少排序号或者结果组数值.");
                }
                String qcItemForQcFormTemplateId = qcItemForQcFormTemplate.getId();
                checkQcItemForQcFormTemplateExist(qcItemForQcFormTemplateId);
                qcItemForQcFormTemplate.setQcTemplateQcStandardId(qcStandardMainId);
                String itemId = qcItemForQcFormTemplate.getItemId();
                if (StringUtils.isEmpty(itemId)) {
                    throw new RuntimeException("缺少项次ID.");
                }
                saveQcTemplateItem(qcItemForQcFormTemplate);
            }
        }
    }

    public void saveQtQsDetail(QtQsDetail qtQsDetail) {
        String id = qtQsDetail.getId();
        IStandardLcp qtQsDetailLcp = getQtQsDetailLcp();
        IEntityData qtQsDetailEntityData = StringUtils.isEmpty(id) ? qtQsDetailLcp.retrieveDefault() : qtQsDetailLcp.retrieve(id).getData();
        qtQsDetail.setId(qtQsDetailEntityData.getID());
        LcpEntityDataUtils.generateByBe(qtQsDetailEntityData, qtQsDetail);
        qtQsDetailLcp.save();
    }

    public void checkQtQsDetailExist(String id) {
        if (StringUtils.isNotEmpty(id)) {
            RespectiveRetrieveResult retrieve = getQtQsDetailLcp().retrieve(id);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过检验标准id[%s],查询不到数据.", id));
            }
        }
    }

    public void saveQcTemplateItem(QcItemForQcFormTemplate qcItemForQcFormTemplate) {
        String id = qcItemForQcFormTemplate.getId();
        IStandardLcp qcTemplateItemLcp = getQcTemplateItemLcp();
        IEntityData QcTemplateItemEntityData = StringUtils.isEmpty(id) ? qcTemplateItemLcp.retrieveDefault() : qcTemplateItemLcp.retrieve(id).getData();
        qcItemForQcFormTemplate.setId(QcTemplateItemEntityData.getID());
        LcpEntityDataUtils.generateByBe(QcTemplateItemEntityData, qcItemForQcFormTemplate);
        qcTemplateItemLcp.save();
    }

    public void checkQcItemForQcFormTemplateExist(String qcItemForQcFormTemplateId) {
        if (StringUtils.isNotEmpty(qcItemForQcFormTemplateId)) {
            RespectiveRetrieveResult retrieve = getQcTemplateItemLcp().retrieve(qcItemForQcFormTemplateId);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过质检表单项次id[%s],查询不到数据.", qcItemForQcFormTemplateId));
            }
        }
    }

    /**
     * 保存表单模板
     *
     * @param qcFormTemplate
     * @return
     */
    public String saveQcFormTemplate(QcFormTemplate qcFormTemplate) {
        String id = qcFormTemplate.getId();
        IStandardLcp qcFormTemplateLcp = getQcFormTemplateLcp();
        IEntityData qcFormTemplateEntityData = StringUtils.isEmpty(id) ? qcFormTemplateLcp.retrieveDefault() : qcFormTemplateLcp.retrieve(id).getData();
        qcFormTemplate.setId(qcFormTemplateEntityData.getID());
        LcpEntityDataUtils.generateByBe(qcFormTemplateEntityData, qcFormTemplate);
        qcFormTemplateLcp.save();
        return qcFormTemplate.getId();
    }


    /**
     * 保存质检模板-检验标准主表
     *
     * @param qcStandardMain
     * @return
     */
    public String saveQcStandardMain(QcStandardMain qcStandardMain) {
        String id = qcStandardMain.getId();
        IStandardLcp qcStandardMainLcp = getQcStandardMainLcp();
        IEntityData qcStandardMainEntityData = StringUtils.isEmpty(id) ? qcStandardMainLcp.retrieveDefault() : qcStandardMainLcp.retrieve(id).getData();
        qcStandardMain.setId(qcStandardMainEntityData.getID());
        LcpEntityDataUtils.generateByBe(qcStandardMainEntityData, qcStandardMain);
        qcStandardMainLcp.save();
        return qcStandardMain.getId();
    }

    public void checkQcFormTemplateExist(String id) {
        if (StringUtils.isNotEmpty(id)) {
            QcFormTemplate qcFormTemplateFromDb = getQcFormTemplate(id);
            if (qcFormTemplateFromDb == null) {
                throw new RuntimeException(String.format("通过质检表单模板id[%s],查询不到数据.", id));
            }
        }
    }

    public void checkQcStandardMainExist(String qcStandardMainId) {
        if (StringUtils.isNotEmpty(qcStandardMainId)) {
            RespectiveRetrieveResult retrieve = getQcStandardMainLcp().retrieve(qcStandardMainId);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过质检表单模板-检验标准主表id[%s],查询不到数据.", qcStandardMainId));
            }
        }
    }

    public RespectiveRetrieveResult getQcFormTemplateRetrieveById(String id) {
        IStandardLcp lcpQcFormTemplate = getQcFormTemplateLcp();
        RespectiveRetrieveResult retrieve = lcpQcFormTemplate.retrieve(id);
        return retrieve;
    }

    public IStandardLcp getQcFormTemplateLcp() {
        IStandardLcp lcpQcFormTemplate = LcpFactoryManagerUtils.createLcp(qcFormTemplateNameSpace);
        return lcpQcFormTemplate;
    }

    public IStandardLcp getQcDataTemplateLcp() {
        IStandardLcp lcpQcDataTemplate = LcpFactoryManagerUtils.createLcp(qcDataTemplateNameSpace);
        return lcpQcDataTemplate;
    }

    public IStandardLcp getQdtDefaultLcp() {
        IStandardLcp lcpQdtDefault = LcpFactoryManagerUtils.createLcp(qdtDefaultNameSpace);
        return lcpQdtDefault;
    }

    public IStandardLcp getQcItemLcp() {
        IStandardLcp lcpQdtDefault = LcpFactoryManagerUtils.createLcp(qdtItemNameSpace);
        return lcpQdtDefault;
    }

    public List<QtQsDetail> queryQtQsDetail(EntityFilter entityFilter) {
        IStandardLcp lcpQtQsDetail = getQtQsDetailLcp();
        List<IEntityData> qtQsDetailDatas = lcpQtQsDetail.query(entityFilter);
        BaseConverter<QtQsDetail> qtQsDetailBaseConverter = new BaseConverter<QtQsDetail>() {
        };
        return qtQsDetailBaseConverter.convertList(qtQsDetailDatas);
    }

    public IStandardLcp getQtQsDetailLcp() {
        IStandardLcp lcpQtQsDetail = LcpFactoryManagerUtils.createLcp(qtQsDetailNameSpace);
        return lcpQtQsDetail;
    }

    public List<QcItemForQcFormTemplate> queryQcItem(EntityFilter entityFilter) {
        IStandardLcp lcpQcTemplateItem = getQcTemplateItemLcp();
        List<IEntityData> qcTemplateItemDatas = lcpQcTemplateItem.query(entityFilter);
        BaseConverter<QcItemForQcFormTemplate> qcItemForQcFormTemplateBaseConverter = new BaseConverter<QcItemForQcFormTemplate>() {
        };
        return qcItemForQcFormTemplateBaseConverter.convertList(qcTemplateItemDatas);
    }

    public IStandardLcp getQcTemplateItemLcp() {
        IStandardLcp lcpQcTemplateItem = LcpFactoryManagerUtils.createLcp(qcTemplateItemNameSpace);
        return lcpQcTemplateItem;
    }

    public List<QcStandardMain> queryQcStandardMain(EntityFilter entityFilter) {
        IStandardLcp lcpQcStandardMain = getQcStandardMainLcp();
        List<IEntityData> qcStandardMainDatas = lcpQcStandardMain.query(entityFilter);
        BaseConverter<QcStandardMain> qcStandardMainBaseConverter = new BaseConverter<QcStandardMain>() {
        };
        List<QcStandardMain> qcStandardMains = qcStandardMainBaseConverter.convertList(qcStandardMainDatas);
        return qcStandardMains;
    }

    private IStandardLcp getQcStandardMainLcp() {
        IStandardLcp lcpQcStandardMain = LcpFactoryManagerUtils.createLcp(qcTemplateQcStandardNameSpace);
        return lcpQcStandardMain;
    }


}
