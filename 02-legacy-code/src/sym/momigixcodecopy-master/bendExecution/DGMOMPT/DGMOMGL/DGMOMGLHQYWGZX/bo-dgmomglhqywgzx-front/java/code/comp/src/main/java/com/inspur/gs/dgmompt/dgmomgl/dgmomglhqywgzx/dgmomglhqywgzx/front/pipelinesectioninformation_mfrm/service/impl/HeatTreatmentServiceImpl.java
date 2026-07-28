package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.vo.CountVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.digitalTwin.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity.GetXXKDataQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.HeatTreatmentService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.micrometer.core.instrument.util.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @Author sym
 * @name HeatTreatmentServiceImpl
 * @title null.java
 * @Date 2024:03:26 19:28:16
 **/
@Service
public class HeatTreatmentServiceImpl extends BaseService implements HeatTreatmentService {

    private static final ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
    private Logger logger = LoggerFactory.getLogger(HeatTreatmentServiceImpl.class);

    private static final String DEFAULT_CODE_RULE_ID = "6849ef5d-ac61-40c1-8ef3-00a262b6daf7";
    private static final String DEFAULT_CODE_FILED = "MomFurnaceBatch";

    private static final String STATUS_REPORTED = "2";
    private static final String PROCESS_HEAT_TREATMENT = "热处理";
    private static final String MATERIAL_FORM_HEAT = "3";
    private static final String TASK_STATUS_COMPLETED = "4"; // 任务状态：已完成
    private static final String TYPE_HEAT_TREATMENT = "2";    // 类型：热处理检验报告
    private static final String TYPE_LOADING_INSPECTION = "3"; // 类型：装炉自检
    private static final String PROPERTY_MOM_QC_TASK_ID = "MomQCTaskID";
    private static final String PROPERTY_MOM_QC_TASK_ID_ZJ = "MomQCTaskIDZJ";


    private static final String RCLLCMXCODE = "DGMOMGLSYMRCLLCMXB";
    private static final String RCLLCZCBCODE = "DGMOMGLSYMRCLLCZCB";
    private static final String YDJCMXCODE = "DGMOMGLSYMYDJCBMX";
    private static final String BZBGMXCODE = "DGMOMHQYBZBGDMX";
    private static final String FORM_IS_COMPLETE_SQL = "select ID MOMQCTASKID, QCFORMTEMPLATENAME, QCFORMTEMPLATEID\n" +
            "from DGMOMPTWELDQCTASK\n" +
            "where ID in (%s)\n" +
            "  and QUALIFIED in ('0','1')";
    public static final List<String> RCLLCMX_CODES;
    public static final List<String> RCLLCZCB_CODES;
    public static final List<String> YD_CODES;
    public static final List<String> BZBG_CODES;

    static {
        List<String> nodeCodes = new ArrayList<>();
        nodeCodes.add(RCLLCMXCODE);
        RCLLCMX_CODES = Collections.unmodifiableList(nodeCodes);

        List<String> zcCodes = new ArrayList<>();
        zcCodes.add(RCLLCZCBCODE);
        RCLLCZCB_CODES = Collections.unmodifiableList(zcCodes);

        List<String> ydCodes = new ArrayList<>();
        ydCodes.add(YDJCMXCODE);
        YD_CODES = Collections.unmodifiableList(ydCodes);

        List<String> bzbgCodes = new ArrayList<>();
        bzbgCodes.add(BZBGMXCODE);
        BZBG_CODES = Collections.unmodifiableList(bzbgCodes);
    }

    /**
     * 获取热处理主列表数据
     *
     * @param heatTreatment
     * @return
     */
    @Override
    public JSONObject getHeatTreatmentMainData(HeatTreatment heatTreatment) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getHeatTreatmentMainDataSql(heatTreatment);
            List<HoleComponentMainVo> result = getBqlExecuter().executeSelectStatement(mainSql,
                    new BaseConvertToList<HoleComponentMainVo>() {
                    });
            JS.put("data", result);
        } catch (Throwable e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取热处理主列表子表数据
     *
     * @param partPlanOrderId
     * @return
     */
    @Override
    public JSONObject getHeatTreatmentMainChildData(String partPlanOrderId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        List<String> refIds = Arrays.asList(EntityIdEnum.SCGLMETAID.getMetaId(), EntityIdEnum.RCLMETAID.getMetaId(), EntityIdEnum.COMPONENTORDERMETAID.getMetaId(),
                EntityIdEnum.BATCHCOMPONENTORDERMETAID.getMetaId(), EntityIdEnum.LJQDMETAID.getMetaId());
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        try {
            String mainSql = getHeatTreatmentMainChildDataSql(partPlanOrderId);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<HoleComponentMainChildVo> result = getBqlExecuter().executeSelectStatement(mainSql, refIds,
                    new BaseConvertToList<HoleComponentMainChildVo>() {
                    });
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
     * 获取热处理主列表子表数据
     *
     * @param planDistributionDto
     * @return
     */
    @Override
    public JSONObject planDistribution(PlanDistributionDto planDistributionDto) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp dispatchDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);


            tran.commit();
        } catch (Throwable e) {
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
     * 获取热处理app主列表数据
     *
     * @param heatTreatmentApp
     * @return
     */
    @Override
    public JSONObject getHeatTreatmentAppMainData(HeatTreatmentApp heatTreatmentApp) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getHeatTreatmentAppMainDataSql(heatTreatmentApp);
            List<HeatTreatmentAppMainDto> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<HeatTreatmentAppMainDto>() {
            });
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

    private String getHeatTreatmentAppMainDataSql(HeatTreatmentApp heatTreatmentApp) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " r.ID, " +
                " s.MOMEQUIPMENTNAME, " +
                " r.MOMFURNACEBATCH, " +
                " r.MOMHEATTREATMENTMETHOD, " +
                " r.MOMHEATTREATMENTSTATUS," +
                " k.MOMNUMBERPAGE, " +
                " TO_CHAR(r.MOMHEATTREATMENTTIME, 'YYYY-MM-DD HH24:MI:SS') MOMHEATTREATMENTTIME, " +
                " TO_CHAR(r.MOMCOMPLETETIME, 'YYYY-MM-DD HH24:MI:SS') MOMCOMPLETETIME, " +
                " u.NAME_CHS USERNAME " +
                " FROM " +
                " DGMOMPTDGMOMGLSYMRCLLCB r " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMXTSJSBTZ s ON s.ID = r.MOMEQUIPMENTID " +
                " LEFT JOIN DGMOMPTDGYJYHEATTREATMENT k ON k.ID = r.MOMSTANDARDCARDID " +
                " LEFT JOIN GSPUSER u ON r.MOMEMPLOYEEID = u.ID " +
                " WHERE  " +
                "  r.MOMDATASTATE = 0 " +
                "  AND r.MOMWORKSHOPID = '" + heatTreatmentApp.getGcId() + "' ");
        if (heatTreatmentApp.getUserName() != null && !"".equals(heatTreatmentApp.getUserName())) {
            sb.append(" AND u.NAME_CHS LIKE '%" + heatTreatmentApp.getUserName() + "%' ");
        }
        if (heatTreatmentApp.getFurnaceBatch() != null && !"".equals(heatTreatmentApp.getFurnaceBatch())) {
            sb.append(" AND r.MOMFURNACEBATCH LIKE '%" + heatTreatmentApp.getFurnaceBatch() + "%' ");
        }
        if (heatTreatmentApp.getFlag() != null && !"".equals(heatTreatmentApp.getFlag())) {
            sb.append(" AND r.MOMHEATTREATMENTSTATUS IN (" + heatTreatmentApp.getFlag() + ")");
        }
        sb.append(" ORDER BY r.MOMHEATTREATMENTTIME DESC ");
        return sb.toString();
    }

    /**
     * 获取炉设备
     *
     * @return
     */
    @Override
    public JSONObject getFurnaceEquipment() {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取炉设备数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<String> refIds = Arrays.asList(EntityIdEnum.SBTZMETAID.getMetaId());
        try {
            String sql = getFurnaceEquipmentSql();
            List<FurnaceEquipmentDto> result = getBqlExecuter().executeSelectStatement(sql, refIds, new BaseConvertToList<FurnaceEquipmentDto>() {
            });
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
     * 获取热处理的线边库数据
     *
     * @return
     */
    @Override
    public JSONObject getXBKData(GetXXKDataQuery getXXKDataQuery) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getXXKDataSql(getXXKDataQuery);
            List<XBKDataDto> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<XBKDataDto>() {
            });
         /*   if (result != null && result.size() > 0) {
                XBKDataDto xbkDataDto = result.get(0);
                String orderId = xbkDataDto.getDISPATCHERORDERID();
                String str = " SELECT " +
                        "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                        "FROM DGMOMPTWELDQCTASK " +
                        "WHERE DISPATCHORDERID = '" + orderId + "' " +
                        "  AND QCTASKTYPE = '3' ";
                List<XBKDataDto> list = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<XBKDataDto>() {
                });
                if (list != null && list.size() > 0) {
                    XBKDataDto o = list.get(0);
                    xbkDataDto.setMOMQCTASKID(o.getMOMQCTASKID());
                    xbkDataDto.setQCFORMTEMPLATENAME(o.getQCFORMTEMPLATENAME());
                    xbkDataDto.setQCFORMTEMPLATEID(o.getQCFORMTEMPLATEID());
                }
            }*/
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

    private String getXXKDataSql(GetXXKDataQuery getXXKDataQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT  " +
                "  a.DISPATCHERORDERID, " +
                "  a.DISPATCHERDETAILID, " +
                "  a.ID,  " +
                "  a.MOMJOBNUMBER,  " +
                "  a.MOMPARTDRAWINGNUMBER,  " +
                "  a.MOMCOMPONENTDRAWINGNO,  " +
                "  a.MOMBATCHNO,  " +
                "  a.MOMNUMBER,  " +
                "  a.PROCESSNO,  " +
                "  a.MOMMATERIALQUALITY,  " +
                "  a.MOMSPECIFICATIONS,  " +
                "  a.MOMMATERIALFORM,   " +
                "  NVL(a.QUALIFIED,'1') QUALIFIED," +
                "  TO_CHAR( row_number() over (partition by  a.MOMJOBNUMBER,\n" +
                "       a.MOMCOMPONENTDRAWINGNO,\n" +
                "       a.MOMPARTDRAWINGNUMBER order by TO_NUMBER(REGEXP_REPLACE(a.MOMBATCHNO, '#', '')) ASC)) XH   " +
                "FROM  " +
                "  (  " +
                "SELECT  " +
                "  o.ID DISPATCHERORDERID, " +
                "  d.ID DISPATCHERDETAILID, " +
                "  x.ID,  " +
                "  o.FINISHEDNUM,  " +
                "  o.PROCESSNO,  " +
                "  x.MOMJOBNUMBER,  " +
                "  x.MOMPARTDRAWINGNUMBER,  " +
                "  x.MOMCOMPONENTDRAWINGNO,  " +
                "  x.MOMBATCHNO,  " +
                "  x.MOMNUMBER,  " +
                "  x.MOMMATERIALQUALITY,  " +
                "  x.MOMSPECIFICATIONS,  " +
                "  x.MOMMATERIALFORM,  " +
                "  x.QUALIFIED,  " +
                "  ROW_NUMBER ( ) OVER ( PARTITION BY x.ID ORDER BY x.MOMJOBNUMBER ) rn   " +
                "  FROM  " +
                "  DGMOMPTDGMOMGLSYMZZPPZ p  " +
                "  LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS w ON p.MOMSTANDARDPROCESSID = w.ID  " +
                "  LEFT JOIN DGMOMPTDISPATCHORDER o ON w.MOMPROCESSCODE = o.PROCESSNO " +
                "  LEFT JOIN DGMOMPTDISPATCHORDERDETAIL d on d.DISPATCHORDERID = o.ID " +
                "  LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON o.BATCHCOMPONENTORDERID = x.MOMBATCHPRODUCTIONORDERID   " +
                "  LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s ON s.ID = o.PARTORDERPLANID   " +
                "  WHERE 1=1 " +
                "  AND s.MOMWORKSHOPLD = '" + getXXKDataQuery.getCgId() + "'" +
                "  AND x.MOMMATERIALFORM IN ( SELECT DISTINCT ( MOMZZPFORM ) FROM DGMOMPTDGMOMGLSYMZZPPZ WHERE MOMDATASTATE = 0 AND MOMPROCESSTYPE = 0 )   " +
                "  AND p.MOMDATASTATE = 0 " +
                "  AND x.MOMDATASTATE = 0 " +
                "  AND p.MOMPROCESSTYPE = 0   " +
                "  AND x.MOMNUMBER > 0  " +
                "  AND o.PROCESSNO IN " +
                "            (SELECT DISTINCT (w.MOMPROCESSCODE) MOMPROCESSCODE FROM DGMOMPTDGMOMGLSYMZZPPZ p LEFT JOIN DGMOMPTDGYJYSTANDARDPROCESS w ON p.MOMSTANDARDPROCESSID = w.ID\n" +
                "            WHERE p.MOMDATASTATE = 0 AND p.MOMPROCESSTYPE = 0 and p.MOMFACTORYID = '" + getXXKDataQuery.getCgId() + "') ");
        if (getXXKDataQuery.getJobNumber() != null && !"".equals(getXXKDataQuery.getJobNumber())) {
            sb.append(" AND x.MOMJOBNUMBER IN (" + getXXKDataQuery.getJobNumber() + ")");
        }
        if (getXXKDataQuery.getPartNumber() != null && !"".equals(getXXKDataQuery.getPartNumber())) {
            sb.append(" AND x.MOMCOMPONENTDRAWINGNO IN (" + getXXKDataQuery.getPartNumber() + ")");
        }
        if (getXXKDataQuery.getComponentNumber() != null && !"".equals(getXXKDataQuery.getComponentNumber())) {
            sb.append(" AND x.MOMPARTDRAWINGNUMBER IN (" + getXXKDataQuery.getComponentNumber() + ")");
        }
        if (getXXKDataQuery.getLjlb() != null && !"".equals(getXXKDataQuery.getLjlb())) {
            sb.append(" AND x.MOMMATERIALFORM = '" + getXXKDataQuery.getLjlb() + "'");
        }
        if (getXXKDataQuery.getMomBatchNo() != null && !"".equals(getXXKDataQuery.getMomBatchNo())) {
            sb.append(" AND x.MOMBATCHNO LIKE '%" + getXXKDataQuery.getMomBatchNo() + "%'");
        }
        sb.append("  ) a   " +
                "WHERE  " +
                "  a.rn = 1 " +
                "  AND a.FINISHEDNUM = 0 ");
        return sb.toString();
    }

    public String getAddCheckResultSql(String levelCode) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID,MRL, SPECIFICATIONS, MOMHARDNESSTOP, MOMHARDNESSBOT, MOMHARDNESSBC, DRAWING\n" +
                " FROM (\n" +
                "         SELECT\n" +
                "             bom.ID, " +
                "             ccl.MRL AS MRL,\n" +
                "             'φ' || ccl.DIAMETER || '×' || ccl.WALLTHICK AS SPECIFICATIONS,\n" +
                "             NVL(c.MOMHARDNESSTOP, 0) AS MOMHARDNESSTOP,\n" +
                "             NVL(c.MOMHARDNESSBOT, 0) AS MOMHARDNESSBOT,\n" +
                "             NVL(y.MOMHARDNESSBC, 0) AS MOMHARDNESSBC,\n" +
                "             ccl.DRAWING,\n" +
                "             ROW_NUMBER() OVER (PARTITION BY ccl.MRL, ('φ' || ccl.DIAMETER || '×' || ccl.WALLTHICK) order by ccl.WALLTHICK) AS RN\n" +
                "         FROM DGMOMPTDGFGMBOM bom\n" +
                "                  LEFT JOIN DGMOMPTDGFGMCOMPONENT ccl ON ccl.ID = bom.MOMCOMPONENTGID\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLHQYCZGL c ON ccl.MRL = c.MOMMATERIALQUALITY OR ccl.MRL = c.MomYTHMaterial\n" +
                "                  LEFT JOIN DGMOMPTDGMOMGLSYMYDYSZ y ON y.MOMCZGLID = c.ID " +
                "         WHERE ccl.WALLTHICK IS NOT NULL\n" +
                "           AND ccl.DIAMETER IS NOT NULL\n" +
                "           AND bom.MOMLEVELCODE LIKE '" + levelCode + "%' \n" +
                "           AND c.MOMISYDCHECK = '1' " +
                "     )\n" +
                " WHERE RN = 1 ");
        return sb.toString();
    }


    @Override
    public synchronized JSONObject startHeatTreatment(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        JSONObject response = new JSONObject();
        response.put("info", "开始热处理成功!");
        response.put("status", 200);
        response.put("data", null);
        if (heatTreatmentAppMainVo == null) {
            response.put("info", "暂无热处理数据!");
            response.put("status", 500);
            return response;
        }
        List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList();
        if (CollectionUtils.isEmpty(heatTreatmentAppChildVoList)) {
            response.put("info", "明细为空!");
            response.put("status", 500);
            return response;
        }
        logger.error("炉次参数对象：{}", heatTreatmentAppMainVo);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        IStandardLcp rclLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RCLLCBMETAID.getMetaId());
        IStandardLcp ydjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.YDJCBMETAID.getMetaId());
        IStandardLcp zzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> collect1 = heatTreatmentAppChildVoList.stream()
                    .map(HeatTreatmentAppChildVo::getMomXBKId)
                    .collect(Collectors.toList());
            String inString = StringConvertUtil.listConvertInString(collect1);
            Object resCount = IsReportedXBK(inString);
            if (resCount != null && !resCount.toString().equals("0")) {
                throw new Exception("线边库已经报过工，请刷新数据再试！" + inString);
            }
            IEntityData mainData;
            if (heatTreatmentAppMainVo.getId() != null && !heatTreatmentAppMainVo.getId().equals("")) {
                mainData = rclLCLcp.retrieve(heatTreatmentAppMainVo.getId()).getData();
            } else {
                mainData = rclLCLcp.retrieveDefault();
            }
            //炉次主表数据变更集
            ModifyChangeDetail mainChange = createMainChange(mainData, heatTreatmentAppMainVo, userId);
            if (heatTreatmentAppMainVo.getId() == null || heatTreatmentAppMainVo.getId().equals("")) {
                String momCode = codeRuleBEAssignService.generate(EntityIdEnum.RCLLCBMETAID.getMetaId(), DEFAULT_CODE_FILED, mainData, DEFAULT_CODE_RULE_ID);
                mainChange.getPropertyChanges().put(DEFAULT_CODE_FILED, momCode);
            }
            processHeatTreatment(heatTreatmentAppMainVo, heatTreatmentAppChildVoList, mainData, mainChange, userId, userName, rclLCLcp, ydjcLcp, zzLcp, response);
            ydjcLcp.save();
            rclLCLcp.save();
            zzLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            response.put("info", e.getLocalizedMessage());
            response.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return response;
    }

    /**
     * 热处理炉次主表数据
     *
     * @param mainData
     * @param heatTreatmentAppMainVo
     * @param userId
     * @return
     */
    private ModifyChangeDetail createMainChange(IEntityData mainData, HeatTreatmentAppMainVo heatTreatmentAppMainVo, String userId) {
        ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
        mainChange.getPropertyChanges().put("MomHeatTreatmentMethod", heatTreatmentAppMainVo.getMomHeatTreatmentMethod());
        mainChange.getPropertyChanges().put("MomHeatTreatmentTime", new Date());
        AssociationInfo userAssociationInfo = new AssociationInfo();
        userAssociationInfo.setValue("MomEmployeeId", userId);
        mainChange.getPropertyChanges().put("MomEmployeeId", userAssociationInfo);
        AssociationInfo workShopIDAssociationInfo = new AssociationInfo();
        workShopIDAssociationInfo.setValue("MomWorkShopId", heatTreatmentAppMainVo.getGcId());
        mainChange.getPropertyChanges().put("MomWorkShopId", workShopIDAssociationInfo);
        AssociationInfo equipmentAssociationInfo = new AssociationInfo();
        equipmentAssociationInfo.setValue("MomEquipmentId", heatTreatmentAppMainVo.getMomEquipmentId());
        mainChange.getPropertyChanges().put("MomEquipmentId", equipmentAssociationInfo);
        mainChange.getPropertyChanges().put("MomStandardCardId", heatTreatmentAppMainVo.getMomCanonicalCardId());
        mainChange.getPropertyChanges().put("MomHeatTreatmentStatus", heatTreatmentAppMainVo.getMomHeatTreatmentStatus());
        return mainChange;
    }

    /**
     * @param heatTreatmentAppMainVo      参数主对象
     * @param heatTreatmentAppChildVoList 炉次明细
     * @param mainData                    炉次主表数据
     * @param mainChange                  炉次主表变更集
     * @param userId
     * @param userName
     * @param rclLCLcp
     * @param ydjcLcp
     * @param zzLcp
     * @param response
     * @throws Exception
     */
    private void processHeatTreatment(HeatTreatmentAppMainVo heatTreatmentAppMainVo, List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList,
                                      IEntityData mainData, ModifyChangeDetail mainChange, String userId, String userName,
                                      IStandardLcp rclLCLcp, IStandardLcp ydjcLcp,
                                      IStandardLcp zzLcp, JSONObject response) throws Exception {
        List<HeatTreatmentAppChildVo> collect = heatTreatmentAppChildVoList.stream().filter(e -> e.getMomDispatcherOrderId() != null && e.getMomXBKId() != null && !"".equals(e.getMomXBKId())).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(collect)) {
            List<String> orderIds = heatTreatmentAppChildVoList.stream()
                    .map(HeatTreatmentAppChildVo::getMomDispatcherOrderId)
                    .collect(Collectors.toList());
//            HeatTreatmentAppChildVo vo = collect.get(0);
//            String dispatcherOrderId = vo.getMomDispatcherOrderId();
            //装炉自检
            String str = " SELECT " +
                    "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                    "FROM DGMOMPTWELDQCTASK " +
                    "WHERE DISPATCHORDERID IN (" + StringConvertUtil.listConvertInString(orderIds) + ") " +
                    "  AND QCTASKTYPE = '3' ";
            List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<XBKDataDto>() {
            });
            //检验报告
            String str1 = " SELECT " +
                    "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                    "FROM DGMOMPTWELDQCTASK " +
                    "WHERE DISPATCHORDERID IN (" + StringConvertUtil.listConvertInString(orderIds) + ") " +
                    "  AND QCTASKTYPE = '2' ";
            List<XBKDataDto> qcList1 = getBqlExecuter().executeSelectStatement(str1, new BaseConvertToList<XBKDataDto>() {
            });
            if (CollectionUtils.isEmpty(qcList)) {
                throw new Exception("缺少装炉自检表单，无法热处理，请联系质检进行建模！");
            }
            if (CollectionUtils.isEmpty(qcList1)) {
                throw new Exception("缺少检验报告表单，无法热处理，请联系质检进行建模！");
            }
            response.put("data", qcList.get(0));
            mainChange.getPropertyChanges().put("MomQCTaskID", qcList.get(0).getMOMQCTASKID());
            mainChange.getPropertyChanges().put("MomQCTaskIDZJ", qcList1.get(0).getMOMQCTASKID());
        }
        //102逻辑
        if ("0".equals(heatTreatmentAppMainVo.getFlag())) {
            if ("2".equals(heatTreatmentAppMainVo.getMomHeatTreatmentMethod())) {
                processHeatTreatmentMethod102(heatTreatmentAppMainVo, heatTreatmentAppChildVoList, mainData, mainChange, userId, userName, rclLCLcp, ydjcLcp, zzLcp);
            } else {
                generateLCMXData(heatTreatmentAppChildVoList, mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
            }
        }
        //103逻辑
        else {
            if ("2".equals(heatTreatmentAppMainVo.getMomHeatTreatmentMethod())) {
                processHeatTreatmentMethod103(heatTreatmentAppMainVo, heatTreatmentAppChildVoList, mainData, mainChange, userId, userName, rclLCLcp, ydjcLcp, zzLcp);
            } else {
                generateLCMXData(heatTreatmentAppChildVoList, mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
            }
        }
    }

    private void processHeatTreatmentMethod103(HeatTreatmentAppMainVo heatTreatmentAppMainVo,
                                               List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList, IEntityData mainData,
                                               ModifyChangeDetail mainChange, String userId, String userName,
                                               IStandardLcp rclLCLcp, IStandardLcp ydjcLcp, IStandardLcp zzLcp) throws Exception {
        List<String> xbkids = heatTreatmentAppChildVoList.stream()
                .filter(e -> e.getMomXBKId() != null && !"".equals(e.getMomXBKId()) && e.getMomDispatcherOrderId() != null)
                .map(HeatTreatmentAppChildVo::getMomXBKId).collect(Collectors.toList());
        if (!CollectionUtils.isEmpty(xbkids)) {
            EntityFilter filter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, xbkids, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            filter.addFilterCondition(condition);
            List<IEntityData> xbkList = zzLcp.query(filter);
            if (CollectionUtils.isEmpty(xbkList) || xbkids.size() != xbkList.size()) {
                throw new Exception("未查询到线边库数据，请核对数据是否已经被删除！");
            }
            IEntityData ydMainData = ydjcLcp.retrieveDefault();
            ModifyChangeDetail ydMainChange = new ModifyChangeDetail(ydMainData.getID());
            ydMainChange.getPropertyChanges().put("MomWorkShopId", heatTreatmentAppMainVo.getGcId());
            AssociationInfo lcAssociationInfo = new AssociationInfo();
            lcAssociationInfo.setValue("MomRcllcId", mainData.getID());
            ydMainChange.getPropertyChanges().put("MomRcllcId", lcAssociationInfo);
            AssociationInfo pgrAssociationInfo = new AssociationInfo();
            pgrAssociationInfo.setValue("MomDispathcerWorker", userId);
            ydMainChange.getPropertyChanges().put("MomDispathcerWorker", pgrAssociationInfo);
            ydMainChange.getPropertyChanges().put("MomDispathcerTime", new Date());
            String ghAndPart = xbkList.stream().map(e -> e.getValue("MomJobNumber") + "-" + e.getValue("MomComponentDrawingNo"))
                    .distinct().collect(Collectors.joining(","));
            ydMainChange.getPropertyChanges().put("MomPartInfo", ghAndPart);
            for (String str : xbkids) {
                IEntityData ydData = ydjcLcp.retrieveDefaultChild(YD_CODES, Arrays.asList(ydMainData.getID()));
                ModifyChangeDetail ydChildChange = new ModifyChangeDetail(ydData.getID());
                ydChildChange.getPropertyChanges().put("MomXbkId", str);
                ydMainChange.addChildChangeSet(YDJCMXCODE, ydChildChange);
                ydjcLcp.modify(ydMainChange);
            }
        }
        generateLCMXData(heatTreatmentAppChildVoList, mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
    }

    /**
     * 102逻辑
     *
     * @param heatTreatmentAppMainVo
     * @param heatTreatmentAppChildVoList
     * @param mainData
     * @param mainChange
     * @param userId
     * @param userName
     * @param rclLCLcp
     * @param ydjcLcp
     * @param zzLcp
     */
    private void processHeatTreatmentMethod102(HeatTreatmentAppMainVo heatTreatmentAppMainVo,
                                               List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList,
                                               IEntityData mainData, ModifyChangeDetail mainChange,
                                               String userId, String userName,
                                               IStandardLcp rclLCLcp, IStandardLcp ydjcLcp, IStandardLcp zzLcp) throws Exception {
        Map<String, List<HeatTreatmentAppChildVo>> collect = heatTreatmentAppChildVoList.stream().collect(Collectors.groupingBy(e -> e.getMomJobNumber() + e.getPartNumber()));
        Set<String> strings = collect.keySet();
        int count = 0;
        for (String key : strings) {
            List<HeatTreatmentAppChildVo> heatTreatmentAppChildVos = collect.get(key);
            HeatTreatmentAppChildVo heatTreatmentAppChildVo = heatTreatmentAppChildVos.get(0);
            String getLevelCodeByXbkIdSql = new HardnessCheckServiceImpl().getLevelCodeByXbkId("'" + heatTreatmentAppChildVo.getMomXBKId() + "'");
            List<AddCheckResultVo> res = getBqlExecuter().executeSelectStatement(getLevelCodeByXbkIdSql, new BaseConvertToList<AddCheckResultVo>() {
            });
            if (CollectionUtils.isEmpty(res)) {
                throw new Exception("根据线边库Id未查询到层级码");
            }
            for (AddCheckResultVo data : res) {
                String checkResultSql = getAddCheckResultSql(data.getID());
                List<AddCheckResultVo> resultVos = getBqlExecuter().executeSelectStatement(checkResultSql, new BaseConvertToList<AddCheckResultVo>() {
                });
                if (CollectionUtils.isEmpty(resultVos)) {
                    throw new Exception("未查询到材质规格数据，无法判断是否生成硬度检查任务！");
                }
                AddCheckResultVo addCheckResultVo = resultVos.get(0);
                String mrl = addCheckResultVo.getMRL();
                String checkMrlSql = checkMrlSql(mrl, heatTreatmentAppMainVo.getGcId());
                Object o = getBqlExecuter().executeScalar(checkMrlSql);
                String s = (o == null ? "" : o.toString());
                //需要生成硬度检查任务
                if (s.equals("1") && count == 0) {
                    count += 1;
                    IEntityData ydMainData = ydjcLcp.retrieveDefault();
                    ModifyChangeDetail ydMainChange = new ModifyChangeDetail(ydMainData.getID());
                    ydMainChange.getPropertyChanges().put("MomWorkShopId", heatTreatmentAppMainVo.getGcId());
                    AssociationInfo lcAssociationInfo = new AssociationInfo();
                    lcAssociationInfo.setValue("MomRcllcId", mainData.getID());
                    ydMainChange.getPropertyChanges().put("MomRcllcId", lcAssociationInfo);
                    AssociationInfo pgrAssociationInfo = new AssociationInfo();
                    pgrAssociationInfo.setValue("MomDispathcerWorker", userId);
                    ydMainChange.getPropertyChanges().put("MomDispathcerWorker", pgrAssociationInfo);
                    ydMainChange.getPropertyChanges().put("MomDispathcerTime", new Date());
                    String ghAndPart = heatTreatmentAppChildVoList.stream().map(e -> e.getMomJobNumber() + "-" + e.getPartNumber())
                            .distinct().collect(Collectors.joining(","));
                    ydMainChange.getPropertyChanges().put("MomPartInfo", ghAndPart);
                    for (HeatTreatmentAppChildVo childVo : heatTreatmentAppChildVoList) {
                        IEntityData ydData = ydjcLcp.retrieveDefaultChild(YD_CODES, Arrays.asList(ydMainData.getID()));
                        ModifyChangeDetail ydChildChange = new ModifyChangeDetail(ydData.getID());
                        ydChildChange.getPropertyChanges().put("MomXbkId", childVo.getMomXBKId());
                        ydMainChange.addChildChangeSet(YDJCMXCODE, ydChildChange);
                        ydjcLcp.modify(ydMainChange);
                    }
                    logger.error("102生成硬度检测任务：{}", ydMainChange.getPropertyChanges());
                }
            }
            generateLCMXData(heatTreatmentAppChildVos, mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
        }
    }

    private void generateLCMXData(List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList, IEntityData mainData, ModifyChangeDetail mainChange, IStandardLcp rclLCLcp, IStandardLcp zzLcp, String userId, String userName) throws Exception {
        for (HeatTreatmentAppChildVo childVo : heatTreatmentAppChildVoList) {
            IEntityData childData = rclLCLcp.retrieveDefaultChild(RCLLCMX_CODES, Arrays.asList(mainData.getID()));
            ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
            childChange.getPropertyChanges().put("MomLayerNumber", childVo.getMomLayerNumber());
            childChange.getPropertyChanges().put("MomXBKId", childVo.getMomXBKId());
            childChange.getPropertyChanges().put("MomHeatTreatmentNum", childVo.getMomHeatTreatmentNum());
            childChange.getPropertyChanges().put("MomDispatcherOrderId", childVo.getMomDispatcherOrderId());
            childChange.getPropertyChanges().put("MomDispatcherDetailId", childVo.getMomDispatcherDetailId());
            childChange.getPropertyChanges().put("MomStyleNumber", childVo.getMomStyleNumber());
            childChange.getPropertyChanges().put("MomPosition", childVo.getMomPosition());
            childChange.getPropertyChanges().put("MomSpotCheckScreen", childVo.getMomSpotCheckScreen());
            childChange.getPropertyChanges().put("MomMaterial", childVo.getMomMaterial());
            childChange.getPropertyChanges().put("MomSpecifications", childVo.getMomSpecifications());
            childChange.getPropertyChanges().put("jobNumber", childVo.getMomJobNumber());
            childChange.getPropertyChanges().put("partNumber", childVo.getPartNumber());
            childChange.getPropertyChanges().put("compNumber", childVo.getCompNumber());
            childChange.getPropertyChanges().put("batchNo", childVo.getBatchNo());
            childChange.getPropertyChanges().put("materialForm", childVo.getMaterialForm());
            childChange.getPropertyChanges().put("isQualified", childVo.getIsQualified());
            mainChange.addChildChangeSet(RCLLCMXCODE, childChange);
            rclLCLcp.modify(mainChange);
            if (childVo.getMomXBKId() != null && !"".equals(childVo.getMomXBKId())) {
                IEntityData zzData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
                ModifyChangeDetail zzChange = new ModifyChangeDetail(childVo.getMomXBKId());
                Integer number = Integer.valueOf(childVo.getMomHeatTreatmentNum() == null ? "0" : childVo.getMomHeatTreatmentNum());
                Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber") == null ? "0" : zzData.getValue("MomNumber").toString());
                if (momNumber < 1) {
                    throw new Exception("线边库库存不足,id为：" + zzData.getID());
                }
                zzChange.getPropertyChanges().put("MomNumber", momNumber - number);
                zzLcp.modify(zzChange);
                String momBatchNo = zzData.getValue("MomBatchNo").toString();
                String sql = updateWeldQCTask(childVo.getMomDispatcherOrderId(), userId, userName, momBatchNo);
                getBqlExecuter().executeBqlStatement(sql);
            }
        }
    }

    private Object IsReportedXBK(String momXBKId) {
        String sql = " select\n" +
                "  COUNT(1) count\n" +
                "from DGMOMPTDGMOMGLSYMRCLLCMXB\n" +
                "where MOMDATASTATE = 0\n" +
                "and MOMXBKID IN (" + momXBKId + ") ";
        Object o = getBqlExecuter().executeScalar(sql);
        return o;
    }


    /**
     * 开始热处理101
     *
     * @param heatTreatmentAppMainVo
     * @return
     */
    @Override
    public synchronized JSONObject startHeatTreatment101(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "开始热处理成功!");
        JS.put("status", 200);
        JS.put("data", null);
        if (heatTreatmentAppMainVo == null) {
            JS.put("info", "暂无热处理数据!");
            JS.put("status", 500);
            return JS;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        IStandardLcp rclLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RCLLCBMETAID.getMetaId());
        IStandardLcp zzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList();
            if (CollectionUtils.isEmpty(heatTreatmentAppChildVoList)) {
                throw new Exception("明细为空！");
            }
            List<String> collect1 = heatTreatmentAppChildVoList.stream()
                    .map(HeatTreatmentAppChildVo::getMomXBKId)
                    .collect(Collectors.toList());
            String inString = StringConvertUtil.listConvertInString(collect1);
            Object resCount = IsReportedXBK(inString);
            if (resCount != null && !resCount.toString().equals("0")) {
                throw new Exception("线边库已经报过工，请刷新数据再试！" + inString);
            }
            List<String> orderIds = heatTreatmentAppChildVoList.stream()
                    .map(HeatTreatmentAppChildVo::getMomDispatcherOrderId)
                    .collect(Collectors.toList());
            String inString1 = StringConvertUtil.listConvertInString(orderIds);
            String str = " SELECT " +
                    "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                    "FROM DGMOMPTWELDQCTASK " +
                    "WHERE DISPATCHORDERID IN (" + inString1 + ") " +
                    "  AND QCTASKTYPE = '3' ";
            List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<XBKDataDto>() {
            });
            if (qcList != null && !qcList.isEmpty()) {
                JS.put("data", qcList.get(0));
            }
            String str1 = " SELECT " +
                    "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                    "FROM DGMOMPTWELDQCTASK " +
                    "WHERE DISPATCHORDERID IN (" + inString1 + ") " +
                    "  AND QCTASKTYPE = '2' ";
            List<XBKDataDto> qcList1 = getBqlExecuter().executeSelectStatement(str1, new BaseConvertToList<XBKDataDto>() {
            });
            if (CollectionUtils.isEmpty(qcList)) {
                throw new Exception("缺少装炉自检表单，无法热处理，请联系质检进行建模！");
            }
            if (CollectionUtils.isEmpty(qcList1)) {
                throw new Exception("缺少检验报告表单，无法热处理，请联系质检进行建模！");
            }
            IEntityData mainData = rclLCLcp.retrieveDefault();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
            mainChange.getPropertyChanges().put("MomHeatTreatmentMethod", heatTreatmentAppMainVo.getMomHeatTreatmentMethod());
            mainChange.getPropertyChanges().put("MomHeatTreatmentTime", new Date());
            AssociationInfo userAssociationInfo = new AssociationInfo();
            userAssociationInfo.setValue("MomEmployeeId", userId);
            mainChange.getPropertyChanges().put("MomEmployeeId", userAssociationInfo);
            AssociationInfo workShopIDAssociationInfo = new AssociationInfo();
            workShopIDAssociationInfo.setValue("MomWorkShopId", heatTreatmentAppMainVo.getGcId());
            mainChange.getPropertyChanges().put("MomWorkShopId", workShopIDAssociationInfo);
            AssociationInfo equipmentAssociationInfo = new AssociationInfo();
            equipmentAssociationInfo.setValue("MomEquipmentId", heatTreatmentAppMainVo.getMomEquipmentId());
            mainChange.getPropertyChanges().put("MomEquipmentId", equipmentAssociationInfo);
            String defaultCodeRuleId = "6849ef5d-ac61-40c1-8ef3-00a262b6daf7";
            String momCode = codeRuleBEAssignService.generate(EntityIdEnum.RCLLCBMETAID.getMetaId(), DEFAULT_CODE_FILED, mainData, defaultCodeRuleId);
            mainChange.getPropertyChanges().put(DEFAULT_CODE_FILED, momCode);
            mainChange.getPropertyChanges().put("MomHeatTreatmentStatus", "0");
            mainChange.getPropertyChanges().put("MomStandardCardId", heatTreatmentAppMainVo.getMomCanonicalCardId());
            mainChange.getPropertyChanges().put("MomQCTaskID", qcList == null || qcList.isEmpty() ? "" : qcList.get(0).getMOMQCTASKID());
            mainChange.getPropertyChanges().put("MomQCTaskIDZJ", qcList1 == null || qcList1.isEmpty() ? "" : qcList1.get(0).getMOMQCTASKID());
            for (HeatTreatmentAppChildVo childVo : heatTreatmentAppChildVoList) {
                ArrayList<String> list = new ArrayList<>();
                list.add(mainData.getID());
                IEntityData childData = rclLCLcp.retrieveDefaultChild(RCLLCMX_CODES, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                childChange.getPropertyChanges().put("MomLayerNumber", childVo.getMomLayerNumber());
                childChange.getPropertyChanges().put("MomXBKId", childVo.getMomXBKId());
                childChange.getPropertyChanges().put("MomHeatTreatmentNum", childVo.getMomHeatTreatmentNum());
                childChange.getPropertyChanges().put("MomDispatcherOrderId", childVo.getMomDispatcherOrderId());
                childChange.getPropertyChanges().put("MomDispatcherDetailId", childVo.getMomDispatcherDetailId());
                childChange.getPropertyChanges().put("MomStyleNumber", childVo.getMomStyleNumber());
                mainChange.addChildChangeSet(RCLLCMXCODE, childChange);
                rclLCLcp.modify(mainChange);
                IEntityData zzData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
                ModifyChangeDetail zzChange = new ModifyChangeDetail(childVo.getMomXBKId());
                Integer number = Integer.valueOf(childVo.getMomHeatTreatmentNum() == null ? "0" : childVo.getMomHeatTreatmentNum());
                Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber") == null ? "0" : zzData.getValue("MomNumber").toString());
                if (momNumber < 1) {
                    throw new Exception("线边库库存不足,id为：" + zzData.getID());
                }
                zzChange.getPropertyChanges().put("MomNumber", momNumber - number);
                zzLcp.modify(zzChange);
                String momBatchNo = zzData.getValue("MomBatchNo").toString();
                String sql = updateWeldQCTask(childVo.getMomDispatcherOrderId(), userId, userName, momBatchNo);
                getBqlExecuter().executeBqlStatement(sql);
            }
            zzLcp.save();
            rclLCLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    @Override
    public JSONObject startHeatTreatment201(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        JSONObject JS = new JSONObject();
        JS.put("info", "开始热处理成功!");
        JS.put("status", 200);
        JS.put("data", null);
        if (heatTreatmentAppMainVo == null) {
            JS.put("info", "暂无热处理数据!");
            JS.put("status", 500);
            return JS;
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        IStandardLcp rclLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RCLLCBMETAID.getMetaId());
        IStandardLcp zzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<HeatTreatmentAppChildVo> heatTreatmentAppChildVoList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList();
            if (CollectionUtils.isEmpty(heatTreatmentAppChildVoList)) {
                throw new Exception("明细为空！");
            }
            List<String> collect1 = heatTreatmentAppChildVoList.stream()
                    .map(HeatTreatmentAppChildVo::getMomXBKId)
                    .collect(Collectors.toList());
            String inString = StringConvertUtil.listConvertInString(collect1);
            Object resCount = IsReportedXBK(inString);
            if (resCount != null && !resCount.toString().equals("0")) {
                throw new Exception("线边库已经报过工，请刷新数据再试！" + inString);
            }
            List<String> orderIds = heatTreatmentAppChildVoList.stream()
                    .map(HeatTreatmentAppChildVo::getMomDispatcherOrderId)
                    .collect(Collectors.toList());
            String inString1 = StringConvertUtil.listConvertInString(orderIds);
            String str = " SELECT " +
                    "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                    "FROM DGMOMPTWELDQCTASK " +
                    "WHERE DISPATCHORDERID IN (" + inString1 + ") " +
                    "  AND QCTASKTYPE = '3' ";
            List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(str, new BaseConvertToList<XBKDataDto>() {
            });
            if (qcList != null && !qcList.isEmpty()) {
                JS.put("data", qcList.get(0));
            }
            String str1 = " SELECT " +
                    "ID MOMQCTASKID,QCFORMTEMPLATENAME,QCFORMTEMPLATEID " +
                    "FROM DGMOMPTWELDQCTASK " +
                    "WHERE DISPATCHORDERID IN (" + inString1 + ") " +
                    "  AND QCTASKTYPE = '2' ";
            List<XBKDataDto> qcList1 = getBqlExecuter().executeSelectStatement(str1, new BaseConvertToList<XBKDataDto>() {
            });
            if (CollectionUtils.isEmpty(qcList)) {
                throw new Exception("缺少装炉自检表单，无法热处理，请联系质检进行建模！");
            }
            if (CollectionUtils.isEmpty(qcList1)) {
                throw new Exception("缺少检验报告表单，无法热处理，请联系质检进行建模！");
            }
            IEntityData mainData;
            if (heatTreatmentAppMainVo.getId() != null) {
                mainData = rclLCLcp.retrieve(heatTreatmentAppMainVo.getId()).getData();
            } else {
                mainData = rclLCLcp.retrieveDefault();
            }
            //炉次主表数据变更集
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
            if (heatTreatmentAppMainVo.getId() == null || heatTreatmentAppMainVo.getId().equals("")) {
                String momCode = codeRuleBEAssignService.generate(EntityIdEnum.RCLLCBMETAID.getMetaId(), DEFAULT_CODE_FILED, mainData, DEFAULT_CODE_RULE_ID);
                mainChange.getPropertyChanges().put(DEFAULT_CODE_FILED, momCode);
            }
            mainChange.getPropertyChanges().put("MomHeatTreatmentMethod", heatTreatmentAppMainVo.getMomHeatTreatmentMethod());
            mainChange.getPropertyChanges().put("MomHeatTreatmentTime", new Date());
            AssociationInfo userAssociationInfo = new AssociationInfo();
            userAssociationInfo.setValue("MomEmployeeId", userId);
            mainChange.getPropertyChanges().put("MomEmployeeId", userAssociationInfo);
            AssociationInfo workShopIDAssociationInfo = new AssociationInfo();
            workShopIDAssociationInfo.setValue("MomWorkShopId", heatTreatmentAppMainVo.getGcId());
            mainChange.getPropertyChanges().put("MomWorkShopId", workShopIDAssociationInfo);
            AssociationInfo equipmentAssociationInfo = new AssociationInfo();
            equipmentAssociationInfo.setValue("MomEquipmentId", heatTreatmentAppMainVo.getMomEquipmentId());
            mainChange.getPropertyChanges().put("MomEquipmentId", equipmentAssociationInfo);
            mainChange.getPropertyChanges().put("MomHeatTreatmentStatus", "0");
            mainChange.getPropertyChanges().put("MomStandardCardId", heatTreatmentAppMainVo.getMomCanonicalCardId());
            mainChange.getPropertyChanges().put("MomQCTaskID", qcList.isEmpty() ? "" : qcList.get(0).getMOMQCTASKID());
            mainChange.getPropertyChanges().put("MomQCTaskIDZJ", qcList1.isEmpty() ? "" : qcList1.get(0).getMOMQCTASKID());
            for (HeatTreatmentAppChildVo childVo : heatTreatmentAppChildVoList) {
                ArrayList<String> list = new ArrayList<>();
                list.add(mainData.getID());
                IEntityData childData = rclLCLcp.retrieveDefaultChild(RCLLCMX_CODES, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                childChange.getPropertyChanges().put("MomLayerNumber", childVo.getMomLayerNumber());
                childChange.getPropertyChanges().put("MomXBKId", childVo.getMomXBKId());
                childChange.getPropertyChanges().put("MomHeatTreatmentNum", childVo.getMomHeatTreatmentNum());
                childChange.getPropertyChanges().put("MomDispatcherOrderId", childVo.getMomDispatcherOrderId());
                childChange.getPropertyChanges().put("MomDispatcherDetailId", childVo.getMomDispatcherDetailId());
                childChange.getPropertyChanges().put("MomStyleNumber", childVo.getMomStyleNumber());
                mainChange.addChildChangeSet(RCLLCMXCODE, childChange);
                rclLCLcp.modify(mainChange);
                IEntityData zzData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
                ModifyChangeDetail zzChange = new ModifyChangeDetail(childVo.getMomXBKId());
                Integer number = Integer.valueOf(childVo.getMomHeatTreatmentNum() == null ? "0" : childVo.getMomHeatTreatmentNum());
                Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber") == null ? "0" : zzData.getValue("MomNumber").toString());
                if (momNumber < 1) {
                    throw new Exception("线边库库存不足,id为：" + zzData.getID());
                }
                zzChange.getPropertyChanges().put("MomNumber", momNumber - number);
                zzLcp.modify(zzChange);
                String momBatchNo = zzData.getValue("MomBatchNo").toString();
                String sql = updateWeldQCTask(childVo.getMomDispatcherOrderId(), userId, userName, momBatchNo);
                getBqlExecuter().executeBqlStatement(sql);
            }
            zzLcp.save();
            rclLCLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    public String checkMrlSql(String mrl, String cjId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT NVL(MOMISYDCHECK,'0') MOMISYDCHECK " +
                " FROM DGMOMPTDGMOMGLHQYCZGL " +
                " WHERE MOMDATASTATE = 0 " +
                "  AND (MOMMATERIALQUALITY = '" + mrl + "' OR MOMYTHMATERIAL = '" + mrl + "' ) " +
                "  AND MOMWORKSHOP = '" + cjId + "'");
        return sb.toString();
    }

    /**
     * 根据部件订单ID查询管屏总数
     *
     * @param partOrderId
     * @return
     */
    private String getScreenSumByPartOrderId(String partOrderId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT SUM(ccl.GYSL) " +
                " FROM DGMOMPTDGMOMGLCLFSCGL scgl, " +
                "     DGMOMPTDGFGMCOMPONENT ccl " +
                " WHERE " +
                "        scgl.ID = '" + partOrderId + "' " +
                "  AND scgl.SSBJID = ccl.SSBJGUID " +
                "  AND ccl.COMPNAME LIKE '%管屏%' " +
//                "  AND ccl.LJLB = '管屏' " +
                "  AND ccl.GYSL != '0' ");
        return sb.toString();
    }

    /**
     * 根据工号部件号查询部件订单ID
     *
     * @param jobNumber
     * @param partNumber
     * @return
     */
    private String getPartOrderIdSql(String jobNumber, String partNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID" +
                " FROM DGMOMPTDGMOMGLCLFSCGL" +
                " WHERE MOMJOBNUMBER = '" + jobNumber + "'" +
                "  AND MOMPARTSDRAWINGNUMBER = '" + partNumber + "'" +
                "  AND HASDELETED = 0 ");
        return sb.toString();
    }

    /**
     * 获取热处理详情
     *
     * @param mainId
     * @return
     */
    @Override
    public JSONObject getHeatTreatmentAppDetailData(String mainId) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取热处理详情数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getHeatTreatmentAppDetailDataSql(mainId);
            List<HeatTreatmentAppChildDto> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<HeatTreatmentAppChildDto>() {
            });
            JS.put("data", result);
        } catch (Throwable e) {
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    /**
     * 获取热处理暂存表信息
     *
     * @param mainId
     * @return
     */
    @Override
    public Result<?> getHeatTreatmentAppDetailZCBData(String mainId) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (mainId == null || mainId.isEmpty()) {
                throw new Exception("参数不能为空！");
            }
            String sql = getHeatTreatmentAppDetailZCBDataSql(mainId);
            List<HeatTreatmentAppChildDto> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<HeatTreatmentAppChildDto>() {
            });
            return Result.OK("查询成功！", result);
        });
    }

    /**
     * 热处理完成 103  有派工单详情
     *
     * @param heatTreatmentAppChildDto
     * @return
     */
    @Override
    public synchronized JSONObject completeHeatTreatment103(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto) {
        JSONObject JS = new JSONObject();
        if (heatTreatmentAppChildDto.isEmpty()) {
            JS.put("info", "完成热处理失败!");
            JS.put("status", 500);
            return JS;
        }
        LogUtil.error("===========================103热处理报工开始========================================");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp zzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp rclLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RCLLCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            String rclMainId = heatTreatmentAppChildDto.get(0).getMAINID();
            ModifyChangeDetail rclChange = new ModifyChangeDetail(rclMainId);
            rclChange.getPropertyChanges().put("MomHeatTreatmentStatus", "1");
            rclChange.getPropertyChanges().put("MomCompleteTime", new Date());
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("MomCompleteEmployeeId", userId);
            rclChange.getPropertyChanges().put("MomCompleteEmployeeId", associationInfo);
            rclLCLcp.modify(rclChange);
            rclLCLcp.save();
            List<HeatTreatmentAppChildDto> list = heatTreatmentAppChildDto.stream().filter(e -> e.getXBKID() != null && !"".equals(e.getXBKID())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(list)) {
                //校验表单是否完工
                validateIsCompleteForm(list);
                for (HeatTreatmentAppChildDto data : list) {
                    String momDispatcherOrderId = data.getMOMDISPATCHERORDERID();
                    IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatcherOrderId).getData();
                    if (dispatcherOrderData == null) {
                        throw new Exception("派工单已撤回，无法报工！派工单id为：" + momDispatcherOrderId);
                    }
                    String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");
                    if (reportingWorker != null && !"".equals(reportingWorker)) {
                        if (!reportingWorker.contains(userName + "," + date)) {
                            reportingWorker = reportingWorker + ";" + userName + "," + date;
                        }
                    } else {
                        reportingWorker = userName + "," + date + ";";
                    }
                    String dispatcherDetailId = data.getDISPATCHERDETAILID();
                    //执行保存到派工单报工记录表=============================================================
                    IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                    ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                    //派工单明细id关联字段
                    AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                    DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatcherDetailId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                    //生产订单id关联字段
                    String batchComponentOrderId = dispatcherOrderData.getValue("batchComponentOrderId").toString();
                    AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                    PartOrderAssociationInfo.setValue("MomPartOrder", batchComponentOrderId);
                    reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                    //报工数量
                    reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", data.getMOMHEATTREATMENTNUM());
                    //报工时间
                    reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                    //派工单id关联字段
                    AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                    DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatcherOrderId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                    //新增一条报工记录明细数据
                    ArrayList<String> childCode = new ArrayList<>();
                    childCode.add("DGMOMHQYBZBGDMX");
                    ArrayList<String> mainId = new ArrayList<>();
                    mainId.add(reportWorkData.getID());
                    IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                    AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                    EmployeeAssociationInfo.setValue("MomEmployeeId", userId);
                    childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                    reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
                    reportWorkLcp.modify(reportWorkChange);
                    if (dispatcherDetailId != null && !"".equals(dispatcherDetailId)) {
                        ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatcherDetailId);
                        detailChange.getPropertyChanges().put("reportStatus", "2");
                        detailChange.getPropertyChanges().put("reportQty", new BigDecimal("1"));
                        dispatcherDetailLcp.modify(detailChange);
                    }
/*                BigDecimal reportQty = BigDecimal.valueOf(Float.parseFloat(detailData.getValue("reportQty").toString()));
                BigDecimal dispatchNumber = BigDecimal.valueOf(Float.parseFloat(detailData.getValue("dispatchNumber").toString()));
                BigDecimal sum = reportQty.add(new BigDecimal(data.getMOMHEATTREATMENTNUM()));
                detailChange.getPropertyChanges().put("reportStatus", "1");
                detailChange.getPropertyChanges().put("reportQty", sum);
                if (dispatchNumber.compareTo(sum) == 0) {
                    detailChange.getPropertyChanges().put("reportStatus", "2");
                    detailChange.getPropertyChanges().put("reportQty", new BigDecimal("1"));
                } else if (dispatchNumber.compareTo(reportQty) == 0) {
                    throw new Exception(dispatcherdetailid + "此工单已完工，不能报工！");
                } else if (dispatchNumber.compareTo(sum) == -1) {
                    throw new Exception("报工数量大于可报工数量");
                }
                dispatcherDetailLcp.modify(detailChange);
                BigDecimal qty = new BigDecimal(dispatcherOrderData.getValue("qty") == null ? "0" : dispatcherOrderData.getValue("qty").toString());
                BigDecimal finishedNum = new BigDecimal(dispatcherOrderData.getValue("finishedNum") == null ? "0" : dispatcherOrderData.getValue("finishedNum").toString());
                BigDecimal total = finishedNum.add(new BigDecimal(data.getMOMHEATTREATMENTNUM()));*/
                    ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatcherOrderId);
                    dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
/*                dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
                dispatchOrderChange.getPropertyChanges().put("finishedNum", total);
                if (qty.compareTo(total) == 0) {*/
                    dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                    dispatchOrderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
/*                } else if (qty.compareTo(finishedNum) == 0) {
                    throw new Exception("此工单已完工!");
                } else if (qty.compareTo(total) == -1) {
                    throw new Exception("报工数量大于可报工数量！");
                }*/
                    dispatcherOrderLcp.modify(dispatchOrderChange);
                    //新增在制品，形式为热处理管屏
                    IEntityData xbkOldData = zzLcp.retrieve(data.getXBKID()).getData();
                    if (xbkOldData == null) {
                        throw new Exception("未查询到线边库数据，无法报工！线边库id为：" + data.getXBKID());
                    }
                    IEntityData newData = zzLcp.retrieveDefault();
                    IEntityData xbkNewData = zzLcp.clone(xbkOldData.getID(), newData.getID(), null);
                    ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(xbkNewData.getID());
                    //热处理管屏
                    AssociationInfo EmployeeAssociationInfo1 = new AssociationInfo();
                    EmployeeAssociationInfo1.setValue("MomReportingWorkers", userId);
                    xbkNewChange.getPropertyChanges().put("MomReportingWorkers", EmployeeAssociationInfo1);
                    xbkNewChange.getPropertyChanges().put("MomExtensionForm", xbkOldData.getValue("MomExtensionForm"));
                    xbkNewChange.getPropertyChanges().put("MomMaterialQuality", xbkOldData.getValue("MomMaterialQuality"));
                    xbkNewChange.getPropertyChanges().put("MomSpecifications", xbkOldData.getValue("MomSpecifications"));
                    xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
                    xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
                    xbkNewChange.getPropertyChanges().put("MomNumber", Integer.valueOf(data.getMOMHEATTREATMENTNUM()));
                    xbkNewChange.getPropertyChanges().put("Workshopld", "ba78a506-8f9f-49d3-8632-e548746c7b56");
                    zzLcp.modify(xbkNewChange);
          /*      List<String> dispatcherOrderIds = heatTreatmentAppChildDto.stream().map(e -> e.getMOMDISPATCHERORDERID()).collect(Collectors.toList());
                String momBatchNo = xbkOldData.getValue("MomBatchNo").toString();
                String sql = updateWeldQCTask(momDispatcherOrderId, userId, userName, momBatchNo);
                getBqlExecuter().executeBqlStatement(sql);*/
                }
                reportWorkLcp.save();
                dispatcherDetailLcp.save();
                dispatcherOrderLcp.save();
                zzLcp.save();
                //根据工号部件号分组
                Map<String, List<HeatTreatmentAppChildDto>> collect = list.stream()
                        .collect(Collectors.groupingBy(e -> e.getMOMJOBNUMBER() + e.getMOMCOMPONENTDRAWINGNO(), Collectors.toList()));
                Set<String> keySet = collect.keySet();
                for (String key : keySet) {
                    List<HeatTreatmentAppChildDto> heatTreatmentAppChildDtos = collect.get(key);
                    HeatTreatmentAppChildDto data = heatTreatmentAppChildDtos.get(0);
                    String momjobnumber = data.getMOMJOBNUMBER();
                    String mompartdrawingnumber = data.getMOMCOMPONENTDRAWINGNO();
                    String sql = getDispatcherSql(momjobnumber, mompartdrawingnumber);
                    List<CountVo> result = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<CountVo>() {
                    });
                    if (!CollectionUtils.isEmpty(result)) {
                        CountVo countVo = result.get(0);
                        if (countVo.getTOTALCOUNT().compareTo(countVo.getCOUNTSPECIFICVALUE()) == 0 && countVo.getTOTALCOUNT().compareTo(BigDecimal.ZERO) > 0) {
                            //更新派工单零件订单类型 7: 备用-暂无,8: 固定焊订单,9: 对接焊任务 的状态为已完成
                            String updateSql = " update\n" +
                                    "    DGMOMPTDISPATCHORDER\n" +
                                    "set PRODUCTIONSTATUS            = '2',\n" +
                                    "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                                    "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                                    "where HASDELETED = 0\n" +
                                    "  and JOBNUMBER = '" + momjobnumber + "'\n" +
                                    "  and PARTSDRAWINGNUMBER = '" + mompartdrawingnumber + "'\n" +
                                    "  and COMPONENTTYPE in ('7', '8', '9') ";
                            getBqlExecuter().executeBqlStatement(updateSql);
                        }
                    }
                }
            }
            LogUtil.error("===========================103热处理报工结束===============================");
            tran.commit();
            JS.put("info", "完成热处理成功!");
            JS.put("status", 200);
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    private void validateIsCompleteForm(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto) throws Exception {
        List<String> ids = Stream.concat(
                        heatTreatmentAppChildDto.stream()
                                .map(HeatTreatmentAppChildDto::getMOMQCTASKID)
                                .filter(StringUtils::isNotBlank),
                        heatTreatmentAppChildDto.stream()
                                .map(HeatTreatmentAppChildDto::getMOMQCTASKIDZJ)
                                .filter(StringUtils::isNotBlank)
                )
                .distinct()
                .collect(Collectors.toList());
        if (CollectionUtils.isEmpty(ids) && ids.size() < 2) {
            throw new Exception("完成热处理失败,请回传自检和专检任务Id！");
        }
        String s = String.format(FORM_IS_COMPLETE_SQL, StringConvertUtil.listConvertInString(ids));
        List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(s, new BaseConvertToList<XBKDataDto>() {
        });
        if (CollectionUtils.isEmpty(qcList) || qcList.size() < 2) {
            throw new Exception("请填写完表单再执行完成热处理操作！");
        }
    }

    public String updateWeldQCTask(String dispatcherOrderId, String userId, String userName, String momBatchNo) {
        String resStr = " UPDATE DGMOMPTWELDQCTASK" +
                " SET DECLARANTER      = '" + userName + "'," +
                "    DECLARANTERID    = '" + userId + "'," +
                "    DECLARANTTIME    = sysdate," +
                "    DISPATCHWORKER   = '" + userName + "'," +
                "    DISPATCHWORKERID = '" + userId + "'," +
                "    ASSEMBLYBATCHNO = '" + momBatchNo + "'," +
                "    DISPATCHTIME     = sysdate," +
                "    TASKSTATUS       = '2'" +
                " WHERE DISPATCHORDERID = '" + dispatcherOrderId + "'" +
                "  AND QCTASKTYPE IN ('2','3','4','6') AND TASKSTATUS = '11' ";
        return resStr;
    }

    /**
     * 热处理完成 102 无派工单详情
     *
     * @param heatTreatmentAppChildDto
     * @return
     */
    @Override
    public synchronized JSONObject completeHeatTreatment102(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto) {
        JSONObject JS = new JSONObject();
        if (heatTreatmentAppChildDto.size() == 0) {
            JS.put("info", "完成热处理失败!");
            JS.put("status", 500);
            return JS;
        }
        LogUtil.error("===========================102热处理报工开始=======================================");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp zzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp rclLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RCLLCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            validateIsCompleteForm(heatTreatmentAppChildDto);
            String rclMainId = heatTreatmentAppChildDto.get(0).getMAINID();
            ModifyChangeDetail rclChange = new ModifyChangeDetail(rclMainId);
            rclChange.getPropertyChanges().put("MomHeatTreatmentStatus", "1");
            rclChange.getPropertyChanges().put("MomCompleteTime", new Date());
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("MomCompleteEmployeeId", userId);
            rclChange.getPropertyChanges().put("MomCompleteEmployeeId", associationInfo);
            rclLCLcp.modify(rclChange);
            rclLCLcp.save();
            for (HeatTreatmentAppChildDto data : heatTreatmentAppChildDto) {
                String momDispatcherOrderId = data.getMOMDISPATCHERORDERID();
                IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatcherOrderId).getData();
                String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");
                if (reportingWorker != null && !"".equals(reportingWorker)) {
                    if (!reportingWorker.contains(userName + "," + date)) {
                        reportingWorker = reportingWorker + ";" + userName + "," + date;
                    }
                } else {
                    reportingWorker = userName + "," + date + ";";
                }
                //执行保存到派工单报工记录表=============================================================
                IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                //生产订单id关联字段
                String batchComponentOrderId = dispatcherOrderData.getValue("batchComponentOrderId").toString();
                AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                PartOrderAssociationInfo.setValue("MomPartOrder", batchComponentOrderId);
                reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                //报工数量
                reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", data.getMOMHEATTREATMENTNUM());
                //报工时间
                reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                //派工单id关联字段
                AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatcherOrderId);
                reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                //新增一条报工记录明细数据
                ArrayList<String> childCode = new ArrayList<>();
                childCode.add("DGMOMHQYBZBGDMX");
                ArrayList<String> mainId = new ArrayList<>();
                mainId.add(reportWorkData.getID());
                IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(childCode, mainId);
                ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                EmployeeAssociationInfo.setValue("MomEmployeeId", userId);
                childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                reportWorkChange.addChildChangeSet("DGMOMHQYBZBGDMX", childChange);
                reportWorkLcp.modify(reportWorkChange);
//                BigDecimal qty = new BigDecimal(dispatcherOrderData.getValue("qty") == null ? "0" : dispatcherOrderData.getValue("qty").toString());
//                BigDecimal finishedNum = new BigDecimal(dispatcherOrderData.getValue("finishedNum") == null ? "0" : dispatcherOrderData.getValue("finishedNum").toString());
//                BigDecimal total = finishedNum.add(new BigDecimal(data.getMOMHEATTREATMENTNUM()));
                ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatcherOrderId);
                dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
//                dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
//                dispatchOrderChange.getPropertyChanges().put("finishedNum", total);
//                if (qty.compareTo(total) == 0) {
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                dispatchOrderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
//                } else if (qty.compareTo(finishedNum) == 0) {
//                    throw new Exception("此工单已完工!");
//                } else if (qty.compareTo(total) == -1) {
//                    throw new Exception("报工数量大于可报工数量！");
//                }
                dispatcherOrderLcp.modify(dispatchOrderChange);
                //新增在制品，形式为热处理管屏
                IEntityData xbkOldData = zzLcp.retrieve(data.getXBKID()).getData();
                IEntityData newData = zzLcp.retrieveDefault();
                IEntityData xbkNewData = zzLcp.clone(xbkOldData.getID(), newData.getID(), null);
                ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(xbkNewData.getID());
                //热处理管屏
                AssociationInfo EmployeeAssociationInfo1 = new AssociationInfo();
                EmployeeAssociationInfo1.setValue("MomReportingWorkers", userId);
                xbkNewChange.getPropertyChanges().put("MomReportingWorkers", EmployeeAssociationInfo1);
                xbkNewChange.getPropertyChanges().put("MomExtensionForm", xbkOldData.getValue("MomExtensionForm"));
                xbkNewChange.getPropertyChanges().put("MomMaterialQuality", xbkOldData.getValue("MomMaterialQuality"));
                xbkNewChange.getPropertyChanges().put("MomSpecifications", xbkOldData.getValue("MomSpecifications"));
                xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
                xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
                xbkNewChange.getPropertyChanges().put("MomNumber", Integer.valueOf(data.getMOMHEATTREATMENTNUM()));
                xbkNewChange.getPropertyChanges().put("Workshopld", "14720016-072c-4752-8a16-d37d1ad866af");
                zzLcp.modify(xbkNewChange);
//                List<String> dispatcherOrderIds = heatTreatmentAppChildDto.stream().map(e -> e.getMOMDISPATCHERORDERID()).collect(Collectors.toList());
               /* String momBatchNo = xbkOldData.getValue("MomBatchNo").toString();
                String sql = updateWeldQCTask(momDispatcherOrderId, userId, userName, momBatchNo);
                getBqlExecuter().executeBqlStatement(sql);*/
            }
            reportWorkLcp.save();
//            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            zzLcp.save();
            LogUtil.error("===========================102热处理报工结束==============================");
            tran.commit();
            JS.put("info", "完成热处理成功!");
            JS.put("status", 200);
        } catch (Throwable e) {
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
     * 热处理完成 101 无派工单详情
     *
     * @param heatTreatmentAppChildDto
     * @return
     */
    @Override
    public synchronized JSONObject completeHeatTreatment101(List<HeatTreatmentAppChildDto> heatTreatmentAppChildDto) {
        JSONObject JS = new JSONObject();
        if (heatTreatmentAppChildDto.isEmpty()) {
            JS.put("info", "完成热处理失败!");
            JS.put("status", 500);
            return JS;
        }
        LogUtil.error("===========================101热处理报工开始===============================");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        IStandardLcp zzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.ZZMETAID.getMetaId());
        IStandardLcp dispatcherDetailLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
        IStandardLcp dispatcherOrderLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        IStandardLcp reportWorkLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
        IStandardLcp rclLCLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.RCLLCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        String userName = CAFContext.current.getCurrentSession().getUserName();
        JpaTransaction tran = JpaTransaction.getTransaction();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            List<String> ids = heatTreatmentAppChildDto.stream()
                    .map(HeatTreatmentAppChildDto::getMOMQCTASKIDZJ)
                    .filter(StringUtils::isNotBlank)
                    .distinct()
                    .collect(Collectors.toList());
            if (CollectionUtils.isEmpty(ids)) {
                throw new Exception("完成热处理失败,请回传自检和专检任务Id！");
            }
            String s = String.format(FORM_IS_COMPLETE_SQL, StringConvertUtil.listConvertInString(ids));
            List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(s, new BaseConvertToList<XBKDataDto>() {
            });
            if (CollectionUtils.isEmpty(qcList)) {
                throw new Exception("请填写完表单再执行完成热处理操作！");
            }
            String rclMainId = heatTreatmentAppChildDto.get(0).getMAINID();
            ModifyChangeDetail rclChange = new ModifyChangeDetail(rclMainId);
            rclChange.getPropertyChanges().put("MomHeatTreatmentStatus", "1");
            rclChange.getPropertyChanges().put("MomCompleteTime", new Date());
            AssociationInfo associationInfo = new AssociationInfo();
            associationInfo.setValue("MomCompleteEmployeeId", userId);
            rclChange.getPropertyChanges().put("MomCompleteEmployeeId", associationInfo);
            rclLCLcp.modify(rclChange);
            rclLCLcp.save();
            for (HeatTreatmentAppChildDto data : heatTreatmentAppChildDto) {
                String momDispatcherOrderId = data.getMOMDISPATCHERORDERID();
                IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatcherOrderId).getData();
                String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");
                if (reportingWorker != null && !"".equals(reportingWorker)) {
                    if (!reportingWorker.contains(userName + "," + date)) {
                        reportingWorker = reportingWorker + ";" + userName + "," + date;
                    }
                } else {
                    reportingWorker = userName + "," + date + ";";
                }
                //执行保存到派工单报工记录表=============================================================
                IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                //生产订单id关联字段
                String batchComponentOrderId = dispatcherOrderData.getValue("batchComponentOrderId").toString();
                AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                PartOrderAssociationInfo.setValue("MomPartOrder", batchComponentOrderId);
                reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                //报工数量
                reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", data.getMOMHEATTREATMENTNUM());
                //报工时间
                reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                //派工单id关联字段
                AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatcherOrderId);
                reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                //新增一条报工记录明细数据
                IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(BZBG_CODES, Collections.singletonList(reportWorkData.getID()));
                ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
                AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                EmployeeAssociationInfo.setValue("MomEmployeeId", userId);
                childChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                reportWorkChange.addChildChangeSet(BZBGMXCODE, childChange);
                reportWorkLcp.modify(reportWorkChange);
                ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatcherOrderId);
                dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                dispatchOrderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
                dispatcherOrderLcp.modify(dispatchOrderChange);
                //新增在制品，形式为热处理管屏
                IEntityData xbkOldData = zzLcp.retrieve(data.getXBKID()).getData();
                IEntityData newData = zzLcp.retrieveDefault();
                IEntityData xbkNewData = zzLcp.clone(xbkOldData.getID(), newData.getID(), null);
                ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(xbkNewData.getID());
                //热处理管屏
                AssociationInfo EmployeeAssociationInfo1 = new AssociationInfo();
                EmployeeAssociationInfo1.setValue("MomReportingWorkers", userId);
                xbkNewChange.getPropertyChanges().put("MomReportingWorkers", EmployeeAssociationInfo1);
                xbkNewChange.getPropertyChanges().put("MomExtensionForm", xbkOldData.getValue("MomExtensionForm"));
                xbkNewChange.getPropertyChanges().put("MomMaterialQuality", xbkOldData.getValue("MomMaterialQuality"));
                xbkNewChange.getPropertyChanges().put("MomSpecifications", xbkOldData.getValue("MomSpecifications"));
                xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
                xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
                xbkNewChange.getPropertyChanges().put("MomNumber", Integer.valueOf(data.getMOMHEATTREATMENTNUM()));
//                xbkNewChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_101.getMetaId());
                zzLcp.modify(xbkNewChange);
//                List<String> dispatcherOrderIds = heatTreatmentAppChildDto.stream().map(e -> e.getMOMDISPATCHERORDERID()).collect(Collectors.toList());
               /* String momBatchNo = xbkOldData.getValue("MomBatchNo").toString();
                String sql = updateWeldQCTask(momDispatcherOrderId, userId, userName, momBatchNo);
                getBqlExecuter().executeBqlStatement(sql);*/
            }
            reportWorkLcp.save();
            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            zzLcp.save();
            LogUtil.error("===========================101热处理报工结束====================================");
            tran.commit();
            JS.put("info", "完成热处理成功!");
            JS.put("status", 200);
        } catch (Throwable e) {
            tran.rollback();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    @Override
    public Result<?> modifyHeatTreatmentAfterCompletion(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (heatTreatmentAppMainVo == null) {
                throw new Exception("参数不能为空！");
            }
            IStandardLcp rclLCLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.RCLLCBMETAID.getMetaId());
            IStandardLcp ydjcLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.YDJCBMETAID.getMetaId());
            IStandardLcp zzLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.ZZMETAID.getMetaId());
            IStandardLcp dispatcherDetailLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
            IStandardLcp dispatcherOrderLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp reportWorkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
            String userId = CAFContext.current.getCurrentSession().getUserId();
            String userName = CAFContext.current.getCurrentSession().getUserName();
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            ModifyChangeDetail mainChange = new ModifyChangeDetail(heatTreatmentAppMainVo.getId());
//            mainChange.getPropertyChanges().put("MomHeatTreatmentMethod",heatTreatmentAppMainVo.getMomHeatTreatmentMethod());
            mainChange.getPropertyChanges().put("MomEquipmentId", buildAssociation("MomEquipmentId", heatTreatmentAppMainVo.getMomEquipmentId()));
            mainChange.getPropertyChanges().put("MomStandardCardId", heatTreatmentAppMainVo.getMomCanonicalCardId());
            mainChange.getPropertyChanges().put("MomHeatTreatmentTime", DateConverter.parseDate(heatTreatmentAppMainVo.getMomHeatTreatmentTime()));
            mainChange.getPropertyChanges().put("MomCompleteTime", DateConverter.parseDate(heatTreatmentAppMainVo.getMomCompleteTime()));
            IEntityData mainData = rclLCLcp.retrieve(heatTreatmentAppMainVo.getId()).getData();
            List<HeatTreatmentAppChildVo> addList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList().stream()
                    .filter(e -> e.getId() == null || "".equals(e.getId())).collect(Collectors.toList());
            if ("2".equals(heatTreatmentAppMainVo.getMomHeatTreatmentMethod())) {
                //走开始热处理逻辑103
                processHeatTreatmentMethod103(heatTreatmentAppMainVo, addList, mainData, mainChange, userId, userName, rclLCLcp, ydjcLcp, zzLcp);
            } else {
                generateLCMXData(addList, mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
            }
            if (!CollectionUtils.isEmpty(addList)) {
                //走103热处理报工逻辑
                for (HeatTreatmentAppChildVo childVo : addList) {
                    if (childVo.getMomXBKId() == null || "".equals(childVo.getMomXBKId())) {
                        continue;
                    }
                    IEntityData zzData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
                    // 报工处理
                    doReport(childVo, dispatcherOrderLcp, dispatcherDetailLcp, reportWorkLcp, userId, userName, date);
                    // 新增在制品（热处理管屏）
                    IEntityData newXbkData = zzLcp.clone(childVo.getMomXBKId(), zzLcp.retrieveDefault().getID(), null);
                    ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(newXbkData.getID());
                    xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
                    xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
                    xbkNewChange.getPropertyChanges().put("MomNumber", 1);
                    xbkNewChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_103.getMetaId());
                    xbkNewChange.getPropertyChanges().put("MomReportingWorkers", buildAssociation("MomReportingWorkers", userId));
                    xbkNewChange.getPropertyChanges().put("MomExtensionForm", zzData.getValue("MomExtensionForm"));
                    xbkNewChange.getPropertyChanges().put("MomMaterialQuality", zzData.getValue("MomMaterialQuality"));
                    xbkNewChange.getPropertyChanges().put("MomSpecifications", zzData.getValue("MomSpecifications"));
                    zzLcp.modify(xbkNewChange);
                }
            }
            //走撤回逻辑
            List<HeatTreatmentAppChildVo> deleteList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList().stream()
                    .filter(e -> Boolean.TRUE.equals(e.getMomDataState())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(deleteList)) {
                for (HeatTreatmentAppChildVo childVo : deleteList) {
                    // 删除逻辑
                    handleDeleteHeatTreatment(childVo, mainChange, rclLCLcp, zzLcp, ydjcLcp, userName, heatTreatmentAppMainVo);
                }
            }
            rclLCLcp.modify(mainChange);
            rclLCLcp.save();
            reportWorkLcp.save();
            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            zzLcp.save();
            return Result.OK("修改成功！");
        });
    }

    @Override
    public Result<?> modifyHeatTreatmentAfterCompletion102(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (heatTreatmentAppMainVo == null) {
                throw new Exception("参数不能为空！");
            }
            IStandardLcp rclLCLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.RCLLCBMETAID.getMetaId());
            IStandardLcp ydjcLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.YDJCBMETAID.getMetaId());
            IStandardLcp zzLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.ZZMETAID.getMetaId());
            IStandardLcp dispatcherDetailLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
            IStandardLcp dispatcherOrderLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp reportWorkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
            String userId = CAFContext.current.getCurrentSession().getUserId();
            String userName = CAFContext.current.getCurrentSession().getUserName();
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            ModifyChangeDetail mainChange = new ModifyChangeDetail(heatTreatmentAppMainVo.getId());
            IEntityData mainData = rclLCLcp.retrieve(heatTreatmentAppMainVo.getId()).getData();
            List<HeatTreatmentAppChildVo> addList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList().stream()
                    .filter(e -> e.getId() == null || "".equals(e.getId())).collect(Collectors.toList());
            //热处理方式为退火
            if ("2".equals(heatTreatmentAppMainVo.getMomHeatTreatmentMethod())) {
                //开始热处理-----新增数据
                processHeatTreatmentMethod102(heatTreatmentAppMainVo, addList, mainData, mainChange, userId, userName, rclLCLcp, ydjcLcp, zzLcp);
            } else {
                generateLCMXData(heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList(), mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
            }
            //走102完成热处理逻辑
            handleHeatTreatmentCompletion102(heatTreatmentAppMainVo.getId(), addList, userId, userName, date, rclLCLcp, dispatcherOrderLcp, reportWorkLcp, zzLcp);
            //走撤回逻辑
            List<HeatTreatmentAppChildVo> deleteList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList().stream()
                    .filter(e -> Boolean.TRUE.equals(e.getMomDataState())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(deleteList)) {
                for (HeatTreatmentAppChildVo childVo : deleteList) {
                    // 删除逻辑
                    handleDeleteHeatTreatment(childVo, mainChange, rclLCLcp, zzLcp, ydjcLcp, userName, heatTreatmentAppMainVo);
                }
            }
            rclLCLcp.save();
            reportWorkLcp.save();
            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            zzLcp.save();
            return Result.OK("修改成功！");
        });
    }

    @Override
    public Result<?> modifyHeatTreatmentAfterCompletion101(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (heatTreatmentAppMainVo == null) {
                throw new Exception("参数不能为空！");
            }
            IStandardLcp rclLCLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.RCLLCBMETAID.getMetaId());
            IStandardLcp ydjcLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.YDJCBMETAID.getMetaId());
            IStandardLcp zzLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.ZZMETAID.getMetaId());
            IStandardLcp dispatcherOrderLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp reportWorkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
            String userId = CAFContext.current.getCurrentSession().getUserId();
            String userName = CAFContext.current.getCurrentSession().getUserName();
            String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            ModifyChangeDetail mainChange = new ModifyChangeDetail(heatTreatmentAppMainVo.getId());
            IEntityData mainData = rclLCLcp.retrieve(heatTreatmentAppMainVo.getId()).getData();
            List<HeatTreatmentAppChildVo> addList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList().stream().filter(e -> e.getId() == null || "".equals(e.getId())).collect(Collectors.toList());
            if (!CollectionUtils.isEmpty(addList)) {
                //101开始热处理直接生成炉次明细
                generateLCMXData(heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList(), mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
                //走101完成热处理逻辑
                handleHeatTreatmentComplete101(heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList(), heatTreatmentAppMainVo.getId(), userId, userName, date, rclLCLcp, dispatcherOrderLcp, reportWorkLcp, zzLcp);
            }
            List<HeatTreatmentAppChildVo> deleteList = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList().stream().filter(e -> Boolean.TRUE.equals(e.getMomDataState())).collect(Collectors.toList());
            //走撤回逻辑
            if (!CollectionUtils.isEmpty(deleteList)) {
                for (HeatTreatmentAppChildVo childVo : deleteList) {
                    // 删除逻辑
                    handleDeleteHeatTreatment(childVo, mainChange, rclLCLcp, zzLcp, ydjcLcp, userName, heatTreatmentAppMainVo);
                }
            }
            rclLCLcp.save();
            reportWorkLcp.save();
            dispatcherOrderLcp.save();
            zzLcp.save();
            return Result.OK("修改成功！");
        });
    }

    @Override
    public Result<?> modifyMainData101(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (heatTreatmentAppMainVo == null) {
                throw new Exception("参数不能为空！");
            }
            IStandardLcp rclLCLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.RCLLCBMETAID.getMetaId());
            ModifyChangeDetail mainChange = new ModifyChangeDetail(heatTreatmentAppMainVo.getId());
            mainChange.getPropertyChanges().put("MomHeatTreatmentMethod", heatTreatmentAppMainVo.getMomHeatTreatmentMethod());
            mainChange.getPropertyChanges().put("MomStandardCardId", heatTreatmentAppMainVo.getMomCanonicalCardId());
            AssociationInfo info = new AssociationInfo();
            info.setValue("MomEquipmentId", heatTreatmentAppMainVo.getMomEquipmentId());
            mainChange.getPropertyChanges().put("MomEquipmentId", info);
            rclLCLcp.modify(mainChange);
            rclLCLcp.save();
            return Result.OK("修改成功！");
        });
    }

    @Override
    public Result<?> temporaryStorage(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (heatTreatmentAppMainVo == null) {
                throw new Exception("参数不能为空！");
            }
            IStandardLcp rclLCLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.RCLLCBMETAID.getMetaId());
            CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
            IEntityData mainData;
            if (heatTreatmentAppMainVo.getId() != null && !heatTreatmentAppMainVo.getId().isEmpty()) {
                mainData = rclLCLcp.retrieve(heatTreatmentAppMainVo.getId()).getData();
            } else {
                mainData = rclLCLcp.retrieveDefault();
            }
            String userId = CAFContext.current.getCurrentSession().getUserId();
            ModifyChangeDetail mainChange = createMainChange(mainData, heatTreatmentAppMainVo, userId);
            mainChange.getPropertyChanges().put("MomDataState", heatTreatmentAppMainVo.getMomDataState());
            if (heatTreatmentAppMainVo.getId() == null || "".equals(heatTreatmentAppMainVo.getId())) {
                String momCode = codeRuleBEAssignService.generate(EntityIdEnum.RCLLCBMETAID.getMetaId(), DEFAULT_CODE_FILED, mainData, DEFAULT_CODE_RULE_ID);
                mainChange.getPropertyChanges().put(DEFAULT_CODE_FILED, momCode);
            }
            if (!CollectionUtils.isEmpty(heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList())) {
                for (HeatTreatmentAppChildVo childVo : heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList()) {
                    String childId = childVo.getId();
                    if (childVo.getId() == null || childVo.getId().isEmpty()) {
                        IEntityData childData = rclLCLcp.retrieveDefaultChild(RCLLCZCB_CODES, Collections.singletonList(mainData.getID()));
                        childId = childData.getID();
                    }
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                    childChange.getPropertyChanges().put("MomLayerNumber", childVo.getMomLayerNumber());
                    childChange.getPropertyChanges().put("MomXBKId", childVo.getMomXBKId());
                    childChange.getPropertyChanges().put("MomHeatTreatmentNum", childVo.getMomHeatTreatmentNum());
                    childChange.getPropertyChanges().put("MomDispatcherOrderId", childVo.getMomDispatcherOrderId());
                    childChange.getPropertyChanges().put("MomDispatcherDetailId", childVo.getMomDispatcherDetailId());
                    childChange.getPropertyChanges().put("MomStyleNumber", childVo.getMomStyleNumber());
                    childChange.getPropertyChanges().put("MomPosition", childVo.getMomPosition());
                    childChange.getPropertyChanges().put("MomSpotCheckScreen", childVo.getMomSpotCheckScreen());
                    childChange.getPropertyChanges().put("MomMaterial", childVo.getMomMaterial());
                    childChange.getPropertyChanges().put("MomSpecifications", childVo.getMomSpecifications());
                    childChange.getPropertyChanges().put("jobNumber", childVo.getMomJobNumber());
                    childChange.getPropertyChanges().put("partNumber", childVo.getPartNumber());
                    childChange.getPropertyChanges().put("compNumber", childVo.getCompNumber());
                    childChange.getPropertyChanges().put("batchNo", childVo.getBatchNo());
                    childChange.getPropertyChanges().put("materialForm", childVo.getMaterialForm());
                    childChange.getPropertyChanges().put("isQualified", childVo.getIsQualified());
                    childChange.getPropertyChanges().put("MomDataState", childVo.getMomDataState());
                    mainChange.addChildChangeSet(RCLLCZCBCODE, childChange);
                }
            }
            rclLCLcp.modify(mainChange);
            rclLCLcp.save();
            return Result.OK("暂存成功！");
        });
    }

    public void handleHeatTreatmentComplete101(List<HeatTreatmentAppChildVo> heatTreatmentAppChildDto,
                                               String mainId,
                                               String userId,
                                               String userName,
                                               String date, IStandardLcp rclLCLcp, IStandardLcp dispatcherOrderLcp,
                                               IStandardLcp reportWorkLcp, IStandardLcp zzLcp) throws Exception {
        ModifyChangeDetail rclChange = new ModifyChangeDetail(mainId);
        rclChange.getPropertyChanges().put("MomHeatTreatmentStatus", "1");
        rclChange.getPropertyChanges().put("MomCompleteTime", new Date());

        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("MomCompleteEmployeeId", userId);
        rclChange.getPropertyChanges().put("MomCompleteEmployeeId", associationInfo);
        rclLCLcp.modify(rclChange);
        for (HeatTreatmentAppChildVo data : heatTreatmentAppChildDto) {
            String momDispatcherOrderId = data.getMomDispatcherOrderId();
            IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatcherOrderId).getData();
            String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");

            if (reportingWorker != null && !"".equals(reportingWorker)) {
                if (!reportingWorker.contains(userName + "," + date)) {
                    reportingWorker += ";" + userName + "," + date;
                }
            } else {
                reportingWorker = userName + "," + date + ";";
            }

            // 报工记录处理
            IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
            ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());

            AssociationInfo partOrderAssoc = new AssociationInfo();
            partOrderAssoc.setValue("MomPartOrder", dispatcherOrderData.getValue("batchComponentOrderId").toString());
            reportWorkChange.getPropertyChanges().put("MomPartOrder", partOrderAssoc);

            reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", data.getMomHeatTreatmentNum());
            reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());

            AssociationInfo dispatchOrderAssoc = new AssociationInfo();
            dispatchOrderAssoc.setValue("MomDispatchOrder", momDispatcherOrderId);
            reportWorkChange.getPropertyChanges().put("MomDispatchOrder", dispatchOrderAssoc);

            // 子记录设置
            IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(BZBG_CODES, Collections.singletonList(reportWorkData.getID()));
            ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());

            AssociationInfo empAssoc = new AssociationInfo();
            empAssoc.setValue("MomEmployeeId", userId);
            childChange.getPropertyChanges().put("MomEmployeeId", empAssoc);

            reportWorkChange.addChildChangeSet(BZBGMXCODE, childChange);
            reportWorkLcp.modify(reportWorkChange);

            // 派工单更新
            ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatcherOrderId);
            dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
            dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
            dispatchOrderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
            dispatcherOrderLcp.modify(dispatchOrderChange);

            // 新建在制品
            IEntityData xbkOldData = zzLcp.retrieve(data.getMomXBKId()).getData();
            IEntityData newData = zzLcp.retrieveDefault();
            IEntityData xbkNewData = zzLcp.clone(xbkOldData.getID(), newData.getID(), null);
            ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(xbkNewData.getID());

            AssociationInfo repWorkerAssoc = new AssociationInfo();
            repWorkerAssoc.setValue("MomReportingWorkers", userId);
            xbkNewChange.getPropertyChanges().put("MomReportingWorkers", repWorkerAssoc);

            xbkNewChange.getPropertyChanges().put("MomExtensionForm", xbkOldData.getValue("MomExtensionForm"));
            xbkNewChange.getPropertyChanges().put("MomMaterialQuality", xbkOldData.getValue("MomMaterialQuality"));
            xbkNewChange.getPropertyChanges().put("MomSpecifications", xbkOldData.getValue("MomSpecifications"));
            xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
            xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
            xbkNewChange.getPropertyChanges().put("MomNumber", Integer.valueOf(data.getMomHeatTreatmentNum()));
            xbkNewChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_101.getMetaId());
            zzLcp.modify(xbkNewChange);
        }

    }


    /**
     * 执行热处理完成后的相关业务处理逻辑
     *
     * @param rclMainId                热处理主单ID
     * @param heatTreatmentAppChildDto 热处理子项数据列表
     * @param userId                   当前操作人ID
     * @param userName                 当前操作人姓名
     * @param date                     当前操作时间字符串（如 yyyy-MM-dd）
     * @throws Exception 如果业务逻辑冲突或异常发生则抛出
     */
    public void handleHeatTreatmentCompletion102(
            String rclMainId,
            List<HeatTreatmentAppChildVo> heatTreatmentAppChildDto,
            String userId,
            String userName,
            String date,
            IStandardLcp rclLCLcp,
            IStandardLcp dispatcherOrderLcp,
            IStandardLcp reportWorkLcp,
            IStandardLcp zzLcp
    ) throws Exception {
        // 修改热处理主表状态
        ModifyChangeDetail rclChange = new ModifyChangeDetail(rclMainId);
        rclChange.getPropertyChanges().put("MomHeatTreatmentStatus", "1");
        rclChange.getPropertyChanges().put("MomCompleteTime", new Date());
        AssociationInfo associationInfo = new AssociationInfo();
        associationInfo.setValue("MomCompleteEmployeeId", userId);
        rclChange.getPropertyChanges().put("MomCompleteEmployeeId", associationInfo);
        rclLCLcp.modify(rclChange);
        rclLCLcp.save();
        for (HeatTreatmentAppChildVo data : heatTreatmentAppChildDto) {
            String momDispatcherOrderId = data.getMomDispatcherOrderId();
            IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatcherOrderId).getData();
            // 更新报工人员
            String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");
            if (reportingWorker != null && !reportingWorker.isEmpty()) {
                if (!reportingWorker.contains(userName + "," + date)) {
                    reportingWorker += ";" + userName + "," + date;
                }
            } else {
                reportingWorker = userName + "," + date + ";";
            }
            // 报工记录新增
            IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
            ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
            // 生产订单
            String batchComponentOrderId = dispatcherOrderData.getValue("batchComponentOrderId").toString();
            AssociationInfo partOrderInfo = new AssociationInfo();
            partOrderInfo.setValue("MomPartOrder", batchComponentOrderId);
            reportWorkChange.getPropertyChanges().put("MomPartOrder", partOrderInfo);
            reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", data.getMomHeatTreatmentNum());
            reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
            // 派工单
            AssociationInfo dispatchOrderInfo = new AssociationInfo();
            dispatchOrderInfo.setValue("MomDispatchOrder", momDispatcherOrderId);
            reportWorkChange.getPropertyChanges().put("MomDispatchOrder", dispatchOrderInfo);
            // 报工明细
            IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(BZBG_CODES, new ArrayList<>(Collections.singletonList(reportWorkData.getID())));
            ModifyChangeDetail childChange = new ModifyChangeDetail(reportWorkMXData.getID());
            AssociationInfo employeeInfo = new AssociationInfo();
            employeeInfo.setValue("MomEmployeeId", userId);
            childChange.getPropertyChanges().put("MomEmployeeId", employeeInfo);
            reportWorkChange.addChildChangeSet(BZBGMXCODE, childChange);
            reportWorkLcp.modify(reportWorkChange);
            // 更新派工单状态
            ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatcherOrderId);
            dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
            // 示例中强制设置 productionStatus = 2, finishedNum = 1
            dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
            dispatchOrderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
            // 如需精细控制，可以反注释以下逻辑
            /*
            BigDecimal qty = new BigDecimal(dispatcherOrderData.getValue("qty") == null ? "0" : dispatcherOrderData.getValue("qty").toString());
            BigDecimal finishedNum = new BigDecimal(dispatcherOrderData.getValue("finishedNum") == null ? "0" : dispatcherOrderData.getValue("finishedNum").toString());
            BigDecimal total = finishedNum.add(new BigDecimal(data.getMOMHEATTREATMENTNUM()));
            if (qty.compareTo(total) < 0) {
                throw new Exception("报工数量大于可报工数量！");
            } else if (qty.compareTo(total) == 0) {
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
            } else {
                dispatchOrderChange.getPropertyChanges().put("productionStatus", "1");
            }
            dispatchOrderChange.getPropertyChanges().put("finishedNum", total);
            */
            dispatcherOrderLcp.modify(dispatchOrderChange);
            IEntityData xbkOldData = zzLcp.retrieve(data.getMomXBKId()).getData();
            IEntityData newData = zzLcp.retrieveDefault();
            IEntityData xbkNewData = zzLcp.clone(xbkOldData.getID(), newData.getID(), null);
            ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(xbkNewData.getID());
            AssociationInfo reportingInfo = new AssociationInfo();
            reportingInfo.setValue("MomReportingWorkers", userId);
            xbkNewChange.getPropertyChanges().put("MomReportingWorkers", reportingInfo);
            xbkNewChange.getPropertyChanges().put("MomExtensionForm", xbkOldData.getValue("MomExtensionForm"));
            xbkNewChange.getPropertyChanges().put("MomMaterialQuality", xbkOldData.getValue("MomMaterialQuality"));
            xbkNewChange.getPropertyChanges().put("MomSpecifications", xbkOldData.getValue("MomSpecifications"));
            xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
            xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
            xbkNewChange.getPropertyChanges().put("MomNumber", 1);
            xbkNewChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_102.getMetaId());
            zzLcp.modify(xbkNewChange);
        }
        reportWorkLcp.save();
        dispatcherOrderLcp.save();
        zzLcp.save();
    }


    private void handleAddHeatTreatment(
            HeatTreatmentAppChildVo childVo, ModifyChangeDetail mainChange,
            IStandardLcp rclLCLcp, IStandardLcp zzLcp, IStandardLcp dispatcherOrderLcp,
            IStandardLcp dispatcherDetailLcp, IStandardLcp reportWorkLcp, IStandardLcp ydjcLcp,
            String userId, String userName, String date,
            HeatTreatmentAppMainVo mainVo) throws Exception {
        IEntityData mainData = rclLCLcp.retrieve(mainVo.getId()).getData();
        if ("2".equals(mainVo.getMomHeatTreatmentMethod())) {
            processHeatTreatmentMethod103(mainVo, mainVo.getHeatTreatmentAppChildVoList(), mainData, mainChange, userId, userName, rclLCLcp, ydjcLcp, zzLcp);
        } else {
            generateLCMXData(mainVo.getHeatTreatmentAppChildVoList(), mainData, mainChange, rclLCLcp, zzLcp, userId, userName);
        }
        IEntityData zzData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
       /* // 创建热处理明细数据
        IEntityData childData = rclLCLcp.retrieveDefaultChild(RCLLCMX_CODES, Collections.singletonList(mainVo.getId()));
        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
        setProperty(childChange, childVo);
        mainChange.addChildChangeSet(RCLLCMXCODE, childChange);
        rclLCLcp.modify(mainChange);

        // 扣除原在制品

        int qty = Integer.parseInt(Optional.ofNullable(childVo.getMomHeatTreatmentNum()).orElse("0"));
        int stock = Integer.parseInt(Optional.ofNullable(zzData.getValue("MomNumber")).orElse("0").toString());

        if (stock < qty) {
            throw new Exception("线边库库存不足, id: " + zzData.getID());
        }

        ModifyChangeDetail zzChange = new ModifyChangeDetail(childVo.getMomXBKId());
        zzChange.getPropertyChanges().put("MomNumber", stock - qty);
        zzLcp.modify(zzChange);

        // 更新焊缝任务
        String sql = updateWeldQCTask(childVo.getMomDispatcherOrderId(), userId, userName, zzData.getValue("MomBatchNo").toString());
        getBqlExecuter().executeBqlStatement(sql);*/
        // 报工处理
        doReport(childVo, dispatcherOrderLcp, dispatcherDetailLcp, reportWorkLcp, userId, userName, date);
        // 新增在制品（热处理管屏）
        IEntityData newXbkData = zzLcp.clone(childVo.getMomXBKId(), zzLcp.retrieveDefault().getID(), null);
        ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(newXbkData.getID());
        xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
        xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
        xbkNewChange.getPropertyChanges().put("MomNumber", 1);
        xbkNewChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_103.getMetaId());
        xbkNewChange.getPropertyChanges().put("MomReportingWorkers", buildAssociation("MomReportingWorkers", userId));
        xbkNewChange.getPropertyChanges().put("MomExtensionForm", zzData.getValue("MomExtensionForm"));
        xbkNewChange.getPropertyChanges().put("MomMaterialQuality", zzData.getValue("MomMaterialQuality"));
        xbkNewChange.getPropertyChanges().put("MomSpecifications", zzData.getValue("MomSpecifications"));
        zzLcp.modify(xbkNewChange);
    }

    // 报工流程
    private void doReport(HeatTreatmentAppChildVo childVo,
                          IStandardLcp dispatcherOrderLcp, IStandardLcp dispatcherDetailLcp,
                          IStandardLcp reportWorkLcp, String userId, String userName, String date) throws Exception {

        IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(childVo.getMomDispatcherOrderId()).getData();
        String reportingWorker = Optional.ofNullable(dispatcherOrderData.getValue("reportingWorker")).map(Object::toString).orElse("");

        if (!reportingWorker.contains(userName + "," + date)) {
            reportingWorker += (reportingWorker.endsWith(";") ? "" : ";") + userName + "," + date + ";";
        }

        IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
        ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
        reportWorkChange.getPropertyChanges().put("MomDispatchOrder", buildAssociation("MomDispatchOrder", childVo.getMomDispatcherOrderId()));
        reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", buildAssociation("MomDispatchOrderDetail", childVo.getMomDispatcherDetailId()));
        reportWorkChange.getPropertyChanges().put("MomPartOrder", buildAssociation("MomPartOrder", dispatcherOrderData.getValue("batchComponentOrderId").toString()));
        reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", "1");
        reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());

        IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(BZBG_CODES, Collections.singletonList(reportWorkData.getID()));
        ModifyChangeDetail bgChildChange = new ModifyChangeDetail(reportWorkMXData.getID());
        bgChildChange.getPropertyChanges().put("MomEmployeeId", buildAssociation("MomEmployeeId", userId));
        reportWorkChange.addChildChangeSet(BZBGMXCODE, bgChildChange);
        reportWorkLcp.modify(reportWorkChange);
        // 更新派工单明细和主表
        if (childVo.getMomDispatcherDetailId() != null) {
            ModifyChangeDetail detailChange = new ModifyChangeDetail(childVo.getMomDispatcherDetailId());
            detailChange.getPropertyChanges().put("reportStatus", "2");
            detailChange.getPropertyChanges().put("reportQty", new BigDecimal("1"));
            dispatcherDetailLcp.modify(detailChange);
        }
        ModifyChangeDetail orderChange = new ModifyChangeDetail(childVo.getMomDispatcherOrderId());
        orderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
        orderChange.getPropertyChanges().put("productionStatus", "2");
        orderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
        dispatcherOrderLcp.modify(orderChange);
    }

    // 删除逻辑
    private void handleDeleteHeatTreatment(HeatTreatmentAppChildVo childVo,
                                           ModifyChangeDetail mainChange,
                                           IStandardLcp rclLCLcp, IStandardLcp zzLcp, IStandardLcp ydjcLcp,
                                           String userName,
                                           HeatTreatmentAppMainVo mainVo) throws Exception {
/*        String momQcTaskId = mainVo.getMomQCTaskID();
        String momQcTaskIdZj = mainVo.getMOMQCTASKIDZJ();
        String dispatcherOrderId = childVo.getMomDispatcherOrderId();
        processTaskId(momQcTaskId, dispatcherOrderId, mainVo.getId(), TYPE_LOADING_INSPECTION, PROPERTY_MOM_QC_TASK_ID, "装炉自检表单", mainChange, userName);
        processTaskId(momQcTaskIdZj, dispatcherOrderId, mainVo.getId(), TYPE_HEAT_TREATMENT, PROPERTY_MOM_QC_TASK_ID_ZJ, "热处理检验报告表单", mainChange, userName);*/
/*        String momqctaskid = mainVo.getMOMQCTASKID();
        String momqctaskidzj = mainVo.getMOMQCTASKIDZJ();
        String isDispatcherOrderIdSql = pdIsDispatcherOrderIdSql(momqctaskid);
        Object o = getBqlExecuter().executeScalar(isDispatcherOrderIdSql);
        //本次删除的就是用做表单绑定的
        if (o.equals(childVo.getMomDispatcherOrderId())) {
            String isComplete = getQcTaskIsComplete(momqctaskid);
            //炉次主表原来绑定的已经报工的qctaskId
            List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(isComplete, new BaseConvertToList<XBKDataDto>() {
            });
            String bdFormTsakIdSql = bdFormTsakId(mainVo.getId(), childVo.getMomDispatcherOrderId(), "3");
            List<XBKDataDto> bDList = getBqlExecuter().executeSelectStatement(bdFormTsakIdSql, new BaseConvertToList<XBKDataDto>() {
            });
            if (CollectionUtils.isEmpty(bDList)) {
                throw new Exception("本次删除的派工单为原用作表单绑定的数据，且本次删除重新绑定时本炉次没有查到可绑定的装炉自检表单");
            }
            String newQcId = bDList.get(0).getMOMQCTASKID();
            //未报工直接替换新的自检Id
            if (CollectionUtils.isEmpty(qcList)) {
                mainChange.getPropertyChanges().put("MomQCTaskID", newQcId);
            }  //修改DGMOMPTQCTYPEINRESULT  DGMOMPTQCREPORTRECORD
            else {
                String resultSql = updateQcResultSql(newQcId, momqctaskid, userName);
                String reportSql = updateQcReportSql(newQcId, momqctaskid, userName);
                String qcTsakSql = updateQcTsakSql(momqctaskidzj, userName);
                getBqlExecuter().executeScalar(resultSql);
                getBqlExecuter().executeScalar(reportSql);
                getBqlExecuter().executeScalar(qcTsakSql);
            }
        }
        String zj = pdIsDispatcherOrderIdSql(momqctaskidzj);
        Object dispatcherOrder = getBqlExecuter().executeScalar(zj);
        if (dispatcherOrder.equals(childVo.getMomDispatcherOrderId())) {
            String isComplete = getQcTaskIsComplete(momqctaskidzj);
            //炉次主表原来绑定的已经报工的qctaskId
            List<XBKDataDto> qcList = getBqlExecuter().executeSelectStatement(isComplete, new BaseConvertToList<XBKDataDto>() {
            });
            String bdFormTsakIdSql = bdFormTsakId(mainVo.getId(), childVo.getMomDispatcherOrderId(), "2");
            List<XBKDataDto> bDList = getBqlExecuter().executeSelectStatement(bdFormTsakIdSql, new BaseConvertToList<XBKDataDto>() {
            });
            if (CollectionUtils.isEmpty(bDList)) {
                throw new Exception("本次删除的派工单为原用作表单绑定的数据，且本次删除重新绑定时本炉次没有查到可绑定的热处理检验报告表单");
            }
            String newQcId = bDList.get(0).getMOMQCTASKID();
            //未报工直接替换新的自检Id
            if (CollectionUtils.isEmpty(qcList)) {
                mainChange.getPropertyChanges().put("MomQCTaskIDZJ", newQcId);
            }  //修改DGMOMPTQCTYPEINRESULT  DGMOMPTQCREPORTRECORD
            else {
                String resultSql = updateQcResultSql(newQcId, momqctaskidzj, userName);
                String reportSql = updateQcReportSql(newQcId, momqctaskidzj, userName);
                String qcTsakSql = updateQcTsakSql(momqctaskidzj, userName);
                getBqlExecuter().executeScalar(resultSql);
                getBqlExecuter().executeScalar(reportSql);
                getBqlExecuter().executeScalar(qcTsakSql);
            }
        }*/
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(childVo.getId());
        changeDetail.getPropertyChanges().put("MomDataState", true);
        mainChange.addChildChangeSet(RCLLCMXCODE, changeDetail);
        rclLCLcp.modify(mainChange);
        if (childVo.getMomXBKId() != null) {
            ModifyChangeDetail xbkOldChange = new ModifyChangeDetail(childVo.getMomXBKId());
            xbkOldChange.getPropertyChanges().put("MomNumber", 1);
            zzLcp.modify(xbkOldChange);

            String xbkSql = getNewXbkSql(childVo.getMomJobNumber(), childVo.getPartNumber(), childVo.getCompNumber(), childVo.getBatchNo());
            Object newXbkId = getBqlExecuter().executeScalar(xbkSql);
            if (newXbkId == null || newXbkId.toString().isEmpty()) {
                throw new Exception("未查询到新生成的在制品数据, sql: " + xbkSql);
            }
            ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(newXbkId.toString());
            xbkNewChange.getPropertyChanges().put("MomDataState", "1");
            zzLcp.modify(xbkNewChange);
            //更新报工业务相关表数据，状态
            resetDispatcherData(childVo, userName);
            if ("2".equals(mainVo.getMomHeatTreatmentMethod())) {
                //101没有生成硬度检测任务，跟102和103不同，执行以下sql也查询不到数据，所以不影响
                Object exists = getBqlExecuter().executeScalar(queryYDJCMXAndJGByXBKID(childVo.getMomXBKId()));
                if (exists != null && !"0".equals(exists.toString())) {
                    throw new Exception("任务已经检测过，不能删除！");
                }
                String sql = String.format(
                        "UPDATE DGMOMPTDGMOMGLSYMYDJCBMX " +
                                "SET MOMDATASTATE = 1, " +
                                "MOMCREATEEDIT_LASTCHANGEDBY = '%s', " +
                                "MOMCREATEEDIT_LASTCHANGEDON = sysdate " +
                                "WHERE MOMDATASTATE = 0 AND MOMXBKID = '%s'",
                        userName, childVo.getMomXBKId());
                getBqlExecuter().executeBqlStatement(sql);
            }
        }
    }


    private void processTaskId(String taskId, String dispatcherOrderId, String mainId,
                               String type, String propertyName, String formName,
                               ModifyChangeDetail mainChange, String userName) throws Exception {
        if (taskId == null || dispatcherOrderId == null) {
            return;
        }
        // 获取派工单ID并检查是否匹配
        String dispatcherId = getDispatcherOrderId(taskId);
        if (dispatcherOrderId.equals(dispatcherId)) {
            LogUtil.error(String.format("===============================热处理完成后删除：本次删除的派工单ID：【%s】，绑定表单的派工单ID：【%s】=======================", dispatcherOrderId, dispatcherId));
            // 查询已完成的质检任务
            List<XBKDataDto> completedQcTasks = getCompletedQcTasks(taskId);
            // 查询可用的表单任务
            List<XBKDataDto> formTasks = getFormTasks(mainId, dispatcherOrderId, type);

            // 检查是否有可用的表单
            if (CollectionUtils.isEmpty(formTasks)) {
                throw new Exception("本次删除的派工单为原用作表单绑定的数据，且本次删除重新绑定时本炉次没有查到可绑定的表单，无法执行删除操作！" + formName);
            }
            String newQcId = formTasks.get(0).getMOMQCTASKID();
            // 未报工情况，直接替换ID
            mainChange.getPropertyChanges().put(propertyName, newQcId);
            if (!CollectionUtils.isEmpty(completedQcTasks)) {
                // 已报工情况，更新相关记录
                updateRelatedRecords(newQcId, taskId, userName);
            }

        }
    }

    /**
     * 获取派工单ID
     */
    private String getDispatcherOrderId(String taskId) {
        String sql = "SELECT DISPATCHORDERID FROM DGMOMPTWELDQCTASK WHERE ID = '" + taskId + "'";
        return (String) getBqlExecuter().executeScalar(sql);
    }


    /**
     * 查询已完成的质检任务
     */
    private List<XBKDataDto> getCompletedQcTasks(String taskId) {
        String sql = "SELECT ID AS MOMQCTASKID FROM DGMOMPTWELDQCTASK " +
                "WHERE ID = '" + taskId + "' AND TASKSTATUS = '" + TASK_STATUS_COMPLETED + "' ";
        return getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<XBKDataDto>() {
        });
    }

    /**
     * 查询可用的表单任务
     */
    private List<XBKDataDto> getFormTasks(String mainId, String dispatcherOrderId, String type) {
        String sql = "SELECT ID  MOMQCTASKID " +
                "FROM DGMOMPTWELDQCTASK " +
                "WHERE DISPATCHORDERID IN (" +
                "    SELECT MOMDISPATCHERORDERID FROM DGMOMPTDGMOMGLSYMRCLLCMXB " +
                "    WHERE MOMDATASTATE = 0 AND PARENTID = '" + mainId +
                "' AND MOMDISPATCHERORDERID != '" + dispatcherOrderId + "'" +
                ") AND QCTASKTYPE = '" + type + "'";
        List<XBKDataDto> xbkDataDtos = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<XBKDataDto>() {
        });
        return xbkDataDtos;
    }


    /**
     * 更新相关记录
     */
    private void updateRelatedRecords(String newQcId, String oldQcId, String userName) {
        // 更新结果记录
        String resultSql = "UPDATE DGMOMPTQCTYPEINRESULT SET " +
                "QCRELATIONID = '" + newQcId + "', VERSION = sysdate, " +
                "MOMCREATEEDIT_LASTCHANGEDON = sysdate, " +
                "MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "' " +
                "WHERE QCRELATIONID = '" + oldQcId + "'";
        getBqlExecuter().executeScalar(resultSql);
        // 更新报告记录
        String reportSql = "UPDATE DGMOMPTQCREPORTRECORD SET " +
                "REPORTSOURCEID = '" + newQcId + "', VERSION = sysdate, " +
                "MOMCREATEEDIT_LASTCHANGEDON = sysdate, " +
                "MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "' " +
                "WHERE REPORTSOURCEID = '" + oldQcId + "'";
        getBqlExecuter().executeScalar(reportSql);

        // 更新任务状态
        String taskSql = "UPDATE DGMOMPTWELDQCTASK SET " +
                "TASKSTATUS = '2', VERSION = sysdate, " +
                "MOMCREATEEDIT_LASTCHANGEDON = sysdate, " +
                "MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "' " +
                "WHERE ID = '" + oldQcId + "'";
        getBqlExecuter().executeScalar(taskSql);
    }


    private String updateQcTsakSql(String momqctaskidzj, String userName) {
        return " update DGMOMPTWELDQCTASK\n" +
                "set TASKSTATUS = '2',\n" +
                "    VERSION                     = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "'\n" +
                "where ID = '" + momqctaskidzj + "' ";
    }

    private String updateQcReportSql(String newQcId, String oldQcId, String userName) {
        return " update DGMOMPTQCREPORTRECORD\n" +
                "set REPORTSOURCEID = '" + newQcId + "',\n     " +
                "    VERSION                     = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "'" +
                " where ID IN (select ID\n" +
                "             from DGMOMPTQCREPORTRECORD\n" +
                "             where REPORTSOURCEID = '" + oldQcId + "') ";
    }

    private String updateQcResultSql(String newQcId, String oldQcId, String userName) {
        return " update DGMOMPTQCTYPEINRESULT\n" +
                "set QCRELATIONID = '" + newQcId + "',\n  " +
                "    VERSION                     = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "' " +
                " where ID IN (select ID\n" +
                "             from DGMOMPTQCTYPEINRESULT\n" +
                "             where QCRELATIONID = '" + oldQcId + "') ";
    }

    private String bdFormTsakId(String id, String momDispatcherOrderId, String type) {
        return " SELECT ID MOMQCTASKID,\n" +
                "       QCFORMTEMPLATENAME,\n" +
                "       QCFORMTEMPLATEID\n" +
                "FROM DGMOMPTWELDQCTASK\n" +
                "WHERE DISPATCHORDERID IN (select MOMDISPATCHERORDERID\n" +
                "                          from DGMOMPTDGMOMGLSYMRCLLCMXB\n" +
                "                          where MOMDATASTATE = 0\n" +
                "                            and PARENTID = '" + id + "'\n" +
                "                            and MOMDISPATCHERORDERID != '" + momDispatcherOrderId + "')\n" +
                "  AND QCTASKTYPE = '" + type + "' ";
    }

    private String pdIsDispatcherOrderIdSql(String momDispatcherOrderId) {
        return " SELECT DISPATCHORDERID\n" +
                "FROM DGMOMPTWELDQCTASK\n" +
                "WHERE ID = '" + momDispatcherOrderId + "' ";
    }

    private String getQcTaskIsComplete(String qcTaskId) {
        return " select ID MOMQCTASKID\n" +
                "from DGMOMPTWELDQCTASK\n" +
                "where ID = '" + qcTaskId + "'\n" +
                "  and TASKSTATUS = '4' ";
    }

    public void resetDispatcherData(HeatTreatmentAppChildVo childVo, String userName) throws Exception {
        String dispatcherOrderId = childVo.getMomDispatcherOrderId();
        String dispatcherDetailId = childVo.getMomDispatcherDetailId();

        //更新派工单状态，数量
        String sql1 = "update DGMOMPTDISPATCHORDER\n" +
                "set MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                "    PRODUCTIONSTATUS = '0',\n" +
                "    FINISHEDNUM = 0\n" +
                "where ID = '" + dispatcherOrderId + "'";
        //更新派工单明细状态，数量
        String sql2 = "update DGMOMPTDISPATCHORDERDETAIL\n" +
                "set MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                "    REPORTSTATUS = '0',\n" +
                "    REPORTQTY = 0\n" +
                "where ID = '" + dispatcherDetailId + "'";
        //更新报工记录表数据状态
        String sql3 = "update DGMOMPTDGMOMGLSCZXBZBG set  MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "                                   MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                "                                   MOMDATASTATE = 1\n" +
                "where MOMDISPATCHORDERDETAIL = '" + dispatcherDetailId + "'";
        //更新报工记录明细表数据状态
        String sql4 = "update DGMOMPTDGMOMHQYBZBGDMX\n" +
                "set MOMCREATEEDIT_LASTCHANGEDON = sysdate,\n" +
                "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                "    MOMDATASTATE = 1\n" +
                "where PARENTID in (select ID\n" +
                "                   from DGMOMPTDGMOMGLSCZXBZBG\n" +
                "                   where MOMDATASTATE = 0\n" +
                "                     and MOMDISPATCHORDERDETAIL = '" + dispatcherDetailId + "')";

        // 顺序执行
        getBqlExecuter().executeBqlStatement(sql4);
        getBqlExecuter().executeBqlStatement(sql3);
        getBqlExecuter().executeBqlStatement(sql2);
        getBqlExecuter().executeBqlStatement(sql1);
    }


    // 工具方法
    private void setProperty(ModifyChangeDetail change, HeatTreatmentAppChildVo vo) {
        change.getPropertyChanges().put("MomLayerNumber", vo.getMomLayerNumber());
        change.getPropertyChanges().put("MomXBKId", vo.getMomXBKId());
        change.getPropertyChanges().put("MomHeatTreatmentNum", vo.getMomHeatTreatmentNum());
        change.getPropertyChanges().put("MomDispatcherOrderId", vo.getMomDispatcherOrderId());
        change.getPropertyChanges().put("MomDispatcherDetailId", vo.getMomDispatcherDetailId());
        change.getPropertyChanges().put("MomStyleNumber", vo.getMomStyleNumber());
        change.getPropertyChanges().put("MomPosition", vo.getMomPosition());
        change.getPropertyChanges().put("MomSpotCheckScreen", vo.getMomSpotCheckScreen());
        change.getPropertyChanges().put("MomMaterial", vo.getMomMaterial());
        change.getPropertyChanges().put("MomSpecifications", vo.getMomSpecifications());
    }

    private AssociationInfo buildAssociation(String key, String value) {
        AssociationInfo info = new AssociationInfo();
        info.setValue(key, value);
        return info;
    }

   /* @Override
    public Result<?> modifyHeatTreatmentAfterCompletion(HeatTreatmentAppMainVo heatTreatmentAppMainVo) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (heatTreatmentAppMainVo == null) {
                throw new Exception("参数不能为空！");
            }
            IStandardLcp rclLCLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.RCLLCBMETAID.getMetaId());
            IStandardLcp ydjcLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.YDJCBMETAID.getMetaId());
            IStandardLcp zzLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.ZZMETAID.getMetaId());
            IStandardLcp dispatcherDetailLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERDETIALMETAID.getMetaId());
            IStandardLcp dispatcherOrderLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
            IStandardLcp reportWorkLcp = LcpUtil.getLcpByMetaId(EntityIdEnum.REPORTWORKMETAID.getMetaId());
            String userId = CAFContext.current.getCurrentSession().getUserId();
            String userName = CAFContext.current.getCurrentSession().getUserName();
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            String date = format.format(new Date());
            List<HeatTreatmentAppChildVo> list = heatTreatmentAppMainVo.getHeatTreatmentAppChildVoList();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(heatTreatmentAppMainVo.getId());
            for (HeatTreatmentAppChildVo childVo : list) {
                //直接新增数据+手动报工+新增在制品
                if (childVo.getId() == null || "".equals(childVo.getId())) {
                    //先生成热处理炉次数据
                    IEntityData childData = rclLCLcp.retrieveDefaultChild(RCLLCMX_CODES, Arrays.asList(heatTreatmentAppMainVo.getId()));
                    ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                    childChange.getPropertyChanges().put("MomLayerNumber", childVo.getMomLayerNumber());
                    childChange.getPropertyChanges().put("MomXBKId", childVo.getMomXBKId());
                    childChange.getPropertyChanges().put("MomHeatTreatmentNum", childVo.getMomHeatTreatmentNum());
                    childChange.getPropertyChanges().put("MomDispatcherOrderId", childVo.getMomDispatcherOrderId());
                    childChange.getPropertyChanges().put("MomDispatcherDetailId", childVo.getMomDispatcherDetailId());
                    childChange.getPropertyChanges().put("MomStyleNumber", childVo.getMomStyleNumber());
                    childChange.getPropertyChanges().put("MomPosition", childVo.getMomPosition());
                    childChange.getPropertyChanges().put("MomSpotCheckScreen", childVo.getMomSpotCheckScreen());
                    childChange.getPropertyChanges().put("MomMaterial", childVo.getMomMaterial());
                    childChange.getPropertyChanges().put("MomSpecifications", childVo.getMomSpecifications());
                    mainChange.addChildChangeSet(RCLLCMXCODE, childChange);
                    rclLCLcp.modify(mainChange);
                    //扣除原在制品
                    IEntityData zzData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
                    ModifyChangeDetail zzChange = new ModifyChangeDetail(childVo.getMomXBKId());
                    Integer number = Integer.valueOf(childVo.getMomHeatTreatmentNum() == null ? "0" : childVo.getMomHeatTreatmentNum());
                    Integer momNumber = Integer.valueOf(zzData.getValue("MomNumber") == null ? "0" : zzData.getValue("MomNumber").toString());
                    if (momNumber < 1) {
                        throw new Exception("线边库库存不足,id为：" + zzData.getID());
                    }
                    zzChange.getPropertyChanges().put("MomNumber", momNumber - number);
                    zzLcp.modify(zzChange);
                    zzLcp.save();
                    //更新焊缝任务表
                    String momBatchNo = zzData.getValue("MomBatchNo").toString();
                    String sql = updateWeldQCTask(childVo.getMomDispatcherOrderId(), userId, userName, momBatchNo);
                    getBqlExecuter().executeBqlStatement(sql);
                    //走报工逻辑
                    String momDispatcherOrderId = childVo.getMomDispatcherOrderId();
                    IEntityData dispatcherOrderData = dispatcherOrderLcp.retrieve(momDispatcherOrderId).getData();
                    String reportingWorker = (String) dispatcherOrderData.getValue("reportingWorker");
                    if (reportingWorker != null && !"".equals(reportingWorker)) {
                        if (!reportingWorker.contains(userName + "," + date)) {
                            reportingWorker = reportingWorker + ";" + userName + "," + date;
                        }
                    } else {
                        reportingWorker = userName + "," + date + ";";
                    }
                    String dispatcherDetailId = childVo.getMomDispatcherDetailId();
                    IEntityData reportWorkData = reportWorkLcp.retrieveDefault();
                    ModifyChangeDetail reportWorkChange = new ModifyChangeDetail(reportWorkData.getID());
                    AssociationInfo DispatchOrderDetailAssociationInfo = new AssociationInfo();
                    DispatchOrderDetailAssociationInfo.setValue("MomDispatchOrderDetail", dispatcherDetailId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrderDetail", DispatchOrderDetailAssociationInfo);
                    String batchComponentOrderId = dispatcherOrderData.getValue("batchComponentOrderId").toString();
                    AssociationInfo PartOrderAssociationInfo = new AssociationInfo();
                    PartOrderAssociationInfo.setValue("MomPartOrder", batchComponentOrderId);
                    reportWorkChange.getPropertyChanges().put("MomPartOrder", PartOrderAssociationInfo);
                    reportWorkChange.getPropertyChanges().put("MomCompletedQuantNo", "1");
                    reportWorkChange.getPropertyChanges().put("MomEndTime", new Date());
                    AssociationInfo DispatchOrderAssociationInfo = new AssociationInfo();
                    DispatchOrderAssociationInfo.setValue("MomDispatchOrder", momDispatcherOrderId);
                    reportWorkChange.getPropertyChanges().put("MomDispatchOrder", DispatchOrderAssociationInfo);
                    IEntityData reportWorkMXData = reportWorkLcp.retrieveDefaultChild(BZBG_CODES, Collections.singletonList(reportWorkData.getID()));
                    ModifyChangeDetail bgChildChange = new ModifyChangeDetail(reportWorkMXData.getID());
                    AssociationInfo EmployeeAssociationInfo = new AssociationInfo();
                    EmployeeAssociationInfo.setValue("MomEmployeeId", userId);
                    bgChildChange.getPropertyChanges().put("MomEmployeeId", EmployeeAssociationInfo);
                    reportWorkChange.addChildChangeSet(BZBGMXCODE, bgChildChange);
                    reportWorkLcp.modify(reportWorkChange);
                    if (dispatcherDetailId != null && !"".equals(dispatcherDetailId)) {
                        ModifyChangeDetail detailChange = new ModifyChangeDetail(dispatcherDetailId);
                        detailChange.getPropertyChanges().put("reportStatus", "2");
                        detailChange.getPropertyChanges().put("reportQty", new BigDecimal("1"));
                        dispatcherDetailLcp.modify(detailChange);
                    }
                    ModifyChangeDetail dispatchOrderChange = new ModifyChangeDetail(momDispatcherOrderId);
                    dispatchOrderChange.getPropertyChanges().put("reportingWorker", reportingWorker);
                    dispatchOrderChange.getPropertyChanges().put("productionStatus", "2");
                    dispatchOrderChange.getPropertyChanges().put("finishedNum", new BigDecimal("1"));
                    dispatcherOrderLcp.modify(dispatchOrderChange);
                    //新增在制品，形式为热处理管屏
                    IEntityData xbkOldData = zzLcp.retrieve(childVo.getMomXBKId()).getData();
                    IEntityData newData = zzLcp.retrieveDefault();
                    IEntityData xbkNewData = zzLcp.clone(xbkOldData.getID(), newData.getID(), null);
                    ModifyChangeDetail xbkNewChange = new ModifyChangeDetail(xbkNewData.getID());
                    //热处理管屏
                    AssociationInfo EmployeeAssociationInfo1 = new AssociationInfo();
                    EmployeeAssociationInfo1.setValue("MomReportingWorkers", userId);
                    xbkNewChange.getPropertyChanges().put("MomReportingWorkers", EmployeeAssociationInfo1);
                    xbkNewChange.getPropertyChanges().put("MomExtensionForm", xbkOldData.getValue("MomExtensionForm"));
                    xbkNewChange.getPropertyChanges().put("MomMaterialQuality", xbkOldData.getValue("MomMaterialQuality"));
                    xbkNewChange.getPropertyChanges().put("MomSpecifications", xbkOldData.getValue("MomSpecifications"));
                    xbkNewChange.getPropertyChanges().put("MomMaterialForm", "3");
                    xbkNewChange.getPropertyChanges().put("MomRelatedProcesses", "热处理");
                    xbkNewChange.getPropertyChanges().put("MomNumber", Integer.valueOf("1"));
                    xbkNewChange.getPropertyChanges().put("Workshopld", EntityIdEnum.WORK_SHOP_ID_103.getMetaId());
                    zzLcp.modify(xbkNewChange);
                }//删除
                else {
                    if (childVo.getMomDataState()) {
                        //先删除炉次明细数据
                        ModifyChangeDetail changeDetail = new ModifyChangeDetail(childVo.getId());
                        changeDetail.getPropertyChanges().put("MomDataState", true);
                        mainChange.addChildChangeSet(RCLLCMXCODE, changeDetail);
                        rclLCLcp.modify(mainChange);
                        //原线边库数量增加1，删除生成的xbk
                        ModifyChangeDetail oldXBKChange = new ModifyChangeDetail(childVo.getMomXBKId());
                        oldXBKChange.getPropertyChanges().put("MomNumber", 1);
                        zzLcp.modify(oldXBKChange);
                        String xbkSql = getNewXbkSql(childVo.getMomJobNumber(), childVo.getPartNumber(), childVo.getCompNumber(), childVo.getBatchNo());
                        Object o = getBqlExecuter().executeScalar(xbkSql);
                        if (o == null || "".equals(o)) {
                            throw new Exception("未查询到新生成的在制品数据,sql如下：" + xbkSql);
                        }
                        ModifyChangeDetail newXbkChange = new ModifyChangeDetail(o.toString());
                        newXbkChange.getPropertyChanges().put("MomDataState", true);
                        //热处理方式为 "2".equals(heatTreatmentAppMainVo.getMomHeatTreatmentMethod())查询ydjcmx中xbkid为当前xbkid的数据并查询状态是否为未检测，已检测提示不能删除已检测任务数据
                        if ("2".equals(heatTreatmentAppMainVo.getMomHeatTreatmentMethod())) {
                            String queryYDJCMXAndJGByXBKID = queryYDJCMXAndJGByXBKID(childVo.getMomXBKId());
                            Object id = getBqlExecuter().executeScalar(queryYDJCMXAndJGByXBKID);
                            if (id != null && !"".equals(id) && !"0".equals(id)) {
                                throw new Exception("任务已经检测过，不能删除！");
                            } else {
                                String sql = "update DGMOMPTDGMOMGLSYMYDJCBMX\n" +
                                        "set MOMDATASTATE                = 1,\n" +
                                        "    MOMCREATEEDIT_LASTCHANGEDBY = '" + userName + "',\n" +
                                        "    MOMCREATEEDIT_LASTCHANGEDON = sysdate\n" +
                                        "where MOMDATASTATE = 0\n" +
                                        "  and MOMXBKID = '" + childVo.getMomXBKId() + "'";
                                int i = getBqlExecuter().executeBqlStatement(sql);
                                if (i == 0) {
                                    throw new Exception("删除失败！" + sql);
                                }
                            }
                        }
                    }
                }
            }
            rclLCLcp.save();
            reportWorkLcp.save();
            dispatcherDetailLcp.save();
            dispatcherOrderLcp.save();
            zzLcp.save();
            return Result.OK("修改成功！");
        });
    }*/

    private String queryYDJCMXAndJGByXBKID(String momXBKId) {
        return " select\n" +
                "       COUNT(1)  COUNT\n" +
                "from DGMOMPTDGMOMGLSYMYDJCBMX m\n" +
                "         left join DGMOMPTDGMOMGLSYMYDJCJGB j on m.ID = j.MomYDJCMXId\n" +
                "where m.MOMDATASTATE = 0\n" +
                "  and m.MOMXBKID = '" + momXBKId + "'\n" +
                "  and j.ID is not null ";
    }

    private String getNewXbkSql(String momJobNumber, String partNumber, String compNumber, String batchNo) {
        return "select ID\n" +
                "from DGMOMPTDGMOMGLLJEJKGLXBK\n" +
                "where MOMDATASTATE = 0\n" +
                "  and MOMMATERIALFORM = '3'\n" +
                "  and MOMNUMBER > 0\n" +
                "  and MOMJOBNUMBER = '" + momJobNumber + "'\n" +
                "  and MOMPARTDRAWINGNUMBER = '" + compNumber + "'\n" +
                "  and MOMCOMPONENTDRAWINGNO = '" + partNumber + "'\n" +
                "  and MOMBATCHNO = '" + batchNo + "'";
    }

    private String getDispatcherSql(String momjobnumber, String mompartdrawingnumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select \n" +
                "       COUNT(CASE WHEN PRODUCTIONSTATUS = '2' THEN 1 END) AS COUNTSPECIFICVALUE,\n" +
                "       COUNT(*)                                           AS TOTALCOUNT\n" +
                "from DGMOMPTDISPATCHORDER\n" +
                "where HASDELETED = 0\n" +
                "  and JOBNUMBER = '" + momjobnumber + "'\n" +
                "  and PARTSDRAWINGNUMBER = '" + mompartdrawingnumber + "'\n" +
                "  and PROCESSNO in ('M511011301', 'M511011200') ");
        return sb.toString();
    }

    private String getHeatTreatmentAppDetailDataSql(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " l.MOMQCTASKID, " +
                " l.MOMQCTASKIDZJ, " +
                " rm.PARENTID MAINID, " +
                " rm.ID, " +
                " rm.MOMLAYERNUMBER, " +
                " rm.MOMDISPATCHERORDERID, " +
                " rm.MOMSTYLENUMBER," +
                " rm.MOMSPOTCHECKSCREEN," +
                " rm.MOMPOSITION," +
                " rm.MOMDISPATCHERDETAILID DISPATCHERDETAILID," +
                " x.ID XBKID, " +
                "      NVL(x.MOMJOBNUMBER, rm.JOBNUMBER)                                                         MOMJOBNUMBER,\n" +
                "       nvl(x.MOMPARTDRAWINGNUMBER, rm.PARTNUMBER)                                                MOMPARTDRAWINGNUMBER,\n" +
                "       nvl(x.MOMCOMPONENTDRAWINGNO, rm.COMPNUMBER)                                               MOMCOMPONENTDRAWINGNO,\n" +
                "       NVL(rm.MOMHEATTREATMENTNUM, '0')                                                          MOMHEATTREATMENTNUM,\n" +
                "       nvl(x.MOMBATCHNO, rm.BATCHNO) MOMBATCHNO,\n" +
                "       nvl(x.MOMMATERIALQUALITY,rm.MOMMATERIAL)  MOMMATERIALQUALITY,\n" +
                "       nvl(x.MOMSPECIFICATIONS, rm.MOMSPECIFICATIONS) MOMSPECIFICATIONS,\n" +
                "       nvl(x.MOMMATERIALFORM,rm.MATERIALFORM) MOMMATERIALFORM,\n" +
                "       rm.ISQUALIFIED," +
                " q.QCFORMTEMPLATENAME," +
                " q.QCFORMTEMPLATEID," +
                " q1.QCFORMTEMPLATENAME QCFORMTEMPLATENAMEZJ," +
                " q1.QCFORMTEMPLATEID QCFORMTEMPLATEIDZJ," +
                "  row_number() over (partition by  x.MOMJOBNUMBER,\n" +
                "       x.MOMCOMPONENTDRAWINGNO,\n" +
                "       x.MOMPARTDRAWINGNUMBER order by TO_NUMBER(REGEXP_REPLACE(x.MOMBATCHNO, '#', '')) ASC) XH  " +
                "FROM " +
                " DGMOMPTDGMOMGLSYMRCLLCMXB rm " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCB l ON l.ID = rm.PARENTID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON rm.MOMXBKID = x.ID  AND x.MOMDATASTATE = 0 " +
                " LEFT JOIN DGMOMPTWELDQCTASK q ON q.ID = l.MOMQCTASKIDZJ " +
                " LEFT JOIN DGMOMPTWELDQCTASK q1 ON q1.ID = l.MOMQCTASKID " +
                "WHERE " +
                " rm.MOMDATASTATE = 0  " +
                " AND rm.PARENTID = '" + mainId + "'" +
                " ORDER BY TO_NUMBER(REGEXP_REPLACE(x.MOMBATCHNO,'#','')) ASC ");
        return sb.toString();
    }

    private String getHeatTreatmentAppDetailZCBDataSql(String mainId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " l.MOMQCTASKID, " +
                " l.MOMQCTASKIDZJ, " +
                " rm.PARENTID MAINID, " +
                " rm.ID, " +
                " rm.MOMLAYERNUMBER, " +
                " rm.MOMDISPATCHERORDERID, " +
                " rm.MOMSTYLENUMBER," +
                " rm.MOMDISPATCHERDETAILID DISPATCHERDETAILID," +
                " x.ID XBKID, " +
                "      NVL(x.MOMJOBNUMBER, rm.JOBNUMBER)                                                         MOMJOBNUMBER,\n" +
                "       nvl(x.MOMPARTDRAWINGNUMBER, rm.PARTNUMBER)                                                MOMPARTDRAWINGNUMBER,\n" +
                "       nvl(x.MOMCOMPONENTDRAWINGNO, rm.COMPNUMBER)                                               MOMCOMPONENTDRAWINGNO,\n" +
                "       NVL(rm.MOMHEATTREATMENTNUM, '0')                                                          MOMHEATTREATMENTNUM,\n" +
                "       nvl(x.MOMBATCHNO, rm.BATCHNO) MOMBATCHNO,\n" +
                "       nvl(x.MOMMATERIALQUALITY,rm.MOMMATERIAL)  MOMMATERIALQUALITY,\n" +
                "       nvl(x.MOMSPECIFICATIONS, rm.MOMSPECIFICATIONS) MOMSPECIFICATIONS,\n" +
                "       nvl(x.MOMMATERIALFORM,rm.MATERIALFORM) MOMMATERIALFORM,\n" +
                "       rm.ISQUALIFIED," +
                " q.QCFORMTEMPLATENAME," +
                " q.QCFORMTEMPLATEID," +
                " q1.QCFORMTEMPLATENAME QCFORMTEMPLATENAMEZJ," +
                " q1.QCFORMTEMPLATEID QCFORMTEMPLATEIDZJ," +
                "  row_number() over (partition by  x.MOMJOBNUMBER,\n" +
                "       x.MOMCOMPONENTDRAWINGNO,\n" +
                "       x.MOMPARTDRAWINGNUMBER order by TO_NUMBER(REGEXP_REPLACE(x.MOMBATCHNO, '#', '')) ASC) XH  " +
                "FROM " +
                " DGMOMPTDGMOMGLSYMRCLLCZCB rm " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCB l ON l.ID = rm.PARENTID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON rm.MOMXBKID = x.ID  AND x.MOMDATASTATE = 0 " +
                " LEFT JOIN DGMOMPTWELDQCTASK q ON q.ID = l.MOMQCTASKIDZJ " +
                " LEFT JOIN DGMOMPTWELDQCTASK q1 ON q1.ID = l.MOMQCTASKID " +
                "WHERE " +
                " rm.MOMDATASTATE = 0  " +
                " AND rm.PARENTID = '" + mainId + "'" +
                " ORDER BY TO_NUMBER(REGEXP_REPLACE(x.MOMBATCHNO,'#','')) ASC ");
        return sb.toString();
    }

    private String getFurnaceEquipmentSql() {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " ID, " +
                " MOMEQUIPMENTNAME  " +
                "FROM " +
                " DGMOMPTDGMOMGLSYMXTSJSBTZ  " +
                "WHERE " +
                " MOMDATASTATE = 0  " +
                " AND MOMTYPENAME = '热处理' ");
        return sb.toString();
    }

    private String getHeatTreatmentMainChildDataSql(String partPlanOrderId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  s.ID PARTORDERPLANID, " +
                " o.ID COMPONENTORDERID, " +
                " b.ID COMPONENTBATCHORDERID, " +
                " o.COMPONENTDRAWINGNAME, " +
                " o.COMPONENTDRAWINGNUMBER, " +
                " b.BATCHNO, " +
                " NVL(r.MOMDISTRIBUTIONSTATUS,'0') MOMDISTRIBUTIONSTATUS, " +
                " NVL((SELECT MOMNUMBER FROM DGMOMPTDGMOMGLLJEJKGLXBK WHERE MOMDATASTATE = 0 AND o.JOBNUMBER = MOMJOBNUMBER  " +
                "  AND o.PARTSDRAWINGNUMBER =  MOMCOMPONENTDRAWINGNO AND o.COMPONENTDRAWINGNUMBER = MOMPARTDRAWINGNUMBER " +
                "  AND b.BATCHNO = MOMBATCHNO AND MOMMATERIALFORM = '2'),0) MOMNUMBER" +
                "FROM " +
                " DGMOMPTDGMOMGLCLFSCGL s " +
                " LEFT JOIN DGMOMPTCOMPONENTORDER o ON o.PARTORDERPLANID = s.ID " +
                " LEFT JOIN DGMOMPTDGFGMCOMPONENT q ON q.ID = o.COMPONENTGID " +
                " LEFT JOIN DGMOMPTCOMPONENTBATCHORDER b ON o.ID = b.COMPONENTORDERID  " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMRCL r ON r.MOMCOMPONENTORDERID = s.ID " +
                "WHERE " +
                " s.HASDELETED = 0  " +
                " AND o.HASDELETED = 0  " +
                " AND b.HASDELETED = 0 " +
                " AND UPPER( q.GYBZ ) LIKE '%R%'  " +
                " AND o.COMPONENTDRAWINGNAME LIKE '%管屏%' " +
                " AND s.ID = '" + partPlanOrderId + "' ");
        return sb.toString();
    }

    private String getHeatTreatmentMainDataSql(HeatTreatment heatTreatment) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " res.ID, " +
                " res.MOMJOBNUMBER, " +
                " res.MOMPARTSDRAWINGNUMBER, " +
                " res.MOMPARTSDRAWINGNAME, " +
                " res.MOMPROJECTNAME, " +
                " res.MOMPROJECTPLAN, " +
                " res.MOMPLANSTARTTIME, " +
                " res.MOMPLANENDTIME, " +
                " res.PLANNUMBER, " +
                " res.COMPLETENUMBER  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " a.*, " +
                " ROWNUM  " +
                "FROM " +
                " ( " +
                "SELECT " +
                " s.ID, " +
                " s.MOMJOBNUMBER, " +
                " s.MOMPARTSDRAWINGNUMBER, " +
                " s.MOMPARTSDRAWINGNAME, " +
                " s.MOMPROJECTNAME, " +
                " s.MOMPROJECTPLAN, " +
                " TO_CHAR ( r.MOMPLANSTARTTIME, 'YYYY-MM-DD HH24:MI:SS.FF' ) MOMPLANSTARTTIME, " +
                " TO_CHAR ( r.MOMPLANENDTIME, 'YYYY-MM-DD HH24:MI:SS.FF' ) MOMPLANENDTIME, " +
                " SUM( nvl ( r.MOMPLANNUMBER, 0 ) ) OVER ( PARTITION BY s.ID ) PLANNUMBER, " +
                " SUM( nvl ( r.MOMPLANCOMPLETENO, 0 ) ) OVER ( PARTITION BY s.ID ) COMPLETENUMBER, " +
                " ROW_NUMBER ( ) OVER ( PARTITION BY s.ID ORDER BY s.MOMJOBNUMBER ) RN  " +
                "FROM " +
                " DGMOMPTDGMOMGLCLFSCGL s " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMRCL r ON r.MOMCOMPONENTORDERID = s.ID  " +
                "WHERE " +
                " s.HASDELETED = 0  ");
        if (heatTreatment.getJobNumber() != null && !"".equals(heatTreatment.getJobNumber())) {
            sb.append(" AND s.MOMJOBNUMBER LIKE '%" + heatTreatment.getJobNumber() + "%' ");
        }
        if (heatTreatment.getPartsDrawingNumber() != null && !"".equals(heatTreatment.getPartsDrawingNumber())) {
            sb.append(" AND s.MOMPARTSDRAWINGNUMBER LIKE '%" + heatTreatment.getPartsDrawingNumber() + "%' ");
        }
        if (heatTreatment.getStartTime() != null && !"".equals(heatTreatment.getStartTime())) {
            sb.append(" AND TO_DATE(s.MOMPROJECTPLAN,'YYYY-MM-DD HH24:MI:SS') >= TO_DATE('" + heatTreatment.getStartTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (heatTreatment.getEndTime() != null && !"".equals(heatTreatment.getEndTime())) {
            sb.append(" AND TO_DATE(s.MOMPROJECTPLAN,'YYYY-MM-DD HH24:MI:SS') <= TO_DATE('" + heatTreatment.getEndTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        sb.append(" ) a  " +
                "WHERE " +
                " a.RN = 1  " +
                " ) res OFFSET (" + heatTreatment.getCurrentPage() + " -1) * " + heatTreatment.getPageSize() + " ROWS FETCH NEXT " + heatTreatment.getPageSize() + " ROWS ONLY ");
        return sb.toString();
    }
}
