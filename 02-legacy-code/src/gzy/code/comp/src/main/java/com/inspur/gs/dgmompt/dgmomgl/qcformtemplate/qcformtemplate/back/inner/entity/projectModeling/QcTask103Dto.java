package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import lombok.Data;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTask103Dto {
    /**
     * 派工单ID
     */
    private String dispatchOrderId;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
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
     * 焊缝类型名称
     */
    private String weldTypeName;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 抽检比例
     */
    private Integer samplingProportion;
    /**
     * 探伤节点
     */
    private String flawNode;
    /**
     * 抽检比例02
     */
    private Integer samplingProportion02;
    /**
     * 探伤节点02
     */
    private String flawNode02;
    /**
     * 探伤方式(多个用逗号隔开)
     */
    private String flawType;
    /**
     * 探伤方式02(多个用逗号隔开)
     */
    private String flawType02;
    /**
     * 弯曲角度
     */
    private String packageNo;
    /**
     * 1:成排弯曲面探伤   2：绕焊区域探伤  :3：火工弯探伤
     */
    private String type;
}
