package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmdsj.dgmomglfgmdsj.back.fgmlx.lx.dsj;

import lombok.Data;

import java.util.Date;

/**
 * 质检缺陷记录
 */
@Data
public class QcDefectRecord {

    private String momworkcentername;


    private String momby1;

    private String momby2;

    private String momby3;

    private String id;
    /**
     * 版本
     */
    private Date version;
    /**
     * 缺陷描述
     */
    private String defectDesc;
    /**
     * 备注
     */
    private String remark;
    /**
     * 探伤质检任务id
     */
    private String weldQcTaskId;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    private String momWorkshopId;
}
