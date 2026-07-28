package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.ConversionRule;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 工艺派工单列表
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class RouteDispatchOrder {
    /**
     * 零件id
     */
    private String componentGid;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 版本
     */
    private String upGradedVersion;
    /**
     * 零件编码
     */
    private String componentDrawingCode;
    /**
     * 工艺文件号
     */
    private String craftFileNumbers;
    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序编码
     */
    private String processNo;
    /**
     * 工序内容
     */
    private String processContent;
    /**
     * 工艺明细ID
     */
    private String routingDetailId;
    private String qcPointType;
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
    /**
     * 工序序号
     */
    @TypeConversion(source = BigDecimal.class, target = String.class)
    private String processSerialNumber;
    @TypeConversion(source = String.class, target = Integer.class)
    private Integer qty;
    @TypeConversion(source = String.class, target = Integer.class)
    private Integer lotQuantity;
    /**
     * 单间工时
     */
    @TypeConversion(source = String.class, target = BigDecimal.class, conversionRule = @ConversionRule(type = "string", regular = ":/."))
    private BigDecimal singleManHour;
    /**
     * 准接工时
     */
    @TypeConversion(source = String.class, target = BigDecimal.class, conversionRule = @ConversionRule(type = "string", regular = ":/."))
    private BigDecimal quasiManHour;
    /**
     * 合计工时
     */
    @TypeConversion(source = String.class, target = BigDecimal.class, conversionRule = @ConversionRule(type = "string", regular = ":/."))
    private BigDecimal baseTotalManHour;


    public void setQuasiManHour(BigDecimal quasiManHour) {
        this.quasiManHour = new BigDecimal(toMinutes(quasiManHour));
    }

    public void setBaseTotalManHour(BigDecimal baseTotalManHour) {
        this.baseTotalManHour = new BigDecimal(toMinutes(baseTotalManHour));
    }

    public BigDecimal getBaseTotalManHour() {
        if (baseTotalManHour != null) {
            return baseTotalManHour.add(this.quasiManHour == null ? BigDecimal.ZERO : this.quasiManHour).setScale(2);
        }
        return baseTotalManHour;
    }

    public void setSingleManHour(BigDecimal singleManHour) {
        this.singleManHour = new BigDecimal(toMinutes(singleManHour));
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

    public String getComponentDrawingCode() {
        return StringUtils.isBlank(componentDrawingCode) ? "" : componentDrawingCode;
    }

    public String getQcPointType() {
        return StringUtils.isEmpty(qcPointType) ? "9" : qcPointType.equals("H") ? "0" : qcPointType.equals("W") ? "1" : "9";
    }
}
