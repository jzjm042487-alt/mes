package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class DetectionDetail {
    /**
     * 	焊缝编号
     */
    private Integer weldindex;
    /**
     * 检测合格/不合格(单个焊缝）
     */
    private Boolean ispass;
    /**
     * 	缺陷描述(无缺陷为空)
     */
    private String defective;
    /**
     * 	图片名称(多张用逗号[,]分隔）
     */
    private String imagename;
}
