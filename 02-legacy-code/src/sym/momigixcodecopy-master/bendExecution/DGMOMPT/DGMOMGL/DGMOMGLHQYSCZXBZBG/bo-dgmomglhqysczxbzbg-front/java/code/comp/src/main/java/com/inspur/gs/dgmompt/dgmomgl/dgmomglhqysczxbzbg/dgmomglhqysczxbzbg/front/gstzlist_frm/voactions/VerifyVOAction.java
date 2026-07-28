package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzlist_frm.voactions;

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
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzlist_frm.entity.UpdateDataEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzlist_frm.entity.VerifyEntity;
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

/**
 * 审核是否通过
 */
public class VerifyVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] datas;
    //1：通过 2：驳回
    private String flag;

    public VerifyVOAction(Object[] datas, String flag) {

        this.datas = datas;
        this.flag = flag;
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
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        IStandardLcp gstzLcp = iLcpFactory.createLcpByBEId("c7541e7b-bb72-4d8e-929b-c9a2a002cd22");
        IStandardLcp dispatcherLcp = iLcpFactory.createLcpByBEId(EntityIdEnum.DISPATCHERORDERMETAID.getMetaId());
        //获取当前登录用户
        String userId = CAFContext.current.getCurrentSession().getUserId();
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            for (Object data : datas) {
                LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) data;
                VerifyEntity dataEntity = ObjectToEntityConverter.convertToEntity(dataMap, VerifyEntity.class);
                ModifyChangeDetail changeDetail = new ModifyChangeDetail(dataEntity.getId());
                AssociationInfo ryAss = new AssociationInfo();
                ryAss.setValue("MomAuditUser", userId);
                changeDetail.getPropertyChanges().put("MomAuditUser", ryAss);
                changeDetail.getPropertyChanges().put("MomAuditTime", new Date());
                //通过，更新派工单
                if (flag.equals("1")) {
                    IEntityData disData = dispatcherLcp.retrieve(dataEntity.getMomDispatcherOrderId()).getData();
                    String productionStatus = disData.getValue("productionStatus").toString();
                    changeDetail.getPropertyChanges().put("MomAuditStatus", flag);
                    String sql = " update DGMOMPTDISPATCHORDER set baseTotalManHour = " + new BigDecimal(dataEntity.getMomActualHour()) + " "
                            + (productionStatus.equals("YWG") ? ",PRODUCTIONSTATUS = '1'" : "") +
                            "  where ID = '" + dataEntity.getMomDispatcherOrderId() + "' ";
                    getBqlExecuter().executeBqlStatement(sql);
                    if (productionStatus.equals("YWG")){
                        String sql2 = " update DGMOMPTDISPATCHORDERDETAIL set REPORTSTATUS = '1' where DISPATCHORDERID = '"+dataEntity.getMomDispatcherOrderId()+"' ";
                        getBqlExecuter().executeBqlStatement(sql2);
                    }
                } else {
                    changeDetail.getPropertyChanges().put("MomAuditStatus", flag);
                }
                gstzLcp.modify(changeDetail);
            }
            gstzLcp.save();
            dispatcherLcp.save();
            tran.commit();
        } catch (Throwable e) {
            e.printStackTrace();
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "新增失败!" + e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
