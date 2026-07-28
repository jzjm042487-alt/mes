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
public class BlComponentBatchOrder {
    private String id;
    private String partOrderPlanId;//零件订单
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    private String batchNo;
    /**
     * 材质
     */
    private String material;
    /**
     * 外径
     */
    private String outDiameter;
    /**
     * 壁厚
     */
    private String wallThickness;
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
}
