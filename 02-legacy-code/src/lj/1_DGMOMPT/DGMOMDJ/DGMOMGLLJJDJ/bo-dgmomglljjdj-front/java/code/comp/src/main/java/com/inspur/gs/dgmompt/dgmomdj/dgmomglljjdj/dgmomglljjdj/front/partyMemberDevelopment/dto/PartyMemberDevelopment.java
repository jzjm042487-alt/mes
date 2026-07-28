package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partyMemberDevelopment.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/26$
 * @see
 */
@Data
public class PartyMemberDevelopment {
    /**
     * 主键
     */
    private String id;
    /**
     * 人员ID
     */
    private String momPersonnelId;
    /**
     * 人员编号
     */
    private String momPersonnelCode;
    /**
     * 人员名称
     */
    private String momPersonnelName;
    /**
     * 发展阶段
     */
    private String momDevelopmentStage;
    /**
     * 新增时间
     */
    private String momAddTime;
    /**
     * 新增人员
     */
    private String momAddPerson;

    private List<PartyMemberDevelopmentDetail> details;

    private BigDecimal total;
}
