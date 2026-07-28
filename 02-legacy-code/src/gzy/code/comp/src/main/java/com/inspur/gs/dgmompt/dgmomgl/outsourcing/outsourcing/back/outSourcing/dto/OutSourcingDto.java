package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.dto;

import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: OutSourcingDataDto
 * @projectName code
 * @Description TODO
 * @date 2025年04月26日 11:34
 */
@Data
public class OutSourcingDto {
    /**
     * 1:外协 2:外委 1:平衡
     */
    private String planType;
    private String recipient;
    private String recipientNames;
    private String remark;
    private String suddenChange = "0";
    private List<OutSourcingDataDto> sourcingDataDtoList;
}
