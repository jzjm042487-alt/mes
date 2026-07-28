package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplanwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.caf.db.dbaccess.DynamicResultRow;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.vo.IdsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.utils.BaseConvertToList;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.SneakyThrows;
import org.apache.commons.lang3.time.DateUtils;

import java.math.BigDecimal;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 生成移库任务
 */
public class BatchMigrationTaskNewVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;

    public BatchMigrationTaskNewVOAction(String mainId) {

        this.mainId = mainId;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @SneakyThrows
    @Override
    public void execute() {
        //烘焙计划主表ids
        if (mainId == null) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "需要生成移库任务的数据不存在！", null,
                    ExceptionLevel.Warning, true);
        }
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //移库任务的beId
        IStandardLcp YKRWLcp = iLcpFactory.createLcpByBEId("86556c85-6d85-4656-a29e-ba4cb142166e");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            //烘焙计划明细
            List<IEntityData> dgmomglhqyhbjhmx = this.getLcp().query("DGMOMGLHQYHBJHMX", entityFilter);
            //需要做移库任务的id （烘焙计划ids）
            List<String> hbjhmxIds = new ArrayList<>();
            for (IEntityData data : dgmomglhqyhbjhmx) {
                String hbjhmx = data.getID();
                hbjhmxIds.add(hbjhmx);
            }
            StringBuffer sBuffer = new StringBuffer();
            for (String s : hbjhmxIds) {
                sBuffer.append("\'" + s + "\',");
            }
            String baseSql = getBaseSql(sBuffer);
            getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
            List<IdsVo> res = getBqlExecuter().executeSelectStatement(baseSql, new BaseConvertToList<IdsVo>() {
            });
            //报工人
            String userId = CAFContext.current.getCurrentSession().getUserId();
            //按照仓库，班次，时间和规则分组
            if (!res.isEmpty()) {
                Map<String, List<IdsVo>> collect = res.stream().collect(Collectors.groupingBy(e -> e.getMOMWAREHOUSE() + e.getMOMCLASSESID() + e.getMOMTIME() + e.getJCSJ()));
                for (String s : collect.keySet()) {
                    List<IdsVo> idsVos = collect.get(s);
                    for (IdsVo idsVo : idsVos) {
                        String ckId = idsVo.getMOMWAREHOUSE();
                        String bcId = idsVo.getMOMCLASSESID();
                        String momTime = idsVo.getMOMTIME();
                        BigDecimal momstandardbakingtemp = idsVo.getMOMSTANDARDBAKINGTEMP();
                        BigDecimal momstandardbakingtime = idsVo.getMOMSTANDARDBAKINGTIME();
                        String jcsj = idsVo.getJCSJ();
                        String momproductionorderid = idsVo.getMOMPRODUCTIONORDERID();
                        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                        Date date = df.parse(momTime);
                        String sql = getSql(ckId, bcId, momTime, jcsj, momproductionorderid);
                        List<IdsVo> res1 = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<IdsVo>() {
                        });
                        //新增一条移库任务明细数据
                        ArrayList<String> childCode = new ArrayList<>();
                        childCode.add("DGMOMGLYKRWMX");
                        ArrayList<String> mainId = new ArrayList<>();
                        if (!res1.isEmpty()) {
                            IdsVo idsVo1 = res1.get(0);
                            String mainid = idsVo1.getMAINID();
                            ModifyChangeDetail ykrwChange = new ModifyChangeDetail(mainid);
                            mainId.add(mainid);
                            String ykrwmxDataSql = getykrwmxDataSql(mainid, idsVo.getMOMMATERIALID(), momproductionorderid);
                            List<DynamicResultRow> ykList = getBqlExecuter().executeSelectStatement(ykrwmxDataSql);
                            //合并加数量
                            if (!ykList.isEmpty()) {
                                String HBJHMXID = (String) ykList.get(0).getValues().get(2);
                                BigDecimal momNumber = new BigDecimal(ykList.get(0).getValues().get(1) == null ? "0" : ykList.get(0).getValues().get(1).toString());
                                ModifyChangeDetail childChange = new ModifyChangeDetail(ykList.get(0).getValues().get(0).toString());
                                childChange.getPropertyChanges().put("MomNumber", momNumber.add(idsVo.getMOMNUMBER()));
                                childChange.getPropertyChanges().put("MomhbjhmxId", HBJHMXID + "," + idsVo.getMOMINVENTORY());
                                ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
                                YKRWLcp.modify(ykrwChange);
                            } else {
                                IEntityData YKRWMXData = YKRWLcp.retrieveDefaultChild(childCode, mainId);
                                ModifyChangeDetail childChange = new ModifyChangeDetail(YKRWMXData.getID());
                                //主表作业仓库
                                AssociationInfo ZYCKAssociationInfo = new AssociationInfo();
                                ZYCKAssociationInfo.setValue("MomWarehouseId", idsVo.getMOMWAREHOUSE());
                                ykrwChange.getPropertyChanges().put("MomWarehouseId", ZYCKAssociationInfo);
                                ykrwChange.getPropertyChanges().put("MomBakingTime", momstandardbakingtime.toString());
                                ykrwChange.getPropertyChanges().put("MomBakingTemperature", momstandardbakingtemp.toString());
                                //基础数据
                                AssociationInfo JCSJssociationInfo = new AssociationInfo();
                                JCSJssociationInfo.setValue("MomBasicData", idsVo.getMOMMATERIALID());
                                childChange.getPropertyChanges().put("MomBasicData", JCSJssociationInfo);
                                //生产管理
                                AssociationInfo scAssociationInfo = new AssociationInfo();
                                scAssociationInfo.setValue("MomProductionOrderId", idsVo.getMOMPRODUCTIONORDERID());
                                childChange.getPropertyChanges().put("MomProductionOrderId", scAssociationInfo);
                                //移库数量 烘焙计划数量
                                childChange.getPropertyChanges().put("MomNumber", idsVo.getMOMNUMBER());
                                childChange.getPropertyChanges().put("MomTansferTime", new Date());
                                childChange.getPropertyChanges().put("MomBakingRules", jcsj);
                                //烘焙计划明细id
                                childChange.getPropertyChanges().put("MomhbjhmxId", idsVo.getMOMINVENTORY());
                                ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
                                //保存变更集
                                YKRWLcp.modify(ykrwChange);
                            }
                        }
                        else {
                            //主表数据
                            IEntityData ykrwdata = YKRWLcp.retrieveDefault();
                            ModifyChangeDetail ykrwChange = new ModifyChangeDetail(ykrwdata.getID());
                            String beID = "86556c85-6d85-4656-a29e-ba4cb142166e";
                            //业务实体字段标签
                            String beFieldLabel = "MomTaskNumber";
                            //默认的编码规则ID
                            String defaultCodeRuleId = "946fcf51-90c9-4c33-ac09-3cb72ce7011d";
                            String momCode = codeRuleBEAssignService.generate(beID, beFieldLabel, ykrwdata, defaultCodeRuleId);
                            //任务编号
                            ykrwChange.getPropertyChanges().put("MomTaskNumber", momCode);
                            //生成方式   1：自动生成
                            ykrwChange.getPropertyChanges().put("MomGenerationMethod", "1");
                            AssociationInfo reportPeopleAssociationInfo = new AssociationInfo();
                            reportPeopleAssociationInfo.setValue("MomEmployeeld", userId);
                            ykrwChange.getPropertyChanges().put("MomEmployeeld", reportPeopleAssociationInfo);
                            //班次
                            AssociationInfo bcAssociationInfo = new AssociationInfo();
                            bcAssociationInfo.setValue("MomClassesId", bcId);
                            ykrwChange.getPropertyChanges().put("MomClassesId", bcAssociationInfo);
                            //取烘焙计划的任务时间
                            ykrwChange.getPropertyChanges().put("MomTaskTime", date);
                            mainId.add(ykrwdata.getID());
                            IEntityData YKRWMXData = YKRWLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(YKRWMXData.getID());
                            //主表作业仓库
                            AssociationInfo ZYCKAssociationInfo = new AssociationInfo();
                            ZYCKAssociationInfo.setValue("MomWarehouseId", idsVo.getMOMWAREHOUSE());
                            ykrwChange.getPropertyChanges().put("MomWarehouseId", ZYCKAssociationInfo);
                            ykrwChange.getPropertyChanges().put("MomBakingTime", momstandardbakingtime.toString());
                            ykrwChange.getPropertyChanges().put("MomBakingTemperature", momstandardbakingtemp.toString());
                            childChange.getPropertyChanges().put("MomBakingRules", jcsj);
                            //基础数据   ==========根据粗存明细id查询============
                            AssociationInfo JCSJssociationInfo = new AssociationInfo();
                            JCSJssociationInfo.setValue("MomBasicData", idsVo.getMOMMATERIALID());
                            childChange.getPropertyChanges().put("MomBasicData", JCSJssociationInfo);
                            //生产管理
                            AssociationInfo scAssociationInfo = new AssociationInfo();
                            scAssociationInfo.setValue("MomProductionOrderId", momproductionorderid);
                            childChange.getPropertyChanges().put("MomProductionOrderId", scAssociationInfo);
                            //移库数量 烘焙计划数量
                            childChange.getPropertyChanges().put("MomNumber", idsVo.getMOMNUMBER());
                            childChange.getPropertyChanges().put("MomTansferTime", new Date());
                            childChange.getPropertyChanges().put("MomhbjhmxId", idsVo.getMOMINVENTORY());
                            ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
                            //保存变更集
                            YKRWLcp.modify(ykrwChange);
                        }
                        YKRWLcp.save();
                    }
                }
            }
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
        }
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

    public String getBaseSql(StringBuffer mxIds) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " h.MOMWAREHOUSE, " +
                " m.ID MOMINVENTORY , " +
                " m.MOMPRODUCTIONORDERID , " +
                " h.MOMCLASSESID," +
                " TO_CHAR(h.MOMTIME,'YYYY-MM-DD') MOMTIME, " +
                " TO_NUMBER(nvl(m.MOMNETREQUIREMENT,'0')) MOMNUMBER, " +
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
                " AND m.ID IN (" + mxIds.substring(0, mxIds.length() - 1) + ")");
        return sb.toString();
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
//        if (momproductionorderid != null && !"".equals(momproductionorderid)) {
//            sb.append(" AND t.MOMPRODUCTIONORDERID = '" + momproductionorderid + "' ");
//        }else {
//            sb.append(" AND t.MOMPRODUCTIONORDERID IS NULL ");
//        }
        return sb.toString();
    }
}
