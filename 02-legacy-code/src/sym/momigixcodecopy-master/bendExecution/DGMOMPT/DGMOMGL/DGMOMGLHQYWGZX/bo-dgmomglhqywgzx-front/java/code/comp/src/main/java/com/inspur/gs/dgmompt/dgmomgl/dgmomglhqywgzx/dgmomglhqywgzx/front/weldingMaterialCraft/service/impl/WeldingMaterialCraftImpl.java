package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.service.impl;


import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.edp.wf.runtime.api.RuntimeExecutionService;
import com.inspur.edp.wf.runtime.api.payload.StartProcessPayload;
import com.inspur.edp.wf.runtime.entity.ExecutionResponse;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.enumConfig.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.utils.SessionUtils;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo.TeamInfoVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.util.*;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.dto.WeldingProcessParam;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.query.WeldingProcessParamQuery;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.service.WeldingMaterialCraftService;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

/**
 * @Title: WeldingMaterialCraftImpl.java
 * @Description:
 * @author: sym
 * @date: 2026/2/24 17:19
 */
@Service
public class WeldingMaterialCraftImpl extends BaseService implements WeldingMaterialCraftService {

    @Override
    public IBqlExecuter getBqlExecuter() {
        IBqlExecuter bqlExecuter = super.getBqlExecuter();
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    private static final String PROCESS_TYPE_ID = "b3328efb-6c94-4cd1-b11d-1a5865c31a6a";
//    public static final String SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.startProcess";
//    public static final String CANCEL_SERVICE_ID = "com.inspur.edp.wf.runtime.api.RuntimeExecutionService.cancelSubmit";
//    public static final String SUNAME = "wf";
//    private RpcClient rpcClient = SpringBeanUtils.getBean(RpcClient.class);


    @Override
    public Result<?> addOrUpdate(List<WeldingProcessParam> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Result.error("param is null");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp lcp = LcpUtil.getLcpByMetaId(EntityIdEnum.HCGYBMETAID.getMetaId());
            for (WeldingProcessParam param : list) {
                String id = "";
                if (param.getId() != null) {
                    id = param.getId();
                } else {
                    IEntityData data = lcp.retrieveDefault();
                    id = data.getID();
                }
                ModifyChangeDetail detail = new ModifyChangeDetail(id);
                HashMap<String, Object> changes = detail.getPropertyChanges();
                changes.put("BaseMaterial1", param.getBaseMaterial1());
                changes.put("BaseMaterial2", param.getBaseMaterial2());
                changes.put("StructuralComponent", param.getStructuralComponent());
                changes.put("WeldingMethod", param.getWeldingMethod());          // 焊接方法
                changes.put("WeldingSpeed", param.getWeldingSpeed());            // 焊接速度
                changes.put("WeldingCurrent", param.getWeldingCurrent());        // 焊接电流
                changes.put("PreheatingTemperature", param.getPreheatingTemperature()); // 预热温度
                changes.put("Specifications", param.getSpecifications());        // 规格
                changes.put("MomNotes", param.getMomNotes());                    // 工艺备注
                changes.put("WeldingVoltage", param.getWeldingVoltage());        // 焊接电压
                changes.put("InterpassTemperature", param.getInterpassTemperature()); // 层间温度
                changes.put("WeldingMaterialGrade", param.getWeldingMaterialGrade()); // 焊接材料等级
                lcp.modify(detail);
            }
            lcp.save();
            return Result.OK("操作成功！");
        });
    }

    @Override
    public Result<?> getById(WeldingProcessParamQuery query) {
        if (query == null || !isNotBlank(query.getId())) {
            return Result.error(" query or id is null");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = queryWeldingProcessParamDetailSql(query.getId());
            LogUtil.error("焊接工艺参数详情查询sql", sql);
            List<WeldingProcessParam> detail = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldingProcessParam>() {
            });
            LogUtil.error("焊接工艺参数详情查询结果", detail == null ? "" : detail.toString());
            return Result.OK(detail, "查询详情成功！");
        });
    }

    /**
     * 构建根据ID查询焊接工艺参数详情的SQL
     */
    private String queryWeldingProcessParamDetailSql(String id) {
        String selectColumns = "     wp.ID ID,\n" +
                "    wp.BASEMATERIAL1 BASEMATERIAL1,\n" +
                "    wp.BASEMATERIAL2 BASEMATERIAL2,\n" +
                "    wp.MOMNOTES MOMNOTES,\n" +
                "    wp.PREHEATINGTEMPERATURE PREHEATINGTEMPERATURE,\n" +
                "    wp.PROCESSINSTANCE PROCESSINSTANCE,\n" +
                "    wp.SPECIFICATIONS SPECIFICATIONS,\n" +
                "    wp.STRUCTURALCOMPONENT STRUCTURALCOMPONENT,\n" +
                "    wp.VERSION VERSION,\n" +
                "    wp.WELDINGCURRENT WELDINGCURRENT,\n" +
                "    wp.WELDINGMATERIALGRADE WELDINGMATERIALGRADE,\n" +
                "    wp.WELDINGMETHOD WELDINGMETHOD,\n" +
                "    wp.WELDINGSPEED WELDINGSPEED,\n" +
                "    wp.WELDINGVOLTAGE WELDINGVOLTAGE\n";
        String fromWhere = " from DGMOMPTDGMOMGLSYMHCGYB106 wp\n" +
                " where 1=1 AND wp.ID = '" + escapeSql(id) + "' ";
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }

    @Override
    public Result<?> getList(WeldingProcessParamQuery query) {
        return SessionUtils.executeMethod(() -> {
            String sql = queryWeldingProcessParamListSql(query);
            LogUtil.error("焊接工艺参数查询sql", sql);
            List<WeldingProcessParam> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WeldingProcessParam>() {
            });
            LogUtil.error("焊接工艺参数查询结果", CollectionUtils.isEmpty(list) ? "" : list.toString());
            String countListSql = queryWeldingProcessParamCountListSql(query);
            Object o = getBqlExecuter().executeScalar(countListSql);
            return Result.OK(list, "查询成功！", o == null ? 0 : Integer.valueOf(o.toString()));
        });
    }

    /**
     * 构建焊接工艺参数列表查询SQL（带分页）
     */
    private String queryWeldingProcessParamListSql(WeldingProcessParamQuery query) {
        String filterConditions = buildWeldingProcessParamFilterConditions(query);
        String selectColumns = "     wp.ID ID,\n" +
                "    wp.BASEMATERIAL1 BASEMATERIAL1,\n" +
                "    wp.BASEMATERIAL2 BASEMATERIAL2,\n" +
                "    wp.MOMNOTES MOMNOTES,\n" +
                "    wp.PREHEATINGTEMPERATURE PREHEATINGTEMPERATURE,\n" +
                "    wp.PROCESSINSTANCE PROCESSINSTANCE,\n" +
                "    wp.SPECIFICATIONS SPECIFICATIONS,\n" +
                "    wp.STRUCTURALCOMPONENT STRUCTURALCOMPONENT,\n" +
                "    wp.WELDINGCURRENT WELDINGCURRENT,\n" +
                "    wp.WELDINGMATERIALGRADE WELDINGMATERIALGRADE,\n" +
                "    wp.WELDINGMETHOD WELDINGMETHOD,\n" +
                "    wp.WELDINGSPEED WELDINGSPEED,\n" +
                "    wp.BILLSTATUS BILLSTATUS,\n" +
                "    wp.WELDINGVOLTAGE WELDINGVOLTAGE\n";
        String fromWhere = " from DGMOMPTDGMOMGLSYMHCGYB106 wp\n" +
                " where wp.MOMDATASTATE = 0  " + filterConditions;
        String sql = SqlPageHelper.buildPagedSql(selectColumns, fromWhere, "", query.getPageNum(), query.getPageSize());
        return sql;
    }

    /**
     * 构建焊接工艺参数总数查询SQL
     */
    private String queryWeldingProcessParamCountListSql(WeldingProcessParamQuery query) {
        String filterConditions = buildWeldingProcessParamFilterConditions(query);
        String selectColumns = "    COUNT(1) COUNT\n";
        String fromWhere = " from DGMOMPTDGMOMGLSYMHCGYB106 wp\n" +
                " where wp.MOMDATASTATE = 0 " + filterConditions;
        String sql = SqlPageHelper.buildSimpleSql(selectColumns, fromWhere, "");
        return sql;
    }


    /**
     * 构建焊接工艺参数全字段查询条件
     */
    public String buildWeldingProcessParamFilterConditions(WeldingProcessParamQuery query) {
        StringBuilder filter = new StringBuilder();

        if (isNotBlank(query.getBaseMaterial1())) {
            filter.append(" AND wp.BASEMATERIAL1 LIKE '%").append(escapeSql(query.getBaseMaterial1())).append("%' ");
        }

        if (isNotBlank(query.getBaseMaterial2())) {
            filter.append(" AND wp.BASEMATERIAL2 LIKE '%").append(escapeSql(query.getBaseMaterial2())).append("%' ");
        }

        if (isNotBlank(query.getMomNotes())) {
            filter.append(" AND wp.MOMNOTES LIKE '%").append(escapeSql(query.getMomNotes())).append("%' ");
        }

        if (isNotBlank(query.getPreheatingTemperature())) {
            filter.append(" AND wp.PREHEATINGTEMPERATURE LIKE '%").append(escapeSql(query.getPreheatingTemperature())).append("%' ");
        }

        if (isNotBlank(query.getSpecifications())) {
            filter.append(" AND wp.SPECIFICATIONS LIKE '%").append(escapeSql(query.getSpecifications())).append("%' ");
        }

        if (isNotBlank(query.getStructuralComponent())) {
            filter.append(" AND wp.STRUCTURALCOMPONENT LIKE '%").append(escapeSql(query.getStructuralComponent())).append("%' ");
        }

        if (isNotBlank(query.getWeldingCurrent())) {
            filter.append(" AND wp.WELDINGCURRENT LIKE '%").append(escapeSql(query.getWeldingCurrent())).append("%' ");
        }

        if (isNotBlank(query.getWeldingMaterialGrade())) {
            filter.append(" AND wp.WELDINGMATERIALGRADE LIKE '%").append(escapeSql(query.getWeldingMaterialGrade())).append("%' ");
        }

        if (isNotBlank(query.getWeldingMethod())) {
            filter.append(" AND wp.WELDINGMETHOD LIKE '%").append(escapeSql(query.getWeldingMethod())).append("%' ");
        }

        if (isNotBlank(query.getWeldingSpeed())) {
            filter.append(" AND wp.WELDINGSPEED LIKE '%").append(escapeSql(query.getWeldingSpeed())).append("%' ");
        }
        if (isNotBlank(query.getWeldingVoltage())) {
            filter.append(" AND wp.WELDINGVOLTAGE LIKE '%").append(escapeSql(query.getWeldingVoltage())).append("%' ");
        }
        return filter.toString();
    }

    @Override
    public Result<?> batchDelete(List<String> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return Result.error("删除参数不能为空！");
        }
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp lcp = LcpUtil.getLcpByMetaId(EntityIdEnum.HCGYBMETAID.getMetaId());
            ids.forEach(id -> {
                ModifyChangeDetail detail = new ModifyChangeDetail(id);
                detail.getPropertyChanges().put("MomDataState", true);
                lcp.modify(detail);
            });
            lcp.save();
            return Result.OK("删除成功！");
        });
    }

    @Override
    public Result<?> batchSubmit(List<String> ids) {
        if (CollectionUtils.isEmpty(ids)) {
            return Result.error("提交参数不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            RuntimeExecutionService executionService = SpringBeanUtils.getBean(RuntimeExecutionService.class);
            ids.forEach(id -> {
                StartProcessPayload payload = new StartProcessPayload();
                payload.setDataId(id);
                payload.setBizDefKey(PROCESS_TYPE_ID);
                ExecutionResponse response = executionService.startProcess(payload);
                LogUtil.error(String.format("焊接工艺参数提交审批返回结果{%s}", response == null ? "" : response.toString()));
            });
            return Result.OK("提交审批成功！");
        });
    }

    @Override
    public Result<?> batchCancel(List<String> procInstIds) {
        if (CollectionUtils.isEmpty(procInstIds)) {
            return Result.error("提交参数不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            RuntimeExecutionService executionService = SpringBeanUtils.getBean(RuntimeExecutionService.class);
            procInstIds.forEach(id -> {
                executionService.cancelSubmit(id);
            });
            return Result.OK("取消审批成功！");
        });
    }

    @Override
    public Result<?> isPermission(TeamInfoVo teamInfoVo) {
        if (teamInfoVo == null || StringConvertUtil.isEmpty(teamInfoVo.getID())) {
            return Result.error("班组id不能为空！");
        }
        return SessionUtils.executeMethod(() -> {
            String sql = " select u.ID\n" +
                    "from DGMOMPTDGMOMGLHQYBZGL b\n" +
                    "         left join DGMOMPTABOUTUSERS u on u.PARENTID = b.ID\n" +
                    "where b.MOMDATASTATE = 0\n" +
                    "  and u.MOMDATASTATE = 0\n" +
                    "  and b.ID = '" + teamInfoVo.getID() + "'\n" +
                    "  and u.MOMEMPLOYEEID = '" + CAFContext.current.getCurrentSession().getUserId() + "' ";
            Object o = getBqlExecuter().executeScalar(sql);
            return Result.OK(o != null);
        });
    }

}
