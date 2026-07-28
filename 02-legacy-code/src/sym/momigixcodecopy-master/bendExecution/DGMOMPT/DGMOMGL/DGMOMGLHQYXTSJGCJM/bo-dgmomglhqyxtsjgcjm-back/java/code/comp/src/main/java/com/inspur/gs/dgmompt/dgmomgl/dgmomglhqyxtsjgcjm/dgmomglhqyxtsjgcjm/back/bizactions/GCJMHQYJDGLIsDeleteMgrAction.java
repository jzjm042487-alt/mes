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
 * 基地管理逻辑删除
 */
public class GCJMHQYJDGLIsDeleteMgrAction extends AbstractManagerAction<String> {
	private String[] id;
	private String flag;
	private String[] momBaseName;
	public GCJMHQYJDGLIsDeleteMgrAction(IBEManagerContext managerContext, String[] id, String flag, String[] momBaseName) {
		super(managerContext);
		this.id = id;
		this.flag = flag;
		this.momBaseName = momBaseName;
	}

	@SneakyThrows
	@Override
	public  void execute() {
		//取到需要删除的数据id
		List<String> ids = Arrays.asList(id);
		ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
		//通过beid获取lcp 基地管理
		IStandardLcp jdLcp = iLcpFactory.createLcpByBEId("a8276b13-f1bc-4a36-a414-0ed58429717a");
		//工厂管理
		IStandardLcp factoryLcp = iLcpFactory.createLcpByBEId("1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");
		for (int i = 0; i < ids.size(); i++) {
			EntityFilter entityFilter = new EntityFilter();
			FilterCondition condition = new FilterCondition(0, "AssociatedArea", ExpressCompareType.Equal, ids.get(i), 0, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition condition1 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
			entityFilter.addFilterCondition(condition);
			entityFilter.addFilterCondition(condition1);
			List<IEntityData> query = factoryLcp.query(entityFilter);
			//如果当前公司id没有被基地用就直接删除
			if (query.size()==0){
				IBusinessEntity entity = getEntity(ids.get(i));
				entity.retrieve();
				entity.executeBizAction("IsDelete",flag);
				//参数为be的configid,在业务实体的配置tab页可查看
				jdLcp.save();
			}else {
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", jdLcp.retrieve(ids.get(i)).getData().getValue("MomBaseName").toString()+",有下级数据，不可直接删除!", null,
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