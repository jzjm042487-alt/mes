package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/3$
 * @see
 */
@Data
public class ProcessInspectionMain {
    /**
     * 主键
     */
    private String id;
    /**
     * 分厂
     */
    private String momBranchFactory;
    /**
     * 分厂名称
     */
    private String momBranchFactoryName;
    /**
     * 检查时间
     */
    private String momExpectedCompletionTime;
    /**
     * 检查名称
     */
    private String momInspectionName;
    /**
     * 备注
     */
    private String momRemark;
    /**
     * 状态
     */
    private String momStatus;
    /**
     * 模板类型
     */
    private String momType;

    private BigDecimal total;
    private List<ProcessInspectionDetail> detailList;
}
