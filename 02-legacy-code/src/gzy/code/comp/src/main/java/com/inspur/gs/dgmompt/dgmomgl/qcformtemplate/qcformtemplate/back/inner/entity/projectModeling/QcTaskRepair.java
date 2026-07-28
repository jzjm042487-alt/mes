package com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.inner.entity.projectModeling;


import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcformtemplate.qcformtemplate.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: QcTask
 * @projectName code
 * @Description TODO
 * @date 2023年10月28日 10:55
 */
@Data
public class QcTaskRepair {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    private String assemblyBatchNo;
    private String weldPlanId104;
    /**
     * 焊缝ID
     */
    private String weldId;
    /**
     * 焊缝明细ID
     */
    private String weldDetailId;
    /**
     * 探伤节点
     */
    private String flawNode;
    /**
     * 探伤方式
     */
    private String flawType;
    /**
     * 实际探伤方式
     */
    private String actualFlawType;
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
    private String partDrawingNumber;
    /**
     * 部件名称
     */
    private String partDrawingName;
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
     * 坡口形式
     */
    private String groove;
    /**
     * 焊接方法
     */
    private String weldingMethod;
    /**
     * 报检人
     */
    private String declaranter;
    /**
     * 报检时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date declarantTime;
    /**
     * 探伤工序ID
     */
    private String flawProcessId;
    /**
     * 探伤工序名称
     */
    private String flawProcessName;
    /**
     * 探伤工序编码
     */
    private String flawProcessCode;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 质检表单ID
     */
    private String qcFormTemplateId;
    /**
     * 质检表单名称
     */
    private String qcFormTemplateName;
    /**
     * 焊接工序ID
     */
    private String weldProcessId;
    /**
     * 焊接工序名称
     */
    private String weldProcessName;
    /**
     * 抽检比例
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer samplingProportion;
    /**
     * 派工单报工时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date reportTime;
    /**
     * 派工人
     */
    private String dispatchWorker;
    /**
     * 派工时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date dispatchTime;
    /**
     * 当前执行人
     */
    private String currentWorker;
    /**
     * 焊缝类型名称
     */
    private String weldTypeName;
    /**
     * 焊缝类型ID
     */
    private String weldTypeId;
    /**
     * 焊缝编号
     */
    private String weldCode;
    /**
     * 焊缝编号合集
     */
    private String weldCodes;
    /**
     * 焊缝条数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldTotalNum;
    /**
     * 是否已生成片位(0:)
     */
    private String sliceBitStatus;
    /**
     * 焊缝长度
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldLength;
    /**
     * 派工单ID
     */
    @TypeConversion(association = @Association(propertyName = "dispatchOrderId"))
    @Association
    private String dispatchOrderId;
    /**
     * 母材零件图号
     */
    private String pDrawingNumber;
    /**
     * 子材零件图号
     */
    private String sDrawinglNumber;
    /**
     * 母材零件名称
     */
    private String pDrawingName;
    /**
     * 子材零件名称
     */
    private String sDrawingName;
    /**
     * 普通质检点类型
     */
    private String qcPointTypeName;
    /**
     * 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完工)
     */
    private String taskStatus = "2";

    /**
     * 是否合格(0:合格,1:不合格,2:未检)
     */
    private String qualified = "2";

    /**
     * 母材ID(零件清单)
     */
    private String baseMetalId;

    /**
     * 子材ID(零件清单)
     */
    private String sonMetalId;

    /**
     * 焊缝长度基数(长度除以基数)
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldSliceBitCount;

    /**
     * 质检任务类型(1:焊缝质检任务;2:普通质检任务)
     */
    private String qcTaskType;
    /**
     * 部件ID
     */
    private String partOrderId;
    /**
     * 车间ID
     */
    private String momWorkshopId;

    /**
     * 实际检验标准ID
     */
    private String actualStandardName;
    /**
     * 实际检验标准ID
     */
    private String actualStandardId;
    private String remark;
    /**
     * 坡口简图ID
     */
    private String groovePicId;
    /**
     * 焊缝简图ID
     */
    private String weldPicId;
}
