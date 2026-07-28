package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.layout;


import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.utils.StringUtils;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ZdhData
 * @projectName code
 * @Description 自动焊
 * @date 2023年09月05日 14:10
 */
@Data
public class ZdhData extends LayOutData {
    /**
     * 小屏形式
     */
    private String smallScreenForm;
    private String mergeLength;
    private String mergeForm;
    private String mergeMaterials;
    private String upgradeVersion;
    private String parentId;
    private String material;
    private String specification;
    /**
     * 次大屏(拼屏)形式
     */
    private String splicingScreenForm;
    /**
     * 简图编号
     */
    private String sketchNo;
    /**
     * 屏数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer screenNumber;
    /**
     * 扁钢长度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer flatSteelLength;
    /**
     * 顺序号
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer splicingScreenOrder;
    /**
     * 是否成排弯(0:否,1:是)
     */
    private String isBending;

    public String getIsBending(){
        return StringUtils.isNotEmpty(isBending) ? "1" : "0";
    }
    /**
     * 分组好
     */
    private String splicingScreenGroup;
    /**
     * 手工装焊
     */
    private String handWelding;
}
