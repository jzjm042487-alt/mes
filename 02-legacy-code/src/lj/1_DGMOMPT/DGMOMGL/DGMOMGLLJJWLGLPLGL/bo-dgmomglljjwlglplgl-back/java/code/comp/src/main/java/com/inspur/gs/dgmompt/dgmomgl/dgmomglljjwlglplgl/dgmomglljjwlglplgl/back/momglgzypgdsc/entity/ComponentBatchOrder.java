package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.momglgzypgdsc.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: BlDispatchOrder
 * @projectName code
 * @Description TODO
 * @date 2023年12月21日 19:00
 */
@Data
public class ComponentBatchOrder {
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 材质
     */
    private String material;
    /**
     * 外径
     */
    private BigDecimal outDiameter;
    /**
     * 壁厚
     */
    private BigDecimal wallThickness;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qty;

    /**
     * 集箱端坡口形式
     */
    private String jxdkpkxs;
    /**
     * 工地端坡口形式
     */
    private String gddkpkxs;
    /**
     * 是否弯管(0:未知,1:否,2:是)
     */
    private String hasBend;
    private String hasIssued;
    private String layoutStatus;
}
