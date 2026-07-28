package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.upGradedVersion;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.LcpIgnore;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.TypeConversion;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;

/**
 * 派工单列表
 *
 * @author guozy
 * @title: DispatchOrder
 * @date 2023年07月04日 11:56
 */
@Data
public class DispatchOrderBe {
    /**
     * 所属车间
     */
    private String MomWorkshopld;
    @LcpIgnore
    private String materialId;
    /**
     * 零件订单分批ID
     */
    private String batchComponentOrderId;
    /**
     * 零件清单ID
     */
    private String componentGid;
    /**
     * 批次号
     */
    private String batchNo;
    /**
     * 控制点
     */
    private String qcPointType;



    @TypeConversion(dataPropertyName = "ID")
    private String id;
    /**
     * 项目名称
     */
    private String projectName;
    /**
     * 工号
     */
    private String jobNumber;
    /**
     * 部件图号
     */
    private String partsDrawingNumber;
    /**
     * 部件名称
     */
    private String partsDrawingName;
    /**
     * 零件图号
     */
    private String componentDrawingNumber;
    /**
     * 零件名称
     */
    private String componentDrawingName;
    /**
     * 零件编码
     */
    @LcpIgnore
    private String componentDrawingCode;
    /**
     * 当前版本号
     */
    @LcpIgnore
    private String curVersion;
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
    /**
     * 升版记录
     */
    @LcpIgnore
    private String upGradedLog101;
    /**
     * 工序序号
     */
    private String processSerialNumber;
    @LcpIgnore
    private String upGradedProcessSerialNumber;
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
     * qty
     */
    @TypeConversion(source = BigDecimal.class, target = Integer.class)
    private Integer qty;


    /**
     * 工艺明细ID
     */
    private String routingDetailId;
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
     * 升版工种
     */
    @LcpIgnore
    private String upGradedMomGz;
    /**
     * 升版工装图号
     */
    @LcpIgnore
    private String upGradedMomGzth;
    /**
     * 升版设备
     */
    @LcpIgnore
    private String upGradedMomSb;
    /**
     * 升版wps号
     */
    @LcpIgnore
    private String upGradedMomZcwjandhc;
    /**
     * 升版文件号
     */
    @LcpIgnore
    private String upGradedCraftFileNumbers;
    /**
     * 升版版本号
     */
    @LcpIgnore
    private String upGradedVersion;
    /**
     * 升版准节工时
     */
    @LcpIgnore
    private BigDecimal upGradedQuasiManHour;
    /**
     * 升版准节工时
     */
    @LcpIgnore
    private BigDecimal upGradedSingleManHour;
    /**
     * 升版定额工时
     */
    @LcpIgnore
    private BigDecimal upGradedBaseTotalManHour;

    /**
     * 升版控制点
     */
    private String upGradedQcPointType;
    /**
     * 状态(0:忽略,1:待更新工时,2:待新增派工单)
     */
    @LcpIgnore
    private String status = "0";
    //and PRODUCTIONSTATUS = '0' and (FINISHEDNUM is null or FINISHEDNUM = 0)
    private String productionStatus;

    public String getComponentDrawingCode() {
        //[47.701050.048239]管段
        if (StringUtils.isBlank(componentDrawingCode) && StringUtils.isNotBlank(componentDrawingName) && componentDrawingName.startsWith("[") && componentDrawingName.contains("]")) {
            return componentDrawingName.replaceAll("\\[","").substring(0,componentDrawingName.indexOf("]") - 1);
        }
        return componentDrawingCode;
    }

}
