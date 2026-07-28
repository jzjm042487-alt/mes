package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.alibaba.excel.util.StringUtils;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.CompletionConfirmationDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.InspectionNumberDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.SaveWeldingRecordsDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.dto.ViewRecallRecords;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.ProcessNameAndCodeEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.QueryEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.TeamStatistics;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.entity.WithdrawReportWorkEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.query.WeldingMaterialApplicationQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.service.AssemblyProcessService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.PublicStatisticsMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.vo.TeamGroupUserInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.EmployeeDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.ReportUsers;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.zj.BaseServiceImpl;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.sysmanager.api.data.position.Position;
import io.iec.edp.caf.sysmanager.api.manager.user.UserPositionManager;
import lombok.SneakyThrows;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @Date 2023:12:06 11:00:45
 **/
@Service
public class AssemblyProcessServiceImpl extends BaseServiceImpl implements AssemblyProcessService {

    public static final String GxGsPz_URL = "http://10.81.132.33:5200/api/dgmompt/dgmomgl/v1.0/mom/GxGsPz/findGsInfoByDispatchorder";
    private String mainBql;
    private static final ThreadLocal<SimpleDateFormat> DATE_FORMAT_YYYY_MM_DD =
            ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy-MM-dd"));

    //========================================================101装配大工序派工页面==============================================================

    /**
     * 获取工作中心
     *
     * @return
     */
    @Override
    public JSONObject getWorkCenter() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取工作中心数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainBql = " SELECT ID,MOMWORKCENTERNAME FROM DGMOMPTGCJMHQYGZZXGL WHERE MOMDATASTATE = 0 ";
            List<WorkCenterVo> result = getBqlExecuter().executeSelectStatement(mainBql, new BaseConvertToList<WorkCenterVo>() {
            });
            JS.put("data", result);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取大工序
     *
     * @return
     */
    @Override
    public JSONObject getAssemblyProcess() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取大工序数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainBql = " SELECT ID,MOMPROCESSNAME FROM DGMOMPTDGMOMGLLJJCSJGXGL WHERE MOMDATASTATE = 0 AND MOMEFFECTIVEWORKSHOP = '27c506db-db09-4e6d-a44e-02eaa9eb41e6' ";
            List<AssemblyProcessVo> result = getBqlExecuter().executeSelectStatement(mainBql, new BaseConvertToList<AssemblyProcessVo>() {
            });
            JS.put("data", result);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 根据查询条件获取主列表数据 派工
     *
     * @param queryEntity@return
     */
    @Override
    public JSONObject getMainListData(QueryEntity queryEntity) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表信息成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getMainListSql(queryEntity);
            List<MainListDataVo> result = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<MainListDataVo>() {
            });
            if (result == null || result.size() == 0) {
                JS.put("data", result);
                return JS;
            }
            Map<String, List<MainListDataVo>> collect = result.stream().collect(Collectors.groupingBy(e -> e.getMOMPROCESSNAME() + e.getMOMCODENUMBER()));
            Set<String> strings = collect.keySet();
            List<MainListDataVo> res = new ArrayList<>();
            for (String str : strings) {
                //主表
                MainListDataVo mainData = new MainListDataVo();
                List<MainListDataVo> mainListDataVos = collect.get(str);
                /*mainListDataVos = mainListDataVos.stream()
                        .sorted(Comparator.comparing(e -> Integer.parseInt(e.getMOMCODENUMBER().split("#")[0])))
                        .collect(Collectors.toList());
                mainData.setMOMPROCESSCODE(mainListDataVos.get(0).getMOMPROCESSCODE());
                mainData.setMOMWORKCENTERNAME(mainListDataVos.get(0).getMOMWORKCENTERNAME());
                mainData.setJOBNUMBER(mainListDataVos.get(0).getJOBNUMBER());
                mainData.setBATCHNO(mainListDataVos.get(0).getBATCHNO());
                mainData.setPARTSDRAWINGNUMBER(mainListDataVos.get(0).getPARTSDRAWINGNUMBER());
                mainData.setCOMPONENTDRAWINGNUMBER(mainListDataVos.get(0).getCOMPONENTDRAWINGNUMBER());
                mainData.setSPECIFICATION(mainListDataVos.get(0).getSPECIFICATION());
                mainData.setMATERIAL(mainListDataVos.get(0).getMATERIAL());
                mainData.setMOMPROCESSNAME(mainListDataVos.get(0).getMOMPROCESSNAME());
                mainData.setBEGINTIME(mainListDataVos.get(0).getBEGINTIME());
                mainData.setENDTIME(mainListDataVos.get(0).getENDTIME());
                mainData.setMOMCODENUMBER(mainListDataVos.get(0).getMOMCODENUMBER());
                mainData.setPROCESSNUMBER(mainListDataVos.get(0).getPROCESSNUMBER());
                mainData.setCOMPLETENUMBER(mainListDataVos.get(0).getCOMPLETENUMBER());*/
                MainListDataVo mainListDataVo = mainListDataVos.get(0);
                BeanUtils.copyProperties(mainListDataVo, mainData);
                if (mainListDataVo.getCOMPLETENUMBER().compareTo(BigDecimal.ZERO) == 0) {
                    mainData.setPlanState("0");
                } else if (mainListDataVo.getCOMPLETENUMBER().compareTo(mainListDataVos.get(0).getPROCESSNUMBER()) == 0) {
                    mainData.setPlanState("2");
                } else {
                    mainData.setPlanState("1");
                }
                String min = mainListDataVos.stream().min(Comparator.comparing(MainListDataVo::getPROCESSSERIALNUMBER, Comparator.comparingInt(Integer::parseInt))).get().getPROCESSSERIALNUMBER();
                mainData.setPROCESSSERIALNUMBER(min);
                mainData.setMainListDataVoList(mainListDataVos);
                res.add(mainData);
            }
            Map<String, List<MainListDataVo>> groupedData = res.stream()
                    .collect(Collectors.groupingBy(vo -> vo.getMOMCODENUMBER().split("#")[0],
                            LinkedHashMap::new, // 保持插入顺序的映射
                            Collectors.toList()))
                    .entrySet().stream().sorted((e1, e2) -> Integer.compare(
                            Integer.parseInt(e1.getKey()),
                            Integer.parseInt(e2.getKey())))
                    .collect(Collectors.toMap(
                            Map.Entry::getKey,
                            e -> e.getValue().stream()
                                    .sorted(Comparator.comparing(vo -> vo.getMOMPROCESSCODE()))
                                    .collect(Collectors.toList()),
                            (e1, e2) -> e1,
                            LinkedHashMap::new
                    ));
            List<MainListDataVo> resList = new ArrayList<>();
            // 输出分组和排序结果
            groupedData.forEach((key, value) -> {
                value.forEach(vo -> resList.add(vo));
            });
            JS.put("data", resList);
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 派工下达
     *
     * @param dispatcherOrderIds@return
     */
    @Override
    public JSONObject dispatchIssued(List<String> dispatcherOrderIds) {
        JSONObject JS = new JSONObject();
        JS.put("info", "派工计划下达成功!");
        JS.put("status", 200);
        if (dispatcherOrderIds.isEmpty()) {
            JS.put("data", null);
            JS.put("info", "派工单id不能为空！");
            JS.put("status", 500);
            return JS;
        }
        try {
            syncTransaction(() -> {
                ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
                IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
                for (String dispatcherOrderId : dispatcherOrderIds) {
                    String constraintKey = "DISPATCH_ISSUE_" + dispatcherOrderId;
                    String insertSql = "INSERT INTO DGMOMPTDGMOMGLSYMDGXPGYSB " +
                            "(ID, BIZ_ID, BIZ_TYPE, CONSTRAINT_KEY, CREATED_ON) " +
                            "VALUES (SYS_GUID(), '" + dispatcherOrderId + "', 'DISPATCH_ISSUE', '" + constraintKey + "', SYSTIMESTAMP)";
                    try {
                        getBqlExecuter().executeBqlStatement(insertSql);
                    } catch (Exception e) {
                        if (isUniqueConstraintException(e)) {
                            throw new RuntimeException("派工单已经下发，不能重复派发！重复派工单id为：" + dispatcherOrderId);
                        }
                    }
                    IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(dispatcherOrderId).getData();
                    IEntityData newData = dispatcherDetailLcp.retrieveDefault();
                    ModifyChangeDetail detailChange = new ModifyChangeDetail(newData.getID());
                    ModifyChangeDetail orderChange = new ModifyChangeDetail(dispatcherOrderId);
                    // 派工时间
                    detailChange.getPropertyChanges().put("dispatchDate", new Date());
                    // 派工数量
                    detailChange.getPropertyChanges().put("dispatchNumber", dispatcherOrderData.getValue("qty"));
                    // 派工单id
                    AssociationInfo dispatcherOrderAssociationInfo = new AssociationInfo();
                    dispatcherOrderAssociationInfo.setValue("dispatchOrderId", dispatcherOrderId);
                    detailChange.getPropertyChanges().put("dispatchOrderId", dispatcherOrderAssociationInfo);
                    // 生产类型
                    detailChange.getPropertyChanges().put("dispatchType", "1");
                    // 计划开始/结束时间
                    detailChange.getPropertyChanges().put("planDate", dispatcherOrderData.getValue("beginDate"));
                    detailChange.getPropertyChanges().put("planEndDate", dispatcherOrderData.getValue("endDate"));
                    dispatcherDetailLcp.modify(detailChange);
                    // 班计划状态 + 已完成数量
                    orderChange.getPropertyChanges().put("planStatus", "2");
                    orderChange.getPropertyChanges().put("teamPlanFinishQty", dispatcherOrderData.getValue("qty"));
                    dispatcherOrderLcp.modify(orderChange);
                }
                dispatcherDetailLcp.save();
                dispatcherOrderLcp.save();
            });
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        }
        return JS;
    }

    /**
     * 判断是否是唯一约束异常
     */
    private boolean isUniqueConstraintException(Exception e) {
        String msg = e.getMessage();
        return msg != null && msg.contains("ConstraintViolationException");
    }


/*    @Override
    public  JSONObject dispatchIssued(List<String> dispatcherOrderIds) {
        JSONObject JS = new JSONObject();
        JS.put("info", "派工计划下达成功!");
        JS.put("status", 200);
        if (dispatcherOrderIds.isEmpty()) {
            JS.put("data", null);
            JS.put("info", "派工单id不能为空！");
            JS.put("status", 500);
            return JS;
        }
        String str = StringConvertUtil.listConvertInString(dispatcherOrderIds);
        String sql = " select DISPATCHORDERID DISPATCHERORDERID\n" +
                "from DGMOMPTDISPATCHORDERDETAIL\n" +
                "where HASDELETED = 0 and DISPATCHORDERID in (" + str + ")\n" +
                "group by DISPATCHORDERID\n" +
                "having count(*) > 1 ";
        List<MainListDataVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<MainListDataVo>() {
        });
        if (!CollectionUtils.isEmpty(result)) {
            List<String> disOrderIds = result.stream().map(e -> e.getDISPATCHERORDERID()).collect(Collectors.toList());
            String s = StringConvertUtil.listConvertInString(disOrderIds);
            JS.put("info", "派工单已经下发，不能重复派发！重复派工单id为：" + s);
            return JS;
        }
        try {
            syncTransaction(new CallBack() {
                @Override
                public void execute() {
                    ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                    //派工单明细表的beId
                    IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId("018220d8-3684-4e02-bc85-8b0043938394");
                    //派工单表的beId
                    IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
                    for (String dispatcherOrderId : dispatcherOrderIds) {
                        IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(dispatcherOrderId).getData();
                        IEntityData newData = dispatcherDetailLcp.retrieveDefault();
                        ModifyChangeDetail detailChange = new ModifyChangeDetail(newData.getID());
                        ModifyChangeDetail orderChange = new ModifyChangeDetail(dispatcherOrderId);
                        //派工时间
                        detailChange.getPropertyChanges().put("dispatchDate", new Date());
                        //派工数量(班计划数量)
                        detailChange.getPropertyChanges().put("dispatchNumber", dispatcherOrderData.getValue("qty"));
                        //派工单id
                        AssociationInfo dispatcherOrderAssociationInfo = new AssociationInfo();
                        dispatcherOrderAssociationInfo.setValue("dispatchOrderId", dispatcherOrderId);
                        detailChange.getPropertyChanges().put("dispatchOrderId", dispatcherOrderAssociationInfo);
                        //生产类型(1手动派工（工艺工序）,2:排料(备料工序)，3:外协，4：外委,5:焊接)
                        detailChange.getPropertyChanges().put("dispatchType", "1");
                        //派工人id
//                        String userId = CAFContext.current.getCurrentSession().getUserId();
//                        AssociationInfo peopleAssociationInfo = new AssociationInfo();
//                        peopleAssociationInfo.setValue("dispatchWorkerId", userId);
//                        detailChange.getPropertyChanges().put("dispatchWorkerId", peopleAssociationInfo);
                        //计划日期
                        detailChange.getPropertyChanges().put("planDate", dispatcherOrderData.getValue("beginDate"));
                        //计划结束时间
                        detailChange.getPropertyChanges().put("planEndDate", dispatcherOrderData.getValue("endDate"));
//                        if (dispatcherOrderData.getValue("processNo") == null || dispatcherOrderData.getValue("processNo").equals("")) {
//                            JS.put("data", null);
//                            JS.put("info", "工序编码不能为空！");
//                            JS.put("status", 500);
//                            return JS;
//                        }
//                        //工序编码
//                        String processNo = dispatcherOrderData.getValue("processNo").toString();
//                        if (dispatcherOrderData.getValue("processName") == null || dispatcherOrderData.getValue("processName").equals("")) {
//                            JS.put("data", null);
//                            JS.put("info", "工序名称不能为空！");
//                            JS.put("status", 500);
//                            return JS;
//                        }
//                        //工序名称
//                        String processName = dispatcherOrderData.getValue("processName").toString();
//                        String teamIdSql = getTeamIdSql(processNo, processName);
//                        List<WorkCenterVo> teamIds = jdbcutils.getForList(conn, WorkCenterVo.class, teamIdSql);
//                        if (teamIds.size() != 0) {
//                            AssociationInfo teamAssociationInfo = new AssociationInfo();
//                            //班组id
//                            teamAssociationInfo.setValue("teamId", teamIds.get(0).getID());
//                            detailChange.getPropertyChanges().put("teamId", teamAssociationInfo);
//                        }
                        dispatcherDetailLcp.modify(detailChange);
                        //班计划状态-0: 未做计划,1: 已做部分计划,2: 已完成计划
                        orderChange.getPropertyChanges().put("planStatus", "2");
                        //已完成班计划数量
                        orderChange.getPropertyChanges().put("teamPlanFinishQty", dispatcherOrderData.getValue("qty"));
                        dispatcherOrderLcp.modify(orderChange);
                    }
                    dispatcherDetailLcp.save();
                    dispatcherOrderLcp.save();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        }
        return JS;
    }*/

    /**
     * 计划撤回
     *
     * @param dispatcherOrderIds
     * @return
     */
    @Override
    public JSONObject planWithdrawal(List<String> dispatcherOrderIds) {
        JSONObject JS = new JSONObject();
        JS.put("info", "派工计划撤回成功!");
        JS.put("status", 200);
        if (dispatcherOrderIds.isEmpty()) {
            JS.put("data", null);
            JS.put("info", "派工单id不能为空！");
            JS.put("status", 500);
            return JS;
        }
        try {
            syncTransaction(new CallBack() {
                @SneakyThrows
                @Override
                public void execute() {
                    ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                    IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
                    IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
                    for (String dispatcherOrderId : dispatcherOrderIds) {
                        String constraintKey = "DISPATCH_ISSUE_" + dispatcherOrderId;
                        String deleteSql = "DELETE FROM DGMOMPTDGMOMGLSYMDGXPGYSB " +
                                "WHERE CONSTRAINT_KEY = '" + constraintKey + "' " +
                                "AND BIZ_TYPE = 'DISPATCH_ISSUE'";
                        getBqlExecuter().executeBqlStatement(deleteSql);
                        EntityFilter filter = new EntityFilter();
                        FilterCondition condition = new FilterCondition(0, "dispatchOrderId",
                                ExpressCompareType.Equal, dispatcherOrderId,
                                0, ExpressRelationType.Empty, ExpressValueType.Value);
                        filter.addFilterCondition(condition);
                        List<IEntityData> dispatcherDetailList = dispatcherDetailLcp.query(filter);
                        if (dispatcherDetailList.isEmpty()) {
                            throw new Exception("此派工单未下发计划!");
                        }
                        for (IEntityData dispatcherDetail : dispatcherDetailList) {
                            ModifyChangeDetail detail = new ModifyChangeDetail(dispatcherDetail.getID());
                            detail.getPropertyChanges().put("hasDeleted", true);
                            dispatcherDetailLcp.modify(detail);
                        }
                        ModifyChangeDetail order = new ModifyChangeDetail(dispatcherOrderId);
                        order.getPropertyChanges().put("planStatus", "0"); // 未派发
                        order.getPropertyChanges().put("teamPlanFinishQty", 0); // 已完成数量清零
                        dispatcherOrderLcp.modify(order);
                    }
                    dispatcherDetailLcp.save();
                    dispatcherOrderLcp.save();
                }
            });
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        }
        return JS;
    }
/*    @Override
    public JSONObject planWithdrawal(List<String> dispatcherOrderIds) {
        JSONObject JS = new JSONObject();
        JS.put("info", "派工计划撤回成功!");
        JS.put("status", 200);
        if (dispatcherOrderIds.size() == 0) {
            JS.put("data", null);
            JS.put("info", "派工单id不能为空！");
            JS.put("status", 500);
            return JS;
        }
        try {
            syncTransaction(new CallBack() {
                @SneakyThrows
                @Override
                public void execute() {
                    ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                    //派工单明细表的beId
                    IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId("018220d8-3684-4e02-bc85-8b0043938394");
                    //派工单表的beId
                    IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId("40f84b2e-8f64-4df3-a132-7bfffbd8bc83");
                    for (String dispatcherOrderId : dispatcherOrderIds) {
                        EntityFilter filter = new EntityFilter();
                        FilterCondition condition = new FilterCondition(0, "dispatchOrderId", ExpressCompareType.Equal, dispatcherOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                        filter.addFilterCondition(condition);
                        List<IEntityData> diapatherDetailList = dispatcherDetailLcp.query(filter);
                        if (diapatherDetailList.size() == 0) {
                            throw new Exception("此派工单未下发计划!");
                        }
                        for (IEntityData dispatcherDetail : diapatherDetailList) {
                            ModifyChangeDetail detail = new ModifyChangeDetail(dispatcherDetail.getID());
                            detail.getPropertyChanges().put("hasDeleted", true);
                            dispatcherDetailLcp.modify(detail);
                        }
                        ModifyChangeDetail order = new ModifyChangeDetail(dispatcherOrderId);
                        order.getPropertyChanges().put("planStatus", "0");
                        order.getPropertyChanges().put("teamPlanFinishQty", 0);
                        dispatcherOrderLcp.modify(order);
                    }
                    dispatcherDetailLcp.save();
                    dispatcherOrderLcp.save();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        }
        return JS;
    }*/

    //========================================================101大工序报工主页面==============================================================

    /**
     * 101大工序报工主列表页面
     *
     * @param queryEntity@return
     */
    @Override
    public JSONObject getReportWorkListData(QueryEntity queryEntity) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表信息成功!");
        JS.put("status", 200);
        List<TeamGroupUserInfoVo> teamGroupUserInfo = PublicStatisticsMethods.getInstance().getTeamGroupUserInfo();
        if (teamGroupUserInfo.isEmpty()) {
            JS.put("data", "");
            return JS;
        }
        List<String> list = teamGroupUserInfo.stream().map(e -> e.getMOMTEAMNAME()).distinct().collect(Collectors.toList());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getReportWorkListSql(queryEntity, list);
            String getCountSql = getReportWorkListCountSql(queryEntity, list);
            List<MainListDataVo> result = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<MainListDataVo>() {
            });
            Object o = getBqlExecuter().executeScalar(getCountSql);
            JS.put("data", result);
            JS.put("total", Integer.valueOf(o.toString()));
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", "获取列表信息失败!" + e.getLocalizedMessage());
            JS.put("status", 500);
        }
        return JS;
    }

    /**
     * 101大工序报工主页面-开工
     *
     * @param
     * @return
     */
    @Override
    public JSONObject startWork(List<String> dispatcherOrderDetailIds) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JSONObject JS = new JSONObject();
        JS.put("info", "开工成功!");
        JS.put("status", 200);
        IBefSessionManager sessionManager = SpringBeanUtils.getBean(IBefSessionManager.class);
        sessionManager.createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        JpaTransaction tran = null;
        try {
            tran = JpaTransaction.getTransaction();
            tran.begin(TransactionPropagation.REQUIRED);
            LogUtil.error("========================================大工序开工开始===================================");
            if (CollectionUtils.isEmpty(dispatcherOrderDetailIds)) {
                throw new IllegalArgumentException("请选择需要开工的派工单明细id!");
            }
            String str = getDispatcherDetailIdsString(dispatcherOrderDetailIds);
            String updateSql = "UPDATE DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS = '1', MOMBY1= '" + LocalDateTime.now().toString().replace("T", " ") + "' WHERE ID IN (" + str + ")";
            int updateCount = getBqlExecuter().executeBqlStatement(updateSql);
            if (updateCount == 0) {
                throw new RuntimeException("开工失败!未找到可更新的派工单明细");
            }
            String sql = "select distinct o.ID DISPATCHERORDERID " +
                    "from DGMOMPTDISPATCHORDERDETAIL d " +
                    "left join DGMOMPTDISPATCHORDER o on o.ID = d.DISPATCHORDERID " +
                    "where d.ID in (" + str + ") " +
                    "and to_number(nvl(o.MOMWIDTH, '0')) != 1 ";
            List<MainListDataVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<MainListDataVo>() {
            });
            List<String> dispatcherOrderIds = result.stream()
                    .map(MainListDataVo::getDISPATCHERORDERID)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            String cookies = CookieUtils.getCookies();
            for (String orderId : dispatcherOrderIds) {
                try {
                    Map<String, String> map = new HashMap<>();
                    map.put("id", orderId);
                    String response = SendHttpUtil.sendHttpPost(GxGsPz_URL, map, cookies, null);
                    LogUtil.error(String.format("========================================大工序开工请求工时接口%s===================================", response));
                    if (response == null || response.isEmpty()) {
                        throw new RuntimeException("HTTP请求返回空");
                    }
                    JSONObject jsonResponse = JSONObject.parseObject(response);
                    Integer code = jsonResponse.getInteger("code");
                    if (code != 200) {
                        throw new RuntimeException("HTTP请求失败，code：" + code + "，orderId：" + orderId);
                    }
                    JSONObject data = jsonResponse.getJSONObject("data");
                    BigDecimal zjHour = Optional.ofNullable(data.getBigDecimal("zjHour"))
                            .orElse(BigDecimal.ZERO)
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal djHour = Optional.ofNullable(data.getBigDecimal("djHour"))
                            .orElse(BigDecimal.ZERO)
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal hjHour = Optional.ofNullable(data.getBigDecimal("hjHour"))
                            .orElse(BigDecimal.ZERO)
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal sdZjHour = Optional.ofNullable(data.getBigDecimal("sdZjHour"))
                            .orElse(BigDecimal.ZERO)
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal sdDjHour = Optional.ofNullable(data.getBigDecimal("sdDjHour"))
                            .orElse(BigDecimal.ZERO)
                            .setScale(1, RoundingMode.HALF_UP);
                    BigDecimal sdHjHour = Optional.ofNullable(data.getBigDecimal("sdHjHour"))
                            .orElse(BigDecimal.ZERO)
                            .setScale(1, RoundingMode.HALF_UP);
                    ModifyChangeDetail changeDetail = new ModifyChangeDetail(orderId);
                    changeDetail.getPropertyChanges().put("quasiManHour", zjHour);
                    changeDetail.getPropertyChanges().put("singleManHour", djHour);
                    changeDetail.getPropertyChanges().put("baseTotalManHour", zjHour.add(hjHour));
                    changeDetail.getPropertyChanges().put("sdzjhour", sdZjHour);
                    changeDetail.getPropertyChanges().put("sddjhour", sdDjHour);
                    changeDetail.getPropertyChanges().put("sdhjhour", sdHjHour);
                    dispatcherOrderLcp.modify(changeDetail);
                } catch (Exception e) {
                    String errorMsg = "处理派工单 [" + orderId + "] 异常：" + e.getMessage();
                    LogUtil.error(errorMsg);
//                    throw new RuntimeException(errorMsg, e);
                }
            }
            dispatcherOrderLcp.save();
            tran.commit();
            LogUtil.error("========================================大工序开工成功===================================");
        } catch (Throwable e) {
            tran.rollback();
            LogUtil.error("=============开工失败！===============", e.getMessage());
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            sessionManager.closeCurrentSession();
        }
        return JS;

    }

    /**
     * 101大工序报工主页面-指派人员
     * ID：派工单明细id MOMTEAMNAME：人员id
     *
     * @param teamId@return
     */
    @Override
    public JSONObject assignPersonnel(TeamInfoVo teamId) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JSONObject JS = new JSONObject();
        JS.put("info", "指派人员成功!");
        JS.put("status", 200);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (teamId == null) {
                throw new Exception("派工单明细id不能为空!");
            }
            String updateSql = " UPDATE DGMOMPTDISPATCHORDERDETAIL SET DISPATCHWORKERID = '" + teamId.getMOMTEAMNAME() + "' WHERE ID = '" + teamId.getID() + "'";
            int i = getBqlExecuter().executeBqlStatement(updateSql);
            if (i == 0) {
                throw new Exception("指派人员失败!");
            }
            tran.commit();
        } catch (Exception e) {
            tran.rollback();
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 101大工序报工主页面-协作人员
     *
     * @param teamInfoVo @return
     */
    @Override
    public JSONObject getCollaboratingPersonnel(TeamInfoVo teamInfoVo) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bzLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
        try {
            if (teamInfoVo.getMOMTEAMNAME() != null) {
                Pattern pattern = Pattern.compile("[\u4e00-\u9fff]");
                Matcher matcher = pattern.matcher(teamInfoVo.getMOMTEAMNAME());
                String res = "";
                if (matcher.find()) {
                    String momteamname = teamInfoVo.getMOMTEAMNAME();
                    List<String> teamList = new ArrayList<>();
                    if (momteamname.contains("/")) {
                        teamList = Arrays.asList(momteamname.split("/"));
                    } else {
                        teamList.add(momteamname);
                    }
                    EntityFilter filter = new EntityFilter();
                    FilterCondition condition = new FilterCondition(0, "MomTeamName", ExpressCompareType.In, teamList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                    filter.addFilterCondition(condition);
                    List<IEntityData> mainList = bzLcp.query(filter);
                    List<String> nameId = new ArrayList<>();
                    if (!mainList.isEmpty()) {
                        mainList.stream().forEach(e -> nameId.add(e.getID()));
                    }
                    for (String id : nameId) {
                        res = res + "'" + id + "'" + ",";
                    }
                }
                teamInfoVo.setFlag(res);
            }
            String personnelBql = getCollaboratingPersonnelBql(teamInfoVo);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<ReportUsers> resList = getBqlExecuter().executeSelectStatement(personnelBql, new BaseConvertToList<ReportUsers>() {
            });
            resJson.put("data", resList);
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
     * 101大工序报工主页面-报工
     *
     * @param assemblyProcessReportingVo@return
     */
    @Override
    public JSONObject reportingWork(AssemblyProcessReportingVo assemblyProcessReportingVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "报工成功!");
        JS.put("status", 200);
        if (assemblyProcessReportingVo == null) {
            JS.put("info", "报工对象不能为空!");
            JS.put("status", 500);
            return JS;
        }
        try {
            syncTransaction(new CallBack() {
                @SneakyThrows
                @Override
                public void execute() {
                    System.out.println("===========================大工序报工开始====================================");
                    LogUtil.error("===========================大工序报工开始", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                    IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
                    IStandardLcp dispatchDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
                    IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
                    IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
                    IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
                    getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                    String userId = CAFContext.current.getCurrentSession().getUserId();
                    String name = CAFContext.current.getCurrentSession().getUserName();
                    String date = DATE_FORMAT_YYYY_MM_DD.get().format(new Date());
                    String dispatcherDetailId = assemblyProcessReportingVo.getId();
                    IEntityData dispatchOrderDetailData = dispatchDetailLcp.retrieve(dispatcherDetailId).getData();
                    if (dispatchOrderDetailData == null) {
                        throw new Exception("派工单明细表不存在此数据:" + dispatcherDetailId);
                    }
                    String momDispatchOrderId = ((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
                    String totalSql = " select\n" +
                            "       NVL(sum(m.REPORTEDWORKHOURS),0) REPORTEDWORKHOURS \n" +
                            "from DGMOMPTDGMOMHQYBZBGDMX m\n" +
                            "         left join DGMOMPTDGMOMGLSCZXBZBG b on b.ID = m.PARENTID\n" +
                            "where b.MOMDATASTATE = 0\n" +
                            "  and m.MOMDATASTATE = 0\n" +
                            "  and b.MOMDISPATCHORDERDETAIL = '" + dispatcherDetailId + "' ";
                    Object sum = getBqlExecuter().executeScalar(totalSql);
                    BigDecimal reportQty = new BigDecimal(sum.toString());
                    ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatcherDetailId);
                    if (reportQty.add(assemblyProcessReportingVo.getReportNumber()).compareTo(assemblyProcessReportingVo.getTotalHours()) > 0) {
                        throw new Exception("本次报工工时超过可报工工时！");
                    } else if (reportQty.add(assemblyProcessReportingVo.getReportNumber()).compareTo(assemblyProcessReportingVo.getTotalHours()) == 0) {
                        detailChange.getPropertyChanges().put("reportStatus", "2");
                    } else {
                        detailChange.getPropertyChanges().put("reportStatus", "1");
                    }
                    detailChange.getPropertyChanges().put("reportQty", reportQty.add(assemblyProcessReportingVo.getReportNumber()));
                    dispatchDetailLcp.modify(detailChange);
                    dispatchDetailLcp.save();
                    //======================================================执行保存到派工单报工记录表=========================================================
                    LogUtil.error("===========================大工序保存报工记录表", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                    ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                    //派工单明细id关联字段
                    AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                    DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatcherDetailId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                    //派工单id关联字段
                    AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                    DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatchOrderId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                    //零件订单分批id
                    String componentBatchOrderId = dispatchOrderLcp.retrieve(((AssociationInfo) dispatchOrderDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString()).getData().getValue("batchComponentOrderId").toString();
                    AssociationInfo batchAssociationInfo = new AssociationInfo();
                    batchAssociationInfo.setValue("MomPartOrder", componentBatchOrderId);
                    reportWorkChange.getPropertyChanges().put("MomPartOrder", batchAssociationInfo);
                    //工厂ID   101
                    AssociationInfo cjAssociationInfo = new AssociationInfo();
                    cjAssociationInfo.setValue("MomWorkshopId", "27c506db-db09-4e6d-a44e-02eaa9eb41e6");
                    reportWorkChange.getPropertyChanges().put("MomWorkshopId", cjAssociationInfo);
                    //零件订单id
                    String componentOrderId = ((AssociationInfo) componentBatchOrderLcp.retrieve(componentBatchOrderId).getData().getValue("componentOrderId")).getValue("componentOrderId").toString();
                    AssociationInfo componentOrderAssociationInfo = new AssociationInfo();
                    componentOrderAssociationInfo.setValue("MomComponentOrderId", componentOrderId);
                    reportWorkChange.getPropertyChanges().put("MomComponentOrderId", componentOrderAssociationInfo);
                    reportWorkChange.getPropertyChanges().put("MomWeightCoefficient", assemblyProcessReportingVo.getWeightCoefficient());
                    reportWorkChange.getPropertyChanges().put("MomWeightCoefficientId", assemblyProcessReportingVo.getWeightCoefficientId());
                    //报工数量(总的工作占比)
//                    reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(assemblyProcessReportingVo.getReportNumber()));
                    reportWorkChange.getPropertyChanges().put("ReportedWorkHours", assemblyProcessReportingVo.getReportNumber());
                    //检验编号
                    reportWorkChange.getPropertyChanges().put("InspectionNumber", assemblyProcessReportingVo.getInspectionNumber());
                    //报工时间
                    reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                    reportWorkChange.getPropertyChanges().put("Remark", "大工序报工");
                    //更新派工单的状态和数量======================================================================================
                    IEntityData dispatcherOrderData = dispatchOrderLcp.retrieve(momDispatchOrderId).getData();
                    if (dispatcherOrderData == null) {
                        throw new Exception("脏数据，派工单数据不存在！");
                    }
                    List<String> employeeIds = assemblyProcessReportingVo.getEmployeeDtos().stream()
                            .map(EmployeeDto::getEmployeeId)
                            .filter(id -> id != null && !id.trim().isEmpty())
                            .collect(Collectors.toList());
                    String reportingWorkerString = StringConvertUtil.generateReportingWorkerString(employeeIds, date);
                    if (!assemblyProcessReportingVo.getEmployeeDtos().isEmpty()) {
                        for (EmployeeDto employeeDto : assemblyProcessReportingVo.getEmployeeDtos()) {
                            if (employeeDto.getEmployeeId() == null || "".equals(employeeDto.getEmployeeId())) {
                                throw new Exception("人员ID为空！");
                            }
                            ArrayList<String> childCode = new ArrayList<>();
                            childCode.add("DGMOMHQYBZBGDMX");
                            ArrayList<String> mainId = new ArrayList<>();
                            mainId.add(reportWorkData.getID());
                            IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                            //员工id
                            String employeeId = employeeDto.getEmployeeId();
                            AssociationInfo employeeAssociationInfo = new AssociationInfo();
                            employeeAssociationInfo.setValue("MomEmployeeId", employeeId);
                            childChange.getPropertyChanges().put("MomEmployeeId", employeeAssociationInfo);
                            childChange.getPropertyChanges().put("MomCompletedQuantNo", employeeDto.getJobProportion());
                            AssociationInfo teamAssociationInfo = new AssociationInfo();
                            teamAssociationInfo.setValue("MomTeamGroup", employeeDto.getTeamId());
                            childChange.getPropertyChanges().put("MomTeamGroup", teamAssociationInfo);
                            childChange.getPropertyChanges().put("ReportedWorkHours", new BigDecimal(employeeDto.getWorkHours()));
                            childChange.getPropertyChanges().put("MomWorkHoursAmount", employeeDto.getMomWorkHoursAmount());
                            reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
                            reportWorkLcp.modify(reportWorkChange);
                        }
                    }
                    ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
                    dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorkerString);
                    //计划数量=已报工数量+完工数量
                    LogUtil.error("===========================大工序报工更新派工单状态", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                    dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
                    BigDecimal add = reportQty.add(assemblyProcessReportingVo.getReportNumber());
                    if (add.compareTo(assemblyProcessReportingVo.getTotalHours()) >= 0) {
                        dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                    }
                    dispatchOrderChange.getPropertyChanges().put("finishedNum", add);
                    dispatchOrderLcp.modify(dispatchOrderChange);
                    dispatchOrderLcp.save();
                    String oneSql = " select \n" +
                            "count(1) count\n" +
                            "FROM DGMOMPTDISPATCHORDER\n" +
                            "where HASDELETED = 0 " +
                            "and BATCHCOMPONENTORDERID = '" + componentBatchOrderId + "' ";
                    Object one = getBqlExecuter().executeScalar(oneSql);
                    String twoSql = " select\n" +
                            "count(1) count\n" +
                            "FROM DGMOMPTDISPATCHORDER\n" +
                            "where HASDELETED = 0\n" +
                            "  and productionStatus = '2'\n" +
                            "  and BATCHCOMPONENTORDERID = '" + componentBatchOrderId + "' ";
                    Object two = getBqlExecuter().executeScalar(twoSql);
                    //如果所有工序的需求数量和已报工数量都相同，就可以更新零件订单分批表和零件订单表的报工数据
                    ModifyChangeDetail componentBatchOrderChange = new ModifyChangeDetail(componentBatchOrderId);
                    //零件订单id
                    ModifyChangeDetail componentOrderChange = new ModifyChangeDetail(componentOrderId);
                    if (Integer.parseInt(one.toString()) == Integer.parseInt(two.toString())) {
                        //更新零件订单分批表报工数量==================================================================================================
                        componentBatchOrderChange.getPropertyChanges().put("finishQty", componentBatchOrderLcp.retrieve(componentBatchOrderId).getData().getValue("qty"));
                        componentBatchOrderChange.getPropertyChanges().put("orderStatus", "2");
                        //更新零件订单表报工数量==================================================================================================
                        componentOrderChange.getPropertyChanges().put("finishQty", componentOrderLcp.retrieve(componentOrderId).getData().getValue("qty"));
                        componentOrderChange.getPropertyChanges().put("orderStatus", "2");
                    } else {
                        componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
                        componentOrderChange.getPropertyChanges().put("orderStatus", "1");
                    }
                    componentBatchOrderLcp.modify(componentBatchOrderChange);
                    componentOrderLcp.modify(componentOrderChange);
                    componentBatchOrderLcp.save();
                    componentOrderLcp.save();
                    reportWorkLcp.save();
                    String sql = updateWeldQCTask(dispatcherOrderData.getID(), userId, name, assemblyProcessReportingVo.getMomBatchNo());
                    int i = getBqlExecuter().executeBqlStatement(sql);
                    if (i > 0) {
                        String getWeldDetailIdSql = getWeldDetailIdSql(dispatcherOrderData.getID());
                        List<WeldDetailVo> weldDetailVos = getBqlExecuter().executeSelectStatement(getWeldDetailIdSql, new BaseConvertToList<WeldDetailVo>() {
                        });
                        if (!weldDetailVos.isEmpty()) {
                            WeldDetailVo weldDetailVo = weldDetailVos.get(0);
                            String updateWeldDetailIdSql = updateWeldDetailIdSql(weldDetailVo, name);
                            LogUtil.error("===========================大工序报工更新焊缝明细表sql", updateWeldDetailIdSql);
                            getBqlExecuter().executeBqlStatement(updateWeldDetailIdSql);
                        }
                    }
                    System.out.println("===========================大工序报工开始====================================");
                    LogUtil.error("===========================大工序报工结束", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                }
            });
        } catch (Throwable e) {
            LogUtil.error("===========================大工序报工失败" + e.getLocalizedMessage(), LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            JS.put("info", "报工失败!" + e.getLocalizedMessage());
            JS.put("status", 500);
        }
        return JS;
    }

    private String updateWeldDetailIdSql(WeldDetailVo weldDetailVo, String userName) {
        StringBuilder sb = new StringBuilder();
        sb.append(" update  " +
                "    DGMOMPTDGMOMGLLXHFMXB  " +
                " set MOMISOCCUPY     = '1',  " +
                "    DISPATCHORDERID = '" + weldDetailVo.getDISPATCHID() + "',  " +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',  " +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate  " +
                " where ID = '" + weldDetailVo.getWELDDETAILID() + "' ");
        return sb.toString();
    }

    private String getWeldDetailIdSql(String dispatcherOrderId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select t.dispatchid DISPATCHID, t.welddetailid WELDDETAILID, wqt.ID ID " +
                "from (SELECT mdo.ID   dispatchid, " +
                "        hfmxb.id welddetailid, " +
                "        hfb.MOMPARENTMATERIAL, " +
                "        hfb.MOMPARENTOUTSIDEDIAMETER, " +
                "        hfb.MOMPARENTWALLTHICKNESS, " +
                "        hfb.MOMSUBMATERIAL, " +
                "        hfb.MOMSUBOUTSIDEDIAMETER, " +
                "        hfb.MOMSUBWALLTHICKNESS " +
                " FROM DGMOMPTDISPATCHORDER mdo " +
                "          LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON mdo.BATCHCOMPONENTORDERID = mcob.ID " +
                "          LEFT JOIN DGMOMPTCOMPONENTORDER mco ON mcob.COMPONENTORDERID = mco.ID " +
                "          LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb ON mco.PFID = pfb.ID " +
                "          LEFT JOIN DGMOMPTDGMOMGLLXHFB hfb ON pfb.MOMPLJLBID = hfb.MOMPLJLBID " +
                "          LEFT JOIN DGMOMPTDGMOMGLLXHFMXB hfmxb ON hfb.ID = hfmxb.PARENTID " +
                "          LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS sp ON sp.MOMPROCESSCODE = mdo.PROCESSNO " +
                "          LEFT JOIN DGMOMPTDGYJYPARTANDWELD weld " +
                "                    ON weld.MOMWELDPROCESSES = sp.ID AND weld.MOMWELDTYPE = hfb.MOMWELDTYPEID " +
                " WHERE hfmxb.MOMISOCCUPY = '0' " +
                "   and mdo.HASDELETED = '0' " +
                "   and mcob.HASDELETED = '0' " +
                "   and weld.MOMDATASTATE = '0' " +
                "   and hfb.MOMDATASTATE = '0' " +
                "   and hfmxb.MOMDATASTATE = '0' " +
                "   and mdo.ID = '" + dispatcherOrderId + "' " +
                "   and ROWNUM <= (select count(pfbmx.ID) - 1 " +
                "                  from DGMOMPTDISPATCHORDER mdo " +
                "                           LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob on mdo.BATCHCOMPONENTORDERID = mcob.ID " +
                "                           LEFT JOIN DGMOMPTCOMPONENTORDER mco on mcob.COMPONENTORDERID = mco.ID " +
                "                           LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfbmx on mco.PFID = pfbmx.PARENTID " +
                "                  where mdo.ID = '" + dispatcherOrderId + "') " +
                ") t " +
                "   left join  DGMOMPTWELDQCTASK wqt on t.welddetailid = wqt.WELDDETAILID ");
       /* sb.append(" select t.dispatchid DISPATCHID, " +
                "       t.welddetailid WELDDETAILID, " +
                "       wqt.ID ID " +
                " from (select mdo.ID   dispatchid, " +
                "             hfmxb.id welddetailid, " +
                "             hfb.MOMPARENTMATERIAL, " +
                "             hfb.MOMPARENTOUTSIDEDIAMETER, " +
                "             hfb.MOMPARENTWALLTHICKNESS, " +
                "             hfb.MOMSUBMATERIAL, " +
                "             hfb.MOMSUBOUTSIDEDIAMETER, " +
                "             hfb.MOMSUBWALLTHICKNESS " +
                "      from DGMOMPTDISPATCHORDER mdo, " +
                "           DGMOMPTCOMPONENTBATCHORDER mcob, " +
                "           DGMOMPTCOMPONENTORDER mco, " +
                "           DGMOMPTDGMOMGLLXWLGLLJPFB pfb, " +
                "           DGMOMPTDGYJYPARTANDWELD weld, " +
                "           DGMOMPTDGMOMGLLXHFB hfb, " +
                "           DGMOMPTDGMOMGLLXHFMXB hfmxb, " +
                "           DGMOMPTDGYJYSTANDARDPROCESS sp " +
                "      where mdo.BATCHCOMPONENTORDERID = mcob.ID " +
                "        and mcob.COMPONENTORDERID = mco.ID " +
                "        and mco.PFID = pfb.ID " +
                "        and pfb.MOMPLJLBID = hfb.MOMPLJLBID " +
                "        and hfb.ID = hfmxb.PARENTID " +
                "        and hfmxb.MOMISOCCUPY = '0' " +
                "        and sp.MOMPROCESSCODE = mdo.PROCESSNO " +
                "        and weld.MOMWELDPROCESSES = sp.ID " +
                "        and weld.MOMWELDTYPE = hfb.MOMWELDTYPEID " +
                "        and mdo.HASDELETED = '0' " +
                "        and mcob.HASDELETED = '0' " +
                "        and weld.MOMDATASTATE = '0' " +
                "        and hfb.MOMDATASTATE = '0' " +
                "        and hfmxb.MOMDATASTATE = '0' " +
                "        and mdo.ID = '" + dispatcherOrderId + "' " +
                "        and ROWNUM <= (select count(pfbmx.ID) - 1 " +
                "                       from DGMOMPTDISPATCHORDER mdo, " +
                "                            DGMOMPTCOMPONENTBATCHORDER mcob, " +
                "                            DGMOMPTCOMPONENTORDER mco, " +
                "                            DGMOMPTDGMOMGLLXWLGLLJPFBMX pfbmx " +
                "                       where mdo.BATCHCOMPONENTORDERID = mcob.ID " +
                "                         and mcob.COMPONENTORDERID = mco.ID " +
                "                         and mco.PFID = pfbmx.PARENTID " +
                "                         and mdo.ID = '" + dispatcherOrderId + "')) t, " +
                "     DGMOMPTWELDQCTASK wqt " +
                " where t.welddetailid = wqt.WELDDETAILID; ");*/
        return sb.toString();
    }

    public String updateWeldQCTask(String dispatcherOrderId, String userId, String userName, String momBatchNo) {
//        String res = "";
//        for (String dispatcherOrderId : dispatcherOrderIds) {
//            res = res + "'" + dispatcherOrderId + "',";
//        }
        String resStr = " UPDATE DGMOMPTWELDQCTASK" +
                " SET DECLARANTER      = '" + userName + "'," +
                "    DECLARANTERID    = '" + userId + "'," +
                "    DECLARANTTIME    = sysdate," +
                "    DISPATCHWORKER   = '" + userName + "'," +
                "    DISPATCHWORKERID = '" + userId + "'," +
                "    ASSEMBLYBATCHNO = '" + momBatchNo + "'," +
                "    DISPATCHTIME     = sysdate," +
                "    TASKSTATUS       = '2'" +
//                " WHERE DISPATCHORDERID IN (" + (res == null || "".equals(res) ? res : res.substring(0, res.length() - 1)) + ")" +
                " WHERE DISPATCHORDERID = '" + dispatcherOrderId + "'" +
                "  AND QCTASKTYPE IN ('2','3','4','6') AND TASKSTATUS = '11' ";
        return resStr;
    }

    /**
     * 101大工序报工主页面-获取报工记录
     *
     * @param assemblyProcessReportingVo@return
     */
    @Override
    public JSONObject reportingWorkRecords(AssemblyProcessReportingVo assemblyProcessReportingVo) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String bql = reportingWorkRecords(assemblyProcessReportingVo.getId());
            List<ReportingWorkRecordVo> mainDataList = getBqlExecuter().executeSelectStatement(bql, new BaseConvertToList<ReportingWorkRecordVo>() {
            });
            resJson.put("data", mainDataList);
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
     * 101大工序报工主页面-获取权重系数
     *
     * @param processNameAndCodeEntity@return
     */
    @Override
    public JSONObject getWeightCoefficient(ProcessNameAndCodeEntity processNameAndCodeEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getWeightCoefficientSql(processNameAndCodeEntity);
            List<WeightCoefficientVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeightCoefficientVo>() {
            });
            resJson.put("data", mainDataList);
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getWeightCoefficientSql(ProcessNameAndCodeEntity processNameAndCodeEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT w.ID, w.PROCESSCODE, w.PROCESSNAME, w.WORKHOURMIN, w.WORKHOURMINCOEFFICIENT " +
                " FROM  DGMOMPTDGMOMGLHQYSYMCJGXWH  w " +
                "         LEFT JOIN DGMOMPTDGMOMGLCJGXWHS m ON m.PARENTID = w.ID " +
                "         LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS p ON m.STANDARDWH = p.ID " +
                " WHERE m.MOMDATASTATE = 0 " +
                "  AND w.MOMDATASTATE = 0 " +
                "  AND p.MOMPROCESSCODE = '" + processNameAndCodeEntity.getProcessNo() + "' ");
        return sb.toString();
    }


    /**
     * 获取所有人员
     *
     * @return
     */
    @Override
    public JSONObject getAllPeople() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.BZGLMETAID.getMetaId(), EntityIdEnum.GSPUSERMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String bql = getAllPeopleBql();
            List<ReportUsers> mainDataList = getBqlExecuter().executeSelectStatement(bql, refIds, new BaseConvertToList<ReportUsers>() {
            });
            resJson.put("data", mainDataList);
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
     * 报工撤回
     *
     * @param withdrawReportWorkEntity@return
     */
    @Override
    public JSONObject withdrawReportWork(WithdrawReportWorkEntity withdrawReportWorkEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "撤回成功!");
        resJson.put("status", 200);
        if (withdrawReportWorkEntity == null && withdrawReportWorkEntity.getReportWorkers().size() == 0) {
            resJson.put("info", "请选择需要撤回报工记录的人员!'");
            resJson.put("status", 500);
            return resJson;
        }
        try {
            syncTransaction(new CallBack() {
                public void execute() {
                    String dispatcherOrderDetailId = withdrawReportWorkEntity.getDispatcherOrderDetailId();
                    List<String> reportWorkers = withdrawReportWorkEntity.getReportWorkers();
                    String userName = CAFContext.current.getCurrentSession().getUserName();
                    getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                    String reportWorkerStr = "";
                    for (String reportWorker : reportWorkers) {
                        reportWorkerStr = reportWorkerStr + "'" + reportWorker + "',";
                    }
                    String bgSql = getBgSql(dispatcherOrderDetailId, reportWorkerStr.substring(0, reportWorkerStr.length() - 1));
                    List<ReportRecordsVo> bgList = getBqlExecuter().executeSelectStatement(bgSql, new BaseConvertToList<ReportRecordsVo>() {
                    });
                    //需要撤回的总数
                    BigDecimal sum = bgList.stream().map(e -> e.getMOMCOMPLETEDQUANTNO()).reduce(BigDecimal.ZERO, BigDecimal::add);
                    if (bgList.size() > 0) {
                        String sql = "";
                        for (ReportRecordsVo reportRecordsVo : bgList) {
                            sql = sql + "'" + reportRecordsVo.getCHILDID() + "',";
                        }
                        String updateMx = "UPDATE DGMOMPTDGMOMHQYBZBGDMX SET MOMDATASTATE = 1,MOMCREATEEDIT_LASTCHANGEDON = SYSDATE,MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "' " +
                                "WHERE ID IN (" + (sql.equals("") ? sql : sql.substring(0, sql.length() - 1)) + ")";
                        getBqlExecuter().executeBqlStatement(updateMx);
                        Map<String, List<ReportRecordsVo>> collect = bgList.stream().collect(Collectors.groupingBy(e -> e.getMAINID()));
                        Set<String> keys = collect.keySet();
                        for (String key : keys) {
                            List<ReportRecordsVo> reportRecordsVos = collect.get(key);
                            BigDecimal sum1 = reportRecordsVos.stream().map(e -> e.getMOMCOMPLETEDQUANTNO()).reduce(BigDecimal.ZERO, BigDecimal::add);
                            ReportRecordsVo reportRecordsVo = reportRecordsVos.get(0);
                            BigDecimal momNumber = reportRecordsVo.getTOTAL().subtract(sum1);
                            reportRecordsVo.setMOMCOMPLETEDQUANTNO(momNumber);
                            String updateBgRecords = updateBgRecords(reportRecordsVo);
                            getBqlExecuter().executeBqlStatement(updateBgRecords);
                        }
                        String bql = getWithdrawReportWork("0", dispatcherOrderDetailId);
                        List<ReportRecordsVo> bgList1 = getBqlExecuter().executeSelectStatement(bql, new BaseConvertToList<ReportRecordsVo>() {
                        });
                        if (bgList1.size() > 0) {
                            BigDecimal reportQty = bgList1.get(0).getMOMCOMPLETEDQUANTNO();
                            BigDecimal subtract = reportQty.subtract(sum);
                            String sql1 = "";
                            if (subtract.compareTo(BigDecimal.ZERO) == 0) {
                                sql1 = " UPDATE DGMOMPTDISPATCHORDERDETAIL SET REPORTSTATUS = '0',REPORTQTY = 0 WHERE ID = '" + dispatcherOrderDetailId + "'";
                            } else {
                                sql1 = " UPDATE DGMOMPTDISPATCHORDERDETAIL SET REPORTSTATUS = '1',REPORTQTY = '" + subtract + "' WHERE ID = '" + dispatcherOrderDetailId + "'";
                            }
                            getBqlExecuter().executeBqlStatement(sql1);
                        }
                    }
                    String bql1 = getWithdrawReportWork("1", dispatcherOrderDetailId);
                    List<WithdrawReportWorkVo> res = getBqlExecuter().executeSelectStatement(bql1, new BaseConvertToList<WithdrawReportWorkVo>() {
                    });
                    String momdispatchorder = res.get(0).getMOMDISPATCHORDER();
                    //查询派工单的已报数量
                    String bql2 = getWithdrawReportWork("2", momdispatchorder);
                    List<ReportRecordsVo> res2 = getBqlExecuter().executeSelectStatement(bql2, new BaseConvertToList<ReportRecordsVo>() {
                    });
                    BigDecimal finishNum = res2.get(0).getMOMCOMPLETEDQUANTNO();
                    if (res2.size() > 0) {
                        BigDecimal subtract = finishNum.subtract(sum);
                        String sql = "";
                        if (subtract.compareTo(BigDecimal.ZERO) == 0) {
                            sql = " UPDATE DGMOMPTDISPATCHORDER SET PRODUCTIONSTATUS = '0',FINISHEDNUM = 0 WHERE ID = '" + momdispatchorder + "'";
                        } else {
                            sql = " UPDATE DGMOMPTDISPATCHORDER SET PRODUCTIONSTATUS = '1',FINISHEDNUM = '" + subtract + "' WHERE ID = '" + momdispatchorder + "'";
                        }
                        getBqlExecuter().executeBqlStatement(sql);
                    }
                    String batchOrderID = res.get(0).getMOMPARTORDER();
                    String sql3 = getWithdrawReportWork("3", batchOrderID);
                    List<WithdrawReportWorkVo> count = getBqlExecuter().executeSelectStatement(sql3, new BaseConvertToList<WithdrawReportWorkVo>() {
                    });
                    if (count.size() > 0) {
                        Integer countDisOrderOne = Integer.valueOf(count.get(0).getCOUNTONE().toString());
                        Integer countDisOrderTwo = Integer.valueOf(count.get(1).getCOUNTONE().toString());
                        //更新分批订单状态
                        if (countDisOrderOne != countDisOrderTwo) {
                            String bql4 = getWithdrawReportWork("4", batchOrderID);
                            getBqlExecuter().executeBqlStatement(bql4);

                        }
                    }
                    String comOrderId = res.get(0).getMOMCOMPONENTORDERID();
                    String sql5 = getWithdrawReportWork("5", comOrderId);
                    List<WithdrawReportWorkVo> count2 = getBqlExecuter().executeSelectStatement(sql5, new BaseConvertToList<WithdrawReportWorkVo>() {
                    });
                    if (count2.size() > 0) {
                        Integer countComOrderOne = Integer.valueOf(count2.get(0).getCOUNTONE().toString());
                        Integer countComOrderTwo = Integer.valueOf(count2.get(1).getCOUNTONE().toString());
                        //更新零件订单状态
                        if (countComOrderOne != countComOrderTwo) {
                            String bql6 = getWithdrawReportWork("6", comOrderId);
                            getBqlExecuter().executeBqlStatement(bql6);
                        }
                    }
                }
            });
        } catch (Throwable e) {
            e.printStackTrace();
            resJson.put("info", "撤回失败!" + e.getLocalizedMessage());
            resJson.put("status", 500);
        }
        return resJson;
    }

    private String updateBgRecords(ReportRecordsVo reportRecordsVo) {
        String userName = CAFContext.current.getCurrentSession().getUserName();
        StringBuilder sb = new StringBuilder();
        sb.append(" UPDATE DGMOMPTDGMOMGLSCZXBZBG SET ");
        if (reportRecordsVo.getMOMCOMPLETEDQUANTNO().equals("0") && reportRecordsVo.getTOTAL().equals(reportRecordsVo.getMOMCOMPLETEDQUANTNO())) {
            sb.append(" MOMDATASTATE = 1, ");
        }
        sb.append(" MOMWITHDRAWALBUSINESS       = '大工序', " +
                " MOMCOMPLETEDQUANTNO         = '" + reportRecordsVo.getMOMCOMPLETEDQUANTNO() + "', " +
                " MOMCREATEEDIT_LASTCHANGEDON = SYSDATE, " +
                " MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "' " +
                " WHERE ID = '" + reportRecordsVo.getMAINID() + "' ");
        return sb.toString();
    }

    private String getBgSql(String dispatcherOrderDetailId, String reportWorkerStr) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT b.ID MAINID, " +
                "       b.ReportedWorkHours TOTAL, " +
                "       m.ID CHILDID, " +
                "       m.ReportedWorkHours MOMCOMPLETEDQUANTNO " +
                " FROM DGMOMPTDGMOMHQYBZBGDMX m " +
                "         LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG b ON m.PARENTID = b.ID " +
                " WHERE m.MOMDATASTATE = 0 AND b.MOMDATASTATE = 0 " +
                "  AND b.MOMDISPATCHORDERDETAIL = '" + dispatcherOrderDetailId + "' " +
                "  AND m.MOMEMPLOYEEID IN (" + reportWorkerStr + ") ");
        return sb.toString();
    }

    /**
     * 判断是否有撤回报工的权限
     *
     * @return
     */
    @Override
    public boolean havePermission() {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            UserPositionManager positionManager = SpringBeanUtils.getBean(UserPositionManager.class);
            String userId = CAFContext.current.getCurrentSession().getUserId();
            List<Position> positions = positionManager.getPositionsByUserId(userId);
            if (positions != null && positions.size() > 0) {
                for (Position position : positions) {
                    if (position.getName().equals("101装配作业长") || position.getName().equals("101装配班组长") || position.getName().equals("软件开发岗位")) {
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return false;
    }

    /**
     * 查看撤回记录
     *
     * @return
     */
    @Override
    public JSONObject viewRecallRecords(ViewRecallRecords viewRecallRecords) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询撤回记录成功");
        resJson.put("status", 200);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getViewRecallRecords(viewRecallRecords);
            String countSql = getViewRecallRecordsCount(viewRecallRecords);
            List<ViewRecallRecordVo> mainDataList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ViewRecallRecordVo>() {
            });
            Object o = getBqlExecuter().executeScalar(countSql);
            int count = 0;
            if (o != null) {
                count = Integer.valueOf(o.toString());
            }
            resJson.put("data", mainDataList);
            resJson.put("total", count);
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getViewRecallRecords(ViewRecallRecords viewRecallRecords) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT a.PROCESSNAME,a.JOBNUMBER,a.PARTSDRAWINGNUMBER,a.USERNAME,a.RECALLTIME  " +
                " FROM (" +
                " SELECT " +
                " o.PROCESSNAME, " +
                " o.JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER, " +
                " g.NAME_CHS USERNAME, " +
                " TO_CHAR(b.MOMCREATEEDIT_LASTCHANGEDON,'YYYY-MM-DD HH24:MI:SS') RECALLTIME," +
                " ROWNUM rn " +
                "FROM " +
                " DGMOMPTDGMOMHQYBZBGDMX m  " +
                " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG b ON m.PARENTID = b.ID  " +
                " LEFT JOIN DGMOMPTDISPATCHORDER o ON b.MOMDISPATCHORDER = o.ID  " +
                " LEFT JOIN GSPUSER g ON g.ID = m.MOMEMPLOYEEID  " +
                "WHERE " +
                " m.MOMDATASTATE = 1  " +
//                " AND b.MOMWITHDRAWALBUSINESS = '大工序'" +
                " AND b.MOMDATASTATE = 1 " +
                " AND o.JOBNUMBER IS NOT NULL ");
        if (viewRecallRecords.getJobNumber() != null && !"".equals(viewRecallRecords.getJobNumber())) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + viewRecallRecords.getJobNumber() + "%'");
        }
        if (viewRecallRecords.getPartsDrawingNumber() != null && !"".equals(viewRecallRecords.getPartsDrawingNumber())) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + viewRecallRecords.getPartsDrawingNumber() + "%'");
        }
        if (viewRecallRecords.getStartTime() != null && !"".equals(viewRecallRecords.getStartTime())) {
            sb.append(" AND b.MOMCREATEEDIT_LASTCHANGEDON >= TO_DATE('" + viewRecallRecords.getStartTime() + "','YYYY-MM-DD') ");
        }
        if (viewRecallRecords.getEndTime() != null && !"".equals(viewRecallRecords.getEndTime())) {
            sb.append(" AND b.MOMCREATEEDIT_LASTCHANGEDON <= TO_DATE('" + viewRecallRecords.getEndTime() + "','YYYY-MM-DD') ");
        }
        sb.append(" AND ROWNUM <= " + viewRecallRecords.getCurrentPage() + " * " + viewRecallRecords.getPageSize() + " " +
                " ) a " +
                " WHERE  a.rn > (" + viewRecallRecords.getCurrentPage() + " -1 )* " + viewRecallRecords.getPageSize() + " ");
        return sb.toString();
    }

    private String getViewRecallRecordsCount(ViewRecallRecords viewRecallRecords) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT  COUNT(1) COUNT" +
                " FROM " +
                " DGMOMPTDGMOMHQYBZBGDMX m  " +
                " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG b ON m.PARENTID = b.ID  " +
                " LEFT JOIN DGMOMPTDISPATCHORDER o ON b.MOMDISPATCHORDER = o.ID  " +
                " LEFT JOIN GSPUSER g ON g.ID = m.MOMEMPLOYEEID  " +
                "WHERE " +
                " m.MOMDATASTATE = 1  " +
//                " AND b.MOMWITHDRAWALBUSINESS = '大工序'" +
                " AND b.MOMDATASTATE = 1 " +
                " AND o.JOBNUMBER IS NOT NULL ");
        if (viewRecallRecords.getJobNumber() != null && !"".equals(viewRecallRecords.getJobNumber())) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + viewRecallRecords.getJobNumber() + "%'");
        }
        if (viewRecallRecords.getPartsDrawingNumber() != null && !"".equals(viewRecallRecords.getPartsDrawingNumber())) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + viewRecallRecords.getPartsDrawingNumber() + "%'");
        }
        if (viewRecallRecords.getStartTime() != null && !"".equals(viewRecallRecords.getStartTime())) {
            sb.append(" AND b.MOMCREATEEDIT_LASTCHANGEDON >= TO_DATE('" + viewRecallRecords.getStartTime() + "','YYYY-MM-DD') ");
        }
        if (viewRecallRecords.getEndTime() != null && !"".equals(viewRecallRecords.getEndTime())) {
            sb.append(" AND b.MOMCREATEEDIT_LASTCHANGEDON <= TO_DATE('" + viewRecallRecords.getEndTime() + "','YYYY-MM-DD') ");
        }
        return sb.toString();
    }

    /**
     * 班组统计
     *
     * @param teamStatistics
     * @return
     */
    @Override
    public JSONObject teamStatistics(TeamStatistics teamStatistics) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询班组统计成功!'");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getTeamStatistics(teamStatistics);
            List<ReportUsers> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<ReportUsers>() {
            });
            resJson.put("data", mainDataList);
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
     * 查询检验编码
     *
     * @param inspectionNumberDto
     * @return
     */
    @Override
    public Result<?> getInspectionNumber(InspectionNumberDto inspectionNumberDto) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询班组统计成功!'");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getInspectionNumberSql(inspectionNumberDto);
            List<DynamicResultRow> dynamicResultRows = getBqlExecuter().executeSelectStatement(sql);
            List<String> list = new ArrayList<>();
            if (dynamicResultRows != null && dynamicResultRows.size() > 0) {
                dynamicResultRows.stream().forEach(e -> list.add(e.get("qcno").toString()));
            }
            return Result.OK(list, "获取检验编码成功！");
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
            return Result.error(e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    @Override
    public Result<?> queryWiNumber(ProcessNameAndCodeEntity query) {
        if (query == null || StringConvertUtil.isEmpty(query.getSsbjid()) || StringConvertUtil.isEmpty(query.getProcessNo()) || StringConvertUtil.isEmpty(query.getComponentDrawingNumber())) {
            return Result.error("部件guid/工序编码/零件图号不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = queryWiNumberSql(query);
            List<QueryWiNumberVo> resList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryWiNumberVo>() {
            });
            return Result.OK(resList, "查询成功！");
        });
    }

    private String queryWiNumberSql(ProcessNameAndCodeEntity query) {
        return " SELECT DISTINCT dhf.WINUMBER,\n" +
                "                dhf.hjff\n" +
                "FROM DGMOMPTDGFGMCOMPONENT com\n" +
                "         LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX gylxmx\n" +
                "                   ON com.id = gylxmx.MOMCOMPONENTGID\n" +
                "         LEFT JOIN DGMOMPTDGFGMPROCESSCARD card ON card.id = gylxmx.MOMPROCEDURELD\n" +
                "         LEFT JOIN DGMOMPTMOMDGFGMPLMGYK gyk ON gyk.id = card.wjmc\n" +
                "         LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON gyk.ID = gykmx.PARENTID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf\n" +
                "                   ON (dhf.CARDFILEID = GYK.CARDFILEID AND dhf.PROCESSID = gykmx.PROCESSID)\n" +
                "WHERE com.SSBJGUID = '" + query.getSsbjid() + "'\n" +
                "  and com.DRAWING = '" + query.getComponentDrawingNumber() + "'\n" +
                "  and gykmx.PROCESSNUMBER = '" + query.getProcessNo() + "'\n" +
                "  AND dhf.WINUMBER IS NOT NULL\n" +
                "ORDER BY com.DRAWING ";
    }

    @Override
    public Result<?> queryWeldingMaterialApplicationList(WeldingMaterialApplicationQuery query) {
/*        if (query == null || StringUtils.isEmpty(query.getMomDocumentTime())) {
            return Result.error("单据日期不能为空！");
        }*/
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getWeldingMaterialApplicationListSql(query);
            List<WeldingMaterialApplicationVo> rawList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldingMaterialApplicationVo>() {
            });
            List<WeldingMaterialApplicationVo> resultList = new ArrayList<>();
            if (!CollectionUtils.isEmpty(rawList)) {
                Map<String, List<WeldingMaterialApplicationVo>> groupMap = rawList.stream()
                        .collect(Collectors.groupingBy(WeldingMaterialApplicationVo::getId));
                for (Map.Entry<String, List<WeldingMaterialApplicationVo>> entry : groupMap.entrySet()) {
                    List<WeldingMaterialApplicationVo> groupItems = entry.getValue();
                    WeldingMaterialApplicationVo firstItem = groupItems.get(0);
                    String specStr = groupItems.stream()
                            .map(item -> item.getMomMark() + "/" + item.getMomSpecifications())
                            .collect(Collectors.joining(","));
                    WeldingMaterialApplicationVo vo = new WeldingMaterialApplicationVo();
                    vo.setId(firstItem.getId());
                    vo.setMomNumber(firstItem.getMomNumber());
                    vo.setMomSteelSealNumber(firstItem.getMomSteelSealNumber());
                    vo.setMomMark(firstItem.getMomMark());
                    vo.setMomSpecifications(specStr);
                    resultList.add(vo);
                }
            }
            return Result.OK(resultList, "查询成功！");
        });
    }


    private String getWeldingMaterialApplicationListSql(WeldingMaterialApplicationQuery query) {
        String sql = "  select s.ID,\n" +
                "       s.MOMNUMBER,\n" +
                "       s.MOMSTEELSEALNUMBER,\n" +
                "       j.MOMMARK,\n" +
                "       j.MOMSPECIFICATIONS\n" +
                "from DGMOMPTDGMOMGLLJJCKGLSLCRK s\n" +
                "         left join DGMOMPTLJSLCRKMX m on s.ID = m.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLJJCKGLJCSJWH j on m.MOMMATERIALID = j.ID\n" +
                "where s.MOMDATASTATE = 0\n" +
                "  and m.MOMDATASTATE = 0\n" +
                "  and s.MOMDOCUMENTTYPE = '1'";
        if (!StringConvertUtil.isEmpty(query.getJobNumber())) {
            sql += " AND s.MOMJOBNUMBER LIKE '%" + query.getJobNumber() + "%'";
        }
        if (!StringConvertUtil.isEmpty(query.getPartNumber())) {
            sql += " AND s.MOMCOMPONENTDRAWING LIKE '%" + query.getPartNumber() + "%'";
        }
        if (!StringConvertUtil.isEmpty(query.getProcessNumber())) {
            sql += " AND s.MomProcessNumber LIKE '%" + query.getProcessNumber() + "%'";
        }
        if (!StringConvertUtil.isEmpty(query.getComponentNumber())) {
            sql += " AND s.MomCompDrawNo LIKE '%" + query.getComponentNumber() + "%'";
        }
        if (!StringConvertUtil.isEmpty(query.getMomDocumentTime())) {
            sql += " AND TO_CHAR(s.MOMDOCUMENTTIME, 'YYYY-MM-DD') = '" + query.getMomDocumentTime() + "' ";
        }
        return sql + " order by s.MOMDOCUMENTTIME desc ";
    }


    @Override
    public Result<?> queryWPSNumber(WeldingMaterialApplicationQuery query) {
        if (query == null || StringUtils.isEmpty(query.getSsbjguid()) || StringUtils.isEmpty(query.getProcessCode())) {
            return Result.error("必要参数ssbjguid/工序编码不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = queryWPSNumberSql(query);
            List<WeldSeamInfoVo> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldSeamInfoVo>() {
            });
            return Result.OK(list, "查询成功！");
        });
    }

    private String queryWPSNumberSql(WeldingMaterialApplicationQuery query) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT DISTINCT\n" +
                "    DHF.HFID,\n" +
                "    card.WJMC,\n" +
                "    card.gxbm,\n" +
                "    CARD.SSBJDH,\n" +
                "    LJQD.DRAWING,\n" +
                "    CARD.GXMC,\n" +
                "    dhf.WPSNUMBER,\n" +
                "    dhfmx.hflx,\n" +
                "    dhfmx.hfbm,\n" +
                "    hfhc.hjff,\n" +
                "    hfhc.weldname,\n" +
                "    hfhc.weldspecifications\n" +
                "FROM\n" +
                "    DGMOMPTDGFGMPROCESSCARD card\n" +
                "        LEFT JOIN DGMOMPTMOMDGFGMPLMGYKMX gykmx ON ( gykmx.PARENTID = card.WJMC AND card.gxbm = gykmx.PROCESSNUMBER )\n" +
                "        LEFT JOIN DGMOMPTDGFGMPROCESSROUTEMX GXLXMX ON GXLXMX.MOMPROCEDURELD=CARD.ID\n" +
                "        LEFT JOIN DGMOMPTDGFGMCOMPONENT LJQD ON GXLXMX.MOMCOMPONENTGID=LJQD.ID\n" +
                "        LEFT JOIN DGMOMPTDGMOMGLLJPLMGXHFTEMP dhf ON  dhf.PROCESSID = gykmx.PROCESSID\n" +
                "        LEFT JOIN DGMOMPTSYNCWELDINGDETAIL dhfmx ON dhfmx.weldSeamID=DHF.HFID\n" +
                "        LEFT JOIN DGMOMPTSYNCWELDINGMRLRATE hfhc ON hfhc.theidofthesubtable = dhfmx.id\n" +
                "WHERE\n" +
                "    card.SSBJGUID='" + query.getSsbjguid() + "'\n" +
                "  AND  card.gxbm='" + query.getProcessCode() + "'\n" +
                "  AND hfhc.HJFF IS NOT NULL ");
        return sb.toString();
    }


    @Override
    public Result<?> queryWeldingMaterialApplicationDetailList(List<String> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return Result.error("参数ids不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getWeldingMaterialApplicationDetailListSql(StringConvertUtil.listConvertInString(ids));
            List<WeldingMaterialApplicationDetailListVo> rawList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldingMaterialApplicationDetailListVo>() {
            });
            return Result.OK(rawList, "查询成功！");
        });
    }

    private String getWeldingMaterialApplicationDetailListSql(String s) {
        return " select h.ID              HJID,\n" +
                "       hjmx.ID           HJMXID,\n" +
                "       h.WMREQUISITIONID SLID,\n" +
                "       h.MOMZCWJANDHC,\n" +
                "       s.MOMWELDEDPARTS,\n" +
                "       hjmx.WeldSeamCount,\n" +
                "       hjmx.WeldPass,\n" +
                "       j.MOMMARK,\n" +
                "       j.MOMSPECIFICATIONS,\n" +
                "       j.MOMINSPECTIONCODE,\n" +
                "       hjmx.ActualPreheatTemp,\n" +
                "       hjmx.ActualweldCurrent,\n" +
                "       hjmx.Actualweldvoltage,\n" +
                "       hjmx.ACTUALINTERLAYERTEMP,\n" +
                "       hjmx.SurfaceQuality,\n" +
                "       hjmx.SlmxId,\n" +
                "       hjmx.weldType,\n" +
                "       s.MOMSTEELSEALNUMBER\n" +
                "from DGMOMPTDGMOMGLLXBGHJZB h\n" +
                "         left join DGMOMPTDGMOMGLLXSJHJCS hjmx on hjmx.PARENTID = h.ID\n" +
                "         left join DGMOMPTDGMOMGLLJJCKGLSLCRK s on s.id = h.WMREQUISITIONID\n" +
                "         left join DGMOMPTLJSLCRKMX slmx on hjmx.slmxId = slmx.ID\n" +
                "         left join DGMOMPTDGMOMGLLJJCKGLJCSJWH j on slmx.MOMMATERIALID = j.ID\n" +
                "where h.MOMDATASTATE = 0\n" +
                "  and hjmx.MOMDATASTATE = 0\n" +
                "  and h.WMREQUISITIONID IN (" + s + ") ";
    }

    @Override
    public Result<?> getWeldingMaterialApplicationDetailList(List<String> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return Result.error("参数ids不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getSLMXSql(StringConvertUtil.listConvertInString(ids));
            List<WeldingMaterialApplicationDetailListVo> rawList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldingMaterialApplicationDetailListVo>() {
            });
            return Result.OK(rawList, "查询成功！");
        });
    }

    @Override
    public Result<?> saveWeldingRecords(List<SaveWeldingRecordsDto> list) {
        if (CollectionUtil.isEmpty(list)) {
            return Result.error("保存数据不能为空");
        }
        String slId = list.stream()
                .filter(dto -> StringUtils.isNotBlank(dto.getSlid()))
                .findFirst()
                .map(SaveWeldingRecordsDto::getSlid)
                .orElse(null);
        if (StringUtils.isBlank(slId)) {
            return Result.error("申请单id不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp bghjLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.BGHJZBMETAID.getMetaId());
            Map<String, List<SaveWeldingRecordsDto>> slidGroupMap = list.stream()
                    .collect(Collectors.groupingBy(SaveWeldingRecordsDto::getSlid));
            for (Map.Entry<String, List<SaveWeldingRecordsDto>> entry : slidGroupMap.entrySet()) {
                String slid = entry.getKey();
                List<SaveWeldingRecordsDto> dtoList = entry.getValue();
                String hjid = dtoList.stream()
                        .filter(dto -> StringUtils.isNotBlank(dto.getHjid()))
                        .findFirst()
                        .map(SaveWeldingRecordsDto::getHjid)
                        .orElse(null);
                if (StringUtils.isBlank(hjid)) {
                    hjid = bghjLcp.retrieveDefault().getID();
                }
                SaveWeldingRecordsDto mainData = dtoList.get(0);
                ModifyChangeDetail mainChange = new ModifyChangeDetail(hjid);
                mainChange.getPropertyChanges().put("WorkshopId", mainData.getWorkshopId());
                mainChange.getPropertyChanges().put("WmRequisitionId", slid);
                mainChange.getPropertyChanges().put("DispatchingOrderId", mainData.getDispatchOrderId());
                for (SaveWeldingRecordsDto dto : dtoList) {
                    String childId = StringUtils.isEmpty(dto.getHjmxid()) ? bghjLcp.retrieveDefaultChild(Collections.singletonList(EntityIdEnum.HJCSCODE.getMetaId()), Collections.singletonList(hjid)).getID() : dto.getHjmxid();
                    ModifyChangeDetail changeDetail = new ModifyChangeDetail(childId);
                    HashMap<String, Object> changes = changeDetail.getPropertyChanges();
                    changes.put("ActualPreheatTemp", dto.getActualPreheatTemp());
                    changes.put("ActualInterlayerTemp", dto.getActualinterlayertemp());
                    changes.put("ActualWeldCurrent", dto.getActualweldCurrent());
                    changes.put("ActualWeldVoltage", dto.getActualweldvoltage());
                    changes.put("SurfaceQuality", dto.getSurfaceQuality());
                    changes.put("WeldSeamCount", dto.getWeldSeamCount());
                    changes.put("WeldPass", dto.getWeldPass());
                    changes.put("SlmxId", dto.getSlmxid());
                    mainChange.addChildChangeSet(EntityIdEnum.HJCSCODE.getMetaId(), changeDetail);
                }
                bghjLcp.modify(mainChange);
            }
            bghjLcp.save();
            return Result.OK("保存成功");
        });
    }

    @Override
    public Result<?> deleteWeldingRecords(List<String> hjmxIds) {
        if (CollectionUtil.isEmpty(hjmxIds)) {
            return Result.error("参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = " update DGMOMPTDGMOMGLLXSJHJCS\n" +
                    "set MOMCREATEEDIT_LASTCHANGEDBY = '" + CAFContext.current.getCurrentSession().getUserName() + "',\n" +
                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                    "    MOMDATASTATE                = 1\n" +
                    "where ID in (" + StringConvertUtil.listConvertInString(hjmxIds) + ") ";
            int i = getBqlExecuter().executeBqlStatement(sql);
            if (i == 0) {
                throw new Exception("删除失败！");
            }
            return Result.OK("删除成功");
        });
    }

    @Override
    public Result<?> completionConfirmation(CompletionConfirmationDto dto) {
        if (dto == null || StringConvertUtil.isEmpty(dto.getDispatcherOrderId()) || StringConvertUtil.isEmpty(dto.getNotes())) {
            return Result.error("参数不能为空！");
        }
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        return SessionUtils.executeMethodWithSW(() -> {

            String sql = " UPDATE DGMOMPTDISPATCHORDER\n" +
                    "SET MOMBY11 = TO_CHAR(SYSDATE, 'yyyy-mm-dd hh24:mi:ss'),\n" +
                    "    MOMBY13 = '" + CAFContext.current.getCurrentSession().getUserName() + "',\n" +
                    "    MOMBY14 = '" + dto.getNotes() + "'\n" +
                    "WHERE ID = '" + dto.getDispatcherOrderId() + "' ";
            int i = getBqlExecuter().executeBqlStatement(sql);
            if (i == 0) {
                throw new Exception("更新失败！");
            }
            return Result.OK("更新成功");
        });
    }

    private String getSLMXSql(String s) {
        return " select s.ID SLID,\n" +
                "       m.ID SLMXID,\n" +
                "       s.MOMWELDEDPARTS,\n" +
                "       j.MOMMARK,\n" +
                "       j.MOMSPECIFICATIONS,\n" +
                "       j.MOMINSPECTIONCODE,\n" +
                "       s.MOMSTEELSEALNUMBER\n" +
                "from DGMOMPTDGMOMGLLJJCKGLSLCRK s\n" +
                "         left join DGMOMPTLJSLCRKMX m on s.ID = m.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLJJCKGLJCSJWH j on m.MOMMATERIALID = j.ID\n" +
                "where s.MOMDATASTATE = 0\n" +
                "  and m.MOMDATASTATE = 0\n" +
                "  and s.ID in (" + s + ")\n" +
                "order by s.MOMDOCUMENTTIME desc ";
    }

    private String getInspectionNumberSql(InspectionNumberDto inspectionNumberDto) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select distinct QCNO\n" +
                "from DGMOMPTDGMOMGLHQYSCZXCCGLMX\n" +
                "where SKUDESCR like '%钢管%'\n" +
                "  and CONSUMEBRANCH like '%101%'\n" +
                "  and JOBNUMBER like '%" + inspectionNumberDto.getJobNumber() + "%'\n" +
                "  and FIGURENO like '%" + inspectionNumberDto.getPartNumber() + "%' ");
        return sb.toString();
    }

    //获取列表数据sql
    private String getMainListSql(QueryEntity queryEntity) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  a.DISPATCHERORDERID, " +
                "  a.JOBNUMBER, " +
                "  a.PARTSDRAWINGNUMBER," +
                "  a.SDDJHOUR,\n" +
                "  a.SDHJHOUR,\n" +
                "  a.SDZJHOUR," +
                "  a.SETTLEMENTTYPE jsType," +
                "  a.COMPONENTDRAWINGNUMBER,a.BASETOTALMANHOUR, " +
                "  a.PROCESSNAME, " +
                "  a.PROCESSNO, " +
                "  a.PROCESSCONTENT, " +
                "  NVL(a.PROCESSSERIALNUMBER,'0') PROCESSSERIALNUMBER, " +
                "  a.QTY, " +
                "  a.SINGLEMANHOUR, " +
                "  a.QUASIMANHOUR, " +
                "  NVL(a.PRODUCTIONSTATUS,'0') PRODUCTIONSTATUS, " +
                "  NVL(a.PLANSTATUS,'0') PLANSTATUS, " +
                "  a.BEGINDATE, " +
                "  a.BEGINTIME, " +
                "  a.ENDDATE, " +
                "  a.ENDTIME, " +
                "  a.MOMCODENUMBER, " +
                "  a.BATCHODERID, " +
                "  a.MOMPROCESSNAME, " +
                "  a.SSBJID," +
                "       (SELECT MRL " +
                "        FROM DGMOMPTDGFGMCOMPONENT " +
                "        WHERE DRAWING = a.DRAWING " +
                "          AND SSBJGUID = a.SSBJGUID " +
                "          AND ljlb = '筒身' " +
                "          AND ROWNUM = 1) MATERIAL, " +
                "       (SELECT PLMGUIGE " +
                "        FROM DGMOMPTDGFGMCOMPONENT " +
                "        WHERE DRAWING = a.DRAWING " +
                "          AND SSBJGUID = a.SSBJGUID " +
                "          AND ljlb = '筒身' " +
                "          AND ROWNUM = 1) SPECIFICATION," +
                "  TO_CHAR(a.MOMTEAM) TEAM, " +
                "  NVL(a.MOMPROCESSCODE,'0099') MOMPROCESSCODE, " +
                "  count( 1 ) over ( PARTITION BY a.MOMPROCESSNAME,a.MOMCODENUMBER ) PROCESSNUMBER, " +
                "  count( CASE WHEN a.PLANSTATUS = 2 THEN 1 END ) over ( PARTITION BY a.MOMPROCESSNAME,a.MOMCODENUMBER ) COMPLETENUMBER " +
                " FROM ( " +
                " SELECT " +
                " res.* " +
                " FROM " +
                "( SELECT " +
                " o.ID DISPATCHERORDERID, " +
                " o.JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER, " +
                " o.SDDJHOUR,\n" +
                " o.SDHJHOUR,\n" +
                " o.SDZJHOUR," +
                " o.COMPONENTDRAWINGNUMBER, o.BASETOTALMANHOUR," +
                " o.PROCESSNAME, " +
                " o.PROCESSNO, " +
                " o.PROCESSCONTENT, " +
                " o.PROCESSSERIALNUMBER, " +
                " s.SETTLEMENTTYPE, " +
                " o.QTY, " +
                " o.SINGLEMANHOUR, " +
                " o.QUASIMANHOUR, " +
                " o.PRODUCTIONSTATUS, " +
                " o.PLANSTATUS, " +
                " TO_CHAR(o.BEGINDATE,'YYYY-MM-DD HH24:MI:SS.FF') BEGINDATE, " +
                " TO_CHAR(o.ENDDATE,'YYYY-MM-DD HH24:MI:SS.FF') ENDDATE, " +
                " TO_CHAR(b.BEGINDATE) BEGINTIME, " +
                " TO_CHAR(b.ENDDATE) ENDTIME, " +
                " m.MOMCODENUMBER, " +
                " b.ID BATCHODERID, " +
                " q.DRAWING, " +
                " q.SSBJGUID, " +
                " nvl(gx.MOMPROCESSNAME,'未分组工序') MOMPROCESSNAME, " +
                " gx.MOMTEAM, " +
                " gx.MOMPROCESSCODE, " +
                " s.SSBJID," +
                " ROW_NUMBER () OVER ( PARTITION BY o.ID ORDER BY o.PROCESSSERIALNUMBER ) AS RN " +
                "FROM " +
                " DGMOMPTDISPATCHORDER o " +
                " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON b.ID = o.BATCHCOMPONENTORDERID " +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT q ON b.COMPONENTGID = q.ID " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER c ON c.ID = b.COMPONENTORDERID  " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = c.PARTORDERPLANID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX m ON m.MOMCOMPONENTBATCHID = o.BATCHCOMPONENTORDERID " +
                " LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.MOMAFFILIATEDFACTORY = o.MOMWORKSHOPLD AND pr.MOMPROCESSCODE = o.PROCESSNO " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gm ON gm.MOMPROCESSID = pr.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL gx ON gm.PARENTID = gx.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL z ON z.ID = pr.MOMTEAM  " +
                " WHERE 1=1  " +
                "  AND o.HASDELETED = 0  " +
                "  AND b.HASDELETED = 0  " +
                "  AND c.HASDELETED = 0  " +
                "  AND s.HASDELETED = 0 " +
                "  AND m.MOMDATASTATE = 0 " +
                "  AND NVL(m.MOMTASKSTATUS,'0') = 0 " +
                "  AND o.PROCESSNO NOT IN ('J511990701','9.5.010.01','J821050801','5.1.010.01','7.2.010.01','5.1.010','7.2.010','9.5.010','J661990901','J852990901') " +
                "  AND m.MOMCODENUMBER IS NOT NULL " +
                "  AND pr.MOMAFFILIATEDFACTORY = '27c506db-db09-4e6d-a44e-02eaa9eb41e6'");
        if (queryEntity.getJobNumber() != null && !"".equals(queryEntity.getJobNumber())) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + queryEntity.getJobNumber() + "%' ");
        }
        if (queryEntity.getPartNumber() != null && !"".equals(queryEntity.getPartNumber())) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + queryEntity.getPartNumber() + "%' ");
        }
        if (queryEntity.getProcessNumber() != null && !"".equals(queryEntity.getProcessNumber())) {
            sb.append(" AND m.MOMCODENUMBER LIKE '%" + queryEntity.getProcessNumber() + "%' ");
        }
        if (queryEntity.getComponentNumber() != null && !"".equals(queryEntity.getComponentNumber())) {
            sb.append(" AND o.COMPONENTDRAWINGNUMBER LIKE '%" + queryEntity.getComponentNumber() + "%'  ");
        }
        if (queryEntity.getMajorProcessName() != null && !queryEntity.getMajorProcessName().equals("")) {
            if (queryEntity.getMajorProcessName().equals("未分组工序")) {
                sb.append(" AND gx.MOMPROCESSNAME IS NULL");
            } else {
                sb.append(" AND gx.MOMPROCESSNAME IN (" + queryEntity.getMajorProcessName() + ")");
            }
        }
        sb.append("  ) res " +
                " WHERE RN = 1" +
                " ) a  ORDER BY TO_NUMBER(SUBSTR(a.MOMCODENUMBER, 1, INSTR(a.MOMCODENUMBER, '#') - 1)) ASC,a.MOMPROCESSCODE ASC,TO_NUMBER(a.PROCESSSERIALNUMBER) ASC ");
        return sb.toString();
    }

    //获取大工序对应的班组
    private String getTeamIdSql(String processNo, String processName) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " p.MOMTEAM ID " +
                " FROM DGMOMPTDGYJYSTANDARDPROCESS p " +
                " WHERE p.MOMDATASTATE = 0 AND p.MOMPROCESSCODE = '" + processNo + "' AND p.MOMPROCESSNAME = '" + processName + "'");
        return sb.toString();
    }

    // 通用SQL主体（不含SELECT和分页）
    private String buildReportWorkListBaseSql(QueryEntity queryEntity, List<String> teamList) {
        StringJoiner teamConditions = new StringJoiner(" OR ");
        for (String team : teamList) {
            teamConditions.add("TO_CHAR(gx.MOMTEAM) LIKE '%" + team + "%'");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT d.ID                                          AS DISPATCHERDETAILID,\n" +
                "                d.REPORTSTATUS                                AS STARTSTATUS,\n" +
                "                d.DISPATCHNUMBER                              AS QTY,\n" +
                "                d.DISPATCHWORKERID                            AS USERNAME,\n" +
                "                o.ID                                          AS DISPATCHERORDERID,\n" +
                "                o.PROCESSCONTENT,\n" +
                "                o.JOBNUMBER,\n" +
                "                o.PARTSDRAWINGNUMBER,\n" +
                "                o.COMPONENTDRAWINGNUMBER,\n" +
                "                o.PROCESSNAME,\n" +
                "                o.PROCESSNO,\n" +
                "                o.PROCESSSERIALNUMBER,\n" +
                "                o.SINGLEMANHOUR,\n" +
                "                o.QUASIMANHOUR,\n" +
                "                o.BASETOTALMANHOUR,\n" +
                "                o.MOMBY11,\n" +
                "                o.MOMBY13,\n" +
                "                o.MOMBY14,\n" +
                "                o.PRODUCTIONSTATUS," +
                "                o.SDDJHOUR,\n" +
                "                o.SDHJHOUR,\n" +
                "                o.SDZJHOUR,\n" +
                "                s.SETTLEMENTTYPE jsType,\n" +
                "                TO_CHAR(o.BEGINDATE, 'YYYY-MM-DD HH24:MI:SS') AS BEGINDATE,\n" +
                "                TO_CHAR(o.ENDDATE, 'YYYY-MM-DD HH24:MI:SS')   AS ENDDATE,\n" +
                "                TO_CHAR(b.BEGINDATE)                          AS BEGINTIME,\n" +
                "                TO_CHAR(b.ENDDATE)                            AS ENDTIME,\n" +
                "                m.MOMCODENUMBER,\n" +
                "                b.ID                                          AS BATCHODERID,\n" +
                "                gx.MOMPROCESSNAME,\n" +
                "                gx.MOMTEAM                                    AS TEAM,\n" +
                "                m.MOMMATERIAL,\n" +
                "                m.MOMSPECIFICATIONS,\n" +
                "                d.reportQty," +
                "                s.SSBJID," +
                "                pr.MOMPROCESSWEIGHT\n" +
                "         FROM DGMOMPTDISPATCHORDERDETAIL d\n" +
                "                  JOIN DGMOMPTDISPATCHORDER o ON d.DISPATCHORDERID = o.ID\n" +
                "                  JOIN DGMOMPTCOMPONENTBATCHORDER b ON o.BATCHCOMPONENTORDERID = b.ID\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = o.PARTORDERPLANID\n" +
                "                  JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX m ON m.MOMCOMPONENTBATCHID = o.BATCHCOMPONENTORDERID\n" +
                "                  JOIN DGMOMPTDGYJYSTANDARDPROCESS pr ON pr.MOMAFFILIATEDFACTORY = o.MOMWORKSHOPLD\n" +
                "             AND pr.MOMPROCESSCODE = o.PROCESSNO\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXMX gm ON gm.MOMPROCESSID = pr.ID\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCSJGXGL gx ON gm.PARENTID = gx.ID\n" +
                "         WHERE d.HASDELETED = 0\n" +
                "           AND o.HASDELETED = 0\n" +
                "           AND b.HASDELETED = 0\n" +
                "           AND m.MOMDATASTATE = 0\n" +
                "           AND NVL(m.MOMTASKSTATUS,'0') = 0 " +
                "           AND pr.MOMDATASTATE = 0\n" +
                "           AND m.MOMCODENUMBER IS NOT NULL\n" +
                "           AND pr.MOMAFFILIATEDFACTORY = '" + EntityIdEnum.WORK_SHOP_ID_101.getMetaId() + "'\n").append("   AND (").append(teamConditions).append(")\n");
        // 通用过滤条件
        if (queryEntity.getProcessNumber() != null && !queryEntity.getProcessNumber().isEmpty()) {
            sb.append("   AND m.MOMCODENUMBER LIKE '%").append(queryEntity.getProcessNumber()).append("%'\n");
        }
        if (queryEntity.getProcessName() != null && !queryEntity.getProcessName().isEmpty()) {
            sb.append("   AND o.PROCESSNAME LIKE '%").append(queryEntity.getProcessName()).append("%'\n");
        }
        if (queryEntity.getPartNumber() != null && !queryEntity.getPartNumber().isEmpty()) {
            sb.append("   AND o.PARTSDRAWINGNUMBER LIKE '%").append(queryEntity.getPartNumber()).append("%'\n");
        }
        if (queryEntity.getComponentNumber() != null && !queryEntity.getComponentNumber().isEmpty()) {
            sb.append("   AND o.COMPONENTDRAWINGNUMBER LIKE '%").append(queryEntity.getComponentNumber()).append("%'\n");
        }
        if (queryEntity.getComponentName() != null && !queryEntity.getComponentName().isEmpty()) {
            sb.append("   AND o.COMPONENTDRAWINGNAME LIKE '%").append(queryEntity.getComponentName()).append("%'\n");
        }
        if (queryEntity.getJobNumber() != null && !queryEntity.getJobNumber().isEmpty()) {
            sb.append("   AND o.JOBNUMBER LIKE '%").append(queryEntity.getJobNumber()).append("%'\n");
        }
        if (queryEntity.getPlanState() != null && !queryEntity.getPlanState().isEmpty()) {
            if ("3".equals(queryEntity.getPlanState())) {
                sb.append("   AND d.REPORTSTATUS != '2'\n");
            } else {
                sb.append("   AND d.REPORTSTATUS = '").append(queryEntity.getPlanState()).append("'\n");
            }
        }
        if (queryEntity.getWorkCenter() != null && !queryEntity.getWorkCenter().isEmpty()) {
            sb.append("   AND g.ID = '").append(queryEntity.getWorkCenter()).append("'\n");
        }
        if (queryEntity.getMajorProcessName() != null && !queryEntity.getMajorProcessName().isEmpty()) {
            if (queryEntity.getMajorProcessName().contains("未") || queryEntity.getMajorProcessName().contains("分组")) {
                sb.append("   AND gx.MOMPROCESSNAME IS NULL\n");
            } else {
                sb.append("   AND gx.MOMPROCESSNAME LIKE '%").append(queryEntity.getMajorProcessName()).append("%'\n");
            }
        }
        return sb.toString();
    }


    //获取列表数据sql
    private String getReportWorkListSql(QueryEntity queryEntity, List<String> list) {
        String baseSql = buildReportWorkListBaseSql(queryEntity, list);
        return "SELECT res.DISPATCHERDETAILID,\n" +
                "       res.STARTSTATUS,\n" +
                "       res.QTY,\n" +
                "       res.USERNAME,\n" +
                "       res.SDDJHOUR,\n" +
                "       res.SDHJHOUR,\n" +
                "       res.SDZJHOUR," +
                "       res.JSTYPE," +
                "       res.DISPATCHERORDERID,\n" +
                "       res.PROCESSCONTENT,\n" +
                "       res.JOBNUMBER,\n" +
                "       res.PARTSDRAWINGNUMBER,\n" +
                "       res.COMPONENTDRAWINGNUMBER,\n" +
                "       res.PROCESSNAME,\n" +
                "       res.PROCESSNO,\n" +
                "       res.PROCESSSERIALNUMBER,\n" +
                "       res.SINGLEMANHOUR,\n" +
                "       res.QUASIMANHOUR,\n" +
                "       res.BASETOTALMANHOUR,\n" +
                "       res.BEGINDATE,\n" +
                "       res.ENDDATE,\n" +
                "       res.PRODUCTIONSTATUS,\n" +
                "       res.BEGINTIME,\n" +
                "       res.ENDTIME,\n" +
                "       res.MOMCODENUMBER,\n" +
                "       res.BATCHODERID,\n" +
                "       res.MOMPROCESSNAME,\n" +
                "       res.TEAM,\n" +
                "       res.MOMPROCESSWEIGHT,\n" +
                "       res.REPORTQTY,\n" +
                "       res.MOMMATERIAL AS MATERIAL,\n" +
                "       res.SSBJID,\n" +
                "       res.MOMBY11 completionConfirmationTime,\n" +
                "       res.MOMBY13 completionConfirmationUser,\n" +
                "       res.MOMBY14 completionConfirmationNotes,\n" +
                "       res.MOMSPECIFICATIONS AS SPECIFICATION  " +
                "  FROM (" +
                baseSql +
                "  ORDER BY TO_NUMBER(REGEXP_SUBSTR(m.MOMCODENUMBER, '^\\d+')) ASC,\n" +
                "                gx.MOMPROCESSCODE ASC,\n" +
                "                TO_NUMBER(REGEXP_SUBSTR(o.PROCESSSERIALNUMBER, '^\\d+')) ASC\n" +
                "         OFFSET (" + queryEntity.getCurrentPage() + " - 1) * " + queryEntity.getPageSize() + " ROWS FETCH NEXT " + queryEntity.getPageSize() + " ROWS ONLY ) " +
                " res ";
    }

    //获取列表数据总条数sql
    private String getReportWorkListCountSql(QueryEntity queryEntity, List<String> list) {
        String baseSql = buildReportWorkListBaseSql(queryEntity, list);
        return "SELECT COUNT(1) COUNT FROM ( " + baseSql + ")";
    }

    private String getDispatcherDetailIdsString(List<String> dispatcherOrderDetailIds) {
        StringBuilder str = new StringBuilder();
        for (String id : dispatcherOrderDetailIds) {
            str.append("'" + id + "',");
        }
        return str.substring(0, str.length() - 1);
    }

    //获取所有人员
    private String getAllPeopleBql() {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " DISTINCT a.MOMEMPLOYEEID EMPLOYEEID, " +
                " g.NAME EMPLOYEENAME  " +
                "FROM " +
                " DGMOMGLHQYBZGL.AboutUsers a " +
                " LEFT JOIN GSPUSER.GSPUSER g ON a.MOMEMPLOYEEID = g.ID  " +
                "WHERE " +
                " a.MOMDATASTATE = 0 ");
        return sb.toString();
    }

    //协作人员
    private String getCollaboratingPersonnelBql(TeamInfoVo teamInfoVo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                "  a.PARENTID TEANID,  " +
                "  b.MOMTEAMNAME MOMDISPATCHINGGROUP,  " +
                "  g.ID EMPLOYEEID,  " +
                "  g.NAME_CHS EMPLOYEENAME   " +
                "FROM  " +
                "  DGMOMPTABOUTUSERS a  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON a.PARENTID = b.ID  " +
                "  LEFT JOIN GSPUSER g ON a.MOMEMPLOYEEID = g.ID   " +
                "WHERE  " +
                "  a.MOMDATASTATE = 0   " +
                "  AND b.MOMDATASTATE = 0  " +
                "  AND b.MOMASSOCIATEDFACTORY = '27c506db-db09-4e6d-a44e-02eaa9eb41e6'");
        if (teamInfoVo.getID() != null && !"".equals(teamInfoVo.getID())) {
            sb.append(" AND a.PARENTID != '" + teamInfoVo.getID() + "' ");
        }
        if (teamInfoVo.getFlag() != null && !"".equals(teamInfoVo.getFlag())) {
            sb.append(" AND a.PARENTID NOT IN (" + teamInfoVo.getFlag().substring(0, teamInfoVo.getFlag().length() - 1) + ")");
        }
        return sb.toString();
    }

    //获取报工撤回sql
    private String getWithdrawReportWork(String flag, String dispatcherOrderDetailId) {
        StringBuilder sb = new StringBuilder();
        if (flag.equals("0")) {
            sb.append(" SELECT " +
                    "   REPORTQTY MOMCOMPLETEDQUANTNO " +
                    " FROM DGMOMPTDISPATCHORDERDETAIL " +
                    " WHERE HASDELETED = 0 " +
                    " AND ID = '" + dispatcherOrderDetailId + "' ");
        }
        if (flag.equals("1")) {
            sb.append(" SELECT DISTINCT MOMDISPATCHORDERDETAIL,  " +
                    " MOMDISPATCHORDER,  " +
                    " MOMPARTORDER,  " +
                    " MOMCOMPONENTORDERID  " +
                    " FROM DGMOMPTDGMOMGLSCZXBZBG WHERE MOMDISPATCHORDERDETAIL = '" + dispatcherOrderDetailId + "' AND MOMDATASTATE = 0 ");
        }
        if (flag.equals("2")) {
            sb.append("SELECT " +
                    "    FINISHEDNUM MOMCOMPLETEDQUANTNO " +
                    " FROM DGMOMPTDISPATCHORDER " +
                    " WHERE ID = '" + dispatcherOrderDetailId + "'");
        }
        if (flag.equals("3")) {
            sb.append(" (SELECT " +
                    "    COUNT(1) COUNTONE " +
                    "FROM DGMOMPTDISPATCHORDER " +
                    "WHERE HASDELETED = 0 AND PRODUCTIONSTATUS = 0 " +
                    "  AND BATCHCOMPONENTORDERID = '" + dispatcherOrderDetailId + "') " +
                    "UNION ALL( " +
                    "SELECT " +
                    "    COUNT(1) COUNTTWO " +
                    "FROM DGMOMPTDISPATCHORDER " +
                    "WHERE HASDELETED = 0 " +
                    "AND BATCHCOMPONENTORDERID = '" + dispatcherOrderDetailId + "') ");
        }
        if (flag.equals("4")) {
            sb.append(" UPDATE DGMOMPTCOMPONENTBATCHORDER SET ORDERSTATUS = '0',FINISHQTY = 0 WHERE ID = '" + dispatcherOrderDetailId + "'");
        }
        if (flag.equals("5")) {
            sb.append(" (SELECT " +
                    "    COUNT(1) COUNTONE " +
                    " FROM DGMOMPTCOMPONENTBATCHORDER " +
                    " WHERE HASDELETED = 0 AND ORDERSTATUS = 0 " +
                    " AND COMPONENTORDERID = '" + dispatcherOrderDetailId + "') " +
                    " UNION ALL( " +
                    " SELECT " +
                    "    COUNT(1) COUNTTWO " +
                    " FROM DGMOMPTCOMPONENTBATCHORDER " +
                    " WHERE HASDELETED = 0 " +
                    "  AND COMPONENTORDERID = '" + dispatcherOrderDetailId + "' " +
                    " ) ");
        }
        if (flag.equals("6")) {
            sb.append(" UPDATE DGMOMPTCOMPONENTORDER SET ORDERSTATUS = '0',FINISHQTY = 0 WHERE ID = '" + dispatcherOrderDetailId + "'");
        }
        return sb.toString();
    }

    //获取报工记录
    private String reportingWorkRecords(String dispatcherDetailId) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT " +
                " u.ID, " +
                " m.MOMCOMPLETEDQUANTNO JOBPROPORTION, " +
                " TO_CHAR(m.REPORTEDWORKHOURS) WORKHOUR, " +
                " u.NAME_CHS REPORTWORKER, " +
                " g.MOMTEAMNAME, " +
                " m.MOMWORKHOURSAMOUNT TOTALHOURS," +
                " TO_CHAR(b.MOMENDTIME,'YYYY-MM-DD HH24:MI:SS') MOMENDTIME " +
                " FROM DGMOMPTDGMOMHQYBZBGDMX m  " +
                " LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG b ON m.PARENTID = b.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL g ON m.MOMTEAMGROUP = g.ID " +
                " LEFT JOIN GSPUSER u on u.ID = m.MOMEMPLOYEEID " +
                " WHERE b.MOMDATASTATE = 0 AND m.MOMDATASTATE = 0 " +
                " AND b.MOMDISPATCHORDERDETAIL = '" + dispatcherDetailId + "' " +
                " ORDER BY b.ID");
        return sb.toString();
    }

    //获取班组统计
    private String getTeamStatistics(TeamStatistics teamStatistics) {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        StringBuilder sb = new StringBuilder();
        if (teamStatistics.getFlag().equals("0")) {
            sb.append(" SELECT  " +
                    " m.MOMEMPLOYEEID EMPLOYEEID, " +
                    " g.NAME_CHS EMPLOYEENAME, " +
                    " NVL(TO_CHAR(m.REPORTEDWORKHOURS),'0') MOMCOMPLETEDQUANTNO, " +
                    " b.ID TEANID, " +
                    " b.MOMTEAMNAME MOMDISPATCHINGGROUP, " +
                    " TO_CHAR(m.MOMCREATEEDIT_CREATEDON,'YYYY-MM-DD') MOMENDTIME " +
                    " FROM DGMOMPTDGMOMHQYBZBGDMX m " +
                    " LEFT JOIN DGMOMPTABOUTUSERS u on u.MOMEMPLOYEEID = m.MOMEMPLOYEEID " +
                    " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON b.ID = u.PARENTID " +
                    " LEFT JOIN GSPUSER g ON g.ID = u.MOMEMPLOYEEID " +
                    " WHERE m.MOMDATASTATE = 0 AND u.MOMDATASTATE = 0 AND b.MOMDATASTATE = 0 " +
                    " AND b.ID in ( " +
                    " SELECT " +
                    " PARENTID " +
                    " FROM DGMOMPTABOUTUSERS WHERE MOMDATASTATE = 0 AND MOMEMPLOYEEID = '" + userId + "' " +
                    " ) ");
            if (teamStatistics.getName() != null && !"".equals(teamStatistics.getName())) {
                sb.append(" AND g.NAME_CHS like '%" + teamStatistics.getName() + "%' ");
            }
            if (teamStatistics.getStartTime() != null && !"".equals(teamStatistics.getStartTime())) {
                sb.append(" AND m.MOMCREATEEDIT_CREATEDON >= to_date('" + teamStatistics.getStartTime() + "','YYYY-MM-DD') ");
            }
            if (teamStatistics.getEndTime() != null && !"".equals(teamStatistics.getEndTime())) {
                sb.append(" AND m.MOMCREATEEDIT_CREATEDON <= to_date('" + teamStatistics.getEndTime() + "','YYYY-MM-DD') ");
            }
        }
        if (teamStatistics.getFlag().equals("1")) {
            sb.append(" select m.EMPLOYEENAME,\n" +
                    "       TO_CHAR(m.MOMCOMPLETEDQUANTNO) MOMCOMPLETEDQUANTNO,\n" +
                    "       m.PROCESSNAME,\n" +
                    "       m.MOMCODENUMBER,\n" +
                    "       m.JOBNUMBER,\n" +
                    "       m.PARTSDRAWINGNUMBER,\n" +
                    "       m.MOMENDTIME\n" +
                    " from GS_INFO_VIEW m where  m.EMPLOYEENAME = '" + userName + "' ");
            if (teamStatistics.getStartTime() != null && !"".equals(teamStatistics.getStartTime())) {
                sb.append(" AND TO_DATE(m.MOMENDTIME, 'YYYY-MM-DD HH24:MI:SS') >= to_date('" + teamStatistics.getStartTime() + "','YYYY-MM-DD HH24:MI:SS') ");
            }
            if (teamStatistics.getEndTime() != null && !"".equals(teamStatistics.getEndTime())) {
                sb.append(" AND TO_DATE(m.MOMENDTIME, 'YYYY-MM-DD HH24:MI:SS') <= to_date('" + teamStatistics.getEndTime() + "','YYYY-MM-DD HH24:MI:SS') ");
            }
           /* sb.append(" SELECT g.NAME_CHS    EMPLOYEENAME, " +
                    "       NVL(TO_CHAR(m.REPORTEDWORKHOURS), '0')  MOMCOMPLETEDQUANTNO, " +
                    "       o.PROCESSNAME, " +
                    "       bzmx.MOMCODENUMBER, " +
                    "       o.JOBNUMBER, " +
                    "       o.PARTSDRAWINGNUMBER, " +
                    "       TO_CHAR(m.MOMCREATEEDIT_CREATEDON,'yyyy-MM-dd HH24:MI:SS') MOMENDTIME, " +
                    "       ROW_NUMBER() OVER (PARTITION BY o.JOBNUMBER,bzmx.MOMCODENUMBER ORDER BY o.PROCESSSERIALNUMBER ASC ) RN " +
                    " FROM DGMOMPTDGMOMHQYBZBGDMX m " +
                    "         LEFT JOIN DGMOMPTDGMOMGLSCZXBZBG bg ON bg.ID = m.PARENTID " +
                    "         LEFT JOIN DGMOMPTDISPATCHORDER o ON o.ID = bg.MOMDISPATCHORDER " +
                    "         LEFT JOIN DGMOMPTDGMOMGLHQYSCZXBHBZMX bzmx ON bzmx.MOMCOMPONENTBATCHID = o.BATCHCOMPONENTORDERID " +
                    "         LEFT JOIN GSPUSER g ON g.ID = m.MOMEMPLOYEEID " +
                    " WHERE m.MOMDATASTATE = 0 " +
                    "  AND bzmx.MOMDATASTATE = 0 " +
                    "  AND bzmx.MOMCODENUMBER IS NOT NULL " +
                    "  AND bg.MOMDATASTATE = 0 " +
                    "  AND m.MOMEMPLOYEEID = '" + userId + "' ");
            if (teamStatistics.getStartTime() != null && !"".equals(teamStatistics.getStartTime())) {
                sb.append(" AND m.MOMCREATEEDIT_CREATEDON >= to_date('" + teamStatistics.getStartTime() + "','YYYY-MM-DD HH24:MI:SS') ");
            }
            if (teamStatistics.getEndTime() != null && !"".equals(teamStatistics.getEndTime())) {
                sb.append(" AND m.MOMCREATEEDIT_CREATEDON <= to_date('" + teamStatistics.getEndTime() + "','YYYY-MM-DD HH24:MI:SS') ");
            }*/
        }
        return sb.toString();
    }
}
