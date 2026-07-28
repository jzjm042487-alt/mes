package org.dromara.mes.masterdata.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.tenant.core.TenantEntity;

/**
 * 工艺路线（Process Route）— MOM 基础数据域核心实体
 * <p>
 * 对应老系统 DGMOMPTDGFGMPROCESSROUTE，描述一个零件/部件的整体工艺路线。
 * 一个零件对应一条工艺路线，工艺路线下有多个工序（明细）。
 */
@Data
@TableName("mes_process_route")
public class MesProcessRoute extends TenantEntity {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /** 所属部件 GUID（PLM） */
    private String ssbjGuid;

    /** 零件ID */
    private Long componentId;

    /** 工艺路线编码 */
    private String routeCode;

    /** 工艺路线名称 */
    private String routeName;

    /** 版本号 */
    private String version;

    /** 工序数量 */
    private Integer processCount;

    /** 状态（0草稿 1生效 2作废） */
    private String status;

    /** 是否删除（0正常 1删除） */
    private String isDeleted;

    /** 备注 */
    private String remark;
}
