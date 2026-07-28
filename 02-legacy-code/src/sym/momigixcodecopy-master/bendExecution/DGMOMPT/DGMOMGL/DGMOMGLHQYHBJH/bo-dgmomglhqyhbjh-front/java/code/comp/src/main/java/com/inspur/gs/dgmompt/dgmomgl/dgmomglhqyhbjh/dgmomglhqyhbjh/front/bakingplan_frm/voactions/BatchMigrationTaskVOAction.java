package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cdp.coderule.api.CodeRuleBEAssignService;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.vo.IdsVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.utils.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.utils.JDBCUtils;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * 批量移库任务 -----弃用
 */
public class BatchMigrationTaskVOAction extends AbstractFSAction<VoidActionResult> {

    JDBCUtils jdbcutils = new JDBCUtils();

    private static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Set<Object> seen = ConcurrentHashMap.newKeySet();
        return t -> seen.add(keyExtractor.apply(t));
    }

    //烘焙计划ids
    private String[] ids;

    public BatchMigrationTaskVOAction(String[] ids) {

        this.ids = ids;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        CodeRuleBEAssignService codeRuleBEAssignService = SpringBeanUtils.getBean(CodeRuleBEAssignService.class);
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //烘焙计划beId
        IStandardLcp HBJHLcp = iLcpFactory.createLcpByBEId("676f8edb-79d4-4d36-add8-b86fc9efa454");
        //移库任务的beId
        IStandardLcp YKRWLcp = iLcpFactory.createLcpByBEId("86556c85-6d85-4656-a29e-ba4cb142166e");
        List<String> refIds = Arrays.asList("676f8edb-79d4-4d36-add8-b86fc9efa454", "86556c85-6d85-4656-a29e-ba4cb142166e", "746dabd6-d7bc-4068-ae03-85124b5d74ba");
        //烘焙计划主表ids
        if (ids == null || ids.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要生成移库任务的数据！", null,
                    ExceptionLevel.Warning, true);
        }
        try {
            //主表id
            List<String> idList = Arrays.asList(ids);
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ParentID", ExpressCompareType.In, idList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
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
            List<IdsVo> res = getBqlExecuter().executeSelectStatement(baseSql, refIds, new BaseConvertToList<IdsVo>() {
            });
            //报工人
            String userId = CAFContext.current.getCurrentSession().getUserId();
            //按照仓库，班次，时间和规则分组
            if (res.size() > 0) {
                Map<String, List<IdsVo>> collect = res.stream().collect(Collectors.groupingBy(e -> e.getMOMWAREHOUSE() + e.getMOMCLASSESID() + e.getMOMTIME() + e.getJCSJ()));
                for (String s : collect.keySet()) {
                    List<IdsVo> idsVos = collect.get(s);
                    for (IdsVo idsVo : idsVos) {
                        String ckId = idsVo.getMOMWAREHOUSE();
                        String bcId = idsVo.getMOMCLASSESID();
                        String momTime = idsVo.getMOMTIME();
                        String jcsj = idsVo.getJCSJ();
                        String sql = getSql(ckId, bcId, momTime, jcsj);
                        List<IdsVo> res1 = getBqlExecuter().executeSelectStatement(sql, refIds, new BaseConvertToList<IdsVo>() {
                        });
                        if (res1.size() > 0) {
                            String mainid = res1.get(0).getMAINID();
                            ModifyChangeDetail ykrwChange = new ModifyChangeDetail(mainid);
                            //新增一条移库任务明细数据
                            ArrayList<String> childCode = new ArrayList<>();
                            childCode.add("DGMOMGLYKRWMX");
                            ArrayList<String> mainId = new ArrayList<>();
                            mainId.add(mainid);
                            IEntityData YKRWMXData = YKRWLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(YKRWMXData.getID());
                            //主表作业仓库
                            AssociationInfo ZYCKAssociationInfo = new AssociationInfo();
                            ZYCKAssociationInfo.setValue("MomWarehouseId", idsVo.getMOMWAREHOUSE().toString());
                            ykrwChange.getPropertyChanges().put("MomWarehouseId", ZYCKAssociationInfo);
                            //基础数据
                            AssociationInfo JCSJssociationInfo = new AssociationInfo();
                            JCSJssociationInfo.setValue("MomBasicData", idsVo.getMOMMATERIALID());
                            childChange.getPropertyChanges().put("MomBasicData", JCSJssociationInfo);
                            //生产管理
                            AssociationInfo scAssociationInfo = new AssociationInfo();
                            scAssociationInfo.setValue("MomProductionOrderId", idsVo.getMOMPRODUCTIONORDERID());
                            childChange.getPropertyChanges().put("MomProductionOrderId", scAssociationInfo);
                            //移库数量 烘焙计划数量
                            childChange.getPropertyChanges().put("MomNumber", idsVo.getMOMNUMBER().intValue());
                            childChange.getPropertyChanges().put("MomTansferTime", new Date());
                            childChange.getPropertyChanges().put("MomhbjhmxId", idsVo.getMOMINVENTORY());
                            ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
                            //保存变更集
                            YKRWLcp.modify(ykrwChange);
                            YKRWLcp.save();
                        } else {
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
                            //任务时间
                            ykrwChange.getPropertyChanges().put("MomTaskTime", new Date());
                            //新增一条移库任务明细数据
                            ArrayList<String> childCode = new ArrayList<>();
                            childCode.add("DGMOMGLYKRWMX");
                            ArrayList<String> mainId = new ArrayList<>();
                            mainId.add(ykrwdata.getID());
                            IEntityData YKRWMXData = YKRWLcp.retrieveDefaultChild(childCode, mainId);
                            ModifyChangeDetail childChange = new ModifyChangeDetail(YKRWMXData.getID());
                            //主表作业仓库
                            AssociationInfo ZYCKAssociationInfo = new AssociationInfo();
                            ZYCKAssociationInfo.setValue("MomWarehouseId", idsVo.getMOMWAREHOUSE());
                            ykrwChange.getPropertyChanges().put("MomWarehouseId", ZYCKAssociationInfo);
                            //基础数据   ==========根据粗存明细id查询============
                            AssociationInfo JCSJssociationInfo = new AssociationInfo();
                            JCSJssociationInfo.setValue("MomBasicData", idsVo.getMOMMATERIALID());
                            childChange.getPropertyChanges().put("MomBasicData", JCSJssociationInfo);
                            //生产管理
                            AssociationInfo scAssociationInfo = new AssociationInfo();
                            scAssociationInfo.setValue("MomProductionOrderId", idsVo.getMOMPRODUCTIONORDERID());
                            childChange.getPropertyChanges().put("MomProductionOrderId", scAssociationInfo);
                            //移库数量 烘焙计划数量
                            childChange.getPropertyChanges().put("MomNumber", idsVo.getMOMNUMBER().intValue());
                            childChange.getPropertyChanges().put("MomTansferTime", new Date());
                            childChange.getPropertyChanges().put("MomhbjhmxId", idsVo.getMOMINVENTORY());
                            ykrwChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
                            //保存变更集
                            YKRWLcp.modify(ykrwChange);
                            YKRWLcp.save();
                        }
                    }
                }
            }
            //更新烘焙计划状态为已烘焙
           /* for (String id : idList) {
                IEntityData data = HBJHLcp.retrieve(id).getData();
                ModifyChangeDetail HBJHChange = new ModifyChangeDetail(data.getID());
                HBJHChange.getPropertyChanges().put("MomBakingStatus", "1");
                HBJHLcp.modify(HBJHChange);
            }
            HBJHLcp.save();*/
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        }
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

    public String getSql(String ckId, String bcId, String momTime, String jcsj) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                " t.MAINID " +
                " FROM( SELECT " +
                " m.ID CHILDID, " +
                " y.ID MAINID, " +
                " y.MOMWAREHOUSEID, " +
                " y.MOMCLASSESID, " +
                " TO_CHAR(y.MOMTASKTIME,'YYYY-MM-DD') MOMTIME, " +
                " to_char(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT(CONCAT( CONCAT( CONCAT(  " +
                " w.MOMSTANDARDBAKINGTIME, w.MOMBAKINGTIMEUPPERLIMIT ), w.MOMBAKINGTIMELOWERLIMIT ), w.MOMSTANDARDBAKINGTEMP ), " +
                " w.MOMUPPERLIMITOFBAKINGTEMP ),w.MOMLOWERLIMITOFBAKINGTEMP ),w.MOMREGULARMAXIMUMBAKINGTIMES ), " +
                " w.MOMNUCLEARPOWERMAXBAKINGTIMES ),w.MOMHDBAKINGTIMELOWERLIMIT ),w.MOMHDBAKINGTIMEUPPERLIMIT ), " +
                " w.MOMHDLOWERLIMITOFBAKINGTEMP ),w.MOMHDSTANDARDBAKINGTEMP ), " +
                " w.MOMHDSTANDARDBAKINGTIME ),w.MOMHDUPPERLIMITOFBAKINGTEMP )) JCSJ  " +
                "FROM " +
                " DGMOMPTDGMOMGLYKRWMX m  " +
                " LEFT JOIN DGMOMPTDGMOMGLYKRW y ON m.PARENTID = y.ID  " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON m.MOMBASICDATA = w.ID  " +
                "WHERE " +
                " m.MOMDATASTATE = 0  " +
                " AND y.MOMDATASTATE = 0) t " +
                " WHERE 1=1  " +
                " AND t.MOMWAREHOUSEID = '" + ckId + "' " +
                " AND t.MOMTIME = '" + momTime + "' " +
                " AND t.MOMCLASSESID = '" + bcId + "' ");
        if (jcsj != null) {
            sb.append(" AND t.JCSJ = '" + jcsj + "' ");
        }
        return sb.toString();
    }
}
