package com.inspur.gs.dgmompt.dgmomgl.dgmomglclfscgl.dgmomglclfscgl.back.conver;

import lombok.Data;

/**
 * @author guozy
 * @title: DispatchOrder
 * @projectName code
 * @Description 工段计划
 * @date 2023年07月04日 11:56
 */
@Data
public class WorkshopSectionBe {
    /**
     * 主键
     */
    private String id;
    /**
     * 所属车间
     */
    private String momWorkshopId;
    /**
     * 部件订单ID
     */
    @Association
    private String partOrderPlanId;

    /**
     * 工段计划下发状态(0:未下发,1:已下发,2:下发完成)
     */
    private String issuedStatus = "0";
    /**
     * 是否挖孔(0:否,1:是)
     */
    private String holeDigging = "0";
    /**
     * 是否对接(0:否,1:是)
     */
    private String buttJoint = "0";
    /**
     * 挖孔数
     */
    private Integer holeDiggingNum;
    /**
     * 对接数
     */
    private Integer buttJointNum;
    /**
     * 总焊口数
     */
    private Integer weldingJointTotalNum;
    /**
     * 总管屏数
     */
    private Integer tubePanelTotalNum;
    /**
     * 材质
     */
    private String mrl;
    /**
     * 规格
     */
    private String spec;

}
