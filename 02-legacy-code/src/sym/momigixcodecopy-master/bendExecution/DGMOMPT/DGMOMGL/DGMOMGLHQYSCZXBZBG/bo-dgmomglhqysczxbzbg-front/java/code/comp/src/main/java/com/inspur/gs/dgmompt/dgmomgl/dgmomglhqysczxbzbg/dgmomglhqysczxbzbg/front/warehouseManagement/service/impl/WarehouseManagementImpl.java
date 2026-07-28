package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.ReturnInfo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.dto.WarehouseManagementDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.dto.WarehouseManagementMXDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.warehouseManagement.service.WarehouseManagementService;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author sym
 * @Date 2023:12:20 11:27:23
 **/
@Service
public class WarehouseManagementImpl implements WarehouseManagementService {
    /**
     * 接收仓储数据
     *
     * @param jsonObject
     * @return
     */
    @Override
    public JSONObject receivingWarehouseData(JSONObject jsonObject) throws ParseException {
        JSONObject JS = new JSONObject();
        JS.put("info", "数据推送成功!");
        JS.put("code", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ccglLcp = iLcpFactory.createLcpByBEId("373b2591-dba2-4af5-88ab-cd1d88a8b94f");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            JSONArray header = jsonObject.getJSONArray("header");
            for (int i = 0; i < header.size(); i++) {
                JSONObject data = header.getJSONObject(i);
                WarehouseManagementDto warehouseManagementDto = JSON.parseObject(String.valueOf(data), WarehouseManagementDto.class);
                EntityFilter ccglFilter = new EntityFilter();
                FilterCondition xbkCondition1 = new FilterCondition(0, "OrderNO", ExpressCompareType.Equal, warehouseManagementDto.getOrderNo(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
                ccglFilter.addFilterCondition(xbkCondition1);
                List<IEntityData> query = ccglLcp.query(ccglFilter);
                if (!CollectionUtils.isEmpty(query)) {
                    continue;
                }
                IEntityData ccMainData = ccglLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(ccMainData.getID());
                mainChange.getPropertyChanges().put("OrderNO",warehouseManagementDto.getOrderNo());
                mainChange.getPropertyChanges().put("CustomerId",warehouseManagementDto.getCustomerId());
                mainChange.getPropertyChanges().put("WareHouseID",warehouseManagementDto.getWarehouseId());
                if (!CollectionUtils.isEmpty(warehouseManagementDto.getDetails())){
                    for (WarehouseManagementMXDto child : warehouseManagementDto.getDetails()){
                        ArrayList<String> childCode = new ArrayList<>();
                        childCode.add("DGMOMGLHQYSCZXCCGLMX");
                        ArrayList<String> mainId = new ArrayList<>();
                        mainId.add(ccMainData.getID());
                        IEntityData childData = ccglLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                        childChange.getPropertyChanges().put("OrderNo",child.getOrderNo());
                        childChange.getPropertyChanges().put("OrderLineNo",child.getOrderLineNo());
                        childChange.getPropertyChanges().put("SAPOrderNo",child.getSapOrderNo());
                        childChange.getPropertyChanges().put("SAPOrderLineNo",child.getSapOrderLineNo());
                        String shipTime = child.getShipTime();
                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        Date parse = format.parse(shipTime);
                        childChange.getPropertyChanges().put("ShipTime",parse);
                        childChange.getPropertyChanges().put("Lgort",child.getLgort());
                        childChange.getPropertyChanges().put("SKU",child.getSku());
                        childChange.getPropertyChanges().put("SKUDescr",child.getSkuDescr());
                        childChange.getPropertyChanges().put("QCNo",child.getQcNo());
                        childChange.getPropertyChanges().put("SAPBatch",child.getSapBatch());
                        childChange.getPropertyChanges().put("BatchNo",child.getBatchNo());
                        childChange.getPropertyChanges().put("PipeNo",child.getPipeNo());
                        childChange.getPropertyChanges().put("ConsumeBranch",child.getConsumeBranch());
                        childChange.getPropertyChanges().put("VehicleNo",child.getVehicleNo());
                        if (child.getBranchQty() != null){
                            childChange.getPropertyChanges().put("BranchQty",child.getBranchQty().toString());
                        }
                        if (child.getLength() != null){
                            childChange.getPropertyChanges().put("Length",child.getLength().toString());
                        }
                        if (child.getWidth() != null){
                            childChange.getPropertyChanges().put("Width",child.getWidth().toString());
                        }
                        if (child.getThickness() != null){
                            childChange.getPropertyChanges().put("ThickNess",child.getThickness().toString());
                        }
                        if (child.getWeight() != null){
                            childChange.getPropertyChanges().put("Weight",child.getWeight().toString());
                        }
                        childChange.getPropertyChanges().put("JobNumber",child.getJobNo());
                        childChange.getPropertyChanges().put("FIGURENo",child.getFigureNo());
                        childChange.getPropertyChanges().put("ConsumeWho",child.getConsumeWho());
                        childChange.getPropertyChanges().put("KeepWho",child.getKeepWho());
                        childChange.getPropertyChanges().put("PreparerWho",child.getPreparerWho());
                        childChange.getPropertyChanges().put("SupplierName",child.getUdf01());
                        childChange.getPropertyChanges().put("PackageNumber",child.getUdf02());
                        childChange.getPropertyChanges().put("Manufacturer",child.getUdf03());
                        childChange.getPropertyChanges().put("WeldValidity",child.getUdf04());
                        childChange.getPropertyChanges().put("Dedicated",child.getZylxx());
                        mainChange.addChildChangeSet("DGMOMGLHQYSCZXCCGLMX", childChange);
                        ccglLcp.modify(mainChange);
                    }
                }
            }
            ccglLcp.save();
            tran.commit();
        }catch (Exception e){
            tran.rollback();
            JS.put("info", e.getLocalizedMessage());
            JS.put("code", 500);
        }finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }
}
