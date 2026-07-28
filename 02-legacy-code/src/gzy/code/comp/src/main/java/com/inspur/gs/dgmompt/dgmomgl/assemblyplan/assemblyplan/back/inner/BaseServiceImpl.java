package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.parameter.retrieve.RetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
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
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.constant.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.LcpEntityDataUtils;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.InvokeService;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: BaseService
 * @projectName code
 * @Description TODO
 * @date 2023年09月05日 10:25
 */
public class BaseServiceImpl {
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
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<T> r = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter, getIDbParametersByFieldsAndValues(fields,values));
        return r;
    }

    protected String translateBql(String bql, List<NameSpaceEnum> nameSpaceEnums) {
        return getBqlExecuter().translateBql(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums));
    }

    protected <T> List<T> sqlQuery(String sql, BaseConvertToList<T> baseConverter) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<T> r = getBqlExecuter().executeSelectStatement(sql, baseConverter);
        return r;
    }

    protected List<DynamicResultRow> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return resultRows;
    }

    protected <T> List<T> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<T> r = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter);
        return r;
    }

    protected <T> List<T> bqlQueryByPagination(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter, Pagination pagination, RowCount rowCount, RevisedPageNumber revisedPageNumber) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<T> r = getBqlExecuter().executeSelectStatementInPagination(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter,pagination,rowCount,revisedPageNumber);
        return r;
    }

    protected <T> List<T> bqlQueryByPagination(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter, Pagination pagination) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        RowCount rowCount = new RowCount();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        List<T> r = getBqlExecuter().executeSelectStatementInPagination(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter, pagination, rowCount, revisedPageNumber);
        pagination.setTotalCount(rowCount.number);
        pagination.setPageCount(revisedPageNumber.number);
        return r;
    }



    protected int bqlExecute(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        int i = getBqlExecuter().executeBqlStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return i;
    }

    protected int bqlExecuteScalar(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        Object o = getBqlExecuter().executeScalar(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return o == null ? 0 : Integer.parseInt(String.valueOf(o));
    }

    /**
     * sql查询单个值
     *
     * @param sql           sql
     * @return 结果值
     */
    protected Object sqlQuery(String sql) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        Object o = getBqlExecuter().executeScalar(sql);
        return o;
    }

    protected int sqlExecute(String sql) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        int i = getBqlExecuter().executeBqlStatement(sql);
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

    protected IEntityData getById(String id, NameSpaceEnum nameSpaceEnum) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        IEntityData entityData = lcp.retrieve(id).getData();
        return entityData;
    }

    protected <T> List<T> getByIds(List<String> ids, NameSpaceEnum nameSpaceEnum, BaseConverter<T> baseConverter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        RetrieveResult retrieve = lcp.retrieve(ids);
        HashMap<String, IEntityData> entityDataHashMap = null;
        if (retrieve != null) {
            entityDataHashMap = retrieve.getDatas();
            if (entityDataHashMap == null || entityDataHashMap.isEmpty()) {
                return null;
            }
            List<T> datas = baseConverter.convertList(new ArrayList<>(entityDataHashMap.values()));
            return datas;
        }
        return null;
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

    protected EntityFilter getEntityFilter(List<String> fields, List<String> values,List<ExpressCompareType> expressCompareTypes) {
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
        } else {
            throw new RuntimeException("getEntityFilter参数有误!");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilter(List<String> fields, List<String> values,List<ExpressCompareType> expressCompareTypes,List<Integer> lBracket,List<ExpressRelationType> expressRelationTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size() && values.size() == expressCompareTypes.size() && expressCompareTypes.size() == lBracket.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                ExpressRelationType expressRelationType = expressRelationTypes.get(i);
                //0 : l 1: r null:0
                Integer bracket = lBracket.get(i);
                int lb = bracket == null ? 0 : bracket.intValue() == 0 ? 1 : 0;
                int rb = bracket == null ? 0 : bracket.intValue() == 1 ? 1 : 0;
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(lb, field, expressCompareType, value, rb, expressRelationType != null ? expressRelationType : ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(lb, field, expressCompareType, value, rb, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        } else {
            throw new RuntimeException("getEntityFilter参数有误!");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterExpress(List<String> fields, List<Object> values,List<ExpressCompareType> expressCompareTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size() && fields.size() == expressCompareTypes.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                Object value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                boolean inNotIn = ExpressCompareType.In.getValue() == expressCompareType.getValue()
                        || ExpressCompareType.NotIn.getValue() == expressCompareType.getValue();
                if (i != size - 1) {
                    if (inNotIn) {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (List<String>)value, 0, ExpressRelationType.And, ExpressValueType.Value));
                    } else {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (String)value, 0, ExpressRelationType.And, ExpressValueType.Value));
                    }
                } else {
                    if (inNotIn) {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (List<String>)value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                    } else {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (String)value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                    }
                }
            }
        } else {
            throw new RuntimeException("getEntityFilterExpress方法参数封装有误!");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterWithOr(List<String> fields, List<String> values,List<ExpressCompareType> expressCompareTypes) {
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
        String setterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.SETTER);
        Object idValue = InvokeService.invokeMethod(instance, getterMethodName);
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        IEntityData entityData = null;
        boolean newId = Objects.isNull(idValue) || StringUtils.isEmpty((String) idValue);
        if (newId) {
            entityData = lcp.retrieveDefault();
        } else {
            entityData = lcp.retrieve((String) idValue).getData();
        }
        InvokeService.invokeMethod(instance, setterMethodName,entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, instance);
        if (!newId) {
            lcp.modify(entityData);
        }
        lcp.save();
        return entityData.getID();
    }

    protected boolean checkExistByIds(List<String> ids, NameSpaceEnum nameSpaceEnum) {
        if (!CollectionUtils.isEmpty(ids)) {
            RetrieveResult retrieve = getLcp(nameSpaceEnum.getNameSpace()).retrieve(ids);
            if (retrieve == null || retrieve.getDatas() == null || retrieve.getDatas().isEmpty() || retrieve.getDatas().size() != ids.size()) {
                throw new RuntimeException(String.format("通过" + nameSpaceEnum.getDesc() + "ids[%s],查询不到数据或者查询出数据行数与"+  ids.size() +"不相等.", String.join(",",ids)));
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
            boolean emptyId = Objects.isNull(idValue) || StringUtils.isBlank((String) idValue);
            String id = emptyId ? lcp.retrieveDefault().getID() : (String) idValue;
            ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(id);
            String setterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.SETTER);
            if (emptyId) {
                InvokeService.invokeMethod(instance, setterMethodName, id);
            }
            HashMap<String, Object> propertyChanges = iChangeDetail.getPropertyChanges();
            LcpEntityDataUtils.generateByBe(propertyChanges, instance);
            if (!emptyId) {
                propertyChanges.remove("id");
            }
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

    public void syncTransaction(CallBack callBack) {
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

    public <T> T beginBefSession(CallBackReturn<T> callBackReturn) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            return callBackReturn.execute();
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    public <T> T beginBefSessionWithTransaction(CallBackReturn<T> callBackReturn) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            T executeResult = callBackReturn.execute();
            tran.commit();
            return executeResult;
        } catch (Exception e) {
            tran.rollback();
            logger.error("BaseService: " + e.getMessage());
            throw e;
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

    public interface CallBack {
        void execute();
    }

    public interface CallBackReturn<T> {
        T execute();
    }
}
