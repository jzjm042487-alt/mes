package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;

/**
 * @author guozy
 * @date 2023年11月10日 10:43
 */
@Data
public class WeldModelingConfig104WithParts extends WeldModelingConfig104 {
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartsDrawingNumber;
}
