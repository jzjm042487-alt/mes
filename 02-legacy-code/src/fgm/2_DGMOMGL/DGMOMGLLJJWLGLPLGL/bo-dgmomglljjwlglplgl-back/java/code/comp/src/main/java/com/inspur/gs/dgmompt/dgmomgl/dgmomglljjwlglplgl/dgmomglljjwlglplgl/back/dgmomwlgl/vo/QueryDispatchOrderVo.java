package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.vo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class QueryDispatchOrderVo {
    /**
     * 工号
     */
    private String jobnumber;
    /**
     * 部件图号
     */
    private String partsdrawingnumber;
    /**
     * 零件图号
     */
    private String componentdrawingnumber;
    /**
     * 批次号
     */
    private String batchno;
    /**
     * 工序名称
     */
    private String processname;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量
    /**
     * 派工单id
     */
    private String id;
    /**
     * 项目计划
     */
    private String momprojectplan;
    /**
     * 计划年度
     */
    private String planyear;
    /**
     * 计划月度
     */
    private String planmonth;
    /**
     * 任务状态
     */
    private String productionstatus;
    private String qcpointtype;
    /**
     * 可开工状态  0：否   1：是
     */
    private String canStartStatus;
    /**
     * 104质检报工状态(0:未检查,1:检查中,2:检查完成)
     */
    private String qcTaskStatus;
    private String batchComponentorderId;//零件订单分批ID
    private String processserialnumber;//工序序号
    /**
     * 派工：0  报工：1  报检：2  质检：3
     */
    private String searchType;
    /**
     * 派工单id  多个逗号拼接
     */
    private String ids;
    /**
     * 检查备注
     */
    private String checkRemark;
    /**
     * 报检次数
     */
    private BigDecimal inspectionTime;
    /**
     * 工时范围开始
     */
    private String startmanhour;
    /**
     * 工时范围结束
     */
    private String endmanhour;
    /**
     * 焊接方法
     */
    private String weldingMethod;
    /**
     * 物流明细id
     */
    private String logisticsdetailids;
    /**
     * 检查人电子签名
     */
    private String checkesignature;
    /**
     * 工序内容
     */
    private String processcontent;
    /**
     * 工艺文件号
     */
    private String craftfilenumber;
    /**
     * 实物检查人员
     */
    private String physicalcheckuser;
    /**
     * 班次id
     */
    private String teamclasses;
    /**
     * 计划日期
     */
    private String plandate;
    /**
     * 派工单明细id
     */
    private String detailid;

    private String startprocessserialnumber;
    private String endprocessserialnumber;
    /**
     *文件号
     */
    private String momfilenumbers;
    /**
     * 实物检查时间
     */
    private String physicalchecktime;
}
