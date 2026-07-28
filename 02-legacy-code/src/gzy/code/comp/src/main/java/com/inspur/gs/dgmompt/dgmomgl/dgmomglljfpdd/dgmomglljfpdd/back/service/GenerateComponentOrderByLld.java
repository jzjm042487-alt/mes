package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.service;

import com.google.common.base.CharMatcher;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.parameter.clone.CloneParameter;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.caf.db.dbaccess.IDbParameter;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.layout.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.entity.layout.*;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.util.CollectionUtils;

import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author guozy
 * @title: GenerateComponentOrder
 * @projectName code
 * @Description 根据103的落料单生成次大屏、小屏、弯管、备料、订单和分批订单
 * @date 2023年09月05日 10:23
 */
public class GenerateComponentOrderByLld {
    private Logger logger = LoggerFactory.getLogger(GenerateComponentOrderByLld.class);
    private static final String COMMA_SYMBOL = ",";
    private static final String PLUS_SYMBOL = "\\+";
    private static final String HORIZONTAL_LINE = "-";
    private static final String ZH_CN_HORIZONTAL_LINE = "——";

    private String componentOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.componentOrder";
    private String partOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.DGMOMGLCLFSCGL";
    private String dgFgmPartType = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbjlx.dgmomglyjyjcsjbjlx.back.DgFgmPartType";
    private String componentBatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.componentBatchOrder";
    private String bsWeldDetailNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.BsWeldDetail";
    private String bigScreenWeldNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.BigScreenWeld";
    private String smallScreenWeldNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.SmallScreenWeld";
    private String ssWeldDetailNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglljdd.dgmomglljdd.back.SsWeldDetail";
    private List<String> lldMetaConfigId = Arrays.asList("797fe1e0-1500-4ae5-8b3e-a1ec70177f52");
    private List<String> dgFgmPartTypeMetaConfigId = Arrays.asList("28b75b3e-cfcc-4524-9c86-0589cb694ead");

    private String getPartTypeIdBql = "select py.id partTypeId from DGMOMPTDGFGMPARTTYPE py, DGMOMPTDGYJYPARTMATE pm where py.ID = pm.PARENTID and pm.MOMPARTNAME = '%s' and py.MomDataType = '%s' and (py.MOMDATASTATE is null or py.MOMDATASTATE = 0) and (pm.MOMDATASTATE is null or pm.MOMDATASTATE = 0) and py.MOMWORKSHOP = '%s'";
    private String updateHasGenerateComponentOrderStatusBql = "update DGMOMGLLXLLD.DGMOMGLLXLLD set hasGenerated = '1' where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    private String queryLldBql = "select MOMPARTORDERPLANID from DGMOMGLLXLLD.DGMOMGLLXLLD where MOMDATASTATE = '0' and (hasGenerated = '0' or hasGenerated is null) and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    //备料
    private String blBql = "select MOMMERGELENGTH mergeLength,MOMLEFTMARGIN  leftMargin,MOMRIGHTMARGIN rightMargin,  MOMLOWERMARGIN lowerMargin, MOMUPPERMARGIN upperMargin,MOMMATERIAL material,MOMSPECIFICATION specification,MOMCOMPONENTID momComponentId,ID id,MOMPARTORDERPLANID partOrderPlanId,MomJobNumber jobNumber,MomPartDrawingNo partsDrawingNumber,MomComponentDrawingNo componentDrawingNumber,MomBlankinglength requiredLength,MomDesignNumber requiredNum,MomDesignLength length from DGMOMGLLXLLD.DGMOMGLLXLLDBL where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    //自动焊
    private String zdhBql = "select MOMMATERIAL material,MOMSPECIFICATION specification,MOMBY10 mergeLength,MomBy3 mergeForm,MomMergeMaterials mergeMaterials,PARENTID parentId,ID id,MOMISBENDING isBending,MOMSCREENNUMBER screenNumber,MOMSPLICINGSCREENGROUP splicingScreenGroup,MOMSPLICINGSCREENORDER splicingScreenOrder,MOMHANDWELDING handWelding,MOMCOMPONENTID momComponentId,MOMPARTORDERPLANID partOrderPlanId,MOMJOBNUMBER jobNumber,MOMPARTDRAWINGNO partsDrawingNumber,MOMCOMPONENTDRAWINGNO componentDrawingNumber,MOMSMALLSCREENFORM smallScreenForm,MOMSPLICINGSCREENFORM splicingScreenForm,MOMFLATSTEELLENGTH flatSteelLength,MomSketchNo sketchNo,MomRequiredNumber requiredNum,MOMREQUIREDLENGTH requiredLength from DGMOMGLLXLLD.DGMOMGLLXLLDZDH where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    //弯管
    private String wgBql = "select MOMMATERIAL material,MOMSPECIFICATION specification,MOMMERGELENGTH mergeLength,MOMLEFTSTRAIGHTLENGTH leftMargin,MOMRIGHTSTRAIGHTLENGTH rightMargin,MOMLOWERSTRAIGHTLENGTH lowerMargin,MOMUPPERSTRAIGHTLENGTH upperMargin,MOMCOMPONENTID momComponentId,MOMLEFTSTRAIGHTLENGTH leftStraightLength,MOMRIGHTSTRAIGHTLENGTH rightStraightLength,MOMUPPERSTRAIGHTLENGTH upperStraightLength,MOMLOWERSTRAIGHTLENGTH lowerStraightLength,ID id,MOMPARTORDERPLANID partOrderPlanId,MomJobNumber jobNumber,MomPartDrawingNo partsDrawingNumber,MomComponentDrawingNo componentDrawingNumber,MomTubePanelDrawingNo tubePanelDrawingNo,MomHoleAssemblyNo holeAssemblyNo,MomBendDrawingNo bendDrawingNo,MOMBLANKINGLENGTH requiredLength,MomRequiredNumber requiredNum,MomElbowHeadNumber elbowHeadNumber,MomBendingRadius bendingRadius from DGMOMGLLXLLD.DGMOMGLLXLLDWG where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";

    private String kzjBql = "select MOMMATERIAL material,MOMSPECIFICATION specification,MOMCOMPONENTID momComponentId,ID id,MOMPARTORDERPLANID partOrderPlanId,MomJobNumber jobNumber,MomPartDrawingNo partsDrawingNumber,MomComponentDrawingNo componentDrawingNumber,MomTubePanelDrawingNo tubePanelDrawingNo,MomHoleAssemblyNo holeAssemblyNo,MomBendDrawingNo bendDrawingNo,MomRequiredlength requiredLength,MomRequiredNumber requiredNum from DGMOMGLLXLLD.DGMOMGLLXLLDKZJ where MOMDATASTATE = '0' and MOMPARTORDERPLANID in (@partPlanOrderIds)";
    private String processTemplateStandardBql = "select distinct mbmx.MOMPROCESSID processId,mbmx.MOMNEEDDISTRIBUTECONTROL xfjk,gycs.MOMPROCESSPARAMETERNAME processParameterName,mbmx.MOMSERIALNUMBER serialNumber " +
            " from DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMB gxmb left join DGMOMGLLJBZGXMB.DGMOMGLLJBZGXMXB mbmx on gxmb.id = mbmx.PARENTID left join DGMOMGLLJBZGXMB.DGMOMGLLJGXGYCSB gycs  on mbmx.id = gycs.PARENTID left join DgYjyStandardProcess.DgYjyStandardProcess p  on mbmx.MOMPROCESSID = p.ID " +
            " where 1=1 and (gxmb.MOMDATASTATE is null or gxmb.MOMDATASTATE = '0') and (mbmx.MOMDATASTATE is null or mbmx.MOMDATASTATE = '0') and (gycs.MOMDATASTATE is null or gycs.MOMDATASTATE = '0') and gxmb.MOMTEMPLATETYPE = '1' and (gxmb.MOMLSABANDON = '0' or gxmb.MOMLSABANDON is null) and p.MOMAFFILIATEDFACTORY = @workShopId and gxmb.MOMPARTCATEGORY = @partTypeId and gxmb.MOMCOMPONENTCATEGORY = @componentTypeName ";

    private List<String> processTemplateStandardMetaId = Arrays.asList("9717922d-aec3-403d-a899-f395728bb066", "c2744734-4955-46ce-b6fe-f3906d72bbb5");

    private String dgYjyStandardProcessNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjbzgx.dgmomglyjyjcsjbzgx.back.DgYjyStandardProcess";

    private String dispatchOrderNameSpace = "com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzpg.dgmomglhqysczxbzpg.back.dispatchOrder";
    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    public IStandardLcp getLcp(String nameSpace) {
        IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
        return lcp;
    }


    private void setWorkHour(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam, Process process, DispatchOrderBe dispatchOrderBe) {
        List<ProcessTime> processTimes = process.getProcessTimes();
        if (!CollectionUtils.isEmpty(processTimes)) {
            String mommaterial = componentOrderParam.getMommaterial();
            BigDecimal wallThickness = componentBatchOrderBe.getWallThickness();
            BigDecimal outDiameter = componentBatchOrderBe.getOutDiameter();
            for (ProcessTime processTime : processTimes) {
                BigDecimal momod = processTime.getMomod();
                BigDecimal momsch = processTime.getMomsch();
                String mommaterialquality = processTime.getMommaterialquality();

                if (mommaterial.equalsIgnoreCase(mommaterialquality)
                        && (wallThickness.compareTo(momsch == null ? BigDecimal.ZERO : momsch) == 0)
                        && (outDiameter.compareTo(momod == null ? BigDecimal.ZERO : momod) == 0)
                ) {
                    dispatchOrderBe.setDiameter(outDiameter.toString());
                    dispatchOrderBe.setWallthick(wallThickness.toString());
                    dispatchOrderBe.setSingleManHour(!org.springframework.util.StringUtils.hasText(processTime.getMomtakttime()) ? BigDecimal.ZERO : new BigDecimal(processTime.getMomtakttime()));
                    dispatchOrderBe.setQuasiManHour(!org.springframework.util.StringUtils.hasText(processTime.getMomzjtime()) ? BigDecimal.ZERO : new BigDecimal(processTime.getMomzjtime()));
                    break;
                }
            }
        }
    }

    public void saveDispatchOrder(DispatchOrderBe dispatchOrderBe) {
        IStandardLcp lcp = getLcp(dispatchOrderNameSpace);
        IEntityData iEntityData = lcp.retrieveDefault();
        dispatchOrderBe.setId(iEntityData.getID());
        LcpEntityDataUtils.generateByBe(iEntityData, dispatchOrderBe);
        lcp.save();
    }

    public List<DynamicResultRow> queryProcessTemplateStandardProcessIds(String partsTypeId, String componentType, String workShopId) {
        List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(processTemplateStandardBql, processTemplateStandardMetaId
                , new IDbParameter[]{
                        getBqlExecuter().makeInParam("partTypeId", partsTypeId),
                        getBqlExecuter().makeInParam("componentTypeName", componentType),
                        getBqlExecuter().makeInParam("workShopId", workShopId)
                });
        return resultRows;
    }

    public void saveDispatchByProcessId(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam, String processId, String xfjk) {
        if (org.springframework.util.StringUtils.hasText(processId)) {
            Process process = getProcess(processId);
            if (process == null) {
                throw new RuntimeException("通过工序ID[" + processId + "],查询不到标准工序数据,请检查工序模板明细绑定的工序是否存在.");
            }
            DispatchOrderBe dispatchOrderBe = new DispatchOrderBe();
            dispatchOrderBe.setXfjk(xfjk);
            dispatchOrderBe.setPartsDrawingNumber(componentOrderParam.getPartsDrawingNumber());
            dispatchOrderBe.setJobNumber(componentOrderParam.getJobNumber());
            dispatchOrderBe.setPartsDrawingName(componentOrderParam.getPartsDrawingName());
            dispatchOrderBe.setProjectName(componentOrderParam.getProjectName());
            dispatchOrderBe.setProcessSerialNumber(componentOrderParam.getSerialNumber());
            dispatchOrderBe.setMrl(componentOrderParam.getMommaterial());
            dispatchOrderBe.setComponentDrawingNumber(componentOrderParam.getComponentDrawingNumber());
            dispatchOrderBe.setComponentDrawingName(componentOrderParam.getComponentDrawingName());

//            dispatchOrderBe.setWallthick(componentBatchOrderBe.getWallThickness().toString());
//            dispatchOrderBe.setDiameter(componentBatchOrderBe.getOutDiameter().toString());
            dispatchOrderBe.setPartOrderPlanId(componentBatchOrderBe.getMomPartOrderPlanId());

            dispatchOrderBe.setMomWorkshopld(componentBatchOrderBe.getMomWorkshopld());
            dispatchOrderBe.setQty(componentBatchOrderBe.getQty());
            dispatchOrderBe.setBatchComponentOrderId(componentBatchOrderBe.getId());
            dispatchOrderBe.setProcessName(process.getMomProcessName());
            dispatchOrderBe.setProcessNo(process.getMomProcessCode());
            dispatchOrderBe.setProcessContent(process.getMomProcessContent());
            dispatchOrderBe.setQcPointType(org.springframework.util.StringUtils.isEmpty(process.getMomControlPoint()) ? "9" : process.getMomControlPoint());
            //材质 壁厚 外径比较
            setWorkHour(componentBatchOrderBe, componentOrderParam, process, dispatchOrderBe);

            saveDispatchOrder(dispatchOrderBe);
        }
    }


    public Process getProcess(String processId) {
        IStandardLcp lcp = getLcp(dgYjyStandardProcessNameSpace);
        RespectiveRetrieveResult retrieve = lcp.retrieve(processId);
        if (retrieve == null || retrieve.getData() == null) {
            throw new RuntimeException("通过标准工序模板查询出的工序ID[" + processId + "],查询不到标准工序基础数据.");
        }
        IEntityData data = retrieve.getData();
        BaseConverter<Process> processBaseConverter = new BaseConverter<Process>() {
        };
        Process process = processBaseConverter.convert(data);
        return process;
    }


    public void generateDispatchOrder(ComponentBatchOrderBe componentBatchOrderBe, ComponentOrderParam componentOrderParam) {
        String workShopId = componentOrderParam.getWorkShopId();
        List<DynamicResultRow> resultRows = queryProcessTemplateStandardProcessIds(componentOrderParam.getPartsTypeId(), componentOrderParam.getComponentType(), workShopId);
        if (CollectionUtils.isEmpty(resultRows)) {
            logger.error("通过部件质量类型ID:{},零件类别{},工厂车间ID{},查询工序模板和工序为空!", componentOrderParam.getPartsTypeId(), componentOrderParam.getComponentType(), workShopId);
            return;
        }

        Class<? extends ComponentOrderParam> aClass = componentOrderParam.getClass();
        for (DynamicResultRow resultRow : resultRows) {
            String processId = (String) resultRow.get("processId");
            String processParameterName = (String) resultRow.get("processParameterName");
            String serialNumber = (String) resultRow.get("serialNumber");
            String xfjk = (String) resultRow.get("xfjk");
            componentOrderParam.setSerialNumber(serialNumber);
            if (org.springframework.util.StringUtils.hasText(processParameterName)) {
                try {
                    logger.error("工艺参数名称: " + processParameterName);
                    String otherCode = Wg.getOtherCodeByDesc(processParameterName);
                    if (StringUtils.isEmpty(otherCode)) {
                        logger.error("工艺参数枚举对应为空: " + processParameterName);
                        continue;
                    }
                    Method declaredMethod = aClass.getDeclaredMethod("get" + otherCode.substring(0, 1).toUpperCase() + otherCode.substring(1));
                    String wgValue = (String) declaredMethod.invoke(componentOrderParam);
                    if (org.springframework.util.StringUtils.hasText(wgValue)) {
                        saveDispatchByProcessId(componentBatchOrderBe, componentOrderParam, processId, xfjk);
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            } else {
                saveDispatchByProcessId(componentBatchOrderBe, componentOrderParam, processId, xfjk);
            }
        }
    }

    /**
     * 部件订单ID
     *
     * @param allPartOrderPlanIds
     */
    public synchronized void generateComponentOrder(List<String> allPartOrderPlanIds) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            IStandardLcp componentOrderLcp = LcpFactoryManagerUtils.createLcp(componentOrderNameSpace);
            IStandardLcp componentBatchOrderLcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderNameSpace);
            if (allPartOrderPlanIds.isEmpty()) {
                throw new RuntimeException("参数异常!");
            }
            tran.begin(TransactionPropagation.REQUIRED);
            //1、分别查询 自动焊、弯管、备料的落料单
            List<DynamicResultRow> resultRows = getBqlExecuter().executeSelectStatement(queryLldBql, lldMetaConfigId, getBqlExecuter().makeInParam("partPlanOrderIds", allPartOrderPlanIds));
            if (!CollectionUtils.isEmpty(resultRows)) {
                IDbParameter partPlanOrderIdsDbp = getBqlExecuter().makeInParam("partPlanOrderIds", allPartOrderPlanIds);
                List<ZdhData> zdhDataList = getZdhData(partPlanOrderIdsDbp);
                List<WgData> wgDataListTemp = getBqlExecuter().executeSelectStatement(wgBql, lldMetaConfigId, new BaseConvertToList<WgData>() {
                }, partPlanOrderIdsDbp);
                List<WgData> kzjDataListTemp = getBqlExecuter().executeSelectStatement(kzjBql, lldMetaConfigId, new BaseConvertToList<WgData>() {
                }, partPlanOrderIdsDbp);
                // set 孔组件 弯管
                List<WgData> wgDataList = setWgDataType(wgDataListTemp, kzjDataListTemp);
                List<BlData> blDataList = getBqlExecuter().executeSelectStatement(blBql, lldMetaConfigId, new BaseConvertToList<BlData>() {
                }, partPlanOrderIdsDbp);

                Map<String, String> partOrderId2MrlSpec = blDataList.stream().collect(Collectors.toMap(f -> f.getPartOrderPlanId(), s -> (StringUtils.isEmpty(s.getMaterial()) ? "" : s.getMaterial()) + "," + (StringUtils.isEmpty(s.getSpecification()) ? "" : s.getSpecification()), (key1, key2) -> key2));

                //2、按工号 部件图号 零件图号 分组
                if (!CollectionUtils.isEmpty(zdhDataList)) {
                    preGenerateZdhData(componentOrderLcp, componentBatchOrderLcp, zdhDataList, partOrderId2MrlSpec);
                }
                if (!CollectionUtils.isEmpty(wgDataList)) {
                    Map<String, List<WgData>> wgGroup = wgDataList.stream().collect(Collectors.groupingBy(wg -> wg.getPartOrderPlanId() + "," + wg.getJobNumber() + "," + wg.getPartsDrawingNumber() + "," + wg.getTubePanelDrawingNo()));
                    for (String key : wgGroup.keySet()) {
                        //4.3 弯管：孔组件 挖孔的每条数据生成零件订单
                        generateByWgData(partOrderId2MrlSpec, wgGroup.get(key), componentOrderLcp, componentBatchOrderLcp);
                    }
                }
                if (!CollectionUtils.isEmpty(blDataList)) {
                    Map<String, List<BlData>> blGroup = blDataList.stream().collect(Collectors.groupingBy(bl -> bl.getPartOrderPlanId() + "," + bl.getJobNumber() + "," + bl.getPartsDrawingNumber() + "," + bl.getComponentDrawingNumber()));
                    for (String key : blGroup.keySet()) {
                        //4.4 备料: 每条数据生成零件订单
                        generateByBlData(partOrderId2MrlSpec, blGroup.get(key), componentOrderLcp, componentBatchOrderLcp);
                    }
                }
                getBqlExecuter().executeBqlStatement(updateHasGenerateComponentOrderStatusBql, lldMetaConfigId, partPlanOrderIdsDbp);
            }
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            logger.error("GenerateComponentOrderByLld执行异常: " + e.getMessage());
            throw e;
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    public void preGenerateZdhData(IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp, List<ZdhData> zdhDataList, Map<String, String> partOrderId2MrlSpec) {
        Map<String, List<ZdhData>> zdhGroup = zdhDataList.stream().collect(Collectors.groupingBy(zdh -> zdh.getPartOrderPlanId() + "," + zdh.getJobNumber() + "," + zdh.getPartsDrawingNumber() + "," + zdh.getComponentDrawingNumber()));
        for (String key : zdhGroup.keySet()) {
            //4、生成零件订单,并维护零件订单父子级关系
            //4.1 小屏： 以,分隔 -> 收尾小屏 ，扁钢间隔; 如5,5：生成两个零件订单;生成两个小屏拼法;生成小屏拼法详情(5小屏,4扁钢)
            //4.2 次大屏：以+分隔 -> + 代表一根扁钢; 如 5+5 : 生成一个零件订单;生成一个次大屏拼法;生成次大屏拼法(1次大屏,1扁钢)

            generateByZdhData(partOrderId2MrlSpec, zdhGroup.get(key)
                    , componentOrderLcp, componentBatchOrderLcp);
        }
    }

    public void preGenerateZdhData(IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp, List<ZdhData> zdhDataList) {
        Map<String, String> partOrderId2MrlSpec = zdhDataList.stream().collect(Collectors.toMap(f -> f.getPartOrderPlanId(), s -> (StringUtils.isEmpty(s.getMaterial()) ? "" : s.getMaterial()) + "," + (StringUtils.isEmpty(s.getSpecification()) ? "" : s.getSpecification()), (key1, key2) -> key2));
        Map<String, List<ZdhData>> zdhGroup = zdhDataList.stream().collect(Collectors.groupingBy(zdh -> zdh.getPartOrderPlanId() + "," + zdh.getJobNumber() + "," + zdh.getPartsDrawingNumber() + "," + zdh.getComponentDrawingNumber()));
        for (String key : zdhGroup.keySet()) {
            //4、生成零件订单,并维护零件订单父子级关系
            //4.1 小屏： 以,分隔 -> 收尾小屏 ，扁钢间隔; 如5,5：生成两个零件订单;生成两个小屏拼法;生成小屏拼法详情(5小屏,4扁钢)
            //4.2 次大屏：以+分隔 -> + 代表一根扁钢; 如 5+5 : 生成一个零件订单;生成一个次大屏拼法;生成次大屏拼法(1次大屏,1扁钢)

            generateByZdhData(partOrderId2MrlSpec, zdhGroup.get(key)
                    , componentOrderLcp, componentBatchOrderLcp);
        }
    }

    public List<ZdhData> getZdhData(IDbParameter partPlanOrderIdsDbp) {
        List<ZdhData> zdhDataList = getBqlExecuter().executeSelectStatement(zdhBql, lldMetaConfigId, new BaseConvertToList<ZdhData>() {
        }, partPlanOrderIdsDbp);
        return zdhDataList;
    }

    private List<WgData> setWgDataType(List<WgData> wgDataList, List<WgData> kzjDataList) {
        List<WgData> wgDatas = new ArrayList<>();
        if (!CollectionUtils.isEmpty(wgDataList)) {
            wgDataList.forEach(wgData -> wgData.setWgType("1"));
            wgDatas.addAll(wgDataList);
        }
        if (!CollectionUtils.isEmpty(kzjDataList)) {
            kzjDataList.forEach(wgData -> wgData.setWgType("0"));
            wgDatas.addAll(kzjDataList);
        }
        return wgDatas;
    }

    public void generateByBlData(Map<String, String> partOrderId2MrlSpec, List<BlData> blData, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        for (BlData blDatum : blData) {
            String targetComponentName = "管段";
            int qty = blDatum.getRequiredNum();
            Integer requiredLength = blDatum.getRequiredLength();
            String partOrderPlanId = blDatum.getPartOrderPlanId();
            String momcomponentid = blDatum.getMomComponentId();
            checkComponentId(momcomponentid);
            //3、查询部件订单
            Component component = getComponentByKey(partOrderPlanId, momcomponentid);
            String sourceId = component.getSourceId();
            String componentDrawingName = component.getComponentDrawingName();
            //零件订单
            IEntityData toDb = componentOrderLcp.retrieveDefault();
            String blComponentOrderId = toDb.getID();
            doGenerateComponentOrder(momcomponentid, sourceId, componentDrawingName, blComponentOrderId, "管子", "5", "", "", componentOrderLcp, blDatum);
            //零件分批订单
            IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String componentBatchOrderTargetId = componentBatchOrderToDb.getID();

            //生成派工单
            String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
            String mrl = blDatum.getMaterial();
            String spec = blDatum.getSpecification();
            /*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                String[] split = mrlAndSpec.split(",");
                mrl = split[0];
                spec = split[1];
            }*/
            ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(blDatum.getMergeLength(), partOrderPlanId, componentBatchOrderTargetId, targetComponentName, spec, mrl, qty, requiredLength);
            doGenerateComponentBatchOrder(componentBatchOrderBe, sourceId, partOrderPlanId, componentBatchOrderTargetId, Arrays.asList(blComponentOrderId), componentBatchOrderLcp, "1");

            ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
            componentOrderParam.setComponentDrawingNumber(component.getComponentDrawingNumber());
            componentOrderParam.setComponentDrawingName(getComponentDrawingName(component.getComponentDrawingName(), targetComponentName));

            //倒角派工单
//            setDJParam(componentOrderParam, blDatum.getLeftMargin(), blDatum.getRightMargin(), blDatum.getLowerMargin(), blDatum.getUpperMargin());
            generateDispatchOrder(componentBatchOrderBe, componentOrderParam);
        }
    }

    public void generateByWgData(Map<String, String> partOrderId2MrlSpec, List<WgData> wgData, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        ////4.3.1 合批规格： 工号	部件图号	弯管图号   左侧直管段长度	右侧直管段长度	 弯曲半径  弯头数量  管子长度
        Set<String> holeAssemblyNos = new HashSet<>();
        String partOrderPlanId = wgData.get(0).getPartOrderPlanId();
        List<WgData> kzjData = wgData.stream().filter(wg -> "0".equals(wg.getWgType())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(kzjData)) {
            String sourceId = "";
            String targetComponentName = "孔组件";
            Component component = null;
            for (WgData kzj : kzjData) {
                String holeAssemblyNo = kzj.getHoleAssemblyNo();
                if (holeAssemblyNos.contains(holeAssemblyNo)) {
                    continue;
                }
                holeAssemblyNos.add(holeAssemblyNo);
                String momcomponentid = kzj.getMomComponentId();
                checkComponentId(momcomponentid);
                //3、查询部件订单
                component = getComponentByKey(partOrderPlanId, momcomponentid);
                sourceId = component.getSourceId();
                String componentDrawingName = component.getComponentDrawingName();
                //零件订单 孔组件
                IEntityData toDb = componentOrderLcp.retrieveDefault();
                String wgComponentOrderId = toDb.getID();
                doGenerateComponentOrder(momcomponentid, sourceId, componentDrawingName, 1, wgComponentOrderId
                        , targetComponentName
                        , "3", "", ""
                        , componentOrderLcp, kzj);
                //零件分批订单 孔组件
                IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
                String componentBatchOrderTargetId = componentBatchOrderToDb.getID();

                //生成派工单
                String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
                String mrl = kzj.getMaterial();
                String spec = kzj.getSpecification();
                /*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                    String[] split = mrlAndSpec.split(",");
                    mrl = split[0];
                    spec = split[1];
                }*/
                ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(kzj.getMergeLength(), partOrderPlanId, componentBatchOrderTargetId, targetComponentName, spec, mrl, 1, kzj.getRequiredLength());
                doGenerateComponentBatchOrder(componentBatchOrderBe, sourceId, partOrderPlanId, componentBatchOrderTargetId, Arrays.asList(wgComponentOrderId), componentBatchOrderLcp, "1");

                ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
                componentOrderParam.setComponentDrawingNumber(component.getComponentDrawingNumber());
                componentOrderParam.setComponentDrawingName(getComponentDrawingName(component.getComponentDrawingName(), targetComponentName));
                generateDispatchOrder(componentBatchOrderBe, componentOrderParam);
            }
        }

        List<WgData> wgDatas = wgData.stream().filter(wg -> "1".equals(wg.getWgType())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(wgDatas)) {
            List<String> componentOrderIds = new ArrayList<>();
            String sourceId = "";
            String targetComponentName = "弯管";
            Component component = null;
            for (WgData wg : wgDatas) {
                componentOrderIds.clear();
                String momcomponentid = wg.getMomComponentId();
                checkComponentId(momcomponentid);
                //3、查询部件订单
                component = getComponentByKey(partOrderPlanId, momcomponentid);
                sourceId = component.getSourceId();
                String componentDrawingName = component.getComponentDrawingName();
                //零件订单
                IEntityData toDb = componentOrderLcp.retrieveDefault();
                String wgComponentOrderId = toDb.getID();
                componentOrderIds.add(wgComponentOrderId);
                doWgGenerateComponentOrder(momcomponentid, sourceId, componentDrawingName, wgComponentOrderId
                        , targetComponentName
                        , "7", "", ""
                        , componentOrderLcp, wg);

                if (!componentOrderIds.isEmpty()) {
                    //零件分批订单
                    IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
                    String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
                    //生成派工单
                    String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
                    String mrl = wg.getMaterial();
                    String spec = wg.getSpecification();
                    /*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                        String[] split = mrlAndSpec.split(",");
                        mrl = split[0];
                        spec = split[1];
                    }*/
                    ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(wg.getMergeLength(), partOrderPlanId, componentBatchOrderTargetId, targetComponentName, spec, mrl, wg.getRequiredNum(), wg.getRequiredLength());
                    doGenerateComponentBatchOrder(componentBatchOrderBe, sourceId, partOrderPlanId, componentBatchOrderTargetId, componentOrderIds, componentBatchOrderLcp, "1");
                    //倒角派工单

                    ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
                    componentOrderParam.setComponentDrawingNumber(wg.getComponentDrawingNumber());
                    componentOrderParam.setComponentDrawingName(getComponentDrawingName(component.getComponentDrawingName(), targetComponentName));

//                    setDJParam(componentOrderParam, wd.getLeftMargin(), wd.getRightMargin(), wd.getLowerMargin(), wd.getUpperMargin());
                    generateDispatchOrder(componentBatchOrderBe, componentOrderParam);
                }
            }
        }

    }

    private void setDJParam(ComponentOrderParam componentOrderParam, BigDecimal leftMargin, BigDecimal rightMargin
            , BigDecimal lowerMargin, BigDecimal upperMargin) {
        if (Objects.nonNull(leftMargin) && Objects.nonNull(rightMargin)) {
            return;
        }
        if (Objects.isNull(leftMargin) && Objects.isNull(rightMargin)) {
            if (Objects.isNull(upperMargin)) {
                componentOrderParam.setMomleftchamfer("1");
            }
            if (Objects.isNull(lowerMargin)) {
                componentOrderParam.setMomrightchamfer("1");
            }
        } else {
            if (Objects.isNull(leftMargin)) {
                componentOrderParam.setMomleftchamfer("1");
            }
            if (Objects.isNull(rightMargin)) {
                componentOrderParam.setMomrightchamfer("1");
            }
        }
    }

    public Component getComponentByKey(String partOrderId, String momcomponentid) {
        //3、查询部件订单
        IEntityData iEntityData = queryPartPlanOrder(partOrderId, momcomponentid);
        String sourceId = iEntityData.getID();
        String componentDrawingName = (String) iEntityData.getValue("componentDrawingName");
        String componentDrawingNumber = (String) iEntityData.getValue("componentDrawingNumber");
        return new Component(sourceId, componentDrawingNumber, componentDrawingName);
    }

    public void generateByZdhData(Map<String, String> partOrderId2MrlSpec, List<ZdhData> zdhData, IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        /**
         * 2024/01/08
         * 1、修改[小屏形式]逻辑：数量1*小屏形式1,数量2*小屏形式2
         * 2、新增[拼评组，拼评顺序]逻辑：2.1)新增拼屏组订单，此订单为原同组次大屏订单的父级; 2.2)次大屏拼法新增顺序号、拼屏组)
         * 3、新增[成排弯]逻辑：如是成排弯，3.1)则零件订单表新增成排弯标识，3.2)查询成排弯标准工序 直接生成派工单 派工单明细
         * 4、[手工装焊]逻辑：如手动焊有值,则生成物料消耗数据
         * 5、其他：小屏形式如果是1  就不生成小屏,拼屏形式只有一个的情况的下，不生成次大屏
         */

        List<ZdhData> groupZdhData = zdhData.stream().filter(zd -> StringUtils.isNotEmpty(zd.getSplicingScreenGroup()) && zd.getSplicingScreenOrder() != null).collect(Collectors.toList());
        List<ZdhData> singleZdhData = zdhData.stream().filter(zd -> StringUtils.isEmpty(zd.getSplicingScreenGroup())).collect(Collectors.toList());
        String splicingScreenGroupComponentOrderId = null;
        Component componentSplicingScreen = null;
        if (!CollectionUtils.isEmpty(groupZdhData)) {
            componentSplicingScreen = new Component();
            Map<String, List<ZdhData>> groupToList = groupZdhData.stream().collect(Collectors.groupingBy(ZdhData::getSplicingScreenGroup));
            //生成分组次大屏 零件订单 分批订单
            for (String groupNo : groupToList.keySet()) {
                List<ZdhData> zdG = groupToList.get(groupNo);
                splicingScreenGroupComponentOrderId = insertSplicingScreenGroupComponentOrder(zdG.stream().map(ZdhData::getSplicingScreenForm).collect(Collectors.joining("+")), componentSplicingScreen, partOrderId2MrlSpec, componentOrderLcp, componentBatchOrderLcp, zdG.get(0));
                doGenerateZdhData(true, componentSplicingScreen, splicingScreenGroupComponentOrderId, partOrderId2MrlSpec, zdG, componentOrderLcp, componentBatchOrderLcp);
            }

        }
        if (!CollectionUtils.isEmpty(singleZdhData)) {
            doGenerateZdhData(false, componentSplicingScreen, "", partOrderId2MrlSpec, singleZdhData, componentOrderLcp, componentBatchOrderLcp);
        }

    }

    public void doGenerateZdhData(boolean orderGroup, Component componentSplicingScreen, String splicingScreenGroupComponentOrderId
            , Map<String, String> partOrderId2MrlSpec, List<ZdhData> zdhData
            , IStandardLcp componentOrderLcp, IStandardLcp componentBatchOrderLcp) {
        IStandardLcp bigScreenWeldLcp = LcpFactoryManagerUtils.createLcp(bigScreenWeldNameSpace);
        ZdhData zdhDataAnyOne = zdhData.get(0);
        String partOrderPlanId = zdhDataAnyOne.getPartOrderPlanId();
        //相同 工号 部件图号 零件图号
        Map<String, SmallWeldGroupData> requiredLengthAndSmallScreen2SmallWeldGroup = new HashMap<>();
        Component component = null;
        String sourceId = "";
        int smallScreenOrder = 0;
        for (ZdhData zdhDatum : zdhData) {
            String smallScreenForm = zdhDatum.getSmallScreenForm();
            String splicingScreenForm = zdhDatum.getSplicingScreenForm();
            logger.error("小屏形式:" + smallScreenForm + ";拼屏形式:" + splicingScreenForm);
            if (StringUtils.isEmpty(splicingScreenForm)) {
                throw new RuntimeException(String.format("工号:%s,部件图号:s%,零件图号:s%;拼屏形式为空!", zdhDatum.getJobNumber(), zdhDatum.getPartsDrawingNumber(), zdhDatum.getComponentDrawingNumber()));
            }
            String splicingScreenOrder = String.valueOf(zdhDatum.getSplicingScreenOrder() == null ? -1 : zdhDatum.getSplicingScreenOrder());
            smallScreenForm = smallScreenForm.replaceAll("\\，", COMMA_SYMBOL);
            if (generateSplicingScreen(splicingScreenForm)) {
                Integer requiredNum = zdhDatum.getRequiredNum();
                Integer requiredLength = zdhDatum.getRequiredLength();
                Integer flatSteelLength = zdhDatum.getFlatSteelLength();

                String isBending = zdhDatum.getIsBending();
                //次大屏
                String[] splicingScreenFormArr = splicingScreenForm.split(PLUS_SYMBOL);
                int countByChar = getCountByChar(splicingScreenForm, PLUS_SYMBOL);
                int qty = zdhDatum.getScreenNumber();
                String targetComponentName = "次大屏";

                String momcomponentid = zdhDatum.getMomComponentId();
                checkComponentId(momcomponentid);
                //3、查询部件订单
                component = getComponentByKey(partOrderPlanId, momcomponentid);
                sourceId = component.getSourceId();

                setComponentOrderBlankingId(componentOrderLcp, zdhDataAnyOne.getParentId(), sourceId);

                String componentDrawingName = component.getComponentDrawingName();
                String componentDrawingNumber = component.getComponentDrawingNumber();
                //4.1 次大屏零件订单：以+分隔 -> + 代表一根扁钢; 如 5+5 : 生成一个零件订单;生成一个次大屏拼法;生成次大屏拼法(1次大屏,1扁钢)
                //零件订单
                IEntityData toDb = componentOrderLcp.retrieveDefault();
                String bigScreenWeldComponentOrderId = toDb.getID();
                doGenerateZdhComponentOrder(momcomponentid,
                        StringUtils.isNotEmpty(splicingScreenGroupComponentOrderId) ? splicingScreenGroupComponentOrderId : sourceId,
                        componentDrawingName, requiredNum,
                        requiredLength, qty, bigScreenWeldComponentOrderId,
                        targetComponentName, "1", "", ""
                        , componentOrderLcp, splicingScreenForm
                        , isBending
                        , splicingScreenOrder, zdhDatum
                );

                //零件分批订单
                IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
                String componentBatchOrderTargetId = componentBatchOrderToDb.getID();
                //生成派工单
                String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
                String mrl = zdhDatum.getMaterial();
                String spec = zdhDatum.getSpecification();
                /*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                    String[] split = mrlAndSpec.split(",");
                    mrl = split[0];
                    spec = split[1];
                }*/
                List<ComponentBatchOrderBe> cbos = new ArrayList<>();
                ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(zdhDatum.getMergeLength(), partOrderPlanId, componentBatchOrderTargetId, targetComponentName, spec, mrl, qty, requiredLength);
                doGenerateComponentBatchOrderByQty(cbos, componentBatchOrderBe, StringUtils.isNotEmpty(splicingScreenGroupComponentOrderId) ? splicingScreenGroupComponentOrderId : sourceId, partOrderPlanId, Arrays.asList(bigScreenWeldComponentOrderId), componentBatchOrderLcp, "1");

                ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
                componentOrderParam.setComponentDrawingNumber(componentDrawingNumber);
                componentOrderParam.setComponentDrawingName(getComponentDrawingName(componentDrawingName, targetComponentName));
                if ("1".equals(zdhDatum.getIsBending())) {
                    componentOrderParam.setCpw("1");
                }
                for (ComponentBatchOrderBe cbo : cbos) {
                    generateDispatchOrder(cbo, componentOrderParam);
                }

                //次大屏拼法主表
                IEntityData iEntityData = bigScreenWeldLcp.retrieveDefault();
                String bigScreenWeldId = iEntityData.getID();
                doGenerateBigScreenWeld(bigScreenWeldComponentOrderId, componentBatchOrderTargetId, iEntityData, bigScreenWeldId, bigScreenWeldLcp, zdhDatum.getSplicingScreenOrder(), zdhDatum.getSplicingScreenGroup());
                //次大屏拼法详情
                doGenerateBsWeldDetail(zdhDatum, requiredLength, flatSteelLength, splicingScreenFormArr, countByChar, bigScreenWeldId);
                //4.2 小屏零件订单： 以,分隔 -> 收尾小屏 ，扁钢间隔; 如5,5：生成两个零件订单;生成两个小屏拼法;生成小屏拼法详情(5小屏,4扁钢)
                if (StringUtils.isNotEmpty(smallScreenForm)/* && !"1".equals(smallScreenForm)*/) {
                    String[] smallScreenArr = smallScreenForm.split(COMMA_SYMBOL);
                    if (!orderGroup) {
                        smallScreenOrder = 0;
                    }
                    for (int i = 0; i < smallScreenArr.length; i++) {
                        int preSmallSreenOrder = smallScreenComponentOrder(smallScreenOrder, qty, momcomponentid, componentDrawingName
                                , requiredLengthAndSmallScreen2SmallWeldGroup, requiredLength
                                , flatSteelLength, bigScreenWeldComponentOrderId, smallScreenArr[i]
                                , componentOrderLcp, splicingScreenOrder
                                , zdhDatum, smallScreenArr[i], partOrderId2MrlSpec, componentBatchOrderLcp, componentSplicingScreen == null || StringUtils.isEmpty(componentSplicingScreen.getSourceId()) ? component : componentSplicingScreen
                                , StringUtils.isNotEmpty(sourceId) ? sourceId : componentSplicingScreen.getSourceId());

                        smallScreenOrder = preSmallSreenOrder;
                    }
                }
                //手工焊物料消耗
                saveHandWeldingWlxh(zdhDatum, componentBatchOrderBe);
            } else {
                logger.error("忽略生成次大屏零件订单,已生成分组次大屏订单,拼屏形式:{}", splicingScreenForm);
                if (StringUtils.isNotEmpty(smallScreenForm)/* && !"1".equals(smallScreenForm)*/) {
                    if (StringUtils.isEmpty(splicingScreenGroupComponentOrderId)) {
                        String momcomponentid = zdhDatum.getMomComponentId();
                        checkComponentId(momcomponentid);
                        //3、查询部件订单
                        componentSplicingScreen = getComponentByKey(partOrderPlanId, momcomponentid);
                    }
                    String[] smallScreenArr = smallScreenForm.split(COMMA_SYMBOL);
                    if (!orderGroup) {
                        smallScreenOrder = 0;
                    }
                    for (int i = 0; i < smallScreenArr.length; i++) {
                        int preSmallSreenOrder = smallScreenComponentOrder(smallScreenOrder, zdhDatum.getScreenNumber(), zdhDataAnyOne.getMomComponentId(), componentSplicingScreen.getComponentDrawingName()
                                , requiredLengthAndSmallScreen2SmallWeldGroup, zdhDatum.getRequiredLength()
                                , zdhDatum.getFlatSteelLength(), StringUtils.isNotEmpty(splicingScreenGroupComponentOrderId) ? splicingScreenGroupComponentOrderId : componentSplicingScreen.getSourceId()
                                , smallScreenArr[i], componentOrderLcp, splicingScreenOrder
                                , zdhDatum, smallScreenArr[i], partOrderId2MrlSpec, componentBatchOrderLcp, componentSplicingScreen == null || StringUtils.isEmpty(componentSplicingScreen.getSourceId()) ? component : componentSplicingScreen
                                , StringUtils.isNotEmpty(sourceId) ? sourceId : componentSplicingScreen.getSourceId());
                        smallScreenOrder = preSmallSreenOrder;
                    }
                }
            }
        }
        //不合批了
        /*if (!requiredLengthAndSmallScreen2SmallWeldGroup.isEmpty() && ((componentSplicingScreen != null && StringUtils.isNotEmpty(componentSplicingScreen.getSourceId())) || StringUtils.isNotEmpty(sourceId))) {
            smallScreenComponentBatchOrder(componentSplicingScreen == null || StringUtils.isEmpty(componentSplicingScreen.getSourceId()) ? component : componentSplicingScreen, partOrderId2MrlSpec
                    , StringUtils.isNotEmpty(sourceId) ? sourceId : componentSplicingScreen.getSourceId()
                    , zdhData, partOrderPlanId
                    , requiredLengthAndSmallScreen2SmallWeldGroup, componentBatchOrderLcp);
        }*/
    }

    public void saveHandWeldingWlxh(ZdhData zdhDatum, ComponentBatchOrderBe componentBatchOrderBe) {
        String handWelding = zdhDatum.getHandWelding();
        if (StringUtils.isNotEmpty(handWelding)) {
            logger.error("手工装配:" + handWelding);
            String[] handWeldingSplit = handWelding.split(PLUS_SYMBOL);
            for (String hw : handWeldingSplit) {
                Jcsjwlxh jcsjwlxh = new Jcsjwlxh();
                jcsjwlxh.setMomBy10(hw.startsWith("K") ? "孔组件" : hw.startsWith("WG") ? "弯管" : "");
                jcsjwlxh.setMOMCODE(hw);
                jcsjwlxh.setMOMJOBNUMBER(componentBatchOrderBe.getMomJobNumber());
                jcsjwlxh.setMOMPARTSDRAWINGNUMBER(componentBatchOrderBe.getMomPartsDrawingNumber());
                jcsjwlxh.setMOMCOMPONENTDRAWINGNO(componentBatchOrderBe.getComponentDrawingNumber());
                jcsjwlxh.setWorkshopId(componentBatchOrderBe.getMomWorkshopld());
                jcsjwlxh.setMomSingleNumber("1");
                jcsjwlxh.setMomTotalNumber("1");
                saveJcjwlxh(jcsjwlxh);
                logger.error("新增物料消耗,工号:{},部件图号:{},零件图号:{},编码:{}", componentBatchOrderBe.getMomJobNumber()
                        , componentBatchOrderBe.getMomPartsDrawingNumber(), componentBatchOrderBe.getComponentDrawingNumber(), hw);
            }
        }
    }

    public void saveJcjwlxh(Jcsjwlxh jcsjwlxh) {
        IStandardLcp lcp = getLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjcsjwlxh.dgmomglfgmjcsjwlxh.back.DGMOMGLFGMJCSJWLXH");
        IEntityData entityData = lcp.retrieveDefault();
        LcpEntityDataUtils.generateByBe(entityData, jcsjwlxh);
        lcp.save();
    }

    public String insertSplicingScreenGroupComponentOrder(String ppxs, Component component
            , Map<String, String> partOrderId2MrlSpec, IStandardLcp componentOrderLcp
            , IStandardLcp componentBatchOrderLcp, ZdhData zdhDataAnyOne) {
        String splicingScreenGroupComponentOrderId = "";
        if (StringUtils.isNotEmpty(zdhDataAnyOne.getSplicingScreenGroup()) && zdhDataAnyOne.getSplicingScreenOrder() != null && zdhDataAnyOne.getSplicingScreenOrder() > 0) {
            int qty = zdhDataAnyOne.getScreenNumber();
            String partOrderPlanId = zdhDataAnyOne.getPartOrderPlanId();
            String targetComponentName = "次大屏";
            String momcomponentid = zdhDataAnyOne.getMomComponentId();
            checkComponentId(momcomponentid);
            //3、查询部件订单
            Component componentFromDb = getComponentByKey(partOrderPlanId, zdhDataAnyOne.getMomComponentId());
            BeanUtils.copyProperties(componentFromDb, component);
            String sourceId = componentFromDb.getSourceId();
            String componentDrawingName = componentFromDb.getComponentDrawingName();

            setComponentOrderBlankingId(componentOrderLcp, zdhDataAnyOne.getParentId(), sourceId);

            IEntityData toDb = componentOrderLcp.retrieveDefault();
            splicingScreenGroupComponentOrderId = toDb.getID();
            doGenerateZdhComponentOrder(momcomponentid, sourceId, componentDrawingName, null,
                    null, qty, splicingScreenGroupComponentOrderId,
                    targetComponentName, "1",
                    "", ""
                    , componentOrderLcp, ppxs
                    , "0", String.valueOf(-1), zdhDataAnyOne);


            IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String componentBatchOrderTargetId = componentBatchOrderToDb.getID();

            //生成派工单
            String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
            String mrl = zdhDataAnyOne.getMaterial();
            String spec = zdhDataAnyOne.getSpecification();
            /*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                String[] split = mrlAndSpec.split(",");
                mrl = split[0];
                spec = split[1];
            }*/
            List<ComponentBatchOrderBe> cbos = new ArrayList<>();
            ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(zdhDataAnyOne.getMergeLength(), partOrderPlanId, componentBatchOrderTargetId, targetComponentName, spec, mrl, qty, 0);
            doGenerateComponentBatchOrderByQty(cbos, componentBatchOrderBe, sourceId, partOrderPlanId, Arrays.asList(splicingScreenGroupComponentOrderId), componentBatchOrderLcp, "1");
            logger.error("新增次大屏分组父订单,零件订单id:{},分批订单id:{}", splicingScreenGroupComponentOrderId, componentBatchOrderTargetId);

            ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
            componentOrderParam.setComponentDrawingNumber(componentFromDb.getComponentDrawingNumber());
            componentOrderParam.setComponentDrawingName(getComponentDrawingName(componentDrawingName, targetComponentName));
            if (StringUtils.isNotBlank(zdhDataAnyOne.getIsBending())) {
                componentOrderParam.setCpw("1");
            }
            for (ComponentBatchOrderBe cbo : cbos) {
                generateDispatchOrder(cbo, componentOrderParam);
            }

        }
        return splicingScreenGroupComponentOrderId;
    }

    public void setComponentOrderBlankingId(IStandardLcp componentOrderLcp, String blankingId, String sourceId) {
        RespectiveRetrieveResult retrieve = componentOrderLcp.retrieve(sourceId);
        IEntityData data = retrieve.getData();
        data.setValue("weldingBlankingId", blankingId);
        componentOrderLcp.save();
    }

    private boolean generateSplicingScreen(String splicingScreenForm) {
        return splicingScreenForm.split(PLUS_SYMBOL).length > 1;
    }

    @NotNull
    public ComponentOrderParam getComponentOrderParam(String targetComponentName, String mrl, ComponentBatchOrderBe componentBatchOrderBe) {
        ComponentOrderParam componentOrderParam = new ComponentOrderParam();
        componentOrderParam.setWorkShopId(componentBatchOrderBe.getMomWorkshopld());
        componentOrderParam.setComponentType(targetComponentName);

        componentOrderParam.setJobNumber(componentBatchOrderBe.getMomJobNumber());
        componentOrderParam.setPartsDrawingNumber(componentBatchOrderBe.getMomPartsDrawingNumber());
        componentOrderParam.setPartsDrawingName(componentBatchOrderBe.getMomPartsDrawingName());
        componentOrderParam.setProjectName(componentBatchOrderBe.getMomProjectName());

        componentOrderParam.setMommaterial(mrl);
        IBqlExecuter iBqlExecuter = getBqlExecuter();
        OptionType optionType = iBqlExecuter.getOptions().getOptionType();
        iBqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        List<DynamicResultRow> resultRows = iBqlExecuter.executeSelectStatement(String.format(getPartTypeIdBql, componentBatchOrderBe.getMomPartsDrawingName(), "质量", componentBatchOrderBe.getMomWorkshopld()));
        iBqlExecuter.getOptions().setOptionType(optionType);
        if (!CollectionUtils.isEmpty(resultRows)) {
            DynamicResultRow resultRow = resultRows.get(0);
            componentOrderParam.setPartsTypeId((String) resultRow.get("partTypeId"));
        }
        if (StringUtils.isEmpty(componentOrderParam.getPartsTypeId())) {
            throw new RuntimeException("请检查部件图号[" + componentBatchOrderBe.getMomPartsDrawingName() + "],是否已在部件类型质检表单存在.");
        }
        return componentOrderParam;
    }

    @NotNull
    private ComponentBatchOrderBe getComponentBatchOrderBe(String mergeLength, String partOrderPlanId, String componentBatchOrderTargetId, String ljlb
            , String spec, String material, int qty, int len) {
        //生成派工单
        ComponentBatchOrderBe componentBatchOrderBe = new ComponentBatchOrderBe();
        componentBatchOrderBe.setMergeLength(mergeLength);
        IEntityData data = getLcp(partOrderNameSpace).retrieve(partOrderPlanId).getData();
        String workshopId = (String) data.getValue("MomWorkshopld");
        componentBatchOrderBe.setId(componentBatchOrderTargetId);
        componentBatchOrderBe.setMomWorkshopld(workshopId);
        componentBatchOrderBe.setQty(qty);
        componentBatchOrderBe.setMaterial(material);
        componentBatchOrderBe.setSpecification(spec);
        componentBatchOrderBe.setLjlb(ljlb);
        componentBatchOrderBe.setLengthNum(new BigDecimal(String.valueOf(len)));
        setOutDiameterWallThickness(componentBatchOrderBe, spec);
        componentBatchOrderBe.setMomPartOrderPlanId(partOrderPlanId);
        componentBatchOrderBe.setMomPartsDrawingName((String) data.getValue("momPartsDrawingName"));
        componentBatchOrderBe.setMomPartsDrawingNumber((String) data.getValue("momPartsDrawingNumber"));
        componentBatchOrderBe.setMomJobNumber((String) data.getValue("momJobNumber"));
        componentBatchOrderBe.setMomProjectName((String) data.getValue("momProjectName"));
        return componentBatchOrderBe;
    }


    public EntityFilter getEntityFilter(List<String> fields, List<String> values) {
        EntityFilter entityFilter = new EntityFilter();
        ArrayList<FilterCondition> filterConditions = new ArrayList<>();
        if (!CollectionUtils.isEmpty(fields) && !CollectionUtils.isEmpty(values) && fields.size() == values.size()) {
            int size = fields.size();
            for (int i = 0; i < size; i++) {
                String field = fields.get(i);
                String value = values.get(i);
                if (i != size - 1) {
                    filterConditions.add(new FilterCondition(0, field, ExpressCompareType.Equal, value, 0, ExpressRelationType.And, ExpressValueType.Value));
                } else {
                    filterConditions.add(new FilterCondition(0, field, ExpressCompareType.Equal, value, 0, ExpressRelationType.Empty, ExpressValueType.Value));
                }
            }
        }
        entityFilter.addFilterConditions(filterConditions);
        return entityFilter;
    }

    private void setOutDiameterWallThickness(ComponentBatchOrderBe componentBatchOrderBe, String momspecification) {
        if (org.springframework.util.StringUtils.hasText(momspecification)) {
            logger.error(momspecification);
            //φ45×10 57x4
            String spec = momspecification.replaceAll("φ", "").replaceAll("Φ", "");
            String[] split = spec.replaceAll("×", "x").split("x");
            if (split.length == 2) {
                componentBatchOrderBe.setOutDiameter(new BigDecimal(split[0]));
                componentBatchOrderBe.setWallThickness(new BigDecimal(split[1]));
            }
        }
    }

    public void checkComponentId(String momcomponentid) {
        if (StringUtils.isEmpty(momcomponentid)) {
            throw new RuntimeException("落料单关联的零件清单ID为空!");
        }
    }

    public int smallScreenComponentOrder(int preSmallScreenOrder, int qty, String momcomponentid, String componentDrawingName
            , Map<String, SmallWeldGroupData> requiredLengthAndSmallScreen2SmallWeldGroup
            , Integer requiredLength, Integer flatSteelLength
            , String bigScreenWeldComponentOrderId, String smallScreenArr
            , IStandardLcp componentOrderLcp, String splicingScreenOrder
            , ZdhData zdhData, String smallScreenForm
            , Map<String, String> partOrderId2MrlSpec, IStandardLcp componentBatchOrderLcp
            , Component component, String sourceId) {

        RespectiveRetrieveResult retrieve = componentOrderLcp.retrieve(sourceId);
        IEntityData data = retrieve.getData();
        data.setValue("hasScreenOrder", "1");


        String smallScreen = smallScreenArr;
        Boolean leftFlatSteel = false;
        Boolean rightFlatSteel = false;
        logger.error("小屏形式:" + smallScreen);
        if (StringUtils.isEmpty(smallScreen)) {
            throw new RuntimeException(String.format("小屏拼接形式异常.%s", smallScreenArr));
        }

        //小屏 3*10 -3-*10 -3*10 3-*10
        int count = 1;
        if (smallScreen.contains("*")) {
            String[] split = smallScreen.split("\\*");
            if (split.length != 2) {
                throw new RuntimeException(String.format("小屏拼接形式异常.%s", smallScreenArr));
            }
            smallScreen = split[0].trim();
            count = Integer.parseInt(split[1].trim());
        }

        if (smallScreen.contains(HORIZONTAL_LINE) || smallScreen.contains(ZH_CN_HORIZONTAL_LINE)) {
            smallScreen = smallScreen.replaceAll(ZH_CN_HORIZONTAL_LINE, HORIZONTAL_LINE).replaceAll(HORIZONTAL_LINE + HORIZONTAL_LINE, HORIZONTAL_LINE);
        }

        if (smallScreen.startsWith(HORIZONTAL_LINE)) {
            leftFlatSteel = true;
        }
        if (smallScreen.endsWith(HORIZONTAL_LINE)) {
            rightFlatSteel = true;
        }

        smallScreen = CharMatcher.inRange('0', '9').retainFrom(smallScreen);
        if (StringUtils.isEmpty(smallScreen)) {
            throw new RuntimeException(String.format("小屏拼接形式异常.%s", smallScreenArr));
        }
        int smallScreenInt = Integer.parseInt(smallScreen);
        /*if (smallScreenInt == 1) {
            return;
        }*/
        int xpCount = count;
        String rs = requiredLength + COMMA_SYMBOL + smallScreen;
        for (int i = 0; i < xpCount; i++) {
            int smallScreenOrder = preSmallScreenOrder + (i + 1);
            String smallScreenTargetId = null;
            if (smallScreenInt <= 0) {
                throw new RuntimeException(String.format("小屏拼接形式异常.%s", smallScreenArr));
            }
            //零件订单
            IEntityData smallScreenToDb = componentOrderLcp.retrieveDefault();
            smallScreenTargetId = smallScreenToDb.getID();
            doGenerateXpComponentOrder(smallScreenOrder, momcomponentid, bigScreenWeldComponentOrderId, componentDrawingName
                    , smallScreenInt, requiredLength, qty, smallScreenTargetId
                    , "小屏", "2", "", ""
                    , componentOrderLcp, splicingScreenOrder, zdhData,
                    smallScreenForm);

            //不合批了
            IEntityData smallScreenComponentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String smallScreenComponentBatchOrderTargetId = smallScreenComponentBatchOrderToDb.getID();
            String partOrderPlanId = zdhData.getPartOrderPlanId();
            String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
            String mrl = zdhData.getMaterial();
            String spec = zdhData.getSpecification();
            /*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                String[] split = mrlAndSpec.split(",");
                mrl = split[0];
                spec = split[1];
            }*/
            String lens = zdhData.getMergeLength();
            String targetComponentName = "小屏";
            ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(StringUtils.isEmpty(lens) ? "" : lens, partOrderPlanId, smallScreenComponentBatchOrderTargetId, targetComponentName, spec, mrl, qty, zdhData.getRequiredLength());
            componentBatchOrderBe.setMomBy4(String.valueOf(smallScreenOrder));
            doGenerateComponentBatchOrder(componentBatchOrderBe, sourceId, partOrderPlanId, smallScreenComponentBatchOrderTargetId, Arrays.asList(smallScreenTargetId), componentBatchOrderLcp, "3");

            ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
            componentOrderParam.setComponentDrawingNumber(component.getComponentDrawingNumber());
            componentOrderParam.setComponentDrawingName(getComponentDrawingName(component.getComponentDrawingName(), targetComponentName));
            generateDispatchOrder(componentBatchOrderBe, componentOrderParam);

            String[] requiredLengthAndSmallScreen = rs.split(COMMA_SYMBOL);
            IStandardLcp smallScreenWeldLcp = LcpFactoryManagerUtils.createLcp(smallScreenWeldNameSpace);
            //小屏拼法主表
            IEntityData smallScreenWeldEntityData = smallScreenWeldLcp.retrieveDefault();
            String smallScreenWeldId = smallScreenWeldEntityData.getID();
            doGenerateSmallScreenWeld(sourceId, smallScreenComponentBatchOrderTargetId
                    , smallScreenWeldEntityData, smallScreenWeldId, smallScreenWeldLcp);
            //小屏拼法详情表
            doGenerateSsWeldDetail(zdhData, Integer.parseInt(requiredLengthAndSmallScreen[0].trim())
                    , flatSteelLength
                    , smallScreenWeldId, Integer.parseInt(requiredLengthAndSmallScreen[1].trim()), leftFlatSteel, rightFlatSteel);
        }
        return xpCount + preSmallScreenOrder;
    }

    /*public void smallScreenComponentBatchOrder(Component component, Map<String, String> partOrderId2MrlSpec, String sourceId, List<ZdhData> zdhData, String partOrderPlanId
            , Map<String, SmallWeldGroupData> requiredLengthAndSmallScreen2SmallWeldGroup, IStandardLcp componentBatchOrderLcp) {
        IStandardLcp smallScreenWeldLcp = LcpFactoryManagerUtils.createLcp(smallScreenWeldNameSpace);
        ZdhData zd = zdhData.get(0);
        // 零件分批订单：合批
        for (String key : requiredLengthAndSmallScreen2SmallWeldGroup.keySet()) {
            SmallWeldGroupData smallWeldGroupData = requiredLengthAndSmallScreen2SmallWeldGroup.get(key);
            List<String> cboIds = smallWeldGroupData.getCboIds();
            List<Integer> qtys = smallWeldGroupData.getQtys();
            List<Integer> flatSteelLengths = smallWeldGroupData.getFlatSteelLengths();
            List<Boolean> leftFlatSteels = smallWeldGroupData.getLeftFlatSteels();
            List<Boolean> rightFlatSteels = smallWeldGroupData.getRightFlatSteels();
            List<String> lens = smallWeldGroupData.getLens();
            //零件分批订单
            IEntityData smallScreenComponentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String smallScreenComponentBatchOrderTargetId = smallScreenComponentBatchOrderToDb.getID();
            String targetComponentName = "小屏";

            //生成派工单
            String mrlAndSpec = partOrderId2MrlSpec.get(partOrderPlanId);
            String mrl = "";
            String spec = "";
            *//*if (StringUtils.isNotEmpty(mrlAndSpec)) {
                String[] split = mrlAndSpec.split(",");
                mrl = split[0];
                spec = split[1];
            }*//*
            ComponentBatchOrderBe componentBatchOrderBe = getComponentBatchOrderBe(CollectionUtils.isEmpty(lens) ? "" : lens.get(0), partOrderPlanId, smallScreenComponentBatchOrderTargetId, targetComponentName, spec, mrl, qtys.stream().reduce(Integer::sum).orElse(0), zd.getRequiredLength());
            doGenerateComponentBatchOrder(componentBatchOrderBe, sourceId, partOrderPlanId, smallScreenComponentBatchOrderTargetId, cboIds.stream().filter(c -> StringUtils.isNotEmpty(c)).collect(Collectors.toList()), componentBatchOrderLcp, "2");

            ComponentOrderParam componentOrderParam = getComponentOrderParam(targetComponentName, mrl, componentBatchOrderBe);
            componentOrderParam.setComponentDrawingNumber(component.getComponentDrawingNumber());
            componentOrderParam.setComponentDrawingName(getComponentDrawingName(component.getComponentDrawingName(), targetComponentName));
            generateDispatchOrder(componentBatchOrderBe, componentOrderParam);

            String[] requiredLengthAndSmallScreen = key.split(COMMA_SYMBOL);
            for (int i = 0; i < cboIds.size(); i++) {
                //小屏拼法主表
                IEntityData smallScreenWeldEntityData = smallScreenWeldLcp.retrieveDefault();
                String smallScreenWeldId = smallScreenWeldEntityData.getID();
                doGenerateSmallScreenWeld(sourceId, smallScreenComponentBatchOrderTargetId
                        , smallScreenWeldEntityData, smallScreenWeldId, smallScreenWeldLcp);
                //小屏拼法详情表
                doGenerateSsWeldDetail(zd, Integer.parseInt(requiredLengthAndSmallScreen[0].trim())
                        , flatSteelLengths.get(i)
                        , smallScreenWeldId, Integer.parseInt(requiredLengthAndSmallScreen[1].trim()), leftFlatSteels.get(i), rightFlatSteels.get(i));
            }
        }
    }*/

    public void doGenerateSsWeldDetail(ZdhData zdhDatum
            , Integer requiredLength, Integer flatSteelLength
            , String smallScreenWeldId, int smallScreenInt
            , boolean leftFlatSteel, boolean rightFlatSteel) {
        final int leftFlatSteelInt = leftFlatSteel ? 1 : 0;
        if (leftFlatSteel) {
            saveSsWeldDetail(zdhDatum, smallScreenInt, smallScreenWeldId, flatSteelLength, "2", 0);
        }
        int count = smallScreenInt + leftFlatSteelInt;
        for (int i = 0 + leftFlatSteelInt; i < count; i++) {
            saveSsWeldDetail(zdhDatum, smallScreenInt, smallScreenWeldId, requiredLength, "1", i);
        }
        if (rightFlatSteel) {
            saveSsWeldDetail(zdhDatum, smallScreenInt, smallScreenWeldId, flatSteelLength, "2", count);
        }
    }

    public void saveSsWeldDetail(ZdhData zdhDatum, int smallScreenInt
            , String smallScreenWeldId, Integer len
            , String pipeType, int serialNumber) {
        IStandardLcp ssWeldDetailLcp = LcpFactoryManagerUtils.createLcp(ssWeldDetailNameSpace);
        IEntityData ssWeldDetailIData = ssWeldDetailLcp.retrieveDefault();
        String ssWeldDetailId = ssWeldDetailIData.getID();
        SsWeldDetail ssWeldDetail = new SsWeldDetail();
        setBaseProperty(zdhDatum, ssWeldDetail);
        ssWeldDetail.setId(ssWeldDetailId);
        ssWeldDetail.setQty(1);
        ssWeldDetail.setSerialNumber(serialNumber + 1);
        ssWeldDetail.setSmallScreenWeldId(smallScreenWeldId);
        ssWeldDetail.setOriginalNum(smallScreenInt);
        ssWeldDetail.setLength(len);
        ssWeldDetail.setPipeType(pipeType);
        LcpEntityDataUtils.generateByBe(ssWeldDetailIData, ssWeldDetail);
        ssWeldDetailLcp.save();
    }

    private void setBaseProperty(ZdhData zdhDatum, SsWeldDetail ssWeldDetail) {
        ssWeldDetail.setJobNumber(zdhDatum.getJobNumber());
        ssWeldDetail.setPartsDrawingNumber(zdhDatum.getPartsDrawingNumber());
        ssWeldDetail.setComponentDrawingNumber(zdhDatum.getComponentDrawingNumber());
    }

    public void doGenerateBsWeldDetail(ZdhData zdhDatum, Integer requiredLength, Integer flatSteelLength, String[] splicingScreenFormArr, int countByChar, String bigScreenWeldId) {
        IStandardLcp bsWeldDetailLcp = LcpFactoryManagerUtils.createLcp(bsWeldDetailNameSpace);
        int count = countByChar + splicingScreenFormArr.length;
        for (int i = 0; i < count; i++) {
            IEntityData bsWeldDetailIData = bsWeldDetailLcp.retrieveDefault();
            String bsWeldDetailId = bsWeldDetailIData.getID();

            BsWeldDetail bsWeldDetail = new BsWeldDetail();
            setBaseProperty(zdhDatum, bsWeldDetail);
            bsWeldDetail.setId(bsWeldDetailId);
            bsWeldDetail.setQty(1);
            bsWeldDetail.setSerialNumber(i + 1);
            bsWeldDetail.setProductionStatus("0");
            bsWeldDetail.setBigScreenWeldId(bigScreenWeldId);
            // 5+5+5+5 一个+为一个扁钢
            int evenNumber = i % 2;
            if (evenNumber == 0) {
                String splicingScreen = splicingScreenFormArr[i / 2];
                bsWeldDetail.setSmallScreenType(splicingScreen);
                bsWeldDetail.setLength(requiredLength);
                bsWeldDetail.setScreenType("1");
                bsWeldDetail.setScreenSerialNumber(i / 2 + 1);
            } else {
                bsWeldDetail.setSmallScreenType("");
                bsWeldDetail.setLength(flatSteelLength);
                bsWeldDetail.setScreenType("2");
            }
            LcpEntityDataUtils.generateByBe(bsWeldDetailIData, bsWeldDetail);
            bsWeldDetailLcp.save();
        }
    }

    private void setBaseProperty(ZdhData zdhDatum, BsWeldDetail bsWeldDetail) {
        bsWeldDetail.setJobNumber(zdhDatum.getJobNumber());
        bsWeldDetail.setPartsDrawingNumber(zdhDatum.getPartsDrawingNumber());
        bsWeldDetail.setComponentDrawingNumber(zdhDatum.getComponentDrawingNumber());
    }


    public int getCountByChar(String source, String chars) {
        String destStr = source.replaceAll(chars, "");
        int charCount = source.length() - destStr.length();
        return charCount;
    }

    public void doGenerateBigScreenWeld(String componentOrderId, String componentBatchOrderId, IEntityData iEntityData
            , String id, IStandardLcp bigScreenWeldLcp, Integer order, String group) {
        BigScreenWeld bigScreenWeld = new BigScreenWeld();
        bigScreenWeld.setId(id);
        bigScreenWeld.setComponentOrderId(componentOrderId);
        bigScreenWeld.setComponentOrderBatchId(componentBatchOrderId);
        bigScreenWeld.setSplicingSeqNumber(order);
        bigScreenWeld.setSplicingGroupName(group);
        LcpEntityDataUtils.generateByBe(iEntityData, bigScreenWeld);
        bigScreenWeldLcp.save();
    }

    public void doGenerateSmallScreenWeld(String componentOrderId, String componentBatchOrderId
            , IEntityData iEntityData, String id, IStandardLcp smallScreenWeldLcp) {
        SmallScreenWeld smallScreenWeld = new SmallScreenWeld();
        smallScreenWeld.setId(id);
        smallScreenWeld.setComponentOrderId(componentOrderId);
        smallScreenWeld.setComponentOrderBatchId(componentBatchOrderId);
        LcpEntityDataUtils.generateByBe(iEntityData, smallScreenWeld);
        smallScreenWeldLcp.save();
    }

    public void doGenerateComponentBatchOrder(ComponentBatchOrderBe componentBatchOrderBe, String sourceId
            , String partOrderPlanId, String targetId, List<String> componentOrderIds, IStandardLcp componentBatchOrderLcp, String batchOrCombined) {
        String componentBatchOrderSourceId = getComponentBatchOrderId(sourceId, partOrderPlanId);
        IEntityData componentBatchOrderClone = componentBatchOrderLcp.clone(componentBatchOrderSourceId, targetId, new CloneParameter());
        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("componentOrderId", componentOrderIds.get(0));
        componentBatchOrderClone.setValue("componentOrderId", associationInfo);
        componentBatchOrderClone.setValue("componentOrderIds", String.join(",", componentOrderIds));
        componentBatchOrderClone.setValue("batchOrCombined", batchOrCombined);
        componentBatchOrderClone.setValue("MomBy4", componentBatchOrderBe.getMomBy4());

        componentBatchOrderClone.setValue("lengthNum", componentBatchOrderBe.getLengthNum());
        componentBatchOrderClone.setValue("ljlb", componentBatchOrderBe.getLjlb());
        componentBatchOrderClone.setValue("qty", componentBatchOrderBe.getQty());
        componentBatchOrderClone.setValue("componetOrderQty", componentBatchOrderBe.getQty());
        componentBatchOrderClone.setValue("outDiameter", componentBatchOrderBe.getOutDiameter());
        componentBatchOrderClone.setValue("wallThickness", componentBatchOrderBe.getWallThickness());
        componentBatchOrderClone.setValue("material", componentBatchOrderBe.getMaterial());
        componentBatchOrderClone.setValue("specification", componentBatchOrderBe.getSpecification());
        componentBatchOrderClone.setValue("mergeLength", componentBatchOrderBe.getMergeLength());
        componentBatchOrderClone.setValue("workshopSectionId", null);
        componentBatchOrderLcp.save();
    }

    public void doGenerateComponentBatchOrderByQty(List<ComponentBatchOrderBe> componentBatchOrderBes, ComponentBatchOrderBe componentBatchOrderBe, String sourceId
            , String partOrderPlanId, List<String> componentOrderIds, IStandardLcp componentBatchOrderLcp, String batchOrCombined) {
        String componentBatchOrderSourceId = getComponentBatchOrderId(sourceId, partOrderPlanId);
        Integer qty = componentBatchOrderBe.getQty();

        for (Integer i = 0; i < qty; i++) {
            IEntityData componentBatchOrderToDb = componentBatchOrderLcp.retrieveDefault();
            String componentBatchOrderTargetId = componentBatchOrderToDb.getID();

            IEntityData componentBatchOrderClone = componentBatchOrderLcp.clone(componentBatchOrderSourceId, componentBatchOrderTargetId, new CloneParameter());
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("componentOrderId", componentOrderIds.get(0));
            componentBatchOrderClone.setValue("componentOrderId", associationInfo);
            componentBatchOrderClone.setValue("componentOrderIds", String.join(",", componentOrderIds));
            componentBatchOrderClone.setValue("batchOrCombined", batchOrCombined);
            componentBatchOrderClone.setValue("MomBy4", componentBatchOrderBe.getMomBy4());

            componentBatchOrderClone.setValue("lengthNum", componentBatchOrderBe.getLengthNum());
            componentBatchOrderClone.setValue("ljlb", componentBatchOrderBe.getLjlb());
            componentBatchOrderClone.setValue("qty", 1);
            componentBatchOrderClone.setValue("batchNo", (i + 1) + "#");
            componentBatchOrderClone.setValue("componetOrderQty", componentBatchOrderBe.getQty());
            componentBatchOrderClone.setValue("outDiameter", componentBatchOrderBe.getOutDiameter());
            componentBatchOrderClone.setValue("wallThickness", componentBatchOrderBe.getWallThickness());
            componentBatchOrderClone.setValue("material", componentBatchOrderBe.getMaterial());
            componentBatchOrderClone.setValue("specification", componentBatchOrderBe.getSpecification());
            componentBatchOrderClone.setValue("mergeLength", componentBatchOrderBe.getMergeLength());
            componentBatchOrderClone.setValue("workshopSectionId", null);


            ComponentBatchOrderBe cbo = new ComponentBatchOrderBe();
            BeanUtils.copyProperties(componentBatchOrderBe, cbo);
            cbo.setId(componentBatchOrderTargetId);
            cbo.setBatchNo((i + 1) + "#");
            cbo.setQty(1);
            componentBatchOrderBes.add(cbo);
        }
        componentBatchOrderLcp.save();
    }

    public void doWgGenerateComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, WgData wg) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", wg.getRequiredNum());
        clone.setValue("tubeLength", wg.getRequiredLength());
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("mergeLength", wg.getMergeLength());
        clone.setValue("qty", wg.getRequiredNum());
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("ljlb", "弯管");
        clone.setValue("elBowId", wg.getId());
        clone.setValue("elbowDrawingNumber", wg.getBendDrawingNo());
        clone.setValue("componentDrawingNumber", wg.getComponentDrawingNumber());
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateComponentOrder(String momcomponentid, String sourceId, String componentDrawingName, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, WgData wgData) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", wgData.getRequiredNum());
        clone.setValue("tubeLength", wgData.getRequiredLength());
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("mergeLength", wgData.getMergeLength());
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("ljlb", targetComponentName);
        clone.setValue("holeAssembly", wgData.getHoleAssemblyNo());
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateZdhComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, String ppxs, String cpw
            , String splicingScreenOrder, ZdhData zdhData) {

        RespectiveRetrieveResult retrieve = componentOrderLcp.retrieve(sourceId);
        IEntityData data = retrieve.getData();
        data.setValue("hasScreenOrder", "1");
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("MomBy10", ppxs);
        clone.setValue("ljlb", targetComponentName);
        clone.setValue("rowsOfBends", cpw);
        clone.setValue("momHandWelding", zdhData.getHandWelding());
        clone.setValue("momby6", splicingScreenOrder);
        clone.setValue("momby5", zdhData.getSplicingScreenGroup());
        clone.setValue("mergeForm", zdhData.getMergeForm());
        clone.setValue("mergeMaterials", zdhData.getMergeMaterials());
        clone.setValue("mergeLength", zdhData.getMergeLength());
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateComponentOrder(String momcomponentid, String sourceId, String componentDrawingName
            , String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp, BlData blDatum) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", blDatum.getRequiredNum());
        clone.setValue("tubeLength", blDatum.getRequiredLength());
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("qty", blDatum.getRequiredNum());
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("mergeLength", blDatum.getMergeLength());
        clone.setValue("pfId", pfId);
        clone.setValue("ljlb", componentType.equals("2") ? targetComponentName : "管段");
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    public void doGenerateXpComponentOrder(int smallScreenOrder, String momcomponentid, String sourceId, String componentDrawingName
            , Integer requiredNum, Integer requiredLength, Integer qty, String targetId
            , String targetComponentName, String componentType, String pfStyle
            , String pfId, IStandardLcp componentOrderLcp
            , String splicingScreenOrder, ZdhData zdhData, String smallScreenForm) {
        IEntityData clone = componentOrderLcp.clone(sourceId, targetId, new CloneParameter());
        clone.setValue("tubeNum", requiredNum);
        clone.setValue("tubeLength", requiredLength);
        clone.setValue("componentOrderPid", sourceId);
        clone.setValue("componentType", componentType);
        clone.setValue("componentGid", momcomponentid);
        clone.setValue("MomBy6", String.valueOf(smallScreenOrder));
        clone.setValue("qty", qty);
        clone.setValue("pfStyle", pfStyle);
        clone.setValue("pfId", pfId);
        clone.setValue("MomBy10", String.valueOf(requiredNum));
        clone.setValue("momby5", zdhData.getSplicingScreenGroup());
        clone.setValue("momHandWelding", zdhData.getHandWelding());
        clone.setValue("mergeForm", zdhData.getMergeForm());
        clone.setValue("mergeMaterials", zdhData.getMergeMaterials());
        clone.setValue("momby6", splicingScreenOrder);
        clone.setValue("mergeLength", zdhData.getMergeLength());
        clone.setValue("ljlb", componentType.equals("2") ? targetComponentName : "管段");
        clone.setValue("componentDrawingName", getComponentDrawingName(componentDrawingName, targetComponentName));
        componentOrderLcp.save();

    }

    private String getComponentBatchOrderId(String sourceId, String partOrderPlanId) {
        IStandardLcp componentBatchOrderLcp = LcpFactoryManagerUtils.createLcp(componentBatchOrderNameSpace);
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getComponentBatchOrderFilterConditions(partOrderPlanId, sourceId));
        List<IEntityData> oneComponentBatchOrder = componentBatchOrderLcp.query(filters);
        if (oneComponentBatchOrder.size() == 0) {
            filters = new EntityFilter();
            ArrayList<FilterCondition> list = new ArrayList<>();
            FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderPlanId, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition componentOrderIdsCondition = new FilterCondition(0, "componentOrderId", ExpressCompareType.Equal, sourceId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            list.add(partOrderIdCondition);
            list.add(componentOrderIdsCondition);
            filters.addFilterConditions(list);
            oneComponentBatchOrder = componentBatchOrderLcp.query(filters);
        }
        if (oneComponentBatchOrder.isEmpty()) {
            throw new RuntimeException(String.format("通过部件订单ID:%s,零件订单ID:%s;查询不到零件分批订单.", partOrderPlanId, sourceId));
        }
        String componentBatchOrderId = oneComponentBatchOrder.get(0).getID();
        return componentBatchOrderId;
    }

    public String getComponentDrawingName(String componentDrawingName, String targetName) {
        //[47.701050.071994]管屏 -> [47.701050.071994]次大屏
        if (componentDrawingName.contains("]")) {
            int i = componentDrawingName.lastIndexOf("]");
            String sourceStr = componentDrawingName.substring(0, i + 1);
            return sourceStr + targetName;
        }
        return targetName;
    }

    public IEntityData queryPartPlanOrder(String partOrderId, String momcomponentid) {
        IStandardLcp componentOrderLcp = LcpFactoryManagerUtils.createLcp(componentOrderNameSpace);
        EntityFilter filters = new EntityFilter();
        filters.addFilterConditions(getPartPlanOrderFilterConditions(partOrderId, momcomponentid));
        List<IEntityData> componentOrders = componentOrderLcp.query(filters);
        if (componentOrders.isEmpty()) {
            throw new RuntimeException(String.format("通过部件订单ID:%s,零件清单ID:%s;查询不到零件订单."
                    , partOrderId, momcomponentid));
        }
        IEntityData iEntityData = componentOrders.get(0);
        return iEntityData;
    }

    private ArrayList<FilterCondition> getPartPlanOrderFilterConditions(String partOrderId, String momcomponentid) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentTypeCondition = new FilterCondition(0, "componentType", ExpressCompareType.Equal, "0", 0, ExpressRelationType.And, ExpressValueType.Value);
//        FilterCondition componentOrderPidCondition = new FilterCondition(0, "componentOrderPid", ExpressCompareType.Is, "Null", 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition momcomponentidCondition = new FilterCondition(0, "componentGid", ExpressCompareType.Equal, momcomponentid, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(partOrderIdCondition);
        list.add(componentTypeCondition);
//        list.add(componentOrderPidCondition);
        list.add(momcomponentidCondition);
        return list;
    }

    private ArrayList<FilterCondition> getComponentBatchOrderFilterConditions(String partOrderId, String componentOrderId) {
        ArrayList<FilterCondition> list = new ArrayList<>();
        FilterCondition partOrderIdCondition = new FilterCondition(0, "partOrderPlanId", ExpressCompareType.Equal, partOrderId, 0, ExpressRelationType.And, ExpressValueType.Value);
        FilterCondition componentOrderIdsCondition = new FilterCondition(0, "componentOrderIds", ExpressCompareType.Like, componentOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        list.add(partOrderIdCondition);
        list.add(componentOrderIdsCondition);
        return list;
    }

}
