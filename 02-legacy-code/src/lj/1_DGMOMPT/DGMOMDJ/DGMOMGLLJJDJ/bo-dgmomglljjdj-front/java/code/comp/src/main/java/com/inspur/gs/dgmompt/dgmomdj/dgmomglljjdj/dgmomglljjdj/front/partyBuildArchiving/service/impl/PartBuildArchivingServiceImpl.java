package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.service.impl;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.changeset.ValueObjModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.dto.PartyBuildArchivingDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.dto.QueryDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.service.PartBuildArchivingService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchiving;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyBuildArchiving.sql.PartBuildArchivingSql;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchivingAttachment;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto.PartBuildArchivingDetail;
import io.iec.edp.caf.commons.exception.CAFRuntimeException;
import io.iec.edp.caf.commons.exception.ExceptionLevel;
import io.iec.edp.caf.commons.utils.CollectionUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;

import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/12$
 * @see
 */
@Service
@Slf4j
public class PartBuildArchivingServiceImpl extends BaseService implements PartBuildArchivingService {
    @Override
    public Result<?> addPartBuildArchiving(PartBuildArchiving partBuildArchiving) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (ObjectUtils.isEmpty(partBuildArchiving))
                throw new RuntimeException("参数不能为空");
            if (StringUtils.isEmpty(partBuildArchiving.getMomStatus()))
                throw new RuntimeException("状态不能为空");
            if (StringUtils.isEmpty(partBuildArchiving.getId()))
                throw new RuntimeException("归档主表id不能为空");
            IStandardLcp gdLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJGD.getValue());
            if (ObjectUtils.isEmpty(partBuildArchiving)) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "数据为空", null, ExceptionLevel.Warning, true);
            }

            if (StringUtils.isEmpty(partBuildArchiving.getMomStatus()) ||
                    StringUtils.isEmpty(partBuildArchiving.getId())) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "状态字段为空", null, ExceptionLevel.Warning, true);

            }
            // 检索主数据
            if (gdLcp.retrieve(partBuildArchiving.getId()) == null || gdLcp.retrieve(partBuildArchiving.getId()).getData() == null) {
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "主表数据为空", null, ExceptionLevel.Warning, true);
            }
            IEntityData gdData = gdLcp.retrieve(partBuildArchiving.getId()).getData();
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(gdData.getID());
            HashMap<String, Object> changes = changeDetail.getPropertyChanges();
            changes.put("MomStatus", partBuildArchiving.getMomStatus());
            // 处理明细数据
            processDetailList(partBuildArchiving, gdLcp, changeDetail);
            // 执行修改
            gdLcp.modify(changeDetail);
            gdLcp.save();
            return Result.OK();
        });
    }

    @Override
    public Result<?> syncPartBuildArchiving(PartyBuildArchivingDto dto) {
        return SessionUtils.executeMethodWithSW(() -> {
            if(dto==null)
                throw new RuntimeException("参数不能为空");
            if(StringUtils.isEmpty(dto.getYear()))
                throw new RuntimeException("年份不能为空");

            //党建归档表
            IStandardLcp gdLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJGD.getValue());
            //党建基础数据表
            IStandardLcp jcLcp = LcpFactoryManagerUtils.createLcp(IssueReportingEnum.DGMOMGLLJDJZBJCSJ.getValue());

            if (dto.getIds() != null && dto.getIds().size() > 0) {
                List<String> ids = dto.getIds();
                HashMap<String, IEntityData> mainList = jcLcp.retrieve(ids).getDatas();
                mainList.forEach((k, v) -> {
                    IEntityDataCollection mxList = v.getChilds().get("DGMOMGLLDJZBJCSJMXB");
                    if (!CollectionUtils.isEmpty(mxList)) {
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
                            filter.addFilterConditions(list);
                            //通过基础数据id以及基础数据明细id查询是否存在数据，无则新增有则不管
                            if (CollectionUtils.isEmpty(gdLcp.query(filter))) {
                                ModifyChangeDetail changeDetail = getModifyChangeDetail(dto.getYear(), gdLcp, k, id);
                                gdLcp.modify(changeDetail);
                            }
                        }
                    }
                });
            }
            gdLcp.save();
            jcLcp.save();
            return Result.OK();
        });
    }

    @Override
    public Result<?> deletePartBuildArchiving(PartyBuildArchivingDto dto) {
        return SessionUtils.executeMethodWithSW(() -> {
            if(dto==null)
                throw new IllegalArgumentException("参数不能为空");
            if(StringUtils.isEmpty(dto.getStatus()))
                throw new IllegalArgumentException("字段status不能为空");
            if(dto.getIds()==null||dto.getIds().size()==0)
                throw new IllegalArgumentException("字段ids不能为空");
            Integer count=1;
            if("0".equals( dto.getStatus())) {
                 count = sqlExecute(String.format(PartBuildArchivingSql.deleteDetailDataSql, StringUtils.conversionDataForIn(String.join(",", dto.getIds()))));
                 sqlExecute(String.format(PartBuildArchivingSql.deleteFJByParentIdSql, StringUtils.conversionDataForIn(String.join(",", dto.getIds())))) ;
            }else {
                 count = sqlExecute(String.format(PartBuildArchivingSql.deleteFJDataSql, StringUtils.conversionDataForIn(String.join(",", dto.getIds()))));
            }
            if (count == 0)
                throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "删除明细数据失败", null, ExceptionLevel.Warning, true);

            return Result.OK();
        });

    }

    @Override
    public Result<?> queryPartBuildArchiving(QueryDto queryDto) {
        return SessionUtils.executeMethod(() -> {
            List<PartBuildArchiving> list = sqlQuery(PartBuildArchivingSql.queryMainData(PartBuildArchivingSql.queryMainDataSql,queryDto), new BaseConvertToList<PartBuildArchiving>() {
            });
            if (!CollectionUtils.isEmpty(list)) {
                list.forEach(item -> {
                    List<PartBuildArchivingDetail> detailList = sqlQuery(PartBuildArchivingSql.queryDetailDataSql.replace("#{parentid}",
                            item.getId()), new BaseConvertToList<PartBuildArchivingDetail>() {
                    });
                    if (!CollectionUtils.isEmpty(detailList)) {
                        detailList.forEach(detail -> {
                            List<PartBuildArchivingAttachment> attachments = sqlQuery(PartBuildArchivingSql.queryFJDataSql.replace("#{momDetailId}",
                                    detail.getId()), new BaseConvertToList<PartBuildArchivingAttachment>() {
                            });
                            if (!CollectionUtils.isEmpty(attachments))
                                attachments = attachments.stream().map(attachment -> {
                                    ObjectMapper objectMapper = new ObjectMapper();
                                    JsonNode jsonNode = null;
                                    try {
                                        jsonNode = objectMapper.readTree(attachment.getMomAttachment());
                                    } catch (JsonProcessingException e) {
                                        throw new CAFRuntimeException("serviceUnitCode", "exceptionCode", "附件json转换有误", null, ExceptionLevel.Warning, true);
                                    }
                                    String attachmentId = jsonNode.get("attachmentId").asText();
                                    attachment.setAttachmentId(attachmentId);
                                    return attachment;
                                }).collect(Collectors.toList());
                            detail.setArchivingAttachments(attachments);
                        });
                    }
                    item.setDetailList(detailList);
                });
            }
            return Result.OK(list);
        });
    }

    @NotNull
    private ModifyChangeDetail getModifyChangeDetail(String year, IStandardLcp gdLcp, String k, String id) {
        IEntityData maindata = gdLcp.retrieveDefault();
        ModifyChangeDetail changeDetail = new ModifyChangeDetail(maindata.getID());
        AssociationInfo momPartyBuildBaseId = new AssociationInfo();
        momPartyBuildBaseId.setValue("MomPartyBuildBaseId", k);
        AssociationInfo momPartBuildDetailId = new AssociationInfo();
        momPartBuildDetailId.setValue("MomPartBuildDetailId", id);
        changeDetail.setItem("MomPartyBuildBaseId", momPartyBuildBaseId);
        changeDetail.setItem("MomPartBuildDetailId", momPartBuildDetailId);
        changeDetail.setItem("MomYear", year);
        return changeDetail;
    }

    private void processDetailList(PartBuildArchiving partBuildArchiving,
                                   IStandardLcp gdLcp,
                                   ModifyChangeDetail changeDetail) throws CAFRuntimeException {
        if (CollectionUtils.isEmpty(partBuildArchiving.getDetailList())) {
            return;
        }
        for (PartBuildArchivingDetail detail : partBuildArchiving.getDetailList()) {
            detailChangeDetail(gdLcp, changeDetail, partBuildArchiving.getId(), detail);
        }
    }

    private void detailChangeDetail(IStandardLcp gdLcp, ModifyChangeDetail changeDetail, String pid,
                                    PartBuildArchivingDetail detail) throws CAFRuntimeException {
        if (ObjectUtils.isEmpty(detail))
            return;
        ModifyChangeDetail mxChangeDetail = null;
        if (StringUtils.isEmpty(detail.getId())) {
            IEntityData detailData = gdLcp.retrieveDefaultChild(Arrays.asList("DGMOMGLLJDJGDMX"), Arrays.asList(pid));
            detail.setId(detailData.getID());
            mxChangeDetail = new ModifyChangeDetail(detailData.getID());
        } else {
//            IEntityData detailData = gdLcp.retrieveDefaultChild(Arrays.asList("DGMOMGLLJDJGDMX"), Arrays.asList(pid, detail.getId()));
            mxChangeDetail = new ModifyChangeDetail(detail.getId());
        }

        HashMap<String, Object> mxChanges = mxChangeDetail.getPropertyChanges();

        mxChanges.put("MomMatter", detail.getMomMatter());
        mxChanges.put("MomPartyOrgan", detail.getMomPartyOrgan());
        mxChanges.put("MomMonth", detail.getMomMonth());
        mxChanges.put("MomMark", detail.getMomMark());
        changeDetail.addChildChangeSet("DGMOMGLLJDJGDMX", mxChangeDetail);
        // 处理附件
        if (!CollectionUtils.isEmpty(detail.getArchivingAttachments())) {
            processAttachments(pid, detail, gdLcp, changeDetail);
        }
        gdLcp.modify(changeDetail);
    }

    private void processAttachments(String pid, PartBuildArchivingDetail detail,
                                    IStandardLcp gdLcp,
                                    ModifyChangeDetail changeDetail) throws CAFRuntimeException {
        for (PartBuildArchivingAttachment attachment : detail.getArchivingAttachments()) {
            ModifyChangeDetail attachmentChangeDetail = null;

            if (StringUtils.isEmpty(attachment.getId())) {
                IEntityData FJData = gdLcp.retrieveDefaultChild(Arrays.asList("DGMOMGLLJDJGDFJB"), Arrays.asList(pid));
                // 如果附件为空，创建新附件
                attachmentChangeDetail = new ModifyChangeDetail(FJData.getID());

            } else {
                attachmentChangeDetail = new ModifyChangeDetail(attachment.getId());
            }
            HashMap<String, Object> attachmentChanges = attachmentChangeDetail.getPropertyChanges();
            attachmentChanges.put("MomAgendaContent", attachment.getMomAgendaContent());
            attachmentChanges.put("MomMark", attachment.getMomMark());
            attachmentChanges.put("MomDetailId", detail.getId());
            ValueObjModifyChangeDetail filesInfoChange = new ValueObjModifyChangeDetail();
            filesInfoChange.getPropertyChanges().put("AttachmentId", attachment.getAttachmentId());
            filesInfoChange.getPropertyChanges().put("FileName", attachment.getFileName());
            filesInfoChange.getPropertyChanges().put("FileSize", attachment.getFileSize());
            filesInfoChange.getPropertyChanges().put("FileCreateTime", new Date());

            attachmentChanges.put("MomAttachment", filesInfoChange);
            changeDetail.addChildChangeSet("DGMOMGLLJDJGDFJB", attachmentChangeDetail);


        }
    }
}
