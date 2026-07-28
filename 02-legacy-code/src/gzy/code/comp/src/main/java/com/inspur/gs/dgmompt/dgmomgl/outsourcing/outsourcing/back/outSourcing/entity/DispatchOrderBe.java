package com.inspur.gs.dgmompt.dgmomgl.outsourcing.outsourcing.back.outSourcing.entity;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 派工单列表
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class DispatchOrderBe extends BaseDispatchOrderBe {
    /**
     * 控制点
     */
    private String qcPointType;
    private String balanceStatus = "2";
    /**
     * 工序序号
     */
    private String processSerialNumber;
    /**
     * 准接工时
     */
    private BigDecimal quasiManHour;
    private BigDecimal singleManHour;
    /**
     * 定额工时
     */
    private BigDecimal baseTotalManHour;

    /**
     * 工种
     */
    private String momGz;
    /**
     * 工装图号
     */
    private String momGzth;
    /**
     * 设备
     */
    private String momSb;
    /**
     * wps号
     */
    private String momZcwjandhc;

    public void setProcessSerialNumber(Integer processSerialNumber) {
        this.processSerialNumber = processSerialNumber != null ? String.valueOf(processSerialNumber) : "";
    }

    public void setQuasiManHour(String quasiManHour) {
        if (StringUtils.isNotEmpty(quasiManHour)) {
            BigDecimal bigDecimal = convertToDecimal(quasiManHour);
            this.quasiManHour = new BigDecimal(toMinutes(bigDecimal)).setScale(2);
        }
    }

    public void setBaseTotalManHour(String baseTotalManHour) {
        if (StringUtils.isNotEmpty(baseTotalManHour)) {
            BigDecimal bigDecimal = convertToDecimal(baseTotalManHour);
            this.baseTotalManHour = new BigDecimal(toMinutes(bigDecimal)).setScale(2);
        }
    }

    public BigDecimal getBaseTotalManHour() {
        if (baseTotalManHour != null) {
            return baseTotalManHour.add(this.getQuasiManHour() == null ? BigDecimal.ZERO : this.getQuasiManHour()).setScale(2);
        }
        return baseTotalManHour;
    }

    public void setSingleManHour(String singleManHour) {
        if (StringUtils.isNotEmpty(singleManHour)) {
            BigDecimal bigDecimal = convertToDecimal(singleManHour);
            this.singleManHour = new BigDecimal(toMinutes(bigDecimal)).setScale(2);
        }
    }


    private BigDecimal convertToDecimal(String singleManHour) {
        singleManHour = singleManHour.contains(".") ? singleManHour.substring(0, singleManHour.lastIndexOf(".")) : singleManHour;
        singleManHour = singleManHour.replaceAll(":", ".");
        BigDecimal bigDecimal = new BigDecimal(singleManHour);
        return bigDecimal;
    }

    private static int toMinutes(BigDecimal manHour) {
        if (manHour != null) {
            BigDecimal decimal = manHour.subtract(new BigDecimal(manHour.intValue())).multiply(new BigDecimal(100)).setScale(2, RoundingMode.DOWN);
            int i = decimal.intValue();
            int minutes = manHour.intValue() * 60;
            return (i > 60 ? 60 : i + minutes);
        }
        return 0;
    }

    public String getQcPointType() {
        return StringUtils.isEmpty(this.qcPointType) ? "9" : this.qcPointType.equals("H") ? "0" : this.qcPointType.equals("W") ? "1" : "9";
    }
}
