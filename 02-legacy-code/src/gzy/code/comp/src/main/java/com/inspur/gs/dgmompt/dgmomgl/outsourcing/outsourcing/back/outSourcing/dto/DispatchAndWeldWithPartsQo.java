package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class DispatchAndWeldWithPartsQo {
    /**
     * 工号
     */
    private String momJobNumber;
    /**
     * 部件图号
     */
    private String momPartsDrawingNumber;
    /**
     * 焊缝编号
     */
    private String weldNos;
}
