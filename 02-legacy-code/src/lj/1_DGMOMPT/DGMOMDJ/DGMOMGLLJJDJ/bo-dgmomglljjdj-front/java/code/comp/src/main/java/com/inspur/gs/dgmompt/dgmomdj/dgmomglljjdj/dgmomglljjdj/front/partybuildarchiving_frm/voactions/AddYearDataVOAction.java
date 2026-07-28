package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.bff.spi.*;

import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod.PublicMethod;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import lombok.val;


import java.util.*;

public class AddYearDataVOAction extends AbstractFSAction<IEntityData> {

    private Integer year;
    private String[] ids;

    public AddYearDataVOAction(Integer year, String[] ids) {

        this.year = year;
        this.ids = ids;
    }

    @Override
    public void execute() {
        PublicMethod.executeInTransaction(() -> {
            //党建归档表
            IStandardLcp gdLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJGD.getValue());
            //党建基础数据表
            IStandardLcp jcLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJZBJCSJ.getValue());
            if (ids != null && ids.length > 0) {
                HashMap<String, IEntityData> mainList = jcLcp.retrieve(Arrays.asList(ids)).getDatas();
                mainList.forEach((k, v) -> {
                    IEntityDataCollection mxList = v.getChilds().get("DGMOMGLLDJZBJCSJMXB");
                    for (IEntityData mxdata : mxList) {
                        String id = mxdata.getID();
                        ArrayList<FilterCondition> list = new ArrayList<FilterCondition>();
                        EntityFilter filter = new EntityFilter();
                        //基础数据id以及基础数据明细id过滤条件
                        FilterCondition condition = new FilterCondition(0, "MomPartyBuildBaseId", ExpressCompareType.Equal, k, 0, ExpressRelationType.And, ExpressValueType.Value);
                        FilterCondition condition1 = new FilterCondition(0, "MomPartBuildDetailId", ExpressCompareType.Equal, id, 0, ExpressRelationType.And, ExpressValueType.Value);
                        FilterCondition condition2 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
                        list.add(condition1);
                        list.add(condition);
                        list.add(condition2);
                        //通过基础数据id以及基础数据明细id查询是否存在数据，无则新增有则不管
                        if (CollectionUtils.isEmpty(gdLcp.query(filter))) {
                            IEntityData maindata = gdLcp.retrieveDefault();
                            ModifyChangeDetail changeDetail = new ModifyChangeDetail(maindata.getID());
                            AssociationInfo momPartyBuildBaseId = new AssociationInfo();
                            momPartyBuildBaseId.setValue("MomPartyBuildBaseId", k);
                            AssociationInfo momPartBuildDetailId = new AssociationInfo();
                            momPartBuildDetailId.setValue("MomPartBuildDetailId", id);
                            changeDetail.setItem("MomPartyBuildBaseId", momPartyBuildBaseId);
                            changeDetail.setItem("MomPartBuildDetailId", momPartBuildDetailId);
                            changeDetail.setItem("MomYear", year);
                            gdLcp.modify(changeDetail);

                        }
                    }
                    gdLcp.save();

                });
            }
        });

    }
}
