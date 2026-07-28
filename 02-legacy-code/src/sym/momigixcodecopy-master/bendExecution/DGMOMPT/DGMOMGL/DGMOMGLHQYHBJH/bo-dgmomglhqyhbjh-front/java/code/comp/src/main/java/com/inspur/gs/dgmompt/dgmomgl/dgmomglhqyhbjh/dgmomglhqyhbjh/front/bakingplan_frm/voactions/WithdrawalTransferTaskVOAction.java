package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqyhbjh.dgmomglhqyhbjh.front.bakingplan_frm.voactions;

import com.inspur.edp.bef.api.lcp.ILcpFactory;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bff.spi.*;
import com.inspur.edp.bef.api.action.*;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.edp.qdp.bql.api.IBqlExecuter;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.transaction.JpaTransaction;
import io.iec.edp.caf.commons.transaction.TransactionPropagation;
import io.iec.edp.caf.commons.utils.SpringBeanUtils;
import io.iec.edp.caf.runtime.config.BqlBeanUtil;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * 移库任务撤回
 */
public class WithdrawalTransferTaskVOAction extends AbstractFSAction<VoidActionResult> {

    private Object[] datas;

    public WithdrawalTransferTaskVOAction(Object[] datas) {

        this.datas = datas;
    }


    private IBqlExecuter bqlExecuter;

    public IBqlExecuter getBqlExecuter() {
        if (bqlExecuter == null) {
            bqlExecuter = BqlBeanUtil.getAppCtx().getBean(IBqlExecuter.class);
        }
        return bqlExecuter;
    }

    @Override
    public void execute() {
        ILcpFactory iLcpFactory = SpringBeanUtils.getBean(ILcpFactory.class);
        //移库任务
        IStandardLcp ykrwLcp = iLcpFactory.createLcpByBEId("86556c85-6d85-4656-a29e-ba4cb142166e");
        JpaTransaction tran = JpaTransaction.getTransaction();
        try {
            tran.begin(TransactionPropagation.REQUIRED);
            if (datas.length == 0) {
                throw new Exception("请选择需要撤回的数据！");
            }
            List<String> mainIds = new ArrayList<>();
            List<String> childIds = new ArrayList<>();
            List<String> ykMainIds = new ArrayList<>();
            for (Object data : datas) {
                String mainId = ((LinkedHashMap) data).get("mainid").toString();
                mainIds.add(mainId);
                String childId = ((LinkedHashMap) data).get("sonid").toString();
                childIds.add(childId);
                BigDecimal jxql = new BigDecimal(((LinkedHashMap) data).get("jxql").toString());
                EntityFilter filter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "MomhbjhmxId", ExpressCompareType.Like, childId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter.addFilterCondition(condition);
                List<IEntityData> dgmomglykrwmx = ykrwLcp.query("DGMOMGLYKRWMX", filter);
                for (IEntityData entityData : dgmomglykrwmx) {
                    String parentID = entityData.getValue("ParentID").toString();
                    IEntityData mainData = ykrwLcp.retrieve(parentID).getData();
                    String momExecutionStatus = mainData.getValue("MomExecutionStatus").toString();
                    if (!momExecutionStatus.equals("0")) {
                        throw new Exception("有烘焙任务状态不是未开始的数据，不能批量撤回！");
                    }
                    ykMainIds.add(parentID);
                    ModifyChangeDetail mainChange = new ModifyChangeDetail(parentID);
                    ModifyChangeDetail childChange = new ModifyChangeDetail(entityData.getID());
                    //减库存
                    String momhbjhmxIds = entityData.getValue("MomhbjhmxId").toString();
                    if (momhbjhmxIds.contains(",")) {
                        List<String> hbjhmxs = Arrays.asList(momhbjhmxIds.split(","));
                        hbjhmxs = hbjhmxs.stream().filter(e -> !e.equals(childId)).collect(Collectors.toList());
                        BigDecimal number = new BigDecimal(entityData.getValue("MomNumber").toString());
                        childChange.getPropertyChanges().put("MomNumber", number.subtract(jxql));
                        childChange.getPropertyChanges().put("MomhbjhmxId", hbjhmxs.size() == 1 ? hbjhmxs.get(0) : String.join(",", hbjhmxs));
                    } else {
                        childChange.getPropertyChanges().put("MomDataState", true);
                    }
                    mainChange.addChildChangeSet("DGMOMGLYKRWMX", childChange);
                    ykrwLcp.modify(mainChange);
                }
                ykrwLcp.save();
            }
            mainIds = mainIds.stream().distinct().collect(Collectors.toList());
            for (String mainId : mainIds) {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(mainId);
                mainChange.getPropertyChanges().put("MomBakingStatus", "3");
                this.getLcp().modify(mainChange);
            }
            this.getLcp().save();
            List<String> ykrwIds = ykMainIds.stream().distinct().collect(Collectors.toList());
            for (String ykrwId : ykrwIds) {
                ModifyChangeDetail mainChange = new ModifyChangeDetail(ykrwId);
                EntityFilter filter1 = new EntityFilter();
                FilterCondition condition1 = new FilterCondition(0, "ParentID", ExpressCompareType.Equal, ykrwId, 0, ExpressRelationType.Empty, ExpressValueType.Value);
                filter1.addFilterCondition(condition1);
                List<IEntityData> childNumber = ykrwLcp.query("DGMOMGLYKRWMX", filter1);
                if (childNumber.size() == 0) {
                    mainChange.getPropertyChanges().put("MomDataState", true);
                    ykrwLcp.modify(mainChange);
                }
            }
            ykrwLcp.save();
            tran.commit();
        } catch (Throwable e) {
            tran.rollback();
            throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", e.getLocalizedMessage(), null,
                    ExceptionLevel.Warning, true);
        }
    }
}
