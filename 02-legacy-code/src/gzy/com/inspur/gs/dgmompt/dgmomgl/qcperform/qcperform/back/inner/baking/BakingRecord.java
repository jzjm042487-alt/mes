package com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.inner.baking;

import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.qcperform.qcperform.back.conver.LcpIgnore;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author guozy
 * @title: Inventory
 * @projectName code
 * @Description 库存
 * @date 2024年04月09日 20:08
 */
@Data
public class BakingRecord {
    /**
     * id
     */
    private String id;
    /**
     * 实际最高温度
     */
    @LcpIgnore
    private BigDecimal momactualmaxtemperature;
    /**
     * 实际最低温度
     */
    @LcpIgnore
    private BigDecimal momactualmintemperature;
    /**
     * 烘焙人员ID
     */
    @Association
    private String MomEmployeeId;
    /**
     * 烘机管理id(关联DGMOMGLSYMHJGL : 烘机管理 的ID)
     */
    @Association
    private String MomHJGLId;
    /**
     * 结束时间
     */
    private Date MomBakingEndTime;
    /**
     * 开始时间
     */
    private Date MomBakingStartTime;
    /**
     * 烘焙状态-0: 待烘焙,1: 烘焙中,2: 停炉中,3: 保温中,4: 已结束
     */
    private String MomBakingStatus;
    /**
     * 保温开始时间
     */
    private Date MomBWStartTime;
    /**
     * 最大保温时间
     */
    private Date MomMaxBWTime;
    /**
     * 移库任务主表Id(关联DGMOMGLYKRW : 移库任务 的ID)
     */
    @Association
    private String MomMigrationTaskId;
    /**
     * 实际装炉数量
     */
    private BigDecimal MomActualFurnacesNum;
    /**
     * 最大装炉数量(基础值)
     */
    private BigDecimal MomMaxFurnacesNum;
}
