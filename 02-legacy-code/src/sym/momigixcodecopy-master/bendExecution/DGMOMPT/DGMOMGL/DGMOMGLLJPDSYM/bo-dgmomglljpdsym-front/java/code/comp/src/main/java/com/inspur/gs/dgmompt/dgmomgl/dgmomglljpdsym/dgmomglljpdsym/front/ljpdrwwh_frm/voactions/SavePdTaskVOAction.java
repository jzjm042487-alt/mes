package com.inspur.gs.dgmompt.dgmomgl.dgmomglljpdsym.dgmomglljpdsym.front.ljpdrwwh_frm.voactions;

import com.inspur.edp.bef.api.exceptions.BizMessageException;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.api.message.IBizMessage;
import com.inspur.edp.cef.api.message.MessageLevel;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class SavePdTaskVOAction extends AbstractFSAction<VoidActionResult> {

    private String pdCode;
    private String ckId;
    private String kqId;
    private String hwId;
    private String partId;
    private String ryId;
    private String mainId;

    public SavePdTaskVOAction(String pdCode, String ckId, String kqId, String hwId, String partId, String ryId,String mainId) {

        this.pdCode = pdCode;
        this.ckId = ckId;
        this.kqId = kqId;
        this.hwId = hwId;
        this.partId = partId;
        this.ryId = ryId;
        this.mainId = mainId;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public void execute() {
        //拼装过滤条件
        EntityFilter filter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        FilterCondition filterCondition1 = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition filterCondition2 = new FilterCondition(0, "MomInventoryState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Or, ExpressValueType.Value);
        FilterCondition filterCondition3 = new FilterCondition(0, "MomInventoryState", ExpressCompareType.Equal, "1", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filterConditions.add(filterCondition1);
        filterConditions.add(filterCondition2);
        filterConditions.add(filterCondition3);
        filter.addFilterConditions(filterConditions);
        List<IEntityData> query = this.getLcp().query(filter);
        if (query.size() > 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "此仓库下还有未盘点完成任务，请盘点完成再新增！", null,
                    ExceptionLevel.Warning, true);
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            AssociationInfo ckAss = new AssociationInfo();
            ckAss.setValue("MomWarehouseId", ckId);
            mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
            AssociationInfo kqAss = new AssociationInfo();
            kqAss.setValue("MomReservoirArea", kqId);
            mainChange.getPropertyChanges().put("MomReservoirArea", kqAss);
            AssociationInfo hwAss = new AssociationInfo();
            hwAss.setValue("MomGoodsAllocation", hwId);
            mainChange.getPropertyChanges().put("MomGoodsAllocation", hwAss);
            AssociationInfo ryAss = new AssociationInfo();
            ryAss.setValue("MomEmployee", ryId);
            mainChange.getPropertyChanges().put("MomEmployee", ryAss);
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMGLSYMLJPDMX");
            ArrayList<String> list = new ArrayList<>();
            list.add(mainId);
            String queryBBByConditionSql = queryBBByConditions(ckId, kqId, hwId, partId);
            List<DynamicResultRow> bbDatas = getBqlExecuter().executeSelectStatement(queryBBByConditionSql);
            mainChange.getPropertyChanges().put("InventoryProgress", "0/"+(bbDatas.size() ==0 ? "0": String.valueOf(bbDatas.size())));
            if (bbDatas.size() > 0) {
                for (DynamicResultRow data : bbDatas) {
                    IEntityData newChildData = getLcp().retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(newChildData.getID());
                    AssociationInfo partAss = new AssociationInfo();
                    partAss.setValue("MomPartId", data.get("MomPartList"));
                    childChange.getPropertyChanges().put("MomPartId", partAss);
                    AssociationInfo bbAss = new AssociationInfo();
                    bbAss.setValue("MomBBId", data.get("ID"));
                    childChange.getPropertyChanges().put("MomBBId", bbAss);
                    mainChange.addChildChangeSet("DGMOMGLSYMLJPDMX", childChange);
                    getLcp().modify(mainChange);
                }
            }
            getLcp().save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
        }
    }

    private String queryBBByConditions(String ckId, String kqId, String hwId, String partId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID, " +
                "       MOMPARTLIST " +
                "FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
                "WHERE MOMDATASTATE = 0 " +
                "  AND MOMWAREHOUSEID = '" + ckId + "' ");
        if (!StringUtils.isEmpty(kqId)) {
            sb.append("  AND MOMRESERVOIRAREA = '" + kqId + "' ");
        }
        if (!StringUtils.isEmpty(hwId)) {
            sb.append("  AND MOMGOODSALLOCATION = '" + hwId + "' ");
        }
        if (!StringUtils.isEmpty(partId)) {
            sb.append("  AND MOMPARTLIST = '" + partId + "' ");
        }
        return sb.toString();
    }
}
