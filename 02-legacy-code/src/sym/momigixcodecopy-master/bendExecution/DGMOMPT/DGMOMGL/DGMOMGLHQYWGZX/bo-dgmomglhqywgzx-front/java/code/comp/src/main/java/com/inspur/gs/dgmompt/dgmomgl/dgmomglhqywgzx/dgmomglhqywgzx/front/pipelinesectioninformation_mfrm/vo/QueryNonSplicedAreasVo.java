package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.vo;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @name QueryNonSplicedAreasVo
 * @title null.java
 * @Date 2024:04:18 17:01:00
 **/
@Data
public class QueryNonSplicedAreasVo {

    //所属零件GUID
    private String SSBJGUID;
    //记录序号整
    private BigDecimal ZJLXH;
    //长度
    private String LEN;
    //原始长度
    private String UDA2C;
    //不可拼接区域
    private String UNWELDABLEAREA;
    //弯管回传区域
    private String BENDREGION;

}
