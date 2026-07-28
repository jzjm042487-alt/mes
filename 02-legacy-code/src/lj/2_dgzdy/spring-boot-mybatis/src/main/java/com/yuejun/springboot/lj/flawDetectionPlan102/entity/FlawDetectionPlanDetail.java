package com.yuejun.springboot.lj.flawDetectionPlan102.entity;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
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
public class FlawDetectionPlanDetail {
    /**
     *  qcTaskID
     */
    private String id;

    /**
     * 线边库id
     */
    private String xid;
    /**
     * 工号
     */
    private String jobNumber;

    /**
     * 部件图号
     */
    private String partDrawNo;

    /**
     * 部件图号
     */
    private String partName;

    /**
     * 零件图号
     */
    private String compDrawNo;

    /**
     * 流程号 / 编号
     */
    private String assemblyBatchNo;


    /**
     * 母材材质
     */
    private String baseMetal;

    /**
     * 母材外径
     */
    private String baseMetalDiameter;

    /**
     * 母材壁厚
     */
    private String baseMetalThickness;

    /**
     * 母材规格
     */
    private String baseMetalSpec;

    /**
     * 子材材质
     */
    private String sonMetal;

    /**
     * 子材外径
     */
    private String sonMetalDiameter;

    /**
     * 子材壁厚
     */
    private String sonMetalThickness;

    /**
     * 子材规格
     */
    private String sonMetalSpec;


    /**
     * 焊缝编码
     */
    private String weldCode;

    /**
     * 探伤节点
     */
    private String flawNode;

    /**
     * 探伤方式
     */
    private String flawType;

    /**
     * 坡口形式
     */
    private String groove;

    /**
     * 抽检比例
     */
    private BigDecimal samplingProportion;

    /**
     * 焊缝类型
     */
    private String weldTypeName;

    /**
     * 焊接方法
     */
    private String weldingMethod;

    /**
     * 标准名称
     */
    private String qcStandardName;

    /**
     * 管圈数量
     */
    private BigDecimal momRootNumber;

    /**
     * 元件图号
     */
    private String momNoNumber;

    /**
     * 接长形式
     */
    private String splicingForm;

    /**
     * 焊缝数量（预留字段）
     */
    private BigDecimal weldTotalNum;

    /**
     * 完工状态（预留字段）
     */
    private String taskStatus;

    /**
     * 是否合格
     */
    private String qualified;

    /**
     * 类型（预留字段）
     */
    private String qcTaskType;

    /**
     * 委托下发(是否下发)
     */
    private String delegatePlan;

    /**
     * 简图名称（预留字段）
     */
    private String momDiagramNameC;

    /**
     * 车间短名（预留字段）
     */
    private String momFactoryShortName;

    /**
     * 创建时间（预留字段）
     */
    private String createTime;

    /**
     * 总数（预留字段）
     */
    private BigDecimal total;

    /**
     * 焊缝顺序号
     */
    private BigDecimal weldSequenceNumber;

    /**
     * 产线名称
     */
    private String cxmc;

    /**
     * 委托下发状态
     */
    private String delegateIssue;


    /**
     * pdfId
     */
    private String weldPdfFileId;

}
