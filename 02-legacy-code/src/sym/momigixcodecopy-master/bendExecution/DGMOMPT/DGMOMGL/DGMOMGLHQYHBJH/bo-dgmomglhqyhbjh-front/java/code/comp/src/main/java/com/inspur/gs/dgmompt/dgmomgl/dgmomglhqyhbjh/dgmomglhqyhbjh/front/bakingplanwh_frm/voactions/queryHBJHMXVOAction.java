package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import cn.hutool.core.lang.Assert;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IValuesContainer;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 根据仓库id，模板id查询烘焙计划明细
 */
public class queryHBJHMXVOAction extends AbstractFSAction<ArrayList<String>> {

    private String ckId;
    private String templateId;
    private String mainId;

    public queryHBJHMXVOAction(String ckId, String templateId, String mainId) {

        this.ckId = ckId;
        this.templateId = templateId;
        this.mainId = mainId;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        List<String> refIds = Arrays.asList("90cd86d6-dcc5-4907-b058-4cd940443de7", "e64dc412-7970-4a23-9b98-f7f30e63c036");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //烘焙模板beId
        IStandardLcp HBJHMBLcp = iLcpFactory.createLcpByBEId("80ed7051-a32a-4545-a0c7-ee5d0d9818fd");
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //定义filter
        EntityFilter filter = new EntityFilter();
        //过滤条件数组
        ArrayList<FilterCondition> list = new ArrayList<>();
        //组织过滤条件
        FilterCondition filterCondition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, templateId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(filterCondition);
        filter.addFilterConditions(list);
        List<IEntityData> hbjhmbmx = HBJHMBLcp.query("DGMOMGLHQYHBJHMBMX", filter);
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(mainId);
        if (!hbjhmbmx.isEmpty()) {
            for (IEntityData data : hbjhmbmx) {
                String wlId = ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId").toString();
                EntityFilter entityFilter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, ckId, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition1 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition2 = new FilterCondition(0, "MomMaterialId", ExpressCompareType.Equal, wlId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                entityFilter.addFilterCondition(condition);
                entityFilter.addFilterCondition(condition1);
                entityFilter.addFilterCondition(condition2);
                List<IEntityData> query = inventoryLcp.query(entityFilter);
                BigDecimal sum = BigDecimal.ZERO;
                BigDecimal momPhysicalInventory = BigDecimal.ZERO;
                if (!query.isEmpty()) {
                    for (IEntityData data1 : query) {
                        sum = sum.add((BigDecimal) data1.getValue("MomAvailableStock") == null ? BigDecimal.ZERO : (BigDecimal) data1.getValue("MomAvailableStock"));
                        momPhysicalInventory = momPhysicalInventory.add((BigDecimal) data1.getValue("MomPhysicallnventory"));
                    }
                }
                if (momPhysicalInventory.compareTo(BigDecimal.ZERO) <= 0) {
                    continue;
                }

                String sql = getSql(ckId, wlId);
                getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                Object o = getBqlExecuter().executeScalar(sql, refIds);
                String MomBakedInventory = "0";
                if (o != null) {
                    MomBakedInventory = o.toString();
                }
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMGLHQYHBJHMX");
                ArrayList<String> mainIds = new ArrayList<>();
                mainIds.add(mainId);
                IEntityData newDate = this.getLcp().retrieveDefaultChild(nodeCodes, mainIds);
                String res = momPhysicalInventory.subtract(MomBakedInventory == null ? BigDecimal.ZERO : new BigDecimal(MomBakedInventory)) + "/" + MomBakedInventory;
                ModifyChangeDetail childChange = new ModifyChangeDetail(newDate.getID());
                AssociationInfo wl = new AssociationInfo();
                wl.setValue("MomMaterialID", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId"));
                wl.setValue("MomMaterialID_ID", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId"));
                wl.setValue("MomMaterialID_MomMaterialCode", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId_MomMaterialCode"));
                wl.setValue("MomMaterialID_MomMaterialName", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId_MomMaterialName"));
                wl.setValue("MomMaterialID_MomMark", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId_MomMark"));
                wl.setValue("MomMaterialID_MomSpecifications", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId_MomSpecifications"));
                wl.setValue("MomMaterialID_MomUnit", ((AssociationInfo) data.getValue("MomMaterialId")).getValue("MomMaterialId_MomUnit"));
                childChange.getPropertyChanges().put("MomMaterialID", wl);
                childChange.getPropertyChanges().put("MomBy", res);
                BigDecimal SafetyStock = new BigDecimal(data.getValue("MomSafetyStock") == null ? "0" : data.getValue("MomSafetyStock").toString());
                childChange.getPropertyChanges().put("MomNumber", SafetyStock);
//                childChange.getPropertyChanges().put("MomNumber", Integer.valueOf(data.getValue("MomSafetyStock") == null ? "0" : data.getValue("MomSafetyStock").toString()));
//                int a = Integer.parseInt(data.getValue("MomSafetyStock").toString()) - Integer.parseInt(MomBakedInventory);
                childChange.getPropertyChanges().put("MomNetRequirement", String.valueOf(SafetyStock.subtract(new BigDecimal(MomBakedInventory))));
                changeDetail.addChildChangeSet("DGMOMGLHQYHBJHMX", childChange);
                this.getLcp().modify(changeDetail);
            }
        }
    }

    private String getSql(String ckid, String wlId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " SUM( k.MOMPHYSICALLNVENTORY ) COUNT " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX k " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX q ON k.MOMRESERVOIRAREAID = q.ID  " +
                "WHERE " +
                " k.MOMDATASTATE = 0 " +
                " AND q.MOMRESERVOIRAREATYPE = 1 ");
        if (ckid != null && !"".equals(ckid)) {
            sb.append(" AND k.MOMWAREHOUSEID = '" + ckid + "' ");
        }
        if (wlId != null && !"".equals(wlId)) {
            sb.append(" AND k.MOMMATERIALID = '" + wlId + "' ");
        }
        return sb.toString();
    }
}
