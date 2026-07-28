package com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.inner.entity.workshopSection;

import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.Association;
import com.inspur.gs.dgmompt.dgmomgl.assemblyplan.assemblyplan.back.conver.LcpIgnore;
import lombok.Data;

/**
 * @author guozy
 * @title: Hk
 * @projectName code
 * @Description TODO
 * @date 2023年12月28日 11:33
 */
@Data
public class WorkshopSectionEditDto {
    /**
     * 分批订单ID
     */
    private String id;
    /**
     * 部件图号
     */
    @LcpIgnore
    private String partsDrawingNumber;
    /**
     * 零件图号
     */
    @LcpIgnore
    private String componentDrawingNumber;
    /**
     * 班组ID
     */
    @Association
    private String workGroupId;
    /**
     * 管屏等级ID
     */
    @Association
    private String tubePanelLv;
    /**
     * 部件类型ID
     */
    @Association
    private String partTypeId;
    /**
     * 价值占比
     */
    private String valueRatio;
    /**
     * 工段计划状态(0:未计划,1:已计划)
     */
    private String sectionStatus;
}
