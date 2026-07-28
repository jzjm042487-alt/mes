package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.service.impl;

import cn.hutool.core.collection.CollectionUtil;
import com.inspur.edp.bef.api.lcp.IStandardLcp;
import com.inspur.edp.bef.api.lcp.LcpFactoryManagerUtils;
import com.inspur.edp.bef.engine.entity.AssociationInfo;
import com.inspur.edp.cef.entity.changeset.ModifyChangeDetail;
import com.inspur.edp.cef.entity.entity.IEntityData;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.SqlUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.StringUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.enums.NameSpaceEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.enmu.IssueReportingEnum;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto.FlawDetectionSketch;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.dto.FlawDetectionSketchDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.service.FlawDetectionSketchService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.flawDetectionSketch.sql.FlawDetectionSketchSql;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/25$
 * @see
 */
@Service
@Slf4j
public class FlawDetectionSketchServiceImpl extends BaseService implements FlawDetectionSketchService {
    @Override
    public Result<?> addOrUpDateFlawDetectionSketch(FlawDetectionSketch flawDetectionSketch) {
        return SessionUtils.executeMethodWithSW(() -> {
            IStandardLcp jtLcp = LcpFactoryManagerUtils.createLcp(NameSpaceEnum.DGMOMGLLJTSJT.getNameSpace());
            if (flawDetectionSketch == null)
                throw new IllegalArgumentException("参数不能为空");
            ModifyChangeDetail changeDetail = null;
            if (StringUtils.isEmpty(flawDetectionSketch.getId())) {
                IEntityData data = jtLcp.retrieveDefault();
                changeDetail = new ModifyChangeDetail(data.getID());
            } else {
                changeDetail = new ModifyChangeDetail(flawDetectionSketch.getId());
            }
            changeDetail.getPropertyChanges().put("MomPartOrderId", flawDetectionSketch.getMomPartOrderId());
            changeDetail.getPropertyChanges().put("MomDiagramName", flawDetectionSketch.getMomDiagramName());
            changeDetail.getPropertyChanges().put("MomDiagramCode", flawDetectionSketch.getMomDiagramCode());
            changeDetail.getPropertyChanges().put("MomDiagram", flawDetectionSketch.getMomDiagram());
            changeDetail.getPropertyChanges().put("MomDiagramType", flawDetectionSketch.getMomDiagramType());
            AssociationInfo workShopLd = new AssociationInfo();
            workShopLd.setValue("Workshopld", flawDetectionSketch.getWorkShopLd());
            changeDetail.getPropertyChanges().put("Workshopld", workShopLd);
            jtLcp.modify(changeDetail);
            jtLcp.save();
            return Result.success("保存或修改数据成功");
        });
    }


    @Override
    public Result<?> deleteFlawDetectionSketch(FlawDetectionSketchDto dto) {
        return SessionUtils.executeMethodWithSW(() -> {
            if (dto == null)
                throw new IllegalArgumentException("参数不能为空");
            if (dto.getIds() == null || dto.getIds().size() == 0)
                throw new IllegalArgumentException("字段ids不能为空");
            for (String id : dto.getIds()) {
                Integer count = sqlExecute(SqlUtils.replaceSqlPlaceholders(FlawDetectionSketchSql.deleteFlawDetectionSketchSqlWithId, id));
                if (count == 0)
                    throw new IllegalArgumentException(String.format("删除数据失败，请检查id:{}是否存在该数据", id));
            }

            return Result.OK();
        });
    }

    @Override
    public Result<?> queryFlawDetectionSketch(FlawDetectionSketchDto dto) {
        return SessionUtils.executeMethodWithSW(() -> {
            List<FlawDetectionSketch> list = sqlQuery(FlawDetectionSketchSql.queryFlawDetectionSketchData(dto), new BaseConvertToList<FlawDetectionSketch>() {
            });
            Integer total = 0;
            if (CollectionUtil.isNotEmpty(list))
                total = list.size();
            if (dto.getCurrentPage() != null && dto.getPageSize() != null)
                // 添加分页逻辑
                list = list.stream()
                        .skip((dto.getCurrentPage() - 1) * dto.getPageSize())  // 跳过前面的记录
                        .limit(dto.getPageSize())  // 限制返回的记录数
                        .collect(Collectors.toList());
            return Result.OK(list, "查询数据成功", total);
        });
    }
}
