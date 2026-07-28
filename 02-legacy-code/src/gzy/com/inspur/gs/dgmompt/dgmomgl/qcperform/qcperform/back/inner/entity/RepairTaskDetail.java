package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import lombok.Data;

import java.util.Date;

@Data
public class RepairTaskDetail {
    /**
     * 返修任务明细id
     */
    private String id;
    /**
     * 返修任务id
     */
    private String ParentId;
    /**
     * 焊缝明细id
     */
    private String WeldDetailId;
    /**
     * 探伤任务id
     */
    private String WeldQcTaskId;
    /**
     * 焊缝类型
     */
    private String WeldTypeName = "管子对接焊缝";
    /**
     * 焊缝位置
     */
    private String WeldLocation;
    /**
     * 材质组合
     */
    private String MaterialGroup;
    /**
     * 规格组合
     */
    private String SpecificationGroup;
    /**
     * 照片编码
     */
    private String PhotoNumber;
    /**
     * 是否返修(0:否，1:是)
     */
    private String MomLsRepair = "0";
    /**
     * 返修时间
     */
    private Date MomRepairTime;
    /**
     * 返修人员
     */
    private String MomRepairUser;
    /**
     * 数据所属车间
     */
    private String WorkshopId;

}
