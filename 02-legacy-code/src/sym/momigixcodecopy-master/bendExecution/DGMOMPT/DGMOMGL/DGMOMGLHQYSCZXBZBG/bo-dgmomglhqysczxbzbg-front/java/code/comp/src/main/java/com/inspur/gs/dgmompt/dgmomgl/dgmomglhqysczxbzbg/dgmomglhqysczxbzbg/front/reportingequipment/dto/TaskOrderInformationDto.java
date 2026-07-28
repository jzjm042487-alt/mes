package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqysczxbzbg.dgmomglhqysczxbzbg.front.reportingequipment.dto;

import lombok.Data;

/**
 * @Author sym
 * @Date 2023:07:26 14:09:56
 **/
public class TaskOrderInformationDto {

    //任务id
    private String task_id;
    //产线id
    private String line_id;
    //零件订单分批id
    private String plan_no;
    //报工数量
    private String finish_number;
    //加工数量就是finish_number
    private Integer number;
    //实际报工数量
    private Integer workload_number;
    //信号来源
    private String signal_source;
    //料箱编码
    private String bin_code;
    //报工类型
    private String type;
    //下发时间
    private String workbin_time;
    //下发人员
    private String personal;


    public String getTask_id() {
        return task_id;
    }

    public void setTask_id(String task_id) {
        this.task_id = task_id;
    }

    public String getPlan_no() {
        return plan_no;
    }

    public void setPlan_no(String plan_no) {
        this.plan_no = plan_no;
    }

    public String getLine_id() {
        return line_id;
    }

    public void setLine_id(String line_id) {
        this.line_id = line_id;
    }

    public String getFinish_number() {
        return finish_number;
    }

    public void setFinish_number(String finish_number) {
        this.finish_number = finish_number;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public Integer getWorkload_number() {
        return workload_number;
    }

    public void setWorkload_number(Integer workload_number) {
        this.workload_number = workload_number;
    }

    public String getSignal_source() {
        return signal_source;
    }

    public void setSignal_source(String signal_source) {
        this.signal_source = signal_source;
    }

    public String getBin_code() {
        return bin_code;
    }

    public void setBin_code(String bin_code) {
        this.bin_code = bin_code;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getWorkbin_time() {
        return workbin_time;
    }

    public void setWorkbin_time(String workbin_time) {
        this.workbin_time = workbin_time;
    }

    public String getPersonal() {
        return personal;
    }

    public void setPersonal(String personal) {
        this.personal = personal;
    }

    @Override
    public String toString() {
        return "TaskOrderInformationDto{" +
                "task_id='" + task_id + '\'' +
                ", line_id='" + line_id + '\'' +
                ", plan_no='" + plan_no + '\'' +
                ", finish_number='" + finish_number + '\'' +
                ", number=" + number +
                ", workload_number=" + workload_number +
                ", signal_source='" + signal_source + '\'' +
                ", bin_code='" + bin_code + '\'' +
                ", type='" + type + '\'' +
                ", workbin_time='" + workbin_time + '\'' +
                ", personal='" + personal + '\'' +
                '}';
    }
}
