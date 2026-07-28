package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.hqyreportwindow_frm.equipmentWorkReporting.vo;

import lombok.Data;
import java.util.List;
import java.util.Map;

/**
 * 102集控系统计划报工
 *
 * @Author sym
 * @Date 2023:12:01 10:58:20
 **/
@Data
public class ReportWorkVo {

    private String plan_id;
    //生产订单分批id
    private String task_id;
    //报工数量
    private Integer completedquantno;
    //产线id
    private String line_id;
    //报工人id
    private List<String> peportingworkerid;
    //任务是否完成(0否1是)
    private Integer Task_end;
    //完工时间
    private String endtime;
    //派工单详情
    private List<Map<String,String>> task_order;
}
