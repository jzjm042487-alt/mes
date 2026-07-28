package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.base;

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
import com.inspur.edp.qdp.bql.api.Options;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.LcpEntityDataUtils;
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
 */
public class BaseService {
    private static final String ID = "id";
    private static final int BATCH_COUNT = 100000;
    private Logger logger = LoggerFactory.getLogger(BaseService.class);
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

    /**
     * bql查询
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param baseConverter  类型转换工具类
     * @param fields         查询参数字段
     * @param values         查询参数值
     * @param <T>            结果值泛型
     * @return 结果值
     */
    protected <T> List<T> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<T> r = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter, getIDbParametersByFieldsAndValues(fields, values));
        return r;
    }

    /**
     * sql查询
     *
     * @param sql           sql
     * @param baseConverter 类型转换工具类
     * @param <T>           结果值泛型
     * @return 结果值
     */
    protected <T> List<T> sqlQuery(String sql, BaseConvertToList<T> baseConverter) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<T> r = getBqlExecuter().executeSelectStatement(sql, baseConverter);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        return r;
    }

    /**
     * sql查询单行值
     *
     * @param sql           sql
     * @return 单行结果值
     */
    protected Object sqlQuery(String sql) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        Object o = getBqlExecuter().executeScalar(sql);
        return o;
    }



    /**
     * sql分页查询
     *
     * @param sql           sql
     * @param baseConverter 类型转换工具类
     * @param <T>           结果值泛型
     * @return 结果值
     */
    protected <T> List<T> sqlQueryInPagination(String sql, BaseConvertToList<T> baseConverter,Pagination pagination,RowCount rowCount,RevisedPageNumber revisedPageNumber) {
        OptionType optionType = getBqlExecuter().getOptions().getOptionType();
        if (optionType.equals(OptionType.ExecuteBql)) {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        }
        List<T> r = getBqlExecuter().executeSelectStatementInPagination(sql,baseConverter,pagination,rowCount,revisedPageNumber);
        getBqlExecuter().getOptions().setOptionType(optionType);
        return r;
    }
    /*
     *//**
     * sql查询
     *
     * @param sql           sql
     * @param baseConverter 类型转换工具类
     * @param fields        查询参数字段
     * @param values        查询参数值
     * @param <T>           结果值泛型
     * @return 结果值
     *//*
    protected <T> List<T> sqlQuery(String sql, BaseConvertToList<T> baseConverter, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<T> r = getBqlExecuter().executeSelectStatement(sql, baseConverter, getIDbParametersByFieldsAndValues(fields, values));
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        return r;
    }*/

    /**
     * bql查询
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param fields         查询参数字段
     * @param values         查询参数值
     * @return 结果值(平台 : DynamicResultRow)
     */
    protected List<DynamicResultRow> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return resultRows;
    }

    /**
     * bql查询
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param baseConverter  类型转换工具类
     * @param <T>            结果值泛型
     * @return 结果值
     */
    protected <T> List<T> bqlQuery(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        List<T> r = getBqlExecuter().executeSelectStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter);
        return r;
    }

    /**
     * bql分页查询
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param baseConverter  类型转换工具类
     * @param pagination     分页对象
     * @param <T>            结果值泛型
     * @return 结果值
     */
    protected <T> List<T> bqlQueryByPagination(String bql, List<NameSpaceEnum> nameSpaceEnums, BaseConvertToList<T> baseConverter, Pagination pagination) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        RowCount rowCount = new RowCount();
        RevisedPageNumber revisedPageNumber = new RevisedPageNumber();
        List<T> r = getBqlExecuter().executeSelectStatementInPagination(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), baseConverter, pagination, rowCount, revisedPageNumber);
        pagination.setTotalCount(rowCount.number);
        pagination.setPageCount(revisedPageNumber.number);
        return r;
    }

    /**
     * bql执行(update/insert/delete)
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param fields         查询参数字段
     * @param values         查询参数值
     * @return 影响行数
     */
    protected int bqlExecute(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        int i = getBqlExecuter().executeBqlStatement(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return i;
    }

    /**
     * sql查询行数
     *
     * @param sql            sql
     * @return 总行数
     */
    protected int sqlExecuteCount(String sql) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        Object o = getBqlExecuter().executeScalar(sql);
        return o == null ? 0 : Integer.parseInt(String.valueOf(o));
    }


    /**
     * bql查询行数
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param fields         查询参数字段
     * @param values         查询参数值
     * @return 总行数
     */
    protected int bqlExecuteCount(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        Object o = getBqlExecuter().executeScalar(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return o == null ? 0 : Integer.parseInt(String.valueOf(o));
    }

    /**
     * bql查询单个结果
     *
     * @param bql            bql
     * @param nameSpaceEnums 元数据枚举
     * @param fields         查询参数字段
     * @param values         查询参数值
     * @return Object
     */
    protected Object bqlExecuteSingleValue(String bql, List<NameSpaceEnum> nameSpaceEnums, List<String> fields, List<?> values) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
        Object o = getBqlExecuter().executeScalar(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums), getIDbParametersByFieldsAndValues(fields, values));
        return o;
    }

    /**
     * sql执行(update/insert/delete)
     *
     * @param sql sql
     * @return 影响行数
     */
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

    /**
     * 通过id,查询对象
     *
     * @param id            数据id
     * @param nameSpaceEnum 元数据枚举
     * @param baseConverter 类型转换工具类
     * @param <T>           结果泛型
     * @return 结果值
     */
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

    /**
     * 通过id,查询结果
     *
     * @param id            数据ID
     * @param nameSpaceEnum 元数据枚举
     * @return 结果值(平台 : IEntityData)
     */
    protected IEntityData getById(String id, NameSpaceEnum nameSpaceEnum) {
        if (StringUtils.isEmpty(id)) {
            return null;
        }
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        IEntityData entityData = lcp.retrieve(id).getData();
        return entityData;
    }

    /**
     * 通过ids,查询结果集
     *
     * @param ids           ids
     * @param nameSpaceEnum 元数据枚举
     * @param baseConverter 类型转换工具类
     * @param <T>           结果泛型
     * @return 结果值
     */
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

    /**
     * 单表查询
     *
     * @param nameSpaceEnum 元数据枚举
     * @param entityFilter  查询条件
     * @param baseConverter 类型转换工具类
     * @param <T>           结果值泛型
     * @return 结果值
     */
    protected <T> List<T> getManyByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter, BaseConverter<T> baseConverter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        List<T> datas = baseConverter.convertList(entityDataList);
        return datas;
    }

    /**
     * 单表查询,返回单行
     *
     * @param nameSpaceEnum 元数据枚举
     * @param entityFilter  查询条件
     * @param baseConverter 类型转换工具类
     * @param <T>           结果值泛型
     * @return 结果值
     */
    protected <T> T getOneByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter, BaseConverter<T> baseConverter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        if (entityDataList == null || entityDataList.isEmpty()) {
            return null;
        }
        T data = baseConverter.convert(entityDataList.get(0));
        return data;
    }

    /**
     * 单表查询,返回单行:IEntityData
     *
     * @param nameSpaceEnum 元数据枚举
     * @param entityFilter  查询条件
     * @return IEntityData
     */
    protected IEntityData getOneByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        if (entityDataList == null || entityDataList.isEmpty()) {
            return null;
        }
        return entityDataList.get(0);
    }

    /**
     * 单表查询,返回List<IEntityData>
     *
     * @param nameSpaceEnum 元数据枚举
     * @param entityFilter  查询条件
     * @return List<IEntityData>
     */
    protected List<IEntityData> getManyByEntityFilter(NameSpaceEnum nameSpaceEnum, EntityFilter entityFilter) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        List<IEntityData> entityDataList = lcp.query(entityFilter);
        return entityDataList;
    }

    /**
     * 保存/更新
     *
     * @param instance      对象
     * @param nameSpaceEnum 元数据枚举
     * @return 结果:数据ID
     */
    protected String save(Object instance, NameSpaceEnum nameSpaceEnum) {
        Objects.requireNonNull(instance, "保存时,参数为null");
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        String getterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.GETTER);
        String setterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.SETTER);
        Object idValue = InvokeService.invokeMethod(instance, getterMethodName);
        IEntityData entityData = null;
        boolean newId = Objects.isNull(idValue) || StringUtils.isEmpty((String) idValue);
        if (newId) {
            entityData = lcp.retrieveDefault();
        } else {
            entityData = lcp.retrieve((String) idValue).getData();
        }
        InvokeService.invokeMethod(instance, setterMethodName, entityData.getID());
        LcpEntityDataUtils.generateByBe(entityData, instance, lcp);
        if (!newId) {
            lcp.modify(entityData);
        }
        lcp.save();
        return entityData.getID();
    }


    protected void batchSaveWithSubObject(List<?> instances, NameSpaceEnum nameSpaceEnum) {
        if (instances == null || instances.isEmpty()) {
            return;
        }
        if (instances.size() > BATCH_COUNT) {
            throw new RuntimeException("批量保存数不能超过:" + BATCH_COUNT);
        }
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        for (Object instance : instances) {
            String getterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.GETTER);
            String setterMethodName = LcpEntityDataUtils.getMethodName(ID, LcpEntityDataUtils.SETTER);
            Object idValue = InvokeService.invokeMethod(instance, getterMethodName);
            boolean newId = Objects.isNull(idValue) || StringUtils.isEmpty((String) idValue);
            IEntityData entityData = null;
            if (newId) {
                entityData = lcp.retrieveDefault();
            } else {
                entityData = lcp.retrieve((String) idValue).getData();
            }
            InvokeService.invokeMethod(instance, setterMethodName, entityData.getID());
            LcpEntityDataUtils.generateByBe(entityData, instance, lcp);
            if (!newId) {
                lcp.modify(entityData);
            }
        }
        lcp.save();
    }

    /**
     * 批量保存(insert...values(),()...)
     *
     * @param instances     对象集
     * @param nameSpaceEnum 元数据枚举
     */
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
            LcpEntityDataUtils.generateByBe(propertyChanges, instance, lcp);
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

    /**
     * 通过ID删除数据
     *
     * @param id            id
     * @param nameSpaceEnum 元数据枚举
     */
    protected void deleteById(String id, NameSpaceEnum nameSpaceEnum) {
        if (StringUtils.isNotEmpty(id)) {
            IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
            lcp.delete(id);
            lcp.save();
        }
    }

    /**
     * 通过ids删除数据
     *
     * @param ids           ids
     * @param nameSpaceEnum 元数据枚举
     */
    protected void batchDeleteByIds(List<String> ids, NameSpaceEnum nameSpaceEnum) {
        IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
        if (ids != null && !ids.isEmpty()) {
            lcp.delete(ids);
        }
        lcp.save();
    }

    /**
     * 通过ids,check数据是否存在
     *
     * @param ids           ids
     * @param nameSpaceEnum 元数据枚举
     * @return boolean
     */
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

    protected void checkExistById(String id, NameSpaceEnum nameSpaceEnum) {
        if (StringUtils.isNotEmpty(id)) {
            RespectiveRetrieveResult retrieve = getLcp(nameSpaceEnum.getNameSpace()).retrieve(id);
            if (retrieve == null || retrieve.getData() == null) {
                throw new RuntimeException(String.format("通过" + nameSpaceEnum.getDesc() + "id[%s],查询不到数据.", id));
            }
        }
    }

    /**
     * 事务方法
     *
     * @param callBack 回调接口
     */
    public void syncTransaction(CallBack callBack) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            callBack.execute();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            logger.error("BaseService: " + e.getMessage());
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 统一查询方法(自定义接口时,需要createSession closeCurrentSession)
     *
     * @param callBackReturn 回调接口
     * @param <T>            结果值泛型
     * @return 结果值
     */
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
            errorParam("getEntityFilter参数有误,fields、values、expressCompareTypes为空或长度不相等.");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }


    protected EntityFilter getEntityFilterWithCompareRelation(List<String> fields, List<String> values, List<ExpressCompareType> expressCompareTypes, List<Integer> lBracket, List<ExpressRelationType> expressRelationTypes) {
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
                int rb = bracket == null ? 0 : bracket == 1 ? 1 : 0;
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(lb, field, expressCompareType, value, rb, expressRelationType != null ? expressRelationType : ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(lb, field, expressCompareType, value, rb, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        } else {
            errorParam("getEntityFilter参数有误!");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterWithCompareHasIn(List<String> fields, List<Object> values, List<ExpressCompareType> expressCompareTypes) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && !CollectionUtils.isEmpty(expressCompareTypes) && fields.size() == values.size() && fields.size() == expressCompareTypes.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                Object value = values.get(i);
                ExpressCompareType expressCompareType = expressCompareTypes.get(i);
                boolean inOrNotIn = ExpressCompareType.In.getValue() == expressCompareType.getValue()
                        || ExpressCompareType.NotIn.getValue() == expressCompareType.getValue();
                if (i != size - 1) {
                    if (inOrNotIn) {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (List<String>) value, 0, ExpressRelationType.And, ExpressValueType.Value));
                    } else {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (String) value, 0, ExpressRelationType.And, ExpressValueType.Value));
                    }
                } else {
                    if (inOrNotIn) {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (List<String>) value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                    } else {
                        filterConditions.add(new FilterCondition(0, field, expressCompareType, (String) value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                    }
                }
            }
        } else {
            errorParam("getEntityFilterWithCompareHasIn参数有误.");
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterWithPagination(List<String> fields, List<String> values, Pagination pagination) {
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

    protected EntityFilter getEntityFilterWithFilterCondition(ArrayList<FilterCondition> filterConditions) {
        EntityFilter entityFilter = new EntityFilter();
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    protected EntityFilter getEntityFilterWithSortConditions(List<String> fields, List<String> values, ArrayList<SortCondition> sortConditions) {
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
        entityFilter.addSortConditions(sortConditions);
        return entityFilter;
    }

    protected ArrayList<SortCondition> getSortConditions(List<String> sortFields, List<SortType> sortTypes) {
        ArrayList<SortCondition> sortConditions = new ArrayList<>();
        if (CollectionUtils.isEmpty(sortFields)) {
            return null;
        }
        for (int i = 0; i < sortFields.size(); i++) {
            SortCondition sortCondition = new SortCondition();
            sortCondition.setSortField(sortFields.get(i));
            sortCondition.setSortType(CollectionUtils.isEmpty(sortTypes) || sortTypes.get(i) == null ? SortType.Asc : sortTypes.get(i));
            sortConditions.add(sortCondition);
        }
        return sortConditions;
    }

    protected String translateBql(String bql, List<NameSpaceEnum> nameSpaceEnums) {
        return getBqlExecuter().translateBql(bql, getMetaIdsByNameSpaceEnum(nameSpaceEnums));
    }

    private void errorParam(String message) {
        throw new RuntimeException(message);
    }

    public interface CallBack {
        void execute();
    }

    public interface CallBackReturn<T> {
        T execute();
    }

}
