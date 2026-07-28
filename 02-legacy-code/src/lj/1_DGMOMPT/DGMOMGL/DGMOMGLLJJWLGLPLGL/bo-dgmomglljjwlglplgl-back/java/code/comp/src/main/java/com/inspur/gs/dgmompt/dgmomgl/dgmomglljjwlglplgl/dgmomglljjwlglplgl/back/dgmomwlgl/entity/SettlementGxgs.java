package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.util.List;

@Data
public class SettlementGxgs {
    private String id;
    /**
     * 结算单号
     */
    private String settlementorderno;
    /**
     * 零件编码
     */
    private String compcode;
    /**
     * 工序工时列表
     */
    private List<OutSourcingSettlementDetailGxgs> gxgsList;
    /**
     * 车间id
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 关联临改Id
     */
    private String relatedId;
}
