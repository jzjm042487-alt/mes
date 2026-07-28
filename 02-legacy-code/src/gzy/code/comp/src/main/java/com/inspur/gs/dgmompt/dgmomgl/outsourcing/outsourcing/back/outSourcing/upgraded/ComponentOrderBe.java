package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.upgraded;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Upsert;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: ComponentOrder
 * @projectName code
 * @Description 零件订单BE
 * @date 2023年06月16日 16:24
 */
@Data
public class ComponentOrderBe  {
    private String MomWorkshopLd;
    /**
     * 主键
     */
    private String id;
    /**
     * 部件计划ID
     */

    private String partOrderPlanId;
    /**
     * 工艺文件号
     */
    private String craftFileNumber;
    /**
     * bomId
     */
    private String bomId;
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
    /**
     * 零件code
     */
    private String componentDrawingCode;
    /**
     * 层级码
     */
    private String levelCode;
    /**
     * 所属部件GUID
     */
    private String ssbjGuid;
    /**
     * 物料ID
     */
    private String materialId;
    /**
     * 零件父ID
     */
    private String componentPgid;
    /**
     * 零件ID
     */
    private String componentGid;
    /**
     * 计划数量
     */
    @TypeConversion(query = @Query(target = Integer.class,source = String.class))
    private Integer qty;
    /**
     * 计划开始时间
     */
    private String planBeginDate;
    /**
     * 计划结束时间
     */
    private String planEndDate;
    /**
     * 完工数量
     */
    private Integer finishQty;
    /**
     * 废品数量
     */
    private Integer wasteQty;
    /**
     * 订单状态
     */
    private String orderStatus;
    /**
     * 生产类型(0厂内 1外协 2外委 3平衡 4外协外委)
     */
    private String orderType;
    /**
     * 零件订单生产方式
     */
    private String orderGenerateType = "0";
    /**
     * 层级码(ERP对接备用)
     */
    private String levelCodeNum;
    @TypeConversion(upsert = @Upsert(ignore = true))
    private String baseLevelCode;
    /**
     * 合批数量,大于零则合,非be
     */
    @TypeConversion(query = @Query(source = String.class,target = Integer.class,sourceName = "lotQuantity"), upsert = @Upsert(ignore = true))
    private Integer inBatchNum = 99999;
    /**
     * 序号
     */
    @TypeConversion(upsert = @Upsert(ignore = true))
    private String seqNumber;
    /**
     * 合批零件订单IDS
     */
    @TypeConversion(upsert = @Upsert(ignore = true))
    private String inCombineBatchComponentOrderIds;
    /**
     * bom用量(103)
     */
    @TypeConversion(query = @Query(source = BigDecimal.class, target = Integer.class), upsert = @Upsert(ignore = true))
    private Integer conversionQuantity;
    /**
     * 零件订单父级ID
     */
    private String componentOrderPid;
    /**
     * 零件类别
     */
    private String ljlb;
    private String MomBy3;
    @TypeConversion(query = @Query(sourceName = "levelCode"))
    private String MomBy1;
    private String MomBy2 = "升版新增";
}
