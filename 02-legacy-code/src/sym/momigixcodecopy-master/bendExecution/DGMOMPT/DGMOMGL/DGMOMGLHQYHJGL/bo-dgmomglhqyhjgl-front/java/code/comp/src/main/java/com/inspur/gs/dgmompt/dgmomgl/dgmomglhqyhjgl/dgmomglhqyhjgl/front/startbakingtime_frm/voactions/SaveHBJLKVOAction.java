package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.startbakingtime_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.common.SendMessageCommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.vo.ResultVo;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.util.LogUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import lombok.SneakyThrows;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * 更新开始完成烘焙时间，烘焙次数 和状态
 */
public class SaveHBJLKVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String[] kcmxIds;
    private String startTime;


    public SaveHBJLKVOAction(String mainId, String[] kcmxIds, String startTime) {

        this.mainId = mainId;
        this.kcmxIds = kcmxIds;
        this.startTime = startTime;
    }

    public static final String FORMAT_TEXT_MSG_ZFDY = "%s提交了%s,请进入%s页面进行查看";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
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
        ILcpFactory lcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        String userName = CAFContext.current.getCurrentSession().getUserName();
        String userId = CAFContext.current.getCurrentSession().getUserId();

        // LCP 实体
        IStandardLcp inventoryLcp = lcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        IStandardLcp dryerLcp = lcpFactory.createLcpByBEId("cc20122f-bf7c-4be9-8773-c98af8288d9f");
        IStandardLcp bakingCardLcp = lcpFactory.createLcpByBEId("2bc4bd0b-ed14-48a3-b98e-e2111759d20a");

        // 获取仓库、库区
        IEntityData dryerData = dryerLcp.retrieve(mainId).getData();
        String warehouseId = getAssociationId(dryerData, "MomWarehouseId");
        String reservoirAreaId = getAssociationId(dryerData, "MomReservoirAreaId");

        // 查询库存明细
        List<String> refIds = Arrays.asList(
                "90cd86d6-dcc5-4907-b058-4cd940443de7",
                "cc20122f-bf7c-4be9-8773-c98af8288d9f",
                "746dabd6-d7bc-4068-ae03-85124b5d74ba"
        );
        String sql = getKCMXBYCKANDKQBQL(warehouseId, reservoirAreaId);
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        List<ResultVo> inventoryList = getBqlExecuter().executeSelectStatement(sql, refIds, new BaseConvertToList<ResultVo>() {
        });

        JpaTransaction tran = JpaTransaction.getTransaction();

        try {
            tran.begin(TransactionPropagation.REQUIRED);

            Date parsedStartTime = parseDate(startTime);

            for (ResultVo inv : inventoryList) {
                BigDecimal newCount = inv.getMOMBAKINGCOUNT().add(BigDecimal.ONE);
                if (inv.getCOUNT().compareTo(newCount) < 0) {
                    throw new CAFRuntimeException("烘焙次数异常", "bakeOverLimit",
                            inv.getID() + "：库存明细已达最大烘焙次数，不可再次烘焙！",
                            null, ExceptionLevel.Warning, true);
                }

                // 修改库存明细
                ModifyChangeDetail inventoryChange = new ModifyChangeDetail(inv.getID());
                inventoryChange.getPropertyChanges().put("MomStartBakingTime", parsedStartTime);
                inventoryChange.getPropertyChanges().put("MomBakingCount", newCount.intValue());
                inventoryLcp.modify(inventoryChange);

                // 插入烘焙记录卡
                IEntityData bakingCard = bakingCardLcp.retrieveDefault();
                ModifyChangeDetail cardChange = new ModifyChangeDetail(bakingCard.getID());

                cardChange.getPropertyChanges().put("MomHJGLId", createAssociation("MomHJGLId", mainId));
                cardChange.getPropertyChanges().put("MomInventoryId", createAssociation("MomInventoryId", inv.getID()));
                cardChange.getPropertyChanges().put("MomEmployeeId", createAssociation("MomEmployeeId", userId));

                cardChange.getPropertyChanges().put("MomBakingNumber", inv.getMOMPHYSICALLNVENTORY());
                cardChange.getPropertyChanges().put("MomBakingCount", newCount);
                cardChange.getPropertyChanges().put("MomInspectionCode", inv.getMOMINSPECTIONCODE());
                cardChange.getPropertyChanges().put("MomType", "正常烘焙");
                bakingCardLcp.modify(cardChange);
            }
            // 更新烘机状态为“1-烘焙中”
            ModifyChangeDetail dryerChange = new ModifyChangeDetail(mainId);
            dryerChange.getPropertyChanges().put("MomDryingMachineStatus", "1");
            dryerLcp.modify(dryerChange);
            // 批量提交
            inventoryLcp.save();
            bakingCardLcp.save();
            dryerLcp.save();
            tran.commit();
            // 发送通知
            CompletableFuture.runAsync(() -> {
                try {
                    SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                    sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX(
                            String.format(FORMAT_TEXT_MSG_ZFDY, userName, "提交的烘焙计划已开始烘焙", "烘机管理"), null
                    );
                } catch (Exception e) {
                    LogUtil.error(String.format("消息发送失败: %s", e));
                }
            });
        } catch (Throwable e) {
            tran.rollback();
            e.printStackTrace(); // 建议替换为 log.error
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }

    }

    private String getKCMXBYCKANDKQBQL(String ckId, String kqId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  c.ID,c.MOMPHYSICALLNVENTORY,c.MOMINSPECTIONCODE, " +
                "  nvl(c.MOMBAKINGCOUNT, 0 ) MOMBAKINGCOUNT, " +
                "  CASE " +
                " WHEN h.MOMDRYINGMACHINETYPE = '0' THEN " +
                " nvl(w.MOMREGULARMAXIMUMBAKINGTIMES, 0 ) " +
                " WHEN h.MOMDRYINGMACHINETYPE = '1' THEN " +
                " nvl(w.MOMNUCLEARPOWERMAXBAKINGTIMES , 0) " +
                " END AS COUNT  " +
                "FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX c " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMHJGL h ON h.MOMWAREHOUSEID = c.MOMWAREHOUSEID AND  " +
                " h.MOMRESERVOIRAREAID = c.MOMRESERVOIRAREAID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON c.MOMMATERIALID = w.ID  " +
                "WHERE " +
                " c.MOMDATASTATE = 0  " +
                " AND h.MOMDATASTATE = 0 " +
                " AND c.MOMPHYSICALLNVENTORY > 0 " +
                " AND c.MOMWAREHOUSEID = '" + ckId + "'  " +
                " AND c.MOMRESERVOIRAREAID = '" + kqId + "'  ");
        return sb.toString();
    }

    private static Date parseDate(String dateStr) throws ParseException {
        return (dateStr != null && !dateStr.trim().isEmpty()) ? DATE_FORMAT.parse(dateStr) : null;
    }

    private static AssociationInfo createAssociation(String key, String value) {
        AssociationInfo info = new AssociationInfo();
        info.setValue(key, value);
        return info;
    }

    private static String getAssociationId(IEntityData entity, String key) {
        Object val = entity.getValue(key);
        if (val instanceof AssociationInfo) {
            return ((AssociationInfo) val).getValue(key).toString();
        }
        return null;
    }

}
