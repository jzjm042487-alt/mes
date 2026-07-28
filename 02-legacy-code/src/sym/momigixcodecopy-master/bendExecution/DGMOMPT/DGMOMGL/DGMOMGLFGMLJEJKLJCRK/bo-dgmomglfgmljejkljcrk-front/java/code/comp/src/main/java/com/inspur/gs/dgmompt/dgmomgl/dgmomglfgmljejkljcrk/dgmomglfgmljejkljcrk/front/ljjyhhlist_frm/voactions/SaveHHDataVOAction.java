package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljjyhhlist_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.parameter.retrieve.RespectiveRetrieveResult;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljjyhhlist_frm.entity.HHEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.util.ObjectToEntityConverter;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.LinkedHashMap;

public class SaveHHDataVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] data;

    public SaveHHDataVOAction(Object[] data) {

        this.data = data;
    }

    @Override
    public void execute() {
        if (data.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择需要还回的数据", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //报表的beId
        IStandardLcp BBLcp = iLcpFactory.createLcpByBEId("7f251ff8-84a7-406c-ac43-7276aad701ae");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object obj : data) {
                HHEntity entity = ObjectToEntityConverter.convertToEntity((LinkedHashMap<String, Object>) obj, HHEntity.class);
                IEntityData data = this.getLcp().retrieve(entity.getID()).getData();
                BigDecimal momJCNumber = new BigDecimal(data.getValue("MomJCNumber").toString());
                BigDecimal momJRNumber = new BigDecimal(data.getValue("MomJRNumber").toString());
                BigDecimal add = momJRNumber.add(new BigDecimal(entity.getNumber()));
                ModifyChangeDetail mainChange = new ModifyChangeDetail(entity.getID());
                if (add.compareTo(momJCNumber) > 0) {
                    throw new Exception("还回数量已超过借出数量！");
                } else if (momJCNumber.compareTo(add) == 0) {
                    mainChange.getPropertyChanges().put("MomJLStatus", "2");
                } else {
                    mainChange.getPropertyChanges().put("MomJLStatus", "1");
                }
                mainChange.getPropertyChanges().put("MomJRNumber", add);
                mainChange.getPropertyChanges().put("MomReturnNumber", momJCNumber.subtract(add));
                mainChange.getPropertyChanges().put("MomHHTime", new Date());
                this.getLcp().modify(mainChange);
                String number = entity.getNumber();
                String newBBID = entity.getNewBBID();
                String oldBBID = entity.getOldBBID();

                //新报表ID减库存
                ModifyChangeDetail newBBChange = new ModifyChangeDetail(newBBID);
                IEntityData newBBData = BBLcp.retrieve(newBBID).getData();
                BigDecimal currentInventory = new BigDecimal(newBBData.getValue("CurrentInventory").toString());
                newBBChange.getPropertyChanges().put("CurrentInventory", currentInventory.subtract(new BigDecimal(number)));
                BBLcp.modify(newBBChange);
                //旧报表ID加库存
                ModifyChangeDetail oldBBChange = new ModifyChangeDetail(oldBBID);
                IEntityData oldBBData = BBLcp.retrieve(oldBBID).getData();
                BigDecimal oldCurrentInventory = new BigDecimal(oldBBData.getValue("CurrentInventory").toString());
                oldBBChange.getPropertyChanges().put("CurrentInventory", oldCurrentInventory.add(new BigDecimal(number)));
                BBLcp.modify(oldBBChange);
            }
            this.getLcp().save();
            BBLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "零件还回失败！" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
