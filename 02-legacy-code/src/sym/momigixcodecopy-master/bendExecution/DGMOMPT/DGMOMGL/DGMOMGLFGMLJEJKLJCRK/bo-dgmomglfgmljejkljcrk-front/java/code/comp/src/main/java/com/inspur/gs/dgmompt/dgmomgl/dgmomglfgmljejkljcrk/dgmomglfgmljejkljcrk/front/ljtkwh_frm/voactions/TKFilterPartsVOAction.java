package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmljejkljcrk.dgmomglfgmljejkljcrk.front.ljtkwh_frm.voactions;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

/**
 * 根据部件信息过滤零件信息
 */
public class TKFilterPartsVOAction extends AbstractHelpAction {

	public TKFilterPartsVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
		//仓库id  MomAfiliatedFactory所属工厂
       /* String momStoreId = (String) this.getContext().getVariableData().getValue("momstoreidtk");
        //生产计划id
        String momProductionPlan = (String) this.getContext().getVariableData().getValue("momjobnumberplanidtk");
        if ((momStoreId==null || "".equals(momStoreId)) || (momProductionPlan==null || "".equals(momProductionPlan))){
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "请选择仓库和工号", null,
                    ExceptionLevel.Warning, true);
        }
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //仓库的beId
        IStandardLcp ckLcp = iLcpFactory.createLcpByBEId("e4f0b07e-1ded-4d38-8c3c-aec5464fec52");
        //工厂的beId
        IStandardLcp gcLcp = iLcpFactory.createLcpByBEId("1db7e42b-c6c4-4ea8-8c1d-120f11009e6e");
        //生产管理beid
        IStandardLcp productionPlanLcp = iLcpFactory.createLcpByBEId("fbadc318-e3e5-4143-b4dd-5bc92bbc6f1b");
        //零件清单beid
        IStandardLcp ljqdLcp = iLcpFactory.createLcpByBEId("e2c87bb3-4f92-4004-89e6-0b2a779d86aa");
		//生产管理数据
		IEntityData productionPlanData = productionPlanLcp.retrieve(momProductionPlan).getData();
		//仓库data
        IEntityData ckData = ckLcp.retrieve(momStoreId).getData();
        //工厂id
        String gcId = ((AssociationInfo) ckData.getValue("MomAffiliatedFactory")).getValue("MomAffiliatedFactory").toString();
        //工厂短名
        String momFactoryShortName = "";
        if (gcLcp.retrieve(gcId).getData().getValue("MomFactoryShortName")!=null){
            momFactoryShortName = (String)gcLcp.retrieve(gcId).getData().getValue("MomFactoryShortName");
        }
        *//*EntityFilter routeLineFilter = new EntityFilter();
        FilterCondition routeLineCondition = new FilterCondition(0, "RouteLine", ExpressCompareType.LikeEndWith, momFactoryShortName, 0, ExpressRelationType.Empty, ExpressValueType.Value);
        routeLineFilter.addFilterCondition(routeLineCondition);
        //零件清单数据
        List<IEntityData> ljqdDatas = ljqdLcp.query(routeLineFilter);
        List<String> Ids = new ArrayList<>();
        if (ljqdDatas != null && ljqdDatas.size() > 0){
            for (IEntityData data : ljqdDatas){
                Ids.add(data.getID());
            }
        }*//*
        EntityFilter filter = new EntityFilter();
        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
        if (productionPlanData.getValue("ssbjId") != null && !"".equals(productionPlanData.getValue("ssbjId").toString())){
//            FilterCondition condition = new FilterCondition(0, "ID", ExpressCompareType.In, Ids, 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition1 = new FilterCondition(0, "SsbjGuid", ExpressCompareType.Equal, productionPlanData.getValue("ssbjId").toString(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
//            list.add(condition);
            list.add(condition1);
        }else {
            FilterCondition condition = new FilterCondition(0, "SsbjGuid", ExpressCompareType.Equal, "", 0, ExpressRelationType.Empty, ExpressValueType.Value);
            list.add(condition);
        }
        filter.addFilterConditions(list);
        lookupQueryParam.setFilter(filter);*/
	}
}
