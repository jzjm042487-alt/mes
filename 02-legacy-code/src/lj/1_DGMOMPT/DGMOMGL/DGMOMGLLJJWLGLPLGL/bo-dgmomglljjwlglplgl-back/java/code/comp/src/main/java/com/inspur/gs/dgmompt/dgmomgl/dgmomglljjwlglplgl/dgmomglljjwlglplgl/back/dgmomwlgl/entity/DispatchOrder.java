package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.entity;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjwlglplgl.dgmomglljjwlglplgl.back.dgmomwlgl.conver.BaseCommonEntity;
import lombok.Data;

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
public class DispatchOrder{
    private String id;
    private String partOrderPlanId;
    private String batchComponentOrderId;
    private BigDecimal qty;

    private String componentDrawingNumber;
    private String componentDrawingName;
    private String processName;
    private String processContent;
    private String processNo;
    private String batchNo;
    private String wallthick;
    private String diameter;
    private BigDecimal singleManHour;
    private BigDecimal quasiManHour;
    private BigDecimal baseTotalManHour;

    private String MomWorkshopld;

    private String planStatus = "0";
    //    private Date beginDate = new Date();
//    private Date endDate = new Date();
    private String beginDate;
    private String endDate;
    private BigDecimal finishedNum = BigDecimal.ZERO;
    private String productionStatus = "0";
    //质检点类型 H、W
    private String qcPointType;
    private String processSerialNumber;
    private String mrl;
    private String xfjk;
    private BigDecimal wasteQty;
    private String momStockDemand;
    /**
     *  创建人
     */
    private String momcreateedit_createdby;

    /**
     *  创建时间
     */
    private Date momcreateedit_createdon;
    /**
     * 是否已删除
     */
    private String hasdeleted;
    /**
     * 版本
     */
    private Date version;
    /**
     * 备注
     */
    private String remark;
    /**
     * 焊缝数量
     */
    private BigDecimal weldsNumber;
    /**
     * 焊缝编码
     */
    private String weldNo;
    /**
     * 焊接模型配置ID集合
     */
    private String weldModelConfigIds;
    private String balancestatus;
    private String componentgid;
    private String dispatchtype;
    private String materialid;
    private String routingdetailid;
    private String qctaskstatus;
    private String momgz;
    private String canstartstatus;
    private BigDecimal inspectiontime;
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
    private String momby4;
    private String momby7;
    /**
     * 拆分前源派工单ID（拆分后新派工单记录此字段）
     */
    private String momby10;
    private BigDecimal teamplanfinishqty;
    private String componenttype;
    private BigDecimal additionalmanhour;
    private BigDecimal totalmanhours;
    private BigDecimal sddjhour;
    private BigDecimal sdhjhour;
    private BigDecimal sdzjhour;

}
