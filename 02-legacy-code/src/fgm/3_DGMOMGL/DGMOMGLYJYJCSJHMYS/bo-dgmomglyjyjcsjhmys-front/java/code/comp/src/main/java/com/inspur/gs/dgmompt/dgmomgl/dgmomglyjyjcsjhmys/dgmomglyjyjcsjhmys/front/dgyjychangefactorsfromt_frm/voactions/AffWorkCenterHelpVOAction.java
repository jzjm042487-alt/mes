package com.inspur.gs.dgmompt.dgmomgl.dgmomglyjyjcsjhmys.dgmomglyjyjcsjhmys.front.dgyjychangefactorsfromt_frm.voactions;
import com.inspur.edp.web.help.api.LookupQueryParam;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;

public class AffWorkCenterHelpVOAction extends AbstractHelpAction {
//  IBqlExecuter bqlExecuter = getBqlExecuter();

    // private IBqlExecuter getBqlExecuter() {
    //     if (bqlExecuter == null) {
    //         bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
    //     }
    //     return bqlExecuter;
    // }
	public AffWorkCenterHelpVOAction() {

	}
	@Override
	public
	void beforeHelp(LookupQueryParam lookupQueryParam) {
	//  //取到页面选择的工厂名称
    //     String momFactoryName = this.getContext().getVariableData().getValue("momAffFactoryid").toString();
    //     String sql = " SELECT gzzx.MOMWORKCENTERNAME    " +
    //             " FROM GCJMHQYGZZXGL.GCJMHQYGZZXGL gzzx    " +
    //             " WHERE gzzx.MOMDATASTATE = '0' and gzzx.MOMREGION in (SELECT    " +
    //             " qy.MOMAREANAME     " +
    //             " FROM    " +
    //             " GCJMSYMQYGL.GCJMSYMQYGL qy     " +
    //             " WHERE    " +
    //             " qy.MOMDATASTATE = '0' and qy.MOMPLANTAREA in ( " +
    //             "SELECT cq.MOMPLANTNAME FROM GCJMSYMCQGL.GCJMSYMCQGL cq WHERE cq.MOMDATASTATE = '0' AND cq.MOMAFFILIATEDFACTORY = '" + momFactoryName + "'))";
    //     //厂区，区域，工作中心实体id集合
    //     List<String> beanIds = Arrays.asList("3858dfbb-cb50-41df-bc14-c3d84d82f4ea", "0dc73e75-bb12-47e0-866a-389be0b5a46c", "44ba1714-b5c2-4218-8f5c-c875f4ac0768");
    //     List<DynamicResultRow> momWorkCenterNameList = bqlExecuter.executeSelectStatement(sql, beanIds);
    //     if (momWorkCenterNameList.size() != 0) {
    //         EntityFilter entityFilter = new EntityFilter();
    //         ArrayList<FilterCondition> list = new ArrayList<>();
    //         List<String> nameList = new ArrayList<>();
    //         for (int i = 0; i < momWorkCenterNameList.size(); i++) {
    //             nameList.add((String) momWorkCenterNameList.get(i).getValues().get(0));
    //         }
    //         FilterCondition filterCondition = new FilterCondition(0, "MomWorkCenterName", ExpressCompareType.In, nameList, 0, ExpressRelationType.Empty, ExpressValueType.Value);
    //         list.add(filterCondition);
    //         entityFilter.setFilterConditions(list);
    //         lookupQueryParam.setFilter(entityFilter);
    //     } else if (CollectionUtils.isEmpty(momWorkCenterNameList)) {
    //         EntityFilter entityFilter = new EntityFilter();
    //         FilterCondition filterCondition = new FilterCondition(0, "MomWorkCenterName", ExpressCompareType.Equal, " ", 0, ExpressRelationType.Empty, ExpressValueType.Value);
    //         ArrayList<FilterCondition> list = new ArrayList<>();
    //         list.add(filterCondition);
    //         entityFilter.setFilterConditions(list);
    //         lookupQueryParam.setFilter(entityFilter);
        }
}
