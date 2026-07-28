package com.inspur.gs.dgmompt.dgmomgl.dgmomglljfpdd.dgmomglljfpdd.back.conver;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchOrderBe
 * @projectName code
 * @Description TODO
 * @date 2023年07月27日 20:37
 */
@Data
public class DispatchOrderBe extends BaseCommonEntity {
    private String id;
    @LcpIgnore
    private String componentOrderId;
    @LcpIgnore
    private String componentOrderDetailId;
    @LcpIgnore
    private String craftFileNumbers;
    /**
     * 弯管图号
     */
    private String elbowDrawingNumber;
    /**
     * 弯管ID
     */
    private String elBowId;
    private String componentType;
    private String partOrderPlanId;
    private String batchComponentOrderId;
    @Association
    private String materialId;
    private String componentGid;
    private String routingDetailId;
    private String weldingTaskId;
    private String wiFileId;
    private String heatTreatmentId;
    private String toolingId;
    private String typeWorkId;
    private String deviceTypeId;
    private String qcFormId;
    private String qcPointType;

    public String getQcPointType() {
        return StringUtils.isEmpty(qcPointType) ? "9" : qcPointType.equals("H") ? "0" : qcPointType.equals("W") ? "1" : "9";
    }

    private String inspectionStandardsId;
    private String batchNo;
    @TypeConversion(
            source = BigDecimal.class,
            target = Integer.class
    )
    private Integer qty;
    private BigDecimal finishedNum = BigDecimal.ZERO;
    @TypeConversion(
            source = BigDecimal.class,
            target = Integer.class
    )
    private Integer wasteQty = 0;
    /**
     * 平衡状态 （1：已平衡，2：未平衡）
     */
    private String balanceStatus;
    private String dispatchType;
    private String productionStatus = "0";
    private String processName;
    private String processContent;
    private String processNo;
    @TypeConversion(
            source = BigDecimal.class,
            target = String.class
    )
    private String processSerialNumber;
    @TypeConversion(
            source = String.class,
            target = BigDecimal.class,
            conversionRule = @ConversionRule(
                    type = "string",
                    regular = ":/."
            )
    )
    private BigDecimal singleManHour;
    @TypeConversion(
            source = String.class,
            target = BigDecimal.class,
            conversionRule = @ConversionRule(
                    type = "string",
                    regular = ":/."
            )
    )
    private BigDecimal quasiManHour;
    @TypeConversion(
            source = String.class,
            target = BigDecimal.class,
            conversionRule = @ConversionRule(
                    type = "string",
                    regular = ":/."
            )
    )
    private BigDecimal baseTotalManHour;
    @TypeConversion(
            source = String.class,
            target = Date.class,
            conversionRule = @ConversionRule(
                    type = "date",
                    regular = "yyyy-MM-dd"
            )
    )
    private Date beginDate;
    @TypeConversion(
            source = String.class,
            target = Date.class,
            conversionRule = @ConversionRule(
                    type = "date",
                    regular = "yyyy-MM-dd"
            )
    )
    private Date endDate;
    /**
     * 所属车间
     */
    private String MomWorkshopld;

    public void setBaseTotalManHour(BigDecimal baseTotalManHourP) {
        this.baseTotalManHour = new BigDecimal(toMinutes(baseTotalManHourP));
    }

    public BigDecimal getBaseTotalManHour() {
        if (baseTotalManHour != null) {
            return baseTotalManHour.add(this.quasiManHour == null ? BigDecimal.ZERO : this.quasiManHour).setScale(2);
        }
        return baseTotalManHour;
    }

    public void setQuasiManHour(BigDecimal quasiManHourP) {
        this.quasiManHour = new BigDecimal(toMinutes(quasiManHourP));
    }

    public void setSingleManHour(BigDecimal singleManHourP) {
        this.singleManHour = new BigDecimal(toMinutes(singleManHourP));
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
}
