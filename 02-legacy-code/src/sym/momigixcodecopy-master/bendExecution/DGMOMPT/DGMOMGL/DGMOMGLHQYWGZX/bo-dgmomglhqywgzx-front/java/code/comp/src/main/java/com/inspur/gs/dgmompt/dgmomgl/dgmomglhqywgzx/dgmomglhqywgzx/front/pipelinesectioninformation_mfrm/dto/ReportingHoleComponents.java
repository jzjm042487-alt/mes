package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.pipelinesectioninformation_mfrm.dto;

import java.util.List;

/**
 * @Author sym
 * @Date 2023:09:21 19:28:46
 **/

public class ReportingHoleComponents {
    //派工单明细id
    private String dispatcherDetailId;
    //孔组件编号
    private String holeAssembly;
    //工号
    private String momJobNumber;
    //部件号
    private String momPartDrawingNo;
    //零件图号
    private String momComponentDrawingNo;
    //报工人员信息
    private List<EmployeeDto> employeeDtos;
    //判断是否是强制报工（1：表示强制报工）
    private String flag;

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public List<EmployeeDto> getEmployeeDtos() {
        return employeeDtos;
    }

    public void setEmployeeDtos(List<EmployeeDto> employeeDtos) {
        this.employeeDtos = employeeDtos;
    }

    public String getDispatcherDetailId() {
        return dispatcherDetailId;
    }

    public void setDispatcherDetailId(String dispatcherDetailId) {
        this.dispatcherDetailId = dispatcherDetailId;
    }

    public String getHoleAssembly() {
        return holeAssembly;
    }

    public void setHoleAssembly(String holeAssembly) {
        this.holeAssembly = holeAssembly;
    }

    public String getMomJobNumber() {
        return momJobNumber;
    }

    public void setMomJobNumber(String momJobNumber) {
        this.momJobNumber = momJobNumber;
    }

    public String getMomPartDrawingNo() {
        return momPartDrawingNo;
    }

    public void setMomPartDrawingNo(String momPartDrawingNo) {
        this.momPartDrawingNo = momPartDrawingNo;
    }

    public String getMomComponentDrawingNo() {
        return momComponentDrawingNo;
    }

    public void setMomComponentDrawingNo(String momComponentDrawingNo) {
        this.momComponentDrawingNo = momComponentDrawingNo;
    }
}
