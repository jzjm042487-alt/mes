package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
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

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * 更新开始/完成烘焙时间
 */
public class StartCompleteBakingTimeVOAction extends AbstractFSAction<VoidActionResult> {

    //库区ids  （弃用）
    private String[] ids;
    //烘焙标识 0：开始烘焙 1：完成烘焙
    private String flag;
    //仓库ids  （弃用）
    private String[] momWarehouseIds;
    //烘机主表选中的数据
    private String[] hjids;
    public static final String FORMAT_TEXT_MSG_ZFDY = "%s提交的%s,请进入%s页面进行查看";
    public StartCompleteBakingTimeVOAction(String[] ids, String flag, String[] momWarehouseIds, String[] hjids) {
        this.ids = ids;
        this.flag = flag;
        this.momWarehouseIds = momWarehouseIds;
        this.hjids = hjids;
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
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        String userName = CAFContext.current.getCurrentSession().getUserName();
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //烘焙记录卡的beId
        IStandardLcp hbjlkLcp = iLcpFactory.createLcpByBEId("2bc4bd0b-ed14-48a3-b98e-e2111759d20a");
        //烘机管理
        IStandardLcp hjglLcp = iLcpFactory.createLcpByBEId("cc20122f-bf7c-4be9-8773-c98af8288d9f");
        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
        //烘机ids
        List<String> hjList = Arrays.asList(hjids);
        if (!hjList.isEmpty()) {
            EntityFilter entityFilter = new EntityFilter();
            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, hjList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
            entityFilter.addFilterCondition(condition);
            List<IEntityData> hjDataList = this.getLcp().query(entityFilter);
            //操作人id
            String userId = CAFContext.current.getCurrentSession().getUserId();
            JpaTransaction tran = JpaTransaction.getTransaction();
            try {
                tran.begin(TransactionPropagation.REQUIRED);
                for (IEntityData hjData : hjDataList) {
                    //仓库id
                    String momWarehouseId = ((AssociationInfo) hjData.getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
                    //库区id
                    String momReservoirAreaId = ((AssociationInfo) hjData.getValue("MomReservoirAreaId")).getValue("MomReservoirAreaId").toString();
                    String sql = getKCMXBYCKANDKQBQL(momWarehouseId, momReservoirAreaId);
                    List<ResultVo> inventoryList = getBqlExecuter().executeSelectStatement(sql, new BaseConvertToList<ResultVo>() {
                    });
                    if (inventoryList.isEmpty()) {
                        throw new Exception("暂无可操作的烘焙数据，操作无效！");
                    }
                    //更新开始烘焙时间
                    if (flag.equals("0")) {
                        for (ResultVo kcmxData : inventoryList) {
                            if (kcmxData.getCOUNT().compareTo(kcmxData.getMOMBAKINGCOUNT().add(BigDecimal.ONE)) == -1) {
                                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", kcmxData.getID() + ",已经达到最大烘焙次数，不可再次烘焙!", null,
                                        ExceptionLevel.Warning, true);
                            }
                            ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxData.getID());
                            kcmxChange.getPropertyChanges().put("MomStartBakingTime", new Date());
                            kcmxChange.getPropertyChanges().put("MomBakingCount", Integer.valueOf(kcmxData.getMOMBAKINGCOUNT().add(BigDecimal.ONE).toString()));
                            kcmxChange.getPropertyChanges().put("MomIsGrant", "0");
                            inventoryLcp.modify(kcmxChange);
                            IEntityData data = hbjlkLcp.retrieveDefault();
                            ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                            //烘机管理id
                            AssociationInfo hjglAssociationInfo = new AssociationInfo();
                            hjglAssociationInfo.setValue("MomHJGLId", hjData.getID());
                            detail.getPropertyChanges().put("MomHJGLId", hjglAssociationInfo);
                            //库存明细id
                            AssociationInfo kcmxAssociationInfo = new AssociationInfo();
                            kcmxAssociationInfo.setValue("MomInventoryId", kcmxData.getID());
                            detail.getPropertyChanges().put("MomInventoryId", kcmxAssociationInfo);
                            AssociationInfo employeeAssociationInfo = new AssociationInfo();
                            employeeAssociationInfo.setValue("MomEmployeeId", userId);
                            detail.getPropertyChanges().put("MomEmployeeId", employeeAssociationInfo);
                            detail.getPropertyChanges().put("MomBakingStartTime", new Date());
                            detail.getPropertyChanges().put("MomType", "正常烘焙");
                            detail.getPropertyChanges().put("MomBakingStatus", "1");
                            detail.getPropertyChanges().put("MomBakingNumber", kcmxData.getMOMPHYSICALLNVENTORY());
                            detail.getPropertyChanges().put("MomBakingCount", kcmxData.getMOMBAKINGCOUNT().add(BigDecimal.ONE));
                            detail.getPropertyChanges().put("MomInspectionCode", kcmxData.getMOMINSPECTIONCODE());
                            hbjlkLcp.modify(detail);
                        }
                        //烘机状态改为烘焙中
                        ModifyChangeDetail detail = new ModifyChangeDetail(hjData.getID());
                        detail.getPropertyChanges().put("MomDryingMachineStatus", "1");
                        hjglLcp.modify(detail);
                    }
                    //更新完成烘焙时间
                    if (flag.equals("1")) {
                        for (ResultVo data : inventoryList) {
                            ModifyChangeDetail ykrwChange = new ModifyChangeDetail(data.getID());
                            ykrwChange.getPropertyChanges().put("MomEndBakingTime", new Date());
                            inventoryLcp.modify(ykrwChange);
                            EntityFilter entityFilter1 = new EntityFilter();
                            FilterCondition condition1 = new FilterCondition(0, "ID", ExpressCompareType.In, hjList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                            entityFilter1.addFilterCondition(condition1);
                        }
                        //烘机状态改为保温
                        ModifyChangeDetail hjglChange = new ModifyChangeDetail(hjData.getID());
                        hjglChange.getPropertyChanges().put("MomDryingMachineStatus", "2");
                        this.getLcp().modify(hjglChange);
                    }
                }
                inventoryLcp.save();
                hbjlkLcp.save();
                hjglLcp.save();
                this.getLcp().save();
                tran.commit();
                // 发送通知
                CompletableFuture.runAsync(() -> {
                    try {
                        SendMessageCommonMethods sendMessageCommonMethods = new SendMessageCommonMethods();
                        sendMessageCommonMethods.sendMessageToZYDFByPhonesByCJQX(
                                String.format(FORMAT_TEXT_MSG_ZFDY, userName, "烘焙计划已开始烘焙", "烘机管理"), null
                        );
                    } catch (Exception e) {
                        LogUtil.error(String.format("消息发送失败: %s", e));
                    }
                });
            } catch (Throwable e) {
                tran.rollback();
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                        ExceptionLevel.Warning, true);
            }
        }
    }

    private String getKCMXBYCKANDKQBQL(String ckId, String kqId) {
        StringBuilder sb = new StringBuilder();
        sb.append(" SELECT " +
                "  c.ID, " +
                "  NVL(c.MOMBAKINGCOUNT,0) MOMBAKINGCOUNT," +
                "  c.MOMPHYSICALLNVENTORY, " +
                "  CASE " +
                " WHEN h.MOMDRYINGMACHINETYPE = '0' THEN " +
                " nvl(w.MOMREGULARMAXIMUMBAKINGTIMES,'0' ) " +
                " WHEN h.MOMDRYINGMACHINETYPE = '1' THEN " +
                " nvl(w.MOMNUCLEARPOWERMAXBAKINGTIMES ,'0') " +
                " END AS COUNT  " +
                " FROM " +
                " DGMOMPTDGMOMGLLJJCKGLKCMX c " +
                " LEFT JOIN DGMOMPTDGMOMGLSYMHJGL h ON h.MOMWAREHOUSEID = c.MOMWAREHOUSEID AND  " +
                " h.MOMRESERVOIRAREAID = c.MOMRESERVOIRAREAID " +
                " LEFT JOIN DGMOMPTDGMOMGLLJJCKGLJCSJWH w ON c.MOMMATERIALID = w.ID  " +
                " WHERE " +
                " c.MOMDATASTATE = 0  " +
                " AND h.MOMDATASTATE = 0 " +
                " AND c.MOMPHYSICALLNVENTORY > 0 " +
                " AND c.MOMWAREHOUSEID = '" + ckId + "'  " +
                " AND c.MOMRESERVOIRAREAID = '" + kqId + "'  ");
        return sb.toString();
    }
}
