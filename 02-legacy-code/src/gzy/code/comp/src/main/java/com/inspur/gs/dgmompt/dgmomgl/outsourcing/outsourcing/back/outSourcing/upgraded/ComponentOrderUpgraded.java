package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.upgraded;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ComponentOrder
 * @projectName code
 * @Description bql结果映射对象
 * @date 2023年06月16日 16:24
 */
@Data
public class ComponentOrderUpgraded {
    /**
     * 总重量
     */
    private String sumWeight;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 工艺文件号
     */
    private String craftFileNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 零件code
     */
    private String componentDrawingCode;
    /**
     * 工艺路线ID
     */
    private String processRouteId;
    /**
     * 零件提前期(单位：分钟)
     */
    private String advanceTime;
    /**
     * 分批数量
     */
    private String batchQuantity;
    /**
     * 合批数量
     */
    private String lotQuantity;
    /**
     * 层级码
     */
    private String levelCode;
    /**
     * bomId
     */
    private String bomId;
    /**
     * bompId
     */
    private String pbomId;
    /**
     * 所属部件GUID
     */
    private String ssbjGuid;
    /**
     * 部件guid???
     */
    private String bjGuid;
    /**
     * 物料ID
     */
    private String materialId;
    /**
     * 零件ID
     */
    private String componentGid;
    /**
     * 计划数量
     */
    private String qty;
    /**
     * 零件类别
     */
    private String ljlb;
    /**
     * bom用量(103)
     */
    @TypeConversion(query = @Query(source = BigDecimal.class,target = Integer.class))
    private Integer conversionQuantity;
    /**
     * 序号
     */
    private String seqNumber;
    private String MomBy3;
    private String orderType;
}
