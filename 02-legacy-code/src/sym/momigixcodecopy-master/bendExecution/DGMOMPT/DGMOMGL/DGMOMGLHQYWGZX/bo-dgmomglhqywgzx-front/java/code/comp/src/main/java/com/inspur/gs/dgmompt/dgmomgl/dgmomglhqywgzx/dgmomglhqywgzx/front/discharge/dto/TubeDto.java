package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.discharge.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 筒节数据
 *
 * @Author sym
 * @name TubeDto
 * @title null.java
 * @Date 2024:12:06 13:13:19
 **/
@Data
public class TubeDto {

    // 拼法明细ID
    private String pfMxId;
    // 模板ID
    private String momProcessTemplateId;
    // 筒节编号
    private String momTubeSectionNumber;
    // 纵缝数量
    private BigDecimal zFNumber;
    // 筒节宽度
    private BigDecimal momWidth;
    // 筒节长度 (左侧长度)
    private BigDecimal momLength;
    // 筒节长度 (右侧长度)
    private BigDecimal momRightTubeLen;
    // 锥节宽度
    private BigDecimal momConeJointWidth;
    //数据状态
    private Boolean momDataState;

    // 工序维护
//    private List<ConfirmProcessDto> endData;
}
