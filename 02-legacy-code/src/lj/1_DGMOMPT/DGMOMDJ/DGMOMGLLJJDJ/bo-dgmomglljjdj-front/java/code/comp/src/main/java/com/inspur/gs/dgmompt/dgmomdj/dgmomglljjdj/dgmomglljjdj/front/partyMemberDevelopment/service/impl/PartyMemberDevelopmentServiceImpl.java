package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.condition.*;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.edp.cef.entity.entity.IEntityDataCollection;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.PageDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.SqlUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.dto.PartyMemberDevelopment;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.dto.PartyMemberDevelopmentDetail;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.service.PartyMemberDevelopmentService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.sql.PartyMemberDevelopmentSql;
import lombok.extern.slf4j.Slf4j;
import lombok.val;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/26$
 * @see
 */
@Service
@Slf4j
public class PartyMemberDevelopmentServiceImpl extends BaseService implements PartyMemberDevelopmentService {
    private static final String DGMOMGLLJDYFZMXB = "DGMOMGLLJDYFZMXB";

    @Override
    public Result<?> addPartyMemberDevelopment(PartyMemberDevelopment partyMemberDevelopment) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (partyMemberDevelopment == null)
                throw new IllegalArgumentException("参数不能为空");
            if (StringUtils.isEmpty(partyMemberDevelopment.getMomPersonnelId()))
                throw new IllegalArgumentException("人员不能为空");
            if (StringUtils.isEmpty(partyMemberDevelopment.getMomDevelopmentStage()))
                throw new IllegalArgumentException("发展阶段不能为空");
            // 获取LCP
            IStandardLcp fzLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJDYFZZB.getNameSpace());
            IStandardLcp lcLCp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJDYFZLC.getNameSpace());
            ArrayList<FilterCondition> conditions = new ArrayList<FilterCondition>();
            EntityFilter filter = new EntityFilter();
            //过滤条件
            FilterCondition condition = new FilterCondition(0, "MomDevelopmentStage", ExpressCompareType.Equal, partyMemberDevelopment.getMomDevelopmentStage(), 0, ExpressRelationType.And, ExpressValueType.Value);
            FilterCondition condition2 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
            conditions.add(condition);
            conditions.add(condition2);
            filter.addFilterConditions(conditions);
            List<IEntityData> list = lcLCp.query(filter);
            if (list == null || list.size() <= 0)
                throw new RuntimeException("该发展阶段对应流程无数据,请维护!!!");
            //添加数据
            String[] personnelIds = partyMemberDevelopment.getMomPersonnelId().split(",");
            for (int i = 0; i < personnelIds.length; i++) {
                //查询该人员是否已存在
                ArrayList<FilterCondition> conditions1 = new ArrayList<FilterCondition>();
                EntityFilter filter1 = new EntityFilter();
                //过滤条件
                FilterCondition condition3 = new FilterCondition(0, "MomPersonnelId", ExpressCompareType.Equal, personnelIds[i], 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition4 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
                conditions1.add(condition3);
                conditions1.add(condition4);
                filter1.addFilterConditions(conditions1);
                List<IEntityData> list1 = fzLcp.query(filter1);
                if (list1 != null && list1.size() > 0)
                    throw new RuntimeException(String.format("该人员:%s已存在该发展阶段数据,请勿重复添加!!!", partyMemberDevelopment.getMomPersonnelName().split(",")[i]));
                //该人员不存在,添加数据
                IEntityData entityData = fzLcp.retrieveDefault();
                ModifyChangeDetail change = new ModifyChangeDetail(entityData.getID());
                change.getPropertyChanges().put("MomPersonnelId", personnelIds[i]);
                change.getPropertyChanges().put("MomDevelopmentStage", partyMemberDevelopment.getMomDevelopmentStage());
                updateDetail(fzLcp, list, entityData.getID(), change);
                fzLcp.modify(change);
            }
            fzLcp.save();
            return Result.OK("新增数据成功");
        });
    }

    private void updateDetail(IStandardLcp fzLcp, List<IEntityData> list, String id, ModifyChangeDetail change) {
        for (IEntityData data : list) {
            IEntityData detailData = fzLcp.retrieveDefaultChild(Arrays.asList(DGMOMGLLJDYFZMXB), Arrays.asList(id));
            ModifyChangeDetail changeDetail = new ModifyChangeDetail(detailData.getID());
            changeDetail.getPropertyChanges().put("MomCorrespondProcessId", data.getValue("ID"));
            changeDetail.getPropertyChanges().put("MomDevelopmentStage", data.getValue("MomDevelopmentStage"));
            change.addChildChangeSet(DGMOMGLLJDYFZMXB, changeDetail);
        }
    }

    @Override
    public Result<?> deletePartyMemberDevelopment(PageDto dto) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (dto == null || StringUtils.isEmpty(dto.getIds()))
                throw new IllegalArgumentException("参数不能为空");
            for (String id : dto.getIds()) {
                Integer res = sqlExecute(SqlUtils.replaceSqlPlaceholders(PartyMemberDevelopmentSql.deletePartyMemberDevelopmentSql, id));
                sqlExecute(SqlUtils.replaceSqlPlaceholders(PartyMemberDevelopmentSql.deletePartyMemberDevelopmentDetailSql, id));
                if (res <= 0)
                    throw new RuntimeException(String.format("删除数据失败，请检查id:%s是否存在该数据", id));
            }
            return Result.OK();
        });
    }

    @Override
    public Result<?> updatePartyMemberDevelopment(PartyMemberDevelopment partyMemberDevelopment, String status) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (StringUtils.isEmpty(status))
                throw new IllegalArgumentException("状态不能为空");
            // 获取LCP
            IStandardLcp fzLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJDYFZZB.getNameSpace());
            IStandardLcp lcLCp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJDYFZLC.getNameSpace());
            ModifyChangeDetail change = new ModifyChangeDetail(partyMemberDevelopment.getId());
            if ("0".equals(status)) {
                //回退上一阶段
                change.getPropertyChanges().put("MomDevelopmentStage", String.valueOf(Integer.parseInt(partyMemberDevelopment.getMomDevelopmentStage()) - 1));
                sqlExecute(SqlUtils.replaceSqlPlaceholders(PartyMemberDevelopmentSql.deletePartyMemberDevelopmentDetailByStageSql,
                        partyMemberDevelopment.getId(), partyMemberDevelopment.getMomDevelopmentStage()));
            } else if("1".equals(status)){
                //下一阶段
                String momDevelopmentStage = String.valueOf(Integer.parseInt(partyMemberDevelopment.getMomDevelopmentStage()) + 1);
                change.getPropertyChanges().put("MomDevelopmentStage", momDevelopmentStage);
                //过滤条件
                ArrayList<FilterCondition> conditions = new ArrayList<FilterCondition>();
                EntityFilter filter = new EntityFilter();
                FilterCondition condition = new FilterCondition(0, "MomDevelopmentStage", ExpressCompareType.Equal, momDevelopmentStage, 0, ExpressRelationType.And, ExpressValueType.Value);
                FilterCondition condition2 = new FilterCondition(0, "MomDataState", ExpressCompareType.Equal, "0", 0, ExpressRelationType.Empty, ExpressValueType.Value);
                conditions.add(condition);
                conditions.add(condition2);
                filter.addFilterConditions(conditions);
                List<IEntityData> list = lcLCp.query(filter);
                if (list == null || list.size() <= 0)
                    throw new RuntimeException("该发展阶段对应流程无数据,请维护!!!");
                updateDetail(fzLcp, list, partyMemberDevelopment.getId(), change);
            }else if("2".equals(status)){
                //上传附件
                ModifyChangeDetail detail = new ModifyChangeDetail(partyMemberDevelopment.getDetails().get(0).getId());
                detail.getPropertyChanges().put("MomAttachmentId", partyMemberDevelopment.getDetails().get(0).getMomAttachmentId());
                change.addChildChangeSet("DGMOMGLLJDYFZMXB", detail);

            }
            fzLcp.modify(change);
            fzLcp.save();
            return Result.OK("修改数据成功!!!");
        });
    }

    @Override
    public Result<?> getPartyMemberDevelopment(PageDto dto, String status) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (dto == null)
                throw new IllegalArgumentException("参数不能为空");
            if (ObjectUtil.isEmpty(dto.getPageSize()) || ObjectUtil.isEmpty(dto.getCurrentPage()))
                throw new IllegalArgumentException("分页参数不能为空");
            if (StringUtils.isEmpty(status))
                throw new IllegalArgumentException("status不能为空");
            List<PartyMemberDevelopment> list = sqlQuery(SqlUtils.replaceSqlPlaceholders(PartyMemberDevelopmentSql.queryMainDataSql,
                    status, ((dto.getCurrentPage() - 1) * dto.getPageSize()+1), dto.getCurrentPage()*dto.getPageSize()),
                    new BaseConvertToList<PartyMemberDevelopment>() {
                    });
            if (CollectionUtil.isNotEmpty(list)) {
                for (PartyMemberDevelopment partyMemberDevelopment : list) {
                    List<PartyMemberDevelopmentDetail> details = sqlQuery(SqlUtils.replaceSqlPlaceholders(PartyMemberDevelopmentSql.queryDetailDataSql,
                            partyMemberDevelopment.getId(),partyMemberDevelopment.getMomDevelopmentStage()), new BaseConvertToList<PartyMemberDevelopmentDetail>() {
                    });
                    partyMemberDevelopment.setDetails(details);
                }
            }
            return Result.OK(list, "查询数据成功", CollectionUtil.isNotEmpty(list) ? list.get(0).getTotal().intValue() : 0);
        });
    }
}
