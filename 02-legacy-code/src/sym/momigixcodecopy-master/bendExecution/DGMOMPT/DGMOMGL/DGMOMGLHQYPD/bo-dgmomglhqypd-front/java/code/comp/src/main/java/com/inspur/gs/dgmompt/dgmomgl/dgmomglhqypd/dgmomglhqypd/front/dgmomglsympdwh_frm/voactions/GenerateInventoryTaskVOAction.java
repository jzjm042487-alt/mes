package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglsympdwh_frm.voactions;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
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
 * 生成盘点任务明细
 */
public class GenerateInventoryTaskVOAction extends AbstractFSAction<VoidActionResult> {

    //主表id
    private String id;
    //库存明细id
    private String inventoryMxId;

    public GenerateInventoryTaskVOAction(String id, String inventoryMxId) {

        this.id = id;
        this.inventoryMxId = inventoryMxId;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (this.bqlExecuter == null)
            this.bqlExecuter = (IBqlExecuter) BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        return this.bqlExecuter;
    }

    @Override
    public void execute() {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        IEntityData data = this.getLcp().retrieve(id).getData();
        if (data == null) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "盘点id不正确!", null,
                    ExceptionLevel.Warning, true);
        }
        //仓库id  帮助
        if (((AssociationInfo) data.getValue("MomWareHouseId")).getValue("MomWareHouseId") == null) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "仓库id不能为空!", null,
                    ExceptionLevel.Warning, true);
        }
        String momWareHouseId = ((AssociationInfo) data.getValue("MomWareHouseId")).getValue("MomWareHouseId").toString();
        //库区id
        String momReservoirAreaId = "";
        if (((AssociationInfo) data.getValue("MomReservoirArea")).getValue("MomReservoirArea") != null) {
            momReservoirAreaId = ((AssociationInfo) data.getValue("MomReservoirArea")).getValue("MomReservoirArea").toString();
        }
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //直接走保存
            if (inventoryMxId != null && !"".equals(inventoryMxId)) {
                String sql = " SELECT\n" +
                        "    count(1)  COUNT\n" +
                        " FROM DGMOMPTDGMOMGLSYMPDMX m\n" +
                        " LEFT JOIN DGMOMPTDGMOMGLSYMPD p ON p.ID = m.PARENTID\n" +
                        " WHERE p.MOMINVENTORYSTATE != '2'\n" +
                        " AND m.MOMINVENTORYDETAILSID = '" + inventoryMxId + "' ";
                String momPhysicallnventory = inventoryLcp.retrieve(inventoryMxId).getData().getValue("MomPhysicallnventory").toString();
                Object o = getBqlExecuter().executeScalar(sql);
                int count = Integer.parseInt(o.toString());
                if (count > 0) {
                    throw new Exception("盘点任务已存在，请先结束！");
                }
                ModifyChangeDetail PDChange = new ModifyChangeDetail(id);
                AssociationInfo kqAss = new AssociationInfo();
                kqAss.setValue("MomReservoirArea", momReservoirAreaId);
                PDChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                //批量新增盘点明细表数据
                ArrayList<String> childCode = new ArrayList<>();
                childCode.add("DGMOMGLSYMPDMX");
                ArrayList<String> mainId = new ArrayList<>();
                mainId.add(id);
                IEntityData PDMXData = this.getLcp().retrieveDefaultChild(childCode, mainId);
                ModifyChangeDetail childChange = new ModifyChangeDetail(PDMXData.getID());
                //库存明细id
                AssociationInfo inventoryAssociationInfo = new AssociationInfo();
                inventoryAssociationInfo.setValue("MomInventoryDetailsId", inventoryMxId);
                childChange.getPropertyChanges().put("MomInventoryDetailsId", inventoryAssociationInfo);
                childChange.getPropertyChanges().put("MomPhysicalInventory", new BigDecimal(momPhysicallnventory));
                childChange.getPropertyChanges().put("MomInventoryNumber", null);
                PDChange.addChildChangeSet("DGMOMGLSYMPDMX", childChange);
                this.getLcp().modify(PDChange);
            } else {
                EntityFilter filter = new EntityFilter();
                ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
                FilterCondition condition = new FilterCondition(0, "MomWarehouseId", ExpressCompareType.Equal, momWareHouseId, 0, ExpressRelationType.And, ExpressValueType.Value);
                list.add(condition);
                if (momReservoirAreaId != null && !"".equals(momReservoirAreaId)) {
                    FilterCondition condition1 = new FilterCondition(0, "MomReservoirAreaId", ExpressCompareType.Equal, momReservoirAreaId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                    list.add(condition1);
                    filter.setFilterConditions(list);
                }
                filter.setFilterConditions(list);
                if (filter.getFilterConditions().size() > 0) {
                    filter.getFilterConditions().get(filter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
                }
                List<IEntityData> query = inventoryLcp.query(filter);
                List<String> inventoryIds = new ArrayList<>();
                String str = "";
                if (query.size() != 0) {
                    for (IEntityData inventoryData : query) {
                        inventoryIds.add(inventoryData.getID() + "/" + inventoryData.getValue("MomPhysicallnventory"));
                        str = str + "'" + inventoryData.getID() + "'" + ",";
                    }
                    String sql = " SELECT\n" +
                            "    count(1)  COUNT\n" +
                            " FROM DGMOMPTDGMOMGLSYMPDMX m\n" +
                            " LEFT JOIN DGMOMPTDGMOMGLSYMPD p ON p.ID = m.PARENTID\n" +
                            " WHERE p.MOMINVENTORYSTATE != '2'\n" +
                            " AND m.MOMINVENTORYDETAILSID IN ( " + str.substring(0, str.length() - 1) + ") ";
                    getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                    Object o = getBqlExecuter().executeScalar(sql);
                    int count = Integer.parseInt(o.toString());
                    if (count > 0) {
                        throw new Exception("盘点任务已存在，请先结束！");
                    }
                    ModifyChangeDetail PDChange = new ModifyChangeDetail(id);
                    AssociationInfo kqAss = new AssociationInfo();
                    kqAss.setValue("MomReservoirArea", momReservoirAreaId);
                    PDChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                    //批量新增盘点明细表数据
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("DGMOMGLSYMPDMX");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(id);
                    for (String inventoryId : inventoryIds) {
                        IEntityData PDMXData = this.getLcp().retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(PDMXData.getID());
                        //库存明细id
                        AssociationInfo inventoryAssociationInfo = new AssociationInfo();
                        inventoryAssociationInfo.setValue("MomInventoryDetailsId", inventoryId.split("/")[0]);
                        childChange.getPropertyChanges().put("MomInventoryDetailsId", inventoryAssociationInfo);
                        childChange.getPropertyChanges().put("MomPhysicalInventory", new BigDecimal(inventoryId.split("/")[1].toString()));
                        PDChange.addChildChangeSet("DGMOMGLSYMPDMX", childChange);
                        this.getLcp().modify(PDChange);
                    }
                }
            }
            this.getLcp().save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "保存失败！" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        } finally {
            String url = "http://localhost:5200/api/dgmompt/dgmomgl/v1.0/inOrOutBound/insertMenuQty/PDRW/1";
            String str = HttpRequest
                    .get(url)
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
                    .header("Accept-Language", "zh-CHS")
                    .header("X-ECC-Current-Tenant", "921184")
                    .header("Connection", "keep-alive")
                    .header("Accept-Encoding", "gzip,deflate,br")
                    .header("Accept", "*/*")
                    .execute()
                    .body();
        }
    }
}
