package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyxtsjgcjm.dgmomglhqyxtsjgcjm.back.bizactions;
import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.be.*;
import com.inspur.edp.bef.spi.action.AbstractManagerAction;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import lombok.SneakyThrows;

import java.util.*;

/**
 * 公司管理逻辑删除
 */
public class GCJMHQYGSGLIsDeleteMgrAction extends AbstractManagerAction<String> {
	private String[] id;
	private String flag;
	private String[] momCompanyName;
	public GCJMHQYGSGLIsDeleteMgrAction(IBEManagerContext managerContext, String[] id, String flag,String[] momCompanyName) {
		super(managerContext);
		this.id = id;
		this.flag = flag;
		this.momCompanyName = momCompanyName;
	}
	@SneakyThrows
	@Override
	public void execute() {
		//取到需要删除的公司数据id
		List<String> ids = Arrays.asList(id);
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//通过beid获取lcp 公司管理
		IStandardLcp companyLcp = iLcpFactory.createLcpByBEId("5e47bf79-fec3-41fd-a648-d3d536e01f4a");
		//基地的beid
		IStandardLcp jdLcp = iLcpFactory.createLcpByBEId("a8276b13-f1bc-4a36-a414-0ed58429717a");
		for (int i = 0; i < ids.size(); i++) {
			EntityFilter entityFilter = new EntityFilter();
			FilterCondition condition = new FilterCondition(0, "AssociatedCompony", ExpressCompareType.Equal, ids.get(i), 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition condition1 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			entityFilter.addFilterCondition(condition);
			entityFilter.addFilterCondition(condition1);
			List<IEntityData> query = jdLcp.query(entityFilter);
			//如果当前公司id没有被基地用就直接删除
			if (query.size()==0){
				IBusinessEntity entity = getEntity(ids.get(i));
				entity.retrieve();
				entity.executeBizAction("IsDelete",flag);
				//参数为be的configid,在业务实体的配置tab页可查看
				companyLcp.save();
			}else {
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", companyLcp.retrieve(ids.get(i)).getData().getValue("MomCompanyName").toString()+",有下级数据，不可直接删除!", null,
						ExceptionLevel.Warning, true);
			}
		}
	}
	private IBusinessEntity getEntity(String dataId) {
		return (IBusinessEntity)super.getBEManagerContext().getEntity(dataId);
	}	private IBEService getMgr() {
		return (IBEService)super.getBEManagerContext().getBEManager();
	}
}