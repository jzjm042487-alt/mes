package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.task;

import cn.hutool.core.collection.CollectionUtil;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.enums.NameSpaceEnum;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/12$
 * @see
 */
public class SafetyMission {
    public void safetyMission() {
        SessionUtils.executeMethodWithSW(() -> {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            IStandardLcp jcLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJGYJLJC.getNameSpace());
            IStandardLcp rwLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJGYJCRW.getNameSpace());
            final String DGMOMGLLJGYJCMX = "DGMOMGLLJGYJCMX";
            EntityFilter filter = new EntityFilter();
            ArrayList<FilterCondition> conditions = new ArrayList<FilterCondition>();
            //过滤条件
            FilterCondition condition = new FilterCondition(0, "MomType", ExpressCompareType.Equal, "1", 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition1 = new FilterCondition(0, "MomExecutionDate", ExpressCompareType.Equal,  format.format(new Date()), 0, ExpressRelationType.Empty, ExpressValueType.Value);
            conditions.add(condition);
            conditions.add(condition1);
            filter.addFilterConditions(conditions);

            List<IEntityData> queryData = jcLcp.query(filter);
            if (CollectionUtil.isEmpty(queryData))
                return Result.OK();

            for (IEntityData iEntityData : queryData) {
                //需要执行的安全任务
                createSafetyMission(rwLcp, iEntityData, DGMOMGLLJGYJCMX);
                //已生成安全任务的模板调整执行时间
                updateSecurityTemplate(jcLcp, iEntityData);
            }

            return Result.OK();
        });
    }

    private void updateSecurityTemplate(IStandardLcp jcLcp, IEntityData iEntityData) throws Exception {
        //本次执行时间yyyy-mm-dd
        Date executionDate = (Date) iEntityData.getValue("MomExecutionDate");
        //频率
        Integer frequency = (Integer) iEntityData.getValue("MomFrequency");
        //周期
        String cycle = (String) iEntityData.getValue("MomPeriod");
        //下次执行时间
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(executionDate);
        // 计算下次执行时间
        switch (cycle) {
            case "0":
                calendar.add(Calendar.DAY_OF_MONTH, frequency);
                break;
            case "1":
                calendar.add(Calendar.MONTH, frequency);
                // 处理月末情况，例如1月31日加一个月应该是2月最后一天
                calendar.set(Calendar.DAY_OF_MONTH,
                        Math.min(calendar.getActualMaximum(Calendar.DAY_OF_MONTH),
                                executionDate.getDate()));
                break;
            case "2":
                calendar.add(Calendar.YEAR, frequency);
                break;
        }
        Date newDate = calendar.getTime();
        //修改安全任务模板
        ModifyChangeDetail change = new ModifyChangeDetail(iEntityData.getID());
        change.getPropertyChanges().put("MomExecutionDate", newDate);
        jcLcp.modify(change);
        jcLcp.save();
    }

    private void createSafetyMission(IStandardLcp rwLcp, IEntityData iEntityData, String DGMOMGLLJGYJCMX) throws Exception {
        // 获取当月最后一天
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH, calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        Date lastDayOfMonth = calendar.getTime();
        //生成安全任务主表
        IEntityData main = rwLcp.retrieveDefault();
        ModifyChangeDetail change = new ModifyChangeDetail(main.getID());
        HashMap<String, Object> propertyChanges = change.getPropertyChanges();
        propertyChanges.put("MomInspectionName", iEntityData.getValue("MomInspectionContent"));
        AssociationInfo association = new AssociationInfo();
        association.setValue("MomBranchFactory", ((AssociationInfo)iEntityData.getValue("MomBranchFactory")).getValue("MomBranchFactory"));
        propertyChanges.put("MomBranchFactory", association);
        propertyChanges.put("MomExpectedCompletionTime", lastDayOfMonth);
        propertyChanges.put("MomStatus", "0");
        propertyChanges.put("MomReMark", iEntityData.getValue("MomReMark"));
        propertyChanges.put("MomType", "1");
        //生成工艺安全任务明细
        IEntityData detail = rwLcp.retrieveDefaultChild(Arrays.asList(DGMOMGLLJGYJCMX), Arrays.asList(main.getID()));
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(detail.getID());
        HashMap<String, Object> propertyDetailChanges = changeDetail.getPropertyChanges();
        propertyDetailChanges.put("MomExecutionStatus", "0");
        propertyDetailChanges.put("MomInspectionContent", iEntityData.getValue("MomInspectionContent"));
        propertyDetailChanges.put("MomInspectionCriteria", iEntityData.getValue("MomInspectionCriteria"));
        propertyDetailChanges.put("MomInspectionlevel", iEntityData.getValue("MomInspectionlevel"));
//        propertyDetailChanges.put("MomInspectionRecord", iEntityData.getValue("MomInspectionRecord"));
        propertyDetailChanges.put("MomInspectionStandard", iEntityData.getValue("MomInspectionStandard"));
        propertyDetailChanges.put("MomProcess", iEntityData.getValue("MomProcess"));
        AssociationInfo associationTeam = new AssociationInfo();
        associationTeam.setValue("MomResponsibleTeam", ((AssociationInfo)iEntityData.getValue("MomResponsibleTeam")).getValue("MomResponsibleTeam"));
        propertyDetailChanges.put("MomResponsibleTeam", associationTeam);
        change.addChildChangeSet(DGMOMGLLJGYJCMX, changeDetail);
        rwLcp.modify(change);
        rwLcp.save();
    }
}
