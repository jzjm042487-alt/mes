package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * @Author sym
 * @Date 2023:09:23 17:26:15
 **/
public class BendReportingDto {
    //派工单详情id(零件订单id)
    private String id;
    //弯管报工数量
    private BigDecimal benNumber;
    //划线报工数量  ----报工时传的弯管头数
    private Integer scribeNumber;
    //0:划线报工 1:弯管报工 (0:龙门焊 1：加固)
    private Integer flag;
    //人员班组信息
    private List<EmployeeDto> employeeDtos;

    public List<EmployeeDto> getEmployeeDtos() {
        return employeeDtos;
    }

    public void setEmployeeDtos(List<EmployeeDto> employeeDtos) {
        this.employeeDtos = employeeDtos;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public BigDecimal getBenNumber() {
        return benNumber;
    }

    public void setBenNumber(BigDecimal benNumber) {
        this.benNumber = benNumber;
    }

    public Integer getScribeNumber() {
        return scribeNumber;
    }

    public void setScribeNumber(Integer scribeNumber) {
        this.scribeNumber = scribeNumber;
    }

    public Integer getFlag() {
        return flag;
    }

    public void setFlag(Integer flag) {
        this.flag = flag;
    }
}
