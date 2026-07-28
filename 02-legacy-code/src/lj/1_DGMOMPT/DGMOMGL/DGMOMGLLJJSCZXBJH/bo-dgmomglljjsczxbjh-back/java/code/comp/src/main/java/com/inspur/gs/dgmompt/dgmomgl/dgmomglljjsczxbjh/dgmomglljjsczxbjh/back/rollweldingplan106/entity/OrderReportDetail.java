package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.rollweldingplan106.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class OrderReportDetail {
    /**
     * 主键
     */
    private String id;
    private String parentid;
    /**
     * 完工数量（实际报工）
     */
    private String momCompleteQuantno;
    /**
     * 报工人(关联GspUser : 用户 的ID)
     */
    private String momEmployeeId;
    /**
     * 版本
     */
    private Date version;
    /**
     * 是否弃用
     */
    private String momlsabandon;
    /**
     * 数据状态
     */
    private String momdatastate;
    /**
     * 创建人
     */
    private String momcreateedit_createdby;
    /**
     * 创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 完工时间
     */
    private String momendtime;
    /**
     * 报工人姓名
     */
    private String momusername;
    /**
     * 报工工时
     */
    private String momby10;
    /**
     * 派工单id
     */
    private String momDispatchOrder;
    /**
     * 合计工时
     */
    private BigDecimal basetotalmanhour;
    /**
     * 班组名称
     */
    private String momteamname;
    /**
     * 班组id
     */
    private String momteamgroup;
    private String username;
    /**
     * 报工信息
     */
    private String reportingworker;
}
