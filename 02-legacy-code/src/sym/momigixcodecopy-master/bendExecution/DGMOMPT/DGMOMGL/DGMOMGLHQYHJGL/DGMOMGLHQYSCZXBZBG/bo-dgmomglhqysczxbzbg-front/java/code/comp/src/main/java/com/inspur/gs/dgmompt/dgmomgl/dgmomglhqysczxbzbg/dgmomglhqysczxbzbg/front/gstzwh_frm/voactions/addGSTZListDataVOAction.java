package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzwh_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.edp.qdp.bql.api.OptionType;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.common.EntityIdEnum;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzwh_frm.entity.AdjustWorkHoursEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.utils.ObjectToEntityConverter;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.UUID;

/**
 * 新增工时调整列表数据
 */
public class addGSTZListDataVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] datas;

    public addGSTZListDataVOAction(Object[] datas) {

        this.datas = datas;
    }

    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        bqlExecuter.getOptions().setOptionType(OptionType.ExecuteSql);
        return bqlExecuter;
    }

    @Override
    public void execute() {
        if (datas == null || datas.length == 0) {
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "对象为空,请填写数据后在操作!", null,
                    ExceptionLevel.Warning, true);
        }
        //获取当前登录用户
        String userId = CAFContext.current.getCurrentSession().getUserId();
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gstzLcp = iLcpFactory.createLcpByBEId("c7541e7b-bb72-4d8e-929b-c9a2a002cd22");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object data : datas) {
                LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) data;
                AdjustWorkHoursEntity dataEntity = ObjectToEntityConverter.convertToEntity(dataMap, AdjustWorkHoursEntity.class);
               /* String id = UUID.randomUUID().toString();
                String sql = " INSERT INTO DGMOMPTDGMOMGLHQYGSPZB (ID,MomDispatcherOrderId,MomOriginalWorkHours,MomActualHour,MomAdjuster,MomAdjustTime,MomBhbzMxId," +
                        "MOMCREATEEDIT_CREATEDBY,MOMCREATEEDIT_CREATEDON,MOMCREATEEDIT_LASTCHANGEDBY,MOMCREATEEDIT_LASTCHANGEDON,MOMDATASTATE,MomAuditStatus,MOMCODENUMBER,version)\n" +
                        "    VALUES ('" + id + "','" + dataEntity.getMomDispatcherOrderId() + "'," + dataEntity.getMomOriginalWorkHours() + "," + dataEntity.getMomActualHour() + "," +
                        " '" + userId + "',sysdate,'" + dataEntity.getMomBhbzMxId() + "'," +
                        " '" + userName + "',sysdate,'" + userName + "',sysdate,0,'0','" + dataEntity.getMomCodeNumber() + "',sysdate) ";
                getBqlExecuter().executeBqlStatement(sql);*/
                IEntityData entityData = gstzLcp.retrieveDefault();
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(entityData.getID());
                AssociationInfo disAss = new AssociationInfo();
                disAss.setValue("MomDispatcherOrderId", dataEntity.getMomDispatcherOrderId());
                changeDetail.getPropertyChanges().put("MomDispatcherOrderId", disAss);
                changeDetail.getPropertyChanges().put("MomOriginalWorkHours", new BigDecimal(dataEntity.getMomOriginalWorkHours() == null || "".equals(dataEntity.getMomOriginalWorkHours()) ? "0" : dataEntity.getMomOriginalWorkHours()));
                changeDetail.getPropertyChanges().put("MomActualHour", new BigDecimal(dataEntity.getMomActualHour() == null || "".equals(dataEntity.getMomActualHour()) ? "0" : dataEntity.getMomActualHour()));
                AssociationInfo ryAss = new AssociationInfo();
                ryAss.setValue("MomAdjuster", userId);
                changeDetail.getPropertyChanges().put("MomAdjuster", ryAss);
                changeDetail.getPropertyChanges().put("MomAdjustTime", new Date());
                changeDetail.getPropertyChanges().put("MomCodeNumber", dataEntity.getMomCodeNumber());
                AssociationInfo bhmxAss = new AssociationInfo();
                bhmxAss.setValue("MomBhbzMxId", dataEntity.getMomBhbzMxId());
                changeDetail.getPropertyChanges().put("MomBhbzMxId", bhmxAss);
                gstzLcp.modify(changeDetail);
            }
            gstzLcp.save();
            tran.commit();
        } catch (Throwable e) {
            e.printStackTrace();
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "新增失败!" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
