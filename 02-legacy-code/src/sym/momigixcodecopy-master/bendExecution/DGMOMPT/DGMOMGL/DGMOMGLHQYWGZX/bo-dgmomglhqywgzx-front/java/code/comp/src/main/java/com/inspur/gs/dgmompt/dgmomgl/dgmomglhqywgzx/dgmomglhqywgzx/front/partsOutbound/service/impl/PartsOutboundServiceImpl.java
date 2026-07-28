package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.constants.ApiPathConstants;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.entity.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.query.ComponentQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.query.WmsReceiptParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.PartsOutboundService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.wj.QueryCheckTaskDao;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.wj.QueryCheckTaskInputDao;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.sendMessage.SendMessageCommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * @Author sym
 * @Date 2024-01-03 16:20:54
 **/
@Service
public class PartsOutboundServiceImpl extends BaseService implements PartsOutboundService {

    public static final String DEFAULT_OUT_CODE_RULE_ID = "5efba762-c5ac-4982-a192-62f20cd82a10";
    public static final String DEFAULT_IN_CODE_RULE_ID = "6779189f-3cca-4a1c-b815-316424c9bc9d";
    public static final String DEFAULT_OUT_FIELD = "MomOutCode";
    public static final String DEFAULT_IN_FIELD = "MomCode";
    public static final String FORMAT_TEXT_MSG_ZFDY = "%s提交了%s,请进入%s页面进行查看";
    private static final String INPUT_PATTERN = "yyyy-MM-dd HH:mm:ss";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(INPUT_PATTERN);
    private static final String OUTPUT_PATTERN = "yyyy-MM-dd";
    private static final DateTimeFormatter INPUT_FORMATTER = DateTimeFormatter.ofPattern(INPUT_PATTERN);
    private static final DateTimeFormatter OUTPUT_FORMATTER = DateTimeFormatter.ofPattern(OUTPUT_PATTERN);
    private static final SimpleDateFormat INPUT_SDF = new SimpleDateFormat(INPUT_PATTERN);
    private static final SimpleDateFormat OUTPUT_SDF = new SimpleDateFormat(OUTPUT_PATTERN);


    /**
     * 根据查询条件获取主列表数据
     *
     * @param queryEntity@return
     */
    @Override
    public JSONObject getMainListData(PartsOutboundQueryEntity queryEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询列表成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getListSql(queryEntity);
            String mainCountSql = getListCountSql(queryEntity);
            Object o = getBqlExecuter().executeScalar(mainCountSql);
            List<PartsOutboundVo> result = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<PartsOutboundVo>() {
            });
            resJson.put("data", result);
            resJson.put("total", o.toString());
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getListCountSql(PartsOutboundQueryEntity queryEntity) {
//        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String userId = CAFContext.current.getCurrentSession().getUserId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " COUNT(1) COUNT " +
                " FROM " +
                " DGMOMPTDGMOMLJCRKSYM lj " +
//                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON b.ID = lj.MOMTEAMID " +
                " LEFT JOIN GSPUSER u ON u.ID = lj.MOMHANDLEDBY  " +
                "WHERE " +
                "  lj.MOMDATASTATE = 0 AND lj.MOMDOCUMENTTYPE = '2' " +
                "  AND lj.MOMHANDLEDBY = '" + userId + "' " +
//                "  AND scgl.MOMWORKSHOPLD IN (" + defaultCJInfo + ") " +
                "  ");
        if (queryEntity.getFlag().equals("0")) {
            sb.append(" AND lj.MOMDOCUMENTSTATE = '3'");
        }
        if (queryEntity.getFlag().equals("1")) {
            sb.append(" AND lj.MOMDOCUMENTSTATE = '0'");
        }
        if (queryEntity.getMomOutCode() != null && !queryEntity.getMomOutCode().equals("")) {
            sb.append(" AND lj.MOMOUTCODE LIKE '%" + queryEntity.getMomOutCode() + "%'");
        }
        if (queryEntity.getJobNumber() != null && !queryEntity.getJobNumber().equals("")) {
            sb.append(" AND lj.MomJobNumber LIKE '%" + queryEntity.getJobNumber() + "%'");
        }
        if (queryEntity.getPartNo() != null && !queryEntity.getPartNo().equals("")) {
            sb.append(" AND lj.MomPartDrawingNo LIKE '%" + queryEntity.getPartNo() + "%'");
        }
        String startTime = queryEntity.getStartTime();
        String endTime = queryEntity.getEndTime();
        if (!startTime.equals("") && !endTime.equals("")) {
            sb.append(" AND lj.MOMDOCUMENTTIME BETWEEN TO_DATE('" + startTime + "','yyyy-MM-dd hh24:mi:ss') AND TO_DATE('" + endTime + "','yyyy-MM-dd hh24:mi:ss')");
        }
        sb.append(" ORDER BY lj.MOMDOCUMENTTIME DESC");
        return sb.toString();
    }

    /**
     * 仓库
     *
     * @return
     */
    @Override
    public JSONObject getWareHouses() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "获取仓库信息成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = "SELECT ID,MOMWAREHOUSENAME FROM DGMOMPTDGMOMGLLJJCKGLCKXX WHERE MOMDATASTATE = 0 ";
            List<WareHouseInfo> result = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<WareHouseInfo>() {
            });
            resJson.put("data", result);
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
     * 根据零件出库id查询零件出库详情
     *
     * @return
     */
    @Override
    public JSONObject getDetailData(String mainId) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "根据零件出库id查询零件出库详情成功!");
        resJson.put("status", 200);
        if (mainId == null || "".equals(mainId)) {
            resJson.put("info", "零件出库id不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getDetailMainSql(mainId);
            List<PartsOutboundDetailMainVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<PartsOutboundDetailMainVo>() {
            });
            if (mainDataList.size() == 0) {
                resJson.put("data", null);
                return resJson;
            }
            PartsOutboundDetailMainVo mainVo = mainDataList.get(0);
            String childSql = getDetailChildSql(mainId);
            List<PartsOutboundDetailChildVo> childDataList = getBqlExecuter().executeSelectStatement(childSql, new BaseConvertToList<PartsOutboundDetailChildVo>() {
            });
            if (childDataList.size() > 0) {
                mainVo.setDetailChildVos(childDataList);
            }
            resJson.put("data", mainVo);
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
     * 根据仓库id过滤生产订单id
     *
     * @param id
     * @return
     */
    @Override
    public JSONObject getProductionOrder(String id) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "根据仓库id查询生产订单成功!");
        resJson.put("status", 200);
        if (id == null || "".equals(id)) {
            resJson.put("info", "仓库id不能为空!");
            resJson.put("status", 500);
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getProductionOrderSql(id);
            List<ProductionOrderVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<ProductionOrderVo>() {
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
     * 根据工号查询部件号
     *
     * @param jobNumber
     * @return
     */
    @Override
    public JSONObject getPartsDrawingNumber(String jobNumber) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询部件号成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getPartsDrawingNumberSql(jobNumber);
            List<ProductionOrderVo> mainDataList = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<ProductionOrderVo>() {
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
     * 新增获取默认信息 单据编号，班组，申请人
     *
     * @return
     */
    @Override
    public JSONObject getDefaultInfo() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "获取默认信息成功!");
        resJson.put("status", 200);
        //创建session
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        //零件出入库报表的beId
        IStandardLcp bbLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        try {
            String userName = CAFContext.current.getCurrentSession().getUserName();
            String userId = CAFContext.current.getCurrentSession().getUserId();
            DefaultInfoVo res = new DefaultInfoVo();
            res.setUserId(userId);
            res.setUserName(userName);
            IEntityData newData = bbLcp.retrieveDefault();
            String beID = "e390cc79-b7f3-4c7e-b2d7-55f66cdafef8";
            //业务实体字段标签
            String beFieldLabel = "MomOutCode";
            String defaultCodeRuleId = "5efba762-c5ac-4982-a192-62f20cd82a10";
            String momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, newData, defaultCodeRuleId);
            res.setMomOutCode(momCode);
            String mainSql = " SELECT " +
                    " b.ID, " +
                    " b.MOMTEAMNAME  " +
                    "FROM " +
                    " DGMOMPTDGMOMGLHQYBZGL b " +
                    " LEFT JOIN DGMOMPTABOUTUSERS u ON b.ID = u.PARENTID  " +
                    "WHERE " +
                    " u.MOMEMPLOYEEID = '" + userId + "'";
            //班组信息
            List<TeamInfoVo> teamInfoVos = getBqlExecuter().executeSelectStatement(mainSql, new BaseConvertToList<TeamInfoVo>() {
            });
            if (teamInfoVos.size() > 0) {
                res.setTeamId(teamInfoVos.get(0).getID());
                res.setTeamName(teamInfoVos.get(0).getMOMTEAMNAME());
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
     * 根据仓库id,生产订单id过滤零件数据
     *
     * @param componentQueryEntity
     * @return
     */
    @Override
    public JSONObject getComponentData(ComponentQueryEntity componentQueryEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询零件数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String orderDataSql = getProductionOrderDataSql(componentQueryEntity);
            List<ComponentVo> mainDataList = getBqlExecuter().executeSelectStatement(orderDataSql, new BaseConvertToList<ComponentVo>() {
            });
            resJson.put("data", mainDataList);
        } catch (Exception e) {
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 新增
     *
     * @param mainDataEntity
     * @return
     */
    @Override
    public JSONObject insertData(MainDataEntity mainDataEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "新增数据成功!");
        resJson.put("status", 200);
        if (mainDataEntity == null) {
            resJson.put("info", "新增数据对象不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        IStandardLcp ljcrkLcp = iLcpFactory.createLcpByBEId("e390cc79-b7f3-4c7e-b2d7-55f66cdafef8");
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IEntityData mainData = ljcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
            mainChange.getPropertyChanges().put("MomOutCode", mainDataEntity.getMomOutCode());
            //仓库
            AssociationInfo ckAssInfo = new AssociationInfo();
            ckAssInfo.setValue("MomWarehouseId", mainDataEntity.getCkId());
            mainChange.getPropertyChanges().put("MomWarehouseId", ckAssInfo);
            //申请人
            AssociationInfo domainAssInfo = new AssociationInfo();
            domainAssInfo.setValue("MomHandledBy", mainDataEntity.getMomHandledBy());
            mainChange.getPropertyChanges().put("MomHandledBy", domainAssInfo);
            //生产订单id
            AssociationInfo momProductionPlanAssInfo = new AssociationInfo();
            momProductionPlanAssInfo.setValue("MomProductionPlan", mainDataEntity.getMomProductionPlan());
            mainChange.getPropertyChanges().put("MomProductionPlan", momProductionPlanAssInfo);
            //班组id
            AssociationInfo momTeamIdAssInfo = new AssociationInfo();
            momTeamIdAssInfo.setValue("MomTeamId", mainDataEntity.getMomTeamId());
            mainChange.getPropertyChanges().put("MomTeamId", momTeamIdAssInfo);
            //单据状态
            mainChange.getPropertyChanges().put("MomDocumentState", "3");
            //单据类型 正常出库
            mainChange.getPropertyChanges().put("MomDocumentType", "2");
            mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
            mainChange.getPropertyChanges().put("MomJobNumber", mainDataEntity.getMomJobNumber());
            mainChange.getPropertyChanges().put("MomPartDrawingNo", mainDataEntity.getMomPartDrawingNo());
            AssociationInfo ass = new AssociationInfo();
            ass.setValue("MomApplicant", userId);
            mainChange.getPropertyChanges().put("MomApplicant", ass);
            if (!mainDataEntity.getChildDataList().isEmpty()) {
                for (ChildDataEntity childData : mainDataEntity.getChildDataList()) {
                    ArrayList<String> nodeCodes = new ArrayList<>();
                    nodeCodes.add("DGMOMLJCRKMXSYM");
                    ArrayList<String> list = new ArrayList<>();
                    list.add(mainData.getID());
                    IEntityData newChildData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(newChildData.getID());
                    IEntityData bbData = BBLcp.retrieve(childData.getBbId()).getData();
                    //零件清单id
                    AssociationInfo momPartListAssInfo = new AssociationInfo();
                    momPartListAssInfo.setValue("MomPartList", childData.getMomPartList());
                    childChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                    childChange.getPropertyChanges().put("MomApplyNumber", new BigDecimal(childData.getMomNumber()));
                    childChange.getPropertyChanges().put("MomBJGUID", bbData.getValue("MomBJGUID"));
                    childChange.getPropertyChanges().put("MomMaterialId", bbData.getValue("MomMaterialId"));
                    childChange.getPropertyChanges().put("MomBBID", childData.getBbId());
                    //库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", ((AssociationInfo) bbData.getValue("MomReservoirArea")).getValue("MomReservoirArea"));
                    childChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    //货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", ((AssociationInfo) bbData.getValue("MomGoodsAllocation")).getValue("MomGoodsAllocation"));
                    childChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                    ljcrkLcp.modify(mainChange);
                }
                ljcrkLcp.save();
            }
            tran.commit();
            CompletableFuture.runAsync(() -> {
                SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("2", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "零件申领", "零件申领"), null);
            });
            resJson.put("data", null);
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", e.getLocalizedMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    //======================================================零件退库===========================================================================

    /**
     * 根据查询条件获取退库主列表数据
     *
     * @param queryEntity@return
     */
    @Override
    public JSONObject getTKMainListData(PartsOutboundQueryEntity queryEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String tkListBql = getTKListBql(queryEntity);
            List<PartsOutboundVo> resultList = getBqlExecuter().executeSelectStatement(tkListBql,
                    new BaseConvertToList<PartsOutboundVo>() {
                    });
            resJson.put("data", resultList);
        } catch (ParseException e) {
            e.printStackTrace();
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据零件退库id查询零件出库详情
     *
     * @param mainId
     * @return
     */
    @Override
    public JSONObject getTKDetailMainData(String mainId, String flag) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String tkDetailMainBql = getTKDetailMainBql(mainId, flag);
          /*  List<String> refIds = Arrays.asList(EntityIdEnum.LJCRKMETAID.getMetaId(), EntityIdEnum.SCGLMETAID.getMetaId(),
                    EntityIdEnum.BZGLMETAID.getMetaId(), EntityIdEnum.LJQDMETAID.getMetaId(), EntityIdEnum.GSPUSERMETAID.getMetaId());*/
            List<PartsOutboundDetailMainVo> resultList = getBqlExecuter().executeSelectStatement(tkDetailMainBql,
                    new BaseConvertToList<PartsOutboundDetailMainVo>() {
                    });
            if (CollectionUtil.isEmpty(resultList)) {
                resJson.put("data", null);
                return resJson;
            }
            PartsOutboundDetailMainVo partsOutboundDetailMainVo = resultList.get(0);
            String tkDetailChildBql = getTKDetailChildBql(mainId);
            List<PartsOutboundDetailChildVo> childList = getBqlExecuter().executeSelectStatement(tkDetailChildBql,
                    new BaseConvertToList<PartsOutboundDetailChildVo>() {
                    });
            partsOutboundDetailMainVo.setDetailChildVos(childList);
            resJson.put("data", partsOutboundDetailMainVo);
        } catch (ParseException e) {
            e.printStackTrace();
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 新增
     *
     * @param componentTKEntity
     * @return
     */
    @Override
    public JSONObject insertTKData(List<ComponentTKEntity> componentTKEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "退库成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        if (CollectionUtil.isEmpty(componentTKEntity)) {
            resJson.put("info", "退库数据不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ljcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LJCRKMETAID.getMetaId());
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //保存退库数据
            IEntityData mainData = ljcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
            //修改出库单可出库数量
            ModifyChangeDetail oldMainChange = new ModifyChangeDetail(componentTKEntity.get(0).getMainId());
            //申请人
            String userId = CAFContext.current.getCurrentSession().getUserId();
            AssociationInfo domainAssInfo = new AssociationInfo();
            domainAssInfo.setValue("MomHandledBy", userId);
            mainChange.getPropertyChanges().put("MomHandledBy", domainAssInfo);
            //生产订单id
            AssociationInfo momProductionPlanAssInfo = new AssociationInfo();
            momProductionPlanAssInfo.setValue("MomProductionPlan", componentTKEntity.get(0).getPRODUCTIONORDERID());
            mainChange.getPropertyChanges().put("MomProductionPlan", momProductionPlanAssInfo);
            //班组id
            AssociationInfo momTeamIdAssInfo = new AssociationInfo();
            momTeamIdAssInfo.setValue("MomTeamId", componentTKEntity.get(0).getTEAMID());
            mainChange.getPropertyChanges().put("MomTeamId", momTeamIdAssInfo);
            //单据状态
            mainChange.getPropertyChanges().put("MomDocumentState", "3");
            //单据类型 正常出库
            mainChange.getPropertyChanges().put("MomDocumentType", "2");
/*
            //单据状态
            mainChange.getPropertyChanges().put("MomDocumentState", "0");
            //单据类型 正常出库
            mainChange.getPropertyChanges().put("MomDocumentType", "3");
*/
            mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
            for (ComponentTKEntity childData : componentTKEntity) {
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMLJCRKMXSYM");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainData.getID());
                IEntityData newChildData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(newChildData.getID());
                //零件清单id
                AssociationInfo momPartListAssInfo = new AssociationInfo();
                momPartListAssInfo.setValue("MomPartList", childData.getMOMPARTLIST());
                childChange.getPropertyChanges().put("MomPartList", momPartListAssInfo);
                childChange.getPropertyChanges().put("MomNumber", childData.getMOMNUMBER());
                childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                ljcrkLcp.modify(mainChange);
                //修改出库单可出库数量
                ModifyChangeDetail oldChildChange = new ModifyChangeDetail(componentTKEntity.get(0).getChildId());
                if (childData.getMOMNUMBER() == childData.getRETURNABLEINVENTORYQUANTITY()) {
                    oldChildChange.getPropertyChanges().put("ReturnableInventoryQuantity", childData.getMOMNUMBER() - childData.getRETURNABLEINVENTORYNUMBER());
                } else {
                    oldChildChange.getPropertyChanges().put("ReturnableInventoryQuantity", childData.getRETURNABLEINVENTORYQUANTITY() - childData.getRETURNABLEINVENTORYNUMBER());
                }
                oldMainChange.addChildChangeSet("DGMOMLJCRKMXSYM", oldChildChange);
                ljcrkLcp.modify(oldMainChange);
            }
            ljcrkLcp.save();
            tran.commit();
            CompletableFuture.runAsync(() -> {
                SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX("2", String.format(FORMAT_TEXT_MSG_ZFDY, userName, "零件退库", "零件退库"), null);
            });
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            resJson.put("info", "退库失败：" + e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 零件盘点列表
     *
     * @param queryCheckTaskInputDao
     * @return
     */
    @Override
    public JSONObject queryCheckTask(QueryCheckTaskInputDao queryCheckTaskInputDao) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String dataSql = queryCheckTaskSql(queryCheckTaskInputDao, 1);
            String countSql = queryCheckTaskSql(queryCheckTaskInputDao, 2);
            List<QueryCheckTaskDao> resultList = getBqlExecuter().executeSelectStatement(dataSql,
                    new BaseConvertToList<QueryCheckTaskDao>() {
                    });
            Object o = getBqlExecuter().executeScalar(countSql);
            resJson.put("data", resultList);
            resJson.put("total", o == null ? 0 : Integer.valueOf(o.toString()));
        } catch (Exception e) {
            e.printStackTrace();
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    //====================================================零件库存管理========================================================================

    /**
     * 根据当前登录人查询车间信息-----人员辅助信息
     *
     * @return
     */
    @Override
    public JSONObject getDefaultCJInfo() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.FACTORYMETAID.getMetaId());
        try {
            String sql = " SELECT " +
                    " MOMFACTORYID " +
                    " FROM DGMOMPTDGMOMGLLXRYFZXX " +
                    " WHERE ID = '" + userId + "' ";
            Object o = getBqlExecuter().executeScalar(sql);
            if (o == null) {
                resJson.put("data", "");
                return resJson;
            }
            String factoryId = o.toString();
            List<String> stringList = new ArrayList<>();
            if (factoryId.contains(",")) {
                stringList = Arrays.asList(factoryId.split(","));
            } else {
                stringList.add(factoryId);
            }
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, stringList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            List<IEntityData> dataList = gcLcp.query(entityFilter);
            resJson.put("data", dataList);
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据当前登录人查询车间信息-----岗位绑定
     *
     * @return
     */
    @Override
    public JSONObject getDefaultCJInfoByGW() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.FACTORYMETAID.getMetaId());
        try {
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, defaultCJInfo, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            List<IEntityData> dataList = gcLcp.query(entityFilter);
            resJson.put("data", dataList);
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据当前登录人查询仓库信息
     *
     * @return
     */
    @Override
    public JSONObject getDefaultCKInfo() {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ckLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.CKXXMETAID.getMetaId());
        try {
            String sql = " SELECT " +
                    " MOMWAREHOUSEID " +
                    " FROM DGMOMPTDGMOMGLLXRYFZXX " +
                    " WHERE ID = '" + userId + "' ";
            Object o = getBqlExecuter().executeScalar(sql);
            if (o == null) {
                resJson.put("data", "");
                return resJson;
            }
            String factoryId = o.toString();
            List<String> stringList = new ArrayList<>();
            if (factoryId.contains(",")) {
                stringList = Arrays.asList(factoryId.split(","));
            } else {
                stringList.add(factoryId);
            }
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, stringList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
//            FilterCondition condition1 = new FilterCondition(0, "MomWareHouseName", ExpressCompareType.Like, "零件", 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
//            entityFilter.addFilterCondition(condition1);
            List<IEntityData> dataList = ckLcp.query(entityFilter);
            resJson.put("data", dataList);
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 查询零件类别
     *
     * @return
     */
    @Override
    public JSONObject getComponentType(String drawing) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String bbSql = getLatestBBSql(drawing);
            Object bb = getBqlExecuter().executeScalar(bbSql);
            String dataSql = geComponentTypeSql(drawing, bb);
            List<DynamicResultRow> resultList = getBqlExecuter().executeSelectStatement(dataSql);
            if (resultList.isEmpty()) {
                resJson.put("data", new ArrayList<>());
            } else {
                List<Object> resList = new ArrayList<>();
                for (DynamicResultRow data : resultList) {
                    resList.add(data.getValues().get(0));
                }
                resJson.put("data", resList);
            }
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 根据仓库ID过滤 工号部件号
     *
     * @param
     * @return
     */
    @Override
    public JSONObject getGhBJH(GetGhBJHEntity getGhBJHEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String dataSql = getGhBJHSql(getGhBJHEntity);
            if ("".equals(dataSql)) {
                resJson.put("data", new ArrayList<JobNumberAndPartDrawingVo>());
                return resJson;
            }
            List<JobNumberAndPartDrawingVo> resultList = getBqlExecuter().executeSelectStatement(dataSql,
                    new BaseConvertToList<JobNumberAndPartDrawingVo>() {
                    });
            resJson.put("data", resultList);
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    private String getGhBJHSql(GetGhBJHEntity getGhBJHEntity) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String dataSql = " SELECT " +
                "  ID, " +
                "  MOMJOBNUMBER, " +
                "  MOMPARTSDRAWINGNUMBER," +
                "  SSBJID " +
                " FROM DGMOMPTDGMOMGLCLFSCGL " +
                " WHERE HASDELETED = 0 " +
                " AND MOMWORKSHOPLD IN (" + defaultCJInfo + ") " +
                " AND MOMORDERSTATUS IN('2','3') ";
        if (getGhBJHEntity.getJobNumber() != null && !"".equals(getGhBJHEntity.getJobNumber())) {
            dataSql += " AND MOMJOBNUMBER LIKE '%" + getGhBJHEntity.getJobNumber() + "%' ";
        }
        if (getGhBJHEntity.getPartsDrawingNumber() != null && !"".equals(getGhBJHEntity.getPartsDrawingNumber())) {
            dataSql += " AND MOMPARTSDRAWINGNUMBER LIKE '%" + getGhBJHEntity.getPartsDrawingNumber() + "%' ";
        }
        if (getGhBJHEntity.getYear() != null && !"".equals(getGhBJHEntity.getYear())) {
            dataSql += " AND MOMPLANYEAR = '" + getGhBJHEntity.getYear() + "' ";
        }
        if (getGhBJHEntity.getMonth() != null && !"".equals(getGhBJHEntity.getMonth())) {
            dataSql += " AND MOMPLANMONTHLY IN (" + getGhBJHEntity.getMonth() + ") ";
        }
        return dataSql;
    }

    /**
     * 根据部件图号查询零件清单工艺路线
     *
     * @param drawing
     * @return
     */
    @Override
    public JSONObject getRouteLine(String drawing) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String bbSql = getLatestBBSql(drawing);
            Object bb = getBqlExecuter().executeScalar(bbSql);
            String dataSql = getRouteLineSql(drawing, bb);
            List<RouteLineVo> resultList = getBqlExecuter().executeSelectStatement(dataSql,
                    new BaseConvertToList<RouteLineVo>() {
                    });
            resJson.put("data", resultList);
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 查询零件库存管理列表
     *
     * @param partsInventoryManagement
     * @return
     */
    @Override
    public JSONObject queryPartsInventoryManagementList(PartsInventoryManagementEntity partsInventoryManagement) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "查询数据成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String dataSql = queryPartsInventoryManagementListSql(partsInventoryManagement, 0);
            String dataCountSql = queryPartsInventoryManagementListSql(partsInventoryManagement, 1);
            Object count = getBqlExecuter().executeScalar(dataCountSql);
            List<PartsInventoryManagementVo> resultList = getBqlExecuter().executeSelectStatement(dataSql,
                    new BaseConvertToList<PartsInventoryManagementVo>() {
                    });
            resJson.put("data", resultList);
            resJson.put("total", count == null ? 0 : Integer.valueOf(count.toString()));
        } catch (Exception e) {
            resJson.put("info", e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 保存入库数据
     *
     * @param saveRKDataMainEntity@return
     */
    @Override
    public JSONObject saveRKData(SaveRKDataMainEntity saveRKDataMainEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "入库成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        if (saveRKDataMainEntity == null) {
            resJson.put("info", "入库数据不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ljcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LJCRKMETAID.getMetaId());
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BBMETAID.getMetaId());
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IEntityData mainDate = ljcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainDate.getID());
            String momCode = codeRuleBEAssignService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_IN_FIELD, mainDate, DEFAULT_IN_CODE_RULE_ID);
            mainChange.getPropertyChanges().put(DEFAULT_IN_FIELD, momCode);
            mainChange.getPropertyChanges().put("MomManufacturers", saveRKDataMainEntity.getMomManufacturers());
            mainChange.getPropertyChanges().put("MomDocumentType", "0");
            mainChange.getPropertyChanges().put("MomDocumentState", "0");
            mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
            AssociationInfo ckAss = new AssociationInfo();
            ckAss.setValue("MomWarehouseId", saveRKDataMainEntity.getMomWarehouseId());
            mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
            AssociationInfo employeeAss = new AssociationInfo();
            employeeAss.setValue("MomHandledBy", saveRKDataMainEntity.getEmployeeId());
            mainChange.getPropertyChanges().put("MomHandledBy", employeeAss);
            AssociationInfo scglAss = new AssociationInfo();
            scglAss.setValue("MomProductionPlan", saveRKDataMainEntity.getMomProductionPlan());
            mainChange.getPropertyChanges().put("MomProductionPlan", scglAss);
            mainChange.getPropertyChanges().put("MomNotes", saveRKDataMainEntity.getMomNotes());
            BigDecimal sum = saveRKDataMainEntity.getChildList().stream().map(SaveRKDataChildEntity::getMomNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
            mainChange.getPropertyChanges().put("MomTotalNumber", sum);
            AssociationInfo bzAss = new AssociationInfo();
            bzAss.setValue("MomTeamId", saveRKDataMainEntity.getMomTeamId());
            mainChange.getPropertyChanges().put("MomTeamId", bzAss);
            mainChange.getPropertyChanges().put("MomJobNumber", saveRKDataMainEntity.getMomJobNumber());
            mainChange.getPropertyChanges().put("MomPartDrawingNo", saveRKDataMainEntity.getMomPartDrawingNo());
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMLJCRKMXSYM");
            ArrayList<String> list = new ArrayList<>();
            list.add(mainDate.getID());
            for (SaveRKDataChildEntity data : saveRKDataMainEntity.getChildList()) {
                IEntityData childData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                AssociationInfo ljqdAss = new AssociationInfo();
                ljqdAss.setValue("MomPartList", data.getMomPartList());
                childChange.getPropertyChanges().put("MomPartList", ljqdAss);
                childChange.getPropertyChanges().put("MomCurrentInventory", data.getMomNumber());
                childChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
                AssociationInfo hwAss = new AssociationInfo();
                hwAss.setValue("MomGoodsAllocation", data.getMomGoodsAllocation());
                childChange.getPropertyChanges().put("MomGoodsAllocation", hwAss);
                AssociationInfo kqAss = new AssociationInfo();
                kqAss.setValue("MomReservoirArea", data.getMomReservoirArea());
                childChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                childChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                String sql = getMomMaterialIdSql(data.getMomPartList());
                Object momMaterialId = getBqlExecuter().executeScalar(sql);
                childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());
                childChange.getPropertyChanges().put("MomBJGUID", saveRKDataMainEntity.getMomBJGUID());
                String queryBBDataSql = queryBBDataSql(saveRKDataMainEntity.getMomWarehouseId(), saveRKDataMainEntity.getMomProductionPlan(), data.getMomPartList(), data.getMomReservoirArea(),
                        data.getMomGoodsAllocation(), null);
                List<DynamicResultRow> BBDatas = getBqlExecuter().executeSelectStatement(queryBBDataSql);
                if (!CollectionUtil.isEmpty(BBDatas)) {
                    DynamicResultRow dynamicResultRow = BBDatas.get(0);
                    Object ID = dynamicResultRow.get("ID");
                    Object CurrentInventory = dynamicResultRow.get("CurrentInventory");
                    String manufacturers = (String) dynamicResultRow.get("MomManufacturers");
                    ModifyChangeDetail BBMainChange = new ModifyChangeDetail(ID.toString());

                    BBMainChange.getPropertyChanges().put("MomManufacturers", manufacturers == null ? saveRKDataMainEntity.getMomManufacturers() : (manufacturers.contains(saveRKDataMainEntity.getMomManufacturers()) ? manufacturers : manufacturers + ";" + saveRKDataMainEntity.getMomManufacturers()));
                    BBMainChange.getPropertyChanges().put("CurrentInventory", data.getMomNumber().add(new BigDecimal(CurrentInventory.toString())));
                    BBLcp.modify(BBMainChange);
                    childChange.getPropertyChanges().put("MomBBID", ID);
                } else {
                    IEntityData newBBData = BBLcp.retrieveDefault();
                    ModifyChangeDetail BBMainChange = new ModifyChangeDetail(newBBData.getID());
                    //仓库id
                    AssociationInfo WarehouseIdAssociationInfo = new AssociationInfo();
                    WarehouseIdAssociationInfo.setValue("MomWarehouseId", saveRKDataMainEntity.getMomWarehouseId());
                    BBMainChange.getPropertyChanges().put("MomWarehouseId", WarehouseIdAssociationInfo);
                    //生产计划id
                    AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                    ProductionPlanAssociationInfo.setValue("MomProductionPlan", saveRKDataMainEntity.getMomProductionPlan());
                    BBMainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                    //零件清单实体
                    AssociationInfo PartListAssociationInfo = new AssociationInfo();
                    PartListAssociationInfo.setValue("MomPartList", data.getMomPartList());
                    BBMainChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                    //库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", data.getMomReservoirArea());
                    BBMainChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    //货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", data.getMomGoodsAllocation());
                    BBMainChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    //箱号
//                    BBMainChange.getPropertyChanges().put("MomBoxNo", momBoxNo);
                    BBMainChange.getPropertyChanges().put("MomJobNumber", saveRKDataMainEntity.getMomJobNumber());
                    BBMainChange.getPropertyChanges().put("MomPartDrawingNo", saveRKDataMainEntity.getMomPartDrawingNo());
                    BBMainChange.getPropertyChanges().put("MomBJGUID", saveRKDataMainEntity.getMomBJGUID());
                    BBMainChange.getPropertyChanges().put("MomMaterialId", momMaterialId);
                    BBMainChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                    //当前库存
                    BBMainChange.getPropertyChanges().put("CurrentInventory", data.getMomNumber());
                    BBMainChange.getPropertyChanges().put("MomManufacturers", saveRKDataMainEntity.getMomManufacturers());
                    BBLcp.modify(BBMainChange);
                    childChange.getPropertyChanges().put("MomBBID", newBBData.getID());
                }
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                ljcrkLcp.modify(mainChange);
                BBLcp.save();
            }
            ljcrkLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            resJson.put("info", "入库失败：" + e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    /**
     * 保存入库数据
     *
     * @param saveRKDataMainEntity@return
     */
    @Override
    public Result<?> saveCKData(SaveRKDataMainEntity saveRKDataMainEntity) {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        if (saveRKDataMainEntity == null) {
            return Result.OK("入库参数不能为空!");
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp ljcrkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LJCRKMETAID.getMetaId());
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BBMETAID.getMetaId());
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            IEntityData mainDate = ljcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainDate.getID());
            String momCode = codeRuleBEAssignService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_OUT_FIELD, mainDate, DEFAULT_OUT_CODE_RULE_ID);
            mainChange.getPropertyChanges().put(DEFAULT_OUT_FIELD, momCode);
            mainChange.getPropertyChanges().put("MomManufacturers", saveRKDataMainEntity.getMomManufacturers());
            mainChange.getPropertyChanges().put("MomDocumentType", "2");
            mainChange.getPropertyChanges().put("MomDocumentState", "0");
            mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
            AssociationInfo ckAss = new AssociationInfo();
            ckAss.setValue("MomWarehouseId", saveRKDataMainEntity.getMomWarehouseId());
            mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
            AssociationInfo employeeAss = new AssociationInfo();
            employeeAss.setValue("MomHandledBy", saveRKDataMainEntity.getEmployeeId());
            mainChange.getPropertyChanges().put("MomHandledBy", employeeAss);
            AssociationInfo scglAss = new AssociationInfo();
            scglAss.setValue("MomProductionPlan", saveRKDataMainEntity.getMomProductionPlan());
            mainChange.getPropertyChanges().put("MomProductionPlan", scglAss);
            mainChange.getPropertyChanges().put("MomNotes", saveRKDataMainEntity.getMomNotes());
            BigDecimal sum = saveRKDataMainEntity.getChildList().stream().map(SaveRKDataChildEntity::getMomNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
            mainChange.getPropertyChanges().put("MomTotalNumber", sum);
            AssociationInfo bzAss = new AssociationInfo();
            bzAss.setValue("MomTeamId", saveRKDataMainEntity.getMomTeamId());
            mainChange.getPropertyChanges().put("MomTeamId", bzAss);
            mainChange.getPropertyChanges().put("MomJobNumber", saveRKDataMainEntity.getMomJobNumber());
            mainChange.getPropertyChanges().put("MomPartDrawingNo", saveRKDataMainEntity.getMomPartDrawingNo());
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMLJCRKMXSYM");
            ArrayList<String> list = new ArrayList<>();
            list.add(mainDate.getID());
            //领用人名称
            String userName = new CommonMethods().getUserNameById(saveRKDataMainEntity.getEmployeeId());
            String res = userName + saveRKDataMainEntity.getMomDocumentTime() + "【%s】;";
            for (SaveRKDataChildEntity data : saveRKDataMainEntity.getChildList()) {
                IEntityData childData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                AssociationInfo ljqdAss = new AssociationInfo();
                ljqdAss.setValue("MomPartList", data.getMomPartList());
                childChange.getPropertyChanges().put("MomPartList", ljqdAss);
                childChange.getPropertyChanges().put("MomCurrentInventory", data.getMomNumber());
                childChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
                AssociationInfo hwAss = new AssociationInfo();
                hwAss.setValue("MomGoodsAllocation", data.getMomGoodsAllocation());
                childChange.getPropertyChanges().put("MomGoodsAllocation", hwAss);
                AssociationInfo kqAss = new AssociationInfo();
                kqAss.setValue("MomReservoirArea", data.getMomReservoirArea());
                childChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                childChange.getPropertyChanges().put("MomlnOrOutBoundTime", saveRKDataMainEntity.getMomDocumentTime() == null ?
                        new Date() :
                        Date.from(LocalDate.parse(saveRKDataMainEntity.getMomDocumentTime(), OUTPUT_FORMATTER)
                                .atStartOfDay()  // 补充默认时间（00:00:00）
                                .atZone(ZoneId.systemDefault())
                                .toInstant()));
                childChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                String sql = getMomMaterialIdSql(data.getMomPartList());
                Object momMaterialId = getBqlExecuter().executeScalar(sql);
                childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());
                childChange.getPropertyChanges().put("MomBJGUID", saveRKDataMainEntity.getMomBJGUID());
                childChange.getPropertyChanges().put("MomBBID", data.getBbId());
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                ljcrkLcp.modify(mainChange);
                IEntityData bbData = BBLcp.retrieve(data.getBbId()).getData();
                String momUserInfo = (String) bbData.getValue("MomCKUserInfo");
                ModifyChangeDetail detail = new ModifyChangeDetail(bbData.getID());
                detail.getPropertyChanges().put("MomCKUserInfo", momUserInfo == null ? String.format(res, data.getMomNumber()) : momUserInfo + String.format(res, data.getMomNumber()));
                detail.getPropertyChanges().put("CurrentInventory", new BigDecimal(bbData.getValue("CurrentInventory").toString()).subtract(data.getMomNumber()));
                BBLcp.modify(detail);
            }
            BBLcp.save();
            ljcrkLcp.save();
            tran.commit();
            return Result.OK("出库成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("出库失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 保存借用数据
     *
     * @param saveJYDataMainEntity@return
     */
    @Override
    public JSONObject saveJYData(SaveJYDataMainEntity saveJYDataMainEntity) {
        JSONObject resJson = new JSONObject();
        resJson.put("info", "借用成功!");
        resJson.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        if (saveJYDataMainEntity == null) {
            resJson.put("info", "借用数据不能为空!");
            resJson.put("status", 500);
            return resJson;
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp jchhLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.LJJCHHJLMETAID.getMetaId());
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String jyBjInfo = saveJYDataMainEntity.getMomJYJobNumber() + "," + saveJYDataMainEntity.getMomJYPartDrawingNo();
            String userName = new CommonMethods().getUserNameById(saveJYDataMainEntity.getEmployeeId());
            String res = userName + (saveJYDataMainEntity.getMomDocumentTime() == null || saveJYDataMainEntity.getMomDocumentTime().isEmpty() ? new Date().toInstant()
                    .atZone(ZoneId.systemDefault())  // 转换为系统默认时区的日期时间
                    .toLocalDate()                   // 提取日期部分
                    .format(OUTPUT_FORMATTER) : saveJYDataMainEntity.getMomDocumentTime()) + "【%s】;";
            String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
            boolean b = !StringConvertUtil.isEmpty(defaultCJInfo) && defaultCJInfo.contains(EntityIdEnum.WORK_SHOP_ID_106.getMetaId());
            for (SaveJYDataChildEntity data : saveJYDataMainEntity.getChildList()) {
                //判断借用的部件下是否有符合条件的零件
                String checkComponentSql = checkComponentSql(saveJYDataMainEntity.getMomJYSSBJGUID(),
                        data.getComponentName(), data.getComponentDrawing(),
                        data.getMrl(), data.getPlmGuiGe(), b
                );
                Object o = getBqlExecuter().executeScalar(checkComponentSql);
                if (o == null) {
                    throw new Exception(saveJYDataMainEntity.getMomJYJobNumber() + "," + saveJYDataMainEntity.getMomJYPartDrawingNo() + "下没有相同零件，请检查后再操作！");
                }
                IEntityData mainData = jchhLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                AssociationInfo ckAss = new AssociationInfo();
                ckAss.setValue("MomWarehouseId", saveJYDataMainEntity.getMomWarehouseId());
                mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
                AssociationInfo scglAss = new AssociationInfo();
                scglAss.setValue("MomJCProductionPlanID", saveJYDataMainEntity.getMomJCProductionPlan());
                mainChange.getPropertyChanges().put("MomJCProductionPlanID", scglAss);
                AssociationInfo scgljyAss = new AssociationInfo();
                scgljyAss.setValue("MomJRProductionPlanID", saveJYDataMainEntity.getMomJYProductionPlan());
                mainChange.getPropertyChanges().put("MomJRProductionPlanID", scgljyAss);
                mainChange.getPropertyChanges().put("MomJCJobNumber", saveJYDataMainEntity.getMomJCJobNumber());
                mainChange.getPropertyChanges().put("MomJRJobNumber", saveJYDataMainEntity.getMomJYJobNumber());
                mainChange.getPropertyChanges().put("MomJCPartNo", saveJYDataMainEntity.getMomJCPartDrawingNo());
                mainChange.getPropertyChanges().put("MomJRPartNo", saveJYDataMainEntity.getMomJYPartDrawingNo());
                AssociationInfo bbAss = new AssociationInfo();
                bbAss.setValue("MomOldBBID", saveJYDataMainEntity.getMomOldBBID());
                mainChange.getPropertyChanges().put("MomOldBBID", bbAss);
                AssociationInfo ljqdAss = new AssociationInfo();
                ljqdAss.setValue("MomPartList", data.getMomPartList());
                mainChange.getPropertyChanges().put("MomPartList", ljqdAss);
                mainChange.getPropertyChanges().put("MomJCNumber", data.getMomNumber());
                mainChange.getPropertyChanges().put("MomReturnNumber", data.getMomNumber());
                mainChange.getPropertyChanges().put("MomJCTime",
                        saveJYDataMainEntity.getMomDocumentTime() == null ?
                                new Date() :
                                Date.from(LocalDate.parse(saveJYDataMainEntity.getMomDocumentTime(), OUTPUT_FORMATTER)
                                        .atStartOfDay()  // 补充默认时间（00:00:00）
                                        .atZone(ZoneId.systemDefault())
                                        .toInstant())
                );
                AssociationInfo ryAss = new AssociationInfo();
                ryAss.setValue("MomHandledBy", userId);
                mainChange.getPropertyChanges().put("MomHandledBy", ryAss);
                AssociationInfo employeeAss = new AssociationInfo();
                employeeAss.setValue("MomRecipient", saveJYDataMainEntity.getEmployeeId());
                mainChange.getPropertyChanges().put("MomRecipient", employeeAss);
                AssociationInfo bzAss = new AssociationInfo();
                bzAss.setValue("MomTeamId", saveJYDataMainEntity.getMomTeamId());
                mainChange.getPropertyChanges().put("MomTeamId", bzAss);
                IEntityData oldBBData = BBLcp.retrieve(saveJYDataMainEntity.getMomOldBBID()).getData();
                String momBorrowInfo = (String) oldBBData.getValue("MomBorrowInfo");
                BigDecimal currentInventory = new BigDecimal(oldBBData.getValue("CurrentInventory").toString());
                ModifyChangeDetail oldBBChange = new ModifyChangeDetail(saveJYDataMainEntity.getMomOldBBID());
                oldBBChange.getPropertyChanges().put("CurrentInventory", currentInventory.subtract(data.getMomNumber()));
                String momUserInfo = (String) oldBBData.getValue("MomUserInfo");
                oldBBChange.getPropertyChanges().put("MomUserInfo", momUserInfo == null ? String.format(res, data.getMomNumber()) : momUserInfo + String.format(res, data.getMomNumber()));
                oldBBChange.getPropertyChanges().put("MomBorrowInfo", momBorrowInfo == null ? jyBjInfo : (momBorrowInfo.contains(jyBjInfo) ? momBorrowInfo : momBorrowInfo + jyBjInfo));
                BBLcp.modify(oldBBChange);
                String queryBBDataSql = queryBBDataSql(saveJYDataMainEntity.getMomWarehouseId(), saveJYDataMainEntity.getMomJYProductionPlan(), data.getMomPartList(), data.getKqID(), data.getHwID(), null);
                List<DynamicResultRow> BBDatas = getBqlExecuter().executeSelectStatement(queryBBDataSql);
                if (!CollectionUtil.isEmpty(BBDatas)) {
                    DynamicResultRow dynamicResultRow = BBDatas.get(0);
                    Object ID = dynamicResultRow.get("ID");
                    Object CurrentInventory = dynamicResultRow.get("CurrentInventory");
                    ModifyChangeDetail BBMainChange = new ModifyChangeDetail(ID.toString());
                    BBMainChange.getPropertyChanges().put("CurrentInventory", data.getMomNumber().add(new BigDecimal(CurrentInventory.toString())));
                    BBLcp.modify(BBMainChange);
                    AssociationInfo bbNewAss = new AssociationInfo();
                    bbNewAss.setValue("MomNewBBID", ID);
                    mainChange.getPropertyChanges().put("MomNewBBID", bbNewAss);
                } else {
                    IEntityData newBBData = BBLcp.retrieveDefault();
                    ModifyChangeDetail BBMainChange = new ModifyChangeDetail(newBBData.getID());
                    //仓库id
                    AssociationInfo WarehouseIdAssociationInfo = new AssociationInfo();
                    WarehouseIdAssociationInfo.setValue("MomWarehouseId", saveJYDataMainEntity.getMomWarehouseId());
                    BBMainChange.getPropertyChanges().put("MomWarehouseId", WarehouseIdAssociationInfo);
                    //生产计划id
                    AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                    ProductionPlanAssociationInfo.setValue("MomProductionPlan", saveJYDataMainEntity.getMomJYProductionPlan());
                    BBMainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                    //零件清单实体
                    AssociationInfo PartListAssociationInfo = new AssociationInfo();
                    PartListAssociationInfo.setValue("MomPartList", data.getMomPartList());
                    BBMainChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                    //库区
                    AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                    ReservoirAreaAssociationInfo.setValue("MomReservoirArea", data.getKqID());
                    BBMainChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                    //货位
                    AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                    GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", data.getHwID());
                    BBMainChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                    BBMainChange.getPropertyChanges().put("MomJobNumber", saveJYDataMainEntity.getMomJYJobNumber());
                    BBMainChange.getPropertyChanges().put("MomPartDrawingNo", saveJYDataMainEntity.getMomJYPartDrawingNo());
                    BBMainChange.getPropertyChanges().put("MomBJGUID", data.getMomBJGUID());
                    BBMainChange.getPropertyChanges().put("MomMaterialId", data.getMomMaterialId());
                    BBMainChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                    //当前库存
                    BBMainChange.getPropertyChanges().put("CurrentInventory", data.getMomNumber());
                    BBLcp.modify(BBMainChange);
                    AssociationInfo bbNewAss = new AssociationInfo();
                    bbNewAss.setValue("MomNewBBID", newBBData.getID());
                    mainChange.getPropertyChanges().put("MomNewBBID", bbNewAss);
                }
                jchhLcp.modify(mainChange);
                jchhLcp.save();
                BBLcp.save();
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            resJson.put("info", "借用失败：" + e.getMessage());
            resJson.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return resJson;
    }

    @Override
    public Result<?> saveRKData106(List<SaveRKDataMainEntity> rkDataMainEntityList) {
        if (rkDataMainEntityList == null || rkDataMainEntityList.isEmpty()) {
            return Result.error("入库参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp ljcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJCRKMETAID.getMetaId());
            IStandardLcp BBLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.BBMETAID.getMetaId());
            CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            for (SaveRKDataMainEntity saveRKDataMainEntity : rkDataMainEntityList) {
                IEntityData mainDate = ljcrkLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainDate.getID());
                String momCode = codeRuleBEAssignService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_IN_FIELD, mainDate, DEFAULT_IN_CODE_RULE_ID);
                mainChange.getPropertyChanges().put(DEFAULT_IN_FIELD, momCode);
                mainChange.getPropertyChanges().put("MomManufacturers", saveRKDataMainEntity.getMomManufacturers());
                mainChange.getPropertyChanges().put("MomDocumentType", "0");
                mainChange.getPropertyChanges().put("MomDocumentState", "0");
                mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
                AssociationInfo ckAss = new AssociationInfo();
                ckAss.setValue("MomWarehouseId", saveRKDataMainEntity.getMomWarehouseId());
                mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
                AssociationInfo employeeAss = new AssociationInfo();
                employeeAss.setValue("MomHandledBy", saveRKDataMainEntity.getEmployeeId());
                mainChange.getPropertyChanges().put("MomHandledBy", employeeAss);
                AssociationInfo scglAss = new AssociationInfo();
                scglAss.setValue("MomProductionPlan", saveRKDataMainEntity.getMomProductionPlan());
                mainChange.getPropertyChanges().put("MomProductionPlan", scglAss);
                mainChange.getPropertyChanges().put("MomNotes", saveRKDataMainEntity.getMomNotes());
                BigDecimal sum = saveRKDataMainEntity.getChildList()
                        .stream()
                        .map(SaveRKDataChildEntity::getMomNumber)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);
                mainChange.getPropertyChanges().put("MomTotalNumber", sum);
                AssociationInfo bzAss = new AssociationInfo();
                bzAss.setValue("MomTeamId", saveRKDataMainEntity.getMomTeamId());
                mainChange.getPropertyChanges().put("MomTeamId", bzAss);
                mainChange.getPropertyChanges().put("MomJobNumber", saveRKDataMainEntity.getMomJobNumber());
                mainChange.getPropertyChanges().put("MomPartDrawingNo", saveRKDataMainEntity.getMomPartDrawingNo());
                ArrayList<String> nodeCodes = new ArrayList<>();
                nodeCodes.add("DGMOMLJCRKMXSYM");
                ArrayList<String> list = new ArrayList<>();
                list.add(mainDate.getID());
                for (SaveRKDataChildEntity data : saveRKDataMainEntity.getChildList()) {
                    IEntityData childData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    AssociationInfo ljqdAss = new AssociationInfo();
                    ljqdAss.setValue("MomPartList", data.getMomPartList());
                    childChange.getPropertyChanges().put("MomPartList", ljqdAss);
                    childChange.getPropertyChanges().put("MomCurrentInventory", data.getMomNumber());
                    childChange.getPropertyChanges().put("MomNumber", data.getMomNumber());
                    AssociationInfo hwAss = new AssociationInfo();
                    hwAss.setValue("MomGoodsAllocation", data.getMomGoodsAllocation());
                    childChange.getPropertyChanges().put("MomGoodsAllocation", hwAss);
                    AssociationInfo kqAss = new AssociationInfo();
                    kqAss.setValue("MomReservoirArea", data.getMomReservoirArea());
                    childChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                    childChange.getPropertyChanges().put("MomlnOrOutBoundTime", saveRKDataMainEntity.getMomDocumentTime() == null ? new Date() : Date.from(LocalDateTime.parse(saveRKDataMainEntity.getMomDocumentTime(), FORMATTER)
                            .atZone(ZoneId.systemDefault()).toInstant()));
                    childChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                    String materialSql = getMomMaterialIdSql(data.getMomPartList());
                    Object momMaterialId = getBqlExecuter().executeScalar(materialSql);
                    childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());
                    childChange.getPropertyChanges().put("MomBJGUID", saveRKDataMainEntity.getMomBJGUID());
                    String updateInventorySql =
                            " UPDATE DGMOMPTDGMOMGLSYMLJCRKBB\n" +
                                    "SET CURRENTINVENTORY            = NVL(CURRENTINVENTORY, 0) + " + data.getMomNumber() + ",\n" +
                                    "    MOMCREATEEDIT_LASTCHANGEDBY = '" + CAFContext.current.getCurrentSession().getUserId() + "',\n" +
                                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                                    "WHERE MOMWAREHOUSEID = '" + saveRKDataMainEntity.getMomWarehouseId() + "'\n" +
                                    "  AND MOMRESERVOIRAREA = '" + data.getMomReservoirArea() + "'\n" +
                                    "  AND MOMGOODSALLOCATION = '" + data.getMomGoodsAllocation() + "'\n" +
                                    "  AND MOMPRODUCTIONPLAN = '" + saveRKDataMainEntity.getMomProductionPlan() + "'\n" +
                                    "  AND MOMPARTLIST = '" + data.getMomPartList() + "'\n" +
                                    "  AND MOMBOXNO IS NULL ";
                    int updateCount = getBqlExecuter().executeBqlStatement(updateInventorySql);
                    if (updateCount > 0) {
                        String queryIdSql = queryBBIdSql(saveRKDataMainEntity.getMomWarehouseId(), saveRKDataMainEntity.getMomProductionPlan(), data.getMomPartList(),
                                data.getMomReservoirArea(), data.getMomGoodsAllocation(), null);
                        Object bbId = getBqlExecuter().executeScalar(queryIdSql);
                        childChange.getPropertyChanges().put("MomBBID", bbId);
                    } else {
                        try {
                            IEntityData newBBData = BBLcp.retrieveDefault();
                            ModifyChangeDetail BBMainChange = new ModifyChangeDetail(newBBData.getID());
                            // 仓库
                            AssociationInfo WarehouseIdAssociationInfo = new AssociationInfo();
                            WarehouseIdAssociationInfo.setValue("MomWarehouseId", saveRKDataMainEntity.getMomWarehouseId());
                            BBMainChange.getPropertyChanges().put("MomWarehouseId", WarehouseIdAssociationInfo);
                            // 生产计划
                            AssociationInfo ProductionPlanAssociationInfo = new AssociationInfo();
                            ProductionPlanAssociationInfo.setValue("MomProductionPlan", saveRKDataMainEntity.getMomProductionPlan());
                            BBMainChange.getPropertyChanges().put("MomProductionPlan", ProductionPlanAssociationInfo);
                            // 零件清单
                            AssociationInfo PartListAssociationInfo = new AssociationInfo();
                            PartListAssociationInfo.setValue("MomPartList", data.getMomPartList());
                            BBMainChange.getPropertyChanges().put("MomPartList", PartListAssociationInfo);
                            // 库区
                            AssociationInfo ReservoirAreaAssociationInfo = new AssociationInfo();
                            ReservoirAreaAssociationInfo.setValue("MomReservoirArea", data.getMomReservoirArea());
                            BBMainChange.getPropertyChanges().put("MomReservoirArea", ReservoirAreaAssociationInfo);
                            // 货位
                            AssociationInfo GoodsAllocationAssociationInfo = new AssociationInfo();
                            GoodsAllocationAssociationInfo.setValue("MomGoodsAllocation", data.getMomGoodsAllocation());
                            BBMainChange.getPropertyChanges().put("MomGoodsAllocation", GoodsAllocationAssociationInfo);
                            BBMainChange.getPropertyChanges().put("MomJobNumber", saveRKDataMainEntity.getMomJobNumber());
                            BBMainChange.getPropertyChanges().put("MomPartDrawingNo", saveRKDataMainEntity.getMomPartDrawingNo());
                            BBMainChange.getPropertyChanges().put("MomBJGUID", saveRKDataMainEntity.getMomBJGUID());
                            BBMainChange.getPropertyChanges().put("MomMaterialId", momMaterialId);
                            BBMainChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                            // 当前库存
                            BBMainChange.getPropertyChanges().put("CurrentInventory", data.getMomNumber());
                            BBMainChange.getPropertyChanges().put("MomManufacturers", saveRKDataMainEntity.getMomManufacturers());
                            BBLcp.modify(BBMainChange);
                            BBLcp.save();
                            childChange.getPropertyChanges().put("MomBBID", newBBData.getID());
                        } catch (Exception e) {
                            int retryCount = getBqlExecuter().executeBqlStatement(updateInventorySql);
                            if (retryCount <= 0) {
                                throw e;
                            }
                            String queryIdSql = queryBBIdSql(saveRKDataMainEntity.getMomWarehouseId(), saveRKDataMainEntity.getMomProductionPlan(), data.getMomPartList(),
                                    data.getMomReservoirArea(), data.getMomGoodsAllocation(), null);
                            Object bbId = getBqlExecuter().executeScalar(queryIdSql);
                            childChange.getPropertyChanges().put("MomBBID", bbId);
                        }
                    }
                    mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                }
                ljcrkLcp.modify(mainChange);
                ljcrkLcp.save();
                BBLcp.save();
            }
            return Result.OK("入库成功！");
        });
    }


    /**
     * 查询库存ID
     */
    private String queryBBIdSql(String momWarehouseId, String momProductionPlan, String momPartList,
                                String momReservoirArea, String momGoodsAllocation, String momBoxNo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID ");
        sb.append(" FROM DGMOMPTDGMOMGLSYMLJCRKBB ");
        sb.append(" WHERE MOMWAREHOUSEID = '" + momWarehouseId + "' ");
        sb.append("   AND MOMRESERVOIRAREA = '" + momReservoirArea + "' ");
        sb.append("   AND MOMGOODSALLOCATION = '" + momGoodsAllocation + "' ");
        sb.append("   AND MOMPRODUCTIONPLAN = '" + momProductionPlan + "' ");
        sb.append("   AND MOMPARTLIST = '" + momPartList + "' ");

        if (momBoxNo == null) {
            sb.append(" AND MOMBOXNO IS NULL ");
        } else {
            sb.append(" AND MOMBOXNO = '" + momBoxNo + "' ");
        }

        return sb.toString();
    }

    @Override
    public Result<?> getComponent201(ComponentQuery query) {
        if (StringConvertUtil.isEmpty(query.getMomJobNumber()) || StringConvertUtil.isEmpty(query.getMomPartsDrawingNumber())) {
            return Result.error("工号/部件号/零件图号参数不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            String sql = getComponentSql(query, EntityIdEnum.WORK_SHOP_ID_201.getMetaId());
            List<PartCompDataVo> resultList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<PartCompDataVo>() {
            });
            return Result.OK(resultList, "查询成功");

        });
    }

    private String getComponentSql(ComponentQuery query, String cjId) {
        return " with scgl_data as (select ID,\n" +
                "                          MOMJOBNUMBER,\n" +
                "                          MOMPARTSDRAWINGNAME,\n" +
                "                          MOMPARTSDRAWINGNUMBER,\n" +
                "                          MOMPROJECTNAME,\n" +
                "                          SSBJID,\n" +
                "                          MOMWORKSHOPLD\n" +
                "                   from DGMOMPTDGMOMGLCLFSCGL\n" +
                "                   where HASDELETED = '0'\n" +
//                "                     and MOMWORKSHOPLD = '" + cjId + "'\n" +
                "                     and MOMJOBNUMBER = '" + query.getMomJobNumber() + "'\n" +
                "                     and MOMPARTSDRAWINGNUMBER = '" + query.getMomPartsDrawingNumber() + "'),\n" +
                "     part_comp_datas as (select s.ID                    partOrderId,\n" +
                "                                s.MOMJOBNUMBER          momJobNumber,\n" +
                "                                s.MOMPARTSDRAWINGNAME   momPartsDrawingName,\n" +
                "                                s.MOMPARTSDRAWINGNUMBER momPartsDrawingNumber,\n" +
                "                                s.MOMPROJECTNAME        projectName,\n" +
                "                                q.DRAWING               momPartDrawingNumber,\n" +
                "                                q.COMPNAME              momPartName,\n" +
                "                                q.SEQNO                 momPartNumber,\n" +
                "                                q.COMPCODE              componentDrawingCode,\n" +
                "                                q.ROUTELINE             momProcessRoute,\n" +
                "                                bom.id                  bomID,\n" +
                "                                bom.MOMLEVELCODE        levelCode,\n" +
                "                                q.ljlb                  orderType,\n" +
                "                                s.MOMWORKSHOPLD         momWorkshopId,\n" +
                "                                q.ID                    compId,\n" +
                "                                q.MRL                   momMaterialQuality,\n" +
                "                                q.PLMGUIGE              momSpecifications,\n" +
                "                                q.QTY                   momQty,\n" +
                "                                q.SINGLEWEIGHT          momWeight,\n" +
                "                                q.LJLB                  bomPartType,\n" +
                "                                q.SUMWEIGHT             collectWeight,\n" +
                "                                q.SJBZ                  designRemark,\n" +
                "                                ''                      designSize,\n" +
                "                                ''                      materialRemark,\n" +
                "                                ''                      materielMark,\n" +
                "                                ''                      materielName,\n" +
                "                                ''                      materielSize,\n" +
                "                                q.GYSL                  processNumber,\n" +
                "                                ''                      processPartDetailoid,\n" +
                "                                q.GYBZ                  processRemark,\n" +
                "                                q.ROUTELINE             processRoute,\n" +
                "                                l.USEMATERIALNUM,\n" +
                "                                BOM.MOMCOMPONENTID,\n" +
                "                                BOM.MOMCOMPONENTGID\n" +
                "                         from scgl_data s\n" +
                "                                  left join DGMOMPTDGFGMCOMPONENT q on s.SSBJID = q.SSBJGUID\n" +
                "                                  left join DGMOMPTMOMDGFGMPLMLJQD l on q.UDA6 = l.id\n" +
                "                                  LEFT JOIN DGMOMPTDGFGMBOM bom on q.id = bom.MOMCOMPONENTGID)\n" +
                "\n" +
                "select partOrderId,\n" +
                "       momJobNumber,\n" +
                "       momPartsDrawingName,\n" +
                "       momPartsDrawingNumber,\n" +
                "       projectName,\n" +
                "       momPartDrawingNumber,\n" +
                "       momPartName,\n" +
                "       momPartNumber,\n" +
                "       componentDrawingCode,\n" +
                "       momProcessRoute,\n" +
                "       bomID,\n" +
                "       levelCode,\n" +
                "       orderType,\n" +
                "       momWorkshopId,\n" +
                "       compId,\n" +
                "       momMaterialQuality,\n" +
                "       momSpecifications,\n" +
                "       momQty,\n" +
                "       momWeight,\n" +
                "       bomPartType,\n" +
                "       collectWeight,\n" +
                "       designRemark,\n" +
                "       designSize,\n" +
                "       materialRemark,\n" +
                "       materielMark,\n" +
                "       materielName,\n" +
                "       materielSize,\n" +
                "       processNumber,\n" +
                "       processPartDetailoid,\n" +
                "       processRemark,\n" +
                "       processRoute,\n" +
                "       useMaterialNum,\n" +
                "       MOMCOMPONENTGID,\n" +
                "       MOMCOMPONENTID\n" +
                " from part_comp_datas where 1=1 " + (StringConvertUtil.isEmpty(query.getMomPartDrawingNumber()) ? "" : " AND momPartDrawingNumber LIKE '%" + query.getMomPartDrawingNumber() + "%'");
    }

    @Override
    public Result<?> getWMSCompKC(WmsReceiptParam param) {
        return SessionUtils.executeMethod(() -> {
            JSONArray res = getWMSCompKCList(param);
            return Result.OK(res, "查询成功");
        });
    }

    private JSONArray getWMSCompKCList(WmsReceiptParam param) throws Exception {
        LogUtil.error(String.format("请求WMS库存查询接口，请求地址：%s，请求参数：%s", ApiPathConstants.GET_WMS_COMP_KC_URL, JSON.toJSONString(param)));
        String responseStr = HttpRequest.post(ApiPathConstants.GET_WMS_COMP_KC_URL)
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.ljk_201.api.GetInventoryToMom")
                .body(JSON.toJSONString(param))
                .timeout(30000)
                .execute()
                .body();
        if (StringConvertUtil.isEmpty(responseStr)) {
            throw new Exception("查询WMS零件库存接口失败：响应信息为空！");
        }
        LogUtil.error(String.format("WMS库存查询接口响应：%s", responseStr));
        JSONObject responseJson = JSON.parseObject(responseStr);
        String code = responseJson.getString("code");
        String message = responseJson.getString("message");
        if (!"200".equals(code)) {
            throw new Exception("查询WMS零件库存接口失败，code：" + code + "，信息：" + message);
        }
        return responseJson.getJSONArray("data");
    }

    @Override
    public Result<?> saveSLData201(SaveRKDataMainEntity mainData) {
        if (mainData == null || CollectionUtil.isEmpty(mainData.getChildList())) {
            return Result.error("申领参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp ljcrkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.LJCRKMETAID.getMetaId());
            CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            IEntityData mainDate = ljcrkLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainDate.getID());
            String momCode = codeRuleBEAssignService.generate(EntityIdEnum.LJCRKMETAID.getMetaId(), DEFAULT_OUT_FIELD, mainDate, DEFAULT_OUT_CODE_RULE_ID);
            Map<String, Object> handleData = handleData(mainData, momCode);
            pushSLDataToWMS(handleData);
            mainChange.getPropertyChanges().put(DEFAULT_OUT_FIELD, momCode);
            mainChange.getPropertyChanges().put("MomManufacturers", mainData.getMomManufacturers());
            mainChange.getPropertyChanges().put("MomDocumentType", "2");
            mainChange.getPropertyChanges().put("MomDocumentState", "3");
            mainChange.getPropertyChanges().put("MomDocumentTime", new Date());
            AssociationInfo ckAss = new AssociationInfo();
            ckAss.setValue("MomWarehouseId", mainData.getMomWarehouseId());
            mainChange.getPropertyChanges().put("MomWarehouseId", ckAss);
            AssociationInfo employeeAss = new AssociationInfo();
            employeeAss.setValue("MomHandledBy", mainData.getEmployeeId());
            mainChange.getPropertyChanges().put("MomHandledBy", employeeAss);
            AssociationInfo scglAss = new AssociationInfo();
            scglAss.setValue("MomProductionPlan", mainData.getMomProductionPlan());
            mainChange.getPropertyChanges().put("MomProductionPlan", scglAss);
            mainChange.getPropertyChanges().put("MomNotes", mainData.getMomNotes());
            BigDecimal sum = mainData.getChildList().stream().map(SaveRKDataChildEntity::getMomNumber).reduce(BigDecimal.ZERO, BigDecimal::add);
            mainChange.getPropertyChanges().put("MomTotalNumber", sum);
            AssociationInfo bzAss = new AssociationInfo();
            bzAss.setValue("MomTeamId", mainData.getMomTeamId());
            mainChange.getPropertyChanges().put("MomTeamId", bzAss);
            mainChange.getPropertyChanges().put("MomJobNumber", mainData.getMomJobNumber());
            mainChange.getPropertyChanges().put("MomPartDrawingNo", mainData.getMomPartDrawingNo());
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMLJCRKMXSYM");
            ArrayList<String> list = new ArrayList<>();
            list.add(mainDate.getID());
            for (SaveRKDataChildEntity data : mainData.getChildList()) {
                IEntityData childData = ljcrkLcp.retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                AssociationInfo ljqdAss = new AssociationInfo();
                ljqdAss.setValue("MomPartList", data.getMomPartList());
                childChange.getPropertyChanges().put("MomPartList", ljqdAss);
                childChange.getPropertyChanges().put("MomCurrentInventory", data.getMomNumber());
                childChange.getPropertyChanges().put("MomApplyNumber", data.getMomNumber());
                AssociationInfo hwAss = new AssociationInfo();
                hwAss.setValue("MomGoodsAllocation", data.getMomGoodsAllocation());
                childChange.getPropertyChanges().put("MomGoodsAllocation", hwAss);
                AssociationInfo kqAss = new AssociationInfo();
                kqAss.setValue("MomReservoirArea", data.getMomReservoirArea());
                childChange.getPropertyChanges().put("MomReservoirArea", kqAss);
                childChange.getPropertyChanges().put("MomlnOrOutBoundTime", new Date());
                childChange.getPropertyChanges().put("MomMaterialCode", data.getMomMaterialCode());
                String sql = getMomMaterialIdSql(data.getMomPartList());
                Object momMaterialId = getBqlExecuter().executeScalar(sql);
                childChange.getPropertyChanges().put("MomMaterialId", momMaterialId == null ? "" : momMaterialId.toString());
                childChange.getPropertyChanges().put("MomBJGUID", mainData.getMomBJGUID());
                mainChange.addChildChangeSet("DGMOMLJCRKMXSYM", childChange);
                ljcrkLcp.modify(mainChange);
            }
            ljcrkLcp.save();
            return Result.OK("申领成功！");
        });
    }

    private void pushSLDataToWMS(Map<String, Object> handleData) throws Exception {
        String responseStr = HttpRequest.post(ApiPathConstants.PUSH_SL_DATA_TO_WMS_URL)
                .header("ClientId", "com.dec.mfg.mom")
                .header("OperationCode", "com.dec.mfg.ljk_201.api.OutShippingOrderFromMom")
                .body(JSON.toJSONString(handleData))
                .execute()
                .body();
        LogUtil.error(String.format("调用WMS零件申领接口响应：{%s}", responseStr));
        if (responseStr == null || responseStr.isEmpty()) {
            throw new Exception("调用WMS零件申领接口：响应信息为空！");
        }
        JSONObject responseJson = JSON.parseObject(responseStr);
        Integer code = responseJson.getInteger("code");
        String message = responseJson.getString("message");
        Boolean data = responseJson.getBoolean("data");
        if (code == null || code != 200 || data == null || !data) {
            throw new Exception(String.format("调用WMS零件申领接口失败，code：%s，message：%s", code, message));
        }
        if (message != null && !message.trim().isEmpty()) {
            LogUtil.error(String.format("WMS返回信息：{%s}", message));
        }
    }


    private Map<String, Object> handleData(SaveRKDataMainEntity mainData, String momCode) throws Exception {
        Map<String, Object> mainMap = new HashMap<>();
        mainMap.put("documentNo", momCode);
        mainMap.put("documentType", "2");
        mainMap.put("jobNumber", mainData.getMomJobNumber());
        mainMap.put("applicant", CAFContext.current.getCurrentSession().getUserName());
        mainMap.put("partDrawingNo", mainData.getMomPartDrawingNo());
        List<Map<String, Object>> detailList = new ArrayList<>();
        List<SaveRKDataChildEntity> detailEntities = mainData.getChildList();
        for (SaveRKDataChildEntity detail : detailEntities) {
            Map<String, Object> detailMap = new HashMap<>();
            detailMap.put("compId", detail.getMomPartList());
            detailMap.put("outboundQty", detail.getMomNumber());
            detailList.add(detailMap);
        }
        mainMap.put("detailList", detailList);

        return mainMap;
    }


    private String checkComponentSql(String momJYSSBJGUID, String componentName, String componentDrawing, String mrl, String plmGuiGe, boolean b) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  ID   " +
                " FROM DGMOMPTDGFGMCOMPONENT " +
                " WHERE NOT REGEXP_LIKE(MRL, '装配件') " + (b ? "" : "  AND NOT REGEXP_LIKE(COMPNAME, '管子|钢管|内螺纹管|扁钢') ") +
                "  AND GYSL IS NOT NULL " +
                "  AND SSBJGUID = '" + momJYSSBJGUID + "'  " +
                "  AND DRAWING = '" + componentDrawing + "' " +
                "  AND COMPNAME = '" + componentName + "' " +
                "  AND MRL = '" + mrl + "' " + (StringConvertUtil.isEmpty(plmGuiGe) ? " AND PLMGUIGE  IS NULL" : " AND PLMGUIGE = '" + plmGuiGe + "'") +
                "   ");
        return sb.toString();
    }

    private String queryBBDataSql(String momWarehouseId, String momProductionPlan, String momPartList, String momReservoirArea, String momGoodsAllocation, String momBoxNo) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID, " +
                "       CURRENTINVENTORY,MomManufacturers,MomUserInfo,MomBorrowInfo " +
                "FROM DGMOMPTDGMOMGLSYMLJCRKBB " +
                "WHERE MOMWAREHOUSEID = '" + momWarehouseId + "' " +
                "  AND MOMRESERVOIRAREA = '" + momReservoirArea + "' " +
                "  AND MOMGOODSALLOCATION = '" + momGoodsAllocation + "' " +
                "  AND MOMPRODUCTIONPLAN = '" + momProductionPlan + "' " +
                "  AND MOMPARTLIST = '" + momPartList + "' ");
        if (momBoxNo == null) {
            sb.append(" AND MOMBOXNO IS NULL ");
        } else {
            sb.append(" AND MOMBOXNO = '" + momBoxNo + "' ");
        }
        return sb.toString();
    }

    private String getMomMaterialIdSql(String momPartList) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT MOMCOMPONENTID " +
                " FROM DGMOMPTDGFGMBOM " +
                " WHERE MOMDATASTATE = 0 " +
                "  AND MOMCOMPONENTGID = '" + momPartList + "' ");
        return sb.toString();
    }

    private String queryPartsInventoryManagementListSql(PartsInventoryManagementEntity partsInventoryManagement, int flag) {

        String defaultFactoryId = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        //塞选条件
        String str = "";
        if (partsInventoryManagement.getYear() != null && !"".equals(partsInventoryManagement.getYear())) {
            str = str + " AND s.MOMPLANYEAR = '" + partsInventoryManagement.getYear() + "' ";
        }
        if (partsInventoryManagement.getMonth() != null && !"".equals(partsInventoryManagement.getMonth())) {
            str = str + " AND s.MOMPLANMONTHLY IN (" + partsInventoryManagement.getMonth() + ")";
        }
        if (partsInventoryManagement.getJobNumber() != null && !"".equals(partsInventoryManagement.getJobNumber())) {
            str = str + " AND s.MOMJOBNUMBER = '" + partsInventoryManagement.getJobNumber() + "' ";
        }
        if (partsInventoryManagement.getPartDrawingNumber() != null && !"".equals(partsInventoryManagement.getPartDrawingNumber())) {
            str = str + " AND s.MOMPARTSDRAWINGNUMBER = '" + partsInventoryManagement.getPartDrawingNumber() + "' ";
        }
        if (!defaultFactoryId.contains("3192aa47-9441-44ad-b494-87a3d17d3c9a")) {
            if (partsInventoryManagement.getSsBJGUID() != null && !"".equals(partsInventoryManagement.getSsBJGUID())) {
                str = str + " AND q.SSBJGUID IN (" + partsInventoryManagement.getSsBJGUID() + ") ";
            }
        }
        if (partsInventoryManagement.getComponentDrawingNumber() != null && !"".equals(partsInventoryManagement.getComponentDrawingNumber())) {
            str = str + " AND q.DRAWING LIKE '%" + partsInventoryManagement.getComponentDrawingNumber() + "%' ";
        }
        if (partsInventoryManagement.getComponentDrawingName() != null && !"".equals(partsInventoryManagement.getComponentDrawingName())) {
            str = str + " AND q.COMPNAME LIKE '%" + partsInventoryManagement.getComponentDrawingName() + "%' ";
        }
        if (partsInventoryManagement.getMrl() != null && !"".equals(partsInventoryManagement.getMrl())) {
            str = str + " AND q.MRL LIKE '%" + partsInventoryManagement.getMrl() + "%' ";
        }
        if (partsInventoryManagement.getPlmguige() != null && !"".equals(partsInventoryManagement.getPlmguige())) {
            str = str + " AND q.PLMGUIGE LIKE '%" + partsInventoryManagement.getPlmguige() + "%' ";
        }
        if (partsInventoryManagement.getRouteLine() != null && !"".equals(partsInventoryManagement.getRouteLine())) {
            str = str + " AND q.ROUTELINE LIKE '%" + partsInventoryManagement.getRouteLine() + "%' ";
        }
        if (!partsInventoryManagement.getCompType().isEmpty()) {
            String res = "";
            for (String type : partsInventoryManagement.getCompType()) {
                if (type.equals("其他")) {
                    res = res + "AND (q.PLMNAME IS NULL AND q.COMPNAME IS NULL) ";
                } else {
                    res = res + " OR NVL(q.PLMNAME,q.COMPNAME) LIKE '%" + type + "%' ";
                }
            }
            str = str + " AND ( " + res.substring(3, res.length() - 1) + " )";
        }
        sb.append(" WITH base_data AS (\n" +
                "    SELECT\n" +
                "        q.ID,\n" +
                "        q.SEQNO,\n" +
                "        q.DRAWING,\n" +
                "        q.COMPNAME,\n" +
                "        q.COMPCODE,\n" +
                "        q.ROUTELINE,\n" +
                "        q.PLMGUIGE,\n" +
                "        q.MRL,\n" +
                "        q.JLXH,\n" +
                "        q.SINGLEWEIGHT,\n" +
                "        q.SSBJGUID,\n" +
                "        q.GYSL AS QTY,\n" +
                "        s.MOMJOBNUMBER,\n" +
                "        s.MOMPARTSDRAWINGNUMBER AS MOMPARTDRAWINGNO,\n" +
                "        s.ID AS MOMPRODUCTIONPLAN\n" +
                "    FROM DGMOMPTDGFGMCOMPONENT q\n" +
                "             LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.SSBJID = q.SSBJGUID AND s.HASDELETED = '0'\n" +
                "   WHERE 1 = 1 " +
//                (defaultFactoryId.contains(EntityIdEnum.WORK_SHOP_ID_106.getMetaId()) ? "" : " AND  NOT REGEXP_LIKE(q.MRL, '装配件')") +
                (!defaultFactoryId.contains(EntityIdEnum.WORK_SHOP_ID_103.getMetaId()) ? "" : "  AND NOT REGEXP_LIKE(q.COMPNAME, '管子|钢管|内螺纹管|扁钢') AND q.MRL is NOT NULL \n" +
                        "      AND q.MRL != '装配件'") +
                "      AND s.MOMWORKSHOPLD IN (" + defaultFactoryId + ")\n" +
                "      AND q.GYSL IS NOT NULL  " + str + " " +
                "   )," +
                " inventory_data AS (\n" +
                "         SELECT\n" +
                "             b.ID AS BBID,\n" +
                "             b.MOMPARTLIST,\n" +
                "             b.MOMJOBNUMBER,\n" +
                "             b.MOMPARTDRAWINGNO,\n" +
                "             b.CURRENTINVENTORY,\n" +
                "             b.MOMMATERIALID,\n" +
                "             b.MOMPRODUCTIONPLAN,\n" +
                "             b.MomManufacturers,\n" +
                "             b.MomBorrowInfo,\n" +
                "             b.MomUserInfo,\n" +
                "             b.MomCKUserInfo,\n" +
                "             k.ID AS KQID,\n" +
                "             k.MOMRESERVOIRAREANAME,\n" +
                "             c.ID AS CKID,\n" +
                "             c.MOMWAREHOUSENAME,\n" +
                "             h.ID AS MOMGOODSALLOCATION,\n" +
                "             h.MOMGOODSALLOCATION AS GOODSALLOCATIONNAME\n" +
                "         FROM DGMOMPTDGMOMGLSYMLJCRKBB b\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX k ON k.ID = b.MOMRESERVOIRAREA\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX c ON c.ID = b.MOMWAREHOUSEID\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON h.ID = b.MOMGOODSALLOCATION\n" +
                "         WHERE  b.MOMWAREHOUSEID = '" + partsInventoryManagement.getCkId() + "' " +
                (partsInventoryManagement.getJobNumber() == null || "".equals(partsInventoryManagement.getJobNumber()) ? "" : "AND b.MOMJOBNUMBER = '" + partsInventoryManagement.getJobNumber() + "' ") +
                (partsInventoryManagement.getId() == null || "".equals(partsInventoryManagement.getId()) ? "" : "   AND b.MOMPRODUCTIONPLAN IN (" + partsInventoryManagement.getId() + ")") +
                "     ), " +
                "   jy_number_data AS (\n" +
                "         SELECT\n" +
                "             MOMJCPRODUCTIONPLANID AS MOMPRODUCTIONPLAN,\n" +
                "             MOMPARTLIST,\n" +
                "             SUM(MOMJCNUMBER) AS JYNUMBER\n" +
                "         FROM DGMOMPTLJJYHHJL\n" +
                "         WHERE MOMJLSTATUS = '0'\n" +
                "           AND MOMWAREHOUSEID = '" + partsInventoryManagement.getCkId() + "'\n" +
                "         GROUP BY MOMJCPRODUCTIONPLANID, MOMPARTLIST\n" +
                "     ), " +
                "    total_data AS (\n" +
                "         SELECT\n" +
                "             m.MOMPARTLIST,\n" +
                "             l.MOMPRODUCTIONPLAN,\n" +
                "             SUM(m.MOMNUMBER) AS TOTAL\n" +
                "         FROM DGMOMPTDGMOMLJCRKMXSYM m\n" +
                "                  LEFT JOIN DGMOMPTDGMOMLJCRKSYM l ON m.PARENTID = l.ID\n" +
                "         WHERE m.MOMDATASTATE = 0\n" +
                "           AND m.MOMREDRUSH = 0\n" +
                "           AND l.MOMDATASTATE = 0\n" +
                "           AND l.MOMDOCUMENTTYPE = '0'\n" +
                "           AND l.MOMWAREHOUSEID = '" + partsInventoryManagement.getCkId() + "'\n" +
                "         GROUP BY m.MOMPARTLIST, l.MOMPRODUCTIONPLAN\n" +
                "     ), " +
                "     combined_data AS (\n" +
                "         SELECT\n" +
                "             a.ID,\n" +
                "             a.SEQNO,\n" +
                "             a.DRAWING,\n" +
                "             a.COMPNAME,\n" +
                "             a.COMPCODE,\n" +
                "             a.ROUTELINE,\n" +
                "             a.PLMGUIGE,\n" +
                "             a.MRL,\n" +
                "             a.SINGLEWEIGHT,\n" +
                "             a.SSBJGUID,\n" +
                "             a.QTY,  \n" +
                "             a.JLXH,\n" +
                "             a.MOMJOBNUMBER,\n" +
                "             a.MOMPARTDRAWINGNO,\n" +
                "             a.MOMPRODUCTIONPLAN,\n" +
                "             inv.BBID,\n" +
                "             inv.CURRENTINVENTORY,\n" +
                "             inv.MOMMATERIALID,\n" +
                "             inv.MomManufacturers,\n" +
                "             inv.MomBorrowInfo,\n" +
                "             inv.MomUserInfo,\n" +
                "             inv.MomCKUserInfo,\n" +
                "             inv.KQID,\n" +
                "             inv.MOMRESERVOIRAREANAME,\n" +
                "             inv.CKID,\n" +
                "             inv.MOMWAREHOUSENAME,\n" +
                "             inv.MOMGOODSALLOCATION,\n" +
                "             inv.GOODSALLOCATIONNAME,\n" +
                "             NVL(jy.JYNUMBER, 0) AS JYNUMBER\n" +
                "         FROM base_data a\n" +
                "                  LEFT JOIN inventory_data inv ON inv.MOMPRODUCTIONPLAN = a.MOMPRODUCTIONPLAN\n" +
                "             AND inv.MOMPARTLIST = a.ID\n" +
                "                  LEFT JOIN jy_number_data jy ON jy.MOMPRODUCTIONPLAN = a.MOMPRODUCTIONPLAN\n" +
                "             AND jy.MOMPARTLIST = a.ID\n" +
                "     )");
        String resStr = "";
        if (partsInventoryManagement.getIsHaveKc().equals("0")) {
            resStr = resStr + " AND NVL(cd.CURRENTINVENTORY,0) = 0 ";
        }
        if (partsInventoryManagement.getIsHaveKc().equals("1")) {
            resStr = resStr + " AND cd.CURRENTINVENTORY > 0 ";
        }
        if (partsInventoryManagement.getIsHaveJy() != null && !"".equals(partsInventoryManagement.getIsHaveJy())) {
            if (partsInventoryManagement.getIsHaveJy().equals("0")) {
                resStr = resStr + " AND cd.JYNUMBER = 0";
            }
            if (partsInventoryManagement.getIsHaveJy().equals("1")) {
                resStr = resStr + " AND cd.JYNUMBER > 0";
            }
        }
        if (defaultFactoryId.contains(EntityIdEnum.WORK_SHOP_ID_104.getMetaId())) {
            resStr = resStr + " and cd.QTY > NVL(td.TOTAL, 0) or NVL(cd.CURRENTINVENTORY, 0) > 0 ";
        }
        if (flag == 0) {
            sb.append(" SELECT\n" +
                    "    cd.ID,\n" +
                    "    cd.BBID,\n" +
                    "    cd.CKID,\n" +
                    "    cd.MOMWAREHOUSENAME,\n" +
                    "    cd.KQID,\n" +
                    "    cd.MOMRESERVOIRAREANAME,\n" +
                    "    cd.MOMJOBNUMBER,\n" +
                    "    cd.MOMPARTDRAWINGNO,\n" +
                    "    cd.MOMPRODUCTIONPLAN,\n" +
                    "    cd.SEQNO,\n" +
                    "    cd.DRAWING,\n" +
                    "    cd.COMPNAME,\n" +
                    "    cd.COMPCODE,\n" +
                    "    cd.ROUTELINE,\n" +
                    "    cd.PLMGUIGE,\n" +
                    "    cd.MRL,\n" +
                    "    cd.MomManufacturers,\n" +
                    "    cd.MomBorrowInfo,\n" +
                    "    cd.MomUserInfo,\n" +
                    "    cd.MomCKUserInfo,\n" +
                    "    cd.SINGLEWEIGHT,\n" +
                    "    cd.SSBJGUID,\n" +
                    "    cd.QTY,\n" +
                    "    NVL(cd.CURRENTINVENTORY, 0) AS CURRENTINVENTORY,\n" +
                    "    cd.GOODSALLOCATIONNAME,\n" +
                    "    cd.MOMGOODSALLOCATION,\n" +
                    "    cd.MOMMATERIALID,\n" +
                    "    cd.JYNUMBER,\n" +
                    "    NVL(td.TOTAL, 0) AS TOTAL" +
                    "   FROM combined_data cd\n" +
                    "         LEFT JOIN total_data td ON td.MOMPRODUCTIONPLAN = cd.MOMPRODUCTIONPLAN\n" +
                    "    AND td.MOMPARTLIST = cd.ID\n" +
                    " WHERE 1 = 1\n" + resStr +
                    " ORDER BY\n" +
                    "    cd.MOMJOBNUMBER,\n" +
                    "    cd.MOMPARTDRAWINGNO,\n" +
                    "    TO_NUMBER ( cd.JLXH ) ASC " +
                    " OFFSET (" + partsInventoryManagement.getCurrentPage() + " - 1) * " + partsInventoryManagement.getPageSize() + " ROWS FETCH NEXT " + partsInventoryManagement.getPageSize() + " ROWS ONLY "
            );
        }
        if (flag == 1) {
            sb.append(" SELECT COUNT(1) COUNT" +
                    "   FROM combined_data cd\n" +
                    "         LEFT JOIN total_data td ON td.MOMPRODUCTIONPLAN = cd.MOMPRODUCTIONPLAN\n" +
                    "    AND td.MOMPARTLIST = cd.ID\n" +
                    " WHERE 1 = 1\n" + resStr
            );
        }
        return sb.toString();
    }

    private String getRouteLineSql(String drawing, Object bb) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  DISTINCT ROUTELINE " +
                " FROM DGMOMPTDGFGMCOMPONENT " +
                " WHERE NOT REGEXP_LIKE(MRL, '装配件') " +
                "  AND NOT REGEXP_LIKE(COMPNAME, '管子|钢管|内螺纹管|扁钢') " +
                "  AND GYSL IS NOT NULL " +
                "  AND ROUTELINE IS NOT NULL " +
                "  AND SSBJGUID in ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + drawing + "' " +
                "  AND SSBJBB = '" + bb + "' " +
                " ) ");
        return sb.toString();
    }

    private String geComponentTypeSql(String drawing, Object bb) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT DISTINCT NVL(NVL(PLMNAME,COMPNAME),'其他') PLMNAME " +
                " FROM DGMOMPTDGFGMCOMPONENT " +
                " WHERE 1=1 " +
                " AND NOT REGEXP_LIKE(MRL, '装配件') " +
                " AND NOT REGEXP_LIKE(COMPNAME, '管子|钢管|内螺纹管|扁钢') " +
                " AND GYSL IS NOT NULL " +
                " AND SSBJGUID IN ( SELECT SSBJGUID FROM DGMOMPTDGFGMCOMPONENT WHERE DRAWING = '" + drawing + "' " +
                " AND SSBJBB = '" + bb + "' ) ");
        return sb.toString();
    }

    private String queryCheckTaskSql(QueryCheckTaskInputDao queryCheckTaskInputDao, Integer type) {
        StringBuilder sb = new StringBuilder();
        String str = "";
        if (queryCheckTaskInputDao.getRWBH() != null && !"".equals(queryCheckTaskInputDao.getRWBH())) {
            str = str + " AND pd.MOMTASKNUMBER LIKE '%" + queryCheckTaskInputDao.getRWBH() + "%' ";
        }
        if (queryCheckTaskInputDao.getCKMZ() != null && !"".equals(queryCheckTaskInputDao.getCKMZ())) {
            str = str + " AND ck.MOMWAREHOUSENAME LIKE '%" + queryCheckTaskInputDao.getCKMZ() + "%' ";
        }
        if (queryCheckTaskInputDao.getPDZT() != null && !"".equals(queryCheckTaskInputDao.getPDZT())) {
            str = str + " AND pd.MOMINVENTORYSTATUS = '" + queryCheckTaskInputDao.getPDZT() + "' ";
        }
        if (type == 1) {
            sb.append(" SELECT " +
                    "   res.PDRWID,res.RWBH,res.PDZT,res.CKID,res.CKMZ,res.PDJD,res.CZRYID,res.CZRYMC,res.SJ " +
                    " FROM " +
                    " ( " +
                    " SELECT " +
                    "   pd.ID AS PDRWID, " +
                    "   pd.MOMTASKNUMBER AS RWBH, " +
                    "   pd.MOMINVENTORYSTATUS AS PDZT, " +
                    "   pd.MOMWAREHOUSE AS CKID, " +
                    "   ck.MOMWAREHOUSENAME AS CKMZ, " +
                    "   pd.MOMINVENTORYPROGRESS AS PDJD, " +
                    "   pd.MOMEMPLOYEELD AS CZRYID, " +
                    "   users.NAME_CHS AS CZRYMC, " +
                    "   to_char( pd.MOMCREATEEDIT_CREATEDON, 'yyyy-mm-dd hh24:mi:ss' ) AS SJ, " +
                    "   ROWNUM rn  " +
                    "FROM " +
                    "   DGMOMPTDGMOMGLHQYBSBYLJPDRW pd  " +
                    "   LEFT JOIN GSPUSER users ON pd.MOMEMPLOYEELD = users.ID  " +
                    "   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON pd.MOMWAREHOUSE = ck.ID  " +
                    " WHERE " +
                    "   pd.MOMDATASTATE = '0'  " +
                    " " + str + "" +
                    "   AND ROWNUM <= (" + queryCheckTaskInputDao.getPageSize() + "  * " + queryCheckTaskInputDao.getPageNumber() + " ) " +
                    " ) res  " +
                    " WHERE " +
                    "   res.rn > ((" + queryCheckTaskInputDao.getPageSize() + " - 1) * " + queryCheckTaskInputDao.getPageNumber() + ")  " +
                    " ORDER BY res.sj DESC ");
        }
        if (type == 2) {
            sb.append(" SELECT   " +
                    "   COUNT(1) COUNT    " +
                    " FROM   " +
                    "   DGMOMPTDGMOMGLHQYBSBYLJPDRW pd    " +
                    "   LEFT JOIN GSPUSER users ON pd.MOMEMPLOYEELD = users.ID    " +
                    "   LEFT JOIN DGMOMPTDGMOMGLLJJCKGLCKXX ck ON pd.MOMWAREHOUSE = ck.ID    " +
                    " WHERE   " +
                    "   pd.MOMDATASTATE = '0' " +
                    " " + str + " ");
        }
        return sb.toString();
    }

    //获取出库列表数据
    private String getListSql(PartsOutboundQueryEntity queryEntity) {
//        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        String userId = CAFContext.current.getCurrentSession().getUserId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT res.ID,res.MOMOUTCODE,res.MOMDOCUMENTTIME,res.MOMJOBNUMBER,res.MOMPARTSDRAWINGNUMBER,res.MOMDOCUMENTSTATE,res.NAME_CHS,res.MOMTEAMNAME " +
                " FROM ( SELECT a.ID,a.MOMOUTCODE,a.MOMDOCUMENTTIME,a.MOMJOBNUMBER,a.MOMPARTSDRAWINGNUMBER,a.MOMDOCUMENTSTATE,a.NAME_CHS,a.MOMTEAMNAME, ROWNUM rn  " +
                " FROM ( SELECT " +
                " lj.ID ID, " +
                " lj.MOMOUTCODE, " +
                " TO_CHAR(lj.MOMDOCUMENTTIME,'yyyy-MM-dd') MOMDOCUMENTTIME, " +
                " lj.MomJobNumber MOMJOBNUMBER, " +
                " lj.MomPartDrawingNo MOMPARTSDRAWINGNUMBER, " +
                " lj.MOMDOCUMENTSTATE, " +
                " u.NAME_CHS, " +
                " b.MOMTEAMNAME" +
                " FROM " +
                " DGMOMPTDGMOMLJCRKSYM lj " +
//                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON b.ID = lj.MOMTEAMID " +
                " LEFT JOIN GSPUSER u ON u.ID = lj.MOMHANDLEDBY  " +
                "WHERE " +
                "  lj.MOMDATASTATE = 0 AND lj.MOMDOCUMENTTYPE = '2' " +
                "  AND lj.MOMHANDLEDBY = '" + userId + "' " +
//                "  AND scgl.MOMWORKSHOPLD IN (" + defaultCJInfo + ") " +
                " ");
        if (queryEntity.getFlag().equals("0")) {
            sb.append(" AND lj.MOMDOCUMENTSTATE = '3'");
        }
        if (queryEntity.getFlag().equals("1")) {
            sb.append(" AND lj.MOMDOCUMENTSTATE = '0'");
        }
        if (queryEntity.getMomOutCode() != null && !queryEntity.getMomOutCode().equals("")) {
            sb.append(" AND lj.MOMOUTCODE LIKE '%" + queryEntity.getMomOutCode() + "%'");
        }
        if (queryEntity.getJobNumber() != null && !queryEntity.getJobNumber().equals("")) {
            sb.append(" AND lj.MomJobNumber LIKE '%" + queryEntity.getJobNumber() + "%'");
        }
        if (queryEntity.getPartNo() != null && !queryEntity.getPartNo().equals("")) {
            sb.append(" AND lj.MomPartDrawingNo LIKE '%" + queryEntity.getPartNo() + "%'");
        }
        String startTime = queryEntity.getStartTime();
        String endTime = queryEntity.getEndTime();
        if (!startTime.equals("") && !endTime.equals("")) {
            sb.append(" AND lj.MOMDOCUMENTTIME BETWEEN TO_DATE('" + startTime + "','yyyy-MM-dd hh24:mi:ss') AND TO_DATE('" + endTime + "','yyyy-MM-dd hh24:mi:ss')");
        }
        sb.append(" ORDER BY lj.MOMDOCUMENTTIME DESC ) a WHERE 1=1");
        sb.append(" AND ROWNUM <= " + queryEntity.getPageIndex() + " * " + queryEntity.getPageSize() + " ) res " +
                " WHERE res.rn > (" + queryEntity.getPageIndex() + " - 1) * " + queryEntity.getPageSize() + "  ");
        return sb.toString();
    }

    //查看详情主表
    private String getDetailMainSql(String mainId) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " lj.ID ID, " +
                " lj.MOMOUTCODE, " +
                " TO_CHAR(lj.MOMDOCUMENTTIME,'yyyy-MM-dd') MOMDOCUMENTTIME, " +
                " scgl.MOMJOBNUMBER, " +
                " scgl.MOMPARTSDRAWINGNUMBER, " +
                " scgl.MOMPARTSDRAWINGNAME, " +
                " lj.MOMDOCUMENTSTATE, " +
                " u.NAME_CHS, " +
                " b.MOMTEAMNAME " +
                " FROM " +
                " DGMOMPTDGMOMLJCRKSYM lj " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b ON b.ID = lj.MOMTEAMID " +
                " LEFT JOIN GSPUSER u ON u.ID = lj.MOMHANDLEDBY  " +
                " WHERE " +
                "  lj.MOMDATASTATE = 0 AND lj.MOMDOCUMENTTYPE = '2' " +
                "  AND lj.ID = '" + mainId + "' ");
        return sb.toString();
    }

    //查看详情子表
    private String getDetailChildSql(String mainId) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT   " +
                " m.ID,  " +
                " c.DRAWING,  " +
                " c.COMPNAME,  " +
                " c.mrl MRL,  " +
                " c.ROUTELINE,  " +
                " m.MOMAPPLYNUMBER MOMNUMBER  " +
                " FROM DGMOMPTDGMOMLJCRKMXSYM m  " +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT c ON m.MOMPARTLIST = c.ID  " +
                " WHERE m.MOMDATASTATE = 0 AND m.PARENTID = '" + mainId + "' ");
        return sb.toString();
    }

    //根据仓库id过滤生产订单id
    private String getProductionOrderSql(String ckId) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  \n " +
                " DISTINCT b.MOMPRODUCTIONPLAN ID,  \n" +
                " g.MOMJOBNUMBER,  \n" +
                " g.MOMPARTSDRAWINGNUMBER,  \n" +
                " g.MOMPARTSDRAWINGNAME  \n" +
                " FROM DGMOMPTDGMOMGLSYMLJCRKBB b  \n" +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL g on b.MOMPRODUCTIONPLAN = g.ID  \n" +
                " WHERE b.MOMWAREHOUSEID = '" + ckId + "' \n" +
                " order by g.MOMJOBNUMBER ASC,\n" +
                "         g.MOMPARTSDRAWINGNUMBER ASC ");
        return sb.toString();
    }

    //根据工号查询部件号
    private String getPartsDrawingNumberSql(String jobNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT DISTINCT " +
                " b.MOMPRODUCTIONPLAN ID, " +
                " g.MOMJOBNUMBER, " +
                " g.MOMPARTSDRAWINGNUMBER, " +
                " g.MOMPARTSDRAWINGNAME  " +
                "FROM " +
                " DGMOMPTDGMOMGLSYMLJCRKBB b LEFT JOIN DGMOMPTDGMOMGLCLFSCGL g ON b.MOMPRODUCTIONPLAN = g.ID  " +
                "WHERE " +
                " g.MOMJOBNUMBER = '" + jobNumber + "' ");
        return sb.toString();
    }

    //根据仓库id,生产订单id过滤零件数据
    private String getProductionOrderDataSql(ComponentQueryEntity componentQueryEntity) throws ParseException {
        String str = " (SELECT " +
                "   NVL(SUM(m.MOMAPPLYNUMBER),0)  " +
                "   FROM DGMOMPTDGMOMLJCRKSYM lj " +
                "   LEFT JOIN DGMOMPTDGMOMLJCRKMXSYM m ON lj.ID = m.PARENTID " +
                "   WHERE lj.MOMDATASTATE = 0 AND m.MOMDATASTATE = 0 AND lj.MOMDOCUMENTSTATE = '3' AND (m.MOMDISTRIBUTIONSTATUS NOT IN ('1','2')  ) " +
                "   AND lj.MOMWAREHOUSEID = b.MOMWAREHOUSEID " +
                "   AND lj.MOMPRODUCTIONPLAN = b.MOMPRODUCTIONPLAN " +
                "   AND m.MOMPARTLIST = b.MOMPARTLIST) MOMAPPLYNUMBER ";
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT   " +
                " b.ID,   " +
                " b.MOMPARTLIST,   " +
                " c.COMPNAME,   " +
                " c.QTY,   " +
                " c.DRAWING,   " +
                " c.mrl MRL,   " +
                " c.PLMGUIGE PLMGUIGE,   " +
                " c.ROUTELINE,   " +
                " b.CURRENTINVENTORY , " +
                " k.MOMRESERVOIRAREANAME, " +
                " h.MOMGOODSALLOCATION, " + str + "  " +
                " FROM DGMOMPTDGMOMGLSYMLJCRKBB b    " +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT c ON b.MOMPARTLIST = c.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKQXX k ON k.ID = b.MOMRESERVOIRAREA " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLHWXX h ON h.ID = b.MOMGOODSALLOCATION  " +
                " WHERE b.CURRENTINVENTORY > 0 " +
                " AND b.MOMWAREHOUSEID = '" + componentQueryEntity.getCkId() + "'   " +
                " AND b.MOMPRODUCTIONPLAN = '" + componentQueryEntity.getProductionOrderId() + "' " +
                "");
        if (componentQueryEntity.getPartDrawingNumber() != null && !"".equals(componentQueryEntity.getPartDrawingNumber())) {
            sb.append(" AND c.DRAWING LIKE '%" + componentQueryEntity.getPartDrawingNumber() + "%'");
        }
        if (componentQueryEntity.getCompName() != null && !"".equals(componentQueryEntity.getCompName())) {
            sb.append(" AND c.COMPNAME LIKE '%" + componentQueryEntity.getCompName() + "%'");
        }
        if (componentQueryEntity.getProcessRoute() != null && !"".equals(componentQueryEntity.getProcessRoute())) {
            sb.append(" AND c.ROUTELINE LIKE '%" + componentQueryEntity.getProcessRoute() + "%'");
        }
        return sb.toString();
    }

    //获取退库列表数据
    private String getTKListBql(PartsOutboundQueryEntity queryEntity) throws ParseException {
        String userId = CAFContext.current.getCurrentSession().getUserId();
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT  lj.ID ID, ");
        if (queryEntity.getFlag().equals("0")) {
            sb.append(" lj.MOMOUTCODE, ");
        }
        if (queryEntity.getFlag().equals("1")) {
            sb.append(" lj.MOMRETURNNUMBER MOMOUTCODE, ");
        }
        sb.append(" lj.MOMDOCUMENTTIME, " +
                " scgl.MOMJOBNUMBER, " +
                " scgl.MOMPARTSDRAWINGNUMBER, " +
                " lj.MOMDOCUMENTSTATE, " +
                " u.NAME_CHS, " +
                " b.MOMTEAMNAME " +
                "FROM " +
                " DGMOMPTDGMOMLJCRKSYM lj " +
                " LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYBZGL b on b.ID = lj.MOMTEAMID " +
                " LEFT JOIN GSPUSER u ON u.ID = lj.MOMHANDLEDBY  " +
                "WHERE " +
                " lj.MOMDATASTATE = 0 " +
                " AND lj.MOMDOCUMENTSTATE = '0' " +
                " AND lj.MOMHANDLEDBY = '" + userId + "' ");

        if (queryEntity.getFlag().equals("0")) {
            sb.append(" AND lj.MOMDOCUMENTTYPE = '2'");
            if (queryEntity.getMomOutCode() != null && !queryEntity.getMomOutCode().equals("")) {
                sb.append(" AND lj.MOMOUTCODE LIKE '%" + queryEntity.getMomOutCode() + "%'");
            }
        }
        if (queryEntity.getFlag().equals("1")) {
            sb.append(" AND lj.MOMDOCUMENTTYPE = '3'");
            if (queryEntity.getMomOutCode() != null && !queryEntity.getMomOutCode().equals("")) {
                sb.append(" AND lj.MOMRETURNNUMBER LIKE '%" + queryEntity.getMomOutCode() + "%'");
            }
        }
        if (queryEntity.getJobNumber() != null && !queryEntity.getJobNumber().equals("")) {
            sb.append(" AND scgl.MOMJOBNUMBER LIKE '%" + queryEntity.getJobNumber() + "%'");
        }
        if (queryEntity.getPartNo() != null && !queryEntity.getPartNo().equals("")) {
            sb.append(" AND scgl.MOMPARTSDRAWINGNUMBER LIKE '%" + queryEntity.getPartNo() + "%'");
        }
        String startTime = queryEntity.getStartTime();
        String endTime = queryEntity.getEndTime();
        if (!startTime.equals("") && !endTime.equals("")) {
            sb.append(" AND lj.MOMDOCUMENTTIME BETWEEN TO_DATE('" + startTime + "','yyyy-MM-dd hh24:mi:ss') AND TO_DATE('" + endTime + "','yyyy-MM-dd hh24:mi:ss')");
        }
        return sb.toString();
    }

    //获取退库详情主表数据
    private String getTKDetailMainBql(String mainId, String flag) throws ParseException {
        StringBuilder sb = new StringBuilder();
        sb.append("  SELECT  lj.ID ID, ");
        if (flag.equals("0")) {
            sb.append(" lj.MOMOUTCODE, ");
        }
        if (flag.equals("1")) {
            sb.append(" lj.MOMRETURNNUMBER MOMOUTCODE, ");
        }
        sb.append("  lj.MOMDOCUMENTTIME,  " +
                "  scgl.ID PRODUCTIONORDERID,  " +
                "  scgl.MOMJOBNUMBER,  " +
                "  scgl.MOMPARTSDRAWINGNUMBER,  " +
                "  scgl.MOMPARTSDRAWINGNAME,  " +
                "  lj.MOMDOCUMENTSTATE,  " +
                "  u.NAME_CHS,  " +
                "  b.ID TEAMID,  " +
                "  b.MOMTEAMNAME  " +
                "FROM  " +
                "  DGMOMPTDGMOMLJCRKSYM lj  " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL scgl ON lj.MOMPRODUCTIONPLAN = scgl.ID  " +
                "  left join DGMOMPTDGMOMGLHQYBZGL b on b.ID = lj.MOMTEAMID  " +
                "  LEFT JOIN GSPUSER u ON u.ID = lj.MOMHANDLEDBY   " +
                "WHERE  " +
                "  lj.MOMDATASTATE = 0  " +
                "  AND lj.ID = '" + mainId + "' ");
        return sb.toString();
    }

    //获取退库详情子表数据
    private String getTKDetailChildBql(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                "  m.ID,  " +
                "  c.DRAWING,  " +
                "  c.COMPNAME,  " +
                "  c.MRL,  " +
                "  c.PLMGUIGE,  " +
                "  c.ROUTELINE,  " +
                "  m.MOMPARTLIST,  " +
                "  m.MOMNUMBER,  " +
                "  nvl(m.RETURNABLEINVENTORYQUANTITY,m.MOMNUMBER) RETURNABLEINVENTORYQUANTITY  " +
                "FROM  " +
                "  DGMOMPTDGMOMLJCRKMXSYM m  " +
                "  LEFT JOIN DGMOMPTDGFGMCOMPONENT c ON m.MOMPARTLIST = c.ID   " +
                "WHERE  " +
                "  m.MOMDATASTATE = 0   " +
                "  AND m.PARENTID = '" + mainId + "'");
        return sb.toString();
    }

    private String getLatestBBSql(String drawing) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT max(SSBJBB) SSBJBB\n" +
                "FROM DGMOMPTDGFGMCOMPONENT\n" +
                "WHERE DRAWING = '" + drawing + "' ");
        return sb.toString();
    }

}
