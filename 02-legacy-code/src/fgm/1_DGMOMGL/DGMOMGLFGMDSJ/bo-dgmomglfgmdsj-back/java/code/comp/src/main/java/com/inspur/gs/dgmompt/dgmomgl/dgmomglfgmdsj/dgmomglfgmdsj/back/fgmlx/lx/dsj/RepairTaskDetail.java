package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.lx.dsj;

import lombok.Data;

import java.util.Date;

@Data
public class RepairTaskDetail {


    private String momby1;

    private String momby2;

    private String momby3;
    /**
     * 返修任务明细id
     */
    private String id;
    /**
     * 返修任务id
     */
    private String parentid;
    /**
     * 焊缝明细id
     */
    private String weldDetailId;
    /**
     * 探伤任务id
     */
    private String weldQcTaskId;
    /**
     * 焊缝类型
     */
    private String weldTypeName;
    /**
     * 焊缝位置
     */
    private String weldLocation;
    /**
     * 材质组合
     */
    private String materialGroup;
    /**
     * 规格组合
     */
    private String specificationGroup;
    /**
     * 照片编码
     */
    private String photoNumber;
    /**
     * 是否返修(0:否，1:是)
     */
    private String momLsRepair;
    /**
     * 返修时间
     */
    private Date momRepairTime;
    /**
     * 返修人员
     */
    private String momRepairUser;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 数据所属车间
     */
    private String workshopid;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;

}
