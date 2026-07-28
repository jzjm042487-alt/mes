package org.dromara.mes.masterdata.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.tenant.core.TenantEntity;

/**
 * BOM（Bill of Material）— MOM 基础数据域核心实体
 * <p>
 * 对应老系统 DGMOMPTDGFGMBOM，描述零件之间的父子层级关系。
 * 通过 parentComponentId + componentId 表达树形结构。
 */
@Data
@TableName("mes_bom")
public class MesBom extends TenantEntity {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /** 所属部件 GUID（PLM） */
    private String ssbjGuid;

    /** 零件ID（本层零件） */
    private Long componentId;

    /** 父零件ID（上层零件，顶层为 null） */
    private Long parentComponentId;

    /** 层级编码（如 1/1.1/1.1.2） */
    private String levelCode;

    /** BOM 版本号 */
    private String version;

    /** 数量 */
    private Integer qty;

    /** 排列序号 */
    private Integer sortOrder;

    /** 是否删除（0正常 1删除） */
    private String isDeleted;
}
