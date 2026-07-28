package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: AssemblyPlan
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class TubeStatistics {
    /**
     * 班组
     */
    private String teamName;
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
    private String partsDrawingNumber;
    /**
     * 项目计划
     */
    private String projectPlan;
    /**
     * 重量
     */
    private String totalWeight;
    /**
     * 管屏数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer tubeNum;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer weldingJointTotalNum;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer buttJointTotalNum;
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer holeDiggingTotalNum;
}
