package com.inspur.gs.dgmompt.dgmomgl.dgmomglhqywgzx.dgmomglhqywgzx.front.weldingMaterialCraft.dto;

import lombok.Data;

import java.sql.Timestamp;

/**
 * 焊接工艺参数实体类
 * 对应数据库表：DGMOMPTDGMOMGLSYMHCGYB
 */
@Data
public class WeldingProcessParam {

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
     * 层间温度
     */
    private String interpassTemperature;

    /**
     * 流程实例ID
     */
    private String processInstance;

    /**
     * 单据状态
     */
    private String billStatus;

    /**
     * 规格
     */
    private String specifications;

    /**
     * 结构件ID
     */
    private String structuralComponent;

    /**
     * 版本号
     */
    private Timestamp version;

    /**
     * 焊接电流
     */
    private String weldingCurrent;

    /**
     * 焊接材料牌号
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