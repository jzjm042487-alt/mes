package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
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
public class QcWeldPipeTask {
    /**
     * id(多个逗号隔开)
     */
    private String id;
    /**
     * 线边库ID
     */
    private String zzpId;
    /**
     * 表单模版ID
     */
    private String qcFormTemplateId;
    private String headerQrCode;
    private String tailQrCode;
    /**
     * 检验标准ID
     */
    private String qcStandardId;
    /**
     * 任务状态(任务状态-0:待报检,1:已报检,2:已派工,3:录入已完工,4:评片已完
     */
    private String taskStatus;
    /**
     * 是否生成片位(0:未生成,1:已生成)
     */
    private String sliceBitStatus;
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
     * 所有头尾码
     */
    private String allCode;
    /**
     * 是否合格(0:合格,1:不合格)
     */
    private String qualified;

    /**
     * 是否探伤(0:否,1:是)
     */
    private String hasFlawDetection;
    /**
     * 焊口总数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldsTotal;
    /**
     * 合格总数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer qualifiedTotal;
    /**
     * 不合格总数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer noneQualifiedTotal;
    /**
     * 返修探伤信息
     */
    @TypeConversion(ignore = true)
    private WeldPipeRepair weldPipeRepair;
    /**
     * 探伤时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date scadaReportDate;
}
