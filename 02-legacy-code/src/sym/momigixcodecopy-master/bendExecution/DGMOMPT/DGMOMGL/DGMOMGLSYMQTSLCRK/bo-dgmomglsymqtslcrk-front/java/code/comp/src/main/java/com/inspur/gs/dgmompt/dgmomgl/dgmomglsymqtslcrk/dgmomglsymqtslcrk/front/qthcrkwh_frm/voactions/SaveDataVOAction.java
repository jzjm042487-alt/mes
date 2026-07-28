package com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.qthcrkwh_frm.voactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.AbstractFSAction;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglsymqtslcrk.dgmomglsymqtslcrk.front.util.ObjectToEntityConverter;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

public class SaveDataVOAction extends AbstractFSAction<VoidActionResult> {

    /*********************** 常量定义区 ************************/
    private static final String MAIN_BE_ID = "e9f11515-8d28-41c0-b152-5ae1d87826cf";
    private static final String KCMX_BE_ID = "90cd86d6-dcc5-4907-b058-4cd940443de7";
    private static final String RK_RULE_ID = "3e0c0329-1bea-40d5-a426-e6547207eaaf";
    private static final String CK_RULE_ID = "2f36e841-2ad8-4e99-830c-56e0847099dc";
    private static final String CHILD_COLLECTION = "LJSLCRKMX";
    private static final String STATUS_FINISH = "1";
    private static final String TYPE_RK = "7";
    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String EMPTY = "";

    private Object data;
    private IBqlExecuter bqlExecuter;

    public SaveDataVOAction(Object data) {
        this.data = data;
    }

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public void execute() {
        if (data == null) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "对象为空,请填写数据后在操作!", null, ExceptionLevel.Warning, true);
        }
        SaveDataEntity dataEntity = convertMainEntity();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp slLcp = iLcpFactory.createLcpByBEId(MAIN_BE_ID);
        IStandardLcp kcMXLcp = iLcpFactory.createLcpByBEId(KCMX_BE_ID);
        IEntityData slMainData = slLcp.retrieve(dataEntity.getID()).getData();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            saveData(dataEntity, slMainData, slLcp, kcMXLcp);
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "保存失败:" + e.getLocalizedMessage(), null, ExceptionLevel.Warning, true);
        }
    }

    private SaveDataEntity convertMainEntity() {
        LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) data;
        SaveDataEntity dataEntity = ObjectToEntityConverter.convertToEntity(dataMap, SaveDataEntity.class);
        List<SaveDataChildEntity> childList = new ArrayList<>();
        List list = (List) dataMap.get("childEntityList");
        if (list != null) {
            for (Object childData : list) {
                LinkedHashMap<String, Object> childMap = (LinkedHashMap<String, Object>) childData;
                childList.add(ObjectToEntityConverter.convertToEntity(childMap, SaveDataChildEntity.class));
            }
        }
        dataEntity.setChildEntityList(childList);
        return dataEntity;
    }

    private void saveData(SaveDataEntity dataEntity, IEntityData slMainData, IStandardLcp slLcp, IStandardLcp kcMXLcp) throws Exception {
        IEntityData oldMainData = slLcp.retrieve(dataEntity.getID()).getData();
        String code = oldMainData == null ? EMPTY : String.valueOf(oldMainData.getValue("MomNumber"));
        String userName = CAFContext.current.getCurrentSession().getUserName();
        SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT);
        ModifyChangeDetail mainChange = buildMainChange(dataEntity, slMainData, code, userName, format);
        Map<String, DynamicResultRow> kcMap = loadInventoryMap(dataEntity);
        for (SaveDataChildEntity child : dataEntity.getChildEntityList()) {
            checkChildData(child);
            ModifyChangeDetail childChange = buildChildChange(child, format);
            if (STATUS_FINISH.equals(dataEntity.getMomDocumentStatus())) {
                handleInventoryAtomic(dataEntity, child, childChange, kcMap, kcMXLcp, format);
            }
            mainChange.addChildChangeSet(CHILD_COLLECTION, childChange);
        }
        slLcp.modify(mainChange);
        slLcp.save();
        kcMXLcp.save();
    }

    private ModifyChangeDetail buildMainChange(SaveDataEntity dataEntity, IEntityData slMainData, String code, String userName, SimpleDateFormat format) throws Exception {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(dataEntity.getID());
        if (code == null || EMPTY.equals(code) || "null".equals(code)) {
            String ruleId = TYPE_RK.equals(dataEntity.getType()) ? RK_RULE_ID : CK_RULE_ID;
            mainChange.getPropertyChanges().put("MomNumber", generateCode(MAIN_BE_ID, "MomNumber", slMainData, ruleId));
        }
        mainChange.getPropertyChanges().put("MomDocumentType", dataEntity.getType());
        mainChange.getPropertyChanges().put("Version", new Date());
        mainChange.getPropertyChanges().put("MomDocumentTime", format.parse(dataEntity.getDocTime()));
        mainChange.getPropertyChanges().put("MomDocumentStatus", dataEntity.getMomDocumentStatus());
        mainChange.getPropertyChanges().put("MomHandledBy", userName);
        mainChange.getPropertyChanges().put("MomApplicant", dataEntity.getEmployeeId());
        mainChange.getPropertyChanges().put("MomAssignmentGroup", dataEntity.getBzId());
        mainChange.getPropertyChanges().put("MomNotes", dataEntity.getNotes());
        mainChange.getPropertyChanges().put("MomWarehouseName", dataEntity.getCkName());
        AssociationInfo ckAss = new AssociationInfo();
        ckAss.setValue("MomWarehouse", dataEntity.getCkId());
        mainChange.getPropertyChanges().put("MomWarehouse", ckAss);
        return mainChange;
    }

    private Map<String, DynamicResultRow> loadInventoryMap(SaveDataEntity dataEntity) {
        Map<String, DynamicResultRow> kcMap = new HashMap<>();
        if (!STATUS_FINISH.equals(dataEntity.getMomDocumentStatus())) {
            return kcMap;
        }
        List<DynamicResultRow> kcDatas = getBqlExecuter().executeSelectStatement(buildAllKCMXSql(dataEntity.getCkId()));
        for (DynamicResultRow row : kcDatas) {
            kcMap.put(buildKcKey(row), row);
        }
        return kcMap;
    }

    private ModifyChangeDetail buildChildChange(SaveDataChildEntity child, SimpleDateFormat format) throws Exception {
        ModifyChangeDetail childChange = new ModifyChangeDetail(child.getID());
//        childChange.getPropertyChanges().put("Version", new Date());
        childChange.getPropertyChanges().put("MomMaterialId", buildAssociation("MomMaterialId", child.getMomMaterialId()));
        childChange.getPropertyChanges().put("MomGoodsAllocation", buildAssociation("MomGoodsAllocation", child.getMomGoodsAllocation()));
        childChange.getPropertyChanges().put("MomReservoirArea", buildAssociation("MomReservoirArea", child.getMomReservoirArea()));
        childChange.getPropertyChanges().put("MomQuantity", new BigDecimal(child.getMomQuantity()));
        childChange.getPropertyChanges().put("MomGoodsAllocationName", child.getMomGoodsAllocationName());
        childChange.getPropertyChanges().put("MomReservoirAreaName", child.getMomReservoirAreaName());
        childChange.getPropertyChanges().put("MomWorkOrderRemarks", child.getMomWorkOrderRemarks());
        childChange.getPropertyChanges().put("MomInOrOutBoundTime", new Date());
        childChange.getPropertyChanges().put("MomInspectionCode", child.getMomInspectionCode());
        childChange.getPropertyChanges().put("MomPeriodValidity", format.parse(child.getMomPeriodValidity()));
        childChange.getPropertyChanges().put("MomIsSpecialUse", child.getMomIsSpecialUse());
        childChange.getPropertyChanges().put("MomBakingCount", Integer.valueOf(child.getMomBakingCount()));
        childChange.getPropertyChanges().put("MomJobNumber", child.getMomJobNumber());
        childChange.getPropertyChanges().put("MomComponentDrawing", child.getMomComponentDrawing());
        return childChange;
    }

    private void handleInventoryAtomic(SaveDataEntity dataEntity, SaveDataChildEntity child, ModifyChangeDetail childChange,
                                       Map<String, DynamicResultRow> kcMap, IStandardLcp kcMXLcp, SimpleDateFormat format) throws Exception {
        String key = buildKcKey(dataEntity.getCkId(), child);
        DynamicResultRow kcRow = kcMap.get(key);
        BigDecimal qty = new BigDecimal(child.getMomQuantity());

        if (TYPE_RK.equals(dataEntity.getType())) {
            if (kcRow == null) {
                IEntityData newKc = kcMXLcp.retrieveDefault();
                kcMXLcp.modify(buildNewKcChange(newKc.getID(), dataEntity, child, qty, format));
                childChange.getPropertyChanges().put("MomBy9", newKc.getID());
            } else {
                String id = String.valueOf(kcRow.get("ID"));
                executeAtomicInventorySql(id, qty, true);
                childChange.getPropertyChanges().put("MomBy9", id);
            }
        } else {
            if (kcRow == null) throw new Exception("库存不足，物料：" + child.getMomMaterialId());
            String id = String.valueOf(kcRow.get("ID"));
            BigDecimal oldQty = new BigDecimal(String.valueOf(kcRow.get("MOMPHYSICALLNVENTORY")));
            if (oldQty.compareTo(qty) < 0) throw new Exception("库存不足，物料：" + child.getMomMaterialId());
            executeAtomicInventorySql(id, qty, false);
            childChange.getPropertyChanges().put("MomBy9", id);
        }
    }

    private void executeAtomicInventorySql(String id, BigDecimal qty, boolean isAdd) {
        StringBuilder sql = new StringBuilder();
        sql.append(" UPDATE DGMOMPTDGMOMGLLJJCKGLKCMX SET MOMPHYSICALLNVENTORY = MOMPHYSICALLNVENTORY ");
        sql.append(isAdd ? " + " : " - ");
        sql.append(qty).append(" WHERE ID = '").append(id).append("' ");
        getBqlExecuter().executeBqlStatement(sql.toString());
    }

    private ModifyChangeDetail buildNewKcChange(String id, SaveDataEntity dataEntity, SaveDataChildEntity child, BigDecimal qty, SimpleDateFormat format) throws Exception {
        ModifyChangeDetail kcChange = new ModifyChangeDetail(id);
        kcChange.getPropertyChanges().put("MomPhysicallnventory", qty);
        kcChange.getPropertyChanges().put("MomWarehouseId", buildAssociation("MomWarehouseId", dataEntity.getCkId()));
        kcChange.getPropertyChanges().put("MomGoodsAllocationId", buildAssociation("MomGoodsAllocationId", child.getMomGoodsAllocation()));
        kcChange.getPropertyChanges().put("MomReservoirAreaId", buildAssociation("MomReservoirAreaId", child.getMomReservoirArea()));
        kcChange.getPropertyChanges().put("MomMaterialId", buildAssociation("MomMaterialId", child.getMomMaterialId()));
        kcChange.getPropertyChanges().put("MomInspectionCode", child.getMomInspectionCode());
        kcChange.getPropertyChanges().put("MomPeriodValidity", format.parse(child.getMomPeriodValidity()));
        kcChange.getPropertyChanges().put("MomBakingCount", Integer.valueOf(child.getMomBakingCount()));
        kcChange.getPropertyChanges().put("MomIsGrant", child.getMomIsGrant());
        kcChange.getPropertyChanges().put("MomIsSpecialUse", child.getMomIsSpecialUse());
        kcChange.getPropertyChanges().put("MomJobNumber", child.getMomJobNumber());
        kcChange.getPropertyChanges().put("MomPartNo", child.getMomComponentDrawing());
        return kcChange;
    }

    private AssociationInfo buildAssociation(String label, String value) {
        AssociationInfo ass = new AssociationInfo();
        ass.setValue(label, value);
        return ass;
    }

    private void checkChildData(SaveDataChildEntity child) throws Exception {
        if (child == null) throw new Exception("子表数据不能为空");
        if (child.getMomPeriodValidity() == null || EMPTY.equals(child.getMomPeriodValidity())) throw new Exception("有效期不能为空");
        if (child.getMomQuantity() == null || EMPTY.equals(child.getMomQuantity())) throw new Exception("数量不能为空");
    }

    private String buildAllKCMXSql(String ckId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID,MOMWAREHOUSEID,MOMRESERVOIRAREAID,MOMGOODSALLOCATIONID,MOMMATERIALID,");
        sb.append(" MOMBAKINGCOUNT,MOMINSPECTIONCODE,MOMPERIODVALIDITY,MOMPHYSICALLNVENTORY ");
        sb.append(" FROM DGMOMPTDGMOMGLLJJCKGLKCMX WHERE MOMDATASTATE = 0 AND MOMPHYSICALLNVENTORY > 0 ");
        sb.append(" AND MOMWAREHOUSEID = '").append(ckId).append("' ");
        return sb.toString();
    }

    private String buildKcKey(String ckId, SaveDataChildEntity child) {
        return ckId + "_" + child.getMomReservoirArea() + "_" + child.getMomGoodsAllocation() + "_" + child.getMomMaterialId() + "_"
                + child.getMomBakingCount() + "_" + child.getMomInspectionCode() + "_" + child.getMomPeriodValidity().split(" ")[0];
    }

    private String buildKcKey(DynamicResultRow row) {
        return row.get("MOMWAREHOUSEID") + "_" + row.get("MOMRESERVOIRAREAID") + "_" + row.get("MOMGOODSALLOCATIONID") + "_"
                + row.get("MOMMATERIALID") + "_" + row.get("MOMBAKINGCOUNT") + "_" + row.get("MOMINSPECTIONCODE") + "_"
                + row.get("MOMPERIODVALIDITY").toString().split(" ")[0];
    }

    private String generateCode(String beID, String beFieldLabel, IEntityData ljcrkData, String defaultCodeRuleId) {
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        return codeRuleBEAssignService.generate(beID, beFieldLabel, ljcrkData, defaultCodeRuleId);
    }
}
