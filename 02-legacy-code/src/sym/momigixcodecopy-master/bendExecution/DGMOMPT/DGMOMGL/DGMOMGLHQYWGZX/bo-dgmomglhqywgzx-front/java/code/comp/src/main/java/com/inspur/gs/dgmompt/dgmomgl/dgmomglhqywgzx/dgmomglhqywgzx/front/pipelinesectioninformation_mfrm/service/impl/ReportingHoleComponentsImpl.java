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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.PublicStatisticsMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.EmployeeDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.KZJDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.ReportingHoleComponents;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.ReportingHoleComponentsService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * @author sym
 * @date 2023/9/11$
 * @see
 */
@Service
public class ReportingHoleComponentsImpl extends BaseService implements ReportingHoleComponentsService {


    /**
     * 获取孔组件第一层列表
     *
     * @param holeComponentVo
     * @return
     */
    @Override
    public JSONObject getHoleComponentsDataList(HoleComponentVo holeComponentVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.KZJJHMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getHoleComponentsDataListSql(holeComponentVo);
            List<HoleComponentMainVo> result = getBqlExecuter().executeSelectStatement(mainSql, refIds,
                    new BaseConvertToList<HoleComponentMainVo>() {
                    });
            if (holeComponentVo.getFlag().equals("0")) {
                result = result.stream().filter(n -> n.getTOTALCOUNT().compareTo(n.getCOMPLETENUMBER()) > 0)
                        .collect(Collectors.toList());
            }
            if (holeComponentVo.getFlag().equals("1")) {
                result = result.stream().filter(n -> n.getCOMPLETENUMBER().compareTo(BigDecimal.ZERO) > 0)
                        .collect(Collectors.toList());
            }
            JS.put("data", result);
        } catch (Throwable e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取孔组件第二层列表
     *
     * @param holeComponentVo
     * @return
     */
    @Override
    public JSONObject getHoleComponentsChildDataList(HoleComponentVo holeComponentVo) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询成功!");
        resJson.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.KZJJHMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.LLDMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getHoleComponentsChildDataListSql(holeComponentVo);
            List<HoleComponentVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, refIds,
                    new BaseConvertToList<HoleComponentVo>() {
                    });
            resJson.put("data", mainDataList);
        } catch (Throwable e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 获取孔组件派工单信息
     *
     * @param teamInfoVo
     * @return
     */
    @Override
    public JSONObject getHoleComponentsData(TeamInfoVo teamInfoVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.KZJJHMETAID.getMetaId(), EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId(), EntityIdEnum.DISPATCHERORDERMETAID.getMetaId(), EntityIdEnum.BZGLMETAID.getMetaId(),
                EntityIdEnum.REPORTWORKMETAID.getMetaId(), EntityIdEnum.GSPUSERMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getMainSql(teamInfoVo);
            List<HoleComponentNewVo> holeComponentVo = getBqlExecuter().executeSelectStatement(mainSql, refIds, new BaseConvertToList<HoleComponentNewVo>() {
            });
            String childSql = getChildSql(teamInfoVo);
            List<ReportUsers> reportUsers = getBqlExecuter().executeSelectStatement(childSql, refIds, new BaseConvertToList<ReportUsers>() {
            });
            List<Object> list = new ArrayList<>();
            list.add(holeComponentVo.size() > 0 ? holeComponentVo.get(0) : null);
            list.add(reportUsers);
            JS.put("data", list);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取班组信息
     *
     * @param
     * @return
     */
    @Override
    public JSONObject getTeamNameData() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String Sql = " SELECT ID,MOMTEAMNAME FROM DGMOMPTDGMOMGLHQYBZGL WHERE MOMDATASTATE = 0";
            List<TeamInfoVo> reportUsers = getBqlExecuter().executeSelectStatement(Sql, new BaseConvertToList<TeamInfoVo>() {
            });
            JS.put("data", reportUsers);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取班组下人员信息
     *
     * @param teamInfoVo
     * @return
     */
    @Override
    public JSONObject getEmployeeData(TeamInfoVo teamInfoVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp bzLcp = iLcpFactory.createLcpByBEId("d288c313-04e3-4c14-ad49-13784c1d011e");
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String Sql = " SELECT " +
                "       b.ID TEANID, " +
                "       b.MOMTEAMNAME MOMDISPATCHINGGROUP, " +
                "       u.ID EMPLOYEEID, " +
                "       u.NAME_CHS EMPLOYEENAME " +
                " FROM " +
                "    DGMOMPTABOUTUSERS a " +
                "    LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON b.ID = a.PARENTID " +
                "    LEFT JOIN GSPUSER u ON a.MOMEMPLOYEEID = u.ID " +
                " WHERE b.MOMDATASTATE = 0 ";
        try {
            if (teamInfoVo.getMOMTEAMNAME() != null && !"".equals(teamInfoVo.getMOMTEAMNAME())) {
                Pattern pattern = Pattern.compile("[\u4e00-\u9fff]");
                Matcher matcher = pattern.matcher(teamInfoVo.getMOMTEAMNAME());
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
                    if (mainList.size() > 0) {
                        mainList.stream().forEach(e -> nameId.add(e.getID()));
                    }
                    String res = "";
                    for (String id : nameId) {
                        res = res + "'" + id + "'" + ",";
                    }
                    if (!"".equals(res) && res.length() > 1) {
                        Sql = Sql + " AND b.ID IN (" + res.substring(0, res.length() - 1) + ")";
                    }
                } else {
                    Sql = Sql + " AND b.ID = '" + teamInfoVo.getID() + "' ";
                }
            } else {
                Sql = Sql + " AND b.ID = '" + teamInfoVo.getID() + "' ";
            }
            List<ReportUsers> resList = getBqlExecuter().executeSelectStatement(Sql, new BaseConvertToList<ReportUsers>() {
            });
            JS.put("data", resList);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 查看管段
     *
     * @param holeComponentVo
     * @return
     */
    @Override
    public JSONObject getPipeSegmentsData(HoleComponentVo holeComponentVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String Sql = " SELECT " +
                    " ID, " +
                    " MOMCOMPONENTDRAWINGNO MOMCOMPONENTDRAWINGNO, " +
                    " MOMBENDDRAWINGNO MOMBENDDRAWINGNO, " +
                    " MOMREQUIREDLENGTH MOMREQUIREDLENGTH, " +
                    " MOMREQUIREDNUMBER MOMELBOWHEADNUMBER " +
                    "FROM " +
                    " DGMOMPTDGMOMGLLXLLDKZJ  " +
                    "WHERE " +
                    " MOMHOLEASSEMBLYNO = '" + holeComponentVo.getHOLEASSEMBLY() + "'";
            List<BendReportingDataVo> result = getBqlExecuter().executeSelectStatement(Sql, new BaseConvertToList<BendReportingDataVo>() {
            });
            JS.put("data", result);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 孔组件报工
     *
     * @param reportingHoleComponents
     * @return
     */
    @Override
    public JSONObject dispatchOrderReportForWork(ReportingHoleComponents reportingHoleComponents) {
        LogUtil.error("===========================103空组件报工开始==================================");
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JSONObject returnInfo = new JSONObject();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //零件订单表的beId
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp("92a86773-bfc3-403b-91c3-e15b83cb448f");
        //孔组件计划的beId
        //IStandardLcp kzjjhLcp = iLcpFactory.createLcp("1ca6f985-c4be-43e4-bd50-6f811e0b9071");
        //落料单的beId  孔组件：DGMOMGLLXLLDKZJ  弯管：DGMOMGLLXLLDWG
        //IStandardLcp lldLcp = iLcpFactory.createLcp("797fe1e0-1500-4ae5-8b3e-a1ec70177f52");
        //在制表的beId
        IStandardLcp zzLcp = iLcpFactory.createLcp("10214c5e-f8fe-4985-9057-832d7f13057f");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String mainSql = getDispatcherDetailId;
            if (reportingHoleComponents.getDispatcherDetailId() != null) {
                mainSql = mainSql + " AND b.COMPONENTORDERID = '" + reportingHoleComponents.getDispatcherDetailId() + "'";
            }
            //零件订单下所有的派工单明细
            List<TeamInfoVo> ids = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<TeamInfoVo>() {
            });
            if (ids.size() == 0) {
                throw new Exception("此零件订单下没有派工单明细！");
            }
            //零件订单id
//            String componentOrderId = reportingHoleComponents.getDispatcherDetailId();
            //强制报工
            if (reportingHoleComponents.getFlag().equals("1")) {
                JSONObject jsonObject = reportForWork(reportingHoleComponents, ids);
                if (jsonObject.get("status").toString().equals("500")) {
                    throw new Exception("报工失败！");
                }
            }
            //第一遍先走校验，校验通过直接报工
            /*else {
                //零件订单状态为0时才直接扣库存(第一次报工才扣库存)
                String orderStatus = componentOrderLcp.retrieve(componentOrderId).getData().getValue("orderStatus").toString();
                //第一次报工直接扣库存  状态为未开工
                if (orderStatus.equals("WKG")) {
                    String kzjSql = getKZJSql(reportingHoleComponents);
                    List<KZJDto> kzjList = getBqlExecuter().executeSelectStatement(kzjSql, new BaseConvertToList<KZJDto>() {
                    });
                    if (kzjList.size() == 0) {
                        throw new Exception("孔组件表暂无对应的数据！");
                    }
                    Boolean res = VerifyInventory(reportingHoleComponents, kzjList);
                    //校验不通过返给前端
                    if (res == false) {
                        throw new Exception("在制品不足，是否继续报工");
                    } else {
                        //直接依次扣减库存，再报工
                        Map<BigDecimal, List<KZJDto>> collect = kzjList.stream().collect(Collectors.groupingBy(e -> e.getLENGHT()));
                        Set<BigDecimal> bigDecimals = collect.keySet();
                        for (BigDecimal len : bigDecimals) {
                            List<KZJDto> bigDecimals1 = collect.get(len);
                            //需求数量
                            BigDecimal requirednumber = bigDecimals1.stream().map(KZJDto::getMOMREQUIREDNUMBER).reduce(BigDecimal.ZERO, BigDecimal::add);
                            String zzpSql = getZZPSql(reportingHoleComponents, len, kzjList.get(0).getMOMCOMPONENTDRAWINGNO());
                            List<KZJDto> zzpList = getBqlExecuter().executeSelectStatement(zzpSql, new BaseConvertToList<KZJDto>() {
                            });
                            outer:
                            for (KZJDto zzDto : zzpList) {
                                //在制表数量
                                BigDecimal number = zzDto.getMOMREQUIREDNUMBER();
                                //需求量大于库存
                                ModifyChangeDetail zzChange = new ModifyChangeDetail(zzDto.getID());
                                if (requirednumber.compareTo(number) >= 0 && requirednumber.compareTo(BigDecimal.ZERO) >= 0) {
                                    zzChange.getPropertyChanges().put("MomNumber", 0);
                                    requirednumber = requirednumber.subtract(number);
                                    zzLcp.modify(zzChange);
                                    //直接扣减库存
                                } else if (requirednumber.compareTo(number) < 0 && requirednumber.compareTo(BigDecimal.ZERO) >= 0) {
                                    zzChange.getPropertyChanges().put("MomNumber", number.subtract(requirednumber).intValue());
                                    zzLcp.modify(zzChange);
                                    break outer;
                                }
                                zzLcp.modify(zzChange);
                            }
                        }
                        zzLcp.save();
                        JSONObject jsonObject = reportForWork(reportingHoleComponents, ids);
                        if (jsonObject.get("status").toString().equals("500")) {
                            throw new Exception("报工失败！");
                        }
                    }
                }
                //后面报工不扣库存
                else {
                    JSONObject jsonObject = reportForWork(reportingHoleComponents, ids);
                    if (jsonObject.get("status").toString().equals("500")) {
                        throw new Exception("报工失败！");
                    }
                }
            }*/
            LogUtil.error("===========================103孔组件报工结束====================================");
            returnInfo.put("info", "报工成功！");
            returnInfo.put("status", 200);
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            returnInfo.put("info", e.getMessage());
            returnInfo.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return returnInfo;
    }

    /**
     * 通过当前登录人获取默认协作人员
     *
     * @return
     */
    @Override
    public JSONObject getDefaultCollaboratingPersonnel() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        try {
            String inSql = "SELECT\n" +
                    "        REGEXP_REPLACE(\n" +
                    "                x.MOMCOLLABORATORID,     \n" +
                    "                '([^,]+)',               \n" +
                    "                '''\\1''',                \n" +
                    "                1,                       \n" +
                    "                0                        \n" +
                    "            ) AS formatted_values\n" +
                    "    FROM DGMOMPTDGMOMGLSYMXZRY x\n" +
                    "    WHERE x.MOMDATASTATE = 0\n" +
                    "      AND x.MOMLOGINPERSONID = '" + userId + "'";
            Object o = getBqlExecuter().executeScalar(inSql);
            String Sql = " SELECT g.ID,\n" +
                    "       g.NAME_CHS    AS USERNAME,\n" +
                    "       b.ID          AS TEAMID,\n" +
                    "       b.MOMTEAMNAME AS MOMTEAMNAME\n" +
                    "FROM GSPUSER g\n" +
                    "         LEFT JOIN DGMOMPTABOUTUSERS u ON u.MOMEMPLOYEEID = g.ID\n" +
                    "         LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON u.PARENTID = b.ID\n" +
                    "WHERE g.ID IN (" + o + ") ";
            List<CollaboratingPersonnelVo> result = getBqlExecuter().executeSelectStatement(Sql, new BaseConvertToList<CollaboratingPersonnelVo>() {
            });
            JS.put("data", result);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 报工
     *
     * @param reportingHoleComponents
     * @param ids
     * @return
     */
    private synchronized JSONObject reportForWork(ReportingHoleComponents reportingHoleComponents, List<TeamInfoVo> ids) throws UnsupportedEncodingException {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        JSONObject returnInfo = new JSONObject();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatchDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp dispatchOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp componentBatchOrderLcp = iLcpFactory.createLcp(EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId());
        IStandardLcp componentOrderLcp = iLcpFactory.createLcp(EntityIdEnum.COMPONENTORDERMETAID.getMetaId());
        IStandardLcp kzjjhLcp = iLcpFactory.createLcp(EntityIdEnum.KZJJHMETAID.getMetaId());
        IStandardLcp zzLcp = iLcpFactory.createLcp(EntityIdEnum.ZZMETAID.getMetaId());
        String componentOrderId = reportingHoleComponents.getDispatcherDetailId();
        IEntityData componentOrderData = componentOrderLcp.retrieve(componentOrderId).getData();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            EntityFilter filter = new EntityFilter();
            FilterCondition batchCondition = new FilterCondition(0, "componentOrderId", ExpressCompareType.Equal, componentOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(batchCondition);
            List<IEntityData> batchList = componentBatchOrderLcp.query(filter);
            if (batchList.size() == 0) {
                throw new Exception("零件订单分批数据不存在！");
            }
            //零件分批订单id
            String componentBatchOrderId = batchList.get(0).getID();
            //工作占比和
            Integer sum = 0;
            if (reportingHoleComponents.getEmployeeDtos().size() != 0) {
                for (EmployeeDto employeeDto : reportingHoleComponents.getEmployeeDtos()) {
                    sum = sum + Integer.valueOf(employeeDto.getJobProportion());
                }
            }
            //完工进度
            Integer completedQuantNo = Integer.valueOf(sum.toString());
            for (TeamInfoVo dispatcherDetailId : ids) {
                List<String> employeeIds = reportingHoleComponents.getEmployeeDtos().stream()
                        .map(EmployeeDto::getEmployeeId)
                        .filter(id -> id != null && !id.trim().isEmpty()) // 可选：过滤掉空值
                        .collect(Collectors.toList());
                String reportingWorkerString = StringConvertUtil.generateReportingWorkerString(employeeIds, date);
                //派工单明细id   qty:Integer 计划数量    finishedNum：decimal  已报数量
                IEntityData dispatcherDetailData = dispatchDetailLcp.retrieve(dispatcherDetailId.getID()).getData();
                //累计完成进度
                Integer reportQty = Integer.valueOf(dispatcherDetailData.getValue("reportQty").toString());
                String momDispatchOrderId = ((AssociationInfo) dispatcherDetailData.getValue("dispatchOrderId")).getValue("dispatchOrderId").toString();
                List<String> reportWorks = new ArrayList<>();
                ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatcherDetailData.getID());
                ModifyChangeDetail dispatcherOrderChange = new ModifyChangeDetail(momDispatchOrderId);
                Integer finishedNum = reportQty + completedQuantNo;
                detailChange.getPropertyChanges().put("reportStatus", "1");
                detailChange.getPropertyChanges().put("reportQty", BigDecimal.valueOf(finishedNum));
                dispatcherOrderChange.getPropertyChanges().put("productionStatus", "1");
                dispatcherOrderChange.getPropertyChanges().put("reportingWorker", reportingWorkerString);
                dispatcherOrderChange.getPropertyChanges().put("finishedNum", BigDecimal.valueOf(finishedNum));
                if (finishedNum >= 100) {
                    detailChange.getPropertyChanges().put("reportStatus", "2");
                    detailChange.getPropertyChanges().put("reportQty", BigDecimal.ONE);
                    dispatcherOrderChange.getPropertyChanges().put("productionStatus", "2");
                    dispatcherOrderChange.getPropertyChanges().put("finishedNum", BigDecimal.ONE);
                }
                dispatchDetailLcp.modify(detailChange);
                dispatchOrderLcp.modify(dispatcherOrderChange);
                //执行保存到派工单报工记录表=============================================================
                IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                AssociationInfo cjAss = new AssociationInfo();
                cjAss.setValue("MomWorkshopId",EntityIdEnum.WORK_SHOP_ID_103.getMetaId());
                reportWorkChange.getPropertyChanges().put("MomWorkshopId",cjAss);
                //派工单明细id关联字段
                AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatcherDetailId.getID());
                reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                //零件分批订单id关联字段
                AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                PartOrderAssociationInfo.setValue("MomPartOrder", componentBatchOrderId);
                reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                //零件订单id关联字段
                AssociationInfo componentOrderAssociationInfo = new AssociationInfo();
                componentOrderAssociationInfo.setValue("MomComponentOrderId", reportingHoleComponents.getDispatcherDetailId());
                reportWorkChange.getPropertyChanges().put("MomComponentOrderId", componentOrderAssociationInfo);
                //报工数量
                reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", sum.toString());
                reportWorkChange.getPropertyChanges().put("MomBGType", "1");
                //报工时间
                reportWorkChange.getPropertyChanges().put("MomEndTime", new Timestamp(System.currentTimeMillis()));
                //派工单id关联字段
                AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatchOrderId);
                reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                if (reportingHoleComponents.getEmployeeDtos().size() != 0) {
                    for (EmployeeDto employeeDto : reportingHoleComponents.getEmployeeDtos()) {
                        reportWorks.add(employeeDto.getEmployeeId());
                        //新增一条报工记录明细数据
                        ArrayList<String> childCode = new ArrayList<>();
                        childCode.add("DGMOMHQYBZBGDMX");
                        ArrayList<String> mainId = new ArrayList<>();
                        mainId.add(reportWorkData.getValue("ID").toString());
                        IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                        //关联人员信息
                        AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                        EmployeeAssociationInfo.setValue("MomEmployeeId", employeeDto.getEmployeeId());
                        childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                        //关联班组信息
                        AssociationInfo TeamAssociationInfo = new AssociationInfo();
                        TeamAssociationInfo.setValue("MomTeamGroup", employeeDto.getTeamId());
                        childChange.getPropertyChanges().put("MomTeamGroup", TeamAssociationInfo);
                        childChange.getPropertyChanges().put("MomCompletedQuantNo", employeeDto.getJobProportion());
                        reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
                    }
                }
                List<Object> list = PublicStatisticsMethods.getInstance().encapsulatingData(momDispatchOrderId, reportWorks);
                //调光明接口
                String codeNum = PublicStatisticsMethods.getInstance().pushReportWorkDataToGM(list);
                if (codeNum.equals("5000")) {
                    throw new Exception("调用统计报工人员接口失败！");
                }
                //保存报工记录和明细==================================================================================================
                reportWorkLcp.modify(reportWorkChange);
            }
            reportWorkLcp.save();
            dispatchDetailLcp.save();
            dispatchOrderLcp.save();
            EntityFilter dispatcherOrderFilter = new EntityFilter();
            FilterCondition dispatcherOrderCondition = new FilterCondition(0, "batchComponentOrderId", ExpressCompareType.Equal, componentBatchOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            dispatcherOrderFilter.addFilterCondition(dispatcherOrderCondition);
            List<IEntityData> dispatcherDataList = dispatchOrderLcp.query(dispatcherOrderFilter);
            List<String> resList = new ArrayList<>();
            for (IEntityData dispatcherOrderData : dispatcherDataList) {
                if (dispatcherOrderData.getValue("productionStatus").toString().equals("YWG")) {
                    resList.add(dispatcherOrderData.getID());
                }
            }
            ModifyChangeDetail componentBatchOrderChange = new ModifyChangeDetail(componentBatchOrderId);
            componentBatchOrderChange.getPropertyChanges().put("orderStatus", "1");
            ModifyChangeDetail componentOrderChange = new ModifyChangeDetail(reportingHoleComponents.getDispatcherDetailId());
            componentOrderChange.getPropertyChanges().put("orderStatus", "1");
            EntityFilter filter1 = new EntityFilter();
            FilterCondition kzjjhCondition = new FilterCondition(0, "MomComponentOrderId", ExpressCompareType.Equal, componentOrderId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter1.addFilterCondition(kzjjhCondition);
            List<IEntityData> kzjjhList = kzjjhLcp.query(filter1);
            if (kzjjhList == null || kzjjhList.size() == 0) {
                throw new Exception("不存在对应的孔组件计划数据！");
            }
            //如果所有的派工单id都是已完成状态就更新零件订单和零件分批订单和孔组件计划的状态和数量
            if (dispatcherDataList.size() == resList.size()) {
                //更新零件分批订单状态和数量
                componentBatchOrderChange.getPropertyChanges().put("orderStatus", "2");
                componentBatchOrderChange.getPropertyChanges().put("finishQty", 1);
                //更新零件订单和零件订单的状态和数量
                componentOrderChange.getPropertyChanges().put("orderStatus", "2");
                componentOrderChange.getPropertyChanges().put("finishQty", 1);
                for (IEntityData data : kzjjhList) {
                    ModifyChangeDetail kzjjhChange = new ModifyChangeDetail(data.getID());
                    kzjjhChange.getPropertyChanges().put("MomCompleteQty", 1);
                    kzjjhLcp.modify(kzjjhChange);
                }
                //新增在制表数据
                IEntityData zzData = zzLcp.retrieveDefault();
                ModifyChangeDetail zzChange = new ModifyChangeDetail(zzData.getID());
                //物料类型
                zzChange.getPropertyChanges().put("MomMaterialType", "1");
                //关联工序
                zzChange.getPropertyChanges().put("MomRelatedProcesses", "孔组件");
                //工号
                zzChange.getPropertyChanges().put("MomJobNumber", reportingHoleComponents.getMomJobNumber());
                //零件图号
                zzChange.getPropertyChanges().put("MomPartDrawingNumber", reportingHoleComponents.getMomComponentDrawingNo());
                //部件图号
                zzChange.getPropertyChanges().put("MomComponentDrawingNo", reportingHoleComponents.getMomPartDrawingNo());
                zzChange.getPropertyChanges().put("HoleComponentId", kzjjhList.get(0).getID());
                zzChange.getPropertyChanges().put("HoleComponentNumber", componentOrderData.getValue("holeAssembly"));
                //材质
                //zzChange.getPropertyChanges().put("MomMaterialQuality", momMaterial);
                //零件名称
            /*if (((AssociationInfo) wgData.getValue("MomComponentId")) != null && ((AssociationInfo) wgData.getValue("MomComponentId")).getValue("MomComponentId_CompName") != null) {
                zzChange.getPropertyChanges().put("MomPartName", ((AssociationInfo) wgData.getValue("MomComponentId")).getValue("MomComponentId_CompName").toString());
            } else {
                zzChange.getPropertyChanges().put("MomPartName", "");
            }*/
                //zzChange.getPropertyChanges().put("MomSpecifications", momSpecification);
                //长度/mm
                //zzChange.getPropertyChanges().put("MomLength", momRequiredLength);
                //数量
                zzChange.getPropertyChanges().put("MomNumber", 1);
                //所属仓库
                zzChange.getPropertyChanges().put("MomWareHouse", "103");
                //左倒角
                zzChange.getPropertyChanges().put("MomLeftChamfer", "");
                //右倒角
                zzChange.getPropertyChanges().put("MomRightChamfer", "");
                //接长形式
                zzChange.getPropertyChanges().put("MomExtensionForm", "");
                //弯曲半径、
            /*if (wgData.getValue("MomBendingRadius") != null) {
                zzChange.getPropertyChanges().put("MomBendingRadius", BigDecimal.valueOf(Float.parseFloat(wgData.getValue("MomBendingRadius").toString())));
            } else {
                zzChange.getPropertyChanges().put("MomBendingRadius", BigDecimal.ZERO);
            }*/
            /* //弯管头数
            if (wgData.getValue("MomElbowHeadNumber") != null) {
                zzChange.getPropertyChanges().put("MomBendsHeadNumber", Integer.valueOf(wgData.getValue("MomElbowHeadNumber").toString()));
            } else {
                zzChange.getPropertyChanges().put("MomBendsHeadNumber", 0);
            }*/
                //跑屏形式
                zzChange.getPropertyChanges().put("MomRunningScreenfFormat", "");
                //管子数量
                zzChange.getPropertyChanges().put("MomPipesNumbers", 0);
                //拼屏形式
                zzChange.getPropertyChanges().put("MomScreenSplicingForm", "");
                //检验编码
                zzChange.getPropertyChanges().put("MomInspectionCode", "");
                //数据所属车间
                zzChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_103.getMetaId());
                //报工人
                AssociationInfo reportPeopleAssociationInfo = new AssociationInfo();
                String userId = CAFContext.current.getCurrentSession().getUserId();
                reportPeopleAssociationInfo.setValue("MomReportingWorkers", userId);
                zzChange.getPropertyChanges().put("MomReportingWorkers", reportPeopleAssociationInfo);
                zzLcp.modify(zzChange);
                zzLcp.save();
            }
            componentBatchOrderLcp.modify(componentBatchOrderChange);
            componentOrderLcp.modify(componentOrderChange);
            componentBatchOrderLcp.save();
            componentOrderLcp.save();
            kzjjhLcp.save();
            tran.commit();
            returnInfo.put("info", "报工成功！");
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
     * 校验库存
     *
     * @param reportingHoleComponents
     * @param kzjList
     * @return
     */
    private Boolean VerifyInventory(ReportingHoleComponents reportingHoleComponents, List<KZJDto> kzjList) {
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            Map<BigDecimal, List<KZJDto>> collect = kzjList.stream().collect(Collectors.groupingBy(e -> e.getLENGHT()));
            Set<BigDecimal> bigDecimals = collect.keySet();
            for (BigDecimal len : bigDecimals) {
                List<KZJDto> bigDecimals1 = collect.get(len);
                BigDecimal sum = bigDecimals1.stream().map(KZJDto::getMOMREQUIREDNUMBER).reduce(BigDecimal.ZERO, BigDecimal::add);
                String zzpSql = getZZPSql(reportingHoleComponents, len, kzjList.get(0).getMOMCOMPONENTDRAWINGNO());
                List<KZJDto> zzpList = getBqlExecuter().executeSelectStatement(zzpSql, new BaseConvertToList<KZJDto>() {
                });
                if (zzpList.size() > 0) {
                    BigDecimal total = zzpList.stream().map(KZJDto::getMOMREQUIREDNUMBER).reduce(BigDecimal.ZERO, BigDecimal::add);
                    if (total.compareTo(sum) < 0) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public static final String getHoleComponentsDataList = " SELECT " +
            " DISTINCT(k.ID), " +
            " k.MOMDISPATCHINGDETAILORDERID, " +
            " k.MOMCOMPONENTORDERID, " +
            " TO_CHAR(k.MOMCOMPLETETIME,'YYYY-MM-DD HH24:MI:SS') MOMCOMPLETETIME, " +
            " o.JOBNUMBER, " +
            " o.PARTSDRAWINGNUMBER, " +
            " o.COMPONENTDRAWINGNUMBER, " +
            " o.HOLEASSEMBLY, " +
            " b.MOMMATERIAL, " +
            " b.MOMSPECIFICATION  " +
            " FROM " +
            " DGMOMPTDGMOMGLLJKZJJH k " +
            " LEFT JOIN DGMOMPTCOMPONENTORDER o ON k.MOMCOMPONENTORDERID = o.ID " +
            " LEFT JOIN DGMOMPTDGMOMGLLXLLDBL b ON o.PARTORDERPLANID = b.MOMPARTORDERPLANID  " +
            " WHERE " +
            " 1 = 1  " +
            " AND k.MOMDATASTATE = 0  " +
            " AND b.MOMDATASTATE = 0 " +
            " AND o.HASDELETED = 0 " +
            " AND o.ORDERSTATUS !=2 ";

    public static final String getDispatcherDetailId = " SELECT " +
            " d.ID  " +
            " FROM " +
            " DGMOMPTDISPATCHORDER o " +
            " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON o.BATCHCOMPONENTORDERID = b.ID " +
            " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL d ON d.DISPATCHORDERID = o.ID  " +
            " WHERE 1=1 " +
//            " AND o.PROCESSNAME LIKE '%孔组件%'" +
            " AND o.HASDELETED = 0 " +
            " AND d.HASDELETED = 0 ";


    //获取孔组件第一层数据sql
    private String getHoleComponentsDataListSql(HoleComponentVo holeComponentVo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " res.JOBNUMBER MOMJOBNUMBER,res.PARTSDRAWINGNUMBER MOMPARTSDRAWINGNUMBER,res.TOTALCOUNT,res.COMPLETENUMBER" +
                " FROM " +
                "( SELECT " +
                " a.JOBNUMBER, " +
                " a.PARTSDRAWINGNUMBER, " +
                " a.COUNT TOTALCOUNT, " +
                " nvl(a.COMPLETENUMBER,0) COMPLETENUMBER " +
                "FROM  " +
                "( " +
                " SELECT " +
                "  k.ID, " +
                "  o.JOBNUMBER, " +
                "  o.PARTSDRAWINGNUMBER, " +
                "  NVL(k.MOMCOMPLETEQTY,0) MOMCOMPLETEQTY, " +
                "  COUNT( 1 ) OVER(PARTITION BY o.JOBNUMBER, o.PARTSDRAWINGNUMBER ORDER BY o.JOBNUMBER ) COUNT, " +
                "  SUM(CASE WHEN  NVL(k.MOMCOMPLETEQTY,0) = 1 THEN 1 END) OVER(PARTITION BY o.JOBNUMBER, o.PARTSDRAWINGNUMBER ) COMPLETENUMBER, " +
                "  ROW_NUMBER() OVER(PARTITION BY o.JOBNUMBER, o.PARTSDRAWINGNUMBER ORDER BY o.JOBNUMBER ) RN  " +
                "  FROM " +
                "   DGMOMPTDGMOMGLLJKZJJH k " +
                "   LEFT JOIN DGMOMPTCOMPONENTORDER o ON k.MOMCOMPONENTORDERID = o.ID " +
                "   left join DGMOMPTDGMOMGLCLFSCGL s on s.ID = o.PARTORDERPLANID " +
                "  WHERE " +
                "   o.JOBNUMBER IS NOT NULL  " +
                "   AND k.MOMDATASTATE = 0  " +
                "   AND o.HASDELETED = 0 ");
        if (holeComponentVo.getMOMPLANYEAR() != null && !holeComponentVo.getMOMPLANYEAR().equals("")) {
            sb.append(" AND s.MOMPLANYEAR = '" + holeComponentVo.getMOMPLANYEAR() + "'");
        }
        if (holeComponentVo.getMOMPLANMONTHLY() != null && !holeComponentVo.getMOMPLANMONTHLY().equals("")) {
            sb.append(" AND s.MOMPLANMONTHLY = '" + holeComponentVo.getMOMPLANMONTHLY() + "'");
        }
        if (holeComponentVo.getMOMJOBNUMBER() != null && !holeComponentVo.getMOMJOBNUMBER().equals("")) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + holeComponentVo.getMOMJOBNUMBER() + "%'");
        }
        if (holeComponentVo.getMOMPARTDRAWINGNO() != null && !holeComponentVo.getMOMPARTDRAWINGNO().equals("")) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + holeComponentVo.getMOMPARTDRAWINGNO() + "%'");
        }
        sb.append(" )a  " +
                " WHERE a.RN = 1 ) res " +
                " WHERE 1=1 ORDER BY res.JOBNUMBER ");
        return sb.toString();
    }

    //获取孔组件第二层数据sql
    private String getHoleComponentsChildDataListSql(HoleComponentVo holeComponentVo) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT " +
                "  DISTINCT(k.ID) ID, " +
                " k.MOMDISPATCHINGDETAILORDERID, " +
                " k.MOMCOMPONENTORDERID, " +
                " to_char(k.MOMCOMPLETETIME,'YYYY-MM-DD HH24:MI:SS') MOMCOMPLETETIME, " +
                " o.JOBNUMBER, " +
                " o.PARTSDRAWINGNUMBER, " +
                " o.COMPONENTDRAWINGNUMBER, " +
                " o.HOLEASSEMBLY, " +
                " b.MOMMATERIAL, " +
                " b.MOMSPECIFICATION " +
                "FROM " +
                " DGMOMPTDGMOMGLLJKZJJH k " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON k.MOMCOMPONENTORDERID = o.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLXLLDBL b ON o.PARTORDERPLANID = b.MOMPARTORDERPLANID  " +
                "WHERE " +
                " o.JOBNUMBER IS NOT NULL  " +
                " AND k.MOMDATASTATE = 0  " +
                " AND b.MOMDATASTATE = 0 ");
        if (holeComponentVo.getJOBNUMBER() != null && !"".equals(holeComponentVo.getJOBNUMBER())) {
            sb.append(" AND o.JOBNUMBER LIKE '%" + holeComponentVo.getJOBNUMBER() + "%' ");
        }
        if (holeComponentVo.getPARTSDRAWINGNUMBER() != null && !"".equals(holeComponentVo.getPARTSDRAWINGNUMBER())) {
            sb.append(" AND o.PARTSDRAWINGNUMBER LIKE '%" + holeComponentVo.getPARTSDRAWINGNUMBER() + "%'");
        }
        if (holeComponentVo.getCOMPONENTDRAWINGNUMBER() != null && !"".equals(holeComponentVo.getCOMPONENTDRAWINGNUMBER())) {
            sb.append(" AND o.COMPONENTDRAWINGNUMBER LIKE '%" + holeComponentVo.getCOMPONENTDRAWINGNUMBER() + "%' ");
        }
        if (holeComponentVo.getFlag().equals("0")) {
            sb.append(" AND k.MOMCOMPLETEQTY = 0 ");
        }
        if (holeComponentVo.getFlag().equals("1")) {
            sb.append(" AND k.MOMCOMPLETEQTY = 1 ");
        }
        return sb.toString();
    }

    private String getMainSql(TeamInfoVo teamInfoVo) {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT " +
                " o.BATCHCOMPONENTORDERID ID, " +
                " o.PROCESSNAME, " +
                " o.PROCESSCONTENT, " +
                " bz.MOMTEAMNAME MOMTEAMNAME, " +
                " d.REPORTQTY  " +
                " FROM " +
                "   DGMOMPTDGMOMGLLJKZJJH k " +
                "   LEFT JOIN DGMOMPTDISPATCHORDERDETAIL d ON k.MOMDISPATCHINGDETAILORDERID = d.ID " +
                "   LEFT JOIN DGMOMPTDISPATCHORDER o ON d.DISPATCHORDERID = o.ID " +
                "   LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.ID = k.MOMDISPATCHINGGROUP " +
            /*    " DGMOMPTDISPATCHORDER o " +
                " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON o.BATCHCOMPONENTORDERID = b.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJKZJJH k ON b.COMPONENTORDERID = k.MOMCOMPONENTORDERID " +
                " LEFT JOIN DGMOMPTDISPATCHORDERDETAIL d ON o.ID = d.DISPATCHORDERID  " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.ID = k.MOMDISPATCHINGGROUP " +*/
                " WHERE " +
                " k.MOMCOMPONENTORDERID = '" + teamInfoVo.getID() + "' " +
                " AND o.PROCESSNAME LIKE '%孔组件%'" +
                " AND o.HASDELETED = 0 " +
                " AND k.MOMDATASTATE = 0  " +
                " AND d.HASDELETED = 0 " +
                " AND bz.MOMDATASTATE = 0 ");
        return sb.toString();
    }

    private String getChildSql(TeamInfoVo teamInfoVo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  b.ID, " +
                "  b.MOMCOMPONENTORDERID, " +
                "  bz.MOMTEAMNAME MOMDISPATCHINGGROUP, " +
                "  g.NAME_CHS EMPLOYEENAME, " +
                "  TO_CHAR(NVL(m.MOMCOMPLETEDQUANTNO,0))  MOMCOMPLETEDQUANTNO," +
                "  TO_CHAR ( b.MOMENDTIME, 'yyyy-mm-dd hh24:mi:ss' ) MOMENDTIME  " +
                "FROM " +
                "  DGMOMPTDGMOMGLSCZXBZBG b " +
                "  LEFT JOIN DGMOMPTDGMOMHQYBZBGDMX m ON b.ID = m.PARENTID  " +
                "  LEFT JOIN DGMOMPTDGMOMGLHQYBZGL bz ON bz.ID = m.MOMTEAMGROUP " +
                "  LEFT JOIN GSPUSER g ON g.ID = m.MOMEMPLOYEEID " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER o ON o.ID = b.MOMDISPATCHORDER " +
                " WHERE " +
                "  b.MOMDATASTATE = 0  " +
                "  AND m.MOMDATASTATE = 0 " +
                "  AND bz.MOMDATASTATE = 0 " +
                "  AND o.PROCESSNAME LIKE '%孔组件%' " +
                "  AND b.MOMCOMPONENTORDERID = '" + teamInfoVo.getID() + "'");
        return sb.toString();
    }

    //获取孔组件数据sql
    private String getKZJSql(ReportingHoleComponents reportingHoleComponents) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " k.ID, " +
                " k.MOMREQUIREDNUMBER, " +
                " k.MOMCOMPONENTDRAWINGNO, " +
                " nvl(k.MOMMERGELENGTH,k.MOMREQUIREDLENGTH) LENGHT " +
                " FROM DGMOMPTDGMOMGLLXLLDKZJ k " +
                " WHERE  " +
                " k.MOMDATASTATE = 0 " +
                " AND k.MOMTUBEPANELDRAWINGNO = '" + reportingHoleComponents.getMomComponentDrawingNo() + "' " +
                " AND k.MOMJOBNUMBER = '" + reportingHoleComponents.getMomJobNumber() + "' " +
                " AND k.MOMPARTDRAWINGNO = '" + reportingHoleComponents.getMomPartDrawingNo() + "' " +
                " AND k.MOMHOLEASSEMBLYNO = '" + reportingHoleComponents.getHoleAssembly() + "' ");
        return sb.toString();
    }

    //获取在制品数据sql
    private String getZZPSql(ReportingHoleComponents reportingHoleComponents, BigDecimal len, String componentNo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " x.ID, " +
                " x.MOMNUMBER MOMREQUIREDNUMBER " +
                " FROM DGMOMPTDGMOMGLLJEJKGLXBK x " +
                " WHERE x.MOMDATASTATE = 0 " +
                " AND x.MOMJOBNUMBER LIKE '%" + reportingHoleComponents.getMomJobNumber() + "%' " +
                " AND x.MOMCOMPONENTDRAWINGNO LIKE '%" + reportingHoleComponents.getMomPartDrawingNo() + "%' " +
                " AND x.MOMPARTDRAWINGNUMBER LIKE '%" + componentNo + "%' " +
                " AND x.MOMLENGTH = '" + len + "' ");
        return sb.toString();
    }

}


