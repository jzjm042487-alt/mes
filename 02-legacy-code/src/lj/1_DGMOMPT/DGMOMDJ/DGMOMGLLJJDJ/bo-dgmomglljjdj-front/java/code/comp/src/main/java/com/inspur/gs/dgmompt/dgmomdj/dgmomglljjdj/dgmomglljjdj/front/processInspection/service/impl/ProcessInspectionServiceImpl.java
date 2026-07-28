package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.IChangeDetail;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.SqlUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StrFormatter;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.ProcessInspectionAttachment;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.ProcessInspectionDetail;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.ProcessInspectionMain;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto.QueryDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.service.ProcessInspectionService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.sql.ProcessInspectionSql;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/3$
 * @see
 */
@Service
@Slf4j
public class ProcessInspectionServiceImpl extends BaseService implements ProcessInspectionService {
    @Override
    public Result<?> getProcessInspectionList(QueryDto queryDto) {
        return SessionUtils.executeMethod(() -> {
            List<ProcessInspectionMain> returnData = sqlQuery(ProcessInspectionSql.queryMain(queryDto),
                    new BaseConvertToList<ProcessInspectionMain>() {
                    });
            if (CollectionUtil.isNotEmpty(returnData)) {
                for (ProcessInspectionMain processInspectionMain : returnData) {
                    List<ProcessInspectionDetail> detailList = sqlQuery(SqlUtils.replaceSqlPlaceholders(ProcessInspectionSql.queryDetailSql, processInspectionMain.getId()),
                            new BaseConvertToList<ProcessInspectionDetail>() {
                            });
                    if (CollectionUtil.isNotEmpty(detailList)) {
                        for (ProcessInspectionDetail detail : detailList) {
                            List<ProcessInspectionAttachment> attachmentList = sqlQuery(SqlUtils.replaceSqlPlaceholders(ProcessInspectionSql.queryAttachmentSql, detail.getId()),
                                    new BaseConvertToList<ProcessInspectionAttachment>() {
                                    });
                            detail.setAttachmentList(attachmentList);
                        }
                        processInspectionMain.setDetailList(detailList);
                    }
                }
            } else
                returnData = new ArrayList<>();
            return Result.OK(returnData, "查询数据成功", CollectionUtil.isNotEmpty(returnData) ? returnData.get(0).getTotal().intValue() : 0);
        });
    }

    @Override
    public Result<?> saveProcessInspection(ProcessInspectionMain processInspectionMain) {
        return SessionUtils.executeMethod(() -> {
            if (processInspectionMain != null) {
                IStandardLcp rwLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJGYJCRW.getNameSpace());
                final String DGMOMGLLJGYJCMX = "DGMOMGLLJGYJCMX";
                final String DGMOMGLLJGYJCFJ = "DGMOMGLLJGYJCFJ";
                final String completeStatus = "3";
                ModifyChangeDetail change = null;
                if (StringUtils.isNotEmpty(processInspectionMain.getId())) {
                    change = new ModifyChangeDetail(processInspectionMain.getId());
                } else {
                    IEntityData entityData = rwLcp.retrieveDefault();
                    change = new ModifyChangeDetail(entityData.getID());
                }
                HashMap<String, Object> propertyChanges = change.getPropertyChanges();
                propertyChanges.put("MomInspectionName", processInspectionMain.getMomInspectionName());
                propertyChanges.put("MomBranchFactory", createAssociation("MomBranchFactory", processInspectionMain.getMomBranchFactory()));
                propertyChanges.put("MomExpectedCompletionTime", processInspectionMain.getMomExpectedCompletionTime());
                propertyChanges.put("MomStatus", processInspectionMain.getMomStatus());
                propertyChanges.put("MomReMark", processInspectionMain.getMomRemark());
                propertyChanges.put("MomType", processInspectionMain.getMomType());
                if (CollectionUtil.isNotEmpty(processInspectionMain.getDetailList())) {
                    updateDetail(processInspectionMain, rwLcp, DGMOMGLLJGYJCMX, DGMOMGLLJGYJCFJ, change);
                }
                rwLcp.modify(change);
                rwLcp.save();
                //判断明细状态是否已完成，明细全部已完成修改主表状态为已完成
                ArrayList<FilterCondition> conditions = new ArrayList<FilterCondition>();
                EntityFilter filter = new EntityFilter();
                //过滤条件
                FilterCondition condition = new FilterCondition(0, "ParentId", ExpressCompareType.Equal, processInspectionMain.getId(), 0, ExpressRelationType.Empty, ExpressValueType.Value);
                conditions.add(condition);
                filter.addFilterConditions(conditions);
                List<IEntityData> queryData = rwLcp.query(DGMOMGLLJGYJCMX, filter);
                if (CollectionUtil.isNotEmpty(queryData) && queryData.size() > 0 && queryData.stream().filter(t -> !t.getValue("MomExecutionStatus").equals(completeStatus)).count() == 0) {
                    change.getPropertyChanges().put("MomStatus", completeStatus);
                    rwLcp.modify(change);
                    rwLcp.save();
                }
            }
            return Result.OK();
        });
    }

    private void updateDetail(ProcessInspectionMain processInspectionMain, IStandardLcp rwLcp, String DGMOMGLLJGYJCMX, String DGMOMGLLJGYJCFJ, ModifyChangeDetail change) throws Exception {
        for (ProcessInspectionDetail detail : processInspectionMain.getDetailList()) {
            ModifyChangeDetail changeDetail = null;
            if (StringUtils.isNotEmpty(detail.getId()))
                changeDetail = new ModifyChangeDetail(detail.getId());
            else {
                IEntityData entityData = rwLcp.retrieveDefaultChild(Arrays.asList(DGMOMGLLJGYJCMX), Arrays.asList(change.getID()));
                changeDetail = new ModifyChangeDetail(entityData.getID());
            }
            HashMap<String, Object> propertyDetailChanges = changeDetail.getPropertyChanges();
            propertyDetailChanges.put("MomExecutionStatus", detail.getMomExecutionStatus());
            propertyDetailChanges.put("MomInspectionContent", detail.getMomInspectionContent());
            propertyDetailChanges.put("MomInspectionCriteria", detail.getMomInspectionCriteria());
            propertyDetailChanges.put("MomInspectionlevel", detail.getMomInspectionLevel());
            propertyDetailChanges.put("MomInspectionRecord", detail.getMomInspectionRecord());
            propertyDetailChanges.put("MomInspectionStandard", detail.getMomInspectionStandard());
            propertyDetailChanges.put("MomInspector", detail.getMomInspector());
            propertyDetailChanges.put("MomIsQualified", detail.getMomIsQualified());
            propertyDetailChanges.put("MomProcess", detail.getMomProcess());
            propertyDetailChanges.put("MomResponsibleTeam", createAssociation("MomResponsibleTeam", detail.getMomResponsibleTeam()));
            change.addChildChangeSet(DGMOMGLLJGYJCMX, changeDetail);
            updateAttachment(rwLcp, DGMOMGLLJGYJCFJ, change, detail, changeDetail);
            rwLcp.modify(change);
        }
    }

    private void updateAttachment(IStandardLcp rwLcp, String DGMOMGLLJGYJCFJ, ModifyChangeDetail change, ProcessInspectionDetail detail, ModifyChangeDetail changeDetail) throws Exception {
        if (CollectionUtil.isNotEmpty(detail.getAttachmentList())) {
            for (ProcessInspectionAttachment attachment : detail.getAttachmentList()) {
                ModifyChangeDetail changeAttachment = null;
                if (StringUtils.isNotEmpty(attachment.getId()))
                    changeAttachment = new ModifyChangeDetail(attachment.getId());
                else {
                    IEntityData entityData = rwLcp.retrieveDefaultChild(Arrays.asList(DGMOMGLLJGYJCFJ), Arrays.asList(change.getID()));
                    changeAttachment = new ModifyChangeDetail(entityData.getID());
                }
                HashMap<String, Object> propertyAttachmentChanges = changeAttachment.getPropertyChanges();
                propertyAttachmentChanges.put("MomDetailId", changeDetail.getID());
                propertyAttachmentChanges.put("MomAttachmentId", attachment.getMomAttachmentId());
                ValueObjModifyChangeDetail filesInfoChange = new ValueObjModifyChangeDetail();
                filesInfoChange.getPropertyChanges().put("AttachmentId", attachment.getMomAttachmentId());
                filesInfoChange.getPropertyChanges().put("FileName", attachment.getFileName());
                filesInfoChange.getPropertyChanges().put("FileSize", new BigDecimal(StringUtils.isEmpty( attachment.getFileSize())? "0":attachment.getFileSize()));
                filesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());
                propertyAttachmentChanges.put("MomAttachment", filesInfoChange);
                change.addChildChangeSet(DGMOMGLLJGYJCFJ, changeAttachment);
                rwLcp.modify(change);
            }
        }
    }

    @Override
    public Result<?> deleteProcessInspection(QueryDto dto) {
        return SessionUtils.executeMethod(() -> {
            if (dto != null && StringUtils.isNotEmpty(dto.getMomFlag()) && CollectionUtil.isNotEmpty(dto.getIds())) {
                final String DELETE_MAIN_FLAG = "0";
                final String DELETE_DETAIL_FLAG = "1";
                final String DELETE_ATTACHMENT_FLAG = "2";

                String idsStr = String.join(",", dto.getIds());
                // TODO: 应进一步验证 ids 的有效性，防止非法输入造成 SQL 错误
                String convertedIds = StringUtils.conversionDataForIn(idsStr);

                if (DELETE_MAIN_FLAG.equals(dto.getMomFlag())) {
                    Integer res = sqlExecuteWithParams(ProcessInspectionSql.deletedMain, convertedIds);
                    if (res == null || res == 0) {
                        throw new RuntimeException("删除数据失败!!!");
                    }
                    sqlExecuteWithParams(ProcessInspectionSql.deletedDetailByParentId, convertedIds);
                    sqlExecuteWithParams(ProcessInspectionSql.deletedAttachmentByParentId, convertedIds);
                } else if (DELETE_DETAIL_FLAG.equals(dto.getMomFlag())) {
                    Integer res = sqlExecuteWithParams(ProcessInspectionSql.deletedDetailById, convertedIds);
                    sqlExecuteWithParams(ProcessInspectionSql.deletedAttachmentByDetailId, convertedIds);
                    if (res == null || res == 0) {
                        throw new RuntimeException("删除数据失败!!!");
                    }
                } else if (DELETE_ATTACHMENT_FLAG.equals(dto.getMomFlag())) {
                    Integer res = sqlExecuteWithParams(ProcessInspectionSql.deletedAttachmentByIdSql, convertedIds);
                    if (res == null || res == 0)
                        throw new RuntimeException("删除附件数据失败!!!");
                }
            }
            return Result.OK();
        });
    }

    /**
     * 安全执行 SQL（推荐改为使用 PreparedStatement）
     */
    private Integer sqlExecuteWithParams(String sqlTemplate, String param) {
        // 示例：这里应当替换为真正的预编译方式传参
        String safeSql = sqlTemplate.replace("?", param);
        return sqlExecute(safeSql);
    }

}
