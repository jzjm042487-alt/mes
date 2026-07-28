package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

/**
 * 数控计划
 */
@Data
public class ComponentDetail {
    private String id;
    /**
     * 序号
     */
    private String seqnumber;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 零件名称
     */
    private String componentdrawingname;
    /**
     * 本次排料数量
     */
    private BigDecimal bcqty;
    /**
     * 下发时间
     */
    private String xftime;
    private String plmguige;
    private String wl;
    private String mrl;
    /**
     * 厚度
     */
    private String thickness;
    /**
     * 下料尺寸
     */
    private String blanksize;
    /**
     * 排料记录组
     */
    private String pljl;

}
