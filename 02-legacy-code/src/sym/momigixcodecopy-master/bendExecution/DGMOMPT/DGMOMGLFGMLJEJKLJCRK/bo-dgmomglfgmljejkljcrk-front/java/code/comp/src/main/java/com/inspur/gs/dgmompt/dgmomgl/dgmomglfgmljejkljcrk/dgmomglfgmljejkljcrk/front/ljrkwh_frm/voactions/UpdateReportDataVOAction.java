package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljrkwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.common.CommonMethod;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import net.bytebuddy.implementation.bytecode.Throw;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 入库更新报表数据
 */
public class UpdateReportDataVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;

    public UpdateReportDataVOAction(String mainId) {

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
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        EntityFilter filter = new EntityFilter();
        FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        filter.addFilterCondition(condition);
        //本次新增的明细表数据
        List<IEntityData> partsMXs = this.getLcp().query("DGMOMLJCRKMXSYM", filter);
        //本次新增的主表数据
        IEntityData mainData = getLcp().retrieve(mainId).getData();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        //仓库id
        String momWarehouseId = "";
        if (((AssociationInfo) mainData.getValue("MomWarehouseId")).getValue("MomWarehouseId") != null) {
            momWarehouseId = ((AssociationInfo) mainData.getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
        }
        //生产计划id
        String momProductionPlan = "";
        if (((AssociationInfo) mainData.getValue("MomProductionPlan")).getValue("MomProductionPlan") != null) {
            momProductionPlan = ((AssociationInfo) mainData.getValue("MomProductionPlan")).getValue("MomProductionPlan").toString();
        }
        String momJobNumber = (String) mainData.getValue("MomJobNumber");
        String momPartDrawingNo = (String) mainData.getValue("MomPartDrawingNo");
        ModifyChangeDetail ljMainChange = new ModifyChangeDetail(mainId);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (partsMXs.size() > 0) {
                for (IEntityData mx : partsMXs) {
                    String momBJGUID = (String) mx.getValue("MomBJGUID");
                    String momMaterialCode = (String) mx.getValue("MomMaterialCode");
                    //零件清单实体
                    String momPartList = "";
                    if (((AssociationInfo) mx.getValue("MomPartList")).getValue("MomPartList") != null) {
                        momPartList = ((AssociationInfo) mx.getValue("MomPartList")).getValue("MomPartList").toString();
                    }
                    String sql = " SELECT MOMCOMPONENTID " +
                            " FROM DGMOMPTDGFGMBOM " +
                            " WHERE MOMDATASTATE = 0 " +
                            "  AND MOMCOMPONENTGID = '" + momPartList + "' ";
                    Object momMaterialId = getBqlExecuter().executeScalar(sql);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(mx.getID());
                    childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());

                    //库区
                    String momReservoirArea = "";
                    if (((AssociationInfo) mx.getValue("MomReservoirArea")).getValue("MomReservoirArea") != null) {
                        momReservoirArea = ((AssociationInfo) mx.getValue("MomReservoirArea")).getValue("MomReservoirArea").toString();
                    }
                    //货位
                    String momGoodsAllocation = "";
                    if (((AssociationInfo) mx.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation") != null) {
                        momGoodsAllocation = ((AssociationInfo) mx.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation").toString();
                    }
                    //箱号
                    String momBoxNo = "";
                    if (mx.getValue("MomBoxNo") != null) {
                        momBoxNo = mx.getValue("MomBoxNo").toString();
                    }
                    //入库数量
                    BigDecimal momNumber = BigDecimal.ZERO;
                    if (mx.getValue("MomNumber") != null) {
                        momNumber = new BigDecimal(mx.getValue("MomNumber").toString());
                    }
                    String queryBBDataSql = new CommonMethod().queryBBDataSql(momWarehouseId, momProductionPlan, momPartList, momReservoirArea, momGoodsAllocation, momBoxNo);
                    List<DynamicResultRow> BBDatas = getBqlExecuter().executeSelectStatement(queryBBDataSql);
                    if (BBDatas.size() > 0){
                        DynamicResultRow dynamicResultRow = BBDatas.get(0);
                        Object ID = dynamicResultRow.get("ID");
                        Object CurrentInventory = dynamicResultRow.get("CurrentInventory");
                        ModifyChangeDetail mainChange = new ModifyChangeDetail(ID.toString());
                        mainChange.getPropertyChanges().put("CurrentInventory", momNumber.add(new BigDecimal(CurrentInventory.toString())));
                        BBLcp.modify(mainChange);
                        BBLcp.save();
                        childChange.getPropertyChanges().put("MomBBID",ID.toString());
                    }
                    else {
                        IEntityData newBBData = BBLcp.retrieveDefault();
                        ModifyChangeDetail mainChange = new ModifyChangeDetail(newBBData.getID());
                        //仓库id
                        AssociationInfo WarehouseIdAssociationInfo = new AssociationInfo();
                        WarehouseIdAssociationInfo.setValue("MomWarehouseId", momWarehouseId);
                        mainChange.getPropertyChanges().put("MomWarehouseId", WarehouseIdAssociationInfo);
                        //生产计划id
                        AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                        ProductionPlanAssociationInfo.setValue("MomProductionPlan", momProductionPlan);
                        mainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                        //零件清单实体
                        AssociationInfo PartListAssociationInfo = new AssociationInfo();
                        PartListAssociationInfo.setValue("MomPartList", momPartList);
                        mainChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                        //库区
                        AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                        ReservoirAreaAssociationInfo.setValue("MomReservoirArea", momReservoirArea);
                        mainChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                        //货位
                        AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                        GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", momGoodsAllocation);
                        mainChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                        //箱号
                        mainChange.getPropertyChanges().put("MomBoxNo", momBoxNo);
                        mainChange.getPropertyChanges().put("MomJobNumber", momJobNumber);
                        mainChange.getPropertyChanges().put("MomPartDrawingNo", momPartDrawingNo);
                        mainChange.getPropertyChanges().put("MomBJGUID", momBJGUID);
                        mainChange.getPropertyChanges().put("MomMaterialId", momMaterialId);
                        mainChange.getPropertyChanges().put("MomMaterialCode", momMaterialCode);
                        //当前库存
                        mainChange.getPropertyChanges().put("CurrentInventory", momNumber);
                        BBLcp.modify(mainChange);
                        childChange.getPropertyChanges().put("MomBBID",newBBData.getID());
                    }
                    ljMainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                    this.getLcp().modify(ljMainChange);
                }

            }
            BBLcp.save();
            this.getLcp().save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "更新报表失败！" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
