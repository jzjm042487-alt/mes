package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.entity;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Child;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.TypeConversion;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class RepairTask {
    /**
     * 返修任务id
     */
    private String id;
    /**
     * 部件计划id
     */
    private String MomPartOrderPlanId;
    /**
     * 生产订单分批id
     */
    private String MomBatchComponentOrderId;
    /**
     * 接长计划id
     */
    private String MomExtensionPlanId;
    /**
     * 在制品id
     */
    private String MomZzpId;
    /**
     * 工号
     */
    private String MomJobNumber;
    /**
     * 部件图号
     */
    private String MomPartDrawingNo;
    /**
     * 部件名称
     */
    private String MomPartName;
    /**
     * 零件图号
     */
    private String MomComponentDrawingNo;
    /**
     * 零件名称
     */
    private String MomComponentName;
    /**
     * 项目名称
     */
    private String MomProjectName;
    /**
     * NO号
     */
    private String MomNoNumber;
    /**
     * 头码
     */
    private String MomHeaderCode;
    /**
     * 尾码
     */
    private String MomTailCode;
    /**
     * 探伤时间
     */
    private Date MomDetectionTime = new Date();
    /**
     * 探伤人员
     */
    private String MomDetectionUser;
    /**
     * 返修状态(0:未开始、1:返修中、2:已完成)
     */
    private String MomRepairStatus = "0";
    /**
     * 数据所属车间
     */
    private String WorkshopId;
    /**
     * 拼法id
     */
    private String MomSpellingId;
    /**
     * 焊缝明细ID
     */
    @LcpIgnore
    private String hfmxId;
    @LcpIgnore
    private String mrl;
    @LcpIgnore
    private String spec;
    @LcpIgnore
    private String weldTypeName;
    @LcpIgnore
    private String weldQcTaskId;
    @Association(nodeCode = "DGMOMGLLXFXRWMXB")
    @TypeConversion(child = @Child(isChild = true,childName = "DGMOMGLLXFXRWMXB"))
    private List<RepairTaskDetail> repairTaskDetails;
}
