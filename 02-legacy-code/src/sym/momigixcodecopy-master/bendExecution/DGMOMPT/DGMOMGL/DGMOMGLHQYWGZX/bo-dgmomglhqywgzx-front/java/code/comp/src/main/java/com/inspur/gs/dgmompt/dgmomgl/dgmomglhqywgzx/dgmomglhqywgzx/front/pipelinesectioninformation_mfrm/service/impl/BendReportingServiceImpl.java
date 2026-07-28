package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.BendReportingService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.BendReportingDataVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.DiagramVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.ReportUsers;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * @Author sym
 * @Date 2023:09:23 10:17:24
 **/
@Service
public class BendReportingServiceImpl extends BaseService implements BendReportingService {

    /**
     * 获取弯管报工列表数据
     *
     * @return
     */
    @Override
    public JSONObject getBendReportingData(BendReportingDataVo bendReportingDataVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<String> refIds = Arrays.asList(EntityIdEnum.WGJHMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.LLDMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getBendReportingDataSql(bendReportingDataVo);
            List<BendReportingDataVo> result = getBqlExecuter().executeSelectStatement(mainSql, refIds,
                    new BaseConvertToList<BendReportingDataVo>() {
                    });
            if (CollectionUtil.isEmpty(result)) {
                JS.put("data", null);
                return JS;
            }
            if (bendReportingDataVo.getFlag().equals("0")) {
                result = result.stream().filter(e -> e.getMOMDEMANDQTY().compareTo(e.getMOMCOMPLETEQTY()) > 0).collect(Collectors.toList());
            }
            if (bendReportingDataVo.getFlag().equals("1")) {
                result = result.stream().filter(e -> e.getMOMCOMPLETEQTY().compareTo(BigDecimal.ZERO) > 0).collect(Collectors.toList());
            }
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
     * @param teamInfoVo
     * @return
     */
    @Override
    public JSONObject getBendReportingChildList(TeamInfoVo teamInfoVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        JS.put("data", "");
        List<String> refIds = Arrays.asList(EntityIdEnum.WGJHMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.LLDMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getBendReportingDetailDataSql(teamInfoVo);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<BendReportingDataVo> result = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<BendReportingDataVo>() {
            });
            if (!CollectionUtil.isEmpty(result)) {
                Map<String, List<BendReportingDataVo>> collect = result.stream()
                        .collect(Collectors.groupingBy(e -> e.getJOBNUMBER() + e.getPARTSDRAWINGNUMBER() + e.getMOMMATERIAL() + e.getMOMSPECIFICATION()));
                Set<String> strings = collect.keySet();
                for (String key : strings) {
                    if (key.equals(teamInfoVo.getMOMTEAMNAME())) {
                        List<BendReportingDataVo> bendReportingDataVos = collect.get(key);
                        if (teamInfoVo.getFlag().equals("0")) {
                            bendReportingDataVos = bendReportingDataVos.stream()
                                    .filter(e -> e.getMOMDEMANDQTY().compareTo(e.getMOMCOMPLETEQTY()) > 0).collect(Collectors.toList());
                        }
                        if (teamInfoVo.getFlag().equals("1")) {
                            bendReportingDataVos = bendReportingDataVos.stream()
                                    .filter(e -> e.getMOMDEMANDQTY().compareTo(e.getMOMCOMPLETEQTY()) <= 0).collect(Collectors.toList());
                        }
                        bendReportingDataVos = bendReportingDataVos.stream()
                                .filter(o -> o != null && o.getMOMCOMPONENTORDERID() != null).filter(distinctPredicate(BendReportingDataVo::getMOMCOMPONENTORDERID)).collect(Collectors.toList());
                        JS.put("data", bendReportingDataVos);
                        break;
                    }

                }
            }
        } catch (Exception e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    private String getBendReportingDetailDataSql(TeamInfoVo teamInfoVo) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT  " +
                " w.ID, " +
                " w.MOMDISPATCHINGDETAILORDERID, " +
                " w.MOMDEMANDQTY, " +
                " w.MOMCOMPLETEQTY, " +
                " w.MOMCOMPONENTORDERID, " +
                " w.MOMDISTRIBUTIONQTY, " +
                " o.JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER, " +
                " g.MOMBENDDRAWINGNO, " +
                " g.MOMCOMPONENTDRAWINGNO, " +
                " g.MOMBENDINGRADIUS, " +
                " g.MOMBLANKINGLENGTH, " +
                " g.MOMELBOWHEADNUMBER, " +
                " g.MOMREQUIREDNUMBER, " +
                " g.MOMELBOWHEADNUMBER / g.MOMREQUIREDNUMBER SINGLEELBOWNUMBER, " +
                " g.MOMELBOWHEADNUMBER / g.MOMREQUIREDNUMBER * w.MOMDISTRIBUTIONQTY TOTALBENDSNUMBER, " +
                " g.MOMMERGELENGTH MOMREQUIREDLENGTH, " +
//                " nvl( g.MOMMERGELENGTH, g.MOMBLANKINGLENGTH ) MOMREQUIREDLENGTH, " +
                " g.MOMMATERIAL, " +
                " g.MOMSPECIFICATION  " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJJHGLWGJH w  " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON w.MOMCOMPONENTORDERID = o.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLLXLLDWG g ON o.ELBOWID = g.ID " +
                " WHERE " +
                " 1 = 1 AND o.JOBNUMBER IS NOT NULL  " +
                " AND w.MOMDATASTATE = 0  ");
        return sb.toString();
    }

    /**
     * 列表对象去重
     */
    public <K, T> Predicate<K> distinctPredicate(Function<K, T> function) {
        // 因为stream流是多线程操作所以需要使用线程安全的ConcurrentHashMap
        ConcurrentHashMap<T, Boolean> map = new ConcurrentHashMap<>();
        return t -> null == map.putIfAbsent(function.apply(t), true);
    }

    /**
     * 根据派工单id查询派工单明细
     *
     * @param teamInfoVo
     * @return
     */
    @Override
    public JSONObject getDispatcherData(TeamInfoVo teamInfoVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
    /*    Connection conn = null;
        try {
            conn = jdbcutils.getConnection();
            conn.setAutoCommit(false);
            String mainSql = " SELECT  " +
                    "DISTINCT( w.ID), " +
                    " w.MOMDISTRIBUTIONQTY, " +
                    " w.MOMDISPATCHINGDETAILORDERID, " +
                    " w.MOMCOMPLETEQTY, " +
                    " o.COMPONENTDRAWINGNUMBER, " +
                    " o.ELBOWDRAWINGNUMBER, " +
                    " g.MOMMATERIAL, " +
                    " g.MOMSPECIFICATION, " +
                    " g.MOMBENDINGRADIUS, " +
                    " g.MOMBLANKINGLENGTH, " +
                    " g.MOMELBOWHEADNUMBER, " +
                    " g.MOMREQUIREDNUMBER, " +
                    " g.MOMELBOWHEADNUMBER / g.MOMREQUIREDNUMBER SINGLEELBOWNUMBER, " +
                    " g.MOMELBOWHEADNUMBER / g.MOMREQUIREDNUMBER * w.MOMDISTRIBUTIONQTY TOTALBENDSNUMBER " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLJJJHGLWGJH w " +
                    " LEFT JOIN DGMOMPTCOMPONENTORDER o ON w.MOMCOMPONENTORDERID = o.ID " +
                    " LEFT JOIN DGMOMPTDGMOMGLLXLLDWG g ON o.ELBOWID = g.ID " +
                    "WHERE " +
                    " 1 = 1  " +
                    " AND w.MOMDATASTATE = 0  " +
                    " AND g.MOMDATASTATE = 0  " +
                    " AND w.MOMCOMPONENTORDERID = '" + teamInfoVo.getID() + "'";
            List<BendReportingDataVo> result = jdbcutils.getForList(conn, BendReportingDataVo.class, mainSql);
            JS.put("data", result);
            conn.commit();
        } catch (Exception e) {
            //异常时数据回滚
            jdbcutils.dataRollback(conn);
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            jdbcutils.closeResource(conn, null, null);
        }*/
        return JS;
    }

    /**
     * 弯管和划线报工
     *
     * @param bendReportingDtos
     * @return
     */
    @Override
    public JSONObject BendReporting(List<BendReportingDto> bendReportingDtos) {
        JSONObject returnInfo = new JSONObject();
        returnInfo.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        LogUtil.error("===========================弯管报工============================");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报工单表的beId
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        IStandardLcp zzLcp = iLcpFactory.createLcp(EntityIdEnum.ZZMETAID.getMetaId());
        IStandardLcp lldLcp = iLcpFactory.createLcp(EntityIdEnum.LLDMETAID.getMetaId());
        IStandardLcp wgjhLcp = iLcpFactory.createLcp(EntityIdEnum.WGJHMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (bendReportingDtos.isEmpty()) {
                returnInfo.put("info", "报工对象不能为空！");
                returnInfo.put("status", 500);
                return returnInfo;
            }
            for (BendReportingDto bendReportingDto : bendReportingDtos) {
                //报工数量
                BigDecimal benNumber = bendReportingDto.getBenNumber();
                String componentOrderId = bendReportingDto.getId();
                IEntityData componentOrderData = componentOrderLcp.retrieve(componentOrderId).getData();
                String wgId = componentOrderData.getValue("elBowId").toString();
                EntityFilter filter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "componentOrderId", ExpressCompareType.Equal, componentOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(condition);
                List<IEntityData> componentOrderBatchDatas = componentBatchOrderLcp.query(filter);
                if (componentOrderBatchDatas.isEmpty()) {
                    returnInfo.put("info", "不存在零件分批订单数据！");
                    returnInfo.put("status", 500);
                    return returnInfo;
                }
                //零件订单分批id
                String componentOrderBatchId = componentOrderBatchDatas.get(0).getID();
                IEntityData componentBatchData = componentBatchOrderLcp.retrieve(componentOrderBatchId).getData();
                String queryDispatcherDetailIdsSql = getDispatcherDetailId(componentOrderId);
                List<TeamInfoVo> dispatcherDetailIds = getBqlExecuter().executeSelectStatement(queryDispatcherDetailIdsSql, new BaseConvertToList<TeamInfoVo>() {
                });
                //有派工单明细就报工
                if (!dispatcherDetailIds.isEmpty()) {
                    //===========================================================查询是否库存足够===================================================
                    EntityFilter entityFilter = new EntityFilter();
                    FilterCondition wgCondition = new FilterCondition(0, "ID", ExpressCompareType.Equal, wgId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                    entityFilter.addFilterCondition(wgCondition);
                    List<IEntityData> dgmomgllxlldwg = lldLcp.query("DGMOMGLLXLLDWG", entityFilter);
                    if (!dgmomgllxlldwg.isEmpty()) {
                        IEntityData wgData = dgmomgllxlldwg.get(0);
                        String momBendingRadius = wgData.getValue("MomBendingRadius") == null ? "" : (String) wgData.getValue("MomBendingRadius");
                        String momJobNumber = wgData.getValue("MomJobNumber") == null ? "" : (String) wgData.getValue("MomJobNumber");
                        String momComponentDrawingNo = wgData.getValue("MomComponentDrawingNo") == null ? "" : (String) wgData.getValue("MomComponentDrawingNo");
                        String momPartDrawingNo = wgData.getValue("MomPartDrawingNo") == null ? "" : (String) wgData.getValue("MomPartDrawingNo");
                        String momMaterial = wgData.getValue("MomMaterial") == null ? "" : (String) wgData.getValue("MomMaterial");
                        String momSpecification = wgData.getValue("MomSpecification") == null ? "" : (String) wgData.getValue("MomSpecification");
                        BigDecimal momRequiredLength = wgData.getValue("MomMergeLength") == null ?
                                (wgData.getValue("MomBlankingLength") == null ? BigDecimal.ZERO : new BigDecimal(wgData.getValue("MomBlankingLength").toString())) : new BigDecimal(wgData.getValue("MomMergeLength").toString());
                        /* BigDecimal momLeftStraightLength = wgData.getValue("MomLeftStraightLength") == null ? BigDecimal.ZERO : (BigDecimal) wgData.getValue("MomLeftStraightLength");
                        BigDecimal momRightStraightLength = wgData.getValue("MomRightStraightLength") == null ? BigDecimal.ZERO : (BigDecimal) wgData.getValue("MomRightStraightLength");
                        BigDecimal momUpperStraightLength = wgData.getValue("MomUpperStraightLength") == null ? BigDecimal.ZERO : (BigDecimal) wgData.getValue("MomUpperStraightLength");
                        BigDecimal momLowerStraightLength = wgData.getValue("MomLowerStraightLength") == null ? BigDecimal.ZERO : (BigDecimal) wgData.getValue("MomLowerStraightLength");
                        //先查拼法表是否有满足条件的接长的管子
                        String pfSql = getPFBDataSql(momJobNumber, momPartDrawingNo, momComponentDrawingNo, momMaterial, momSpecification, momRequiredLength);
                        List<TeamInfoVo> pfResult = getBqlExecuter().executeSelectStatement(pfSql, new BaseConvertToList<TeamInfoVo>() {
                        });
                        String zzSql = getZZDataSql(momJobNumber, momMaterial, momSpecification, momRequiredLength);
                        //有的话就去在制品表找对应属性的接长的数据然后减库存
                        if (pfResult.size() > 0) {
                            zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '%接长%'  ";
                            List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                            });
                            if (zzResult.size() == 0) {
                                throw new Exception("在制表中未找到对应的接长数据！");
                            }
                            int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                            if (sum < benNumber) {
                                throw new Exception("接长库存数不足！");
                            }
                            //依次扣减库存---不考虑库存不够，不够减成负数
                            outer:
                            for (TeamInfoVo teamInfoVo : zzResult) {
                                IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                //在制表数量
                                Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                if (benNumber >= momNumber && benNumber > 0) {
                                    detail.getPropertyChanges().put("MomNumber", 0);
                                    benNumber = benNumber - momNumber;
                                } else if (benNumber < momNumber && benNumber > 0) {
                                    detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                    benNumber = 0;
                                } else {
                                    break outer;
                                }
                                zzLcp.modify(detail);
                            }
                        }
                        //根据左右倒角去匹配数据
                        else {
                            //1.弯管两端有余量 -------根据工号/部件图号/长度材质规格 去找 未倒角 的管段  工序为切管
                            if ((momLeftStraightLength.compareTo(BigDecimal.ZERO) > 0 && momRightStraightLength.compareTo(BigDecimal.ZERO) > 0)
                                    || (momUpperStraightLength.compareTo(BigDecimal.ZERO) > 0 && momLowerStraightLength.compareTo(BigDecimal.ZERO) > 0)) {
                                zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '%切管%' AND MOMLEFTCHAMFER IS NULL AND MOMRIGHTCHAMFER IS NULL ";
                                List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                                });
                                if (zzResult.size() == 0) {
                                    throw new Exception("在制表中未找到对应的切管数据！");
                                }
                                int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                                if (sum < benNumber) {
                                    throw new Exception("切管库存数不足！");
                                }
                                outer:
                                for (TeamInfoVo teamInfoVo : zzResult) {
                                    IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                    //在制表数量
                                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                    ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                    if (benNumber > momNumber) {
                                        detail.getPropertyChanges().put("MomNumber", 0);
                                        benNumber = benNumber - momNumber;
                                    } else if (benNumber <= momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                        benNumber = 0;
                                    } else {
                                        break outer;
                                    }
                                    zzLcp.modify(detail);
                                }
                            }
                            //2.弯管两端无余量 -------根据 工号/部件图号/长度材质规格 去找 两端倒角 的管段 工序为倒角
                            if ((momLeftStraightLength.compareTo(BigDecimal.ZERO) == 0 && momRightStraightLength.compareTo(BigDecimal.ZERO) == 0)
                                    && (momUpperStraightLength.compareTo(BigDecimal.ZERO) == 0 && momLowerStraightLength.compareTo(BigDecimal.ZERO) == 0)) {
                                zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '%倒角%' AND MOMLEFTCHAMFER IS NOT NULL AND MOMRIGHTCHAMFER IS NOT NULL ";
                                List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                                });
                                if (zzResult.size() == 0) {
                                    throw new Exception("在制表中未找到对应的倒角数据！");
                                }
                                int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                                if (sum < benNumber) {
                                    throw new Exception("倒角库存数不足！");
                                }
                                outer:
                                for (TeamInfoVo teamInfoVo : zzResult) {
                                    IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                    //在制表数量
                                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                    ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                    if (benNumber > momNumber) {
                                        detail.getPropertyChanges().put("MomNumber", 0);
                                        benNumber = benNumber - momNumber;
                                    } else if (benNumber <= momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                        benNumber = 0;
                                    } else {
                                        break outer;
                                    }
                                    zzLcp.modify(detail);
                                }
                            }
                            //3.弯管左边（上）有余量 -------根据 工号/部件图号/长度材质规格 去找 右倒角 的管段 工序为倒角
                            if ((momLeftStraightLength.compareTo(BigDecimal.ZERO) > 0 && momUpperStraightLength.compareTo(BigDecimal.ZERO) == 0)
                                    && momRightStraightLength.compareTo(BigDecimal.ZERO) == 0 && momLowerStraightLength.compareTo(BigDecimal.ZERO) == 0) {
                                zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '%倒角%' AND MOMRIGHTCHAMFER IS NOT NULL ";
                                List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                                });
                                if (zzResult.size() == 0) {
                                    throw new Exception("在制表中未找到对应的右倒角数据！");
                                }
                                int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                                if (sum < benNumber) {
                                    throw new Exception("右倒角库存数不足！");
                                }
                                outer:
                                for (TeamInfoVo teamInfoVo : zzResult) {
                                    IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                    //在制表数量
                                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                    ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                    if (benNumber >= momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", 0);
                                        benNumber = benNumber - momNumber;
                                    } else if (benNumber < momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                        benNumber = 0;
                                    } else {
                                        break outer;
                                    }
                                    zzLcp.modify(detail);
                                }
                            }
                            if ((momLeftStraightLength.compareTo(BigDecimal.ZERO) == 0 && momUpperStraightLength.compareTo(BigDecimal.ZERO) > 0)
                                    && momRightStraightLength.compareTo(BigDecimal.ZERO) == 0 && momLowerStraightLength.compareTo(BigDecimal.ZERO) == 0) {
                                zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '倒角' AND MOMRIGHTCHAMFER IS NOT NULL ";
                                List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                                });
                                if (zzResult.size() == 0) {
                                    throw new Exception("在制表中未找到对应的右倒角数据！");
                                }
                                int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                                if (sum < benNumber) {
                                    throw new Exception("右倒角库存数不足！");
                                }
                                outer:
                                for (TeamInfoVo teamInfoVo : zzResult) {
                                    IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                    //在制表数量
                                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                    ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                    if (benNumber >= momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", 0);
                                        benNumber = benNumber - momNumber;
                                    } else if (benNumber < momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                        benNumber = 0;
                                    } else {
                                        break outer;
                                    }
                                    zzLcp.modify(detail);
                                }
                            }
                            //4.弯管右边（下）有余量 -------根据 工号/部件图号/长度材质规格 去找 左倒角 的管段 工序为倒角
                            if ((momLeftStraightLength.compareTo(BigDecimal.ZERO) == 0 && momUpperStraightLength.compareTo(BigDecimal.ZERO) == 0)
                                    && momRightStraightLength.compareTo(BigDecimal.ZERO) > 0 && momLowerStraightLength.compareTo(BigDecimal.ZERO) == 0) {
                                zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '%倒角%' AND MOMLEFTCHAMFER IS NOT NULL ";
                                List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                                });
                                if (zzResult.size() == 0) {
                                    throw new Exception("在制表中未找到对应的左倒角数据！");
                                }
                                int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                                if (sum < benNumber) {
                                    throw new Exception("左倒角库存数不足！");
                                }
                                outer:
                                for (TeamInfoVo teamInfoVo : zzResult) {
                                    IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                    //在制表数量
                                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                    ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                    if (benNumber >= momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", 0);
                                        benNumber = benNumber - momNumber;
                                    } else if (benNumber < momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                        benNumber = 0;
                                    } else {
                                        break outer;
                                    }
                                    zzLcp.modify(detail);
                                }
                            }
                            if ((momLeftStraightLength.compareTo(BigDecimal.ZERO) == 0 && momUpperStraightLength.compareTo(BigDecimal.ZERO) == 0)
                                    && momRightStraightLength.compareTo(BigDecimal.ZERO) == 0 && momLowerStraightLength.compareTo(BigDecimal.ZERO) > 0) {
                                zzSql = zzSql + " AND MOMRELATEDPROCESSES LIKE '倒角' AND MOMLEFTCHAMFER IS NOT NULL ";
                                List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzSql, new BaseConvertToList<TeamInfoVo>() {
                                });
                                if (zzResult.size() == 0) {
                                    throw new Exception("在制表中未找到对应的左倒角数据！");
                                }
                                int sum = zzResult.stream().mapToInt(e -> Integer.valueOf(zzLcp.retrieve(e.getID()).getData().getValue("MomNumber").toString())).sum();
                                if (sum < benNumber) {
                                    throw new Exception("左倒角库存数不足！");
                                }
                                outer:
                                for (TeamInfoVo teamInfoVo : zzResult) {
                                    IEntityData zzData = zzLcp.retrieve(teamInfoVo.getID()).getData();
                                    //在制表数量
                                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber").toString());
                                    ModifyChangeDetail detail = new ModifyChangeDetail(zzData.getID());
                                    if (benNumber >= momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", 0);
                                        benNumber = benNumber - momNumber;
                                    } else if (benNumber < momNumber && benNumber > 0) {
                                        detail.getPropertyChanges().put("MomNumber", momNumber - benNumber);
                                        benNumber = 0;
                                    } else {
                                        break outer;
                                    }
                                    zzLcp.modify(detail);
                                }
                            }
                        }
                        */
                        for (TeamInfoVo teamInfo : dispatcherDetailIds) {
                            IEntityData detailData = dispatcherDetailLcp.retrieve(teamInfo.getID()).getData();
                            //派工单id
                            String momDispatchOrderId = ((AssociationInfo) detailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
                            //拼法id关联字段
                            String pfId = componentOrderData.getValue("pfID") == null ? "" : componentOrderData.getValue("pfID").toString();
                            //弯管报工
                            if (bendReportingDto.getFlag() == 1) {
                                IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                                ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                                AssociationInfo cjAss = new AssociationInfo();
                                cjAss.setValue("MomWorkshopId", EntityIdEnum.WORK_SHOP_ID_103.getMetaId());
                                reportWorkChange.getPropertyChanges().put("MomWorkshopId", cjAss);
                                AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                                DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", teamInfo.getID());
                                reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                                AssociationInfo dispatchOrderAssociationInfo = new AssociationInfo();
                                dispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatchOrderId);
                                reportWorkChange.getPropertyChanges().put("MomDispatchOrder", dispatchOrderAssociationInfo);
                                AssociationInfo componentBatchOrderAssociationInfo = new AssociationInfo();
                                componentBatchOrderAssociationInfo.setValue("MomPartOrder", componentOrderBatchId);
                                reportWorkChange.getPropertyChanges().put("MomPartOrder", componentBatchOrderAssociationInfo);
                                AssociationInfo componentOrderAssociationInfo = new AssociationInfo();
                                componentOrderAssociationInfo.setValue("MomComponentOrderId", componentOrderId);
                                reportWorkChange.getPropertyChanges().put("MomComponentOrderId", componentOrderAssociationInfo);
                                AssociationInfo pfAssociationInfo = new AssociationInfo();
                                pfAssociationInfo.setValue("MomSpellingId", pfId);
                                reportWorkChange.getPropertyChanges().put("MomSpellingId", pfAssociationInfo);
                                AssociationInfo wgAssociationInfo = new AssociationInfo();
                                wgAssociationInfo.setValue("MomBendId", wgId);
                                reportWorkChange.getPropertyChanges().put("MomBendId", wgAssociationInfo);
                                reportWorkChange.getPropertyChanges().put("MomBGType", "0");
                                reportWorkChange.getPropertyChanges().put("MomEndTime", new Timestamp(System.currentTimeMillis()));
                                ArrayList<String> childCode = new ArrayList<>();
                                childCode.add("DGMOMHQYBZBGDMX");
                                ArrayList<String> mainId = new ArrayList<>();
                                mainId.add(reportWorkData.getID());
                                if (!bendReportingDto.getEmployeeDtos().isEmpty()) {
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
                                    }
                                }
/*                                List<Object> list = PublicStatisticsMethods.getInstance().encapsulatingData(momDispatchOrderId, reportWorks);
                                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
                                if (codeNum.equals("5000")) {
                                    returnInfo.put("info", "调用统计报工人员接口失败！");
                                    returnInfo.put("status", 500);
                                    return returnInfo;
                                }*/
                                reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", String.valueOf(bendReportingDto.getBenNumber()));
                                reportWorkLcp.modify(reportWorkChange);
                                //===========================================更新派工单明细=====================================================
                                ModifyChangeDetail detailChange = new ModifyChangeDetail(detailData.getID());
                                BigDecimal reportQty = new BigDecimal((detailData.getValue("reportQty") == null || "".equals(detailData.getValue("reportQty"))) ? "0" : detailData.getValue("reportQty").toString());
                                BigDecimal dispatchNumber = new BigDecimal((detailData.getValue("dispatchNumber") == null || "".equals(detailData.getValue("dispatchNumber"))) ? "0" : detailData.getValue("dispatchNumber").toString());
                                BigDecimal sum = reportQty.add(benNumber);
                                detailChange.getPropertyChanges().put("reportStatus", "1");
                                detailChange.getPropertyChanges().put("reportQty", sum);
                                if (dispatchNumber.compareTo(sum) <= 0) {
                                    detailChange.getPropertyChanges().put("reportStatus", "2");
                                    detailChange.getPropertyChanges().put("reportQty", dispatchNumber);
                                }
                                dispatcherDetailLcp.modify(detailChange);
                                //===========================================更新派工单=====================================================
                                List<String> employeeIds = bendReportingDto.getEmployeeDtos().stream()
                                        .map(EmployeeDto::getEmployeeId)
                                        .filter(id -> id != null && !id.trim().isEmpty()) // 可选：过滤掉空值
                                        .collect(Collectors.toList());
                                String reportingWorkerString = StringConvertUtil.generateReportingWorkerString(employeeIds, date);
                                IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatchOrderId).getData();
                                BigDecimal orderQty = new BigDecimal((dispatcherOrderData.getValue("qty") == null || "".equals(dispatcherOrderData.getValue("qty"))) ? "0" : dispatcherOrderData.getValue("qty").toString());
                                BigDecimal finishedNum = new BigDecimal((dispatcherOrderData.getValue("finishedNum") == null || "".equals(dispatcherOrderData.getValue("finishedNum"))) ? "0" : dispatcherOrderData.getValue("finishedNum").toString());
                                BigDecimal sum1 = finishedNum.add(benNumber);
                                ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatchOrderId);
                                dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorkerString);
                                dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
                                dispatchOrderChange.getPropertyChanges().put("finishedNum", sum1);
                                if (orderQty.compareTo(sum1) <= 0) {
                                    dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                                }
                                dispatcherOrderLcp.modify(dispatchOrderChange);
//                                new GenerateQcTaskServiceImpl().generateQcTask(momDispatchOrderId, benNumber);
                            }
                        }
                        CompletableFuture.runAsync(() -> {
                            Map<String, Object> map = new HashMap<>();
                            map.put("partsPlanOrderId", componentOrderData.getValue("partOrderPlanId"));
                            map.put("bendingRadius", momBendingRadius);
                            map.put("mrl", momMaterial);
                            map.put("spec", momSpecification);
                            map.put("reportingQty", bendReportingDto.getBenNumber());
                            requestBendPipeInspection(map);
                        });
                        //=========================================================更新在制表==============================================================
                        //判断是该新增一条在制表数据还是直接加管子库存
                        String zzbSql = queryZZDataSql(momJobNumber, momMaterial, momSpecification, momRequiredLength, momComponentDrawingNo, momPartDrawingNo, momBendingRadius, bendReportingDto.getScribeNumber());
                        List<TeamInfoVo> zzResult = getBqlExecuter().executeSelectStatement(zzbSql, new BaseConvertToList<TeamInfoVo>() {
                        });
                        //新增一条在制表数据
                        if (CollectionUtil.isEmpty(zzResult)) {
                            IEntityData zzData = zzLcp.retrieveDefault();
                            ModifyChangeDetail zzChange = new ModifyChangeDetail(zzData.getID());
                            //物料类型
                            zzChange.getPropertyChanges().put("MomMaterialType", "1");
                            //关联工序
                            zzChange.getPropertyChanges().put("MomRelatedProcesses", "弯管");
                            if (!CollectionUtil.isEmpty(dgmomgllxlldwg)) {
                                //工号
                                zzChange.getPropertyChanges().put("MomJobNumber", momJobNumber);
                                //零件图号
                                zzChange.getPropertyChanges().put("MomPartDrawingNumber", momComponentDrawingNo);
                                //部件图号
                                zzChange.getPropertyChanges().put("MomComponentDrawingNo", momPartDrawingNo);
                                //材质
                                zzChange.getPropertyChanges().put("MomMaterialQuality", momMaterial);
                                //零件名称
                                zzChange.getPropertyChanges().put("MomPartName", ((AssociationInfo) wgData.getValue("MomComponentId")) != null &&
                                        ((AssociationInfo) wgData.getValue("MomComponentId")).getValue("MomComponentId_CompName") != null ? "" : ((AssociationInfo) wgData.getValue("MomComponentId")).getValue("MomComponentId_CompName").toString());
                                zzChange.getPropertyChanges().put("MomSpecifications", momSpecification);
                                //长度/mm
                                zzChange.getPropertyChanges().put("MomLength", momRequiredLength);
                                //数量
                                zzChange.getPropertyChanges().put("MomNumber", bendReportingDto.getBenNumber().intValue());
                                //关联工序
                                zzChange.getPropertyChanges().put("MomRelatedProcesses", "弯管");
                                //所属仓库
                                zzChange.getPropertyChanges().put("MomWareHouse", "103");
                                //左倒角
                                zzChange.getPropertyChanges().put("MomLeftChamfer", "");
                                //右倒角
                                zzChange.getPropertyChanges().put("MomRightChamfer", "");
                                //接长形式
                                zzChange.getPropertyChanges().put("MomExtensionForm", "");
                                //弯曲半径
                                zzChange.getPropertyChanges().put("MomBendingRadius", wgData.getValue("MomBendingRadius") == null ? "" : momBendingRadius);
                                //弯管头数
                                zzChange.getPropertyChanges().put("MomBendsHeadNumber", wgData.getValue("MomElbowHeadNumber") == null ? 0 : bendReportingDto.getScribeNumber());
                                //跑屏形式
                                zzChange.getPropertyChanges().put("MomRunningScreenfFormat", "");
                                //管子数量
                                zzChange.getPropertyChanges().put("MomPipesNumbers", 0);
                                //拼屏形式
                                zzChange.getPropertyChanges().put("MomScreenSplicingForm", "");
                                //检验编码
                                zzChange.getPropertyChanges().put("MomInspectionCode", "");
                                //数据所属车间
                                zzChange.getPropertyChanges().put("Workshopld", "");
                                AssociationInfo reportPeopleAssociationInfo = new AssociationInfo();
                                reportPeopleAssociationInfo.setValue("MomReportingWorkers", userId);
                                zzChange.getPropertyChanges().put("MomReportingWorkers", reportPeopleAssociationInfo);
                                //落料单弯管id
                                AssociationInfo wgAssociationInfo1 = new AssociationInfo();
                                wgAssociationInfo1.setValue("MomBendId", wgId);
                                zzChange.getPropertyChanges().put("MomBendId", wgAssociationInfo1);
                                zzLcp.modify(zzChange);
                            }
                        }
                        //加库存
                        else {
                            String zzId = zzResult.get(0).getID();
                            ModifyChangeDetail detail = new ModifyChangeDetail(zzId);
                            Integer momNumber = (Integer) zzLcp.retrieve(zzId).getData().getValue("MomNumber");
                            detail.getPropertyChanges().put("MomNumber", bendReportingDto.getBenNumber().add(new BigDecimal(momNumber)).intValue());
                            zzLcp.modify(detail);
                        }
                    }
                    EntityFilter wgjhFilter = new EntityFilter();
                    FilterCondition wgCondition1 = new FilterCondition(0, "MomComponentOrderId", ExpressCompareType.Equal, componentOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                    wgjhFilter.addFilterCondition(wgCondition1);
                    List<IEntityData> wgList = wgjhLcp.query(wgjhFilter);
                    if (wgList == null || wgList.size() == 0) {
                        returnInfo.put("info", "不存在对应的弯管计划数据！");
                        returnInfo.put("status", 500);
                        return returnInfo;
                    }
                    for (IEntityData wg : wgList) {
                        Integer momCompleteQty = 0;
                        if (wg.getValue("MomCompleteQty") != null) {
                            momCompleteQty = Integer.valueOf(wg.getValue("MomCompleteQty").toString());
                        }
                        Integer qty = 0;
                        if (wg.getValue("MomDistributionQty") != null) {
                            qty = Integer.valueOf(wg.getValue("MomDistributionQty").toString());
                        }
                        ModifyChangeDetail wgChange = new ModifyChangeDetail(wg.getID());
                        wgChange.getPropertyChanges().put("MomCompleteQty", momCompleteQty + bendReportingDto.getBenNumber().intValue());
                        wgChange.getPropertyChanges().put("MomPlanStatus", "1");
                        if (qty <= momCompleteQty + bendReportingDto.getBenNumber().intValue()) {
                            wgChange.getPropertyChanges().put("MomCompleteQty", momCompleteQty + bendReportingDto.getBenNumber().intValue());
                            wgChange.getPropertyChanges().put("MomPlanStatus", "2");
                        }
                        wgjhLcp.modify(wgChange);
                    }
                    ModifyChangeDetail componentBatchChange = new ModifyChangeDetail(componentBatchData.getID());
                    //已报工数量
                    Integer finishQty = Integer.valueOf(componentBatchData.getValue("finishQty").toString()) + benNumber.intValue();
                    //计划数量
                    Integer qty = Integer.valueOf(componentBatchData.getValue("qty").toString());
                    componentBatchChange.getPropertyChanges().put("finishQty", finishQty);
                    componentBatchChange.getPropertyChanges().put("orderStatus", "1");
                    if (finishQty >= qty) {
                        componentBatchChange.getPropertyChanges().put("orderStatus", "2");
                    }
                    componentBatchOrderLcp.modify(componentBatchChange);
                    ModifyChangeDetail componentChange = new ModifyChangeDetail(componentOrderData.getID());
                    //已报工数量
                    Integer componentFinishQty = Integer.valueOf(componentOrderData.getValue("finishQty").toString()) + benNumber.intValue();
                    //计划数量
                    Integer componentQty = Integer.valueOf(componentOrderData.getValue("qty").toString());
                    componentChange.getPropertyChanges().put("finishQty", finishQty);
                    componentChange.getPropertyChanges().put("orderStatus", "1");
                    if (componentFinishQty >= componentQty) {
                        componentChange.getPropertyChanges().put("orderStatus", "2");
                        componentChange.getPropertyChanges().put("elbowPlanStatus", "3");
                    }
                    componentOrderLcp.modify(componentChange);
                }
                //没有派工单明细数据就提示没有可报工的数据
                else {
                    returnInfo.put("info", componentOrderId + "零件订单下没有可报工的派工单明细数据!");
                    returnInfo.put("status", 500);
                }
            }
            zzLcp.save();
            wgjhLcp.save();
            reportWorkLcp.save();
            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            componentBatchOrderLcp.save();
            componentOrderLcp.save();
            LogUtil.error("===========================弯管报工结束==================================");
            tran.commit();
            returnInfo.put("info", "报工成功!");
            returnInfo.put("status", 200);
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            returnInfo.put("info", e.getLocalizedMessage());
            returnInfo.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return returnInfo;
    }

    /**
     * 请求弯管检查
     *
     * @param map
     */
    private void requestBendPipeInspection(Map<String, Object> map) {
        String url = "http://localhost:5200/api/dgmompt/dgmomgl/v1.0/elbowSampling/es/create/103";
        HttpRequest
                .post(url)
                .header("content-Type", "application/json")
                .header("Authorization", "Bearer 30a7ba43-2055-66b3-d51b-670fc79b5a78")
                .header("X-ECC-Current-Tenant", "921184")
                .body(JSONObject.toJSONString(map))
                .execute()
                .body();

    }

    private String queryZZDataSql(String momJobNumber, String momMaterial, String momSpecification,
                                  BigDecimal momRequiredLength, String momComponentDrawingNo, String momPartDrawingNo,
                                  String momBendingRadius, Integer scribeNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJEJKGLXBK  " +
                "WHERE " +
                " 1 = 1  " +
                " AND MOMJOBNUMBER = '" + momJobNumber + "'" +
                " AND MOMMATERIALQUALITY = '" + momMaterial + "'" +
                " AND MOMSPECIFICATIONS = '" + momSpecification + "'" +
                " AND MOMLENGTH = '" + momRequiredLength + "'" +
                " AND MOMPARTDRAWINGNUMBER LIKE '%" + momComponentDrawingNo + "%'" +
                " AND MOMCOMPONENTDRAWINGNO LIKE '%" + momPartDrawingNo + "%'" +
                " AND MOMBENDINGRADIUS = '" + momBendingRadius + "'" +
                " AND MOMBENDSHEADNUMBER = '" + scribeNumber + "'" +
                " AND MOMRELATEDPROCESSES LIKE '%弯管%'");
        return sb.toString();
    }

    private String getZZDataSql(String momJobNumber, String momMaterial, String momSpecification, BigDecimal momRequiredLength) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJEJKGLXBK  " +
                "WHERE " +
                " 1 = 1  " +
                " AND MOMJOBNUMBER = '" + momJobNumber + "'" +
                " AND MOMMATERIALQUALITY LIKE '" + momMaterial + "'" +
                " AND MOMSPECIFICATIONS LIKE '" + momSpecification + "'" +
                " AND MOMLENGTH = '" + momRequiredLength + "'");
        return sb.toString();
    }

    private String getPFBDataSql(String momJobNumber, String momPartDrawingNo, String momComponentDrawingNo,
                                 String momMaterial, String momSpecification, BigDecimal momRequiredLength) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID  " +
                "FROM " +
                " DGMOMPTDGMOMGLLXWLGLLJPFB  " +
                "WHERE " +
                " 1 = 1  " +
                " AND MOMJOBNUMBER = '" + momJobNumber + "'  " +
                " AND MOMPARTDRAWINGNO = '" + momPartDrawingNo + "'  " +
                " AND MOMCOMPONENTDRAWINGNO = '" + momComponentDrawingNo + "'  " +
                " AND MOMMATERIAL LIKE '" + momMaterial + "'  " +
                " AND MOMSPECIFICATION = '" + momSpecification + "'  " +
                " AND MOMBLANKINGLENGTH = '" + momRequiredLength + "'");
        return sb.toString();
    }

    /**
     * 查看简图
     *
     * @param bendReportingDto
     * @return
     */
    @Override
    public JSONObject queryDiagram(BendReportingDto bendReportingDto) {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> refIds = Arrays.asList(EntityIdEnum.WGJTWHMETAID.getMetaId(),
                EntityIdEnum.COMPONENTORDERMETAID.getMetaId(), EntityIdEnum.LLDMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String queryDiagramSql = queryDiagramBql(bendReportingDto.getId());
            List<DiagramVo> res = getBqlExecuter().executeSelectStatement(queryDiagramSql, new BaseConvertToList<DiagramVo>() {
            });
            if (CollectionUtil.isEmpty(res)) {
                JS.put("data", null);
                return JS;
            }
            DiagramVo result = res.get(0);
            String momdrawfileup = result.getMOMDRAWFILEUP();
            ObjectMapper objectMapper = new ObjectMapper();
            JsonNode jsonNode = objectMapper.readTree(momdrawfileup);
            String attachmentId = jsonNode.get("attachmentId").asText();
            result.setMOMDRAWFILEUP(attachmentId);
            if (result.getMOMTEMPLATEVALUE() != null && !"".equals(result.getMOMTEMPLATEVALUE())) {
                if (result.getMOMTEMPLATEVALUE().equals("1")) {
                    String lldBql = getLldBql(bendReportingDto.getId());
                    List<DiagramVo> resultList = getBqlExecuter().executeSelectStatement(lldBql, refIds,
                            new BaseConvertToList<DiagramVo>() {
                            });
                    if (!CollectionUtil.isEmpty(resultList)) {
                        result.setMOMSTRAIGHTLENGTH1(resultList.get(0).getMOMSTRAIGHTLENGTH1());
                        result.setMOMSTRAIGHTLENGTH2(resultList.get(0).getMOMSTRAIGHTLENGTH2());
                        result.setMOMSTRAIGHTLENGTH3(resultList.get(0).getMOMSTRAIGHTLENGTH3());
                        result.setMOMSTRAIGHTLENGTH4(resultList.get(0).getMOMSTRAIGHTLENGTH4());
                    }
                }
                JS.put("data", result);
            } else {
                JS.put("data", "");
            }
        } catch (Exception e) {
            JS.put("info", e.getMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取默认登录人和班组
     *
     * @return
     */
    @Override
    public JSONObject getDefaultLoginPersonAndTeam() {
        JSONObject JS = new JSONObject();
        JS.put("info", "查询数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        List<String> refIds = Arrays.asList(EntityIdEnum.BZGLMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String userName = CAFContext.current.getCurrentSession().getUserName();
            String userId = CAFContext.current.getCurrentSession().getUserId();
            ReportUsers user = new ReportUsers();
            user.setID(userId);
            user.setEMPLOYEENAME(userName);
            String mainSql = getDefaultLoginPersonAndTeamSql(userId);
            //班组信息
            List<TeamInfoVo> teamInfoVos = getBqlExecuter().executeSelectStatement(mainSql, refIds,
                    new BaseConvertToList<TeamInfoVo>() {
                    });
            List<Object> res = new ArrayList<>();
            res.add(user);
            if (teamInfoVos.size() > 0) {
                res.add(teamInfoVos);
            }
            JS.put("data", res);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    private String getDefaultLoginPersonAndTeamSql(String userId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " b.ID, " +
                " b.MOMTEAMNAME  " +
                "FROM " +
                " DGMOMPTDGMOMGLHQYBZGL b " +
                " LEFT JOIN DGMOMPTABOUTUSERS u ON b.ID = u.PARENTID  " +
                " WHERE " +
                " b.MOMDATASTATE = 0 AND u.MOMDATASTATE = 0 AND u.MOMEMPLOYEEID = '" + userId + "'");
        return sb.toString();
    }

    private String getDispatcherDetailId(String componentOrderID) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " d.ID  " +
                "FROM " +
                " DGMOMPTDISPATCHORDERDETAIL d  " +
                "WHERE d.HASDELETED = 0 AND " +
                " d.DISPATCHORDERID IN ( SELECT o.ID FROM DGMOMPTDISPATCHORDER o LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON o.BATCHCOMPONENTORDERID = b.ID WHERE o.HASDELETED = 0 AND b.COMPONENTORDERID = '" + componentOrderID + "' )");
        return sb.toString();
    }

    //查看简图
    private String queryDiagramBql(String componentOrderID) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT" +
                " w.ID," +
                " w.MOMBENDCODE," +
                " w.MOMBENDNAME, " +
                " w.MOMTEMPLATEVALUE, " +
                " to_char(w.MOMDRAWFILEUP) MOMDRAWFILEUP " +
                " FROM" +
                " DGMOMPTDGMOMGLHQYWGJTWH w " +
                " WHERE" +
                " w.MOMBENDCODE LIKE ( SELECT d.MOMSCHEMATICNO FROM DGMOMPTDGMOMGLLXLLDWG d " +
                " WHERE d.ID = ( SELECT ELBOWID FROM DGMOMPTCOMPONENTORDER WHERE ID = '" + componentOrderID + "' ) ) " +
                " AND w.MOMDATASTATE = 0");
        return sb.toString();
    }

    //获取落料单直段长度
    private String getLldBql(String componentOrderID) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " d.MOMSTRAIGHTLENGTH1, " +
                " d.MOMSTRAIGHTLENGTH2, " +
                " d.MOMSTRAIGHTLENGTH3, " +
                " d.MOMSTRAIGHTLENGTH4 " +
                "FROM " +
                " DGMOMPTDGMOMGLLXLLDWG d  " +
                "WHERE " +
                " d.ID = ( " +
                "SELECT " +
                " ELBOWID  " +
                "FROM " +
                " DGMOMPTCOMPONENTORDER  " +
                "WHERE " +
                " ID = '" + componentOrderID + "' ) ");
        return sb.toString();
    }

    public String getBendReportingDataSql(BendReportingDataVo bendReportingDataVo) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT " +
                " res.JOBNUMBER, " +
                " res.PARTSDRAWINGNUMBER, " +
                " res.MOMMATERIAL, " +
                " res.MOMSPECIFICATION, " +
                " res.MOMDEMANDQTY, " +
                " res.MOMCOMPLETEQTY " +
                "FROM " +
                " ( " +
                "SELECT " +
                " a.MOMCOMPONENTORDERID, " +
                " a.JOBNUMBER, " +
                " a.PARTSDRAWINGNUMBER, " +
                " a.MOMMATERIAL, " +
                " a.MOMSPECIFICATION, " +
                " sum( nvl ( a.QTY, 0 ) ) over ( PARTITION BY a.JOBNUMBER, a.PARTSDRAWINGNUMBER, a.MOMMATERIAL, a.MOMSPECIFICATION ) MOMDEMANDQTY, " +
                " sum( nvl ( a.MOMCOMPLETEQTY, 0 ) ) over ( PARTITION BY a.JOBNUMBER, a.PARTSDRAWINGNUMBER, a.MOMMATERIAL, a.MOMSPECIFICATION ) MOMCOMPLETEQTY, " +
                " row_number ( ) over ( PARTITION BY a.JOBNUMBER, a.PARTSDRAWINGNUMBER, a.MOMMATERIAL, a.MOMSPECIFICATION ORDER BY a.QTY ) RESN  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " w.MOMCOMPONENTORDERID, " +
                " w.MOMDEMANDQTY QTY, " +
                " w.MOMCOMPLETEQTY, " +
                " o.JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER, " +
                " g.MOMMATERIAL, " +
                " g.MOMSPECIFICATION, " +
                " row_number ( ) over ( PARTITION BY w.MOMCOMPONENTORDERID ORDER BY w.MOMCOMPLETEQTY ) rn  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJJHGLWGJH w " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON w.MOMCOMPONENTORDERID = o.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLXLLDWG g ON o.ELBOWID = g.ID " +
                " left join DGMOMPTDGMOMGLCLFSCGL s on s.ID = w.MOMPARTORDERID " +
                "WHERE " +
                " 1 = 1  " +
                " AND w.MOMDATASTATE = 0  " +
                " AND o.JOBNUMBER IS NOT NULL  ");
        if (bendReportingDataVo.getMOMPLANYEAR() != null && !bendReportingDataVo.getMOMPLANYEAR().equals("")) {
            sb.append(" AND s.MOMPLANYEAR = '" + bendReportingDataVo.getMOMPLANYEAR() + "'");
        }
        if (bendReportingDataVo.getMOMPLANMONTHLY() != null && !bendReportingDataVo.getMOMPLANMONTHLY().equals("")) {
            sb.append(" AND s.MOMPLANMONTHLY = '" + bendReportingDataVo.getMOMPLANMONTHLY() + "'");
        }
        if (bendReportingDataVo.getJOBNUMBER() != null && !bendReportingDataVo.getJOBNUMBER().equals("")) {
            sb.append(" AND o.JOBNUMBER like '%" + bendReportingDataVo.getJOBNUMBER() + "%'");
        }
        if (bendReportingDataVo.getPARTSDRAWINGNUMBER() != null && !bendReportingDataVo.getPARTSDRAWINGNUMBER().equals("")) {
            sb.append(" AND o.PARTSDRAWINGNUMBER like '%" + bendReportingDataVo.getPARTSDRAWINGNUMBER() + "%'");
        }
        sb.append("  ) a  " +
                "WHERE " +
                " a.rn = 1 " +
                " )res " +
                " WHERE res.RESN = 1  ORDER BY res.JOBNUMBER, res.PARTSDRAWINGNUMBER ");
        return sb.toString();
    }
}
