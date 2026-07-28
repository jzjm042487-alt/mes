package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/**
 * @author guozy
 * @title: User
 * @projectName code
 * @Description TODO
 * @date 2023年10月29日 15:50
 */
@Data
public class InspectTask {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 检查项次 1:有 2:无
     */
    private String hasCheckItems;
    /**
     * 超期状态 0:未超期 1:已超期
     */
    private String overdueStatus;
    /**
     * 异常处理信息
     */
    private String exceptionInfo;
    /**
     * 巡检任务名称
     */
    private String name;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 频次
     */
    private String cycle;
    /**
     * 周期
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer frequency;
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
     * 状态(状态-0: 待巡检,1: 已巡检)
     */
    private String taskStatus = "0";
    /**
     * 任务生成时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date generateTime;
    /**
     * 结论
     */
    private String qualified;
    /**
     * 报工人
     */
    private String reporter;
    /**
     * 报工时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date reportTime;
    /**
     * 更新报工时间
     */
    private Date reportUpdateTime;
    /**
     * 更新报工人
     */
    private String reportUpdater;
    /**
     * 分批订单ID
     */
    private String batchOrderId;
    /**
     * 巡检模版ID
     */
    private String formTemplateId;
    /**
     * 巡检模版名称
     */
    private String formTemplateName;
    /**
     * 数据模版ID
     */
    private String dataTemplateId;
    /**
     * 数据模版名称
     */
    private String dataTemplateName;
    /**
     * 材质
     */
    private String mrl;
    @Association
    @TypeConversion(ignore = true)
    private String inspectConfigId;
    /**
     * 车间ID
     */
    private String momWorkshopId;
    /**开始时间*/
    private Date beginDate;
    /**结束时间*/
    private Date endDate;

}
