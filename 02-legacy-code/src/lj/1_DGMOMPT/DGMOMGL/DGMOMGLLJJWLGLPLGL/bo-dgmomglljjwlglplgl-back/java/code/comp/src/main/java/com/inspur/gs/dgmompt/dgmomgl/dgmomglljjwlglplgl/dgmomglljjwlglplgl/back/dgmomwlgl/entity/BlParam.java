package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

/**
 * @author guozy
 * @title: BlParam
 * @projectName code
 * @Description 车间生产订单分批ID材质 外径 壁厚 集箱端坡口形式 工地端坡口形式 是否弯管  零件图号 零件类别
 * @date 2023年12月21日 17:07
 */
@Data
public class BlParam {
    /**
     * 零件分批订单ID
     */
    private String componentBatchOrderId;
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
    /**
     * 零件类别
     */
    private String ljlb;
    /**
     * 工厂车间ID
     */
    private String workShopId;

}
