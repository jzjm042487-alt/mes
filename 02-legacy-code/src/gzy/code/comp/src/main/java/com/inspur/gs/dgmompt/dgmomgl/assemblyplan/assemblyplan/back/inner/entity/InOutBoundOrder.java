package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: InOutBoundOrder
 * @projectName code
 * @Description 出入库单据
 * @date 2023年11月13日 19:27
 */
@Data
public class InOutBoundOrder {
    private String id;
    /**
     * 线边库ID
     */
    @Association
    @TypeConversion(association = @Association)
    private String xbkId;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 数量
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer quantity;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 分批订单ID
     */
    private String batchComponentOrderId;
    /**
     * 出入库事件ID
     */
    private String inOutBoundEventId;
    /**
     * 库区名称
     */
    private String reservoirName;
}
