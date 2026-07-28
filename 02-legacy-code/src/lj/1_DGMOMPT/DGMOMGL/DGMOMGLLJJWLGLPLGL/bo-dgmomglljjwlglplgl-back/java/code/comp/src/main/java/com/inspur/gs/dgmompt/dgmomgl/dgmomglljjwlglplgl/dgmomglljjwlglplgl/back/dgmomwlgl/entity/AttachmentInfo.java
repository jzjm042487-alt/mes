package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * 附件信息
 */
@Data
public class AttachmentInfo {
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 文件大小
     */
    private Integer fileSize;
    /**
     * 附件ID
     */
    private String attachmentId;
    /**
     * 文件创建时间
     */
    private String fileCreateTime;
}
