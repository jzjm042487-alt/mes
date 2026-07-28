package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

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
public class QcTaskHt {
    /**
     * id
     */
    private String id;
    private String momPage;
    /**
     * 表单模版ID
     */
    private String qcFormTemplateId;
    private String qcTaskType;
    /**
     * 表单模版名称
     */
    private String qcFormTemplateName;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 检验标准名称
     */
    private String qcStandardName;
    /**
     * 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
     */
    private String taskStatus;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partDrawingNumber;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified;
    /**
     * 质检点位
     */
    private String qcPointTypeName;
    /**
     * 批次号
     */
    private String assemblyBatchNo;
    /**
     * 工序编码
     */
    private String processCode;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    /**
     * 热处理炉次
     */
    private String htFurnaceNumber;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date htBeginTime;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date htEndTime;
    /**
     * 热处理点卡
     */
    private String htPointCard;
    private String packageNo;
    private String packageNoId;

}
