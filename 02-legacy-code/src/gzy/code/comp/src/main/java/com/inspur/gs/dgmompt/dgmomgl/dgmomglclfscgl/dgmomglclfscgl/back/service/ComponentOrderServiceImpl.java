package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.bef.api.exceptions.BefException;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.clone.CloneParameter;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bef.entity.exception.ExceptionLevel;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.changeset.IChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.OrderPlan;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.Process;
import com.spire.ms.System.Exception;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description
 * @date 2023年06月19日 16:52
 */
/*@Service
@Transactional(rollbackFor = Exception.class)*/
public class ComponentOrderServiceImpl {
    private Logger logger = LoggerFactory.getLogger(ComponentOrderServiceImpl.class);
    private static final int BATCH_COUNT = 100000;
    private String dgYjyStandardProcessNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess";
    private String processTemplateStandardBql = "select distinct mbmx.MOMPROCESSID processId,mbmx.MOMNEEDDISTRIBUTECONTROL xfjk,gycs.MOMPROCESSPARAMETERNAME processParameterName,mbmx.MOMSERIALNUMBER serialNumber,gxmb.MOMCOMPONENTCATEGORY componentTypeName " +
            " from DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMB gxmb left join DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMXB mbmx on gxmb.id = mbmx.PARENTID left join DGMOMGLLJBZGXMB.DGMOMGLLJGXGYCSB gycs  on mbmx.id = gycs.PARENTID left join DgYjyStandardProcess.DgYjyStandardProcess p  on mbmx.MOMPROCESSID = p.ID " +
            " where 1=1 and (gxmb.MOMDATASTATE is null or gxmb.MOMDATASTATE = '0') and (mbmx.MOMDATASTATE is null or mbmx.MOMDATASTATE = '0') and (gycs.MOMDATASTATE is null or gycs.MOMDATASTATE = '0') and gxmb.MOMTEMPLATETYPE = '1' and (gxmb.MOMLSABANDON = '0' or gxmb.MOMLSABANDON is null) and p.MOMAFFILIATEDFACTORY = @workShopId and gxmb.MOMPARTCATEGORY = @partTypeId and gxmb.MOMCOMPONENTCATEGORY is not null  and mbmx.MOMPROCESSID is not null";

    private List<String> processTemplateStandardMetaId = Arrays.asList("9717922d-aec3-403d-a899-f395728bb066", "c2744734-4955-46ce-b6fe-f3906d72bbb5");
    private String COMPONENT_SORT_FILED = "SSBJBB";
    private static final String F_106 = "106";
    private static final String F_104 = "104";
    private static final String F_201 = "201";
    private List<String> dgFgmPartTypeMetaConfigId = Arrays.asList("28b75b3e-cfcc-4524-9c86-0589cb694ead");
    private String getPartTypeIdBql = "select py.id partTypeId from DgFgmPartType.DgYjyPartType py,DgFgmPartType.DgYjyPartMate pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = @partName and py.MomDataType = @partDataType and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0) and py.MOMWORKSHOP = @workShopId";
    private String getPartTypeIdBql2 = "select py.id partTypeId from DGMOMPTDGFGMPARTTYPE py,DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = '%s' and py.MomDataType = '%s' and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0) and py.MOMWORKSHOP = '%s'";
    private String updateOutSourcingDataSql = "update DGMOMPTOUTSOURCINGDATA a set a.BATCHORDERID = '%s' where a.BATCHORDERID is null and a.JOBNUMBER = '%s' and a.PARTSDRAWINGNUMBER = '%s' and a.COMPONENTDRAWING = '%s' and a.COMPONENTNAME = '%s' and to_char(a.WEIGHT) = '%s'";
    private String updateZxbljhb = "update DGMOMPTDGMOMGLLJJSCZXBLJHB set momdatastate='1'  where MomPartOrderId='%s'";
    private String parentPartOrderPlan = "select sc.ID id,sc.MOMPARTSDRAWINGNUMBER partsDrawingNumber FROM DGMOMPTDGMOMGLCLFSCGL sc WHERE sc.HASDELETED = '0' and sc.ID IN (select s.PARENTORDERID from DGMOMPTDGMOMGLCLFSCGL s where s.id = '%s')";
    private String fgmComponentConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjljqd.dgmomglfgmjcsjljqd.back.DgFgmComponent";
    private String areaFactoryConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMCQGL";
    private static final ComponentOrderServiceImpl singleton = new ComponentOrderServiceImpl();

    private ComponentOrderServiceImpl() {
    }

    public static ComponentOrderServiceImpl getInstance() {
        return singleton;
    }

    private String componentOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";
    private String partOrderPlanConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL";

    private String workshopSectionConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.WorkshopSection";

    private String dispatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";
    private String componentBatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder";

    private String queryDispatchOrderReportedCount = "select count(dod.id) total from dispatchOrder.dispatchOrder do,dispatchOrderDetail.dispatchOrderDetail dod where do.ID = dod.DISPATCHORDERID and dod.REPORTSTATUS in ('1','2')  and do.PARTORDERPLANID = @partOrderPlanId";
    private String deleteComponentOrderBql = "delete from componentOrder.componentOrder where PARTORDERPLANID = @partOrderPlanId";
    private String updateLldGenerateStatus = "update DGMOMGLLXLLD.DGMOMGLLXLLD set HASGENERATED = '0' where MOMPARTORDERPLANID = @partOrderPlanId";

    private String deleteWorkshopSectionBql = "delete from WorkshopSection.WorkshopSection where PARTORDERPLANID = @partOrderPlanId";
    private String updateCboWorkshopSectionId = "update componentBatchOrder.componentBatchOrder cbo set cbo.WORKSHOPSECTIONID = @workShopSectionId ,cbo.valueRatio = @valueRatio , cbo.SECTIONSTATUS = '0' where cbo.id in (@cboIds)";

    private List<String> workshopSectionMetaId = Arrays.asList("decc7282-68bc-4dba-b126-509ff7c139a7");

    private String updateComponentBatchOrderWorkshopSectionBql = "update componentBatchOrder.componentBatchOrder set partTypeId = '',tubePanel = '',workGroupId= '',tubePanelLv = '',workshopSectionId = '' where PARTORDERPLANID = @partOrderPlanId";

    private String deleteDispatchOrderBql = "delete from dispatchOrder.dispatchOrder where PARTORDERPLANID = @partOrderPlanId";

    private String queryDispatchOrderIdsByPartPlanOrderId = "select do.id from dispatchOrder.dispatchOrder do where do.PARTORDERPLANID = @partOrderPlanId";
    private String deleteBatchComponentOrderBql = "delete from componentBatchOrder.componentBatchOrder where PARTORDERPLANID = @partOrderPlanId";

    private String workshopSectionForMrlAndSpec = "select distinct comp.mrl,comp.PLMGUIGE spec from DgFgmBom.DgFgmBom bom,DgFgmComponent.DgFgmComponent comp where bom.MOMDATASTATE = 0 and bom.MOMCOMPONENTGID = comp.id and bom.MOMSSBJGUID = @ssbjguid and (comp.COMPNAME like '%管屏%' or comp.COMPNAME like '%内螺纹管%' or comp.COMPNAME like '%管子%' or comp.COMPNAME like '%钢管%' or comp.COMPNAME like '%管件%' or comp.COMPNAME like '%管组%') and WALLTHICK is not null and DIAMETER is not null and rownum < 2 order by comp.PLMGUIGE";
    private List<String> bomAndComponentEntityIds = Arrays.asList("7dc8c45e-c32a-4c4f-b172-884d936e2651", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
    private String queryComponentBatchOrderIds = "select cbo.id id from componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co where cbo.COMPONENTORDERID = co.ID and LASTPART(co.COMPONENTDRAWINGNUMBER,'-') = '0' and co.COMPONENTDRAWINGNAME like '%管屏%'  and cbo.PARTORDERPLANID = @partOrderPlanId order by co.COMPONENTDRAWINGNUMBER";

    private List<String> coAndCboAndComponentEntityIds = Arrays.asList("7c5ca7c2-9b4e-460b-9c12-df536892df21", "92a86773-bfc3-403b-91c3-e15b83cb448f", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
    private List<String> cboEntityIds = Arrays.asList("e8fc0ae7-8956-48ef-9266-6d180350cdd5");
    private String updateCboPartWorkshopSectionEdit = "update componentBatchOrder.componentBatchOrder cbo set cbo.TUBEPANEL = @tubePanel ,cbo.SECTIONSTATUS = '1' ,cbo.PARTTYPEID = @partTypeId,cbo.TUBEPANELLV = @tubePanelLv,cbo.workGroupId = @workGroupId where cbo.WORKSHOPSECTIONID = @workshopSectionId and cbo.HASDELETED = 0 and cbo.SECTIONSTATUS = '0'";

    private String querySectionStatusCount = "select count(*) from componentBatchOrder.componentBatchOrder cbo where cbo.WORKSHOPSECTIONID = @workshopSectionId and cbo.SECTIONSTATUS = '0'";

    private String queryPartsDrawingName = "select COMPNAME partsDrawingName,SUMWEIGHT sumWeight from DgFgmComponent.DgFgmComponent where DRAWING = @partsDrawingNumber and ISDELETE = 0 and SEQNO = '0' order by SSBJBB desc";

    private List<String> fgmEntityIds = Arrays.asList("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
    private String updateTubePanelsSectionEdit = "update componentBatchOrder.componentBatchOrder cbo set cbo.TUBEPANEL = @tubePanel ,cbo.SECTIONSTATUS = '1' ,cbo.PARTTYPEID = @partTypeId,cbo.TUBEPANELLV = @tubePanelLv,cbo.workGroupId = @workGroupId where cbo.ID = @workshopSectionId and cbo.HASDELETED = 0 and cbo.SECTIONSTATUS = '0'";
    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public <T> List<T> sqlQuery(String sql, BaseConvertToList<T> baseConverter) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<T> r = getBqlExecuter().executeSelectStatement(sql, baseConverter);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        return r;
    }

    public String preImportOrder(ArrayList<Object> orders) {
        List<OrderPlan> orderPlans = new ArrayList<>();
        for (Object order : orders) {
            OrderPlan op = new OrderPlan();
            HashMap<String, Object> oneOrder = (HashMap<String, Object>) order;
            String jobNumber = (String) oneOrder.get("jobNumber");
            String areaFactory = (String) oneOrder.get("areaFactory");
            String virtualware = (String) oneOrder.get("virtualware");
            String partsDrawingNumber = (String) oneOrder.get("partsDrawingNumber");
            String projectName = (String) oneOrder.get("projectName");
            String partsDrawingName = (String) oneOrder.get("partsDrawingName");
            String projectPlan = (String) oneOrder.get("projectPlan");
            String towerDate = (String) oneOrder.get("towerDate");
            Object objWorkshop = oneOrder.get("workshop");
            if (objWorkshop == null) {
                throw new RuntimeException("所属车间不能为空!");
            }
            String workshop = null;
            if (objWorkshop instanceof Integer) {
                workshop = String.valueOf((Integer) objWorkshop);
            } else {
                workshop = (String) objWorkshop;
            }


            if (StringUtils.isAnyEmpty(jobNumber, partsDrawingNumber, projectPlan, workshop)) {
                throw new RuntimeException("工号、部件图号、项目计划日期、所属车间不能为空!");
            }
            partsDrawingNumber = addMx(partsDrawingNumber);
            String workShopId = getMomWorkshopIdByName(workshop);
            if (StringUtils.isEmpty(workShopId)) {
                throw new RuntimeException(workshop + ", 在工厂管理列表中不存在,需录入正确工厂短名或者在工厂管理维护新数据.");
            }
            try {
                DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                        .appendPattern("yyyy-MM")
                        .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                        .toFormatter();
                LocalDate parse = LocalDate.parse(projectPlan, fmt);
            } catch (java.lang.Exception e) {
                try {
                    DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                            .appendPattern("yyyy-MM-dd")
                            .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                            .toFormatter();
                    LocalDate parse = LocalDate.parse(projectPlan, fmt);
                } catch (java.lang.Exception x) {
                    throw new RuntimeException("项目计划日期格式错误,应为：[yyyy-MM 或者 yyyy-MM-dd].");
                }
            }

            op.setJobNumber(jobNumber);
            op.setPartsDrawingNumber(partsDrawingNumber);
            op.setProjectName(projectName);
            op.setProjectPlan(projectPlan);
            op.setPartsDrawingName(partsDrawingName);
            op.setTowerDate(towerDate);
            op.setWorkshop(workshop);
            op.setAreaFactory(areaFactory);
            op.setVirtualware(virtualware);

            setOrderPlanParamForImport(op);
            orderPlans.add(op);
        }
        return JSON.toJSONString(orderPlans);
    }

    /**
     * 计划导入
     *
     * @param orders 订单信息
     */
    public void importOrder(ArrayList<Object> orders) {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
            for (Object order : orders) {
                HashMap<String, Object> oneOrder = (HashMap<String, Object>) order;
                String areaFactory = (String) oneOrder.get("areaFactory");
                String jobNumber = (String) oneOrder.get("jobNumber");
                String partsDrawingNumber = (String) oneOrder.get("partsDrawingNumber");
                String projectName = (String) oneOrder.get("projectName");
                String partsDrawingName = (String) oneOrder.get("partsDrawingName");
                String projectPlan = (String) oneOrder.get("projectPlan");
                String towerDate = (String) oneOrder.get("towerDate");
                String virtualware = (String) oneOrder.get("virtualware");
                String workshop = "";
                Object objWorkshop = oneOrder.get("workshop");
                if (objWorkshop == null) {
                    throw new RuntimeException("所属车间不能为空!");
                }

                if (objWorkshop instanceof Integer) {
                    workshop = String.valueOf((Integer) objWorkshop);
                } else {
                    workshop = (String) objWorkshop;
                }
                partsDrawingNumber = addMx(partsDrawingNumber);
                DynamicResultRow partsDrawingNameIfEmpty = getPartsDrawingNameIfEmpty(partsDrawingNumber);

                if (StringUtils.isEmpty(partsDrawingName)) {
                    partsDrawingName = partsDrawingNameIfEmpty == null ? "" : (String) partsDrawingNameIfEmpty.get("partsDrawingName");
                }

                String sumWeight = partsDrawingNameIfEmpty == null ? "" : (String) partsDrawingNameIfEmpty.get("sumWeight");

                if (StringUtils.isAnyEmpty(jobNumber, partsDrawingNumber, projectPlan, workshop)) {
                    throw new RuntimeException("工号、部件图号、项目计划日期、所属车间不能为空!");
                }
                LocalDate parse = null;
                try {
                    DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                            .appendPattern("yyyy-MM")
                            .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                            .toFormatter();
                    parse = LocalDate.parse(projectPlan, fmt);
                } catch (java.lang.Exception e) {
                    try {
                        DateTimeFormatter fmt = new DateTimeFormatterBuilder()
                                .appendPattern("yyyy-MM-dd")
                                .parseDefaulting(ChronoField.DAY_OF_MONTH, 1)
                                .toFormatter();
                        parse = LocalDate.parse(projectPlan, fmt);
                    } catch (java.lang.Exception x) {
                        throw new RuntimeException("项目计划日期格式错误,应为：[yyyy-MM 或者 yyyy-MM-dd].");
                    }
                }

                String workShopId = getMomWorkshopIdByName(workshop);
                if (StringUtils.isEmpty(workShopId)) {
                    throw new RuntimeException(workshop + ", 在工厂管理列表中不存在,需录入正确工厂短名或者在工厂管理维护新数据.");
                }

                IEntityData iEntityData = queryByJobNumberAndPartsDrawing(jobNumber, partsDrawingNumber);
                if (iEntityData == null) {
                    IEntityData newData = lcp.retrieveDefault();
                    newData.setValue("momJobNumber", jobNumber);
                    newData.setValue("virtualware", virtualware);
                    newData.setValue("momPartsDrawingNumber", partsDrawingNumber);
                    newData.setValue("momProjectName", projectName);
                    newData.setValue("momPartsDrawingName", partsDrawingName);
                    newData.setValue("momTotalWeight", sumWeight);
                    newData.setValue("momProjectPlan", projectPlan);
                    newData.setValue("momTowerDate", parseTowerDate(towerDate));
                    newData.setValue("MomWorkshopld", workShopId);
                    newData.setValue("productionWorkshop", workShopId);
                    newData.setValue("momPlanYear", String.valueOf(parse.getYear()));
                    newData.setValue("momPlanQuarter", String.valueOf((parse.getMonthValue() - 1) / 3 + 1));
                    newData.setValue("momPlanMonthly", String.format("%02d", parse.getMonthValue()));

                    if ("101".equals(workshop)) {
                        newData.setValue("scrollPlanDate", Date.from(parse.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                        newData.setValue("operationType", "1");
                        newData.setValue("hasScrollPlan", "1");
                    }

                    if (StringUtils.isNotEmpty(areaFactory)) {
                        String idByAreaFactory = getIdByAreaFactory(areaFactory, workShopId);
                        if (StringUtils.isNotEmpty(idByAreaFactory)) {
                            AssociationInfo associationInfo = new AssociationInfo();
                            associationInfo.setValue("factoryArea", idByAreaFactory);
                            newData.setValue("factoryArea", associationInfo);
                        }
                    }
                } else {
                    ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(iEntityData.getID());
                    modifyChangeDetail.setItem("momProjectPlan", projectPlan);
                    modifyChangeDetail.setItem("momPlanYear", String.valueOf(parse.getYear()));
                    modifyChangeDetail.setItem("momPlanQuarter", String.valueOf((parse.getMonthValue() - 1) / 3 + 1));
                    modifyChangeDetail.setItem("momPlanMonthly", String.format("%02d", parse.getMonthValue()));
                    if ("101".equals(workshop)) {
                        modifyChangeDetail.setItem("scrollPlanDate", Date.from(parse.atStartOfDay(ZoneId.systemDefault()).toInstant()));
                        modifyChangeDetail.setItem("operationType", "1");
                        modifyChangeDetail.setItem("hasScrollPlan", "1");
                    }
                    lcp.modify(modifyChangeDetail);
                }
                lcp.save();
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        }
    }

    public String getIdByAreaFactory(String areaFactory, String workShopId) {
        if (StringUtils.isNotEmpty(areaFactory)) {
            IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(areaFactoryConfigId);
            List<IEntityData> momPlantName = lcp.query(getEntityFilter(Arrays.asList("MomPlantName", "MomAssociatedFactory"), Arrays.asList(areaFactory, workShopId)));
            if (!CollectionUtils.isEmpty(momPlantName)) {
                return momPlantName.get(0).getID();
            }
        }
        return null;
    }


    public EntityFilter getEntityFilter(List<String> fields, List<String> values) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(0, field, ExpressCompareType.Equal, value, 0, ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(0, field, ExpressCompareType.Equal, value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterWithCompare(List<String> fields, List<String> values, List<ExpressCompareType> expressCompareTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && !CollectionUtils.isEmpty(expressCompareTypes) && fields.size() == values.size() && values.size() == expressCompareTypes.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                expressCompareType = expressCompareType == null ? ExpressCompareType.Equal : expressCompareType;
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(0, field, expressCompareType, value, 0, ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(0, field, expressCompareType, value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        } else {
            throw new RuntimeException("getEntityFilter参数有误,fields、values、expressCompareTypes为空或长度不相等.");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    private String addMx(String pwdn) {
        return pwdn.contains("mx") || pwdn.contains("MX") || pwdn.contains("Mx") || pwdn.contains("mX") ? pwdn : pwdn + "MX";
    }

    public DynamicResultRow getPartsDrawingNameIfEmpty(String partsDrawingNumber) {
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryPartsDrawingName, fgmEntityIds, getBqlExecuter().makeInParam("partsDrawingNumber", partsDrawingNumber));
        return resultRows != null && !resultRows.isEmpty() ? resultRows.get(0) : null;
    }

    private Date parseTowerDate(String towerDate) {
        if (StringUtils.isNotEmpty(towerDate)) {
            try {
                return Date.from(LocalDateTime.parse(towerDate, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")).atZone(ZoneId.systemDefault()).toInstant());
            } catch (java.lang.Exception e2) {
                try {
                    return Date.from(LocalDate.parse(towerDate, DateTimeFormatter.ofPattern("yyyy-MM-dd")).atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
                } catch (java.lang.Exception e3) {
                    return null;
                }
            }
        }
        return null;
    }

    public String getMomWorkshopIdByName(String momWorkshop) {
        EntityFilter filters = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition momWorkshopfilterCondition = new FilterCondition(0, "MomFactoryShortName", ExpressCompareType.Equal, momWorkshop, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(momWorkshopfilterCondition);
        filters.addFilterConditions(list);
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL");
        List<IEntityData> uniqueDataList = lcp.query(filters);
        if (uniqueDataList.isEmpty()) {
            return "";
        }
        return uniqueDataList.get(0).getID();
    }

    public void setOrderPlanParamForImport(OrderPlan op) {
        IEntityData iEntityData = queryByJobNumberAndPartsDrawing(op.getJobNumber(), op.getPartsDrawingNumber());
        if (iEntityData == null) {
            op.setOldProjectPlan("");
            op.setType(1);
        } else {
            op.setOldProjectPlan((String) iEntityData.getValue("momProjectPlan"));
            op.setType(2);
        }
    }

    public IEntityData queryByJobNumberAndPartsDrawing(String momJobNumber, String momPartsDrawingNumber) {
        EntityFilter filters = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition jobNumberfilterCondition = new FilterCondition(0, "MOMJOBNUMBER", ExpressCompareType.Equal, momJobNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition partsDrawingNumberfilterCondition = new FilterCondition(0, "MOMPARTSDRAWINGNUMBER", ExpressCompareType.Equal, momPartsDrawingNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition delCondition = new FilterCondition(0, "HASDELETED", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(jobNumberfilterCondition);
        list.add(partsDrawingNumberfilterCondition);
        list.add(delCondition);
        filters.addFilterConditions(list);
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL");
        List<IEntityData> uniqueDataList = lcp.query(filters);

        if (CollectionUtils.isEmpty(uniqueDataList)) {
            return null;
        }
        if (uniqueDataList.size() != 1) {
            throw new RuntimeException("数据库中存在多个相同的工号[" + momJobNumber + "],部件图号[" + momPartsDrawingNumber + "]数据.");
        }
        return uniqueDataList.get(0);
    }

    /**
     * 保存订单
     *
     * @param componentOrderBes      生成订单
     * @param batchComponentOrderBes 分批订单
     */
    public void saveComponentOrderAndBatchOrder(boolean outSourcingPlanToUpdate, List<ComponentOrderBe> componentOrderBes, List<BatchComponentOrderBe> batchComponentOrderBes) {
        IStandardLcp componentOrderbelcp = LcpFactoryManagerUtils.createLcp(componentOrderConfigId);
        IStandardLcp batchComponentOrderbelcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderConfigId);
        /*for (ComponentOrderBe componentOrderBe : componentOrderBes) {
            IEntityData iEntityData = componentOrderbelcp.retrieveDefault();
            LcpEntityDataUtils.generateByBe(iEntityData, componentOrderBe);
            componentOrderbelcp.save();
        }
        for (BatchComponentOrderBe batchComponentOrderBe : batchComponentOrderBes) {
            IEntityData iEntityData = batchComponentOrderbelcp.retrieveDefault();
            LcpEntityDataUtils.generateByBe(iEntityData, batchComponentOrderBe);
            batchComponentOrderbelcp.save();
        }*/
        Map<String, ComponentOrderBe> levelCode2ComponentOrderId = new HashMap<>();
        batchSave(componentOrderBes, componentOrderbelcp, levelCode2ComponentOrderId);
        Map<String, String> outSourcingPlanMap = batchSaveCbo(outSourcingPlanToUpdate, batchComponentOrderBes, batchComponentOrderbelcp, levelCode2ComponentOrderId);
        if (!outSourcingPlanMap.isEmpty()) {
            outSourcingPlanMap.forEach((k, id) -> {
                String sql = "update DGMOMPTOUTSOURCINGDATA set BATCHORDERID = '%s' where BATCHORDERID is null and JOBNUMBER = '%s' and PARTSDRAWINGNUMBER = '%s' and COMPONENTDRAWING = '%s' and COMPONENTNAME = '%s' and to_char(WEIGHT) = '%s'";
                String[] split = k.split("@");
                int updateOutSourcingDataCount = sqlExecute(String.format(sql, id
                        , split[0]
                        , split[1]
                        , split[2]
                        , split[3]
                        , split[4]
                ));
                logger.error("updateOutSourcingDataCount:{}", updateOutSourcingDataCount);
            });
        }
    }


    public void batchSave(List<ComponentOrderBe> instances, IStandardLcp lcp, Map<String, ComponentOrderBe> levelCode2ComponentOrderId) {
        ArrayList<IChangeDetail> iChangeDetails = new ArrayList<>();
        for (ComponentOrderBe instance : instances) {
            String baseLevelCode = instance.getBaseLevelCode();
            String id = lcp.retrieveDefault().getID();
            instance.setId(id);
            levelCode2ComponentOrderId.put(baseLevelCode, instance);
            String pLevelCode = baseLevelCode.substring(0, baseLevelCode.length() - 4);
            instance.setComponentOrderPid(levelCode2ComponentOrderId.get(pLevelCode) == null ? "" : levelCode2ComponentOrderId.get(pLevelCode).getId());
            ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(id);
            HashMap<String, Object> propertyChanges = iChangeDetail.getPropertyChanges();
            LcpEntityDataUtils.generateByBe(propertyChanges, instance);
            propertyChanges.remove("id");
            iChangeDetails.add(iChangeDetail);
        }
        lcp.modify(iChangeDetails);
        lcp.save();
    }

    public Map<String, String> batchSaveCbo(boolean outSourcingPlanToUpdate, List<BatchComponentOrderBe> instances, IStandardLcp lcp, Map<String, ComponentOrderBe> levelCode2ComponentOrderId) {
        ArrayList<IChangeDetail> iChangeDetails = new ArrayList<>();
        Map<String, String> batchOrderId2DrawingMsg = new HashMap<>();
        for (BatchComponentOrderBe instance : instances) {
            String baseLevelCode = instance.getBaseLevelCode();
            ComponentOrderBe componentOrderBe = levelCode2ComponentOrderId.get(baseLevelCode);
            if (componentOrderBe == null) {
                throw new RuntimeException("零件订单为空!;level code:" + baseLevelCode);
            }
            String coId = componentOrderBe.getId();
            String baseLevelCodes = instance.getComponentOrderIds();
            String[] split = baseLevelCodes.split(",");
            String coIds = "";
            for (String s : split) {
                coIds += (levelCode2ComponentOrderId.get(s) == null ? "" : levelCode2ComponentOrderId.get(s).getId()) + ",";
            }
            instance.setComponentOrderIds(coIds.substring(0, coIds.length() - 1));
            instance.setComponentOrderId(coId);
            String id = lcp.retrieveDefault().getID();
            instance.setId(id);
            ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(id);
            HashMap<String, Object> propertyChanges = iChangeDetail.getPropertyChanges();
            LcpEntityDataUtils.generateByBe(propertyChanges, instance);
            propertyChanges.remove("id");
            iChangeDetails.add(iChangeDetail);

            if (outSourcingPlanToUpdate) {
                batchOrderId2DrawingMsg.put(componentOrderBe.getJobNumber()
                        + "@" + componentOrderBe.getPartsDrawingNumber()
                        + "@" + componentOrderBe.getComponentDrawingNumber()
                        + "@" + componentOrderBe.getComponentDrawingName()
                        + "@" + componentOrderBe.getSumWeight(), id);
            }
        }
        lcp.modify(iChangeDetails);
        lcp.save();
        return batchOrderId2DrawingMsg;
    }

    /**
     * 派工单下发
     *
     * @param dispatchOrderBesFromDb 派工单
     */
    public void saveDispatchOrderBe(List<DispatchOrderBe> dispatchOrderBesFromDb) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> partOrderPlanIds = validNecessaryDispatch(dispatchOrderBesFromDb);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IStandardLcp dispatchOrderbelcp = LcpFactoryManagerUtils.createLcp(dispatchOrderConfigId);
            Map<String, List<DispatchOrderBe>> batchOrder2List = dispatchOrderBesFromDb.stream().collect(Collectors.groupingBy(dispatchOrderBe -> dispatchOrderBe.getBatchComponentOrderId()));
            for (String key : batchOrder2List.keySet()) {
                List<DispatchOrderBe> dispatchOrderBes = batchOrder2List.get(key);
                //更新 零件订单  零件分批订单
                handelComponentBatchOrder(dispatchOrderBes);
                ArrayList<IChangeDetail> iChangeDetails = new ArrayList<>();
                for (DispatchOrderBe dispatchOrderBe : dispatchOrderBes) {
                    if (StringUtils.isNotEmpty(dispatchOrderBe.getCraftFileNumbers()) && StringUtils.isNotEmpty(dispatchOrderBe.getRoutingDetailId())) {
                        String id = dispatchOrderbelcp.retrieveDefault().getID();
                        ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(id);
                        LcpEntityDataUtils.generateByBe(iChangeDetail.getPropertyChanges(), dispatchOrderBe);
                        iChangeDetails.add(iChangeDetail);
                    }
                }
                dispatchOrderbelcp.modify(iChangeDetails);
                dispatchOrderbelcp.save();
            }
            change2DispatchIssuedStatus(partOrderPlanIds);
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    public void change2DispatchIssuedStatus(List<String> partOrderPlanIds) {
        IStandardLcp partOrderPlanbelcp = LcpFactoryManagerUtils.createLcp(partOrderPlanConfigId);
        for (int i = 0; i < partOrderPlanIds.size(); i++) {
            String popId = partOrderPlanIds.get(i);
            RespectiveRetrieveResult retrieve = partOrderPlanbelcp.retrieve(popId);
            IEntityData data = retrieve.getData();
            data.setValue("momOrderStatus", "3");
            data.setValue("dispatchDate", new Date());
            partOrderPlanbelcp.save();
        }
    }

    public void checkOrderStatus(List<String> partOrderPlanIds, List<String> subOrderIds) {
        IStandardLcp partOrderPlanbelcp = LcpFactoryManagerUtils.createLcp(partOrderPlanConfigId);
        for (int i = 0; i < partOrderPlanIds.size(); i++) {
            String popId = partOrderPlanIds.get(i);
            RespectiveRetrieveResult retrieve = partOrderPlanbelcp.retrieve(popId);
            IEntityData data = retrieve.getData();
            String os = (String) data.getValue("momOrderStatus");

            String MomWorkshopId = (String) data.getValue("MomWorkshopld");
            String factoryShortName = getFactoryShortName(MomWorkshopId);
            if (subOrderIds != null && (F_104.equals(factoryShortName) || F_106.equals(factoryShortName)|| F_201.equals(factoryShortName))) {
                List<IEntityData> subOrdersEd = getManyByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("parentOrderId", "momOrderStatus", "hasDeleted"), Arrays.asList(popId, "2", "0")));
                if (!CollectionUtils.isEmpty(subOrdersEd)) {
                    for (IEntityData entityData : subOrdersEd) {
                        subOrderIds.add(entityData.getID());
                    }
                }
            }

            if (StringUtils.isEmpty(os) || !"SCDDXF".equals(os)) {
                throw new BefException("10022", "当前数据状态不是[生产订单下发]!", new Exception("所选数据已完成派工单下发或数据状态异常!"), ExceptionLevel.Error);
            }
        }
    }


    public void checkOrderWorkshopStatus(List<String> partOrderPlanIds) {
        IStandardLcp partOrderPlanbelcp = LcpFactoryManagerUtils.createLcp(partOrderPlanConfigId);
        for (int i = 0; i < partOrderPlanIds.size(); i++) {
            String popId = partOrderPlanIds.get(i);
            RespectiveRetrieveResult retrieve = partOrderPlanbelcp.retrieve(popId);
            IEntityData data = retrieve.getData();
            String workshopSection = (String) data.getValue("workshopSection");
            String momOrderStatus = (String) data.getValue("momOrderStatus");
            String momJobNumber = (String) data.getValue("momJobNumber");
            String momPartsDrawingNumber = (String) data.getValue("momPartsDrawingNumber");
            /*if (StringUtils.isNotEmpty(workshopSection) && "1".equals(workshopSection)) {
                throw new RuntimeException("工号: " + momJobNumber + ", 部件图号: " + momPartsDrawingNumber + "; 已做工段计划!");
            }*/
            if (StringUtils.isEmpty(momOrderStatus) || "WXF".equals(momOrderStatus)) {
                throw new RuntimeException("工号: " + momJobNumber + ", 部件图号: " + momPartsDrawingNumber + "; 请先进行部件下发!");
            }
        }
    }

    public String getFactoryShortName(String momWorkshopId) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL");
        RespectiveRetrieveResult retrieve = lcp.retrieve(momWorkshopId);
        IEntityData data = retrieve.getData();
        String factoryShortName = (String) data.getValue("MomFactoryShortName");
        return factoryShortName;
    }

    /**
     * 下发撤回
     *
     * @param id 部件订单ID
     */
    public void revocation(String id) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String[] ids = id.split(",");
            List<String> subOrderIds = new ArrayList<>();
            for (String idR : ids) {
                if (StringUtils.isNotEmpty(idR)) {
                    doRevocation(subOrderIds, idR);
                }
            }
            for (String subOrderId : subOrderIds) {
                doRevocation(null, subOrderId);
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        }finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    public void doRevocation(List<String> subOrderIds, String idR) {
        IStandardLcp partOrderPlanbelcp = LcpFactoryManagerUtils.createLcp(partOrderPlanConfigId);
        RespectiveRetrieveResult retrieve = partOrderPlanbelcp.retrieve(idR);
        IEntityData data = retrieve.getData();
        String orderStatus = (String) data.getValue("momOrderStatus");
        String MomWorkshopId = (String) data.getValue("MomWorkshopld");
        String factoryShortName = getFactoryShortName(MomWorkshopId);
        if (Objects.nonNull(subOrderIds) && (F_104.equals(factoryShortName) || F_106.equals(factoryShortName))) {
            List<IEntityData> subOrdersEd = getManyByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilterWithCompare(Arrays.asList("parentOrderId", "momOrderStatus", "hasDeleted"), Arrays.asList(idR, "1", "0"), Arrays.asList(ExpressCompareType.Equal, ExpressCompareType.NotEqual, ExpressCompareType.Equal)));
            if (!CollectionUtils.isEmpty(subOrdersEd)) {
                for (IEntityData entityData : subOrdersEd) {
                    subOrderIds.add(entityData.getID());
                }
            }
        }

        String momBy1 = (String) data.getValue("MomBy1");//1
        if (StringUtils.isNotBlank(momBy1) && !"WKG".equals(momBy1)) {
            throw new BefException("10024", "撤回失败!", new Exception("该部件已开工!"), ExceptionLevel.Error);
        }
        //派工单下发
        int count = queryDispatchOrderReportedCount(idR);
        if (count > 0) {
            throw new BefException("10024", "撤回失败!", new Exception("该部件下派工单已报工!"), ExceptionLevel.Error);
        }
        if ("SCDDXF".equals(orderStatus) || "PGDXF".equals(orderStatus)) {
            //生产订单下发
            deleteComponentOrderData(idR);
            deleteBatchDispatchOrderByDispatchOrderIds(idR);
            deleteDispatchOrderByPartPlanOrderId(idR);

        } else {
            throw new BefException("10025", "撤回失败!", new Exception("数据下发状态异常,请刷新页面操作!"), ExceptionLevel.Error);
        }
        //工段计划
        deleteWorkshopSection(idR);
        //撤回落料单生成订单状态
        updateLldGenerateStatus(idR);
        updateComponentBatchOrderWorkshopSection(idR);
        data.setValue("momOrderStatus", "1");
        data.setValue("workshopSection", "");
        data.setValue("hasCreateBlanking", "0");
        sqlExecute(String.format(updateZxbljhb, idR));
        partOrderPlanbelcp.save();
    }

    public List<String> getSubOrderIds(String parentOrderId, String orderStatus) {
        List<String> subOrderIds = new ArrayList<>();
        List<IEntityData> subOrdersEd = getManyByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("parentOrderId", "hasDeleted", "momOrderStatus"), Arrays.asList(parentOrderId, "0", orderStatus)));
        if (!CollectionUtils.isEmpty(subOrdersEd)) {
            for (IEntityData entityData : subOrdersEd) {
                subOrderIds.add(entityData.getID());
            }
        }
        return subOrderIds;
    }

    public void updateLldGenerateStatus(String idR) {
        getBqlExecuter().executeBqlStatement(updateLldGenerateStatus, Arrays.asList("797fe1e0-1500-4ae5-8b3e-a1ec70177f52"), bqlExecuter.makeInParam("partOrderPlanId", idR));
    }

    public void updateComponentBatchOrderWorkshopSection(String idR) {
        getBqlExecuter().executeBqlStatement(updateComponentBatchOrderWorkshopSectionBql, cboEntityIds, bqlExecuter.makeInParam("partOrderPlanId", idR));
    }

    public void deleteWorkshopSection(String idR) {
        getBqlExecuter().executeBqlStatement(deleteWorkshopSectionBql, workshopSectionMetaId, bqlExecuter.makeInParam("partOrderPlanId", idR));
    }

    public void deleteComponentOrderData(String id) {
        //生产订单下发
        deleteComponentOrderByPartPlanOrderId(id);
        deleteBatchComponentOrderByPartPlanOrderId(id);
    }

    public void deleteComponentOrderByPartPlanOrderId(String partOrderPlanId) {
        getBqlExecuter().executeBqlStatement(deleteComponentOrderBql, Arrays.asList("92a86773-bfc3-403b-91c3-e15b83cb448f"), new IDbParameter[]{bqlExecuter.makeInParam("partOrderPlanId", partOrderPlanId)});
    }

    public void deleteDispatchOrderByPartPlanOrderId(String partOrderPlanId) {
        getBqlExecuter().executeBqlStatement(deleteDispatchOrderBql, Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83"), new IDbParameter[]{bqlExecuter.makeInParam("partOrderPlanId", partOrderPlanId)});
    }

    public void deleteBatchDispatchOrderByDispatchOrderIds(String partsPlanOrderId) {
        String deleteDispatchOrderDetailBql = "delete from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID in (select id from DGMOMPTDISPATCHORDER where PARTORDERPLANID = '" + partsPlanOrderId + "' and HASDELETED = 0)";
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        int i = getBqlExecuter().executeBqlStatement(deleteDispatchOrderDetailBql);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
    }

    public int queryDispatchOrderReportedCount(String partOrderPlanId) {
        Object count = getBqlExecuter().executeScalar(queryDispatchOrderReportedCount, Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "018220d8-3684-4e02-bc85-8b0043938394"), new IDbParameter[]{bqlExecuter.makeInParam("partOrderPlanId", partOrderPlanId)});
        if (count != null) {
            return Integer.parseInt(String.valueOf(count));
        }
        return 0;
    }

    public List<String> queryDispatchOrderIdsByPartPlanOrderId(String partOrderPlanId) {
        List<String> ids = new ArrayList<>();
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryDispatchOrderIdsByPartPlanOrderId, Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83"), new IDbParameter[]{bqlExecuter.makeInParam("partOrderPlanId", partOrderPlanId)});
        if (!resultRows.isEmpty()) {
            for (DynamicResultRow resultRow : resultRows) {
                String id = (String) resultRow.get("id");
                ids.add(id);
            }
        }
        return ids;
    }

    public void deleteBatchComponentOrderByPartPlanOrderId(String partOrderPlanId) {
        getBqlExecuter().executeBqlStatement(deleteBatchComponentOrderBql, Arrays.asList("e8fc0ae7-8956-48ef-9266-6d180350cdd5"), new IDbParameter[]{bqlExecuter.makeInParam("partOrderPlanId", partOrderPlanId)});
    }

    public List<ProcessTemplate> queryProcessTemplateStandardProcessIds(String partsTypeId, String workShopId) {
        List<ProcessTemplate> resultRows = getBqlExecuter().executeSelectStatement(processTemplateStandardBql, processTemplateStandardMetaId
                , new BaseConvertToList<ProcessTemplate>() {
                }, new IDbParameter[]{
                        getBqlExecuter().makeInParam("partTypeId", partsTypeId),
                        getBqlExecuter().makeInParam("workShopId", workShopId)
                });
        return resultRows;
    }

    public Process getProcess(String processId) {
        IStandardLcp lcp = getLcp(dgYjyStandardProcessNameSpace);
        RespectiveRetrieveResult retrieve = lcp.retrieve(processId);
        if (retrieve == null || retrieve.getData() == null) {
            throw new RuntimeException("通过标准工序模板查询出的工序ID[" + processId + "],查询不到标准工序基础数据.");
        }
        IEntityData data = retrieve.getData();
        BaseConverter<Process> processBaseConverter = new BaseConverter<Process>() {
        };
        Process process = processBaseConverter.convert(data);
        return process;
    }

    public List<String> validNecessaryDispatch(List<DispatchOrderBe> dispatchOrderBes) {
        List<String> changeOrderStatusIds = new ArrayList<>();
        Map<String, List<DispatchOrderBe>> partOrderPlanId2DispatchOrderBes = dispatchOrderBes.stream().collect(Collectors.groupingBy(DispatchOrderBe::getPartOrderPlanId));
        for (String s : partOrderPlanId2DispatchOrderBes.keySet()) {
            List<DispatchOrderBe> dobs = partOrderPlanId2DispatchOrderBes.get(s);
            List<PartsDrawingNumber> partsDrawingNumbers = sqlQuery(String.format(parentPartOrderPlan, s), new BaseConvertToList<PartsDrawingNumber>() {
            });
            if (!partsDrawingNumbers.isEmpty()) {
                PartsDrawingNumber partsDrawingNumber = partsDrawingNumbers.get(0);
                dobs.stream().forEach(x -> {
                    x.setParentPlanOrderId(partsDrawingNumber.getId());
                    x.setParentDrawing(partsDrawingNumber.getPartsDn());
                });
            }
            long ndc = dobs.stream().filter(dispatchOrderBe -> StringUtils.isNotEmpty(dispatchOrderBe.getCraftFileNumbers()) && StringUtils.isNotEmpty(dispatchOrderBe.getRoutingDetailId())).count();
            if (ndc > 0) {
                changeOrderStatusIds.add(s);
            }
        }
        if (changeOrderStatusIds.size() < 1) {
            throw new BefException("10020", "工艺数据未同步!", new Exception("所有部件的工艺数据还未同步!"), ExceptionLevel.Error);
        }

        Set<String> seen = new HashSet<>();
        for (DispatchOrderBe item : dispatchOrderBes) {
            if (StringUtils.isBlank(item.getProcessNo()) || StringUtils.isBlank(item.getProcessSerialNumber())) {
                continue;
            }
            String key = item.getComponentGid() + "_" + item.getProcessNo() + "_" + item.getProcessSerialNumber() + "_" + item.getBatchComponentOrderId() + "_" + (StringUtils.isNotBlank(item.getCraftFileNumbers()) ? item.getCraftFileNumbers() : "") ;
            if (!seen.add(key)) {
                throw new RuntimeException("零件清单id[" + item.getComponentGid() + "]与工序编码[" + item.getProcessNo() + "],工序序号[" + item.getProcessSerialNumber() + "]有重复,请检查.");
            }
        }

        String workShopId = getMomWorkshopIdByName("101");
        String workShopId102 = getMomWorkshopIdByName("102");
        String workShopId104 = getMomWorkshopIdByName("104");
        String workShopId106 = getMomWorkshopIdByName("106");
        String workShopId201 = getMomWorkshopIdByName("201");
        // 101 零件名称：集箱 筒身 减温器 减温器筒身 管件  零件类型：管子  ； 装配件
        for (String s : partOrderPlanId2DispatchOrderBes.keySet()) {
            List<DispatchOrderBe> dobs = partOrderPlanId2DispatchOrderBes.get(s);
            String momWorkshopld = dobs.get(0).getMomWorkshopld();
            if (momWorkshopld.equals(workShopId)) {
                List<String> cdn = new ArrayList<>();
                List<String> cdnm = new ArrayList<>();
                for (DispatchOrderBe x : dobs) {
                    String routeLine = StringUtils.isBlank(x.getRouteLine()) ? "" : x.getRouteLine();
                    if (routeLine.contains("101") && x.getComponentDrawingNumber().endsWith("-0") && (x.getComponentDrawingName().contains("集箱")
                            || x.getComponentDrawingName().contains("筒身")
                            || x.getComponentDrawingName().contains("减温器")
                            || x.getComponentDrawingName().contains("减温器筒身")
                            || x.getComponentDrawingName().contains("管件")
                            || "管子".equals(x.getLjlb())
                            || "筒身主体".equals(x.getLjlb())
                            || "装配件".equals(x.getMomBy3()))
                            && (StringUtils.isBlank(x.getCraftFileNumbers())
                            || StringUtils.isBlank(x.getRoutingDetailId()))
                            && !"1".equals(x.getLevelCode())) {
                        cdn.add(x.getComponentDrawingNumber());
                        cdnm.add(x.getComponentDrawingName());
                    } else if (x.getComponentDrawingNumber().endsWith("MX")
                            && !"工时已处理".equals(x.getUda3n())
                    ) {
                        throw new BefException("10021", "工艺数据工时未处理!", new Exception("零件图号: [" + x.getComponentDrawingNumber() + " ]的工艺数据工时还未处理!"), ExceptionLevel.Error);
                    }

                    String qcPointType = x.getQcPointType();
                    if ("9".equals(qcPointType) && StringUtils.isNotBlank(x.getProcessNo())) {
                        List<IEntityData> standardProcessList = getManyByEntityFilter(NameSpaceEnum.DgYjyStandardProcess, getEntityFilter(Arrays.asList("momProcessCode", "momAffiliatedFactory", "momDataState"), Arrays.asList(x.getProcessNo(), workShopId, "0")));
                        if (!CollectionUtils.isEmpty(standardProcessList)) {
                            String qcPointTypeFromStandardProcess = standardProcessList.stream().filter(xx -> Objects.nonNull(xx.getValue("MomControlPoint"))).findFirst().map(y -> (String) y.getValue("MomControlPoint")).orElse("");
                            x.setQcPointType(qcPointTypeFromStandardProcess.equals("0") ? "H" : qcPointTypeFromStandardProcess.equals("1") ? "W" : "");
                        }
                    }
                }
                if (!cdn.isEmpty()) {
                    throw new BefException("10021", "工艺数据未同步!", new Exception("零件图号: [" + cdn.stream().collect(Collectors.joining(",")) + " ]的工艺数据还未同步!"), ExceptionLevel.Error);
                }
            }

            if (momWorkshopld.equals(workShopId102)) {
                List<String> cdn = new ArrayList<>();
                List<String> cdnm = new ArrayList<>();
                for (DispatchOrderBe x : dobs) {
                    if (("管屏".equals(x.getLjlb())
                            || ("管件".equals(x.getLjlb()) && x.getComponentDrawingNumber().endsWith("-0")))
                            && (StringUtils.isBlank(x.getCraftFileNumbers())
                            || StringUtils.isBlank(x.getRoutingDetailId()))
                    ) {
                        cdn.add(x.getComponentDrawingNumber());
                        cdnm.add(x.getComponentDrawingName());
                    }
                }
                if (!cdn.isEmpty()) {
                    throw new BefException("10021", "工艺数据未同步!", new Exception("零件图号: [" + cdn.stream().collect(Collectors.joining(",")) + " ]的工艺数据还未同步!"), ExceptionLevel.Error);
                }
            }

            if (momWorkshopld.equals(workShopId104) || momWorkshopld.equals(workShopId201) || momWorkshopld.equals(workShopId106)) {
                dobs.forEach(x -> x.setBalanceStatus("2"));
            }

        }

        DispatchOrderBe dispatchOrderBe = dispatchOrderBes.get(0);
        String oneMomWorkshopld = dispatchOrderBe.getMomWorkshopld();
        List<DispatchOrderBe> newDispatchOrderbes = new ArrayList<>();
        if (oneMomWorkshopld.equals(workShopId106)) {
            List<DispatchOrderBe> noneRoutingBatchOrders = dispatchOrderBes.stream().filter(x -> StringUtils.isAllBlank(x.getRoutingDetailId(), x.getCraftFileNumbers())).collect(Collectors.toList());
            if (!noneRoutingBatchOrders.isEmpty()) {
                OptionType optionType = getBqlExecuter().getOptions().getOptionType();
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(String.format(getPartTypeIdBql2, dispatchOrderBe.getPartsDrawingName(), "质量", oneMomWorkshopld));
                getBqlExecuter().getOptions().setOptionType(optionType);
                if (!CollectionUtils.isEmpty(resultRows)) {
                    DynamicResultRow resultRow = resultRows.get(0);
                    String partTypeId = (String) resultRow.get("partTypeId");
                    List<ProcessTemplate> processTemplates = queryProcessTemplateStandardProcessIds(partTypeId, oneMomWorkshopld);
                    if (!processTemplates.isEmpty()) {
                        Map<String, List<ProcessTemplate>> processTemplateLjlb2Group = processTemplates.stream().collect(Collectors.groupingBy(ProcessTemplate::getComponentTypeName));
                        Map<String, List<DispatchOrderBe>> dispatchLjlb2Group = noneRoutingBatchOrders.stream().filter(x -> StringUtils.isNotBlank(x.getLjlb())).collect(Collectors.groupingBy(DispatchOrderBe::getLjlb));

                        for (String ljlb : dispatchLjlb2Group.keySet()) {
                            List<ProcessTemplate> processTemplateList = processTemplateLjlb2Group.get(ljlb);
                            if (!CollectionUtils.isEmpty(processTemplateList)) {
                                List<DispatchOrderBe> ptDispatchOrders = new ArrayList<>();
                                for (ProcessTemplate processTemplate : processTemplateList) {
                                    String processId = processTemplate.getProcessId();
                                    String serialNumber = processTemplate.getSerialNumber();
                                    String xfjk = processTemplate.getXfjk();
                                    Process process = getProcess(processId);
                                    if (process == null) {
                                        throw new RuntimeException("通过工序ID[" + processId + "],查询不到标准工序数据,请检查工序模板明细绑定的工序是否存在.");
                                    }

                                    DispatchOrderBe newDispatchOrderBe = new DispatchOrderBe();
                                    newDispatchOrderBe.setCraftFileNumbers("106非工艺");
                                    newDispatchOrderBe.setRoutingDetailId("106非工艺");
                                    newDispatchOrderBe.setXfjk(xfjk);
                                    newDispatchOrderBe.setProcessName(process.getMomProcessName());
                                    newDispatchOrderBe.setProcessNo(process.getMomProcessCode());
                                    newDispatchOrderBe.setProcessContent(process.getMomProcessContent());
                                    newDispatchOrderBe.setQcPointType(org.springframework.util.StringUtils.isEmpty(process.getMomControlPoint()) ? "9" : process.getMomControlPoint());
                                    newDispatchOrderBe.setProcessSerialNumber(serialNumber);
                                    ptDispatchOrders.add(newDispatchOrderBe);
                                }
                                List<DispatchOrderBe> dispatchOrderBesToGenerate = dispatchLjlb2Group.get(ljlb);
                                for (DispatchOrderBe orderBe : dispatchOrderBesToGenerate) {
                                    for (DispatchOrderBe ptDispatchOrder : ptDispatchOrders) {
                                        DispatchOrderBe newDispatchOrderBe = new DispatchOrderBe();
                                        BeanUtils.copyProperties(ptDispatchOrder, newDispatchOrderBe);
                                        newDispatchOrderBe.setPartsDrawingNumber(orderBe.getPartsDrawingNumber());
                                        newDispatchOrderBe.setJobNumber(orderBe.getJobNumber());
                                        newDispatchOrderBe.setPartsDrawingName(orderBe.getPartsDrawingName());
                                        newDispatchOrderBe.setProjectName(orderBe.getProjectName());
                                        newDispatchOrderBe.setComponentDrawingNumber(orderBe.getComponentDrawingNumber());
                                        newDispatchOrderBe.setComponentDrawingName(orderBe.getComponentDrawingName());
                                        newDispatchOrderBe.setPartOrderPlanId(orderBe.getPartOrderPlanId());
                                        newDispatchOrderBe.setMomWorkshopld(orderBe.getMomWorkshopld());
                                        newDispatchOrderBe.setQty(orderBe.getQty());
                                        newDispatchOrderBe.setBatchComponentOrderId(orderBe.getBatchComponentOrderId());
                                        newDispatchOrderbes.add(newDispatchOrderBe);
                                    }
                                }
                            }
                        }
                    } else {
                        logger.error("通过部件质量类型ID:{},工厂车间ID{},查询工序模板和工序为空!", partTypeId, oneMomWorkshopld);
                    }
                }
            }
        }
        if (!newDispatchOrderbes.isEmpty()) {
            dispatchOrderBes.addAll(newDispatchOrderbes);
        }
        return changeOrderStatusIds;
    }

    public void handelComponentBatchOrder(List<DispatchOrderBe> dispatchOrderBes) {
        DispatchOrderBe dispatchOrderBe = dispatchOrderBes.get(0);
        String craftFileNumbers = dispatchOrderBe.getCraftFileNumbers();
        boolean craftFileNumbersEmpty = StringUtils.isEmpty(craftFileNumbers);
        boolean routingDetailIdEmpty = StringUtils.isEmpty(dispatchOrderBe.getRoutingDetailId());
        if (!craftFileNumbersEmpty) {
            IStandardLcp componentOrderbelcp = LcpFactoryManagerUtils.createLcp(componentOrderConfigId);
            RespectiveRetrieveResult componentOrderRetrieve = componentOrderbelcp.retrieve(dispatchOrderBe.getComponentOrderId());
            IEntityData componentOrderData = componentOrderRetrieve.getData();
            String craftFileNumberStr = dispatchOrderBes.stream().map(DispatchOrderBe::getCraftFileNumbers).distinct().collect(Collectors.joining(","));
            if (StringUtils.isNotBlank(craftFileNumberStr)) {
                componentOrderData.setValue("craftFileNumber", craftFileNumberStr.substring(0, craftFileNumberStr.length() > 500 ? 500 : craftFileNumberStr.length()));
            }
            componentOrderData.setValue("parentPlanOrderId", dispatchOrderBe.getParentPlanOrderId());
            componentOrderData.setValue("parentDrawing", dispatchOrderBe.getParentDrawing());
            componentOrderbelcp.save();
        }
        IStandardLcp batchComponentOrderbelcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderConfigId);
        ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(dispatchOrderBe.getBatchComponentOrderId());
        modifyChangeDetail.setItem("hasSynchronized", (!craftFileNumbersEmpty && !routingDetailIdEmpty) ? "1" : "0");
        modifyChangeDetail.setItem("noneSyncReason", craftFileNumbersEmpty ? "工艺文件号未同步" : routingDetailIdEmpty ? "工艺流转卡未同步" : "");
        modifyChangeDetail.setItem("hasIssued", routingDetailIdEmpty ? "0" : "1");
        batchComponentOrderbelcp.modify(modifyChangeDetail);
        batchComponentOrderbelcp.save();
    }

    /**
     * 103计划编制
     */
    public void workshopSection(String id, String ssbjguid, String MomWorkshopld) {
        List<WorkshopSectionBe> workshopSectionBes = getBqlExecuter().executeSelectStatement(workshopSectionForMrlAndSpec, bomAndComponentEntityIds, new BaseConvertToList<WorkshopSectionBe>() {
        }, getBqlExecuter().makeInParam("ssbjguid", ssbjguid));

        List<WorkshopSectionBe> workshopSectionBesToDb = workshopSectionBes.stream().filter(workshopSectionBe -> StringUtils.isNotEmpty(workshopSectionBe.getSpec()) && StringUtils.isNotEmpty(workshopSectionBe.getMrl())).collect(Collectors.toList());
        if (workshopSectionBesToDb.isEmpty()) {
            logger.error("通过ssbjguid：" + ssbjguid + "; 查询数据出错!");
            return;
        }
        List<WorkshopSectionBe> newWorkshopSectionbes = buildNewWorkshopSectionBes(MomWorkshopld, workshopSectionBesToDb);
        newWorkshopSectionbes.forEach(w -> w.setPartOrderPlanId(id));
        workshopSectionBesToDb(newWorkshopSectionbes);
    }

    /**
     * 待删除
     */
    @Deprecated
    public void workshopSectionBak(List<String> partOrderIds) {
        IStandardLcp partOrderPlanLcp = LcpFactoryManagerUtils.createLcp(partOrderPlanConfigId);
        RetrieveResult retrieve = partOrderPlanLcp.retrieve(partOrderIds);
        HashMap<String, IEntityData> datas = retrieve.getDatas();
        if (CollectionUtils.isEmpty(datas) || datas.size() != partOrderIds.size()) {
            throw new RuntimeException("通过部件订单ID集：" + String.join(",", partOrderIds) + "; 查询数据出错!");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);

            for (String partOrderId : datas.keySet()) {
                IEntityData iEntityData = datas.get(partOrderId);
                String workshopSection = (String) iEntityData.getValue("workshopSection");
                if (StringUtils.isNotEmpty(workshopSection) && "1".equals(workshopSection)) {
                    continue;
                }

                String momPartsDrawingNumber = (String) iEntityData.getValue("momPartsDrawingNumber");
                String MomWorkshopld = (String) iEntityData.getValue("MomWorkshopld");
                String ssbjguid = querySsbjguidByPartDrawingNumber(momPartsDrawingNumber);
                List<WorkshopSectionBe> workshopSectionBes = getBqlExecuter().executeSelectStatement(workshopSectionForMrlAndSpec, bomAndComponentEntityIds, new BaseConvertToList<WorkshopSectionBe>() {
                }, getBqlExecuter().makeInParam("ssbjguid", ssbjguid));

                List<WorkshopSectionBe> workshopSectionBesToDb = workshopSectionBes.stream().filter(workshopSectionBe -> StringUtils.isNotEmpty(workshopSectionBe.getSpec()) && StringUtils.isNotEmpty(workshopSectionBe.getMrl())).collect(Collectors.toList());
                if (workshopSectionBesToDb.isEmpty()) {
                    throw new RuntimeException("通过ssbjguid：" + ssbjguid + "; 查询数据出错!");
                }
                List<WorkshopSectionBe> newWorkshopSectionbes = buildNewWorkshopSectionBes(MomWorkshopld, workshopSectionBesToDb);
                newWorkshopSectionbes.forEach(w -> w.setPartOrderPlanId(partOrderId));
                workshopSectionBesToDb(newWorkshopSectionbes);
                //部件訂單已計劃
                iEntityData.setValue("workshopSection", "1");
            }
            partOrderPlanLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @NotNull
    private List<WorkshopSectionBe> buildNewWorkshopSectionBes(String MomWorkshopld, List<WorkshopSectionBe> workshopSectionBesToDb) {
        List<WorkshopSectionBe> newWorkshopSectionbes = new ArrayList<>();
        WorkshopSectionBe workshopSectionBe = new WorkshopSectionBe();
        workshopSectionBe.setMomWorkshopId(MomWorkshopld);
        workshopSectionBe.setMrl(workshopSectionBesToDb.stream().map(WorkshopSectionBe::getMrl).collect(Collectors.joining(",")));
        workshopSectionBe.setSpec(workshopSectionBesToDb.stream().map(s -> s.getSpec().contains(";") ? s.getSpec().split(";")[0] : s.getSpec()).map(s -> {
            if (s.contains("(")) {
                return s.substring(0, s.indexOf("("));
            }
            if (s.contains("（")) {
                return s.substring(0, s.indexOf("（"));
            }
            return s;
        }).collect(Collectors.joining(",")));
        newWorkshopSectionbes.add(workshopSectionBe);
        return newWorkshopSectionbes;
    }

    public void workshopSectionBesToDb(List<WorkshopSectionBe> workshopSectionBesToDb) {
        IStandardLcp partOrderPlanLcp = LcpFactoryManagerUtils.createLcp(workshopSectionConfigId);
        for (WorkshopSectionBe workshopSectionBe : workshopSectionBesToDb) {
            IEntityData iEntityData = partOrderPlanLcp.retrieveDefault();
            workshopSectionBe.setId(iEntityData.getID());
            int tubePanelTotalNum = updateComponentBatchOrderByPartOrderId(workshopSectionBe);
            if (tubePanelTotalNum > 0) {
                workshopSectionBe.setTubePanelTotalNum(tubePanelTotalNum);
                LcpEntityDataUtils.generateByBe(iEntityData, workshopSectionBe);
                partOrderPlanLcp.save();
            }
        }
    }

    public void updateCboWorkshopSectionStatus(String id, String status) {
        IStandardLcp partOrderPlanLcp = LcpFactoryManagerUtils.createLcp(workshopSectionConfigId);
        ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(id);
        modifyChangeDetail.setItem("issuedStatus", status);
        partOrderPlanLcp.modify(modifyChangeDetail);
        partOrderPlanLcp.save();
    }

    public int updateComponentBatchOrderByPartOrderId(WorkshopSectionBe workshopSectionBe) {
        String queryComponentBatchOrderIds = "select cbo.id id from componentBatchOrder.componentBatchOrder cbo,componentOrder.componentOrder co where cbo.COMPONENTORDERID = co.ID and LASTPART(co.COMPONENTDRAWINGNUMBER,'-') = '0' and (co.COMPONENTDRAWINGNAME like '%管屏%' or co.COMPONENTDRAWINGNAME like '%管组%' or co.COMPONENTDRAWINGNAME like '%管件%')  and cbo.PARTORDERPLANID = @partOrderPlanId order by co.COMPONENTDRAWINGNUMBER";
        String partOrderPlanId = workshopSectionBe.getPartOrderPlanId();
        List<String> cboIds = new ArrayList<>();
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryComponentBatchOrderIds, coAndCboAndComponentEntityIds, new IDbParameter[]{
                getBqlExecuter().makeInParam("partOrderPlanId", partOrderPlanId)
        });
        if (resultRows.isEmpty()) {
            logger.error("通过部件ID：" + workshopSectionBe.getPartOrderPlanId() + "; 查询不到零件分批订单信息!");
            return 0;
        }
        for (DynamicResultRow resultRow : resultRows) {
            cboIds.add((String) resultRow.get("id"));
        }

        BigDecimal total = new BigDecimal(cboIds.size());
        BigDecimal per = new BigDecimal("100");
        BigDecimal divide = per.divide(total, 2, BigDecimal.ROUND_DOWN).setScale(2, BigDecimal.ROUND_DOWN);
        BigDecimal remainder = per.subtract(divide.multiply(total)).setScale(2, BigDecimal.ROUND_DOWN);
        int y = getBqlExecuter().executeBqlStatement(updateCboWorkshopSectionId, cboEntityIds, new IDbParameter[]{getBqlExecuter().makeInParam("workShopSectionId", workshopSectionBe.getId()), getBqlExecuter().makeInParam("valueRatio", divide.toString()), getBqlExecuter().makeInParam("cboIds", cboIds)});
        if (remainder.compareTo(BigDecimal.ZERO) > 0) {
            getBqlExecuter().executeBqlStatement(updateCboWorkshopSectionId, cboEntityIds, new IDbParameter[]{getBqlExecuter().makeInParam("workShopSectionId", workshopSectionBe.getId()), getBqlExecuter().makeInParam("valueRatio", divide.add(remainder).toString()), getBqlExecuter().makeInParam("cboIds", Arrays.asList(cboIds.get(0)))});
        }
        return y;
    }

    public String querySsbjguidByPartDrawingNumber(String momPartsDrawingNumber) {
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getfgmComponentFilterConditions(momPartsDrawingNumber));
        filters.addSortConditions(getSortConditions());
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(fgmComponentConfigId);
        List<IEntityData> query = lcp.query(filters);
        if (query.isEmpty()) {
            throw new BefException("10001", "查询零件清单失败!", new Exception(String.format("通过部件图号[%s]、seqNo[%s]、jlxh[%s],查不到零件清单数据!", momPartsDrawingNumber, "0", "1")), ExceptionLevel.Error);
        }
        String ssbjguid = (String) query.get(0).getValue("SsbjGuid");
        if (!StringUtils.isNotEmpty(ssbjguid)) {
            throw new BefException("10001", "查询零件清单失败!", new Exception(String.format("通过部件图号[%s]、seqNo[%s]、jlxh[%s],查询出所属部件GUID为空!", momPartsDrawingNumber, "0", "1")), ExceptionLevel.Error);
        }
        return ssbjguid;
    }

    public IEntityData queryComponentDataByPartDrawingNumber(String momPartsDrawingNumber) {
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getfgmComponentFilterConditions(momPartsDrawingNumber));
        filters.addSortConditions(getSortConditions());
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(fgmComponentConfigId);
        List<IEntityData> query = lcp.query(filters);
        return CollectionUtils.isEmpty(query) ? null : query.get(0);
    }


    private ArrayList<SortCondition> getSortConditions() {
        ArrayList<SortCondition> newSortConditions = new ArrayList<>();
        SortCondition sc = new SortCondition();
        sc.setSortField(COMPONENT_SORT_FILED);
        sc.setSortType(SortType.Desc);
        newSortConditions.add(sc);
        return newSortConditions;
    }

    @NotNull
    private ArrayList<FilterCondition> getfgmComponentFilterConditions(String momPartsDrawingNumber) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition idFilterCondition = new FilterCondition(0, "DRAWING", ExpressCompareType.Equal, momPartsDrawingNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition seqNoFilterCondition = new FilterCondition(0, "SEQNO", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition deleteFilterCondition = new FilterCondition(0, "ISDELETE", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(idFilterCondition);
        list.add(seqNoFilterCondition);
        list.add(deleteFilterCondition);
        return list;
    }

    public void cboPartWorkshopSectionEdit(Object[] workshopSections) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            String updateCboPartWorkshopSectionEdit = "update componentBatchOrder.componentBatchOrder cbo set cbo.TUBEPANEL = @tubePanel ,cbo.SECTIONSTATUS = '1' ,cbo.PARTTYPEID = @partTypeId,cbo.TUBEPANELLV = @tubePanelLv,cbo.workGroupId = @workGroupId where cbo.WORKSHOPSECTIONID = @workshopSectionId and cbo.HASDELETED = 0";
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object workshopSection : workshopSections) {
                HashMap<String, Object> req = (HashMap<String, Object>) workshopSection;
                String workshopSectionId = (String) req.get("id");
                String partTypeId = (String) req.get("partTypeId");
                String tubePanel = (String) req.get("tubePanel");
                String workGroupId = (String) req.get("workGroupId");
                String tubePanelLv = (String) req.get("tubePanelLv");
                int i = getBqlExecuter().executeBqlStatement(updateCboPartWorkshopSectionEdit, cboEntityIds, new IDbParameter[]{
                        getBqlExecuter().makeInParam("workshopSectionId", workshopSectionId),
                        getBqlExecuter().makeInParam("tubePanel", StringUtils.isNotEmpty(tubePanel) ? tubePanel : ""),
                        getBqlExecuter().makeInParam("partTypeId", StringUtils.isNotEmpty(partTypeId) ? partTypeId : ""),
                        getBqlExecuter().makeInParam("workGroupId", workGroupId),
                        getBqlExecuter().makeInParam("tubePanelLv", StringUtils.isNotEmpty(tubePanelLv) ? tubePanelLv : ""),
                });
                updateCboWorkshopSectionStatus(workshopSectionId, "2");
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }


    protected IStandardLcp getLcp(String nameSpace) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
        return lcp;
    }

    public List<IEntityData> getManyByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = null;
        if (entityFilter != null) {
            entityDataList = lcp.query(entityFilter);
        } else {
            entityDataList = lcp.query();
        }
        return entityDataList;
    }

    public void cboTubePanelsSectionEdit(Object[] workshopSections) {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object workshopSection : workshopSections) {
                HashMap<String, Object> req = (HashMap<String, Object>) workshopSection;
                String cboId = (String) req.get("id");
                String workshopSectionId = (String) req.get("workshopSectionId");
                String partTypeId = (String) req.get("partTypeId");
                String tubePanel = (String) req.get("tubePanel");
                String workGroupId = (String) req.get("workGroupId");
                String tubePanelLv = (String) req.get("tubePanelLv");
                int i = getBqlExecuter().executeBqlStatement(updateTubePanelsSectionEdit, cboEntityIds, new IDbParameter[]{
                        getBqlExecuter().makeInParam("cboId", cboId),
                        getBqlExecuter().makeInParam("tubePanel", tubePanel),
                        getBqlExecuter().makeInParam("partTypeId", partTypeId),
                        getBqlExecuter().makeInParam("workGroupId", workGroupId),
                        getBqlExecuter().makeInParam("tubePanelLv", tubePanelLv),
                });

                Object obj = getBqlExecuter().executeScalar(querySectionStatusCount, cboEntityIds, getBqlExecuter().makeInParam("workshopSectionId", "workshopSectionId"));
                if (obj != null && Integer.parseInt(String.valueOf(obj)) > 0) {
                    updateCboWorkshopSectionStatus(workshopSectionId, "1");
                } else {
                    updateCboWorkshopSectionStatus(workshopSectionId, "2");
                }
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        }
    }

    public IEntityData getPartsOrderByDrawingNumber(String momJobNumber, String partsDrawingNumber, String workshop106) {
        List<IEntityData> manyByEntityFilter = getManyByEntityFilter(NameSpaceEnum.DGMOMGLCLFSCGL, getEntityFilter(Arrays.asList("momJobNumber", "momPartsDrawingNumber", "MomWorkshopld", "hasDeleted"), Arrays.asList(momJobNumber, partsDrawingNumber, workshop106, "0")));
        return !CollectionUtils.isEmpty(manyByEntityFilter) ? manyByEntityFilter.get(0) : null;
    }

    public String createNewPartsOrder(IStandardLcp lcp, String partsDn, String sourceId) {
        IEntityData entityData = lcp.retrieveDefault();
        String targetId = entityData.getID();
        IEntityData clone = lcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("momPartsDrawingNumber", partsDn);
        DynamicResultRow partsDrawingNameIfEmpty = getPartsDrawingNameIfEmpty(partsDn);
        String partsDrawingName = partsDrawingNameIfEmpty == null ? "" : (String) partsDrawingNameIfEmpty.get("partsDrawingName");
        clone.setValue("momPartsDrawingName", partsDrawingName);
        clone.setValue("parentOrderId", sourceId);
        lcp.save();
        return targetId;
    }


    protected int sqlExecute(String sql) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        int i = getBqlExecuter().executeBqlStatement(sql);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        return i;
    }

    public int getOutSourcingPlanCount(String outSourcingDrawingMsg) {
        String sql = "select count(*) from DGMOMPTOUTSOURCINGPLAN osp left join DGMOMPTOUTSOURCINGDATA osd on osp.id = osd.PARENTID where osp.DRAWINGMSG like '%" + outSourcingDrawingMsg + "%' and osd.BATCHORDERID is null";
        return sqlExecute(sql);
    }

}
