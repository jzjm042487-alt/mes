package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author guozy
 * @title: 弯管计划树
 * @projectName code
 * @Description TODO
 * @date 2023年11月13日 19:27
 */
@Data
public class ElbowComponentVo {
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
     * 弯头总数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer elbowTotal;
    /**
     * 根数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer rootsNum;
    /**
     * 已排根数
     */
    @TypeConversion(source = BigDecimal.class,target = Integer.class)
    private Integer planedRootsNum;
}
