package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.exceptions.BefException;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.entity.exception.ExceptionLevel;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.DispatchOrderBe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.OrderQo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service.ComponentOrderServiceImpl;
import com.spire.ms.System.Exception;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.util.*;

public class componentBatchOrderbatchGenerateDispatchListMgrAction extends AbstractManagerAction<VoidActionResult> {
    private Logger logger = LoggerFactory.getLogger(componentBatchOrderbatchGenerateDispatchListMgrAction.class);
    private List<String> componentOrderAndRouteDetailEntityIds = Arrays.asList("f1006181-8397-4075-b589-79461249063f","92a86773-bfc3-403b-91c3-e15b83cb448f", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "d49361e9-11d1-4eb2-b902-ffcaa628131a");
    private List<String> componentOrderAndRouteDetailEntityIdsGrade = Arrays.asList("e2c87bb3-4f92-4004-89e6-0b2a779d86aa","92a86773-bfc3-403b-91c3-e15b83cb448f", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "d49361e9-11d1-4eb2-b902-ffcaa628131a");
    private List<String> ocbg = Arrays.asList("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b","92a86773-bfc3-403b-91c3-e15b83cb448f","e8fc0ae7-8956-48ef-9266-6d180350cdd5","1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");
    private String COMPONENT_SORT_FILED = "SSBJBB";
    String fgmComponentConfigId = "com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjljqd.dgmomglfgmjcsjljqd.back.DgFgmComponent";
    //todo componentPgid -> componentgid
    private String batchDispatchOrderBql = "select co.componentType componentType,co.elbowDrawingNumber elbowDrawingNumber,co.elBowId elBowId,co.MomWorkshopld MomWorkshopld,co.PROJECTNAME            projectName,co.JOBNUMBER              jobNumber,co.PARTSDRAWINGNUMBER     partsDrawingNumber,co.PARTSDRAWINGNAME       partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME   componentDrawingName,co.id                     componentOrderId,route.MOMFILENUMBERS      craftFileNumbers,cbo.PARTORDERPLANID       partOrderPlanId,cbo.id                    batchComponentOrderId,cbo.MATERIALID             materialId,cbo.COMPONENTGID           componentGid,cbo.id                    componentOrderDetailId,cbo.BATCHNO               batchNo,cbo.QTY                   qty,cbo.BEGINDATE             beginDate,cbo.ENDDATE               endDate,rmx.ID                    routingDetailId,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,pfc.HJGS          baseTotalManHour,pfc.ZJGS          quasiManHour,rmx.MOMQUALITYPOINT          qcPointType,pfc.DJGS singleManHour from componentOrder.componentOrder co left outer join componentBatchOrder.componentBatchOrder cbo on co.ID = cbo.COMPONENTORDERID left outer join DgFgmProcessRoute.DgFgmProcessRoute route on co.COMPONENTGID = route.MOMCOMPONENTGID left outer join DgFgmProcessRoute.DgFgmProcessRouteMx rmx on route.ID = rmx.PARENTID  LEFT OUTER JOIN DgFgmProcessFlowCard.DgFgmProcessFlowCard pfc ON rmx.MOMPROCEDURELD = pfc.id   where (rmx.MOMDATASTATE = 0 or rmx.MOMDATASTATE is null) and cbo.id in (@ids) and (cbo.hasIssued = 0 or cbo.hasIssued is null)";

    private String batchDispatchOrderBqlGrade = "select co.componentType componentType,co.elbowDrawingNumber elbowDrawingNumber,co.elBowId elBowId,co.MomWorkshopld MomWorkshopld,co.PROJECTNAME projectName,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.PARTSDRAWINGNAME partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME   componentDrawingName,co.id  componentOrderId,route.MOMFILENUMBERS  craftFileNumbers,cbo.PARTORDERPLANID       partOrderPlanId,cbo.id                    batchComponentOrderId,cbo.MATERIALID            materialId,cbo.COMPONENTGID          componentGid,cbo.id                    componentOrderDetailId,cbo.BATCHNO               batchNo,cbo.QTY                   qty,cbo.BEGINDATE             beginDate,cbo.ENDDATE               endDate,rmx.ID                    routingDetailId,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,rmx.MOMHJMANHOUR          baseTotalManHour,rmx.MOMZJMANHOUR          quasiManHour,rmx.MOMQUALITYPOINT       qcPointType from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo,DgFgmComponent.DgFgmComponent comp,DgFgmProcessRoute.DgFgmProcessRoute route,DgFgmProcessRoute.DgFgmProcessRouteMx rmx where cbo.id in (@ids)  and co.ID = cbo.COMPONENTORDERID and cbo.SEQNUMBER = comp.SEQNO and comp.SSBJGUID = @gradeSsbjguid and comp.id = route.MOMCOMPONENTGID and route.ID = rmx.PARENTID and (rmx.MOMDATASTATE = 0 or rmx.MOMDATASTATE is null) and (cbo.hasIssued = 0 or cbo.hasIssued is null)";
    private String ids;
    private IBqlExecuter bqlExecuter;

    public componentBatchOrderbatchGenerateDispatchListMgrAction(IBEManagerContext managerContext, String ids) {
        super(managerContext);
        this.ids = ids;
    }

    @Override
    public synchronized void execute() {
        List<DispatchOrderBe> dispatchOrderBes = queryDynamicResultRows(ids);
        ComponentOrderServiceImpl.getInstance().saveDispatchOrderBe(dispatchOrderBes);
    }

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public List<DispatchOrderBe> queryDynamicResultRows(String ids) {
        if (StringUtils.isEmpty(ids)) {
            throw new RuntimeException("参数有误,ids为空!");
        }
        String[] idsArr = ids.split(",");
        String id = idsArr[0];
        bqlExecuter = getBqlExecuter();
        String bql = "select distinct scgl.SSBJID ssbjId,scgl.MOMPARTSDRAWINGNUMBER partsDrawingNumber,gc.MOMFACTORYSHORTNAME factoryName from DGMOMGLCLFSCGL.DGMOMGLCLFSCGL scgl,componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo,GCJMSYMGCGL.GCJMSYMGCGL gc where scgl.id = co.PARTORDERPLANID and co.id = cbo.COMPONENTORDERID and cbo.id = @cboId and scgl.MOMWORKSHOPLD = gc.ID";
        List<OrderQo> orderQos = bqlExecuter.executeSelectStatement(bql, Arrays.asList("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b","92a86773-bfc3-403b-91c3-e15b83cb448f","e8fc0ae7-8956-48ef-9266-6d180350cdd5","1db7e42b-c6c4-4ea8-8c1d-120f11009e6e"), new BaseConvertToList<OrderQo>() {
        }, bqlExecuter.makeInParam("cboId", id));
        if (CollectionUtils.isEmpty(orderQos)) {
            throw new RuntimeException("查询生产订单失败(103升版),分批id["+ id +"]!");
        }

        OrderQo orderQo = orderQos.get(0);

        String gradeSsbjguid = "";

        String factoryName = orderQo.getFactoryName();
        if ("103".equals(factoryName) || "106".equals(factoryName)) {
            String partsDrawingNumber = orderQo.getPartsDrawingNumber();
            String ssbjguid = querySsbjguidByPartDrawingNumber(partsDrawingNumber);
            String ssbjId = orderQo.getSsbjId();

            if (!ssbjguid.equals(ssbjId)) {
                //升版
                logger.error("升版,ssbjguid:["+ ssbjguid +"].");
                gradeSsbjguid = ssbjguid;
            }
        }


        List<DispatchOrderBe> dispatchOrderBes = new ArrayList<>();
                //空 不升版
        IDbParameter[]  params = getParameters(ids,gradeSsbjguid);
        if (StringUtils.isEmpty(gradeSsbjguid)) {
            dispatchOrderBes = bqlExecuter.executeSelectStatement(batchDispatchOrderBql, componentOrderAndRouteDetailEntityIds, new BaseConvertToList<DispatchOrderBe>() {
            }, params);
        } else {
            dispatchOrderBes = bqlExecuter.executeSelectStatement(batchDispatchOrderBqlGrade, componentOrderAndRouteDetailEntityIdsGrade, new BaseConvertToList<DispatchOrderBe>() {
            }, params);
        }
        return dispatchOrderBes;
    }


    public String querySsbjguidByPartDrawingNumber(String momPartsDrawingNumber) {
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getfgmComponentFilterConditions(momPartsDrawingNumber));
        filters.addSortConditions(getSortConditions());
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(fgmComponentConfigId);
        List<IEntityData> query = lcp.query(filters);
        if (query.isEmpty()) {
            throw new BefException("10001", "查询零件清单失败!", new Exception(String.format("通过部件图号[%s]、seqNo[%s]、jlxh[%s],查不到零件清单数据!", momPartsDrawingNumber, "0", "1")), ExceptionLevel.Error);
        }
        String ssbjguid = (String) query.get(0).getValue("SsbjGuid");
        if (!StringUtils.isNotEmpty(ssbjguid)) {
            throw new BefException("10001", "查询零件清单失败!", new Exception(String.format("通过部件图号[%s]、seqNo[%s]、jlxh[%s],查询出所属部件GUID为空!", momPartsDrawingNumber, "0", "1")), ExceptionLevel.Error);
        }
        return ssbjguid;
    }

    @NotNull
    private ArrayList<FilterCondition> getfgmComponentFilterConditions(String momPartsDrawingNumber) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition idFilterCondition = new FilterCondition(0, "DRAWING", ExpressCompareType.Equal, momPartsDrawingNumber, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition seqNoFilterCondition = new FilterCondition(0, "SEQNO", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition deleteFilterCondition = new FilterCondition(0, "ISDELETE", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(idFilterCondition);
        list.add(seqNoFilterCondition);
        list.add(deleteFilterCondition);
        return list;
    }

    private ArrayList<SortCondition> getSortConditions() {
        ArrayList<SortCondition> newSortConditions = new ArrayList<>();
        SortCondition sc = new SortCondition();
        sc.setSortField(COMPONENT_SORT_FILED);
        sc.setSortType(SortType.Desc);
        newSortConditions.add(sc);
        return newSortConditions;
    }

    public IDbParameter[] getParameters(String ids,String gradeSsbjguid) {
        Map<String, Object> bqlParams = new LinkedHashMap<>();
        bqlParams.put("ids", Arrays.asList(ids.split(",")));
        if (StringUtils.isNotEmpty(gradeSsbjguid)) {
            bqlParams.put("gradeSsbjguid", gradeSsbjguid);
        }
        IDbParameter[] params = new DbParameter[bqlParams.size()];
        int paramCount = 0;
        for (Map.Entry<String, Object> bqlParam : bqlParams.entrySet()) {
            params[paramCount++] = bqlExecuter.makeInParam(bqlParam.getKey(), bqlParam.getValue());
        }
        return params;
    }

    private IBusinessEntity getEntity(String dataId) {
        return (IBusinessEntity) super.getBEManagerContext().getEntity(dataId);
    }

    private IBEService getMgr() {
        return (IBEService) super.getBEManagerContext().getBEManager();
    }
}