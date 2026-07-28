package com.yuejun.dgwebservice.bean;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

/**
 * @Description: 部件计划
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PartPlan extends YBase {

    @ApiModelProperty(value = "主键ID")
    private String partplanid;

    @ApiModelProperty(value = "项目计划ID")
    private String proplanid;

    @ApiModelProperty(value = "部件图号")
    private String partdrawnum;

    @ApiModelProperty(value = "部件名称")
    private String partname;

    @ApiModelProperty(value = "生产数量")
    private Integer count;

    @ApiModelProperty(value = "计划出产")
    private Date planoutdate;

    @ApiModelProperty(value = "计划出产开始")
    private Date planoutdatestart;

    @ApiModelProperty(value = "计划出产结束")
    private Date planoutdateend;

    @ApiModelProperty(value = "预计出产")
    private Date expectoutdate;

    @ApiModelProperty(value = "备注")
    private String comments;

    @ApiModelProperty(value = "T5零件代码(作为产品的唯一标识)")
    private String t5ljdh;

    @ApiModelProperty(value = "零件id（部件也是零件）")
    private String cappcomponentsid;

    @ApiModelProperty(value = "数据状态，0有效，1无效")
    private Integer status;

    @ApiModelProperty(value = "所属公司id")
    private String compid;

    @ApiModelProperty(value = "所属工厂")
    private String factory;

    @ApiModelProperty(value = "工号")
    private String proplannum;

    private Object proplannumcopy;

    @ApiModelProperty(value = "项目名称")
    private String proname;

    @ApiModelProperty(value = "部件id")
    private String bjguid;

    @ApiModelProperty(value = "零件序号")
    private String seq_no;

    @ApiModelProperty(value = "成台日期（完工日期）")
    private Date finisheddate;

    @ApiModelProperty(value = "所属部件id")
    private String ssbjguid;

    @ApiModelProperty(value = "报工时间（完成时间）")
    private Date finishedtime;

    @ApiModelProperty(value = "部件计划类型")
    private String  partplantype;

    @ApiModelProperty(value = "零件图号")
    private String drawing;

    @ApiModelProperty(value = "零件ID")
    private String componentsid;

    @ApiModelProperty(value = "是否[中台->MOM]已下发(0:未下发,1:已下发)")
    private Integer partplaned;

    @ApiModelProperty(value = "是否[MOM->派工单]下发(0:未下发,1:已下发)")
    private Integer part_dispatcher_planed;

    @ApiModelProperty(value = "部件计划优先级(数据字典处维护)")
    private String part_plan_priority;

    @ApiModelProperty(value = "优先级名称")
    private String part_plan_priority_name;

    @ApiModelProperty(value = "是否为整部件生产(0是，1否)")
    private Integer is_full_parts_produced;

}
