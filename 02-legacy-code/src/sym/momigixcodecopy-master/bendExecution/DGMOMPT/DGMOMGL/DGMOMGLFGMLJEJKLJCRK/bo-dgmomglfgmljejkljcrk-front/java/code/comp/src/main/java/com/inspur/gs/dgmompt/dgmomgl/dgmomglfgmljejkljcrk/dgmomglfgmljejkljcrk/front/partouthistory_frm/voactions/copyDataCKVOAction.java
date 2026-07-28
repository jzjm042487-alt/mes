package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.partouthistory_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.micrometer.core.instrument.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.*;

/**
 * 出库红冲
 */
public class copyDataCKVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] childIds;
    private String mainId;

    public copyDataCKVOAction(String[] childIds, String mainId) {

        this.childIds = childIds;
        this.mainId = mainId;
    }

    private static final Logger log = LoggerFactory.getLogger(copyDataCKVOAction.class);
    private static final String BBLCP_BE_ID = "7f251ff8-84a7-406c-ac43-7276aad701ae"; // 报表BE_ID
    private static final String CHILD_ENTITY_CODE = "DGMOMLJCRKMXSYM"; // 子表实体编码
    private static final String RED_RUSH_FLAG = "1"; // 红冲标识（1=已红冲）
    // 关联字段Key常量
    private static final String MOM_PART_LIST_KEY = "MomPartList";
    private static final String MOM_GOODS_ALLOCATION_KEY = "MomGoodsAllocation";
    private static final String MOM_RESERVOIR_AREA_KEY = "MomReservoirArea";
    // 异常信息常量
    private static final String EMPTY_CHILD_IDS_MSG = "请选择需要红冲的数据";
    private static final String INVALID_CHILD_ID_FORMAT_MSG = "红冲数据ID格式错误：%s（正确格式：子表ID,报表ID）";
    private static final String CHILD_DATA_MISMATCH_MSG = "部分红冲数据不存在，请核对选择的记录";
    private static final String BB_DATA_NOT_FOUND_MSG = "报表数据不存在，报表ID：%s";
    private static final String BIG_DECIMAL_CONVERT_ERROR_MSG = "数据格式错误，无法转换为数值";
    private static final String RED_RUSH_SYSTEM_ERROR_MSG = "红冲操作失败，请联系技术人员";


    @Override
    public void execute() {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            // 3.1 获取LCP实例
            ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            IStandardLcp mainLcp = this.getLcp(); // 主表LCP（操作子表）
            IStandardLcp bbLcp = lcpFactory.createLcpByBEId(BBLCP_BE_ID); // 报表LCP（操作库存）

            // 3.2 入参校验：数组非空 + 元素格式正确（适配数组类型）
            List<String> childIdList = convertChildIdsToArray(childIds);
            validateChildIds(childIdList);

            // 3.3 拆分ID：子表ID与报表ID分离（逻辑不变，接收List）
            List<String> ljcrkMXIds = new ArrayList<>();
            List<String> bbIds = new ArrayList<>();
            splitChildAndBbIds(childIdList, ljcrkMXIds, bbIds);

            // 3.4 查询子表数据 + 校验数量
            List<IEntityData> childList = queryChildData(mainLcp, ljcrkMXIds);
            validateChildDataCount(ljcrkMXIds.size(), childList.size());

            // 3.5 组装变更集 + 提交
            ModifyChangeDetail mainChange = buildMainChangeDetail();
            buildAllChangeSets(mainLcp, bbLcp, childList, bbIds, mainChange);
            submitChanges(mainLcp, bbLcp, mainChange);

            log.info("红冲操作完成！主表ID：{}，处理子表数量：{}，处理报表数量：{}",
                    mainId, childList.size(), bbIds.size());
            tran.commit();
        } catch (CAFRuntimeException e) {
            tran.rollback();
            // 业务异常：打印日志并向上抛出（保留原错误码）
            log.error("红冲业务异常！主表ID：{}，错误码：{}，消息：{}",
                    mainId, e.getExceptionCode(), e.getMessage(), e);
            throw e;
        } catch (Throwable e) {
            tran.rollback();
            // 系统异常：包装为业务异常，统一返回格式
            log.error("红冲操作系统异常！主表ID：{}", mainId, e);
            throw new CAFRuntimeException("serviceUnitCode", "redRushSystemError",
                    RED_RUSH_SYSTEM_ERROR_MSG, null, ExceptionLevel.Error, true);
        }
     /*
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        List<String> childIdList = Arrays.asList(childIds);
        if (CollectionUtils.isEmpty(childIdList)) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要红冲的数据", null,
                    ExceptionLevel.Warning, true);
        }
        //零件出入库明细ids
        List<String> ljcrkMXIds = new ArrayList<>();
        //报表ids
        List<String> bbIds = new ArrayList<>();
        //拼出来的子表id和报表的id ,隔开
        for (String id : childIdList) {
            String[] split = id.split(",");
            //子表id
            String childId = split[0];
            ljcrkMXIds.add(childId);
            //报表id
            String bbId = split[1];
            bbIds.add(bbId);
        }
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition Condition = new FilterCondition(0, "ID", ExpressCompareType.In, ljcrkMXIds, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        entityFilter.addFilterCondition(Condition);
        List<IEntityData> childList = this.getLcp().query("DGMOMLJCRKMXSYM", entityFilter);
        //新增数据默认变更集
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        if (CollectionUtils.isEmpty(childList)) {
            for (int i = 0; i < childList.size(); i++) {
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMLJCRKMXSYM");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainId);
                IEntityData newChildData = this.getLcp().retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail newChildDataChange = new ModifyChangeDetail(newChildData.getID());
                //零件清单
                AssociationInfo momPartListAssInfo = new AssociationInfo();
                momPartListAssInfo.setValue("MomPartList", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList"));
                momPartListAssInfo.setValue("MomPartList_ID", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_ID"));
                momPartListAssInfo.setValue("MomPartList_Drawing", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_Drawing"));
                momPartListAssInfo.setValue("MomPartList_CompCode", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_CompCode"));
                momPartListAssInfo.setValue("MomPartList_CompName", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_CompName"));
                momPartListAssInfo.setValue("MomPartList_Mrl", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_Mrl"));
                momPartListAssInfo.setValue("MomPartList_SingleWeight", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_SingleWeight"));
                momPartListAssInfo.setValue("MomPartList_PlmGuige", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_PlmGuige"));
                momPartListAssInfo.setValue("MomPartList_RouteLine", ((IValuesContainer) childList.get(i).getValue("MomPartList")).getValue("MomPartList_RouteLine"));
                newChildDataChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                newChildDataChange.getPropertyChanges().put("MomCurrentInventory", childList.get(i).getValue("MomCurrentInventory"));
                //货位
                AssociationInfo momGoodsAllocationAssInfo = new AssociationInfo();
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation", ((AssociationInfo) childList.get(i).getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_ID", ((AssociationInfo) childList.get(i).getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_ID"));
                momGoodsAllocationAssInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", ((AssociationInfo) childList.get(i).getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation_MomGoodsAllocation"));
                newChildDataChange.getPropertyChanges().put("MomGoodsAllocation", momGoodsAllocationAssInfo);
                //库区
                AssociationInfo MomReservoirAreaAssInfo = new AssociationInfo();
                MomReservoirAreaAssInfo.setValue("MomReservoirArea", ((AssociationInfo) childList.get(i).getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_ID", ((AssociationInfo) childList.get(i).getValue("MomReservoirArea")).getValue("MomReservoirArea_ID"));
                MomReservoirAreaAssInfo.setValue("MomReservoirArea_MomReservoirAreaName", ((AssociationInfo) childList.get(i).getValue("MomReservoirArea")).getValue("MomReservoirArea_MomReservoirAreaName"));
                newChildDataChange.getPropertyChanges().put("MomReservoirArea", MomReservoirAreaAssInfo);
                BigDecimal res = new BigDecimal(childList.get(i).getValue("MomNumber").toString()).subtract(new BigDecimal("2").multiply(new BigDecimal(childList.get(i).getValue("MomNumber").toString())));
                newChildDataChange.getPropertyChanges().put("MomNumber", res);
                newChildDataChange.getPropertyChanges().put("MomBoxNo", childList.get(i).getValue("MomBoxNo"));
                newChildDataChange.getPropertyChanges().put("MomNotes", childList.get(i).getValue("MomNotes"));
                //是否红冲
                newChildDataChange.getPropertyChanges().put("MomRedRush", "1");
                newChildDataChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                newChildDataChange.getPropertyChanges().put("MomMaterialCode", childList.get(i).getValue("MomMaterialCode"));
                newChildDataChange.getPropertyChanges().put("MomMaterialId", childList.get(i).getValue("MomMaterialId"));
                newChildDataChange.getPropertyChanges().put("MomBJGUID", childList.get(i).getValue("MomBJGUID"));
                //=============================================新增数据id回写到原素据标识字段==================================================
                ModifyChangeDetail detail = new ModifyChangeDetail(childList.get(i).getID());
                detail.getPropertyChanges().put("MomFlag", newChildData.getID());
                detail.getPropertyChanges().put("MomRedRush", "1");
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", newChildDataChange);
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", detail);
                mainChange.getPropertyChanges().put("Version", new Date());
                this.getLcp().modify(mainChange);
                //=========================================================报表减库存============================================================
                //报表数据
                IEntityData bbData = BBLcp.retrieve(bbIds.get(i)).getData();
                BigDecimal momNumber = new BigDecimal(childList.get(i).getValue("MomNumber").toString());
                //报表当前库存
                BigDecimal bbCurrentInventory = new BigDecimal(bbData.getValue("CurrentInventory").toString());
                ModifyChangeDetail bbChange = new ModifyChangeDetail(bbData.getID());
                bbChange.getPropertyChanges().put("CurrentInventory", bbCurrentInventory.add(momNumber));
                BBLcp.modify(bbChange);
            }
        }
        this.getLcp().save();
        BBLcp.save();*/
    }


    /**
     * 拆分传入的childIds字符串（格式："子1,报1;子2,报2" → 拆分为列表）
     */
    private List<String> splitChildIds(String childIds) {
        if (StringUtils.isEmpty(childIds)) {
            return Collections.emptyList();
        }
        return Arrays.asList(childIds.split(";"));
    }

    /**
     * 校验子表ID列表：非空 + 格式正确
     */
    private void validateChildIds(List<String> childIdList) {
        if (CollectionUtils.isEmpty(childIdList)) {
            throw new CAFRuntimeException("serviceUnitCode", "emptyChildIds",
                    EMPTY_CHILD_IDS_MSG, null, ExceptionLevel.Warning, true);
        }
        for (String id : childIdList) {
            if (!id.contains(",")) {
                throw new CAFRuntimeException("serviceUnitCode", "invalidChildIdFormat",
                        String.format(INVALID_CHILD_ID_FORMAT_MSG, id), null, ExceptionLevel.Error, true);
            }
        }
    }

    // ======================== 4. 工具方法（关键适配：数组转List）========================
    /**
     * 适配数组类型：将String[] childIds转为List<String>（处理数组为null的情况）
     */
    private List<String> convertChildIdsToArray(String[] childIds) {
        if (childIds == null || childIds.length == 0) {
            return Collections.emptyList();
        }
        // 过滤空元素：避免数组中存在""等无效元素
        List<String> validList = new ArrayList<>();
        for (String id : childIds) {
            if (StringUtils.isNotBlank(id)) {
                validList.add(id.trim());
            }
        }
        return validList;
    }

    /**
     * 拆分子表ID与报表ID（从"子ID,报ID"格式中分离）
     */
    private void splitChildAndBbIds(List<String> childIdList, List<String> ljcrkMXIds, List<String> bbIds) {
        for (String id : childIdList) {
            String[] split = id.split(",", 2); // 限制拆分为2段，避免ID含逗号
            ljcrkMXIds.add(split[0].trim()); // 去空格，防止无效字符
            bbIds.add(split[1].trim());
        }
    }

    /**
     * 查询子表数据（通过子表ID列表）
     */
    private List<IEntityData> queryChildData(IStandardLcp mainLcp, List<String> ljcrkMXIds) {
        EntityFilter entityFilter = new EntityFilter();
        FilterCondition condition = new FilterCondition(
                0, "ID", ExpressCompareType.In, ljcrkMXIds,
                0, ExpressRelationType.Empty, ExpressValueType.Value
        );
        entityFilter.addFilterCondition(condition);
        return mainLcp.query(CHILD_ENTITY_CODE, entityFilter);
    }

    /**
     * 校验查询的子表数据数量（与入参ID数量一致）
     */
    private void validateChildDataCount(int inputCount, int queryCount) {
        if (inputCount != queryCount) {
            throw new CAFRuntimeException("serviceUnitCode", "childDataMismatch",
                    CHILD_DATA_MISMATCH_MSG, null, ExceptionLevel.Warning, true);
        }
    }

    /**
     * 构建主表变更集（初始化版本号）
     */
    private ModifyChangeDetail buildMainChangeDetail() {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
        mainChange.getPropertyChanges().put("Version", new Date()); // 统一更新版本号
        return mainChange;
    }

    /**
     * 组装所有变更集（子表红冲记录 + 原表标识 + 报表库存）
     */
    private void buildAllChangeSets(IStandardLcp mainLcp, IStandardLcp bbLcp, List<IEntityData> childList,
                                    List<String> bbIds, ModifyChangeDetail mainChange) {
        for (int i = 0; i < childList.size(); i++) {
            IEntityData originalChild = childList.get(i);
            String currentBbId = bbIds.get(i);

            // 3.1 构建：新增红冲子表的变更集
            ModifyChangeDetail newChildChange = buildRedRushChildChange(mainLcp, originalChild);
            // 3.2 构建：原子表红冲标识的变更集
            ModifyChangeDetail originalChildChange = buildOriginalChildMarkChange(originalChild, newChildChange.getDataID());
            // 3.3 构建：报表库存调整的变更集
            ModifyChangeDetail bbChange = buildBbInventoryChange(bbLcp, currentBbId, originalChild);

            // 3.4 加入主变更集（子表）和报表LCP（报表）
            mainChange.addChildChangeSet(CHILD_ENTITY_CODE, newChildChange);
            mainChange.addChildChangeSet(CHILD_ENTITY_CODE, originalChildChange);
            bbLcp.modify(bbChange);
        }
    }

    /**
     * 构建：新增红冲子表的变更集
     */
    private ModifyChangeDetail buildRedRushChildChange(IStandardLcp mainLcp, IEntityData originalChild) {
        // 获取默认子表数据
        List<String> nodeCodes = Collections.singletonList(CHILD_ENTITY_CODE);
        List<String> parentIds = Collections.singletonList(mainId);
        IEntityData newChildData = mainLcp.retrieveDefaultChild(nodeCodes, parentIds);
        ModifyChangeDetail newChildChange = new ModifyChangeDetail(newChildData.getID());

        // 赋值：关联字段（零件清单、货位、库区）
        newChildChange.getPropertyChanges().put(MOM_PART_LIST_KEY,
                buildPartListAssociationInfo(originalChild));
        newChildChange.getPropertyChanges().put(MOM_GOODS_ALLOCATION_KEY,
                buildGoodsAllocationAssociationInfo(originalChild));
        newChildChange.getPropertyChanges().put(MOM_RESERVOIR_AREA_KEY,
                buildReservoirAreaAssociationInfo(originalChild));

        // 赋值：基础字段
        newChildChange.getPropertyChanges().put("MomCurrentInventory",
                getEntityValue(originalChild, "MomCurrentInventory", Object.class));
        newChildChange.getPropertyChanges().put("MomBoxNo",
                getEntityValue(originalChild, "MomBoxNo", Object.class));
        newChildChange.getPropertyChanges().put("MomNotes",
                getEntityValue(originalChild, "MomNotes", Object.class));
        newChildChange.getPropertyChanges().put("MomRedRush", RED_RUSH_FLAG);
        newChildChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
        newChildChange.getPropertyChanges().put("MomMaterialCode",
                getEntityValue(originalChild, "MomMaterialCode", Object.class));
        newChildChange.getPropertyChanges().put("MomMaterialId",
                getEntityValue(originalChild, "MomMaterialId", Object.class));
        newChildChange.getPropertyChanges().put("MomBJGUID",
                getEntityValue(originalChild, "MomBJGUID", Object.class));

        // 计算：红冲数量（原逻辑：原值 - 2*原值 = -原值，简化为 negate()）
        BigDecimal originalNumber = safeToBigDecimal(originalChild.getValue("MomNumber"));
        newChildChange.getPropertyChanges().put("MomNumber", originalNumber.negate());

        return newChildChange;
    }

    /**
     * 构建：原子表红冲标识的变更集（回写MomFlag和红冲状态）
     */
    private ModifyChangeDetail buildOriginalChildMarkChange(IEntityData originalChild, String newChildId) {
        ModifyChangeDetail change = new ModifyChangeDetail(originalChild.getID());
        change.getPropertyChanges().put("MomFlag", newChildId); // 回写新红冲记录ID
        change.getPropertyChanges().put("MomRedRush", RED_RUSH_FLAG); // 标记为已红冲
        return change;
    }

    /**
     * 构建：报表库存调整的变更集（减少库存）
     */
    private ModifyChangeDetail buildBbInventoryChange(IStandardLcp bbLcp, String bbId, IEntityData originalChild) {
        // 查询报表数据（校验存在性）
        RespectiveRetrieveResult retrieveResult = bbLcp.retrieve(bbId);
        if (retrieveResult == null || retrieveResult.getData() == null) {
            throw new CAFRuntimeException("serviceUnitCode", "bbDataNotFound",
                    String.format(BB_DATA_NOT_FOUND_MSG, bbId), null, ExceptionLevel.Error, true);
        }
        IEntityData bbData = retrieveResult.getData();
        // 计算新库存（报表库存 + 红冲数量（负数）= 减少库存）
        BigDecimal originalNumber = safeToBigDecimal(originalChild.getValue("MomNumber"));
        BigDecimal bbCurrentInventory = safeToBigDecimal(bbData.getValue("CurrentInventory"));
        BigDecimal newBbInventory = bbCurrentInventory.add(originalNumber);
        // 组装报表变更
        ModifyChangeDetail bbChange = new ModifyChangeDetail(bbData.getID());
        bbChange.getPropertyChanges().put("CurrentInventory", newBbInventory);
        return bbChange;
    }

    /**
     * 构建：MomPartList关联信息（复用逻辑）
     */
    private AssociationInfo buildPartListAssociationInfo(IEntityData originalChild) {
        IValuesContainer partListContainer = getEntityValue(originalChild, MOM_PART_LIST_KEY, IValuesContainer.class);
        AssociationInfo assInfo = new AssociationInfo();
        if (partListContainer == null) {
            return assInfo; // 空值返回空对象，避免NPE
        }
        assInfo.setValue("MomPartList", partListContainer.getValue("MomPartList"));
        assInfo.setValue("MomPartList_ID", partListContainer.getValue("MomPartList_ID"));
        assInfo.setValue("MomPartList_Drawing", partListContainer.getValue("MomPartList_Drawing"));
        assInfo.setValue("MomPartList_CompCode", partListContainer.getValue("MomPartList_CompCode"));
        assInfo.setValue("MomPartList_CompName", partListContainer.getValue("MomPartList_CompName"));
        assInfo.setValue("MomPartList_Mrl", partListContainer.getValue("MomPartList_Mrl"));
        assInfo.setValue("MomPartList_SingleWeight", partListContainer.getValue("MomPartList_SingleWeight"));
        assInfo.setValue("MomPartList_PlmGuige", partListContainer.getValue("MomPartList_PlmGuige"));
        assInfo.setValue("MomPartList_RouteLine", partListContainer.getValue("MomPartList_RouteLine"));
        return assInfo;
    }

    /**
     * 构建：MomGoodsAllocation关联信息（复用逻辑）
     */
    private AssociationInfo buildGoodsAllocationAssociationInfo(IEntityData originalChild) {
        AssociationInfo originalAss = getEntityValue(originalChild, MOM_GOODS_ALLOCATION_KEY, AssociationInfo.class);
        AssociationInfo assInfo = new AssociationInfo();
        if (originalAss == null) {
            return assInfo;
        }
        assInfo.setValue("MomGoodsAllocation", originalAss.getValue("MomGoodsAllocation"));
        assInfo.setValue("MomGoodsAllocation_ID", originalAss.getValue("MomGoodsAllocation_ID"));
        assInfo.setValue("MomGoodsAllocation_MomGoodsAllocation", originalAss.getValue("MomGoodsAllocation_MomGoodsAllocation"));
        return assInfo;
    }

    /**
     * 构建：MomReservoirArea关联信息（复用逻辑）
     */
    private AssociationInfo buildReservoirAreaAssociationInfo(IEntityData originalChild) {
        AssociationInfo originalAss = getEntityValue(originalChild, MOM_RESERVOIR_AREA_KEY, AssociationInfo.class);
        AssociationInfo assInfo = new AssociationInfo();
        if (originalAss == null) {
            return assInfo;
        }
        assInfo.setValue("MomReservoirArea", originalAss.getValue("MomReservoirArea"));
        assInfo.setValue("MomReservoirArea_ID", originalAss.getValue("MomReservoirArea_ID"));
        assInfo.setValue("MomReservoirArea_MomReservoirAreaName", originalAss.getValue("MomReservoirArea_MomReservoirAreaName"));
        return assInfo;
    }

    /**
     * 安全获取实体字段值（避免NPE）
     */
    private <T> T getEntityValue(IEntityData entity, String fieldName, Class<T> clazz) {
        if (entity == null || StringUtils.isEmpty(fieldName) || clazz == null) {
            return null;
        }
        Object value = entity.getValue(fieldName);
        return clazz.isInstance(value) ? clazz.cast(value) : null;
    }

    /**
     * 安全转换BigDecimal（处理非数字异常）
     */
    private BigDecimal safeToBigDecimal(Object value) {
        if (value == null) {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }
        try {
            return new BigDecimal(value.toString().trim());
        } catch (NumberFormatException e) {
            throw new CAFRuntimeException("serviceUnitCode", "bigDecimalConvertError",
                    BIG_DECIMAL_CONVERT_ERROR_MSG, null, ExceptionLevel.Error, true);
        }
    }

    /**
     * 提交所有变更（统一保存，保证事务）
     */
    private void submitChanges(IStandardLcp mainLcp, IStandardLcp bbLcp, ModifyChangeDetail mainChange) {
        mainLcp.modify(mainChange); // 提交子表变更
        mainLcp.save(); // 保存主表LCP
        bbLcp.save(); // 保存报表LCP
    }


}
