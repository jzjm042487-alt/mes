package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.assemblyProcess.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto.EmployeeDto;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym  报工实体
 * @Date 2023:12:25 10:44:27
 **/
@Data
public class AssemblyProcessReportingVo {
    //派工单明细id
    private String id;
    //总工时 派工单总工时
    private BigDecimal totalHours;
    //工时计算类型 0：定额 1：实动
    private String jsType;
    //本次报工工时 ReportedWorkHours汇总的明细工时
    private BigDecimal reportNumber;
    //权重
    private String weightCoefficient;
    //权重对应的ID
    private String weightCoefficientId;
    //流程号
    private String momBatchNo ;
    //检验编号
    private String inspectionNumber ;
    //人员班组信息
    private List<EmployeeDto> employeeDtos;

}
