package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bizactions;

import com.inspur.edp.bef.api.action.VoidActionResult;
import com.inspur.edp.bef.api.be.IBEManagerContext;
import com.inspur.edp.bef.api.be.IBEService;
import com.inspur.edp.bef.api.be.IBusinessEntity;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi.OutSourcingService;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcingApi.OutSourcingServiceImpl;
import com.zaxxer.hikari.HikariDataSource;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;
public class OutsourcingPlanOutSourcingPlanApprovalPassedMgrAction extends AbstractManagerAction<VoidActionResult> {
	private Logger logger = LoggerFactory.getLogger(OutsourcingPlanOutSourcingPlanApprovalPassedMgrAction.class);
	private final OutSourcingService outSourcingService = new OutSourcingServiceImpl();
	private String planId;
	private String spjl;
	public OutsourcingPlanOutSourcingPlanApprovalPassedMgrAction(IBEManagerContext managerContext, String planId, String spjl) {
		super(managerContext);
		this.planId = planId;
		this.spjl = spjl;
	}
	@Override
	public  void execute() {
		if ("Pass".equals(spjl)) {
			ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
			CompletableFuture future = CompletableFuture.supplyAsync(() -> {
				try {
					outSourcingService.approvalPassed(Arrays.asList(planId));
				} catch (Exception e) {
					throw new RuntimeException(e);
				}
				return true;
			}).whenComplete((v, e) -> {
				if (e == null) {
					logger.error("外协外委审批通过后,回调成功:" + v.toString());
				} else {
					logger.error("外协外委审批通过后,回调异常: " + e.getMessage());
				}
			});
		}

	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
	public String getServerRealIp() {
		HikariDataSource hikariDataSource = SpringBeanUtils.getBean(HikariDataSource.class);
		String jdbcUrl = hikariDataSource.getJdbcUrl();
		String realIp = jdbcUrl.substring(jdbcUrl.indexOf("//") + 2, jdbcUrl.lastIndexOf(":"));
		return realIp;
	}
}