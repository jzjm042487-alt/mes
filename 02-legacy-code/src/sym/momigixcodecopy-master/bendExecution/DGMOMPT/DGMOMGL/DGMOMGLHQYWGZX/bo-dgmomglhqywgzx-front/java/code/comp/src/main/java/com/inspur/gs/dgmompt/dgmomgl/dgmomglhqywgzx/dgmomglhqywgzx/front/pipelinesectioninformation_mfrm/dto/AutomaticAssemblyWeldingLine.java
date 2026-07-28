package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author sym
 * @Date 2023:12:26 14:30:12
 **/
@Data
public class AutomaticAssemblyWeldingLine {
    //计划ID（唯一标识）plan_id
    private String ID;
    //生产任务分批ID Taskid
    private String MOMBATCHPRODUCTIONORDERID;
    //产线ID Line_id
    private String MOMPRODUCTIONLINESID;
    //派工单明细id  order_id
    private String MOMDISPATCHINGDETAILORDERID;
    //接长班计划拼法明细
    private String MOMSPELLINGDETAIL;
    //拼法ID
    private String MOMSPELLINGID;
    //接长总长度，单位mm Length
    private BigDecimal MOMLENGTH;
    //计划开始日期  Plan_start_date
    private String MOMPLANSTARTTIME;
    //计划结束日期   Plan_end_date
    private String MOMPLANENDTIME;
    //管圈数量 num
    private BigDecimal MOMPLANQUANTITY;
    //工号  Part_no
    private String JOBNUMBER;
    //部件号  part_drawing_no
    private String PARTSDRAWINGNUMBER;
    //零件号  DrawingNum
    private String COMPONENTDRAWINGNUMBER;
    //开始时间  StartTime
    private String BEGINDATE;
    //结束时间  EndTime
    private String ENDDATE;
    //任务顺序  WeldSequence
    private String SEQUENCENO;
    //班次 classes
    private String MOMCLASSESNAME;
}
