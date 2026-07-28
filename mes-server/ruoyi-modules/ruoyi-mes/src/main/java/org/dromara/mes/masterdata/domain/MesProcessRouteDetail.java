package org.dromara.mes.masterdata.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.tenant.core.TenantEntity;

import java.math.BigDecimal;

/**
 * 工艺路线明细（Process Route Detail）— 工序级定义
 * <p>
 * 对应老系统 DGMOMPTDGFGMPROCESSROUTEMX，描述工艺路线中的每一道工序。
 * 每条明细 = 一个工序节点（工序编码 + 工序名称 + 工时 + 质检点 + 车间归属）。
 * 派工单由此展开生成。
 */
@Data
@TableName("mes_process_route_detail")
public class MesProcessRouteDetail extends TenantEntity {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /** 所属工艺路线ID */
    private Long processRouteId;

    /** 工序编码 */
    private String processCode;

    /** 工序名称 */
    private String processName;

    /** 工序序号（执行顺序） */
    private Integer seqNo;

    /** 所属车间ID */
    private Long workshopId;

    /** 所属车间编码 */
    private String workshopCode;

    /** 准备工时（分钟） */
    private BigDecimal setupTime;

    /** 单件工时（分钟） */
    private BigDecimal unitTime;

    /** 质检点类型（H-停检/W-巡检/空-无质检点） */
    private String controlPoint;

    /** 是否关键工序（0否 1是） */
    private String isKeyProcess;

    /** 是否外协（0否 1是） */
    private String isOutsource;

    /** 备注 */
    private String remark;
}
