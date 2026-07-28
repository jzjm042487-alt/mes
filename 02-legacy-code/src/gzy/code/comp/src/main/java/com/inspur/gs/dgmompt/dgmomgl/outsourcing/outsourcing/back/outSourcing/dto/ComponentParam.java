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
public class ComponentParam {
    private String componentDrawing;
    private String jobNumber;
    private String partsDrawingNumber;
    private String componentName;
    private String type;
    private String routeLine;
    private String outSourcingIssued;
    private String mrl;
    private String spec;
}
