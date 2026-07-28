package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto;

import com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.bqlUtil.baseUtil.PageDto;
import lombok.Data;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/3$
 * @see
 */
@Data
public class QueryDto extends PageDto {
    /**
     * 状态
     */
    private String momStatus;
    /**
     * 模板类型
     */
    private String momType;
    /**
     * 分厂
     */
    private String momBranchFactory;
    /**
     * 检查名称
     */
    private String momInspectionName;
    /**
     * 标识
     */
    private String momFlag;
}
