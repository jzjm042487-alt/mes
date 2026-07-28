package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.assemblyReport106.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjsczxbjh.dgmomglljjsczxbjh.back.materialpreparationplan106.entity.Process;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author LJ
 * @date 2025/3/19$
 * @see
 */
@Data
public class AssemblyReportData {
    private String id;
    private String momJobNumber;//工号
    private String momPartDrawNo;//部件图号
    private String momPartName;//部件名称
    private String momCompSerialNumber;//零件序号
    private String momCompDrawNo;//零件图号
    private String momCompName;//零件名称
    private BigDecimal momPlanQty;//计划数量
    private BigDecimal momCompleteQty;//完成数量
    private String momAssemblyPlanTime;//装配计划时间
    private String momBatchOrderId;//批次订单id
    private String momCompOrderId;//零件订单id
    private List<Process> process;
    private String stocckComment;//备料备注
    private String machiningComment;//机加备注
}
