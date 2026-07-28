package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.task;

import cn.hutool.core.collection.CollectionUtil;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.Result;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.SessionUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.base.BaseService;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.SqlUtils;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.mappingHandle.BaseConvertToList;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.dto.SyncCompleteSetDto;
import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.scheduledTask.sql.TaskSql;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/1/20$
 * @see
 */

/**
 * 同步齐套数据
 */
@Slf4j
public class SyncCompleteSet extends BaseService {
    public void syncCompleteSet() {
        SessionUtils.executeMethodWithSW(() -> {
            List<SyncCompleteSetDto> list = sqlQuery(TaskSql.queryCompleteSetData, new BaseConvertToList<SyncCompleteSetDto>() {
            });
            if (CollectionUtil.isNotEmpty(list))
                for (SyncCompleteSetDto dto : list) {
                    int updateLJLBCount = 0;

                    updateLJLBCount = sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.updateCompLJLBSql, "备料".equals(dto.getProcessType()) ? "0" : "1", dto.getId()));
                    if (updateLJLBCount == 0)
                        throw new RuntimeException("更新零件订单106零件类别数据发生了SQL异常!!!");
                }

            List<SyncCompleteSetDto> listComp = sqlQuery(TaskSql.queryPartTypeData, new BaseConvertToList<SyncCompleteSetDto>() {
            });
            if (CollectionUtil.isNotEmpty(listComp))
                for (SyncCompleteSetDto dto : listComp) {
                    BigDecimal qty = dto.getQty();
                    List<SyncCompleteSetDto> blData = sqlQuery(SqlUtils.replaceSqlPlaceholders(TaskSql.queryBLJHData,
                            dto.getComponentDrawingNumber(),dto.getComponentDrawingCode(), dto.getJobNumber(), dto.getProcessType()),
                            new BaseConvertToList<SyncCompleteSetDto>() {
                            });
                    if (CollectionUtil.isEmpty(blData))
                        continue;
                    for (SyncCompleteSetDto blDto : blData) {
                        if (qty.compareTo(BigDecimal.ZERO) <= 0)
                            break;
                        int updateCount = 0;
                        if (qty.compareTo(blDto.getQty()) == 1) {
                            updateCount = sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.updateBlDataSql, blDto.getQty(), blDto.getId()));
                            qty = qty.subtract(blDto.getQty());
                        } else {
                            updateCount = sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.updateBlDataSql, qty, blDto.getId()));
                            qty = BigDecimal.ZERO;
                        }
                        if (updateCount == 0)
                            throw new RuntimeException("更新备料计划106已齐套数量数据发生了SQL异常!!!");
                        if (qty.compareTo(BigDecimal.ZERO) == 0) {
                            updateCount = sqlExecute(SqlUtils.replaceSqlPlaceholders(TaskSql.updateCompStatusSql, dto.getId()));
                            if (updateCount == 0)
                                throw new RuntimeException("更新零件订单齐套状态数据发生了SQL异常!!!");
                        }
                    }
                }


            return Result.success("同步成功");
        });
    }
}
