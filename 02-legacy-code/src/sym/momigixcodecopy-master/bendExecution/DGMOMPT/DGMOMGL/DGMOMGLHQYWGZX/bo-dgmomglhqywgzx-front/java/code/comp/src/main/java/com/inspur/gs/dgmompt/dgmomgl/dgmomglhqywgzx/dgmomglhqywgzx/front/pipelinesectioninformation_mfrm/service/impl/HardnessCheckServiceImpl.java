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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.CommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.partsOutbound.service.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.CheckResultDto;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity.BjYdJcQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.queryEntity.YQQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.service.HardnessCheckService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.Result;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.DateConverter;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.LogUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.commons.utils.StringUtils;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author sym
 * @name HardnessCheckServiceImpl
 * @title null.java
 * @Date 2024:05:29 16:33:50
 **/
@Service
public class HardnessCheckServiceImpl extends BaseService implements HardnessCheckService {

    private static final ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);

    /**
     * 仪器查询
     *
     * @param yqQuery
     * @return
     */
    @Override
    public JSONObject getYQData(YQQuery yqQuery) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp yqpzLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.YQPZMETAID.getMetaId());
        try {
            ArrayList<FilterCondition> list = new ArrayList<>();
            EntityFilter filter = new EntityFilter();
            String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
            if (yqQuery != null) {
                String momIsOverdue = yqQuery.getMomIsOverdue();
//					超期时间大于当前时间
                if (momIsOverdue != null && momIsOverdue.equals("0")) {
                    FilterCondition filterCondition = new FilterCondition(0, "ValidityPeriod", ExpressCompareType.GreaterOrEqual, format.format(new Date()), 0, ExpressRelationType.And, ExpressValueType.Value);
                    list.add(filterCondition);
                }
//					超期时间小于于当前时间
                if (momIsOverdue != null && momIsOverdue.equals("1")) {
                    FilterCondition filterCondition = new FilterCondition(0, "ValidityPeriod", ExpressCompareType.LessOrEqual, format.format(new Date()), 0, ExpressRelationType.And, ExpressValueType.Value);
                    list.add(filterCondition);
                }
                if (yqQuery.getDetectionType() != null && !"".equals(yqQuery.getDetectionType())) {
                    FilterCondition filterCondition = new FilterCondition(0, "DetectionType", ExpressCompareType.Equal, yqQuery.getDetectionType(), 0, ExpressRelationType.And, ExpressValueType.Value);
                    list.add(filterCondition);
                }
                if (yqQuery.getTestingInstrumCode() != null && !"".equals(yqQuery.getTestingInstrumCode())) {
                    FilterCondition filterCondition = new FilterCondition(0, "TestingInstrumCode", ExpressCompareType.Equal, yqQuery.getTestingInstrumCode(), 0, ExpressRelationType.And, ExpressValueType.Value);
                    list.add(filterCondition);
                }
                if (yqQuery.getTestingInstrumName() != null && !"".equals(yqQuery.getTestingInstrumName())) {
                    FilterCondition filterCondition = new FilterCondition(0, "TestingInstrumName", ExpressCompareType.Equal, yqQuery.getTestingInstrumName(), 0, ExpressRelationType.And, ExpressValueType.Value);
                    list.add(filterCondition);
                }
                if (yqQuery.getTestingInstrumType() != null && !"".equals(yqQuery.getTestingInstrumType())) {
                    FilterCondition filterCondition = new FilterCondition(0, "TestingInstrumType", ExpressCompareType.Equal, yqQuery.getTestingInstrumType(), 0, ExpressRelationType.And, ExpressValueType.Value);
                    list.add(filterCondition);
                }
                FilterCondition filterCondition = new FilterCondition(0, "workshop", ExpressCompareType.In, defaultCJInfo, 0, ExpressRelationType.And, ExpressValueType.Value);
                list.add(filterCondition);
                filter.addFilterConditions(list);
            }
            if (!filter.getFilterConditions().isEmpty()) {
                filter.getFilterConditions().get(filter.getFilterConditions().size() - 1).setRelation(ExpressRelationType.Empty);
            }
            List<IEntityData> data = yqpzLcp.query(filter);
            JS.put("data", data);
        } catch (Exception e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    private String getYQSql(YQQuery yqQuery) {
        StringBuilder sb = new StringBuilder();
        sb.append("");
        return sb.toString();
    }

    /**
     * 获取部件硬度检测列表数据
     *
     * @param bjYdJcQuery
     * @return
     */
    @Override
    public JSONObject getBjYdJcDataList(BjYdJcQuery bjYdJcQuery) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainSql = getYDJCMainListSql(bjYdJcQuery);
            List<BjYdJcDataVo> result = getBqlExecuter().executeSelectStatement(mainSql,
                    new BaseConvertToList<BjYdJcDataVo>() {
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

    private String getYDJCMainListSql(BjYdJcQuery bjYdJcQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT ID, " +
                "       MOMJOBNUMBER, " +
                "       MOMPARTNUMBER, " +
                "       MOMSCREENSTOTAL, " +
                "       MOMSCREENSCHECKED " +
                " FROM DGMOMPTDGMOMGLSYMBJYDJCB " +
                " WHERE MOMDATASTATE = 0   AND MOMEXECUTIONSTATUS != '2' AND MOMWORKSHOPID IN (" + defaultCJInfo + ") ");
        if (bjYdJcQuery.getJobNumber() != null && !"".equals(bjYdJcQuery.getJobNumber())) {
            sb.append("  AND MOMJOBNUMBER LIKE '%" + bjYdJcQuery.getJobNumber() + "%' ");
        }
        if (bjYdJcQuery.getPartNumber() != null && !"".equals(bjYdJcQuery.getPartNumber())) {
            sb.append("  AND MOMPARTNUMBER LIKE '%" + bjYdJcQuery.getPartNumber() + "%' ");
        }
        if (bjYdJcQuery.getMomExecutionStatus() != null && !"".equals(bjYdJcQuery.getMomExecutionStatus())) {
            sb.append(" AND MOMEXECUTIONSTATUS = '" + bjYdJcQuery.getMomExecutionStatus() + "' ");
        }
        return sb.toString();
    }

    /**
     * 完成检验
     *
     * @param mainIds
     * @return
     */
    @Override
    public JSONObject completeCheck(List<String> mainIds) {
        JSONObject JS = new JSONObject();
        JS.put("info", "完成检验成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报工单表的beId
        IStandardLcp bjydjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BJYDJCBMETAID.getMetaId());
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (mainIds == null || mainIds.size() == 0) {
                throw new Exception("请选择需要完成的数据！");
            }
            for (String mainId : mainIds) {
                ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                detail.getPropertyChanges().put("MomExecutionStatus", "1");
                bjydjcLcp.modify(detail);
            }
            bjydjcLcp.save();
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
     * 获取硬度检测主表任务
     *
     * @param bjYdJcQuery
     * @return
     */
    @Override
    public JSONObject getYDJCMainList(BjYdJcQuery bjYdJcQuery) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取列表数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String getYDJCByQuerySql = getYDJCByQuery(bjYdJcQuery);
            String countSql = getYDJCByQueryCountSql(bjYdJcQuery);
            Object o = getBqlExecuter().executeScalar(countSql);
            List<YDJCDataVo> result = getBqlExecuter().executeSelectStatement(getYDJCByQuerySql,
                    new BaseConvertToList<YDJCDataVo>() {
                    });
            JS.put("data", result);
            JS.put("total", o);
        } catch (Throwable e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    private String getYDJCByQueryCountSql(BjYdJcQuery bjYdJcQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT COUNT(1) COUNT " +
                " FROM DGMOMPTDGMOMGLSYMYDJCB y " +
                "    LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCB r ON y.MOMRCLLCID = r.ID " +
                " WHERE y.MOMDATASTATE = 0 " +
                "  AND r.MOMDATASTATE = 0 AND r.MOMWORKSHOPID IN (" + defaultCJInfo + ") ");
        if (bjYdJcQuery.getJobNumber() != null && !"".equals(bjYdJcQuery.getJobNumber())) {
            sb.append(" AND y.MOMPARTINFO LIKE '%" + bjYdJcQuery.getJobNumber() + "%' ");
        }
        if (bjYdJcQuery.getMomExecutionStatus() != null && !"".equals(bjYdJcQuery.getMomExecutionStatus())) {
            sb.append(" AND y.MOMEXECUTIONSTATUS = '" + bjYdJcQuery.getMomExecutionStatus() + "' ");
        }
        if (bjYdJcQuery.getPartNumber() != null && !"".equals(bjYdJcQuery.getPartNumber())) {
            sb.append(" AND y.MOMPARTINFO LIKE '%" + bjYdJcQuery.getPartNumber() + "%' ");
        }
        if (bjYdJcQuery.getFurnaceBatch() != null && !"".equals(bjYdJcQuery.getFurnaceBatch())) {
            sb.append(" AND r.MOMFURNACEBATCH LIKE '%" + bjYdJcQuery.getFurnaceBatch() + "%' ");
        }
        if (bjYdJcQuery.getStartTime() != null && !"".equals(bjYdJcQuery.getStartTime())) {
            sb.append(" AND r.MOMHEATTREATMENTTIME >= TO_DATE( '" + bjYdJcQuery.getStartTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (bjYdJcQuery.getEndTime() != null && !"".equals(bjYdJcQuery.getEndTime())) {
            sb.append(" AND r.MOMHEATTREATMENTTIME <= TO_DATE('" + bjYdJcQuery.getEndTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        return sb.toString();
    }

    /**
     * 根据主表ID和工号部件号查询详情
     *
     * @param jsonObject
     * @return
     */
    @Override
    public JSONObject getDetailData(JSONObject jsonObject) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取详情数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String mainId = jsonObject.get("mainId").toString();
            String jobNumber = jsonObject.get("jobNumber").toString();
            String partNumber = jsonObject.get("partNumber").toString();
            String getDetailSql = getDetailDataSql(mainId, jobNumber, partNumber);
            List<YDJCMXDataVo> result = getBqlExecuter().executeSelectStatement(getDetailSql, new BaseConvertToList<YDJCMXDataVo>() {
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
     * 新增检测结果 102
     *
     * @param furnaceBatch
     * @return
     */
    @Override
    public JSONObject getAddCheckResult102(String furnaceBatch) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取新增检测结果数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
           /* String xbkId = (String) jsonObject.get("xbkId");
            String getLevelCodeByXbkIdSql = getLevelCodeByXbkId(xbkId);
            List<AddCheckResultVo> res = getBqlExecuter().executeSelectStatement(getLevelCodeByXbkIdSql, new BaseConvertToList<AddCheckResultVo>() {
            });
            if (res.size() == 0) {
                throw new Exception("根据线边库Id未查询到层级码");
            }
            List<AddCheckResultVo> arrayList = new ArrayList<>();
            for (AddCheckResultVo data : res) {
                String levelCode = data.getID();
                String momBatchNo = data.getMOMBATCHNO();
                String checkResultSql = getAddCheckResultSql(levelCode);
                List<AddCheckResultVo> result = getBqlExecuter().executeSelectStatement(checkResultSql, new BaseConvertToList<AddCheckResultVo>() {
                });
                if (CollectionUtils.isEmpty(result)) {
                    throw new Exception("未查询到需要填写检查结果的数据！");
                }
                result.stream().forEach(e -> {
//                    e.setID(UUID.randomUUID().toString());
                    e.setMOMBATCHNO(momBatchNo);
                    arrayList.add(e);
                });
            }*/
            String checkResultSql = getAddCheckResult102Sql(furnaceBatch);
            List<AddCheckResultVo> result = getBqlExecuter().executeSelectStatement(checkResultSql, new BaseConvertToList<AddCheckResultVo>() {
            });
         /*   String str = "";
            if (result == null || result.size() == 0) {
                String sql = getMRLInfoSql(furnaceBatch);
                List<AddCheckResultVo> addCheckResultVoList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<AddCheckResultVo>() {
                });
                if (addCheckResultVoList != null && addCheckResultVoList.size() != 0) {
                    str = addCheckResultVoList.stream().map(e -> e.getMRL()).collect(Collectors.joining(","));
                }
                JS.put("info", "请维护材质的上下限值和补偿值数据！---" + str);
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

    private String getMRLInfoSql(String furnaceBatch) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select distinct pfmx.MOMMATERIAL MRL\n" +
                "from DGMOMPTDGMOMGLSYMRCLLCB rcllc,\n" +
                "     DGMOMPTDGMOMGLSYMRCLLCMXB rcllcmx,\n" +
                "     DGMOMPTDGMOMGLLJEJKGLXBK xbk,\n" +
                "     DGMOMPTCOMPONENTBATCHORDER mcob,\n" +
                "     DGMOMPTCOMPONENTORDER mco,\n" +
                "     DGMOMPTMOMGLLJWLGLPLJLB pljlb,\n" +
                "     DGMOMPTDGMOMGLLXWLGLLJPFB pfb,\n" +
                "     DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx,\n" +
                "     DGMOMPTDGMOMGLHQYCZGL czgl,\n" +
                "     DGMOMPTDGMOMGLSYMYDYSZ bcz\n" +
                "where rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'\n" +
                "  and rcllc.ID = rcllcmx.PARENTID\n" +
                "  and rcllcmx.MOMXBKID = xbk.ID\n" +
                "  and xbk.MOMBATCHPRODUCTIONORDERID = mcob.ID\n" +
                "  and mcob.COMPONENTORDERID = mco.COMPONENTORDERPID\n" +
                "  and mco.ljlb = '管圈'\n" +
                "  and mco.PARTORDERPLANID = pljlb.MOMPRODUCTIONORDERID\n" +
                "  and pljlb.ID = pfb.MOMPLJLBID\n" +
                "  and mco.COMPONENTDRAWINGNUMBER = pfb.MOMCOMPONENTDRAWINGNO\n" +
                "  and pfb.ID = pfmx.PARENTID\n" +
                "  and czgl.MOMWORKSHOP = '14720016-072c-4752-8a16-d37d1ad866af'\n" +
                "  and bcz.MOMDATASTATE = '0'\n" +
                "  and czgl.MOMISYDCHECK = '1'\n" +
                "");
        return sb.toString();
    }

    private String getAddCheckResult102Sql(String furnaceBatch) {
        StringBuilder sb = new StringBuilder();
        sb.append(" WITH all_jobs_with_comp AS (SELECT DISTINCT xbk.MOMJOBNUMBER,\n" +
                "                                            bcz.MOMHARDNESSTOP,\n" +
                "                                            bcz.MOMHARDNESSBOT,\n" +
                "                                            bcz.MOMHARDNESSBC,\n" +
                "                                            c.MOMMATERIALQUALITY,\n" +
                "                                            'φ' || bcz.MOMOUTSIDEDIAMETER || '×' || bcz.MOMWALLTHICKNESS SPECIFICATIONS\n" +
                "                            FROM DGMOMPTDGMOMGLSYMRCLLCB rcllc\n" +
                "                                     JOIN DGMOMPTDGMOMGLSYMRCLLCMXB rcllcmx ON rcllc.ID = rcllcmx.PARENTID\n" +
                "                                     JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON rcllcmx.MOMXBKID = xbk.ID\n" +
                "                                     LEFT JOIN DGMOMPTDGMOMGLSYMYDYSZ bcz ON xbk.MOMJOBNUMBER = bcz.MOMJOBNUMBER\n" +
                "                                     left join DGMOMPTDGMOMGLHQYCZGL c on c.id = bcz.MOMCZGLID\n" +
                "                            WHERE rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'\n" +
                "                              AND bcz.MOMDATASTATE = '0'\n" +
                "                              AND bcz.MOMWORKSHOP = '" + EntityIdEnum.WORK_SHOP_ID_102.getMetaId() + "'),\n" +
                "     comp_stats AS (SELECT DISTINCT MOMJOBNUMBER, MOMMATERIALQUALITY, SPECIFICATIONS\n" +
                "                    FROM all_jobs_with_comp\n" +
                "                    WHERE MOMHARDNESSTOP IS NOT NULL\n" +
                "                       OR MOMHARDNESSBOT IS NOT NULL\n" +
                "                       OR MOMHARDNESSBC IS NOT NULL),\n" +
                "     bcz_job AS (SELECT bcz.MOMJOBNUMBER,\n" +
                "                        czgl.MOMMATERIALQUALITY,\n" +
                "                        bcz.MOMHARDNESSTOP,\n" +
                "                        bcz.MOMHARDNESSBOT,\n" +
                "                        bcz.MOMHARDNESSBC,\n" +
                "                        bcz.MOMOUTSIDEDIAMETER,\n" +
                "                        bcz.MOMWALLTHICKNESS,\n" +
                "                        'φ' || bcz.MOMOUTSIDEDIAMETER || '×' || bcz.MOMWALLTHICKNESS SPECIFICATIONS\n" +
                "                 FROM DGMOMPTDGMOMGLSYMYDYSZ bcz\n" +
                "                          JOIN DGMOMPTDGMOMGLHQYCZGL czgl ON czgl.ID = bcz.MOMCZGLID\n" +
                "                 WHERE bcz.MOMDATASTATE = '0'\n" +
                "                   AND bcz.MOMWORKSHOP = '" + EntityIdEnum.WORK_SHOP_ID_102.getMetaId() + "'\n" +
                "                   and bcz.MOMJOBNUMBER is null)\n" +
                "SELECT DISTINCT xbk.ID,\n" +
                "                xbk.MOMJOBNUMBER,\n" +
                "                xbk.MOMCOMPONENTDRAWINGNO,\n" +
                "                xbk.MOMPARTDRAWINGNUMBER,\n" +
                "                xbk.MOMBATCHNO,\n" +
                "                xbk.MOMBATCHPRODUCTIONORDERID,\n" +
                "                pfmx.MOMMATERIAL      AS MRL,\n" +
                "                pfmx.MOMSPECIFICATION AS SPECIFICATIONS,\n" +
                "                CASE\n" +
                "                    WHEN (SELECT count(1)\n" +
                "                          FROM comp_stats\n" +
                "                          WHERE xbk.MOMJOBNUMBER = MOMJOBNUMBER\n" +
                "                            and pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                            and pfmx.MOMSPECIFICATION = SPECIFICATIONS) >= 1\n" +
                "                        THEN\n" +
                "                            (SELECT MOMHARDNESSTOP FROM all_jobs_with_comp where ROWNUM = 1)\n" +
                "                    WHEN (SELECT count(1)\n" +
                "                          FROM comp_stats\n" +
                "                          WHERE xbk.MOMJOBNUMBER = MOMJOBNUMBER\n" +
                "                            and pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                            and pfmx.MOMSPECIFICATION = SPECIFICATIONS) = 0 and (SELECT count(1)\n" +
                "                                                                                 FROM bcz_job\n" +
                "                                                                                 WHERE pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                                                                                   and pfmx.MOMSPECIFICATION = SPECIFICATIONS) >\n" +
                "                                                                                0\n" +
                "                        THEN\n" +
                "                        (SELECT max(MOMHARDNESSTOP) MOMHARDNESSTOP\n" +
                "                         FROM bcz_job\n" +
                "                         WHERE pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                           and pfmx.MOMSPECIFICATION = SPECIFICATIONS)\n" +
                "                    else\n" +
                "                        null\n" +
                "                    END                  MOMHARDNESSTOP,\n" +
                "                CASE\n" +
                "                    WHEN (SELECT count(1)\n" +
                "                          FROM comp_stats\n" +
                "                          WHERE xbk.MOMJOBNUMBER = MOMJOBNUMBER\n" +
                "                            and pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                            and pfmx.MOMSPECIFICATION = SPECIFICATIONS) >= 1\n" +
                "                        THEN\n" +
                "                            (SELECT MOMHARDNESSBOT FROM all_jobs_with_comp where ROWNUM = 1)\n" +
                "                    WHEN (SELECT count(1)\n" +
                "                          FROM comp_stats\n" +
                "                          WHERE xbk.MOMJOBNUMBER = MOMJOBNUMBER\n" +
                "                            and pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                            and pfmx.MOMSPECIFICATION = SPECIFICATIONS) = 0 and (SELECT count(1)\n" +
                "                                                                                 FROM bcz_job\n" +
                "                                                                                 WHERE pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                                                                                   and pfmx.MOMSPECIFICATION = SPECIFICATIONS) >\n" +
                "                                                                                0\n" +
                "                        THEN\n" +
                "                        (SELECT max(MOMHARDNESSBOT) MOMHARDNESSBOT\n" +
                "                         FROM bcz_job\n" +
                "                         WHERE pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                           and pfmx.MOMSPECIFICATION = SPECIFICATIONS)\n" +
                "                    else\n" +
                "                        null\n" +
                "                    END                  MOMHARDNESSBOT,\n" +
                "                CASE\n" +
                "                    WHEN (SELECT count(1)\n" +
                "                          FROM comp_stats\n" +
                "                          WHERE xbk.MOMJOBNUMBER = MOMJOBNUMBER\n" +
                "                            and pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                            and pfmx.MOMSPECIFICATION = SPECIFICATIONS) >= 1\n" +
                "                        THEN\n" +
                "                            (SELECT MOMHARDNESSBC FROM all_jobs_with_comp where ROWNUM = 1)\n" +
                "                    WHEN (SELECT count(1)\n" +
                "                          FROM comp_stats\n" +
                "                          WHERE xbk.MOMJOBNUMBER = MOMJOBNUMBER\n" +
                "                            and pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                            and pfmx.MOMSPECIFICATION = SPECIFICATIONS) = 0 and (SELECT count(1)\n" +
                "                                                                                 FROM bcz_job\n" +
                "                                                                                 WHERE pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                                                                                   and pfmx.MOMSPECIFICATION = SPECIFICATIONS) >\n" +
                "                                                                                0\n" +
                "                        THEN\n" +
                "                        (SELECT max(MOMHARDNESSBC) MOMHARDNESSBC\n" +
                "                         FROM bcz_job\n" +
                "                         WHERE pfmx.MOMMATERIAL = MOMMATERIALQUALITY\n" +
                "                           and pfmx.MOMSPECIFICATION = SPECIFICATIONS)\n" +
                "                    else\n" +
                "                        null\n" +
                "                    END                  MOMHARDNESSBC\n" +
                "FROM DGMOMPTDGMOMGLSYMRCLLCB rcllc\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCMXB rcllcmx ON rcllc.ID = rcllcmx.PARENTID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON rcllcmx.MOMXBKID = xbk.ID\n" +
                "         LEFT JOIN DGMOMPTCOMPONENTBATCHORDER mcob ON xbk.MOMBATCHPRODUCTIONORDERID = mcob.ID\n" +
                "         LEFT JOIN DGMOMPTCOMPONENTORDER mco ON mcob.COMPONENTORDERID = mco.COMPONENTORDERPID\n" +
                "         LEFT JOIN DGMOMPTMOMGLLJWLGLPLJLB pljlb ON mco.PARTORDERPLANID = pljlb.MOMPRODUCTIONORDERID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFB pfb\n" +
                "                   ON (pljlb.ID = pfb.MOMPLJLBID AND mco.COMPONENTDRAWINGNUMBER = pfb.MOMCOMPONENTDRAWINGNO)\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLXWLGLLJPFBMX pfmx ON pfb.ID = pfmx.PARENTID\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYCZGL czgl\n" +
                "                   ON (pfmx.MOMMATERIAL = czgl.MOMMATERIALQUALITY OR pfmx.MOMMATERIAL = czgl.MomYTHMaterial)\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMYDYSZ bcz ON (czgl.ID = bcz.MOMCZGLID AND bcz.MOMDATASTATE = '0')\n" +
                "--          LEFT JOIN all_jobs_with_comp cd ON cd.MOMJOBNUMBER = xbk.MOMJOBNUMBER\n" +
                "WHERE rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'\n" +
                "  AND mco.ljlb = '管圈'\n" +
                "  AND czgl.MOMWORKSHOP = '" + EntityIdEnum.WORK_SHOP_ID_102.getMetaId() + "'\n" +
                "  AND czgl.MOMISYDCHECK = '1'\n" +
                "  AND pfmx.MOMSPECIFICATION = 'φ' || BCZ.MOMOUTSIDEDIAMETER || '×' || BCZ.MOMWALLTHICKNESS\n" +
                "ORDER BY xbk.MOMJOBNUMBER,\n" +
                "         xbk.MOMCOMPONENTDRAWINGNO,\n" +
                "         xbk.MOMPARTDRAWINGNUMBER,\n" +
                "         xbk.MOMBATCHNO ");
        return sb.toString();
    }

    /**
     * 新增检测结果103
     *
     * @param furnaceBatch
     * @return
     */
    @Override
    public JSONObject getAddCheckResult103(String furnaceBatch) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取新增检测结果数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getAddCheckResult103Sql(furnaceBatch);
            List<AddCheckResultVo> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<AddCheckResultVo>() {
            });
            JS.put("data", res);
        } catch (Throwable e) {
            e.printStackTrace();
            JS.put("info", e.getLocalizedMessage());
            JS.put("status", 500);
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
        return JS;
    }

    private String getAddCheckResult103Sql(String furnaceBatch) {
        StringBuilder sb = new StringBuilder();
        sb.append(" \n" +
                "select x.ID,\n" +
                "       x.MOMBATCHNO,\n" +
                "       x.MOMMATERIALQUALITY MRL,\n" +
                "       x.MOMSPECIFICATIONS SPECIFICATIONS,\n" +
                "       x.MOMPARTDRAWINGNUMBER DRAWING,\n" +
                "       x.MOMCOMPONENTDRAWINGNO,\n" +
                "       r.MOMSPOTCHECKSCREEN,\n" +
                "       r.MOMPOSITION,\n" +
                "       x.MOMJOBNUMBER,\n" +
                "       ydjcmx.ID CHILDID,\n" +
                "       NVL(c.MOMHARDNESSTOP, 0) AS MOMHARDNESSTOP,\n" +
                "       NVL(c.MOMHARDNESSBOT, 0) AS MOMHARDNESSBOT,\n" +
                "       NVL(y.MOMHARDNESSBC, 0)  AS MOMHARDNESSBC\n" +
                " from DGMOMPTDGMOMGLSYMRCLLCMXB r\n" +
                "         left join DGMOMPTDGMOMGLSYMRCLLCB rcllc on rcllc.ID = r.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLJEJKGLXBK x on r.MOMXBKID = x.ID\n" +
                "         left join DGMOMPTDGMOMGLSYMYDJCBMX ydjcmx on ydjcmx.MOMXBKID = x.ID" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYCZGL c ON x.MOMMATERIALQUALITY = c.MOMMATERIALQUALITY and c.MOMWORKSHOP = '" + EntityIdEnum.WORK_SHOP_ID_103.getMetaId() + "'\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMYDYSZ y ON y.MOMCZGLID = c.ID AND y.MOMDATASTATE = 0 and y.MOMWORKSHOP = '" + EntityIdEnum.WORK_SHOP_ID_103.getMetaId() + "' \n" +
                "     where 1=1  and r.MOMXBKID is not null and r.MOMDATASTATE = 0 \n" +
                "       and rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'\n " +
                " order by r.MomPosition ASC ");
        return sb.toString();
    }

    /**
     * 根据工号部件号查询焊材信息
     *
     * @param jsonObject
     * @return
     */
    @Override
    public JSONObject getWeldingMaterialInformation(JSONObject jsonObject) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取详情数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String jobNumber = jsonObject.get("jobNumber").toString();
            String partNumber = jsonObject.get("partNumber").toString();
            String getWeldingMaterialInformationSql = getWeldingMaterialInformationSql(jobNumber, partNumber);
            List<AddWeldingMaterialInformationVo> res = getBqlExecuter().executeSelectStatement(getWeldingMaterialInformationSql, new BaseConvertToList<AddWeldingMaterialInformationVo>() {
            });
            JS.put("data", res);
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
     * 根据炉次查询焊材信息
     *
     * @param furnaceBatch
     * @return
     */
    @Override
    public JSONObject getWeldingMaterialInformation102(String furnaceBatch) {
        JSONObject JS = new JSONObject();
        JS.put("info", "获取焊材数据成功!");
        JS.put("status", 200);
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String getWeldingMaterialInformationSql = getWeldingMaterialInformationSql102(furnaceBatch);
            List<AddCheckResultVo> res = getBqlExecuter().executeSelectStatement(getWeldingMaterialInformationSql, new BaseConvertToList<AddCheckResultVo>() {
            });
            JS.put("data", res);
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
     * 查询检验标准名称
     *
     * @return
     */
    @Override
    public Result<?> getQCStandardName() {
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = getQCStandardNameSql();
            List<QCStandardNameVo> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QCStandardNameVo>() {
            });
            return Result.OK("查询成功！", res);
        } catch (Throwable e) {
            return Result.error("新增或修改失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String getQCStandardNameSql() {
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT ID,MOMLEVELNAME,MOMLLEVELCODE\n" +
                "FROM DGMOMPTDGMOMGLYJYZZJY\n" +
                "WHERE MOMLEVELTYPE = '7' ");
        return sb.toString();
    }

    private String getWeldingMaterialInformationSql102(String furnaceBatch) {
        StringBuilder sb = new StringBuilder();
        sb.append(" WITH all_jobs_with_comp AS (SELECT DISTINCT xbk.MOMJOBNUMBER,\n" +
                "                                            NVL(bcz.MOMHARDNESSTOP, 0) AS MOMHARDNESSTOP,\n" +
                "                                            NVL(bcz.MOMHARDNESSBOT, 0) AS MOMHARDNESSBOT,\n" +
                "                                            NVL(bcz.MOMHARDNESSBC, 0)  AS MOMHARDNESSBC\n" +
                "                            FROM DGMOMPTDGMOMGLSYMRCLLCB rcllc\n" +
                "                                     JOIN DGMOMPTDGMOMGLSYMRCLLCMXB rcllcmx ON rcllc.ID = rcllcmx.PARENTID\n" +
                "                                     JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON rcllcmx.MOMXBKID = xbk.ID\n" +
                "                                     JOIN DGMOMPTDGMOMGLSYMYDYSZ bcz ON xbk.MOMJOBNUMBER = bcz.MOMJOBNUMBER\n" +
                "                                AND bcz.MOMDATASTATE = '0'\n" +
                "                            WHERE rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'),\n" +
                "     comp_stats AS (SELECT COUNT(DISTINCT MOMJOBNUMBER) AS total_jobs_with_comp\n" +
                "                    FROM all_jobs_with_comp\n" +
                "                    WHERE MOMHARDNESSTOP IS NOT NULL\n" +
                "                       OR MOMHARDNESSBOT IS NOT NULL\n" +
                "                       OR MOMHARDNESSBC IS NOT NULL)\n" +
                "SELECT DISTINCT xbk.ID,\n" +
                "                xbk.MOMJOBNUMBER,\n" +
                "                xbk.MOMCOMPONENTDRAWINGNO,\n" +
                "                xbk.MOMPARTDRAWINGNUMBER,\n" +
                "                xbk.MOMBATCHNO,\n" +
                "                jcsj.MOMMARK AS MRL,\n" +
                "                CASE\n" +
                "                    WHEN (SELECT total_jobs_with_comp FROM comp_stats) = 1 THEN\n" +
                "                            (SELECT MOMHARDNESSTOP FROM all_jobs_with_comp FETCH FIRST 1 ROWS ONLY)\n" +
                "                    WHEN (SELECT total_jobs_with_comp FROM comp_stats) != 1\n" +
                "                        AND cd.MOMHARDNESSTOP IS NULL THEN\n" +
                "                        bcz.MOMHARDNESSTOP\n" +
                "                    ELSE cd.MOMHARDNESSTOP\n" +
                "                    END      AS MOMHARDNESSTOP,\n" +
                "                CASE\n" +
                "\n" +
                "                    WHEN (SELECT total_jobs_with_comp FROM comp_stats) = 1 THEN\n" +
                "                            (SELECT MOMHARDNESSBOT FROM all_jobs_with_comp FETCH FIRST 1 ROWS ONLY)\n" +
                "                    WHEN (SELECT total_jobs_with_comp FROM comp_stats) != 1\n" +
                "                        AND cd.MOMHARDNESSBOT IS NULL THEN\n" +
                "                        bcz.MOMHARDNESSBOT\n" +
                "                    ELSE cd.MOMHARDNESSBOT\n" +
                "                    END      AS MOMHARDNESSBOT,\n" +
                "                CASE\n" +
                "\n" +
                "                    WHEN (SELECT total_jobs_with_comp FROM comp_stats) = 1 THEN\n" +
                "                            (SELECT MOMHARDNESSBC FROM all_jobs_with_comp FETCH FIRST 1 ROWS ONLY)\n" +
                "                    WHEN (SELECT total_jobs_with_comp FROM comp_stats) != 1\n" +
                "                        AND cd.MOMHARDNESSBC IS NULL THEN\n" +
                "                        bcz.MOMHARDNESSBC\n" +
                "                    ELSE cd.MOMHARDNESSBC\n" +
                "                    END      AS MOMHARDNESSBC\n" +
                "FROM DGMOMPTDGMOMGLSYMRCLLCB rcllc\n" +
                "         JOIN DGMOMPTDGMOMGLSYMRCLLCMXB rcllcmx ON rcllc.ID = rcllcmx.PARENTID\n" +
                "         JOIN DGMOMPTDGMOMGLLJEJKGLXBK xbk ON rcllcmx.MOMXBKID = xbk.ID\n" +
                "         JOIN DGMOMPTDGMOMGLLJJCKGLSLCRK crk ON xbk.MOMJOBNUMBER = crk.MOMJOBNUMBER\n" +
                "    AND xbk.MOMCOMPONENTDRAWINGNO = crk.MOMCOMPONENTDRAWING\n" +
                "         JOIN DGMOMPTLJSLCRKMX crkmx ON crk.ID = crkmx.PARENTID\n" +
                "         JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH jcsj ON crkmx.MOMMATERIALID = jcsj.ID\n" +
                "         JOIN DGMOMPTDGMOMGLHQYCZGL czgl ON jcsj.MOMMARK = czgl.MOMMATERIALQUALITY\n" +
                "         JOIN DGMOMPTDGMOMGLSYMYDYSZ bcz ON czgl.ID = bcz.MOMCZGLID\n" +
                "    AND bcz.MOMDATASTATE = '0'\n" +
                "         LEFT JOIN all_jobs_with_comp cd ON cd.MOMJOBNUMBER = xbk.MOMJOBNUMBER\n" +
                "WHERE rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'\n" +
                "  AND czgl.MOMWORKSHOP = '" + EntityIdEnum.WORK_SHOP_ID_102.getMetaId() + "'\n" +
                "ORDER BY xbk.MOMJOBNUMBER,\n" +
                "         xbk.MOMCOMPONENTDRAWINGNO,\n" +
                "         xbk.MOMPARTDRAWINGNUMBER,\n" +
                "         xbk.MOMBATCHNO ");
      /*  sb.append("  select distinct xbk.MOMJOBNUMBER,\n" +
                "                xbk.MOMCOMPONENTDRAWINGNO,\n" +
                "                xbk.MOMPARTDRAWINGNUMBER,\n" +
                "                xbk.MOMBATCHNO,\n" +
                "                NVL(bcz.MOMHARDNESSTOP, 0) MOMHARDNESSTOP,\n" +
                "                NVL(bcz.MOMHARDNESSBOT, 0) MOMHARDNESSBOT,\n" +
                "                NVL(bcz.MOMHARDNESSBC, 0) MOMHARDNESSBC,\n" +
                "                xbk.ID,\n" +
                "                jcsj.MOMMARK MRL\n" +
                "from DGMOMPTDGMOMGLSYMRCLLCB rcllc,\n" +
                "     DGMOMPTDGMOMGLSYMRCLLCMXB rcllcmx,\n" +
                "     DGMOMPTDGMOMGLLJEJKGLXBK xbk,\n" +
                "     DGMOMPTDGMOMGLLJJCKGLSLCRK crk,\n" +
                "     DGMOMPTLJSLCRKMX crkmx,\n" +
                "     DGMOMPTDGMOMGLLJJCKGLJCSJWH jcsj,\n" +
                "     DGMOMPTDGMOMGLHQYCZGL czgl,\n" +
                "     DGMOMPTDGMOMGLSYMYDYSZ bcz\n" +
                "where rcllc.MOMFURNACEBATCH = '" + furnaceBatch + "'\n" +
                "  and rcllc.ID = rcllcmx.PARENTID\n" +
                "  and rcllcmx.MOMXBKID = xbk.ID\n" +
                "  and xbk.MOMJOBNUMBER = crk.MOMJOBNUMBER\n" +
                "  and xbk.MOMCOMPONENTDRAWINGNO = crk.MOMCOMPONENTDRAWING\n" +
                "  and crk.ID = crkmx.PARENTID\n" +
                "  and crkmx.MOMMATERIALID = jcsj.ID\n" +
                "  and jcsj.MOMMARK = czgl.MOMMATERIALQUALITY\n" +
                "  and czgl.MOMWORKSHOP = '14720016-072c-4752-8a16-d37d1ad866af'\n" +
                "  and czgl.ID = bcz.MOMCZGLID\n" +
                "order by xbk.MOMJOBNUMBER,\n" +
                "         xbk.MOMCOMPONENTDRAWINGNO,\n" +
                "         xbk.MOMPARTDRAWINGNUMBER,\n" +
                "         xbk.MOMBATCHNO ");*/
        return sb.toString();
    }

    private String getWeldingMaterialInformationSql(String jobNumber, String partNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT DISTINCT ldsjb.MOMWELDINGWIREGRADE MRL,\n" +
                "                nvl(c.momHardnessBot, 0) MOMHARDNESSBOT,\n" +
                "                nvl(c.momHardnessTop, 0) MOMHARDNESSTOP," +
                "                NVL(y.MOMHARDNESSBC,0) MOMHARDNESSBC\n" +
                " FROM DGMOMPTDGMOMGLCLFSCGL scgl\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLLJJWLGLLDSJB ldsjb\n" +
                "                   ON scgl.MOMJOBNUMBER = ldsjb.MOMJOBNUMBER AND scgl.MOMPARTSDRAWINGNUMBER = ldsjb.MOMPARTDRAWNO\n" +
                "         LEFT JOIN DGMOMPTDGMOMGLHQYCZGL c ON c.MOMMATERIALQUALITY = ldsjb.MOMWELDINGWIREGRADE " +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMYDYSZ y ON y.MOMCZGLID = c.ID " +
                " WHERE scgl.MOMJOBNUMBER = '" + jobNumber + "'\n" +
                "  AND scgl.MOMPARTSDRAWINGNUMBER = '" + partNumber + "'\n" +
                "  AND c.MOMISYDCHECK = '1' " +
                "  AND ldsjb.MOMWELDINGWIREGRADE IS NOT NULL ");
        return sb.toString();
    }

    /**
     * 保存提交检测结果 103
     *
     * @param checkResultDtoList
     * @return
     */
    @Override
    public JSONObject saveCheckResult(List<CheckResultDto> checkResultDtoList) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        if (CollectionUtils.isEmpty(checkResultDtoList)) {
            JS.put("info", "请添加数据再保存!");
            JS.put("status", 500);
            return JS;
        }
        LogUtil.error("===========================硬度检测开始====================================");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        IStandardLcp ydjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.YDJCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //本次加的已检屏数数量
           /* Set<String> size = checkResultDtoList.stream()
                    .collect(Collectors.groupingBy(CheckResultDto::getMomBatchNo)).keySet();
            String bjYdId = checkResultDtoList.get(0).getBjYdId();
            IEntityData data = bjydjcLcp.retrieve(bjYdId).getData();
            BigDecimal momScreensChecked = data.getValue("MomScreensChecked") == null ? BigDecimal.ZERO : new BigDecimal(data.getValue("MomScreensChecked").toString());
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(bjYdId);
            changeDetail.getPropertyChanges().put("MomScreensChecked", momScreensChecked.add(new BigDecimal(size.size())));
            changeDetail.getPropertyChanges().put("MomExecutionStatus", "1");
            bjydjcLcp.modify(changeDetail);
            bjydjcLcp.save();*/
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMGLSYMYDJCJGB");
            String mainId = checkResultDtoList.get(0).getId();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            mainChange.getPropertyChanges().put("MomExecutionStatus", checkResultDtoList.get(0).getMomExecutionStatus());
            ArrayList<String> list = new ArrayList<>();
            list.add(mainId);
            for (CheckResultDto checkResultDto : checkResultDtoList) {
                IEntityData childData = ydjcLcp.retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                childChange.getPropertyChanges().put("MomYDJCMXId", checkResultDto.getChildId());
                AssociationInfo yqAss = new AssociationInfo();
                yqAss.setValue("MomYqId", checkResultDto.getMomYqId());
                childChange.getPropertyChanges().put("MomYqId", yqAss);
                childChange.getPropertyChanges().put("MomMaterialQuality", checkResultDto.getMrl());
                childChange.getPropertyChanges().put("MomSpecifications", checkResultDto.getSpecifications());
                childChange.getPropertyChanges().put("MomBaseMaterial1", checkResultDto.getMomBaseMaterial1());
                childChange.getPropertyChanges().put("MomBaseMaterial2", checkResultDto.getMomBaseMaterial2());
                childChange.getPropertyChanges().put("MomWeldingMaterials1", checkResultDto.getMomWeldingMaterials1());
                childChange.getPropertyChanges().put("MomWeldingMaterials2", checkResultDto.getMomWeldingMaterials2());
                childChange.getPropertyChanges().put("MomTestingConclusion", checkResultDto.getMomTestingConclusion());
                childChange.getPropertyChanges().put("MomCheckPosition", checkResultDto.getMomCheckPosition());
                childChange.getPropertyChanges().put("MomHardnessBot", checkResultDto.getMomhardnessbot());
                childChange.getPropertyChanges().put("MomHardnessTop", checkResultDto.getMomhardnesstop());
                childChange.getPropertyChanges().put("MomHardnessBc", checkResultDto.getMomhardnessbc());
                AssociationInfo userAss = new AssociationInfo();
                userAss.setValue("MomCheckPeople", userId);
                childChange.getPropertyChanges().put("MomCheckPeople", userAss);
                childChange.getPropertyChanges().put("MomCheckTime", new Date());
                childChange.getPropertyChanges().put("MomBatchNo", checkResultDto.getMomBatchNo());
                childChange.getPropertyChanges().put("MomYdDzCz1", checkResultDto.getMomyddzcz1());
                childChange.getPropertyChanges().put("MomYdDzCz2", checkResultDto.getMomyddzcz2());
                childChange.getPropertyChanges().put("TestDate", checkResultDto.getTestDate() == null ? null : DateConverter.parseDate(checkResultDto.getTestDate()));
                mainChange.addChildChangeSet("DGMOMGLSYMYDJCJGB", childChange);
                ydjcLcp.modify(mainChange);
            }
            ydjcLcp.save();
            LogUtil.error("===========================硬度检测结束=======================================");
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

    /**
     * 保存提交检测结果
     *
     * @param checkResultDtoList
     * @return
     */
    @Override
    public JSONObject saveCheckResult102(List<CheckResultDto> checkResultDtoList) {
        JSONObject JS = new JSONObject();
        JS.put("info", "保存数据成功!");
        JS.put("status", 200);
        if (checkResultDtoList.size() == 0) {
            JS.put("info", "请添加数据再保存!");
            JS.put("status", 500);
            return JS;
        }
        LogUtil.error("===========================硬度检测开始==============================");
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        IStandardLcp ydjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.YDJCBMETAID.getMetaId());
//        IStandardLcp bjydjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.BJYDJCBMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //本次加的已检屏数数量
           /* Set<String> size = checkResultDtoList.stream()
                    .collect(Collectors.groupingBy(CheckResultDto::getMomBatchNo)).keySet();
            String bjYdId = checkResultDtoList.get(0).getBjYdId();
            IEntityData data = bjydjcLcp.retrieve(bjYdId).getData();
            BigDecimal momScreensChecked = data.getValue("MomScreensChecked") == null ? BigDecimal.ZERO : new BigDecimal(data.getValue("MomScreensChecked").toString());
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(bjYdId);
            changeDetail.getPropertyChanges().put("MomScreensChecked", momScreensChecked.add(new BigDecimal(size.size())));
            changeDetail.getPropertyChanges().put("MomExecutionStatus", "1");
            bjydjcLcp.modify(changeDetail);
            bjydjcLcp.save();*/
            ArrayList<String> nodeCodes = new ArrayList<>();
            nodeCodes.add("DGMOMGLSYMYDJCJGB");
            String mainId = checkResultDtoList.get(0).getId();
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            mainChange.getPropertyChanges().put("MomExecutionStatus", checkResultDtoList.get(0).getMomExecutionStatus());
            mainChange.getPropertyChanges().put("MomJYBZID", checkResultDtoList.get(0).getMomJYBZID());
            mainChange.getPropertyChanges().put("MomJYBZName", checkResultDtoList.get(0).getMomJYBZName());
            ArrayList<String> list = new ArrayList<>();
            list.add(mainId);
            for (CheckResultDto checkResultDto : checkResultDtoList) {
                String xbkId = checkResultDto.getXbkId();
                String sql = " select ID\n" +
                        "from DGMOMPTDGMOMGLSYMYDJCBMX\n" +
                        "where MOMDATASTATE = 0\n" +
                        "  and MomXbkId = '" + xbkId + "' ";
                Object o = getBqlExecuter().executeScalar(sql);
                IEntityData childData = ydjcLcp.retrieveDefaultChild(nodeCodes, list);
                ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                childChange.getPropertyChanges().put("MomYDJCMXId", (String) o);
                AssociationInfo yqAss = new AssociationInfo();
                yqAss.setValue("MomYqId", checkResultDto.getMomYqId());
                childChange.getPropertyChanges().put("MomYqId", yqAss);
                childChange.getPropertyChanges().put("MomMaterialQuality", checkResultDto.getMrl());
                childChange.getPropertyChanges().put("MomSpecifications", checkResultDto.getSpecifications());
                childChange.getPropertyChanges().put("MomBaseMaterial1", checkResultDto.getMomBaseMaterial1());
                childChange.getPropertyChanges().put("MomBaseMaterial2", checkResultDto.getMomBaseMaterial2());
                childChange.getPropertyChanges().put("MomWeldingMaterials1", checkResultDto.getMomWeldingMaterials1());
                childChange.getPropertyChanges().put("MomWeldingMaterials2", checkResultDto.getMomWeldingMaterials2());
                childChange.getPropertyChanges().put("MomWeldSeam1", checkResultDto.getMomWeldSeam1());
                childChange.getPropertyChanges().put("MomWeldSeam2", checkResultDto.getMomWeldSeam2());
                childChange.getPropertyChanges().put("MomTestingConclusion", checkResultDto.getMomTestingConclusion());
                childChange.getPropertyChanges().put("MomCheckPosition", checkResultDto.getMomCheckPosition());
                childChange.getPropertyChanges().put("MomHardnessBot", checkResultDto.getMomhardnessbot());
                childChange.getPropertyChanges().put("MomHardnessTop", checkResultDto.getMomhardnesstop());
                childChange.getPropertyChanges().put("MomHardnessBc", checkResultDto.getMomhardnessbc());
                AssociationInfo userAss = new AssociationInfo();
                userAss.setValue("MomCheckPeople", userId);
                childChange.getPropertyChanges().put("MomCheckPeople", userAss);
                childChange.getPropertyChanges().put("MomCheckTime", new Date());
                childChange.getPropertyChanges().put("MomBatchNo", checkResultDto.getMomBatchNo());
                mainChange.addChildChangeSet("DGMOMGLSYMYDJCJGB", childChange);
                ydjcLcp.modify(mainChange);
            }
            ydjcLcp.save();
            LogUtil.error("===========================硬度检测结束============================================");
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
     * 新增材料原始数据
     *
     * @param originalDataVo
     * @return
     */
    @Override
    public Result<?> addYDOriginalData(OriginalDataVo originalDataVo) {
        if (originalDataVo == null) {
            return Result.error("请添加数据再保存!");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        IStandardLcp ydyszLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.YDYSZMETAID.getMetaId());
        String userId = CAFContext.current.getCurrentSession().getUserId();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            //新增
            if (originalDataVo.getId() == null || "".equals(originalDataVo.getId())) {
                IEntityData mainData = ydyszLcp.retrieveDefault();
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainData.getID());
                AssociationInfo clAss = new AssociationInfo();
                clAss.setValue("MomCZGLID", originalDataVo.getMomCZGLID());
                mainChange.getPropertyChanges().put("MomCZGLID", clAss);
                mainChange.getPropertyChanges().put("MomOutsideDiameter", originalDataVo.getMomOutsideDiameter());
                mainChange.getPropertyChanges().put("MomWallThickness", originalDataVo.getMomWallThickness());
                mainChange.getPropertyChanges().put("MomJobNumber", originalDataVo.getMomJobNumber());
                mainChange.getPropertyChanges().put("MomHardnessBc", originalDataVo.getMomHardnessBc());
                mainChange.getPropertyChanges().put("MomHardnessTop", originalDataVo.getMomHardnessTop());
                mainChange.getPropertyChanges().put("MomHardnessBot", originalDataVo.getMomHardnessBot());
                mainChange.getPropertyChanges().put("MomWorkshop", originalDataVo.getMomWorkshop());
                ArrayList<String> childCode = new ArrayList<>();
                childCode.add("DGMOMGLSYMYDYSZMX");
                ArrayList<String> mainId = new ArrayList<>();
                mainId.add(mainData.getID());
                if (originalDataVo.getList() != null && originalDataVo.getList().size() != 0) {
                    for (OriginalDataChildVo originalDataChildVo : originalDataVo.getList()) {
                        IEntityData childData = ydyszLcp.retrieveDefaultChild(childCode, mainId);
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                        childChange.getPropertyChanges().put("MomEquipmentName", originalDataChildVo.getMomEquipmentName());
                        childChange.getPropertyChanges().put("MomOriginalValue", originalDataChildVo.getMomOriginalValue());
                        mainChange.addChildChangeSet("DGMOMGLSYMYDYSZMX", childChange);
                        ydyszLcp.modify(mainChange);
                    }
                }
            }
            //修改
            else {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(originalDataVo.getId());
                AssociationInfo clAss = new AssociationInfo();
                clAss.setValue("MomCZGLID", originalDataVo.getMomCZGLID());
                mainChange.getPropertyChanges().put("MomCZGLID", clAss);
                mainChange.getPropertyChanges().put("MomOutsideDiameter", originalDataVo.getMomOutsideDiameter());
                mainChange.getPropertyChanges().put("MomWallThickness", originalDataVo.getMomWallThickness());
                mainChange.getPropertyChanges().put("MomJobNumber", originalDataVo.getMomJobNumber());
                mainChange.getPropertyChanges().put("MomHardnessBc", originalDataVo.getMomHardnessBc());
                mainChange.getPropertyChanges().put("MomHardnessTop", originalDataVo.getMomHardnessTop());
                mainChange.getPropertyChanges().put("MomHardnessBot", originalDataVo.getMomHardnessBot());
                mainChange.getPropertyChanges().put("MomDataState", originalDataVo.getMomDataState());
                ArrayList<String> childCode = new ArrayList<>();
                childCode.add("DGMOMGLSYMYDYSZMX");
                ArrayList<String> mainId = new ArrayList<>();
                mainId.add(originalDataVo.getId());
                if (originalDataVo.getList() != null && originalDataVo.getList().size() != 0) {
                    for (OriginalDataChildVo originalDataChildVo : originalDataVo.getList()) {
                        if (originalDataChildVo.getId() == null || "".equals(originalDataChildVo.getId())) {
                            IEntityData childData = ydyszLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(childData.getID());
                            childChange.getPropertyChanges().put("MomEquipmentName", originalDataChildVo.getMomEquipmentName());
                            childChange.getPropertyChanges().put("MomOriginalValue", originalDataChildVo.getMomOriginalValue());
                            mainChange.addChildChangeSet("DGMOMGLSYMYDYSZMX", childChange);
                        } else {
                            ModifyChangeDetail childChange = new ModifyChangeDetail(originalDataChildVo.getId());
                            childChange.getPropertyChanges().put("MomEquipmentName", originalDataChildVo.getMomEquipmentName());
                            childChange.getPropertyChanges().put("MomOriginalValue", originalDataChildVo.getMomOriginalValue());
                            childChange.getPropertyChanges().put("MomDataState", originalDataChildVo.getMomDataState());
                            mainChange.addChildChangeSet("DGMOMGLSYMYDYSZMX", childChange);
                        }
                    }
                }
                ydyszLcp.modify(mainChange);
            }
            ydyszLcp.save();
            tran.commit();
            return Result.OK("新增成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("新增或修改失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 屏号查看102
     *
     * @param furnaceBatch
     * @return
     */
    @Override
    public Result<?> queryScreenNumber102(String furnaceBatch) {
        if (furnaceBatch == null) {
            return Result.error("炉次号参数为空!");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = queryScreenNumber102Sql(furnaceBatch);
            List<AddCheckResultVo> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<AddCheckResultVo>() {
            });
            return Result.OK("查询成功！", res);
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 完成检验
     *
     * @param mainIds
     * @return
     */
    @Override
    public Result<?> completeCheck103(List<String> mainIds) {
        if (CollectionUtils.isEmpty(mainIds)) {
            return Result.error("请添加数据再保存!");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        IStandardLcp ydjcLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.YDJCBMETAID.getMetaId());
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (String mainId : mainIds) {
                ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                detail.getPropertyChanges().put("MomExecutionStatus", "2");
                ydjcLcp.modify(detail);
            }
            ydjcLcp.save();
            tran.commit();
            return Result.OK("完成检测成功！");
        } catch (Throwable e) {
            tran.rollback();
            return Result.error("完成检测失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    /**
     * 查询检测结果
     *
     * @param mainId
     * @return
     */
    @Override
    public Result<?> queryJCJLByMainId103(String mainId) {
        if (StringUtils.isEmpty(mainId)) {
            return Result.error("参数不能为空!");
        }
        SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        try {
            String sql = " select y.ID,\n" +
                    "       y.TestingInstrumCode,\n" +
                    "       y.TestingInstrumName,\n" +
                    "       y.DetectionType,\n" +
                    "       TO_CHAR(y.ValidityPeriod,'YYYY-MM-DD HH24:MI:SS') ValidityPeriod,\n" +
                    "       j.MomSpecifications,\n" +
                    "       j.MomMaterialQuality,\n" +
                    "       x.MOMJOBNUMBER,\n" +
                    "       x.MOMCOMPONENTDRAWINGNO,\n" +
                    "       j.MOMBATCHNO,\n" +
                    "       j.MomBaseMaterial1,\n" +
                    "       j.MomBaseMaterial2,\n" +
                    "       j.MomWeldingMaterials1,\n" +
                    "       j.MomWeldingMaterials2,\n" +
                    "       j.MomCheckPosition,\n" +
                    "       j.MomTestingConclusion\n" +
                    "from DGMOMPTDGMOMGLSYMYDJCJGB j\n" +
                    "         left join DGMOMPTDGMOMGLSYMYDJCBMX m on m.ID = j.MOMYDJCMXID\n" +
                    "         left join DGMOMPTDGMOMGLLJEJKGLXBK x on x.ID = m.MOMXBKID\n" +
                    "         left join DGMOMPTDGMOMGLHQYJCYQPZ y on y.ID = j.MOMYQID\n" +
                    "where j.MOMDATASTATE = 0\n" +
                    "  and j.PARENTID = '" + mainId + "' ";
            List<QueryCheckResultVo> res = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<QueryCheckResultVo>() {
            });
            return Result.OK("查询成功！", res);
        } catch (Throwable e) {
            return Result.error("查询失败！" + e.getLocalizedMessage());
        } finally {
            SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
        }
    }

    private String queryScreenNumber102Sql(String furnaceBatch) {
        StringBuilder sb = new StringBuilder();
        sb.append(" select x.MOMBATCHNO,x.MOMJOBNUMBER,x.MOMCOMPONENTDRAWINGNO\n" +
                "from DGMOMPTDGMOMGLSYMRCLLCB r\n" +
                "         left join DGMOMPTDGMOMGLSYMRCLLCMXB mx on r.ID = mx.PARENTID\n" +
                "         left join DGMOMPTDGMOMGLLJEJKGLXBK x on mx.MOMXBKID = x.ID\n" +
                "where x.MOMDATASTATE = 0\n" +
                "  and r.MOMDATASTATE = 0\n" +
                "  and mx.MOMDATASTATE = 0\n" +
                "  and r.MOMFURNACEBATCH = '" + furnaceBatch + "' ");
        return sb.toString();
    }


    public String getLevelCodeByXbkId(String xbkId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT bom.MOMLEVELCODE ID,xbk.MOMBATCHNO MOMBATCHNO" +
                " FROM DGMOMPTDGMOMGLLJEJKGLXBK xbk, " +
                "     DGMOMPTDGFGMBOM bom, " +
                "     DGMOMPTCOMPONENTBATCHORDER mcob " +
                " WHERE xbk.MOMMATERIALFORM IN ('2','3','4','5','9') " +
                "  AND xbk.MOMBATCHPRODUCTIONORDERID = mcob.ID " +
                "  AND mcob.COMPONENTGID = bom.MOMCOMPONENTGID " +
                "  AND xbk.ID IN (" + xbkId + ") ");
        return sb.toString();
    }

    private String getDetailDataSql(String mainId, String jobNumber, String partNumber) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT y.ID, " +
                "       m.ID CHILDID, " +
                "       x.ID XBKID, " +
                "       x.MOMJOBNUMBER, " +
                "       x.MOMCOMPONENTDRAWINGNO, " +
                "       s.MOMPARTSDRAWINGNAME, " +
                "       p.ID FACSTANDARDID, " +
                "       p.FACSTANDARDNAME, " +
                "       r.MOMHEATTREATMENTMETHOD " +
                " FROM DGMOMPTDGMOMGLSYMYDJCB y " +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMYDJCBMX m ON y.ID = m.PARENTID " +
                "         LEFT JOIN DGMOMPTDGMOMGLLJEJKGLXBK x ON x.ID = m.MOMXBKID " +
                "         LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCB r ON r.ID = y.MOMRCLLCID " +
                "         LEFT JOIN DGMOMPTDGMOMGLCLFSCGL s " +
                "                   ON s.MOMJOBNUMBER = x.MOMJOBNUMBER AND s.MOMPARTSDRAWINGNUMBER = x.MOMCOMPONENTDRAWINGNO " +
                "         LEFT JOIN DGMOMPTQCPROJECTMODEL p on s.QCPROJECTMODELID = p.ID " +
                " WHERE y.MOMDATASTATE = 0 " +
                "  AND m.MOMDATASTATE = 0 " +
                "  AND x.MOMDATASTATE = 0 " +
                "  AND r.MOMDATASTATE = 0 " +
                "  AND s.HASDELETED = 0 " +
                "  AND m.PARENTID = '" + mainId + "' " +
                "  AND x.MOMJOBNUMBER = '" + jobNumber + "' " +
                "  AND x.MOMCOMPONENTDRAWINGNO = '" + partNumber + "' " +
                "");
        return sb.toString();
    }

    private String getYDJCByQuery(BjYdJcQuery bjYdJcQuery) {
        String defaultCJInfo = new CommonMethods().getDefaultFactoryId();
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT res.ID,res.MOMHEATTREATMENTMETHOD,res.MOMFURNACEBATCH,res.MOMHEATTREATMENTTIME,res.MOMPARTINFO,res.MOMEXECUTIONSTATUS");
        sb.append(" FROM ( SELECT y.ID, " +
                "       r.MOMHEATTREATMENTMETHOD, " +
                "       r.MOMFURNACEBATCH, " +
                "       TO_CHAR(r.MOMHEATTREATMENTTIME,'YYYY-MM-DD HH24:MI:SS') MOMHEATTREATMENTTIME, " +
                "       y.MOMPARTINFO," +
                "       y.MOMEXECUTIONSTATUS," +
                "       ROWNUM rn " +
                " FROM DGMOMPTDGMOMGLSYMYDJCB y " +
                "    LEFT JOIN DGMOMPTDGMOMGLSYMRCLLCB r ON y.MOMRCLLCID = r.ID " +
                " WHERE y.MOMDATASTATE = 0 " +
                "  AND r.MOMDATASTATE = 0 AND r.MOMWORKSHOPID IN (" + defaultCJInfo + ") ");
        if (bjYdJcQuery.getJobNumber() != null && !"".equals(bjYdJcQuery.getJobNumber())) {
            sb.append(" AND y.MOMPARTINFO LIKE '%" + bjYdJcQuery.getJobNumber() + "%' ");
        }
        if (bjYdJcQuery.getMomExecutionStatus() != null && !"".equals(bjYdJcQuery.getMomExecutionStatus())) {
            sb.append(" AND y.MOMEXECUTIONSTATUS = '" + bjYdJcQuery.getMomExecutionStatus() + "' ");
        }
        if (bjYdJcQuery.getPartNumber() != null && !"".equals(bjYdJcQuery.getPartNumber())) {
            sb.append(" AND y.MOMPARTINFO LIKE '%" + bjYdJcQuery.getPartNumber() + "%' ");
        }
        if (bjYdJcQuery.getFurnaceBatch() != null && !"".equals(bjYdJcQuery.getFurnaceBatch())) {
            sb.append(" AND r.MOMFURNACEBATCH LIKE '%" + bjYdJcQuery.getFurnaceBatch() + "%' ");
        }
        if (bjYdJcQuery.getStartTime() != null && !"".equals(bjYdJcQuery.getStartTime())) {
            sb.append(" AND r.MOMHEATTREATMENTTIME >= TO_DATE( '" + bjYdJcQuery.getStartTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        if (bjYdJcQuery.getEndTime() != null && !"".equals(bjYdJcQuery.getEndTime())) {
            sb.append(" AND r.MOMHEATTREATMENTTIME <= TO_DATE('" + bjYdJcQuery.getEndTime() + "', 'YYYY-MM-DD HH24:MI:SS') ");
        }
        sb.append(" AND ROWNUM <= (" + bjYdJcQuery.getCurrentPage() + " * " + bjYdJcQuery.getPageSize() + ") " +
                " ) res" +
                " WHERE res.rn > ((" + bjYdJcQuery.getCurrentPage() + " - 1) * " + bjYdJcQuery.getPageSize() + ") ");
        return sb.toString();
    }
}
