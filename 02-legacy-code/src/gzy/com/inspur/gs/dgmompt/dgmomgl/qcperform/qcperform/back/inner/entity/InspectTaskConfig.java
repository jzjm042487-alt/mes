package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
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
public class InspectTaskConfig {
    /**
     * id
     */
    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 巡检计划名称
     */
    private String name;
    @Association
    @TypeConversion(ignore = true)
    private String teamClasses;
    private String remark;
    /**
     * 巡检计划工序名称
     */
    private String processName;
    /**
     * 巡检周期(巡检周期-1: 小时,2: 天,3: 周,4: 月,5: 季度,6: 年,7: 自定义,)
     */
    private String cycle;
    /**
     * 巡检频次
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer frequency;
    /**
     * 自定义周期
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date customCycle;
    /**
     * 自定义周期规则(yy-mm)
     */
    private String customCycleReg;
    /**
     * 首次任务时间
     */
    @TypeConversion(ignore = true)
    @LcpIgnore
    private String firstTaskTimeStr;
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date firstTaskTime;
    /**
     * 巡检模版名称
     */
    private String formTemplateName;
    /**
     * 巡检模版ID
     */
    private String formTemplateId;
    /**
     * 车间名称
     */
    private String workshopName;
    /**
     * 车间ID
     */
    private String workshopId;
    private String momWorkshopId;
    /**
     * 巡检任务最近生成时间
     */
    @TypeConversion(source = Timestamp.class,target = Date.class)
    private Date lastGenerateTime;
    /**
     * 启用/停用
     */
    private String usable = "0";
    /**
     * 数据模版ID
     */
    private String dataTemplateId;
    /**
     * 数据模版名称
     */
    private String dataTemplateName;
    private String teamId;
    private String hasGenerateTask;

}
