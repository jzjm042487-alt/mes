package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name OriginalDataChildVo
 * @title null.java
 * @Date 2024:11:13 17:24:43
 **/
@Data
public class OriginalDataChildVo {
    //id
    private String id;
    //设备名称
    private String momEquipmentName;
    //原始值
    private BigDecimal momOriginalValue;
    //数据状态 false：未删除  true：删除
    private Boolean momDataState;
}
