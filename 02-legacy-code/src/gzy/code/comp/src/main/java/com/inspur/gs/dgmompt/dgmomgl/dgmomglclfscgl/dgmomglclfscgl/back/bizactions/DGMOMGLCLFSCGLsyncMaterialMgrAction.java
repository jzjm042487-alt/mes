package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.fasterxml.jackson.core.type.TypeReference;
import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.caf.db.dbaccess.RevisedPageNumber;
import com.inspur.edp.caf.db.dbaccess.RowCount;
import com.inspur.edp.cef.entity.changeset.IChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.dependenceTemp.Pagination;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.esb.InterfaceConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.esb.OrderPlanEsb;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.entity.esb.QtData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.utils.WsBaseService;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.InvokeService;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.stream.Collectors;

public class DGMOMGLCLFSCGLsyncMaterialMgrAction extends AbstractManagerAction<VoidActionResult> {
    private String ids;

    public DGMOMGLCLFSCGLsyncMaterialMgrAction(IBEManagerContext managerContext, String ids) {
        super(managerContext);
        this.ids = ids;
    }

    @Override
    public void execute() {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (StringUtils.isNotEmpty(ids)) {
                String[] idsArr = ids.split(",");
                for (String id : idsArr) {
                    if (StringUtils.isNotEmpty(id)) {
                        OrderPlanEsb orderPlanEsb = getById(id, NameSpaceEnum.DGMOMGLCLFSCGL, new BaseConverter<OrderPlanEsb>() {
                        });
                        String partsDrawingNumber = orderPlanEsb.getMomPartsDrawingNumber();
                        if (partsDrawingNumber.contains("MX") || partsDrawingNumber.contains("mx")) {
                            partsDrawingNumber = partsDrawingNumber.substring(0, partsDrawingNumber.length() - 2);
                        }
                        String requestEsbXml = WsBaseService.requestEsb(WsBaseService.getRequestBody(partsDrawingNumber), "com.dec.basic.mis", getUrlByCode("com.dec.basic.mis.dao.momJszbBj"),"com.dec.basic.mis.dao.momJszbBj");
                        QtData esbResult = (QtData) WsBaseService.parseEsbXml(requestEsbXml, new TypeReference<QtData>() {
                        });
                        if (esbResult != null && "S".equalsIgnoreCase(esbResult.getType()) && StringUtils.isNotEmpty(esbResult.getMomInfoType())) {
                            String momInfoType = esbResult.getMomInfoType();
                            esbResult.setPartOrderPlanId(id);
                            QtData fromDb = getOneByEntityFilter(NameSpaceEnum.DGMOMGLCLFZLQT, getEntityFilter(Arrays.asList("momInfoType", "partOrderPlanId"), Arrays.asList(momInfoType, esbResult.getPartOrderPlanId())), new BaseConverter<QtData>() {
                            });
                            if (fromDb == null) {
                                save(esbResult, NameSpaceEnum.DGMOMGLCLFZLQT);
                            }
                            if (momInfoType.equals("资料归档")) {
                                orderPlanEsb.setMomMaterial("1");
                                save(orderPlanEsb, NameSpaceEnum.DGMOMGLCLFSCGL);
                            }
                        }
                    }
                }
            }
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }


    public String getUrlByCode(String urlCode) {
        String bql = "select a.id id, a.code code, a.host host, a.remark remark, a.uri uri from InterfaceConfig.InterfaceConfig a where a.CODE = @code";
        List<InterfaceConfig> resultList = getBqlExecuter().executeSelectStatement(bql, Arrays.asList("fbef3944-3047-42f3-83ae-f79e0f656ba6"), new BaseConvertToList<InterfaceConfig>() {
        }, new IDbParameter[]{getBqlExecuter().makeInParam("code", urlCode)});
        if (resultList.size() == 1) {
            InterfaceConfig interfaceConfig = resultList.get(0);
            return interfaceConfig.getHost() + interfaceConfig.getUri();
        } else {
            throw new RuntimeException("通过urlCode["+ urlCode +"],查询第三方接口配置出错!");
        }
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }

    private static final String ID = "id";
    private static final int BATCH_COUNT = 100000;
    private Logger logger = LoggerFactory.getLogger(BaseServiceImpl.class);
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    protected IStandardLcp getLcp(String nameSpace) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
        return lcp;
    }

    protected <T> List<T> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter, List<String> fields, List<?> values) {
        List<T> r = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter, getIDbParametersByFieldsAndValues(fields, values));
        return r;
    }

    protected String translateBql(String bql, List<NameSpaceEnum> nameSpaceEnums) {
        return getBqlExecuter().translateBql(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums));
    }

    protected <T> List<T> sqlQuery(String sql, BaseConvertToList<T> baseConverter) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<T> r = getBqlExecuter().executeSelectStatement(sql, baseConverter);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        return r;
    }

    protected List<DynamicResultRow> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return resultRows;
    }

    protected <T> List<T> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter) {
        List<T> r = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter);
        return r;
    }

    protected <T> List<T> bqlQueryByPagination(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter, Pagination pagination, RowCount rowCount, RevisedPageNumber revisedPageNumber) {
        List<T> r = getBqlExecuter().executeSelectStatementInPagination(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter, pagination, rowCount, revisedPageNumber);
        return r;
    }


    protected int bqlExecute(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        int i = getBqlExecuter().executeBqlStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return i;
    }

    protected int bqlExecuteScalar(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        Object o = getBqlExecuter().executeScalar(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return o == null ? 0 : Integer.parseInt(String.valueOf(o));
    }

    protected int sqlExecute(String sql) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        int i = getBqlExecuter().executeBqlStatement(sql);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        return i;
    }

    private List<String> getMetaIdsByNameSpaceEnum(List<NameSpaceEnum> nameSpaceEnums) {
        return new ArrayList<>(nameSpaceEnums.stream().map(NameSpaceEnum::getMetaId).collect(Collectors.toSet()));
    }

    private IDbParameter[] getIDbParametersByFieldsAndValues(List<String> fields, List<?> values) {
        IDbParameter[] iDbParameters = new IDbParameter[fields.size()];
        for (int i = 0; i < fields.size(); i++) {
            iDbParameters[i] = getBqlExecuter().makeInParam(fields.get(i), values.get(i));
        }
        return iDbParameters;
    }

    protected <T> T getById(String id, NameSpaceEnum nameSpaceEnum, BaseConverter<T> baseConverter) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }

        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        IEntityData entityData = lcp.retrieve(id).getData();
        if (entityData == null) {
            return null;
        }
        T data = baseConverter.convert(entityData);
        return data;
    }

    protected <T> List<T> getByIds(List<String> ids, NameSpaceEnum nameSpaceEnum, BaseConverter<T> baseConverter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        RetrieveResult retrieve = lcp.retrieve(ids);
        HashMap<String, IEntityData> entityDataHashMap = null;
        if (retrieve == null) {
            entityDataHashMap = retrieve.getDatas();
            if (entityDataHashMap == null || entityDataHashMap.isEmpty()) {
                return null;
            }
        }
        List<T> datas = baseConverter.convertList(new ArrayList<>(entityDataHashMap.values()));
        return datas;
    }

    protected <T> List<T> getManyByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter, BaseConverter<T> baseConverter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        List<T> datas = baseConverter.convertList(entityDataList);
        return datas;
    }

    protected <T> T getOneByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter, BaseConverter<T> baseConverter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        if (entityDataList == null || entityDataList.isEmpty()) {
            return null;
        }
        T data = baseConverter.convert(entityDataList.get(0));
        return data;
    }

    protected EntityFilter getEntityFilter(List<String> fields, List<String> values, List<ExpressCompareType> expressCompareTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(0, field, expressCompareType, value, 0, ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(0, field, expressCompareType, value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterExpress(List<String> fields, List<Object> values, List<ExpressCompareType> expressCompareTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                Object value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                boolean inNotIn = ExpressCompareType.In.getValue() == expressCompareType.getValue()
                        || ExpressCompareType.NotIn.getValue() == expressCompareType.getValue();
                if (i != size - 1) {
                    if (inNotIn) {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (List<String>) value, 0, ExpressRelationType.And, ExpressValueType.Value));
                    } else {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (String) value, 0, ExpressRelationType.And, ExpressValueType.Value));
                    }
                } else {
                    if (inNotIn) {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (List<String>) value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                    } else {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (String) value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                    }
                }
            }
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterWithOr(List<String> fields, List<String> values, List<ExpressCompareType> expressCompareTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(1, field, expressCompareType, value, 0, ExpressRelationType.Or, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(0, field, expressCompareType, value, 1, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected IEntityData getOneByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        if (entityDataList == null || entityDataList.isEmpty()) {
            return null;
        }
        return entityDataList.get(0);
    }

    protected List<IEntityData> getManyByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        return entityDataList;
    }

    protected String save(Object instance, NameSpaceEnum nameSpaceEnum) {
        Objects.requireNonNull(instance, "保存时,参数为null");
        String getterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.GETTER);
        Object idValue = InvokeService.invokeMethod(instance, getterMethodName);
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        IEntityData entityData = null;
        if (Objects.isNull(idValue) || StringUtils.isEmpty((String) idValue)) {
            entityData = lcp.retrieveDefault();
        } else {
            entityData = lcp.retrieve((String) idValue).getData();
        }
        LcpEntityDataUtils.generateByBe(entityData, instance);
        lcp.save();
        return entityData.getID();
    }

    protected boolean checkExistByIds(List<String> ids, NameSpaceEnum nameSpaceEnum) {
        if (!CollectionUtils.isEmpty(ids)) {
            RetrieveResult retrieve = getLcp(nameSpaceEnum.getNameSpace()).retrieve(ids);
            if (retrieve == null || retrieve.getDatas() == null || retrieve.getDatas().isEmpty() || retrieve.getDatas().size() != ids.size()) {
                throw new RuntimeException(String.format("通过" + nameSpaceEnum.getDesc() + "ids[%s],查询不到数据或者查询出数据行数与" + ids.size() + "不相等.", String.join(",", ids)));
            }
        }
        return false;
    }

    protected boolean checkExistByEntityFilter(EntityFilter entityFilter, NameSpaceEnum nameSpaceEnum) {
        if (entityFilter != null) {
            List<IEntityData> entityData = getLcp(nameSpaceEnum.getNameSpace()).query(entityFilter);
            return !CollectionUtils.isEmpty(entityData);
        }
        return false;
    }

    protected void batchSave(List<?> instances, NameSpaceEnum nameSpaceEnum) {
        if (instances == null || instances.isEmpty()) {
            return;
        }
        if (instances.size() > BATCH_COUNT) {
            throw new RuntimeException("批量保存数不能超过:" + BATCH_COUNT);
        }
        long s = System.currentTimeMillis();
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        ArrayList<IChangeDetail> iChangeDetails = new ArrayList<>();
        for (Object instance : instances) {
            String getterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.GETTER);
            Object idValue = InvokeService.invokeMethod(instance, getterMethodName);
            String id = Objects.isNull(idValue) ? lcp.retrieveDefault().getID() : (String) idValue;
            ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(id);
            LcpEntityDataUtils.generateByBe(iChangeDetail.getPropertyChanges(), instance);
            iChangeDetails.add(iChangeDetail);
        }
        lcp.modify(iChangeDetails);
        lcp.save();
        long e = System.currentTimeMillis();
        logger.error("批量新增耗时: " + (e - s) + "毫秒.");
    }

    protected void deleteById(String id, NameSpaceEnum nameSpaceEnum) {
        if (StringUtils.isNotEmpty(id)) {
            IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
            lcp.delete(id);
            lcp.save();
        }
    }

    protected void batchDeleteByIds(List<String> ids, NameSpaceEnum nameSpaceEnum) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        if (ids != null && !ids.isEmpty()) {
            lcp.delete(ids);
        }
        lcp.save();
    }

    protected void checkExistById(String id, NameSpaceEnum nameSpaceEnum) {
        if (StringUtils.isNotEmpty(id)) {
            RespectiveRetrieveResult retrieve = getLcp(nameSpaceEnum.getNameSpace()).retrieve(id);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过" + nameSpaceEnum.getDesc() + "id[%s],查询不到数据.", id));
            }
        }
    }

    public void syncTransaction(BaseServiceImpl.CallBack callBack) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            callBack.execute();
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            logger.error("BaseService: " + e.getMessage());
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    public <T> T beginBefSession(BaseServiceImpl.CallBackReturn<T> callBackReturn) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            return callBackReturn.execute();
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }


    protected EntityFilter getEntityFilter(List<String> fields, List<String> values) {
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

    protected EntityFilter getEntityFilter(List<String> fields, List<String> values, Pagination pagination) {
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
        entityFilter.setPagination(pagination);
        return entityFilter;
    }


    protected EntityFilter getEntityFilterIn(String field, List<String> values) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        filterConditions.add(new FilterCondition(0, field, ExpressCompareType.In, values, 0, ExpressRelationType.Empty, ExpressValueType.Value));
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterByFilterCondition(ArrayList<FilterCondition> filterConditions) {
        EntityFilter entityFilter = new EntityFilter();
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }


    protected EntityFilter getEntityFilter(List<String> fields, List<String> values, String sortField, SortType sortType) {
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
        if (StringUtils.isNotEmpty(sortField)) {
            ArrayList<SortCondition> sortConditions = new ArrayList<>();
            SortCondition sortCondition = new SortCondition();
            sortCondition.setSortField(sortField);
            sortCondition.setSortType(sortType);
            sortConditions.add(sortCondition);
            entityFilter.addSortConditions(sortConditions);
        }
        return entityFilter;
    }
}