package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service;

import com.inspur.edp.bef.api.exceptions.BefException;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.entity.exception.ExceptionLevel;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.changeset.IChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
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
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author guozy
 * @title: ComponentOrderServiceImpl
 * @projectName code
 * @Description
 * @date 2023年06月19日 16:52
 */
/*@Service
@Transactional(rollbackFor = Exception.class)*/
public class ComponentOrderServiceImpl {
    private static final ComponentOrderServiceImpl singleton = new ComponentOrderServiceImpl();
    private List<String> componentOrderAndRouteDetailEntityIds = Arrays.asList("92a86773-bfc3-403b-91c3-e15b83cb448f", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "d49361e9-11d1-4eb2-b902-ffcaa628131a");
    //todo componentPgid -> componentgid
    private String batchDispatchOrderBql = "select co.componentType componentType,co.elbowDrawingNumber elbowDrawingNumber,co.elBowId elBowId,co.MomWorkshopld MomWorkshopld,co.PROJECTNAME            projectName,co.JOBNUMBER              jobNumber,co.PARTSDRAWINGNUMBER     partsDrawingNumber,co.PARTSDRAWINGNAME       partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME   componentDrawingName,co.id                     componentOrderId,route.MOMFILENUMBERS      craftFileNumbers,cbo.PARTORDERPLANID       partOrderPlanId,cbo.id                    batchComponentOrderId,cbo.MATERIALID             materialId,cbo.COMPONENTGID           componentGid,cbo.id                    componentOrderDetailId,cbo.BATCHNO               batchNo,cbo.QTY                   qty,cbo.BEGINDATE             beginDate,cbo.ENDDATE               endDate,rmx.ID                    routingDetailId,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,rmx.MOMHJMANHOUR          baseTotalManHour,rmx.MOMZJMANHOUR          quasiManHour,rmx.MOMQUALITYPOINT          qcPointType from componentOrder.componentOrder co left outer join componentBatchOrder.componentBatchOrder cbo on co.ID = cbo.COMPONENTORDERID left outer join DgFgmProcessRoute.DgFgmProcessRoute route on co.COMPONENTGID = route.MOMCOMPONENTGID left outer join DgFgmProcessRoute.DgFgmProcessRouteMx rmx on route.ID = rmx.PARENTID where cbo.id in (@ids) and (cbo.hasIssued = 0 or cbo.hasIssued is null)";

    private ComponentOrderServiceImpl() {
    }

    public static ComponentOrderServiceImpl getInstance() {
        return singleton;
    }

    private String componentOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";

    private String dispatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";
    private String componentBatchOrderConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder";

    private List<String> cboEntityIds = Arrays.asList("e8fc0ae7-8956-48ef-9266-6d180350cdd5");

    private String updateTubePanelsSectionEdit = "update componentBatchOrder.componentBatchOrder cbo set cbo.TUBEPANEL = @tubePanel ,cbo.SECTIONSTATUS = @sectionStatus ,cbo.PARTTYPEID = @partTypeId,cbo.TUBEPANELLV = @tubePanelLv,cbo.workGroupId = @workGroupId where cbo.ID = @cboId and cbo.HASDELETED = 0";
    private String workshopSectionConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.WorkshopSection";
    private String querySectionStatusCount = "select count(1) as total from componentBatchOrder.componentBatchOrder cbo where cbo.WORKSHOPSECTIONID = @workshopSectionId and cbo.SECTIONSTATUS = '0'";
    private IBqlExecuter bqlExecuter;

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public void saveDispatchOrderByBcoIds(String ids) {
        List<DispatchOrderBe> dispatchOrderBes = queryDynamicResultRows(ids);
        ComponentOrderServiceImpl.getInstance().saveDispatchOrderBe(dispatchOrderBes);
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
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        validNecessaryDispatch(dispatchOrderBesFromDb);
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IStandardLcp componentOrderbelcp = LcpFactoryManagerUtils.createLcp(dispatchOrderConfigId);
            Map<String, List<DispatchOrderBe>> batchOrder2List = dispatchOrderBesFromDb.stream().collect(Collectors.groupingBy(dispatchOrderBe -> dispatchOrderBe.getBatchComponentOrderId()));
            for (String key : batchOrder2List.keySet()) {
                List<DispatchOrderBe> dispatchOrderBes = batchOrder2List.get(key);
                handelComponentBatchOrder(dispatchOrderBes.get(0));
                ArrayList<IChangeDetail> iChangeDetails = new ArrayList<>();
                for (DispatchOrderBe dispatchOrderBe : dispatchOrderBes) {
                    //更新 零件订单  零件分批订单
                    if (StringUtils.isNotEmpty(dispatchOrderBe.getCraftFileNumbers()) && StringUtils.isNotEmpty(dispatchOrderBe.getRoutingDetailId())) {
                        String id = componentOrderbelcp.retrieveDefault().getID();
                        ModifyChangeDetail iChangeDetail = new ModifyChangeDetail(id);
                        LcpEntityDataUtils.generateByBe(iChangeDetail.getPropertyChanges(), dispatchOrderBe);
                        iChangeDetails.add(iChangeDetail);
                    } else {
                        throw new BefException("10020", "工艺数据未同步!", new Exception("所有部件的工艺数据还未同步!"), ExceptionLevel.Error);
                    }
                }
                componentOrderbelcp.modify(iChangeDetails);
                componentOrderbelcp.save();
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }

    }

    public void revocationDispatchOrder(String ids) {
        String updateComponentBatchOrderIssuedStatus = "update componentBatchOrder.componentBatchOrder cbo set cbo.HASISSUED = '0' where cbo.ID = @cboId ";
        String[] idsArr = ids.split(",");
        for (int i = 0; i < idsArr.length; i++) {
            String id = idsArr[i];
            if (StringUtils.isNotBlank(id)) {
                int count = queryDispatchOrderReportedCount(id);
                if (count > 0) {
                    throw new BefException("10024", "撤回失败!", new Exception("该部件下派工单已报工!"), ExceptionLevel.Error);
                }
                deleteBatchDispatchOrderByDispatchOrderIds(id);
                deleteDispatchOrderByPartPlanOrderId(id);
                getBqlExecuter().executeBqlStatement(updateComponentBatchOrderIssuedStatus, cboEntityIds, new IDbParameter[]{bqlExecuter.makeInParam("cboId", id)});

            }
        }
    }

    public void deleteDispatchOrderByPartPlanOrderId(String bcoId) {
        String deleteDispatchOrderBql = "delete from dispatchOrder.dispatchOrder where BATCHCOMPONENTORDERID = @bcoId";
        getBqlExecuter().executeBqlStatement(deleteDispatchOrderBql, Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83"), new IDbParameter[]{bqlExecuter.makeInParam("bcoId", bcoId)});
    }

    public void deleteBatchDispatchOrderByDispatchOrderIds(String bcoId) {
        String deleteDispatchOrderDetailBql = "delete from DGMOMPTDISPATCHORDERDETAIL where DISPATCHORDERID in (select id from DGMOMPTDISPATCHORDER where BATCHCOMPONENTORDERID = '"+ bcoId +"' and HASDELETED = 0)";
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        int i = getBqlExecuter().executeBqlStatement(deleteDispatchOrderDetailBql);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteBql);
    }

    public int queryDispatchOrderReportedCount(String bcoId) {
        String queryDispatchOrderReportedCount = "select count(dod.id) total from dispatchOrder.dispatchOrder do,dispatchOrderDetail.dispatchOrderDetail dod where do.ID = dod.DISPATCHORDERID and dod.REPORTSTATUS in ('1','2')  and do.BATCHCOMPONENTORDERID = @bcoId";
        Object count = getBqlExecuter().executeScalar(queryDispatchOrderReportedCount, Arrays.asList("40f84b2e-8f64-4df3-a132-7bfffbd8bc83", "018220d8-3684-4e02-bc85-8b0043938394"), new IDbParameter[]{bqlExecuter.makeInParam("bcoId", bcoId)});
        if (count != null) {
            return Integer.parseInt(String.valueOf(count));
        }
        return 0;
    }

    public void validNecessaryDispatch(List<DispatchOrderBe> dispatchOrderBes) {
        if (CollectionUtils.isEmpty(dispatchOrderBes)) {
            throw new BefException("10020", "未查找到分批订单数据或工艺数据未同步!", new Exception("未查找到还未下发的分批订单或者所有部件的工艺数据还未同步!"), ExceptionLevel.Error);
        }
        String workShopId103 = getMomWorkshopIdByName("103");
        String momWorkshopld = dispatchOrderBes.get(0).getMomWorkshopld();
        if (momWorkshopld.equals(workShopId103)){
            dispatchOrderBes.forEach(x->x.setBalanceStatus("2"));
        }
        Set<String> seen = new HashSet<>();
        for (DispatchOrderBe item : dispatchOrderBes) {
            if (StringUtils.isBlank(item.getProcessNo()) || StringUtils.isBlank(item.getProcessSerialNumber())) {
                continue;
            }
            String key = item.getComponentGid() + "_" + item.getProcessNo() + "_" + item.getProcessSerialNumber() + "_" + item.getBatchComponentOrderId() + "_" + (StringUtils.isNotBlank(item.getCraftFileNumbers()) ? item.getCraftFileNumbers() : "") ;
            if (!seen.add(key)) {
                throw new RuntimeException("零件清单id[" + item.getComponentGid() + "]与工序编码[" + item.getProcessNo() + "],工序序号[" + item.getProcessSerialNumber() + "]有重复,请检查.");
            }
        }
    }

    public String getMomWorkshopIdByName(String momWorkshop) {
        EntityFilter filters = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition momWorkshopfilterCondition = new FilterCondition(0, "MomFactoryShortName", ExpressCompareType.Equal, momWorkshop, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(momWorkshopfilterCondition);
        filters.addFilterConditions(list);
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.GCJMSYMGCGL");
        List<IEntityData> uniqueDataList = lcp.query(filters);
        if (uniqueDataList.isEmpty()) {
            return "";
        }
        return uniqueDataList.get(0).getID();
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

    public void cboPartWorkshopSectionEdit(Object[] workshopSections) {
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object workshopSection : workshopSections) {
                HashMap<String, Object> req = (HashMap<String, Object>) workshopSection;
                String workshopSectionId = (String) req.get("workshopSectionId");
                List<IDbParameter> iDbParameters = getiDbParameters(req);
                IDbParameter[] parameters = new IDbParameter[iDbParameters.size()];
                int issuedTotal = getBqlExecuter().executeBqlStatement(updateTubePanelsSectionEdit, cboEntityIds, iDbParameters.toArray(parameters));
                Object obj = getBqlExecuter().executeScalar(querySectionStatusCount, cboEntityIds,getBqlExecuter().makeInParam("workshopSectionId",workshopSectionId));
                String workGroupNames = "";
                if (obj != null && Integer.parseInt(String.valueOf(obj)) > 0) {
                    updateCboWorkshopSectionStatus(workshopSectionId,"1",workGroupNames,issuedTotal);
                } else {
                    updateCboWorkshopSectionStatus(workshopSectionId,"2",workGroupNames,issuedTotal);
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

    @NotNull
    public Integer getSectionStatus(String partTypeId,
                                    String tubePanel,
                                    String workGroupId,
                                    String tubePanelLv) {
        boolean allEmpty = StringUtils.isAllEmpty(partTypeId, tubePanel, workGroupId, tubePanelLv);
        return allEmpty ? 0 : 1;
    }

    @NotNull
    public List<IDbParameter> getiDbParameters(HashMap<String, Object> req) {
        String id = (String) req.get("id");
        String partTypeId = (String) req.get("partTypeId");
        String tubePanel = (String) req.get("tubePanel");
        String workGroupId = (String) req.get("workGroupId");
        String tubePanelLv = (String) req.get("tubePanelLv");
        List<IDbParameter> iDbParameters = new ArrayList<>();
        iDbParameters.add(getBqlExecuter().makeInParam("cboId", id));
        iDbParameters.add(getBqlExecuter().makeInParam("sectionStatus", getSectionStatus(partTypeId,
                tubePanel,
                workGroupId,
                tubePanelLv)));
        if (StringUtils.isNotEmpty(partTypeId)) {
            iDbParameters.add(getBqlExecuter().makeInParam("partTypeId", partTypeId));
        } else {
            iDbParameters.add(getBqlExecuter().makeInParam("partTypeId", ""));
        }
        if (StringUtils.isNotEmpty(tubePanel)) {
            iDbParameters.add(getBqlExecuter().makeInParam("tubePanel", tubePanel));
        } else {
            iDbParameters.add(getBqlExecuter().makeInParam("tubePanel", ""));
        }
        if (StringUtils.isNotEmpty(workGroupId)) {
            iDbParameters.add(getBqlExecuter().makeInParam("workGroupId", workGroupId));
        } else {
            iDbParameters.add(getBqlExecuter().makeInParam("workGroupId", ""));
        }
        if (StringUtils.isNotEmpty(tubePanelLv)) {
            iDbParameters.add(getBqlExecuter().makeInParam("tubePanelLv", tubePanelLv));
        } else {
            iDbParameters.add(getBqlExecuter().makeInParam("tubePanelLv", ""));
        }
        return iDbParameters;
    }

    public void updateCboWorkshopSectionStatus(String id,String status,String workGroupNames,Integer issuedTotal) {
        IStandardLcp partOrderPlanLcp = LcpFactoryManagerUtils.createLcp(workshopSectionConfigId);
        ModifyChangeDetail modifyChangeDetail = new ModifyChangeDetail(id);
        modifyChangeDetail.setItem("issuedStatus",status);
        modifyChangeDetail.setItem("issuedNum",issuedTotal);
        if (StringUtils.isNotEmpty(workGroupNames)) {
            String gns = (String)modifyChangeDetail.getItem(workGroupNames);
            Stream<String> x;
            Stream<String> newGnsStm = Stream.of(workGroupNames.split(","));
            if (StringUtils.isNotEmpty(gns)) {
                Stream<String> gnsStm = Stream.of(gns.split(","));
                x = Stream.concat(gnsStm, newGnsStm);
            } else {
                x = newGnsStm;
            }
            String finalGroupNames = x.distinct().collect(Collectors.joining(","));
            modifyChangeDetail.setItem("workGroupNames", finalGroupNames);
        }
        partOrderPlanLcp.modify(modifyChangeDetail);
        partOrderPlanLcp.save();
    }
}
