package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzlist_frm.voactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzlist_frm.entity.UpdateDataEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.gstzwh_frm.entity.AdjustWorkHoursEntity;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.utils.ObjectToEntityConverter;
import io.iec.edp.caf.boot.context.CAFContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;

import java.math.BigDecimal;
import java.util.Date;
import java.util.LinkedHashMap;

/**
 * 修改工时
 */
public class updateDataVOAction extends AbstractFSAction<VoidActionResult> {

	private Object[] datas;
	public updateDataVOAction(Object[] datas) {

		this.datas = datas;
	}


	@Override
	public void execute() {
		if (datas == null || datas.length == 0) {
			throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "对象为空,请填写数据后在操作!", null,
					ExceptionLevel.Warning, true);
		}
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		IStandardLcp gstzLcp = iLcpFactory.createLcpByBEId("c7541e7b-bb72-4d8e-929b-c9a2a002cd22");
		//获取当前登录用户
		String userId = CAFContext.current.getCurrentSession().getUserId();
		JpaTransaction tran = JpaTransaction.getTransaction();
		try {
			tran.begin(TransactionPropagation.REQUIRED);
			for (Object data : datas) {
				LinkedHashMap<String, Object> dataMap = (LinkedHashMap<String, Object>) data;
				UpdateDataEntity dataEntity = ObjectToEntityConverter.convertToEntity(dataMap, UpdateDataEntity.class);
				ModifyChangeDetail changeDetail = new ModifyChangeDetail(dataEntity.getId());
				changeDetail.getPropertyChanges().put("MomActualHour",new BigDecimal(dataEntity.getMomActualHour()));
				AssociationInfo ryAss = new AssociationInfo();
				ryAss.setValue("MomAdjuster",userId);
				changeDetail.getPropertyChanges().put("MomAdjuster",ryAss);
				changeDetail.getPropertyChanges().put("MomAdjustTime",new Date());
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
