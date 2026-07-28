package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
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
        return StringUtils.isEmpty(qcPointType) ? "" : qcPointType.equals("H") ? "0" : qcPointType.equals("W") ? "1" : "";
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
    private String dispatchType;
    private String productionStatus = "0";
    private String balanceStatus;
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
}
