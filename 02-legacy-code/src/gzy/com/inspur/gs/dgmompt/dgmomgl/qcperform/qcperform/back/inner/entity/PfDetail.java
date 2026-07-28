package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

/**
 * 通球直径
 *
 * @author guozy
 */
@Data
public class PfDetail {
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    private String bendRadius;
    private String leftWeld;
    private String rightWeld;

}
