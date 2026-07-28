package com.yuejun.plm.gzy.domain.welding;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yuejun.plm.gzy.domain.Version;
import lombok.Data;

import javax.validation.constraints.NotEmpty;

/**
 * @author guozy
 * @title: SyncWelding
 * @projectName springboot-webservice
 * @Description TODO
 */
@Data
@TableName(value = "DGMOMPTSYNCWELDINGMRLRATE")
public class SyncWeldingMrlRate extends Version {
    /**
     *
     */
    @TableField(value = "ID")
    @NotEmpty
    private String consumablesquorumchartid;
    /**
     * 单焊缝子表ID
     */
    @NotEmpty
    private String theidofthesubtable;
    /**
     * 对象类型
     */
    @NotEmpty
    private String objecttype;
    /**
     * 焊接工步
     */
    private String weldingsteps;
    /**
     * 焊接方法
     */
    private String hjff;
    /**
     * 焊材牌号
     */
    private String weldname;
    /**
     * 焊材规格
     */
    private String weldspecifications;
    /**
     * 单焊缝定额
     */
    private String singleweldquota;
    /**
     * 实动工时
     */
    private String sdgs;
    /**
     * 定额工时
     */
    private String degs;
    /**
     * 焊工资质
     */
    private String welderquality;

    //==================================================================================================================

    /**
     * 焊材类型
     */
    private String hclx;

    /**
     * 单装配件焊缝定额
     */
    @TableField("PARTWELDQUOTA")
    private String part_weld_quota;

    /**
     * 单装配件总焊缝定额
     */
    @TableField("TOTALWELDQUOTA")
    private String total_weld_quota;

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
     * 焊接位置
     */
    private String hjwz;
    /**
     * 焊层厚度
     */
    private String weldThick;
    /**
     * 焊接电流
     */
    private String hjdl;
    /**
     * 焊接电压
     */
    private String hjdy;
    /**
     * 焊接速度
     */
    private String hjsd;
    /**
     * 采购规范
     */
    private String cggf;
    /**
     * 备注名称
     */
    private String bzmc;
    /**
     * 备注值
     */
    private String bzz;
    /**
     * 备注1名称
     */
    private String bz1mc;
    /**
     * 备注1值
     */
    private String bz1z;
    /**
     * 备注2名称
     */

    private String bz2mc;
    /**
     * 备注2值
     */
    private String bz2z;
    /**
     * 焊工允许最小人数
     */
    @TableField("WELDERMINIMUM")
    private String welder_minimum;
    /**
     * 焊工人数
     */
    @TableField("WELDERNUMBER")
    private String welder_number;


}
