package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipmentnew.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import javax.persistence.EntityManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Filter;

public class WorkReportRecordsQueryVOAction extends AbstractQueryAction {

    public WorkReportRecordsQueryVOAction(QueryContext context) {
        super(context);
    }

    @Override
    public void execute() {
        //==============================================================================================
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);

        EntityFilter filter = getQueryContext().getFilter();
        ArrayList<FilterCondition> filterConditions = filter.getFilterConditions();
        String MomEndTime = "";
        String LineId = "";
        if (filterConditions.size() > 0) {
            for (int i = 0; i < filterConditions.size(); i++) {
                if (filterConditions.get(i).getFilterField().toString().equals("MomEndTime")) {
                    MomEndTime = filterConditions.get(i).getValue();
                } else if (filterConditions.get(i).getFilterField().toString().equals("MomProductionLine")) {
                    LineId = filterConditions.get(i).getValue();
                }
            }
        }
        //派工单表的beId
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
        //派工单明细beID
        IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId("018220d8-3684-4e02-bc85-8b0043938394");
        //产线beID
        IStandardLcp productionLineLcp = iLcpFactory.createLcpByBEId("a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab");
        //报工记录表beId
        IStandardLcp reportWorkRecordLcp = iLcpFactory.createLcpByBEId("35509577-8acd-4b36-a08d-6bbe939b66a9");
        //查询是未同步状态的报工记录
        EntityFilter reportWorkRecordFilter = new EntityFilter();
        FilterCondition reportWorkRecordCondition = new FilterCondition(0, "MomSynchronizationStatus", ExpressCompareType.Equal, "1", 0, ExpressRelationType.And, ExpressValueType.Value);
        reportWorkRecordFilter.addFilterCondition(reportWorkRecordCondition);
        if (!"".equals(MomEndTime)) {
            FilterCondition reportWorkRecordCondition1 = new FilterCondition(0, "MomEndTime", ExpressCompareType.GreaterOrEqual, MomEndTime, 0, ExpressRelationType.And, ExpressValueType.Value);
            reportWorkRecordFilter.addFilterCondition(reportWorkRecordCondition1);
        }
        if (!"".equals(LineId)) {
            FilterCondition reportWorkRecordCondition2 = new FilterCondition(0, "MomProductionLine", ExpressCompareType.Equal, LineId, 0, ExpressRelationType.And, ExpressValueType.Value);
            reportWorkRecordFilter.addFilterCondition(reportWorkRecordCondition2);
        }
        reportWorkRecordFilter.getFilterConditions().get(reportWorkRecordFilter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
        List<IEntityData> reportWorkRecordDataList = reportWorkRecordLcp.query(reportWorkRecordFilter);
        ArrayList<IEntityData> result = new ArrayList<IEntityData>();
        //拼接每一个报工记录数据
        for (IEntityData reportWorkRecordData : reportWorkRecordDataList) {
            //创建映射数据结构
            IEntityData engineRootData = getContext().getBffManager().createData();
            //产线数据
            IEntityData productionLineData = null;
            //产线相关数据========================================================================================================================================
            if (((AssociationInfo) reportWorkRecordData.getValue("MomProductionLine")).getValue("MomProductionLine_ID").toString() == null) {
                productionLineData = productionLineLcp.retrieveDefault();
            } else {
                //产线数据
                productionLineData = productionLineLcp.retrieve(((AssociationInfo) reportWorkRecordData.getValue("MomProductionLine")).getValue("MomProductionLine_ID").toString()).getData();
            }
			/*//工作中心id
			String momWorkCenterID = ((AssociationInfo) productionLineData.getValue("MomWorkCenterName")).getValue("MomWorkCenterName").toString();
			//工作中心
			IStandardLcp workCenterLcp = iLcpFactory.createLcpByBEId("44ba1714-b5c2-4218-8f5c-c875f4ac0768");
			IEntityData workCenterData = workCenterLcp.retrieve(momWorkCenterID).getData();
			//关联工厂
			String associatedFactory = ((AssociationInfo) workCenterData.getValue("MomAssociatedFactory")).getValue("MomAssociatedFactory_MomFactoryName").toString();
			//关联厂区
			String associatedPlant = ((AssociationInfo) workCenterData.getValue("MomAssociatedPlant")).getValue("MomAssociatedPlant_MomPlantName").toString();
			//关联区域
			String associatedArea = ((AssociationInfo) workCenterData.getValue("MomMomAssociatedArea")).getValue("MomMomAssociatedArea_MomAreaName").toString();
			//工作中心
			String momWorkCenterName = workCenterData.getValue("MomWorkCenterName").toString();
			//产线编号
			String momLineCode = productionLineData.getValue("MomLineCode").toString();
			//产线信息
			String productionLineInfo = associatedFactory + "/" + associatedPlant + "/" + associatedArea + "/" + momWorkCenterName + "/" + momLineName;*/
            //产线名称
            String momLineName = productionLineData.getValue("MomLineName").toString();
            //零件分批订单id
            String componentBatchId = ((AssociationInfo) reportWorkRecordData.getValue("MomPartOrder")).getValue("MomPartOrder_ID").toString();
           /* EntityFilter entityFilter = new EntityFilter();
            //排序条件
            ArrayList<SortCondition> sortConditions = new ArrayList<>();
            SortCondition sortCondition = new SortCondition("processSerialNumber", SortType.Asc);
            sortConditions.add(sortCondition);
            FilterCondition condition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.Equal, componentBatchId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            entityFilter.addSortConditions(sortConditions);
            //一个零件分批表数据对应的派工单的数据
            List<IEntityData> dispatcherOrder = dispatcherOrderLcp.query(entityFilter);
            List<String> dispatcherOrderIds = new ArrayList<>();
            StringBuilder executeProcesss = new StringBuilder();
            if (dispatcherOrder.size() != 0) {
                for (int i = 0; i < dispatcherOrder.size(); i++) {
                    dispatcherOrderIds.add(dispatcherOrder.get(i).getValue("ID").toString());
                    if (i == dispatcherOrder.size() - 1) {
                        if (dispatcherOrder.get(i).getValue("processName") != null) {
                            executeProcesss.append(dispatcherOrder.get(i).getValue("processName").toString());
                        }
                    } else {
                        if (dispatcherOrder.get(i).getValue("processName") != null) {
                            executeProcesss.append(dispatcherOrder.get(i).getValue("processName").toString() + ",");
                        }
                    }
                }
            }*/

            EntityManager manager = SpringBeanUtils.getBean(EntityManager.class);
            String processNamesSql = "SELECT m.ID,m.PROCESSNAME,m.QTY,m.BATCHNO FROM DGMOMPTDISPATCHORDER m WHERE m.BATCHCOMPONENTORDERID = '"+componentBatchId+"'" +
                    "order BY to_number(PROCESSSERIALNUMBER) asc ";
            List dispatcherOrder = manager.createNativeQuery(processNamesSql).getResultList();
            StringBuilder executeProcesss = new StringBuilder();
            List<String> dispatcherOrderIds = new ArrayList<>();
            if (dispatcherOrder.size() != 0) {
                for (int i = 0; i < dispatcherOrder.size(); i++) {
                    dispatcherOrderIds.add(((Object[])dispatcherOrder.get(i))[0].toString());
                    if (i == dispatcherOrder.size() - 1) {
                        executeProcesss.append(((Object[])dispatcherOrder.get(i))[1].toString());
                    } else {
                        executeProcesss.append(((Object[])dispatcherOrder.get(i))[1].toString() + ",");
                    }
                }
            }

            //执行工序
            engineRootData.setValue("executeProcess", executeProcesss);
            //设备报工数量
            engineRootData.setValue("MomReportingEquipment", reportWorkRecordData.getValue("MomReportingEquipment"));
            //实际报工
            engineRootData.setValue("MomCompletedQuantNo", reportWorkRecordData.getValue("MomCompletedQuantNo"));
            //同步状态
            engineRootData.setValue("MomSynchronizationStatus", reportWorkRecordData.getValue("MomSynchronizationStatus"));
            //失败原因
            engineRootData.setValue("MomFailureReason", reportWorkRecordData.getValue("MomFailureReason"));
            EntityFilter reportWorkRecordMXFilter = new EntityFilter();
            FilterCondition reportWorkRecordMXCondition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, reportWorkRecordData.getID(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
            reportWorkRecordMXFilter.addFilterCondition(reportWorkRecordMXCondition);
            List<IEntityData> reportWorkRecordMXData = reportWorkRecordLcp.query("DGMOMHQYBZBGDMX", reportWorkRecordMXFilter);
            if (reportWorkRecordMXData.size() != 0) {
                //报工人
                engineRootData.setValue("MomPeportingWorker", ((AssociationInfo) reportWorkRecordMXData.get(0).getValue("MomEmployeeId")).getValue("MomEmployeeId_Name").toString());
            }
            //报工时间
            engineRootData.setValue("MomEndTime", reportWorkRecordData.getValue("MomEndTime"));
            engineRootData.setValue("ID", reportWorkRecordData.getID());
            IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(((AssociationInfo) reportWorkRecordData.getValue("MomDispatchOrder")).getValue("MomDispatchOrder_ID").toString()).getData();
            //派工单关联字段赋值
            AssociationInfo dispatcherOrderInfo = new AssociationInfo();
            dispatcherOrderInfo.setValue("MomDispatchOrder", dispatcherOrderData.getID());
            //批次号
            dispatcherOrderInfo.setValue("MomDispatchOrder_batchNo", dispatcherOrderData.getValue("batchNo"));
            //派工单计划数量
            dispatcherOrderInfo.setValue("MomDispatchOrder_qty", dispatcherOrderData.getValue("qty"));
            //派工单明细的已报数量
            dispatcherOrderInfo.setValue("MomDispatchOrder_finishedNum", dispatcherOrderData.getValue("finishedNum"));
            //项目名称
            dispatcherOrderInfo.setValue("MomDispatchOrder_projectName", dispatcherOrderData.getValue("projectName"));
            //工号
            dispatcherOrderInfo.setValue("MomDispatchOrder_jobNumber", dispatcherOrderData.getValue("jobNumber"));
            //部件图号
            dispatcherOrderInfo.setValue("MomDispatchOrder_partsDrawingNumber", dispatcherOrderData.getValue("partsDrawingNumber"));
            //部件名称
            dispatcherOrderInfo.setValue("MomDispatchOrder_partsDrawingName", dispatcherOrderData.getValue("partsDrawingName"));
            //零件图号
            dispatcherOrderInfo.setValue("MomDispatchOrder_componentDrawingNumber", dispatcherOrderData.getValue("componentDrawingNumber"));
            //零件名称
            dispatcherOrderInfo.setValue("MomDispatchOrder_componentDrawingName", dispatcherOrderData.getValue("componentDrawingName"));
            engineRootData.setValue("MomDispatchOrder", dispatcherOrderInfo);
            //派工单明细关联字段赋值
            AssociationInfo dispatcherOrderDetailInfo = new AssociationInfo();
            IEntityData dispatcherOrderDetailData = dispatcherDetailLcp.retrieve(((AssociationInfo) reportWorkRecordData.getValue("MomDispatchOrderDetail")).getValue("MomDispatchOrderDetail_ID").toString()).getData();
            dispatcherOrderDetailInfo.setValue("MomDispatchOrderDetail", dispatcherOrderDetailData.getID());
            dispatcherOrderDetailInfo.setValue("MomDispatchOrderDetail_dispatchNumber", dispatcherOrderDetailData.getValue("dispatchNumber"));
            dispatcherOrderDetailInfo.setValue("MomDispatchOrderDetail_reportQty", dispatcherOrderDetailData.getValue("reportQty"));
            engineRootData.setValue("MomDispatchOrderDetail", dispatcherOrderDetailInfo);
            //派工单明细关联字段赋值
            AssociationInfo momProductionLineInfo = new AssociationInfo();
            momProductionLineInfo.setValue("MomProductionLine_MomLineName", momLineName);
            engineRootData.setValue("MomProductionLine", momProductionLineInfo);
            result.add(engineRootData);
        }
        HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
        resultMap.put("queryResult", result);
        setResult(resultMap);//将结果集放到相应的上下文中
    }
}
