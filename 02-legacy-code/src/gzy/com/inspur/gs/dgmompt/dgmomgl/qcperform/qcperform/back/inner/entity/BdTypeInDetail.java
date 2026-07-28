package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 通球直径
 *
 * @author guozy
 */
@Data
public class BdTypeInDetail {
    /**
     * id
     */
    private String id;
    /**
     * 管圈图号
     */
    private String componentDrawingNumber;
    /**
     * 详情id(不传)
     */
    private String bdQcDetailId;
    /**
     * 通球原配置直径
     */
    private BigDecimal baseDiameter;
    /**
     * 实际录入直径
     */
    private BigDecimal actualDiameter;

}
