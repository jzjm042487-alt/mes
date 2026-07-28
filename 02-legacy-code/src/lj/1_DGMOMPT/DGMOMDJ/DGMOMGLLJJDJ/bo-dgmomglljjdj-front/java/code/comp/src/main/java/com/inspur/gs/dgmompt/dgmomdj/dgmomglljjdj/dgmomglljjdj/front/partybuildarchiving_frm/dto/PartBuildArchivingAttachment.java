package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.partybuildarchiving_frm.dto;

import com.inspur.edp.common.commonudt.udt.attachmentinfo.attachmentinfo.api.AttachmentInfoResourceInfo;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @DESC
 * @date 2025/11/11$
 * @see
 */
@Data
public class PartBuildArchivingAttachment {
    /**
     * 主键
     */
    private String id;

    /**
     * 上级对象主键
     */
    private String parentID;
    /**
     * 明细id
     */
    private String momDetailId;

    /**
     * 议题内容
     */
    private String momAgendaContent;

    /**
     * 备注
     */
    private String momMark;
    /**
     * 文件
     */
    private String momAttachment;
    /**
     * 文件id
     */
    private String attachmentId;

    /**
     * 文件名
     */
    private String fileName;

    /**
     * 文件大小
     */
    private BigDecimal FileSize;
}
