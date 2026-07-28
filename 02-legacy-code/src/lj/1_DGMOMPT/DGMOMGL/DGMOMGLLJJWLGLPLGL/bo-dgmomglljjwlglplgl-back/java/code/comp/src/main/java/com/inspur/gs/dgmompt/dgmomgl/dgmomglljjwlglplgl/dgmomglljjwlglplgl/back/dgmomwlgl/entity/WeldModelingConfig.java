package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class WeldModelingConfig {
    /**
     * 派工单id WELDSNUMBER
     */
    private String orderid;
    /**
     * 焊缝数量
     */
    private BigDecimal weldsNumber;
    /**
     * 焊缝编码
     */
    private String weldNo;
    /**
     * 部件计划id
     */
    private String partorderplanid;
    private String beforeHtDesc;
    private String afterHt1Desc;
    private String afterHt2Desc;
    private String afterHt3Desc;
    private String afterHt4Desc;
    private String afterHt5Desc;
    private String afterWpDesc;
    private List<DetectionNode> nodeList;
    private String weldDetailId;
    /**
     * 探伤节点名称(如：热处理前 热处理后1、热处理后2、水压后)
     */
    private String weldNodeName;
    /**
     * 比例描述
     */
    private String samplingProportion;
}
