package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto;

import lombok.Data;

import javax.persistence.TemporalType;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/11$
 * @see
 */
@Data
public class PartBuildArchiving {
    /**
     * 主键
     */
    private String id;

    /**
     * 年度
     */
    private String momYear;

    /**
     * 党建基础数据id
     */
    private String momPartyBuildBaseId;

    /**
     * 党建基础数据明细id
     */
    private String momPartBuildDetailId;

    /**
     * 一级指标
     */
    private String momFirstTarget;

    /**
     * 二级指标
     */
    private String momSecondTarget;

    /**
     * 三级指标
     */
    private String MomThreeTarget;
    /**
     * 标准内容
     */
    private String momStandardContent;
    /**
     * 考核内容
     */
    private String momDeductionRules;
    /**
     * 状态
     */
    private String momStatus;

    /**
     * 指定人员
     */
    private String momDesignee;

    private List<PartBuildArchivingDetail> detailList;
}
