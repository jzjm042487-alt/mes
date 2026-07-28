package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.vo;

import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.Query;
import com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.bqlUtil.annotation.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author guozy
 * @date 2025年04月26日 11:35
 */
@Data
public class PartsDrawingNumberVo {
    /**
     * 分批订单ID  todo:处理分批id一样的情况
     */
    private String batchComponentOrderId;
    /**
     * 文件号
     */
    private String craftFileNumbers;
    /**
     * momby1
     */
    private String diffMaterial;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件编码
     */
    private String componentDrawingCode;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 零件物料ID
     */
    private String materialId;
    /**
     * 0:相同,1:新增,2:删除
     */
    private Integer status;
    @TypeConversion(query = @Query(target = Integer.class,source = BigDecimal.class))
    private Integer zjlxh;
    /**
     * 是否需要人工确认
     */
    private Boolean confirmation = false;
    /**
     * 子集
     */
    private List<CraftFileNumbersVo> children;
    /**
     * 显示
     */
    private String label;

    public String getLabel() {
        return this.componentDrawingNumber + "【"+ this.componentDrawingName +"】";
    }
}
