package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.dgmomglljzdhzy.automaticWeldingPao.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @author LJ
 * @date 2024/12/17$
 * @see
 */
@Data
public class DataByCode {
    private String id;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 拼接形式
     */
    private String spellingForm;
    /**
     * 管子数量
     */
    private BigDecimal tubeNum;
    /**
     * 管子长度
     */
    private BigDecimal tubeLength;
    /**
     * 批次号
     */
    private String batchNo;

}
