package com.yuejun.springboot.lj.flawDetectionPlan102.entity.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.yuejun.springboot.mapper.PublicEntity;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @DESC
 * @date 2026/4/13$
 * @see
 */
@Data
public class FlawDetectionPlanDto extends PublicEntity {
    /**
     * 工号
     */
    private String jobNumber;

    /**
     * 部件图号
     */
    private String partDrawNo;
    /**
     * 零件图号
     */
    private String compDrawNo;

    /**
     * 元件图号
     */
    private String momNoNumber;

    /**
     * 管圈数量
     */
    private BigDecimal momRootNumber;

    /**
     * 接长形式
     */
    private String splicingForm;

    /**
     * 流程号 / 编号
     */
    private String assemblyBatchNo;

    /**
     * 母材材质
     */
    private String baseMetal;

    /**
     * 子材材质
     */
    private String sonMetal;

    /**
     * 母材规格
     */
    private String baseMetalSpec;

    /**
     * 子材规格
     */
    private String sonMetalSpec;

    /**
     * 焊缝顺序号
     */
    private List<BigDecimal> weldSequenceNumbers;
}
