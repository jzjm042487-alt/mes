package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.conver.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhjgl.dgmomglhqyhjgl.front.dgmomglsymhjgl_frm.vo.ResultVo;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.List;

/**
 * 暂停烘焙
 */
public class PauseBakingVOAction extends AbstractFSAction<VoidActionResult> {

    private String[] mainIds;

    public PauseBakingVOAction(String[] mainIds) {

        this.mainIds = mainIds;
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
        //库存明细的beId
        IStandardLcp inventoryLcp = iLcpFactory.createLcpByBEId("90cd86d6-dcc5-4907-b058-4cd940443de7");
        //烘焙记录卡的beId
        IStandardLcp hbjlkLcp = iLcpFactory.createLcpByBEId("2bc4bd0b-ed14-48a3-b98e-e2111759d20a");
        String userId = CAFContext.current.getCurrentSession().getUserId();
        List<String> refIds = Arrays.asList("90cd86d6-dcc5-4907-b058-4cd940443de7", "cc20122f-bf7c-4be9-8773-c98af8288d9f", "746dabd6-d7bc-4068-ae03-85124b5d74ba");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (mainIds.length > 0) {
                List<String> list = Arrays.asList(mainIds);
                for (String mainId : list) {
                    IEntityData hjData = this.getLcp().retrieve(mainId).getData();
                    String status = hjData.getValue("MomDryingMachineStatus").toString();
                    if (status.equals("1")) {
                        ModifyChangeDetail detail = new ModifyChangeDetail(mainId);
                        detail.getPropertyChanges().put("MomDryingMachineStatus", "4");
                        getLcp().modify(detail);
                    }
                    //继续烘焙
                    if (status.equals("4")) {
                        ModifyChangeDetail hjChange = new ModifyChangeDetail(mainId);
                        hjChange.getPropertyChanges().put("MomDryingMachineStatus", "1");
                        getLcp().modify(hjChange);
                        //仓库id
                        String momWarehouseId = ((AssociationInfo) hjData.getValue("MomWarehouseId")).getValue("MomWarehouseId").toString();
                        //库区id
                        String momReservoirAreaId = ((AssociationInfo) hjData.getValue("MomReservoirAreaId")).getValue("MomReservoirAreaId").toString();
                        String sql = getKCMXBYCKANDKQBQL(momWarehouseId, momReservoirAreaId);
                        getBqlExecuter().getOptions().setOptionType(OptionType.ExecuteSql);
                        List<ResultVo> inventoryList = getBqlExecuter().executeSelectStatement(sql, refIds, new BaseConvertToList<ResultVo>() {
                        });
                        for (ResultVo kcmxData : inventoryList) {
                            if (kcmxData.getCOUNT().compareTo(kcmxData.getMOMBAKINGCOUNT().add(BigDecimal.ONE)) == -1) {
                                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", kcmxData.getID() + ",库存明细已经达到最大烘焙次数，不可再次烘焙!", null,
                                        ExceptionLevel.Warning, true);
                            }
                            ModifyChangeDetail kcmxChange = new ModifyChangeDetail(kcmxData.getID());
//                            kcmxChange.getPropertyChanges().put("MomStartBakingTime",new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(startTime));
                            kcmxChange.getPropertyChanges().put("MomBakingCount", Integer.valueOf(kcmxData.getMOMBAKINGCOUNT().add(BigDecimal.ONE).toString()));
                            inventoryLcp.modify(kcmxChange);
                            IEntityData data = hbjlkLcp.retrieveDefault();
                            ModifyChangeDetail detail = new ModifyChangeDetail(data.getID());
                            //烘机管理id
                            AssociationInfo hjglAssociationInfo = new AssociationInfo();
                            hjglAssociationInfo.setValue("MomHJGLId", mainId);
                            detail.getPropertyChanges().put("MomHJGLId", hjglAssociationInfo);
                            //库存明细id
                            AssociationInfo kcmxAssociationInfo = new AssociationInfo();
                            kcmxAssociationInfo.setValue("MomInventoryId", kcmxData.getID());
                            detail.getPropertyChanges().put("MomInventoryId", kcmxAssociationInfo);
                            AssociationInfo employeeAssociationInfo = new AssociationInfo();
                            employeeAssociationInfo.setValue("MomEmployeeId", userId);
                            detail.getPropertyChanges().put("MomEmployeeId", employeeAssociationInfo);
                            detail.getPropertyChanges().put("MomBakingNumber", kcmxData.getMOMPHYSICALLNVENTORY());
                            detail.getPropertyChanges().put("MomBakingCount", kcmxData.getMOMBAKINGCOUNT().add(BigDecimal.ONE));
                            detail.getPropertyChanges().put("MomInspectionCode", kcmxData.getMOMINSPECTIONCODE());
                            detail.getPropertyChanges().put("MomType", "正常烘焙");
                            hbjlkLcp.modify(detail);
                        }
                    }
                    getLcp().save();
                    inventoryLcp.save();
                    hbjlkLcp.save();
                }
            }
            tran.commit();
        }catch (Throwable e){
            tran.rollback();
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
}
