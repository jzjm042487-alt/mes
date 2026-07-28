package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: QcDispatchDto
 * @projectName code
 * @Description TODO
 * @date 2023年10月27日 23:48
 */
@Data
public class Detection {
    /**
     * 产线ID
     */
    private String line_id;

    /**
     * 产线名称
     */
    private String line_name;

    /**
     * 接长管上二维码
     */
    private String qrcode;

    /**
     * 班组：早班、晚班
     */
    private String teamplanid;

    /**
     * 操作人员ID,多个英文逗号隔开
     */
    private String workers;

    /**
     * 检测合格/不合格(整根管)
     */
    private Boolean passed;

    /**
     * 完成时间：2023-08-25 11:36:30
     */
    private String enddt;
    /**
     * 缺陷详情
     */
    private List<DetectionDetail> defectives;

}
