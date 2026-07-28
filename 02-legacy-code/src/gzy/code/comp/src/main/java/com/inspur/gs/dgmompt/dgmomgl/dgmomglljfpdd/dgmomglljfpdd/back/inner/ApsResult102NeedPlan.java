package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.inner;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver.LcpIgnore;
import lombok.Data;

import java.math.BigDecimal;

/**
 *{
 *       "batchNumber": 9,
 *       "componentPictureNumber": "196N211MX",
 *       "componentProductNumber": "240125001",
 *       "diameter": 45.0,
 *       "feedingID": "6619633f65644241b4f83d9c6b96d08f",
 *       "feedingTime": "2024-02-11 15:37:32",
 *       "number": 24,
 *       "outerOrInside": 0,
 *       "partProcessingTypeId": "f6c72800-9364-43b1-b192-54d775cc699d",
 *       "pipeSectionLength": 8200.0,
 *       "pipeSectionType": 0,
 *       "texture": "SA-213S30432",
 *       "tskID": "f6c72800-9364-43b1-b192-54d775cc699d",
 *       "wallThick": 10.0
 *     }
 */
@Data
public class ApsResult102NeedPlan {
    private String id;
    /**
     * 批次号-几次上料
     */
    private Integer batchNumber;
    /**
     * componentPictureNumber
     */
    private String componentPictureNumber;
    /**
     * componentProductNumber
     */
    private String componentProductNumber;
    /**
     * 直径
     */
    private BigDecimal diameter;
    /**
     * 上料ID
     */
    private String feedingID;
    /**
     * 上料时间
     */
    private String feedingTime;
    /**
     * 数量
     */
    @LcpIgnore
    private Integer number;

    private Integer qty;
    /**
     * 内圈上料/外圈 0内圈 1外圈
     */
    private Integer outerOrInside;
    /**
     * 零件加工类型ID
     */
    private String partProcessingTypeId;
    /**
     * 管段长度
     */
    private BigDecimal pipeSectionLength;
    /**
     * 管段类型(0:长管 1:短管)
     */
    private Integer pipeSectionType;
    /**
     * 材质
     */
    private String texture;
    /**
     * 管段分批ID
     */
    private String tskID;
    /**
     * 壁厚
     */
    private BigDecimal wallThick;
}
