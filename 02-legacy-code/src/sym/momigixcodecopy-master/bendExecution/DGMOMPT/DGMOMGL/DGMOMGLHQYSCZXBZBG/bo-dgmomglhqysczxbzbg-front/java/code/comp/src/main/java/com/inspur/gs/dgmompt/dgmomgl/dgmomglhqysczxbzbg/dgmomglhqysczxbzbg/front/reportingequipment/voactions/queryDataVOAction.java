package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipment.voactions;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.api.manager.context.QueryContext;
import com.inspur.edp.bff.spi.action.query.AbstractQueryAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipment.dto.TaskOrderInformationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.utils.Sm3Tools;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;
import org.springframework.util.CollectionUtils;

import javax.persistence.EntityManager;
import java.io.UnsupportedEncodingException;
import java.util.*;

/**
 * pc的扫码数据映射
 */
public class queryDataVOAction extends AbstractQueryAction {

    public queryDataVOAction(QueryContext context) {
        super(context);
    }

    @SneakyThrows
    @Override
    public void execute() {
        try {
            //调第三方接口获取任务单信息=========================================================================
            String LineId = (String) this.getContext().getVariableData().getValue("lineid");
            if (LineId==null){
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "产线id不能为空！", null,
                        ExceptionLevel.Warning, true);
            }
            TaskOrderInformationDto taskOrderInformationDto = getResult(LineId);
            //零件订单分批id
            if (taskOrderInformationDto.getTask_id() == null) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "查询任务单信息接口返回的零件订单id为空，数据映射不能执行！", null,
                        ExceptionLevel.Warning, true);
            }
            //==============================================================================================
            //创建session
            SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
            ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
            //根据零件订单id查询零件订单分批的id
            IStandardLcp componentBatchOrderIdLcp = iLcpFactory.createLcpByBEId("e8fc0ae7-8956-48ef-9266-6d180350cdd5");
            //派工单表的beId
            IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
            //派工单明细beID
            IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId("018220d8-3684-4e02-bc85-8b0043938394");
            //产线beID
            IStandardLcp productionLineLcp = iLcpFactory.createLcpByBEId("a19a80e6-f67c-4c6d-88fb-38a1fb5fc6ab");
            //零件订单分批id
            String componentBatchId = taskOrderInformationDto.getTask_id();
            EntityManager manager = SpringBeanUtils.getBean(EntityManager.class);
            String processNamesSql = "SELECT m.ID,m.PROCESSNAME,m.QTY,m.BATCHNO FROM DGMOMPTDISPATCHORDER m WHERE m.BATCHCOMPONENTORDERID = '"+componentBatchId+"'" +
                    "order BY to_number(PROCESSSERIALNUMBER) asc ";
            List dispatcherOrderData = manager.createNativeQuery(processNamesSql).getResultList();
            StringBuilder executeProcesss = new StringBuilder();
            List<String> dispatcherOrderIds = new ArrayList<>();
            if (dispatcherOrderData.size() != 0) {
                for (int i = 0; i < dispatcherOrderData.size(); i++) {
                    dispatcherOrderIds.add(((Object[])dispatcherOrderData.get(i))[0].toString());
                    if (i == dispatcherOrderData.size() - 1) {
                        executeProcesss.append(((Object[])dispatcherOrderData.get(i))[1].toString());
                    } else {
                        executeProcesss.append(((Object[])dispatcherOrderData.get(i))[1].toString() + ",");
                    }
                }
            }
            /*if (dispatcherOrderData.size() != 0) {
                for (int i = 0; i < dispatcherOrderData.size(); i++) {
                    dispatcherOrderIds.add(dispatcherOrderData.get(i).getValue("ID").toString());
                    if (i == dispatcherOrderData.size() - 1) {
                        executeProcesss.append(dispatcherOrderData.get(i).getValue("processName").toString());
                    } else {
                        executeProcesss.append(dispatcherOrderData.get(i).getValue("processName").toString() + ",");
                    }
                }
            }*/
            if (dispatcherOrderIds.size()==0){
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "未查到对应的派工单信息！", null,
                        ExceptionLevel.Warning, true);
            }
            EntityFilter dispatcherDetailFilter = new EntityFilter();
            FilterCondition dispatcherDetailCondition = new FilterCondition(0, "dispatchOrderId", ExpressCompareType.In, dispatcherOrderIds, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            dispatcherDetailFilter.addFilterCondition(dispatcherDetailCondition);
            //一个零件分批订单对应的派工单明细数据=======================================================================================================================
            ArrayList<IEntityData> dispatcherDetailDatas = (ArrayList<IEntityData>) dispatcherDetailLcp.query(dispatcherDetailFilter);
            //产线相关数据========================================================================================================================================
            //产线数据
            IEntityData productionLineData = productionLineLcp.retrieve(LineId).getData();
            //工作中心id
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
            //产线名称
            String momLineName = productionLineData.getValue("MomLineName").toString();
            //产线编号
            String momLineCode = productionLineData.getValue("MomLineCode").toString();
            //产线信息
            String productionLineInfo = associatedFactory + "/" + associatedPlant + "/" + associatedArea + "/" + momWorkCenterName + "/" + momLineName;
            ArrayList<IEntityData> result = new ArrayList<IEntityData>();
            if (!CollectionUtils.isEmpty(dispatcherDetailDatas)) {
                for (IEntityData dispatcherDetailData : dispatcherDetailDatas) {
                    //创建映射数据结构
                    IEntityData engineRootData = getContext().getBffManager().createData();
                    engineRootData.setValue("productionLineInfo", productionLineInfo);
                    engineRootData.setValue("productionLineName", momLineName);
                    //关联字段赋值
                    AssociationInfo associationInfo = new AssociationInfo();
                    engineRootData.setValue("ID", dispatcherDetailData.getValue("ID").toString());
                    associationInfo.setValue("dispatchOrderId", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_ID").toString());
                    //批次号
                    associationInfo.setValue("dispatchOrderId_batchNo", ((Object[])dispatcherOrderData.get(0))[3].toString());
                    //派工单计划数量
                    associationInfo.setValue("dispatchOrderId_qty", ((Object[])dispatcherOrderData.get(0))[2].toString());
                    //派工单明细的已报数量
                    associationInfo.setValue("dispatchOrderId_finishedNum", dispatcherDetailData.getValue("reportQty"));
                    //项目名称
                    associationInfo.setValue("dispatchOrderId_projectName", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_projectName").toString());
                    //工号
                    associationInfo.setValue("dispatchOrderId_jobNumber", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_jobNumber").toString());
                    //部件图号
                    associationInfo.setValue("dispatchOrderId_partsDrawingNumber", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_partsDrawingNumber").toString());
                    //部件名称
                    associationInfo.setValue("dispatchOrderId_partsDrawingName", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_partsDrawingName").toString());
                    //零件图号
                    associationInfo.setValue("dispatchOrderId_componentDrawingNumber", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_componentDrawingNumber").toString());
                    //零件名称
                    associationInfo.setValue("dispatchOrderId_componentDrawingName", ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId_componentDrawingName").toString());
                    engineRootData.setValue("dispatchOrderId", associationInfo);
                    //产线编码
                    engineRootData.setValue("productionLineCode", momLineCode);
                    //执行工序
                    engineRootData.setValue("executeProcess", executeProcesss);
                    //计划开始时间
                    engineRootData.setValue("planDate", dispatcherDetailData.getValue("planDate"));
                    //计划结束时间
                    engineRootData.setValue("planEndDate", dispatcherDetailData.getValue("planEndDate"));
                    //派工单明细的计划数量
                    engineRootData.setValue("dispatchNumber", dispatcherDetailData.getValue("dispatchNumber"));
                    //派工单明细的已报数量
                    engineRootData.setValue("reportQty", dispatcherDetailData.getValue("reportQty"));
                    //设备报工数量
                    engineRootData.setValue("ReportingEquipment", taskOrderInformationDto.getFinish_number());
                    result.add(engineRootData);
                }
            }
            HashMap<String, ArrayList<IEntityData>> resultMap = new HashMap<String, ArrayList<IEntityData>>();
            resultMap.put("queryresult", result);
            setResult(resultMap);//将结果集放到相应的上下文中
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 获取任务单数据
     * @param LineId
     * @return
     */
    public TaskOrderInformationDto getResult(String LineId) throws UnsupportedEncodingException {
        String appKey = "controlApi";
        String appSecret = "0571c586df89b45571c2a9e";
        long timestamp = new Date().getTime() / 1000L;
        String accessToken = Sm3Tools.Sm3EncryptText(appKey + "mom" + appSecret + String.valueOf(timestamp));
        //集控线上
        //String url = "https://dfgl.35lz.com/controlApi/api/getProductOrder?line_id=" + LineId;
        //esb
        String url = "http://10.81.132.3:9292/com.dec.mfg.mdc.controlApi.getProductOrder?line_id=" + LineId;
        String str = HttpRequest
                .get(url)
                .header("X-App-Key", appKey)
                .header("X-Account", "mom")
                .header("X-Access-Token", accessToken)
                .header("X-Timestamp", String.valueOf(timestamp))
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.mdc.controlApi.getProductOrder")
                .execute()
                .body();
        JSONObject data = JSON.parseObject(str);
        String code = data.getString("code");
        if ("200".equals(code)) {
            JSONObject result = data.getJSONObject("data");
            TaskOrderInformationDto taskOrderInformationDto = new TaskOrderInformationDto();
            if (result != null) {
                taskOrderInformationDto = result.toJavaObject(TaskOrderInformationDto.class);
            }
            return taskOrderInformationDto;
        } else {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "任务单查询接口获取数据失败！", null,
                    ExceptionLevel.Warning, true);
        }
    }





}
