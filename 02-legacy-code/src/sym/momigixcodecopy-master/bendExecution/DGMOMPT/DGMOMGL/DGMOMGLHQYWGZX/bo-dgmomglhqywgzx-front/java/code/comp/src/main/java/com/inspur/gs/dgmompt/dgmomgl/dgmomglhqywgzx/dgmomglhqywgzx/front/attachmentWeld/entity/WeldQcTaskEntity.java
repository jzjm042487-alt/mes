package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.attachmentWeld.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 焊缝质检任务实体类
 * 取自：Content.MainObject.ContainElements
 * 字段来源：Code(字段名)、Name(注释)、MDataType(类型)
 */
@Data
public class WeldQcTaskEntity {

    // 主键
    @JsonProperty("id")
    private String id;

    // 任务状态 传0
    @JsonProperty("taskStatus")
    private String taskStatus;

    // 探伤节点
    @JsonProperty("flawNode")
    private String flawNode;

    // 探伤方式
    @JsonProperty("flawType")
    private String flawType;

    // 当前执行人
    @JsonProperty("currentWorker")
    private String currentWorker;

    // 工号
    @JsonProperty("jobNumber")
    private String jobNumber;

    // 部件图号
    @JsonProperty("partDrawingNumber")
    private String partDrawingNumber;

    // 母材ID(零件清单)
    @JsonProperty("baseMetalId")
    private String baseMetalId;

    // 子材ID(零件清单)
    @JsonProperty("sonMetalId")
    private String sonMetalId;

    // 母材材质
    @JsonProperty("baseMetal")
    private String baseMetal;

    // 母材外径
    @JsonProperty("baseMetalDiameter")
    private String baseMetalDiameter;

    // 母材壁厚
    @JsonProperty("baseMetalThickness")
    private String baseMetalThickness;

    // 子材材质
    @JsonProperty("sonMetal")
    private String sonMetal;

    // 子材外径
    @JsonProperty("sonMetalDiameter")
    private String sonMetalDiameter;

    // 子材壁厚
    @JsonProperty("sonMetalThickness")
    private String sonMetalThickness;

    // 坡口形式
    @JsonProperty("groove")
    private String groove;

    // 焊接方法
    @JsonProperty("weldingMethod")
    private String weldingMethod;

    // 检验标准ID
    @JsonProperty("qcStandardId")
    private String qcStandardId;

    // 检验标准名称
    @JsonProperty("qcStandardName")
    private String qcStandardName;

    // 抽检比例
    @JsonProperty("samplingProportion")
    private BigDecimal samplingProportion;

    // 焊缝类型名称
    @JsonProperty("weldTypeName")
    private String weldTypeName;

    // 焊缝类型ID
    @JsonProperty("weldTypeId")
    private String weldTypeId;

    // 焊缝编号
    @JsonProperty("weldCode")
    private String weldCode;

    // 焊缝条数
    @JsonProperty("weldTotalNum")
    private BigDecimal weldTotalNum;

    // 所属车间
    @JsonProperty("momWorkshopId")
    private String momWorkshopId;

    // 质检任务类型 ---传9
    @JsonProperty("qcTaskType")
    private String qcTaskType;

    // 母材零件图号
    @JsonProperty("pDrawingNumber")
    private String pDrawingNumber;

    // 子材零件图号
    @JsonProperty("sDrawinglNumber")
    private String sDrawinglNumber;

    // 母材零件名称
    @JsonProperty("pDrawingName")
    private String pDrawingName;

    // 子材零件名称
    @JsonProperty("sDrawingName")
    private String sDrawingName;

    // 普通质检点类型
    @JsonProperty("qcPointTypeName")
    private String qcPointTypeName;

    // 部件名称
    @JsonProperty("partDrawingName")
    private String partDrawingName;

    // 项目名称
    @JsonProperty("projectName")
    private String projectName;

    // 部件订单ID
    @JsonProperty("partOrderId")
    private String partOrderId;

    // 管屏批次号
    @JsonProperty("assemblyBatchNo")
    private String assemblyBatchNo;

    // 零件数量----总屏数
    @JsonProperty("componentNum")
    private BigDecimal componentNum;

    // 母材零件数量
    @JsonProperty("pComponentNum")
    private BigDecimal pComponentNum;

    // 子材数量
    @JsonProperty("sComponentNum")
    private BigDecimal sComponentNum;

    // 焊縫系数
    @JsonProperty("hfxs")
    private String hfxs;

    // 零件图号
    @JsonProperty("componentDrawingNumber")
    private String componentDrawingNumber;

    // 委托下发状态 0：未下发 1：已下发
    @JsonProperty("delegateIssue")
    private String delegateIssue;

    // 焊缝简图ID
    @JsonProperty("weldPicId")
    private String weldPicId;

    // 简图base64编码
    @JsonProperty("diagram")
    private String diagram;

    // 简图名称
    @JsonProperty("diagramName")
    private String diagramName;

    // 简图编码
    @JsonProperty("diagramCode")
    private String diagramCode;

    // 备注
    @JsonProperty("remark")
    private String remark;

    // 探伤pdf文件ID
    @JsonProperty("weldPdfFileId")
    private String weldPdfFileId;

    // 表面委托下发返回的ID
    @JsonProperty("entrustId")
    private String entrustId;

}