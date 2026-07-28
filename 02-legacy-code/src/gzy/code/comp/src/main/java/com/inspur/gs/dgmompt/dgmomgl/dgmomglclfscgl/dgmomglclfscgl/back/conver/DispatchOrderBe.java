package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver;

import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;

/**
 * @author guozy
 * @title: DispatchOrder
 * @projectName code
 * @Description 派工单
 * @date 2023年07月04日 11:56
 */
@Data
public class DispatchOrderBe extends BaseCommonEntity {
    /**
     * 主键
     */
    private String id;
    private String xfjk;
    private String mrl;
    @LcpIgnore
    private String parentPlanOrderId;
    @LcpIgnore
    private String parentDrawing;
    /**
     * 所属车间
     */
    private String MomWorkshopld;
    @LcpIgnore
    private String ljlb;
    /**
     * 零件订单ID
     */
    @LcpIgnore
    private String componentOrderId;
    /**
     * 零件分批订单ID
     */
    @LcpIgnore
    private String componentOrderDetailId;
    /**
     * 101(工时已处理)
     */
    @LcpIgnore
    private String uda3n;
    /**
     * 工艺文件号
     */
    @LcpIgnore
    private String craftFileNumbers;
    /**
     * 部件订单ID
     */
    private String partOrderPlanId;
    /**
     * 弯管图号
     */
    private String elbowDrawingNumber;
    /**
     * 零件订单类型
     */
    private String componentType;
    /**
     * 弯管ID
     */
    private String elBowId;
    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    @LcpIgnore
    private String routeLine;
    /**
     * 物料ID
     */
    @Association
    private String materialId;
    /**
     * 零件清单ID
     */
    private String componentGid;
    /**
     * 工艺路线明细ID
     */
    private String routingDetailId;
    /**
     * 焊接任务ID
     */
    private String weldingTaskId;
    /**
     * WI文件ID
     */
    private String wiFileId;
    /**
     * 热处理文件ID
     */
    private String heatTreatmentId;
    /**
     * 工装ID
     */
    private String toolingId;
    /**
     * 工种ID
     */
    private String typeWorkId;
    /**
     * 设备类型ID
     */
    private String deviceTypeId;
    /**
     * 质检表单ID
     */
    private String qcFormId;
    /**
     * 检验标准ID
     */
    private String inspectionStandardsId;
    /**
     * 批次号
     */
    private String batchNo;
    @LcpIgnore
    private String levelCode;
    private String qcPointType;

    public String getQcPointType() {
        return StringUtils.isEmpty(qcPointType) ? "9" : qcPointType.equals("H") ? "0" : qcPointType.equals("W") ? "1" : "9";
    }

    /**
     * 计划数量
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer qty;
    /**
     * 已报数量
     */
    private BigDecimal finishedNum = BigDecimal.ZERO;
    /**
     * 报废数量
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer wasteQty = 0;
    /**
     * 派工单生产类型 (1手动派工（工艺工序）,2:外协，3:外委，7：外协外委)
     */
    private String dispatchType;
    /**
     * 派工单生产状态 (0:未开工,1:已开工,2:已完工,11:已暂停)
     */
    private String productionStatus = "0";
    /**
     * 平衡状态 （1：已平衡，2：未平衡）
     */
    private String balanceStatus;

    /**
     * 工序名称
     */
    private String processName;
    /**
     * 工序内容
     */
    private String processContent;
    /**
     * 工序编码
     */
    private String processNo;
    @LcpIgnore
    private String momBy3;
    private String momGz;
    private String momGzth;
    private String momSb;
    private String momZcwjandhc;
    private String clgg;
    private String clph;
    private String cpgzh;
    private String cpmc;
    private String jh;
    private String xlcc;
    private String xdh;
    /**
     * 工序序号
     */
    @TypeConversion(source = BigDecimal.class, target = String.class)
    private String processSerialNumber;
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
    @TypeConversion(source = String.class, target = BigDecimal.class, conversionRule = @ConversionRule(type = "string", regular = ":/."))
    private BigDecimal sddjhour;
    @TypeConversion(source = String.class, target = BigDecimal.class, conversionRule = @ConversionRule(type = "string", regular = ":/."))
    private BigDecimal sdzjhour;
    @TypeConversion(source = String.class, target = BigDecimal.class, conversionRule = @ConversionRule(type = "string", regular = ":/."))
    private BigDecimal sdhjhour;
    /**
     * 计划开始时间
     */
    @TypeConversion(source = String.class, target = Date.class, conversionRule = @ConversionRule(type = "date", regular = "yyyy-MM-dd HH:mm:ss"))
    private Date beginDate;
    /**
     * 计划结束时间
     */
    @TypeConversion(source = String.class, target = Date.class, conversionRule = @ConversionRule(type = "date", regular = "yyyy-MM-dd HH:mm:ss"))
    private Date endDate;

    public BigDecimal getSddjhour() {
        return sddjhour = new BigDecimal(toMinutes(sddjhour));
    }

    public BigDecimal getSdzjhour() {
        return sdzjhour = new BigDecimal(toMinutes(sdzjhour));
    }

    public BigDecimal getSdhjhour() {
        return sdhjhour = new BigDecimal(toMinutes(sdhjhour));
    }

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

    public String getDispatchType() {
        String tmpDispatchType = dispatchType;
        //order 生产类型(0厂内 1外协 2外委 3平衡 4外协外委)
        //dispatch (1手动派工（工艺工序）,2:外协，3:外委，7：外协外委)
        if (StringUtils.isNotBlank(dispatchType)) {
            if ("0".equals(dispatchType)) {
                tmpDispatchType = "1";
            } else if ("1".equals(dispatchType)) {
                tmpDispatchType = "2";
            } else if ("2".equals(dispatchType)) {
                tmpDispatchType = "3";
            } else if ("4".equals(dispatchType)) {
                tmpDispatchType = "7";
            } else if ("5".equals(dispatchType)) {
                tmpDispatchType = "8";
            } else if ("6".equals(dispatchType)) {
                tmpDispatchType = "9";
            } else if ("7".equals(dispatchType)) {
                tmpDispatchType = "10";
            }
        }
        return tmpDispatchType;
    }
}
