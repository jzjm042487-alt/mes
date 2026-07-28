package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class SplitScreenVo {
    /**
     * 材质
     */
    private String mommaterial;
    /**
     * 壁厚
     */
    private String momwallthickness;
    /**
     * 外径
     */
    private String momdiameter;
    /**
     * 根数
     */
    private BigDecimal momrootnumber;
    /**
     * 拼屏形式
     */
    private String momsplicingscreenform;
    private String id;
    private String ids;
    /**
     * 每页条数
     */
    private Integer limitlength;
    /**
     * 当前页数
     */
    private Integer startpage;
    /**
     * 查询关键字
     */
    private String searchvalue;
    /**
     * 节距
     */
    private BigDecimal momsectiondistance;
}
