package com.inspur.gs.dgmompt.dgmomdj.dgmomglljjdj.dgmomglljjdj.front.processInspection.dto;

import lombok.Data;

import java.util.Date;

/**
 * @author LJ
 * @DESC
 * @date 2025/12/3$
 * @see
 */
@Data
public class ProcessInspectionAttachment {
    /**
     * 主键
     */
    private String id;
    /**
     * 父级ID
     */
    private String parentId;
    /**
     * 明细ID
     */
    private String momDetailId;
    /**
     * 附件ID
     */
    private String momAttachmentId;
    /**
     * 附件
     */
    private String momAttachment;
    /**
     * 附件名称
     */
    private String fileName;
    /**
     * 附件大小
     */
    private String fileSize;

}
