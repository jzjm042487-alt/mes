package com.yuejun.plm.gzy.domain.welding;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.yuejun.plm.gzy.domain.Version;
import lombok.Data;

import java.util.List;

/**
 * @author guozy
 * @title: SyncWelding
 * @projectName springboot-webservice
 * @Description TODO
 */
@Data
@TableName(value = "DGMOMPTSYNCWELDINGDETAIL")
public class SyncWeldingDetail extends Version {
    /**
     *
     */
    @TableField(value = "ID")
    //@NotEmpty
    private String theidofthesubtable;


    /**
     * 单焊缝主表ID
     */
    //@NotEmpty
    private String idoftheprimarytable;


    /**
     * 对象类型
     */
    //@NotEmpty
    private String objecttype;
    /**
     * 所属部件
     */
    //@NotEmpty
    private String bepart;
    /**
     * 焊缝类型
     */
    //@NotEmpty
    private String hflx;
    /**
     * 焊缝编码
     */
    //@NotEmpty
    private String hfbm;
    /**
     * 母材1编码
     */
    //@NotEmpty
    private String basemetal1code;
    /**
     * 母材1图号
     */
    //@NotEmpty
    private String parentdrawing1;
    /**
     * 母材1名称
     */
    //@NotEmpty
    private String basemetal1name;
    /**
     * 母材1牌号
     */
    //@NotEmpty
    private String basemetal1grade;
    /**
     * 母材1设计规格(basemetal1designspecifications)
     */
    @JsonProperty(value = "basemetal1designspecifications")
    private String design1spec;
    /**
     * 母材1材料规格(basemetal1materialspecifications)
     */
    @JsonProperty(value = "basemetal1materialspecifications")
    private String material1spec;
    /**
     * 母材2编码(basematerial2coding)
     */
    @JsonProperty(value = "basematerial2coding")
    private String basematerial2code;
    /**
     * 母材2图号
     */
    private String parentdrawing2;
    /**
     * 母材2名称
     */
    private String basemetal2name;
    /**
     * 母材2牌号
     */
    private String basemetal2grades;
    /**
     * 母材2设计规格(basemetal2designspecifications)
     */
    @JsonProperty(value = "basemetal2designspecifications")
    private String design2spec;


    /**
     *
     * 母材2材料规格
     *
     */
    @JsonProperty(value = "basemetal2materialspecifications")
    private String material2spec;

    /**
     * 焊缝数量
     */
    //@NotEmpty
    private String weldingnumber;

    /**
     * 焊接记录号
     */
    private String weldingrecordnumber;
    /**
     * WPS编号
     */
    private String wpsnumber;
    /**
     * WI编号
     */
    private String winumber;


    //=============================================================================================
    //新增；

    /**
     * 流转卡号
     */
    @TableField("CARDFILENO")
    private String cardFileNo;


    /**
     * 件号体现BOM层级
     */

    @TableField("BOMCODE")
    private String bomCode;

    /**
     * 零件图号
     */
    @TableField("PARTCADCODE")
    private String partCADCode;

    /**
     * 数量
     */

    @TableField("QUANTITY")
    private String quantity;

    /**
     * 车间
     */
    @TableField("WORKSHOP")
    private String workShop;

    /**
     * 工序类型
     */

    @TableField("GXTYPE")
    private String gxType;

    /**
     * 焊缝ID
     */

    @TableField("WELDSEAMID")
    private String weldSeamID;


    /**
     * 母材1序号 体现BOM层级
     */
    @TableField("WELDBASEMETAL1")
    private String weld_basemetal1;

    /**
     * 母材2序号 体现BOM层级
     */

    @TableField("WELDBASEMETAL2")
    private String weld_basemetal2;

    /**
     * 总焊缝数量 总焊缝数量=单件焊缝数量*零部件数量
     */

    @TableField("TOTALWELDNUMBER")
    private String total_weld_number;

    /**
     * WPS虚拟号 可基于WPS虚拟号检索WPS库和WPS焊材子库
     */
    @TableField("WPSVIRTUALNO")
    private String wps_virtual_no;

    /**
     * 焊缝备注
     */
    @TableField("REMARK")
    private String remark;

    /**
     * 单焊缝实动工时
     */
    @TableField("WELDACTUALWORKTIME")
    private String weld_actual_worktime;

    /**
     * 单装配件实动工时
     */
    @TableField("PARTACTUALWORKTIME")
    private String part_actual_worktime;

    /**
     * 单装配件总实动工时
     */
    @TableField("TOTALACTUALWORKTIME")
    private String total_actual_worktime;


    /**
     * 单焊缝定额工时
     */
    @TableField("WELDQUOTAWORKTIME")
    private String weld_quota_worktime;


    /**
     * 单装配件定额工时
     */

    @TableField("PARTQUOTAWORKTIME")
    private String part_quota_worktime;


    /**
     * 单装配件总定额工时
     */

    @TableField("TOTALQUOTAWORKTIME")
    private String total_quota_worktime;


    /**
     * 焊材额定
     */
    @TableField(exist = false)
    private List<SyncWeldingMrlRate> weldinfo;
}
