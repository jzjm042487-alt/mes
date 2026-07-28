package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildindicat_frm.voactions;

import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.publicMethod.PublicMethod;
import lombok.val;

import java.util.ArrayList;
import java.util.Arrays;

public class CopyDataVOAction extends AbstractFSAction<VoidActionResult> {

    private String id;

    public CopyDataVOAction(String id) {

        this.id = id;
    }

    @Override
    public void execute() {
        PublicMethod.executeInTransaction(() -> {
            IStandardLcp jcLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJZBJCSJ.getValue());
            IEntityData data = jcLcp.retrieve(id).getData();
            IEntityData data1=jcLcp.retrieveDefault();
            ModifyChangeDetail changeDetail=new ModifyChangeDetail(data1.getID());
            changeDetail.getPropertyChanges().put("MomYear",Integer.toString(Integer.parseInt((String) data.getValue("MomYear"))+1));
            changeDetail.getPropertyChanges().put("MomFileName",data.getValue("MomFileName"));
            changeDetail.getPropertyChanges().put("MomStatus",data.getValue("MomStatus"));
            for (IEntityData reChildData : data.getChilds().get("DGMOMGLLDJZBJCSJMXB")) {
                ArrayList<String> nodeCodes=new ArrayList<>();
                nodeCodes.add("DGMOMGLLDJZBJCSJMXB");
                ArrayList<String> list=new ArrayList<>();
                list.add(data1.getID());
                IEntityData childData=  this.getLcp().retrieveDefaultChild(Arrays.asList("DGMOMGLLDJZBJCSJMXB"),Arrays.asList(data1.getID()));
                ModifyChangeDetail childChange=new ModifyChangeDetail(childData.getID());
                childChange.getPropertyChanges().put("MomFirstTarget",reChildData.getValue("MomFirstTarget"));
                childChange.getPropertyChanges().put("MomSecondTarget",reChildData.getValue("MomSecondTarget"));
                childChange.getPropertyChanges().put("MomThreeTarget",reChildData.getValue("MomThreeTarget"));
                childChange.getPropertyChanges().put("MomSerialNumber",reChildData.getValue("MomSerialNumber"));
                childChange.getPropertyChanges().put("MomStandardContent",reChildData.getValue("MomStandardContent"));
                childChange.getPropertyChanges().put("MomDeductionRules",reChildData.getValue("MomDeductionRules"));
                childChange.getPropertyChanges().put("MomRemark",reChildData.getValue("MomRemark"));
                changeDetail.addChildChangeSet("DGMOMGLLDJZBJCSJMXB",childChange);
            }
            jcLcp.modify(changeDetail);
            jcLcp.save();

        });
    }
}
