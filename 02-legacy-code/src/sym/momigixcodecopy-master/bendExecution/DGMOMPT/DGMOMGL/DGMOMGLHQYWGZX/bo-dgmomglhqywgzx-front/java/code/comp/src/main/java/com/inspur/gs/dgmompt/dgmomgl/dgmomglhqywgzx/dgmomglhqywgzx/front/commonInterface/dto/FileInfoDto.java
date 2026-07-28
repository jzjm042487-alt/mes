package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.commonInterface.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class FileInfoDto {
    //附件id
    private String AttachmentId;
    //文件名称
    private String FileName;
    //文件大小
    private BigDecimal FileSize;
    //文件创建时间
    private String FileCreateTime;
}
