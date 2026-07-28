package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.dgmomglljjcsjgpjgdj.determinations;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.api.message.*;
import com.inspur.edp.bef.api.action.determination.*;
import com.inspur.edp.bef.spi.action.determination.*;
import com.inspur.edp.cef.entity.changeset.*;
import com.inspur.edp.bef.spi.action.determination.AbstractDetermination;
import com.inspur.edp.bef.api.action.determination.IDeterminationContext;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.bef.api.action.determination.IBeforeRetrieveDtmContext;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;

import java.util.ArrayList;
import java.util.List;

public class DGMOMGLLJJCSJGPJGDJDtmBeforeSave1Determination extends AbstractB4SaveDetermination {
	public DGMOMGLLJJCSJGPJGDJDtmBeforeSave1Determination(IDeterminationContext context, IChangeDetail change) {
		super(context,change);
	}
	@Override
	public  void execute() {
		String id=getChange().getDataID();
		IStandardLcp lcp1 = LcpFactoryManagerUtils.createLcp("com.inspur.gs.dgmompt.dgmomgl.dgmomglljjcsjgxgl.dgmomglljjcsjgxgl.back.DGMOMGLLJJCSJGPJGDJ");
		ArrayList<FilterCondition> list2 = new ArrayList<>();
		FilterCondition filterCondition3 = new FilterCondition(0, "ID", ExpressCompareType.Equal,getChange().getDataID(), 0, ExpressRelationType.And, ExpressValueType.Value);
		list2.add(filterCondition3);

		EntityFilter filter2 = new EntityFilter();
		filter2.setFilterConditions(list2);

			EntityFilter entityFilter = new EntityFilter();
			ArrayList<FilterCondition> filterConditions = new ArrayList<>();
			FilterCondition filterCondition = new FilterCondition(1, "MomTemplateEncoding", ExpressCompareType.Equal, (String) getData().getValue("MomTemplateEncoding"), 0, ExpressRelationType.Or, ExpressValueType.Value);
			FilterCondition filterCondition1 = new FilterCondition(0, "MomTemplateName", ExpressCompareType.Equal, (String) getData().getValue("MomTemplateName"), 1, ExpressRelationType.And, ExpressValueType.Value);
			FilterCondition filterCondition2 = new FilterCondition(0, "MomEffectiveWorkshop", ExpressCompareType.Equal, (String) ((AssociationInfo) getData().getValue("MomEffectiveWorkshop")).getValue("MomEffectiveWorkshop"), 0, ExpressRelationType.And, ExpressValueType.Value);
			filterConditions.add(filterCondition);
			filterConditions.add(filterCondition1);
			filterConditions.add(filterCondition2);
			entityFilter.setFilterConditions(filterConditions);
			List<IEntityData> iEntityData = lcp1.query(entityFilter);
			if ((iEntityData.size() > 0&&lcp1.query(filter2).size()==0)||(iEntityData.size() > 1&&lcp1.query(filter2).size()>0)) {
				throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "该车间下已存在该模板编号或编码！", null,
						ExceptionLevel.Warning, true);
		}
	}
	private IEntityData getData() {
		return (IEntityData)super.getContext().getCurrentData();
	}
}