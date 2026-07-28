package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.partMergingRule106.entity;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2025/8/22$
 * @see
 */
@Data
public class PartMergingRule {
    private String id;
    /**
     * 规则名称
     */
    private String momRuleName;
    /**
     * 备注
     */
    private String momNotes;
    /**
     * 创建人
     */
   private String momCreateEdit_createdBy;
    /**
     * 创建时间
     */
   private String momCreateEdit_createdOn;
    /**
     * 最后修改人
     */
   private String momCreateEdit_lastChangedBy;
   /**
     * 最后修改时间
     */
   private String momCreateEdit_lastChangedOn;
    /**
     * 明细list
     */
   private List<PartMergingRuleDetail> details;
}
