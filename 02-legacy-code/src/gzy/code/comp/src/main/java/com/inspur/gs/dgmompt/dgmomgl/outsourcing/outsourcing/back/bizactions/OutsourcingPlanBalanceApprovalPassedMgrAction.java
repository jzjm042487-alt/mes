package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.api.services.IBefSessionManager;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.BaseConverter;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.mappingHandle.LcpEntityDataUtils;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity.OutSourcingPlan;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.InvokeService;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;

public class OutsourcingPlanBalanceApprovalPassedMgrAction extends AbstractManagerAction<VoidActionResult> {
	private Logger logger = LoggerFactory.getLogger(OutsourcingPlanBalanceApprovalPassedMgrAction.class);
	private IBqlExecuter bqlExecuter;
	private String planId;
	private String spjl;
	public OutsourcingPlanBalanceApprovalPassedMgrAction(IBEManagerContext managerContext, String planId, String spjl) {
		super(managerContext);
		this.planId = planId;
		this.spjl = spjl;
	}
	@Override
	public  void execute() {
		if ("Pass".equals(spjl)) {
			SpringBeanUtils.getBean(IBefSessionManager.class).createSession();
			JpaTransaction tran = JpaTransaction.getTransaction();
			try {
				tran.begin(TransactionPropagation.REQUIRED);
				OutSourcingPlan sourcingPlan = getById(planId, NameSpaceEnum.OutsourcingPlan, new BaseConverter<OutSourcingPlan>() {
				});
				if (Objects.nonNull(sourcingPlan)) {
					sourcingPlan.setPreBillStatus("1");
					save(sourcingPlan, NameSpaceEnum.OutsourcingPlan);
					logger.error("PreBillStatus updated success...");
				} else {
					logger.error("通过id["+planId+"]查无外协外委计划数据.");
				}
				tran.commit();
			} catch (Throwable e) {
				tran.rollback();
				logger.error("BaseService: " + e.getMessage());
				throw e;
			} finally {
				SpringBeanUtils.getBean(IBefSessionManager.class).closeCurrentSession();
			}
		}
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}

	public IBqlExecuter getBqlExecuter() {
		if (bqlExecuter == null) {
			bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
		}
		return bqlExecuter;
	}

	public IStandardLcp getLcp(String nameSpace) {
		IStandardLcp lcp = LcpFactoryManagerUtils.createLcp(nameSpace);
		return lcp;
	}

	/**
	 * 通过id,查询对象
	 *
	 * @param id            数据id
	 * @param nameSpaceEnum 元数据枚举
	 * @param baseConverter 类型转换工具类
	 * @param <T>           结果泛型
	 * @return 结果值
	 */
	public <T> T getById(String id, NameSpaceEnum nameSpaceEnum, BaseConverter<T> baseConverter) {
		if (StringUtils.isEmpty(id)) {
			return null;
		}

		IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
		IEntityData entityData = lcp.retrieve(id).getData();
		if (entityData == null) {
			return null;
		}
		T data = baseConverter.convert(entityData);
		return data;
	}



	/**
	 * 保存/更新
	 *
	 * @param instance      对象
	 * @param nameSpaceEnum 元数据枚举
	 * @return 结果:数据ID
	 */
	protected String save(Object instance, NameSpaceEnum nameSpaceEnum) {
		Objects.requireNonNull(instance, "保存时,参数为null");
		IStandardLcp lcp = getLcp(nameSpaceEnum.getNameSpace());
		String getterMethodName = LcpEntityDataUtils.getMethodName("id", LcpEntityDataUtils.GETTER);
		String setterMethodName = LcpEntityDataUtils.getMethodName("id", LcpEntityDataUtils.SETTER);
		Object idValue = InvokeService.invokeMethod(instance, getterMethodName);
		IEntityData entityData = null;
		boolean newId = Objects.isNull(idValue) || StringUtils.isEmpty((String) idValue);
		if (newId) {
			entityData = lcp.retrieveDefault();
		} else {
			entityData = lcp.retrieve((String) idValue).getData();
		}
		InvokeService.invokeMethod(instance, setterMethodName, entityData.getID());
		LcpEntityDataUtils.generateByBe(entityData, instance, lcp);
		if (!newId) {
			lcp.modify(entityData);
		}
		lcp.save();
		return entityData.getID();
	}
}