package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service;

import com.inspur.edp.bef.api.exceptions.BefException;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.entity.exception.ExceptionLevel;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.DispatchOrderBe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.LcpEntityDataUtils;
import com.spire.ms.System.Exception;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description
 * @date 2023年06月19日 16:52
 */

public class GenerateDispatchOrderServiceImpl {
    private List<String> componentOrderAndRouteDetailEntityIds = Arrays.asList("92a86773-bfc3-403b-91c3-e15b83cb448f", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "d49361e9-11d1-4eb2-b902-ffcaa628131a");
    //todo componentPgid -> componentgid
    private String batchDispatchOrderBql = "select co.componentType componentType,co.elbowDrawingNumber elbowDrawingNumber,co.elBowId elBowId,co.MomWorkshopld MomWorkshopld,co.PROJECTNAME            projectName,co.JOBNUMBER              jobNumber,co.PARTSDRAWINGNUMBER     partsDrawingNumber,co.PARTSDRAWINGNAME       partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME   componentDrawingName,co.id                     componentOrderId,route.MOMFILENUMBERS      craftFileNumbers,cbo.PARTORDERPLANID       partOrderPlanId,cbo.id                    batchComponentOrderId,cbo.MATERIALID             materialId,cbo.COMPONENTGID           componentGid,cbo.id                    componentOrderDetailId,cbo.BATCHNO               batchNo,cbo.QTY                   qty,cbo.BEGINDATE             beginDate,cbo.ENDDATE               endDate,rmx.ID                    routingDetailId,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,rmx.MOMHJMANHOUR          baseTotalManHour,rmx.MOMZJMANHOUR          quasiManHour,rmx.MOMQUALITYPOINT          qcPointType from componentOrder.componentOrder co left outer join componentBatchOrder.componentBatchOrder cbo on co.ID = cbo.COMPONENTORDERID left outer join DgFgmProcessRoute.DgFgmProcessRoute route on co.COMPONENTGID = route.MOMCOMPONENTGID left outer join DgFgmProcessRoute.DgFgmProcessRouteMx rmx on route.ID = rmx.PARENTID where cbo.id in (@ids) and (cbo.hasIssued = 0 or cbo.hasIssued is null)";
    private String componentOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";

    private String dispatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";
    private String componentBatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder";
    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    /**
     * 根据分批订单ID,生成派工单
     * @param ids
     */
    public void saveDispatchOrderByBcoIds(String ids) {
        List<DispatchOrderBe> dispatchOrderBes = queryDynamicResultRows(ids);
        saveDispatchOrderBe(dispatchOrderBes);
    }

    public List<DispatchOrderBe> queryDynamicResultRows(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            bqlExecuter = getBqlExecuter();
            IDbParameter[] params = getParameters(ids);
            List<DispatchOrderBe> dispatchOrderBes = bqlExecuter.executeSelectStatement(batchDispatchOrderBql, componentOrderAndRouteDetailEntityIds, new BaseConvertToList<DispatchOrderBe>() {
            }, params);
            return dispatchOrderBes;
        }
        return null;
    }

    public IDbParameter[] getParameters(String ids) {
        Map<String, Object> bqlParams = new LinkedHashMap<>();
        bqlParams.put("ids", Arrays.asList(ids.split(",")));
        IDbParameter[] params = new DbParameter[bqlParams.size()];
        int paramCount = 0;
        for (Map.Entry<String, Object> bqlParam : bqlParams.entrySet()) {
            params[paramCount++] = bqlExecuter.makeInParam(bqlParam.getKey(), bqlParam.getValue());
        }
        return params;
    }

    public void saveDispatchOrderBe(List<DispatchOrderBe> dispatchOrderBesFromDb) {
        validNecessaryDispatch(dispatchOrderBesFromDb);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IStandardLcp componentOrderbelcp = LcpFactoryManagerUtils.createLcp(dispatchOrderConfigId);
            Map<String, List<DispatchOrderBe>> batchOrder2List = dispatchOrderBesFromDb.stream().collect(Collectors.groupingBy(dispatchOrderBe -> dispatchOrderBe.getBatchComponentOrderId()));
            for (String key : batchOrder2List.keySet()) {
                List<DispatchOrderBe> dispatchOrderBes = batchOrder2List.get(key);
                handelComponentBatchOrder(dispatchOrderBes.get(0));
                for (DispatchOrderBe dispatchOrderBe : dispatchOrderBes) {
                    //更新 零件订单  零件分批订单
                    if (StringUtils.isNotEmpty(dispatchOrderBe.getCraftFileNumbers()) && StringUtils.isNotEmpty(dispatchOrderBe.getRoutingDetailId())) {
                        IEntityData iEntityData = componentOrderbelcp.retrieveDefault();
                        dispatchOrderBe.setId(iEntityData.getID());
                        LcpEntityDataUtils.generateByBe(iEntityData, dispatchOrderBe);
                        componentOrderbelcp.save();
                    } else {
                        throw new BefException("10020", "工艺数据未同步!", new Exception("所有部件的工艺数据还未同步!"), ExceptionLevel.Error);
                    }
                }
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }

    }
    public void validNecessaryDispatch(List<DispatchOrderBe> dispatchOrderBes) {
        if (CollectionUtils.isEmpty(dispatchOrderBes)) {
            throw new BefException("10020", "未查找到分批订单数据或工艺数据未同步!", new Exception("未查找到还未下发的分批订单或者所有部件的工艺数据还未同步!"), ExceptionLevel.Error);
        }
    }

    public void handelComponentBatchOrder(DispatchOrderBe dispatchOrderBe) {
        String craftFileNumbers = dispatchOrderBe.getCraftFileNumbers();
        boolean craftFileNumbersEmpty = StringUtils.isEmpty(craftFileNumbers);
        boolean routingDetailIdEmpty = StringUtils.isEmpty(dispatchOrderBe.getRoutingDetailId());
        if (craftFileNumbersEmpty || routingDetailIdEmpty) {
            throw new RuntimeException("工艺文件号或者工艺流转卡为空!");
        }

        if (!craftFileNumbersEmpty) {
            IStandardLcp componentOrderbelcp = LcpFactoryManagerUtils.createLcp(componentOrderConfigId);
            RespectiveRetrieveResult componentOrderRetrieve = componentOrderbelcp.retrieve(dispatchOrderBe.getComponentOrderId());
            IEntityData componentOrderData = componentOrderRetrieve.getData();
            componentOrderData.setValue("craftFileNumber",craftFileNumbers);
            componentOrderbelcp.save();
        }
        IStandardLcp batchComponentOrderbelcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderConfigId);
        ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(dispatchOrderBe.getBatchComponentOrderId());
        modifyChangeDetail.setItem("hasSynchronized",(!craftFileNumbersEmpty && !routingDetailIdEmpty) ? "1" : "0");
        modifyChangeDetail.setItem("noneSyncReason",craftFileNumbersEmpty ? "工艺文件号未同步" : routingDetailIdEmpty ? "工艺流转卡未同步" : "");
        modifyChangeDetail.setItem("hasIssued",routingDetailIdEmpty ? "0" : "1");
        batchComponentOrderbelcp.modify(modifyChangeDetail);
        batchComponentOrderbelcp.save();
    }
}
