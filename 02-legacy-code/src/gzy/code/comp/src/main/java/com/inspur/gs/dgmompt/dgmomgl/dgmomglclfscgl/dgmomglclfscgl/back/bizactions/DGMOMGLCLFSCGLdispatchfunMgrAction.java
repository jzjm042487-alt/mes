package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.bizactions;

import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.exceptions.BefException;
import com.inspur.edp.bef.entity.exception.ExceptionLevel;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.caf.db.dbaccess.DbParameter;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver.DispatchOrderBe;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.service.ComponentOrderServiceImpl;
import com.spire.ms.System.Exception;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;
import java.util.stream.Collectors;

public class DGMOMGLCLFSCGLdispatchfunMgrAction extends AbstractManagerAction<String> {
    private static Logger logger = LoggerFactory.getLogger(DGMOMGLCLFSCGLdispatchfunMgrAction.class);
    private List<String> componentOrderAndRouteDetailEntityIds = Arrays.asList("f1006181-8397-4075-b589-79461249063f", "92a86773-bfc3-403b-91c3-e15b83cb448f", "e8fc0ae7-8956-48ef-9266-6d180350cdd5", "d49361e9-11d1-4eb2-b902-ffcaa628131a", "e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
    private String queryComponentOrderBql = "select comp.routeLine routeLine,comp.uda3n uda3n,rmx.cpmc cpmc,rmx.MOMGZ momGz,rmx.momGzth momGzth,rmx.momSb momSb,rmx.momZcwjandhc momZcwjandhc,rmx.clgg clgg,rmx.clph clph,rmx.cpgzh cpgzh,rmx.jh jh,rmx.xlcc xlcc,rmx.xdh xdh,co.LEVELCODE levelCode,co.ljlb ljlb,co.momby3 momBy3,co.componentType componentType,co.elbowDrawingNumber elbowDrawingNumber,co.elBowId elBowId,co.PROJECTNAME            projectName,co.MomWorkshopld MomWorkshopld,co.JOBNUMBER              jobNumber,co.PARTSDRAWINGNUMBER     partsDrawingNumber,co.orderType     dispatchType,co.PARTSDRAWINGNAME       partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME   componentDrawingName,co.id                     componentOrderId,rmx.MOMFILENUMBERS      craftFileNumbers,cbo.PARTORDERPLANID       partOrderPlanId,cbo.id                    batchComponentOrderId,cbo.MATERIALID             materialId,cbo.COMPONENTGID           componentGid,cbo.id                    componentOrderDetailId,cbo.BATCHNO               batchNo,cbo.QTY                   qty,cbo.BEGINDATE             beginDate,cbo.ENDDATE               endDate,rmx.ID                    routingDetailId,rmx.MOMPROCEDURENAME      processName,rmx.MOMPROCEDURECONTENT   processContent,rmx.MOMPROCEDURECODE      processNo,rmx.MOMPROCEDURENUMBER    processSerialNumber,pfc.HJGS          baseTotalManHour,pfc.ZJGS          quasiManHour,rmx.MOMQUALITYPOINT          qcPointType,pfc.DJGS singleManHour,pfc.SDDJ sddjhour,pfc.SDZJ sdzjhour,pfc.SDHJ sdhjhour from DGMOMPTCOMPONENTORDER co LEFT OUTER JOIN DGMOMPTCOMPONENTBATCHORDER cbo ON  co.ID = cbo.COMPONENTORDERID and  co.PARTORDERPLANID = cbo.PARTORDERPLANID LEFT OUTER JOIN DGMOMPTDGFGMPROCESSROUTE route ON co.COMPONENTGID = route.MOMCOMPONENTGID LEFT OUTER JOIN  DGMOMPTDGFGMPROCESSROUTEMX rmx ON route.ID = rmx.PARENTID LEFT OUTER JOIN DGMOMPTDGFGMPROCESSFLOWCARD pfc ON rmx.MOMPROCEDURELD = pfc.id LEFT OUTER JOIN DGMOMPTDGFGMCOMPONENT comp ON co.componentGid = comp.id  where co.HASDELETED = '0' and cbo.PARTORDERPLANID in (%s) and rmx.MOMDATASTATE='0'";
    private IBqlExecuter bqlExecuter;
    private String ids;

    public DGMOMGLCLFSCGLdispatchfunMgrAction(IBEManagerContext managerContext, String ids) {
        super(managerContext);
        this.ids = ids;
    }

    /**
     * 派工单下发
     * <p>
     * 零件名称：集箱 筒身 减温器 减温器筒身 管件  零件类型：管子  ； 装配件
     */
    @Override
    public synchronized void execute() {
        List<String> subOrderIds = new ArrayList<>();
//		ComponentOrderServiceImpl.getInstance().checkOrderStatus(Arrays.asList(ids.split(",")),subOrderIds);
        if (!subOrderIds.isEmpty()) {
            ids += "," + subOrderIds.stream().collect(Collectors.joining(","));
        }
        List<DispatchOrderBe> dispatchOrderBes = queryDynamicResultRows(ids);
        ComponentOrderServiceImpl.getInstance().saveDispatchOrderBe(dispatchOrderBes);
        super.setResult("下发成功!");
    }

    private IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public List<DispatchOrderBe> queryDynamicResultRows(String ids) {
        if (StringUtils.isNotEmpty(ids)) {
            bqlExecuter = getBqlExecuter();
            String[] parts = ids.split(",");
            String result = Arrays.stream(parts)
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .map(s -> "'" + s + "'")
                    .collect(Collectors.joining(","));
            OptionType optionType = bqlExecuter.getOptions().getOptionType();
            bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);

            String sqlTotal = "select count(*) total from DGMOMPTDGMOMGLCLFSCGL where id in (%s) and MOMORDERSTATUS = '2' and HASDELETED = '0'";
            Object o = getBqlExecuter().executeScalar(String.format(sqlTotal, result));
            int count = o == null ? 0 : Integer.parseInt(String.valueOf(o));
            if (count != parts.length) {
                throw new BefException("10002", "部件状态异常", new Exception("当前所选部件中有不是[生产订单下发]状态,请检查是否已下发."), ExceptionLevel.Error);
            }

            List<DispatchOrderBe> dispatchOrderBes = bqlExecuter.executeSelectStatement(String.format(queryComponentOrderBql, result), new BaseConvertToList<DispatchOrderBe>() {
            });
            bqlExecuter.getOptions().setOptionType(optionType);
            return dispatchOrderBes;
        } else {
            throw new BefException("10002", "当前所选数据ids为空", new Exception("缺少必要参数"), ExceptionLevel.Error);
        }
    }

    public IDbParameter[] getParameters(String ids) {
        Map<String, Object> bqlParams = new LinkedHashMap<>();
        bqlParams.put("partOrderPlanIds", Arrays.asList(ids.split(",")));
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