package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps;

import com.alibaba.fastjson.JSON;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps.dto.WpsDetailSyncDTO;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.commoncmps.vo.ProductionProgressVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils.IpConfig;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils.LogUtil;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.back.utils.SendHttpUtil;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Component
@Slf4j
public class CommonSchedule {

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    public void handleWPSNumberTask() {
        log.error("开始处理一体化wps数据");
        String sql = Sql();
        List<WpsDetailSyncDTO> list = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<WpsDetailSyncDTO>() {
        });
        if (!CollectionUtils.isEmpty(list)) {
            Map<String, List<WpsDetailSyncDTO>> withParent = list.stream()
                    .filter(d -> d.getId() != null && !d.getId().trim().isEmpty())
                    .collect(Collectors.groupingBy(WpsDetailSyncDTO::getId));
            Map<String, List<WpsDetailSyncDTO>> withoutParent = list.stream()
                    .filter(d -> d.getId() == null || d.getId().trim().isEmpty())
                    .collect(Collectors.groupingBy(d ->
                            (d.getWpsNumber() == null ? "" : d.getWpsNumber()) + "|" + (d.getVersionNumber() == null ? "" : d.getVersionNumber())));
            JpaTransaction tran = JpaTransaction.getTransaction();
            try {
                tran.begin(TransactionPropagation.REQUIRED);
                SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
                ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
                IStandardLcp mainLcp = lcpFactory.createLcpByBEId("2a082498-5eaf-4af1-b9da-73bbd8e2e942");
                // 处理已有 parentId 的分组：删除旧明细（JDBC），通过 LCP 插入新明细
                String deleteDetailSql = "UPDATE DGMOMPTDGMOMGLLXWPSMX SET MOMDATASTATE = 1 WHERE PARENTID = '%s'";
                for (Map.Entry<String, List<WpsDetailSyncDTO>> e : withParent.entrySet()) {
                    String parentId = e.getKey();
                    // 删除已有明细
                    getBqlExecuter().executeBqlStatement(String.format(deleteDetailSql, parentId));
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(parentId);
                    for (WpsDetailSyncDTO dto : e.getValue()) {
                        String childId = mainLcp.retrieveDefaultChild(Collections.singletonList("DGMOMGLLXWPSMX"), Collections.singletonList(parentId)).getID();
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                        childChange.getPropertyChanges().put("MinYlTemperatureRequirement", dto.getMinYlTemperatureRequirement());
                        childChange.getPropertyChanges().put("MaxYlTemperature", dto.getMaxYlTemperature());
                        childChange.getPropertyChanges().put("MaxCjTemperature", dto.getMaxCjTemperature());
                        childChange.getPropertyChanges().put("BaseMetalThickness", dto.getBaseMetalThickness());
                        childChange.getPropertyChanges().put("MaxHrTemperature", dto.getMaxHrTemperature());
                        childChange.getPropertyChanges().put("MaxHrTime", dto.getMaxHrTime());
                        childChange.getPropertyChanges().put("ProtectiveGas", dto.getProtectiveGas());
                        childChange.getPropertyChanges().put("MaxGasFlowRate", dto.getMaxGasFlowRate());
                        childChange.getPropertyChanges().put("WeldLayer", dto.getWeldLayer());
                        childChange.getPropertyChanges().put("WeldingMethod", dto.getWeldingMethod());
                        childChange.getPropertyChanges().put("WeldingFillerMetalType", dto.getWeldingFillerMetalType());
                        childChange.getPropertyChanges().put("FluxesFillerMetalType", dto.getFluxesFillerMetalType());
                        childChange.getPropertyChanges().put("FillerMetalDiameter", dto.getFillerMetalDiameter());
                        childChange.getPropertyChanges().put("CurrentPolarity", dto.getCurrentPolarity());
                        childChange.getPropertyChanges().put("MaxCurrent", dto.getMaxCurrent());
                        childChange.getPropertyChanges().put("MaxVoltage", dto.getMaxVoltage());
                        childChange.getPropertyChanges().put("MaxWeldingSpeed", dto.getMaxWeldingSpeed());
                        childChange.getPropertyChanges().put("MaxLineEnergy", dto.getMaxLineEnergy());
                        ValueObjModifyChangeDetail createEdit = new ValueObjModifyChangeDetail();
                        createEdit.getPropertyChanges().put("CreatedBy", "一体化");
                        createEdit.getPropertyChanges().put("LastChangedBy", "一体化");
                        childChange.getPropertyChanges().put("MomCreateEdit", createEdit);
                        mainChange.addChildChangeSet("DGMOMGLLXWPSMX", childChange
                        );
                        mainLcp.modify(mainChange);
                    }
                }
                // 处理没有 parentId 的分组：通过 LCP 插入父表和明细
                for (Map.Entry<String, List<WpsDetailSyncDTO>> e : withoutParent.entrySet()) {
                    List<WpsDetailSyncDTO> group = e.getValue();
                    if (group == null || group.isEmpty()) continue;
                    WpsDetailSyncDTO first = group.get(0);
                    // 创建父表记录
                    String mainId = mainLcp.retrieveDefault().getID();
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                    mainChange.getPropertyChanges().put("WPSNumber", first.getWpsNumber());
                    mainChange.getPropertyChanges().put("VersionNumber", first.getVersionNumber());
                    mainChange.getPropertyChanges().put("MomDataState", "0");
                    mainChange.getPropertyChanges().put("WorkshopId", "a25ba54e-3a09-479b-aaff-d6b4181bce86");
                    ValueObjModifyChangeDetail mainCreate = new ValueObjModifyChangeDetail();
                    mainCreate.getPropertyChanges().put("CreatedBy", "一体化");
//                            mainCreate.getPropertyChanges().put("CreatedOn", new Date());
                    mainCreate.getPropertyChanges().put("LastChangedBy", "一体化");
                    mainChange.getPropertyChanges().put("MomCreateEdit", mainCreate);
                    // 插入本分组明细
                    for (WpsDetailSyncDTO dto : group) {
                        String childId = mainLcp.retrieveDefaultChild(Collections.singletonList("DGMOMGLLXWPSMX"), Collections.singletonList(mainId)).getID();
                        ModifyChangeDetail childChange = new ModifyChangeDetail(childId);
                        childChange.getPropertyChanges().put("MinYlTemperatureRequirement", dto.getMinYlTemperatureRequirement());
                        childChange.getPropertyChanges().put("MaxYlTemperature", dto.getMaxYlTemperature());
                        childChange.getPropertyChanges().put("MaxCjTemperature", dto.getMaxCjTemperature());
                        childChange.getPropertyChanges().put("BaseMetalThickness", dto.getBaseMetalThickness());
                        childChange.getPropertyChanges().put("MaxHrTemperature", dto.getMaxHrTemperature());
                        childChange.getPropertyChanges().put("MaxHrTime", dto.getMaxHrTime());
                        childChange.getPropertyChanges().put("ProtectiveGas", dto.getProtectiveGas());
                        childChange.getPropertyChanges().put("MaxGasFlowRate", dto.getMaxGasFlowRate());
                        childChange.getPropertyChanges().put("WeldLayer", dto.getWeldLayer());
                        childChange.getPropertyChanges().put("WeldingMethod", dto.getWeldingMethod());
                        childChange.getPropertyChanges().put("WeldingFillerMetalType", dto.getWeldingFillerMetalType());
                        childChange.getPropertyChanges().put("FluxesFillerMetalType", dto.getFluxesFillerMetalType());
                        childChange.getPropertyChanges().put("FillerMetalDiameter", dto.getFillerMetalDiameter());
                        childChange.getPropertyChanges().put("CurrentPolarity", dto.getCurrentPolarity());
                        childChange.getPropertyChanges().put("MaxCurrent", dto.getMaxCurrent());
                        childChange.getPropertyChanges().put("MaxVoltage", dto.getMaxVoltage());
                        childChange.getPropertyChanges().put("MaxWeldingSpeed", dto.getMaxWeldingSpeed());
                        childChange.getPropertyChanges().put("MaxLineEnergy", dto.getMaxLineEnergy());
                        ValueObjModifyChangeDetail createEdit = new ValueObjModifyChangeDetail();
                        createEdit.getPropertyChanges().put("CreatedBy", "一体化");
                        createEdit.getPropertyChanges().put("LastChangedBy", "一体化");
                        childChange.getPropertyChanges().put("MomCreateEdit", createEdit);
                        mainChange.addChildChangeSet("DGMOMGLLXWPSMX", childChange);
                        mainLcp.modify(mainChange);
                    }
                }
                mainLcp.save();
                tran.commit();
            } catch (Throwable e) {
                tran.rollback();
                LogUtil.error(e.getMessage());
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "wps号处理失败！" + e.getLocalizedMessage(), null,
                        ExceptionLevel.Warning, true);
            } finally {
                SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
            }
        }
    }

    private String Sql() {
        return " select w.ID,\n" +
                "       m.\"wpsh\"            as WPSNUMBER,\n" +
                "       m.\"wpsbbh\"          as VERSIONNUMBER,\n" +
                "       ''                  as MINYLTEMPERATUREREQUIREMENT,\n" +
                "       m.\"yrwd\"            as MAXYLTEMPERATURE,\n" +
                "       m.\"cjwd\"            as MAXCJTEMPERATURE,\n" +
                "       ''                  as BASEMETALTHICKNESS,\n" +
                "       m.\"hrwd\"            as MAXHRTEMPERATURE,\n" +
                "       ''                  as MAXHRTIME,\n" +
                "       to_char(m.\"bhqtsm\") as PROTECTIVEGAS,\n" +
                "       ''                  as MAXGASFLOWRATE,\n" +
                "       ''                  as WELDLAYER,\n" +
                "       mx.\"hjff\"           as WELDINGMETHOD,\n" +
                "       ''                  as WELDINGFILLERMETALTYPE,\n" +
                "       ''                  as FLUXESFILLERMETALTYPE,\n" +
                "       ''                  as FILLERMETALDIAMETER,\n" +
                "       ''                  as CURRENTPOLARITY,\n" +
                "       mx.\"hjdl\"           as MAXCURRENT,\n" +
                "       mx.\"hjdy\"           as MAXVOLTAGE,\n" +
                "       mx.\"hjsd\"           as MAXWELDINGSPEED,\n" +
                "       mx.\"hjxnnl\"         as MAXLINEENERGY\n" +
                "from DGMOMGLLJPLMCGFJWPS m\n" +
                "         left join DGMOMGLLJPLMCGFJWPSHC mx on mx.\"wpsbh\" = m.\"wpsh\"\n" +
                "         left join DGMOMPTDGMOMGLLXWPS w\n" +
                "                   on w.WPSNUMBER = m.\"wpsh\" and w.VERSIONNUMBER = m.\"wpsbbh\" and w.MOMDATASTATE = 0  ";
    }

}