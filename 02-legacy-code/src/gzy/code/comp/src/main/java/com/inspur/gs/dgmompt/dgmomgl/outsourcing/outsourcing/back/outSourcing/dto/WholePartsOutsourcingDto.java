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
public class WholePartsOutsourcingDto {
    /**
     * 部件列表
     */
    private List<WholePartsOutsourcing> wholePartsOutsourcingList;
    /**
     * 签收人ID(多个用英文逗号隔开)
     */
    private String recipient;
    /**
     * 签收人名称(多个用英文逗号隔开)
     */
    private String recipientNames;
    /**
     * 说明
     */
    private String illustrate;
}
