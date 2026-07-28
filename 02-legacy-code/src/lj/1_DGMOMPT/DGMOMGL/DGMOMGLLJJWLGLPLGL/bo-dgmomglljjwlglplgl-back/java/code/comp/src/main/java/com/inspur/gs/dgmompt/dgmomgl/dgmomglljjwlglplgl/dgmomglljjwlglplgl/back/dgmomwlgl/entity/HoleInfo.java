package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class HoleInfo {
    /**
     * 挖孔根数
     */
    private BigDecimal number;
    /**
     * 挖孔位置
     */
    private String location;
    /**
     * 挖孔编号
     */
    private String holenumber;
    /**
     * 挖孔数
     */
    private BigDecimal momholecount;

}
