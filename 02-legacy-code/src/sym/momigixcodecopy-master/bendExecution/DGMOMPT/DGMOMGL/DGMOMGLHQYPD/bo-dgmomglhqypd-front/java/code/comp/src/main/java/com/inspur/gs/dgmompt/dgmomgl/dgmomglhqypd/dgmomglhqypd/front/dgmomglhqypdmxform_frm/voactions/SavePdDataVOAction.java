package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglhqypdmxform_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.dgmomglhqypdmxform_frm.MainEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqypd.dgmomglhqypd.front.util.ObjectToEntityConverter;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import javax.xml.crypto.Data;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;

/**
 * 保存盘点数量
 */
public class SavePdDataVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] datas;
    private String mainId;

    public SavePdDataVOAction(Object[] datas, String mainId) {

        this.datas = datas;
        this.mainId = mainId;
    }


    @Override
    public void execute() {
        if (mainId == null || "".equals(mainId)) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "盘点任务主表id不能为空!", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp pdLcp = iLcpFactory.createLcpByBEId("835543ac-6e7c-4a1f-8e6e-1b01008eb701");
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        // 保存盘点数量
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
            mainChange.getPropertyChanges().put("MomInventoryState", "1");
            for (Object data : datas) {
                LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) data;
                MainEntity dataEntity = ObjectToEntityConverter.convertToEntity(dataMap, MainEntity.class);
                ModifyChangeDetail childChange = new ModifyChangeDetail(dataEntity.getChildId());
                BigDecimal physicalInventory = new BigDecimal(dataEntity.getMomPhysicalInventory() == null ? "0" : dataEntity.getMomPhysicalInventory());
                BigDecimal pdNumber = new BigDecimal(dataEntity.getMomInventoryNumber() == null ? "0" : dataEntity.getMomInventoryNumber());
                childChange.getPropertyChanges().put("MomInventoryNumber", pdNumber);
                childChange.getPropertyChanges().put("ProfitLossFigures", pdNumber.subtract(physicalInventory));
                childChange.getPropertyChanges().put("MomInventoryTime", dataEntity.getMomInventoryTime() == null || "".equals(dataEntity.getMomInventoryTime()) ? null : format.parse(dataEntity.getMomInventoryTime()));
                AssociationInfo ryAss = new AssociationInfo();
                ryAss.setValue("MomEmployeeId", dataEntity.getMomEmployeeId());
                childChange.getPropertyChanges().put("MomEmployeeId", ryAss);
                mainChange.addChildChangeSet("DGMOMGLSYMPDMX", childChange);
            }
            pdLcp.modify(mainChange);
            pdLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
