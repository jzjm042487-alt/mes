package org.dromara.mes.masterdata.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.dromara.common.tenant.core.TenantEntity;

import java.math.BigDecimal;

/**
 * 零件清单（Component）— MOM 基础数据域核心实体
 * <p>
 * 对应老系统 DGMOMPTDGFGMCOMPONENT，描述一个零件/管段在 BOM 中的定义，
 * 包含图号、材质、规格、数量等基本属性。
 * 来源：CAPP/PLM 系统同步。
 */
@Data
@TableName("mes_component")
public class MesComponent extends TenantEntity {

    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    /** 所属部件 GUID（PLM 唯一标识） */
    private String ssbjGuid;

    /** 零件图号 */
    private String drawing;

    /** 零件名称 */
    private String name;

    /** 序号（BOM 中排列序号） */
    private String seqNo;

    /** 材质 */
    private String material;

    /** 规格（外径×壁厚，如 Φ51×5.5） */
    private String specification;

    /** 外径(mm) */
    private BigDecimal diameter;

    /** 壁厚(mm) */
    private BigDecimal wallThickness;

    /** 长度(mm) */
    private BigDecimal length;

    /** 数量 */
    private Integer qty;

    /** 零件类别（管段/弯头/三通/法兰等） */
    private String category;

    /** PLM零件名称（原始名） */
    private String plmName;

    /** 层级编码 */
    private String levelCode;

    /** 是否删除（0正常 1删除） */
    private String isDeleted;

    /** 备注 */
    private String remark;
}
