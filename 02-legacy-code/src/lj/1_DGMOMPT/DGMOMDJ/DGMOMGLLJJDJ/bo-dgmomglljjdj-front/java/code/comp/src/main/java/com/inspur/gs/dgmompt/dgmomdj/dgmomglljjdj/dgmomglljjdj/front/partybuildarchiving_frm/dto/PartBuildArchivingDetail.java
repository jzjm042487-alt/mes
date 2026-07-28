package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto;

import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/11$
 * @see
 */
@Data
public class PartBuildArchivingDetail {
    /**
     * 主键
     */
    private String id;

    /**
     * 上级对象主键
     */
    private String parentID;

    /**
     * 事项
     */
    private String momMatter;

    /**
     * 党组织
     */
    private String momPartyOrgan;

    /**
     * 月份
     */
    private String momMonth;

    /**
     * 创建人员
     */
    private String MOMCREATEEDIT_CREATEDBY;
    /**
     * 创建时间
     */
    private String MOMCREATEEDIT_CREATEDON;
    /**
     * 修改人员
     */
    private String MOMCREATEEDIT_LASTCHANGEDBY;
    /**
     * 修改时间
     */
    private String MOMCREATEEDIT_LASTCHANGEDON;
    /**
     * 备注
     */
    private String momMark;

    private List<PartBuildArchivingAttachment> archivingAttachments;
}
