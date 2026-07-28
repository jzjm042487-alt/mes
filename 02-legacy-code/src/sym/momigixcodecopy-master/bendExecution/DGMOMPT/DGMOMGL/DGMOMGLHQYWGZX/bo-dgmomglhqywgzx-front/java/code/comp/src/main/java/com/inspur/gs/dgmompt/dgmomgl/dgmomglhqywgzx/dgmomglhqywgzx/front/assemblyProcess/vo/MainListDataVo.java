package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym 大工序派工页面数据实体
 * @Date 2023:12:06 16:07:47
 **/
@Data
public class MainListDataVo {
    //派工单明细id
    private String DISPATCHERDETAILID;
    //派工单id
    private String DISPATCHERORDERID;
    //工号
    private String JOBNUMBER;
    //工作中心名字
    private String MOMWORKCENTERNAME;
    //批次号
    private String BATCHNO;
    //部件图号
    private String PARTSDRAWINGNUMBER;
    //部件名称
    private String PARTSDRAWINGNAME;
    //零件图号
    private String COMPONENTDRAWINGNUMBER;
    //零件名称
    private String COMPONENTDRAWINGNAME;
    //工序名称
    private String PROCESSNAME;
    //工序编号
    private String PROCESSNO;
    //工序序号
    private String PROCESSSERIALNUMBER;
    //工序内容
    private String PROCESSCONTENT;
    //计划数量
    private BigDecimal QTY;
    //实动单件工时
    private BigDecimal SDDJHOUR;
    //实动合计工时
    private BigDecimal SDHJHOUR;
    //实动准结工时
    private BigDecimal SDZJHOUR;
    //工时计算类型 0：定额 1：实动
    private String jsType;
    //已报数量
    private BigDecimal REPORTQTY;
    //单件工时
    private BigDecimal SINGLEMANHOUR;
    //合计工时（定额工时）
    private BigDecimal BASETOTALMANHOUR;
    //准结工时
    private BigDecimal QUASIMANHOUR;
    //生产状态
    private String PRODUCTIONSTATUS;
    //班计划状态
    private String PLANSTATUS;
    //派工单计划开始时间
    private String BEGINDATE;
    //派工单计划结束时间
    private String ENDDATE;
    //报工人员
    private String USERNAME;
    //材质
    private String MATERIAL;
    //规格
    private String SPECIFICATION;
    //分批计划开始时间
    private String BEGINTIME;
    //分批计划结束时间
    private String ENDTIME;
    //大工序名称
    private String MOMPROCESSNAME;
    //零件订单分批id
    private String BATCHODERID;
    //班组id
    private String TEAMID;
    //班组
    private String TEAM;
    //流程号
    private String MOMCODENUMBER;
    //工序权重
    private String MOMPROCESSWEIGHT;
    //大工序编码
    private String MOMPROCESSCODE;
    //所属部件guid
    private String SSBJID;

    //完工确认时间
    @JsonProperty("completionConfirmationTime")
    private String completionConfirmationTime;
    //完工确认人
    @JsonProperty("completionConfirmationUser")
    private String completionConfirmationUser;
    //完工确认备注
    @JsonProperty("completionConfirmationNotes")
    private String completionConfirmationNotes;


    //===========================================================状态字段=====================================================================
    //计划状态(0:未开始 1:已派发 2:已完工)
    private String planState;
    //开工状态(0:未开工 1:已开工 2:已完工)
    private String STARTSTATUS;
    //工序数量
    private BigDecimal PROCESSNUMBER;
    //已完成数量
    private BigDecimal COMPLETENUMBER;

    private List<MainListDataVo>  mainListDataVoList;
}
