package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class BalanceApplyDtoMulti {
    /**
     * 申请原因
     */
    private String remark;
    /**
     * 平衡数据集
     */
    private List<BalanceApplyDto> balanceApplyDtos;
}
