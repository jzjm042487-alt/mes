package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.endbakintime_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.common.SendMessageCommonMethods;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.util.LogUtil;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * 结束烘焙
 */
public class EndBakingTimeVOAction extends AbstractFSAction<VoidActionResult> {

    private String mainId;
    private String[] kcmxIds;
    private String endTime;
    private String reachTempTime;
    private BigDecimal actualMinTemp;
    private BigDecimal actualMaxTemp;


    public EndBakingTimeVOAction(String mainId, String[] kcmxIds, String endTime, String reachTempTime, BigDecimal actualMinTemp, BigDecimal actualMaxTemp) {

        this.mainId = mainId;
        this.kcmxIds = kcmxIds;
        this.endTime = endTime;
        this.reachTempTime = reachTempTime;
        this.actualMinTemp = actualMinTemp;
        this.actualMaxTemp = actualMaxTemp;
    }

    private static final String FORMAT_TEXT_MSG_ZFDY = "%s提交的%s，请进入%s页面进行查看";
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");


    @SneakyThrows
    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        String userName = CAFContext.current.getCurrentSession().getUserName();
        //烘焙记录卡的beId
        IStandardLcp bakingCardLcp = iLcpFactory.createLcpByBEId("2bc4bd0b-ed14-48a3-b98e-e2111759d20a");
        //烘机管理
        IStandardLcp dryerLcp = iLcpFactory.createLcpByBEId("cc20122f-bf7c-4be9-8773-c98af8288d9f");
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            Date endDate = parseDate(endTime);
            Date reachTempDate = parseDate(reachTempTime);
            for (String kcmxId : kcmxIds) {
                ModifyChangeDetail inventoryChange = new ModifyChangeDetail(kcmxId);
                inventoryChange.getPropertyChanges().put("MomEndBakingTime", endDate);
                inventoryChange.getPropertyChanges().put("MomIsGrant", "1");

                if (isNotEmpty(actualMinTemp)) {
                    inventoryChange.getPropertyChanges().put("MomActualMinTemp", actualMinTemp);
                }
                if (isNotEmpty(actualMaxTemp)) {
                    inventoryChange.getPropertyChanges().put("MomActualMaxTemp", actualMaxTemp);
                }
                if (reachTempDate != null) {
                    inventoryChange.getPropertyChanges().put("MomReachTempTime", reachTempDate);
                }
                inventoryLcp.modify(inventoryChange);
                // 查询并更新烘焙记录卡
                EntityFilter filter = new EntityFilter();
                filter.addFilterCondition(new FilterCondition(0, "MomHJGLId", ExpressCompareType.Equal, mainId, 0, ExpressRelationType.And, ExpressValueType.Value));
                filter.addFilterCondition(new FilterCondition(0, "MomInventoryId", ExpressCompareType.In, Arrays.asList(kcmxIds), 0, ExpressRelationType.And, ExpressValueType.Value));
                filter.addFilterCondition(new FilterCondition(0, "MomType", ExpressCompareType.Equal, "正常烘焙", 0, ExpressRelationType.And, ExpressValueType.Value));
                filter.addFilterCondition(new FilterCondition(0, "MomBakingStatus", ExpressCompareType.Equal, "1", 0, ExpressRelationType.Empty, ExpressValueType.Value));
                List<IEntityData> bakingCardList = bakingCardLcp.query(filter);
                for (IEntityData card : bakingCardList) {
                    ModifyChangeDetail cardChange = new ModifyChangeDetail(card.getID());
                    cardChange.getPropertyChanges().put("MomBakingEndTime", endDate);
                    cardChange.getPropertyChanges().put("MomBWStartTime", endDate);
                    cardChange.getPropertyChanges().put("MomBakingStatus", "4");
                    bakingCardLcp.modify(cardChange);
                }
            }
            inventoryLcp.save();
            bakingCardLcp.save();
            // 修改烘机状态
            ModifyChangeDetail dryerChange = new ModifyChangeDetail(mainId);
            dryerChange.getPropertyChanges().put("MomDryingMachineStatus", "2");
            dryerLcp.modify(dryerChange);
            dryerLcp.save();
            tran.commit();
            // 异步发送消息通知
            CompletableFuture.runAsync(() -> {
                try {
                    SendMessageCommonMethods msgSender = new SendMessageCommonMethods();
                    msgSender.sendMessageToZYDFByPhonesByCJQX(
                            String.format(FORMAT_TEXT_MSG_ZFDY, userName, "烘焙计划已完成烘焙", "烘机管理"),
                            null
                    );
                } catch (Exception ex) {
                    LogUtil.error(String.format("消息发送失败: %s", ex));
                }
            });

        } catch (Throwable e) {
            tran.rollback();
            LogUtil.error(String.format("结束烘焙失败: %s", e.getMessage()));
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null, ExceptionLevel.Warning, true);
        }
    }

    private static boolean isNotEmpty(Object val) {
        return val != null && !"".equals(val.toString());
    }

    private static Date parseDate(String str) throws ParseException {
        return (str != null && !str.isEmpty()) ? DATE_FORMAT.parse(str) : null;
    }
}
