package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc;

import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity.BlParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc.entity.BlDispatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc.entity.ComponentBatchOrder;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc.entity.ProcessDispatchOrder;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/**
 * @author guozy
 * @title: GenerateDispatchOrder
 * @projectName code
 * @Description 车间生产订单分批ID材质 外径 壁厚 集箱端坡口形式 工地端坡口形式 是否弯管  零件图号 零件类别
 * 1.更新生产订单分批的字段
 * 2.根据车间 零件类别--》标准工序模版 --》根据加工参数 生成派工单
 * @date 2023年12月21日 17:04
 */
public class GenerateDispatchOrderImpl extends BaseServiceImpl {
    private Logger logger = LoggerFactory.getLogger(GenerateDispatchOrderImpl.class);
    private String batchOrderBql = "select co.PROJECTNAME projectName,co.PARTORDERPLANID partOrderPlanId,co.JOBNUMBER jobNumber,co.PARTSDRAWINGNUMBER partsDrawingNumber,co.PARTSDRAWINGNAME partsDrawingName,co.COMPONENTDRAWINGNUMBER componentDrawingNumber,co.COMPONENTDRAWINGNAME componentDrawingName,cbo.BATCHNO batchNo,cbo.id batchComponentOrderId,cbo.QTY qty,cbo.WALLTHICKNESS wallthick,cbo.OUTDIAMETER diameter,cbo.MATERIAL mrl from componentOrder.componentOrder co,componentBatchOrder.componentBatchOrder cbo where co.ID = cbo.COMPONENTORDERID and cbo.id = @componentBatchOrderId";
    //    private String getPartTypeIdBql = "select py.id partTypeId from DGMOMPTDGFGMPARTTYPE py, DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = @partName and py.MomDataType = @partDataType and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0)";
    private String getPartTypeIdBql = "select py.id partTypeId from DGMOMPTDGFGMPARTTYPE py, DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = '%s' and py.MomDataType = '%s' and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0)";
    private List<String> dgFgmPartTypeMetaConfigId = Arrays.asList("28b75b3e-cfcc-4524-9c86-0589cb694ead");

    private String processTemplateStandardBql = "select distinct mbmx.MOMNEEDDISTRIBUTECONTROL xfjk,p.MOMPROCESSNAME processName,p.MOMPROCESSCODE processNo,p.MOMCONTROLPOINT qcPointType,mbmx.MOMSERIALNUMBER processSerialNumber " +
            " from DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMB gxmb left join DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMXB mbmx on gxmb.id = mbmx.PARENTID left join DGMOMGLLJBZGXMB.DGMOMGLLJGXGYCSB gycs  on mbmx.id = gycs.PARENTID left join DgYjyStandardProcess.DgYjyStandardProcess p  on mbmx.MOMPROCESSID = p.ID " +
            " where 1=1 and (gxmb.MOMDATASTATE is null or gxmb.MOMDATASTATE = '0') and (mbmx.MOMDATASTATE is null or mbmx.MOMDATASTATE = '0') and (gycs.MOMDATASTATE is null or gycs.MOMDATASTATE = '0') and gxmb.MOMTEMPLATETYPE = '1' and (gxmb.MOMLSABANDON = '0' or gxmb.MOMLSABANDON is null) and gxmb.MOMFACTORYID = @workShopId and gxmb.MOMPARTCATEGORY = @partTypeId and gxmb.MOMCOMPONENTCATEGORY = @componentTypeName ";

    private String queryDispatchOrderExistBql = "select count(*) COUNT from DGMOMPTDISPATCHORDER where BatchComponentOrderId='%s' and ProcessNo='%s' and HASDELETED='0'";

    /**
     * 生成派工单
     *
     * @param blParam
     */
    public void generateDispatch(BlParam blParam) {
        syncTransaction(new CallBack() {
            @Override
            public void execute() {
                if (Objects.isNull(blParam) || StringUtils.isAnyEmpty(blParam.getComponentBatchOrderId(), blParam.getLjlb(), blParam.getWorkShopId())) {
                    throw new RuntimeException("参数异常!");
                }
                String componentBatchOrderId = blParam.getComponentBatchOrderId();
//                List<IEntityData> dispatchEntityData = getManyByEntityFilter(NameSpaceEnum.dispatchOrder, getEntityFilter(Arrays.asList("batchComponentOrderId","hasDeleted"), Arrays.asList(componentBatchOrderId,"0")));
//                if (!CollectionUtils.isEmpty(dispatchEntityData)) {
//                    logger.error("通过分批订单id:{},查询出该分批订单已生成派工单!", componentBatchOrderId);
//                    return;
//                }
                handleComponentBatchOrder(blParam);
                handleDispatchOrder(blParam);
            }
        });
    }

    public void handleDispatchOrder(BlParam blParam) {
        String componentBatchOrderId = blParam.getComponentBatchOrderId();
        BlDispatchOrder blDispatchOrder = getBlDispatchOrder(componentBatchOrderId);
        blDispatchOrder.setMomWorkshopld(blParam.getWorkShopId());
        String partsDrawingName = blDispatchOrder.getPartsDrawingName();
        String partTypeId = getPartTypeId(partsDrawingName);

        String workShopId = blParam.getWorkShopId();
        String ljlb = blParam.getLjlb();
        List<ProcessDispatchOrder> processDispatchOrders = bqlQuery(processTemplateStandardBql, Arrays.asList(NameSpaceEnum.DGMOMGLLJBZGXMB, NameSpaceEnum.DgYjyStandardProcess), new BaseConvertToList<ProcessDispatchOrder>() {
        }, Arrays.asList("workShopId", "partTypeId", "componentTypeName"), Arrays.asList(workShopId, partTypeId, ljlb));
        if (processDispatchOrders.isEmpty()) {
            throw new RuntimeException(String.format("通过部件质量类型ID:%s,零件类别%s,工厂车间ID%s,查询工序模板和工序为空!", partTypeId, ljlb, workShopId));
        }
        List<BlDispatchOrder> blDispatchOrders = new ArrayList<>();
        processDispatchOrders.forEach(pdo -> {
            BlDispatchOrder newBlDispatchOrder = new BlDispatchOrder();
            BeanUtils.copyProperties(blDispatchOrder, newBlDispatchOrder);
            BeanUtils.copyProperties(pdo, newBlDispatchOrder);

            //判断该分批订单是否已生成该工序的派工单,无则生成
            IBqlExecuter iBqlExecuter = getBqlExecuter();
            OptionType optionType = iBqlExecuter.getOptions().getOptionType();
            iBqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
            Object o = iBqlExecuter.executeScalar(String.format(queryDispatchOrderExistBql, newBlDispatchOrder.getBatchComponentOrderId(), newBlDispatchOrder.getProcessNo()));
            iBqlExecuter.getOptions().setOptionType(optionType);
            if (o == null || Integer.parseInt(String.valueOf(o)) == 0) {
                blDispatchOrders.add(newBlDispatchOrder);
            }
        });
        batchSave(blDispatchOrders, NameSpaceEnum.dispatchOrder);
    }

    public void handleComponentBatchOrder(BlParam blParam) {
        String componentBatchOrderId = blParam.getComponentBatchOrderId();
        checkExistById(componentBatchOrderId, NameSpaceEnum.componentBatchOrder);
        ComponentBatchOrder componentBatchOrder = getById(componentBatchOrderId, NameSpaceEnum.componentBatchOrder, new BaseConverter<ComponentBatchOrder>() {
        });
        componentBatchOrder.setGddkpkxs(blParam.getGddkpkxs());
        componentBatchOrder.setHasBend(blParam.getHasBend());
        componentBatchOrder.setJxdkpkxs(blParam.getJxdkpkxs());
        componentBatchOrder.setHasIssued("1");
        componentBatchOrder.setMaterial(blParam.getMaterial());
        componentBatchOrder.setOutDiameter(new BigDecimal(blParam.getOutDiameter()));
        componentBatchOrder.setWallThickness(new BigDecimal(blParam.getWallThickness()));
        componentBatchOrder.setLayoutStatus("1");
        save(componentBatchOrder, NameSpaceEnum.componentBatchOrder);
    }

    public BlDispatchOrder getBlDispatchOrder(String componentBatchOrderId) {
        List<BlDispatchOrder> blDispatchOrders = bqlQuery(batchOrderBql, Arrays.asList(NameSpaceEnum.componentOrder, NameSpaceEnum.componentBatchOrder), new BaseConvertToList<BlDispatchOrder>() {
        }, Arrays.asList("componentBatchOrderId"), Arrays.asList(componentBatchOrderId));
        if (blDispatchOrders.isEmpty() || blDispatchOrders.size() != 1) {
            throw new RuntimeException("通过分批订单ID[" + componentBatchOrderId + "],查询出" + blDispatchOrders.size() + "个零件订单信息!");
        }
        BlDispatchOrder blDispatchOrder = blDispatchOrders.get(0);
        return blDispatchOrder;
    }

    public String getPartTypeId(String partsDrawingName) {
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        OptionType optionType = iBqlExecuter.getOptions().getOptionType();
        iBqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        List<DynamicResultRow> resultRows = iBqlExecuter.executeSelectStatement(String.format(getPartTypeIdBql, partsDrawingName, "质量"));
        iBqlExecuter.getOptions().setOptionType(optionType);
//        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(getPartTypeIdBql, dgFgmPartTypeMetaConfigId
//                , new IDbParameter[]{
//                        getBqlExecuter().makeInParam("partName", partsDrawingName),
//                        getBqlExecuter().makeInParam("partDataType", "质量")
//                });
        if (CollectionUtils.isEmpty(resultRows)) {
            throw new RuntimeException("通过部件名称[" + partsDrawingName + "],查询不到质量部件类型数据!");
        }
        DynamicResultRow resultRow = resultRows.get(0);
        String partTypeId = (String) resultRow.get("partTypeId");
        return partTypeId;
    }
}
