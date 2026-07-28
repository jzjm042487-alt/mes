package com.inspur.gs.dgmompt.dgmomgl.dgmomglfgmjklog.dgmomglfgmjklog.back.fgmjk.ExtensionPlan;

import java.util.List;
import java.util.Map;

/**
 * 接口
 * 接口报工参数
 */
public class ScadaReportWorkToMom {


    private String weldingdirection;

    private String part_drawing_no;


    private String drawingnum;


    private String part_no;


    /**
     * 在制品ID
     */
    private String zzpid;


    /**
     * 接长计划ID
     */
    private String plan_id;

    /**
     * 焊接条码；
     */
    private String barcode;

    /**
     * 派工单明细表id
     */
    private String order_id;
    /**
     * 报工数量（报工量恒定为1）
     */
    private Integer num;
    /**
     * 产线id
     */
    private String line_id;
    /**
     * 生产订单分批id
     */
    private String task_id;
    /**
     * 报工人id
     */
    private String peportingworkerid;
    /**
     * 任务状态（0进行中 1完工）
     */
    private Integer task_type;
    /**
     * 完工时间
     * 2023-09-10 16:23:15
     */
    private String endtime;
    /**
     * 焊口顺序信息
     * 焊接参数
     */
    private List<WeldingDetails> welding_des;


    /**
     * 焊接参数
     */
    private List<Map<String,Object>> welding;

    /**
     * bbyy ：补报原因
     */
    private String bbyy;

    public String getBbyy() {
        return bbyy;
    }

    public void setBbyy(String bbyy) {
        this.bbyy = bbyy;
    }

    public List<Map<String, Object>> getWelding() {
        return welding;
    }

    public void setWelding(List<Map<String, Object>> welding) {
        this.welding = welding;
    }






//    private List<Welds> welds;

    //    public List<Welds> getWelds() {
//        return welds;
//    }
//
//    public void setWelds(List<Welds> welds) {
//        this.welds = welds;
//    }
//
    public String getTask_id() {
        return task_id;
    }

    public void setTask_id(String task_id) {
        this.task_id = task_id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }

    public String getLine_id() {
        return line_id;
    }

    public void setLine_id(String line_id) {
        this.line_id = line_id;
    }

    public String getPeportingworkerid() {
        return peportingworkerid;
    }

    public void setPeportingworkerid(String peportingworkerid) {
        this.peportingworkerid = peportingworkerid;
    }

    public Integer getTask_type() {
        return task_type;
    }

    public void setTask_type(Integer task_type) {
        this.task_type = task_type;
    }

    public String getEndtime() {
        return endtime;
    }

    public void setEndtime(String endtime) {
        this.endtime = endtime;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public List<WeldingDetails> getWelding_des() {
        return welding_des;
    }

    public void setWelding_des(List<WeldingDetails> welding_des) {
        this.welding_des = welding_des;
    }

    public String getPlan_id() {
        return plan_id;
    }
    public void setPlan_id(String plan_id) {
        this.plan_id = plan_id;
    }

    public String getPart_drawing_no() {
        return part_drawing_no;
    }

    public void setPart_drawing_no(String part_drawing_no) {
        this.part_drawing_no = part_drawing_no;
    }

    public String getDrawingnum() {
        return drawingnum;
    }

    public void setDrawingnum(String drawingnum) {
        this.drawingnum = drawingnum;
    }

    public String getPart_no() {
        return part_no;
    }

    public void setPart_no(String part_no) {
        this.part_no = part_no;
    }

    public String getWeldingdirection() {
        return weldingdirection;
    }

    public void setWeldingdirection(String weldingdirection) {
        this.weldingdirection = weldingdirection;
    }

    public String getZzpid() {
        return zzpid;
    }

    public void setZzpid(String zzpid) {
        this.zzpid = zzpid;
    }
}
