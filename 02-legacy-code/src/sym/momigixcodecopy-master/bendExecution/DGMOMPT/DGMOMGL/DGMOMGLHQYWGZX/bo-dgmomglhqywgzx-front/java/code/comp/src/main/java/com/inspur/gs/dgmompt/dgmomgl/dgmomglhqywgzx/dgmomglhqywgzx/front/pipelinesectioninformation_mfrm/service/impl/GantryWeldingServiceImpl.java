package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.BendReportingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.EmployeeDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.GantryWeldingDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.GantryWeldingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.GantryWeldingVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.IdsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.ReportUsers;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @name GantryWeldingServiceImpl
 * @title null.java
 * @Date 2024:03:18 18:49:54
 **/
@Service
public class GantryWeldingServiceImpl extends BaseService implements GantryWeldingService {

    /**
     * 获取主列表数据
     *
     * @param gantryWeldingDto
     * @return
     */
    @Override
    public JSONObject getMainList(GantryWeldingDto gantryWeldingDto) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.KZJJHMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getMainListSql(gantryWeldingDto);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<GantryWeldingVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<GantryWeldingVo>() {
            });
            List<GantryWeldingVo> res = new ArrayList<>();
            if (mainDataList.size() > 0) {
                Map<String, List<GantryWeldingVo>> collect = mainDataList.stream().collect(Collectors.groupingBy(e -> e.getJOBNUMBER() + e.getPARTSDRAWINGNUMBER()));
                Set<String> strings = collect.keySet();
                for (String key : strings) {
                    List<GantryWeldingVo> gantryWeldingVos = collect.get(key);
                    int hasComplete = gantryWeldingVos.stream().filter(n -> n.getPRODUCTSTATE().compareTo(new BigDecimal(2)) == 0).collect(Collectors.toList()).size();
                    int noComplete = gantryWeldingVos.stream().filter(n -> n.getPRODUCTSTATE().compareTo(BigDecimal.ZERO) == 0).collect(Collectors.toList()).size();
                    GantryWeldingVo gantryWeldingVo = gantryWeldingVos.get(0);
                    gantryWeldingVo.setCOUNT(gantryWeldingVos.size());
                    if (hasComplete > 0 && hasComplete == gantryWeldingVos.size()) {
                        gantryWeldingVo.setPRODUCTSTATE(new BigDecimal(2));
                        gantryWeldingVo.setMOMCOMPLETEQTY(String.valueOf(hasComplete));
                    } else if (noComplete > 0 && noComplete == gantryWeldingVos.size()) {
                        gantryWeldingVo.setPRODUCTSTATE(BigDecimal.ZERO);
                        gantryWeldingVo.setMOMCOMPLETEQTY("0");
                    } else {
                        gantryWeldingVo.setPRODUCTSTATE(BigDecimal.ONE);
                        gantryWeldingVo.setMOMCOMPLETEQTY(String.valueOf(hasComplete));
                    }
                    res.add(gantryWeldingVo);
                }
                if (gantryWeldingDto.getFlag().equals("0")) {
                    res = res.stream().filter(n -> BigDecimal.valueOf(Long.parseLong(n.getMOMCOMPLETEQTY())).compareTo(BigDecimal.valueOf(Long.parseLong(n.getCOUNT().toString()))) < 0)
                            .collect(Collectors.toList());
                }
                if (gantryWeldingDto.getFlag().equals("1")) {
                    res = res.stream().filter(n -> BigDecimal.valueOf(Long.parseLong(n.getMOMCOMPLETEQTY())).compareTo(BigDecimal.ZERO) > 0)
                            .collect(Collectors.toList());
                }
            }
            resJson.put("data", res);
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 获取子列表数据
     *
     * @param gantryWeldingDto
     * @return
     */
    @Override
    public JSONObject getChildList(GantryWeldingDto gantryWeldingDto) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.KZJJHMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId(), EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.DISPATCHERORDERMETAID.getMetaId(), EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getMainListSql(gantryWeldingDto);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<GantryWeldingVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<GantryWeldingVo>() {
            });
            if (gantryWeldingDto.getFlag().equals("0")) {
                mainDataList = mainDataList.stream().filter(e -> e.getPRODUCTSTATE().compareTo(new BigDecimal(2)) != 0).collect(Collectors.toList());
            }
            if (gantryWeldingDto.getFlag().equals("1")) {
                mainDataList = mainDataList.stream().filter(e -> e.getPRODUCTSTATE().compareTo(new BigDecimal(2)) == 0).collect(Collectors.toList());
            }
            resJson.put("data", mainDataList);
            return resJson;
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 获取龙门焊或加固详情数据数据
     *
     * @param gantryWeldingDto
     * @return
     */
    @Override
    public JSONObject getChildDetail(GantryWeldingDto gantryWeldingDto) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询详情成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getChildDetailSql(gantryWeldingDto);
            List<GantryWeldingVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<GantryWeldingVo>() {
            });
            if (mainDataList.size() == 0) {
                resJson.put("data", mainDataList);
                return resJson;
            }
            for (GantryWeldingVo gantryWeldingVo : mainDataList) {
                String childSql = getDetailChildSql(gantryWeldingVo.getID(), gantryWeldingDto.getFlag());
                List<ReportUsers> childList = getBqlExecuter().executeSelectStatement(childSql, new BaseConvertToList<ReportUsers>() {
                });
                gantryWeldingVo.setChildList(childList);
            }
            resJson.put("data", mainDataList);
            return resJson;
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 报工
     *
     * @param bendReportingDto
     * @return
     */
    @SneakyThrows
    @Override
    public JSONObject reportWork(BendReportingDto bendReportingDto) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "报工成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        LogUtil.error("===========================龙门焊报工开始================================");
        ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp reportWorkLcp = lcpFactory.createLcp(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatcherDetailLcp = lcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = lcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp kzjLcp = lcpFactory.createLcpByBEId(EntityIdEnum.KZJJHMETAID.getMetaId());
        IStandardLcp componentBatchOrderLcp = lcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp componentOrderLcp = lcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        IStandardLcp zzLcp = lcpFactory.createLcp(EntityIdEnum.ZZMETAID.getMetaId());
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String time = format.format(new Date());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getDispatcherDetailId(bendReportingDto.getId(), bendReportingDto.getFlag().toString());
            List<IdsVo> dispatcherDetailIds = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<IdsVo>() {
            });
            if (dispatcherDetailIds == null || dispatcherDetailIds.size() == 0) {
                throw new Exception("未查询到计划数据！");
            }
            Timestamp date = new Timestamp(System.currentTimeMillis());
            Map<String, List<IdsVo>> collect = dispatcherDetailIds.stream().collect(Collectors.groupingBy(e -> e.getKID()));
            List<IdsVo> idsVos = new ArrayList<>();
            for (String s : collect.keySet()) {
                idsVos = collect.get(s);
                break;
            }
            Iterator<String> iterator = collect.keySet().iterator();
            for (int i = 0; i < idsVos.size() && iterator.hasNext(); i++) {
                idsVos.get(i).setKID(iterator.next());
            }
            for (IdsVo idsVo : idsVos) {
                IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", idsVo.getID());
                reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                AssociationInfo dispatchOrderAssociationInfo = new AssociationInfo();
                dispatchOrderAssociationInfo.setValue("MomDispatchOrder", idsVo.getORDERID());
                reportWorkChange.getPropertyChanges().put("MomDispatchOrder", dispatchOrderAssociationInfo);
                AssociationInfo componentBatchOrderAssociationInfo = new AssociationInfo();
                componentBatchOrderAssociationInfo.setValue("MomPartOrder", idsVo.getBATCHID());
                reportWorkChange.getPropertyChanges().put("MomPartOrder", componentBatchOrderAssociationInfo);
                AssociationInfo componentOrderAssociationInfo = new AssociationInfo();
                componentOrderAssociationInfo.setValue("MomComponentOrderId", bendReportingDto.getId());
                reportWorkChange.getPropertyChanges().put("MomComponentOrderId", componentOrderAssociationInfo);
                reportWorkChange.getPropertyChanges().put("MomEndTime", date);
                reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(bendReportingDto.getBenNumber()));
                reportWorkChange.getPropertyChanges().put("MomBGType", bendReportingDto.getFlag() == 0 ? "6" : "9");
                ArrayList<String> childCode = new ArrayList<>();
                childCode.add("DGMOMHQYBZBGDMX");
                ArrayList<String> mainId = new ArrayList<>();
                mainId.add(reportWorkData.getID());
                if (bendReportingDto.getEmployeeDtos().size() != 0) {
                    for (EmployeeDto employeeDto : bendReportingDto.getEmployeeDtos()) {
                        IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                        AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                        EmployeeAssociationInfo.setValue("MomEmployeeId", employeeDto.getEmployeeId());
                        childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                        AssociationInfo TeamAssociationInfo = new AssociationInfo();
                        TeamAssociationInfo.setValue("MomTeamGroup", employeeDto.getTeamId());
                        childChange.getPropertyChanges().put("MomTeamGroup", TeamAssociationInfo);
                        childChange.getPropertyChanges().put("MomCompletedQuantNo", employeeDto.getJobProportion());
                        reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
                        reportWorkLcp.modify(reportWorkChange);
                    }
                   /* List<Object> list = PublicStatisticsMethods.getInstance().encapsulatingData(idsVo.getORDERID(), reportWorks);
                    //调光明接口
                    String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
                    if (codeNum.equals("5000")) {
                        resJson.put("info", "调用统计报工人员接口失败！");
                        resJson.put("status", 500);
                        return resJson;
                    }*/
//                    new GenerateQcTaskServiceImpl().generateQcTask(idsVo.getORDERID(), bendReportingDto.getBenNumber());
                }
                List<String> employeeIds = bendReportingDto.getEmployeeDtos().stream()
                        .map(EmployeeDto::getEmployeeId)
                        .filter(id -> id != null && !id.trim().isEmpty()) // 可选：过滤掉空值
                        .collect(Collectors.toList());
                String reportingWorkerString = StringConvertUtil.generateReportingWorkerString(employeeIds, time);
                IEntityData kzjData = kzjLcp.retrieve(idsVo.getKID()).getData();
                ModifyChangeDetail kzjChange = new ModifyChangeDetail(idsVo.getKID());
                BigDecimal momdSeamMeters = new BigDecimal(kzjData.getValue("MomdSeamMeters") == null ? "0" : kzjData.getValue("MomdSeamMeters").toString());
                BigDecimal momdCompleteMeters = new BigDecimal(kzjData.getValue("MomdCompleteMeters") == null ? "0" : kzjData.getValue("MomdCompleteMeters").toString());
                if (bendReportingDto.getFlag() == 0) {
                    if (momdSeamMeters.compareTo(momdCompleteMeters.add(bendReportingDto.getBenNumber())) != -1) {
                        kzjChange.getPropertyChanges().put("MomdCompleteMeters", momdCompleteMeters.add(bendReportingDto.getBenNumber()).toString());
                    } else {
                        resJson.put("info", "超过可报工米数，不可报工！");
                        resJson.put("status", 500);
                        return resJson;
                    }
                }
                BigDecimal momReinforceMeters = new BigDecimal(kzjData.getValue("MomReinforceMeters") == null ? "0" : kzjData.getValue("MomReinforceMeters").toString());
                BigDecimal momReinforceCompleteMeters = new BigDecimal(kzjData.getValue("MomReinforceCompleteMeters") == null ? "0" : kzjData.getValue("MomReinforceCompleteMeters").toString());
                if (bendReportingDto.getFlag() == 1) {
                    if (momReinforceMeters.compareTo(momReinforceCompleteMeters.add(bendReportingDto.getBenNumber())) != -1) {
                        kzjChange.getPropertyChanges().put("MomReinforceCompleteMeters", momReinforceCompleteMeters.add(bendReportingDto.getBenNumber()).toString());
                    } else {
                        resJson.put("info", "超过可报工米数，不可报工！");
                        resJson.put("status", 500);
                        return resJson;
                    }
                }
                ModifyChangeDetail detailChange = new ModifyChangeDetail(idsVo.getID());
                ModifyChangeDetail orderChange = new ModifyChangeDetail(idsVo.getORDERID());
                ModifyChangeDetail batchComponentChange = new ModifyChangeDetail(idsVo.getBATCHID());
                ModifyChangeDetail orderComponentChange = new ModifyChangeDetail(bendReportingDto.getId());
                detailChange.getPropertyChanges().put("reportStatus", "1");
                orderChange.getPropertyChanges().put("productionStatus", "1");
                orderChange.getPropertyChanges().put("reportingWorker", reportingWorkerString);
                batchComponentChange.getPropertyChanges().put("orderStatus", "1");
                orderComponentChange.getPropertyChanges().put("orderStatus", "1");
                if (momdSeamMeters.compareTo(momdCompleteMeters.add(bendReportingDto.getBenNumber())) <= 0 &&
                        momReinforceMeters.compareTo(momReinforceCompleteMeters.add(bendReportingDto.getBenNumber())) <= 0) {
                    detailChange.getPropertyChanges().put("reportStatus", "2");
                    orderChange.getPropertyChanges().put("productionStatus", "2");
                    detailChange.getPropertyChanges().put("reportQty", BigDecimal.ONE);
                    orderChange.getPropertyChanges().put("finishedNum", BigDecimal.ONE);
                }
                dispatcherDetailLcp.modify(detailChange);
                dispatcherOrderLcp.modify(orderChange);
                EntityFilter dispatcherOrderFilter = new EntityFilter();
                FilterCondition dispatcherOrderCondition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.Equal, idsVo.getBATCHID(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
                dispatcherOrderFilter.addFilterCondition(dispatcherOrderCondition);
                List<IEntityData> dispatcherDataList = dispatcherOrderLcp.query(dispatcherOrderFilter);
                List<String> resList = new ArrayList<>();
                for (IEntityData dispatcherOrderData : dispatcherDataList) {
                    if (dispatcherOrderData.getValue("productionStatus").toString().equals("YWG")) {
                        resList.add(dispatcherOrderData.getID());
                    }
                }
                if (dispatcherDataList.size() == resList.size()) {
                    batchComponentChange.getPropertyChanges().put("orderStatus", "2");
                    batchComponentChange.getPropertyChanges().put("finishQty", 1);
                    orderComponentChange.getPropertyChanges().put("orderStatus", "2");
                    orderComponentChange.getPropertyChanges().put("finishQty", 1);
                    kzjChange.getPropertyChanges().put("MomCompleteQty", 1);
                    EntityFilter zzFilter = new EntityFilter();
                    FilterCondition zzCondition = new FilterCondition(0, "HoleComponentId", ExpressCompareType.Equal, idsVo.getKID(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
                    zzFilter.addFilterCondition(zzCondition);
                    List<IEntityData> zzList = zzLcp.query(zzFilter);
                    if (zzList.size() != 0) {
                        ModifyChangeDetail zzChange = new ModifyChangeDetail(zzList.get(0).getID());
                        zzChange.getPropertyChanges().put("MomRelatedProcesses", "龙门焊");
                        zzLcp.modify(zzChange);
                    }
                }
                kzjLcp.modify(kzjChange);
                componentBatchOrderLcp.modify(batchComponentChange);
                componentOrderLcp.modify(orderComponentChange);
            }
            zzLcp.save();
            reportWorkLcp.save();
            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            componentBatchOrderLcp.save();
            componentOrderLcp.save();
            kzjLcp.save();
            LogUtil.error("===========================龙门焊报工结束==========================");
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("status", 500);
            resJson.put("info", e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 查询详情数据
     *
     * @param gantryWeldingDto
     * @return
     */
    private String getChildDetailSql(GantryWeldingDto gantryWeldingDto) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " k.MOMCOMPONENTORDERID ID, " +
                " o.JOBNUMBER JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER PARTSDRAWINGNUMBER, " +
                " o.COMPONENTDRAWINGNUMBER COMPONENTDRAWINGNUMBER, " +
                " o.HOLEASSEMBLY HOLEASSEMBLY, ");
        if (gantryWeldingDto.getFlag().equals("0")) {
            sb.append(" nvl(k.MOMDSEAMMETERS,0) TOTALMETERS, " +
                    " nvl(k.MOMDCOMPLETEMETERS,0) COMPLETEMETERS ");
        }
        if (gantryWeldingDto.getFlag().equals("1")) {
            sb.append(" nvl(k.MOMREINFORCEMETERS,0) TOTALMETERS, " +
                    " nvl(k.MOMREINFORCECOMPLETEMETERS,0) COMPLETEMETERS ");
        }
        sb.append(" FROM " +
                " DGMOMPTDGMOMGLLJKZJJH k " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON k.MOMCOMPONENTORDERID = o.ID " +
                "WHERE  " +
                "  k.MOMDATASTATE = 0 " +
                " AND o.HASDELETED = 0 " +
                " AND k.MOMCOMPONENTORDERID = '" + gantryWeldingDto.getID() + "' ");
        if (gantryWeldingDto.getFlag().equals("0")) {
            sb.append(" AND k.MOMDSEAMMETERS IS NOT NULL ");
        }
        if (gantryWeldingDto.getFlag().equals("1")) {
            sb.append(" AND k.MOMREINFORCEMETERS IS NOT NULL ");
        }
        sb.append(" AND ROWNUM = 1 ");
        return sb.toString();
    }

    /**
     * 主列表数据查询sql
     *
     * @param gantryWeldingDto
     * @return
     */
    private String getMainListSql(GantryWeldingDto gantryWeldingDto) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select res.ID,\n" +
                "       res.JOBNUMBER,\n" +
                "       res.PARTSDRAWINGNUMBER,\n" +
                "       res.COMPONENTDRAWINGNUMBER,\n" +
                "       res.HOLEASSEMBLY,\n" +
                "       res.PRODUCTSTATE\n" +
                "from (\n" +
                "         SELECT\n" +
                "             o.ID,\n" +
                "             o.JOBNUMBER                                         JOBNUMBER,\n" +
                "             o.PARTSDRAWINGNUMBER                                PARTSDRAWINGNUMBER,\n" +
                "             o.COMPONENTDRAWINGNUMBER                            COMPONENTDRAWINGNUMBER,\n" +
                "             o.HOLEASSEMBLY                                      HOLEASSEMBLY,\n" +
                "             CASE\n" +
                "                 when nvl(k.MOMREINFORCEMETERS, 0) > 0 and nvl(k.MOMREINFORCEMETERS, 0) = nvl(k.MOMREINFORCECOMPLETEMETERS, 0)\n" +
                "                     then 2\n" +
                "                 when nvl(k.MOMREINFORCEMETERS, 0) > 0 and nvl(k.MOMREINFORCECOMPLETEMETERS, 0) > 0 and\n" +
                "                      nvl(k.MOMREINFORCEMETERS, 0) > nvl(k.MOMREINFORCECOMPLETEMETERS, 0) then 1\n" +
                "                 when nvl(k.MOMREINFORCEMETERS, 0) > 0 and nvl(k.MOMREINFORCECOMPLETEMETERS, 0) = 0 then 0\n" +
                "                 ELSE 1 END                                      PRODUCTSTATE,\n" +
                "             row_number() over (partition by o.ID order by o.ID) rn\n" +
                "         FROM DGMOMPTDGMOMGLLJKZJJH k\n" +
                "                  LEFT JOIN DGMOMPTCOMPONENTORDER o ON k.MOMCOMPONENTORDERID = o.ID\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s on s.ID = o.PARTORDERPLANID\n" +
                "         WHERE k.MOMDATASTATE = 0\n" +
                "           AND o.HASDELETED = 0 ");
        if (gantryWeldingDto.getMOMPLANYEAR() != null && !gantryWeldingDto.getMOMPLANYEAR().equals("")) {
            sb.append(" AND s.MOMPLANYEAR = '" + gantryWeldingDto.getMOMPLANYEAR() + "'");
        }
        if (gantryWeldingDto.getMOMPLANMONTHLY() != null && !gantryWeldingDto.getMOMPLANMONTHLY().equals("")) {
            sb.append(" AND s.MOMPLANMONTHLY = '" + gantryWeldingDto.getMOMPLANMONTHLY() + "'");
        }
        if (gantryWeldingDto.getJobNumber() != null && !"".equals(gantryWeldingDto.getJobNumber())) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + gantryWeldingDto.getJobNumber() + "%' ");
        }
        if (gantryWeldingDto.getPartsDrawingNumber() != null && !"".equals(gantryWeldingDto.getPartsDrawingNumber())) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + gantryWeldingDto.getPartsDrawingNumber() + "%' ");
        }
        if (gantryWeldingDto.getComponentDrawingNumber() != null && !"".equals(gantryWeldingDto.getComponentDrawingNumber())) {
            sb.append(" AND o.COMPONENTDRAWINGNUMBER LIKE '%" + gantryWeldingDto.getComponentDrawingNumber() + "%' ");
        }
        sb.append("      ) res\n" +
                "WHERE res.rn = 1  ORDER BY res.JOBNUMBER,res.PARTSDRAWINGNUMBER \n ");
       /* if (gantryWeldingDto.getFlag().equals("1")) {
            sb.append(" and PRODUCTSTATE = '2' ");
        } else {
            sb.append(" and PRODUCTSTATE != '2' ");
        }*/
        return sb.toString();
    }

    private String getDispatcherDetailId(String componentOrderID, String flag) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  d.ID,o.ID ORDERID,b.ID BATCHID,k.ID KID " +
                "  FROM DGMOMPTDISPATCHORDERDETAIL d  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER o ON d.DISPATCHORDERID = o.ID " +
                "  LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON o.BATCHCOMPONENTORDERID = b.ID  " +
                "  LEFT JOIN DGMOMPTCOMPONENTORDER c ON b.COMPONENTORDERID = c.ID " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJKZJJH k ON k.MOMCOMPONENTORDERID = c.ID " +
                "  WHERE d.HASDELETED = 0 " +
                "  AND o.HASDELETED = 0 " +
                "  AND b.HASDELETED = 0 " +
                "  AND c.HASDELETED = 0 " +
                "  AND k.MOMDATASTATE = 0" +
                "  AND b.COMPONENTORDERID = '" + componentOrderID + "'");
      /*  if (flag.equals("0")) {
            sb.append(" AND o.PROCESSNAME LIKE '%龙门焊%' AND k.MOMDSEAMMETERS IS NOT NULL ");
        }
        if (flag.equals("1")) {
            sb.append(" AND o.PROCESSNAME LIKE '%加固%'  AND k.MOMREINFORCEMETERS IS NOT NULL  ");
        }*/
        return sb.toString();
    }

    private String getDetailChildSql(String componentOrderId, String flag) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT \n" +
                "  b.ID, \n" +
                "  b.MOMCOMPLETEDQUANTNO,\n" +
                "  b.MOMTEAMNAME                                  MOMDISPATCHINGGROUP,\n" +
                "  u.NAME_CHS                                     EMPLOYEENAME, \n" +
                " to_char ( b.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) MOMENDTIME \n " +
                " FROM \n" +
                " DGMOMPTDGMOMGLSCZXBZBG b \n" +
                " LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX m ON b.ID = m.PARENTID  \n" +
                " LEFT JOIN DGMOMPTDISPATCHORDER o ON o.ID = b.MOMDISPATCHORDER \n" +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON m.MOMTEAMGROUP = b.ID\n" +
                " LEFT JOIN gspuser u ON u.ID = m.MOMEMPLOYEEID \n" +
                " WHERE \n" +
                " b.MOMDATASTATE = 0 \n" +
                " AND m.MOMDATASTATE = 0 \n" +
                " AND b.MOMCOMPONENTORDERID = '" + componentOrderId + "'");
        if (flag.equals("0")) {
            sb.append(" AND o.PROCESSNAME LIKE '%龙门焊%' and b.MomBGType = '6' ");
        }
        if (flag.equals("1")) {
            sb.append(" AND o.PROCESSNAME LIKE '%加固%' and b.MomBGType = '9' ");
        }
        return sb.toString();
    }
}
