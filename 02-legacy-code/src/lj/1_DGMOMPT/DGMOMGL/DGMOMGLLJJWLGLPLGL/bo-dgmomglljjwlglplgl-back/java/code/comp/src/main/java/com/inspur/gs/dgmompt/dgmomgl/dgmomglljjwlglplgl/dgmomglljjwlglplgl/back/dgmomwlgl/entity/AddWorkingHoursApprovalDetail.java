package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 补加工时申请
 */
@Data
public class AddWorkingHoursApprovalDetail {
    private String id;
    /**
     * 审批id
     */
    private String parentid;
    /**
     * 派工单生产状态-0: 未开工,1: 执行中,2: 已完工,3:已报检,11: 已暂停,4: 关闭,12: 结束,
     */
    private String productionstatus;
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 部件名称
     */
    private String partsdrawingname;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 零件名称
     */
    private String componentdrawingname;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String specification;
    /**
     * 工序信息
     */
    private String processinfo;
    /**
     * 长度
     */
    private String len;
    /**
     * 合计工时
     */
    private BigDecimal basetotalmanhour;
    /**
     * 合计工时
     */
    private String hjgs;
    /**
     * 补加工时
     */
    private BigDecimal addmanhour;
    /**
     * 已补加工时
     */
    private BigDecimal additionalmanhour;
    /**
     * 补加工时
     */
    private String bjgs;
    /**
     * 已补加工时
     */
    private String ybjgs;
    /**
     * 总工时
     */
    private BigDecimal totalmanhours;
    /**
     * 总工时
     */
    private String zgs;
    private String workshopid;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    private String orderid;
}
