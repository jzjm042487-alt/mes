package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.service.impl;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto.BakingPlanChildDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto.BakingPlanMainDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.dto.GhBjhInfoDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.service.IBakingPlanService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.vo.GhBjhInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.vo.IdsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bakingPlan.vo.WLInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LcpUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.StringConvertUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 烘焙计划
 */
@Service
public class BakingPlanServiceImpl extends BaseService implements IBakingPlanService {

    @Override
    public IBqlExecuter getBqlExecuter() {
        IBqlExecuter bqlExecuter = super.getBqlExecuter();
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final String HBJH_CODE_FILED = "MomCode";
    public static final String YKRW_CODE_FILED = "MomTaskNumber";
    public static final String DEFAULT_HBJHCODE_RULE_ID = "08443bdb-3d1b-430e-9e59-5ae05725a555";
    public static final String DEFAULT_YKRWCODE_RULE_ID = "946fcf51-90c9-4c33-ac09-3cb72ce7011d";
    public static final String HBJHMX_CODES_STR = "DGMOMGLHQYHBJHMX";

    public static final List<String> HBJHMX_CODES;
    public static final List<String> YKRWMX_CODES = Collections.singletonList("DGMOMGLYKRWMX");

    static {
        List<String> nodeCodes = new ArrayList<>();
        nodeCodes.add(HBJHMX_CODES_STR);
        HBJHMX_CODES = Collections.unmodifiableList(nodeCodes);
    }

    public static final String GHANDBJH_SQL = "select ID," +
            "       MOMJOBNUMBER,\n" +
            "       MOMPARTSDRAWINGNUMBER,\n" +
            "       MOMPARTSDRAWINGNAME\n" +
            "from DGMOMPTDGMOMGLCLFSCGL\n" +
            "where HASDELETED = '0'\n" +
            "  and MOMWORKSHOPLD IN (%s) ";
    public static final String KCMXABDJCXX_SQL = "SELECT res.ID, \n" +
            "       res.KCMXID,\n" +
            "       res.MOMMATERIALCODE,\n" +
            "       res.MOMMATERIALNAME,\n" +
            "       res.MOMSPECIFICATIONS,\n" +
            "       res.MOMMARK,\n" +
            "       res.MOMUNIT,\n" +
            "       res.MOMTOTALNUMBER\n" +
            "FROM (SELECT w.ID,\n" +
            "             w.MOMMATERIALCODE,\n" +
            "             w.MOMMATERIALNAME,\n" +
            "             w.MOMSPECIFICATIONS,\n" +
            "             w.MOMMARK,\n" +
            "             w.MOMUNIT,\n" +
            "             k.MOMPHYSICALLNVENTORY,\n" +
            "             k.ID KCMXID,\n" +
            "             k.MOMWAREHOUSEID,\n" +
            "             SUM(nvl(k.MOMPHYSICALLNVENTORY, 0)) OVER ( PARTITION BY w.ID ) MOMTOTALNUMBER,\n" +
            "             ROW_NUMBER() OVER ( PARTITION BY w.ID ORDER BY w.ID )          rn\n" +
            "      FROM DGMOMPTDGMOMGLLJJCKGLJCSJWH w\n" +
            "               LEFT JOIN DGMOMPTDGMOMGLLJJCKGLKCMX k ON w.ID = k.MOMMATERIALID\n" +
            "      WHERE w.MOMDATASTATE = 0\n" +
            "        AND k.MOMDATASTATE = 0\n" +
            "        AND w.MOMMATERIALNAME NOT LIKE '%%焊丝%%'\n" +
            "        AND k.MOMPHYSICALLNVENTORY > 0\n" +
            "        AND k.MOMWAREHOUSEID = '%s') res\n" +
            "WHERE res.rn = 1\n" +
            "  AND res.MOMTOTALNUMBER > 0 ";

    @Override
    public Result<?> insert(BakingPlanMainDto bakingPlanMainDto) {
        if (bakingPlanMainDto == null) {
            return Result.error("新增烘焙计划参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp hbjhLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.HBJHMETAID.getMetaId());
            IStandardLcp ykrwLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.YKRWMETAID.getMetaId());
            CodeRuleBEAssignService codeRuleService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            String userId = CAFContext.current.getCurrentSession().getUserId();
            IEntityData mainData = hbjhLcp.retrieveDefault();
            ModifyChangeDetail mainChange = buildMainChange(bakingPlanMainDto, mainData);
            List<String> childIds = saveChildPlans(bakingPlanMainDto, mainData, hbjhLcp, mainChange);
            hbjhLcp.modify(mainChange);
            hbjhLcp.save();
            // 查询子表生成移库任务
            List<IdsVo> res = fetchChildInfos(childIds);
            if (CollectionUtils.isEmpty(res)) {
                throw new Exception(String.format("规则查询失败！,sql如下：【%s】",getBaseSql(StringConvertUtil.listConvertInString(childIds))));
            }
            handleTransferTasks(res, ykrwLcp, codeRuleService, userId);
            return Result.OK("新增成功！");
        });
    }

    /**
     * 构建主表数据
     */
    private ModifyChangeDetail buildMainChange(BakingPlanMainDto dto, IEntityData mainData) {
        ModifyChangeDetail change = new ModifyChangeDetail(mainData.getID());
        change.getPropertyChanges().put("MomEmployeeID", createAssociation("MomEmployeeID", dto.getMomEmployeeID()));
        change.getPropertyChanges().put("MomTeamGroup", createAssociation("MomTeamGroup", dto.getMomTeamGroup()));
        change.getPropertyChanges().put("MomWareHouse", createAssociation("MomWareHouse", dto.getMomWareHouse()));
        change.getPropertyChanges().put("MomTime", parseDate(dto.getMomTime()));
        change.getPropertyChanges().put("MomProductionManagement", createAssociation("MomProductionManagement", dto.getMomProductionManagement()));
        change.getPropertyChanges().put("MomNotes", dto.getMomNotes());
        change.getPropertyChanges().put("MomBakingStatus", dto.getMomBakingStatus());
        change.getPropertyChanges().put("MomClassesId", createAssociation("MomClassesId", dto.getMomClassesId()));
        change.getPropertyChanges().put("MomTemplateId", createAssociation("MomTemplateId", dto.getMomTemplateId()));
        return change;
    }

    /**
     * 通用工具
     */
    private Date parseDate(String momTime) {
        /*if (momTime == null) return new Date();
        return Date.from(LocalDateTime.parse(momTime, FORMATTER).atZone(ZoneId.systemDefault()).toInstant());*/
        if (momTime == null) {
            return new Date();
        }

        // 定义两种可能的格式
        DateTimeFormatter fullFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter dateOnlyFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        try {
            // 尝试解析完整格式（包含时间）
            LocalDateTime dateTime = LocalDateTime.parse(momTime, fullFormatter);
            return Date.from(dateTime.atZone(ZoneId.systemDefault()).toInstant());
        } catch (DateTimeParseException e) {
            try {
                // 如果失败，尝试仅解析日期部分，时间默认为00:00:00
                LocalDate date = LocalDate.parse(momTime, dateOnlyFormatter);
                return Date.from(date.atStartOfDay(ZoneId.systemDefault()).toInstant());
            } catch (DateTimeParseException ex) {
                // 如果两种格式都解析失败，返回当前时间
                return new Date();
            }
        }
    }

    /**
     * 保存子表数据
     */
    private List<String> saveChildPlans(BakingPlanMainDto dto, IEntityData mainData, IStandardLcp hbjhLcp, ModifyChangeDetail mainChange) {
        List<String> ids = new ArrayList<>();
        for (BakingPlanChildDto child : dto.getList()) {
            IEntityData childData = hbjhLcp.retrieveDefaultChild(HBJHMX_CODES, Collections.singletonList(mainData.getID()));
            ids.add(childData.getID());
            ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
            childChange.getPropertyChanges().put("MomInventory", createAssociation("MomInventory", child.getMomInventory()));
            childChange.getPropertyChanges().put("MomNotes", child.getMomNotes());
            childChange.getPropertyChanges().put("MomNumber", child.getMomNumber());
            childChange.getPropertyChanges().put("MomMaterialID", createAssociation("MomMaterialID", child.getMomMaterialID()));
            childChange.getPropertyChanges().put("MomProductionOrderId", createAssociation("MomProductionOrderId", child.getMomInventory()));
            childChange.getPropertyChanges().put("MomNetRequirement", child.getMomNetRequirement());
            mainChange.addChildChangeSet(HBJHMX_CODES_STR, childChange);
        }
        return ids;
    }

    /**
     * 查询子表信息
     */
    private List<IdsVo> fetchChildInfos(List<String> childIds) {
        String baseSql = getBaseSql(StringConvertUtil.listConvertInString(childIds));
        return getBqlExecuter().executeSelectStatement(baseSql, new BaseConvertToList<IdsVo>() {
        });
    }

    /**
     * 处理移库任务生成逻辑
     */
    private void handleTransferTasks(List<IdsVo> res, IStandardLcp ykrwLcp, CodeRuleBEAssignService codeRuleService, String userId) throws Exception {
        Map<String, List<IdsVo>> grouped = res.stream()
                .collect(Collectors.groupingBy(e -> e.getMOMWAREHOUSE() + e.getMOMCLASSESID() + e.getMOMTIME() + e.getJCSJ()));
        for (List<IdsVo> group : grouped.values()) {
            for (IdsVo vo : group) {
                processTransfer(vo, ykrwLcp, codeRuleService, userId);
            }
        }
    }

    /**
     * 单个移库任务处理
     */
    private void processTransfer(IdsVo vo, IStandardLcp ykrwLcp, CodeRuleBEAssignService codeRuleService, String userId) throws Exception {
        String ckId = vo.getMOMWAREHOUSE();
        String bcId = vo.getMOMCLASSESID();
        String momTime = vo.getMOMTIME();
        BigDecimal momStandardTemp = vo.getMOMSTANDARDBAKINGTEMP();
        BigDecimal momStandardTime = vo.getMOMSTANDARDBAKINGTIME();
        String jcsj = vo.getJCSJ();
        String momProductionOrderId = vo.getMOMPRODUCTIONORDERID();
        // 先判断是否已有移库任务
        String sql = getSql(ckId, bcId, momTime, jcsj, momProductionOrderId);
        List<IdsVo> existingTasks = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<IdsVo>() {
        });
        if (!existingTasks.isEmpty()) {
            // 已有任务 → 更新
            IdsVo task = existingTasks.get(0);
            updateExistingTask(task.getMAINID(), vo, ykrwLcp, momStandardTime, momStandardTemp, jcsj);
        } else {
            // 新建任务
            List<String> childCode = Collections.singletonList("DGMOMGLYKRWMX");
            createNewTask(vo, ykrwLcp, codeRuleService, userId, bcId, momTime, momStandardTime, momStandardTemp, jcsj, childCode);
        }
        ykrwLcp.save();
    }

    /**
     * 更新已有移库任务（合并数量或新增子表）
     */
    private void updateExistingTask(String mainId, IdsVo vo, IStandardLcp ykrwLcp, BigDecimal momStandardTime, BigDecimal momStandardTemp, String jcsj) {
        ModifyChangeDetail ykrwChange = new ModifyChangeDetail(mainId);
        String ykrwmxDataSql = getykrwmxDataSql(mainId, vo.getMOMMATERIALID(), vo.getMOMPRODUCTIONORDERID());
        List<DynamicResultRow> ykList = getBqlExecuter().executeSelectStatement(ykrwmxDataSql);
        if (!ykList.isEmpty()) {
            // 子表已存在 → 合并数量
            String childId = ykList.get(0).getValues().get(0).toString();
            BigDecimal existNum = new BigDecimal(ykList.get(0).getValues().get(1) == null ? "0" : ykList.get(0).getValues().get(1).toString());
            String existHBJHMXId = (String) ykList.get(0).getValues().get(2);
            ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
            childChange.getPropertyChanges().put("MomNumber", existNum.add(vo.getMOMNUMBER()));
            childChange.getPropertyChanges().put("MomhbjhmxId", existHBJHMXId + "," + vo.getMOMINVENTORY());
            ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
            ykrwLcp.modify(ykrwChange);
        } else {
            // 子表不存在 → 新增
            IEntityData childData = ykrwLcp.retrieveDefaultChild(YKRWMX_CODES, Collections.singletonList(mainId));
            ModifyChangeDetail childChange = buildTransferChildChange(vo, childData.getID(), momStandardTime, momStandardTemp, jcsj);
            ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
            ykrwLcp.modify(ykrwChange);
        }
    }


    /**
     * 新建移库任务（主表 + 子表）
     */
    private void createNewTask(IdsVo vo, IStandardLcp ykrwLcp, CodeRuleBEAssignService codeRuleService, String userId, String bcId, String momTime, BigDecimal momStandardTime,
                               BigDecimal momStandardTemp, String jcsj, List<String> childCode) throws Exception {
        IEntityData mainData = ykrwLcp.retrieveDefault();
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
        String momCode = codeRuleService.generate(EntityIdEnum.YKRWMETAID.getMetaId(), YKRW_CODE_FILED, mainData, DEFAULT_YKRWCODE_RULE_ID);
        mainChange.getPropertyChanges().put("MomTaskNumber", momCode);
        mainChange.getPropertyChanges().put("MomWarehouseId", createAssociation("MomWarehouseId", vo.getMOMWAREHOUSE()));
        mainChange.getPropertyChanges().put("MomGenerationMethod", "1"); // 自动生成
        mainChange.getPropertyChanges().put("MomEmployeeld", createAssociation("MomEmployeeld", userId));
        mainChange.getPropertyChanges().put("MomClassesId", createAssociation("MomClassesId", bcId));
        mainChange.getPropertyChanges().put("MomBakingTime", momStandardTime.toString());
        mainChange.getPropertyChanges().put("MomBakingTemperature", momStandardTemp.toString());
        // 任务时间
        Date taskDate = parseDate(momTime);
        mainChange.getPropertyChanges().put("MomTaskTime", taskDate);
        // 子表
        IEntityData childData = ykrwLcp.retrieveDefaultChild(childCode, Collections.singletonList(mainData.getID()));
        ModifyChangeDetail childChange = buildTransferChildChange(vo, childData.getID(), momStandardTime, momStandardTemp, jcsj);
        mainChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
        ykrwLcp.modify(mainChange);
    }

    /**
     * 构建移库任务子表数据
     */
    private ModifyChangeDetail buildTransferChildChange(IdsVo vo, String childId, BigDecimal momStandardTime, BigDecimal momStandardTemp, String jcsj) {
        ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
        childChange.getPropertyChanges().put("MomBasicData", createAssociation("MomBasicData", vo.getMOMMATERIALID()));
        childChange.getPropertyChanges().put("MomProductionOrderId", createAssociation("MomProductionOrderId", vo.getMOMPRODUCTIONORDERID()));
        childChange.getPropertyChanges().put("MomNumber", vo.getMOMNUMBER());
        childChange.getPropertyChanges().put("MomTansferTime", new Date());
        childChange.getPropertyChanges().put("MomBakingRules", jcsj);
        childChange.getPropertyChanges().put("MomhbjhmxId", vo.getMOMINVENTORY());
        return childChange;
    }

    private String getykrwmxDataSql(String mainid, String mommaterialid, String momproductionorderid) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                "  ID ,MOMNUMBER , MOMHBJHMXID " +
                "  FROM  " +
                "  DGMOMPTDGMOMGLYKRWMX   " +
                "  WHERE  " +
                "  MOMDATASTATE = 0   " +
                "  AND PARENTID = '" + mainid + "'   " +
                "  AND MOMBASICDATA = '" + mommaterialid + "'   ");
        if (momproductionorderid != null && !"".equals(momproductionorderid)) {
            sb.append("  AND MOMPRODUCTIONORDERID = '" + momproductionorderid + "' ");
        } else {
            sb.append("  AND MOMPRODUCTIONORDERID IS NULL ");
        }
        return sb.toString();
    }

    public AssociationInfo createAssociation(String propertyName, String value) {
        AssociationInfo association = new AssociationInfo();
        association.setValue(propertyName, value);
        return association;
    }

    public String getSql(String ckId, String bcId, String momTime, String jcsj, String momproductionorderid) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " t.MAINID " +
                " FROM( SELECT " +
                " m.ID CHILDID, " +
                " m.MOMPRODUCTIONORDERID," +
                " y.ID MAINID, " +
                " y.MOMWAREHOUSEID, " +
                " y.MOMCLASSESID, " +
                " TO_CHAR(y.MOMTASKTIME,'YYYY-MM-DD') MOMTIME, " +
                " m.MOMBAKINGRULES JCSJ " +
                " FROM " +
                " DGMOMPTDGMOMGLYKRWMX m  " +
                " LEFT JOIN DGMOMPTDGMOMGLYKRW y ON m.PARENTID = y.ID  " +
                " WHERE " +
                " m.MOMDATASTATE = 0  " +
                " AND y.MOMDATASTATE = 0" +
                " AND y.MOMEXECUTIONSTATUS = 0 ) t " +
                " WHERE 1=1 " +
                " AND t.MOMWAREHOUSEID = '" + ckId + "' " +
                " AND t.MOMTIME = '" + momTime + "' " +
                " AND t.MOMCLASSESID = '" + bcId + "'");
        if (jcsj != null && !"".equals(jcsj)) {
            sb.append(" AND t.JCSJ = '" + jcsj + "' ");
        }
      /*  if (momproductionorderid != null && !"".equals(momproductionorderid)) {
            sb.append(" AND t.MOMPRODUCTIONORDERID = '" + momproductionorderid + "' ");
        }*/
        return sb.toString();
    }

    public String getBaseSql(String mxIds) {
        return " SELECT " +
                " h.MOMWAREHOUSE, " +
                " m.ID MOMINVENTORY , " +
                " m.MOMPRODUCTIONORDERID , " +
                " h.MOMCLASSESID," +
                " TO_CHAR(h.MOMTIME,'YYYY-MM-DD') MOMTIME, " +
                " TO_NUMBER(nvl(m.MOMNUMBER,'0')) MOMNUMBER, " +
                " w.ID MOMMATERIALID, " +
                " NVL(w.MOMSTANDARDBAKINGTEMP,0) MOMSTANDARDBAKINGTEMP, " +
                " NVL(w.MOMSTANDARDBAKINGTIME,0) MOMSTANDARDBAKINGTIME, " +
                " to_char(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT( CONCAT( CONCAT(  " +
                " w.MOMSTANDARDBAKINGTIME, w.MOMBAKINGTIMEUPPERLIMIT ), w.MOMBAKINGTIMELOWERLIMIT ), w.MOMSTANDARDBAKINGTEMP ), " +
                " w.MOMUPPERLIMITOFBAKINGTEMP ),w.MOMLOWERLIMITOFBAKINGTEMP ),w.MOMREGULARMAXIMUMBAKINGTIMES ), " +
                " w.MOMNUCLEARPOWERMAXBAKINGTIMES ),w.MOMHDBAKINGTIMELOWERLIMIT ),w.MOMHDBAKINGTIMEUPPERLIMIT ), " +
                " w.MOMHDLOWERLIMITOFBAKINGTEMP ),w.MOMHDSTANDARDBAKINGTEMP ), " +
                " w.MOMHDSTANDARDBAKINGTIME ),w.MOMHDUPPERLIMITOFBAKINGTEMP )) JCSJ  " +
                "FROM " +
                " DGMOMPTDGMOMGLHQYHBJHMX m " +
                " LEFT JOIN DGMOMPTDGMOMGLHQYHBJH h ON m.PARENTID = h.ID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON m.MOMMATERIALID = w.ID  " +
                "WHERE " +
                " 1 = 1  " +
                " AND m.MOMDATASTATE = 0 " +
                " AND h.MOMDATASTATE = 0 " +
                " AND w.MOMDATASTATE = 0 " +
                " AND m.ID IN (" + mxIds + ")";
    }

    @Override
    public Result<?> getWLInfo(String ckId) {
        return SessionUtils.executeMethod(() -> {
            String sql = String.format(KCMXABDJCXX_SQL, ckId);
            List<WLInfoVo> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WLInfoVo>() {});
            return Result.OK(res, "查询成功！");
        });
    }

    @Override
    public Result<?> getGhBjhInfo(GhBjhInfoDto dto) {
        return SessionUtils.executeMethod(() -> {
            String factoryId = new CommonMethods().getDefaultFactoryId();
            String sql = String.format(GHANDBJH_SQL, factoryId);
            if (dto.getJobNumber() != null && !dto.getJobNumber().isEmpty()) {
                sql += " AND MOMJOBNUMBER LIKE '%" + dto.getJobNumber() + "%'";
            }
            if (dto.getPartNumBer() != null && !dto.getPartNumBer().isEmpty()) {
                sql += " AND MOMPARTSDRAWINGNUMBER LIKE '%" + dto.getPartNumBer() + "%'";
            }
            List<GhBjhInfoVo> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<GhBjhInfoVo>() {
            });
            return Result.OK(res, "查询成功！");
        });
    }
}
