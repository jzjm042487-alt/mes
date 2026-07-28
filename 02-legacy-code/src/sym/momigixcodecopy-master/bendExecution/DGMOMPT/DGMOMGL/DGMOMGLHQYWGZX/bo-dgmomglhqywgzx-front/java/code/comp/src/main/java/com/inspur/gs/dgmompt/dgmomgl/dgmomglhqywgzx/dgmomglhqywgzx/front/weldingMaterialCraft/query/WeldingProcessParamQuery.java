package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.query;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.common.dto.QueryParamsParentDTO;
import lombok.Data;

/**
 * 焊接工艺参数查询参数
 */
@Data
public class WeldingProcessParamQuery extends QueryParamsParentDTO {

    /**
     * 主键ID
     */
    private String id;

    /**
     * 母材1
     */
    private String baseMaterial1;

    /**
     * 母材2
     */
    private String baseMaterial2;

    /**
     * 工艺备注
     */
    private String momNotes;

    /**
     * 预热温度
     */
    private String preheatingTemperature;

    /**
     * 流程实例ID
     */
    private String processInstance;

    /**
     * 规格
     */
    private String specifications;

    /**
     * 结构件ID
     */
    private String structuralComponent;

    /**
     * 焊接电流
     */
    private String weldingCurrent;

    /**
     * 焊接材料等级
     */
    private String weldingMaterialGrade;

    /**
     * 焊接方法
     */
    private String weldingMethod;

    /**
     * 焊接速度
     */
    private String weldingSpeed;

    /**
     * 焊接电压
     */
    private String weldingVoltage;

}